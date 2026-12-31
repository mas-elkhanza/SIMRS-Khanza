/*
  Dilarang keras memperjualbelikan/mengambil keuntungan dari Software
  ini dalam bentuk apapun tanpa seijin pembuat software
  (Khanza.Soft Media). Bagi yang sengaja membajak softaware ini ta
  npa ijin, kami sumpahi sial 1000 turunan, miskin sampai 500 turu
  nan. Selalu mendapat kecelakaan sampai 400 turunan. Anak pertama
  nya cacat tidak punya kaki sampai 300 turunan. Susah cari jodoh
  sampai umur 50 tahun sampai 200 turunan. Ya Alloh maafkan kami
  karena telah berdoa buruk, semua ini kami lakukan karena kami ti
  dak pernah rela karya kami dibajak tanpa ijin.
 */

package rekammedis;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.cachelogo;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;

/**
 *
 * @author perpustakaan
 */
public final class RMPenilaianAwalKeperawatanIntensifDewasa extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeMasalah,tabModeDetailMasalah,tabModeRencana,tabModeDetailRencana;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private int i=0,jml=0,index=0,skor=0;
    private DlgCariPetugas petugas;
    private DlgCariDokter dokter;
    private MasterMasalahKeperawatanIntensif masalahkeperawatan;
    private MasterRencanaKeperawatanIntensif rencanakeperawatan;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private boolean[] pilih;
    private String[] kode,masalah;
    private String teksmasalah="",teksrencana="",finger="",json="";
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root,response;
    private FileReader myObj;
    private String TANGGALMUNDUR="yes";

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMPenilaianAwalKeperawatanIntensifDewasa(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Agama","Bahasa","Pekerjaan","Cara Bayar","Tanggal","NIP","Nama Petugas","Kode Dokter","DPJP",
            "Cara Masuk","Keterangan Cara Masuk","Anamnesis","Keterangan Anamnesis","Diagnosis Medis","Kondisi Saat Tiba","Keterangan Kondisi Tiba","Macam Kasus",
            "Keterangan Kasus Trauma","RPD Diabetes Melitus","RPD Hepatitis","RPD Stroke","RPD Ginjal","RPD Hipertensi","RPD TBC","RPD Jantung","RPD Keganasan",
            "RPD Lain-lain","Pernah Dirawat","Dirawat Kapan","Dirawat Dimana","Dirawat Sakit Apa","Riwayat Operasi","Obat Yang Saat Ini Digunakan","Komplementer Jamu/Herbal",
            "Komplementer Akupunktur","Komplementer Pijat/Massage","Komplementer Lain-lain","Riwayat Alergi","Merokok","Batang/Hari","Alkohol","Gelas/Hari",
            "Obat Tidur/Narkoba","Olahraga","RPK Asma","RPK Hipertensi","RPK Jantung","RPK Diabetes Melitus","RPK Lain-lain","Keluhan Utama","Lama Keluhan",
            "Mulai Timbul Keluhan","Sifat Keluhan","Keluhan Nyeri","Keluhan Deformitas","Keluhan Hilang Fungsi","Keluhan Kekakuan Sendi","Keluhan Bengkak/Hematoma",
            "Keluhan Keterbatasan Gerak","Faktor Pencetus","Keterangan Faktor Pencetus","Prognosa/Perjalanan Penyakit","Pengobatan Yang Telah Dilakukan","Kesadaran",
            "GCS E","GCS M","GCS V","TD (mmHg)","Nadi (x/mnt)","Suhu (°C)","RR (x/mnt)","SpO2 (%)","BB (Kg)","TB (Cm)","Lingkar Kepala (Cm)","Penglihatan",
            "Penciuman","Pendengaran","Kognitif","Aktivitas Sehari-hari","Berjalan","Bentuk Dada","Suara Napas","Obstruksi Jalan Napas","Jenis Pernapasan",
            "Irama Napas","Batuk","Sekret","Retraksi Dada","Keterangan Retraksi Dada","Pernapasan Cuping Hidung","Alat Bantu Napas","Keterangan Alat Bantu Napas",
            "Penggunaan Ventilator","WSD","Nadi Karotis","Nadi Perifer","Keluhan Nyeri Dada","Irama Jantung","Bunyi Jantung","CRT (Detik)","Akral","JVP","CVP",
            "Interpretasi EKG","Refleks Fisiologis","Refleks Patologis","Keluhan Pusing","Pupil","Tanda PTIK","Curiga Fraktur Cervikal","Tekanan Intrakranial",
            "Kebersihan","Keluhan Kencing","Produksi Urin","Intake Oral (cc/hari)","Intake Parenteral (cc/hari)","Alat Bantu Kateter","Mukosa Mulut","Tenggorokan",
            "Abdomen","Nyeri Tekan","Luka Operasi","Jejas Abdomen","Peristaltik","BAB","Konsistensi BAB","Diet","Porsi Makan","Pergerakan Sendi","Kekuatan Otot",
            "Kelainan Ekstremitas","Kelainan Tulang Belakang","Fraktur","Traksi/Spalk/Gips","Sindrom Kompartemen","Kulit","Dekubitus","Luka","Hipoglikemia","Hiperglikemia",
            "Status Psikologis","Keterangan Psikologis","Hubungan Dengan Keluarga","Tinggal Dengan","Keterangan Tinggal Dengan","Kebutuhan Spiritual/Ibadah",
            "Keterangan Kebutuhan Spiritual","Nilai/Kepercayaan Terkait Perawatan","Keterangan Nilai/Kepercayaan","Kendala Biaya","Keterangan Kendala Biaya",
            "Personal Hygiene","Kebutuhan Tidur","Laboratorium","Radiologi","Bicara","Gangguan Bicara Sejak","Bahasa Aktif/Pasif","Perlu Penerjemah","Bahasa Penerjemah",
            "Bahasa Isyarat","Hambatan Bahasa","Hambatan Cemas","Hambatan Kognitif","Hambatan Pendengaran","Hambatan Penglihatan","Hambatan Emosi","Hambatan Hilang Memori",
            "Hambatan Motivasi Buruk","Hambatan Kesulitan Bicara","Hambatan Keterbatasan Fisik","Hambatan Buta Huruf","Hambatan Budaya/Spiritual/Agama","Hambatan Lain-lain",
            "Belajar Menulis","Belajar Diskusi","Belajar Mendengar","Belajar Demonstrasi","Belajar Membaca","Belajar Audio/Visual","Pendidikan Penanggung Jawab",
            "Keterangan Pendidikan PJ","Informasi Proses Penyakit","Informasi Terapi/Obat","Informasi Lain-lain","Kategori Pasien","Morse Riwayat Jatuh","Nilai Morse 1",
            "Morse Diagnosis Sekunder (>= 2 Diagnosis Medis)","Nilai Morse 2","Morse Alat Bantu","Nilai Morse 3","Morse Terpasang Infus","Nilai Morse 4","Morse Gaya Berjalan",
            "Nilai Morse 5","Morse Status Mental","Nilai Morse 6","Total Skor Morse","MST Penurunan BB Yang Tidak Diinginkan 6 Bulan Terakhir","Nilai MST 1",
            "MST Asupan Makan Berkurang Karena Nafsu Makan Turun","Nilai MST 2","Total Skor MST","Pasien Dengan Diagnosis Khusus","Keterangan Diagnosis Khusus",
            "MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir","Nilai MNA-SF 1","MNA-SF Penurunan Berat Badan 3 Bulan Terakhir","Nilai MNA-SF 2","MNA-SF Mobilitas",
            "Nilai MNA-SF 3","MNA-SF Stres Psikologis/Penyakit Akut 3 Bulan Terakhir","Nilai MNA-SF 4","MNA-SF Gangguan Neuropsikologis","Nilai MNA-SF 5",
            "MNA-SF IMT/Lingkar Betis","Nilai MNA-SF 6","Total Skor MNA-SF","Diberitahukan Ke Ahli Gizi","Jam Diberitahukan Ke Ahli Gizi","Dibaca & Diketahui Ahli Gizi",
            "Jam Dibaca Ahli Gizi","Keluhan Nyeri","Alat Ukur Nyeri","Skala Nyeri","Kategori Nyeri","Lokasi Nyeri","Nyeri Berpindah","Lama Nyeri","Frekuensi Nyeri Setiap",
            "Durasi Nyeri","Rasa Nyeri Tajam","Rasa Nyeri Tumpul","Rasa Nyeri Seperti Ditarik","Rasa Nyeri Seperti Ditusuk","Rasa Nyeri Seperti Dipukul",
            "Rasa Nyeri Seperti Dibakar","Rasa Nyeri Seperti Berdenyut","Rasa Nyeri Seperti Ditikam","Rasa Nyeri Seperti Kram","Peringan Nyeri Kompres Hangat/Dingin",
            "Peringan Nyeri Aktivitas Dikurangi/Ditambah","Peringan Nyeri Minum Obat","Peringan Nyeri Berubah Posisi/Tidur","Peringan Nyeri Lain-lain","Rencana Keperawatan Lainnya"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 253; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(90);
            }else if(i==6){
                column.setPreferredWidth(90);
            }else if(i==7){
                column.setPreferredWidth(90);
            }else if(i==8){
                column.setPreferredWidth(90);
            }else if(i==9){
                column.setPreferredWidth(115);
            }else if(i==10){
                column.setPreferredWidth(90);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(90);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(85);
            }else if(i==15){
                column.setPreferredWidth(127);
            }else if(i==16){
                column.setPreferredWidth(138);
            }else if(i==17){
                column.setPreferredWidth(110);
            }else if(i==18){
                column.setPreferredWidth(90);
            }else if(i==19){
                column.setPreferredWidth(96);
            }else if(i==20){
                column.setPreferredWidth(130);
            }else if(i==21){
                column.setPreferredWidth(119);
            }else if(i==22){
                column.setPreferredWidth(140);
            }else if(i==23){
                column.setPreferredWidth(115);
            }else if(i==24){
                column.setPreferredWidth(78);
            }else if(i==25){
                column.setPreferredWidth(67);
            }else if(i==26){
                column.setPreferredWidth(63);
            }else if(i==27){
                column.setPreferredWidth(85);
            }else if(i==28){
                column.setPreferredWidth(55);
            }else if(i==29){
                column.setPreferredWidth(74);
            }else if(i==30){
                column.setPreferredWidth(89);
            }else if(i==31){
                column.setPreferredWidth(90);
            }else if(i==32){
                column.setPreferredWidth(87);
            }else if(i==33){
                column.setPreferredWidth(90);
            }else if(i==34){
                column.setPreferredWidth(90);
            }else if(i==35){
                column.setPreferredWidth(98);
            }else if(i==36){
                column.setPreferredWidth(90);
            }else if(i==37){
                column.setPreferredWidth(159);
            }else if(i==38){
                column.setPreferredWidth(148);
            }else if(i==39){
                column.setPreferredWidth(142);
            }else if(i==40){
                column.setPreferredWidth(153);
            }else if(i==41){
                column.setPreferredWidth(127);
            }else if(i==42){
                column.setPreferredWidth(90);
            }else if(i==43){
                column.setPreferredWidth(53);
            }else if(i==44){
                column.setPreferredWidth(90);
            }else if(i==45){
                column.setPreferredWidth(47);
            }else if(i==46){
                column.setPreferredWidth(90);
            }else if(i==47){
                column.setPreferredWidth(108);
            }else if(i==48){
                column.setPreferredWidth(56);
            }else if(i==49){
                column.setPreferredWidth(61);
            }else if(i==50){
                column.setPreferredWidth(84);
            }else if(i==51){
                column.setPreferredWidth(73);
            }else if(i==52){
                column.setPreferredWidth(114);
            }else if(i==53){
                column.setPreferredWidth(90);
            }else if(i==54){
                column.setPreferredWidth(90);
            }else if(i==55){
                column.setPreferredWidth(90);
            }else if(i==56){
                column.setPreferredWidth(116);
            }else if(i==57){
                column.setPreferredWidth(90);
            }else if(i==58){
                column.setPreferredWidth(79);
            }else if(i==59){
                column.setPreferredWidth(107);
            }else if(i==60){
                column.setPreferredWidth(120);
            }else if(i==61){
                column.setPreferredWidth(132);
            }else if(i==62){
                column.setPreferredWidth(153);
            }else if(i==63){
                column.setPreferredWidth(150);
            }else if(i==64){
                column.setPreferredWidth(90);
            }else if(i==65){
                column.setPreferredWidth(149);
            }else if(i==66){
                column.setPreferredWidth(107);
            }else if(i==67){
                column.setPreferredWidth(250);
            }else if(i==68){
                column.setPreferredWidth(86);
            }else if(i==69){
                column.setPreferredWidth(90);
            }else if(i==70){
                column.setPreferredWidth(90);
            }else if(i==71){
                column.setPreferredWidth(90);
            }else if(i==72){
                column.setPreferredWidth(90);
            }else if(i==73){
                column.setPreferredWidth(90);
            }else if(i==74){
                column.setPreferredWidth(90);
            }else if(i==75){
                column.setPreferredWidth(90);
            }else if(i==76){
                column.setPreferredWidth(90);
            }else if(i==77){
                column.setPreferredWidth(90);
            }else if(i==78){
                column.setPreferredWidth(90);
            }else if(i==79){
                column.setPreferredWidth(111);
            }else if(i==80){
                column.setPreferredWidth(77);
            }else if(i==81){
                column.setPreferredWidth(77);
            }else if(i==82){
                column.setPreferredWidth(164);
            }else if(i==83){
                column.setPreferredWidth(127);
            }else if(i==84){
                column.setPreferredWidth(117);
            }else if(i==85){
                column.setPreferredWidth(108);
            }else if(i==86){
                column.setPreferredWidth(74);
            }else if(i==87){
                column.setPreferredWidth(73);
            }else if(i==88){
                column.setPreferredWidth(119);
            }else if(i==89){
                column.setPreferredWidth(96);
            }else if(i==90){
                column.setPreferredWidth(74);
            }else if(i==91){
                column.setPreferredWidth(60);
            }else if(i==92){
                column.setPreferredWidth(60);
            }else if(i==93){
                column.setPreferredWidth(79);
            }else if(i==94){
                column.setPreferredWidth(138);
            }else if(i==95){
                column.setPreferredWidth(143);
            }else if(i==96){
                column.setPreferredWidth(96);
            }else if(i==97){
                column.setPreferredWidth(155);
            }else if(i==98){
                column.setPreferredWidth(122);
            }else if(i==99){
                column.setPreferredWidth(90);
            }else if(i==100){
                column.setPreferredWidth(76);
            }else if(i==101){
                column.setPreferredWidth(76);
            }else if(i==102){
                column.setPreferredWidth(108);
            }else if(i==103){
                column.setPreferredWidth(83);
            }else if(i==104){
                column.setPreferredWidth(81);
            }else if(i==105){
                column.setPreferredWidth(90);
            }else if(i==106){
                column.setPreferredWidth(47);
            }else if(i==107){
                column.setPreferredWidth(90);
            }else if(i==108){
                column.setPreferredWidth(90);
            }else if(i==109){
                column.setPreferredWidth(92);
            }else if(i==110){
                column.setPreferredWidth(94);
            }else if(i==111){
                column.setPreferredWidth(94);
            }else if(i==112){
                column.setPreferredWidth(90);
            }else if(i==113){
                column.setPreferredWidth(90);
            }else if(i==114){
                column.setPreferredWidth(90);
            }else if(i==115){
                column.setPreferredWidth(123);
            }else if(i==116){
                column.setPreferredWidth(113);
            }else if(i==117){
                column.setPreferredWidth(90);
            }else if(i==118){
                column.setPreferredWidth(93);
            }else if(i==119){
                column.setPreferredWidth(90);
            }else if(i==120){
                column.setPreferredWidth(111);
            }else if(i==121){
                column.setPreferredWidth(140);
            }else if(i==122){
                column.setPreferredWidth(101);
            }else if(i==123){
                column.setPreferredWidth(90);
            }else if(i==124){
                column.setPreferredWidth(90);
            }else if(i==125){
                column.setPreferredWidth(90);
            }else if(i==126){
                column.setPreferredWidth(90);
            }else if(i==127){
                column.setPreferredWidth(90);
            }else if(i==128){
                column.setPreferredWidth(90);
            }else if(i==129){
                column.setPreferredWidth(90);
            }else if(i==130){
                column.setPreferredWidth(90);
            }else if(i==131){
                column.setPreferredWidth(90);
            }else if(i==132){
                column.setPreferredWidth(90);
            }else if(i==133){
                column.setPreferredWidth(90);
            }else if(i==134){
                column.setPreferredWidth(97);
            }else if(i==135){
                column.setPreferredWidth(90);
            }else if(i==136){
                column.setPreferredWidth(113);
            }else if(i==137){
                column.setPreferredWidth(137);
            }else if(i==138){
                column.setPreferredWidth(90);
            }else if(i==139){
                column.setPreferredWidth(96);
            }else if(i==140){
                column.setPreferredWidth(124);
            }else if(i==141){
                column.setPreferredWidth(90);
            }else if(i==142){
                column.setPreferredWidth(90);
            }else if(i==143){
                column.setPreferredWidth(90);
            }else if(i==144){
                column.setPreferredWidth(90);
            }else if(i==145){
                column.setPreferredWidth(90);
            }else if(i==146){
                column.setPreferredWidth(93);
            }else if(i==147){
                column.setPreferredWidth(118);
            }else if(i==148){
                column.setPreferredWidth(149);
            }else if(i==149){
                column.setPreferredWidth(88);
            }else if(i==150){
                column.setPreferredWidth(147);
            }else if(i==151){
                column.setPreferredWidth(145);
            }else if(i==152){
                column.setPreferredWidth(166);
            }else if(i==153){
                column.setPreferredWidth(191);
            }else if(i==154){
                column.setPreferredWidth(158);
            }else if(i==155){
                column.setPreferredWidth(80);
            }else if(i==156){
                column.setPreferredWidth(139);
            }else if(i==157){
                column.setPreferredWidth(96);
            }else if(i==158){
                column.setPreferredWidth(93);
            }else if(i==159){
                column.setPreferredWidth(250);
            }else if(i==160){
                column.setPreferredWidth(250);
            }else if(i==161){
                column.setPreferredWidth(94);
            }else if(i==162){
                column.setPreferredWidth(124);
            }else if(i==163){
                column.setPreferredWidth(99);
            }else if(i==164){
                column.setPreferredWidth(98);
            }else if(i==165){
                column.setPreferredWidth(108);
            }else if(i==166){
                column.setPreferredWidth(84);
            }else if(i==167){
                column.setPreferredWidth(100);
            }else if(i==168){
                column.setPreferredWidth(98);
            }else if(i==169){
                column.setPreferredWidth(102);
            }else if(i==170){
                column.setPreferredWidth(129);
            }else if(i==171){
                column.setPreferredWidth(122);
            }else if(i==172){
                column.setPreferredWidth(94);
            }else if(i==173){
                column.setPreferredWidth(135);
            }else if(i==174){
                column.setPreferredWidth(136);
            }else if(i==175){
                column.setPreferredWidth(142);
            }else if(i==176){
                column.setPreferredWidth(154);
            }else if(i==177){
                column.setPreferredWidth(118);
            }else if(i==178){
                column.setPreferredWidth(182);
            }else if(i==179){
                column.setPreferredWidth(106);
            }else if(i==180){
                column.setPreferredWidth(85);
            }else if(i==181){
                column.setPreferredWidth(83);
            }else if(i==182){
                column.setPreferredWidth(103);
            }else if(i==183){
                column.setPreferredWidth(109);
            }else if(i==184){
                column.setPreferredWidth(95);
            }else if(i==185){
                column.setPreferredWidth(109);
            }else if(i==186){
                column.setPreferredWidth(162);
            }else if(i==187){
                column.setPreferredWidth(138);
            }else if(i==188){
                column.setPreferredWidth(137);
            }else if(i==189){
                column.setPreferredWidth(120);
            }else if(i==190){
                column.setPreferredWidth(102);
            }else if(i==191){
                column.setPreferredWidth(87);
            }else if(i==192){
                column.setPreferredWidth(112);
            }else if(i==193){
                column.setPreferredWidth(75);
            }else if(i==194){
                column.setPreferredWidth(258);
            }else if(i==195){
                column.setPreferredWidth(75);
            }else if(i==196){
                column.setPreferredWidth(223);
            }else if(i==197){
                column.setPreferredWidth(75);
            }else if(i==198){
                column.setPreferredWidth(124);
            }else if(i==199){
                column.setPreferredWidth(75);
            }else if(i==200){
                column.setPreferredWidth(165);
            }else if(i==201){
                column.setPreferredWidth(75);
            }else if(i==202){
                column.setPreferredWidth(230);
            }else if(i==203){
                column.setPreferredWidth(75);
            }else if(i==204){
                column.setPreferredWidth(94);
            }else if(i==205){
                column.setPreferredWidth(300);
            }else if(i==206){
                column.setPreferredWidth(67);
            }else if(i==207){
                column.setPreferredWidth(296);
            }else if(i==208){
                column.setPreferredWidth(67);
            }else if(i==209){
                column.setPreferredWidth(86);
            }else if(i==210){
                column.setPreferredWidth(172);
            }else if(i==211){
                column.setPreferredWidth(155);
            }else if(i==212){
                column.setPreferredWidth(275);
            }else if(i==213){
                column.setPreferredWidth(84);
            }else if(i==214){
                column.setPreferredWidth(252);
            }else if(i==215){
                column.setPreferredWidth(84);
            }else if(i==216){
                column.setPreferredWidth(251);
            }else if(i==217){
                column.setPreferredWidth(84);
            }else if(i==218){
                column.setPreferredWidth(282);
            }else if(i==219){
                column.setPreferredWidth(84);
            }else if(i==220){
                column.setPreferredWidth(183);
            }else if(i==221){
                column.setPreferredWidth(84);
            }else if(i==222){
                column.setPreferredWidth(139);
            }else if(i==223){
                column.setPreferredWidth(84);
            }else if(i==224){
                column.setPreferredWidth(103);
            }else if(i==225){
                column.setPreferredWidth(116);
            }else if(i==226){
                column.setPreferredWidth(139);
            }else if(i==227){
                column.setPreferredWidth(180);
            }else if(i==228){
                column.setPreferredWidth(110);
            }else if(i==229){
                column.setPreferredWidth(79);
            }else if(i==230){
                column.setPreferredWidth(97);
            }else if(i==231){
                column.setPreferredWidth(90);
            }else if(i==232){
                column.setPreferredWidth(81);
            }else if(i==233){
                column.setPreferredWidth(90);
            }else if(i==234){
                column.setPreferredWidth(89);
            }else if(i==235){
                column.setPreferredWidth(109);
            }else if(i==236){
                column.setPreferredWidth(120);
            }else if(i==237){
                column.setPreferredWidth(71);
            }else if(i==238){
                column.setPreferredWidth(98);
            }else if(i==239){
                column.setPreferredWidth(104);
            }else if(i==240){
                column.setPreferredWidth(136);
            }else if(i==241){
                column.setPreferredWidth(141);
            }else if(i==242){
                column.setPreferredWidth(141);
            }else if(i==243){
                column.setPreferredWidth(142);
            }else if(i==244){
                column.setPreferredWidth(154);
            }else if(i==245){
                column.setPreferredWidth(141);
            }else if(i==246){
                column.setPreferredWidth(130);
            }else if(i==247){
                column.setPreferredWidth(202);
            }else if(i==248){
                column.setPreferredWidth(227);
            }else if(i==249){
                column.setPreferredWidth(146);
            }else if(i==250){
                column.setPreferredWidth(186);
            }else if(i==251){
                column.setPreferredWidth(127);
            }else if(i==252){
                column.setPreferredWidth(161);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeMasalah=new DefaultTableModel(null,new Object[]{
                "P","KODE","MASALAH KEPERAWATAN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Double.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbMasalahKeperawatan.setModel(tabModeMasalah);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbMasalahKeperawatan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbMasalahKeperawatan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 3; i++) {
            TableColumn column = tbMasalahKeperawatan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==2){
                column.setPreferredWidth(350);
            }
        }
        tbMasalahKeperawatan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDetailMasalah=new DefaultTableModel(null,new Object[]{
                "Kode","Masalah Keperawatan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbMasalahDetailMasalah.setModel(tabModeDetailMasalah);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbMasalahDetailMasalah.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbMasalahDetailMasalah.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 2; i++) {
            TableColumn column = tbMasalahDetailMasalah.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(420);
            }
        }
        tbMasalahDetailMasalah.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRencana=new DefaultTableModel(null,new Object[]{
                "P","KODE","RENCANA KEPERAWATAN"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Double.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbRencanaKeperawatan.setModel(tabModeRencana);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbRencanaKeperawatan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRencanaKeperawatan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 3; i++) {
            TableColumn column = tbRencanaKeperawatan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==2){
                column.setPreferredWidth(350);
            }
        }
        tbRencanaKeperawatan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDetailRencana=new DefaultTableModel(null,new Object[]{
                "Kode","Rencana Keperawatan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRencanaDetail.setModel(tabModeDetailRencana);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbRencanaDetail.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRencanaDetail.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 2; i++) {
            TableColumn column = tbRencanaDetail.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(420);
            }
        }
        tbRencanaDetail.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        KetCaraMasuk.setDocument(new batasInput((byte)50).getKata(KetCaraMasuk));
        KetAnamnesis.setDocument(new batasInput((byte)30).getKata(KetAnamnesis));
        DiagnosisMedis.setDocument(new batasInput((int)150).getKata(DiagnosisMedis));
        KetKondisiTiba.setDocument(new batasInput((byte)50).getKata(KetKondisiTiba));
        KetKasusTrauma.setDocument(new batasInput((byte)50).getKata(KetKasusTrauma));
        RpdLainnya.setDocument(new batasInput((byte)100).getKata(RpdLainnya));
        DirawatKapan.setDocument(new batasInput((byte)30).getKata(DirawatKapan));
        DirawatDimana.setDocument(new batasInput((byte)50).getKata(DirawatDimana));
        DirawatSakit.setDocument(new batasInput((byte)50).getKata(DirawatSakit));
        RiwayatOperasi.setDocument(new batasInput((int)150).getKata(RiwayatOperasi));
        ObatSaatIni.setDocument(new batasInput((int)200).getKata(ObatSaatIni));
        KomplementerLainnya.setDocument(new batasInput((byte)50).getKata(KomplementerLainnya));
        Alergi.setDocument(new batasInput((byte)80).getKata(Alergi));
        JumlahRokok.setDocument(new batasInput((byte)5).getOnlyAngka(JumlahRokok));
        JumlahAlkohol.setDocument(new batasInput((byte)5).getOnlyAngka(JumlahAlkohol));
        RpkLainnya.setDocument(new batasInput((byte)100).getKata(RpkLainnya));
        KeluhanUtama.setDocument(new batasInput((int)150).getKata(KeluhanUtama));
        LamaKeluhan.setDocument(new batasInput((byte)30).getKata(LamaKeluhan));
        MulaiKeluhan.setDocument(new batasInput((byte)50).getKata(MulaiKeluhan));
        SifatKeluhan.setDocument(new batasInput((byte)50).getKata(SifatKeluhan));
        KetFaktorPencetus.setDocument(new batasInput((byte)50).getKata(KetFaktorPencetus));
        PengobatanDilakukan.setDocument(new batasInput((int)500).getKata(PengobatanDilakukan));
        GCSE.setDocument(new batasInput((byte)2).getOnlyAngka(GCSE));
        GCSM.setDocument(new batasInput((byte)2).getOnlyAngka(GCSM));
        GCSV.setDocument(new batasInput((byte)2).getOnlyAngka(GCSV));
        TD.setDocument(new batasInput((byte)8).getKata(TD));
        Nadi.setDocument(new batasInput((byte)5).getKata(Nadi));
        Suhu.setDocument(new batasInput((byte)5).getKata(Suhu));
        RR.setDocument(new batasInput((byte)5).getKata(RR));
        SPO2.setDocument(new batasInput((byte)5).getKata(SPO2));
        BB.setDocument(new batasInput((byte)5).getKata(BB));
        TB.setDocument(new batasInput((byte)5).getKata(TB));
        LingkarKepala.setDocument(new batasInput((byte)5).getKata(LingkarKepala));
        KetRetraksiDada.setDocument(new batasInput((byte)50).getKata(KetRetraksiDada));
        KetAlatBantuNapas.setDocument(new batasInput((byte)50).getKata(KetAlatBantuNapas));
        WSD.setDocument(new batasInput((byte)100).getKata(WSD));
        CRT.setDocument(new batasInput((byte)5).getKata(CRT));
        JVP.setDocument(new batasInput((byte)50).getKata(JVP));
        CVP.setDocument(new batasInput((byte)50).getKata(CVP));
        InterpretasiEKG.setDocument(new batasInput((int)150).getKata(InterpretasiEKG));
        RefleksFisiologis.setDocument(new batasInput((byte)100).getKata(RefleksFisiologis));
        RefleksPatologis.setDocument(new batasInput((byte)100).getKata(RefleksPatologis));
        KeluhanPusing.setDocument(new batasInput((byte)100).getKata(KeluhanPusing));
        Pupil.setDocument(new batasInput((byte)100).getKata(Pupil));
        TandaPTIK.setDocument(new batasInput((byte)100).getKata(TandaPTIK));
        CurigaFrakturCervikal.setDocument(new batasInput((byte)100).getKata(CurigaFrakturCervikal));
        TekananIntrakranial.setDocument(new batasInput((byte)100).getKata(TekananIntrakranial));
        KebersihanGenital.setDocument(new batasInput((byte)100).getKata(KebersihanGenital));
        KeluhanKencing.setDocument(new batasInput((byte)100).getKata(KeluhanKencing));
        ProduksiUrin.setDocument(new batasInput((byte)50).getKata(ProduksiUrin));
        IntakeOral.setDocument(new batasInput((byte)6).getOnlyAngka(IntakeOral));
        IntakeParenteral.setDocument(new batasInput((byte)6).getOnlyAngka(IntakeParenteral));
        Kateter.setDocument(new batasInput((byte)50).getKata(Kateter));
        MukosaMulut.setDocument(new batasInput((byte)50).getKata(MukosaMulut));
        Tenggorokan.setDocument(new batasInput((byte)50).getKata(Tenggorokan));
        Abdomen.setDocument(new batasInput((byte)50).getKata(Abdomen));
        NyeriTekan.setDocument(new batasInput((byte)50).getKata(NyeriTekan));
        LukaOperasi.setDocument(new batasInput((byte)50).getKata(LukaOperasi));
        JejasAbdomen.setDocument(new batasInput((byte)50).getKata(JejasAbdomen));
        Peristaltik.setDocument(new batasInput((byte)50).getKata(Peristaltik));
        BAB.setDocument(new batasInput((byte)50).getKata(BAB));
        KonsistensiBAB.setDocument(new batasInput((byte)50).getKata(KonsistensiBAB));
        Diet.setDocument(new batasInput((byte)50).getKata(Diet));
        PorsiMakan.setDocument(new batasInput((byte)50).getKata(PorsiMakan));
        PergerakanSendi.setDocument(new batasInput((byte)50).getKata(PergerakanSendi));
        KekuatanOtot.setDocument(new batasInput((byte)50).getKata(KekuatanOtot));
        KelainanEkstremitas.setDocument(new batasInput((byte)50).getKata(KelainanEkstremitas));
        KelainanTulangBelakang.setDocument(new batasInput((byte)50).getKata(KelainanTulangBelakang));
        Fraktur.setDocument(new batasInput((byte)50).getKata(Fraktur));
        TraksiSpalkGips.setDocument(new batasInput((byte)50).getKata(TraksiSpalkGips));
        SindromKompartemen.setDocument(new batasInput((byte)50).getKata(SindromKompartemen));
        Kulit.setDocument(new batasInput((byte)50).getKata(Kulit));
        Dekubitus.setDocument(new batasInput((byte)50).getKata(Dekubitus));
        Luka.setDocument(new batasInput((byte)50).getKata(Luka));
        Hipoglikemia.setDocument(new batasInput((byte)100).getKata(Hipoglikemia));
        Hiperglikemia.setDocument(new batasInput((byte)100).getKata(Hiperglikemia));
        KetPsikologis.setDocument(new batasInput((byte)50).getKata(KetPsikologis));
        KetTinggalDengan.setDocument(new batasInput((byte)50).getKata(KetTinggalDengan));
        KetKebutuhanSpiritual.setDocument(new batasInput((byte)100).getKata(KetKebutuhanSpiritual));
        KetNilaiKepercayaan.setDocument(new batasInput((byte)100).getKata(KetNilaiKepercayaan));
        KetKendalaBiaya.setDocument(new batasInput((byte)100).getKata(KetKendalaBiaya));
        PersonalHygiene.setDocument(new batasInput((byte)100).getKata(PersonalHygiene));
        KebutuhanTidur.setDocument(new batasInput((byte)100).getKata(KebutuhanTidur));
        Laboratorium.setDocument(new batasInput((int)500).getKata(Laboratorium));
        Radiologi.setDocument(new batasInput((int)500).getKata(Radiologi));
        KetBicara.setDocument(new batasInput((byte)50).getKata(KetBicara));
        KetPenerjemah.setDocument(new batasInput((byte)30).getKata(KetPenerjemah));
        KetHambatan.setDocument(new batasInput((byte)50).getKata(KetHambatan));
        KetPendidikanPJ.setDocument(new batasInput((byte)50).getKata(KetPendidikanPJ));
        KetInfoLainnya.setDocument(new batasInput((byte)50).getKata(KetInfoLainnya));
        KetDiagnosisKhusus.setDocument(new batasInput((byte)100).getKata(KetDiagnosisKhusus));
        KetDiagnosisKhususMNA.setDocument(new batasInput((byte)100).getKata(KetDiagnosisKhususMNA));
        JamDiberitahukanGizi.setDocument(new batasInput((byte)5).getKata(JamDiberitahukanGizi));
        JamDibacaAhliGizi.setDocument(new batasInput((byte)5).getKata(JamDibacaAhliGizi));
        SkalaNyeri.setDocument(new batasInput((byte)3).getKata(SkalaNyeri));
        LokasiNyeri.setDocument(new batasInput((byte)100).getKata(LokasiNyeri));
        KetPeringanNyeri.setDocument(new batasInput((byte)50).getKata(KetPeringanNyeri));
        Rencana.setDocument(new batasInput((int)1000).getKata(Rencana));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));

        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi5 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#AA0000;}"+
                ".isi6 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#FF0000;}"+
                ".isi7 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#C8C800;}"+
                ".isi8 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#00AA00;}"+
                ".isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML.setDocument(doc);

        try {
            TANGGALMUNDUR=koneksiDB.TANGGALMUNDUR();
        } catch (Exception e) {
            TANGGALMUNDUR="yes";
        }

        ChkAccor.setSelected(false);
        isMenu();
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LoadHTML = new widget.editorpane();
        TanggalRegistrasi = new widget.TextBox();
        WindowURLSertisign = new javax.swing.JDialog();
        internalFrame9 = new widget.InternalFrame();
        jLabel43 = new widget.Label();
        panelisi6 = new widget.panelisi();
        BtnCloseUrl = new widget.Button();
        BtnBukaURL = new widget.Button();
        jLabel44 = new widget.Label();
        URLSertisign = new widget.TextBox();
        BtnDownloadFile = new widget.Button();
        BtnDownloadBukaFile = new widget.Button();
        WindowPhrase = new javax.swing.JDialog();
        internalFrame8 = new widget.InternalFrame();
        jLabel45 = new widget.Label();
        panelisi5 = new widget.panelisi();
        BtnClosePhrase = new widget.Button();
        BtnSimpanTandaTangan = new widget.Button();
        jLabel46 = new widget.Label();
        Phrase = new widget.PasswordBox();
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        label14 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        label11 = new widget.Label();
        jLabel11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        label15 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel105 = new widget.Label();
        CaraMasuk = new widget.ComboBox();
        KetCaraMasuk = new widget.TextBox();
        jLabel107 = new widget.Label();
        Informasi = new widget.ComboBox();
        KetAnamnesis = new widget.TextBox();
        jLabel110 = new widget.Label();
        DiagnosisMedis = new widget.TextBox();
        jLabel111 = new widget.Label();
        jLabel113 = new widget.Label();
        KondisiTiba = new widget.ComboBox();
        KetKondisiTiba = new widget.TextBox();
        jLabel114 = new widget.Label();
        KasusTrauma = new widget.ComboBox();
        KetKasusTrauma = new widget.TextBox();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel115 = new widget.Label();
        jLabel116 = new widget.Label();
        jLabel117 = new widget.Label();
        RpdDiabetes = new widget.ComboBox();
        jLabel118 = new widget.Label();
        RpdHepatitis = new widget.ComboBox();
        RpdStroke = new widget.ComboBox();
        jLabel119 = new widget.Label();
        RpdGinjal = new widget.ComboBox();
        jLabel120 = new widget.Label();
        jLabel121 = new widget.Label();
        RpdHipertensi = new widget.ComboBox();
        jLabel122 = new widget.Label();
        RpdTBC = new widget.ComboBox();
        jLabel123 = new widget.Label();
        RpdJantung = new widget.ComboBox();
        jLabel124 = new widget.Label();
        RpdKeganasan = new widget.ComboBox();
        jLabel125 = new widget.Label();
        RpdLainnya = new widget.TextBox();
        jLabel126 = new widget.Label();
        jLabel127 = new widget.Label();
        PernahDirawat = new widget.ComboBox();
        jLabel128 = new widget.Label();
        DirawatKapan = new widget.TextBox();
        jLabel129 = new widget.Label();
        DirawatDimana = new widget.TextBox();
        jLabel130 = new widget.Label();
        DirawatSakit = new widget.TextBox();
        jLabel131 = new widget.Label();
        RiwayatOperasi = new widget.TextBox();
        jLabel132 = new widget.Label();
        jLabel133 = new widget.Label();
        jLabel134 = new widget.Label();
        ObatSaatIni = new widget.TextBox();
        jLabel135 = new widget.Label();
        KomplementerJamu = new widget.ComboBox();
        jLabel136 = new widget.Label();
        jLabel137 = new widget.Label();
        KomplementerAkupunktur = new widget.ComboBox();
        jLabel138 = new widget.Label();
        KomplementerPijat = new widget.ComboBox();
        jLabel139 = new widget.Label();
        KomplementerLainnya = new widget.TextBox();
        jLabel140 = new widget.Label();
        jLabel141 = new widget.Label();
        Alergi = new widget.TextBox();
        jLabel143 = new widget.Label();
        Merokok = new widget.ComboBox();
        jLabel144 = new widget.Label();
        JumlahRokok = new widget.TextBox();
        jLabel145 = new widget.Label();
        Alkohol = new widget.ComboBox();
        jLabel146 = new widget.Label();
        JumlahAlkohol = new widget.TextBox();
        jLabel147 = new widget.Label();
        ObatTidur = new widget.ComboBox();
        jLabel148 = new widget.Label();
        Olahraga = new widget.ComboBox();
        jLabel150 = new widget.Label();
        RpkAsma = new widget.ComboBox();
        jLabel151 = new widget.Label();
        jLabel152 = new widget.Label();
        RpkHipertensi = new widget.ComboBox();
        jLabel153 = new widget.Label();
        RpkJantung = new widget.ComboBox();
        jLabel154 = new widget.Label();
        RpkDiabetes = new widget.ComboBox();
        jLabel155 = new widget.Label();
        RpkLainnya = new widget.TextBox();
        jLabel157 = new widget.Label();
        KeluhanUtama = new widget.TextBox();
        jLabel158 = new widget.Label();
        jLabel160 = new widget.Label();
        LamaKeluhan = new widget.TextBox();
        jLabel161 = new widget.Label();
        MulaiKeluhan = new widget.TextBox();
        jLabel163 = new widget.Label();
        SifatKeluhan = new widget.TextBox();
        jLabel164 = new widget.Label();
        jLabel165 = new widget.Label();
        PenyertaNyeri = new widget.ComboBox();
        jLabel166 = new widget.Label();
        PenyertaDeformitas = new widget.ComboBox();
        jLabel167 = new widget.Label();
        PenyertaHilangFungsi = new widget.ComboBox();
        jLabel168 = new widget.Label();
        PenyertaKekakuanSendi = new widget.ComboBox();
        PenyertaBengkak = new widget.ComboBox();
        jLabel169 = new widget.Label();
        PenyertaKeterbatasanGerak = new widget.ComboBox();
        jLabel170 = new widget.Label();
        jLabel171 = new widget.Label();
        FaktorPencetus = new widget.ComboBox();
        jLabel172 = new widget.Label();
        KetFaktorPencetus = new widget.TextBox();
        jLabel173 = new widget.Label();
        PerjalananPenyakit = new widget.ComboBox();
        jLabel174 = new widget.Label();
        jLabel175 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        PengobatanDilakukan = new widget.TextArea();
        jLabel177 = new widget.Label();
        Kesadaran = new widget.ComboBox();
        jLabel178 = new widget.Label();
        jLabel179 = new widget.Label();
        GCSE = new widget.TextBox();
        jLabel180 = new widget.Label();
        GCSM = new widget.TextBox();
        jLabel181 = new widget.Label();
        GCSV = new widget.TextBox();
        jLabel182 = new widget.Label();
        TD = new widget.TextBox();
        jLabel183 = new widget.Label();
        jLabel184 = new widget.Label();
        Nadi = new widget.TextBox();
        jLabel185 = new widget.Label();
        jLabel186 = new widget.Label();
        Suhu = new widget.TextBox();
        jLabel187 = new widget.Label();
        jLabel188 = new widget.Label();
        RR = new widget.TextBox();
        jLabel189 = new widget.Label();
        jLabel190 = new widget.Label();
        jLabel191 = new widget.Label();
        SPO2 = new widget.TextBox();
        jLabel192 = new widget.Label();
        jLabel193 = new widget.Label();
        BB = new widget.TextBox();
        jLabel194 = new widget.Label();
        jLabel195 = new widget.Label();
        TB = new widget.TextBox();
        jLabel196 = new widget.Label();
        jLabel197 = new widget.Label();
        LingkarKepala = new widget.TextBox();
        jLabel198 = new widget.Label();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel199 = new widget.Label();
        jLabel201 = new widget.Label();
        Penglihatan = new widget.ComboBox();
        jLabel202 = new widget.Label();
        Penciuman = new widget.ComboBox();
        jLabel203 = new widget.Label();
        Pendengaran = new widget.ComboBox();
        jLabel205 = new widget.Label();
        Kognitif = new widget.ComboBox();
        jLabel206 = new widget.Label();
        AktivitasSehari = new widget.ComboBox();
        jLabel207 = new widget.Label();
        Berjalan = new widget.ComboBox();
        jSeparator7 = new javax.swing.JSeparator();
        jLabel208 = new widget.Label();
        jLabel209 = new widget.Label();
        BentukDada = new widget.ComboBox();
        jLabel211 = new widget.Label();
        jLabel212 = new widget.Label();
        SuaraNapas = new widget.ComboBox();
        jLabel213 = new widget.Label();
        Obstruksi = new widget.ComboBox();
        jLabel214 = new widget.Label();
        JenisNapas = new widget.ComboBox();
        IramaNapas = new widget.ComboBox();
        jLabel216 = new widget.Label();
        jLabel217 = new widget.Label();
        Batuk = new widget.ComboBox();
        jLabel218 = new widget.Label();
        Sekret = new widget.ComboBox();
        jLabel219 = new widget.Label();
        CupingHidung = new widget.ComboBox();
        RetraksiDada = new widget.ComboBox();
        jLabel221 = new widget.Label();
        KetRetraksiDada = new widget.TextBox();
        jLabel223 = new widget.Label();
        AlatBantuNapas = new widget.ComboBox();
        KetAlatBantuNapas = new widget.TextBox();
        jLabel224 = new widget.Label();
        Ventilator = new widget.ComboBox();
        jLabel226 = new widget.Label();
        WSD = new widget.TextBox();
        jLabel227 = new widget.Label();
        jLabel228 = new widget.Label();
        NadiKarotis = new widget.ComboBox();
        jLabel229 = new widget.Label();
        jLabel230 = new widget.Label();
        NadiPerifer = new widget.ComboBox();
        jLabel231 = new widget.Label();
        NyeriDada = new widget.ComboBox();
        jLabel233 = new widget.Label();
        IramaJantung = new widget.ComboBox();
        jLabel234 = new widget.Label();
        BunyiJantung = new widget.ComboBox();
        jLabel235 = new widget.Label();
        CRT = new widget.TextBox();
        jLabel236 = new widget.Label();
        jLabel237 = new widget.Label();
        Akral = new widget.ComboBox();
        jLabel239 = new widget.Label();
        JVP = new widget.TextBox();
        jLabel240 = new widget.Label();
        CVP = new widget.TextBox();
        jLabel242 = new widget.Label();
        InterpretasiEKG = new widget.TextBox();
        jLabel243 = new widget.Label();
        jLabel244 = new widget.Label();
        RefleksFisiologis = new widget.TextBox();
        jLabel245 = new widget.Label();
        jLabel246 = new widget.Label();
        RefleksPatologis = new widget.TextBox();
        jLabel247 = new widget.Label();
        jLabel248 = new widget.Label();
        KeluhanPusing = new widget.TextBox();
        jLabel249 = new widget.Label();
        Pupil = new widget.TextBox();
        jLabel250 = new widget.Label();
        jLabel251 = new widget.Label();
        TandaPTIK = new widget.TextBox();
        jLabel252 = new widget.Label();
        CurigaFrakturCervikal = new widget.TextBox();
        jLabel253 = new widget.Label();
        jLabel254 = new widget.Label();
        TekananIntrakranial = new widget.TextBox();
        jLabel255 = new widget.Label();
        jLabel256 = new widget.Label();
        jLabel257 = new widget.Label();
        KebersihanGenital = new widget.TextBox();
        jLabel258 = new widget.Label();
        KeluhanKencing = new widget.TextBox();
        jLabel259 = new widget.Label();
        jLabel260 = new widget.Label();
        ProduksiUrin = new widget.TextBox();
        jLabel261 = new widget.Label();
        IntakeOral = new widget.TextBox();
        jLabel262 = new widget.Label();
        jLabel263 = new widget.Label();
        IntakeParenteral = new widget.TextBox();
        jLabel264 = new widget.Label();
        jLabel265 = new widget.Label();
        Kateter = new widget.TextBox();
        jLabel266 = new widget.Label();
        jLabel267 = new widget.Label();
        jLabel268 = new widget.Label();
        MukosaMulut = new widget.TextBox();
        jLabel269 = new widget.Label();
        Tenggorokan = new widget.TextBox();
        jLabel270 = new widget.Label();
        Abdomen = new widget.TextBox();
        jLabel271 = new widget.Label();
        jLabel272 = new widget.Label();
        NyeriTekan = new widget.TextBox();
        jLabel273 = new widget.Label();
        LukaOperasi = new widget.TextBox();
        jLabel274 = new widget.Label();
        JejasAbdomen = new widget.TextBox();
        jLabel275 = new widget.Label();
        jLabel276 = new widget.Label();
        Peristaltik = new widget.TextBox();
        jLabel277 = new widget.Label();
        BAB = new widget.TextBox();
        jLabel278 = new widget.Label();
        KonsistensiBAB = new widget.TextBox();
        jLabel279 = new widget.Label();
        jLabel280 = new widget.Label();
        Diet = new widget.TextBox();
        jLabel281 = new widget.Label();
        PorsiMakan = new widget.TextBox();
        jLabel282 = new widget.Label();
        jLabel283 = new widget.Label();
        jLabel284 = new widget.Label();
        PergerakanSendi = new widget.TextBox();
        jLabel285 = new widget.Label();
        KekuatanOtot = new widget.TextBox();
        jLabel286 = new widget.Label();
        KelainanEkstremitas = new widget.TextBox();
        jLabel287 = new widget.Label();
        KelainanTulangBelakang = new widget.TextBox();
        jLabel288 = new widget.Label();
        jLabel289 = new widget.Label();
        Fraktur = new widget.TextBox();
        jLabel290 = new widget.Label();
        TraksiSpalkGips = new widget.TextBox();
        jLabel291 = new widget.Label();
        SindromKompartemen = new widget.TextBox();
        jLabel292 = new widget.Label();
        jLabel293 = new widget.Label();
        Kulit = new widget.TextBox();
        jLabel294 = new widget.Label();
        Dekubitus = new widget.TextBox();
        jLabel295 = new widget.Label();
        Luka = new widget.TextBox();
        jLabel296 = new widget.Label();
        jLabel297 = new widget.Label();
        jLabel298 = new widget.Label();
        Hipoglikemia = new widget.TextBox();
        jLabel299 = new widget.Label();
        jLabel300 = new widget.Label();
        Hiperglikemia = new widget.TextBox();
        jSeparator8 = new javax.swing.JSeparator();
        jLabel301 = new widget.Label();
        jLabel303 = new widget.Label();
        StatusPsikologis = new widget.ComboBox();
        KetPsikologis = new widget.TextBox();
        jLabel304 = new widget.Label();
        HubunganKeluarga = new widget.ComboBox();
        jLabel306 = new widget.Label();
        TinggalDengan = new widget.ComboBox();
        KetTinggalDengan = new widget.TextBox();
        jLabel307 = new widget.Label();
        Agama = new widget.TextBox();
        jLabel309 = new widget.Label();
        KebutuhanSpiritual = new widget.ComboBox();
        KetKebutuhanSpiritual = new widget.TextBox();
        jLabel311 = new widget.Label();
        NilaiKepercayaan = new widget.ComboBox();
        KetNilaiKepercayaan = new widget.TextBox();
        jLabel313 = new widget.Label();
        Pekerjaan = new widget.TextBox();
        jLabel314 = new widget.Label();
        CaraBayar = new widget.TextBox();
        KendalaBiaya = new widget.ComboBox();
        jLabel315 = new widget.Label();
        KetKendalaBiaya = new widget.TextBox();
        jLabel317 = new widget.Label();
        PersonalHygiene = new widget.TextBox();
        KebutuhanTidur = new widget.TextBox();
        jLabel318 = new widget.Label();
        jSeparator9 = new javax.swing.JSeparator();
        jLabel319 = new widget.Label();
        jLabel320 = new widget.Label();
        jLabel321 = new widget.Label();
        scrollPane2 = new widget.ScrollPane();
        Laboratorium = new widget.TextArea();
        jLabel323 = new widget.Label();
        jLabel322 = new widget.Label();
        scrollPane3 = new widget.ScrollPane();
        Radiologi = new widget.TextArea();
        jSeparator10 = new javax.swing.JSeparator();
        jLabel324 = new widget.Label();
        jLabel325 = new widget.Label();
        jLabel326 = new widget.Label();
        Bicara = new widget.ComboBox();
        KetBicara = new widget.TextBox();
        jLabel327 = new widget.Label();
        Bahasa = new widget.TextBox();
        BahasaAktif = new widget.ComboBox();
        jLabel328 = new widget.Label();
        jLabel329 = new widget.Label();
        Penerjemah = new widget.ComboBox();
        KetPenerjemah = new widget.TextBox();
        jLabel330 = new widget.Label();
        BahasaIsyarat = new widget.ComboBox();
        jLabel331 = new widget.Label();
        jLabel332 = new widget.Label();
        HambatanBahasa = new widget.ComboBox();
        jLabel333 = new widget.Label();
        HambatanCemas = new widget.ComboBox();
        jLabel334 = new widget.Label();
        HambatanKognitif = new widget.ComboBox();
        jLabel335 = new widget.Label();
        HambatanPendengaran = new widget.ComboBox();
        jLabel336 = new widget.Label();
        HambatanPenglihatan = new widget.ComboBox();
        jLabel337 = new widget.Label();
        HambatanEmosi = new widget.ComboBox();
        jLabel338 = new widget.Label();
        HambatanHilangMemori = new widget.ComboBox();
        jLabel339 = new widget.Label();
        HambatanMotivasiBuruk = new widget.ComboBox();
        jLabel340 = new widget.Label();
        HambatanKesulitanBicara = new widget.ComboBox();
        jLabel341 = new widget.Label();
        HambatanKeterbatasanFisik = new widget.ComboBox();
        jLabel342 = new widget.Label();
        HambatanButaHuruf = new widget.ComboBox();
        jLabel343 = new widget.Label();
        HambatanBudaya = new widget.ComboBox();
        jLabel344 = new widget.Label();
        KetHambatan = new widget.TextBox();
        jLabel345 = new widget.Label();
        BelajarMenulis = new widget.ComboBox();
        jLabel346 = new widget.Label();
        jLabel347 = new widget.Label();
        BelajarDiskusi = new widget.ComboBox();
        jLabel348 = new widget.Label();
        BelajarMendengar = new widget.ComboBox();
        BelajarDemonstrasi = new widget.ComboBox();
        jLabel349 = new widget.Label();
        jLabel350 = new widget.Label();
        BelajarMembaca = new widget.ComboBox();
        jLabel351 = new widget.Label();
        BelajarAudioVisual = new widget.ComboBox();
        jLabel353 = new widget.Label();
        PendidikanPJ = new widget.ComboBox();
        KetPendidikanPJ = new widget.TextBox();
        jLabel355 = new widget.Label();
        jLabel900 = new widget.Label();
        InfoProsesPenyakit = new widget.ComboBox();
        jLabel356 = new widget.Label();
        InfoTerapiObat = new widget.ComboBox();
        jLabel357 = new widget.Label();
        KetInfoLainnya = new widget.TextBox();
        jSeparator11 = new javax.swing.JSeparator();
        jLabel358 = new widget.Label();
        jLabel363 = new widget.Label();
        jLabel364 = new widget.Label();
        SkalaMorse1 = new widget.ComboBox();
        jLabel365 = new widget.Label();
        NilaiMorse1 = new widget.TextBox();
        jLabel366 = new widget.Label();
        jLabel367 = new widget.Label();
        SkalaMorse2 = new widget.ComboBox();
        jLabel368 = new widget.Label();
        NilaiMorse2 = new widget.TextBox();
        jLabel369 = new widget.Label();
        jLabel370 = new widget.Label();
        SkalaMorse3 = new widget.ComboBox();
        jLabel371 = new widget.Label();
        NilaiMorse3 = new widget.TextBox();
        jLabel372 = new widget.Label();
        jLabel373 = new widget.Label();
        SkalaMorse4 = new widget.ComboBox();
        jLabel374 = new widget.Label();
        NilaiMorse4 = new widget.TextBox();
        jLabel375 = new widget.Label();
        jLabel376 = new widget.Label();
        SkalaMorse5 = new widget.ComboBox();
        jLabel377 = new widget.Label();
        NilaiMorse5 = new widget.TextBox();
        jLabel378 = new widget.Label();
        jLabel379 = new widget.Label();
        SkalaMorse6 = new widget.ComboBox();
        jLabel380 = new widget.Label();
        NilaiMorse6 = new widget.TextBox();
        jLabel381 = new widget.Label();
        TotalMorse = new widget.TextBox();
        KategoriMorse = new widget.Label();
        jSeparator14 = new javax.swing.JSeparator();
        jLabel903 = new widget.Label();
        TabSkriningGizi = new widget.TabPane();
        PanelMST = new widget.PanelBiasa();
        jLabel386 = new widget.Label();
        SkalaMST1 = new widget.ComboBox();
        jLabel387 = new widget.Label();
        NilaiMST1 = new widget.TextBox();
        jLabel389 = new widget.Label();
        SkalaMST2 = new widget.ComboBox();
        jLabel390 = new widget.Label();
        NilaiMST2 = new widget.TextBox();
        jLabel392 = new widget.Label();
        TotalMST = new widget.TextBox();
        KategoriMST = new widget.Label();
        jLabel394 = new widget.Label();
        jLabel395 = new widget.Label();
        DiagnosisKhusus = new widget.ComboBox();
        KetDiagnosisKhusus = new widget.TextBox();
        ScrollMNA = new widget.ScrollPane();
        PanelMNA = new widget.PanelBiasa();
        jLabel398 = new widget.Label();
        jLabel399 = new widget.Label();
        jLabel401 = new widget.Label();
        jLabel402 = new widget.Label();
        jLabel404 = new widget.Label();
        jLabel405 = new widget.Label();
        jLabel407 = new widget.Label();
        jLabel408 = new widget.Label();
        jLabel410 = new widget.Label();
        jLabel411 = new widget.Label();
        jLabel413 = new widget.Label();
        jLabel414 = new widget.Label();
        jLabel416 = new widget.Label();
        SkalaMNA1 = new widget.ComboBox();
        SkalaMNA2 = new widget.ComboBox();
        SkalaMNA3 = new widget.ComboBox();
        SkalaMNA4 = new widget.ComboBox();
        SkalaMNA5 = new widget.ComboBox();
        SkalaMNA6 = new widget.ComboBox();
        NilaiMNA1 = new widget.TextBox();
        NilaiMNA2 = new widget.TextBox();
        NilaiMNA3 = new widget.TextBox();
        NilaiMNA4 = new widget.TextBox();
        NilaiMNA5 = new widget.TextBox();
        NilaiMNA6 = new widget.TextBox();
        TotalMNA = new widget.TextBox();
        KategoriMNA = new widget.Label();
        jLabel901 = new widget.Label();
        jLabel902 = new widget.Label();
        DiagnosisKhususMNA = new widget.ComboBox();
        KetDiagnosisKhususMNA = new widget.TextBox();
        jLabel419 = new widget.Label();
        jLabel418 = new widget.Label();
        DiberitahukanGizi = new widget.ComboBox();
        jLabel420 = new widget.Label();
        JamDiberitahukanGizi = new widget.TextBox();
        jLabel422 = new widget.Label();
        DibacaAhliGizi = new widget.ComboBox();
        jLabel423 = new widget.Label();
        JamDibacaAhliGizi = new widget.TextBox();
        jSeparator12 = new javax.swing.JSeparator();
        jLabel424 = new widget.Label();
        jSeparator15 = new javax.swing.JSeparator();
        PanelWall = new usu.widget.glass.PanelGlass();
        jLabel426 = new widget.Label();
        KeluhanNyeri = new widget.ComboBox();
        jLabel427 = new widget.Label();
        AlatUkurNyeri = new widget.ComboBox();
        jLabel428 = new widget.Label();
        SkalaNyeri = new widget.TextBox();
        KategoriNyeri = new widget.ComboBox();
        jLabel429 = new widget.Label();
        jLabel431 = new widget.Label();
        LokasiNyeri = new widget.TextBox();
        jLabel432 = new widget.Label();
        NyeriBerpindah = new widget.ComboBox();
        jLabel434 = new widget.Label();
        LamaNyeri = new widget.ComboBox();
        jLabel435 = new widget.Label();
        FrekuensiNyeri = new widget.ComboBox();
        jLabel436 = new widget.Label();
        DurasiNyeri = new widget.ComboBox();
        jLabel437 = new widget.Label();
        jLabel438 = new widget.Label();
        RasaNyeriTajam = new widget.ComboBox();
        jLabel439 = new widget.Label();
        RasaNyeriTumpul = new widget.ComboBox();
        jLabel440 = new widget.Label();
        RasaNyeriDitarik = new widget.ComboBox();
        jLabel441 = new widget.Label();
        RasaNyeriDitusuk = new widget.ComboBox();
        jLabel442 = new widget.Label();
        RasaNyeriDipukul = new widget.ComboBox();
        jLabel443 = new widget.Label();
        RasaNyeriDibakar = new widget.ComboBox();
        jLabel444 = new widget.Label();
        RasaNyeriBerdenyut = new widget.ComboBox();
        jLabel445 = new widget.Label();
        RasaNyeriDitikam = new widget.ComboBox();
        jLabel446 = new widget.Label();
        RasaNyeriKram = new widget.ComboBox();
        jLabel447 = new widget.Label();
        jLabel448 = new widget.Label();
        PeringanNyeriKompres = new widget.ComboBox();
        jLabel449 = new widget.Label();
        PeringanNyeriAktivitas = new widget.ComboBox();
        jLabel466 = new widget.Label();
        PeringanNyeriMinumObat = new widget.ComboBox();
        jLabel450 = new widget.Label();
        jLabel451 = new widget.Label();
        PeringanNyeriPosisi = new widget.ComboBox();
        jLabel452 = new widget.Label();
        KetPeringanNyeri = new widget.TextBox();
        jSeparator13 = new javax.swing.JSeparator();
        Scroll8 = new widget.ScrollPane();
        tbMasalahKeperawatan = new widget.Table();
        BtnTambahMasalah = new widget.Button();
        BtnAllMasalah = new widget.Button();
        BtnCariMasalah = new widget.Button();
        TCariMasalah = new widget.TextBox();
        label12 = new widget.Label();
        TabRencanaKeperawatan = new widget.TabPane();
        panelBiasa1 = new widget.PanelBiasa();
        Scroll9 = new widget.ScrollPane();
        tbRencanaKeperawatan = new widget.Table();
        scrollPane5 = new widget.ScrollPane();
        Rencana = new widget.TextArea();
        label13 = new widget.Label();
        TCariRencana = new widget.TextBox();
        BtnCariRencana = new widget.Button();
        BtnAllRencana = new widget.Button();
        BtnTambahRencana = new widget.Button();
        jLabel112 = new widget.Label();
        jLabel454 = new widget.Label();
        jLabel455 = new widget.Label();
        jLabel142 = new widget.Label();
        jLabel149 = new widget.Label();
        jLabel159 = new widget.Label();
        jLabel162 = new widget.Label();
        jLabel456 = new widget.Label();
        jLabel457 = new widget.Label();
        jLabel458 = new widget.Label();
        jLabel459 = new widget.Label();
        jLabel460 = new widget.Label();
        jLabel461 = new widget.Label();
        jLabel462 = new widget.Label();
        jLabel463 = new widget.Label();
        jLabel464 = new widget.Label();
        jLabel465 = new widget.Label();
        jLabel210 = new widget.Label();
        jLabel215 = new widget.Label();
        jLabel220 = new widget.Label();
        jLabel222 = new widget.Label();
        jLabel232 = new widget.Label();
        jLabel359 = new widget.Label();
        jLabel360 = new widget.Label();
        jLabel302 = new widget.Label();
        jLabel305 = new widget.Label();
        jLabel308 = new widget.Label();
        jLabel310 = new widget.Label();
        jLabel312 = new widget.Label();
        jLabel467 = new widget.Label();
        jLabel430 = new widget.Label();
        jLabel433 = new widget.Label();
        jLabel468 = new widget.Label();
        jLabel469 = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormMenu = new widget.PanelBiasa();
        jLabel34 = new widget.Label();
        TNoRM1 = new widget.TextBox();
        TPasien1 = new widget.TextBox();
        BtnPrint1 = new widget.Button();
        FormMasalahRencana = new widget.PanelBiasa();
        Scroll7 = new widget.ScrollPane();
        tbMasalahDetailMasalah = new widget.Table();
        Scroll10 = new widget.ScrollPane();
        tbRencanaDetail = new widget.Table();
        scrollPane6 = new widget.ScrollPane();
        DetailRencana = new widget.TextArea();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        TanggalRegistrasi.setHighlighter(null);
        TanggalRegistrasi.setName("TanggalRegistrasi"); // NOI18N

        WindowURLSertisign.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowURLSertisign.setModal(true);
        WindowURLSertisign.setName("WindowURLSertisign"); // NOI18N
        WindowURLSertisign.setUndecorated(true);
        WindowURLSertisign.setResizable(false);

        internalFrame9.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ URL File Hasil Tanda Tangan Sertisign ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame9.setName("internalFrame9"); // NOI18N
        internalFrame9.setLayout(new java.awt.BorderLayout());

        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel43.setText("%");
        jLabel43.setName("jLabel43"); // NOI18N
        internalFrame9.add(jLabel43, java.awt.BorderLayout.CENTER);

        panelisi6.setName("panelisi6"); // NOI18N
        panelisi6.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi6.setLayout(null);

        BtnCloseUrl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseUrl.setMnemonic('T');
        BtnCloseUrl.setText("Tutup");
        BtnCloseUrl.setToolTipText("Alt+T");
        BtnCloseUrl.setName("BtnCloseUrl"); // NOI18N
        BtnCloseUrl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseUrlActionPerformed(evt);
            }
        });
        panelisi6.add(BtnCloseUrl);
        BtnCloseUrl.setBounds(450, 40, 100, 30);

        BtnBukaURL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnBukaURL.setMnemonic('B');
        BtnBukaURL.setText("Buka URL");
        BtnBukaURL.setToolTipText("Alt+B");
        BtnBukaURL.setName("BtnBukaURL"); // NOI18N
        BtnBukaURL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBukaURLActionPerformed(evt);
            }
        });
        panelisi6.add(BtnBukaURL);
        BtnBukaURL.setBounds(10, 40, 105, 30);

        jLabel44.setText("URL :");
        jLabel44.setName("jLabel44"); // NOI18N
        panelisi6.add(jLabel44);
        jLabel44.setBounds(0, 10, 40, 23);

        URLSertisign.setEditable(false);
        URLSertisign.setHighlighter(null);
        URLSertisign.setName("URLSertisign"); // NOI18N
        panelisi6.add(URLSertisign);
        URLSertisign.setBounds(44, 10, 505, 23);

        BtnDownloadFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnDownloadFile.setMnemonic('D');
        BtnDownloadFile.setText("Download File");
        BtnDownloadFile.setToolTipText("Alt+D");
        BtnDownloadFile.setName("BtnDownloadFile"); // NOI18N
        BtnDownloadFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDownloadFileActionPerformed(evt);
            }
        });
        panelisi6.add(BtnDownloadFile);
        BtnDownloadFile.setBounds(125, 40, 130, 30);

        BtnDownloadBukaFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/preview-16x16.png"))); // NOI18N
        BtnDownloadBukaFile.setMnemonic('F');
        BtnDownloadBukaFile.setText("Download & Buka File");
        BtnDownloadBukaFile.setToolTipText("Alt+F");
        BtnDownloadBukaFile.setName("BtnDownloadBukaFile"); // NOI18N
        BtnDownloadBukaFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDownloadBukaFileActionPerformed(evt);
            }
        });
        panelisi6.add(BtnDownloadBukaFile);
        BtnDownloadBukaFile.setBounds(265, 40, 175, 30);

        internalFrame9.add(panelisi6, java.awt.BorderLayout.CENTER);

        WindowURLSertisign.getContentPane().add(internalFrame9, java.awt.BorderLayout.CENTER);

        WindowPhrase.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowPhrase.setModal(true);
        WindowPhrase.setName("WindowPhrase"); // NOI18N
        WindowPhrase.setUndecorated(true);
        WindowPhrase.setResizable(false);

        internalFrame8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ E-Sign / Tanda Tangan Elektronik ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame8.setName("internalFrame8"); // NOI18N
        internalFrame8.setLayout(new java.awt.BorderLayout());

        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel45.setText("%");
        jLabel45.setName("jLabel45"); // NOI18N
        internalFrame8.add(jLabel45, java.awt.BorderLayout.CENTER);

        panelisi5.setName("panelisi5"); // NOI18N
        panelisi5.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi5.setLayout(null);

        BtnClosePhrase.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnClosePhrase.setMnemonic('U');
        BtnClosePhrase.setText("Batal");
        BtnClosePhrase.setToolTipText("Alt+U");
        BtnClosePhrase.setName("BtnClosePhrase"); // NOI18N
        BtnClosePhrase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnClosePhraseActionPerformed(evt);
            }
        });
        panelisi5.add(BtnClosePhrase);
        BtnClosePhrase.setBounds(200, 40, 100, 30);

        BtnSimpanTandaTangan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanTandaTangan.setMnemonic('S');
        BtnSimpanTandaTangan.setText("Simpan");
        BtnSimpanTandaTangan.setToolTipText("Alt+S");
        BtnSimpanTandaTangan.setName("BtnSimpanTandaTangan"); // NOI18N
        BtnSimpanTandaTangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanTandaTanganActionPerformed(evt);
            }
        });
        panelisi5.add(BtnSimpanTandaTangan);
        BtnSimpanTandaTangan.setBounds(10, 40, 100, 30);

        jLabel46.setText("Masukkan Passphrase :");
        jLabel46.setName("jLabel46"); // NOI18N
        panelisi5.add(jLabel46);
        jLabel46.setBounds(0, 10, 130, 23);

        Phrase.setForeground(new java.awt.Color(0, 0, 0));
        Phrase.setName("Phrase"); // NOI18N
        Phrase.setOpaque(true);
        panelisi5.add(Phrase);
        Phrase.setBounds(134, 10, 160, 23);

        internalFrame8.add(panelisi5, java.awt.BorderLayout.CENTER);

        WindowPhrase.getContentPane().add(internalFrame8, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pengkajian Awal Keperawatan Intensif Dewasa (HCU/ICU) ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnPrint);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnAll);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnKeluar);

        internalFrame1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(870, 3243));
        FormInput.setLayout(null);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TPasienActionPerformed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(309, 10, 260, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(207, 10, 100, 23);

        label14.setText("Petugas :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 40, 70, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugasKeyPressed(evt);
            }
        });
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(74, 40, 110, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(186, 40, 210, 23);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('2');
        BtnPetugas.setToolTipText("Alt+2");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        BtnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugas);
        BtnPetugas.setBounds(398, 40, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(580, 10, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(644, 10, 80, 23);

        Jk.setEditable(false);
        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(774, 10, 80, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(0, 70, 70, 23);

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(740, 10, 30, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "27-12-2026 14:05:05" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(74, 70, 140, 23);

        label15.setText("DPJP :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(438, 40, 60, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDokter);
        KdDokter.setBounds(502, 40, 110, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(614, 40, 210, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('3');
        BtnDokter.setToolTipText("Alt+3");
        BtnDokter.setName("BtnDokter"); // NOI18N
        BtnDokter.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokterActionPerformed(evt);
            }
        });
        BtnDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDokterKeyPressed(evt);
            }
        });
        FormInput.add(BtnDokter);
        BtnDokter.setBounds(826, 40, 28, 23);

        jLabel105.setText("Cara Masuk :");
        jLabel105.setName("jLabel105"); // NOI18N
        FormInput.add(jLabel105);
        jLabel105.setBounds(550, 70, 80, 23);

        CaraMasuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "IGD", "IRJ", "Lainnya" }));
        CaraMasuk.setName("CaraMasuk"); // NOI18N
        CaraMasuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CaraMasukKeyPressed(evt);
            }
        });
        FormInput.add(CaraMasuk);
        CaraMasuk.setBounds(634, 70, 77, 23);

        KetCaraMasuk.setFocusTraversalPolicyProvider(true);
        KetCaraMasuk.setName("KetCaraMasuk"); // NOI18N
        KetCaraMasuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetCaraMasukKeyPressed(evt);
            }
        });
        FormInput.add(KetCaraMasuk);
        KetCaraMasuk.setBounds(714, 70, 140, 23);

        jLabel107.setText("Anamnesis :");
        jLabel107.setName("jLabel107"); // NOI18N
        FormInput.add(jLabel107);
        jLabel107.setBounds(220, 70, 70, 23);

        Informasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Autoanamnesis", "Alloanamnesis" }));
        Informasi.setName("Informasi"); // NOI18N
        Informasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InformasiKeyPressed(evt);
            }
        });
        FormInput.add(Informasi);
        Informasi.setBounds(294, 70, 115, 23);

        KetAnamnesis.setFocusTraversalPolicyProvider(true);
        KetAnamnesis.setName("KetAnamnesis"); // NOI18N
        KetAnamnesis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetAnamnesisKeyPressed(evt);
            }
        });
        FormInput.add(KetAnamnesis);
        KetAnamnesis.setBounds(412, 70, 140, 23);

        jLabel110.setText(":");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(0, 150, 129, 23);

        DiagnosisMedis.setFocusTraversalPolicyProvider(true);
        DiagnosisMedis.setName("DiagnosisMedis"); // NOI18N
        DiagnosisMedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisMedisKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosisMedis);
        DiagnosisMedis.setBounds(133, 150, 721, 23);

        jLabel111.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel111.setText("Diagnosis Medis");
        jLabel111.setName("jLabel111"); // NOI18N
        FormInput.add(jLabel111);
        jLabel111.setBounds(44, 150, 90, 23);

        jLabel113.setText("Saat Tiba :");
        jLabel113.setName("jLabel113"); // NOI18N
        FormInput.add(jLabel113);
        jLabel113.setBounds(0, 100, 70, 23);

        KondisiTiba.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Jalan", "Dipapah", "Kursi Roda", "Tempat Tidur", "Lainnya" }));
        KondisiTiba.setName("KondisiTiba"); // NOI18N
        KondisiTiba.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KondisiTibaKeyPressed(evt);
            }
        });
        FormInput.add(KondisiTiba);
        KondisiTiba.setBounds(74, 100, 105, 23);

        KetKondisiTiba.setFocusTraversalPolicyProvider(true);
        KetKondisiTiba.setName("KetKondisiTiba"); // NOI18N
        KetKondisiTiba.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKondisiTibaKeyPressed(evt);
            }
        });
        FormInput.add(KetKondisiTiba);
        KetKondisiTiba.setBounds(182, 100, 210, 23);

        jLabel114.setText("Macam Kasus :");
        jLabel114.setName("jLabel114"); // NOI18N
        FormInput.add(jLabel114);
        jLabel114.setBounds(396, 100, 100, 23);

        KasusTrauma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Non Trauma", "KLL", "KDRT", "Kecelakaan Kerja", "Child Abuse", "Lainnya" }));
        KasusTrauma.setName("KasusTrauma"); // NOI18N
        KasusTrauma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KasusTraumaKeyPressed(evt);
            }
        });
        FormInput.add(KasusTrauma);
        KasusTrauma.setBounds(500, 100, 125, 23);

        KetKasusTrauma.setFocusTraversalPolicyProvider(true);
        KetKasusTrauma.setName("KetKasusTrauma"); // NOI18N
        KetKasusTrauma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKasusTraumaKeyPressed(evt);
            }
        });
        FormInput.add(KetKasusTrauma);
        KetKasusTrauma.setBounds(628, 100, 226, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 130, 880, 1);

        jLabel115.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel115.setText("I. RIWAYAT KESEHATAN");
        jLabel115.setName("jLabel115"); // NOI18N
        FormInput.add(jLabel115);
        jLabel115.setBounds(10, 130, 380, 23);

        jLabel116.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel116.setText("Riwayat Penyakit Dahulu :");
        jLabel116.setName("jLabel116"); // NOI18N
        FormInput.add(jLabel116);
        jLabel116.setBounds(44, 180, 400, 23);

        jLabel117.setText("Diabetes Melitus :");
        jLabel117.setName("jLabel117"); // NOI18N
        FormInput.add(jLabel117);
        jLabel117.setBounds(387, 200, 100, 23);

        RpdDiabetes.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdDiabetes.setName("RpdDiabetes"); // NOI18N
        RpdDiabetes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdDiabetesKeyPressed(evt);
            }
        });
        FormInput.add(RpdDiabetes);
        RpdDiabetes.setBounds(491, 200, 70, 23);

        jLabel118.setText("Hepatitis :");
        jLabel118.setName("jLabel118"); // NOI18N
        FormInput.add(jLabel118);
        jLabel118.setBounds(212, 200, 80, 23);

        RpdHepatitis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdHepatitis.setName("RpdHepatitis"); // NOI18N
        RpdHepatitis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdHepatitisKeyPressed(evt);
            }
        });
        FormInput.add(RpdHepatitis);
        RpdHepatitis.setBounds(296, 200, 70, 23);

        RpdStroke.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdStroke.setName("RpdStroke"); // NOI18N
        RpdStroke.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdStrokeKeyPressed(evt);
            }
        });
        FormInput.add(RpdStroke);
        RpdStroke.setBounds(141, 230, 70, 23);

        jLabel119.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel119.setText("Stroke");
        jLabel119.setName("jLabel119"); // NOI18N
        FormInput.add(jLabel119);
        jLabel119.setBounds(99, 230, 50, 23);

        RpdGinjal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdGinjal.setName("RpdGinjal"); // NOI18N
        RpdGinjal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdGinjalKeyPressed(evt);
            }
        });
        FormInput.add(RpdGinjal);
        RpdGinjal.setBounds(138, 200, 70, 23);

        jLabel120.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel120.setText("Ginjal");
        jLabel120.setName("jLabel120"); // NOI18N
        FormInput.add(jLabel120);
        jLabel120.setBounds(99, 200, 80, 23);

        jLabel121.setText("Hipertensi :");
        jLabel121.setName("jLabel121"); // NOI18N
        FormInput.add(jLabel121);
        jLabel121.setBounds(560, 200, 90, 23);

        RpdHipertensi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdHipertensi.setName("RpdHipertensi"); // NOI18N
        RpdHipertensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdHipertensiKeyPressed(evt);
            }
        });
        FormInput.add(RpdHipertensi);
        RpdHipertensi.setBounds(654, 200, 70, 23);

        jLabel122.setText("TBC :");
        jLabel122.setName("jLabel122"); // NOI18N
        FormInput.add(jLabel122);
        jLabel122.setBounds(730, 200, 50, 23);

        RpdTBC.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdTBC.setName("RpdTBC"); // NOI18N
        RpdTBC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdTBCKeyPressed(evt);
            }
        });
        FormInput.add(RpdTBC);
        RpdTBC.setBounds(784, 200, 70, 23);

        jLabel123.setText("Jantung :");
        jLabel123.setName("jLabel123"); // NOI18N
        FormInput.add(jLabel123);
        jLabel123.setBounds(229, 230, 60, 23);

        RpdJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdJantung.setName("RpdJantung"); // NOI18N
        RpdJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdJantungKeyPressed(evt);
            }
        });
        FormInput.add(RpdJantung);
        RpdJantung.setBounds(293, 230, 70, 23);

        jLabel124.setText("Keganasan :");
        jLabel124.setName("jLabel124"); // NOI18N
        FormInput.add(jLabel124);
        jLabel124.setBounds(384, 230, 70, 23);

        RpdKeganasan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdKeganasan.setName("RpdKeganasan"); // NOI18N
        RpdKeganasan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdKeganasanKeyPressed(evt);
            }
        });
        FormInput.add(RpdKeganasan);
        RpdKeganasan.setBounds(458, 230, 70, 23);

        jLabel125.setText("Lain-lain :");
        jLabel125.setName("jLabel125"); // NOI18N
        FormInput.add(jLabel125);
        jLabel125.setBounds(540, 230, 70, 23);

        RpdLainnya.setFocusTraversalPolicyProvider(true);
        RpdLainnya.setName("RpdLainnya"); // NOI18N
        RpdLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(RpdLainnya);
        RpdLainnya.setBounds(614, 230, 240, 23);

        jLabel126.setText("?");
        jLabel126.setName("jLabel126"); // NOI18N
        FormInput.add(jLabel126);
        jLabel126.setBounds(0, 260, 127, 23);

        jLabel127.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel127.setText("Pernah Dirawat");
        jLabel127.setName("jLabel127"); // NOI18N
        FormInput.add(jLabel127);
        jLabel127.setBounds(44, 260, 100, 23);

        PernahDirawat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PernahDirawat.setName("PernahDirawat"); // NOI18N
        PernahDirawat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PernahDirawatKeyPressed(evt);
            }
        });
        FormInput.add(PernahDirawat);
        PernahDirawat.setBounds(131, 260, 70, 23);

        jLabel128.setText("Kapan ?");
        jLabel128.setName("jLabel128"); // NOI18N
        FormInput.add(jLabel128);
        jLabel128.setBounds(210, 260, 46, 23);

        DirawatKapan.setFocusTraversalPolicyProvider(true);
        DirawatKapan.setName("DirawatKapan"); // NOI18N
        DirawatKapan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DirawatKapanKeyPressed(evt);
            }
        });
        FormInput.add(DirawatKapan);
        DirawatKapan.setBounds(260, 260, 120, 23);

        jLabel129.setText("Dimana ?");
        jLabel129.setName("jLabel129"); // NOI18N
        FormInput.add(jLabel129);
        jLabel129.setBounds(390, 260, 52, 23);

        DirawatDimana.setFocusTraversalPolicyProvider(true);
        DirawatDimana.setName("DirawatDimana"); // NOI18N
        DirawatDimana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DirawatDimanaKeyPressed(evt);
            }
        });
        FormInput.add(DirawatDimana);
        DirawatDimana.setBounds(446, 260, 170, 23);

        jLabel130.setText("Sakit Apa ?");
        jLabel130.setName("jLabel130"); // NOI18N
        FormInput.add(jLabel130);
        jLabel130.setBounds(625, 260, 61, 23);

        DirawatSakit.setFocusTraversalPolicyProvider(true);
        DirawatSakit.setName("DirawatSakit"); // NOI18N
        DirawatSakit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DirawatSakitKeyPressed(evt);
            }
        });
        FormInput.add(DirawatSakit);
        DirawatSakit.setBounds(690, 260, 164, 23);

        jLabel131.setText(":");
        jLabel131.setName("jLabel131"); // NOI18N
        FormInput.add(jLabel131);
        jLabel131.setBounds(0, 290, 131, 23);

        RiwayatOperasi.setFocusTraversalPolicyProvider(true);
        RiwayatOperasi.setName("RiwayatOperasi"); // NOI18N
        RiwayatOperasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatOperasiKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatOperasi);
        RiwayatOperasi.setBounds(135, 290, 719, 23);

        jLabel132.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel132.setText("Riwayat Operasi");
        jLabel132.setName("jLabel132"); // NOI18N
        FormInput.add(jLabel132);
        jLabel132.setBounds(44, 290, 100, 23);

        jLabel133.setText(":");
        jLabel133.setName("jLabel133"); // NOI18N
        FormInput.add(jLabel133);
        jLabel133.setBounds(0, 320, 197, 23);

        jLabel134.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel134.setText("Obat Yang Saat Ini Digunakan");
        jLabel134.setName("jLabel134"); // NOI18N
        FormInput.add(jLabel134);
        jLabel134.setBounds(44, 320, 160, 23);

        ObatSaatIni.setFocusTraversalPolicyProvider(true);
        ObatSaatIni.setName("ObatSaatIni"); // NOI18N
        ObatSaatIni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ObatSaatIniKeyPressed(evt);
            }
        });
        FormInput.add(ObatSaatIni);
        ObatSaatIni.setBounds(201, 320, 653, 23);

        jLabel135.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel135.setText("Terapi Komplementer :");
        jLabel135.setName("jLabel135"); // NOI18N
        FormInput.add(jLabel135);
        jLabel135.setBounds(44, 350, 130, 23);

        KomplementerJamu.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KomplementerJamu.setName("KomplementerJamu"); // NOI18N
        KomplementerJamu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KomplementerJamuKeyPressed(evt);
            }
        });
        FormInput.add(KomplementerJamu);
        KomplementerJamu.setBounds(172, 370, 70, 23);

        jLabel136.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel136.setText("Jamu/Herbal");
        jLabel136.setName("jLabel136"); // NOI18N
        FormInput.add(jLabel136);
        jLabel136.setBounds(99, 370, 80, 23);

        jLabel137.setText("Akupunktur :");
        jLabel137.setName("jLabel137"); // NOI18N
        FormInput.add(jLabel137);
        jLabel137.setBounds(256, 370, 80, 23);

        KomplementerAkupunktur.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KomplementerAkupunktur.setName("KomplementerAkupunktur"); // NOI18N
        KomplementerAkupunktur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KomplementerAkupunkturKeyPressed(evt);
            }
        });
        FormInput.add(KomplementerAkupunktur);
        KomplementerAkupunktur.setBounds(340, 370, 70, 23);

        jLabel138.setText("Pijat/Massage :");
        jLabel138.setName("jLabel138"); // NOI18N
        FormInput.add(jLabel138);
        jLabel138.setBounds(428, 370, 90, 23);

        KomplementerPijat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KomplementerPijat.setName("KomplementerPijat"); // NOI18N
        KomplementerPijat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KomplementerPijatKeyPressed(evt);
            }
        });
        FormInput.add(KomplementerPijat);
        KomplementerPijat.setBounds(522, 370, 70, 23);

        jLabel139.setText("Lain-lain :");
        jLabel139.setName("jLabel139"); // NOI18N
        FormInput.add(jLabel139);
        jLabel139.setBounds(605, 370, 70, 23);

        KomplementerLainnya.setFocusTraversalPolicyProvider(true);
        KomplementerLainnya.setName("KomplementerLainnya"); // NOI18N
        KomplementerLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KomplementerLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(KomplementerLainnya);
        KomplementerLainnya.setBounds(679, 370, 175, 23);

        jLabel140.setText(":");
        jLabel140.setName("jLabel140"); // NOI18N
        FormInput.add(jLabel140);
        jLabel140.setBounds(0, 400, 196, 23);

        jLabel141.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel141.setText("Riwayat Alergi Obat/Makanan");
        jLabel141.setName("jLabel141"); // NOI18N
        FormInput.add(jLabel141);
        jLabel141.setBounds(44, 400, 146, 23);

        Alergi.setFocusTraversalPolicyProvider(true);
        Alergi.setName("Alergi"); // NOI18N
        Alergi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlergiKeyPressed(evt);
            }
        });
        FormInput.add(Alergi);
        Alergi.setBounds(200, 400, 310, 23);

        jLabel143.setText("Kebiasaan Merokok :");
        jLabel143.setName("jLabel143"); // NOI18N
        FormInput.add(jLabel143);
        jLabel143.setBounds(505, 400, 146, 23);

        Merokok.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Merokok.setName("Merokok"); // NOI18N
        Merokok.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MerokokKeyPressed(evt);
            }
        });
        FormInput.add(Merokok);
        Merokok.setBounds(655, 400, 70, 23);

        jLabel144.setText("Batang/Hari :");
        jLabel144.setName("jLabel144"); // NOI18N
        FormInput.add(jLabel144);
        jLabel144.setBounds(725, 400, 80, 23);

        JumlahRokok.setFocusTraversalPolicyProvider(true);
        JumlahRokok.setName("JumlahRokok"); // NOI18N
        JumlahRokok.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JumlahRokokKeyPressed(evt);
            }
        });
        FormInput.add(JumlahRokok);
        JumlahRokok.setBounds(809, 400, 45, 23);

        jLabel145.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel145.setText("Riwayat/Kebiasaan Konsumsi Alkohol");
        jLabel145.setName("jLabel145"); // NOI18N
        FormInput.add(jLabel145);
        jLabel145.setBounds(44, 430, 190, 23);

        Alkohol.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Alkohol.setName("Alkohol"); // NOI18N
        Alkohol.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlkoholKeyPressed(evt);
            }
        });
        FormInput.add(Alkohol);
        Alkohol.setBounds(236, 430, 70, 23);

        jLabel146.setText("Gelas/Hari :");
        jLabel146.setName("jLabel146"); // NOI18N
        FormInput.add(jLabel146);
        jLabel146.setBounds(313, 430, 66, 23);

        JumlahAlkohol.setFocusTraversalPolicyProvider(true);
        JumlahAlkohol.setName("JumlahAlkohol"); // NOI18N
        JumlahAlkohol.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JumlahAlkoholKeyPressed(evt);
            }
        });
        FormInput.add(JumlahAlkohol);
        JumlahAlkohol.setBounds(383, 430, 45, 23);

        jLabel147.setText("Obat Tidur/Narkoba :");
        jLabel147.setName("jLabel147"); // NOI18N
        FormInput.add(jLabel147);
        jLabel147.setBounds(480, 430, 112, 23);

        ObatTidur.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ObatTidur.setName("ObatTidur"); // NOI18N
        ObatTidur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ObatTidurKeyPressed(evt);
            }
        });
        FormInput.add(ObatTidur);
        ObatTidur.setBounds(596, 430, 70, 23);

        jLabel148.setText("Olahraga :");
        jLabel148.setName("jLabel148"); // NOI18N
        FormInput.add(jLabel148);
        jLabel148.setBounds(721, 430, 59, 23);

        Olahraga.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Olahraga.setName("Olahraga"); // NOI18N
        Olahraga.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                OlahragaKeyPressed(evt);
            }
        });
        FormInput.add(Olahraga);
        Olahraga.setBounds(784, 430, 70, 23);

        jLabel150.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel150.setText("Riwayat Penyakit Keluarga :");
        jLabel150.setName("jLabel150"); // NOI18N
        FormInput.add(jLabel150);
        jLabel150.setBounds(44, 460, 400, 23);

        RpkAsma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkAsma.setName("RpkAsma"); // NOI18N
        RpkAsma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkAsmaKeyPressed(evt);
            }
        });
        FormInput.add(RpkAsma);
        RpkAsma.setBounds(137, 480, 70, 23);

        jLabel151.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel151.setText("Asma");
        jLabel151.setName("jLabel151"); // NOI18N
        FormInput.add(jLabel151);
        jLabel151.setBounds(99, 480, 50, 23);

        jLabel152.setText("Hipertensi :");
        jLabel152.setName("jLabel152"); // NOI18N
        FormInput.add(jLabel152);
        jLabel152.setBounds(225, 480, 70, 23);

        RpkHipertensi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkHipertensi.setName("RpkHipertensi"); // NOI18N
        RpkHipertensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkHipertensiKeyPressed(evt);
            }
        });
        FormInput.add(RpkHipertensi);
        RpkHipertensi.setBounds(299, 480, 70, 23);

        jLabel153.setText("Jantung :");
        jLabel153.setName("jLabel153"); // NOI18N
        FormInput.add(jLabel153);
        jLabel153.setBounds(384, 480, 60, 23);

        RpkJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkJantung.setName("RpkJantung"); // NOI18N
        RpkJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkJantungKeyPressed(evt);
            }
        });
        FormInput.add(RpkJantung);
        RpkJantung.setBounds(448, 480, 70, 23);

        jLabel154.setText("DM :");
        jLabel154.setName("jLabel154"); // NOI18N
        FormInput.add(jLabel154);
        jLabel154.setBounds(518, 480, 50, 23);

        RpkDiabetes.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkDiabetes.setName("RpkDiabetes"); // NOI18N
        RpkDiabetes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkDiabetesKeyPressed(evt);
            }
        });
        FormInput.add(RpkDiabetes);
        RpkDiabetes.setBounds(572, 480, 70, 23);

        jLabel155.setText("Lain-lain :");
        jLabel155.setName("jLabel155"); // NOI18N
        FormInput.add(jLabel155);
        jLabel155.setBounds(648, 480, 70, 23);

        RpkLainnya.setFocusTraversalPolicyProvider(true);
        RpkLainnya.setName("RpkLainnya"); // NOI18N
        RpkLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(RpkLainnya);
        RpkLainnya.setBounds(722, 480, 132, 23);

        jLabel157.setText(":");
        jLabel157.setName("jLabel157"); // NOI18N
        FormInput.add(jLabel157);
        jLabel157.setBounds(0, 510, 125, 23);

        KeluhanUtama.setFocusTraversalPolicyProvider(true);
        KeluhanUtama.setName("KeluhanUtama"); // NOI18N
        KeluhanUtama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanUtamaKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanUtama);
        KeluhanUtama.setBounds(129, 510, 725, 23);

        jLabel158.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel158.setText("Keluhan Utama");
        jLabel158.setName("jLabel158"); // NOI18N
        FormInput.add(jLabel158);
        jLabel158.setBounds(44, 510, 100, 23);

        jLabel160.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel160.setText("Lama Keluhan");
        jLabel160.setName("jLabel160"); // NOI18N
        FormInput.add(jLabel160);
        jLabel160.setBounds(44, 540, 80, 23);

        LamaKeluhan.setFocusTraversalPolicyProvider(true);
        LamaKeluhan.setName("LamaKeluhan"); // NOI18N
        LamaKeluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaKeluhanKeyPressed(evt);
            }
        });
        FormInput.add(LamaKeluhan);
        LamaKeluhan.setBounds(123, 540, 110, 23);

        jLabel161.setText("Mulai Timbul Keluhan :");
        jLabel161.setName("jLabel161"); // NOI18N
        FormInput.add(jLabel161);
        jLabel161.setBounds(255, 540, 120, 23);

        MulaiKeluhan.setFocusTraversalPolicyProvider(true);
        MulaiKeluhan.setName("MulaiKeluhan"); // NOI18N
        MulaiKeluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MulaiKeluhanKeyPressed(evt);
            }
        });
        FormInput.add(MulaiKeluhan);
        MulaiKeluhan.setBounds(379, 540, 185, 23);

        jLabel163.setText("Sifat Keluhan :");
        jLabel163.setName("jLabel163"); // NOI18N
        FormInput.add(jLabel163);
        jLabel163.setBounds(575, 540, 90, 23);

        SifatKeluhan.setFocusTraversalPolicyProvider(true);
        SifatKeluhan.setName("SifatKeluhan"); // NOI18N
        SifatKeluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SifatKeluhanKeyPressed(evt);
            }
        });
        FormInput.add(SifatKeluhan);
        SifatKeluhan.setBounds(669, 540, 185, 23);

        jLabel164.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel164.setText("Keluhan Penyerta :");
        jLabel164.setName("jLabel164"); // NOI18N
        FormInput.add(jLabel164);
        jLabel164.setBounds(44, 570, 170, 23);

        jLabel165.setText("Nyeri :");
        jLabel165.setName("jLabel165"); // NOI18N
        FormInput.add(jLabel165);
        jLabel165.setBounds(320, 620, 36, 23);

        PenyertaNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PenyertaNyeri.setName("PenyertaNyeri"); // NOI18N
        PenyertaNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenyertaNyeriKeyPressed(evt);
            }
        });
        FormInput.add(PenyertaNyeri);
        PenyertaNyeri.setBounds(360, 620, 70, 23);

        jLabel166.setText("Deformitas :");
        jLabel166.setName("jLabel166"); // NOI18N
        FormInput.add(jLabel166);
        jLabel166.setBounds(315, 590, 70, 23);

        PenyertaDeformitas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PenyertaDeformitas.setName("PenyertaDeformitas"); // NOI18N
        PenyertaDeformitas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenyertaDeformitasKeyPressed(evt);
            }
        });
        FormInput.add(PenyertaDeformitas);
        PenyertaDeformitas.setBounds(389, 590, 70, 23);

        jLabel167.setText("Hilang Fungsi :");
        jLabel167.setName("jLabel167"); // NOI18N
        FormInput.add(jLabel167);
        jLabel167.setBounds(703, 590, 77, 23);

        PenyertaHilangFungsi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PenyertaHilangFungsi.setName("PenyertaHilangFungsi"); // NOI18N
        PenyertaHilangFungsi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenyertaHilangFungsiKeyPressed(evt);
            }
        });
        FormInput.add(PenyertaHilangFungsi);
        PenyertaHilangFungsi.setBounds(784, 590, 70, 23);

        jLabel168.setText("Kekakuan Sendi :");
        jLabel168.setName("jLabel168"); // NOI18N
        FormInput.add(jLabel168);
        jLabel168.setBounds(500, 590, 88, 23);

        PenyertaKekakuanSendi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PenyertaKekakuanSendi.setName("PenyertaKekakuanSendi"); // NOI18N
        PenyertaKekakuanSendi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenyertaKekakuanSendiKeyPressed(evt);
            }
        });
        FormInput.add(PenyertaKekakuanSendi);
        PenyertaKekakuanSendi.setBounds(592, 590, 70, 23);

        PenyertaBengkak.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PenyertaBengkak.setName("PenyertaBengkak"); // NOI18N
        PenyertaBengkak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenyertaBengkakKeyPressed(evt);
            }
        });
        FormInput.add(PenyertaBengkak);
        PenyertaBengkak.setBounds(207, 590, 70, 23);

        jLabel169.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel169.setText("Bengkak/Hematoma");
        jLabel169.setName("jLabel169"); // NOI18N
        FormInput.add(jLabel169);
        jLabel169.setBounds(99, 590, 130, 23);

        PenyertaKeterbatasanGerak.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PenyertaKeterbatasanGerak.setName("PenyertaKeterbatasanGerak"); // NOI18N
        PenyertaKeterbatasanGerak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenyertaKeterbatasanGerakKeyPressed(evt);
            }
        });
        FormInput.add(PenyertaKeterbatasanGerak);
        PenyertaKeterbatasanGerak.setBounds(206, 620, 70, 23);

        jLabel170.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel170.setText("Keterbatasan Gerak");
        jLabel170.setName("jLabel170"); // NOI18N
        FormInput.add(jLabel170);
        jLabel170.setBounds(99, 620, 120, 23);

        jLabel171.setText(":");
        jLabel171.setName("jLabel171"); // NOI18N
        FormInput.add(jLabel171);
        jLabel171.setBounds(0, 650, 129, 23);

        FaktorPencetus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Trauma", "Infeksi", "Lain-lain" }));
        FaktorPencetus.setName("FaktorPencetus"); // NOI18N
        FaktorPencetus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaktorPencetusKeyPressed(evt);
            }
        });
        FormInput.add(FaktorPencetus);
        FaktorPencetus.setBounds(133, 650, 85, 23);

        jLabel172.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel172.setText("Faktor Pencetus");
        jLabel172.setName("jLabel172"); // NOI18N
        FormInput.add(jLabel172);
        jLabel172.setBounds(44, 650, 90, 23);

        KetFaktorPencetus.setFocusTraversalPolicyProvider(true);
        KetFaktorPencetus.setName("KetFaktorPencetus"); // NOI18N
        KetFaktorPencetus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetFaktorPencetusKeyPressed(evt);
            }
        });
        FormInput.add(KetFaktorPencetus);
        KetFaktorPencetus.setBounds(221, 650, 360, 23);

        jLabel173.setText("Prognosa/Perjalanan Penyakit :");
        jLabel173.setName("jLabel173"); // NOI18N
        FormInput.add(jLabel173);
        jLabel173.setBounds(600, 650, 180, 23);

        PerjalananPenyakit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Akut", "Kronis" }));
        PerjalananPenyakit.setName("PerjalananPenyakit"); // NOI18N
        PerjalananPenyakit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PerjalananPenyakitKeyPressed(evt);
            }
        });
        FormInput.add(PerjalananPenyakit);
        PerjalananPenyakit.setBounds(784, 650, 70, 23);

        jLabel174.setText(":");
        jLabel174.setName("jLabel174"); // NOI18N
        FormInput.add(jLabel174);
        jLabel174.setBounds(0, 680, 186, 23);

        jLabel175.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel175.setText("Pengobatan Yang Dilakukan");
        jLabel175.setName("jLabel175"); // NOI18N
        FormInput.add(jLabel175);
        jLabel175.setBounds(44, 680, 150, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        PengobatanDilakukan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        PengobatanDilakukan.setColumns(20);
        PengobatanDilakukan.setRows(5);
        PengobatanDilakukan.setName("PengobatanDilakukan"); // NOI18N
        PengobatanDilakukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PengobatanDilakukanKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(PengobatanDilakukan);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(190, 680, 664, 43);

        jLabel177.setText(":");
        jLabel177.setName("jLabel177"); // NOI18N
        FormInput.add(jLabel177);
        jLabel177.setBounds(0, 750, 102, 23);

        Kesadaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Compos Mentis", "Apatis", "Somnolen", "Sopor", "Koma" }));
        Kesadaran.setName("Kesadaran"); // NOI18N
        Kesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesadaranKeyPressed(evt);
            }
        });
        FormInput.add(Kesadaran);
        Kesadaran.setBounds(106, 750, 115, 23);

        jLabel178.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel178.setText("Kesadaran");
        jLabel178.setName("jLabel178"); // NOI18N
        FormInput.add(jLabel178);
        jLabel178.setBounds(44, 750, 70, 23);

        jLabel179.setText("GCS E :");
        jLabel179.setName("jLabel179"); // NOI18N
        FormInput.add(jLabel179);
        jLabel179.setBounds(256, 750, 45, 23);

        GCSE.setFocusTraversalPolicyProvider(true);
        GCSE.setName("GCSE"); // NOI18N
        GCSE.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GCSEKeyPressed(evt);
            }
        });
        FormInput.add(GCSE);
        GCSE.setBounds(305, 750, 28, 23);

        jLabel180.setText("M :");
        jLabel180.setName("jLabel180"); // NOI18N
        FormInput.add(jLabel180);
        jLabel180.setBounds(387, 750, 20, 23);

        GCSM.setFocusTraversalPolicyProvider(true);
        GCSM.setName("GCSM"); // NOI18N
        GCSM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GCSMKeyPressed(evt);
            }
        });
        FormInput.add(GCSM);
        GCSM.setBounds(411, 750, 28, 23);

        jLabel181.setText("V :");
        jLabel181.setName("jLabel181"); // NOI18N
        FormInput.add(jLabel181);
        jLabel181.setBounds(334, 750, 20, 23);

        GCSV.setFocusTraversalPolicyProvider(true);
        GCSV.setName("GCSV"); // NOI18N
        GCSV.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GCSVKeyPressed(evt);
            }
        });
        FormInput.add(GCSV);
        GCSV.setBounds(358, 750, 28, 23);

        jLabel182.setText("TD :");
        jLabel182.setName("jLabel182"); // NOI18N
        FormInput.add(jLabel182);
        jLabel182.setBounds(471, 750, 29, 23);

        TD.setFocusTraversalPolicyProvider(true);
        TD.setName("TD"); // NOI18N
        TD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDKeyPressed(evt);
            }
        });
        FormInput.add(TD);
        TD.setBounds(504, 750, 50, 23);

        jLabel183.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel183.setText("mmHg");
        jLabel183.setName("jLabel183"); // NOI18N
        FormInput.add(jLabel183);
        jLabel183.setBounds(556, 750, 38, 23);

        jLabel184.setText("Nadi :");
        jLabel184.setName("jLabel184"); // NOI18N
        FormInput.add(jLabel184);
        jLabel184.setBounds(622, 750, 37, 23);

        Nadi.setFocusTraversalPolicyProvider(true);
        Nadi.setName("Nadi"); // NOI18N
        Nadi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NadiKeyPressed(evt);
            }
        });
        FormInput.add(Nadi);
        Nadi.setBounds(663, 750, 35, 23);

        jLabel185.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel185.setText("x/mnt");
        jLabel185.setName("jLabel185"); // NOI18N
        FormInput.add(jLabel185);
        jLabel185.setBounds(700, 750, 35, 23);

        jLabel186.setText("Suhu :");
        jLabel186.setName("jLabel186"); // NOI18N
        FormInput.add(jLabel186);
        jLabel186.setBounds(760, 750, 40, 23);

        Suhu.setFocusTraversalPolicyProvider(true);
        Suhu.setName("Suhu"); // NOI18N
        Suhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SuhuKeyPressed(evt);
            }
        });
        FormInput.add(Suhu);
        Suhu.setBounds(804, 750, 35, 23);

        jLabel187.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel187.setText("°C");
        jLabel187.setName("jLabel187"); // NOI18N
        FormInput.add(jLabel187);
        jLabel187.setBounds(841, 750, 18, 23);

        jLabel188.setText(":");
        jLabel188.setName("jLabel188"); // NOI18N
        FormInput.add(jLabel188);
        jLabel188.setBounds(0, 780, 131, 23);

        RR.setFocusTraversalPolicyProvider(true);
        RR.setName("RR"); // NOI18N
        RR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RRKeyPressed(evt);
            }
        });
        FormInput.add(RR);
        RR.setBounds(135, 780, 50, 23);

        jLabel189.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel189.setText("Frekuensi Napas");
        jLabel189.setName("jLabel189"); // NOI18N
        FormInput.add(jLabel189);
        jLabel189.setBounds(44, 780, 90, 23);

        jLabel190.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel190.setText("x/mnt");
        jLabel190.setName("jLabel190"); // NOI18N
        FormInput.add(jLabel190);
        jLabel190.setBounds(187, 780, 35, 23);

        jLabel191.setText("SpO2 :");
        jLabel191.setName("jLabel191"); // NOI18N
        FormInput.add(jLabel191);
        jLabel191.setBounds(260, 780, 41, 23);

        SPO2.setFocusTraversalPolicyProvider(true);
        SPO2.setName("SPO2"); // NOI18N
        SPO2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SPO2KeyPressed(evt);
            }
        });
        FormInput.add(SPO2);
        SPO2.setBounds(305, 780, 50, 23);

        jLabel192.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel192.setText("%");
        jLabel192.setName("jLabel192"); // NOI18N
        FormInput.add(jLabel192);
        jLabel192.setBounds(357, 780, 17, 23);

        jLabel193.setText("BB :");
        jLabel193.setName("jLabel193"); // NOI18N
        FormInput.add(jLabel193);
        jLabel193.setBounds(408, 780, 28, 23);

        BB.setFocusTraversalPolicyProvider(true);
        BB.setName("BB"); // NOI18N
        BB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBKeyPressed(evt);
            }
        });
        FormInput.add(BB);
        BB.setBounds(440, 780, 50, 23);

        jLabel194.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel194.setText("Kg");
        jLabel194.setName("jLabel194"); // NOI18N
        FormInput.add(jLabel194);
        jLabel194.setBounds(492, 780, 19, 23);

        jLabel195.setText("TB :");
        jLabel195.setName("jLabel195"); // NOI18N
        FormInput.add(jLabel195);
        jLabel195.setBounds(549, 780, 28, 23);

        TB.setFocusTraversalPolicyProvider(true);
        TB.setName("TB"); // NOI18N
        TB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TBKeyPressed(evt);
            }
        });
        FormInput.add(TB);
        TB.setBounds(581, 780, 50, 23);

        jLabel196.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel196.setText("Cm");
        jLabel196.setName("jLabel196"); // NOI18N
        FormInput.add(jLabel196);
        jLabel196.setBounds(633, 780, 22, 23);

        jLabel197.setText("Lingkar Kepala :");
        jLabel197.setName("jLabel197"); // NOI18N
        FormInput.add(jLabel197);
        jLabel197.setBounds(694, 780, 87, 23);

        LingkarKepala.setFocusTraversalPolicyProvider(true);
        LingkarKepala.setName("LingkarKepala"); // NOI18N
        LingkarKepala.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LingkarKepalaKeyPressed(evt);
            }
        });
        FormInput.add(LingkarKepala);
        LingkarKepala.setBounds(785, 780, 50, 23);

        jLabel198.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel198.setText("Cm");
        jLabel198.setName("jLabel198"); // NOI18N
        FormInput.add(jLabel198);
        jLabel198.setBounds(837, 780, 22, 23);

        jSeparator6.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator6.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator6.setName("jSeparator6"); // NOI18N
        FormInput.add(jSeparator6);
        jSeparator6.setBounds(0, 1610, 880, 1);

        jLabel199.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel199.setText("III. PENGKAJIAN FUNGSI");
        jLabel199.setName("jLabel199"); // NOI18N
        FormInput.add(jLabel199);
        jLabel199.setBounds(10, 1610, 380, 23);

        jLabel201.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel201.setText("Penglihatan");
        jLabel201.setName("jLabel201"); // NOI18N
        FormInput.add(jLabel201);
        jLabel201.setBounds(44, 1660, 80, 23);

        Penglihatan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Kabur", "Kacamata", "Lensa Kontak", "Tuna Netra" }));
        Penglihatan.setName("Penglihatan"); // NOI18N
        Penglihatan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenglihatanKeyPressed(evt);
            }
        });
        FormInput.add(Penglihatan);
        Penglihatan.setBounds(113, 1660, 105, 23);

        jLabel202.setText("Penciuman :");
        jLabel202.setName("jLabel202"); // NOI18N
        FormInput.add(jLabel202);
        jLabel202.setBounds(260, 1660, 68, 23);

        Penciuman.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Tidak Normal" }));
        Penciuman.setName("Penciuman"); // NOI18N
        Penciuman.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenciumanKeyPressed(evt);
            }
        });
        FormInput.add(Penciuman);
        Penciuman.setBounds(332, 1660, 105, 23);

        jLabel203.setText("Pendengaran :");
        jLabel203.setName("jLabel203"); // NOI18N
        FormInput.add(jLabel203);
        jLabel203.setBounds(581, 1630, 79, 23);

        Pendengaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Tuli Kanan", "Tuli Kiri", "Tuli Kanan & Kiri", "Alat Bantu Dengar Kanan", "Alat Bantu Dengar Kiri", "Alat Bantu Dengar Kanan & Kiri" }));
        Pendengaran.setName("Pendengaran"); // NOI18N
        Pendengaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PendengaranKeyPressed(evt);
            }
        });
        FormInput.add(Pendengaran);
        Pendengaran.setBounds(664, 1630, 190, 23);

        jLabel205.setText("Kognitif :");
        jLabel205.setName("jLabel205"); // NOI18N
        FormInput.add(jLabel205);
        jLabel205.setBounds(461, 1660, 70, 23);

        Kognitif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Orientasi Penuh", "Pelupa", "Bingung", "Tidak Dapat Dimengerti" }));
        Kognitif.setName("Kognitif"); // NOI18N
        Kognitif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KognitifKeyPressed(evt);
            }
        });
        FormInput.add(Kognitif);
        Kognitif.setBounds(535, 1660, 155, 23);

        jLabel206.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel206.setText("Aktivitas Sehari-hari");
        jLabel206.setName("jLabel206"); // NOI18N
        FormInput.add(jLabel206);
        jLabel206.setBounds(44, 1630, 112, 23);

        AktivitasSehari.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Mandiri", "Bantuan Minimal", "Bantuan Sebagian", "Ketergantungan Total" }));
        AktivitasSehari.setName("AktivitasSehari"); // NOI18N
        AktivitasSehari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AktivitasSehariKeyPressed(evt);
            }
        });
        FormInput.add(AktivitasSehari);
        AktivitasSehari.setBounds(154, 1630, 145, 23);

        jLabel207.setText("Berjalan :");
        jLabel207.setName("jLabel207"); // NOI18N
        FormInput.add(jLabel207);
        jLabel207.setBounds(345, 1630, 55, 23);

        Berjalan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada Kesulitan", "Perlu Bantuan", "Sering Jatuh", "Kelumpuhan" }));
        Berjalan.setName("Berjalan"); // NOI18N
        Berjalan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerjalanKeyPressed(evt);
            }
        });
        FormInput.add(Berjalan);
        Berjalan.setBounds(404, 1630, 135, 23);

        jSeparator7.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator7.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator7.setName("jSeparator7"); // NOI18N
        FormInput.add(jSeparator7);
        jSeparator7.setBounds(0, 730, 880, 1);

        jLabel208.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel208.setText("II. PEMERIKSAAN FISIK");
        jLabel208.setName("jLabel208"); // NOI18N
        FormInput.add(jLabel208);
        jLabel208.setBounds(10, 730, 380, 23);

        jLabel209.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel209.setText("Sistem Pernapasan :");
        jLabel209.setName("jLabel209"); // NOI18N
        FormInput.add(jLabel209);
        jLabel209.setBounds(44, 810, 400, 23);

        BentukDada.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Simetris", "Asimetris" }));
        BentukDada.setName("BentukDada"); // NOI18N
        BentukDada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BentukDadaKeyPressed(evt);
            }
        });
        FormInput.add(BentukDada);
        BentukDada.setBounds(171, 830, 87, 23);

        jLabel211.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel211.setText("Bentuk Dada");
        jLabel211.setName("jLabel211"); // NOI18N
        FormInput.add(jLabel211);
        jLabel211.setBounds(99, 830, 70, 23);

        jLabel212.setText("Suara Napas :");
        jLabel212.setName("jLabel212"); // NOI18N
        FormInput.add(jLabel212);
        jLabel212.setBounds(296, 830, 76, 23);

        SuaraNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Vesikuler", "Stridor", "Ronchi", "Wheezing", "Grunting" }));
        SuaraNapas.setName("SuaraNapas"); // NOI18N
        SuaraNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SuaraNapasKeyPressed(evt);
            }
        });
        FormInput.add(SuaraNapas);
        SuaraNapas.setBounds(376, 830, 90, 23);

        jLabel213.setText("Obstruksi :");
        jLabel213.setName("jLabel213"); // NOI18N
        FormInput.add(jLabel213);
        jLabel213.setBounds(503, 830, 61, 23);

        Obstruksi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        Obstruksi.setName("Obstruksi"); // NOI18N
        Obstruksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ObstruksiKeyPressed(evt);
            }
        });
        FormInput.add(Obstruksi);
        Obstruksi.setBounds(568, 830, 90, 23);

        jLabel214.setText("Jenis :");
        jLabel214.setName("jLabel214"); // NOI18N
        FormInput.add(jLabel214);
        jLabel214.setBounds(696, 830, 39, 23);

        JenisNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Dispnea", "Kussmaul", "Cheyne-Stokes" }));
        JenisNapas.setName("JenisNapas"); // NOI18N
        JenisNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisNapasKeyPressed(evt);
            }
        });
        FormInput.add(JenisNapas);
        JenisNapas.setBounds(739, 830, 115, 23);

        IramaNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Bradipnea", "Takipnea" }));
        IramaNapas.setName("IramaNapas"); // NOI18N
        IramaNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IramaNapasKeyPressed(evt);
            }
        });
        FormInput.add(IramaNapas);
        IramaNapas.setBounds(172, 860, 90, 23);

        jLabel216.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel216.setText("Irama Napas");
        jLabel216.setName("jLabel216"); // NOI18N
        FormInput.add(jLabel216);
        jLabel216.setBounds(99, 860, 80, 23);

        jLabel217.setText("Batuk :");
        jLabel217.setName("jLabel217"); // NOI18N
        FormInput.add(jLabel217);
        jLabel217.setBounds(288, 860, 43, 23);

        Batuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        Batuk.setName("Batuk"); // NOI18N
        Batuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BatukKeyPressed(evt);
            }
        });
        FormInput.add(Batuk);
        Batuk.setBounds(335, 860, 90, 23);

        jLabel218.setText("Sekret :");
        jLabel218.setName("jLabel218"); // NOI18N
        FormInput.add(jLabel218);
        jLabel218.setBounds(449, 860, 46, 23);

        Sekret.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        Sekret.setName("Sekret"); // NOI18N
        Sekret.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SekretKeyPressed(evt);
            }
        });
        FormInput.add(Sekret);
        Sekret.setBounds(499, 860, 90, 23);

        jLabel219.setText("Pernapasan Cuping Hidung :");
        jLabel219.setName("jLabel219"); // NOI18N
        FormInput.add(jLabel219);
        jLabel219.setBounds(613, 860, 147, 23);

        CupingHidung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        CupingHidung.setName("CupingHidung"); // NOI18N
        CupingHidung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CupingHidungKeyPressed(evt);
            }
        });
        FormInput.add(CupingHidung);
        CupingHidung.setBounds(764, 860, 90, 23);

        RetraksiDada.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        RetraksiDada.setName("RetraksiDada"); // NOI18N
        RetraksiDada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RetraksiDadaKeyPressed(evt);
            }
        });
        FormInput.add(RetraksiDada);
        RetraksiDada.setBounds(178, 890, 90, 23);

        jLabel221.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel221.setText("Retraksi Dada");
        jLabel221.setName("jLabel221"); // NOI18N
        FormInput.add(jLabel221);
        jLabel221.setBounds(99, 890, 80, 23);

        KetRetraksiDada.setFocusTraversalPolicyProvider(true);
        KetRetraksiDada.setName("KetRetraksiDada"); // NOI18N
        KetRetraksiDada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetRetraksiDadaKeyPressed(evt);
            }
        });
        FormInput.add(KetRetraksiDada);
        KetRetraksiDada.setBounds(271, 890, 180, 23);

        jLabel223.setText("Alat Bantu Napas :");
        jLabel223.setName("jLabel223"); // NOI18N
        FormInput.add(jLabel223);
        jLabel223.setBounds(467, 890, 110, 23);

        AlatBantuNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        AlatBantuNapas.setName("AlatBantuNapas"); // NOI18N
        AlatBantuNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlatBantuNapasKeyPressed(evt);
            }
        });
        FormInput.add(AlatBantuNapas);
        AlatBantuNapas.setBounds(581, 890, 90, 23);

        KetAlatBantuNapas.setFocusTraversalPolicyProvider(true);
        KetAlatBantuNapas.setName("KetAlatBantuNapas"); // NOI18N
        KetAlatBantuNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetAlatBantuNapasKeyPressed(evt);
            }
        });
        FormInput.add(KetAlatBantuNapas);
        KetAlatBantuNapas.setBounds(674, 890, 180, 23);

        jLabel224.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel224.setText("Penggunaan Ventilator");
        jLabel224.setName("jLabel224"); // NOI18N
        FormInput.add(jLabel224);
        jLabel224.setBounds(99, 920, 125, 23);

        Ventilator.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Ventilator.setName("Ventilator"); // NOI18N
        Ventilator.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                VentilatorKeyPressed(evt);
            }
        });
        FormInput.add(Ventilator);
        Ventilator.setBounds(222, 920, 70, 23);

        jLabel226.setText("WSD :");
        jLabel226.setName("jLabel226"); // NOI18N
        FormInput.add(jLabel226);
        jLabel226.setBounds(300, 920, 60, 23);

        WSD.setFocusTraversalPolicyProvider(true);
        WSD.setName("WSD"); // NOI18N
        WSD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WSDKeyPressed(evt);
            }
        });
        FormInput.add(WSD);
        WSD.setBounds(364, 920, 490, 23);

        jLabel227.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel227.setText("Sistem Kardiovaskuler :");
        jLabel227.setName("jLabel227"); // NOI18N
        FormInput.add(jLabel227);
        jLabel227.setBounds(44, 950, 400, 23);

        jLabel228.setText(":");
        jLabel228.setName("jLabel228"); // NOI18N
        FormInput.add(jLabel228);
        jLabel228.setBounds(0, 970, 165, 23);

        NadiKarotis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Teraba", "Tidak Teraba" }));
        NadiKarotis.setName("NadiKarotis"); // NOI18N
        NadiKarotis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NadiKarotisKeyPressed(evt);
            }
        });
        FormInput.add(NadiKarotis);
        NadiKarotis.setBounds(169, 970, 100, 23);

        jLabel229.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel229.setText("Nadi Karotis");
        jLabel229.setName("jLabel229"); // NOI18N
        FormInput.add(jLabel229);
        jLabel229.setBounds(99, 970, 80, 23);

        jLabel230.setText("Nadi Perifer :");
        jLabel230.setName("jLabel230"); // NOI18N
        FormInput.add(jLabel230);
        jLabel230.setBounds(297, 970, 72, 23);

        NadiPerifer.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Teraba", "Tidak Teraba" }));
        NadiPerifer.setName("NadiPerifer"); // NOI18N
        NadiPerifer.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NadiPeriferKeyPressed(evt);
            }
        });
        FormInput.add(NadiPerifer);
        NadiPerifer.setBounds(373, 970, 100, 23);

        jLabel231.setText("Nyeri Dada :");
        jLabel231.setName("jLabel231"); // NOI18N
        FormInput.add(jLabel231);
        jLabel231.setBounds(485, 970, 80, 23);

        NyeriDada.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        NyeriDada.setName("NyeriDada"); // NOI18N
        NyeriDada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NyeriDadaKeyPressed(evt);
            }
        });
        FormInput.add(NyeriDada);
        NyeriDada.setBounds(569, 970, 90, 23);

        jLabel233.setText("Irama Jantung :");
        jLabel233.setName("jLabel233"); // NOI18N
        FormInput.add(jLabel233);
        jLabel233.setBounds(680, 970, 90, 23);

        IramaJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Reguler", "Irreguler" }));
        IramaJantung.setName("IramaJantung"); // NOI18N
        IramaJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IramaJantungKeyPressed(evt);
            }
        });
        FormInput.add(IramaJantung);
        IramaJantung.setBounds(774, 970, 80, 23);

        jLabel234.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel234.setText("Bunyi Jantung");
        jLabel234.setName("jLabel234"); // NOI18N
        FormInput.add(jLabel234);
        jLabel234.setBounds(99, 1000, 84, 23);

        BunyiJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Murmur", "Gallop" }));
        BunyiJantung.setName("BunyiJantung"); // NOI18N
        BunyiJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BunyiJantungKeyPressed(evt);
            }
        });
        FormInput.add(BunyiJantung);
        BunyiJantung.setBounds(178, 1000, 91, 23);

        jLabel235.setText("CRT :");
        jLabel235.setName("jLabel235"); // NOI18N
        FormInput.add(jLabel235);
        jLabel235.setBounds(298, 1000, 35, 23);

        CRT.setFocusTraversalPolicyProvider(true);
        CRT.setName("CRT"); // NOI18N
        CRT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CRTKeyPressed(evt);
            }
        });
        FormInput.add(CRT);
        CRT.setBounds(337, 1000, 50, 23);

        jLabel236.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel236.setText("Detik");
        jLabel236.setName("jLabel236"); // NOI18N
        FormInput.add(jLabel236);
        jLabel236.setBounds(389, 1000, 40, 23);

        jLabel237.setText("Akral :");
        jLabel237.setName("jLabel237"); // NOI18N
        FormInput.add(jLabel237);
        jLabel237.setBounds(432, 1000, 50, 23);

        Akral.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Hangat", "Dingin" }));
        Akral.setName("Akral"); // NOI18N
        Akral.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AkralKeyPressed(evt);
            }
        });
        FormInput.add(Akral);
        Akral.setBounds(486, 1000, 75, 23);

        jLabel239.setText("JVP :");
        jLabel239.setName("jLabel239"); // NOI18N
        FormInput.add(jLabel239);
        jLabel239.setBounds(580, 1000, 40, 23);

        JVP.setFocusTraversalPolicyProvider(true);
        JVP.setName("JVP"); // NOI18N
        JVP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JVPKeyPressed(evt);
            }
        });
        FormInput.add(JVP);
        JVP.setBounds(624, 1000, 230, 23);

        jLabel240.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel240.setText("CVP");
        jLabel240.setName("jLabel240"); // NOI18N
        FormInput.add(jLabel240);
        jLabel240.setBounds(99, 1030, 30, 23);

        CVP.setFocusTraversalPolicyProvider(true);
        CVP.setName("CVP"); // NOI18N
        CVP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CVPKeyPressed(evt);
            }
        });
        FormInput.add(CVP);
        CVP.setBounds(130, 1030, 220, 23);

        jLabel242.setText("Interpretasi EKG :");
        jLabel242.setName("jLabel242"); // NOI18N
        FormInput.add(jLabel242);
        jLabel242.setBounds(380, 1030, 95, 23);

        InterpretasiEKG.setFocusTraversalPolicyProvider(true);
        InterpretasiEKG.setName("InterpretasiEKG"); // NOI18N
        InterpretasiEKG.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InterpretasiEKGKeyPressed(evt);
            }
        });
        FormInput.add(InterpretasiEKG);
        InterpretasiEKG.setBounds(479, 1030, 375, 23);

        jLabel243.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel243.setText("Sistem Persyarafan :");
        jLabel243.setName("jLabel243"); // NOI18N
        FormInput.add(jLabel243);
        jLabel243.setBounds(44, 1060, 400, 23);

        jLabel244.setText(":");
        jLabel244.setName("jLabel244"); // NOI18N
        FormInput.add(jLabel244);
        jLabel244.setBounds(0, 1080, 191, 23);

        RefleksFisiologis.setFocusTraversalPolicyProvider(true);
        RefleksFisiologis.setName("RefleksFisiologis"); // NOI18N
        RefleksFisiologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RefleksFisiologisKeyPressed(evt);
            }
        });
        FormInput.add(RefleksFisiologis);
        RefleksFisiologis.setBounds(195, 1080, 265, 23);

        jLabel245.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel245.setText("Refleks Fisiologis");
        jLabel245.setName("jLabel245"); // NOI18N
        FormInput.add(jLabel245);
        jLabel245.setBounds(99, 1080, 110, 23);

        jLabel246.setText("Refleks Patologis :");
        jLabel246.setName("jLabel246"); // NOI18N
        FormInput.add(jLabel246);
        jLabel246.setBounds(488, 1080, 97, 23);

        RefleksPatologis.setFocusTraversalPolicyProvider(true);
        RefleksPatologis.setName("RefleksPatologis"); // NOI18N
        RefleksPatologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RefleksPatologisKeyPressed(evt);
            }
        });
        FormInput.add(RefleksPatologis);
        RefleksPatologis.setBounds(589, 1080, 265, 23);

        jLabel247.setText(":");
        jLabel247.setName("jLabel247"); // NOI18N
        FormInput.add(jLabel247);
        jLabel247.setBounds(0, 1110, 181, 23);

        jLabel248.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel248.setText("Keluhan Pusing");
        jLabel248.setName("jLabel248"); // NOI18N
        FormInput.add(jLabel248);
        jLabel248.setBounds(99, 1110, 76, 23);

        KeluhanPusing.setFocusTraversalPolicyProvider(true);
        KeluhanPusing.setName("KeluhanPusing"); // NOI18N
        KeluhanPusing.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanPusingKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanPusing);
        KeluhanPusing.setBounds(185, 1110, 300, 23);

        jLabel249.setText("Pupil :");
        jLabel249.setName("jLabel249"); // NOI18N
        FormInput.add(jLabel249);
        jLabel249.setBounds(511, 1110, 39, 23);

        Pupil.setFocusTraversalPolicyProvider(true);
        Pupil.setName("Pupil"); // NOI18N
        Pupil.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PupilKeyPressed(evt);
            }
        });
        FormInput.add(Pupil);
        Pupil.setBounds(554, 1110, 300, 23);

        jLabel250.setText(":");
        jLabel250.setName("jLabel250"); // NOI18N
        FormInput.add(jLabel250);
        jLabel250.setBounds(0, 1140, 164, 23);

        jLabel251.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel251.setText("Tanda PTIK");
        jLabel251.setName("jLabel251"); // NOI18N
        FormInput.add(jLabel251);
        jLabel251.setBounds(99, 1140, 59, 23);

        TandaPTIK.setFocusTraversalPolicyProvider(true);
        TandaPTIK.setName("TandaPTIK"); // NOI18N
        TandaPTIK.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TandaPTIKKeyPressed(evt);
            }
        });
        FormInput.add(TandaPTIK);
        TandaPTIK.setBounds(168, 1140, 262, 23);

        jLabel252.setText("Curiga Fraktur Cervikal :");
        jLabel252.setName("jLabel252"); // NOI18N
        FormInput.add(jLabel252);
        jLabel252.setBounds(462, 1140, 126, 23);

        CurigaFrakturCervikal.setFocusTraversalPolicyProvider(true);
        CurigaFrakturCervikal.setName("CurigaFrakturCervikal"); // NOI18N
        CurigaFrakturCervikal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CurigaFrakturCervikalKeyPressed(evt);
            }
        });
        FormInput.add(CurigaFrakturCervikal);
        CurigaFrakturCervikal.setBounds(592, 1140, 262, 23);

        jLabel253.setText(":");
        jLabel253.setName("jLabel253"); // NOI18N
        FormInput.add(jLabel253);
        jLabel253.setBounds(0, 1170, 208, 23);

        jLabel254.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel254.setText("Tekanan Intrakranial");
        jLabel254.setName("jLabel254"); // NOI18N
        FormInput.add(jLabel254);
        jLabel254.setBounds(99, 1170, 103, 23);

        TekananIntrakranial.setFocusTraversalPolicyProvider(true);
        TekananIntrakranial.setName("TekananIntrakranial"); // NOI18N
        TekananIntrakranial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TekananIntrakranialKeyPressed(evt);
            }
        });
        FormInput.add(TekananIntrakranial);
        TekananIntrakranial.setBounds(212, 1170, 280, 23);

        jLabel255.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel255.setText("Sistem Perkemihan :");
        jLabel255.setName("jLabel255"); // NOI18N
        FormInput.add(jLabel255);
        jLabel255.setBounds(44, 1200, 400, 23);

        jLabel256.setText(":");
        jLabel256.setName("jLabel256"); // NOI18N
        FormInput.add(jLabel256);
        jLabel256.setBounds(0, 1220, 161, 23);

        jLabel257.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel257.setText("Kebersihan");
        jLabel257.setName("jLabel257"); // NOI18N
        FormInput.add(jLabel257);
        jLabel257.setBounds(99, 1220, 70, 23);

        KebersihanGenital.setFocusTraversalPolicyProvider(true);
        KebersihanGenital.setName("KebersihanGenital"); // NOI18N
        KebersihanGenital.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KebersihanGenitalKeyPressed(evt);
            }
        });
        FormInput.add(KebersihanGenital);
        KebersihanGenital.setBounds(165, 1220, 280, 23);

        jLabel258.setText("Keluhan Kencing :");
        jLabel258.setName("jLabel258"); // NOI18N
        FormInput.add(jLabel258);
        jLabel258.setBounds(474, 1220, 96, 23);

        KeluhanKencing.setFocusTraversalPolicyProvider(true);
        KeluhanKencing.setName("KeluhanKencing"); // NOI18N
        KeluhanKencing.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanKencingKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanKencing);
        KeluhanKencing.setBounds(574, 1220, 280, 23);

        jLabel259.setText(":");
        jLabel259.setName("jLabel259"); // NOI18N
        FormInput.add(jLabel259);
        jLabel259.setBounds(0, 1250, 171, 23);

        jLabel260.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel260.setText("Produksi Urin");
        jLabel260.setName("jLabel260"); // NOI18N
        FormInput.add(jLabel260);
        jLabel260.setBounds(99, 1250, 66, 23);

        ProduksiUrin.setFocusTraversalPolicyProvider(true);
        ProduksiUrin.setName("ProduksiUrin"); // NOI18N
        ProduksiUrin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ProduksiUrinKeyPressed(evt);
            }
        });
        FormInput.add(ProduksiUrin);
        ProduksiUrin.setBounds(175, 1250, 120, 23);

        jLabel261.setText("Intake Oral :");
        jLabel261.setName("jLabel261"); // NOI18N
        FormInput.add(jLabel261);
        jLabel261.setBounds(306, 1250, 70, 23);

        IntakeOral.setFocusTraversalPolicyProvider(true);
        IntakeOral.setName("IntakeOral"); // NOI18N
        IntakeOral.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IntakeOralKeyPressed(evt);
            }
        });
        FormInput.add(IntakeOral);
        IntakeOral.setBounds(380, 1250, 45, 23);

        jLabel262.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel262.setText("cc/hari");
        jLabel262.setName("jLabel262"); // NOI18N
        FormInput.add(jLabel262);
        jLabel262.setBounds(427, 1250, 39, 23);

        jLabel263.setText("Parenteral :");
        jLabel263.setName("jLabel263"); // NOI18N
        FormInput.add(jLabel263);
        jLabel263.setBounds(474, 1250, 65, 23);

        IntakeParenteral.setFocusTraversalPolicyProvider(true);
        IntakeParenteral.setName("IntakeParenteral"); // NOI18N
        IntakeParenteral.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IntakeParenteralKeyPressed(evt);
            }
        });
        FormInput.add(IntakeParenteral);
        IntakeParenteral.setBounds(543, 1250, 45, 23);

        jLabel264.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel264.setText("cc/hari");
        jLabel264.setName("jLabel264"); // NOI18N
        FormInput.add(jLabel264);
        jLabel264.setBounds(590, 1250, 39, 23);

        jLabel265.setText("Kateter :");
        jLabel265.setName("jLabel265"); // NOI18N
        FormInput.add(jLabel265);
        jLabel265.setBounds(636, 1250, 50, 23);

        Kateter.setFocusTraversalPolicyProvider(true);
        Kateter.setName("Kateter"); // NOI18N
        Kateter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KateterKeyPressed(evt);
            }
        });
        FormInput.add(Kateter);
        Kateter.setBounds(690, 1250, 164, 23);

        jLabel266.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel266.setText("Sistem Pencernaan :");
        jLabel266.setName("jLabel266"); // NOI18N
        FormInput.add(jLabel266);
        jLabel266.setBounds(44, 1280, 400, 23);

        jLabel267.setText(":");
        jLabel267.setName("jLabel267"); // NOI18N
        FormInput.add(jLabel267);
        jLabel267.setBounds(0, 1300, 172, 23);

        jLabel268.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel268.setText("Mukosa Mulut");
        jLabel268.setName("jLabel268"); // NOI18N
        FormInput.add(jLabel268);
        jLabel268.setBounds(99, 1300, 80, 23);

        MukosaMulut.setFocusTraversalPolicyProvider(true);
        MukosaMulut.setName("MukosaMulut"); // NOI18N
        MukosaMulut.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MukosaMulutKeyPressed(evt);
            }
        });
        FormInput.add(MukosaMulut);
        MukosaMulut.setBounds(176, 1300, 165, 23);

        jLabel269.setText("Tenggorokan :");
        jLabel269.setName("jLabel269"); // NOI18N
        FormInput.add(jLabel269);
        jLabel269.setBounds(358, 1300, 79, 23);

        Tenggorokan.setFocusTraversalPolicyProvider(true);
        Tenggorokan.setName("Tenggorokan"); // NOI18N
        Tenggorokan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TenggorokanKeyPressed(evt);
            }
        });
        FormInput.add(Tenggorokan);
        Tenggorokan.setBounds(441, 1300, 165, 23);

        jLabel270.setText("Abdomen :");
        jLabel270.setName("jLabel270"); // NOI18N
        FormInput.add(jLabel270);
        jLabel270.setBounds(624, 1300, 61, 23);

        Abdomen.setFocusTraversalPolicyProvider(true);
        Abdomen.setName("Abdomen"); // NOI18N
        Abdomen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AbdomenKeyPressed(evt);
            }
        });
        FormInput.add(Abdomen);
        Abdomen.setBounds(689, 1300, 165, 23);

        jLabel271.setText(":");
        jLabel271.setName("jLabel271"); // NOI18N
        FormInput.add(jLabel271);
        jLabel271.setBounds(0, 1330, 163, 23);

        jLabel272.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel272.setText("Nyeri Tekan");
        jLabel272.setName("jLabel272"); // NOI18N
        FormInput.add(jLabel272);
        jLabel272.setBounds(99, 1330, 80, 23);

        NyeriTekan.setFocusTraversalPolicyProvider(true);
        NyeriTekan.setName("NyeriTekan"); // NOI18N
        NyeriTekan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NyeriTekanKeyPressed(evt);
            }
        });
        FormInput.add(NyeriTekan);
        NyeriTekan.setBounds(167, 1330, 158, 23);

        jLabel273.setText("Luka Operasi :");
        jLabel273.setName("jLabel273"); // NOI18N
        FormInput.add(jLabel273);
        jLabel273.setBounds(345, 1330, 78, 23);

        LukaOperasi.setFocusTraversalPolicyProvider(true);
        LukaOperasi.setName("LukaOperasi"); // NOI18N
        LukaOperasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LukaOperasiKeyPressed(evt);
            }
        });
        FormInput.add(LukaOperasi);
        LukaOperasi.setBounds(427, 1330, 158, 23);

        jLabel274.setText("Jejas Abdomen :");
        jLabel274.setName("jLabel274"); // NOI18N
        FormInput.add(jLabel274);
        jLabel274.setBounds(603, 1330, 89, 23);

        JejasAbdomen.setFocusTraversalPolicyProvider(true);
        JejasAbdomen.setName("JejasAbdomen"); // NOI18N
        JejasAbdomen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JejasAbdomenKeyPressed(evt);
            }
        });
        FormInput.add(JejasAbdomen);
        JejasAbdomen.setBounds(696, 1330, 158, 23);

        jLabel275.setText(":");
        jLabel275.setName("jLabel275"); // NOI18N
        FormInput.add(jLabel275);
        jLabel275.setBounds(0, 1360, 155, 23);

        jLabel276.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel276.setText("Peristaltik");
        jLabel276.setName("jLabel276"); // NOI18N
        FormInput.add(jLabel276);
        jLabel276.setBounds(99, 1360, 60, 23);

        Peristaltik.setFocusTraversalPolicyProvider(true);
        Peristaltik.setName("Peristaltik"); // NOI18N
        Peristaltik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeristaltikKeyPressed(evt);
            }
        });
        FormInput.add(Peristaltik);
        Peristaltik.setBounds(159, 1360, 180, 23);

        jLabel277.setText("BAB :");
        jLabel277.setName("jLabel277"); // NOI18N
        FormInput.add(jLabel277);
        jLabel277.setBounds(360, 1360, 35, 23);

        BAB.setFocusTraversalPolicyProvider(true);
        BAB.setName("BAB"); // NOI18N
        BAB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BABKeyPressed(evt);
            }
        });
        FormInput.add(BAB);
        BAB.setBounds(399, 1360, 180, 23);

        jLabel278.setText("Konsistensi :");
        jLabel278.setName("jLabel278"); // NOI18N
        FormInput.add(jLabel278);
        jLabel278.setBounds(601, 1360, 69, 23);

        KonsistensiBAB.setFocusTraversalPolicyProvider(true);
        KonsistensiBAB.setName("KonsistensiBAB"); // NOI18N
        KonsistensiBAB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KonsistensiBABKeyPressed(evt);
            }
        });
        FormInput.add(KonsistensiBAB);
        KonsistensiBAB.setBounds(674, 1360, 180, 23);

        jLabel279.setText(":");
        jLabel279.setName("jLabel279"); // NOI18N
        FormInput.add(jLabel279);
        jLabel279.setBounds(0, 1390, 126, 23);

        jLabel280.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel280.setText("Diet");
        jLabel280.setName("jLabel280"); // NOI18N
        FormInput.add(jLabel280);
        jLabel280.setBounds(99, 1390, 40, 23);

        Diet.setFocusTraversalPolicyProvider(true);
        Diet.setName("Diet"); // NOI18N
        Diet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DietKeyPressed(evt);
            }
        });
        FormInput.add(Diet);
        Diet.setBounds(130, 1390, 209, 23);

        jLabel281.setText("Porsi Makan :");
        jLabel281.setName("jLabel281"); // NOI18N
        FormInput.add(jLabel281);
        jLabel281.setBounds(360, 1390, 74, 23);

        PorsiMakan.setFocusTraversalPolicyProvider(true);
        PorsiMakan.setName("PorsiMakan"); // NOI18N
        PorsiMakan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PorsiMakanKeyPressed(evt);
            }
        });
        FormInput.add(PorsiMakan);
        PorsiMakan.setBounds(438, 1390, 209, 23);

        jLabel282.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel282.setText("Sistem Muskuloskeletal & Integumen :");
        jLabel282.setName("jLabel282"); // NOI18N
        FormInput.add(jLabel282);
        jLabel282.setBounds(44, 1420, 230, 23);

        jLabel283.setText(":");
        jLabel283.setName("jLabel283"); // NOI18N
        FormInput.add(jLabel283);
        jLabel283.setBounds(0, 1440, 191, 23);

        jLabel284.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel284.setText("Pergerakan Sendi");
        jLabel284.setName("jLabel284"); // NOI18N
        FormInput.add(jLabel284);
        jLabel284.setBounds(99, 1440, 100, 23);

        PergerakanSendi.setFocusTraversalPolicyProvider(true);
        PergerakanSendi.setName("PergerakanSendi"); // NOI18N
        PergerakanSendi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PergerakanSendiKeyPressed(evt);
            }
        });
        FormInput.add(PergerakanSendi);
        PergerakanSendi.setBounds(195, 1440, 135, 23);

        jLabel285.setText("Kekuatan Otot :");
        jLabel285.setName("jLabel285"); // NOI18N
        FormInput.add(jLabel285);
        jLabel285.setBounds(353, 1440, 85, 23);

        KekuatanOtot.setFocusTraversalPolicyProvider(true);
        KekuatanOtot.setName("KekuatanOtot"); // NOI18N
        KekuatanOtot.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KekuatanOtotKeyPressed(evt);
            }
        });
        FormInput.add(KekuatanOtot);
        KekuatanOtot.setBounds(442, 1440, 135, 23);

        jLabel286.setText("Kelainan Ekstremitas :");
        jLabel286.setName("jLabel286"); // NOI18N
        FormInput.add(jLabel286);
        jLabel286.setBounds(599, 1440, 116, 23);

        KelainanEkstremitas.setFocusTraversalPolicyProvider(true);
        KelainanEkstremitas.setName("KelainanEkstremitas"); // NOI18N
        KelainanEkstremitas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelainanEkstremitasKeyPressed(evt);
            }
        });
        FormInput.add(KelainanEkstremitas);
        KelainanEkstremitas.setBounds(719, 1440, 135, 23);

        jLabel287.setText(":");
        jLabel287.setName("jLabel287"); // NOI18N
        FormInput.add(jLabel287);
        jLabel287.setBounds(0, 1470, 231, 23);

        KelainanTulangBelakang.setFocusTraversalPolicyProvider(true);
        KelainanTulangBelakang.setName("KelainanTulangBelakang"); // NOI18N
        KelainanTulangBelakang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelainanTulangBelakangKeyPressed(evt);
            }
        });
        FormInput.add(KelainanTulangBelakang);
        KelainanTulangBelakang.setBounds(235, 1470, 140, 23);

        jLabel288.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel288.setText("Kelainan Tulang Belakang");
        jLabel288.setName("jLabel288"); // NOI18N
        FormInput.add(jLabel288);
        jLabel288.setBounds(99, 1470, 140, 23);

        jLabel289.setText("Fraktur :");
        jLabel289.setName("jLabel289"); // NOI18N
        FormInput.add(jLabel289);
        jLabel289.setBounds(398, 1470, 50, 23);

        Fraktur.setFocusTraversalPolicyProvider(true);
        Fraktur.setName("Fraktur"); // NOI18N
        Fraktur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FrakturKeyPressed(evt);
            }
        });
        FormInput.add(Fraktur);
        Fraktur.setBounds(452, 1470, 140, 23);

        jLabel290.setText("Traksi/Spalk/Gips :");
        jLabel290.setName("jLabel290"); // NOI18N
        FormInput.add(jLabel290);
        jLabel290.setBounds(610, 1470, 100, 23);

        TraksiSpalkGips.setFocusTraversalPolicyProvider(true);
        TraksiSpalkGips.setName("TraksiSpalkGips"); // NOI18N
        TraksiSpalkGips.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TraksiSpalkGipsKeyPressed(evt);
            }
        });
        FormInput.add(TraksiSpalkGips);
        TraksiSpalkGips.setBounds(714, 1470, 140, 23);

        jLabel291.setText(":");
        jLabel291.setName("jLabel291"); // NOI18N
        FormInput.add(jLabel291);
        jLabel291.setBounds(0, 1500, 217, 23);

        SindromKompartemen.setFocusTraversalPolicyProvider(true);
        SindromKompartemen.setName("SindromKompartemen"); // NOI18N
        SindromKompartemen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SindromKompartemenKeyPressed(evt);
            }
        });
        FormInput.add(SindromKompartemen);
        SindromKompartemen.setBounds(221, 1500, 160, 23);

        jLabel292.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel292.setText("Sindrom Kompartemen");
        jLabel292.setName("jLabel292"); // NOI18N
        FormInput.add(jLabel292);
        jLabel292.setBounds(99, 1500, 130, 23);

        jLabel293.setText("Kulit :");
        jLabel293.setName("jLabel293"); // NOI18N
        FormInput.add(jLabel293);
        jLabel293.setBounds(405, 1500, 37, 23);

        Kulit.setFocusTraversalPolicyProvider(true);
        Kulit.setName("Kulit"); // NOI18N
        Kulit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KulitKeyPressed(evt);
            }
        });
        FormInput.add(Kulit);
        Kulit.setBounds(445, 1500, 160, 23);

        jLabel294.setText("Dekubitus :");
        jLabel294.setName("jLabel294"); // NOI18N
        FormInput.add(jLabel294);
        jLabel294.setBounds(626, 1500, 64, 23);

        Dekubitus.setFocusTraversalPolicyProvider(true);
        Dekubitus.setName("Dekubitus"); // NOI18N
        Dekubitus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DekubitusKeyPressed(evt);
            }
        });
        FormInput.add(Dekubitus);
        Dekubitus.setBounds(694, 1500, 160, 23);

        jLabel295.setText(":");
        jLabel295.setName("jLabel295"); // NOI18N
        FormInput.add(jLabel295);
        jLabel295.setBounds(0, 1530, 128, 23);

        Luka.setFocusTraversalPolicyProvider(true);
        Luka.setName("Luka"); // NOI18N
        Luka.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LukaKeyPressed(evt);
            }
        });
        FormInput.add(Luka);
        Luka.setBounds(132, 1530, 249, 23);

        jLabel296.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel296.setText("Luka");
        jLabel296.setName("jLabel296"); // NOI18N
        FormInput.add(jLabel296);
        jLabel296.setBounds(99, 1530, 40, 23);

        jLabel297.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel297.setText("Sistem Endokrin :");
        jLabel297.setName("jLabel297"); // NOI18N
        FormInput.add(jLabel297);
        jLabel297.setBounds(44, 1560, 400, 23);

        jLabel298.setText(":");
        jLabel298.setName("jLabel298"); // NOI18N
        FormInput.add(jLabel298);
        jLabel298.setBounds(0, 1580, 169, 23);

        Hipoglikemia.setFocusTraversalPolicyProvider(true);
        Hipoglikemia.setName("Hipoglikemia"); // NOI18N
        Hipoglikemia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HipoglikemiaKeyPressed(evt);
            }
        });
        FormInput.add(Hipoglikemia);
        Hipoglikemia.setBounds(173, 1580, 285, 23);

        jLabel299.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel299.setText("Hipoglikemia");
        jLabel299.setName("jLabel299"); // NOI18N
        FormInput.add(jLabel299);
        jLabel299.setBounds(99, 1580, 80, 23);

        jLabel300.setText("Hiperglikemia :");
        jLabel300.setName("jLabel300"); // NOI18N
        FormInput.add(jLabel300);
        jLabel300.setBounds(484, 1580, 81, 23);

        Hiperglikemia.setFocusTraversalPolicyProvider(true);
        Hiperglikemia.setName("Hiperglikemia"); // NOI18N
        Hiperglikemia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HiperglikemiaKeyPressed(evt);
            }
        });
        FormInput.add(Hiperglikemia);
        Hiperglikemia.setBounds(569, 1580, 285, 23);

        jSeparator8.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator8.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator8.setName("jSeparator8"); // NOI18N
        FormInput.add(jSeparator8);
        jSeparator8.setBounds(0, 1690, 880, 1);

        jLabel301.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel301.setText("IV. PSIKOLOGIS, SOSIAL, SPIRITUAL DAN EKONOMI");
        jLabel301.setName("jLabel301"); // NOI18N
        FormInput.add(jLabel301);
        jLabel301.setBounds(10, 1690, 380, 23);

        jLabel303.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel303.setText("Status Psikologis");
        jLabel303.setName("jLabel303"); // NOI18N
        FormInput.add(jLabel303);
        jLabel303.setBounds(44, 1740, 95, 23);

        StatusPsikologis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tenang", "Cemas", "Takut", "Marah", "Sedih", "Gelisah", "Lainnya" }));
        StatusPsikologis.setName("StatusPsikologis"); // NOI18N
        StatusPsikologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusPsikologisKeyPressed(evt);
            }
        });
        FormInput.add(StatusPsikologis);
        StatusPsikologis.setBounds(137, 1740, 80, 23);

        KetPsikologis.setFocusTraversalPolicyProvider(true);
        KetPsikologis.setName("KetPsikologis"); // NOI18N
        KetPsikologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetPsikologisKeyPressed(evt);
            }
        });
        FormInput.add(KetPsikologis);
        KetPsikologis.setBounds(220, 1740, 184, 23);

        jLabel304.setText("Hubungan Dengan Keluarga :");
        jLabel304.setName("jLabel304"); // NOI18N
        FormInput.add(jLabel304);
        jLabel304.setBounds(409, 1710, 160, 23);

        HubunganKeluarga.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Baik", "Tidak Baik" }));
        HubunganKeluarga.setName("HubunganKeluarga"); // NOI18N
        HubunganKeluarga.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HubunganKeluargaKeyPressed(evt);
            }
        });
        FormInput.add(HubunganKeluarga);
        HubunganKeluarga.setBounds(573, 1710, 90, 23);

        jLabel306.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel306.setText("Tinggal Dengan");
        jLabel306.setName("jLabel306"); // NOI18N
        FormInput.add(jLabel306);
        jLabel306.setBounds(44, 1710, 90, 23);

        TinggalDengan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Sendiri", "Suami/Istri", "Anak", "Orang Tua", "Lainnya" }));
        TinggalDengan.setName("TinggalDengan"); // NOI18N
        TinggalDengan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TinggalDenganKeyPressed(evt);
            }
        });
        FormInput.add(TinggalDengan);
        TinggalDengan.setBounds(131, 1710, 95, 23);

        KetTinggalDengan.setFocusTraversalPolicyProvider(true);
        KetTinggalDengan.setName("KetTinggalDengan"); // NOI18N
        KetTinggalDengan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetTinggalDenganKeyPressed(evt);
            }
        });
        FormInput.add(KetTinggalDengan);
        KetTinggalDengan.setBounds(229, 1710, 165, 23);

        jLabel307.setText("Agama :");
        jLabel307.setName("jLabel307"); // NOI18N
        FormInput.add(jLabel307);
        jLabel307.setBounds(677, 1710, 57, 23);

        Agama.setEditable(false);
        Agama.setHighlighter(null);
        Agama.setName("Agama"); // NOI18N
        FormInput.add(Agama);
        Agama.setBounds(738, 1710, 116, 23);

        jLabel309.setText("Kebutuhan Spiritual/Ibadah :");
        jLabel309.setName("jLabel309"); // NOI18N
        FormInput.add(jLabel309);
        jLabel309.setBounds(423, 1740, 151, 23);

        KebutuhanSpiritual.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        KebutuhanSpiritual.setName("KebutuhanSpiritual"); // NOI18N
        KebutuhanSpiritual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KebutuhanSpiritualKeyPressed(evt);
            }
        });
        FormInput.add(KebutuhanSpiritual);
        KebutuhanSpiritual.setBounds(578, 1740, 90, 23);

        KetKebutuhanSpiritual.setFocusTraversalPolicyProvider(true);
        KetKebutuhanSpiritual.setName("KetKebutuhanSpiritual"); // NOI18N
        KetKebutuhanSpiritual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKebutuhanSpiritualKeyPressed(evt);
            }
        });
        FormInput.add(KetKebutuhanSpiritual);
        KetKebutuhanSpiritual.setBounds(671, 1740, 183, 23);

        jLabel311.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel311.setText("Nilai/Kepercayaan Perawatan");
        jLabel311.setName("jLabel311"); // NOI18N
        FormInput.add(jLabel311);
        jLabel311.setBounds(44, 1770, 156, 23);

        NilaiKepercayaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        NilaiKepercayaan.setName("NilaiKepercayaan"); // NOI18N
        NilaiKepercayaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NilaiKepercayaanKeyPressed(evt);
            }
        });
        FormInput.add(NilaiKepercayaan);
        NilaiKepercayaan.setBounds(198, 1770, 90, 23);

        KetNilaiKepercayaan.setFocusTraversalPolicyProvider(true);
        KetNilaiKepercayaan.setName("KetNilaiKepercayaan"); // NOI18N
        KetNilaiKepercayaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetNilaiKepercayaanKeyPressed(evt);
            }
        });
        FormInput.add(KetNilaiKepercayaan);
        KetNilaiKepercayaan.setBounds(291, 1770, 157, 23);

        jLabel313.setText("Pekerjaan :");
        jLabel313.setName("jLabel313"); // NOI18N
        FormInput.add(jLabel313);
        jLabel313.setBounds(467, 1770, 65, 23);

        Pekerjaan.setEditable(false);
        Pekerjaan.setHighlighter(null);
        Pekerjaan.setName("Pekerjaan"); // NOI18N
        FormInput.add(Pekerjaan);
        Pekerjaan.setBounds(536, 1770, 107, 23);

        jLabel314.setText("Cara Bayar :");
        jLabel314.setName("jLabel314"); // NOI18N
        FormInput.add(jLabel314);
        jLabel314.setBounds(657, 1770, 76, 23);

        CaraBayar.setEditable(false);
        CaraBayar.setHighlighter(null);
        CaraBayar.setName("CaraBayar"); // NOI18N
        FormInput.add(CaraBayar);
        CaraBayar.setBounds(737, 1770, 117, 23);

        KendalaBiaya.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KendalaBiaya.setName("KendalaBiaya"); // NOI18N
        KendalaBiaya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KendalaBiayaKeyPressed(evt);
            }
        });
        FormInput.add(KendalaBiaya);
        KendalaBiaya.setBounds(123, 1800, 70, 23);

        jLabel315.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel315.setText("Kendala Biaya");
        jLabel315.setName("jLabel315"); // NOI18N
        FormInput.add(jLabel315);
        jLabel315.setBounds(44, 1800, 82, 23);

        KetKendalaBiaya.setFocusTraversalPolicyProvider(true);
        KetKendalaBiaya.setName("KetKendalaBiaya"); // NOI18N
        KetKendalaBiaya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKendalaBiayaKeyPressed(evt);
            }
        });
        FormInput.add(KetKendalaBiaya);
        KetKendalaBiaya.setBounds(196, 1800, 266, 23);

        jLabel317.setText("Personal Hygiene :");
        jLabel317.setName("jLabel317"); // NOI18N
        FormInput.add(jLabel317);
        jLabel317.setBounds(482, 1800, 101, 23);

        PersonalHygiene.setFocusTraversalPolicyProvider(true);
        PersonalHygiene.setName("PersonalHygiene"); // NOI18N
        PersonalHygiene.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PersonalHygieneKeyPressed(evt);
            }
        });
        FormInput.add(PersonalHygiene);
        PersonalHygiene.setBounds(587, 1800, 267, 23);

        KebutuhanTidur.setFocusTraversalPolicyProvider(true);
        KebutuhanTidur.setName("KebutuhanTidur"); // NOI18N
        KebutuhanTidur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KebutuhanTidurKeyPressed(evt);
            }
        });
        FormInput.add(KebutuhanTidur);
        KebutuhanTidur.setBounds(135, 1830, 327, 23);

        jLabel318.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel318.setText("Kebutuhan Tidur");
        jLabel318.setName("jLabel318"); // NOI18N
        FormInput.add(jLabel318);
        jLabel318.setBounds(44, 1830, 95, 23);

        jSeparator9.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator9.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator9.setName("jSeparator9"); // NOI18N
        FormInput.add(jSeparator9);
        jSeparator9.setBounds(0, 1860, 880, 1);

        jLabel319.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel319.setText("V. PEMERIKSAAN PENUNJANG");
        jLabel319.setName("jLabel319"); // NOI18N
        FormInput.add(jLabel319);
        jLabel319.setBounds(10, 1860, 380, 23);

        jLabel320.setText(":");
        jLabel320.setName("jLabel320"); // NOI18N
        FormInput.add(jLabel320);
        jLabel320.setBounds(0, 1880, 116, 23);

        jLabel321.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel321.setText("Laboratorium");
        jLabel321.setName("jLabel321"); // NOI18N
        FormInput.add(jLabel321);
        jLabel321.setBounds(44, 1880, 80, 23);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane2.setName("scrollPane2"); // NOI18N

        Laboratorium.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Laboratorium.setColumns(20);
        Laboratorium.setRows(5);
        Laboratorium.setName("Laboratorium"); // NOI18N
        Laboratorium.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LaboratoriumKeyPressed(evt);
            }
        });
        scrollPane2.setViewportView(Laboratorium);

        FormInput.add(scrollPane2);
        scrollPane2.setBounds(120, 1880, 734, 43);

        jLabel323.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel323.setText("Radiologi");
        jLabel323.setName("jLabel323"); // NOI18N
        FormInput.add(jLabel323);
        jLabel323.setBounds(44, 1930, 60, 23);

        jLabel322.setText(":");
        jLabel322.setName("jLabel322"); // NOI18N
        FormInput.add(jLabel322);
        jLabel322.setBounds(0, 1930, 97, 23);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        Radiologi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Radiologi.setColumns(20);
        Radiologi.setRows(5);
        Radiologi.setName("Radiologi"); // NOI18N
        Radiologi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RadiologiKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(Radiologi);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(101, 1930, 753, 43);

        jSeparator10.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator10.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator10.setName("jSeparator10"); // NOI18N
        FormInput.add(jSeparator10);
        jSeparator10.setBounds(0, 1980, 880, 1);

        jLabel324.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel324.setText("VI. KEBUTUHAN EDUKASI DAN KOMUNIKASI");
        jLabel324.setName("jLabel324"); // NOI18N
        FormInput.add(jLabel324);
        jLabel324.setBounds(10, 1980, 380, 23);

        jLabel325.setText(":");
        jLabel325.setName("jLabel325"); // NOI18N
        FormInput.add(jLabel325);
        jLabel325.setBounds(0, 2000, 82, 23);

        jLabel326.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel326.setText("Bicara");
        jLabel326.setName("jLabel326"); // NOI18N
        FormInput.add(jLabel326);
        jLabel326.setBounds(44, 2000, 32, 23);

        Bicara.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Gangguan Bicara" }));
        Bicara.setName("Bicara"); // NOI18N
        Bicara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BicaraKeyPressed(evt);
            }
        });
        FormInput.add(Bicara);
        Bicara.setBounds(86, 2000, 125, 23);

        KetBicara.setFocusTraversalPolicyProvider(true);
        KetBicara.setName("KetBicara"); // NOI18N
        KetBicara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetBicaraKeyPressed(evt);
            }
        });
        FormInput.add(KetBicara);
        KetBicara.setBounds(214, 2000, 144, 23);

        jLabel327.setText("Bahasa Sehari-hari :");
        jLabel327.setName("jLabel327"); // NOI18N
        FormInput.add(jLabel327);
        jLabel327.setBounds(378, 2000, 104, 23);

        Bahasa.setEditable(false);
        Bahasa.setHighlighter(null);
        Bahasa.setName("Bahasa"); // NOI18N
        FormInput.add(Bahasa);
        Bahasa.setBounds(486, 2000, 116, 23);

        BahasaAktif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Aktif", "Pasif" }));
        BahasaAktif.setName("BahasaAktif"); // NOI18N
        BahasaAktif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BahasaAktifKeyPressed(evt);
            }
        });
        FormInput.add(BahasaAktif);
        BahasaAktif.setBounds(605, 2000, 70, 23);

        jLabel328.setText(":");
        jLabel328.setName("jLabel328"); // NOI18N
        FormInput.add(jLabel328);
        jLabel328.setBounds(0, 2030, 138, 23);

        jLabel329.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel329.setText("Perlu Penerjemah");
        jLabel329.setName("jLabel329"); // NOI18N
        FormInput.add(jLabel329);
        jLabel329.setBounds(44, 2030, 88, 23);

        Penerjemah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Penerjemah.setName("Penerjemah"); // NOI18N
        Penerjemah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenerjemahKeyPressed(evt);
            }
        });
        FormInput.add(Penerjemah);
        Penerjemah.setBounds(142, 2030, 70, 23);

        KetPenerjemah.setFocusTraversalPolicyProvider(true);
        KetPenerjemah.setName("KetPenerjemah"); // NOI18N
        KetPenerjemah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetPenerjemahKeyPressed(evt);
            }
        });
        FormInput.add(KetPenerjemah);
        KetPenerjemah.setBounds(215, 2030, 206, 23);

        jLabel330.setText("Bahasa Isyarat :");
        jLabel330.setName("jLabel330"); // NOI18N
        FormInput.add(jLabel330);
        jLabel330.setBounds(695, 2000, 85, 23);

        BahasaIsyarat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BahasaIsyarat.setName("BahasaIsyarat"); // NOI18N
        BahasaIsyarat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BahasaIsyaratKeyPressed(evt);
            }
        });
        FormInput.add(BahasaIsyarat);
        BahasaIsyarat.setBounds(784, 2000, 70, 23);

        jLabel331.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel331.setText("Hambatan Belajar/Menerima Edukasi :");
        jLabel331.setName("jLabel331"); // NOI18N
        FormInput.add(jLabel331);
        jLabel331.setBounds(44, 2060, 400, 23);

        jLabel332.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel332.setText("Bahasa");
        jLabel332.setName("jLabel332"); // NOI18N
        FormInput.add(jLabel332);
        jLabel332.setBounds(99, 2080, 50, 23);

        HambatanBahasa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanBahasa.setName("HambatanBahasa"); // NOI18N
        HambatanBahasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanBahasaKeyPressed(evt);
            }
        });
        FormInput.add(HambatanBahasa);
        HambatanBahasa.setBounds(145, 2080, 70, 23);

        jLabel333.setText("Cemas :");
        jLabel333.setName("jLabel333"); // NOI18N
        FormInput.add(jLabel333);
        jLabel333.setBounds(241, 2080, 46, 23);

        HambatanCemas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanCemas.setName("HambatanCemas"); // NOI18N
        HambatanCemas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanCemasKeyPressed(evt);
            }
        });
        FormInput.add(HambatanCemas);
        HambatanCemas.setBounds(291, 2080, 70, 23);

        jLabel334.setText("Kognitif :");
        jLabel334.setName("jLabel334"); // NOI18N
        FormInput.add(jLabel334);
        jLabel334.setBounds(386, 2080, 50, 23);

        HambatanKognitif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanKognitif.setName("HambatanKognitif"); // NOI18N
        HambatanKognitif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanKognitifKeyPressed(evt);
            }
        });
        FormInput.add(HambatanKognitif);
        HambatanKognitif.setBounds(440, 2080, 70, 23);

        jLabel335.setText("Pendengaran :");
        jLabel335.setName("jLabel335"); // NOI18N
        FormInput.add(jLabel335);
        jLabel335.setBounds(535, 2080, 77, 23);

        HambatanPendengaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanPendengaran.setName("HambatanPendengaran"); // NOI18N
        HambatanPendengaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanPendengaranKeyPressed(evt);
            }
        });
        FormInput.add(HambatanPendengaran);
        HambatanPendengaran.setBounds(616, 2080, 70, 23);

        jLabel336.setText("Penglihatan :");
        jLabel336.setName("jLabel336"); // NOI18N
        FormInput.add(jLabel336);
        jLabel336.setBounds(710, 2080, 70, 23);

        HambatanPenglihatan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanPenglihatan.setName("HambatanPenglihatan"); // NOI18N
        HambatanPenglihatan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanPenglihatanKeyPressed(evt);
            }
        });
        FormInput.add(HambatanPenglihatan);
        HambatanPenglihatan.setBounds(784, 2080, 70, 23);

        jLabel337.setText("Emosi :");
        jLabel337.setName("jLabel337"); // NOI18N
        FormInput.add(jLabel337);
        jLabel337.setBounds(453, 2140, 42, 23);

        HambatanEmosi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanEmosi.setName("HambatanEmosi"); // NOI18N
        HambatanEmosi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanEmosiKeyPressed(evt);
            }
        });
        FormInput.add(HambatanEmosi);
        HambatanEmosi.setBounds(499, 2140, 70, 23);

        jLabel338.setText("Hilang Memori :");
        jLabel338.setName("jLabel338"); // NOI18N
        FormInput.add(jLabel338);
        jLabel338.setBounds(276, 2110, 83, 23);

        HambatanHilangMemori.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanHilangMemori.setName("HambatanHilangMemori"); // NOI18N
        HambatanHilangMemori.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanHilangMemoriKeyPressed(evt);
            }
        });
        FormInput.add(HambatanHilangMemori);
        HambatanHilangMemori.setBounds(363, 2110, 70, 23);

        jLabel339.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel339.setText("Motivasi Buruk");
        jLabel339.setName("jLabel339"); // NOI18N
        FormInput.add(jLabel339);
        jLabel339.setBounds(99, 2110, 80, 23);

        HambatanMotivasiBuruk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanMotivasiBuruk.setName("HambatanMotivasiBuruk"); // NOI18N
        HambatanMotivasiBuruk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanMotivasiBurukKeyPressed(evt);
            }
        });
        FormInput.add(HambatanMotivasiBuruk);
        HambatanMotivasiBuruk.setBounds(180, 2110, 70, 23);

        jLabel340.setText("Kesulitan Bicara :");
        jLabel340.setName("jLabel340"); // NOI18N
        FormInput.add(jLabel340);
        jLabel340.setBounds(459, 2110, 90, 23);

        HambatanKesulitanBicara.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanKesulitanBicara.setName("HambatanKesulitanBicara"); // NOI18N
        HambatanKesulitanBicara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanKesulitanBicaraKeyPressed(evt);
            }
        });
        FormInput.add(HambatanKesulitanBicara);
        HambatanKesulitanBicara.setBounds(553, 2110, 70, 23);

        jLabel341.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel341.setText("Keterbatasan Fisik");
        jLabel341.setName("jLabel341"); // NOI18N
        FormInput.add(jLabel341);
        jLabel341.setBounds(99, 2140, 110, 23);

        HambatanKeterbatasanFisik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanKeterbatasanFisik.setName("HambatanKeterbatasanFisik"); // NOI18N
        HambatanKeterbatasanFisik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanKeterbatasanFisikKeyPressed(evt);
            }
        });
        FormInput.add(HambatanKeterbatasanFisik);
        HambatanKeterbatasanFisik.setBounds(200, 2140, 70, 23);

        jLabel342.setText("Buta Huruf :");
        jLabel342.setName("jLabel342"); // NOI18N
        FormInput.add(jLabel342);
        jLabel342.setBounds(291, 2140, 66, 23);

        HambatanButaHuruf.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanButaHuruf.setName("HambatanButaHuruf"); // NOI18N
        HambatanButaHuruf.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanButaHurufKeyPressed(evt);
            }
        });
        FormInput.add(HambatanButaHuruf);
        HambatanButaHuruf.setBounds(361, 2140, 70, 23);

        jLabel343.setText("Budaya/Spiritual/Agama :");
        jLabel343.setName("jLabel343"); // NOI18N
        FormInput.add(jLabel343);
        jLabel343.setBounds(650, 2110, 130, 23);

        HambatanBudaya.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanBudaya.setName("HambatanBudaya"); // NOI18N
        HambatanBudaya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanBudayaKeyPressed(evt);
            }
        });
        FormInput.add(HambatanBudaya);
        HambatanBudaya.setBounds(784, 2110, 70, 23);

        jLabel344.setText("Lain-lain :");
        jLabel344.setName("jLabel344"); // NOI18N
        FormInput.add(jLabel344);
        jLabel344.setBounds(591, 2140, 54, 23);

        KetHambatan.setFocusTraversalPolicyProvider(true);
        KetHambatan.setName("KetHambatan"); // NOI18N
        KetHambatan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetHambatanKeyPressed(evt);
            }
        });
        FormInput.add(KetHambatan);
        KetHambatan.setBounds(649, 2140, 205, 23);

        jLabel345.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel345.setText("Cara Belajar Yang Disukai :");
        jLabel345.setName("jLabel345"); // NOI18N
        FormInput.add(jLabel345);
        jLabel345.setBounds(44, 2170, 400, 23);

        BelajarMenulis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarMenulis.setName("BelajarMenulis"); // NOI18N
        BelajarMenulis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarMenulisKeyPressed(evt);
            }
        });
        FormInput.add(BelajarMenulis);
        BelajarMenulis.setBounds(147, 2190, 70, 23);

        jLabel346.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel346.setText("Menulis");
        jLabel346.setName("jLabel346"); // NOI18N
        FormInput.add(jLabel346);
        jLabel346.setBounds(99, 2190, 70, 23);

        jLabel347.setText("Diskusi :");
        jLabel347.setName("jLabel347"); // NOI18N
        FormInput.add(jLabel347);
        jLabel347.setBounds(240, 2190, 47, 23);

        BelajarDiskusi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarDiskusi.setName("BelajarDiskusi"); // NOI18N
        BelajarDiskusi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarDiskusiKeyPressed(evt);
            }
        });
        FormInput.add(BelajarDiskusi);
        BelajarDiskusi.setBounds(291, 2190, 70, 23);

        jLabel348.setText("Mendengar :");
        jLabel348.setName("jLabel348"); // NOI18N
        FormInput.add(jLabel348);
        jLabel348.setBounds(384, 2190, 68, 23);

        BelajarMendengar.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarMendengar.setName("BelajarMendengar"); // NOI18N
        BelajarMendengar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarMendengarKeyPressed(evt);
            }
        });
        FormInput.add(BelajarMendengar);
        BelajarMendengar.setBounds(456, 2190, 70, 23);

        BelajarDemonstrasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarDemonstrasi.setName("BelajarDemonstrasi"); // NOI18N
        BelajarDemonstrasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarDemonstrasiKeyPressed(evt);
            }
        });
        FormInput.add(BelajarDemonstrasi);
        BelajarDemonstrasi.setBounds(171, 2220, 70, 23);

        jLabel349.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel349.setText("Demonstrasi");
        jLabel349.setName("jLabel349"); // NOI18N
        FormInput.add(jLabel349);
        jLabel349.setBounds(99, 2220, 90, 23);

        jLabel350.setText("Membaca :");
        jLabel350.setName("jLabel350"); // NOI18N
        FormInput.add(jLabel350);
        jLabel350.setBounds(549, 2190, 60, 23);

        BelajarMembaca.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarMembaca.setName("BelajarMembaca"); // NOI18N
        BelajarMembaca.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarMembacaKeyPressed(evt);
            }
        });
        FormInput.add(BelajarMembaca);
        BelajarMembaca.setBounds(613, 2190, 70, 23);

        jLabel351.setText("Audio/Visual :");
        jLabel351.setName("jLabel351"); // NOI18N
        FormInput.add(jLabel351);
        jLabel351.setBounds(707, 2190, 73, 23);

        BelajarAudioVisual.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarAudioVisual.setName("BelajarAudioVisual"); // NOI18N
        BelajarAudioVisual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarAudioVisualKeyPressed(evt);
            }
        });
        FormInput.add(BelajarAudioVisual);
        BelajarAudioVisual.setBounds(784, 2190, 70, 23);

        jLabel353.setText("Pendidikan P.J. :");
        jLabel353.setName("jLabel353"); // NOI18N
        FormInput.add(jLabel353);
        jLabel353.setBounds(445, 2030, 87, 23);

        PendidikanPJ.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "TK", "SD", "SMP", "SLTA", "Akademi/PT", "Pasca Sarjana", "Lain-lain" }));
        PendidikanPJ.setName("PendidikanPJ"); // NOI18N
        PendidikanPJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PendidikanPJKeyPressed(evt);
            }
        });
        FormInput.add(PendidikanPJ);
        PendidikanPJ.setBounds(536, 2030, 110, 23);

        KetPendidikanPJ.setFocusTraversalPolicyProvider(true);
        KetPendidikanPJ.setName("KetPendidikanPJ"); // NOI18N
        KetPendidikanPJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetPendidikanPJKeyPressed(evt);
            }
        });
        FormInput.add(KetPendidikanPJ);
        KetPendidikanPJ.setBounds(649, 2030, 205, 23);

        jLabel355.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel355.setText("Informasi Yang Diinginkan :");
        jLabel355.setName("jLabel355"); // NOI18N
        FormInput.add(jLabel355);
        jLabel355.setBounds(44, 2250, 400, 23);

        jLabel900.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel900.setText("Proses Penyakit");
        jLabel900.setName("jLabel900"); // NOI18N
        FormInput.add(jLabel900);
        jLabel900.setBounds(99, 2270, 90, 23);

        InfoProsesPenyakit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        InfoProsesPenyakit.setName("InfoProsesPenyakit"); // NOI18N
        InfoProsesPenyakit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InfoProsesPenyakitKeyPressed(evt);
            }
        });
        FormInput.add(InfoProsesPenyakit);
        InfoProsesPenyakit.setBounds(186, 2270, 70, 23);

        jLabel356.setText("Terapi/Obat :");
        jLabel356.setName("jLabel356"); // NOI18N
        FormInput.add(jLabel356);
        jLabel356.setBounds(279, 2270, 71, 23);

        InfoTerapiObat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        InfoTerapiObat.setName("InfoTerapiObat"); // NOI18N
        InfoTerapiObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InfoTerapiObatKeyPressed(evt);
            }
        });
        FormInput.add(InfoTerapiObat);
        InfoTerapiObat.setBounds(354, 2270, 70, 23);

        jLabel357.setText("Lain-lain :");
        jLabel357.setName("jLabel357"); // NOI18N
        FormInput.add(jLabel357);
        jLabel357.setBounds(448, 2270, 54, 23);

        KetInfoLainnya.setFocusTraversalPolicyProvider(true);
        KetInfoLainnya.setName("KetInfoLainnya"); // NOI18N
        KetInfoLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetInfoLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(KetInfoLainnya);
        KetInfoLainnya.setBounds(506, 2270, 348, 23);

        jSeparator11.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator11.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator11.setName("jSeparator11"); // NOI18N
        FormInput.add(jSeparator11);
        jSeparator11.setBounds(0, 2300, 880, 1);

        jLabel358.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel358.setText("VII. RISIKO JATUH (SKALA MORSE)");
        jLabel358.setName("jLabel358"); // NOI18N
        FormInput.add(jLabel358);
        jLabel358.setBounds(10, 2300, 380, 23);

        jLabel363.setText("Skala :");
        jLabel363.setName("jLabel363"); // NOI18N
        FormInput.add(jLabel363);
        jLabel363.setBounds(320, 2320, 80, 23);

        jLabel364.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel364.setText("1. Riwayat Jatuh");
        jLabel364.setName("jLabel364"); // NOI18N
        FormInput.add(jLabel364);
        jLabel364.setBounds(44, 2320, 300, 23);

        SkalaMorse1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaMorse1.setName("SkalaMorse1"); // NOI18N
        SkalaMorse1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMorse1ItemStateChanged(evt);
            }
        });
        SkalaMorse1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMorse1KeyPressed(evt);
            }
        });
        FormInput.add(SkalaMorse1);
        SkalaMorse1.setBounds(404, 2320, 290, 23);

        jLabel365.setText("Nilai :");
        jLabel365.setName("jLabel365"); // NOI18N
        FormInput.add(jLabel365);
        jLabel365.setBounds(715, 2320, 75, 23);

        NilaiMorse1.setEditable(false);
        NilaiMorse1.setHighlighter(null);
        NilaiMorse1.setName("NilaiMorse1"); // NOI18N
        FormInput.add(NilaiMorse1);
        NilaiMorse1.setBounds(794, 2320, 60, 23);

        jLabel366.setText("Skala :");
        jLabel366.setName("jLabel366"); // NOI18N
        FormInput.add(jLabel366);
        jLabel366.setBounds(320, 2350, 80, 23);

        jLabel367.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel367.setText("2. Diagnosis Sekunder (≥ 2 Diagnosis Medis)");
        jLabel367.setName("jLabel367"); // NOI18N
        FormInput.add(jLabel367);
        jLabel367.setBounds(44, 2350, 300, 23);

        SkalaMorse2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaMorse2.setName("SkalaMorse2"); // NOI18N
        SkalaMorse2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMorse2ItemStateChanged(evt);
            }
        });
        SkalaMorse2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMorse2KeyPressed(evt);
            }
        });
        FormInput.add(SkalaMorse2);
        SkalaMorse2.setBounds(404, 2350, 290, 23);

        jLabel368.setText("Nilai :");
        jLabel368.setName("jLabel368"); // NOI18N
        FormInput.add(jLabel368);
        jLabel368.setBounds(715, 2350, 75, 23);

        NilaiMorse2.setEditable(false);
        NilaiMorse2.setHighlighter(null);
        NilaiMorse2.setName("NilaiMorse2"); // NOI18N
        FormInput.add(NilaiMorse2);
        NilaiMorse2.setBounds(794, 2350, 60, 23);

        jLabel369.setText("Skala :");
        jLabel369.setName("jLabel369"); // NOI18N
        FormInput.add(jLabel369);
        jLabel369.setBounds(320, 2380, 80, 23);

        jLabel370.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel370.setText("3. Alat Bantu");
        jLabel370.setName("jLabel370"); // NOI18N
        FormInput.add(jLabel370);
        jLabel370.setBounds(44, 2380, 300, 23);

        SkalaMorse3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada/Kursi Roda/Perawat/Tirah Baring", "Kruk/Tongkat/Walker", "Berpegangan Pada Perabot" }));
        SkalaMorse3.setName("SkalaMorse3"); // NOI18N
        SkalaMorse3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMorse3ItemStateChanged(evt);
            }
        });
        SkalaMorse3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMorse3KeyPressed(evt);
            }
        });
        FormInput.add(SkalaMorse3);
        SkalaMorse3.setBounds(404, 2380, 290, 23);

        jLabel371.setText("Nilai :");
        jLabel371.setName("jLabel371"); // NOI18N
        FormInput.add(jLabel371);
        jLabel371.setBounds(715, 2380, 75, 23);

        NilaiMorse3.setEditable(false);
        NilaiMorse3.setHighlighter(null);
        NilaiMorse3.setName("NilaiMorse3"); // NOI18N
        FormInput.add(NilaiMorse3);
        NilaiMorse3.setBounds(794, 2380, 60, 23);

        jLabel372.setText("Skala :");
        jLabel372.setName("jLabel372"); // NOI18N
        FormInput.add(jLabel372);
        jLabel372.setBounds(320, 2410, 80, 23);

        jLabel373.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel373.setText("4. Terpasang Infus");
        jLabel373.setName("jLabel373"); // NOI18N
        FormInput.add(jLabel373);
        jLabel373.setBounds(44, 2410, 300, 23);

        SkalaMorse4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaMorse4.setName("SkalaMorse4"); // NOI18N
        SkalaMorse4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMorse4ItemStateChanged(evt);
            }
        });
        SkalaMorse4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMorse4KeyPressed(evt);
            }
        });
        FormInput.add(SkalaMorse4);
        SkalaMorse4.setBounds(404, 2410, 290, 23);

        jLabel374.setText("Nilai :");
        jLabel374.setName("jLabel374"); // NOI18N
        FormInput.add(jLabel374);
        jLabel374.setBounds(715, 2410, 75, 23);

        NilaiMorse4.setEditable(false);
        NilaiMorse4.setHighlighter(null);
        NilaiMorse4.setName("NilaiMorse4"); // NOI18N
        FormInput.add(NilaiMorse4);
        NilaiMorse4.setBounds(794, 2410, 60, 23);

        jLabel375.setText("Skala :");
        jLabel375.setName("jLabel375"); // NOI18N
        FormInput.add(jLabel375);
        jLabel375.setBounds(320, 2440, 80, 23);

        jLabel376.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel376.setText("5. Gaya Berjalan");
        jLabel376.setName("jLabel376"); // NOI18N
        FormInput.add(jLabel376);
        jLabel376.setBounds(44, 2440, 300, 23);

        SkalaMorse5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal/Tirah Baring/Imobilisasi", "Lemah", "Terganggu" }));
        SkalaMorse5.setName("SkalaMorse5"); // NOI18N
        SkalaMorse5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMorse5ItemStateChanged(evt);
            }
        });
        SkalaMorse5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMorse5KeyPressed(evt);
            }
        });
        FormInput.add(SkalaMorse5);
        SkalaMorse5.setBounds(404, 2440, 290, 23);

        jLabel377.setText("Nilai :");
        jLabel377.setName("jLabel377"); // NOI18N
        FormInput.add(jLabel377);
        jLabel377.setBounds(715, 2440, 75, 23);

        NilaiMorse5.setEditable(false);
        NilaiMorse5.setHighlighter(null);
        NilaiMorse5.setName("NilaiMorse5"); // NOI18N
        FormInput.add(NilaiMorse5);
        NilaiMorse5.setBounds(794, 2440, 60, 23);

        jLabel378.setText("Skala :");
        jLabel378.setName("jLabel378"); // NOI18N
        FormInput.add(jLabel378);
        jLabel378.setBounds(320, 2470, 80, 23);

        jLabel379.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel379.setText("6. Status Mental");
        jLabel379.setName("jLabel379"); // NOI18N
        FormInput.add(jLabel379);
        jLabel379.setBounds(44, 2470, 300, 23);

        SkalaMorse6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Sadar Akan Kemampuan Diri Sendiri", "Sering Lupa Akan Keterbatasan Yang Dimiliki" }));
        SkalaMorse6.setName("SkalaMorse6"); // NOI18N
        SkalaMorse6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMorse6ItemStateChanged(evt);
            }
        });
        SkalaMorse6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMorse6KeyPressed(evt);
            }
        });
        FormInput.add(SkalaMorse6);
        SkalaMorse6.setBounds(404, 2470, 290, 23);

        jLabel380.setText("Nilai :");
        jLabel380.setName("jLabel380"); // NOI18N
        FormInput.add(jLabel380);
        jLabel380.setBounds(715, 2470, 75, 23);

        NilaiMorse6.setEditable(false);
        NilaiMorse6.setHighlighter(null);
        NilaiMorse6.setName("NilaiMorse6"); // NOI18N
        FormInput.add(NilaiMorse6);
        NilaiMorse6.setBounds(794, 2470, 60, 23);

        jLabel381.setText("Total :");
        jLabel381.setName("jLabel381"); // NOI18N
        FormInput.add(jLabel381);
        jLabel381.setBounds(715, 2500, 75, 23);

        TotalMorse.setEditable(false);
        TotalMorse.setHighlighter(null);
        TotalMorse.setName("TotalMorse"); // NOI18N
        FormInput.add(TotalMorse);
        TotalMorse.setBounds(794, 2500, 60, 23);

        KategoriMorse.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        KategoriMorse.setText("Tingkat Resiko : Risiko Rendah (0-24), Tindakan : Intervensi pencegahan risiko jatuh standar");
        KategoriMorse.setName("KategoriMorse"); // NOI18N
        FormInput.add(KategoriMorse);
        KategoriMorse.setBounds(44, 2500, 640, 23);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 2530, 880, 1);

        jLabel903.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel903.setText("VIII. SKRINING GIZI");
        jLabel903.setName("jLabel903"); // NOI18N
        FormInput.add(jLabel903);
        jLabel903.setBounds(10, 2530, 380, 23);

        TabSkriningGizi.setBackground(new java.awt.Color(255, 255, 254));
        TabSkriningGizi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        TabSkriningGizi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabSkriningGizi.setName("TabSkriningGizi"); // NOI18N

        PanelMST.setBorder(null);
        PanelMST.setName("PanelMST"); // NOI18N
        PanelMST.setLayout(null);

        jLabel386.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel386.setText("1. Apakah ada penurunan BB yang tidak diinginkan selama 6 bulan terakhir ?");
        jLabel386.setName("jLabel386"); // NOI18N
        PanelMST.add(jLabel386);
        jLabel386.setBounds(0, 10, 382, 23);

        SkalaMST1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Tidak Yakin (Baju Lebih Longgar)", "Ya, 1-5 Kg", "Ya, 6-10 Kg", "Ya, 11-15 Kg", "Ya, > 15 Kg", "Ya, Tidak Tahu Berapa Kg" }));
        SkalaMST1.setName("SkalaMST1"); // NOI18N
        SkalaMST1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMST1ItemStateChanged(evt);
            }
        });
        SkalaMST1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMST1KeyPressed(evt);
            }
        });
        PanelMST.add(SkalaMST1);
        SkalaMST1.setBounds(394, 10, 296, 23);

        jLabel387.setText("Skor :");
        jLabel387.setName("jLabel387"); // NOI18N
        PanelMST.add(jLabel387);
        jLabel387.setBounds(701, 10, 40, 23);

        NilaiMST1.setEditable(false);
        NilaiMST1.setHighlighter(null);
        NilaiMST1.setName("NilaiMST1"); // NOI18N
        PanelMST.add(NilaiMST1);
        NilaiMST1.setBounds(745, 10, 60, 23);

        jLabel389.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel389.setText("2. Apakah asupan makan berkurang karena tidak nafsu makan ?");
        jLabel389.setName("jLabel389"); // NOI18N
        PanelMST.add(jLabel389);
        jLabel389.setBounds(0, 40, 382, 23);

        SkalaMST2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaMST2.setName("SkalaMST2"); // NOI18N
        SkalaMST2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMST2ItemStateChanged(evt);
            }
        });
        SkalaMST2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMST2KeyPressed(evt);
            }
        });
        PanelMST.add(SkalaMST2);
        SkalaMST2.setBounds(394, 40, 296, 23);

        jLabel390.setText("Skor :");
        jLabel390.setName("jLabel390"); // NOI18N
        PanelMST.add(jLabel390);
        jLabel390.setBounds(701, 40, 40, 23);

        NilaiMST2.setEditable(false);
        NilaiMST2.setHighlighter(null);
        NilaiMST2.setName("NilaiMST2"); // NOI18N
        PanelMST.add(NilaiMST2);
        NilaiMST2.setBounds(745, 40, 60, 23);

        jLabel392.setText("Total Skor :");
        jLabel392.setName("jLabel392"); // NOI18N
        PanelMST.add(jLabel392);
        jLabel392.setBounds(631, 70, 110, 23);

        TotalMST.setEditable(false);
        TotalMST.setHighlighter(null);
        TotalMST.setName("TotalMST"); // NOI18N
        PanelMST.add(TotalMST);
        TotalMST.setBounds(745, 70, 60, 23);

        KategoriMST.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        KategoriMST.setText("Kategori : Tidak Berisiko Malnutrisi");
        KategoriMST.setName("KategoriMST"); // NOI18N
        PanelMST.add(KategoriMST);
        KategoriMST.setBounds(0, 70, 230, 23);

        jLabel394.setText(":");
        jLabel394.setName("jLabel394"); // NOI18N
        PanelMST.add(jLabel394);
        jLabel394.setBounds(0, 100, 164, 23);

        jLabel395.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel395.setText("Pasien dengan diagnosis khusus");
        jLabel395.setName("jLabel395"); // NOI18N
        PanelMST.add(jLabel395);
        jLabel395.setBounds(0, 100, 170, 23);

        DiagnosisKhusus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DiagnosisKhusus.setName("DiagnosisKhusus"); // NOI18N
        DiagnosisKhusus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisKhususKeyPressed(evt);
            }
        });
        PanelMST.add(DiagnosisKhusus);
        DiagnosisKhusus.setBounds(168, 100, 80, 23);

        KetDiagnosisKhusus.setFocusTraversalPolicyProvider(true);
        KetDiagnosisKhusus.setName("KetDiagnosisKhusus"); // NOI18N
        KetDiagnosisKhusus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetDiagnosisKhususKeyPressed(evt);
            }
        });
        PanelMST.add(KetDiagnosisKhusus);
        KetDiagnosisKhusus.setBounds(251, 100, 554, 23);

        TabSkriningGizi.addTab("Dewasa (MST)", PanelMST);

        ScrollMNA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollMNA.setName("ScrollMNA"); // NOI18N
        ScrollMNA.setOpaque(true);

        PanelMNA.setBorder(null);
        PanelMNA.setName("PanelMNA"); // NOI18N
        PanelMNA.setPreferredSize(new java.awt.Dimension(780, 253));
        PanelMNA.setLayout(null);

        jLabel398.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel398.setText("1. Apakah asupan makan berkurang selama 3 bulan terakhir ?");
        jLabel398.setName("jLabel398"); // NOI18N
        PanelMNA.add(jLabel398);
        jLabel398.setBounds(0, 10, 378, 23);

        jLabel399.setText("Skor :");
        jLabel399.setName("jLabel399"); // NOI18N
        PanelMNA.add(jLabel399);
        jLabel399.setBounds(686, 10, 40, 23);

        jLabel401.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel401.setText("2. Penurunan berat badan selama 3 bulan terakhir");
        jLabel401.setName("jLabel401"); // NOI18N
        PanelMNA.add(jLabel401);
        jLabel401.setBounds(0, 40, 378, 23);

        jLabel402.setText("Skor :");
        jLabel402.setName("jLabel402"); // NOI18N
        PanelMNA.add(jLabel402);
        jLabel402.setBounds(686, 40, 40, 23);

        jLabel404.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel404.setText("3. Mobilitas");
        jLabel404.setName("jLabel404"); // NOI18N
        PanelMNA.add(jLabel404);
        jLabel404.setBounds(0, 70, 378, 23);

        jLabel405.setText("Skor :");
        jLabel405.setName("jLabel405"); // NOI18N
        PanelMNA.add(jLabel405);
        jLabel405.setBounds(686, 70, 40, 23);

        jLabel407.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel407.setText("4. Menderita tekanan psikologis atau penyakit berat dalam 3 bulan terakhir");
        jLabel407.setName("jLabel407"); // NOI18N
        PanelMNA.add(jLabel407);
        jLabel407.setBounds(0, 100, 378, 23);

        jLabel408.setText("Skor :");
        jLabel408.setName("jLabel408"); // NOI18N
        PanelMNA.add(jLabel408);
        jLabel408.setBounds(686, 100, 40, 23);

        jLabel410.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel410.setText("5. Gangguan neuropsikologis");
        jLabel410.setName("jLabel410"); // NOI18N
        PanelMNA.add(jLabel410);
        jLabel410.setBounds(0, 130, 378, 23);

        jLabel411.setText("Skor :");
        jLabel411.setName("jLabel411"); // NOI18N
        PanelMNA.add(jLabel411);
        jLabel411.setBounds(686, 130, 40, 23);

        jLabel413.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel413.setText("6. Indeks Masa Tubuh (IMT)/Lingkar betis");
        jLabel413.setName("jLabel413"); // NOI18N
        PanelMNA.add(jLabel413);
        jLabel413.setBounds(0, 160, 378, 23);

        jLabel414.setText("Skor :");
        jLabel414.setName("jLabel414"); // NOI18N
        PanelMNA.add(jLabel414);
        jLabel414.setBounds(686, 160, 40, 23);

        jLabel416.setText("Total Skor :");
        jLabel416.setName("jLabel416"); // NOI18N
        PanelMNA.add(jLabel416);
        jLabel416.setBounds(616, 190, 110, 23);

        SkalaMNA1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Penurunan Asupan Yang Besar", "Penurunan Asupan Sedang", "Tidak Ada Penurunan Asupan" }));
        SkalaMNA1.setName("SkalaMNA1"); // NOI18N
        SkalaMNA1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMNA1ItemStateChanged(evt);
            }
        });
        SkalaMNA1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMNA1KeyPressed(evt);
            }
        });
        PanelMNA.add(SkalaMNA1);
        SkalaMNA1.setBounds(390, 10, 284, 23);

        SkalaMNA2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Penurunan BB > 3 Kg", "Tidak Diketahui", "Penurunan BB 1-3 Kg", "Tidak Ada Penurunan BB" }));
        SkalaMNA2.setName("SkalaMNA2"); // NOI18N
        SkalaMNA2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMNA2ItemStateChanged(evt);
            }
        });
        SkalaMNA2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMNA2KeyPressed(evt);
            }
        });
        PanelMNA.add(SkalaMNA2);
        SkalaMNA2.setBounds(390, 40, 284, 23);

        SkalaMNA3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Dapat Turun Dari Tempat Tidur/Kursi Roda", "Dapat Turun, Tidak Dapat Berjalan Jauh", "Dapat Berjalan Jauh" }));
        SkalaMNA3.setName("SkalaMNA3"); // NOI18N
        SkalaMNA3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMNA3ItemStateChanged(evt);
            }
        });
        SkalaMNA3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMNA3KeyPressed(evt);
            }
        });
        PanelMNA.add(SkalaMNA3);
        SkalaMNA3.setBounds(390, 70, 284, 23);

        SkalaMNA4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        SkalaMNA4.setName("SkalaMNA4"); // NOI18N
        SkalaMNA4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMNA4ItemStateChanged(evt);
            }
        });
        SkalaMNA4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMNA4KeyPressed(evt);
            }
        });
        PanelMNA.add(SkalaMNA4);
        SkalaMNA4.setBounds(390, 100, 284, 23);

        SkalaMNA5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Demensia Berat", "Demensia Ringan", "Tidak Ada Gangguan" }));
        SkalaMNA5.setName("SkalaMNA5"); // NOI18N
        SkalaMNA5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMNA5ItemStateChanged(evt);
            }
        });
        SkalaMNA5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMNA5KeyPressed(evt);
            }
        });
        PanelMNA.add(SkalaMNA5);
        SkalaMNA5.setBounds(390, 130, 284, 23);

        SkalaMNA6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "IMT < 19", "IMT 19 - < 21", "IMT 21 - < 23", "IMT >= 23", "Lingkar Betis < 31 Cm", "Lingkar Betis >= 31 Cm" }));
        SkalaMNA6.setName("SkalaMNA6"); // NOI18N
        SkalaMNA6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaMNA6ItemStateChanged(evt);
            }
        });
        SkalaMNA6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaMNA6KeyPressed(evt);
            }
        });
        PanelMNA.add(SkalaMNA6);
        SkalaMNA6.setBounds(390, 160, 284, 23);

        NilaiMNA1.setEditable(false);
        NilaiMNA1.setHighlighter(null);
        NilaiMNA1.setName("NilaiMNA1"); // NOI18N
        PanelMNA.add(NilaiMNA1);
        NilaiMNA1.setBounds(730, 10, 60, 23);

        NilaiMNA2.setEditable(false);
        NilaiMNA2.setHighlighter(null);
        NilaiMNA2.setName("NilaiMNA2"); // NOI18N
        PanelMNA.add(NilaiMNA2);
        NilaiMNA2.setBounds(730, 40, 60, 23);

        NilaiMNA3.setEditable(false);
        NilaiMNA3.setHighlighter(null);
        NilaiMNA3.setName("NilaiMNA3"); // NOI18N
        PanelMNA.add(NilaiMNA3);
        NilaiMNA3.setBounds(730, 70, 60, 23);

        NilaiMNA4.setEditable(false);
        NilaiMNA4.setHighlighter(null);
        NilaiMNA4.setName("NilaiMNA4"); // NOI18N
        PanelMNA.add(NilaiMNA4);
        NilaiMNA4.setBounds(730, 100, 60, 23);

        NilaiMNA5.setEditable(false);
        NilaiMNA5.setHighlighter(null);
        NilaiMNA5.setName("NilaiMNA5"); // NOI18N
        PanelMNA.add(NilaiMNA5);
        NilaiMNA5.setBounds(730, 130, 60, 23);

        NilaiMNA6.setEditable(false);
        NilaiMNA6.setHighlighter(null);
        NilaiMNA6.setName("NilaiMNA6"); // NOI18N
        PanelMNA.add(NilaiMNA6);
        NilaiMNA6.setBounds(730, 160, 60, 23);

        TotalMNA.setEditable(false);
        TotalMNA.setHighlighter(null);
        TotalMNA.setName("TotalMNA"); // NOI18N
        PanelMNA.add(TotalMNA);
        TotalMNA.setBounds(730, 190, 60, 23);

        KategoriMNA.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        KategoriMNA.setText("Kategori : Malnutrisi");
        KategoriMNA.setName("KategoriMNA"); // NOI18N
        PanelMNA.add(KategoriMNA);
        KategoriMNA.setBounds(0, 190, 500, 23);

        jLabel901.setText(":");
        jLabel901.setName("jLabel901"); // NOI18N
        PanelMNA.add(jLabel901);
        jLabel901.setBounds(0, 220, 164, 23);

        jLabel902.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel902.setText("Pasien dengan diagnosis khusus");
        jLabel902.setName("jLabel902"); // NOI18N
        PanelMNA.add(jLabel902);
        jLabel902.setBounds(0, 220, 170, 23);

        DiagnosisKhususMNA.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DiagnosisKhususMNA.setName("DiagnosisKhususMNA"); // NOI18N
        DiagnosisKhususMNA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisKhususMNAKeyPressed(evt);
            }
        });
        PanelMNA.add(DiagnosisKhususMNA);
        DiagnosisKhususMNA.setBounds(168, 220, 80, 23);

        KetDiagnosisKhususMNA.setFocusTraversalPolicyProvider(true);
        KetDiagnosisKhususMNA.setName("KetDiagnosisKhususMNA"); // NOI18N
        KetDiagnosisKhususMNA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetDiagnosisKhususMNAKeyPressed(evt);
            }
        });
        PanelMNA.add(KetDiagnosisKhususMNA);
        KetDiagnosisKhususMNA.setBounds(251, 220, 539, 23);

        ScrollMNA.setViewportView(PanelMNA);

        TabSkriningGizi.addTab("Geriatri (MNA-SF)", ScrollMNA);

        FormInput.add(TabSkriningGizi);
        TabSkriningGizi.setBounds(44, 2550, 810, 163);

        jLabel419.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel419.setText("Diberitahukan Ke Ahli Gizi");
        jLabel419.setName("jLabel419"); // NOI18N
        FormInput.add(jLabel419);
        jLabel419.setBounds(44, 2720, 133, 23);

        jLabel418.setText(":");
        jLabel418.setName("jLabel418"); // NOI18N
        FormInput.add(jLabel418);
        jLabel418.setBounds(0, 2720, 177, 23);

        DiberitahukanGizi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DiberitahukanGizi.setName("DiberitahukanGizi"); // NOI18N
        DiberitahukanGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiberitahukanGiziKeyPressed(evt);
            }
        });
        FormInput.add(DiberitahukanGizi);
        DiberitahukanGizi.setBounds(181, 2720, 70, 23);

        jLabel420.setText("Jam :");
        jLabel420.setName("jLabel420"); // NOI18N
        FormInput.add(jLabel420);
        jLabel420.setBounds(270, 2720, 43, 23);

        JamDiberitahukanGizi.setFocusTraversalPolicyProvider(true);
        JamDiberitahukanGizi.setName("JamDiberitahukanGizi"); // NOI18N
        JamDiberitahukanGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamDiberitahukanGiziKeyPressed(evt);
            }
        });
        FormInput.add(JamDiberitahukanGizi);
        JamDiberitahukanGizi.setBounds(317, 2720, 50, 23);

        jLabel422.setText("Dibaca & Diketahui Ahli Gizi :");
        jLabel422.setName("jLabel422"); // NOI18N
        FormInput.add(jLabel422);
        jLabel422.setBounds(514, 2720, 152, 23);

        DibacaAhliGizi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DibacaAhliGizi.setName("DibacaAhliGizi"); // NOI18N
        DibacaAhliGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DibacaAhliGiziKeyPressed(evt);
            }
        });
        FormInput.add(DibacaAhliGizi);
        DibacaAhliGizi.setBounds(670, 2720, 70, 23);

        jLabel423.setText("Jam :");
        jLabel423.setName("jLabel423"); // NOI18N
        FormInput.add(jLabel423);
        jLabel423.setBounds(757, 2720, 43, 23);

        JamDibacaAhliGizi.setFocusTraversalPolicyProvider(true);
        JamDibacaAhliGizi.setName("JamDibacaAhliGizi"); // NOI18N
        JamDibacaAhliGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamDibacaAhliGiziKeyPressed(evt);
            }
        });
        FormInput.add(JamDibacaAhliGizi);
        JamDibacaAhliGizi.setBounds(804, 2720, 50, 23);

        jSeparator12.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator12.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator12.setName("jSeparator12"); // NOI18N
        FormInput.add(jSeparator12);
        jSeparator12.setBounds(0, 2750, 880, 1);

        jLabel424.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel424.setText("IX. SKRINING NYERI");
        jLabel424.setName("jLabel424"); // NOI18N
        FormInput.add(jLabel424);
        jLabel424.setBounds(10, 2750, 380, 23);

        jSeparator15.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator15.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator15.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator15.setName("jSeparator15"); // NOI18N
        FormInput.add(jSeparator15);
        jSeparator15.setBounds(430, 2770, 1, 120);

        PanelWall.setBackground(new java.awt.Color(29, 29, 29));
        PanelWall.setBackgroundImage(new javax.swing.ImageIcon(getClass().getResource("/picture/nyeri.png"))); // NOI18N
        PanelWall.setBackgroundImageType(usu.widget.constan.BackgroundConstan.BACKGROUND_IMAGE_STRECT);
        PanelWall.setPreferredSize(new java.awt.Dimension(200, 200));
        PanelWall.setRound(false);
        PanelWall.setWarna(new java.awt.Color(110, 110, 110));
        PanelWall.setLayout(null);
        FormInput.add(PanelWall);
        PanelWall.setBounds(44, 2770, 380, 113);

        jLabel426.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel426.setText("Keluhan Nyeri");
        jLabel426.setName("jLabel426"); // NOI18N
        FormInput.add(jLabel426);
        jLabel426.setBounds(445, 2770, 79, 23);

        KeluhanNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KeluhanNyeri.setName("KeluhanNyeri"); // NOI18N
        KeluhanNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanNyeriKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanNyeri);
        KeluhanNyeri.setBounds(523, 2770, 70, 23);

        jLabel427.setText(":");
        jLabel427.setName("jLabel427"); // NOI18N
        FormInput.add(jLabel427);
        jLabel427.setBounds(430, 2770, 89, 23);

        AlatUkurNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "WBF", "NRS", "CPOT" }));
        AlatUkurNyeri.setName("AlatUkurNyeri"); // NOI18N
        AlatUkurNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlatUkurNyeriKeyPressed(evt);
            }
        });
        FormInput.add(AlatUkurNyeri);
        AlatUkurNyeri.setBounds(679, 2770, 70, 23);

        jLabel428.setText("Skala :");
        jLabel428.setName("jLabel428"); // NOI18N
        FormInput.add(jLabel428);
        jLabel428.setBounds(771, 2770, 39, 23);

        SkalaNyeri.setFocusTraversalPolicyProvider(true);
        SkalaNyeri.setName("SkalaNyeri"); // NOI18N
        SkalaNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaNyeriKeyPressed(evt);
            }
        });
        FormInput.add(SkalaNyeri);
        SkalaNyeri.setBounds(814, 2770, 40, 23);

        KategoriNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Nyeri", "Nyeri Ringan", "Nyeri Sedang", "Nyeri Berat" }));
        KategoriNyeri.setName("KategoriNyeri"); // NOI18N
        KategoriNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KategoriNyeriKeyPressed(evt);
            }
        });
        FormInput.add(KategoriNyeri);
        KategoriNyeri.setBounds(497, 2800, 103, 23);

        jLabel429.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel429.setText("Kategori");
        jLabel429.setName("jLabel429"); // NOI18N
        FormInput.add(jLabel429);
        jLabel429.setBounds(445, 2800, 79, 23);

        jLabel431.setText("Lokasi :");
        jLabel431.setName("jLabel431"); // NOI18N
        FormInput.add(jLabel431);
        jLabel431.setBounds(609, 2800, 60, 23);

        LokasiNyeri.setFocusTraversalPolicyProvider(true);
        LokasiNyeri.setName("LokasiNyeri"); // NOI18N
        LokasiNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LokasiNyeriKeyPressed(evt);
            }
        });
        FormInput.add(LokasiNyeri);
        LokasiNyeri.setBounds(673, 2800, 181, 23);

        jLabel432.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel432.setText("Nyeri Berpindah");
        jLabel432.setName("jLabel432"); // NOI18N
        FormInput.add(jLabel432);
        jLabel432.setBounds(445, 2830, 94, 23);

        NyeriBerpindah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        NyeriBerpindah.setName("NyeriBerpindah"); // NOI18N
        NyeriBerpindah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NyeriBerpindahKeyPressed(evt);
            }
        });
        FormInput.add(NyeriBerpindah);
        NyeriBerpindah.setBounds(533, 2830, 70, 23);

        jLabel434.setText("Lama Nyeri :");
        jLabel434.setName("jLabel434"); // NOI18N
        FormInput.add(jLabel434);
        jLabel434.setBounds(637, 2830, 68, 23);

        LamaNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "< 3 Bulan - Akut", ">= 3 Bulan - Kronik" }));
        LamaNyeri.setName("LamaNyeri"); // NOI18N
        LamaNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaNyeriKeyPressed(evt);
            }
        });
        FormInput.add(LamaNyeri);
        LamaNyeri.setBounds(709, 2830, 145, 23);

        jLabel435.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel435.setText("Frekuensi Setiap");
        jLabel435.setName("jLabel435"); // NOI18N
        FormInput.add(jLabel435);
        jLabel435.setBounds(445, 2860, 94, 23);

        FrekuensiNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "1-2 Jam", "3-4 Jam" }));
        FrekuensiNyeri.setName("FrekuensiNyeri"); // NOI18N
        FrekuensiNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FrekuensiNyeriKeyPressed(evt);
            }
        });
        FormInput.add(FrekuensiNyeri);
        FrekuensiNyeri.setBounds(538, 2860, 77, 23);

        jLabel436.setText("Selama :");
        jLabel436.setName("jLabel436"); // NOI18N
        FormInput.add(jLabel436);
        jLabel436.setBounds(626, 2860, 70, 23);

        DurasiNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "< 30 Menit", "> 30 Menit" }));
        DurasiNyeri.setName("DurasiNyeri"); // NOI18N
        DurasiNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DurasiNyeriKeyPressed(evt);
            }
        });
        FormInput.add(DurasiNyeri);
        DurasiNyeri.setBounds(700, 2860, 92, 23);

        jLabel437.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel437.setText("Rasa Nyeri :");
        jLabel437.setName("jLabel437"); // NOI18N
        FormInput.add(jLabel437);
        jLabel437.setBounds(44, 2890, 400, 23);

        jLabel438.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel438.setText("Tajam");
        jLabel438.setName("jLabel438"); // NOI18N
        FormInput.add(jLabel438);
        jLabel438.setBounds(99, 2910, 50, 23);

        RasaNyeriTajam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriTajam.setName("RasaNyeriTajam"); // NOI18N
        RasaNyeriTajam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriTajamKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriTajam);
        RasaNyeriTajam.setBounds(140, 2910, 70, 23);

        jLabel439.setText("Tumpul :");
        jLabel439.setName("jLabel439"); // NOI18N
        FormInput.add(jLabel439);
        jLabel439.setBounds(225, 2910, 48, 23);

        RasaNyeriTumpul.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriTumpul.setName("RasaNyeriTumpul"); // NOI18N
        RasaNyeriTumpul.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriTumpulKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriTumpul);
        RasaNyeriTumpul.setBounds(277, 2910, 70, 23);

        jLabel440.setText("Seperti Ditarik :");
        jLabel440.setName("jLabel440"); // NOI18N
        FormInput.add(jLabel440);
        jLabel440.setBounds(700, 2910, 80, 23);

        RasaNyeriDitarik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriDitarik.setName("RasaNyeriDitarik"); // NOI18N
        RasaNyeriDitarik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriDitarikKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriDitarik);
        RasaNyeriDitarik.setBounds(784, 2910, 70, 23);

        jLabel441.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel441.setText("Seperti Ditusuk");
        jLabel441.setName("jLabel441"); // NOI18N
        FormInput.add(jLabel441);
        jLabel441.setBounds(99, 2940, 90, 23);

        RasaNyeriDitusuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriDitusuk.setName("RasaNyeriDitusuk"); // NOI18N
        RasaNyeriDitusuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriDitusukKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriDitusuk);
        RasaNyeriDitusuk.setBounds(184, 2940, 70, 23);

        jLabel442.setText("Seperti Dipukul :");
        jLabel442.setName("jLabel442"); // NOI18N
        FormInput.add(jLabel442);
        jLabel442.setBounds(258, 2940, 100, 23);

        RasaNyeriDipukul.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriDipukul.setName("RasaNyeriDipukul"); // NOI18N
        RasaNyeriDipukul.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriDipukulKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriDipukul);
        RasaNyeriDipukul.setBounds(362, 2940, 70, 23);

        jLabel443.setText("Seperti Dibakar :");
        jLabel443.setName("jLabel443"); // NOI18N
        FormInput.add(jLabel443);
        jLabel443.setBounds(628, 2940, 100, 23);

        RasaNyeriDibakar.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriDibakar.setName("RasaNyeriDibakar"); // NOI18N
        RasaNyeriDibakar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriDibakarKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriDibakar);
        RasaNyeriDibakar.setBounds(732, 2940, 70, 23);

        jLabel444.setText("Seperti Berdenyut :");
        jLabel444.setName("jLabel444"); // NOI18N
        FormInput.add(jLabel444);
        jLabel444.setBounds(450, 2940, 98, 23);

        RasaNyeriBerdenyut.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriBerdenyut.setName("RasaNyeriBerdenyut"); // NOI18N
        RasaNyeriBerdenyut.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriBerdenyutKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriBerdenyut);
        RasaNyeriBerdenyut.setBounds(552, 2940, 70, 23);

        jLabel445.setText("Seperti Ditikam :");
        jLabel445.setName("jLabel445"); // NOI18N
        FormInput.add(jLabel445);
        jLabel445.setBounds(526, 2910, 85, 23);

        RasaNyeriDitikam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriDitikam.setName("RasaNyeriDitikam"); // NOI18N
        RasaNyeriDitikam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriDitikamKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriDitikam);
        RasaNyeriDitikam.setBounds(615, 2910, 70, 23);

        jLabel446.setText("Seperti Kram :");
        jLabel446.setName("jLabel446"); // NOI18N
        FormInput.add(jLabel446);
        jLabel446.setBounds(363, 2910, 74, 23);

        RasaNyeriKram.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RasaNyeriKram.setName("RasaNyeriKram"); // NOI18N
        RasaNyeriKram.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RasaNyeriKramKeyPressed(evt);
            }
        });
        FormInput.add(RasaNyeriKram);
        RasaNyeriKram.setBounds(441, 2910, 70, 23);

        jLabel447.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel447.setText("Memperingan/Memperberat Nyeri :");
        jLabel447.setName("jLabel447"); // NOI18N
        FormInput.add(jLabel447);
        jLabel447.setBounds(44, 2970, 400, 23);

        jLabel448.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel448.setText("Saat Dikompres Hangat/Dingin");
        jLabel448.setName("jLabel448"); // NOI18N
        FormInput.add(jLabel448);
        jLabel448.setBounds(99, 2990, 180, 23);

        PeringanNyeriKompres.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriKompres.setName("PeringanNyeriKompres"); // NOI18N
        PeringanNyeriKompres.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriKompresKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriKompres);
        PeringanNyeriKompres.setBounds(259, 2990, 70, 23);

        jLabel449.setText("Saat Aktivitas Dikurangi/Ditambah :");
        jLabel449.setName("jLabel449"); // NOI18N
        FormInput.add(jLabel449);
        jLabel449.setBounds(329, 2990, 210, 23);

        PeringanNyeriAktivitas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriAktivitas.setName("PeringanNyeriAktivitas"); // NOI18N
        PeringanNyeriAktivitas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriAktivitasKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriAktivitas);
        PeringanNyeriAktivitas.setBounds(543, 2990, 70, 23);

        jLabel466.setText(":");
        jLabel466.setName("jLabel466"); // NOI18N
        FormInput.add(jLabel466);
        jLabel466.setBounds(0, 3020, 190, 23);

        PeringanNyeriMinumObat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriMinumObat.setName("PeringanNyeriMinumObat"); // NOI18N
        PeringanNyeriMinumObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriMinumObatKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriMinumObat);
        PeringanNyeriMinumObat.setBounds(194, 3020, 70, 23);

        jLabel450.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel450.setText("Saat Minum Obat");
        jLabel450.setName("jLabel450"); // NOI18N
        FormInput.add(jLabel450);
        jLabel450.setBounds(99, 3020, 100, 23);

        jLabel451.setText("Saat Berubah Posisi/Tidur :");
        jLabel451.setName("jLabel451"); // NOI18N
        FormInput.add(jLabel451);
        jLabel451.setBounds(610, 2990, 170, 23);

        PeringanNyeriPosisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriPosisi.setName("PeringanNyeriPosisi"); // NOI18N
        PeringanNyeriPosisi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriPosisiKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriPosisi);
        PeringanNyeriPosisi.setBounds(784, 2990, 70, 23);

        jLabel452.setText("Lain-lain :");
        jLabel452.setName("jLabel452"); // NOI18N
        FormInput.add(jLabel452);
        jLabel452.setBounds(298, 3020, 52, 23);

        KetPeringanNyeri.setFocusTraversalPolicyProvider(true);
        KetPeringanNyeri.setName("KetPeringanNyeri"); // NOI18N
        KetPeringanNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetPeringanNyeriKeyPressed(evt);
            }
        });
        FormInput.add(KetPeringanNyeri);
        KetPeringanNyeri.setBounds(354, 3020, 500, 23);

        jSeparator13.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator13.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator13.setName("jSeparator13"); // NOI18N
        FormInput.add(jSeparator13);
        jSeparator13.setBounds(0, 3050, 880, 1);

        Scroll8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 253)));
        Scroll8.setName("Scroll8"); // NOI18N
        Scroll8.setOpaque(true);

        tbMasalahKeperawatan.setName("tbMasalahKeperawatan"); // NOI18N
        tbMasalahKeperawatan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbMasalahKeperawatanMouseClicked(evt);
            }
        });
        tbMasalahKeperawatan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbMasalahKeperawatanKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbMasalahKeperawatanKeyReleased(evt);
            }
        });
        Scroll8.setViewportView(tbMasalahKeperawatan);

        FormInput.add(Scroll8);
        Scroll8.setBounds(10, 3060, 400, 143);

        BtnTambahMasalah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        BtnTambahMasalah.setMnemonic('3');
        BtnTambahMasalah.setToolTipText("Alt+3");
        BtnTambahMasalah.setName("BtnTambahMasalah"); // NOI18N
        BtnTambahMasalah.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnTambahMasalah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahMasalahActionPerformed(evt);
            }
        });
        FormInput.add(BtnTambahMasalah);
        BtnTambahMasalah.setBounds(363, 3210, 28, 23);

        BtnAllMasalah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAllMasalah.setMnemonic('2');
        BtnAllMasalah.setToolTipText("2Alt+2");
        BtnAllMasalah.setName("BtnAllMasalah"); // NOI18N
        BtnAllMasalah.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAllMasalah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllMasalahActionPerformed(evt);
            }
        });
        BtnAllMasalah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllMasalahKeyPressed(evt);
            }
        });
        FormInput.add(BtnAllMasalah);
        BtnAllMasalah.setBounds(331, 3210, 28, 23);

        BtnCariMasalah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariMasalah.setMnemonic('1');
        BtnCariMasalah.setToolTipText("Alt+1");
        BtnCariMasalah.setName("BtnCariMasalah"); // NOI18N
        BtnCariMasalah.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCariMasalah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariMasalahActionPerformed(evt);
            }
        });
        BtnCariMasalah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariMasalahKeyPressed(evt);
            }
        });
        FormInput.add(BtnCariMasalah);
        BtnCariMasalah.setBounds(299, 3210, 28, 23);

        TCariMasalah.setToolTipText("Alt+C");
        TCariMasalah.setName("TCariMasalah"); // NOI18N
        TCariMasalah.setPreferredSize(new java.awt.Dimension(140, 23));
        TCariMasalah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariMasalahKeyPressed(evt);
            }
        });
        FormInput.add(TCariMasalah);
        TCariMasalah.setBounds(80, 3210, 215, 23);

        label12.setText("Key Word :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(60, 23));
        FormInput.add(label12);
        label12.setBounds(16, 3210, 60, 23);

        TabRencanaKeperawatan.setBackground(new java.awt.Color(255, 255, 254));
        TabRencanaKeperawatan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        TabRencanaKeperawatan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRencanaKeperawatan.setName("TabRencanaKeperawatan"); // NOI18N

        panelBiasa1.setName("panelBiasa1"); // NOI18N
        panelBiasa1.setLayout(new java.awt.BorderLayout());

        Scroll9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 253)));
        Scroll9.setName("Scroll9"); // NOI18N
        Scroll9.setOpaque(true);

        tbRencanaKeperawatan.setName("tbRencanaKeperawatan"); // NOI18N
        Scroll9.setViewportView(tbRencanaKeperawatan);

        panelBiasa1.add(Scroll9, java.awt.BorderLayout.CENTER);

        TabRencanaKeperawatan.addTab("Rencana Keperawatan", panelBiasa1);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane5.setName("scrollPane5"); // NOI18N

        Rencana.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Rencana.setColumns(20);
        Rencana.setRows(5);
        Rencana.setName("Rencana"); // NOI18N
        Rencana.setOpaque(true);
        Rencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(Rencana);

        TabRencanaKeperawatan.addTab("Rencana Keperawatan Lainnya", scrollPane5);

        FormInput.add(TabRencanaKeperawatan);
        TabRencanaKeperawatan.setBounds(433, 3060, 420, 143);

        label13.setText("Key Word :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(60, 23));
        FormInput.add(label13);
        label13.setBounds(439, 3210, 60, 23);

        TCariRencana.setToolTipText("Alt+C");
        TCariRencana.setName("TCariRencana"); // NOI18N
        TCariRencana.setPreferredSize(new java.awt.Dimension(215, 23));
        TCariRencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariRencanaKeyPressed(evt);
            }
        });
        FormInput.add(TCariRencana);
        TCariRencana.setBounds(503, 3210, 235, 23);

        BtnCariRencana.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariRencana.setMnemonic('1');
        BtnCariRencana.setToolTipText("Alt+1");
        BtnCariRencana.setName("BtnCariRencana"); // NOI18N
        BtnCariRencana.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCariRencana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariRencanaActionPerformed(evt);
            }
        });
        BtnCariRencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariRencanaKeyPressed(evt);
            }
        });
        FormInput.add(BtnCariRencana);
        BtnCariRencana.setBounds(742, 3210, 28, 23);

        BtnAllRencana.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAllRencana.setMnemonic('2');
        BtnAllRencana.setToolTipText("2Alt+2");
        BtnAllRencana.setName("BtnAllRencana"); // NOI18N
        BtnAllRencana.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAllRencana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllRencanaActionPerformed(evt);
            }
        });
        BtnAllRencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllRencanaKeyPressed(evt);
            }
        });
        FormInput.add(BtnAllRencana);
        BtnAllRencana.setBounds(774, 3210, 28, 23);

        BtnTambahRencana.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        BtnTambahRencana.setMnemonic('3');
        BtnTambahRencana.setToolTipText("Alt+3");
        BtnTambahRencana.setName("BtnTambahRencana"); // NOI18N
        BtnTambahRencana.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnTambahRencana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahRencanaActionPerformed(evt);
            }
        });
        FormInput.add(BtnTambahRencana);
        BtnTambahRencana.setBounds(806, 3210, 28, 23);

        jLabel112.setText(":");
        jLabel112.setName("jLabel112"); // NOI18N
        FormInput.add(jLabel112);
        jLabel112.setBounds(0, 200, 134, 23);

        jLabel454.setText(":");
        jLabel454.setName("jLabel454"); // NOI18N
        FormInput.add(jLabel454);
        jLabel454.setBounds(0, 230, 137, 23);

        jLabel455.setText(":");
        jLabel455.setName("jLabel455"); // NOI18N
        FormInput.add(jLabel455);
        jLabel455.setBounds(0, 370, 168, 23);

        jLabel142.setText(":");
        jLabel142.setName("jLabel142"); // NOI18N
        FormInput.add(jLabel142);
        jLabel142.setBounds(0, 430, 232, 23);

        jLabel149.setText(":");
        jLabel149.setName("jLabel149"); // NOI18N
        FormInput.add(jLabel149);
        jLabel149.setBounds(0, 480, 133, 23);

        jLabel159.setText(":");
        jLabel159.setName("jLabel159"); // NOI18N
        FormInput.add(jLabel159);
        jLabel159.setBounds(0, 540, 119, 23);

        jLabel162.setText(":");
        jLabel162.setName("jLabel162"); // NOI18N
        FormInput.add(jLabel162);
        jLabel162.setBounds(0, 590, 203, 23);

        jLabel456.setText(":");
        jLabel456.setName("jLabel456"); // NOI18N
        FormInput.add(jLabel456);
        jLabel456.setBounds(0, 620, 202, 23);

        jLabel457.setText(":");
        jLabel457.setName("jLabel457"); // NOI18N
        FormInput.add(jLabel457);
        jLabel457.setBounds(0, 1030, 126, 23);

        jLabel458.setText(":");
        jLabel458.setName("jLabel458"); // NOI18N
        FormInput.add(jLabel458);
        jLabel458.setBounds(0, 2080, 141, 23);

        jLabel459.setText(":");
        jLabel459.setName("jLabel459"); // NOI18N
        FormInput.add(jLabel459);
        jLabel459.setBounds(0, 2110, 176, 23);

        jLabel460.setText(":");
        jLabel460.setName("jLabel460"); // NOI18N
        FormInput.add(jLabel460);
        jLabel460.setBounds(0, 2140, 196, 23);

        jLabel461.setText(":");
        jLabel461.setName("jLabel461"); // NOI18N
        FormInput.add(jLabel461);
        jLabel461.setBounds(0, 2190, 143, 23);

        jLabel462.setText(":");
        jLabel462.setName("jLabel462"); // NOI18N
        FormInput.add(jLabel462);
        jLabel462.setBounds(0, 2220, 167, 23);

        jLabel463.setText(":");
        jLabel463.setName("jLabel463"); // NOI18N
        FormInput.add(jLabel463);
        jLabel463.setBounds(0, 2910, 136, 23);

        jLabel464.setText(":");
        jLabel464.setName("jLabel464"); // NOI18N
        FormInput.add(jLabel464);
        jLabel464.setBounds(0, 2940, 180, 23);

        jLabel465.setText(":");
        jLabel465.setName("jLabel465"); // NOI18N
        FormInput.add(jLabel465);
        jLabel465.setBounds(0, 2990, 255, 23);

        jLabel210.setText(":");
        jLabel210.setName("jLabel210"); // NOI18N
        FormInput.add(jLabel210);
        jLabel210.setBounds(0, 830, 167, 23);

        jLabel215.setText(":");
        jLabel215.setName("jLabel215"); // NOI18N
        FormInput.add(jLabel215);
        jLabel215.setBounds(0, 860, 168, 23);

        jLabel220.setText(":");
        jLabel220.setName("jLabel220"); // NOI18N
        FormInput.add(jLabel220);
        jLabel220.setBounds(0, 890, 174, 23);

        jLabel222.setText(":");
        jLabel222.setName("jLabel222"); // NOI18N
        FormInput.add(jLabel222);
        jLabel222.setBounds(0, 920, 218, 23);

        jLabel232.setText(":");
        jLabel232.setName("jLabel232"); // NOI18N
        FormInput.add(jLabel232);
        jLabel232.setBounds(0, 1000, 174, 23);

        jLabel359.setText(":");
        jLabel359.setName("jLabel359"); // NOI18N
        FormInput.add(jLabel359);
        jLabel359.setBounds(0, 1630, 150, 23);

        jLabel360.setText(":");
        jLabel360.setName("jLabel360"); // NOI18N
        FormInput.add(jLabel360);
        jLabel360.setBounds(0, 1660, 109, 23);

        jLabel302.setText(":");
        jLabel302.setName("jLabel302"); // NOI18N
        FormInput.add(jLabel302);
        jLabel302.setBounds(0, 1710, 127, 23);

        jLabel305.setText(":");
        jLabel305.setName("jLabel305"); // NOI18N
        FormInput.add(jLabel305);
        jLabel305.setBounds(0, 1740, 133, 23);

        jLabel308.setText(":");
        jLabel308.setName("jLabel308"); // NOI18N
        FormInput.add(jLabel308);
        jLabel308.setBounds(0, 1770, 194, 23);

        jLabel310.setText(":");
        jLabel310.setName("jLabel310"); // NOI18N
        FormInput.add(jLabel310);
        jLabel310.setBounds(0, 1800, 119, 23);

        jLabel312.setText(":");
        jLabel312.setName("jLabel312"); // NOI18N
        FormInput.add(jLabel312);
        jLabel312.setBounds(0, 1830, 131, 23);

        jLabel467.setText(":");
        jLabel467.setName("jLabel467"); // NOI18N
        FormInput.add(jLabel467);
        jLabel467.setBounds(0, 2270, 182, 23);

        jLabel430.setText("Alat Ukur :");
        jLabel430.setName("jLabel430"); // NOI18N
        FormInput.add(jLabel430);
        jLabel430.setBounds(605, 2770, 70, 23);

        jLabel433.setText(":");
        jLabel433.setName("jLabel433"); // NOI18N
        FormInput.add(jLabel433);
        jLabel433.setBounds(430, 2800, 63, 23);

        jLabel468.setText(":");
        jLabel468.setName("jLabel468"); // NOI18N
        FormInput.add(jLabel468);
        jLabel468.setBounds(430, 2830, 99, 23);

        jLabel469.setText(":");
        jLabel469.setName("jLabel469"); // NOI18N
        FormInput.add(jLabel469);
        jLabel469.setBounds(430, 2860, 103, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Pengkajian", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Asuhan :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "27-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "27-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(LCount);

        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(470, 43));
        PanelAccor.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccor.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setSelected(true);
        ChkAccor.setFocusable(false);
        ChkAccor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor.setName("ChkAccor"); // NOI18N
        ChkAccor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorActionPerformed(evt);
            }
        });
        PanelAccor.add(ChkAccor, java.awt.BorderLayout.WEST);

        FormMenu.setBackground(new java.awt.Color(255, 255, 255));
        FormMenu.setBorder(null);
        FormMenu.setName("FormMenu"); // NOI18N
        FormMenu.setPreferredSize(new java.awt.Dimension(115, 43));
        FormMenu.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        jLabel34.setText("Pasien :");
        jLabel34.setName("jLabel34"); // NOI18N
        jLabel34.setPreferredSize(new java.awt.Dimension(55, 23));
        FormMenu.add(jLabel34);

        TNoRM1.setEditable(false);
        TNoRM1.setHighlighter(null);
        TNoRM1.setName("TNoRM1"); // NOI18N
        TNoRM1.setPreferredSize(new java.awt.Dimension(100, 23));
        FormMenu.add(TNoRM1);

        TPasien1.setEditable(false);
        TPasien1.setBackground(new java.awt.Color(245, 250, 240));
        TPasien1.setHighlighter(null);
        TPasien1.setName("TPasien1"); // NOI18N
        TPasien1.setPreferredSize(new java.awt.Dimension(250, 23));
        FormMenu.add(TPasien1);

        BtnPrint1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item (copy).png"))); // NOI18N
        BtnPrint1.setMnemonic('T');
        BtnPrint1.setToolTipText("Alt+T");
        BtnPrint1.setName("BtnPrint1"); // NOI18N
        BtnPrint1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPrint1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrint1ActionPerformed(evt);
            }
        });
        FormMenu.add(BtnPrint1);

        PanelAccor.add(FormMenu, java.awt.BorderLayout.NORTH);

        FormMasalahRencana.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 254)));
        FormMasalahRencana.setName("FormMasalahRencana"); // NOI18N
        FormMasalahRencana.setLayout(new java.awt.GridLayout(3, 0, 1, 1));

        Scroll7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 254)));
        Scroll7.setName("Scroll7"); // NOI18N
        Scroll7.setOpaque(true);

        tbMasalahDetailMasalah.setName("tbMasalahDetailMasalah"); // NOI18N
        Scroll7.setViewportView(tbMasalahDetailMasalah);

        FormMasalahRencana.add(Scroll7);

        Scroll10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 254)));
        Scroll10.setName("Scroll10"); // NOI18N
        Scroll10.setOpaque(true);

        tbRencanaDetail.setName("tbRencanaDetail"); // NOI18N
        Scroll10.setViewportView(tbRencanaDetail);

        FormMasalahRencana.add(Scroll10);

        scrollPane6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 254)), "Rencana Keperawatan Lainnya :", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollPane6.setName("scrollPane6"); // NOI18N

        DetailRencana.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));
        DetailRencana.setColumns(20);
        DetailRencana.setRows(5);
        DetailRencana.setName("DetailRencana"); // NOI18N
        scrollPane6.setViewportView(DetailRencana);

        FormMasalahRencana.add(scrollPane6);

        PanelAccor.add(FormMasalahRencana, java.awt.BorderLayout.CENTER);

        internalFrame3.add(PanelAccor, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Data Pengkajian", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{
            Valid.pindah(evt,TCari,BtnPetugas);
        }
}//GEN-LAST:event_TNoRwKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnPetugas,"Petugas");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"DPJP");
        }else if(DiagnosisMedis.getText().trim().equals("")){
            Valid.textKosong(DiagnosisMedis,"Diagnosis Medis");
        }else if(KeluhanUtama.getText().trim().equals("")){
            Valid.textKosong(KeluhanUtama,"Keluhan Utama");
        }else{
            if(akses.getkode().equals("Admin Utama")){
                simpan();
            }else{
                if(TanggalRegistrasi.getText().equals("")){
                    TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                }
                if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19))==true){
                    simpan();
                }
            }
        }

}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,Rencana,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString(),Sequel.ambiltanggalsekarang())==true){
                        hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }

}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnPetugas,"Petugas");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"DPJP");
        }else if(DiagnosisMedis.getText().trim().equals("")){
            Valid.textKosong(DiagnosisMedis,"Diagnosis Medis");
        }else if(KeluhanUtama.getText().trim().equals("")){
            Valid.textKosong(KeluhanUtama,"Keluhan Utama");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString(),Sequel.ambiltanggalsekarang())==true){
                            if(TanggalRegistrasi.getText().equals("")){
                                TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                            }
                            if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19))==true){
                                ganti();
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            try{
                File g = new File("file2.css");
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                    ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"+
                    ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi5 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#AA0000;}"+
                    ".isi6 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#FF0000;}"+
                    ".isi7 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#C8C800;}"+
                    ".isi8 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#00AA00;}"+
                    ".isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}"
                );
                bg.close();

                File f;
                BufferedWriter bw;
                StringBuilder htmlContent;

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='8' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN INTENSIF DEWASA (HCU/ICU)<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='9%'><b>PASIEN & PETUGAS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%'><b>I. RIWAYAT KESEHATAN</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='17%'><b>II. PEMERIKSAAN FISIK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>III-IV. FUNGSIONAL & PSIKOSOSIAL</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>V-VI. PENUNJANG & EDUKASI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>VII-VIII. RISIKO JATUH & SKRINING GIZI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>IX. SKRINING NYERI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>MASALAH & RENCANA KEPERAWATAN</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            teksmasalah="";
                            ps2=koneksi.prepareStatement(
                                "select master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif inner join penilaian_awal_keperawatan_intensif_dewasa_masalah on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                                "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah");
                            try {
                                ps2.setString(1,tbObat.getValueAt(i,0).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    teksmasalah=teksmasalah+rs2.getString("nama_masalah")+"<br>";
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
                            teksrencana="";
                            ps2=koneksi.prepareStatement(
                                "select master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif inner join penilaian_awal_keperawatan_intensif_dewasa_rencana on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                                "where penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana");
                            try {
                                ps2.setString(1,tbObat.getValueAt(i,0).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    teksrencana=teksrencana+rs2.getString("rencana_keperawatan")+"<br>";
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
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>No.Rawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>No.RM</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nama Pasien</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tgl.Lahir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>J.K.</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pekerjaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Cara Bayar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tanggal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kode Dokter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>DPJP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Petugas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,10).toString()).append(" ").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Cara Masuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Cara Masuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Anamnesis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Anamnesis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diagnosis Medis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kondisi Saat Tiba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kondisi Tiba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Macam Kasus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kasus Trauma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Hepatitis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Stroke</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Ginjal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Keganasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pernah Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Kapan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Dimana</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Sakit Apa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Riwayat Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obat Yang Saat Ini Digunakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Jamu/Herbal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Akupunktur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Pijat/Massage</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Riwayat Alergi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Merokok</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Batang/Hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alkohol</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Gelas/Hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obat Tidur/Narkoba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Olahraga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Utama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lama Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Mulai Timbul Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sifat Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Deformitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Hilang Fungsi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Kekakuan Sendi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Bengkak/Hematoma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Keterbatasan Gerak</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Faktor Pencetus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Faktor Pencetus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Prognosa/Perjalanan Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pengobatan Yang Telah Dilakukan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kesadaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS E</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS M</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS V</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>TD (mmHg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Suhu (°C)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RR (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>SpO2 (%)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>BB (Kg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>TB (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lingkar Kepala (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bentuk Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Suara Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obstruksi Jalan Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jenis Pernapasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Irama Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Batuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sekret</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pernapasan Cuping Hidung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,97).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penggunaan Ventilator</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,98).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>WSD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,99).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi Karotis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,100).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,101).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,102).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Irama Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,103).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bunyi Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,104).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>CRT (Detik)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,105).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Akral</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,106).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>JVP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,107).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>CVP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,108).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Interpretasi EKG</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,109).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Refleks Fisiologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,110).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Refleks Patologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,111).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Pusing</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,112).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pupil</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,113).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tanda PTIK</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,114).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Curiga Fraktur Cervikal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,115).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tekanan Intrakranial</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,116).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebersihan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,117).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Kencing</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,118).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Produksi Urin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,119).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Intake Oral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,120).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Intake Parenteral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,121).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Bantu Kateter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,122).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Mukosa Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,123).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tenggorokan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,124).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,125).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nyeri Tekan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,126).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Luka Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,127).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jejas Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,128).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peristaltik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,129).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,130).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Konsistensi BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,131).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diet</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,132).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Porsi Makan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,133).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pergerakan Sendi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,134).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kekuatan Otot</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,135).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kelainan Ekstremitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,136).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kelainan Tulang Belakang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,137).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Fraktur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,138).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Traksi/Spalk/Gips</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,139).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sindrom Kompartemen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,140).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,141).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dekubitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,142).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Luka</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,143).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hipoglikemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,144).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hiperglikemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,145).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penciuman</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Aktivitas Sehari-hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Status Psikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,146).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Psikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,147).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hubungan Dengan Keluarga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,148).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,149).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,150).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebutuhan Spiritual/Ibadah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,151).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kebutuhan Spiritual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,152).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai/Kepercayaan Terkait Perawatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,153).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Nilai/Kepercayaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,154).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,155).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,156).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Personal Hygiene</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,157).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebutuhan Tidur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,158).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Laboratorium</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,159).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Radiologi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,160).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,161).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Gangguan Bicara Sejak</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,162).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Aktif/Pasif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,163).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Perlu Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,164).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,165).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Isyarat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,166).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,167).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Cemas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,168).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,169).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,170).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,171).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Emosi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,172).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Hilang Memori</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,173).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Motivasi Buruk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,174).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Kesulitan Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,175).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Keterbatasan Fisik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,176).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Buta Huruf</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,177).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Budaya/Spiritual/Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,178).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,179).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Menulis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,180).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Diskusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,181).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Mendengar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,182).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Demonstrasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,183).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Membaca</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,184).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Audio/Visual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,185).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pendidikan Penanggung Jawab</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,186).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Pendidikan PJ</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,187).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Proses Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,188).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Terapi/Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,189).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,190).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Riwayat Jatuh</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,192).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,193).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Diagnosis Sekunder (>= 2 Diagnosis Medis)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,194).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,195).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Alat Bantu</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,196).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,197).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Terpasang Infus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,198).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,199).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Gaya Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,200).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,201).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Status Mental</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,202).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,203).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor Morse</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,204).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MST Penurunan BB Yang Tidak Diinginkan 6 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,205).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MST 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,206).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MST Asupan Makan Berkurang Karena Nafsu Makan Turun</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,207).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MST 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,208).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor MST</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,209).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pasien Dengan Diagnosis Khusus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,210).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Diagnosis Khusus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,211).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,212).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,213).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Penurunan Berat Badan 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,214).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,215).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Mobilitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,216).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,217).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Stres Psikologis/Penyakit Akut 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,218).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,219).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Gangguan Neuropsikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,220).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,221).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF IMT/Lingkar Betis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,222).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,223).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor MNA-SF</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,224).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diberitahukan Ke Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,225).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jam Diberitahukan Ke Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,226).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dibaca & Diketahui Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,227).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jam Dibaca Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,228).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,229).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Ukur Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,230).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Skala Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,231).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kategori Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,232).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lokasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,233).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nyeri Berpindah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,234).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lama Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,235).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Frekuensi Nyeri Setiap</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,236).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Durasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,237).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Tajam</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,238).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Tumpul</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,239).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditarik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,240).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditusuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,241).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Dipukul</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,242).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Dibakar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,243).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Berdenyut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,244).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditikam</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,245).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Kram</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,246).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Kompres Hangat/Dingin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,247).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Aktivitas Dikurangi/Ditambah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,248).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Minum Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,249).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Berubah Posisi/Tidur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,250).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,251).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("Masalah Keperawatan :<br>").append(teksmasalah).append("<br>").
                                                append("Rencana Keperawatan :<br>").append(teksrencana).append(tbObat.getValueAt(i,252).toString()).
                                            append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalKeperawatanIntensifDewasa.html");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Desktop.getDesktop().browse(f.toURI());
                        break;
                    case "Laporan 2 (WPS)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='8' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN INTENSIF DEWASA (HCU/ICU)<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='9%'><b>PASIEN & PETUGAS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%'><b>I. RIWAYAT KESEHATAN</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='17%'><b>II. PEMERIKSAAN FISIK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>III-IV. FUNGSIONAL & PSIKOSOSIAL</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>V-VI. PENUNJANG & EDUKASI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>VII-VIII. RISIKO JATUH & SKRINING GIZI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>IX. SKRINING NYERI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>MASALAH & RENCANA KEPERAWATAN</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            teksmasalah="";
                            ps2=koneksi.prepareStatement(
                                "select master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif inner join penilaian_awal_keperawatan_intensif_dewasa_masalah on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                                "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah");
                            try {
                                ps2.setString(1,tbObat.getValueAt(i,0).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    teksmasalah=teksmasalah+rs2.getString("nama_masalah")+"<br>";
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
                            teksrencana="";
                            ps2=koneksi.prepareStatement(
                                "select master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif inner join penilaian_awal_keperawatan_intensif_dewasa_rencana on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                                "where penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana");
                            try {
                                ps2.setString(1,tbObat.getValueAt(i,0).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    teksrencana=teksrencana+rs2.getString("rencana_keperawatan")+"<br>";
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
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>No.Rawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>No.RM</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nama Pasien</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tgl.Lahir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>J.K.</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pekerjaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Cara Bayar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tanggal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kode Dokter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>DPJP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Petugas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,10).toString()).append(" ").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Cara Masuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Cara Masuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Anamnesis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Anamnesis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diagnosis Medis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kondisi Saat Tiba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kondisi Tiba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Macam Kasus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kasus Trauma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Hepatitis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Stroke</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Ginjal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Keganasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pernah Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Kapan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Dimana</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Sakit Apa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Riwayat Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obat Yang Saat Ini Digunakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Jamu/Herbal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Akupunktur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Pijat/Massage</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Riwayat Alergi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Merokok</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Batang/Hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alkohol</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Gelas/Hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obat Tidur/Narkoba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Olahraga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Utama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lama Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Mulai Timbul Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sifat Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Deformitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Hilang Fungsi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Kekakuan Sendi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Bengkak/Hematoma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Keterbatasan Gerak</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Faktor Pencetus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Faktor Pencetus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Prognosa/Perjalanan Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pengobatan Yang Telah Dilakukan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kesadaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS E</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS M</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS V</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>TD (mmHg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Suhu (°C)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RR (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>SpO2 (%)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>BB (Kg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>TB (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lingkar Kepala (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bentuk Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Suara Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obstruksi Jalan Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jenis Pernapasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Irama Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Batuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sekret</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pernapasan Cuping Hidung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,97).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penggunaan Ventilator</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,98).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>WSD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,99).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi Karotis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,100).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,101).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,102).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Irama Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,103).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bunyi Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,104).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>CRT (Detik)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,105).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Akral</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,106).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>JVP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,107).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>CVP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,108).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Interpretasi EKG</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,109).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Refleks Fisiologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,110).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Refleks Patologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,111).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Pusing</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,112).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pupil</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,113).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tanda PTIK</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,114).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Curiga Fraktur Cervikal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,115).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tekanan Intrakranial</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,116).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebersihan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,117).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Kencing</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,118).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Produksi Urin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,119).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Intake Oral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,120).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Intake Parenteral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,121).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Bantu Kateter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,122).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Mukosa Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,123).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tenggorokan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,124).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,125).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nyeri Tekan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,126).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Luka Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,127).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jejas Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,128).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peristaltik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,129).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,130).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Konsistensi BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,131).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diet</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,132).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Porsi Makan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,133).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pergerakan Sendi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,134).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kekuatan Otot</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,135).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kelainan Ekstremitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,136).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kelainan Tulang Belakang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,137).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Fraktur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,138).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Traksi/Spalk/Gips</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,139).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sindrom Kompartemen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,140).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,141).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dekubitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,142).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Luka</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,143).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hipoglikemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,144).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hiperglikemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,145).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penciuman</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Aktivitas Sehari-hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Status Psikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,146).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Psikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,147).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hubungan Dengan Keluarga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,148).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,149).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,150).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebutuhan Spiritual/Ibadah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,151).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kebutuhan Spiritual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,152).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai/Kepercayaan Terkait Perawatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,153).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Nilai/Kepercayaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,154).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,155).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,156).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Personal Hygiene</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,157).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebutuhan Tidur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,158).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Laboratorium</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,159).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Radiologi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,160).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,161).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Gangguan Bicara Sejak</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,162).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Aktif/Pasif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,163).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Perlu Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,164).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,165).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Isyarat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,166).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,167).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Cemas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,168).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,169).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,170).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,171).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Emosi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,172).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Hilang Memori</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,173).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Motivasi Buruk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,174).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Kesulitan Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,175).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Keterbatasan Fisik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,176).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Buta Huruf</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,177).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Budaya/Spiritual/Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,178).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,179).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Menulis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,180).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Diskusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,181).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Mendengar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,182).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Demonstrasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,183).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Membaca</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,184).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Audio/Visual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,185).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pendidikan Penanggung Jawab</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,186).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Pendidikan PJ</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,187).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Proses Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,188).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Terapi/Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,189).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,190).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Riwayat Jatuh</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,192).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,193).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Diagnosis Sekunder (>= 2 Diagnosis Medis)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,194).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,195).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Alat Bantu</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,196).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,197).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Terpasang Infus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,198).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,199).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Gaya Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,200).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,201).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Status Mental</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,202).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,203).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor Morse</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,204).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MST Penurunan BB Yang Tidak Diinginkan 6 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,205).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MST 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,206).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MST Asupan Makan Berkurang Karena Nafsu Makan Turun</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,207).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MST 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,208).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor MST</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,209).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pasien Dengan Diagnosis Khusus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,210).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Diagnosis Khusus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,211).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,212).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,213).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Penurunan Berat Badan 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,214).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,215).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Mobilitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,216).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,217).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Stres Psikologis/Penyakit Akut 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,218).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,219).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Gangguan Neuropsikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,220).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,221).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF IMT/Lingkar Betis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,222).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,223).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor MNA-SF</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,224).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diberitahukan Ke Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,225).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jam Diberitahukan Ke Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,226).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dibaca & Diketahui Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,227).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jam Dibaca Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,228).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,229).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Ukur Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,230).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Skala Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,231).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kategori Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,232).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lokasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,233).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nyeri Berpindah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,234).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lama Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,235).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Frekuensi Nyeri Setiap</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,236).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Durasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,237).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Tajam</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,238).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Tumpul</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,239).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditarik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,240).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditusuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,241).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Dipukul</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,242).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Dibakar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,243).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Berdenyut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,244).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditikam</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,245).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Kram</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,246).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Kompres Hangat/Dingin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,247).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Aktivitas Dikurangi/Ditambah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,248).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Minum Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,249).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Berubah Posisi/Tidur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,250).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,251).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("Masalah Keperawatan :<br>").append(teksmasalah).append("<br>").
                                                append("Rencana Keperawatan :<br>").append(teksrencana).append(tbObat.getValueAt(i,252).toString()).
                                            append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalKeperawatanIntensifDewasa.wps");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 3 (Excel)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='8' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN INTENSIF DEWASA (HCU/ICU)<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='9%'><b>PASIEN & PETUGAS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='15%'><b>I. RIWAYAT KESEHATAN</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='17%'><b>II. PEMERIKSAAN FISIK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>III-IV. FUNGSIONAL & PSIKOSOSIAL</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>V-VI. PENUNJANG & EDUKASI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>VII-VIII. RISIKO JATUH & SKRINING GIZI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>IX. SKRINING NYERI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>MASALAH & RENCANA KEPERAWATAN</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            teksmasalah="";
                            ps2=koneksi.prepareStatement(
                                "select master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif inner join penilaian_awal_keperawatan_intensif_dewasa_masalah on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                                "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah");
                            try {
                                ps2.setString(1,tbObat.getValueAt(i,0).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    teksmasalah=teksmasalah+rs2.getString("nama_masalah")+"<br>";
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
                            teksrencana="";
                            ps2=koneksi.prepareStatement(
                                "select master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif inner join penilaian_awal_keperawatan_intensif_dewasa_rencana on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                                "where penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana");
                            try {
                                ps2.setString(1,tbObat.getValueAt(i,0).toString());
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    teksrencana=teksrencana+rs2.getString("rencana_keperawatan")+"<br>";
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
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>No.Rawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>No.RM</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nama Pasien</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tgl.Lahir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>J.K.</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pekerjaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Cara Bayar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tanggal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kode Dokter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>DPJP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Petugas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,10).toString()).append(" ").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Cara Masuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Cara Masuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Anamnesis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Anamnesis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diagnosis Medis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kondisi Saat Tiba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kondisi Tiba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Macam Kasus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kasus Trauma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Hepatitis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Stroke</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Ginjal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Keganasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPD Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pernah Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Kapan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Dimana</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dirawat Sakit Apa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Riwayat Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obat Yang Saat Ini Digunakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Jamu/Herbal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Akupunktur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Pijat/Massage</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Komplementer Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Riwayat Alergi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Merokok</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Batang/Hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alkohol</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Gelas/Hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obat Tidur/Narkoba</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Olahraga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RPK Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Utama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lama Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Mulai Timbul Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sifat Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Deformitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Hilang Fungsi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Kekakuan Sendi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Bengkak/Hematoma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Keterbatasan Gerak</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Faktor Pencetus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Faktor Pencetus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Prognosa/Perjalanan Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pengobatan Yang Telah Dilakukan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kesadaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS E</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS M</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>GCS V</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>TD (mmHg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Suhu (°C)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>RR (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>SpO2 (%)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>BB (Kg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>TB (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lingkar Kepala (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bentuk Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Suara Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Obstruksi Jalan Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jenis Pernapasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Irama Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Batuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sekret</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pernapasan Cuping Hidung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,97).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penggunaan Ventilator</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,98).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>WSD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,99).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi Karotis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,100).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nadi Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,101).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,102).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Irama Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,103).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bunyi Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,104).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>CRT (Detik)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,105).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Akral</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,106).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>JVP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,107).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>CVP</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,108).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Interpretasi EKG</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,109).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Refleks Fisiologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,110).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Refleks Patologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,111).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Pusing</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,112).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pupil</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,113).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tanda PTIK</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,114).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Curiga Fraktur Cervikal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,115).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tekanan Intrakranial</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,116).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebersihan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,117).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Kencing</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,118).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Produksi Urin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,119).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Intake Oral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,120).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Intake Parenteral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,121).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Bantu Kateter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,122).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Mukosa Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,123).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tenggorokan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,124).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,125).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nyeri Tekan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,126).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Luka Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,127).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jejas Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,128).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peristaltik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,129).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,130).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Konsistensi BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,131).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diet</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,132).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Porsi Makan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,133).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pergerakan Sendi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,134).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kekuatan Otot</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,135).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kelainan Ekstremitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,136).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kelainan Tulang Belakang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,137).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Fraktur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,138).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Traksi/Spalk/Gips</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,139).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Sindrom Kompartemen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,140).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,141).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dekubitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,142).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Luka</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,143).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hipoglikemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,144).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hiperglikemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,145).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Penciuman</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Aktivitas Sehari-hari</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Status Psikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,146).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Psikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,147).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hubungan Dengan Keluarga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,148).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,149).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,150).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebutuhan Spiritual/Ibadah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,151).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kebutuhan Spiritual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,152).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai/Kepercayaan Terkait Perawatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,153).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Nilai/Kepercayaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,154).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,155).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,156).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Personal Hygiene</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,157).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kebutuhan Tidur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,158).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Laboratorium</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,159).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Radiologi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,160).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,161).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Gangguan Bicara Sejak</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,162).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Aktif/Pasif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,163).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Perlu Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,164).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,165).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Bahasa Isyarat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,166).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,167).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Cemas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,168).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,169).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,170).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,171).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Emosi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,172).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Hilang Memori</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,173).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Motivasi Buruk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,174).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Kesulitan Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,175).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Keterbatasan Fisik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,176).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Buta Huruf</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,177).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Budaya/Spiritual/Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,178).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Hambatan Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,179).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Menulis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,180).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Diskusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,181).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Mendengar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,182).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Demonstrasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,183).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Membaca</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,184).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Belajar Audio/Visual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,185).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pendidikan Penanggung Jawab</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,186).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Pendidikan PJ</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,187).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Proses Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,188).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Terapi/Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,189).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Informasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,190).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Riwayat Jatuh</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,192).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,193).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Diagnosis Sekunder (>= 2 Diagnosis Medis)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,194).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,195).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Alat Bantu</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,196).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,197).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Terpasang Infus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,198).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,199).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Gaya Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,200).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,201).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Morse Status Mental</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,202).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai Morse 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,203).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor Morse</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,204).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MST Penurunan BB Yang Tidak Diinginkan 6 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,205).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MST 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,206).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MST Asupan Makan Berkurang Karena Nafsu Makan Turun</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,207).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MST 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,208).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor MST</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,209).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Pasien Dengan Diagnosis Khusus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,210).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keterangan Diagnosis Khusus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,211).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,212).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,213).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Penurunan Berat Badan 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,214).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,215).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Mobilitas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,216).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,217).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Stres Psikologis/Penyakit Akut 3 Bulan Terakhir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,218).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,219).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF Gangguan Neuropsikologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,220).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,221).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>MNA-SF IMT/Lingkar Betis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,222).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nilai MNA-SF 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,223).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Total Skor MNA-SF</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,224).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Diberitahukan Ke Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,225).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jam Diberitahukan Ke Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,226).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Dibaca & Diketahui Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,227).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Jam Dibaca Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,228).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("<table width='100%' border='0' cellpadding='0' cellspacing='0' align='center'>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,229).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Alat Ukur Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,230).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Skala Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,231).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Kategori Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,232).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lokasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,233).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Nyeri Berpindah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,234).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Lama Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,235).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Frekuensi Nyeri Setiap</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,236).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Durasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,237).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Tajam</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,238).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Tumpul</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,239).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditarik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,240).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditusuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,241).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Dipukul</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,242).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Dibakar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,243).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Berdenyut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,244).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Ditikam</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,245).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Rasa Nyeri Seperti Kram</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,246).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Kompres Hangat/Dingin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,247).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Aktivitas Dikurangi/Ditambah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,248).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Minum Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,249).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Berubah Posisi/Tidur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,250).toString()).append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi2'>").
                                                        append("<td width='40%' valign='top'>Peringan Nyeri Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,251).toString()).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                            append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                append("Masalah Keperawatan :<br>").append(teksmasalah).append("<br>").
                                                append("Rencana Keperawatan :<br>").append(teksrencana).append(tbObat.getValueAt(i,252).toString()).
                                            append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalKeperawatanIntensifDewasa.xls");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 4 (CSV)":
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Tgl.Lahir\";\"J.K.\";\"Agama\";\"Bahasa\";\"Pekerjaan\";\"Cara Bayar\";\"Tanggal\";\"NIP\";\"Nama Petugas\";\"Kode Dokter\";\"DPJP\";\"Cara Masuk\";\"Keterangan Cara Masuk\";\"Anamnesis\";\"Keterangan Anamnesis\";\"Diagnosis Medis\";\"Kondisi Saat Tiba\";\"Keterangan Kondisi Tiba\";\"Macam Kasus\";\"Keterangan Kasus Trauma\";\"RPD Diabetes Melitus\";\"RPD Hepatitis\";\"RPD Stroke\";\"RPD Ginjal\";\"RPD Hipertensi\";\"RPD TBC\";\"RPD Jantung\";\"RPD Keganasan\";\"RPD Lain-lain\";\"Pernah Dirawat\";\"Dirawat Kapan\";\"Dirawat Dimana\";\"Dirawat Sakit Apa\";\"Riwayat Operasi\";\"Obat Yang Saat Ini Digunakan\";\"Komplementer Jamu/Herbal\";\"Komplementer Akupunktur\";\"Komplementer Pijat/Massage\";\"Komplementer Lain-lain\";\"Riwayat Alergi\";\"Merokok\";\"Batang/Hari\";\"Alkohol\";\"Gelas/Hari\";\"Obat Tidur/Narkoba\";\"Olahraga\";\"RPK Asma\";\"RPK Hipertensi\";\"RPK Jantung\";\"RPK Diabetes Melitus\";\"RPK Lain-lain\";\"Keluhan Utama\";\"Lama Keluhan\";\"Mulai Timbul Keluhan\";\"Sifat Keluhan\";\"Keluhan Nyeri\";\"Keluhan Deformitas\";\"Keluhan Hilang Fungsi\";\"Keluhan Kekakuan Sendi\";\"Keluhan Bengkak/Hematoma\";\"Keluhan Keterbatasan Gerak\";\"Faktor Pencetus\";\"Keterangan Faktor Pencetus\";\"Prognosa/Perjalanan Penyakit\";\"Pengobatan Yang Telah Dilakukan\";\"Kesadaran\";\"GCS E\";\"GCS M\";\"GCS V\";\"TD (mmHg)\";\"Nadi (x/mnt)\";\"Suhu (°C)\";\"RR (x/mnt)\";\"SpO2 (%)\";\"BB (Kg)\";\"TB (Cm)\";\"Lingkar Kepala (Cm)\";\"Penglihatan\";\"Penciuman\";\"Pendengaran\";\"Kognitif\";\"Aktivitas Sehari-hari\";\"Berjalan\";\"Bentuk Dada\";\"Suara Napas\";\"Obstruksi Jalan Napas\";\"Jenis Pernapasan\";\"Irama Napas\";\"Batuk\";\"Sekret\";\"Retraksi Dada\";\"Keterangan Retraksi Dada\";\"Pernapasan Cuping Hidung\";\"Alat Bantu Napas\";\"Keterangan Alat Bantu Napas\";\"Penggunaan Ventilator\";\"WSD\";\"Nadi Karotis\";\"Nadi Perifer\";\"Keluhan Nyeri Dada\";\"Irama Jantung\";\"Bunyi Jantung\";\"CRT (Detik)\";\"Akral\";\"JVP\";\"CVP\";\"Interpretasi EKG\";\"Refleks Fisiologis\";\"Refleks Patologis\";\"Keluhan Pusing\";\"Pupil\";\"Tanda PTIK\";\"Curiga Fraktur Cervikal\";\"Tekanan Intrakranial\";\"Kebersihan\";\"Keluhan Kencing\";\"Produksi Urin\";\"Intake Oral (cc/hari)\";\"Intake Parenteral (cc/hari)\";\"Alat Bantu Kateter\";\"Mukosa Mulut\";\"Tenggorokan\";\"Abdomen\";\"Nyeri Tekan\";\"Luka Operasi\";\"Jejas Abdomen\";\"Peristaltik\";\"BAB\";\"Konsistensi BAB\";\"Diet\";\"Porsi Makan\";\"Pergerakan Sendi\";\"Kekuatan Otot\";\"Kelainan Ekstremitas\";\"Kelainan Tulang Belakang\";\"Fraktur\";\"Traksi/Spalk/Gips\";\"Sindrom Kompartemen\";\"Kulit\";\"Dekubitus\";\"Luka\";\"Hipoglikemia\";\"Hiperglikemia\";\"Status Psikologis\";\"Keterangan Psikologis\";\"Hubungan Dengan Keluarga\";\"Tinggal Dengan\";\"Keterangan Tinggal Dengan\";\"Kebutuhan Spiritual/Ibadah\";\"Keterangan Kebutuhan Spiritual\";\"Nilai/Kepercayaan Terkait Perawatan\";\"Keterangan Nilai/Kepercayaan\";\"Kendala Biaya\";\"Keterangan Kendala Biaya\";\"Personal Hygiene\";\"Kebutuhan Tidur\";\"Laboratorium\";\"Radiologi\";\"Bicara\";\"Gangguan Bicara Sejak\";\"Bahasa Aktif/Pasif\";\"Perlu Penerjemah\";\"Bahasa Penerjemah\";\"Bahasa Isyarat\";\"Hambatan Bahasa\";\"Hambatan Cemas\";\"Hambatan Kognitif\";\"Hambatan Pendengaran\";\"Hambatan Penglihatan\";\"Hambatan Emosi\";\"Hambatan Hilang Memori\";\"Hambatan Motivasi Buruk\";\"Hambatan Kesulitan Bicara\";\"Hambatan Keterbatasan Fisik\";\"Hambatan Buta Huruf\";\"Hambatan Budaya/Spiritual/Agama\";\"Hambatan Lain-lain\";\"Belajar Menulis\";\"Belajar Diskusi\";\"Belajar Mendengar\";\"Belajar Demonstrasi\";\"Belajar Membaca\";\"Belajar Audio/Visual\";\"Pendidikan Penanggung Jawab\";\"Keterangan Pendidikan PJ\";\"Informasi Proses Penyakit\";\"Informasi Terapi/Obat\";\"Informasi Lain-lain\";\"Morse Riwayat Jatuh\";\"Nilai Morse 1\";\"Morse Diagnosis Sekunder (>= 2 Diagnosis Medis)\";\"Nilai Morse 2\";\"Morse Alat Bantu\";\"Nilai Morse 3\";\"Morse Terpasang Infus\";\"Nilai Morse 4\";\"Morse Gaya Berjalan\";\"Nilai Morse 5\";\"Morse Status Mental\";\"Nilai Morse 6\";\"Total Skor Morse\";\"MST Penurunan BB Yang Tidak Diinginkan 6 Bulan Terakhir\";\"Nilai MST 1\";\"MST Asupan Makan Berkurang Karena Nafsu Makan Turun\";\"Nilai MST 2\";\"Total Skor MST\";\"Pasien Dengan Diagnosis Khusus\";\"Keterangan Diagnosis Khusus\";\"MNA-SF Penurunan Asupan Makanan 3 Bulan Terakhir\";\"Nilai MNA-SF 1\";\"MNA-SF Penurunan Berat Badan 3 Bulan Terakhir\";\"Nilai MNA-SF 2\";\"MNA-SF Mobilitas\";\"Nilai MNA-SF 3\";\"MNA-SF Stres Psikologis/Penyakit Akut 3 Bulan Terakhir\";\"Nilai MNA-SF 4\";\"MNA-SF Gangguan Neuropsikologis\";\"Nilai MNA-SF 5\";\"MNA-SF IMT/Lingkar Betis\";\"Nilai MNA-SF 6\";\"Total Skor MNA-SF\";\"Diberitahukan Ke Ahli Gizi\";\"Jam Diberitahukan Ke Ahli Gizi\";\"Dibaca & Diketahui Ahli Gizi\";\"Jam Dibaca Ahli Gizi\";\"Keluhan Nyeri\";\"Alat Ukur Nyeri\";\"Skala Nyeri\";\"Kategori Nyeri\";\"Lokasi Nyeri\";\"Nyeri Berpindah\";\"Lama Nyeri\";\"Frekuensi Nyeri Setiap\";\"Durasi Nyeri\";\"Rasa Nyeri Tajam\";\"Rasa Nyeri Tumpul\";\"Rasa Nyeri Seperti Ditarik\";\"Rasa Nyeri Seperti Ditusuk\";\"Rasa Nyeri Seperti Dipukul\";\"Rasa Nyeri Seperti Dibakar\";\"Rasa Nyeri Seperti Berdenyut\";\"Rasa Nyeri Seperti Ditikam\";\"Rasa Nyeri Seperti Kram\";\"Peringan Nyeri Kompres Hangat/Dingin\";\"Peringan Nyeri Aktivitas Dikurangi/Ditambah\";\"Peringan Nyeri Minum Obat\";\"Peringan Nyeri Berubah Posisi/Tidur\";\"Peringan Nyeri Lain-lain\";\"Rencana Keperawatan Lainnya\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"")
                                .append(tbObat.getValueAt(i,0).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,1).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,2).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,3).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,4).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,5).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,6).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,7).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,8).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,9).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,10).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,11).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,12).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,13).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,14).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,15).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,16).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,17).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,18).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,19).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,20).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,21).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,22).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,23).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,24).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,25).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,26).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,27).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,28).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,29).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,30).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,31).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,32).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,33).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,34).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,35).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,36).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,37).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,38).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,39).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,40).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,41).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,42).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,43).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,44).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,45).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,46).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,47).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,48).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,49).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,50).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,51).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,52).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,53).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,54).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,55).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,56).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,57).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,58).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,59).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,60).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,61).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,62).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,63).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,64).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,65).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,66).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,67).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,68).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,69).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,70).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,71).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,72).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,73).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,74).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,75).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,76).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,77).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,78).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,79).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,80).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,81).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,82).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,83).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,84).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,85).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,86).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,87).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,88).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,89).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,90).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,91).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,92).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,93).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,94).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,95).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,96).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,97).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,98).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,99).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,100).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,101).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,102).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,103).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,104).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,105).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,106).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,107).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,108).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,109).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,110).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,111).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,112).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,113).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,114).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,115).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,116).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,117).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,118).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,119).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,120).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,121).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,122).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,123).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,124).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,125).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,126).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,127).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,128).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,129).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,130).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,131).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,132).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,133).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,134).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,135).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,136).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,137).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,138).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,139).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,140).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,141).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,142).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,143).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,144).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,145).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,146).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,147).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,148).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,149).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,150).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,151).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,152).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,153).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,154).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,155).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,156).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,157).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,158).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,159).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,160).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,161).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,162).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,163).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,164).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,165).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,166).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,167).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,168).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,169).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,170).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,171).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,172).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,173).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,174).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,175).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,176).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,177).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,178).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,179).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,180).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,181).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,182).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,183).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,184).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,185).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,186).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,187).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,188).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,189).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,190).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,192).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,193).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,194).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,195).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,196).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,197).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,198).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,199).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,200).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,201).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,202).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,203).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,204).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,205).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,206).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,207).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,208).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,209).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,210).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,211).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,212).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,213).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,214).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,215).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,216).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,217).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,218).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,219).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,220).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,221).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,222).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,223).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,224).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,225).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,226).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,227).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,228).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,229).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,230).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,231).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,232).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,233).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,234).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,235).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,236).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,237).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,238).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,239).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,240).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,241).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,242).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,243).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,244).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,245).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,246).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,247).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,248).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,249).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,250).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,251).toString()).append("\";\"")
                                .append(tbObat.getValueAt(i,252).toString()).append("\n")
                            ;
                        }
                        f = new File("DataPenilaianAwalKeperawatanIntensifDewasa.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            runBackground(() ->tampil());
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                ChkAccor.setSelected(true);
                isMenu();
                getMasalah();
            } catch (java.lang.NullPointerException e) {
            }
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    ChkAccor.setSelected(true);
                    isMenu();
                    getMasalah();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    TabRawat.setSelectedIndex(0);
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void KdPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugasKeyPressed

    }//GEN-LAST:event_KdPetugasKeyPressed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
        if (petugas == null || !petugas.isDisplayable()) {
            petugas=new DlgCariPetugas(null,false);
            petugas.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            petugas.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(petugas.getTable().getSelectedRow()!= -1){
                        KdPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                        NmPetugas.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                    }
                    BtnPetugas.requestFocus();
                    petugas=null;
                }
            });

            petugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            petugas.setLocationRelativeTo(internalFrame1);
        }
        if (petugas == null) return;
        if (!petugas.isVisible()) {
            petugas.isCek();
            petugas.emptTeks();
        }

        if (petugas.isVisible()) {
            petugas.toFront();
            return;
        }
        petugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        Valid.pindah(evt,TNoRw,BtnDokter);
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
        Valid.pindah2(evt,BtnDokter,Informasi);
    }//GEN-LAST:event_TglAsuhanKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                        NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    }
                    BtnDokter.requestFocus();
                    dokter=null;
                }
            });

            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        if (!dokter.isVisible()) {
            dokter.isCek();
            dokter.emptTeks();
        }

        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        Valid.pindah(evt,BtnPetugas,TglAsuhan);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void CaraMasukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CaraMasukKeyPressed
        Valid.pindah(evt,KetAnamnesis,KetCaraMasuk);
    }//GEN-LAST:event_CaraMasukKeyPressed

    private void KetCaraMasukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetCaraMasukKeyPressed
        Valid.pindah(evt,CaraMasuk,KondisiTiba);
    }//GEN-LAST:event_KetCaraMasukKeyPressed

    private void InformasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InformasiKeyPressed
        Valid.pindah(evt,TglAsuhan,KetAnamnesis);
    }//GEN-LAST:event_InformasiKeyPressed

    private void KetAnamnesisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetAnamnesisKeyPressed
        Valid.pindah(evt,Informasi,CaraMasuk);
    }//GEN-LAST:event_KetAnamnesisKeyPressed

    private void DiagnosisMedisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisMedisKeyPressed
        Valid.pindah(evt,KetKasusTrauma,RpdGinjal);
    }//GEN-LAST:event_DiagnosisMedisKeyPressed

    private void KondisiTibaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KondisiTibaKeyPressed
        Valid.pindah(evt,KetCaraMasuk,KetKondisiTiba);
    }//GEN-LAST:event_KondisiTibaKeyPressed

    private void KetKondisiTibaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKondisiTibaKeyPressed
        Valid.pindah(evt,KondisiTiba,KasusTrauma);
    }//GEN-LAST:event_KetKondisiTibaKeyPressed

    private void KasusTraumaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KasusTraumaKeyPressed
        Valid.pindah(evt,KetKondisiTiba,KetKasusTrauma);
    }//GEN-LAST:event_KasusTraumaKeyPressed

    private void KetKasusTraumaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKasusTraumaKeyPressed
        Valid.pindah(evt,KasusTrauma,DiagnosisMedis);
    }//GEN-LAST:event_KetKasusTraumaKeyPressed

    private void RpdDiabetesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdDiabetesKeyPressed
        Valid.pindah(evt,RpdHepatitis,RpdHipertensi);
    }//GEN-LAST:event_RpdDiabetesKeyPressed

    private void RpdHepatitisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdHepatitisKeyPressed
        Valid.pindah(evt,RpdGinjal,RpdDiabetes);
    }//GEN-LAST:event_RpdHepatitisKeyPressed

    private void RpdStrokeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdStrokeKeyPressed
        Valid.pindah(evt,RpdTBC,RpdJantung);
    }//GEN-LAST:event_RpdStrokeKeyPressed

    private void RpdGinjalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdGinjalKeyPressed
        Valid.pindah(evt,DiagnosisMedis,RpdHepatitis);
    }//GEN-LAST:event_RpdGinjalKeyPressed

    private void RpdHipertensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdHipertensiKeyPressed
        Valid.pindah(evt,RpdDiabetes,RpdTBC);
    }//GEN-LAST:event_RpdHipertensiKeyPressed

    private void RpdTBCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdTBCKeyPressed
        Valid.pindah(evt,RpdHipertensi,RpdStroke);
    }//GEN-LAST:event_RpdTBCKeyPressed

    private void RpdJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdJantungKeyPressed
        Valid.pindah(evt,RpdStroke,RpdKeganasan);
    }//GEN-LAST:event_RpdJantungKeyPressed

    private void RpdKeganasanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdKeganasanKeyPressed
        Valid.pindah(evt,RpdJantung,RpdLainnya);
    }//GEN-LAST:event_RpdKeganasanKeyPressed

    private void RpdLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdLainnyaKeyPressed
        Valid.pindah(evt,RpdKeganasan,PernahDirawat);
    }//GEN-LAST:event_RpdLainnyaKeyPressed

    private void PernahDirawatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PernahDirawatKeyPressed
        Valid.pindah(evt,RpdLainnya,DirawatKapan);
    }//GEN-LAST:event_PernahDirawatKeyPressed

    private void DirawatKapanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DirawatKapanKeyPressed
        Valid.pindah(evt,PernahDirawat,DirawatDimana);
    }//GEN-LAST:event_DirawatKapanKeyPressed

    private void DirawatDimanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DirawatDimanaKeyPressed
        Valid.pindah(evt,DirawatKapan,DirawatSakit);
    }//GEN-LAST:event_DirawatDimanaKeyPressed

    private void DirawatSakitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DirawatSakitKeyPressed
        Valid.pindah(evt,DirawatDimana,RiwayatOperasi);
    }//GEN-LAST:event_DirawatSakitKeyPressed

    private void RiwayatOperasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatOperasiKeyPressed
        Valid.pindah(evt,DirawatSakit,ObatSaatIni);
    }//GEN-LAST:event_RiwayatOperasiKeyPressed

    private void ObatSaatIniKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ObatSaatIniKeyPressed
        Valid.pindah(evt,RiwayatOperasi,KomplementerJamu);
    }//GEN-LAST:event_ObatSaatIniKeyPressed

    private void KomplementerJamuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KomplementerJamuKeyPressed
        Valid.pindah(evt,ObatSaatIni,KomplementerAkupunktur);
    }//GEN-LAST:event_KomplementerJamuKeyPressed

    private void KomplementerAkupunkturKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KomplementerAkupunkturKeyPressed
        Valid.pindah(evt,KomplementerJamu,KomplementerPijat);
    }//GEN-LAST:event_KomplementerAkupunkturKeyPressed

    private void KomplementerPijatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KomplementerPijatKeyPressed
        Valid.pindah(evt,KomplementerAkupunktur,KomplementerLainnya);
    }//GEN-LAST:event_KomplementerPijatKeyPressed

    private void KomplementerLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KomplementerLainnyaKeyPressed
        Valid.pindah(evt,KomplementerPijat,Alergi);
    }//GEN-LAST:event_KomplementerLainnyaKeyPressed

    private void AlergiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlergiKeyPressed
        Valid.pindah(evt,KomplementerLainnya,Merokok);
    }//GEN-LAST:event_AlergiKeyPressed

    private void MerokokKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MerokokKeyPressed
        Valid.pindah(evt,Alergi,JumlahRokok);
    }//GEN-LAST:event_MerokokKeyPressed

    private void JumlahRokokKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JumlahRokokKeyPressed
        Valid.pindah(evt,Merokok,Alkohol);
    }//GEN-LAST:event_JumlahRokokKeyPressed

    private void AlkoholKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlkoholKeyPressed
        Valid.pindah(evt,JumlahRokok,JumlahAlkohol);
    }//GEN-LAST:event_AlkoholKeyPressed

    private void JumlahAlkoholKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JumlahAlkoholKeyPressed
        Valid.pindah(evt,Alkohol,ObatTidur);
    }//GEN-LAST:event_JumlahAlkoholKeyPressed

    private void ObatTidurKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ObatTidurKeyPressed
        Valid.pindah(evt,JumlahAlkohol,Olahraga);
    }//GEN-LAST:event_ObatTidurKeyPressed

    private void OlahragaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_OlahragaKeyPressed
        Valid.pindah(evt,ObatTidur,RpkAsma);
    }//GEN-LAST:event_OlahragaKeyPressed

    private void RpkAsmaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkAsmaKeyPressed
        Valid.pindah(evt,Olahraga,RpkHipertensi);
    }//GEN-LAST:event_RpkAsmaKeyPressed

    private void RpkHipertensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkHipertensiKeyPressed
        Valid.pindah(evt,RpkAsma,RpkJantung);
    }//GEN-LAST:event_RpkHipertensiKeyPressed

    private void RpkJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkJantungKeyPressed
        Valid.pindah(evt,RpkHipertensi,RpkDiabetes);
    }//GEN-LAST:event_RpkJantungKeyPressed

    private void RpkDiabetesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkDiabetesKeyPressed
        Valid.pindah(evt,RpkJantung,RpkLainnya);
    }//GEN-LAST:event_RpkDiabetesKeyPressed

    private void RpkLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkLainnyaKeyPressed
        Valid.pindah(evt,RpkDiabetes,KeluhanUtama);
    }//GEN-LAST:event_RpkLainnyaKeyPressed

    private void KeluhanUtamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanUtamaKeyPressed
        Valid.pindah(evt,RpkLainnya,LamaKeluhan);
    }//GEN-LAST:event_KeluhanUtamaKeyPressed

    private void LamaKeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaKeluhanKeyPressed
        Valid.pindah(evt,KeluhanUtama,MulaiKeluhan);
    }//GEN-LAST:event_LamaKeluhanKeyPressed

    private void MulaiKeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MulaiKeluhanKeyPressed
        Valid.pindah(evt,LamaKeluhan,SifatKeluhan);
    }//GEN-LAST:event_MulaiKeluhanKeyPressed

    private void SifatKeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SifatKeluhanKeyPressed
        Valid.pindah(evt,MulaiKeluhan,PenyertaBengkak);
    }//GEN-LAST:event_SifatKeluhanKeyPressed

    private void PenyertaNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenyertaNyeriKeyPressed
        Valid.pindah(evt,PenyertaKeterbatasanGerak,FaktorPencetus);
    }//GEN-LAST:event_PenyertaNyeriKeyPressed

    private void PenyertaDeformitasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenyertaDeformitasKeyPressed
        Valid.pindah(evt,PenyertaBengkak,PenyertaKekakuanSendi);
    }//GEN-LAST:event_PenyertaDeformitasKeyPressed

    private void PenyertaHilangFungsiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenyertaHilangFungsiKeyPressed
        Valid.pindah(evt,PenyertaKekakuanSendi,PenyertaKeterbatasanGerak);
    }//GEN-LAST:event_PenyertaHilangFungsiKeyPressed

    private void PenyertaKekakuanSendiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenyertaKekakuanSendiKeyPressed
        Valid.pindah(evt,PenyertaDeformitas,PenyertaHilangFungsi);
    }//GEN-LAST:event_PenyertaKekakuanSendiKeyPressed

    private void PenyertaBengkakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenyertaBengkakKeyPressed
        Valid.pindah(evt,SifatKeluhan,PenyertaDeformitas);
    }//GEN-LAST:event_PenyertaBengkakKeyPressed

    private void PenyertaKeterbatasanGerakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenyertaKeterbatasanGerakKeyPressed
        Valid.pindah(evt,PenyertaHilangFungsi,PenyertaNyeri);
    }//GEN-LAST:event_PenyertaKeterbatasanGerakKeyPressed

    private void FaktorPencetusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaktorPencetusKeyPressed
        Valid.pindah(evt,PenyertaNyeri,KetFaktorPencetus);
    }//GEN-LAST:event_FaktorPencetusKeyPressed

    private void KetFaktorPencetusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetFaktorPencetusKeyPressed
        Valid.pindah(evt,FaktorPencetus,PerjalananPenyakit);
    }//GEN-LAST:event_KetFaktorPencetusKeyPressed

    private void PerjalananPenyakitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PerjalananPenyakitKeyPressed
        Valid.pindah(evt,KetFaktorPencetus,PengobatanDilakukan);
    }//GEN-LAST:event_PerjalananPenyakitKeyPressed

    private void PengobatanDilakukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PengobatanDilakukanKeyPressed
        Valid.pindah2(evt,PerjalananPenyakit,Kesadaran);
    }//GEN-LAST:event_PengobatanDilakukanKeyPressed

    private void KesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesadaranKeyPressed
        Valid.pindah(evt,PengobatanDilakukan,GCSE);
    }//GEN-LAST:event_KesadaranKeyPressed

    private void GCSEKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GCSEKeyPressed
        Valid.pindah(evt,Kesadaran,GCSV);
    }//GEN-LAST:event_GCSEKeyPressed

    private void GCSMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GCSMKeyPressed
        Valid.pindah(evt,GCSV,TD);
    }//GEN-LAST:event_GCSMKeyPressed

    private void GCSVKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GCSVKeyPressed
        Valid.pindah(evt,GCSE,GCSM);
    }//GEN-LAST:event_GCSVKeyPressed

    private void TDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDKeyPressed
        Valid.pindah(evt,GCSM,Nadi);
    }//GEN-LAST:event_TDKeyPressed

    private void NadiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NadiKeyPressed
        Valid.pindah(evt,TD,Suhu);
    }//GEN-LAST:event_NadiKeyPressed

    private void SuhuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SuhuKeyPressed
        Valid.pindah(evt,Nadi,RR);
    }//GEN-LAST:event_SuhuKeyPressed

    private void RRKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RRKeyPressed
        Valid.pindah(evt,Suhu,SPO2);
    }//GEN-LAST:event_RRKeyPressed

    private void SPO2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SPO2KeyPressed
        Valid.pindah(evt,RR,BB);
    }//GEN-LAST:event_SPO2KeyPressed

    private void BBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BBKeyPressed
        Valid.pindah(evt,SPO2,TB);
    }//GEN-LAST:event_BBKeyPressed

    private void TBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TBKeyPressed
        Valid.pindah(evt,BB,LingkarKepala);
    }//GEN-LAST:event_TBKeyPressed

    private void LingkarKepalaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LingkarKepalaKeyPressed
        Valid.pindah(evt,TB,BentukDada);
    }//GEN-LAST:event_LingkarKepalaKeyPressed

    private void PenglihatanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenglihatanKeyPressed
        Valid.pindah(evt,Pendengaran,Penciuman);
    }//GEN-LAST:event_PenglihatanKeyPressed

    private void PenciumanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenciumanKeyPressed
        Valid.pindah(evt,Penglihatan,Kognitif);
    }//GEN-LAST:event_PenciumanKeyPressed

    private void PendengaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PendengaranKeyPressed
        Valid.pindah(evt,Berjalan,Penglihatan);
    }//GEN-LAST:event_PendengaranKeyPressed

    private void KognitifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KognitifKeyPressed
        Valid.pindah(evt,Penciuman,TinggalDengan);
    }//GEN-LAST:event_KognitifKeyPressed

    private void AktivitasSehariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AktivitasSehariKeyPressed
        Valid.pindah(evt,Hiperglikemia,Berjalan);
    }//GEN-LAST:event_AktivitasSehariKeyPressed

    private void BerjalanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerjalanKeyPressed
        Valid.pindah(evt,AktivitasSehari,Pendengaran);
    }//GEN-LAST:event_BerjalanKeyPressed

    private void BentukDadaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BentukDadaKeyPressed
        Valid.pindah(evt,LingkarKepala,SuaraNapas);
    }//GEN-LAST:event_BentukDadaKeyPressed

    private void SuaraNapasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SuaraNapasKeyPressed
        Valid.pindah(evt,BentukDada,Obstruksi);
    }//GEN-LAST:event_SuaraNapasKeyPressed

    private void ObstruksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ObstruksiKeyPressed
        Valid.pindah(evt,SuaraNapas,JenisNapas);
    }//GEN-LAST:event_ObstruksiKeyPressed

    private void JenisNapasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JenisNapasKeyPressed
        Valid.pindah(evt,Obstruksi,IramaNapas);
    }//GEN-LAST:event_JenisNapasKeyPressed

    private void IramaNapasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IramaNapasKeyPressed
        Valid.pindah(evt,JenisNapas,Batuk);
    }//GEN-LAST:event_IramaNapasKeyPressed

    private void BatukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BatukKeyPressed
        Valid.pindah(evt,IramaNapas,Sekret);
    }//GEN-LAST:event_BatukKeyPressed

    private void SekretKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SekretKeyPressed
        Valid.pindah(evt,Batuk,CupingHidung);
    }//GEN-LAST:event_SekretKeyPressed

    private void CupingHidungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CupingHidungKeyPressed
        Valid.pindah(evt,Sekret,RetraksiDada);
    }//GEN-LAST:event_CupingHidungKeyPressed

    private void RetraksiDadaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RetraksiDadaKeyPressed
        Valid.pindah(evt,CupingHidung,KetRetraksiDada);
    }//GEN-LAST:event_RetraksiDadaKeyPressed

    private void KetRetraksiDadaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetRetraksiDadaKeyPressed
        Valid.pindah(evt,RetraksiDada,AlatBantuNapas);
    }//GEN-LAST:event_KetRetraksiDadaKeyPressed

    private void AlatBantuNapasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlatBantuNapasKeyPressed
        Valid.pindah(evt,KetRetraksiDada,KetAlatBantuNapas);
    }//GEN-LAST:event_AlatBantuNapasKeyPressed

    private void KetAlatBantuNapasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetAlatBantuNapasKeyPressed
        Valid.pindah(evt,AlatBantuNapas,Ventilator);
    }//GEN-LAST:event_KetAlatBantuNapasKeyPressed

    private void VentilatorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_VentilatorKeyPressed
        Valid.pindah(evt,KetAlatBantuNapas,WSD);
    }//GEN-LAST:event_VentilatorKeyPressed

    private void WSDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WSDKeyPressed
        Valid.pindah(evt,Ventilator,NadiKarotis);
    }//GEN-LAST:event_WSDKeyPressed

    private void NadiKarotisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NadiKarotisKeyPressed
        Valid.pindah(evt,WSD,NadiPerifer);
    }//GEN-LAST:event_NadiKarotisKeyPressed

    private void NadiPeriferKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NadiPeriferKeyPressed
        Valid.pindah(evt,NadiKarotis,NyeriDada);
    }//GEN-LAST:event_NadiPeriferKeyPressed

    private void NyeriDadaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NyeriDadaKeyPressed
        Valid.pindah(evt,NadiPerifer,IramaJantung);
    }//GEN-LAST:event_NyeriDadaKeyPressed

    private void IramaJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IramaJantungKeyPressed
        Valid.pindah(evt,NyeriDada,BunyiJantung);
    }//GEN-LAST:event_IramaJantungKeyPressed

    private void BunyiJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BunyiJantungKeyPressed
        Valid.pindah(evt,IramaJantung,CRT);
    }//GEN-LAST:event_BunyiJantungKeyPressed

    private void CRTKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CRTKeyPressed
        Valid.pindah(evt,BunyiJantung,Akral);
    }//GEN-LAST:event_CRTKeyPressed

    private void AkralKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AkralKeyPressed
        Valid.pindah(evt,CRT,JVP);
    }//GEN-LAST:event_AkralKeyPressed

    private void JVPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JVPKeyPressed
        Valid.pindah(evt,Akral,CVP);
    }//GEN-LAST:event_JVPKeyPressed

    private void CVPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CVPKeyPressed
        Valid.pindah(evt,JVP,InterpretasiEKG);
    }//GEN-LAST:event_CVPKeyPressed

    private void InterpretasiEKGKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InterpretasiEKGKeyPressed
        Valid.pindah(evt,CVP,RefleksFisiologis);
    }//GEN-LAST:event_InterpretasiEKGKeyPressed

    private void RefleksFisiologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RefleksFisiologisKeyPressed
        Valid.pindah(evt,InterpretasiEKG,RefleksPatologis);
    }//GEN-LAST:event_RefleksFisiologisKeyPressed

    private void RefleksPatologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RefleksPatologisKeyPressed
        Valid.pindah(evt,RefleksFisiologis,KeluhanPusing);
    }//GEN-LAST:event_RefleksPatologisKeyPressed

    private void KeluhanPusingKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanPusingKeyPressed
        Valid.pindah(evt,RefleksPatologis,Pupil);
    }//GEN-LAST:event_KeluhanPusingKeyPressed

    private void PupilKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PupilKeyPressed
        Valid.pindah(evt,KeluhanPusing,TandaPTIK);
    }//GEN-LAST:event_PupilKeyPressed

    private void TandaPTIKKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TandaPTIKKeyPressed
        Valid.pindah(evt,Pupil,CurigaFrakturCervikal);
    }//GEN-LAST:event_TandaPTIKKeyPressed

    private void CurigaFrakturCervikalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CurigaFrakturCervikalKeyPressed
        Valid.pindah(evt,TandaPTIK,TekananIntrakranial);
    }//GEN-LAST:event_CurigaFrakturCervikalKeyPressed

    private void TekananIntrakranialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TekananIntrakranialKeyPressed
        Valid.pindah(evt,CurigaFrakturCervikal,KebersihanGenital);
    }//GEN-LAST:event_TekananIntrakranialKeyPressed

    private void KebersihanGenitalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KebersihanGenitalKeyPressed
        Valid.pindah(evt,TekananIntrakranial,KeluhanKencing);
    }//GEN-LAST:event_KebersihanGenitalKeyPressed

    private void KeluhanKencingKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanKencingKeyPressed
        Valid.pindah(evt,KebersihanGenital,ProduksiUrin);
    }//GEN-LAST:event_KeluhanKencingKeyPressed

    private void ProduksiUrinKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ProduksiUrinKeyPressed
        Valid.pindah(evt,KeluhanKencing,IntakeOral);
    }//GEN-LAST:event_ProduksiUrinKeyPressed

    private void IntakeOralKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IntakeOralKeyPressed
        Valid.pindah(evt,ProduksiUrin,IntakeParenteral);
    }//GEN-LAST:event_IntakeOralKeyPressed

    private void IntakeParenteralKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IntakeParenteralKeyPressed
        Valid.pindah(evt,IntakeOral,Kateter);
    }//GEN-LAST:event_IntakeParenteralKeyPressed

    private void KateterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KateterKeyPressed
        Valid.pindah(evt,IntakeParenteral,MukosaMulut);
    }//GEN-LAST:event_KateterKeyPressed

    private void MukosaMulutKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MukosaMulutKeyPressed
        Valid.pindah(evt,Kateter,Tenggorokan);
    }//GEN-LAST:event_MukosaMulutKeyPressed

    private void TenggorokanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TenggorokanKeyPressed
        Valid.pindah(evt,MukosaMulut,Abdomen);
    }//GEN-LAST:event_TenggorokanKeyPressed

    private void AbdomenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AbdomenKeyPressed
        Valid.pindah(evt,Tenggorokan,NyeriTekan);
    }//GEN-LAST:event_AbdomenKeyPressed

    private void NyeriTekanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NyeriTekanKeyPressed
        Valid.pindah(evt,Abdomen,LukaOperasi);
    }//GEN-LAST:event_NyeriTekanKeyPressed

    private void LukaOperasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LukaOperasiKeyPressed
        Valid.pindah(evt,NyeriTekan,JejasAbdomen);
    }//GEN-LAST:event_LukaOperasiKeyPressed

    private void JejasAbdomenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JejasAbdomenKeyPressed
        Valid.pindah(evt,LukaOperasi,Peristaltik);
    }//GEN-LAST:event_JejasAbdomenKeyPressed

    private void PeristaltikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeristaltikKeyPressed
        Valid.pindah(evt,JejasAbdomen,BAB);
    }//GEN-LAST:event_PeristaltikKeyPressed

    private void BABKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BABKeyPressed
        Valid.pindah(evt,Peristaltik,KonsistensiBAB);
    }//GEN-LAST:event_BABKeyPressed

    private void KonsistensiBABKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KonsistensiBABKeyPressed
        Valid.pindah(evt,BAB,Diet);
    }//GEN-LAST:event_KonsistensiBABKeyPressed

    private void DietKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DietKeyPressed
        Valid.pindah(evt,KonsistensiBAB,PorsiMakan);
    }//GEN-LAST:event_DietKeyPressed

    private void PorsiMakanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PorsiMakanKeyPressed
        Valid.pindah(evt,Diet,PergerakanSendi);
    }//GEN-LAST:event_PorsiMakanKeyPressed

    private void PergerakanSendiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PergerakanSendiKeyPressed
        Valid.pindah(evt,PorsiMakan,KekuatanOtot);
    }//GEN-LAST:event_PergerakanSendiKeyPressed

    private void KekuatanOtotKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KekuatanOtotKeyPressed
        Valid.pindah(evt,PergerakanSendi,KelainanEkstremitas);
    }//GEN-LAST:event_KekuatanOtotKeyPressed

    private void KelainanEkstremitasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelainanEkstremitasKeyPressed
        Valid.pindah(evt,KekuatanOtot,KelainanTulangBelakang);
    }//GEN-LAST:event_KelainanEkstremitasKeyPressed

    private void KelainanTulangBelakangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelainanTulangBelakangKeyPressed
        Valid.pindah(evt,KelainanEkstremitas,Fraktur);
    }//GEN-LAST:event_KelainanTulangBelakangKeyPressed

    private void FrakturKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FrakturKeyPressed
        Valid.pindah(evt,KelainanTulangBelakang,TraksiSpalkGips);
    }//GEN-LAST:event_FrakturKeyPressed

    private void TraksiSpalkGipsKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TraksiSpalkGipsKeyPressed
        Valid.pindah(evt,Fraktur,SindromKompartemen);
    }//GEN-LAST:event_TraksiSpalkGipsKeyPressed

    private void SindromKompartemenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SindromKompartemenKeyPressed
        Valid.pindah(evt,TraksiSpalkGips,Kulit);
    }//GEN-LAST:event_SindromKompartemenKeyPressed

    private void KulitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KulitKeyPressed
        Valid.pindah(evt,SindromKompartemen,Dekubitus);
    }//GEN-LAST:event_KulitKeyPressed

    private void DekubitusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DekubitusKeyPressed
        Valid.pindah(evt,Kulit,Luka);
    }//GEN-LAST:event_DekubitusKeyPressed

    private void LukaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LukaKeyPressed
        Valid.pindah(evt,Dekubitus,Hipoglikemia);
    }//GEN-LAST:event_LukaKeyPressed

    private void HipoglikemiaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HipoglikemiaKeyPressed
        Valid.pindah(evt,Luka,Hiperglikemia);
    }//GEN-LAST:event_HipoglikemiaKeyPressed

    private void HiperglikemiaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HiperglikemiaKeyPressed
        Valid.pindah(evt,Hipoglikemia,AktivitasSehari);
    }//GEN-LAST:event_HiperglikemiaKeyPressed

    private void StatusPsikologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusPsikologisKeyPressed
        Valid.pindah(evt,HubunganKeluarga,KetPsikologis);
    }//GEN-LAST:event_StatusPsikologisKeyPressed

    private void KetPsikologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetPsikologisKeyPressed
        Valid.pindah(evt,StatusPsikologis,KebutuhanSpiritual);
    }//GEN-LAST:event_KetPsikologisKeyPressed

    private void HubunganKeluargaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HubunganKeluargaKeyPressed
        Valid.pindah(evt,KetTinggalDengan,StatusPsikologis);
    }//GEN-LAST:event_HubunganKeluargaKeyPressed

    private void TinggalDenganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TinggalDenganKeyPressed
        Valid.pindah(evt,Kognitif,KetTinggalDengan);
    }//GEN-LAST:event_TinggalDenganKeyPressed

    private void KetTinggalDenganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetTinggalDenganKeyPressed
        Valid.pindah(evt,TinggalDengan,HubunganKeluarga);
    }//GEN-LAST:event_KetTinggalDenganKeyPressed

    private void KebutuhanSpiritualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KebutuhanSpiritualKeyPressed
        Valid.pindah(evt,KetPsikologis,KetKebutuhanSpiritual);
    }//GEN-LAST:event_KebutuhanSpiritualKeyPressed

    private void KetKebutuhanSpiritualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKebutuhanSpiritualKeyPressed
        Valid.pindah(evt,KebutuhanSpiritual,NilaiKepercayaan);
    }//GEN-LAST:event_KetKebutuhanSpiritualKeyPressed

    private void NilaiKepercayaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NilaiKepercayaanKeyPressed
        Valid.pindah(evt,KetKebutuhanSpiritual,KetNilaiKepercayaan);
    }//GEN-LAST:event_NilaiKepercayaanKeyPressed

    private void KetNilaiKepercayaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetNilaiKepercayaanKeyPressed
        Valid.pindah(evt,NilaiKepercayaan,KendalaBiaya);
    }//GEN-LAST:event_KetNilaiKepercayaanKeyPressed

    private void KendalaBiayaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KendalaBiayaKeyPressed
        Valid.pindah(evt,KetNilaiKepercayaan,KetKendalaBiaya);
    }//GEN-LAST:event_KendalaBiayaKeyPressed

    private void KetKendalaBiayaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKendalaBiayaKeyPressed
        Valid.pindah(evt,KendalaBiaya,PersonalHygiene);
    }//GEN-LAST:event_KetKendalaBiayaKeyPressed

    private void PersonalHygieneKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PersonalHygieneKeyPressed
        Valid.pindah(evt,KetKendalaBiaya,KebutuhanTidur);
    }//GEN-LAST:event_PersonalHygieneKeyPressed

    private void KebutuhanTidurKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KebutuhanTidurKeyPressed
        Valid.pindah(evt,PersonalHygiene,Laboratorium);
    }//GEN-LAST:event_KebutuhanTidurKeyPressed

    private void LaboratoriumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LaboratoriumKeyPressed
        Valid.pindah2(evt,KebutuhanTidur,Radiologi);
    }//GEN-LAST:event_LaboratoriumKeyPressed

    private void RadiologiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RadiologiKeyPressed
        Valid.pindah2(evt,Laboratorium,Bicara);
    }//GEN-LAST:event_RadiologiKeyPressed

    private void BicaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BicaraKeyPressed
        Valid.pindah(evt,Radiologi,KetBicara);
    }//GEN-LAST:event_BicaraKeyPressed

    private void KetBicaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetBicaraKeyPressed
        Valid.pindah(evt,Bicara,BahasaAktif);
    }//GEN-LAST:event_KetBicaraKeyPressed

    private void BahasaAktifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BahasaAktifKeyPressed
        Valid.pindah(evt,KetBicara,BahasaIsyarat);
    }//GEN-LAST:event_BahasaAktifKeyPressed

    private void PenerjemahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenerjemahKeyPressed
        Valid.pindah(evt,BahasaIsyarat,KetPenerjemah);
    }//GEN-LAST:event_PenerjemahKeyPressed

    private void KetPenerjemahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetPenerjemahKeyPressed
        Valid.pindah(evt,Penerjemah,PendidikanPJ);
    }//GEN-LAST:event_KetPenerjemahKeyPressed

    private void BahasaIsyaratKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BahasaIsyaratKeyPressed
        Valid.pindah(evt,BahasaAktif,Penerjemah);
    }//GEN-LAST:event_BahasaIsyaratKeyPressed

    private void HambatanBahasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanBahasaKeyPressed
        Valid.pindah(evt,KetPendidikanPJ,HambatanCemas);
    }//GEN-LAST:event_HambatanBahasaKeyPressed

    private void HambatanCemasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanCemasKeyPressed
        Valid.pindah(evt,HambatanBahasa,HambatanKognitif);
    }//GEN-LAST:event_HambatanCemasKeyPressed

    private void HambatanKognitifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanKognitifKeyPressed
        Valid.pindah(evt,HambatanCemas,HambatanPendengaran);
    }//GEN-LAST:event_HambatanKognitifKeyPressed

    private void HambatanPendengaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanPendengaranKeyPressed
        Valid.pindah(evt,HambatanKognitif,HambatanPenglihatan);
    }//GEN-LAST:event_HambatanPendengaranKeyPressed

    private void HambatanPenglihatanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanPenglihatanKeyPressed
        Valid.pindah(evt,HambatanPendengaran,HambatanMotivasiBuruk);
    }//GEN-LAST:event_HambatanPenglihatanKeyPressed

    private void HambatanEmosiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanEmosiKeyPressed
        Valid.pindah(evt,HambatanButaHuruf,KetHambatan);
    }//GEN-LAST:event_HambatanEmosiKeyPressed

    private void HambatanHilangMemoriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanHilangMemoriKeyPressed
        Valid.pindah(evt,HambatanMotivasiBuruk,HambatanKesulitanBicara);
    }//GEN-LAST:event_HambatanHilangMemoriKeyPressed

    private void HambatanMotivasiBurukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanMotivasiBurukKeyPressed
        Valid.pindah(evt,HambatanPenglihatan,HambatanHilangMemori);
    }//GEN-LAST:event_HambatanMotivasiBurukKeyPressed

    private void HambatanKesulitanBicaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanKesulitanBicaraKeyPressed
        Valid.pindah(evt,HambatanHilangMemori,HambatanBudaya);
    }//GEN-LAST:event_HambatanKesulitanBicaraKeyPressed

    private void HambatanKeterbatasanFisikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanKeterbatasanFisikKeyPressed
        Valid.pindah(evt,HambatanBudaya,HambatanButaHuruf);
    }//GEN-LAST:event_HambatanKeterbatasanFisikKeyPressed

    private void HambatanButaHurufKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanButaHurufKeyPressed
        Valid.pindah(evt,HambatanKeterbatasanFisik,HambatanEmosi);
    }//GEN-LAST:event_HambatanButaHurufKeyPressed

    private void HambatanBudayaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanBudayaKeyPressed
        Valid.pindah(evt,HambatanKesulitanBicara,HambatanKeterbatasanFisik);
    }//GEN-LAST:event_HambatanBudayaKeyPressed

    private void KetHambatanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetHambatanKeyPressed
        Valid.pindah(evt,HambatanEmosi,BelajarMenulis);
    }//GEN-LAST:event_KetHambatanKeyPressed

    private void BelajarMenulisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarMenulisKeyPressed
        Valid.pindah(evt,KetHambatan,BelajarDiskusi);
    }//GEN-LAST:event_BelajarMenulisKeyPressed

    private void BelajarDiskusiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarDiskusiKeyPressed
        Valid.pindah(evt,BelajarMenulis,BelajarMendengar);
    }//GEN-LAST:event_BelajarDiskusiKeyPressed

    private void BelajarMendengarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarMendengarKeyPressed
        Valid.pindah(evt,BelajarDiskusi,BelajarMembaca);
    }//GEN-LAST:event_BelajarMendengarKeyPressed

    private void BelajarDemonstrasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarDemonstrasiKeyPressed
        Valid.pindah(evt,BelajarAudioVisual,InfoProsesPenyakit);
    }//GEN-LAST:event_BelajarDemonstrasiKeyPressed

    private void BelajarMembacaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarMembacaKeyPressed
        Valid.pindah(evt,BelajarMendengar,BelajarAudioVisual);
    }//GEN-LAST:event_BelajarMembacaKeyPressed

    private void BelajarAudioVisualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarAudioVisualKeyPressed
        Valid.pindah(evt,BelajarMembaca,BelajarDemonstrasi);
    }//GEN-LAST:event_BelajarAudioVisualKeyPressed

    private void PendidikanPJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PendidikanPJKeyPressed
        Valid.pindah(evt,KetPenerjemah,KetPendidikanPJ);
    }//GEN-LAST:event_PendidikanPJKeyPressed

    private void KetPendidikanPJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetPendidikanPJKeyPressed
        Valid.pindah(evt,PendidikanPJ,HambatanBahasa);
    }//GEN-LAST:event_KetPendidikanPJKeyPressed

    private void InfoProsesPenyakitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InfoProsesPenyakitKeyPressed
        Valid.pindah(evt,BelajarDemonstrasi,InfoTerapiObat);
    }//GEN-LAST:event_InfoProsesPenyakitKeyPressed

    private void InfoTerapiObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InfoTerapiObatKeyPressed
        Valid.pindah(evt,InfoProsesPenyakit,KetInfoLainnya);
    }//GEN-LAST:event_InfoTerapiObatKeyPressed

    private void KetInfoLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetInfoLainnyaKeyPressed
        Valid.pindah(evt,InfoTerapiObat,SkalaMorse1);
    }//GEN-LAST:event_KetInfoLainnyaKeyPressed

    private void SkalaMorse1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMorse1KeyPressed
        Valid.pindah(evt,KetInfoLainnya,SkalaMorse2);
    }//GEN-LAST:event_SkalaMorse1KeyPressed

    private void SkalaMorse2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMorse2KeyPressed
        Valid.pindah(evt,SkalaMorse1,SkalaMorse3);
    }//GEN-LAST:event_SkalaMorse2KeyPressed

    private void SkalaMorse3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMorse3KeyPressed
        Valid.pindah(evt,SkalaMorse2,SkalaMorse4);
    }//GEN-LAST:event_SkalaMorse3KeyPressed

    private void SkalaMorse4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMorse4KeyPressed
        Valid.pindah(evt,SkalaMorse3,SkalaMorse5);
    }//GEN-LAST:event_SkalaMorse4KeyPressed

    private void SkalaMorse5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMorse5KeyPressed
        Valid.pindah(evt,SkalaMorse4,SkalaMorse6);
    }//GEN-LAST:event_SkalaMorse5KeyPressed

    private void SkalaMorse6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMorse6KeyPressed
        if(TabSkriningGizi.getSelectedIndex()==0){
            Valid.pindah(evt,SkalaMorse5,SkalaMST1);
        }else{
            Valid.pindah(evt,SkalaMorse5,SkalaMNA1);
        }
    }//GEN-LAST:event_SkalaMorse6KeyPressed

    private void SkalaMST1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMST1KeyPressed
        Valid.pindah(evt,SkalaMorse6,SkalaMST2);
    }//GEN-LAST:event_SkalaMST1KeyPressed

    private void SkalaMST2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMST2KeyPressed
        Valid.pindah(evt,SkalaMST1,DiagnosisKhusus);
    }//GEN-LAST:event_SkalaMST2KeyPressed

    private void DiagnosisKhususKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisKhususKeyPressed
        Valid.pindah(evt,SkalaMST2,KetDiagnosisKhusus);
    }//GEN-LAST:event_DiagnosisKhususKeyPressed

    private void KetDiagnosisKhususKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetDiagnosisKhususKeyPressed
        Valid.pindah(evt,DiagnosisKhusus,DiberitahukanGizi);
    }//GEN-LAST:event_KetDiagnosisKhususKeyPressed

    private void SkalaMNA1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMNA1KeyPressed
        Valid.pindah(evt,SkalaMorse6,SkalaMNA2);
    }//GEN-LAST:event_SkalaMNA1KeyPressed

    private void SkalaMNA2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMNA2KeyPressed
        Valid.pindah(evt,SkalaMNA1,SkalaMNA3);
    }//GEN-LAST:event_SkalaMNA2KeyPressed

    private void SkalaMNA3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMNA3KeyPressed
        Valid.pindah(evt,SkalaMNA2,SkalaMNA4);
    }//GEN-LAST:event_SkalaMNA3KeyPressed

    private void SkalaMNA4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMNA4KeyPressed
        Valid.pindah(evt,SkalaMNA3,SkalaMNA5);
    }//GEN-LAST:event_SkalaMNA4KeyPressed

    private void SkalaMNA5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMNA5KeyPressed
        Valid.pindah(evt,SkalaMNA4,SkalaMNA6);
    }//GEN-LAST:event_SkalaMNA5KeyPressed

    private void SkalaMNA6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaMNA6KeyPressed
        Valid.pindah(evt,SkalaMNA5,DiagnosisKhususMNA);
    }//GEN-LAST:event_SkalaMNA6KeyPressed

    private void DiberitahukanGiziKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiberitahukanGiziKeyPressed
        if(TabSkriningGizi.getSelectedIndex()==0){
            Valid.pindah(evt,KetDiagnosisKhusus,JamDiberitahukanGizi);
        }else{
            Valid.pindah(evt,KetDiagnosisKhususMNA,JamDiberitahukanGizi);
        }
    }//GEN-LAST:event_DiberitahukanGiziKeyPressed

    private void JamDiberitahukanGiziKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamDiberitahukanGiziKeyPressed
        Valid.pindah(evt,DiberitahukanGizi,DibacaAhliGizi);
    }//GEN-LAST:event_JamDiberitahukanGiziKeyPressed

    private void DibacaAhliGiziKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DibacaAhliGiziKeyPressed
        Valid.pindah(evt,JamDiberitahukanGizi,JamDibacaAhliGizi);
    }//GEN-LAST:event_DibacaAhliGiziKeyPressed

    private void JamDibacaAhliGiziKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamDibacaAhliGiziKeyPressed
        Valid.pindah(evt,DibacaAhliGizi,KeluhanNyeri);
    }//GEN-LAST:event_JamDibacaAhliGiziKeyPressed

    private void DiagnosisKhususMNAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisKhususMNAKeyPressed
        Valid.pindah(evt,SkalaMNA6,KetDiagnosisKhususMNA);
    }//GEN-LAST:event_DiagnosisKhususMNAKeyPressed

    private void KetDiagnosisKhususMNAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetDiagnosisKhususMNAKeyPressed
        Valid.pindah(evt,DiagnosisKhususMNA,DiberitahukanGizi);
    }//GEN-LAST:event_KetDiagnosisKhususMNAKeyPressed

    private void KeluhanNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanNyeriKeyPressed
        Valid.pindah(evt,JamDibacaAhliGizi,AlatUkurNyeri);
    }//GEN-LAST:event_KeluhanNyeriKeyPressed

    private void AlatUkurNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlatUkurNyeriKeyPressed
        Valid.pindah(evt,KeluhanNyeri,SkalaNyeri);
    }//GEN-LAST:event_AlatUkurNyeriKeyPressed

    private void SkalaNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaNyeriKeyPressed
        Valid.pindah(evt,AlatUkurNyeri,KategoriNyeri);
    }//GEN-LAST:event_SkalaNyeriKeyPressed

    private void KategoriNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KategoriNyeriKeyPressed
        Valid.pindah(evt,SkalaNyeri,LokasiNyeri);
    }//GEN-LAST:event_KategoriNyeriKeyPressed

    private void LokasiNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LokasiNyeriKeyPressed
        Valid.pindah(evt,KategoriNyeri,NyeriBerpindah);
    }//GEN-LAST:event_LokasiNyeriKeyPressed

    private void NyeriBerpindahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NyeriBerpindahKeyPressed
        Valid.pindah(evt,LokasiNyeri,LamaNyeri);
    }//GEN-LAST:event_NyeriBerpindahKeyPressed

    private void LamaNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaNyeriKeyPressed
        Valid.pindah(evt,NyeriBerpindah,FrekuensiNyeri);
    }//GEN-LAST:event_LamaNyeriKeyPressed

    private void FrekuensiNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FrekuensiNyeriKeyPressed
        Valid.pindah(evt,LamaNyeri,DurasiNyeri);
    }//GEN-LAST:event_FrekuensiNyeriKeyPressed

    private void DurasiNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DurasiNyeriKeyPressed
        Valid.pindah(evt,FrekuensiNyeri,RasaNyeriTajam);
    }//GEN-LAST:event_DurasiNyeriKeyPressed

    private void RasaNyeriTajamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriTajamKeyPressed
        Valid.pindah(evt,DurasiNyeri,RasaNyeriTumpul);
    }//GEN-LAST:event_RasaNyeriTajamKeyPressed

    private void RasaNyeriTumpulKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriTumpulKeyPressed
        Valid.pindah(evt,RasaNyeriTajam,RasaNyeriKram);
    }//GEN-LAST:event_RasaNyeriTumpulKeyPressed

    private void RasaNyeriDitarikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriDitarikKeyPressed
        Valid.pindah(evt,RasaNyeriDitikam,RasaNyeriDitusuk);
    }//GEN-LAST:event_RasaNyeriDitarikKeyPressed

    private void RasaNyeriDitusukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriDitusukKeyPressed
        Valid.pindah(evt,RasaNyeriDitarik,RasaNyeriDipukul);
    }//GEN-LAST:event_RasaNyeriDitusukKeyPressed

    private void RasaNyeriDipukulKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriDipukulKeyPressed
        Valid.pindah(evt,RasaNyeriDitusuk,RasaNyeriBerdenyut);
    }//GEN-LAST:event_RasaNyeriDipukulKeyPressed

    private void RasaNyeriDibakarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriDibakarKeyPressed
        Valid.pindah(evt,RasaNyeriBerdenyut,PeringanNyeriKompres);
    }//GEN-LAST:event_RasaNyeriDibakarKeyPressed

    private void RasaNyeriBerdenyutKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriBerdenyutKeyPressed
        Valid.pindah(evt,RasaNyeriDipukul,RasaNyeriDibakar);
    }//GEN-LAST:event_RasaNyeriBerdenyutKeyPressed

    private void RasaNyeriDitikamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriDitikamKeyPressed
        Valid.pindah(evt,RasaNyeriKram,RasaNyeriDitarik);
    }//GEN-LAST:event_RasaNyeriDitikamKeyPressed

    private void RasaNyeriKramKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RasaNyeriKramKeyPressed
        Valid.pindah(evt,RasaNyeriTumpul,RasaNyeriDitikam);
    }//GEN-LAST:event_RasaNyeriKramKeyPressed

    private void PeringanNyeriKompresKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriKompresKeyPressed
        Valid.pindah(evt,RasaNyeriDibakar,PeringanNyeriAktivitas);
    }//GEN-LAST:event_PeringanNyeriKompresKeyPressed

    private void PeringanNyeriAktivitasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriAktivitasKeyPressed
        Valid.pindah(evt,PeringanNyeriKompres,PeringanNyeriPosisi);
    }//GEN-LAST:event_PeringanNyeriAktivitasKeyPressed

    private void PeringanNyeriMinumObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriMinumObatKeyPressed
        Valid.pindah(evt,PeringanNyeriPosisi,KetPeringanNyeri);
    }//GEN-LAST:event_PeringanNyeriMinumObatKeyPressed

    private void PeringanNyeriPosisiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriPosisiKeyPressed
        Valid.pindah(evt,PeringanNyeriAktivitas,PeringanNyeriMinumObat);
    }//GEN-LAST:event_PeringanNyeriPosisiKeyPressed

    private void KetPeringanNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetPeringanNyeriKeyPressed
        Valid.pindah(evt,PeringanNyeriMinumObat,TCariMasalah);
    }//GEN-LAST:event_KetPeringanNyeriKeyPressed

    private void SkalaMorse1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMorse1ItemStateChanged
        hitungMorse();
    }//GEN-LAST:event_SkalaMorse1ItemStateChanged

    private void SkalaMorse2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMorse2ItemStateChanged
        hitungMorse();
    }//GEN-LAST:event_SkalaMorse2ItemStateChanged

    private void SkalaMorse3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMorse3ItemStateChanged
        hitungMorse();
    }//GEN-LAST:event_SkalaMorse3ItemStateChanged

    private void SkalaMorse4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMorse4ItemStateChanged
        hitungMorse();
    }//GEN-LAST:event_SkalaMorse4ItemStateChanged

    private void SkalaMorse5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMorse5ItemStateChanged
        hitungMorse();
    }//GEN-LAST:event_SkalaMorse5ItemStateChanged

    private void SkalaMorse6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMorse6ItemStateChanged
        hitungMorse();
    }//GEN-LAST:event_SkalaMorse6ItemStateChanged

    private void SkalaMST1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMST1ItemStateChanged
        hitungMST();
    }//GEN-LAST:event_SkalaMST1ItemStateChanged

    private void SkalaMST2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMST2ItemStateChanged
        hitungMST();
    }//GEN-LAST:event_SkalaMST2ItemStateChanged

    private void SkalaMNA1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMNA1ItemStateChanged
        hitungMNA();
    }//GEN-LAST:event_SkalaMNA1ItemStateChanged

    private void SkalaMNA2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMNA2ItemStateChanged
        hitungMNA();
    }//GEN-LAST:event_SkalaMNA2ItemStateChanged

    private void SkalaMNA3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMNA3ItemStateChanged
        hitungMNA();
    }//GEN-LAST:event_SkalaMNA3ItemStateChanged

    private void SkalaMNA4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMNA4ItemStateChanged
        hitungMNA();
    }//GEN-LAST:event_SkalaMNA4ItemStateChanged

    private void SkalaMNA5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMNA5ItemStateChanged
        hitungMNA();
    }//GEN-LAST:event_SkalaMNA5ItemStateChanged

    private void SkalaMNA6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaMNA6ItemStateChanged
        hitungMNA();
    }//GEN-LAST:event_SkalaMNA6ItemStateChanged

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->{
            if(new File("./cache/masalahkeperawatanintensif.iyem").exists()&&(Valid.daysOld("./cache/masalahkeperawatanintensif.iyem")<30)){
                tampilMasalah2();
            }else{
                tampilMasalah();
            }
            if(!(new File("./cache/rencanakeperawatanintensif.iyem").exists()&&(Valid.daysOld("./cache/rencanakeperawatanintensif.iyem")<30))){
                tampilRencana();
            }
        });

        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
            });

            TCariMasalah.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCariMasalah.getText().length()>2){
                        runBackground(() ->tampilMasalah2());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCariMasalah.getText().length()>2){
                        runBackground(() ->tampilMasalah2());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCariMasalah.getText().length()>2){
                        runBackground(() ->tampilMasalah2());
                    }
                }
            });
        }
    }//GEN-LAST:event_formWindowOpened

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isMenu();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data yang mau ditampilkan...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void BtnPrint1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrint1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String pilihan =(String)JOptionPane.showInputDialog(null,"Silahkan pilih cetakan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan","Laporan PDF E-Sign","Laporan PDF Sertisign"},"Laporan");
            if(pilihan==null){
                pilihan="";
            }
            if(pilihan.equals("Laporan")){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",cachelogo.getLogo());
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),11).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),10).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()));
                try {
                    teksmasalah="";
                    ps2=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa_masalah on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah");
                    try {
                        ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            teksmasalah=teksmasalah+(teksmasalah.equals("")?"":"\n")+rs2.getString("nama_masalah");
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
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                }
                param.put("masalah",teksmasalah);
                try {
                    teksmasalah="";
                    ps2=koneksi.prepareStatement(
                        "select master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa_rencana on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana");
                    try {
                        ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            teksmasalah=teksmasalah+(teksmasalah.equals("")?"":"\n")+rs2.getString("rencana_keperawatan");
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
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                }
                param.put("rencana",teksmasalah);
                Valid.MyReportqry("rptCetakPenilaianAwalKeperawatanIntensifDewasa.jasper","report","::[ Laporan Pengkajian Awal Keperawatan Intensif Dewasa (HCU/ICU) ]::",
                            "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaan,penjab.png_jawab,reg_periksa.tgl_registrasi,"+
                            "reg_periksa.jam_reg,penilaian_awal_keperawatan_intensif_dewasa.tanggal,penilaian_awal_keperawatan_intensif_dewasa.nip,petugas.nama,penilaian_awal_keperawatan_intensif_dewasa.kd_dokter,dokter.nm_dokter,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.informasi,penilaian_awal_keperawatan_intensif_dewasa.ket_informasi,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.diagnosis_medis,penilaian_awal_keperawatan_intensif_dewasa.kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.kasus_trauma,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.rpd_diabetes,penilaian_awal_keperawatan_intensif_dewasa.rpd_hepatitis,penilaian_awal_keperawatan_intensif_dewasa.rpd_stroke,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpd_ginjal,penilaian_awal_keperawatan_intensif_dewasa.rpd_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpd_tbc,penilaian_awal_keperawatan_intensif_dewasa.rpd_jantung,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpd_keganasan,penilaian_awal_keperawatan_intensif_dewasa.rpd_lainnya,penilaian_awal_keperawatan_intensif_dewasa.pernah_dirawat,penilaian_awal_keperawatan_intensif_dewasa.dirawat_kapan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.dirawat_dimana,penilaian_awal_keperawatan_intensif_dewasa.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_dewasa.riwayat_operasi,penilaian_awal_keperawatan_intensif_dewasa.obat_saat_ini,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.komplementer_jamu_herbal,penilaian_awal_keperawatan_intensif_dewasa.komplementer_akupunktur,penilaian_awal_keperawatan_intensif_dewasa.komplementer_pijat_massage,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.komplementer_lainnya,penilaian_awal_keperawatan_intensif_dewasa.alergi,penilaian_awal_keperawatan_intensif_dewasa.merokok,penilaian_awal_keperawatan_intensif_dewasa.jumlah_rokok,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.alkohol,penilaian_awal_keperawatan_intensif_dewasa.jumlah_alkohol,penilaian_awal_keperawatan_intensif_dewasa.obat_tidur_narkoba,penilaian_awal_keperawatan_intensif_dewasa.olahraga,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpk_asma,penilaian_awal_keperawatan_intensif_dewasa.rpk_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpk_jantung,penilaian_awal_keperawatan_intensif_dewasa.rpk_diabetes,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpk_lainnya,penilaian_awal_keperawatan_intensif_dewasa.keluhan_utama,penilaian_awal_keperawatan_intensif_dewasa.lama_keluhan,penilaian_awal_keperawatan_intensif_dewasa.mulai_timbul_keluhan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.sifat_keluhan,penilaian_awal_keperawatan_intensif_dewasa.penyerta_nyeri,penilaian_awal_keperawatan_intensif_dewasa.penyerta_deformitas,penilaian_awal_keperawatan_intensif_dewasa.penyerta_hilang_fungsi,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.penyerta_kekakuan_sendi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_bengkak_hematoma,penilaian_awal_keperawatan_intensif_dewasa.penyerta_keterbatasan_gerak,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.keterangan_faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.perjalanan_penyakit,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.pengobatan_dilakukan,penilaian_awal_keperawatan_intensif_dewasa.kesadaran,penilaian_awal_keperawatan_intensif_dewasa.gcs_e,penilaian_awal_keperawatan_intensif_dewasa.gcs_m,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.gcs_v,penilaian_awal_keperawatan_intensif_dewasa.td,penilaian_awal_keperawatan_intensif_dewasa.nadi,penilaian_awal_keperawatan_intensif_dewasa.suhu,penilaian_awal_keperawatan_intensif_dewasa.rr,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.spo2,penilaian_awal_keperawatan_intensif_dewasa.bb,penilaian_awal_keperawatan_intensif_dewasa.tb,penilaian_awal_keperawatan_intensif_dewasa.lingkar_kepala,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.penglihatan,penilaian_awal_keperawatan_intensif_dewasa.penciuman,penilaian_awal_keperawatan_intensif_dewasa.pendengaran,penilaian_awal_keperawatan_intensif_dewasa.kognitif,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.aktivitas_sehari_hari,penilaian_awal_keperawatan_intensif_dewasa.berjalan,penilaian_awal_keperawatan_intensif_dewasa.bentuk_dada,penilaian_awal_keperawatan_intensif_dewasa.suara_napas,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_dewasa.jenis_napas,penilaian_awal_keperawatan_intensif_dewasa.irama_napas,penilaian_awal_keperawatan_intensif_dewasa.batuk,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.sekret,penilaian_awal_keperawatan_intensif_dewasa.retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.pernapasan_cuping_hidung,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.penggunaan_ventilator,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.wsd,penilaian_awal_keperawatan_intensif_dewasa.nadi_karotis,penilaian_awal_keperawatan_intensif_dewasa.nadi_perifer,penilaian_awal_keperawatan_intensif_dewasa.nyeri_dada,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.irama_jantung,penilaian_awal_keperawatan_intensif_dewasa.bunyi_jantung,penilaian_awal_keperawatan_intensif_dewasa.crt,penilaian_awal_keperawatan_intensif_dewasa.akral,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.jvp,penilaian_awal_keperawatan_intensif_dewasa.cvp,penilaian_awal_keperawatan_intensif_dewasa.interpretasi_ekg,penilaian_awal_keperawatan_intensif_dewasa.refleks_fisiologis,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.refleks_patologis,penilaian_awal_keperawatan_intensif_dewasa.keluhan_pusing,penilaian_awal_keperawatan_intensif_dewasa.pupil,penilaian_awal_keperawatan_intensif_dewasa.tanda_ptik,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.curiga_fraktur_cervikal,penilaian_awal_keperawatan_intensif_dewasa.tekanan_intrakranial,penilaian_awal_keperawatan_intensif_dewasa.kebersihan_genital,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keluhan_kencing,penilaian_awal_keperawatan_intensif_dewasa.produksi_urin,penilaian_awal_keperawatan_intensif_dewasa.intake_oral,penilaian_awal_keperawatan_intensif_dewasa.intake_parenteral,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_dewasa.mukosa_mulut,penilaian_awal_keperawatan_intensif_dewasa.tenggorokan,penilaian_awal_keperawatan_intensif_dewasa.abdomen,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.nyeri_tekan,penilaian_awal_keperawatan_intensif_dewasa.luka_operasi,penilaian_awal_keperawatan_intensif_dewasa.jejas_abdomen,penilaian_awal_keperawatan_intensif_dewasa.peristaltik,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.bab,penilaian_awal_keperawatan_intensif_dewasa.konsistensi_bab,penilaian_awal_keperawatan_intensif_dewasa.diet,penilaian_awal_keperawatan_intensif_dewasa.porsi_makan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.pergerakan_sendi,penilaian_awal_keperawatan_intensif_dewasa.kekuatan_otot,penilaian_awal_keperawatan_intensif_dewasa.kelainan_ekstremitas,penilaian_awal_keperawatan_intensif_dewasa.kelainan_tulang_belakang,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.fraktur,penilaian_awal_keperawatan_intensif_dewasa.traksi_spalk_gips,penilaian_awal_keperawatan_intensif_dewasa.sindrom_kompartemen,penilaian_awal_keperawatan_intensif_dewasa.kulit,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.dekubitus,penilaian_awal_keperawatan_intensif_dewasa.luka,penilaian_awal_keperawatan_intensif_dewasa.hipoglikemia,penilaian_awal_keperawatan_intensif_dewasa.hiperglikemia,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.status_psikologis,penilaian_awal_keperawatan_intensif_dewasa.keterangan_psikologis,penilaian_awal_keperawatan_intensif_dewasa.hubungan_keluarga,penilaian_awal_keperawatan_intensif_dewasa.tinggal_dengan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keterangan_tinggal_dengan,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kebutuhan_spiritual,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.keterangan_nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.kendala_biaya,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_dewasa.personal_hygiene,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_tidur,penilaian_awal_keperawatan_intensif_dewasa.laboratorium,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.radiologi,penilaian_awal_keperawatan_intensif_dewasa.bicara,penilaian_awal_keperawatan_intensif_dewasa.keterangan_bicara,penilaian_awal_keperawatan_intensif_dewasa.bahasa_aktif_pasif,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.perlu_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_isyarat,penilaian_awal_keperawatan_intensif_dewasa.hambatan_bahasa,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_cemas,penilaian_awal_keperawatan_intensif_dewasa.hambatan_kognitif,penilaian_awal_keperawatan_intensif_dewasa.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_dewasa.hambatan_penglihatan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_emosi,penilaian_awal_keperawatan_intensif_dewasa.hambatan_hilang_memori,penilaian_awal_keperawatan_intensif_dewasa.hambatan_motivasi_buruk,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_kesulitan_bicara,penilaian_awal_keperawatan_intensif_dewasa.hambatan_keterbatasan_fisik,penilaian_awal_keperawatan_intensif_dewasa.hambatan_buta_huruf,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_dewasa.hambatan_lainnya,penilaian_awal_keperawatan_intensif_dewasa.belajar_menulis,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.belajar_diskusi,penilaian_awal_keperawatan_intensif_dewasa.belajar_mendengar,penilaian_awal_keperawatan_intensif_dewasa.belajar_demonstrasi,penilaian_awal_keperawatan_intensif_dewasa.belajar_membaca,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.belajar_audio_visual,penilaian_awal_keperawatan_intensif_dewasa.pendidikan_pj,penilaian_awal_keperawatan_intensif_dewasa.keterangan_pendidikan_pj,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.info_proses_penyakit,penilaian_awal_keperawatan_intensif_dewasa.info_terapi_obat,penilaian_awal_keperawatan_intensif_dewasa.info_lainnya,penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_skala1,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai1,penilaian_awal_keperawatan_intensif_dewasa.morse_skala2,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai2,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_skala3,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai3,penilaian_awal_keperawatan_intensif_dewasa.morse_skala4,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai4,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_skala5,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai5,penilaian_awal_keperawatan_intensif_dewasa.morse_skala6,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai6,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_total,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala1,'') as mst_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai1,0) as mst_nilai1,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala2,'') as mst_skala2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai2,0) as mst_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_total,0) as mst_total,"+
                            "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.diagnosis_khusus_gizi),'') as diagnosis_khusus_gizi,"+
                            "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.keterangan_diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.keterangan_diagnosis_khusus_gizi),'') as keterangan_diagnosis_khusus_gizi,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala1,'') as mna_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai1,0) as mna_nilai1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala2,'') as mna_skala2,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai2,0) as mna_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala3,'') as mna_skala3,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai3,0) as mna_nilai3,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala4,'') as mna_skala4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai4,0) as mna_nilai4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala5,'') as mna_skala5,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai5,0) as mna_nilai5,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala6,'') as mna_skala6,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai6,0) as mna_nilai6,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_total,0) as mna_total,penilaian_awal_keperawatan_intensif_dewasa.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_diberitahukan_ke_gizi,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.keluhan_nyeri,penilaian_awal_keperawatan_intensif_dewasa.alat_ukur_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.skala_nyeri,penilaian_awal_keperawatan_intensif_dewasa.kategori_nyeri,penilaian_awal_keperawatan_intensif_dewasa.lokasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.nyeri_berpindah,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.lama_nyeri,penilaian_awal_keperawatan_intensif_dewasa.frekuensi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.durasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tajam,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tumpul,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditarik,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditusuk,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dipukul,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dibakar,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_berdenyut,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditikam,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_kram,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_aktivitas,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_minum_obat,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_berubah_posisi,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_dewasa.rencana "+
                            "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                            "inner join penilaian_awal_keperawatan_intensif_dewasa on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa.no_rawat "+
                            "left join penilaian_awal_keperawatan_intensif_dewasa_mst on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mst.no_rawat "+
                            "left join penilaian_awal_keperawatan_intensif_dewasa_mna on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mna.no_rawat "+
                            "inner join petugas on penilaian_awal_keperawatan_intensif_dewasa.nip=petugas.nip "+
                            "inner join dokter on penilaian_awal_keperawatan_intensif_dewasa.kd_dokter=dokter.kd_dokter "+
                            "where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
            }else if(pilihan.equals("Laporan PDF E-Sign")){
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString())){
                    WindowPhrase.setAlwaysOnTop(true);
                    WindowPhrase.setLocationRelativeTo(internalFrame1);
                    WindowPhrase.setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
                }
            }else if(pilihan.equals("Laporan PDF Sertisign")){
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString())){
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",cachelogo.getLogo());
                    param.put("finger","#1A");
                    try {
                        teksmasalah="";
                        ps2=koneksi.prepareStatement(
                            "select master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif "+
                            "inner join penilaian_awal_keperawatan_intensif_dewasa_masalah on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                            "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah");
                        try {
                            ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                teksmasalah=teksmasalah+(teksmasalah.equals("")?"":"\n")+rs2.getString("nama_masalah");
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
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    }
                    param.put("masalah",teksmasalah);
                    try {
                        teksmasalah="";
                        ps2=koneksi.prepareStatement(
                            "select master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif "+
                            "inner join penilaian_awal_keperawatan_intensif_dewasa_rencana on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                            "where penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana");
                        try {
                            ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                teksmasalah=teksmasalah+(teksmasalah.equals("")?"":"\n")+rs2.getString("rencana_keperawatan");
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
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    }
                    param.put("rencana",teksmasalah);
                    if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalKeperawatanIntensifDewasaTTE.jasper","report","::[ Laporan Pengkajian Awal Keperawatan Intensif Dewasa (HCU/ICU) ]::",
                                "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaan,penjab.png_jawab,reg_periksa.tgl_registrasi,"+
                                "reg_periksa.jam_reg,penilaian_awal_keperawatan_intensif_dewasa.tanggal,penilaian_awal_keperawatan_intensif_dewasa.nip,petugas.nama,penilaian_awal_keperawatan_intensif_dewasa.kd_dokter,dokter.nm_dokter,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.informasi,penilaian_awal_keperawatan_intensif_dewasa.ket_informasi,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.diagnosis_medis,penilaian_awal_keperawatan_intensif_dewasa.kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.kasus_trauma,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.rpd_diabetes,penilaian_awal_keperawatan_intensif_dewasa.rpd_hepatitis,penilaian_awal_keperawatan_intensif_dewasa.rpd_stroke,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.rpd_ginjal,penilaian_awal_keperawatan_intensif_dewasa.rpd_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpd_tbc,penilaian_awal_keperawatan_intensif_dewasa.rpd_jantung,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.rpd_keganasan,penilaian_awal_keperawatan_intensif_dewasa.rpd_lainnya,penilaian_awal_keperawatan_intensif_dewasa.pernah_dirawat,penilaian_awal_keperawatan_intensif_dewasa.dirawat_kapan,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.dirawat_dimana,penilaian_awal_keperawatan_intensif_dewasa.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_dewasa.riwayat_operasi,penilaian_awal_keperawatan_intensif_dewasa.obat_saat_ini,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.komplementer_jamu_herbal,penilaian_awal_keperawatan_intensif_dewasa.komplementer_akupunktur,penilaian_awal_keperawatan_intensif_dewasa.komplementer_pijat_massage,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.komplementer_lainnya,penilaian_awal_keperawatan_intensif_dewasa.alergi,penilaian_awal_keperawatan_intensif_dewasa.merokok,penilaian_awal_keperawatan_intensif_dewasa.jumlah_rokok,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.alkohol,penilaian_awal_keperawatan_intensif_dewasa.jumlah_alkohol,penilaian_awal_keperawatan_intensif_dewasa.obat_tidur_narkoba,penilaian_awal_keperawatan_intensif_dewasa.olahraga,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.rpk_asma,penilaian_awal_keperawatan_intensif_dewasa.rpk_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpk_jantung,penilaian_awal_keperawatan_intensif_dewasa.rpk_diabetes,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.rpk_lainnya,penilaian_awal_keperawatan_intensif_dewasa.keluhan_utama,penilaian_awal_keperawatan_intensif_dewasa.lama_keluhan,penilaian_awal_keperawatan_intensif_dewasa.mulai_timbul_keluhan,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.sifat_keluhan,penilaian_awal_keperawatan_intensif_dewasa.penyerta_nyeri,penilaian_awal_keperawatan_intensif_dewasa.penyerta_deformitas,penilaian_awal_keperawatan_intensif_dewasa.penyerta_hilang_fungsi,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.penyerta_kekakuan_sendi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_bengkak_hematoma,penilaian_awal_keperawatan_intensif_dewasa.penyerta_keterbatasan_gerak,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.keterangan_faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.perjalanan_penyakit,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.pengobatan_dilakukan,penilaian_awal_keperawatan_intensif_dewasa.kesadaran,penilaian_awal_keperawatan_intensif_dewasa.gcs_e,penilaian_awal_keperawatan_intensif_dewasa.gcs_m,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.gcs_v,penilaian_awal_keperawatan_intensif_dewasa.td,penilaian_awal_keperawatan_intensif_dewasa.nadi,penilaian_awal_keperawatan_intensif_dewasa.suhu,penilaian_awal_keperawatan_intensif_dewasa.rr,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.spo2,penilaian_awal_keperawatan_intensif_dewasa.bb,penilaian_awal_keperawatan_intensif_dewasa.tb,penilaian_awal_keperawatan_intensif_dewasa.lingkar_kepala,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.penglihatan,penilaian_awal_keperawatan_intensif_dewasa.penciuman,penilaian_awal_keperawatan_intensif_dewasa.pendengaran,penilaian_awal_keperawatan_intensif_dewasa.kognitif,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.aktivitas_sehari_hari,penilaian_awal_keperawatan_intensif_dewasa.berjalan,penilaian_awal_keperawatan_intensif_dewasa.bentuk_dada,penilaian_awal_keperawatan_intensif_dewasa.suara_napas,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_dewasa.jenis_napas,penilaian_awal_keperawatan_intensif_dewasa.irama_napas,penilaian_awal_keperawatan_intensif_dewasa.batuk,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.sekret,penilaian_awal_keperawatan_intensif_dewasa.retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.pernapasan_cuping_hidung,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.penggunaan_ventilator,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.wsd,penilaian_awal_keperawatan_intensif_dewasa.nadi_karotis,penilaian_awal_keperawatan_intensif_dewasa.nadi_perifer,penilaian_awal_keperawatan_intensif_dewasa.nyeri_dada,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.irama_jantung,penilaian_awal_keperawatan_intensif_dewasa.bunyi_jantung,penilaian_awal_keperawatan_intensif_dewasa.crt,penilaian_awal_keperawatan_intensif_dewasa.akral,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.jvp,penilaian_awal_keperawatan_intensif_dewasa.cvp,penilaian_awal_keperawatan_intensif_dewasa.interpretasi_ekg,penilaian_awal_keperawatan_intensif_dewasa.refleks_fisiologis,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.refleks_patologis,penilaian_awal_keperawatan_intensif_dewasa.keluhan_pusing,penilaian_awal_keperawatan_intensif_dewasa.pupil,penilaian_awal_keperawatan_intensif_dewasa.tanda_ptik,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.curiga_fraktur_cervikal,penilaian_awal_keperawatan_intensif_dewasa.tekanan_intrakranial,penilaian_awal_keperawatan_intensif_dewasa.kebersihan_genital,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.keluhan_kencing,penilaian_awal_keperawatan_intensif_dewasa.produksi_urin,penilaian_awal_keperawatan_intensif_dewasa.intake_oral,penilaian_awal_keperawatan_intensif_dewasa.intake_parenteral,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_dewasa.mukosa_mulut,penilaian_awal_keperawatan_intensif_dewasa.tenggorokan,penilaian_awal_keperawatan_intensif_dewasa.abdomen,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.nyeri_tekan,penilaian_awal_keperawatan_intensif_dewasa.luka_operasi,penilaian_awal_keperawatan_intensif_dewasa.jejas_abdomen,penilaian_awal_keperawatan_intensif_dewasa.peristaltik,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.bab,penilaian_awal_keperawatan_intensif_dewasa.konsistensi_bab,penilaian_awal_keperawatan_intensif_dewasa.diet,penilaian_awal_keperawatan_intensif_dewasa.porsi_makan,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.pergerakan_sendi,penilaian_awal_keperawatan_intensif_dewasa.kekuatan_otot,penilaian_awal_keperawatan_intensif_dewasa.kelainan_ekstremitas,penilaian_awal_keperawatan_intensif_dewasa.kelainan_tulang_belakang,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.fraktur,penilaian_awal_keperawatan_intensif_dewasa.traksi_spalk_gips,penilaian_awal_keperawatan_intensif_dewasa.sindrom_kompartemen,penilaian_awal_keperawatan_intensif_dewasa.kulit,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.dekubitus,penilaian_awal_keperawatan_intensif_dewasa.luka,penilaian_awal_keperawatan_intensif_dewasa.hipoglikemia,penilaian_awal_keperawatan_intensif_dewasa.hiperglikemia,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.status_psikologis,penilaian_awal_keperawatan_intensif_dewasa.keterangan_psikologis,penilaian_awal_keperawatan_intensif_dewasa.hubungan_keluarga,penilaian_awal_keperawatan_intensif_dewasa.tinggal_dengan,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.keterangan_tinggal_dengan,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kebutuhan_spiritual,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.keterangan_nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.kendala_biaya,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_dewasa.personal_hygiene,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_tidur,penilaian_awal_keperawatan_intensif_dewasa.laboratorium,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.radiologi,penilaian_awal_keperawatan_intensif_dewasa.bicara,penilaian_awal_keperawatan_intensif_dewasa.keterangan_bicara,penilaian_awal_keperawatan_intensif_dewasa.bahasa_aktif_pasif,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.perlu_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_isyarat,penilaian_awal_keperawatan_intensif_dewasa.hambatan_bahasa,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.hambatan_cemas,penilaian_awal_keperawatan_intensif_dewasa.hambatan_kognitif,penilaian_awal_keperawatan_intensif_dewasa.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_dewasa.hambatan_penglihatan,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.hambatan_emosi,penilaian_awal_keperawatan_intensif_dewasa.hambatan_hilang_memori,penilaian_awal_keperawatan_intensif_dewasa.hambatan_motivasi_buruk,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.hambatan_kesulitan_bicara,penilaian_awal_keperawatan_intensif_dewasa.hambatan_keterbatasan_fisik,penilaian_awal_keperawatan_intensif_dewasa.hambatan_buta_huruf,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_dewasa.hambatan_lainnya,penilaian_awal_keperawatan_intensif_dewasa.belajar_menulis,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.belajar_diskusi,penilaian_awal_keperawatan_intensif_dewasa.belajar_mendengar,penilaian_awal_keperawatan_intensif_dewasa.belajar_demonstrasi,penilaian_awal_keperawatan_intensif_dewasa.belajar_membaca,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.belajar_audio_visual,penilaian_awal_keperawatan_intensif_dewasa.pendidikan_pj,penilaian_awal_keperawatan_intensif_dewasa.keterangan_pendidikan_pj,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.info_proses_penyakit,penilaian_awal_keperawatan_intensif_dewasa.info_terapi_obat,penilaian_awal_keperawatan_intensif_dewasa.info_lainnya,penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.morse_skala1,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai1,penilaian_awal_keperawatan_intensif_dewasa.morse_skala2,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai2,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.morse_skala3,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai3,penilaian_awal_keperawatan_intensif_dewasa.morse_skala4,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai4,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.morse_skala5,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai5,penilaian_awal_keperawatan_intensif_dewasa.morse_skala6,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai6,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.morse_total,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala1,'') as mst_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai1,0) as mst_nilai1,"+
                                "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala2,'') as mst_skala2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai2,0) as mst_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_total,0) as mst_total,"+
                                "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.diagnosis_khusus_gizi),'') as diagnosis_khusus_gizi,"+
                                "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.keterangan_diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.keterangan_diagnosis_khusus_gizi),'') as keterangan_diagnosis_khusus_gizi,"+
                                "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala1,'') as mna_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai1,0) as mna_nilai1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala2,'') as mna_skala2,"+
                                "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai2,0) as mna_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala3,'') as mna_skala3,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai3,0) as mna_nilai3,"+
                                "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala4,'') as mna_skala4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai4,0) as mna_nilai4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala5,'') as mna_skala5,"+
                                "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai5,0) as mna_nilai5,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala6,'') as mna_skala6,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai6,0) as mna_nilai6,"+
                                "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_total,0) as mna_total,penilaian_awal_keperawatan_intensif_dewasa.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_diberitahukan_ke_gizi,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.keluhan_nyeri,penilaian_awal_keperawatan_intensif_dewasa.alat_ukur_nyeri,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.skala_nyeri,penilaian_awal_keperawatan_intensif_dewasa.kategori_nyeri,penilaian_awal_keperawatan_intensif_dewasa.lokasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.nyeri_berpindah,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.lama_nyeri,penilaian_awal_keperawatan_intensif_dewasa.frekuensi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.durasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tajam,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tumpul,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditarik,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditusuk,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dipukul,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dibakar,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_berdenyut,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditikam,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_kram,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_aktivitas,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_minum_obat,"+
                                "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_berubah_posisi,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_dewasa.rencana "+
                                "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                                "inner join penilaian_awal_keperawatan_intensif_dewasa on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa.no_rawat "+
                                "left join penilaian_awal_keperawatan_intensif_dewasa_mst on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mst.no_rawat "+
                                "left join penilaian_awal_keperawatan_intensif_dewasa_mna on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mna.no_rawat "+
                                "inner join petugas on penilaian_awal_keperawatan_intensif_dewasa.nip=petugas.nip "+
                                "inner join dokter on penilaian_awal_keperawatan_intensif_dewasa.kd_dokter=dokter.kd_dokter "+
                            "where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                        File f = new File("./report/rptCetakPenilaianAwalKeperawatanIntensifDewasaTTE.pdf");
                        try {
                            HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                            post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                            post.addHeader("Accept","application/json");
                            MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                .addTextBody("signer",Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?", akses.getkode()))
                                .addTextBody("keyword","#1A")
                                .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),11).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()))
                                .addTextBody("w", "40")
                                .addTextBody("h", "40");
                            HttpEntity entity = entityBuilder.build();
                            post.setEntity(entity);
                            System.out.println("URL Kirim File : "+koneksiDB.URLAPISERTISIGN());
                            try (CloseableHttpClient httpClient = HttpClients.createDefault(); CloseableHttpResponse response = httpClient.execute(post)) {
                                if (response.getCode() == 200) {
                                    json=EntityUtils.toString(response.getEntity());
                                    System.out.println("Respon Kirim File : " + json);
                                    root = mapper.readTree(json);
                                    System.out.println("Id File : " +root.path("data").path("transaction_id").asText());
                                    System.out.println("URL Callback File : "+koneksiDB.URLDOKUMENSERTISIGN()+"/"+root.path("data").path("transaction_id").asText()+".pdf");
                                    URLSertisign.setText(koneksiDB.URLDOKUMENSERTISIGN()+"/"+root.path("data").path("transaction_id").asText()+".pdf");
                                    WindowURLSertisign.setAlwaysOnTop(true);
                                    WindowURLSertisign.setLocationRelativeTo(internalFrame1);
                                    WindowURLSertisign.setVisible(true);
                                } else {
                                    json=EntityUtils.toString(response.getEntity());
                                    System.out.println("Notifikasi : " + json);
                                    JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal, kode : "+response.getCode()+"\n"+json);
                                }
                            } catch (Exception a) {
                                System.out.println("Notifikasi : " + a);
                                JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal : "+a);
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi : " + e);
                            JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal : "+e);
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu..!!!!");
        }
    }//GEN-LAST:event_BtnPrint1ActionPerformed

    private void BtnCloseUrlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseUrlActionPerformed
        URLSertisign.setText("");
        WindowURLSertisign.dispose();
    }//GEN-LAST:event_BtnCloseUrlActionPerformed

    private void BtnBukaURLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBukaURLActionPerformed
        try {
            Desktop.getDesktop().browse(new URI(URLSertisign.getText()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnBukaURLActionPerformed

    private void BtnDownloadFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalKeperawatanIntensifDewasa"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalKeperawatanIntensifDewasa"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalKeperawatanIntensifDewasa"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalKeperawatanIntensifDewasa"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("RMPenilaianAwalKeperawatanIntensifDewasa"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadBukaFileActionPerformed

    private void BtnClosePhraseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnClosePhraseActionPerformed
        Phrase.setText("");
        WindowPhrase.dispose();
    }//GEN-LAST:event_BtnClosePhraseActionPerformed

    private void BtnSimpanTandaTanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanTandaTanganActionPerformed
        if(Phrase.getText().equals("")){
            Valid.textKosong(Phrase,"Phrase");
        }else{
            if(tbObat.getSelectedRow()>-1){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",cachelogo.getLogo());
                param.put("finger","#");
                try {
                    teksmasalah="";
                    ps2=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa_masalah on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah");
                    try {
                        ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            teksmasalah=teksmasalah+(teksmasalah.equals("")?"":"\n")+rs2.getString("nama_masalah");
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
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                }
                param.put("masalah",teksmasalah);
                try {
                    teksmasalah="";
                    ps2=koneksi.prepareStatement(
                        "select master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa_rencana on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana");
                    try {
                        ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            teksmasalah=teksmasalah+(teksmasalah.equals("")?"":"\n")+rs2.getString("rencana_keperawatan");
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
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                }
                param.put("rencana",teksmasalah);
                if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalKeperawatanIntensifDewasaTTE.jasper","report","::[ Laporan Pengkajian Awal Keperawatan Intensif Dewasa (HCU/ICU) ]::",
                            "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaan,penjab.png_jawab,reg_periksa.tgl_registrasi,"+
                            "reg_periksa.jam_reg,penilaian_awal_keperawatan_intensif_dewasa.tanggal,penilaian_awal_keperawatan_intensif_dewasa.nip,petugas.nama,penilaian_awal_keperawatan_intensif_dewasa.kd_dokter,dokter.nm_dokter,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.informasi,penilaian_awal_keperawatan_intensif_dewasa.ket_informasi,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.diagnosis_medis,penilaian_awal_keperawatan_intensif_dewasa.kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.kasus_trauma,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.rpd_diabetes,penilaian_awal_keperawatan_intensif_dewasa.rpd_hepatitis,penilaian_awal_keperawatan_intensif_dewasa.rpd_stroke,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpd_ginjal,penilaian_awal_keperawatan_intensif_dewasa.rpd_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpd_tbc,penilaian_awal_keperawatan_intensif_dewasa.rpd_jantung,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpd_keganasan,penilaian_awal_keperawatan_intensif_dewasa.rpd_lainnya,penilaian_awal_keperawatan_intensif_dewasa.pernah_dirawat,penilaian_awal_keperawatan_intensif_dewasa.dirawat_kapan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.dirawat_dimana,penilaian_awal_keperawatan_intensif_dewasa.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_dewasa.riwayat_operasi,penilaian_awal_keperawatan_intensif_dewasa.obat_saat_ini,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.komplementer_jamu_herbal,penilaian_awal_keperawatan_intensif_dewasa.komplementer_akupunktur,penilaian_awal_keperawatan_intensif_dewasa.komplementer_pijat_massage,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.komplementer_lainnya,penilaian_awal_keperawatan_intensif_dewasa.alergi,penilaian_awal_keperawatan_intensif_dewasa.merokok,penilaian_awal_keperawatan_intensif_dewasa.jumlah_rokok,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.alkohol,penilaian_awal_keperawatan_intensif_dewasa.jumlah_alkohol,penilaian_awal_keperawatan_intensif_dewasa.obat_tidur_narkoba,penilaian_awal_keperawatan_intensif_dewasa.olahraga,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpk_asma,penilaian_awal_keperawatan_intensif_dewasa.rpk_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpk_jantung,penilaian_awal_keperawatan_intensif_dewasa.rpk_diabetes,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rpk_lainnya,penilaian_awal_keperawatan_intensif_dewasa.keluhan_utama,penilaian_awal_keperawatan_intensif_dewasa.lama_keluhan,penilaian_awal_keperawatan_intensif_dewasa.mulai_timbul_keluhan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.sifat_keluhan,penilaian_awal_keperawatan_intensif_dewasa.penyerta_nyeri,penilaian_awal_keperawatan_intensif_dewasa.penyerta_deformitas,penilaian_awal_keperawatan_intensif_dewasa.penyerta_hilang_fungsi,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.penyerta_kekakuan_sendi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_bengkak_hematoma,penilaian_awal_keperawatan_intensif_dewasa.penyerta_keterbatasan_gerak,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.keterangan_faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.perjalanan_penyakit,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.pengobatan_dilakukan,penilaian_awal_keperawatan_intensif_dewasa.kesadaran,penilaian_awal_keperawatan_intensif_dewasa.gcs_e,penilaian_awal_keperawatan_intensif_dewasa.gcs_m,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.gcs_v,penilaian_awal_keperawatan_intensif_dewasa.td,penilaian_awal_keperawatan_intensif_dewasa.nadi,penilaian_awal_keperawatan_intensif_dewasa.suhu,penilaian_awal_keperawatan_intensif_dewasa.rr,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.spo2,penilaian_awal_keperawatan_intensif_dewasa.bb,penilaian_awal_keperawatan_intensif_dewasa.tb,penilaian_awal_keperawatan_intensif_dewasa.lingkar_kepala,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.penglihatan,penilaian_awal_keperawatan_intensif_dewasa.penciuman,penilaian_awal_keperawatan_intensif_dewasa.pendengaran,penilaian_awal_keperawatan_intensif_dewasa.kognitif,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.aktivitas_sehari_hari,penilaian_awal_keperawatan_intensif_dewasa.berjalan,penilaian_awal_keperawatan_intensif_dewasa.bentuk_dada,penilaian_awal_keperawatan_intensif_dewasa.suara_napas,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_dewasa.jenis_napas,penilaian_awal_keperawatan_intensif_dewasa.irama_napas,penilaian_awal_keperawatan_intensif_dewasa.batuk,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.sekret,penilaian_awal_keperawatan_intensif_dewasa.retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.pernapasan_cuping_hidung,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.penggunaan_ventilator,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.wsd,penilaian_awal_keperawatan_intensif_dewasa.nadi_karotis,penilaian_awal_keperawatan_intensif_dewasa.nadi_perifer,penilaian_awal_keperawatan_intensif_dewasa.nyeri_dada,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.irama_jantung,penilaian_awal_keperawatan_intensif_dewasa.bunyi_jantung,penilaian_awal_keperawatan_intensif_dewasa.crt,penilaian_awal_keperawatan_intensif_dewasa.akral,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.jvp,penilaian_awal_keperawatan_intensif_dewasa.cvp,penilaian_awal_keperawatan_intensif_dewasa.interpretasi_ekg,penilaian_awal_keperawatan_intensif_dewasa.refleks_fisiologis,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.refleks_patologis,penilaian_awal_keperawatan_intensif_dewasa.keluhan_pusing,penilaian_awal_keperawatan_intensif_dewasa.pupil,penilaian_awal_keperawatan_intensif_dewasa.tanda_ptik,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.curiga_fraktur_cervikal,penilaian_awal_keperawatan_intensif_dewasa.tekanan_intrakranial,penilaian_awal_keperawatan_intensif_dewasa.kebersihan_genital,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keluhan_kencing,penilaian_awal_keperawatan_intensif_dewasa.produksi_urin,penilaian_awal_keperawatan_intensif_dewasa.intake_oral,penilaian_awal_keperawatan_intensif_dewasa.intake_parenteral,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_dewasa.mukosa_mulut,penilaian_awal_keperawatan_intensif_dewasa.tenggorokan,penilaian_awal_keperawatan_intensif_dewasa.abdomen,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.nyeri_tekan,penilaian_awal_keperawatan_intensif_dewasa.luka_operasi,penilaian_awal_keperawatan_intensif_dewasa.jejas_abdomen,penilaian_awal_keperawatan_intensif_dewasa.peristaltik,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.bab,penilaian_awal_keperawatan_intensif_dewasa.konsistensi_bab,penilaian_awal_keperawatan_intensif_dewasa.diet,penilaian_awal_keperawatan_intensif_dewasa.porsi_makan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.pergerakan_sendi,penilaian_awal_keperawatan_intensif_dewasa.kekuatan_otot,penilaian_awal_keperawatan_intensif_dewasa.kelainan_ekstremitas,penilaian_awal_keperawatan_intensif_dewasa.kelainan_tulang_belakang,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.fraktur,penilaian_awal_keperawatan_intensif_dewasa.traksi_spalk_gips,penilaian_awal_keperawatan_intensif_dewasa.sindrom_kompartemen,penilaian_awal_keperawatan_intensif_dewasa.kulit,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.dekubitus,penilaian_awal_keperawatan_intensif_dewasa.luka,penilaian_awal_keperawatan_intensif_dewasa.hipoglikemia,penilaian_awal_keperawatan_intensif_dewasa.hiperglikemia,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.status_psikologis,penilaian_awal_keperawatan_intensif_dewasa.keterangan_psikologis,penilaian_awal_keperawatan_intensif_dewasa.hubungan_keluarga,penilaian_awal_keperawatan_intensif_dewasa.tinggal_dengan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keterangan_tinggal_dengan,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kebutuhan_spiritual,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.keterangan_nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.kendala_biaya,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_dewasa.personal_hygiene,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_tidur,penilaian_awal_keperawatan_intensif_dewasa.laboratorium,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.radiologi,penilaian_awal_keperawatan_intensif_dewasa.bicara,penilaian_awal_keperawatan_intensif_dewasa.keterangan_bicara,penilaian_awal_keperawatan_intensif_dewasa.bahasa_aktif_pasif,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.perlu_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_isyarat,penilaian_awal_keperawatan_intensif_dewasa.hambatan_bahasa,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_cemas,penilaian_awal_keperawatan_intensif_dewasa.hambatan_kognitif,penilaian_awal_keperawatan_intensif_dewasa.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_dewasa.hambatan_penglihatan,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_emosi,penilaian_awal_keperawatan_intensif_dewasa.hambatan_hilang_memori,penilaian_awal_keperawatan_intensif_dewasa.hambatan_motivasi_buruk,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_kesulitan_bicara,penilaian_awal_keperawatan_intensif_dewasa.hambatan_keterbatasan_fisik,penilaian_awal_keperawatan_intensif_dewasa.hambatan_buta_huruf,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_dewasa.hambatan_lainnya,penilaian_awal_keperawatan_intensif_dewasa.belajar_menulis,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.belajar_diskusi,penilaian_awal_keperawatan_intensif_dewasa.belajar_mendengar,penilaian_awal_keperawatan_intensif_dewasa.belajar_demonstrasi,penilaian_awal_keperawatan_intensif_dewasa.belajar_membaca,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.belajar_audio_visual,penilaian_awal_keperawatan_intensif_dewasa.pendidikan_pj,penilaian_awal_keperawatan_intensif_dewasa.keterangan_pendidikan_pj,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.info_proses_penyakit,penilaian_awal_keperawatan_intensif_dewasa.info_terapi_obat,penilaian_awal_keperawatan_intensif_dewasa.info_lainnya,penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_skala1,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai1,penilaian_awal_keperawatan_intensif_dewasa.morse_skala2,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai2,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_skala3,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai3,penilaian_awal_keperawatan_intensif_dewasa.morse_skala4,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai4,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_skala5,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai5,penilaian_awal_keperawatan_intensif_dewasa.morse_skala6,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai6,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.morse_total,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala1,'') as mst_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai1,0) as mst_nilai1,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala2,'') as mst_skala2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai2,0) as mst_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_total,0) as mst_total,"+
                            "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.diagnosis_khusus_gizi),'') as diagnosis_khusus_gizi,"+
                            "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.keterangan_diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.keterangan_diagnosis_khusus_gizi),'') as keterangan_diagnosis_khusus_gizi,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala1,'') as mna_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai1,0) as mna_nilai1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala2,'') as mna_skala2,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai2,0) as mna_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala3,'') as mna_skala3,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai3,0) as mna_nilai3,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala4,'') as mna_skala4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai4,0) as mna_nilai4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala5,'') as mna_skala5,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai5,0) as mna_nilai5,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala6,'') as mna_skala6,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai6,0) as mna_nilai6,"+
                            "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_total,0) as mna_total,penilaian_awal_keperawatan_intensif_dewasa.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_diberitahukan_ke_gizi,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.keluhan_nyeri,penilaian_awal_keperawatan_intensif_dewasa.alat_ukur_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.skala_nyeri,penilaian_awal_keperawatan_intensif_dewasa.kategori_nyeri,penilaian_awal_keperawatan_intensif_dewasa.lokasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.nyeri_berpindah,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.lama_nyeri,penilaian_awal_keperawatan_intensif_dewasa.frekuensi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.durasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tajam,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tumpul,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditarik,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditusuk,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dipukul,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dibakar,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_berdenyut,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditikam,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_kram,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_aktivitas,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_minum_obat,"+
                            "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_berubah_posisi,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_dewasa.rencana "+
                            "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                            "inner join penilaian_awal_keperawatan_intensif_dewasa on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa.no_rawat "+
                            "left join penilaian_awal_keperawatan_intensif_dewasa_mst on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mst.no_rawat "+
                            "left join penilaian_awal_keperawatan_intensif_dewasa_mna on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mna.no_rawat "+
                            "inner join petugas on penilaian_awal_keperawatan_intensif_dewasa.nip=petugas.nip "+
                            "inner join dokter on penilaian_awal_keperawatan_intensif_dewasa.kd_dokter=dokter.kd_dokter "+
                            "where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                    File f = new File("./report/rptCetakPenilaianAwalKeperawatanIntensifDewasaTTE.pdf");
                    try {
                        HttpPost post = new HttpPost(koneksiDB.URLAKSESFILEESIGN());
                        post.setHeader("Content-Type", "application/json");
                        post.addHeader("username", koneksiDB.USERNAMEAPIESIGN());
                        post.addHeader("password", koneksiDB.PASSAPIESIGN());
                        post.addHeader("url", koneksiDB.URLAPIESIGN());

                        byte[] fileContent = Files.readAllBytes(f.toPath());

                        json="{" +
                                 "\"file\":\""+Base64.getEncoder().encodeToString(fileContent)+"\"," +
                                 "\"nik\":\""+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\"," +
                                 "\"passphrase\":"+mapper.writeValueAsString(Phrase.getText())+"," +
                                 "\"tampilan\":\"visible\"," +
                                 "\"image\":\"false\"," +
                                 "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),11).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()+" Tanggal "+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()))+"," +
                                 "\"width\":\"55\"," +
                                 "\"height\":\"55\"," +
                                 "\"tag_koordinat\":\"#\"" +
                              "}";

                        System.out.println("URL Akses file :"+koneksiDB.URLAKSESFILEESIGN());
                        post.setEntity(new StringEntity(json));
                        try (CloseableHttpClient httpClient = HttpClients.createDefault(); CloseableHttpResponse response = httpClient.execute(post)) {
                            System.out.println("Response Status : " + response.getCode());
                            json=EntityUtils.toString(response.getEntity());
                            root = mapper.readTree(json);
                            if (response.getCode() == 200) {
                                try (FileOutputStream fos = new FileOutputStream(new File("RMPenilaianAwalKeperawatanIntensifDewasa"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                    byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                    fos.write(fileBytes);
                                    WindowPhrase.dispose();
                                    JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                    Desktop.getDesktop().browse(new File("RMPenilaianAwalKeperawatanIntensifDewasa"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
                                } catch (Exception e) {
                                    WindowPhrase.dispose();
                                    JOptionPane.showMessageDialog(null,"Gagal mengkonversi base64 ke file...");
                                    System.out.println("Notif : " +e);
                                }
                            } else {
                                WindowPhrase.dispose();
                                JOptionPane.showMessageDialog(null,"Code : "+root.path("metadata").path("code").asText()+" Pesan : "+root.path("metadata").path("message").asText());
                            }
                        } catch (IOException a) {
                            System.out.println("Notifikasi : " + a);
                            WindowPhrase.dispose();
                            JOptionPane.showMessageDialog(null,""+a);
                        }
                    } catch (Exception e) {
                        System.out.println("Notifikasi : " + e);
                        WindowPhrase.dispose();
                        JOptionPane.showMessageDialog(null,""+e);
                    }
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu..!!!!");
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void TPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TPasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TPasienActionPerformed

    private void tbMasalahKeperawatanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbMasalahKeperawatanMouseClicked
        if(tabModeMasalah.getRowCount()!=0){
            try {
                runBackground(() ->tampilRencana2());
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbMasalahKeperawatanMouseClicked

    private void tbMasalahKeperawatanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbMasalahKeperawatanKeyPressed
        if(tabModeMasalah.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SHIFT){
                TCariMasalah.setText("");
                TCariMasalah.requestFocus();
            }
        }
    }//GEN-LAST:event_tbMasalahKeperawatanKeyPressed

    private void tbMasalahKeperawatanKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbMasalahKeperawatanKeyReleased
        if(tabModeMasalah.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    runBackground(() ->tampilRencana2());
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbMasalahKeperawatanKeyReleased

    private void BtnTambahMasalahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahMasalahActionPerformed
        if (masalahkeperawatan == null || !masalahkeperawatan.isDisplayable()) {
            masalahkeperawatan=new MasterMasalahKeperawatanIntensif(null,false);
            masalahkeperawatan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            masalahkeperawatan.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    masalahkeperawatan=null;
                }
            });

            masalahkeperawatan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            masalahkeperawatan.setLocationRelativeTo(internalFrame1);
        }
        if (masalahkeperawatan == null) return;
        if (!masalahkeperawatan.isVisible()) {
            masalahkeperawatan.isCek();
        }

        if (masalahkeperawatan.isVisible()) {
            masalahkeperawatan.toFront();
            return;
        }
        masalahkeperawatan.setVisible(true);
    }//GEN-LAST:event_BtnTambahMasalahActionPerformed

    private void BtnAllMasalahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllMasalahActionPerformed
        TCariMasalah.setText("");
        runBackground(() ->tampilMasalah());
    }//GEN-LAST:event_BtnAllMasalahActionPerformed

    private void BtnAllMasalahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllMasalahKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllMasalahActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnCariMasalah, TCariMasalah);
        }
    }//GEN-LAST:event_BtnAllMasalahKeyPressed

    private void BtnCariMasalahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariMasalahActionPerformed
        runBackground(() ->tampilMasalah2());
    }//GEN-LAST:event_BtnCariMasalahActionPerformed

    private void BtnCariMasalahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariMasalahKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampilMasalah2());
        }else if((evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN)||(evt.getKeyCode()==KeyEvent.VK_TAB)){
            Rencana.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            KetPeringanNyeri.requestFocus();
        }
    }//GEN-LAST:event_BtnCariMasalahKeyPressed

    private void TCariMasalahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariMasalahKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampilMasalah2());
        }else if((evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN)||(evt.getKeyCode()==KeyEvent.VK_TAB)){
            Rencana.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            KetPeringanNyeri.requestFocus();
        }
    }//GEN-LAST:event_TCariMasalahKeyPressed

    private void RencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaKeyPressed
        Valid.pindah2(evt,TCariMasalah,BtnSimpan);
    }//GEN-LAST:event_RencanaKeyPressed

    private void TCariRencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariRencanaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampilRencana2());
        }else if((evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN)||(evt.getKeyCode()==KeyEvent.VK_TAB)){
            BtnCariRencana.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            TCariMasalah.requestFocus();
        }
    }//GEN-LAST:event_TCariRencanaKeyPressed

    private void BtnCariRencanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariRencanaActionPerformed
        runBackground(() ->tampilRencana2());
    }//GEN-LAST:event_BtnCariRencanaActionPerformed

    private void BtnCariRencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariRencanaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampilRencana2());
        }else if((evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN)||(evt.getKeyCode()==KeyEvent.VK_TAB)){
            BtnSimpan.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            TCariRencana.requestFocus();
        }
    }//GEN-LAST:event_BtnCariRencanaKeyPressed

    private void BtnAllRencanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllRencanaActionPerformed
        TCariRencana.setText("");
        runBackground(() ->LoadRencana());
    }//GEN-LAST:event_BtnAllRencanaActionPerformed

    private void BtnAllRencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllRencanaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllRencanaActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnCariRencana, TCariRencana);
        }
    }//GEN-LAST:event_BtnAllRencanaKeyPressed

    private void BtnTambahRencanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahRencanaActionPerformed
        if (rencanakeperawatan == null || !rencanakeperawatan.isDisplayable()) {
            rencanakeperawatan=new MasterRencanaKeperawatanIntensif(null,false);
            rencanakeperawatan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            rencanakeperawatan.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    rencanakeperawatan=null;
                }
            });

            rencanakeperawatan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            rencanakeperawatan.setLocationRelativeTo(internalFrame1);
        }
        if (rencanakeperawatan == null) return;
        if (!rencanakeperawatan.isVisible()) {
            rencanakeperawatan.isCek();
        }

        if (rencanakeperawatan.isVisible()) {
            rencanakeperawatan.toFront();
            return;
        }
        rencanakeperawatan.setVisible(true);
    }//GEN-LAST:event_BtnTambahRencanaActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMPenilaianAwalKeperawatanIntensifDewasa dialog = new RMPenilaianAwalKeperawatanIntensifDewasa(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.TextBox Abdomen;
    private widget.TextBox Agama;
    private widget.ComboBox Akral;
    private widget.ComboBox AktivitasSehari;
    private widget.ComboBox AlatBantuNapas;
    private widget.ComboBox AlatUkurNyeri;
    private widget.TextBox Alergi;
    private widget.ComboBox Alkohol;
    private widget.TextBox BAB;
    private widget.TextBox BB;
    private widget.TextBox Bahasa;
    private widget.ComboBox BahasaAktif;
    private widget.ComboBox BahasaIsyarat;
    private widget.ComboBox Batuk;
    private widget.ComboBox BelajarAudioVisual;
    private widget.ComboBox BelajarDemonstrasi;
    private widget.ComboBox BelajarDiskusi;
    private widget.ComboBox BelajarMembaca;
    private widget.ComboBox BelajarMendengar;
    private widget.ComboBox BelajarMenulis;
    private widget.ComboBox BentukDada;
    private widget.ComboBox Berjalan;
    private widget.ComboBox Bicara;
    private widget.Button BtnAll;
    private widget.Button BtnAllMasalah;
    private widget.Button BtnAllRencana;
    private widget.Button BtnBatal;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnCariMasalah;
    private widget.Button BtnCariRencana;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDokter;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPetugas;
    private widget.Button BtnPrint;
    private widget.Button BtnPrint1;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.Button BtnTambahMasalah;
    private widget.Button BtnTambahRencana;
    private widget.ComboBox BunyiJantung;
    private widget.TextBox CRT;
    private widget.TextBox CVP;
    private widget.TextBox CaraBayar;
    private widget.ComboBox CaraMasuk;
    private widget.CekBox ChkAccor;
    private widget.ComboBox CupingHidung;
    private widget.TextBox CurigaFrakturCervikal;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox Dekubitus;
    private widget.TextArea DetailRencana;
    private widget.ComboBox DiagnosisKhusus;
    private widget.ComboBox DiagnosisKhususMNA;
    private widget.TextBox DiagnosisMedis;
    private widget.ComboBox DibacaAhliGizi;
    private widget.ComboBox DiberitahukanGizi;
    private widget.TextBox Diet;
    private widget.TextBox DirawatDimana;
    private widget.TextBox DirawatKapan;
    private widget.TextBox DirawatSakit;
    private widget.ComboBox DurasiNyeri;
    private widget.ComboBox FaktorPencetus;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormMasalahRencana;
    private widget.PanelBiasa FormMenu;
    private widget.TextBox Fraktur;
    private widget.ComboBox FrekuensiNyeri;
    private widget.TextBox GCSE;
    private widget.TextBox GCSM;
    private widget.TextBox GCSV;
    private widget.ComboBox HambatanBahasa;
    private widget.ComboBox HambatanBudaya;
    private widget.ComboBox HambatanButaHuruf;
    private widget.ComboBox HambatanCemas;
    private widget.ComboBox HambatanEmosi;
    private widget.ComboBox HambatanHilangMemori;
    private widget.ComboBox HambatanKesulitanBicara;
    private widget.ComboBox HambatanKeterbatasanFisik;
    private widget.ComboBox HambatanKognitif;
    private widget.ComboBox HambatanMotivasiBuruk;
    private widget.ComboBox HambatanPendengaran;
    private widget.ComboBox HambatanPenglihatan;
    private widget.TextBox Hiperglikemia;
    private widget.TextBox Hipoglikemia;
    private widget.ComboBox HubunganKeluarga;
    private widget.ComboBox InfoProsesPenyakit;
    private widget.ComboBox InfoTerapiObat;
    private widget.ComboBox Informasi;
    private widget.TextBox IntakeOral;
    private widget.TextBox IntakeParenteral;
    private widget.TextBox InterpretasiEKG;
    private widget.ComboBox IramaJantung;
    private widget.ComboBox IramaNapas;
    private widget.TextBox JVP;
    private widget.TextBox JamDibacaAhliGizi;
    private widget.TextBox JamDiberitahukanGizi;
    private widget.TextBox JejasAbdomen;
    private widget.ComboBox JenisNapas;
    private widget.TextBox Jk;
    private widget.TextBox JumlahAlkohol;
    private widget.TextBox JumlahRokok;
    private widget.ComboBox KasusTrauma;
    private widget.Label KategoriMNA;
    private widget.Label KategoriMST;
    private widget.Label KategoriMorse;
    private widget.ComboBox KategoriNyeri;
    private widget.TextBox Kateter;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPetugas;
    private widget.TextBox KebersihanGenital;
    private widget.ComboBox KebutuhanSpiritual;
    private widget.TextBox KebutuhanTidur;
    private widget.TextBox KekuatanOtot;
    private widget.TextBox KelainanEkstremitas;
    private widget.TextBox KelainanTulangBelakang;
    private widget.TextBox KeluhanKencing;
    private widget.ComboBox KeluhanNyeri;
    private widget.TextBox KeluhanPusing;
    private widget.TextBox KeluhanUtama;
    private widget.ComboBox KendalaBiaya;
    private widget.ComboBox Kesadaran;
    private widget.TextBox KetAlatBantuNapas;
    private widget.TextBox KetAnamnesis;
    private widget.TextBox KetBicara;
    private widget.TextBox KetCaraMasuk;
    private widget.TextBox KetDiagnosisKhusus;
    private widget.TextBox KetDiagnosisKhususMNA;
    private widget.TextBox KetFaktorPencetus;
    private widget.TextBox KetHambatan;
    private widget.TextBox KetInfoLainnya;
    private widget.TextBox KetKasusTrauma;
    private widget.TextBox KetKebutuhanSpiritual;
    private widget.TextBox KetKendalaBiaya;
    private widget.TextBox KetKondisiTiba;
    private widget.TextBox KetNilaiKepercayaan;
    private widget.TextBox KetPendidikanPJ;
    private widget.TextBox KetPenerjemah;
    private widget.TextBox KetPeringanNyeri;
    private widget.TextBox KetPsikologis;
    private widget.TextBox KetRetraksiDada;
    private widget.TextBox KetTinggalDengan;
    private widget.ComboBox Kognitif;
    private widget.ComboBox KomplementerAkupunktur;
    private widget.ComboBox KomplementerJamu;
    private widget.TextBox KomplementerLainnya;
    private widget.ComboBox KomplementerPijat;
    private widget.ComboBox KondisiTiba;
    private widget.TextBox KonsistensiBAB;
    private widget.TextBox Kulit;
    private widget.Label LCount;
    private widget.TextArea Laboratorium;
    private widget.TextBox LamaKeluhan;
    private widget.ComboBox LamaNyeri;
    private widget.TextBox LingkarKepala;
    private widget.editorpane LoadHTML;
    private widget.TextBox LokasiNyeri;
    private widget.TextBox Luka;
    private widget.TextBox LukaOperasi;
    private widget.ComboBox Merokok;
    private widget.TextBox MukosaMulut;
    private widget.TextBox MulaiKeluhan;
    private widget.TextBox Nadi;
    private widget.ComboBox NadiKarotis;
    private widget.ComboBox NadiPerifer;
    private widget.ComboBox NilaiKepercayaan;
    private widget.TextBox NilaiMNA1;
    private widget.TextBox NilaiMNA2;
    private widget.TextBox NilaiMNA3;
    private widget.TextBox NilaiMNA4;
    private widget.TextBox NilaiMNA5;
    private widget.TextBox NilaiMNA6;
    private widget.TextBox NilaiMST1;
    private widget.TextBox NilaiMST2;
    private widget.TextBox NilaiMorse1;
    private widget.TextBox NilaiMorse2;
    private widget.TextBox NilaiMorse3;
    private widget.TextBox NilaiMorse4;
    private widget.TextBox NilaiMorse5;
    private widget.TextBox NilaiMorse6;
    private widget.TextBox NmDokter;
    private widget.TextBox NmPetugas;
    private widget.ComboBox NyeriBerpindah;
    private widget.ComboBox NyeriDada;
    private widget.TextBox NyeriTekan;
    private widget.TextBox ObatSaatIni;
    private widget.ComboBox ObatTidur;
    private widget.ComboBox Obstruksi;
    private widget.ComboBox Olahraga;
    private widget.PanelBiasa PanelAccor;
    private widget.PanelBiasa PanelMNA;
    private widget.PanelBiasa PanelMST;
    private usu.widget.glass.PanelGlass PanelWall;
    private widget.TextBox Pekerjaan;
    private widget.ComboBox Penciuman;
    private widget.ComboBox Pendengaran;
    private widget.ComboBox PendidikanPJ;
    private widget.ComboBox Penerjemah;
    private widget.ComboBox Penglihatan;
    private widget.TextArea PengobatanDilakukan;
    private widget.ComboBox PenyertaBengkak;
    private widget.ComboBox PenyertaDeformitas;
    private widget.ComboBox PenyertaHilangFungsi;
    private widget.ComboBox PenyertaKekakuanSendi;
    private widget.ComboBox PenyertaKeterbatasanGerak;
    private widget.ComboBox PenyertaNyeri;
    private widget.TextBox PergerakanSendi;
    private widget.ComboBox PeringanNyeriAktivitas;
    private widget.ComboBox PeringanNyeriKompres;
    private widget.ComboBox PeringanNyeriMinumObat;
    private widget.ComboBox PeringanNyeriPosisi;
    private widget.TextBox Peristaltik;
    private widget.ComboBox PerjalananPenyakit;
    private widget.ComboBox PernahDirawat;
    private widget.TextBox PersonalHygiene;
    private widget.PasswordBox Phrase;
    private widget.TextBox PorsiMakan;
    private widget.TextBox ProduksiUrin;
    private widget.TextBox Pupil;
    private widget.TextBox RR;
    private widget.TextArea Radiologi;
    private widget.ComboBox RasaNyeriBerdenyut;
    private widget.ComboBox RasaNyeriDibakar;
    private widget.ComboBox RasaNyeriDipukul;
    private widget.ComboBox RasaNyeriDitarik;
    private widget.ComboBox RasaNyeriDitikam;
    private widget.ComboBox RasaNyeriDitusuk;
    private widget.ComboBox RasaNyeriKram;
    private widget.ComboBox RasaNyeriTajam;
    private widget.ComboBox RasaNyeriTumpul;
    private widget.TextBox RefleksFisiologis;
    private widget.TextBox RefleksPatologis;
    private widget.TextArea Rencana;
    private widget.ComboBox RetraksiDada;
    private widget.TextBox RiwayatOperasi;
    private widget.ComboBox RpdDiabetes;
    private widget.ComboBox RpdGinjal;
    private widget.ComboBox RpdHepatitis;
    private widget.ComboBox RpdHipertensi;
    private widget.ComboBox RpdJantung;
    private widget.ComboBox RpdKeganasan;
    private widget.TextBox RpdLainnya;
    private widget.ComboBox RpdStroke;
    private widget.ComboBox RpdTBC;
    private widget.ComboBox RpkAsma;
    private widget.ComboBox RpkDiabetes;
    private widget.ComboBox RpkHipertensi;
    private widget.ComboBox RpkJantung;
    private widget.TextBox RpkLainnya;
    private widget.TextBox SPO2;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll10;
    private widget.ScrollPane Scroll7;
    private widget.ScrollPane Scroll8;
    private widget.ScrollPane Scroll9;
    private widget.ScrollPane ScrollMNA;
    private widget.ComboBox Sekret;
    private widget.TextBox SifatKeluhan;
    private widget.TextBox SindromKompartemen;
    private widget.ComboBox SkalaMNA1;
    private widget.ComboBox SkalaMNA2;
    private widget.ComboBox SkalaMNA3;
    private widget.ComboBox SkalaMNA4;
    private widget.ComboBox SkalaMNA5;
    private widget.ComboBox SkalaMNA6;
    private widget.ComboBox SkalaMST1;
    private widget.ComboBox SkalaMST2;
    private widget.ComboBox SkalaMorse1;
    private widget.ComboBox SkalaMorse2;
    private widget.ComboBox SkalaMorse3;
    private widget.ComboBox SkalaMorse4;
    private widget.ComboBox SkalaMorse5;
    private widget.ComboBox SkalaMorse6;
    private widget.TextBox SkalaNyeri;
    private widget.ComboBox StatusPsikologis;
    private widget.ComboBox SuaraNapas;
    private widget.TextBox Suhu;
    private widget.TextBox TB;
    private widget.TextBox TCari;
    private widget.TextBox TCariMasalah;
    private widget.TextBox TCariRencana;
    private widget.TextBox TD;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRM1;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TextBox TPasien1;
    private widget.TabPane TabRawat;
    private widget.TabPane TabRencanaKeperawatan;
    private widget.TabPane TabSkriningGizi;
    private widget.TextBox TandaPTIK;
    private widget.TextBox TanggalRegistrasi;
    private widget.TextBox TekananIntrakranial;
    private widget.TextBox Tenggorokan;
    private widget.Tanggal TglAsuhan;
    private widget.TextBox TglLahir;
    private widget.ComboBox TinggalDengan;
    private widget.TextBox TotalMNA;
    private widget.TextBox TotalMST;
    private widget.TextBox TotalMorse;
    private widget.TextBox TraksiSpalkGips;
    private widget.TextBox URLSertisign;
    private widget.ComboBox Ventilator;
    private widget.TextBox WSD;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel105;
    private widget.Label jLabel107;
    private widget.Label jLabel11;
    private widget.Label jLabel110;
    private widget.Label jLabel111;
    private widget.Label jLabel112;
    private widget.Label jLabel113;
    private widget.Label jLabel114;
    private widget.Label jLabel115;
    private widget.Label jLabel116;
    private widget.Label jLabel117;
    private widget.Label jLabel118;
    private widget.Label jLabel119;
    private widget.Label jLabel120;
    private widget.Label jLabel121;
    private widget.Label jLabel122;
    private widget.Label jLabel123;
    private widget.Label jLabel124;
    private widget.Label jLabel125;
    private widget.Label jLabel126;
    private widget.Label jLabel127;
    private widget.Label jLabel128;
    private widget.Label jLabel129;
    private widget.Label jLabel130;
    private widget.Label jLabel131;
    private widget.Label jLabel132;
    private widget.Label jLabel133;
    private widget.Label jLabel134;
    private widget.Label jLabel135;
    private widget.Label jLabel136;
    private widget.Label jLabel137;
    private widget.Label jLabel138;
    private widget.Label jLabel139;
    private widget.Label jLabel140;
    private widget.Label jLabel141;
    private widget.Label jLabel142;
    private widget.Label jLabel143;
    private widget.Label jLabel144;
    private widget.Label jLabel145;
    private widget.Label jLabel146;
    private widget.Label jLabel147;
    private widget.Label jLabel148;
    private widget.Label jLabel149;
    private widget.Label jLabel150;
    private widget.Label jLabel151;
    private widget.Label jLabel152;
    private widget.Label jLabel153;
    private widget.Label jLabel154;
    private widget.Label jLabel155;
    private widget.Label jLabel157;
    private widget.Label jLabel158;
    private widget.Label jLabel159;
    private widget.Label jLabel160;
    private widget.Label jLabel161;
    private widget.Label jLabel162;
    private widget.Label jLabel163;
    private widget.Label jLabel164;
    private widget.Label jLabel165;
    private widget.Label jLabel166;
    private widget.Label jLabel167;
    private widget.Label jLabel168;
    private widget.Label jLabel169;
    private widget.Label jLabel170;
    private widget.Label jLabel171;
    private widget.Label jLabel172;
    private widget.Label jLabel173;
    private widget.Label jLabel174;
    private widget.Label jLabel175;
    private widget.Label jLabel177;
    private widget.Label jLabel178;
    private widget.Label jLabel179;
    private widget.Label jLabel180;
    private widget.Label jLabel181;
    private widget.Label jLabel182;
    private widget.Label jLabel183;
    private widget.Label jLabel184;
    private widget.Label jLabel185;
    private widget.Label jLabel186;
    private widget.Label jLabel187;
    private widget.Label jLabel188;
    private widget.Label jLabel189;
    private widget.Label jLabel19;
    private widget.Label jLabel190;
    private widget.Label jLabel191;
    private widget.Label jLabel192;
    private widget.Label jLabel193;
    private widget.Label jLabel194;
    private widget.Label jLabel195;
    private widget.Label jLabel196;
    private widget.Label jLabel197;
    private widget.Label jLabel198;
    private widget.Label jLabel199;
    private widget.Label jLabel201;
    private widget.Label jLabel202;
    private widget.Label jLabel203;
    private widget.Label jLabel205;
    private widget.Label jLabel206;
    private widget.Label jLabel207;
    private widget.Label jLabel208;
    private widget.Label jLabel209;
    private widget.Label jLabel21;
    private widget.Label jLabel210;
    private widget.Label jLabel211;
    private widget.Label jLabel212;
    private widget.Label jLabel213;
    private widget.Label jLabel214;
    private widget.Label jLabel215;
    private widget.Label jLabel216;
    private widget.Label jLabel217;
    private widget.Label jLabel218;
    private widget.Label jLabel219;
    private widget.Label jLabel220;
    private widget.Label jLabel221;
    private widget.Label jLabel222;
    private widget.Label jLabel223;
    private widget.Label jLabel224;
    private widget.Label jLabel226;
    private widget.Label jLabel227;
    private widget.Label jLabel228;
    private widget.Label jLabel229;
    private widget.Label jLabel230;
    private widget.Label jLabel231;
    private widget.Label jLabel232;
    private widget.Label jLabel233;
    private widget.Label jLabel234;
    private widget.Label jLabel235;
    private widget.Label jLabel236;
    private widget.Label jLabel237;
    private widget.Label jLabel239;
    private widget.Label jLabel240;
    private widget.Label jLabel242;
    private widget.Label jLabel243;
    private widget.Label jLabel244;
    private widget.Label jLabel245;
    private widget.Label jLabel246;
    private widget.Label jLabel247;
    private widget.Label jLabel248;
    private widget.Label jLabel249;
    private widget.Label jLabel250;
    private widget.Label jLabel251;
    private widget.Label jLabel252;
    private widget.Label jLabel253;
    private widget.Label jLabel254;
    private widget.Label jLabel255;
    private widget.Label jLabel256;
    private widget.Label jLabel257;
    private widget.Label jLabel258;
    private widget.Label jLabel259;
    private widget.Label jLabel260;
    private widget.Label jLabel261;
    private widget.Label jLabel262;
    private widget.Label jLabel263;
    private widget.Label jLabel264;
    private widget.Label jLabel265;
    private widget.Label jLabel266;
    private widget.Label jLabel267;
    private widget.Label jLabel268;
    private widget.Label jLabel269;
    private widget.Label jLabel270;
    private widget.Label jLabel271;
    private widget.Label jLabel272;
    private widget.Label jLabel273;
    private widget.Label jLabel274;
    private widget.Label jLabel275;
    private widget.Label jLabel276;
    private widget.Label jLabel277;
    private widget.Label jLabel278;
    private widget.Label jLabel279;
    private widget.Label jLabel280;
    private widget.Label jLabel281;
    private widget.Label jLabel282;
    private widget.Label jLabel283;
    private widget.Label jLabel284;
    private widget.Label jLabel285;
    private widget.Label jLabel286;
    private widget.Label jLabel287;
    private widget.Label jLabel288;
    private widget.Label jLabel289;
    private widget.Label jLabel290;
    private widget.Label jLabel291;
    private widget.Label jLabel292;
    private widget.Label jLabel293;
    private widget.Label jLabel294;
    private widget.Label jLabel295;
    private widget.Label jLabel296;
    private widget.Label jLabel297;
    private widget.Label jLabel298;
    private widget.Label jLabel299;
    private widget.Label jLabel300;
    private widget.Label jLabel301;
    private widget.Label jLabel302;
    private widget.Label jLabel303;
    private widget.Label jLabel304;
    private widget.Label jLabel305;
    private widget.Label jLabel306;
    private widget.Label jLabel307;
    private widget.Label jLabel308;
    private widget.Label jLabel309;
    private widget.Label jLabel310;
    private widget.Label jLabel311;
    private widget.Label jLabel312;
    private widget.Label jLabel313;
    private widget.Label jLabel314;
    private widget.Label jLabel315;
    private widget.Label jLabel317;
    private widget.Label jLabel318;
    private widget.Label jLabel319;
    private widget.Label jLabel320;
    private widget.Label jLabel321;
    private widget.Label jLabel322;
    private widget.Label jLabel323;
    private widget.Label jLabel324;
    private widget.Label jLabel325;
    private widget.Label jLabel326;
    private widget.Label jLabel327;
    private widget.Label jLabel328;
    private widget.Label jLabel329;
    private widget.Label jLabel330;
    private widget.Label jLabel331;
    private widget.Label jLabel332;
    private widget.Label jLabel333;
    private widget.Label jLabel334;
    private widget.Label jLabel335;
    private widget.Label jLabel336;
    private widget.Label jLabel337;
    private widget.Label jLabel338;
    private widget.Label jLabel339;
    private widget.Label jLabel34;
    private widget.Label jLabel340;
    private widget.Label jLabel341;
    private widget.Label jLabel342;
    private widget.Label jLabel343;
    private widget.Label jLabel344;
    private widget.Label jLabel345;
    private widget.Label jLabel346;
    private widget.Label jLabel347;
    private widget.Label jLabel348;
    private widget.Label jLabel349;
    private widget.Label jLabel350;
    private widget.Label jLabel351;
    private widget.Label jLabel353;
    private widget.Label jLabel355;
    private widget.Label jLabel356;
    private widget.Label jLabel357;
    private widget.Label jLabel358;
    private widget.Label jLabel359;
    private widget.Label jLabel360;
    private widget.Label jLabel363;
    private widget.Label jLabel364;
    private widget.Label jLabel365;
    private widget.Label jLabel366;
    private widget.Label jLabel367;
    private widget.Label jLabel368;
    private widget.Label jLabel369;
    private widget.Label jLabel370;
    private widget.Label jLabel371;
    private widget.Label jLabel372;
    private widget.Label jLabel373;
    private widget.Label jLabel374;
    private widget.Label jLabel375;
    private widget.Label jLabel376;
    private widget.Label jLabel377;
    private widget.Label jLabel378;
    private widget.Label jLabel379;
    private widget.Label jLabel380;
    private widget.Label jLabel381;
    private widget.Label jLabel386;
    private widget.Label jLabel387;
    private widget.Label jLabel389;
    private widget.Label jLabel390;
    private widget.Label jLabel392;
    private widget.Label jLabel394;
    private widget.Label jLabel395;
    private widget.Label jLabel398;
    private widget.Label jLabel399;
    private widget.Label jLabel401;
    private widget.Label jLabel402;
    private widget.Label jLabel404;
    private widget.Label jLabel405;
    private widget.Label jLabel407;
    private widget.Label jLabel408;
    private widget.Label jLabel410;
    private widget.Label jLabel411;
    private widget.Label jLabel413;
    private widget.Label jLabel414;
    private widget.Label jLabel416;
    private widget.Label jLabel418;
    private widget.Label jLabel419;
    private widget.Label jLabel420;
    private widget.Label jLabel422;
    private widget.Label jLabel423;
    private widget.Label jLabel424;
    private widget.Label jLabel426;
    private widget.Label jLabel427;
    private widget.Label jLabel428;
    private widget.Label jLabel429;
    private widget.Label jLabel43;
    private widget.Label jLabel430;
    private widget.Label jLabel431;
    private widget.Label jLabel432;
    private widget.Label jLabel433;
    private widget.Label jLabel434;
    private widget.Label jLabel435;
    private widget.Label jLabel436;
    private widget.Label jLabel437;
    private widget.Label jLabel438;
    private widget.Label jLabel439;
    private widget.Label jLabel44;
    private widget.Label jLabel440;
    private widget.Label jLabel441;
    private widget.Label jLabel442;
    private widget.Label jLabel443;
    private widget.Label jLabel444;
    private widget.Label jLabel445;
    private widget.Label jLabel446;
    private widget.Label jLabel447;
    private widget.Label jLabel448;
    private widget.Label jLabel449;
    private widget.Label jLabel45;
    private widget.Label jLabel450;
    private widget.Label jLabel451;
    private widget.Label jLabel452;
    private widget.Label jLabel454;
    private widget.Label jLabel455;
    private widget.Label jLabel456;
    private widget.Label jLabel457;
    private widget.Label jLabel458;
    private widget.Label jLabel459;
    private widget.Label jLabel46;
    private widget.Label jLabel460;
    private widget.Label jLabel461;
    private widget.Label jLabel462;
    private widget.Label jLabel463;
    private widget.Label jLabel464;
    private widget.Label jLabel465;
    private widget.Label jLabel466;
    private widget.Label jLabel467;
    private widget.Label jLabel468;
    private widget.Label jLabel469;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel900;
    private widget.Label jLabel901;
    private widget.Label jLabel902;
    private widget.Label jLabel903;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator11;
    private javax.swing.JSeparator jSeparator12;
    private javax.swing.JSeparator jSeparator13;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator15;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.PanelBiasa panelBiasa1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane5;
    private widget.ScrollPane scrollPane6;
    private widget.Table tbMasalahDetailMasalah;
    private widget.Table tbMasalahKeperawatan;
    private widget.Table tbObat;
    private widget.Table tbRencanaDetail;
    private widget.Table tbRencanaKeperawatan;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaan,penjab.png_jawab,penilaian_awal_keperawatan_intensif_dewasa.tanggal,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nip,petugas.nama,penilaian_awal_keperawatan_intensif_dewasa.kd_dokter,dokter.nm_dokter,penilaian_awal_keperawatan_intensif_dewasa.cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.keterangan_cara_masuk,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.informasi,penilaian_awal_keperawatan_intensif_dewasa.ket_informasi,penilaian_awal_keperawatan_intensif_dewasa.diagnosis_medis,penilaian_awal_keperawatan_intensif_dewasa.kondisi_tiba,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.rpd_diabetes,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rpd_hepatitis,penilaian_awal_keperawatan_intensif_dewasa.rpd_stroke,penilaian_awal_keperawatan_intensif_dewasa.rpd_ginjal,penilaian_awal_keperawatan_intensif_dewasa.rpd_hipertensi,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rpd_tbc,penilaian_awal_keperawatan_intensif_dewasa.rpd_jantung,penilaian_awal_keperawatan_intensif_dewasa.rpd_keganasan,penilaian_awal_keperawatan_intensif_dewasa.rpd_lainnya,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.pernah_dirawat,penilaian_awal_keperawatan_intensif_dewasa.dirawat_kapan,penilaian_awal_keperawatan_intensif_dewasa.dirawat_dimana,penilaian_awal_keperawatan_intensif_dewasa.dirawat_sakit_apa,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.riwayat_operasi,penilaian_awal_keperawatan_intensif_dewasa.obat_saat_ini,penilaian_awal_keperawatan_intensif_dewasa.komplementer_jamu_herbal,penilaian_awal_keperawatan_intensif_dewasa.komplementer_akupunktur,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.komplementer_pijat_massage,penilaian_awal_keperawatan_intensif_dewasa.komplementer_lainnya,penilaian_awal_keperawatan_intensif_dewasa.alergi,penilaian_awal_keperawatan_intensif_dewasa.merokok,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.jumlah_rokok,penilaian_awal_keperawatan_intensif_dewasa.alkohol,penilaian_awal_keperawatan_intensif_dewasa.jumlah_alkohol,penilaian_awal_keperawatan_intensif_dewasa.obat_tidur_narkoba,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.olahraga,penilaian_awal_keperawatan_intensif_dewasa.rpk_asma,penilaian_awal_keperawatan_intensif_dewasa.rpk_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpk_jantung,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rpk_diabetes,penilaian_awal_keperawatan_intensif_dewasa.rpk_lainnya,penilaian_awal_keperawatan_intensif_dewasa.keluhan_utama,penilaian_awal_keperawatan_intensif_dewasa.lama_keluhan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.mulai_timbul_keluhan,penilaian_awal_keperawatan_intensif_dewasa.sifat_keluhan,penilaian_awal_keperawatan_intensif_dewasa.penyerta_nyeri,penilaian_awal_keperawatan_intensif_dewasa.penyerta_deformitas,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.penyerta_hilang_fungsi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_kekakuan_sendi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_bengkak_hematoma,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.penyerta_keterbatasan_gerak,penilaian_awal_keperawatan_intensif_dewasa.faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.keterangan_faktor_pencetus,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.perjalanan_penyakit,penilaian_awal_keperawatan_intensif_dewasa.pengobatan_dilakukan,penilaian_awal_keperawatan_intensif_dewasa.kesadaran,penilaian_awal_keperawatan_intensif_dewasa.gcs_e,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.gcs_m,penilaian_awal_keperawatan_intensif_dewasa.gcs_v,penilaian_awal_keperawatan_intensif_dewasa.td,penilaian_awal_keperawatan_intensif_dewasa.nadi,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.suhu,penilaian_awal_keperawatan_intensif_dewasa.rr,penilaian_awal_keperawatan_intensif_dewasa.spo2,penilaian_awal_keperawatan_intensif_dewasa.bb,penilaian_awal_keperawatan_intensif_dewasa.tb,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.lingkar_kepala,penilaian_awal_keperawatan_intensif_dewasa.penglihatan,penilaian_awal_keperawatan_intensif_dewasa.penciuman,penilaian_awal_keperawatan_intensif_dewasa.pendengaran,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.kognitif,penilaian_awal_keperawatan_intensif_dewasa.aktivitas_sehari_hari,penilaian_awal_keperawatan_intensif_dewasa.berjalan,penilaian_awal_keperawatan_intensif_dewasa.bentuk_dada,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.suara_napas,penilaian_awal_keperawatan_intensif_dewasa.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_dewasa.jenis_napas,penilaian_awal_keperawatan_intensif_dewasa.irama_napas,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.batuk,penilaian_awal_keperawatan_intensif_dewasa.sekret,penilaian_awal_keperawatan_intensif_dewasa.retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.keterangan_retraksi_dada,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.keterangan_alat_bantu_napas,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.penggunaan_ventilator,penilaian_awal_keperawatan_intensif_dewasa.wsd,penilaian_awal_keperawatan_intensif_dewasa.nadi_karotis,penilaian_awal_keperawatan_intensif_dewasa.nadi_perifer,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nyeri_dada,penilaian_awal_keperawatan_intensif_dewasa.irama_jantung,penilaian_awal_keperawatan_intensif_dewasa.bunyi_jantung,penilaian_awal_keperawatan_intensif_dewasa.crt,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.akral,penilaian_awal_keperawatan_intensif_dewasa.jvp,penilaian_awal_keperawatan_intensif_dewasa.cvp,penilaian_awal_keperawatan_intensif_dewasa.interpretasi_ekg,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.refleks_fisiologis,penilaian_awal_keperawatan_intensif_dewasa.refleks_patologis,penilaian_awal_keperawatan_intensif_dewasa.keluhan_pusing,penilaian_awal_keperawatan_intensif_dewasa.pupil,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.tanda_ptik,penilaian_awal_keperawatan_intensif_dewasa.curiga_fraktur_cervikal,penilaian_awal_keperawatan_intensif_dewasa.tekanan_intrakranial,penilaian_awal_keperawatan_intensif_dewasa.kebersihan_genital,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keluhan_kencing,penilaian_awal_keperawatan_intensif_dewasa.produksi_urin,penilaian_awal_keperawatan_intensif_dewasa.intake_oral,penilaian_awal_keperawatan_intensif_dewasa.intake_parenteral,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_dewasa.mukosa_mulut,penilaian_awal_keperawatan_intensif_dewasa.tenggorokan,penilaian_awal_keperawatan_intensif_dewasa.abdomen,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nyeri_tekan,penilaian_awal_keperawatan_intensif_dewasa.luka_operasi,penilaian_awal_keperawatan_intensif_dewasa.jejas_abdomen,penilaian_awal_keperawatan_intensif_dewasa.peristaltik,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.bab,penilaian_awal_keperawatan_intensif_dewasa.konsistensi_bab,penilaian_awal_keperawatan_intensif_dewasa.diet,penilaian_awal_keperawatan_intensif_dewasa.porsi_makan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.pergerakan_sendi,penilaian_awal_keperawatan_intensif_dewasa.kekuatan_otot,penilaian_awal_keperawatan_intensif_dewasa.kelainan_ekstremitas,penilaian_awal_keperawatan_intensif_dewasa.kelainan_tulang_belakang,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.fraktur,penilaian_awal_keperawatan_intensif_dewasa.traksi_spalk_gips,penilaian_awal_keperawatan_intensif_dewasa.sindrom_kompartemen,penilaian_awal_keperawatan_intensif_dewasa.kulit,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.dekubitus,penilaian_awal_keperawatan_intensif_dewasa.luka,penilaian_awal_keperawatan_intensif_dewasa.hipoglikemia,penilaian_awal_keperawatan_intensif_dewasa.hiperglikemia,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.status_psikologis,penilaian_awal_keperawatan_intensif_dewasa.keterangan_psikologis,penilaian_awal_keperawatan_intensif_dewasa.hubungan_keluarga,penilaian_awal_keperawatan_intensif_dewasa.tinggal_dengan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keterangan_tinggal_dengan,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kebutuhan_spiritual,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.keterangan_nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.kendala_biaya,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_dewasa.personal_hygiene,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_tidur,penilaian_awal_keperawatan_intensif_dewasa.laboratorium,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.radiologi,penilaian_awal_keperawatan_intensif_dewasa.bicara,penilaian_awal_keperawatan_intensif_dewasa.keterangan_bicara,penilaian_awal_keperawatan_intensif_dewasa.bahasa_aktif_pasif,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.perlu_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_isyarat,penilaian_awal_keperawatan_intensif_dewasa.hambatan_bahasa,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_cemas,penilaian_awal_keperawatan_intensif_dewasa.hambatan_kognitif,penilaian_awal_keperawatan_intensif_dewasa.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_dewasa.hambatan_penglihatan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_emosi,penilaian_awal_keperawatan_intensif_dewasa.hambatan_hilang_memori,penilaian_awal_keperawatan_intensif_dewasa.hambatan_motivasi_buruk,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_kesulitan_bicara,penilaian_awal_keperawatan_intensif_dewasa.hambatan_keterbatasan_fisik,penilaian_awal_keperawatan_intensif_dewasa.hambatan_buta_huruf,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_dewasa.hambatan_lainnya,penilaian_awal_keperawatan_intensif_dewasa.belajar_menulis,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.belajar_diskusi,penilaian_awal_keperawatan_intensif_dewasa.belajar_mendengar,penilaian_awal_keperawatan_intensif_dewasa.belajar_demonstrasi,penilaian_awal_keperawatan_intensif_dewasa.belajar_membaca,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.belajar_audio_visual,penilaian_awal_keperawatan_intensif_dewasa.pendidikan_pj,penilaian_awal_keperawatan_intensif_dewasa.keterangan_pendidikan_pj,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.info_proses_penyakit,penilaian_awal_keperawatan_intensif_dewasa.info_terapi_obat,penilaian_awal_keperawatan_intensif_dewasa.info_lainnya,penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_skala1,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai1,penilaian_awal_keperawatan_intensif_dewasa.morse_skala2,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai2,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_skala3,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai3,penilaian_awal_keperawatan_intensif_dewasa.morse_skala4,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai4,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_skala5,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai5,penilaian_awal_keperawatan_intensif_dewasa.morse_skala6,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai6,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_total,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala1,'') as mst_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai1,0) as mst_nilai1,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala2,'') as mst_skala2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai2,0) as mst_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_total,0) as mst_total,"+
                        "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.diagnosis_khusus_gizi),'') as diagnosis_khusus_gizi,"+
                        "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.keterangan_diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.keterangan_diagnosis_khusus_gizi),'') as keterangan_diagnosis_khusus_gizi,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala1,'') as mna_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai1,0) as mna_nilai1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala2,'') as mna_skala2,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai2,0) as mna_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala3,'') as mna_skala3,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai3,0) as mna_nilai3,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala4,'') as mna_skala4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai4,0) as mna_nilai4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala5,'') as mna_skala5,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai5,0) as mna_nilai5,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala6,'') as mna_skala6,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai6,0) as mna_nilai6,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_total,0) as mna_total,penilaian_awal_keperawatan_intensif_dewasa.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_diberitahukan_ke_gizi,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.keluhan_nyeri,penilaian_awal_keperawatan_intensif_dewasa.alat_ukur_nyeri,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.skala_nyeri,penilaian_awal_keperawatan_intensif_dewasa.kategori_nyeri,penilaian_awal_keperawatan_intensif_dewasa.lokasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.nyeri_berpindah,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.lama_nyeri,penilaian_awal_keperawatan_intensif_dewasa.frekuensi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.durasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tajam,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tumpul,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditarik,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditusuk,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dipukul,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dibakar,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_berdenyut,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditikam,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_kram,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_aktivitas,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_minum_obat,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_berubah_posisi,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_dewasa.rencana "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa.no_rawat "+
                        "left join penilaian_awal_keperawatan_intensif_dewasa_mst on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mst.no_rawat "+
                        "left join penilaian_awal_keperawatan_intensif_dewasa_mna on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mna.no_rawat "+
                        "inner join petugas on penilaian_awal_keperawatan_intensif_dewasa.nip=petugas.nip "+
                        "inner join dokter on penilaian_awal_keperawatan_intensif_dewasa.kd_dokter=dokter.kd_dokter "+
                        "where penilaian_awal_keperawatan_intensif_dewasa.tanggal between ? and ? order by penilaian_awal_keperawatan_intensif_dewasa.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaan,penjab.png_jawab,penilaian_awal_keperawatan_intensif_dewasa.tanggal,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nip,petugas.nama,penilaian_awal_keperawatan_intensif_dewasa.kd_dokter,dokter.nm_dokter,penilaian_awal_keperawatan_intensif_dewasa.cara_masuk,penilaian_awal_keperawatan_intensif_dewasa.keterangan_cara_masuk,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.informasi,penilaian_awal_keperawatan_intensif_dewasa.ket_informasi,penilaian_awal_keperawatan_intensif_dewasa.diagnosis_medis,penilaian_awal_keperawatan_intensif_dewasa.kondisi_tiba,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_dewasa.kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_dewasa.rpd_diabetes,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rpd_hepatitis,penilaian_awal_keperawatan_intensif_dewasa.rpd_stroke,penilaian_awal_keperawatan_intensif_dewasa.rpd_ginjal,penilaian_awal_keperawatan_intensif_dewasa.rpd_hipertensi,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rpd_tbc,penilaian_awal_keperawatan_intensif_dewasa.rpd_jantung,penilaian_awal_keperawatan_intensif_dewasa.rpd_keganasan,penilaian_awal_keperawatan_intensif_dewasa.rpd_lainnya,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.pernah_dirawat,penilaian_awal_keperawatan_intensif_dewasa.dirawat_kapan,penilaian_awal_keperawatan_intensif_dewasa.dirawat_dimana,penilaian_awal_keperawatan_intensif_dewasa.dirawat_sakit_apa,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.riwayat_operasi,penilaian_awal_keperawatan_intensif_dewasa.obat_saat_ini,penilaian_awal_keperawatan_intensif_dewasa.komplementer_jamu_herbal,penilaian_awal_keperawatan_intensif_dewasa.komplementer_akupunktur,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.komplementer_pijat_massage,penilaian_awal_keperawatan_intensif_dewasa.komplementer_lainnya,penilaian_awal_keperawatan_intensif_dewasa.alergi,penilaian_awal_keperawatan_intensif_dewasa.merokok,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.jumlah_rokok,penilaian_awal_keperawatan_intensif_dewasa.alkohol,penilaian_awal_keperawatan_intensif_dewasa.jumlah_alkohol,penilaian_awal_keperawatan_intensif_dewasa.obat_tidur_narkoba,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.olahraga,penilaian_awal_keperawatan_intensif_dewasa.rpk_asma,penilaian_awal_keperawatan_intensif_dewasa.rpk_hipertensi,penilaian_awal_keperawatan_intensif_dewasa.rpk_jantung,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rpk_diabetes,penilaian_awal_keperawatan_intensif_dewasa.rpk_lainnya,penilaian_awal_keperawatan_intensif_dewasa.keluhan_utama,penilaian_awal_keperawatan_intensif_dewasa.lama_keluhan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.mulai_timbul_keluhan,penilaian_awal_keperawatan_intensif_dewasa.sifat_keluhan,penilaian_awal_keperawatan_intensif_dewasa.penyerta_nyeri,penilaian_awal_keperawatan_intensif_dewasa.penyerta_deformitas,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.penyerta_hilang_fungsi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_kekakuan_sendi,penilaian_awal_keperawatan_intensif_dewasa.penyerta_bengkak_hematoma,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.penyerta_keterbatasan_gerak,penilaian_awal_keperawatan_intensif_dewasa.faktor_pencetus,penilaian_awal_keperawatan_intensif_dewasa.keterangan_faktor_pencetus,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.perjalanan_penyakit,penilaian_awal_keperawatan_intensif_dewasa.pengobatan_dilakukan,penilaian_awal_keperawatan_intensif_dewasa.kesadaran,penilaian_awal_keperawatan_intensif_dewasa.gcs_e,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.gcs_m,penilaian_awal_keperawatan_intensif_dewasa.gcs_v,penilaian_awal_keperawatan_intensif_dewasa.td,penilaian_awal_keperawatan_intensif_dewasa.nadi,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.suhu,penilaian_awal_keperawatan_intensif_dewasa.rr,penilaian_awal_keperawatan_intensif_dewasa.spo2,penilaian_awal_keperawatan_intensif_dewasa.bb,penilaian_awal_keperawatan_intensif_dewasa.tb,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.lingkar_kepala,penilaian_awal_keperawatan_intensif_dewasa.penglihatan,penilaian_awal_keperawatan_intensif_dewasa.penciuman,penilaian_awal_keperawatan_intensif_dewasa.pendengaran,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.kognitif,penilaian_awal_keperawatan_intensif_dewasa.aktivitas_sehari_hari,penilaian_awal_keperawatan_intensif_dewasa.berjalan,penilaian_awal_keperawatan_intensif_dewasa.bentuk_dada,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.suara_napas,penilaian_awal_keperawatan_intensif_dewasa.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_dewasa.jenis_napas,penilaian_awal_keperawatan_intensif_dewasa.irama_napas,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.batuk,penilaian_awal_keperawatan_intensif_dewasa.sekret,penilaian_awal_keperawatan_intensif_dewasa.retraksi_dada,penilaian_awal_keperawatan_intensif_dewasa.keterangan_retraksi_dada,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_napas,penilaian_awal_keperawatan_intensif_dewasa.keterangan_alat_bantu_napas,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.penggunaan_ventilator,penilaian_awal_keperawatan_intensif_dewasa.wsd,penilaian_awal_keperawatan_intensif_dewasa.nadi_karotis,penilaian_awal_keperawatan_intensif_dewasa.nadi_perifer,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nyeri_dada,penilaian_awal_keperawatan_intensif_dewasa.irama_jantung,penilaian_awal_keperawatan_intensif_dewasa.bunyi_jantung,penilaian_awal_keperawatan_intensif_dewasa.crt,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.akral,penilaian_awal_keperawatan_intensif_dewasa.jvp,penilaian_awal_keperawatan_intensif_dewasa.cvp,penilaian_awal_keperawatan_intensif_dewasa.interpretasi_ekg,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.refleks_fisiologis,penilaian_awal_keperawatan_intensif_dewasa.refleks_patologis,penilaian_awal_keperawatan_intensif_dewasa.keluhan_pusing,penilaian_awal_keperawatan_intensif_dewasa.pupil,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.tanda_ptik,penilaian_awal_keperawatan_intensif_dewasa.curiga_fraktur_cervikal,penilaian_awal_keperawatan_intensif_dewasa.tekanan_intrakranial,penilaian_awal_keperawatan_intensif_dewasa.kebersihan_genital,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keluhan_kencing,penilaian_awal_keperawatan_intensif_dewasa.produksi_urin,penilaian_awal_keperawatan_intensif_dewasa.intake_oral,penilaian_awal_keperawatan_intensif_dewasa.intake_parenteral,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_dewasa.mukosa_mulut,penilaian_awal_keperawatan_intensif_dewasa.tenggorokan,penilaian_awal_keperawatan_intensif_dewasa.abdomen,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nyeri_tekan,penilaian_awal_keperawatan_intensif_dewasa.luka_operasi,penilaian_awal_keperawatan_intensif_dewasa.jejas_abdomen,penilaian_awal_keperawatan_intensif_dewasa.peristaltik,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.bab,penilaian_awal_keperawatan_intensif_dewasa.konsistensi_bab,penilaian_awal_keperawatan_intensif_dewasa.diet,penilaian_awal_keperawatan_intensif_dewasa.porsi_makan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.pergerakan_sendi,penilaian_awal_keperawatan_intensif_dewasa.kekuatan_otot,penilaian_awal_keperawatan_intensif_dewasa.kelainan_ekstremitas,penilaian_awal_keperawatan_intensif_dewasa.kelainan_tulang_belakang,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.fraktur,penilaian_awal_keperawatan_intensif_dewasa.traksi_spalk_gips,penilaian_awal_keperawatan_intensif_dewasa.sindrom_kompartemen,penilaian_awal_keperawatan_intensif_dewasa.kulit,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.dekubitus,penilaian_awal_keperawatan_intensif_dewasa.luka,penilaian_awal_keperawatan_intensif_dewasa.hipoglikemia,penilaian_awal_keperawatan_intensif_dewasa.hiperglikemia,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.status_psikologis,penilaian_awal_keperawatan_intensif_dewasa.keterangan_psikologis,penilaian_awal_keperawatan_intensif_dewasa.hubungan_keluarga,penilaian_awal_keperawatan_intensif_dewasa.tinggal_dengan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keterangan_tinggal_dengan,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_dewasa.keterangan_kebutuhan_spiritual,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.keterangan_nilai_kepercayaan,penilaian_awal_keperawatan_intensif_dewasa.kendala_biaya,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_dewasa.personal_hygiene,penilaian_awal_keperawatan_intensif_dewasa.kebutuhan_tidur,penilaian_awal_keperawatan_intensif_dewasa.laboratorium,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.radiologi,penilaian_awal_keperawatan_intensif_dewasa.bicara,penilaian_awal_keperawatan_intensif_dewasa.keterangan_bicara,penilaian_awal_keperawatan_intensif_dewasa.bahasa_aktif_pasif,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.perlu_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_dewasa.bahasa_isyarat,penilaian_awal_keperawatan_intensif_dewasa.hambatan_bahasa,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_cemas,penilaian_awal_keperawatan_intensif_dewasa.hambatan_kognitif,penilaian_awal_keperawatan_intensif_dewasa.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_dewasa.hambatan_penglihatan,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_emosi,penilaian_awal_keperawatan_intensif_dewasa.hambatan_hilang_memori,penilaian_awal_keperawatan_intensif_dewasa.hambatan_motivasi_buruk,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_kesulitan_bicara,penilaian_awal_keperawatan_intensif_dewasa.hambatan_keterbatasan_fisik,penilaian_awal_keperawatan_intensif_dewasa.hambatan_buta_huruf,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_dewasa.hambatan_lainnya,penilaian_awal_keperawatan_intensif_dewasa.belajar_menulis,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.belajar_diskusi,penilaian_awal_keperawatan_intensif_dewasa.belajar_mendengar,penilaian_awal_keperawatan_intensif_dewasa.belajar_demonstrasi,penilaian_awal_keperawatan_intensif_dewasa.belajar_membaca,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.belajar_audio_visual,penilaian_awal_keperawatan_intensif_dewasa.pendidikan_pj,penilaian_awal_keperawatan_intensif_dewasa.keterangan_pendidikan_pj,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.info_proses_penyakit,penilaian_awal_keperawatan_intensif_dewasa.info_terapi_obat,penilaian_awal_keperawatan_intensif_dewasa.info_lainnya,penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_skala1,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai1,penilaian_awal_keperawatan_intensif_dewasa.morse_skala2,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai2,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_skala3,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai3,penilaian_awal_keperawatan_intensif_dewasa.morse_skala4,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai4,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_skala5,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai5,penilaian_awal_keperawatan_intensif_dewasa.morse_skala6,penilaian_awal_keperawatan_intensif_dewasa.morse_nilai6,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.morse_total,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala1,'') as mst_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai1,0) as mst_nilai1,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_skala2,'') as mst_skala2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_nilai2,0) as mst_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mst.mst_total,0) as mst_total,"+
                        "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.diagnosis_khusus_gizi),'') as diagnosis_khusus_gizi,"+
                        "ifnull(if(penilaian_awal_keperawatan_intensif_dewasa.kategori_pasien='Dewasa',penilaian_awal_keperawatan_intensif_dewasa_mst.keterangan_diagnosis_khusus_gizi,penilaian_awal_keperawatan_intensif_dewasa_mna.keterangan_diagnosis_khusus_gizi),'') as keterangan_diagnosis_khusus_gizi,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala1,'') as mna_skala1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai1,0) as mna_nilai1,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala2,'') as mna_skala2,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai2,0) as mna_nilai2,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala3,'') as mna_skala3,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai3,0) as mna_nilai3,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala4,'') as mna_skala4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai4,0) as mna_nilai4,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala5,'') as mna_skala5,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai5,0) as mna_nilai5,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_skala6,'') as mna_skala6,ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_nilai6,0) as mna_nilai6,"+
                        "ifnull(penilaian_awal_keperawatan_intensif_dewasa_mna.mna_total,0) as mna_total,penilaian_awal_keperawatan_intensif_dewasa.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_diberitahukan_ke_gizi,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_dewasa.keluhan_nyeri,penilaian_awal_keperawatan_intensif_dewasa.alat_ukur_nyeri,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.skala_nyeri,penilaian_awal_keperawatan_intensif_dewasa.kategori_nyeri,penilaian_awal_keperawatan_intensif_dewasa.lokasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.nyeri_berpindah,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.lama_nyeri,penilaian_awal_keperawatan_intensif_dewasa.frekuensi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.durasi_nyeri,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tajam,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_tumpul,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditarik,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditusuk,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dipukul,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_dibakar,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_berdenyut,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_ditikam,penilaian_awal_keperawatan_intensif_dewasa.rasa_nyeri_kram,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_aktivitas,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_minum_obat,"+
                        "penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_berubah_posisi,penilaian_awal_keperawatan_intensif_dewasa.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_dewasa.rencana "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa.no_rawat "+
                        "left join penilaian_awal_keperawatan_intensif_dewasa_mst on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mst.no_rawat "+
                        "left join penilaian_awal_keperawatan_intensif_dewasa_mna on penilaian_awal_keperawatan_intensif_dewasa.no_rawat=penilaian_awal_keperawatan_intensif_dewasa_mna.no_rawat "+
                        "inner join petugas on penilaian_awal_keperawatan_intensif_dewasa.nip=petugas.nip "+
                        "inner join dokter on penilaian_awal_keperawatan_intensif_dewasa.kd_dokter=dokter.kd_dokter "+
                        "where penilaian_awal_keperawatan_intensif_dewasa.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_awal_keperawatan_intensif_dewasa.nip like ? or petugas.nama like ?) order by penilaian_awal_keperawatan_intensif_dewasa.tanggal");
            }

            try {
                if(TCari.getText().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),rs.getString("jk").replaceAll("L","Laki-Laki").replaceAll("P","Perempuan"),rs.getString("agama"),rs.getString("nama_bahasa"),rs.getString("pekerjaan"),rs.getString("png_jawab"),
                        rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),rs.getString("cara_masuk"),rs.getString("keterangan_cara_masuk"),rs.getString("informasi"),rs.getString("ket_informasi"),rs.getString("diagnosis_medis"),
                        rs.getString("kondisi_tiba"),rs.getString("keterangan_kondisi_tiba"),rs.getString("kasus_trauma"),rs.getString("keterangan_kasus_trauma"),rs.getString("rpd_diabetes"),rs.getString("rpd_hepatitis"),rs.getString("rpd_stroke"),rs.getString("rpd_ginjal"),rs.getString("rpd_hipertensi"),
                        rs.getString("rpd_tbc"),rs.getString("rpd_jantung"),rs.getString("rpd_keganasan"),rs.getString("rpd_lainnya"),rs.getString("pernah_dirawat"),rs.getString("dirawat_kapan"),rs.getString("dirawat_dimana"),rs.getString("dirawat_sakit_apa"),rs.getString("riwayat_operasi"),
                        rs.getString("obat_saat_ini"),rs.getString("komplementer_jamu_herbal"),rs.getString("komplementer_akupunktur"),rs.getString("komplementer_pijat_massage"),rs.getString("komplementer_lainnya"),rs.getString("alergi"),rs.getString("merokok"),rs.getString("jumlah_rokok"),
                        rs.getString("alkohol"),rs.getString("jumlah_alkohol"),rs.getString("obat_tidur_narkoba"),rs.getString("olahraga"),rs.getString("rpk_asma"),rs.getString("rpk_hipertensi"),rs.getString("rpk_jantung"),rs.getString("rpk_diabetes"),rs.getString("rpk_lainnya"),
                        rs.getString("keluhan_utama"),rs.getString("lama_keluhan"),rs.getString("mulai_timbul_keluhan"),rs.getString("sifat_keluhan"),rs.getString("penyerta_nyeri"),rs.getString("penyerta_deformitas"),rs.getString("penyerta_hilang_fungsi"),rs.getString("penyerta_kekakuan_sendi"),
                        rs.getString("penyerta_bengkak_hematoma"),rs.getString("penyerta_keterbatasan_gerak"),rs.getString("faktor_pencetus"),rs.getString("keterangan_faktor_pencetus"),rs.getString("perjalanan_penyakit"),rs.getString("pengobatan_dilakukan"),rs.getString("kesadaran"),rs.getString("gcs_e"),
                        rs.getString("gcs_m"),rs.getString("gcs_v"),rs.getString("td"),rs.getString("nadi"),rs.getString("suhu"),rs.getString("rr"),rs.getString("spo2"),rs.getString("bb"),rs.getString("tb"),rs.getString("lingkar_kepala"),rs.getString("penglihatan"),rs.getString("penciuman"),
                        rs.getString("pendengaran"),rs.getString("kognitif"),rs.getString("aktivitas_sehari_hari"),rs.getString("berjalan"),rs.getString("bentuk_dada"),rs.getString("suara_napas"),rs.getString("obstruksi_jalan_napas"),rs.getString("jenis_napas"),rs.getString("irama_napas"),
                        rs.getString("batuk"),rs.getString("sekret"),rs.getString("retraksi_dada"),rs.getString("keterangan_retraksi_dada"),rs.getString("pernapasan_cuping_hidung"),rs.getString("alat_bantu_napas"),rs.getString("keterangan_alat_bantu_napas"),rs.getString("penggunaan_ventilator"),
                        rs.getString("wsd"),rs.getString("nadi_karotis"),rs.getString("nadi_perifer"),rs.getString("nyeri_dada"),rs.getString("irama_jantung"),rs.getString("bunyi_jantung"),rs.getString("crt"),rs.getString("akral"),rs.getString("jvp"),rs.getString("cvp"),rs.getString("interpretasi_ekg"),
                        rs.getString("refleks_fisiologis"),rs.getString("refleks_patologis"),rs.getString("keluhan_pusing"),rs.getString("pupil"),rs.getString("tanda_ptik"),rs.getString("curiga_fraktur_cervikal"),rs.getString("tekanan_intrakranial"),rs.getString("kebersihan_genital"),
                        rs.getString("keluhan_kencing"),rs.getString("produksi_urin"),rs.getString("intake_oral"),rs.getString("intake_parenteral"),rs.getString("alat_bantu_kateter"),rs.getString("mukosa_mulut"),rs.getString("tenggorokan"),rs.getString("abdomen"),rs.getString("nyeri_tekan"),
                        rs.getString("luka_operasi"),rs.getString("jejas_abdomen"),rs.getString("peristaltik"),rs.getString("bab"),rs.getString("konsistensi_bab"),rs.getString("diet"),rs.getString("porsi_makan"),rs.getString("pergerakan_sendi"),rs.getString("kekuatan_otot"),rs.getString("kelainan_ekstremitas"),
                        rs.getString("kelainan_tulang_belakang"),rs.getString("fraktur"),rs.getString("traksi_spalk_gips"),rs.getString("sindrom_kompartemen"),rs.getString("kulit"),rs.getString("dekubitus"),rs.getString("luka"),rs.getString("hipoglikemia"),rs.getString("hiperglikemia"),
                        rs.getString("status_psikologis"),rs.getString("keterangan_psikologis"),rs.getString("hubungan_keluarga"),rs.getString("tinggal_dengan"),rs.getString("keterangan_tinggal_dengan"),rs.getString("kebutuhan_spiritual"),rs.getString("keterangan_kebutuhan_spiritual"),
                        rs.getString("nilai_kepercayaan"),rs.getString("keterangan_nilai_kepercayaan"),rs.getString("kendala_biaya"),rs.getString("keterangan_kendala_biaya"),rs.getString("personal_hygiene"),rs.getString("kebutuhan_tidur"),rs.getString("laboratorium"),rs.getString("radiologi"),
                        rs.getString("bicara"),rs.getString("keterangan_bicara"),rs.getString("bahasa_aktif_pasif"),rs.getString("perlu_penerjemah"),rs.getString("bahasa_penerjemah"),rs.getString("bahasa_isyarat"),rs.getString("hambatan_bahasa"),rs.getString("hambatan_cemas"),rs.getString("hambatan_kognitif"),
                        rs.getString("hambatan_pendengaran"),rs.getString("hambatan_penglihatan"),rs.getString("hambatan_emosi"),rs.getString("hambatan_hilang_memori"),rs.getString("hambatan_motivasi_buruk"),rs.getString("hambatan_kesulitan_bicara"),rs.getString("hambatan_keterbatasan_fisik"),
                        rs.getString("hambatan_buta_huruf"),rs.getString("hambatan_budaya_spiritual_agama"),rs.getString("hambatan_lainnya"),rs.getString("belajar_menulis"),rs.getString("belajar_diskusi"),rs.getString("belajar_mendengar"),rs.getString("belajar_demonstrasi"),rs.getString("belajar_membaca"),
                        rs.getString("belajar_audio_visual"),rs.getString("pendidikan_pj"),rs.getString("keterangan_pendidikan_pj"),rs.getString("info_proses_penyakit"),rs.getString("info_terapi_obat"),rs.getString("info_lainnya"),rs.getString("kategori_pasien"),rs.getString("morse_skala1"),
                        rs.getString("morse_nilai1"),rs.getString("morse_skala2"),rs.getString("morse_nilai2"),rs.getString("morse_skala3"),rs.getString("morse_nilai3"),rs.getString("morse_skala4"),rs.getString("morse_nilai4"),rs.getString("morse_skala5"),rs.getString("morse_nilai5"),
                        rs.getString("morse_skala6"),rs.getString("morse_nilai6"),rs.getString("morse_total"),rs.getString("mst_skala1"),rs.getString("mst_nilai1"),rs.getString("mst_skala2"),rs.getString("mst_nilai2"),rs.getString("mst_total"),rs.getString("diagnosis_khusus_gizi"),
                        rs.getString("keterangan_diagnosis_khusus_gizi"),rs.getString("mna_skala1"),rs.getString("mna_nilai1"),rs.getString("mna_skala2"),rs.getString("mna_nilai2"),rs.getString("mna_skala3"),rs.getString("mna_nilai3"),rs.getString("mna_skala4"),rs.getString("mna_nilai4"),
                        rs.getString("mna_skala5"),rs.getString("mna_nilai5"),rs.getString("mna_skala6"),rs.getString("mna_nilai6"),rs.getString("mna_total"),rs.getString("diberitahukan_ke_gizi"),rs.getString("jam_diberitahukan_ke_gizi"),rs.getString("dibaca_ahli_gizi"),rs.getString("jam_dibaca_ahli_gizi"),
                        rs.getString("keluhan_nyeri"),rs.getString("alat_ukur_nyeri"),rs.getString("skala_nyeri"),rs.getString("kategori_nyeri"),rs.getString("lokasi_nyeri"),rs.getString("nyeri_berpindah"),rs.getString("lama_nyeri"),rs.getString("frekuensi_nyeri"),rs.getString("durasi_nyeri"),
                        rs.getString("rasa_nyeri_tajam"),rs.getString("rasa_nyeri_tumpul"),rs.getString("rasa_nyeri_ditarik"),rs.getString("rasa_nyeri_ditusuk"),rs.getString("rasa_nyeri_dipukul"),rs.getString("rasa_nyeri_dibakar"),rs.getString("rasa_nyeri_berdenyut"),rs.getString("rasa_nyeri_ditikam"),
                        rs.getString("rasa_nyeri_kram"),rs.getString("peringan_nyeri_kompres"),rs.getString("peringan_nyeri_aktivitas"),rs.getString("peringan_nyeri_minum_obat"),rs.getString("peringan_nyeri_berubah_posisi"),rs.getString("peringan_nyeri_lainnya"),rs.getString("rencana")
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
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        TglAsuhan.setDate(new Date());
        CaraMasuk.setSelectedIndex(0);
        KetCaraMasuk.setText("");
        Informasi.setSelectedIndex(0);
        KetAnamnesis.setText("");
        DiagnosisMedis.setText("");
        KondisiTiba.setSelectedIndex(0);
        KetKondisiTiba.setText("");
        KasusTrauma.setSelectedIndex(0);
        KetKasusTrauma.setText("");
        RpdDiabetes.setSelectedIndex(0);
        RpdHepatitis.setSelectedIndex(0);
        RpdStroke.setSelectedIndex(0);
        RpdGinjal.setSelectedIndex(0);
        RpdHipertensi.setSelectedIndex(0);
        RpdTBC.setSelectedIndex(0);
        RpdJantung.setSelectedIndex(0);
        RpdKeganasan.setSelectedIndex(0);
        RpdLainnya.setText("");
        PernahDirawat.setSelectedIndex(0);
        DirawatKapan.setText("");
        DirawatDimana.setText("");
        DirawatSakit.setText("");
        RiwayatOperasi.setText("");
        ObatSaatIni.setText("");
        KomplementerJamu.setSelectedIndex(0);
        KomplementerAkupunktur.setSelectedIndex(0);
        KomplementerPijat.setSelectedIndex(0);
        KomplementerLainnya.setText("");
        Alergi.setText("");
        Merokok.setSelectedIndex(0);
        JumlahRokok.setText("");
        Alkohol.setSelectedIndex(0);
        JumlahAlkohol.setText("");
        ObatTidur.setSelectedIndex(0);
        Olahraga.setSelectedIndex(0);
        RpkAsma.setSelectedIndex(0);
        RpkHipertensi.setSelectedIndex(0);
        RpkJantung.setSelectedIndex(0);
        RpkDiabetes.setSelectedIndex(0);
        RpkLainnya.setText("");
        KeluhanUtama.setText("");
        LamaKeluhan.setText("");
        MulaiKeluhan.setText("");
        SifatKeluhan.setText("");
        PenyertaNyeri.setSelectedIndex(0);
        PenyertaDeformitas.setSelectedIndex(0);
        PenyertaHilangFungsi.setSelectedIndex(0);
        PenyertaKekakuanSendi.setSelectedIndex(0);
        PenyertaBengkak.setSelectedIndex(0);
        PenyertaKeterbatasanGerak.setSelectedIndex(0);
        FaktorPencetus.setSelectedIndex(0);
        KetFaktorPencetus.setText("");
        PerjalananPenyakit.setSelectedIndex(0);
        PengobatanDilakukan.setText("");
        Kesadaran.setSelectedIndex(0);
        GCSE.setText("");
        GCSM.setText("");
        GCSV.setText("");
        TD.setText("");
        Nadi.setText("");
        Suhu.setText("");
        RR.setText("");
        SPO2.setText("");
        BB.setText("");
        TB.setText("");
        LingkarKepala.setText("");
        Penglihatan.setSelectedIndex(0);
        Penciuman.setSelectedIndex(0);
        Pendengaran.setSelectedIndex(0);
        Kognitif.setSelectedIndex(0);
        AktivitasSehari.setSelectedIndex(0);
        Berjalan.setSelectedIndex(0);
        BentukDada.setSelectedIndex(0);
        SuaraNapas.setSelectedIndex(0);
        Obstruksi.setSelectedIndex(0);
        JenisNapas.setSelectedIndex(0);
        IramaNapas.setSelectedIndex(0);
        Batuk.setSelectedIndex(0);
        Sekret.setSelectedIndex(0);
        RetraksiDada.setSelectedIndex(0);
        KetRetraksiDada.setText("");
        CupingHidung.setSelectedIndex(0);
        AlatBantuNapas.setSelectedIndex(0);
        KetAlatBantuNapas.setText("");
        Ventilator.setSelectedIndex(0);
        WSD.setText("");
        NadiKarotis.setSelectedIndex(0);
        NadiPerifer.setSelectedIndex(0);
        NyeriDada.setSelectedIndex(0);
        IramaJantung.setSelectedIndex(0);
        BunyiJantung.setSelectedIndex(0);
        CRT.setText("");
        Akral.setSelectedIndex(0);
        JVP.setText("");
        CVP.setText("");
        InterpretasiEKG.setText("");
        RefleksFisiologis.setText("");
        RefleksPatologis.setText("");
        KeluhanPusing.setText("");
        Pupil.setText("");
        TandaPTIK.setText("");
        CurigaFrakturCervikal.setText("");
        TekananIntrakranial.setText("");
        KebersihanGenital.setText("");
        KeluhanKencing.setText("");
        ProduksiUrin.setText("");
        IntakeOral.setText("");
        IntakeParenteral.setText("");
        Kateter.setText("");
        MukosaMulut.setText("");
        Tenggorokan.setText("");
        Abdomen.setText("");
        NyeriTekan.setText("");
        LukaOperasi.setText("");
        JejasAbdomen.setText("");
        Peristaltik.setText("");
        BAB.setText("");
        KonsistensiBAB.setText("");
        Diet.setText("");
        PorsiMakan.setText("");
        PergerakanSendi.setText("");
        KekuatanOtot.setText("");
        KelainanEkstremitas.setText("");
        KelainanTulangBelakang.setText("");
        Fraktur.setText("");
        TraksiSpalkGips.setText("");
        SindromKompartemen.setText("");
        Kulit.setText("");
        Dekubitus.setText("");
        Luka.setText("");
        Hipoglikemia.setText("");
        Hiperglikemia.setText("");
        StatusPsikologis.setSelectedIndex(0);
        KetPsikologis.setText("");
        HubunganKeluarga.setSelectedIndex(0);
        TinggalDengan.setSelectedIndex(0);
        KetTinggalDengan.setText("");
        KebutuhanSpiritual.setSelectedIndex(0);
        KetKebutuhanSpiritual.setText("");
        NilaiKepercayaan.setSelectedIndex(0);
        KetNilaiKepercayaan.setText("");
        KendalaBiaya.setSelectedIndex(0);
        KetKendalaBiaya.setText("");
        PersonalHygiene.setText("");
        KebutuhanTidur.setText("");
        Laboratorium.setText("");
        Radiologi.setText("");
        Bicara.setSelectedIndex(0);
        KetBicara.setText("");
        BahasaAktif.setSelectedIndex(0);
        Penerjemah.setSelectedIndex(0);
        KetPenerjemah.setText("");
        BahasaIsyarat.setSelectedIndex(0);
        HambatanBahasa.setSelectedIndex(0);
        HambatanCemas.setSelectedIndex(0);
        HambatanKognitif.setSelectedIndex(0);
        HambatanPendengaran.setSelectedIndex(0);
        HambatanPenglihatan.setSelectedIndex(0);
        HambatanEmosi.setSelectedIndex(0);
        HambatanHilangMemori.setSelectedIndex(0);
        HambatanMotivasiBuruk.setSelectedIndex(0);
        HambatanKesulitanBicara.setSelectedIndex(0);
        HambatanKeterbatasanFisik.setSelectedIndex(0);
        HambatanButaHuruf.setSelectedIndex(0);
        HambatanBudaya.setSelectedIndex(0);
        KetHambatan.setText("");
        BelajarMenulis.setSelectedIndex(0);
        BelajarDiskusi.setSelectedIndex(0);
        BelajarMendengar.setSelectedIndex(0);
        BelajarDemonstrasi.setSelectedIndex(0);
        BelajarMembaca.setSelectedIndex(0);
        BelajarAudioVisual.setSelectedIndex(0);
        PendidikanPJ.setSelectedIndex(0);
        KetPendidikanPJ.setText("");
        InfoProsesPenyakit.setSelectedIndex(0);
        InfoTerapiObat.setSelectedIndex(0);
        KetInfoLainnya.setText("");
        SkalaMorse1.setSelectedIndex(0);
        NilaiMorse1.setText("0");
        SkalaMorse2.setSelectedIndex(0);
        NilaiMorse2.setText("0");
        SkalaMorse3.setSelectedIndex(0);
        NilaiMorse3.setText("0");
        SkalaMorse4.setSelectedIndex(0);
        NilaiMorse4.setText("0");
        SkalaMorse5.setSelectedIndex(0);
        NilaiMorse5.setText("0");
        SkalaMorse6.setSelectedIndex(0);
        NilaiMorse6.setText("0");
        TotalMorse.setText("0");
        SkalaMST1.setSelectedIndex(0);
        NilaiMST1.setText("0");
        SkalaMST2.setSelectedIndex(0);
        NilaiMST2.setText("0");
        TotalMST.setText("0");
        DiagnosisKhusus.setSelectedIndex(0);
        KetDiagnosisKhusus.setText("");
        DiagnosisKhususMNA.setSelectedIndex(0);
        KetDiagnosisKhususMNA.setText("");
        SkalaMNA1.setSelectedIndex(0);
        NilaiMNA1.setText("0");
        SkalaMNA2.setSelectedIndex(0);
        NilaiMNA2.setText("0");
        SkalaMNA3.setSelectedIndex(0);
        NilaiMNA3.setText("0");
        SkalaMNA4.setSelectedIndex(0);
        NilaiMNA4.setText("0");
        SkalaMNA5.setSelectedIndex(0);
        NilaiMNA5.setText("0");
        SkalaMNA6.setSelectedIndex(0);
        NilaiMNA6.setText("0");
        TotalMNA.setText("0");
        DiberitahukanGizi.setSelectedIndex(0);
        JamDiberitahukanGizi.setText("");
        DibacaAhliGizi.setSelectedIndex(0);
        JamDibacaAhliGizi.setText("");
        KeluhanNyeri.setSelectedIndex(0);
        AlatUkurNyeri.setSelectedIndex(0);
        SkalaNyeri.setText("");
        KategoriNyeri.setSelectedIndex(0);
        LokasiNyeri.setText("");
        NyeriBerpindah.setSelectedIndex(0);
        LamaNyeri.setSelectedIndex(0);
        FrekuensiNyeri.setSelectedIndex(0);
        DurasiNyeri.setSelectedIndex(0);
        RasaNyeriTajam.setSelectedIndex(0);
        RasaNyeriTumpul.setSelectedIndex(0);
        RasaNyeriDitarik.setSelectedIndex(0);
        RasaNyeriDitusuk.setSelectedIndex(0);
        RasaNyeriDipukul.setSelectedIndex(0);
        RasaNyeriDibakar.setSelectedIndex(0);
        RasaNyeriBerdenyut.setSelectedIndex(0);
        RasaNyeriDitikam.setSelectedIndex(0);
        RasaNyeriKram.setSelectedIndex(0);
        PeringanNyeriKompres.setSelectedIndex(0);
        PeringanNyeriAktivitas.setSelectedIndex(0);
        PeringanNyeriMinumObat.setSelectedIndex(0);
        PeringanNyeriPosisi.setSelectedIndex(0);
        KetPeringanNyeri.setText("");
        Rencana.setText("");
        KategoriMorse.setText("Tingkat Resiko : Risiko Rendah (0-24), Tindakan : Intervensi pencegahan risiko jatuh standar");
        KategoriMST.setText("Kategori : Tidak Berisiko Malnutrisi");
        KategoriMNA.setText("Kategori : Malnutrisi");
        for (i = 0; i < tabModeMasalah.getRowCount(); i++) {
            tabModeMasalah.setValueAt(false,i,0);
        }
        Valid.tabelKosong(tabModeRencana);
        TabRawat.setSelectedIndex(0);
        Informasi.requestFocus();
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Agama.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Bahasa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Pekerjaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            CaraBayar.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            CaraMasuk.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            KetCaraMasuk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            Informasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            KetAnamnesis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            DiagnosisMedis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            KondisiTiba.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            KetKondisiTiba.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            KasusTrauma.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            KetKasusTrauma.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            RpdDiabetes.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            RpdHepatitis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            RpdStroke.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            RpdGinjal.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            RpdHipertensi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            RpdTBC.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            RpdJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            RpdKeganasan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            RpdLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            PernahDirawat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            DirawatKapan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),33).toString());
            DirawatDimana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString());
            DirawatSakit.setText(tbObat.getValueAt(tbObat.getSelectedRow(),35).toString());
            RiwayatOperasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString());
            ObatSaatIni.setText(tbObat.getValueAt(tbObat.getSelectedRow(),37).toString());
            KomplementerJamu.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),38).toString());
            KomplementerAkupunktur.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString());
            KomplementerPijat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),40).toString());
            KomplementerLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),41).toString());
            Alergi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),42).toString());
            Merokok.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),43).toString());
            JumlahRokok.setText(tbObat.getValueAt(tbObat.getSelectedRow(),44).toString());
            Alkohol.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),45).toString());
            JumlahAlkohol.setText(tbObat.getValueAt(tbObat.getSelectedRow(),46).toString());
            ObatTidur.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),47).toString());
            Olahraga.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),48).toString());
            RpkAsma.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),49).toString());
            RpkHipertensi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),50).toString());
            RpkJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),51).toString());
            RpkDiabetes.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),52).toString());
            RpkLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),53).toString());
            KeluhanUtama.setText(tbObat.getValueAt(tbObat.getSelectedRow(),54).toString());
            LamaKeluhan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),55).toString());
            MulaiKeluhan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),56).toString());
            SifatKeluhan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),57).toString());
            PenyertaNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),58).toString());
            PenyertaDeformitas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),59).toString());
            PenyertaHilangFungsi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),60).toString());
            PenyertaKekakuanSendi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),61).toString());
            PenyertaBengkak.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),62).toString());
            PenyertaKeterbatasanGerak.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),63).toString());
            FaktorPencetus.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),64).toString());
            KetFaktorPencetus.setText(tbObat.getValueAt(tbObat.getSelectedRow(),65).toString());
            PerjalananPenyakit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),66).toString());
            PengobatanDilakukan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),67).toString());
            Kesadaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),68).toString());
            GCSE.setText(tbObat.getValueAt(tbObat.getSelectedRow(),69).toString());
            GCSM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),70).toString());
            GCSV.setText(tbObat.getValueAt(tbObat.getSelectedRow(),71).toString());
            TD.setText(tbObat.getValueAt(tbObat.getSelectedRow(),72).toString());
            Nadi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),73).toString());
            Suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),74).toString());
            RR.setText(tbObat.getValueAt(tbObat.getSelectedRow(),75).toString());
            SPO2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),76).toString());
            BB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),77).toString());
            TB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),78).toString());
            LingkarKepala.setText(tbObat.getValueAt(tbObat.getSelectedRow(),79).toString());
            Penglihatan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),80).toString());
            Penciuman.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),81).toString());
            Pendengaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),82).toString());
            Kognitif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),83).toString());
            AktivitasSehari.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),84).toString());
            Berjalan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),85).toString());
            BentukDada.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),86).toString());
            SuaraNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),87).toString());
            Obstruksi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),88).toString());
            JenisNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),89).toString());
            IramaNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),90).toString());
            Batuk.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),91).toString());
            Sekret.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),92).toString());
            RetraksiDada.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),93).toString());
            KetRetraksiDada.setText(tbObat.getValueAt(tbObat.getSelectedRow(),94).toString());
            CupingHidung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),95).toString());
            AlatBantuNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),96).toString());
            KetAlatBantuNapas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),97).toString());
            Ventilator.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),98).toString());
            WSD.setText(tbObat.getValueAt(tbObat.getSelectedRow(),99).toString());
            NadiKarotis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),100).toString());
            NadiPerifer.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),101).toString());
            NyeriDada.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),102).toString());
            IramaJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),103).toString());
            BunyiJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),104).toString());
            CRT.setText(tbObat.getValueAt(tbObat.getSelectedRow(),105).toString());
            Akral.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),106).toString());
            JVP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),107).toString());
            CVP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),108).toString());
            InterpretasiEKG.setText(tbObat.getValueAt(tbObat.getSelectedRow(),109).toString());
            RefleksFisiologis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),110).toString());
            RefleksPatologis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),111).toString());
            KeluhanPusing.setText(tbObat.getValueAt(tbObat.getSelectedRow(),112).toString());
            Pupil.setText(tbObat.getValueAt(tbObat.getSelectedRow(),113).toString());
            TandaPTIK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),114).toString());
            CurigaFrakturCervikal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),115).toString());
            TekananIntrakranial.setText(tbObat.getValueAt(tbObat.getSelectedRow(),116).toString());
            KebersihanGenital.setText(tbObat.getValueAt(tbObat.getSelectedRow(),117).toString());
            KeluhanKencing.setText(tbObat.getValueAt(tbObat.getSelectedRow(),118).toString());
            ProduksiUrin.setText(tbObat.getValueAt(tbObat.getSelectedRow(),119).toString());
            IntakeOral.setText(tbObat.getValueAt(tbObat.getSelectedRow(),120).toString());
            IntakeParenteral.setText(tbObat.getValueAt(tbObat.getSelectedRow(),121).toString());
            Kateter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),122).toString());
            MukosaMulut.setText(tbObat.getValueAt(tbObat.getSelectedRow(),123).toString());
            Tenggorokan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),124).toString());
            Abdomen.setText(tbObat.getValueAt(tbObat.getSelectedRow(),125).toString());
            NyeriTekan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),126).toString());
            LukaOperasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),127).toString());
            JejasAbdomen.setText(tbObat.getValueAt(tbObat.getSelectedRow(),128).toString());
            Peristaltik.setText(tbObat.getValueAt(tbObat.getSelectedRow(),129).toString());
            BAB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),130).toString());
            KonsistensiBAB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),131).toString());
            Diet.setText(tbObat.getValueAt(tbObat.getSelectedRow(),132).toString());
            PorsiMakan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),133).toString());
            PergerakanSendi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),134).toString());
            KekuatanOtot.setText(tbObat.getValueAt(tbObat.getSelectedRow(),135).toString());
            KelainanEkstremitas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),136).toString());
            KelainanTulangBelakang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),137).toString());
            Fraktur.setText(tbObat.getValueAt(tbObat.getSelectedRow(),138).toString());
            TraksiSpalkGips.setText(tbObat.getValueAt(tbObat.getSelectedRow(),139).toString());
            SindromKompartemen.setText(tbObat.getValueAt(tbObat.getSelectedRow(),140).toString());
            Kulit.setText(tbObat.getValueAt(tbObat.getSelectedRow(),141).toString());
            Dekubitus.setText(tbObat.getValueAt(tbObat.getSelectedRow(),142).toString());
            Luka.setText(tbObat.getValueAt(tbObat.getSelectedRow(),143).toString());
            Hipoglikemia.setText(tbObat.getValueAt(tbObat.getSelectedRow(),144).toString());
            Hiperglikemia.setText(tbObat.getValueAt(tbObat.getSelectedRow(),145).toString());
            StatusPsikologis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),146).toString());
            KetPsikologis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),147).toString());
            HubunganKeluarga.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),148).toString());
            TinggalDengan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),149).toString());
            KetTinggalDengan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),150).toString());
            KebutuhanSpiritual.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),151).toString());
            KetKebutuhanSpiritual.setText(tbObat.getValueAt(tbObat.getSelectedRow(),152).toString());
            NilaiKepercayaan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),153).toString());
            KetNilaiKepercayaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),154).toString());
            KendalaBiaya.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),155).toString());
            KetKendalaBiaya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),156).toString());
            PersonalHygiene.setText(tbObat.getValueAt(tbObat.getSelectedRow(),157).toString());
            KebutuhanTidur.setText(tbObat.getValueAt(tbObat.getSelectedRow(),158).toString());
            Laboratorium.setText(tbObat.getValueAt(tbObat.getSelectedRow(),159).toString());
            Radiologi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),160).toString());
            Bicara.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),161).toString());
            KetBicara.setText(tbObat.getValueAt(tbObat.getSelectedRow(),162).toString());
            BahasaAktif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),163).toString());
            Penerjemah.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),164).toString());
            KetPenerjemah.setText(tbObat.getValueAt(tbObat.getSelectedRow(),165).toString());
            BahasaIsyarat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),166).toString());
            HambatanBahasa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),167).toString());
            HambatanCemas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),168).toString());
            HambatanKognitif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),169).toString());
            HambatanPendengaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),170).toString());
            HambatanPenglihatan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),171).toString());
            HambatanEmosi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),172).toString());
            HambatanHilangMemori.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),173).toString());
            HambatanMotivasiBuruk.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),174).toString());
            HambatanKesulitanBicara.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),175).toString());
            HambatanKeterbatasanFisik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),176).toString());
            HambatanButaHuruf.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),177).toString());
            HambatanBudaya.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),178).toString());
            KetHambatan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),179).toString());
            BelajarMenulis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),180).toString());
            BelajarDiskusi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),181).toString());
            BelajarMendengar.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),182).toString());
            BelajarDemonstrasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),183).toString());
            BelajarMembaca.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),184).toString());
            BelajarAudioVisual.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),185).toString());
            PendidikanPJ.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),186).toString());
            KetPendidikanPJ.setText(tbObat.getValueAt(tbObat.getSelectedRow(),187).toString());
            InfoProsesPenyakit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),188).toString());
            InfoTerapiObat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),189).toString());
            KetInfoLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),190).toString());
            SkalaMorse1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),192).toString());
            NilaiMorse1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),193).toString());
            SkalaMorse2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),194).toString());
            NilaiMorse2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),195).toString());
            SkalaMorse3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),196).toString());
            NilaiMorse3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),197).toString());
            SkalaMorse4.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),198).toString());
            NilaiMorse4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),199).toString());
            SkalaMorse5.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),200).toString());
            NilaiMorse5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),201).toString());
            SkalaMorse6.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),202).toString());
            NilaiMorse6.setText(tbObat.getValueAt(tbObat.getSelectedRow(),203).toString());
            TotalMorse.setText(tbObat.getValueAt(tbObat.getSelectedRow(),204).toString());
            if(tbObat.getValueAt(tbObat.getSelectedRow(),191).toString().equals("Geriatri")){
                TabSkriningGizi.setSelectedIndex(1);
                SkalaMNA1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),212).toString());
                NilaiMNA1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),213).toString());
                SkalaMNA2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),214).toString());
                NilaiMNA2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),215).toString());
                SkalaMNA3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),216).toString());
                NilaiMNA3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),217).toString());
                SkalaMNA4.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),218).toString());
                NilaiMNA4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),219).toString());
                SkalaMNA5.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),220).toString());
                NilaiMNA5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),221).toString());
                SkalaMNA6.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),222).toString());
                NilaiMNA6.setText(tbObat.getValueAt(tbObat.getSelectedRow(),223).toString());
                TotalMNA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),224).toString());
                DiagnosisKhususMNA.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),210).toString());
                KetDiagnosisKhususMNA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),211).toString());
                SkalaMST1.setSelectedIndex(0);
                SkalaMST2.setSelectedIndex(0);
                DiagnosisKhusus.setSelectedIndex(0);
                KetDiagnosisKhusus.setText("");
            }else{
                TabSkriningGizi.setSelectedIndex(0);
                SkalaMST1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),205).toString());
                NilaiMST1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),206).toString());
                SkalaMST2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),207).toString());
                NilaiMST2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),208).toString());
                TotalMST.setText(tbObat.getValueAt(tbObat.getSelectedRow(),209).toString());
                DiagnosisKhusus.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),210).toString());
                KetDiagnosisKhusus.setText(tbObat.getValueAt(tbObat.getSelectedRow(),211).toString());
                SkalaMNA1.setSelectedIndex(0);
                SkalaMNA2.setSelectedIndex(0);
                SkalaMNA3.setSelectedIndex(0);
                SkalaMNA4.setSelectedIndex(0);
                SkalaMNA5.setSelectedIndex(0);
                SkalaMNA6.setSelectedIndex(0);
                DiagnosisKhususMNA.setSelectedIndex(0);
                KetDiagnosisKhususMNA.setText("");
            }
            DiberitahukanGizi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),225).toString());
            JamDiberitahukanGizi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),226).toString());
            DibacaAhliGizi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),227).toString());
            JamDibacaAhliGizi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),228).toString());
            KeluhanNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),229).toString());
            AlatUkurNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),230).toString());
            SkalaNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),231).toString());
            KategoriNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),232).toString());
            LokasiNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),233).toString());
            NyeriBerpindah.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),234).toString());
            LamaNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),235).toString());
            FrekuensiNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),236).toString());
            DurasiNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),237).toString());
            RasaNyeriTajam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),238).toString());
            RasaNyeriTumpul.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),239).toString());
            RasaNyeriDitarik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),240).toString());
            RasaNyeriDitusuk.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),241).toString());
            RasaNyeriDipukul.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),242).toString());
            RasaNyeriDibakar.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),243).toString());
            RasaNyeriBerdenyut.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),244).toString());
            RasaNyeriDitikam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),245).toString());
            RasaNyeriKram.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),246).toString());
            PeringanNyeriKompres.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),247).toString());
            PeringanNyeriAktivitas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),248).toString());
            PeringanNyeriMinumObat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),249).toString());
            PeringanNyeriPosisi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),250).toString());
            KetPeringanNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),251).toString());
            Rencana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),252).toString());
            Valid.tabelKosong(tabModeMasalah);
            Valid.tabelKosong(tabModeRencana);
            for (i = 0; i < tbMasalahDetailMasalah.getRowCount(); i++) {
                tabModeMasalah.addRow(new Object[]{
                    true,tbMasalahDetailMasalah.getValueAt(i,0).toString(),tbMasalahDetailMasalah.getValueAt(i,1).toString()
                });
            }
            for (i = 0; i < tbRencanaDetail.getRowCount(); i++) {
                tabModeRencana.addRow(new Object[]{
                    true,tbRencanaDetail.getValueAt(i,0).toString(),tbRencanaDetail.getValueAt(i,1).toString()
                });
            }
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            TanggalRegistrasi.setText("");
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.agama,pasien.pekerjaan,bahasa_pasien.nama_bahasa,penjab.png_jawab,"+
                "reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.umurdaftar,reg_periksa.sttsumur,alergi_pasien.alergi,dpjp_ranap.kd_dokter,dokter.nm_dokter "+
                "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj left join alergi_pasien on alergi_pasien.no_rkm_medis=pasien.no_rkm_medis "+
                "left join dpjp_ranap on dpjp_ranap.no_rawat=reg_periksa.no_rawat left join dokter on dpjp_ranap.kd_dokter=dokter.kd_dokter "+
                "where reg_periksa.no_rawat=?"
            );
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    Jk.setText(rs.getString("jk").replaceAll("L","Laki-Laki").replaceAll("P","Perempuan"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    Agama.setText(rs.getString("agama"));
                    Pekerjaan.setText(rs.getString("pekerjaan"));
                    Bahasa.setText(rs.getString("nama_bahasa"));
                    CaraBayar.setText(rs.getString("png_jawab"));
                    Alergi.setText(rs.getString("alergi")==null?"":rs.getString("alergi"));
                    if(rs.getString("kd_dokter")!=null){
                        KdDokter.setText(rs.getString("kd_dokter"));
                        NmDokter.setText(rs.getString("nm_dokter"));
                    }else{
                        KdDokter.setText("");
                        NmDokter.setText("");
                    }
                    if(rs.getString("sttsumur").equals("Th")&&(rs.getInt("umurdaftar")>=60)){
                        TabSkriningGizi.setSelectedIndex(1);
                    }else{
                        TabSkriningGizi.setSelectedIndex(0);
                    }
                    if((!rs.getString("sttsumur").equals("Th"))||(rs.getInt("umurdaftar")<18)){
                        JOptionPane.showMessageDialog(null,"Pasien berumur di bawah 18 tahun, gunakan Pengkajian Awal Keperawatan Intensif Anak/Neonatus...!!!");
                    }
                    TanggalRegistrasi.setText(rs.getString("tgl_registrasi")+" "+rs.getString("jam_reg"));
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }

    public void setNoRm(String norwt, Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);
        isRawat();
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_awal_keperawatan_intensif_dewasa());
        BtnHapus.setEnabled(akses.getpenilaian_awal_keperawatan_intensif_dewasa());
        BtnEdit.setEnabled(akses.getpenilaian_awal_keperawatan_intensif_dewasa());
        BtnTambahMasalah.setEnabled(akses.getmaster_masalah_keperawatan_intensif());
        BtnTambahRencana.setEnabled(akses.getmaster_rencana_keperawatan_intensif());
        if(akses.getjml2()>=1){
            KdPetugas.setEditable(false);
            BtnPetugas.setEnabled(false);
            KdPetugas.setText(akses.getkode());
            NmPetugas.setText(Sequel.CariPetugas(KdPetugas.getText()));
            if(NmPetugas.getText().equals("")){
                KdPetugas.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        }

        if(TANGGALMUNDUR.equals("no")){
            if(!akses.getkode().equals("Admin Utama")){
                TglAsuhan.setEditable(false);
                TglAsuhan.setEnabled(false);
            }
        }
    }

    public void setTampil(){
        TabRawat.setSelectedIndex(1);
    }

    private void tampilMasalah() {
        try{
            Valid.tabelKosong(tabModeMasalah);
            file=new File("./cache/masalahkeperawatanintensif.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select master_masalah_keperawatan_intensif.kode_masalah,master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif order by master_masalah_keperawatan_intensif.kode_masalah");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    tabModeMasalah.addRow(new Object[]{false,rs.getString(1),rs.getString(2)});
                    iyembuilder.append("{\"KodeMasalah\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaMasalah\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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

            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
                fileWriter.write("{\"masalahkeperawatanintensif\":["+iyembuilder+"]}");
                fileWriter.flush();
            }

            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void tampilMasalah2() {
        try{
            jml=0;
            for(i=0;i<tbMasalahKeperawatan.getRowCount();i++){
                if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            pilih=new boolean[jml];
            kode=new String[jml];
            masalah=new String[jml];

            index=0;
            for(i=0;i<tbMasalahKeperawatan.getRowCount();i++){
                if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                    pilih[index]=true;
                    kode[index]=tbMasalahKeperawatan.getValueAt(i,1).toString();
                    masalah[index]=tbMasalahKeperawatan.getValueAt(i,2).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabModeMasalah);

            for(i=0;i<jml;i++){
                tabModeMasalah.addRow(new Object[] {
                    pilih[i],kode[i],masalah[i]
                });
            }

            pilih=null;
            kode=null;
            masalah=null;

            myObj = new FileReader("./cache/masalahkeperawatanintensif.iyem");
            root = mapper.readTree(myObj);
            response = root.path("masalahkeperawatanintensif");
            if(response.isArray()){
                for(JsonNode list:response){
                    if(list.path("KodeMasalah").asText().toLowerCase().contains(TCariMasalah.getText().toLowerCase())||list.path("NamaMasalah").asText().toLowerCase().contains(TCariMasalah.getText().toLowerCase())){
                        tabModeMasalah.addRow(new Object[]{
                            false,list.path("KodeMasalah").asText(),list.path("NamaMasalah").asText()
                        });
                    }
                }
            }
            myObj.close();
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            response = null;
            root = null;
        }
    }

    private void tampilRencana() {
        try{
            file=new File("./cache/rencanakeperawatanintensif.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select master_rencana_keperawatan_intensif.kode_masalah,master_rencana_keperawatan_intensif.kode_rencana,master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif order by master_rencana_keperawatan_intensif.kode_rencana");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"KodeMasalah\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KodeRencana\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaRencana\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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

            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
                fileWriter.write("{\"rencanakeperawatanintensif\":["+iyembuilder+"]}");
                fileWriter.flush();
            }

            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void tampilRencana2() {
        try{
            jml=0;
            for(i=0;i<tbRencanaKeperawatan.getRowCount();i++){
                if(tbRencanaKeperawatan.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            pilih=new boolean[jml];
            kode=new String[jml];
            masalah=new String[jml];

            index=0;
            for(i=0;i<tbRencanaKeperawatan.getRowCount();i++){
                if(tbRencanaKeperawatan.getValueAt(i,0).toString().equals("true")){
                    pilih[index]=true;
                    kode[index]=tbRencanaKeperawatan.getValueAt(i,1).toString();
                    masalah[index]=tbRencanaKeperawatan.getValueAt(i,2).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabModeRencana);

            for(i=0;i<jml;i++){
                tabModeRencana.addRow(new Object[] {
                    pilih[i],kode[i],masalah[i]
                });
            }

            pilih=null;
            kode=null;
            masalah=null;

            myObj = new FileReader("./cache/rencanakeperawatanintensif.iyem");
            root = mapper.readTree(myObj);
            response = root.path("rencanakeperawatanintensif");
            if(response.isArray()){
                for(i=0;i<tbMasalahKeperawatan.getRowCount();i++){
                    if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                        for(JsonNode list:response){
                            if(list.path("KodeMasalah").asText().equals(tbMasalahKeperawatan.getValueAt(i,1).toString())&&
                                    list.path("NamaRencana").asText().toLowerCase().contains(TCariRencana.getText().toLowerCase())){
                                tabModeRencana.addRow(new Object[]{
                                    false,list.path("KodeRencana").asText(),list.path("NamaRencana").asText()
                                });
                            }
                        }
                    }
                }
            }
            myObj.close();
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            response = null;
            root = null;
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(470,HEIGHT));
            FormMenu.setVisible(true);
            FormMasalahRencana.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormMenu.setVisible(false);
            FormMasalahRencana.setVisible(false);
            ChkAccor.setVisible(true);
        }
    }

    private void getMasalah() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRM1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            DetailRencana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),252).toString());
            try {
                Valid.tabelKosong(tabModeDetailMasalah);
                ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif.kode_masalah,master_masalah_keperawatan_intensif.nama_masalah from master_masalah_keperawatan_intensif "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa_masalah on penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah=master_masalah_keperawatan_intensif.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_masalah.kode_masalah");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeDetailMasalah.addRow(new Object[]{rs.getString(1),rs.getString(2)});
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
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }

            try {
                Valid.tabelKosong(tabModeDetailRencana);
                ps=koneksi.prepareStatement(
                        "select master_rencana_keperawatan_intensif.kode_rencana,master_rencana_keperawatan_intensif.rencana_keperawatan from master_rencana_keperawatan_intensif "+
                        "inner join penilaian_awal_keperawatan_intensif_dewasa_rencana on penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana=master_rencana_keperawatan_intensif.kode_rencana "+
                        "where penilaian_awal_keperawatan_intensif_dewasa_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_dewasa_rencana.kode_rencana");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeDetailRencana.addRow(new Object[]{rs.getString(1),rs.getString(2)});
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
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("penilaian_awal_keperawatan_intensif_dewasa","no_rawat=?","no_rawat=?,tanggal=?,nip=?,kd_dokter=?,cara_masuk=?,keterangan_cara_masuk=?,informasi=?,ket_informasi=?,diagnosis_medis=?,"+
                "kondisi_tiba=?,keterangan_kondisi_tiba=?,kasus_trauma=?,keterangan_kasus_trauma=?,rpd_diabetes=?,rpd_hepatitis=?,rpd_stroke=?,rpd_ginjal=?,rpd_hipertensi=?,rpd_tbc=?,rpd_jantung=?,rpd_keganasan=?,"+
                "rpd_lainnya=?,pernah_dirawat=?,dirawat_kapan=?,dirawat_dimana=?,dirawat_sakit_apa=?,riwayat_operasi=?,obat_saat_ini=?,komplementer_jamu_herbal=?,komplementer_akupunktur=?,komplementer_pijat_massage=?,"+
                "komplementer_lainnya=?,alergi=?,merokok=?,jumlah_rokok=?,alkohol=?,jumlah_alkohol=?,obat_tidur_narkoba=?,olahraga=?,rpk_asma=?,rpk_hipertensi=?,rpk_jantung=?,rpk_diabetes=?,rpk_lainnya=?,keluhan_utama=?,"+
                "lama_keluhan=?,mulai_timbul_keluhan=?,sifat_keluhan=?,penyerta_nyeri=?,penyerta_deformitas=?,penyerta_hilang_fungsi=?,penyerta_kekakuan_sendi=?,penyerta_bengkak_hematoma=?,penyerta_keterbatasan_gerak=?,"+
                "faktor_pencetus=?,keterangan_faktor_pencetus=?,perjalanan_penyakit=?,pengobatan_dilakukan=?,kesadaran=?,gcs_e=?,gcs_m=?,gcs_v=?,td=?,nadi=?,suhu=?,rr=?,spo2=?,bb=?,tb=?,lingkar_kepala=?,penglihatan=?,penciuman=?,"+
                "pendengaran=?,kognitif=?,aktivitas_sehari_hari=?,berjalan=?,bentuk_dada=?,suara_napas=?,obstruksi_jalan_napas=?,jenis_napas=?,irama_napas=?,batuk=?,sekret=?,retraksi_dada=?,keterangan_retraksi_dada=?,"+
                "pernapasan_cuping_hidung=?,alat_bantu_napas=?,keterangan_alat_bantu_napas=?,penggunaan_ventilator=?,wsd=?,nadi_karotis=?,nadi_perifer=?,nyeri_dada=?,irama_jantung=?,bunyi_jantung=?,crt=?,akral=?,"+
                "jvp=?,cvp=?,interpretasi_ekg=?,refleks_fisiologis=?,refleks_patologis=?,keluhan_pusing=?,pupil=?,tanda_ptik=?,curiga_fraktur_cervikal=?,tekanan_intrakranial=?,kebersihan_genital=?,keluhan_kencing=?,"+
                "produksi_urin=?,intake_oral=?,intake_parenteral=?,alat_bantu_kateter=?,mukosa_mulut=?,tenggorokan=?,abdomen=?,nyeri_tekan=?,luka_operasi=?,jejas_abdomen=?,peristaltik=?,bab=?,konsistensi_bab=?,diet=?,"+
                "porsi_makan=?,pergerakan_sendi=?,kekuatan_otot=?,kelainan_ekstremitas=?,kelainan_tulang_belakang=?,fraktur=?,traksi_spalk_gips=?,sindrom_kompartemen=?,kulit=?,dekubitus=?,luka=?,hipoglikemia=?,"+
                "hiperglikemia=?,status_psikologis=?,keterangan_psikologis=?,hubungan_keluarga=?,tinggal_dengan=?,keterangan_tinggal_dengan=?,kebutuhan_spiritual=?,keterangan_kebutuhan_spiritual=?,nilai_kepercayaan=?,"+
                "keterangan_nilai_kepercayaan=?,kendala_biaya=?,keterangan_kendala_biaya=?,personal_hygiene=?,kebutuhan_tidur=?,laboratorium=?,radiologi=?,bicara=?,keterangan_bicara=?,bahasa_aktif_pasif=?,"+
                "perlu_penerjemah=?,bahasa_penerjemah=?,bahasa_isyarat=?,hambatan_bahasa=?,hambatan_cemas=?,hambatan_kognitif=?,hambatan_pendengaran=?,hambatan_penglihatan=?,hambatan_emosi=?,hambatan_hilang_memori=?,"+
                "hambatan_motivasi_buruk=?,hambatan_kesulitan_bicara=?,hambatan_keterbatasan_fisik=?,hambatan_buta_huruf=?,hambatan_budaya_spiritual_agama=?,hambatan_lainnya=?,belajar_menulis=?,belajar_diskusi=?,"+
                "belajar_mendengar=?,belajar_demonstrasi=?,belajar_membaca=?,belajar_audio_visual=?,pendidikan_pj=?,keterangan_pendidikan_pj=?,info_proses_penyakit=?,info_terapi_obat=?,info_lainnya=?,kategori_pasien=?,"+
                "morse_skala1=?,morse_nilai1=?,morse_skala2=?,morse_nilai2=?,morse_skala3=?,morse_nilai3=?,morse_skala4=?,morse_nilai4=?,morse_skala5=?,morse_nilai5=?,morse_skala6=?,morse_nilai6=?,morse_total=?,"+
                "diberitahukan_ke_gizi=?,jam_diberitahukan_ke_gizi=?,dibaca_ahli_gizi=?,jam_dibaca_ahli_gizi=?,keluhan_nyeri=?,alat_ukur_nyeri=?,skala_nyeri=?,kategori_nyeri=?,lokasi_nyeri=?,nyeri_berpindah=?,"+
                "lama_nyeri=?,frekuensi_nyeri=?,durasi_nyeri=?,rasa_nyeri_tajam=?,rasa_nyeri_tumpul=?,rasa_nyeri_ditarik=?,rasa_nyeri_ditusuk=?,rasa_nyeri_dipukul=?,rasa_nyeri_dibakar=?,rasa_nyeri_berdenyut=?,"+
                "rasa_nyeri_ditikam=?,rasa_nyeri_kram=?,peringan_nyeri_kompres=?,peringan_nyeri_aktivitas=?,peringan_nyeri_minum_obat=?,peringan_nyeri_berubah_posisi=?,peringan_nyeri_lainnya=?,rencana=?",224,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdPetugas.getText(),KdDokter.getText(),CaraMasuk.getSelectedItem().toString(),KetCaraMasuk.getText(),Informasi.getSelectedItem().toString(),KetAnamnesis.getText(),
                DiagnosisMedis.getText(),KondisiTiba.getSelectedItem().toString(),KetKondisiTiba.getText(),KasusTrauma.getSelectedItem().toString(),KetKasusTrauma.getText(),RpdDiabetes.getSelectedItem().toString(),RpdHepatitis.getSelectedItem().toString(),RpdStroke.getSelectedItem().toString(),
                RpdGinjal.getSelectedItem().toString(),RpdHipertensi.getSelectedItem().toString(),RpdTBC.getSelectedItem().toString(),RpdJantung.getSelectedItem().toString(),RpdKeganasan.getSelectedItem().toString(),RpdLainnya.getText(),PernahDirawat.getSelectedItem().toString(),
                DirawatKapan.getText(),DirawatDimana.getText(),DirawatSakit.getText(),RiwayatOperasi.getText(),ObatSaatIni.getText(),KomplementerJamu.getSelectedItem().toString(),KomplementerAkupunktur.getSelectedItem().toString(),KomplementerPijat.getSelectedItem().toString(),
                KomplementerLainnya.getText(),Alergi.getText(),Merokok.getSelectedItem().toString(),JumlahRokok.getText(),Alkohol.getSelectedItem().toString(),JumlahAlkohol.getText(),ObatTidur.getSelectedItem().toString(),Olahraga.getSelectedItem().toString(),RpkAsma.getSelectedItem().toString(),
                RpkHipertensi.getSelectedItem().toString(),RpkJantung.getSelectedItem().toString(),RpkDiabetes.getSelectedItem().toString(),RpkLainnya.getText(),KeluhanUtama.getText(),LamaKeluhan.getText(),MulaiKeluhan.getText(),SifatKeluhan.getText(),PenyertaNyeri.getSelectedItem().toString(),
                PenyertaDeformitas.getSelectedItem().toString(),PenyertaHilangFungsi.getSelectedItem().toString(),PenyertaKekakuanSendi.getSelectedItem().toString(),PenyertaBengkak.getSelectedItem().toString(),PenyertaKeterbatasanGerak.getSelectedItem().toString(),
                FaktorPencetus.getSelectedItem().toString(),KetFaktorPencetus.getText(),PerjalananPenyakit.getSelectedItem().toString(),PengobatanDilakukan.getText(),Kesadaran.getSelectedItem().toString(),GCSE.getText(),GCSM.getText(),GCSV.getText(),TD.getText(),Nadi.getText(),Suhu.getText(),
                RR.getText(),SPO2.getText(),BB.getText(),TB.getText(),LingkarKepala.getText(),Penglihatan.getSelectedItem().toString(),Penciuman.getSelectedItem().toString(),Pendengaran.getSelectedItem().toString(),Kognitif.getSelectedItem().toString(),AktivitasSehari.getSelectedItem().toString(),
                Berjalan.getSelectedItem().toString(),BentukDada.getSelectedItem().toString(),SuaraNapas.getSelectedItem().toString(),Obstruksi.getSelectedItem().toString(),JenisNapas.getSelectedItem().toString(),IramaNapas.getSelectedItem().toString(),Batuk.getSelectedItem().toString(),
                Sekret.getSelectedItem().toString(),RetraksiDada.getSelectedItem().toString(),KetRetraksiDada.getText(),CupingHidung.getSelectedItem().toString(),AlatBantuNapas.getSelectedItem().toString(),KetAlatBantuNapas.getText(),Ventilator.getSelectedItem().toString(),WSD.getText(),
                NadiKarotis.getSelectedItem().toString(),NadiPerifer.getSelectedItem().toString(),NyeriDada.getSelectedItem().toString(),IramaJantung.getSelectedItem().toString(),BunyiJantung.getSelectedItem().toString(),CRT.getText(),Akral.getSelectedItem().toString(),JVP.getText(),
                CVP.getText(),InterpretasiEKG.getText(),RefleksFisiologis.getText(),RefleksPatologis.getText(),KeluhanPusing.getText(),Pupil.getText(),TandaPTIK.getText(),CurigaFrakturCervikal.getText(),TekananIntrakranial.getText(),KebersihanGenital.getText(),KeluhanKencing.getText(),
                ProduksiUrin.getText(),IntakeOral.getText(),IntakeParenteral.getText(),Kateter.getText(),MukosaMulut.getText(),Tenggorokan.getText(),Abdomen.getText(),NyeriTekan.getText(),LukaOperasi.getText(),JejasAbdomen.getText(),Peristaltik.getText(),BAB.getText(),KonsistensiBAB.getText(),
                Diet.getText(),PorsiMakan.getText(),PergerakanSendi.getText(),KekuatanOtot.getText(),KelainanEkstremitas.getText(),KelainanTulangBelakang.getText(),Fraktur.getText(),TraksiSpalkGips.getText(),SindromKompartemen.getText(),Kulit.getText(),Dekubitus.getText(),Luka.getText(),
                Hipoglikemia.getText(),Hiperglikemia.getText(),StatusPsikologis.getSelectedItem().toString(),KetPsikologis.getText(),HubunganKeluarga.getSelectedItem().toString(),TinggalDengan.getSelectedItem().toString(),KetTinggalDengan.getText(),KebutuhanSpiritual.getSelectedItem().toString(),
                KetKebutuhanSpiritual.getText(),NilaiKepercayaan.getSelectedItem().toString(),KetNilaiKepercayaan.getText(),KendalaBiaya.getSelectedItem().toString(),KetKendalaBiaya.getText(),PersonalHygiene.getText(),KebutuhanTidur.getText(),Laboratorium.getText(),
                Radiologi.getText(),Bicara.getSelectedItem().toString(),KetBicara.getText(),BahasaAktif.getSelectedItem().toString(),Penerjemah.getSelectedItem().toString(),KetPenerjemah.getText(),BahasaIsyarat.getSelectedItem().toString(),HambatanBahasa.getSelectedItem().toString(),
                HambatanCemas.getSelectedItem().toString(),HambatanKognitif.getSelectedItem().toString(),HambatanPendengaran.getSelectedItem().toString(),HambatanPenglihatan.getSelectedItem().toString(),HambatanEmosi.getSelectedItem().toString(),HambatanHilangMemori.getSelectedItem().toString(),
                HambatanMotivasiBuruk.getSelectedItem().toString(),HambatanKesulitanBicara.getSelectedItem().toString(),HambatanKeterbatasanFisik.getSelectedItem().toString(),HambatanButaHuruf.getSelectedItem().toString(),HambatanBudaya.getSelectedItem().toString(),KetHambatan.getText(),
                BelajarMenulis.getSelectedItem().toString(),BelajarDiskusi.getSelectedItem().toString(),BelajarMendengar.getSelectedItem().toString(),BelajarDemonstrasi.getSelectedItem().toString(),BelajarMembaca.getSelectedItem().toString(),BelajarAudioVisual.getSelectedItem().toString(),
                PendidikanPJ.getSelectedItem().toString(),KetPendidikanPJ.getText(),InfoProsesPenyakit.getSelectedItem().toString(),InfoTerapiObat.getSelectedItem().toString(),KetInfoLainnya.getText(),(TabSkriningGizi.getSelectedIndex()==0?"Dewasa":"Geriatri"),SkalaMorse1.getSelectedItem().toString(),
                NilaiMorse1.getText(),SkalaMorse2.getSelectedItem().toString(),NilaiMorse2.getText(),SkalaMorse3.getSelectedItem().toString(),NilaiMorse3.getText(),SkalaMorse4.getSelectedItem().toString(),NilaiMorse4.getText(),SkalaMorse5.getSelectedItem().toString(),
                NilaiMorse5.getText(),SkalaMorse6.getSelectedItem().toString(),NilaiMorse6.getText(),TotalMorse.getText(),DiberitahukanGizi.getSelectedItem().toString(),JamDiberitahukanGizi.getText(),DibacaAhliGizi.getSelectedItem().toString(),JamDibacaAhliGizi.getText(),
                KeluhanNyeri.getSelectedItem().toString(),AlatUkurNyeri.getSelectedItem().toString(),SkalaNyeri.getText(),KategoriNyeri.getSelectedItem().toString(),LokasiNyeri.getText(),NyeriBerpindah.getSelectedItem().toString(),LamaNyeri.getSelectedItem().toString(),
                FrekuensiNyeri.getSelectedItem().toString(),DurasiNyeri.getSelectedItem().toString(),RasaNyeriTajam.getSelectedItem().toString(),RasaNyeriTumpul.getSelectedItem().toString(),RasaNyeriDitarik.getSelectedItem().toString(),RasaNyeriDitusuk.getSelectedItem().toString(),
                RasaNyeriDipukul.getSelectedItem().toString(),RasaNyeriDibakar.getSelectedItem().toString(),RasaNyeriBerdenyut.getSelectedItem().toString(),RasaNyeriDitikam.getSelectedItem().toString(),RasaNyeriKram.getSelectedItem().toString(),PeringanNyeriKompres.getSelectedItem().toString(),
                PeringanNyeriAktivitas.getSelectedItem().toString(),PeringanNyeriMinumObat.getSelectedItem().toString(),PeringanNyeriPosisi.getSelectedItem().toString(),KetPeringanNyeri.getText(),Rencana.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            if(TabSkriningGizi.getSelectedIndex()==0){
                Sequel.menyimpan2("penilaian_awal_keperawatan_intensif_dewasa_mst","?,?,?,?,?,?,?,?",8,new String[]{
                    TNoRw.getText(),SkalaMST1.getSelectedItem().toString(),NilaiMST1.getText(),SkalaMST2.getSelectedItem().toString(),NilaiMST2.getText(),TotalMST.getText(),DiagnosisKhusus.getSelectedItem().toString(),KetDiagnosisKhusus.getText()
                },"no_rawat=?","mst_skala1=?,mst_nilai1=?,mst_skala2=?,mst_nilai2=?,mst_total=?,diagnosis_khusus_gizi=?,keterangan_diagnosis_khusus_gizi=?",8,new String[]{
                    SkalaMST1.getSelectedItem().toString(),NilaiMST1.getText(),SkalaMST2.getSelectedItem().toString(),NilaiMST2.getText(),TotalMST.getText(),DiagnosisKhusus.getSelectedItem().toString(),KetDiagnosisKhusus.getText(),TNoRw.getText()
                });
                Sequel.queryu2("delete from penilaian_awal_keperawatan_intensif_dewasa_mna where no_rawat=?",1,new String[]{TNoRw.getText()});
            }else{
                Sequel.menyimpan2("penilaian_awal_keperawatan_intensif_dewasa_mna","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?",16,new String[]{
                    TNoRw.getText(),SkalaMNA1.getSelectedItem().toString(),NilaiMNA1.getText(),SkalaMNA2.getSelectedItem().toString(),NilaiMNA2.getText(),SkalaMNA3.getSelectedItem().toString(),NilaiMNA3.getText(),SkalaMNA4.getSelectedItem().toString(),
                    NilaiMNA4.getText(),SkalaMNA5.getSelectedItem().toString(),NilaiMNA5.getText(),SkalaMNA6.getSelectedItem().toString(),NilaiMNA6.getText(),TotalMNA.getText(),DiagnosisKhususMNA.getSelectedItem().toString(),KetDiagnosisKhususMNA.getText()
                },"no_rawat=?","mna_skala1=?,mna_nilai1=?,mna_skala2=?,mna_nilai2=?,mna_skala3=?,mna_nilai3=?,mna_skala4=?,mna_nilai4=?,mna_skala5=?,mna_nilai5=?,mna_skala6=?,mna_nilai6=?,mna_total=?,diagnosis_khusus_gizi=?,keterangan_diagnosis_khusus_gizi=?",16,new String[]{
                    SkalaMNA1.getSelectedItem().toString(),NilaiMNA1.getText(),SkalaMNA2.getSelectedItem().toString(),NilaiMNA2.getText(),SkalaMNA3.getSelectedItem().toString(),NilaiMNA3.getText(),SkalaMNA4.getSelectedItem().toString(),NilaiMNA4.getText(),
                    SkalaMNA5.getSelectedItem().toString(),NilaiMNA5.getText(),SkalaMNA6.getSelectedItem().toString(),NilaiMNA6.getText(),TotalMNA.getText(),DiagnosisKhususMNA.getSelectedItem().toString(),KetDiagnosisKhususMNA.getText(),TNoRw.getText()
                });
                Sequel.queryu2("delete from penilaian_awal_keperawatan_intensif_dewasa_mst where no_rawat=?",1,new String[]{TNoRw.getText()});
            }
            if(!Alergi.getText().equals("")){
                Sequel.menyimpan2("alergi_pasien","?,?",2,new String[]{TNoRM.getText(),Alergi.getText()},"no_rkm_medis=?","alergi=?",2,new String[]{Alergi.getText(),TNoRM.getText()});
            }
            tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
            tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
            tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
            tbObat.setValueAt(TglLahir.getText(),tbObat.getSelectedRow(),3);
            tbObat.setValueAt(Jk.getText(),tbObat.getSelectedRow(),4);
            tbObat.setValueAt(Agama.getText(),tbObat.getSelectedRow(),5);
            tbObat.setValueAt(Bahasa.getText(),tbObat.getSelectedRow(),6);
            tbObat.setValueAt(Pekerjaan.getText(),tbObat.getSelectedRow(),7);
            tbObat.setValueAt(CaraBayar.getText(),tbObat.getSelectedRow(),8);
            tbObat.setValueAt(Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),tbObat.getSelectedRow(),9);
            tbObat.setValueAt(KdPetugas.getText(),tbObat.getSelectedRow(),10);
            tbObat.setValueAt(NmPetugas.getText(),tbObat.getSelectedRow(),11);
            tbObat.setValueAt(KdDokter.getText(),tbObat.getSelectedRow(),12);
            tbObat.setValueAt(NmDokter.getText(),tbObat.getSelectedRow(),13);
            tbObat.setValueAt(CaraMasuk.getSelectedItem().toString(),tbObat.getSelectedRow(),14);
            tbObat.setValueAt(KetCaraMasuk.getText(),tbObat.getSelectedRow(),15);
            tbObat.setValueAt(Informasi.getSelectedItem().toString(),tbObat.getSelectedRow(),16);
            tbObat.setValueAt(KetAnamnesis.getText(),tbObat.getSelectedRow(),17);
            tbObat.setValueAt(DiagnosisMedis.getText(),tbObat.getSelectedRow(),18);
            tbObat.setValueAt(KondisiTiba.getSelectedItem().toString(),tbObat.getSelectedRow(),19);
            tbObat.setValueAt(KetKondisiTiba.getText(),tbObat.getSelectedRow(),20);
            tbObat.setValueAt(KasusTrauma.getSelectedItem().toString(),tbObat.getSelectedRow(),21);
            tbObat.setValueAt(KetKasusTrauma.getText(),tbObat.getSelectedRow(),22);
            tbObat.setValueAt(RpdDiabetes.getSelectedItem().toString(),tbObat.getSelectedRow(),23);
            tbObat.setValueAt(RpdHepatitis.getSelectedItem().toString(),tbObat.getSelectedRow(),24);
            tbObat.setValueAt(RpdStroke.getSelectedItem().toString(),tbObat.getSelectedRow(),25);
            tbObat.setValueAt(RpdGinjal.getSelectedItem().toString(),tbObat.getSelectedRow(),26);
            tbObat.setValueAt(RpdHipertensi.getSelectedItem().toString(),tbObat.getSelectedRow(),27);
            tbObat.setValueAt(RpdTBC.getSelectedItem().toString(),tbObat.getSelectedRow(),28);
            tbObat.setValueAt(RpdJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),29);
            tbObat.setValueAt(RpdKeganasan.getSelectedItem().toString(),tbObat.getSelectedRow(),30);
            tbObat.setValueAt(RpdLainnya.getText(),tbObat.getSelectedRow(),31);
            tbObat.setValueAt(PernahDirawat.getSelectedItem().toString(),tbObat.getSelectedRow(),32);
            tbObat.setValueAt(DirawatKapan.getText(),tbObat.getSelectedRow(),33);
            tbObat.setValueAt(DirawatDimana.getText(),tbObat.getSelectedRow(),34);
            tbObat.setValueAt(DirawatSakit.getText(),tbObat.getSelectedRow(),35);
            tbObat.setValueAt(RiwayatOperasi.getText(),tbObat.getSelectedRow(),36);
            tbObat.setValueAt(ObatSaatIni.getText(),tbObat.getSelectedRow(),37);
            tbObat.setValueAt(KomplementerJamu.getSelectedItem().toString(),tbObat.getSelectedRow(),38);
            tbObat.setValueAt(KomplementerAkupunktur.getSelectedItem().toString(),tbObat.getSelectedRow(),39);
            tbObat.setValueAt(KomplementerPijat.getSelectedItem().toString(),tbObat.getSelectedRow(),40);
            tbObat.setValueAt(KomplementerLainnya.getText(),tbObat.getSelectedRow(),41);
            tbObat.setValueAt(Alergi.getText(),tbObat.getSelectedRow(),42);
            tbObat.setValueAt(Merokok.getSelectedItem().toString(),tbObat.getSelectedRow(),43);
            tbObat.setValueAt(JumlahRokok.getText(),tbObat.getSelectedRow(),44);
            tbObat.setValueAt(Alkohol.getSelectedItem().toString(),tbObat.getSelectedRow(),45);
            tbObat.setValueAt(JumlahAlkohol.getText(),tbObat.getSelectedRow(),46);
            tbObat.setValueAt(ObatTidur.getSelectedItem().toString(),tbObat.getSelectedRow(),47);
            tbObat.setValueAt(Olahraga.getSelectedItem().toString(),tbObat.getSelectedRow(),48);
            tbObat.setValueAt(RpkAsma.getSelectedItem().toString(),tbObat.getSelectedRow(),49);
            tbObat.setValueAt(RpkHipertensi.getSelectedItem().toString(),tbObat.getSelectedRow(),50);
            tbObat.setValueAt(RpkJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),51);
            tbObat.setValueAt(RpkDiabetes.getSelectedItem().toString(),tbObat.getSelectedRow(),52);
            tbObat.setValueAt(RpkLainnya.getText(),tbObat.getSelectedRow(),53);
            tbObat.setValueAt(KeluhanUtama.getText(),tbObat.getSelectedRow(),54);
            tbObat.setValueAt(LamaKeluhan.getText(),tbObat.getSelectedRow(),55);
            tbObat.setValueAt(MulaiKeluhan.getText(),tbObat.getSelectedRow(),56);
            tbObat.setValueAt(SifatKeluhan.getText(),tbObat.getSelectedRow(),57);
            tbObat.setValueAt(PenyertaNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),58);
            tbObat.setValueAt(PenyertaDeformitas.getSelectedItem().toString(),tbObat.getSelectedRow(),59);
            tbObat.setValueAt(PenyertaHilangFungsi.getSelectedItem().toString(),tbObat.getSelectedRow(),60);
            tbObat.setValueAt(PenyertaKekakuanSendi.getSelectedItem().toString(),tbObat.getSelectedRow(),61);
            tbObat.setValueAt(PenyertaBengkak.getSelectedItem().toString(),tbObat.getSelectedRow(),62);
            tbObat.setValueAt(PenyertaKeterbatasanGerak.getSelectedItem().toString(),tbObat.getSelectedRow(),63);
            tbObat.setValueAt(FaktorPencetus.getSelectedItem().toString(),tbObat.getSelectedRow(),64);
            tbObat.setValueAt(KetFaktorPencetus.getText(),tbObat.getSelectedRow(),65);
            tbObat.setValueAt(PerjalananPenyakit.getSelectedItem().toString(),tbObat.getSelectedRow(),66);
            tbObat.setValueAt(PengobatanDilakukan.getText(),tbObat.getSelectedRow(),67);
            tbObat.setValueAt(Kesadaran.getSelectedItem().toString(),tbObat.getSelectedRow(),68);
            tbObat.setValueAt(GCSE.getText(),tbObat.getSelectedRow(),69);
            tbObat.setValueAt(GCSM.getText(),tbObat.getSelectedRow(),70);
            tbObat.setValueAt(GCSV.getText(),tbObat.getSelectedRow(),71);
            tbObat.setValueAt(TD.getText(),tbObat.getSelectedRow(),72);
            tbObat.setValueAt(Nadi.getText(),tbObat.getSelectedRow(),73);
            tbObat.setValueAt(Suhu.getText(),tbObat.getSelectedRow(),74);
            tbObat.setValueAt(RR.getText(),tbObat.getSelectedRow(),75);
            tbObat.setValueAt(SPO2.getText(),tbObat.getSelectedRow(),76);
            tbObat.setValueAt(BB.getText(),tbObat.getSelectedRow(),77);
            tbObat.setValueAt(TB.getText(),tbObat.getSelectedRow(),78);
            tbObat.setValueAt(LingkarKepala.getText(),tbObat.getSelectedRow(),79);
            tbObat.setValueAt(Penglihatan.getSelectedItem().toString(),tbObat.getSelectedRow(),80);
            tbObat.setValueAt(Penciuman.getSelectedItem().toString(),tbObat.getSelectedRow(),81);
            tbObat.setValueAt(Pendengaran.getSelectedItem().toString(),tbObat.getSelectedRow(),82);
            tbObat.setValueAt(Kognitif.getSelectedItem().toString(),tbObat.getSelectedRow(),83);
            tbObat.setValueAt(AktivitasSehari.getSelectedItem().toString(),tbObat.getSelectedRow(),84);
            tbObat.setValueAt(Berjalan.getSelectedItem().toString(),tbObat.getSelectedRow(),85);
            tbObat.setValueAt(BentukDada.getSelectedItem().toString(),tbObat.getSelectedRow(),86);
            tbObat.setValueAt(SuaraNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),87);
            tbObat.setValueAt(Obstruksi.getSelectedItem().toString(),tbObat.getSelectedRow(),88);
            tbObat.setValueAt(JenisNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),89);
            tbObat.setValueAt(IramaNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),90);
            tbObat.setValueAt(Batuk.getSelectedItem().toString(),tbObat.getSelectedRow(),91);
            tbObat.setValueAt(Sekret.getSelectedItem().toString(),tbObat.getSelectedRow(),92);
            tbObat.setValueAt(RetraksiDada.getSelectedItem().toString(),tbObat.getSelectedRow(),93);
            tbObat.setValueAt(KetRetraksiDada.getText(),tbObat.getSelectedRow(),94);
            tbObat.setValueAt(CupingHidung.getSelectedItem().toString(),tbObat.getSelectedRow(),95);
            tbObat.setValueAt(AlatBantuNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),96);
            tbObat.setValueAt(KetAlatBantuNapas.getText(),tbObat.getSelectedRow(),97);
            tbObat.setValueAt(Ventilator.getSelectedItem().toString(),tbObat.getSelectedRow(),98);
            tbObat.setValueAt(WSD.getText(),tbObat.getSelectedRow(),99);
            tbObat.setValueAt(NadiKarotis.getSelectedItem().toString(),tbObat.getSelectedRow(),100);
            tbObat.setValueAt(NadiPerifer.getSelectedItem().toString(),tbObat.getSelectedRow(),101);
            tbObat.setValueAt(NyeriDada.getSelectedItem().toString(),tbObat.getSelectedRow(),102);
            tbObat.setValueAt(IramaJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),103);
            tbObat.setValueAt(BunyiJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),104);
            tbObat.setValueAt(CRT.getText(),tbObat.getSelectedRow(),105);
            tbObat.setValueAt(Akral.getSelectedItem().toString(),tbObat.getSelectedRow(),106);
            tbObat.setValueAt(JVP.getText(),tbObat.getSelectedRow(),107);
            tbObat.setValueAt(CVP.getText(),tbObat.getSelectedRow(),108);
            tbObat.setValueAt(InterpretasiEKG.getText(),tbObat.getSelectedRow(),109);
            tbObat.setValueAt(RefleksFisiologis.getText(),tbObat.getSelectedRow(),110);
            tbObat.setValueAt(RefleksPatologis.getText(),tbObat.getSelectedRow(),111);
            tbObat.setValueAt(KeluhanPusing.getText(),tbObat.getSelectedRow(),112);
            tbObat.setValueAt(Pupil.getText(),tbObat.getSelectedRow(),113);
            tbObat.setValueAt(TandaPTIK.getText(),tbObat.getSelectedRow(),114);
            tbObat.setValueAt(CurigaFrakturCervikal.getText(),tbObat.getSelectedRow(),115);
            tbObat.setValueAt(TekananIntrakranial.getText(),tbObat.getSelectedRow(),116);
            tbObat.setValueAt(KebersihanGenital.getText(),tbObat.getSelectedRow(),117);
            tbObat.setValueAt(KeluhanKencing.getText(),tbObat.getSelectedRow(),118);
            tbObat.setValueAt(ProduksiUrin.getText(),tbObat.getSelectedRow(),119);
            tbObat.setValueAt(IntakeOral.getText(),tbObat.getSelectedRow(),120);
            tbObat.setValueAt(IntakeParenteral.getText(),tbObat.getSelectedRow(),121);
            tbObat.setValueAt(Kateter.getText(),tbObat.getSelectedRow(),122);
            tbObat.setValueAt(MukosaMulut.getText(),tbObat.getSelectedRow(),123);
            tbObat.setValueAt(Tenggorokan.getText(),tbObat.getSelectedRow(),124);
            tbObat.setValueAt(Abdomen.getText(),tbObat.getSelectedRow(),125);
            tbObat.setValueAt(NyeriTekan.getText(),tbObat.getSelectedRow(),126);
            tbObat.setValueAt(LukaOperasi.getText(),tbObat.getSelectedRow(),127);
            tbObat.setValueAt(JejasAbdomen.getText(),tbObat.getSelectedRow(),128);
            tbObat.setValueAt(Peristaltik.getText(),tbObat.getSelectedRow(),129);
            tbObat.setValueAt(BAB.getText(),tbObat.getSelectedRow(),130);
            tbObat.setValueAt(KonsistensiBAB.getText(),tbObat.getSelectedRow(),131);
            tbObat.setValueAt(Diet.getText(),tbObat.getSelectedRow(),132);
            tbObat.setValueAt(PorsiMakan.getText(),tbObat.getSelectedRow(),133);
            tbObat.setValueAt(PergerakanSendi.getText(),tbObat.getSelectedRow(),134);
            tbObat.setValueAt(KekuatanOtot.getText(),tbObat.getSelectedRow(),135);
            tbObat.setValueAt(KelainanEkstremitas.getText(),tbObat.getSelectedRow(),136);
            tbObat.setValueAt(KelainanTulangBelakang.getText(),tbObat.getSelectedRow(),137);
            tbObat.setValueAt(Fraktur.getText(),tbObat.getSelectedRow(),138);
            tbObat.setValueAt(TraksiSpalkGips.getText(),tbObat.getSelectedRow(),139);
            tbObat.setValueAt(SindromKompartemen.getText(),tbObat.getSelectedRow(),140);
            tbObat.setValueAt(Kulit.getText(),tbObat.getSelectedRow(),141);
            tbObat.setValueAt(Dekubitus.getText(),tbObat.getSelectedRow(),142);
            tbObat.setValueAt(Luka.getText(),tbObat.getSelectedRow(),143);
            tbObat.setValueAt(Hipoglikemia.getText(),tbObat.getSelectedRow(),144);
            tbObat.setValueAt(Hiperglikemia.getText(),tbObat.getSelectedRow(),145);
            tbObat.setValueAt(StatusPsikologis.getSelectedItem().toString(),tbObat.getSelectedRow(),146);
            tbObat.setValueAt(KetPsikologis.getText(),tbObat.getSelectedRow(),147);
            tbObat.setValueAt(HubunganKeluarga.getSelectedItem().toString(),tbObat.getSelectedRow(),148);
            tbObat.setValueAt(TinggalDengan.getSelectedItem().toString(),tbObat.getSelectedRow(),149);
            tbObat.setValueAt(KetTinggalDengan.getText(),tbObat.getSelectedRow(),150);
            tbObat.setValueAt(KebutuhanSpiritual.getSelectedItem().toString(),tbObat.getSelectedRow(),151);
            tbObat.setValueAt(KetKebutuhanSpiritual.getText(),tbObat.getSelectedRow(),152);
            tbObat.setValueAt(NilaiKepercayaan.getSelectedItem().toString(),tbObat.getSelectedRow(),153);
            tbObat.setValueAt(KetNilaiKepercayaan.getText(),tbObat.getSelectedRow(),154);
            tbObat.setValueAt(KendalaBiaya.getSelectedItem().toString(),tbObat.getSelectedRow(),155);
            tbObat.setValueAt(KetKendalaBiaya.getText(),tbObat.getSelectedRow(),156);
            tbObat.setValueAt(PersonalHygiene.getText(),tbObat.getSelectedRow(),157);
            tbObat.setValueAt(KebutuhanTidur.getText(),tbObat.getSelectedRow(),158);
            tbObat.setValueAt(Laboratorium.getText(),tbObat.getSelectedRow(),159);
            tbObat.setValueAt(Radiologi.getText(),tbObat.getSelectedRow(),160);
            tbObat.setValueAt(Bicara.getSelectedItem().toString(),tbObat.getSelectedRow(),161);
            tbObat.setValueAt(KetBicara.getText(),tbObat.getSelectedRow(),162);
            tbObat.setValueAt(BahasaAktif.getSelectedItem().toString(),tbObat.getSelectedRow(),163);
            tbObat.setValueAt(Penerjemah.getSelectedItem().toString(),tbObat.getSelectedRow(),164);
            tbObat.setValueAt(KetPenerjemah.getText(),tbObat.getSelectedRow(),165);
            tbObat.setValueAt(BahasaIsyarat.getSelectedItem().toString(),tbObat.getSelectedRow(),166);
            tbObat.setValueAt(HambatanBahasa.getSelectedItem().toString(),tbObat.getSelectedRow(),167);
            tbObat.setValueAt(HambatanCemas.getSelectedItem().toString(),tbObat.getSelectedRow(),168);
            tbObat.setValueAt(HambatanKognitif.getSelectedItem().toString(),tbObat.getSelectedRow(),169);
            tbObat.setValueAt(HambatanPendengaran.getSelectedItem().toString(),tbObat.getSelectedRow(),170);
            tbObat.setValueAt(HambatanPenglihatan.getSelectedItem().toString(),tbObat.getSelectedRow(),171);
            tbObat.setValueAt(HambatanEmosi.getSelectedItem().toString(),tbObat.getSelectedRow(),172);
            tbObat.setValueAt(HambatanHilangMemori.getSelectedItem().toString(),tbObat.getSelectedRow(),173);
            tbObat.setValueAt(HambatanMotivasiBuruk.getSelectedItem().toString(),tbObat.getSelectedRow(),174);
            tbObat.setValueAt(HambatanKesulitanBicara.getSelectedItem().toString(),tbObat.getSelectedRow(),175);
            tbObat.setValueAt(HambatanKeterbatasanFisik.getSelectedItem().toString(),tbObat.getSelectedRow(),176);
            tbObat.setValueAt(HambatanButaHuruf.getSelectedItem().toString(),tbObat.getSelectedRow(),177);
            tbObat.setValueAt(HambatanBudaya.getSelectedItem().toString(),tbObat.getSelectedRow(),178);
            tbObat.setValueAt(KetHambatan.getText(),tbObat.getSelectedRow(),179);
            tbObat.setValueAt(BelajarMenulis.getSelectedItem().toString(),tbObat.getSelectedRow(),180);
            tbObat.setValueAt(BelajarDiskusi.getSelectedItem().toString(),tbObat.getSelectedRow(),181);
            tbObat.setValueAt(BelajarMendengar.getSelectedItem().toString(),tbObat.getSelectedRow(),182);
            tbObat.setValueAt(BelajarDemonstrasi.getSelectedItem().toString(),tbObat.getSelectedRow(),183);
            tbObat.setValueAt(BelajarMembaca.getSelectedItem().toString(),tbObat.getSelectedRow(),184);
            tbObat.setValueAt(BelajarAudioVisual.getSelectedItem().toString(),tbObat.getSelectedRow(),185);
            tbObat.setValueAt(PendidikanPJ.getSelectedItem().toString(),tbObat.getSelectedRow(),186);
            tbObat.setValueAt(KetPendidikanPJ.getText(),tbObat.getSelectedRow(),187);
            tbObat.setValueAt(InfoProsesPenyakit.getSelectedItem().toString(),tbObat.getSelectedRow(),188);
            tbObat.setValueAt(InfoTerapiObat.getSelectedItem().toString(),tbObat.getSelectedRow(),189);
            tbObat.setValueAt(KetInfoLainnya.getText(),tbObat.getSelectedRow(),190);
            tbObat.setValueAt((TabSkriningGizi.getSelectedIndex()==0?"Dewasa":"Geriatri"),tbObat.getSelectedRow(),191);
            tbObat.setValueAt(SkalaMorse1.getSelectedItem().toString(),tbObat.getSelectedRow(),192);
            tbObat.setValueAt(NilaiMorse1.getText(),tbObat.getSelectedRow(),193);
            tbObat.setValueAt(SkalaMorse2.getSelectedItem().toString(),tbObat.getSelectedRow(),194);
            tbObat.setValueAt(NilaiMorse2.getText(),tbObat.getSelectedRow(),195);
            tbObat.setValueAt(SkalaMorse3.getSelectedItem().toString(),tbObat.getSelectedRow(),196);
            tbObat.setValueAt(NilaiMorse3.getText(),tbObat.getSelectedRow(),197);
            tbObat.setValueAt(SkalaMorse4.getSelectedItem().toString(),tbObat.getSelectedRow(),198);
            tbObat.setValueAt(NilaiMorse4.getText(),tbObat.getSelectedRow(),199);
            tbObat.setValueAt(SkalaMorse5.getSelectedItem().toString(),tbObat.getSelectedRow(),200);
            tbObat.setValueAt(NilaiMorse5.getText(),tbObat.getSelectedRow(),201);
            tbObat.setValueAt(SkalaMorse6.getSelectedItem().toString(),tbObat.getSelectedRow(),202);
            tbObat.setValueAt(NilaiMorse6.getText(),tbObat.getSelectedRow(),203);
            tbObat.setValueAt(TotalMorse.getText(),tbObat.getSelectedRow(),204);
            if(TabSkriningGizi.getSelectedIndex()==0){
                tbObat.setValueAt(SkalaMST1.getSelectedItem().toString(),tbObat.getSelectedRow(),205);
                tbObat.setValueAt(NilaiMST1.getText(),tbObat.getSelectedRow(),206);
                tbObat.setValueAt(SkalaMST2.getSelectedItem().toString(),tbObat.getSelectedRow(),207);
                tbObat.setValueAt(NilaiMST2.getText(),tbObat.getSelectedRow(),208);
                tbObat.setValueAt(TotalMST.getText(),tbObat.getSelectedRow(),209);
                tbObat.setValueAt(DiagnosisKhusus.getSelectedItem().toString(),tbObat.getSelectedRow(),210);
                tbObat.setValueAt(KetDiagnosisKhusus.getText(),tbObat.getSelectedRow(),211);
                tbObat.setValueAt("",tbObat.getSelectedRow(),212);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),213);
                tbObat.setValueAt("",tbObat.getSelectedRow(),214);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),215);
                tbObat.setValueAt("",tbObat.getSelectedRow(),216);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),217);
                tbObat.setValueAt("",tbObat.getSelectedRow(),218);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),219);
                tbObat.setValueAt("",tbObat.getSelectedRow(),220);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),221);
                tbObat.setValueAt("",tbObat.getSelectedRow(),222);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),223);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),224);
            }else{
                tbObat.setValueAt("",tbObat.getSelectedRow(),205);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),206);
                tbObat.setValueAt("",tbObat.getSelectedRow(),207);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),208);
                tbObat.setValueAt("0",tbObat.getSelectedRow(),209);
                tbObat.setValueAt(DiagnosisKhususMNA.getSelectedItem().toString(),tbObat.getSelectedRow(),210);
                tbObat.setValueAt(KetDiagnosisKhususMNA.getText(),tbObat.getSelectedRow(),211);
                tbObat.setValueAt(SkalaMNA1.getSelectedItem().toString(),tbObat.getSelectedRow(),212);
                tbObat.setValueAt(NilaiMNA1.getText(),tbObat.getSelectedRow(),213);
                tbObat.setValueAt(SkalaMNA2.getSelectedItem().toString(),tbObat.getSelectedRow(),214);
                tbObat.setValueAt(NilaiMNA2.getText(),tbObat.getSelectedRow(),215);
                tbObat.setValueAt(SkalaMNA3.getSelectedItem().toString(),tbObat.getSelectedRow(),216);
                tbObat.setValueAt(NilaiMNA3.getText(),tbObat.getSelectedRow(),217);
                tbObat.setValueAt(SkalaMNA4.getSelectedItem().toString(),tbObat.getSelectedRow(),218);
                tbObat.setValueAt(NilaiMNA4.getText(),tbObat.getSelectedRow(),219);
                tbObat.setValueAt(SkalaMNA5.getSelectedItem().toString(),tbObat.getSelectedRow(),220);
                tbObat.setValueAt(NilaiMNA5.getText(),tbObat.getSelectedRow(),221);
                tbObat.setValueAt(SkalaMNA6.getSelectedItem().toString(),tbObat.getSelectedRow(),222);
                tbObat.setValueAt(NilaiMNA6.getText(),tbObat.getSelectedRow(),223);
                tbObat.setValueAt(TotalMNA.getText(),tbObat.getSelectedRow(),224);
            }
            tbObat.setValueAt(DiberitahukanGizi.getSelectedItem().toString(),tbObat.getSelectedRow(),225);
            tbObat.setValueAt(JamDiberitahukanGizi.getText(),tbObat.getSelectedRow(),226);
            tbObat.setValueAt(DibacaAhliGizi.getSelectedItem().toString(),tbObat.getSelectedRow(),227);
            tbObat.setValueAt(JamDibacaAhliGizi.getText(),tbObat.getSelectedRow(),228);
            tbObat.setValueAt(KeluhanNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),229);
            tbObat.setValueAt(AlatUkurNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),230);
            tbObat.setValueAt(SkalaNyeri.getText(),tbObat.getSelectedRow(),231);
            tbObat.setValueAt(KategoriNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),232);
            tbObat.setValueAt(LokasiNyeri.getText(),tbObat.getSelectedRow(),233);
            tbObat.setValueAt(NyeriBerpindah.getSelectedItem().toString(),tbObat.getSelectedRow(),234);
            tbObat.setValueAt(LamaNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),235);
            tbObat.setValueAt(FrekuensiNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),236);
            tbObat.setValueAt(DurasiNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),237);
            tbObat.setValueAt(RasaNyeriTajam.getSelectedItem().toString(),tbObat.getSelectedRow(),238);
            tbObat.setValueAt(RasaNyeriTumpul.getSelectedItem().toString(),tbObat.getSelectedRow(),239);
            tbObat.setValueAt(RasaNyeriDitarik.getSelectedItem().toString(),tbObat.getSelectedRow(),240);
            tbObat.setValueAt(RasaNyeriDitusuk.getSelectedItem().toString(),tbObat.getSelectedRow(),241);
            tbObat.setValueAt(RasaNyeriDipukul.getSelectedItem().toString(),tbObat.getSelectedRow(),242);
            tbObat.setValueAt(RasaNyeriDibakar.getSelectedItem().toString(),tbObat.getSelectedRow(),243);
            tbObat.setValueAt(RasaNyeriBerdenyut.getSelectedItem().toString(),tbObat.getSelectedRow(),244);
            tbObat.setValueAt(RasaNyeriDitikam.getSelectedItem().toString(),tbObat.getSelectedRow(),245);
            tbObat.setValueAt(RasaNyeriKram.getSelectedItem().toString(),tbObat.getSelectedRow(),246);
            tbObat.setValueAt(PeringanNyeriKompres.getSelectedItem().toString(),tbObat.getSelectedRow(),247);
            tbObat.setValueAt(PeringanNyeriAktivitas.getSelectedItem().toString(),tbObat.getSelectedRow(),248);
            tbObat.setValueAt(PeringanNyeriMinumObat.getSelectedItem().toString(),tbObat.getSelectedRow(),249);
            tbObat.setValueAt(PeringanNyeriPosisi.getSelectedItem().toString(),tbObat.getSelectedRow(),250);
            tbObat.setValueAt(KetPeringanNyeri.getText(),tbObat.getSelectedRow(),251);
            tbObat.setValueAt(Rencana.getText(),tbObat.getSelectedRow(),252);
            Sequel.meghapus("penilaian_awal_keperawatan_intensif_dewasa_masalah","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            Sequel.meghapus("penilaian_awal_keperawatan_intensif_dewasa_rencana","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            Valid.tabelKosong(tabModeDetailMasalah);
            Valid.tabelKosong(tabModeDetailRencana);
            for (i = 0; i < tbMasalahKeperawatan.getRowCount(); i++) {
                if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                    if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_dewasa_masalah","?,?,''",2,new String[]{TNoRw.getText(),tbMasalahKeperawatan.getValueAt(i,1).toString()})==true){
                        tabModeDetailMasalah.addRow(new Object[]{
                            tbMasalahKeperawatan.getValueAt(i,1).toString(),tbMasalahKeperawatan.getValueAt(i,2).toString()
                        });
                    }
                }
            }

            for (i = 0; i < tbRencanaKeperawatan.getRowCount(); i++) {
                if(tbRencanaKeperawatan.getValueAt(i,0).toString().equals("true")){
                    if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_dewasa_rencana","?,?,''",2,new String[]{TNoRw.getText(),tbRencanaKeperawatan.getValueAt(i,1).toString()})==true){
                        tabModeDetailRencana.addRow(new Object[]{
                            tbRencanaKeperawatan.getValueAt(i,1).toString(),tbRencanaKeperawatan.getValueAt(i,2).toString()
                        });
                    }
                }
            }
            DetailRencana.setText(Rencana.getText());
            TNoRM1.setText(TNoRM.getText());
            TPasien1.setText(TPasien.getText());
            emptTeks();
            TabRawat.setSelectedIndex(1);
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_awal_keperawatan_intensif_dewasa where no_rawat=?",1,new String[]{
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            TNoRM1.setText("");
            TPasien1.setText("");
            Valid.tabelKosong(tabModeDetailMasalah);
            Valid.tabelKosong(tabModeDetailRencana);
            ChkAccor.setSelected(false);
            isMenu();
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void simpan() {
        if(Sequel.menyimpantf("penilaian_awal_keperawatan_intensif_dewasa","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"+
                "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'','','','','','','','','','','','','','','','','','','','','','','',"+
                "'','','','','','','','','','','','','','','','','','','','','','','','',''","No.Rawat",223,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdPetugas.getText(),KdDokter.getText(),CaraMasuk.getSelectedItem().toString(),KetCaraMasuk.getText(),Informasi.getSelectedItem().toString(),KetAnamnesis.getText(),
                DiagnosisMedis.getText(),KondisiTiba.getSelectedItem().toString(),KetKondisiTiba.getText(),KasusTrauma.getSelectedItem().toString(),KetKasusTrauma.getText(),RpdDiabetes.getSelectedItem().toString(),RpdHepatitis.getSelectedItem().toString(),RpdStroke.getSelectedItem().toString(),
                RpdGinjal.getSelectedItem().toString(),RpdHipertensi.getSelectedItem().toString(),RpdTBC.getSelectedItem().toString(),RpdJantung.getSelectedItem().toString(),RpdKeganasan.getSelectedItem().toString(),RpdLainnya.getText(),PernahDirawat.getSelectedItem().toString(),
                DirawatKapan.getText(),DirawatDimana.getText(),DirawatSakit.getText(),RiwayatOperasi.getText(),ObatSaatIni.getText(),KomplementerJamu.getSelectedItem().toString(),KomplementerAkupunktur.getSelectedItem().toString(),KomplementerPijat.getSelectedItem().toString(),
                KomplementerLainnya.getText(),Alergi.getText(),Merokok.getSelectedItem().toString(),JumlahRokok.getText(),Alkohol.getSelectedItem().toString(),JumlahAlkohol.getText(),ObatTidur.getSelectedItem().toString(),Olahraga.getSelectedItem().toString(),RpkAsma.getSelectedItem().toString(),
                RpkHipertensi.getSelectedItem().toString(),RpkJantung.getSelectedItem().toString(),RpkDiabetes.getSelectedItem().toString(),RpkLainnya.getText(),KeluhanUtama.getText(),LamaKeluhan.getText(),MulaiKeluhan.getText(),SifatKeluhan.getText(),PenyertaNyeri.getSelectedItem().toString(),
                PenyertaDeformitas.getSelectedItem().toString(),PenyertaHilangFungsi.getSelectedItem().toString(),PenyertaKekakuanSendi.getSelectedItem().toString(),PenyertaBengkak.getSelectedItem().toString(),PenyertaKeterbatasanGerak.getSelectedItem().toString(),
                FaktorPencetus.getSelectedItem().toString(),KetFaktorPencetus.getText(),PerjalananPenyakit.getSelectedItem().toString(),PengobatanDilakukan.getText(),Kesadaran.getSelectedItem().toString(),GCSE.getText(),GCSM.getText(),GCSV.getText(),TD.getText(),Nadi.getText(),Suhu.getText(),
                RR.getText(),SPO2.getText(),BB.getText(),TB.getText(),LingkarKepala.getText(),Penglihatan.getSelectedItem().toString(),Penciuman.getSelectedItem().toString(),Pendengaran.getSelectedItem().toString(),Kognitif.getSelectedItem().toString(),AktivitasSehari.getSelectedItem().toString(),
                Berjalan.getSelectedItem().toString(),BentukDada.getSelectedItem().toString(),SuaraNapas.getSelectedItem().toString(),Obstruksi.getSelectedItem().toString(),JenisNapas.getSelectedItem().toString(),IramaNapas.getSelectedItem().toString(),Batuk.getSelectedItem().toString(),
                Sekret.getSelectedItem().toString(),RetraksiDada.getSelectedItem().toString(),KetRetraksiDada.getText(),CupingHidung.getSelectedItem().toString(),AlatBantuNapas.getSelectedItem().toString(),KetAlatBantuNapas.getText(),Ventilator.getSelectedItem().toString(),
                WSD.getText(),NadiKarotis.getSelectedItem().toString(),NadiPerifer.getSelectedItem().toString(),NyeriDada.getSelectedItem().toString(),IramaJantung.getSelectedItem().toString(),BunyiJantung.getSelectedItem().toString(),CRT.getText(),Akral.getSelectedItem().toString(),
                JVP.getText(),CVP.getText(),InterpretasiEKG.getText(),RefleksFisiologis.getText(),RefleksPatologis.getText(),KeluhanPusing.getText(),Pupil.getText(),TandaPTIK.getText(),CurigaFrakturCervikal.getText(),TekananIntrakranial.getText(),KebersihanGenital.getText(),
                KeluhanKencing.getText(),ProduksiUrin.getText(),IntakeOral.getText(),IntakeParenteral.getText(),Kateter.getText(),MukosaMulut.getText(),Tenggorokan.getText(),Abdomen.getText(),NyeriTekan.getText(),LukaOperasi.getText(),JejasAbdomen.getText(),Peristaltik.getText(),
                BAB.getText(),KonsistensiBAB.getText(),Diet.getText(),PorsiMakan.getText(),PergerakanSendi.getText(),KekuatanOtot.getText(),KelainanEkstremitas.getText(),KelainanTulangBelakang.getText(),Fraktur.getText(),TraksiSpalkGips.getText(),SindromKompartemen.getText(),
                Kulit.getText(),Dekubitus.getText(),Luka.getText(),Hipoglikemia.getText(),Hiperglikemia.getText(),StatusPsikologis.getSelectedItem().toString(),KetPsikologis.getText(),HubunganKeluarga.getSelectedItem().toString(),TinggalDengan.getSelectedItem().toString(),
                KetTinggalDengan.getText(),KebutuhanSpiritual.getSelectedItem().toString(),KetKebutuhanSpiritual.getText(),NilaiKepercayaan.getSelectedItem().toString(),KetNilaiKepercayaan.getText(),KendalaBiaya.getSelectedItem().toString(),KetKendalaBiaya.getText(),PersonalHygiene.getText(),
                KebutuhanTidur.getText(),Laboratorium.getText(),Radiologi.getText(),Bicara.getSelectedItem().toString(),KetBicara.getText(),BahasaAktif.getSelectedItem().toString(),Penerjemah.getSelectedItem().toString(),KetPenerjemah.getText(),BahasaIsyarat.getSelectedItem().toString(),
                HambatanBahasa.getSelectedItem().toString(),HambatanCemas.getSelectedItem().toString(),HambatanKognitif.getSelectedItem().toString(),HambatanPendengaran.getSelectedItem().toString(),HambatanPenglihatan.getSelectedItem().toString(),HambatanEmosi.getSelectedItem().toString(),
                HambatanHilangMemori.getSelectedItem().toString(),HambatanMotivasiBuruk.getSelectedItem().toString(),HambatanKesulitanBicara.getSelectedItem().toString(),HambatanKeterbatasanFisik.getSelectedItem().toString(),HambatanButaHuruf.getSelectedItem().toString(),
                HambatanBudaya.getSelectedItem().toString(),KetHambatan.getText(),BelajarMenulis.getSelectedItem().toString(),BelajarDiskusi.getSelectedItem().toString(),BelajarMendengar.getSelectedItem().toString(),BelajarDemonstrasi.getSelectedItem().toString(),
                BelajarMembaca.getSelectedItem().toString(),BelajarAudioVisual.getSelectedItem().toString(),PendidikanPJ.getSelectedItem().toString(),KetPendidikanPJ.getText(),InfoProsesPenyakit.getSelectedItem().toString(),InfoTerapiObat.getSelectedItem().toString(),
                KetInfoLainnya.getText(),(TabSkriningGizi.getSelectedIndex()==0?"Dewasa":"Geriatri"),SkalaMorse1.getSelectedItem().toString(),NilaiMorse1.getText(),SkalaMorse2.getSelectedItem().toString(),NilaiMorse2.getText(),SkalaMorse3.getSelectedItem().toString(),NilaiMorse3.getText(),
                SkalaMorse4.getSelectedItem().toString(),NilaiMorse4.getText(),SkalaMorse5.getSelectedItem().toString(),NilaiMorse5.getText(),SkalaMorse6.getSelectedItem().toString(),NilaiMorse6.getText(),TotalMorse.getText(),DiberitahukanGizi.getSelectedItem().toString(),
                JamDiberitahukanGizi.getText(),DibacaAhliGizi.getSelectedItem().toString(),JamDibacaAhliGizi.getText(),KeluhanNyeri.getSelectedItem().toString(),AlatUkurNyeri.getSelectedItem().toString(),SkalaNyeri.getText(),KategoriNyeri.getSelectedItem().toString(),LokasiNyeri.getText(),
                NyeriBerpindah.getSelectedItem().toString(),LamaNyeri.getSelectedItem().toString(),FrekuensiNyeri.getSelectedItem().toString(),DurasiNyeri.getSelectedItem().toString(),RasaNyeriTajam.getSelectedItem().toString(),RasaNyeriTumpul.getSelectedItem().toString(),
                RasaNyeriDitarik.getSelectedItem().toString(),RasaNyeriDitusuk.getSelectedItem().toString(),RasaNyeriDipukul.getSelectedItem().toString(),RasaNyeriDibakar.getSelectedItem().toString(),RasaNyeriBerdenyut.getSelectedItem().toString(),RasaNyeriDitikam.getSelectedItem().toString(),
                RasaNyeriKram.getSelectedItem().toString(),PeringanNyeriKompres.getSelectedItem().toString(),PeringanNyeriAktivitas.getSelectedItem().toString(),PeringanNyeriMinumObat.getSelectedItem().toString(),PeringanNyeriPosisi.getSelectedItem().toString(),KetPeringanNyeri.getText(),Rencana.getText()
        })==true){
            if(TabSkriningGizi.getSelectedIndex()==0){
                Sequel.menyimpan2("penilaian_awal_keperawatan_intensif_dewasa_mst","?,?,?,?,?,?,?,?",8,new String[]{
                    TNoRw.getText(),SkalaMST1.getSelectedItem().toString(),NilaiMST1.getText(),SkalaMST2.getSelectedItem().toString(),NilaiMST2.getText(),TotalMST.getText(),DiagnosisKhusus.getSelectedItem().toString(),KetDiagnosisKhusus.getText()
                });
            }else{
                Sequel.menyimpan2("penilaian_awal_keperawatan_intensif_dewasa_mna","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?",16,new String[]{
                    TNoRw.getText(),SkalaMNA1.getSelectedItem().toString(),NilaiMNA1.getText(),SkalaMNA2.getSelectedItem().toString(),NilaiMNA2.getText(),SkalaMNA3.getSelectedItem().toString(),NilaiMNA3.getText(),SkalaMNA4.getSelectedItem().toString(),
                    NilaiMNA4.getText(),SkalaMNA5.getSelectedItem().toString(),NilaiMNA5.getText(),SkalaMNA6.getSelectedItem().toString(),NilaiMNA6.getText(),TotalMNA.getText(),DiagnosisKhususMNA.getSelectedItem().toString(),KetDiagnosisKhususMNA.getText()
                });
            }
            if(!Alergi.getText().equals("")){
                Sequel.menyimpan2("alergi_pasien","?,?",2,new String[]{TNoRM.getText(),Alergi.getText()},"no_rkm_medis=?","alergi=?",2,new String[]{Alergi.getText(),TNoRM.getText()});
            }
            tabMode.addRow(new Object[]{
                TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),Jk.getText(),Agama.getText(),Bahasa.getText(),Pekerjaan.getText(),CaraBayar.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),
                KdPetugas.getText(),NmPetugas.getText(),KdDokter.getText(),NmDokter.getText(),CaraMasuk.getSelectedItem().toString(),KetCaraMasuk.getText(),Informasi.getSelectedItem().toString(),KetAnamnesis.getText(),DiagnosisMedis.getText(),KondisiTiba.getSelectedItem().toString(),
                KetKondisiTiba.getText(),KasusTrauma.getSelectedItem().toString(),KetKasusTrauma.getText(),RpdDiabetes.getSelectedItem().toString(),RpdHepatitis.getSelectedItem().toString(),RpdStroke.getSelectedItem().toString(),RpdGinjal.getSelectedItem().toString(),
                RpdHipertensi.getSelectedItem().toString(),RpdTBC.getSelectedItem().toString(),RpdJantung.getSelectedItem().toString(),RpdKeganasan.getSelectedItem().toString(),RpdLainnya.getText(),PernahDirawat.getSelectedItem().toString(),DirawatKapan.getText(),DirawatDimana.getText(),
                DirawatSakit.getText(),RiwayatOperasi.getText(),ObatSaatIni.getText(),KomplementerJamu.getSelectedItem().toString(),KomplementerAkupunktur.getSelectedItem().toString(),KomplementerPijat.getSelectedItem().toString(),KomplementerLainnya.getText(),Alergi.getText(),
                Merokok.getSelectedItem().toString(),JumlahRokok.getText(),Alkohol.getSelectedItem().toString(),JumlahAlkohol.getText(),ObatTidur.getSelectedItem().toString(),Olahraga.getSelectedItem().toString(),RpkAsma.getSelectedItem().toString(),RpkHipertensi.getSelectedItem().toString(),
                RpkJantung.getSelectedItem().toString(),RpkDiabetes.getSelectedItem().toString(),RpkLainnya.getText(),KeluhanUtama.getText(),LamaKeluhan.getText(),MulaiKeluhan.getText(),SifatKeluhan.getText(),PenyertaNyeri.getSelectedItem().toString(),PenyertaDeformitas.getSelectedItem().toString(),
                PenyertaHilangFungsi.getSelectedItem().toString(),PenyertaKekakuanSendi.getSelectedItem().toString(),PenyertaBengkak.getSelectedItem().toString(),PenyertaKeterbatasanGerak.getSelectedItem().toString(),FaktorPencetus.getSelectedItem().toString(),KetFaktorPencetus.getText(),
                PerjalananPenyakit.getSelectedItem().toString(),PengobatanDilakukan.getText(),Kesadaran.getSelectedItem().toString(),GCSE.getText(),GCSM.getText(),GCSV.getText(),TD.getText(),Nadi.getText(),Suhu.getText(),RR.getText(),SPO2.getText(),BB.getText(),TB.getText(),
                LingkarKepala.getText(),Penglihatan.getSelectedItem().toString(),Penciuman.getSelectedItem().toString(),Pendengaran.getSelectedItem().toString(),Kognitif.getSelectedItem().toString(),AktivitasSehari.getSelectedItem().toString(),Berjalan.getSelectedItem().toString(),
                BentukDada.getSelectedItem().toString(),SuaraNapas.getSelectedItem().toString(),Obstruksi.getSelectedItem().toString(),JenisNapas.getSelectedItem().toString(),IramaNapas.getSelectedItem().toString(),Batuk.getSelectedItem().toString(),Sekret.getSelectedItem().toString(),
                RetraksiDada.getSelectedItem().toString(),KetRetraksiDada.getText(),CupingHidung.getSelectedItem().toString(),AlatBantuNapas.getSelectedItem().toString(),KetAlatBantuNapas.getText(),Ventilator.getSelectedItem().toString(),WSD.getText(),NadiKarotis.getSelectedItem().toString(),
                NadiPerifer.getSelectedItem().toString(),NyeriDada.getSelectedItem().toString(),IramaJantung.getSelectedItem().toString(),BunyiJantung.getSelectedItem().toString(),CRT.getText(),Akral.getSelectedItem().toString(),JVP.getText(),CVP.getText(),InterpretasiEKG.getText(),
                RefleksFisiologis.getText(),RefleksPatologis.getText(),KeluhanPusing.getText(),Pupil.getText(),TandaPTIK.getText(),CurigaFrakturCervikal.getText(),TekananIntrakranial.getText(),KebersihanGenital.getText(),KeluhanKencing.getText(),ProduksiUrin.getText(),IntakeOral.getText(),
                IntakeParenteral.getText(),Kateter.getText(),MukosaMulut.getText(),Tenggorokan.getText(),Abdomen.getText(),NyeriTekan.getText(),LukaOperasi.getText(),JejasAbdomen.getText(),Peristaltik.getText(),BAB.getText(),KonsistensiBAB.getText(),Diet.getText(),PorsiMakan.getText(),
                PergerakanSendi.getText(),KekuatanOtot.getText(),KelainanEkstremitas.getText(),KelainanTulangBelakang.getText(),Fraktur.getText(),TraksiSpalkGips.getText(),SindromKompartemen.getText(),Kulit.getText(),Dekubitus.getText(),Luka.getText(),Hipoglikemia.getText(),Hiperglikemia.getText(),
                StatusPsikologis.getSelectedItem().toString(),KetPsikologis.getText(),HubunganKeluarga.getSelectedItem().toString(),TinggalDengan.getSelectedItem().toString(),KetTinggalDengan.getText(),KebutuhanSpiritual.getSelectedItem().toString(),KetKebutuhanSpiritual.getText(),
                NilaiKepercayaan.getSelectedItem().toString(),KetNilaiKepercayaan.getText(),KendalaBiaya.getSelectedItem().toString(),KetKendalaBiaya.getText(),PersonalHygiene.getText(),KebutuhanTidur.getText(),Laboratorium.getText(),Radiologi.getText(),Bicara.getSelectedItem().toString(),
                KetBicara.getText(),BahasaAktif.getSelectedItem().toString(),Penerjemah.getSelectedItem().toString(),KetPenerjemah.getText(),BahasaIsyarat.getSelectedItem().toString(),HambatanBahasa.getSelectedItem().toString(),HambatanCemas.getSelectedItem().toString(),
                HambatanKognitif.getSelectedItem().toString(),HambatanPendengaran.getSelectedItem().toString(),HambatanPenglihatan.getSelectedItem().toString(),HambatanEmosi.getSelectedItem().toString(),HambatanHilangMemori.getSelectedItem().toString(),HambatanMotivasiBuruk.getSelectedItem().toString(),
                HambatanKesulitanBicara.getSelectedItem().toString(),HambatanKeterbatasanFisik.getSelectedItem().toString(),HambatanButaHuruf.getSelectedItem().toString(),HambatanBudaya.getSelectedItem().toString(),KetHambatan.getText(),BelajarMenulis.getSelectedItem().toString(),
                BelajarDiskusi.getSelectedItem().toString(),BelajarMendengar.getSelectedItem().toString(),BelajarDemonstrasi.getSelectedItem().toString(),BelajarMembaca.getSelectedItem().toString(),BelajarAudioVisual.getSelectedItem().toString(),PendidikanPJ.getSelectedItem().toString(),
                KetPendidikanPJ.getText(),InfoProsesPenyakit.getSelectedItem().toString(),InfoTerapiObat.getSelectedItem().toString(),KetInfoLainnya.getText(),(TabSkriningGizi.getSelectedIndex()==0?"Dewasa":"Geriatri"),SkalaMorse1.getSelectedItem().toString(),NilaiMorse1.getText(),
                SkalaMorse2.getSelectedItem().toString(),NilaiMorse2.getText(),SkalaMorse3.getSelectedItem().toString(),NilaiMorse3.getText(),SkalaMorse4.getSelectedItem().toString(),NilaiMorse4.getText(),SkalaMorse5.getSelectedItem().toString(),NilaiMorse5.getText(),SkalaMorse6.getSelectedItem().toString(),
                NilaiMorse6.getText(),TotalMorse.getText(),(TabSkriningGizi.getSelectedIndex()==0?SkalaMST1.getSelectedItem().toString():""),(TabSkriningGizi.getSelectedIndex()==0?NilaiMST1.getText():"0"),(TabSkriningGizi.getSelectedIndex()==0?SkalaMST2.getSelectedItem().toString():""),
                (TabSkriningGizi.getSelectedIndex()==0?NilaiMST2.getText():"0"),(TabSkriningGizi.getSelectedIndex()==0?TotalMST.getText():"0"),(TabSkriningGizi.getSelectedIndex()==0?DiagnosisKhusus.getSelectedItem().toString():DiagnosisKhususMNA.getSelectedItem().toString()),
                (TabSkriningGizi.getSelectedIndex()==0?KetDiagnosisKhusus.getText():KetDiagnosisKhususMNA.getText()),(TabSkriningGizi.getSelectedIndex()==1?SkalaMNA1.getSelectedItem().toString():""),(TabSkriningGizi.getSelectedIndex()==1?NilaiMNA1.getText():"0"),
                (TabSkriningGizi.getSelectedIndex()==1?SkalaMNA2.getSelectedItem().toString():""),(TabSkriningGizi.getSelectedIndex()==1?NilaiMNA2.getText():"0"),(TabSkriningGizi.getSelectedIndex()==1?SkalaMNA3.getSelectedItem().toString():""),(TabSkriningGizi.getSelectedIndex()==1?NilaiMNA3.getText():"0"),
                (TabSkriningGizi.getSelectedIndex()==1?SkalaMNA4.getSelectedItem().toString():""),(TabSkriningGizi.getSelectedIndex()==1?NilaiMNA4.getText():"0"),(TabSkriningGizi.getSelectedIndex()==1?SkalaMNA5.getSelectedItem().toString():""),(TabSkriningGizi.getSelectedIndex()==1?NilaiMNA5.getText():"0"),
                (TabSkriningGizi.getSelectedIndex()==1?SkalaMNA6.getSelectedItem().toString():""),(TabSkriningGizi.getSelectedIndex()==1?NilaiMNA6.getText():"0"),(TabSkriningGizi.getSelectedIndex()==1?TotalMNA.getText():"0"),DiberitahukanGizi.getSelectedItem().toString(),
                JamDiberitahukanGizi.getText(),DibacaAhliGizi.getSelectedItem().toString(),JamDibacaAhliGizi.getText(),KeluhanNyeri.getSelectedItem().toString(),AlatUkurNyeri.getSelectedItem().toString(),SkalaNyeri.getText(),KategoriNyeri.getSelectedItem().toString(),LokasiNyeri.getText(),
                NyeriBerpindah.getSelectedItem().toString(),LamaNyeri.getSelectedItem().toString(),FrekuensiNyeri.getSelectedItem().toString(),DurasiNyeri.getSelectedItem().toString(),RasaNyeriTajam.getSelectedItem().toString(),RasaNyeriTumpul.getSelectedItem().toString(),
                RasaNyeriDitarik.getSelectedItem().toString(),RasaNyeriDitusuk.getSelectedItem().toString(),RasaNyeriDipukul.getSelectedItem().toString(),RasaNyeriDibakar.getSelectedItem().toString(),RasaNyeriBerdenyut.getSelectedItem().toString(),RasaNyeriDitikam.getSelectedItem().toString(),
                RasaNyeriKram.getSelectedItem().toString(),PeringanNyeriKompres.getSelectedItem().toString(),PeringanNyeriAktivitas.getSelectedItem().toString(),PeringanNyeriMinumObat.getSelectedItem().toString(),PeringanNyeriPosisi.getSelectedItem().toString(),KetPeringanNyeri.getText(),Rencana.getText()
            });
            LCount.setText(""+tabMode.getRowCount());
            Valid.tabelKosong(tabModeDetailMasalah);
            Valid.tabelKosong(tabModeDetailRencana);
            for (i = 0; i < tbMasalahKeperawatan.getRowCount(); i++) {
                if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                    if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_dewasa_masalah","?,?,''",2,new String[]{TNoRw.getText(),tbMasalahKeperawatan.getValueAt(i,1).toString()})==true){
                        tabModeDetailMasalah.addRow(new Object[]{
                            tbMasalahKeperawatan.getValueAt(i,1).toString(),tbMasalahKeperawatan.getValueAt(i,2).toString()
                        });
                    }
                }
            }

            for (i = 0; i < tbRencanaKeperawatan.getRowCount(); i++) {
                if(tbRencanaKeperawatan.getValueAt(i,0).toString().equals("true")){
                    if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_dewasa_rencana","?,?,''",2,new String[]{TNoRw.getText(),tbRencanaKeperawatan.getValueAt(i,1).toString()})==true){
                        tabModeDetailRencana.addRow(new Object[]{
                            tbRencanaKeperawatan.getValueAt(i,1).toString(),tbRencanaKeperawatan.getValueAt(i,2).toString()
                        });
                    }
                }
            }
            DetailRencana.setText(Rencana.getText());
            TNoRM1.setText(TNoRM.getText());
            TPasien1.setText(TPasien.getText());
            emptTeks();
        }
    }

    private void LoadRencana(){
        tampilRencana();
        tampilRencana2();
    }

    private void hitungMorse() {
        skor=0;
        if(SkalaMorse1.getSelectedIndex()==0){
            NilaiMorse1.setText("0");
        }else if(SkalaMorse1.getSelectedIndex()==1){
            NilaiMorse1.setText("25");
            skor=skor+25;
        }
        if(SkalaMorse2.getSelectedIndex()==0){
            NilaiMorse2.setText("0");
        }else if(SkalaMorse2.getSelectedIndex()==1){
            NilaiMorse2.setText("15");
            skor=skor+15;
        }
        if(SkalaMorse3.getSelectedIndex()==0){
            NilaiMorse3.setText("0");
        }else if(SkalaMorse3.getSelectedIndex()==1){
            NilaiMorse3.setText("15");
            skor=skor+15;
        }else if(SkalaMorse3.getSelectedIndex()==2){
            NilaiMorse3.setText("30");
            skor=skor+30;
        }
        if(SkalaMorse4.getSelectedIndex()==0){
            NilaiMorse4.setText("0");
        }else if(SkalaMorse4.getSelectedIndex()==1){
            NilaiMorse4.setText("20");
            skor=skor+20;
        }
        if(SkalaMorse5.getSelectedIndex()==0){
            NilaiMorse5.setText("0");
        }else if(SkalaMorse5.getSelectedIndex()==1){
            NilaiMorse5.setText("10");
            skor=skor+10;
        }else if(SkalaMorse5.getSelectedIndex()==2){
            NilaiMorse5.setText("20");
            skor=skor+20;
        }
        if(SkalaMorse6.getSelectedIndex()==0){
            NilaiMorse6.setText("0");
        }else if(SkalaMorse6.getSelectedIndex()==1){
            NilaiMorse6.setText("15");
            skor=skor+15;
        }
        TotalMorse.setText(""+skor);
        if(skor>=45){
            KategoriMorse.setText("Tingkat Resiko : Risiko Tinggi (> 45), Tindakan : Intervensi pencegahan risiko jatuh standar dan Intervensi risiko jatuh tinggi");
        }else if(skor>=25){
            KategoriMorse.setText("Tingkat Resiko : Risiko Sedang (25-44), Tindakan : Intervensi pencegahan risiko jatuh standar");
        }else{
            KategoriMorse.setText("Tingkat Resiko : Risiko Rendah (0-24), Tindakan : Intervensi pencegahan risiko jatuh standar");
        }
    }

    private void hitungMST() {
        skor=0;
        if(SkalaMST1.getSelectedIndex()==0){
            NilaiMST1.setText("0");
        }else if(SkalaMST1.getSelectedIndex()==1){
            NilaiMST1.setText("2");
            skor=skor+2;
        }else if(SkalaMST1.getSelectedIndex()==2){
            NilaiMST1.setText("1");
            skor=skor+1;
        }else if(SkalaMST1.getSelectedIndex()==3){
            NilaiMST1.setText("2");
            skor=skor+2;
        }else if(SkalaMST1.getSelectedIndex()==4){
            NilaiMST1.setText("3");
            skor=skor+3;
        }else if(SkalaMST1.getSelectedIndex()==5){
            NilaiMST1.setText("4");
            skor=skor+4;
        }else if(SkalaMST1.getSelectedIndex()==6){
            NilaiMST1.setText("2");
            skor=skor+2;
        }
        if(SkalaMST2.getSelectedIndex()==0){
            NilaiMST2.setText("0");
        }else if(SkalaMST2.getSelectedIndex()==1){
            NilaiMST2.setText("1");
            skor=skor+1;
        }
        TotalMST.setText(""+skor);
        if(skor>=2){
            KategoriMST.setText("Kategori : Berisiko Malnutrisi, Rujuk Ahli Gizi");
        }else{
            KategoriMST.setText("Kategori : Tidak Berisiko Malnutrisi");
        }
    }

    private void hitungMNA() {
        skor=0;
        if(SkalaMNA1.getSelectedIndex()==0){
            NilaiMNA1.setText("0");
        }else if(SkalaMNA1.getSelectedIndex()==1){
            NilaiMNA1.setText("1");
            skor=skor+1;
        }else if(SkalaMNA1.getSelectedIndex()==2){
            NilaiMNA1.setText("2");
            skor=skor+2;
        }
        if(SkalaMNA2.getSelectedIndex()==0){
            NilaiMNA2.setText("0");
        }else if(SkalaMNA2.getSelectedIndex()==1){
            NilaiMNA2.setText("1");
            skor=skor+1;
        }else if(SkalaMNA2.getSelectedIndex()==2){
            NilaiMNA2.setText("2");
            skor=skor+2;
        }else if(SkalaMNA2.getSelectedIndex()==3){
            NilaiMNA2.setText("3");
            skor=skor+3;
        }
        if(SkalaMNA3.getSelectedIndex()==0){
            NilaiMNA3.setText("0");
        }else if(SkalaMNA3.getSelectedIndex()==1){
            NilaiMNA3.setText("1");
            skor=skor+1;
        }else if(SkalaMNA3.getSelectedIndex()==2){
            NilaiMNA3.setText("2");
            skor=skor+2;
        }
        if(SkalaMNA4.getSelectedIndex()==0){
            NilaiMNA4.setText("0");
        }else if(SkalaMNA4.getSelectedIndex()==1){
            NilaiMNA4.setText("2");
            skor=skor+2;
        }
        if(SkalaMNA5.getSelectedIndex()==0){
            NilaiMNA5.setText("0");
        }else if(SkalaMNA5.getSelectedIndex()==1){
            NilaiMNA5.setText("1");
            skor=skor+1;
        }else if(SkalaMNA5.getSelectedIndex()==2){
            NilaiMNA5.setText("2");
            skor=skor+2;
        }
        if(SkalaMNA6.getSelectedIndex()==0){
            NilaiMNA6.setText("0");
        }else if(SkalaMNA6.getSelectedIndex()==1){
            NilaiMNA6.setText("1");
            skor=skor+1;
        }else if(SkalaMNA6.getSelectedIndex()==2){
            NilaiMNA6.setText("2");
            skor=skor+2;
        }else if(SkalaMNA6.getSelectedIndex()==3){
            NilaiMNA6.setText("3");
            skor=skor+3;
        }else if(SkalaMNA6.getSelectedIndex()==4){
            NilaiMNA6.setText("0");
        }else if(SkalaMNA6.getSelectedIndex()==5){
            NilaiMNA6.setText("3");
            skor=skor+3;
        }
        TotalMNA.setText(""+skor);
        if(skor>=12){
            KategoriMNA.setText("Kategori : Status Gizi Normal");
        }else if(skor>=8){
            KategoriMNA.setText("Kategori : Berisiko Malnutrisi");
        }else{
            KategoriMNA.setText("Kategori : Malnutrisi");
        }
    }

    private void runBackground(Runnable task) {
        if (ceksukses) return;
        if (executor.isShutdown() || executor.isTerminated()) return;
        if (!isDisplayable()) return;

        ceksukses = true;
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        try {
            executor.submit(() -> {
                try {
                    task.run();
                } finally {
                    ceksukses = false;
                    SwingUtilities.invokeLater(() -> {
                        if (isDisplayable()) {
                            setCursor(Cursor.getDefaultCursor());
                        }
                    });
                }
            });
        } catch (RejectedExecutionException ex) {
            ceksukses = false;
        }
    }

    @Override
    public void dispose() {
        if(petugas!=null){
            petugas.dispose();
        }
        if(dokter!=null){
            dokter.dispose();
        }
        if(masalahkeperawatan!=null){
            masalahkeperawatan.dispose();
        }
        if(rencanakeperawatan!=null){
            rencanakeperawatan.dispose();
        }
        executor.shutdownNow();
        super.dispose();
    }
}
