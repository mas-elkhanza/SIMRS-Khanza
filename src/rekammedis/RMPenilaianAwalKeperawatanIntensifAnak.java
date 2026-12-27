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
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Base64;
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
public final class RMPenilaianAwalKeperawatanIntensifAnak extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeMasalah,tabModeDetailMasalah,tabModeRencana,tabModeDetailRencana;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private int i=0,jml=0,index=0;
    private DlgCariPetugas petugas;
    private DlgCariDokter dokter;
    private MasterMasalahKeperawatanIntensifAnak masalahkeperawatan;
    private MasterRencanaKeperawatanIntensifAnak rencanakeperawatan;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private boolean[] pilih; 
    private int skor=0;
    private String[] kode,masalah;
    private String teksmasalah="",teksrencana="",finger="",json="";
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode response;
    private FileReader myObj;
    private String TANGGALMUNDUR="yes";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMPenilaianAwalKeperawatanIntensifAnak(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Agama","Bahasa","Pekerjaan PJ",
            "Cara Bayar","Tanggal","NIP","Nama Petugas","Kode Dokter","DPJP","Cara Masuk","Keterangan Cara Masuk",
            "Anamnesis","Keterangan Anamnesis","Diagnosis Medis","Kondisi Saat Tiba","Keterangan Kondisi Tiba","Macam Kasus","Keterangan Kasus Trauma","Keluhan Utama",
            "Lama Keluhan","Riwayat Penyakit Sekarang","RPD Asma","RPD Kejang/Epilepsi","RPD Jantung Bawaan","RPD TBC","RPD Thalasemia","RPD Diare",
            "RPD DBD","RPD Lain-lain","Pernah Dirawat","Dirawat Kapan","Dirawat Dimana","Dirawat Sakit Apa","Riwayat Operasi","Riwayat Transfusi",
            "Reaksi Transfusi","Obat Yang Saat Ini Digunakan","Riwayat Alergi","RPK Asma","RPK Hipertensi","RPK Jantung","RPK Diabetes Melitus","RPK Thalasemia",
            "RPK TBC","RPK Lain-lain","Anak Ke","Dari Bersaudara","Usia Kehamilan","Usia Kehamilan (Minggu)","Cara Lahir","Menangis Spontan",
            "BB Lahir (Gram)","PB Lahir (Cm)","Riwayat Kuning","Kelainan Bawaan","Status Imunisasi","Imunisasi Hepatitis B","Imunisasi BCG","Imunisasi Polio",
            "Imunisasi DPT-HB-Hib","Imunisasi Campak/MR","Imunisasi PCV","Imunisasi Rotavirus","Imunisasi Influenza","Imunisasi Lain-lain","Usia Tengkurap","Usia Duduk",
            "Usia Berdiri","Usia Berjalan","Usia Bicara","Usia Gigi Pertama","ASI Sampai Usia","Susu Formula Mulai","MP-ASI Mulai","Gangguan Perkembangan",
            "Kesadaran","GCS E","GCS M","GCS V","TD (mmHg)","Nadi (x/mnt)","Suhu (°C)","RR (x/mnt)",
            "SpO2 (%)","BB (Kg)","TB/PB (Cm)","Lingkar Kepala (Cm)","LILA (Cm)","Status Fungsional","Bentuk Dada","Suara Napas",
            "Obstruksi Jalan Napas","Jenis Pernapasan","Irama Napas","Retraksi Dada","Keterangan Retraksi Dada","Pernapasan Cuping Hidung","Batuk","Sekret",
            "Alat Bantu Napas","Setting Alat Bantu Napas","Ukuran/Jenis Airway","WSD","Nadi Perifer","Irama Jantung","Bunyi Jantung","CRT (Detik)",
            "Akral","Sianosis","Akses IV Perifer","Akses CVC","Akses Arteri Line","Akses Intraosseus","Lokasi/Tanggal Akses Vaskuler","Ubun-ubun",
            "Tangis","Kejang","Pupil","Refleks Fisiologis","Refleks Patologis","Tanda Rangsang Meningeal","Mukosa Mulut","Abdomen",
            "Peristaltik","Selang Makan","BAB","Produksi Urin","Intake Oral (cc/hari)","Intake Parenteral (cc/hari)","Alat Bantu Kateter","Diet",
            "Pergerakan","Kekuatan Otot","Turgor Kulit","Warna Kulit","Luka/Dekubitus","Respon Anak Saat Dirawat","Kecemasan Orang Tua","Tinggal Dengan",
            "Kebutuhan Spiritual Keluarga","Keterangan Kebutuhan Spiritual","Nilai/Kepercayaan Terkait Perawatan","Keterangan Nilai/Kepercayaan","Kendala Biaya","Keterangan Kendala Biaya","Laboratorium","Radiologi",
            "Perlu Penerjemah","Bahasa Penerjemah","Pendidikan Orang Tua","Hambatan Bahasa","Hambatan Cemas","Hambatan Kognitif","Hambatan Pendengaran","Hambatan Penglihatan",
            "Hambatan Emosi","Hambatan Buta Huruf","Hambatan Budaya/Spiritual/Agama","Hambatan Lain-lain","Belajar Menulis","Belajar Diskusi","Belajar Mendengar","Belajar Demonstrasi",
            "Belajar Membaca","Belajar Audio/Visual","Informasi Proses Penyakit","Informasi Terapi/Obat","Informasi Perawatan Di Rumah","Informasi Lain-lain","Humpty Dumpty Umur","Nilai Humpty Dumpty 1",
            "Humpty Dumpty Jenis Kelamin","Nilai Humpty Dumpty 2","Humpty Dumpty Diagnosa","Nilai Humpty Dumpty 3","Humpty Dumpty Gangguan Kognitif","Nilai Humpty Dumpty 4","Humpty Dumpty Faktor Lingkungan","Nilai Humpty Dumpty 5",
            "Humpty Dumpty Respon Pembedahan, Sedasi, Anestesi","Nilai Humpty Dumpty 6","Humpty Dumpty Penggunaan Obat-obatan","Nilai Humpty Dumpty 7","Total Skor Humpty Dumpty","STRONGkids Status Gizi Klinis","Nilai STRONGkids 1","STRONGkids Penurunan BB",
            "Nilai STRONGkids 2","STRONGkids Diare/Muntah/Asupan Berkurang","Nilai STRONGkids 3","STRONGkids Penyakit Berisiko Malnutrisi","Nilai STRONGkids 4","Total Skor STRONGkids","Berisiko Diare Kronik","Berisiko Penyakit Jantung Bawaan",
            "Berisiko HIV","Berisiko Kanker","Berisiko Penyakit Hati Kronik","Berisiko Penyakit Ginjal Kronik","Berisiko TB Paru","Berisiko Kelainan Anatomi Mulut","Berisiko Trauma","Berisiko Kelainan Metabolik Bawaan",
            "Berisiko Retardasi Mental","Berisiko Keterlambatan Perkembangan","Berisiko Rencana/Pasca Operasi Mayor","Berisiko Terpasang Stoma","Berisiko Luka Bakar","Penyakit Berisiko Lain-lain","Diberitahukan Ke Gizi","Jam Diberitahukan Ke Gizi",
            "Sudah Dibaca & Diketahui Ahli Gizi","Jam Dibaca Ahli Gizi","Keluhan Nyeri","Alat Ukur Nyeri","Skala Nyeri","Kategori Nyeri","Lokasi Nyeri","Lama Nyeri",
            "Peringan Nyeri Kompres Hangat/Dingin","Peringan Nyeri Digendong/Dipeluk","Peringan Nyeri Minum Obat","Peringan Nyeri Berubah Posisi","Peringan Nyeri Lain-lain","Rencana Keperawatan Lainnya"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 230; i++) {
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
                column.setPreferredWidth(119);
            }else if(i==20){
                column.setPreferredWidth(130);
            }else if(i==21){
                column.setPreferredWidth(119);
            }else if(i==22){
                column.setPreferredWidth(140);
            }else if(i==23){
                column.setPreferredWidth(90);
            }else if(i==24){
                column.setPreferredWidth(90);
            }else if(i==25){
                column.setPreferredWidth(250);
            }else if(i==26){
                column.setPreferredWidth(62);
            }else if(i==27){
                column.setPreferredWidth(110);
            }else if(i==28){
                column.setPreferredWidth(116);
            }else if(i==29){
                column.setPreferredWidth(55);
            }else if(i==30){
                column.setPreferredWidth(91);
            }else if(i==31){
                column.setPreferredWidth(61);
            }else if(i==32){
                column.setPreferredWidth(57);
            }else if(i==33){
                column.setPreferredWidth(90);
            }else if(i==34){
                column.setPreferredWidth(87);
            }else if(i==35){
                column.setPreferredWidth(90);
            }else if(i==36){
                column.setPreferredWidth(90);
            }else if(i==37){
                column.setPreferredWidth(98);
            }else if(i==38){
                column.setPreferredWidth(90);
            }else if(i==39){
                column.setPreferredWidth(98);
            }else if(i==40){
                column.setPreferredWidth(91);
            }else if(i==41){
                column.setPreferredWidth(159);
            }else if(i==42){
                column.setPreferredWidth(90);
            }else if(i==43){
                column.setPreferredWidth(61);
            }else if(i==44){
                column.setPreferredWidth(84);
            }else if(i==45){
                column.setPreferredWidth(73);
            }else if(i==46){
                column.setPreferredWidth(114);
            }else if(i==47){
                column.setPreferredWidth(90);
            }else if(i==48){
                column.setPreferredWidth(54);
            }else if(i==49){
                column.setPreferredWidth(90);
            }else if(i==50){
                column.setPreferredWidth(90);
            }else if(i==51){
                column.setPreferredWidth(90);
            }else if(i==52){
                column.setPreferredWidth(86);
            }else if(i==53){
                column.setPreferredWidth(133);
            }else if(i==54){
                column.setPreferredWidth(89);
            }else if(i==55){
                column.setPreferredWidth(101);
            }else if(i==56){
                column.setPreferredWidth(90);
            }else if(i==57){
                column.setPreferredWidth(90);
            }else if(i==58){
                column.setPreferredWidth(87);
            }else if(i==59){
                column.setPreferredWidth(95);
            }else if(i==60){
                column.setPreferredWidth(111);
            }else if(i==61){
                column.setPreferredWidth(114);
            }else if(i==62){
                column.setPreferredWidth(82);
            }else if(i==63){
                column.setPreferredWidth(85);
            }else if(i==64){
                column.setPreferredWidth(120);
            }else if(i==65){
                column.setPreferredWidth(120);
            }else if(i==66){
                column.setPreferredWidth(81);
            }else if(i==67){
                column.setPreferredWidth(107);
            }else if(i==68){
                column.setPreferredWidth(107);
            }else if(i==69){
                column.setPreferredWidth(103);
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
                column.setPreferredWidth(98);
            }else if(i==76){
                column.setPreferredWidth(92);
            }else if(i==77){
                column.setPreferredWidth(107);
            }else if(i==78){
                column.setPreferredWidth(90);
            }else if(i==79){
                column.setPreferredWidth(137);
            }else if(i==80){
                column.setPreferredWidth(86);
            }else if(i==81){
                column.setPreferredWidth(90);
            }else if(i==82){
                column.setPreferredWidth(90);
            }else if(i==83){
                column.setPreferredWidth(90);
            }else if(i==84){
                column.setPreferredWidth(90);
            }else if(i==85){
                column.setPreferredWidth(90);
            }else if(i==86){
                column.setPreferredWidth(90);
            }else if(i==87){
                column.setPreferredWidth(90);
            }else if(i==88){
                column.setPreferredWidth(90);
            }else if(i==89){
                column.setPreferredWidth(90);
            }else if(i==90){
                column.setPreferredWidth(90);
            }else if(i==91){
                column.setPreferredWidth(111);
            }else if(i==92){
                column.setPreferredWidth(90);
            }else if(i==93){
                column.setPreferredWidth(106);
            }else if(i==94){
                column.setPreferredWidth(74);
            }else if(i==95){
                column.setPreferredWidth(73);
            }else if(i==96){
                column.setPreferredWidth(119);
            }else if(i==97){
                column.setPreferredWidth(96);
            }else if(i==98){
                column.setPreferredWidth(74);
            }else if(i==99){
                column.setPreferredWidth(79);
            }else if(i==100){
                column.setPreferredWidth(138);
            }else if(i==101){
                column.setPreferredWidth(143);
            }else if(i==102){
                column.setPreferredWidth(60);
            }else if(i==103){
                column.setPreferredWidth(60);
            }else if(i==104){
                column.setPreferredWidth(96);
            }else if(i==105){
                column.setPreferredWidth(133);
            }else if(i==106){
                column.setPreferredWidth(111);
            }else if(i==107){
                column.setPreferredWidth(90);
            }else if(i==108){
                column.setPreferredWidth(82);
            }else if(i==109){
                column.setPreferredWidth(83);
            }else if(i==110){
                column.setPreferredWidth(81);
            }else if(i==111){
                column.setPreferredWidth(90);
            }else if(i==112){
                column.setPreferredWidth(47);
            }else if(i==113){
                column.setPreferredWidth(51);
            }else if(i==114){
                column.setPreferredWidth(89);
            }else if(i==115){
                column.setPreferredWidth(63);
            }else if(i==116){
                column.setPreferredWidth(93);
            }else if(i==117){
                column.setPreferredWidth(99);
            }else if(i==118){
                column.setPreferredWidth(161);
            }else if(i==119){
                column.setPreferredWidth(88);
            }else if(i==120){
                column.setPreferredWidth(88);
            }else if(i==121){
                column.setPreferredWidth(45);
            }else if(i==122){
                column.setPreferredWidth(90);
            }else if(i==123){
                column.setPreferredWidth(94);
            }else if(i==124){
                column.setPreferredWidth(94);
            }else if(i==125){
                column.setPreferredWidth(146);
            }else if(i==126){
                column.setPreferredWidth(90);
            }else if(i==127){
                column.setPreferredWidth(90);
            }else if(i==128){
                column.setPreferredWidth(90);
            }else if(i==129){
                column.setPreferredWidth(80);
            }else if(i==130){
                column.setPreferredWidth(90);
            }else if(i==131){
                column.setPreferredWidth(90);
            }else if(i==132){
                column.setPreferredWidth(111);
            }else if(i==133){
                column.setPreferredWidth(140);
            }else if(i==134){
                column.setPreferredWidth(101);
            }else if(i==135){
                column.setPreferredWidth(90);
            }else if(i==136){
                column.setPreferredWidth(90);
            }else if(i==137){
                column.setPreferredWidth(90);
            }else if(i==138){
                column.setPreferredWidth(69);
            }else if(i==139){
                column.setPreferredWidth(90);
            }else if(i==140){
                column.setPreferredWidth(90);
            }else if(i==141){
                column.setPreferredWidth(141);
            }else if(i==142){
                column.setPreferredWidth(122);
            }else if(i==143){
                column.setPreferredWidth(88);
            }else if(i==144){
                column.setPreferredWidth(153);
            }else if(i==145){
                column.setPreferredWidth(166);
            }else if(i==146){
                column.setPreferredWidth(191);
            }else if(i==147){
                column.setPreferredWidth(158);
            }else if(i==148){
                column.setPreferredWidth(80);
            }else if(i==149){
                column.setPreferredWidth(139);
            }else if(i==150){
                column.setPreferredWidth(250);
            }else if(i==151){
                column.setPreferredWidth(250);
            }else if(i==152){
                column.setPreferredWidth(98);
            }else if(i==153){
                column.setPreferredWidth(108);
            }else if(i==154){
                column.setPreferredWidth(120);
            }else if(i==155){
                column.setPreferredWidth(100);
            }else if(i==156){
                column.setPreferredWidth(98);
            }else if(i==157){
                column.setPreferredWidth(102);
            }else if(i==158){
                column.setPreferredWidth(129);
            }else if(i==159){
                column.setPreferredWidth(122);
            }else if(i==160){
                column.setPreferredWidth(94);
            }else if(i==161){
                column.setPreferredWidth(118);
            }else if(i==162){
                column.setPreferredWidth(182);
            }else if(i==163){
                column.setPreferredWidth(106);
            }else if(i==164){
                column.setPreferredWidth(85);
            }else if(i==165){
                column.setPreferredWidth(83);
            }else if(i==166){
                column.setPreferredWidth(103);
            }else if(i==167){
                column.setPreferredWidth(109);
            }else if(i==168){
                column.setPreferredWidth(95);
            }else if(i==169){
                column.setPreferredWidth(109);
            }else if(i==170){
                column.setPreferredWidth(137);
            }else if(i==171){
                column.setPreferredWidth(120);
            }else if(i==172){
                column.setPreferredWidth(164);
            }else if(i==173){
                column.setPreferredWidth(102);
            }else if(i==174){
                column.setPreferredWidth(122);
            }else if(i==175){
                column.setPreferredWidth(125);
            }else if(i==176){
                column.setPreferredWidth(161);
            }else if(i==177){
                column.setPreferredWidth(125);
            }else if(i==178){
                column.setPreferredWidth(252);
            }else if(i==179){
                column.setPreferredWidth(125);
            }else if(i==180){
                column.setPreferredWidth(251);
            }else if(i==181){
                column.setPreferredWidth(125);
            }else if(i==182){
                column.setPreferredWidth(283);
            }else if(i==183){
                column.setPreferredWidth(125);
            }else if(i==184){
                column.setPreferredWidth(282);
            }else if(i==185){
                column.setPreferredWidth(125);
            }else if(i==186){
                column.setPreferredWidth(319);
            }else if(i==187){
                column.setPreferredWidth(125);
            }else if(i==188){
                column.setPreferredWidth(144);
            }else if(i==189){
                column.setPreferredWidth(156);
            }else if(i==190){
                column.setPreferredWidth(106);
            }else if(i==191){
                column.setPreferredWidth(145);
            }else if(i==192){
                column.setPreferredWidth(106);
            }else if(i==193){
                column.setPreferredWidth(235);
            }else if(i==194){
                column.setPreferredWidth(106);
            }else if(i==195){
                column.setPreferredWidth(208);
            }else if(i==196){
                column.setPreferredWidth(106);
            }else if(i==197){
                column.setPreferredWidth(126);
            }else if(i==198){
                column.setPreferredWidth(113);
            }else if(i==199){
                column.setPreferredWidth(177);
            }else if(i==200){
                column.setPreferredWidth(71);
            }else if(i==201){
                column.setPreferredWidth(87);
            }else if(i==202){
                column.setPreferredWidth(151);
            }else if(i==203){
                column.setPreferredWidth(159);
            }else if(i==204){
                column.setPreferredWidth(91);
            }else if(i==205){
                column.setPreferredWidth(168);
            }else if(i==206){
                column.setPreferredWidth(90);
            }else if(i==207){
                column.setPreferredWidth(185);
            }else if(i==208){
                column.setPreferredWidth(134);
            }else if(i==209){
                column.setPreferredWidth(199);
            }else if(i==210){
                column.setPreferredWidth(200);
            }else if(i==211){
                column.setPreferredWidth(138);
            }else if(i==212){
                column.setPreferredWidth(107);
            }else if(i==213){
                column.setPreferredWidth(138);
            }else if(i==214){
                column.setPreferredWidth(116);
            }else if(i==215){
                column.setPreferredWidth(139);
            }else if(i==216){
                column.setPreferredWidth(180);
            }else if(i==217){
                column.setPreferredWidth(110);
            }else if(i==218){
                column.setPreferredWidth(79);
            }else if(i==219){
                column.setPreferredWidth(97);
            }else if(i==220){
                column.setPreferredWidth(90);
            }else if(i==221){
                column.setPreferredWidth(81);
            }else if(i==222){
                column.setPreferredWidth(90);
            }else if(i==223){
                column.setPreferredWidth(109);
            }else if(i==224){
                column.setPreferredWidth(202);
            }else if(i==225){
                column.setPreferredWidth(179);
            }else if(i==226){
                column.setPreferredWidth(146);
            }else if(i==227){
                column.setPreferredWidth(157);
            }else if(i==228){
                column.setPreferredWidth(127);
            }else if(i==229){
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
        KeluhanUtama.setDocument(new batasInput((int)150).getKata(KeluhanUtama));
        LamaKeluhan.setDocument(new batasInput((byte)30).getKata(LamaKeluhan));
        RiwayatPenyakitSekarang.setDocument(new batasInput((int)500).getKata(RiwayatPenyakitSekarang));
        RpdLainnya.setDocument(new batasInput((byte)100).getKata(RpdLainnya));
        DirawatKapan.setDocument(new batasInput((byte)30).getKata(DirawatKapan));
        DirawatDimana.setDocument(new batasInput((byte)50).getKata(DirawatDimana));
        DirawatSakit.setDocument(new batasInput((byte)50).getKata(DirawatSakit));
        RiwayatOperasi.setDocument(new batasInput((int)150).getKata(RiwayatOperasi));
        ReaksiTransfusi.setDocument(new batasInput((byte)50).getKata(ReaksiTransfusi));
        ObatSaatIni.setDocument(new batasInput((int)200).getKata(ObatSaatIni));
        Alergi.setDocument(new batasInput((byte)80).getKata(Alergi));
        RpkLainnya.setDocument(new batasInput((byte)100).getKata(RpkLainnya));
        AnakKe.setDocument(new batasInput((byte)2).getOnlyAngka(AnakKe));
        JumlahSaudara.setDocument(new batasInput((byte)2).getOnlyAngka(JumlahSaudara));
        MingguKehamilan.setDocument(new batasInput((byte)2).getOnlyAngka(MingguKehamilan));
        BBLahir.setDocument(new batasInput((byte)5).getOnlyAngka(BBLahir));
        PBLahir.setDocument(new batasInput((byte)5).getKata(PBLahir));
        KelainanBawaan.setDocument(new batasInput((byte)100).getKata(KelainanBawaan));
        ImunisasiLainnya.setDocument(new batasInput((byte)100).getKata(ImunisasiLainnya));
        UsiaTengkurap.setDocument(new batasInput((byte)20).getKata(UsiaTengkurap));
        UsiaDuduk.setDocument(new batasInput((byte)20).getKata(UsiaDuduk));
        UsiaBerdiri.setDocument(new batasInput((byte)20).getKata(UsiaBerdiri));
        UsiaBerjalan.setDocument(new batasInput((byte)20).getKata(UsiaBerjalan));
        UsiaBicara.setDocument(new batasInput((byte)20).getKata(UsiaBicara));
        UsiaGigiPertama.setDocument(new batasInput((byte)20).getKata(UsiaGigiPertama));
        ASISampai.setDocument(new batasInput((byte)20).getKata(ASISampai));
        SusuFormula.setDocument(new batasInput((byte)20).getKata(SusuFormula));
        MPASI.setDocument(new batasInput((byte)20).getKata(MPASI));
        GangguanPerkembangan.setDocument(new batasInput((byte)100).getKata(GangguanPerkembangan));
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
        LILA.setDocument(new batasInput((byte)5).getKata(LILA));
        KetRetraksiDada.setDocument(new batasInput((byte)50).getKata(KetRetraksiDada));
        KetAlatBantuNapas.setDocument(new batasInput((byte)50).getKata(KetAlatBantuNapas));
        UkuranAirway.setDocument(new batasInput((byte)50).getKata(UkuranAirway));
        WSD.setDocument(new batasInput((byte)100).getKata(WSD));
        CRT.setDocument(new batasInput((byte)5).getKata(CRT));
        KetAksesVaskuler.setDocument(new batasInput((byte)100).getKata(KetAksesVaskuler));
        Pupil.setDocument(new batasInput((byte)100).getKata(Pupil));
        RefleksFisiologis.setDocument(new batasInput((byte)100).getKata(RefleksFisiologis));
        RefleksPatologis.setDocument(new batasInput((byte)100).getKata(RefleksPatologis));
        RangsangMeningeal.setDocument(new batasInput((byte)100).getKata(RangsangMeningeal));
        MukosaMulut.setDocument(new batasInput((byte)50).getKata(MukosaMulut));
        Abdomen.setDocument(new batasInput((byte)50).getKata(Abdomen));
        Peristaltik.setDocument(new batasInput((byte)50).getKata(Peristaltik));
        BAB.setDocument(new batasInput((byte)50).getKata(BAB));
        ProduksiUrin.setDocument(new batasInput((byte)50).getKata(ProduksiUrin));
        IntakeOral.setDocument(new batasInput((byte)6).getOnlyAngka(IntakeOral));
        IntakeParenteral.setDocument(new batasInput((byte)6).getOnlyAngka(IntakeParenteral));
        Kateter.setDocument(new batasInput((byte)50).getKata(Kateter));
        Diet.setDocument(new batasInput((byte)50).getKata(Diet));
        Pergerakan.setDocument(new batasInput((byte)50).getKata(Pergerakan));
        KekuatanOtot.setDocument(new batasInput((byte)50).getKata(KekuatanOtot));
        WarnaKulit.setDocument(new batasInput((byte)50).getKata(WarnaKulit));
        Luka.setDocument(new batasInput((byte)100).getKata(Luka));
        KetKebutuhanSpiritual.setDocument(new batasInput((byte)100).getKata(KetKebutuhanSpiritual));
        KetNilaiKepercayaan.setDocument(new batasInput((byte)100).getKata(KetNilaiKepercayaan));
        KetKendalaBiaya.setDocument(new batasInput((byte)100).getKata(KetKendalaBiaya));
        Laboratorium.setDocument(new batasInput((int)500).getKata(Laboratorium));
        Radiologi.setDocument(new batasInput((int)500).getKata(Radiologi));
        KetPenerjemah.setDocument(new batasInput((byte)30).getKata(KetPenerjemah));
        KetHambatan.setDocument(new batasInput((byte)50).getKata(KetHambatan));
        KetInfoLainnya.setDocument(new batasInput((byte)50).getKata(KetInfoLainnya));
        KetBerisiko.setDocument(new batasInput((byte)100).getKata(KetBerisiko));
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
        jLabel111 = new widget.Label();
        DiagnosisMedis = new widget.TextBox();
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
        KeluhanUtama = new widget.TextBox();
        jLabel118 = new widget.Label();
        LamaKeluhan = new widget.TextBox();
        jLabel119 = new widget.Label();
        jLabel120 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        RiwayatPenyakitSekarang = new widget.TextArea();
        jLabel121 = new widget.Label();
        jLabel122 = new widget.Label();
        RpdAsma = new widget.ComboBox();
        jLabel123 = new widget.Label();
        RpdKejang = new widget.ComboBox();
        jLabel124 = new widget.Label();
        RpdJantungBawaan = new widget.ComboBox();
        jLabel125 = new widget.Label();
        RpdTBC = new widget.ComboBox();
        jLabel126 = new widget.Label();
        RpdThalasemia = new widget.ComboBox();
        jLabel127 = new widget.Label();
        RpdDiare = new widget.ComboBox();
        jLabel128 = new widget.Label();
        RpdDBD = new widget.ComboBox();
        jLabel129 = new widget.Label();
        RpdLainnya = new widget.TextBox();
        jLabel130 = new widget.Label();
        jLabel131 = new widget.Label();
        PernahDirawat = new widget.ComboBox();
        jLabel132 = new widget.Label();
        DirawatKapan = new widget.TextBox();
        jLabel133 = new widget.Label();
        DirawatDimana = new widget.TextBox();
        jLabel134 = new widget.Label();
        DirawatSakit = new widget.TextBox();
        jLabel135 = new widget.Label();
        jLabel136 = new widget.Label();
        RiwayatOperasi = new widget.TextBox();
        jLabel137 = new widget.Label();
        RiwayatTransfusi = new widget.ComboBox();
        jLabel138 = new widget.Label();
        ReaksiTransfusi = new widget.TextBox();
        jLabel139 = new widget.Label();
        jLabel140 = new widget.Label();
        ObatSaatIni = new widget.TextBox();
        jLabel141 = new widget.Label();
        jLabel142 = new widget.Label();
        Alergi = new widget.TextBox();
        jLabel143 = new widget.Label();
        jLabel144 = new widget.Label();
        RpkAsma = new widget.ComboBox();
        jLabel145 = new widget.Label();
        RpkHipertensi = new widget.ComboBox();
        jLabel146 = new widget.Label();
        RpkJantung = new widget.ComboBox();
        jLabel147 = new widget.Label();
        RpkDiabetes = new widget.ComboBox();
        jLabel148 = new widget.Label();
        RpkThalasemia = new widget.ComboBox();
        jLabel149 = new widget.Label();
        RpkTBC = new widget.ComboBox();
        jLabel150 = new widget.Label();
        RpkLainnya = new widget.TextBox();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel151 = new widget.Label();
        jLabel152 = new widget.Label();
        jLabel153 = new widget.Label();
        AnakKe = new widget.TextBox();
        jLabel154 = new widget.Label();
        JumlahSaudara = new widget.TextBox();
        jLabel155 = new widget.Label();
        jLabel156 = new widget.Label();
        UsiaKehamilan = new widget.ComboBox();
        MingguKehamilan = new widget.TextBox();
        jLabel157 = new widget.Label();
        jLabel158 = new widget.Label();
        CaraLahir = new widget.ComboBox();
        jLabel159 = new widget.Label();
        jLabel160 = new widget.Label();
        MenangisSpontan = new widget.ComboBox();
        jLabel161 = new widget.Label();
        BBLahir = new widget.TextBox();
        jLabel162 = new widget.Label();
        jLabel163 = new widget.Label();
        PBLahir = new widget.TextBox();
        jLabel164 = new widget.Label();
        jLabel165 = new widget.Label();
        RiwayatKuning = new widget.ComboBox();
        jLabel166 = new widget.Label();
        jLabel167 = new widget.Label();
        KelainanBawaan = new widget.TextBox();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel168 = new widget.Label();
        jLabel169 = new widget.Label();
        jLabel170 = new widget.Label();
        StatusImunisasi = new widget.ComboBox();
        jLabel171 = new widget.Label();
        jLabel172 = new widget.Label();
        ImunisasiHepatitisB = new widget.ComboBox();
        jLabel173 = new widget.Label();
        ImunisasiBCG = new widget.ComboBox();
        jLabel174 = new widget.Label();
        ImunisasiPolio = new widget.ComboBox();
        jLabel175 = new widget.Label();
        ImunisasiDPT = new widget.ComboBox();
        jLabel176 = new widget.Label();
        ImunisasiCampak = new widget.ComboBox();
        jLabel177 = new widget.Label();
        ImunisasiPCV = new widget.ComboBox();
        jLabel178 = new widget.Label();
        ImunisasiRotavirus = new widget.ComboBox();
        jLabel179 = new widget.Label();
        ImunisasiInfluenza = new widget.ComboBox();
        jLabel180 = new widget.Label();
        ImunisasiLainnya = new widget.TextBox();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel181 = new widget.Label();
        jLabel182 = new widget.Label();
        jLabel183 = new widget.Label();
        UsiaTengkurap = new widget.TextBox();
        jLabel184 = new widget.Label();
        UsiaDuduk = new widget.TextBox();
        jLabel185 = new widget.Label();
        UsiaBerdiri = new widget.TextBox();
        jLabel186 = new widget.Label();
        jLabel187 = new widget.Label();
        UsiaBerjalan = new widget.TextBox();
        jLabel188 = new widget.Label();
        UsiaBicara = new widget.TextBox();
        jLabel189 = new widget.Label();
        UsiaGigiPertama = new widget.TextBox();
        jLabel190 = new widget.Label();
        jLabel191 = new widget.Label();
        ASISampai = new widget.TextBox();
        jLabel192 = new widget.Label();
        SusuFormula = new widget.TextBox();
        jLabel193 = new widget.Label();
        MPASI = new widget.TextBox();
        jLabel194 = new widget.Label();
        jLabel195 = new widget.Label();
        GangguanPerkembangan = new widget.TextBox();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel196 = new widget.Label();
        jLabel197 = new widget.Label();
        jLabel198 = new widget.Label();
        Kesadaran = new widget.ComboBox();
        jLabel199 = new widget.Label();
        GCSE = new widget.TextBox();
        jLabel200 = new widget.Label();
        GCSM = new widget.TextBox();
        jLabel201 = new widget.Label();
        GCSV = new widget.TextBox();
        jLabel202 = new widget.Label();
        TD = new widget.TextBox();
        jLabel203 = new widget.Label();
        jLabel204 = new widget.Label();
        Nadi = new widget.TextBox();
        jLabel205 = new widget.Label();
        jLabel206 = new widget.Label();
        Suhu = new widget.TextBox();
        jLabel207 = new widget.Label();
        jLabel208 = new widget.Label();
        jLabel209 = new widget.Label();
        RR = new widget.TextBox();
        jLabel210 = new widget.Label();
        jLabel211 = new widget.Label();
        SPO2 = new widget.TextBox();
        jLabel212 = new widget.Label();
        jLabel213 = new widget.Label();
        BB = new widget.TextBox();
        jLabel214 = new widget.Label();
        jLabel215 = new widget.Label();
        TB = new widget.TextBox();
        jLabel216 = new widget.Label();
        jLabel217 = new widget.Label();
        LingkarKepala = new widget.TextBox();
        jLabel218 = new widget.Label();
        jLabel219 = new widget.Label();
        LILA = new widget.TextBox();
        jLabel220 = new widget.Label();
        jLabel221 = new widget.Label();
        jLabel222 = new widget.Label();
        StatusFungsional = new widget.ComboBox();
        jLabel223 = new widget.Label();
        jSeparator7 = new javax.swing.JSeparator();
        jLabel224 = new widget.Label();
        jLabel225 = new widget.Label();
        jLabel226 = new widget.Label();
        jLabel227 = new widget.Label();
        BentukDada = new widget.ComboBox();
        jLabel228 = new widget.Label();
        SuaraNapas = new widget.ComboBox();
        jLabel229 = new widget.Label();
        Obstruksi = new widget.ComboBox();
        jLabel230 = new widget.Label();
        JenisNapas = new widget.ComboBox();
        jLabel231 = new widget.Label();
        jLabel232 = new widget.Label();
        IramaNapas = new widget.ComboBox();
        jLabel233 = new widget.Label();
        Batuk = new widget.ComboBox();
        jLabel234 = new widget.Label();
        Sekret = new widget.ComboBox();
        jLabel235 = new widget.Label();
        CupingHidung = new widget.ComboBox();
        jLabel236 = new widget.Label();
        jLabel237 = new widget.Label();
        RetraksiDada = new widget.ComboBox();
        KetRetraksiDada = new widget.TextBox();
        jLabel238 = new widget.Label();
        jLabel239 = new widget.Label();
        AlatBantuNapas = new widget.ComboBox();
        jLabel240 = new widget.Label();
        KetAlatBantuNapas = new widget.TextBox();
        jLabel241 = new widget.Label();
        UkuranAirway = new widget.TextBox();
        jLabel242 = new widget.Label();
        jLabel243 = new widget.Label();
        WSD = new widget.TextBox();
        jLabel244 = new widget.Label();
        jLabel245 = new widget.Label();
        jLabel246 = new widget.Label();
        NadiPerifer = new widget.ComboBox();
        jLabel247 = new widget.Label();
        IramaJantung = new widget.ComboBox();
        jLabel248 = new widget.Label();
        BunyiJantung = new widget.ComboBox();
        jLabel249 = new widget.Label();
        CRT = new widget.TextBox();
        jLabel250 = new widget.Label();
        jLabel251 = new widget.Label();
        jLabel252 = new widget.Label();
        Akral = new widget.ComboBox();
        jLabel253 = new widget.Label();
        Sianosis = new widget.ComboBox();
        jLabel254 = new widget.Label();
        jLabel255 = new widget.Label();
        AksesIVPerifer = new widget.ComboBox();
        jLabel256 = new widget.Label();
        AksesCVC = new widget.ComboBox();
        jLabel257 = new widget.Label();
        AksesArteriLine = new widget.ComboBox();
        jLabel258 = new widget.Label();
        AksesIntraosseus = new widget.ComboBox();
        jLabel259 = new widget.Label();
        KetAksesVaskuler = new widget.TextBox();
        jLabel260 = new widget.Label();
        jLabel261 = new widget.Label();
        jLabel262 = new widget.Label();
        UbunUbun = new widget.ComboBox();
        jLabel263 = new widget.Label();
        Tangis = new widget.ComboBox();
        jLabel264 = new widget.Label();
        Kejang = new widget.ComboBox();
        jLabel265 = new widget.Label();
        Pupil = new widget.TextBox();
        jLabel266 = new widget.Label();
        jLabel267 = new widget.Label();
        RefleksFisiologis = new widget.TextBox();
        jLabel268 = new widget.Label();
        RefleksPatologis = new widget.TextBox();
        jLabel269 = new widget.Label();
        jLabel270 = new widget.Label();
        RangsangMeningeal = new widget.TextBox();
        jLabel271 = new widget.Label();
        jLabel272 = new widget.Label();
        jLabel273 = new widget.Label();
        MukosaMulut = new widget.TextBox();
        jLabel274 = new widget.Label();
        Abdomen = new widget.TextBox();
        jLabel275 = new widget.Label();
        Peristaltik = new widget.TextBox();
        jLabel276 = new widget.Label();
        jLabel277 = new widget.Label();
        SelangMakan = new widget.ComboBox();
        jLabel278 = new widget.Label();
        BAB = new widget.TextBox();
        jLabel279 = new widget.Label();
        Diet = new widget.TextBox();
        jLabel280 = new widget.Label();
        jLabel281 = new widget.Label();
        ProduksiUrin = new widget.TextBox();
        jLabel282 = new widget.Label();
        IntakeOral = new widget.TextBox();
        jLabel283 = new widget.Label();
        jLabel284 = new widget.Label();
        IntakeParenteral = new widget.TextBox();
        jLabel285 = new widget.Label();
        jLabel286 = new widget.Label();
        Kateter = new widget.TextBox();
        jLabel287 = new widget.Label();
        jLabel288 = new widget.Label();
        jLabel289 = new widget.Label();
        Pergerakan = new widget.TextBox();
        jLabel290 = new widget.Label();
        KekuatanOtot = new widget.TextBox();
        jLabel291 = new widget.Label();
        TurgorKulit = new widget.ComboBox();
        jLabel292 = new widget.Label();
        jLabel293 = new widget.Label();
        WarnaKulit = new widget.TextBox();
        jLabel294 = new widget.Label();
        Luka = new widget.TextBox();
        jSeparator8 = new javax.swing.JSeparator();
        jLabel295 = new widget.Label();
        jLabel296 = new widget.Label();
        jLabel297 = new widget.Label();
        ResponAnak = new widget.ComboBox();
        jLabel298 = new widget.Label();
        KecemasanOrangTua = new widget.ComboBox();
        jLabel299 = new widget.Label();
        TinggalDengan = new widget.ComboBox();
        jLabel300 = new widget.Label();
        jLabel301 = new widget.Label();
        Agama = new widget.TextBox();
        jLabel302 = new widget.Label();
        KebutuhanSpiritual = new widget.ComboBox();
        KetKebutuhanSpiritual = new widget.TextBox();
        jLabel303 = new widget.Label();
        jLabel304 = new widget.Label();
        NilaiKepercayaan = new widget.ComboBox();
        KetNilaiKepercayaan = new widget.TextBox();
        jLabel305 = new widget.Label();
        jLabel306 = new widget.Label();
        Pekerjaan = new widget.TextBox();
        jLabel307 = new widget.Label();
        CaraBayar = new widget.TextBox();
        jLabel308 = new widget.Label();
        KendalaBiaya = new widget.ComboBox();
        KetKendalaBiaya = new widget.TextBox();
        jSeparator9 = new javax.swing.JSeparator();
        jLabel309 = new widget.Label();
        jLabel310 = new widget.Label();
        jLabel311 = new widget.Label();
        scrollPane2 = new widget.ScrollPane();
        Laboratorium = new widget.TextArea();
        jLabel312 = new widget.Label();
        jLabel313 = new widget.Label();
        scrollPane3 = new widget.ScrollPane();
        Radiologi = new widget.TextArea();
        jSeparator10 = new javax.swing.JSeparator();
        jLabel314 = new widget.Label();
        jLabel315 = new widget.Label();
        jLabel316 = new widget.Label();
        Bahasa = new widget.TextBox();
        jLabel317 = new widget.Label();
        Penerjemah = new widget.ComboBox();
        KetPenerjemah = new widget.TextBox();
        jLabel318 = new widget.Label();
        PendidikanOrangTua = new widget.ComboBox();
        jLabel319 = new widget.Label();
        jLabel320 = new widget.Label();
        HambatanBahasa = new widget.ComboBox();
        jLabel321 = new widget.Label();
        HambatanCemas = new widget.ComboBox();
        jLabel322 = new widget.Label();
        HambatanKognitif = new widget.ComboBox();
        jLabel323 = new widget.Label();
        HambatanPendengaran = new widget.ComboBox();
        jLabel324 = new widget.Label();
        HambatanPenglihatan = new widget.ComboBox();
        HambatanEmosi = new widget.ComboBox();
        jLabel325 = new widget.Label();
        jLabel326 = new widget.Label();
        HambatanButaHuruf = new widget.ComboBox();
        jLabel327 = new widget.Label();
        HambatanBudaya = new widget.ComboBox();
        jLabel328 = new widget.Label();
        KetHambatan = new widget.TextBox();
        jLabel329 = new widget.Label();
        jLabel330 = new widget.Label();
        BelajarMenulis = new widget.ComboBox();
        jLabel331 = new widget.Label();
        BelajarDiskusi = new widget.ComboBox();
        jLabel332 = new widget.Label();
        BelajarMendengar = new widget.ComboBox();
        jLabel333 = new widget.Label();
        BelajarDemonstrasi = new widget.ComboBox();
        jLabel334 = new widget.Label();
        BelajarMembaca = new widget.ComboBox();
        jLabel335 = new widget.Label();
        BelajarAudioVisual = new widget.ComboBox();
        jLabel336 = new widget.Label();
        jLabel337 = new widget.Label();
        jLabel900 = new widget.Label();
        InfoProsesPenyakit = new widget.ComboBox();
        jLabel338 = new widget.Label();
        InfoTerapiObat = new widget.ComboBox();
        jLabel339 = new widget.Label();
        InfoPerawatanRumah = new widget.ComboBox();
        jLabel340 = new widget.Label();
        jLabel341 = new widget.Label();
        KetInfoLainnya = new widget.TextBox();
        jSeparator11 = new javax.swing.JSeparator();
        jLabel342 = new widget.Label();
        jLabel343 = new widget.Label();
        jLabel344 = new widget.Label();
        SkalaHD1 = new widget.ComboBox();
        jLabel345 = new widget.Label();
        NilaiHD1 = new widget.TextBox();
        jLabel346 = new widget.Label();
        jLabel347 = new widget.Label();
        SkalaHD2 = new widget.ComboBox();
        jLabel348 = new widget.Label();
        NilaiHD2 = new widget.TextBox();
        jLabel349 = new widget.Label();
        jLabel350 = new widget.Label();
        SkalaHD3 = new widget.ComboBox();
        jLabel351 = new widget.Label();
        NilaiHD3 = new widget.TextBox();
        jLabel352 = new widget.Label();
        jLabel353 = new widget.Label();
        SkalaHD4 = new widget.ComboBox();
        jLabel354 = new widget.Label();
        NilaiHD4 = new widget.TextBox();
        jLabel355 = new widget.Label();
        jLabel356 = new widget.Label();
        SkalaHD5 = new widget.ComboBox();
        jLabel357 = new widget.Label();
        NilaiHD5 = new widget.TextBox();
        jLabel358 = new widget.Label();
        jLabel359 = new widget.Label();
        SkalaHD6 = new widget.ComboBox();
        jLabel360 = new widget.Label();
        NilaiHD6 = new widget.TextBox();
        jLabel361 = new widget.Label();
        jLabel362 = new widget.Label();
        SkalaHD7 = new widget.ComboBox();
        jLabel363 = new widget.Label();
        NilaiHD7 = new widget.TextBox();
        jLabel364 = new widget.Label();
        jLabel365 = new widget.Label();
        TotalHD = new widget.TextBox();
        jLabel366 = new widget.Label();
        KategoriHD = new widget.TextBox();
        jSeparator12 = new javax.swing.JSeparator();
        jLabel367 = new widget.Label();
        jLabel368 = new widget.Label();
        jLabel369 = new widget.Label();
        SkalaSK1 = new widget.ComboBox();
        jLabel370 = new widget.Label();
        NilaiSK1 = new widget.TextBox();
        jLabel371 = new widget.Label();
        jLabel372 = new widget.Label();
        jLabel373 = new widget.Label();
        SkalaSK2 = new widget.ComboBox();
        jLabel374 = new widget.Label();
        NilaiSK2 = new widget.TextBox();
        jLabel375 = new widget.Label();
        jLabel376 = new widget.Label();
        jLabel377 = new widget.Label();
        SkalaSK3 = new widget.ComboBox();
        jLabel378 = new widget.Label();
        NilaiSK3 = new widget.TextBox();
        jLabel379 = new widget.Label();
        jLabel380 = new widget.Label();
        jLabel381 = new widget.Label();
        SkalaSK4 = new widget.ComboBox();
        jLabel382 = new widget.Label();
        NilaiSK4 = new widget.TextBox();
        jLabel383 = new widget.Label();
        jLabel384 = new widget.Label();
        jLabel385 = new widget.Label();
        TotalSK = new widget.TextBox();
        jLabel386 = new widget.Label();
        KategoriSK = new widget.TextBox();
        jLabel387 = new widget.Label();
        jLabel388 = new widget.Label();
        BerisikoDiareKronik = new widget.ComboBox();
        jLabel389 = new widget.Label();
        BerisikoPJB = new widget.ComboBox();
        jLabel390 = new widget.Label();
        BerisikoHIV = new widget.ComboBox();
        jLabel391 = new widget.Label();
        BerisikoKanker = new widget.ComboBox();
        jLabel392 = new widget.Label();
        BerisikoHatiKronik = new widget.ComboBox();
        jLabel393 = new widget.Label();
        BerisikoGinjalKronik = new widget.ComboBox();
        jLabel394 = new widget.Label();
        BerisikoTBParu = new widget.ComboBox();
        jLabel395 = new widget.Label();
        BerisikoKelainanMulut = new widget.ComboBox();
        jLabel396 = new widget.Label();
        BerisikoTrauma = new widget.ComboBox();
        jLabel397 = new widget.Label();
        BerisikoMetabolik = new widget.ComboBox();
        jLabel398 = new widget.Label();
        BerisikoRetardasiMental = new widget.ComboBox();
        jLabel399 = new widget.Label();
        BerisikoKeterlambatanPerkembangan = new widget.ComboBox();
        jLabel400 = new widget.Label();
        BerisikoOperasiMayor = new widget.ComboBox();
        jLabel401 = new widget.Label();
        BerisikoStoma = new widget.ComboBox();
        jLabel402 = new widget.Label();
        BerisikoLukaBakar = new widget.ComboBox();
        jLabel403 = new widget.Label();
        KetBerisiko = new widget.TextBox();
        jLabel404 = new widget.Label();
        jLabel405 = new widget.Label();
        DiberitahukanGizi = new widget.ComboBox();
        jLabel406 = new widget.Label();
        JamDiberitahukanGizi = new widget.TextBox();
        jLabel407 = new widget.Label();
        DibacaAhliGizi = new widget.ComboBox();
        jLabel408 = new widget.Label();
        JamDibacaAhliGizi = new widget.TextBox();
        jSeparator13 = new javax.swing.JSeparator();
        jLabel409 = new widget.Label();
        jSeparator15 = new javax.swing.JSeparator();
        PanelWall = new usu.widget.glass.PanelGlass();
        jLabel410 = new widget.Label();
        jLabel411 = new widget.Label();
        KeluhanNyeri = new widget.ComboBox();
        jLabel412 = new widget.Label();
        AlatUkurNyeri = new widget.ComboBox();
        jLabel413 = new widget.Label();
        SkalaNyeri = new widget.TextBox();
        jLabel414 = new widget.Label();
        KategoriNyeri = new widget.ComboBox();
        jLabel415 = new widget.Label();
        jLabel416 = new widget.Label();
        jLabel417 = new widget.Label();
        jLabel418 = new widget.Label();
        jLabel419 = new widget.Label();
        LokasiNyeri = new widget.TextBox();
        jLabel420 = new widget.Label();
        LamaNyeri = new widget.ComboBox();
        jLabel421 = new widget.Label();
        jLabel422 = new widget.Label();
        PeringanNyeriKompres = new widget.ComboBox();
        jLabel423 = new widget.Label();
        PeringanNyeriDigendong = new widget.ComboBox();
        jLabel424 = new widget.Label();
        PeringanNyeriMinumObat = new widget.ComboBox();
        jLabel425 = new widget.Label();
        PeringanNyeriPosisi = new widget.ComboBox();
        jLabel426 = new widget.Label();
        KetPeringanNyeri = new widget.TextBox();
        jSeparator14 = new javax.swing.JSeparator();
        jLabel427 = new widget.Label();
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
        jLabel901 = new widget.Label();
        jLabel902 = new widget.Label();
        jLabel903 = new widget.Label();
        jLabel904 = new widget.Label();
        jLabel905 = new widget.Label();
        jLabel906 = new widget.Label();
        jLabel907 = new widget.Label();
        jLabel908 = new widget.Label();
        jLabel909 = new widget.Label();
        jLabel910 = new widget.Label();
        jLabel911 = new widget.Label();
        jLabel912 = new widget.Label();
        jLabel913 = new widget.Label();
        jLabel914 = new widget.Label();
        jLabel915 = new widget.Label();
        jLabel916 = new widget.Label();
        jLabel917 = new widget.Label();
        jLabel918 = new widget.Label();
        jLabel919 = new widget.Label();
        jLabel920 = new widget.Label();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pengkajian Awal Keperawatan Intensif Anak (PICU) ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(870, 3313));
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
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "27-12-2026 08:46:50" }));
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

        CaraMasuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "IGD", "IRJ", "Rujukan", "Lainnya" }));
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
        KetAnamnesis.setBounds(412, 70, 134, 23);

        jLabel110.setText(":");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(0, 150, 129, 23);

        jLabel111.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel111.setText("Diagnosis Medis");
        jLabel111.setName("jLabel111"); // NOI18N
        FormInput.add(jLabel111);
        jLabel111.setBounds(44, 150, 94, 23);

        DiagnosisMedis.setFocusTraversalPolicyProvider(true);
        DiagnosisMedis.setName("DiagnosisMedis"); // NOI18N
        DiagnosisMedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisMedisKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosisMedis);
        DiagnosisMedis.setBounds(133, 150, 721, 23);

        jLabel113.setText("Saat Tiba :");
        jLabel113.setName("jLabel113"); // NOI18N
        FormInput.add(jLabel113);
        jLabel113.setBounds(0, 100, 70, 23);

        KondisiTiba.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Jalan", "Digendong", "Kursi Roda", "Tempat Tidur/Brankar", "Lainnya" }));
        KondisiTiba.setName("KondisiTiba"); // NOI18N
        KondisiTiba.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KondisiTibaKeyPressed(evt);
            }
        });
        FormInput.add(KondisiTiba);
        KondisiTiba.setBounds(74, 100, 135, 23);

        KetKondisiTiba.setFocusTraversalPolicyProvider(true);
        KetKondisiTiba.setName("KetKondisiTiba"); // NOI18N
        KetKondisiTiba.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKondisiTibaKeyPressed(evt);
            }
        });
        FormInput.add(KetKondisiTiba);
        KetKondisiTiba.setBounds(212, 100, 180, 23);

        jLabel114.setText("Macam Kasus :");
        jLabel114.setName("jLabel114"); // NOI18N
        FormInput.add(jLabel114);
        jLabel114.setBounds(396, 100, 100, 23);

        KasusTrauma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Non Trauma", "KLL", "KDRT/Child Abuse", "Jatuh", "Lainnya" }));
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

        jLabel116.setText(":");
        jLabel116.setName("jLabel116"); // NOI18N
        FormInput.add(jLabel116);
        jLabel116.setBounds(0, 180, 126, 23);

        jLabel117.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel117.setText("Keluhan Utama");
        jLabel117.setName("jLabel117"); // NOI18N
        FormInput.add(jLabel117);
        jLabel117.setBounds(44, 180, 90, 23);

        KeluhanUtama.setFocusTraversalPolicyProvider(true);
        KeluhanUtama.setName("KeluhanUtama"); // NOI18N
        KeluhanUtama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanUtamaKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanUtama);
        KeluhanUtama.setBounds(130, 180, 302, 23);

        jLabel118.setText("Lama Keluhan :");
        jLabel118.setName("jLabel118"); // NOI18N
        FormInput.add(jLabel118);
        jLabel118.setBounds(462, 180, 86, 23);

        LamaKeluhan.setFocusTraversalPolicyProvider(true);
        LamaKeluhan.setName("LamaKeluhan"); // NOI18N
        LamaKeluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaKeluhanKeyPressed(evt);
            }
        });
        FormInput.add(LamaKeluhan);
        LamaKeluhan.setBounds(552, 180, 302, 23);

        jLabel119.setText(":");
        jLabel119.setName("jLabel119"); // NOI18N
        FormInput.add(jLabel119);
        jLabel119.setBounds(0, 210, 183, 23);

        jLabel120.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel120.setText("Riwayat Penyakit Sekarang");
        jLabel120.setName("jLabel120"); // NOI18N
        FormInput.add(jLabel120);
        jLabel120.setBounds(44, 210, 147, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        RiwayatPenyakitSekarang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        RiwayatPenyakitSekarang.setColumns(20);
        RiwayatPenyakitSekarang.setRows(5);
        RiwayatPenyakitSekarang.setName("RiwayatPenyakitSekarang"); // NOI18N
        RiwayatPenyakitSekarang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatPenyakitSekarangKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(RiwayatPenyakitSekarang);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(187, 210, 667, 43);

        jLabel121.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel121.setText("Riwayat Penyakit Dahulu :");
        jLabel121.setName("jLabel121"); // NOI18N
        FormInput.add(jLabel121);
        jLabel121.setBounds(44, 260, 400, 23);

        jLabel122.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel122.setText("Asma");
        jLabel122.setName("jLabel122"); // NOI18N
        FormInput.add(jLabel122);
        jLabel122.setBounds(99, 280, 43, 23);

        RpdAsma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdAsma.setName("RpdAsma"); // NOI18N
        RpdAsma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdAsmaKeyPressed(evt);
            }
        });
        FormInput.add(RpdAsma);
        RpdAsma.setBounds(138, 280, 70, 23);

        jLabel123.setText("Kejang/Epilepsi :");
        jLabel123.setName("jLabel123"); // NOI18N
        FormInput.add(jLabel123);
        jLabel123.setBounds(244, 280, 92, 23);

        RpdKejang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdKejang.setName("RpdKejang"); // NOI18N
        RpdKejang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdKejangKeyPressed(evt);
            }
        });
        FormInput.add(RpdKejang);
        RpdKejang.setBounds(340, 280, 70, 23);

        jLabel124.setText("Jantung Bawaan :");
        jLabel124.setName("jLabel124"); // NOI18N
        FormInput.add(jLabel124);
        jLabel124.setBounds(446, 280, 97, 23);

        RpdJantungBawaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdJantungBawaan.setName("RpdJantungBawaan"); // NOI18N
        RpdJantungBawaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdJantungBawaanKeyPressed(evt);
            }
        });
        FormInput.add(RpdJantungBawaan);
        RpdJantungBawaan.setBounds(547, 280, 70, 23);

        jLabel125.setText("TBC :");
        jLabel125.setName("jLabel125"); // NOI18N
        FormInput.add(jLabel125);
        jLabel125.setBounds(653, 280, 37, 23);

        RpdTBC.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdTBC.setName("RpdTBC"); // NOI18N
        RpdTBC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdTBCKeyPressed(evt);
            }
        });
        FormInput.add(RpdTBC);
        RpdTBC.setBounds(694, 280, 70, 23);

        jLabel126.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel126.setText("Thalasemia");
        jLabel126.setName("jLabel126"); // NOI18N
        FormInput.add(jLabel126);
        jLabel126.setBounds(99, 310, 71, 23);

        RpdThalasemia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdThalasemia.setName("RpdThalasemia"); // NOI18N
        RpdThalasemia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdThalasemiaKeyPressed(evt);
            }
        });
        FormInput.add(RpdThalasemia);
        RpdThalasemia.setBounds(166, 310, 70, 23);

        jLabel127.setText("Diare :");
        jLabel127.setName("jLabel127"); // NOI18N
        FormInput.add(jLabel127);
        jLabel127.setBounds(266, 310, 43, 23);

        RpdDiare.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdDiare.setName("RpdDiare"); // NOI18N
        RpdDiare.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdDiareKeyPressed(evt);
            }
        });
        FormInput.add(RpdDiare);
        RpdDiare.setBounds(313, 310, 70, 23);

        jLabel128.setText("DBD :");
        jLabel128.setName("jLabel128"); // NOI18N
        FormInput.add(jLabel128);
        jLabel128.setBounds(413, 310, 39, 23);

        RpdDBD.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpdDBD.setName("RpdDBD"); // NOI18N
        RpdDBD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdDBDKeyPressed(evt);
            }
        });
        FormInput.add(RpdDBD);
        RpdDBD.setBounds(456, 310, 70, 23);

        jLabel129.setText("Lain-lain :");
        jLabel129.setName("jLabel129"); // NOI18N
        FormInput.add(jLabel129);
        jLabel129.setBounds(556, 310, 58, 23);

        RpdLainnya.setFocusTraversalPolicyProvider(true);
        RpdLainnya.setName("RpdLainnya"); // NOI18N
        RpdLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpdLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(RpdLainnya);
        RpdLainnya.setBounds(618, 310, 236, 23);

        jLabel130.setText(":");
        jLabel130.setName("jLabel130"); // NOI18N
        FormInput.add(jLabel130);
        jLabel130.setBounds(0, 340, 127, 23);

        jLabel131.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel131.setText("Pernah Dirawat");
        jLabel131.setName("jLabel131"); // NOI18N
        FormInput.add(jLabel131);
        jLabel131.setBounds(44, 340, 91, 23);

        PernahDirawat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PernahDirawat.setName("PernahDirawat"); // NOI18N
        PernahDirawat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PernahDirawatKeyPressed(evt);
            }
        });
        FormInput.add(PernahDirawat);
        PernahDirawat.setBounds(131, 340, 70, 23);

        jLabel132.setText("Kapan :");
        jLabel132.setName("jLabel132"); // NOI18N
        FormInput.add(jLabel132);
        jLabel132.setBounds(231, 340, 48, 23);

        DirawatKapan.setFocusTraversalPolicyProvider(true);
        DirawatKapan.setName("DirawatKapan"); // NOI18N
        DirawatKapan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DirawatKapanKeyPressed(evt);
            }
        });
        FormInput.add(DirawatKapan);
        DirawatKapan.setBounds(283, 340, 109, 23);

        jLabel133.setText("Dimana :");
        jLabel133.setName("jLabel133"); // NOI18N
        FormInput.add(jLabel133);
        jLabel133.setBounds(422, 340, 54, 23);

        DirawatDimana.setFocusTraversalPolicyProvider(true);
        DirawatDimana.setName("DirawatDimana"); // NOI18N
        DirawatDimana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DirawatDimanaKeyPressed(evt);
            }
        });
        FormInput.add(DirawatDimana);
        DirawatDimana.setBounds(480, 340, 109, 23);

        jLabel134.setText("Sakit Apa :");
        jLabel134.setName("jLabel134"); // NOI18N
        FormInput.add(jLabel134);
        jLabel134.setBounds(619, 340, 63, 23);

        DirawatSakit.setFocusTraversalPolicyProvider(true);
        DirawatSakit.setName("DirawatSakit"); // NOI18N
        DirawatSakit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DirawatSakitKeyPressed(evt);
            }
        });
        FormInput.add(DirawatSakit);
        DirawatSakit.setBounds(686, 340, 168, 23);

        jLabel135.setText(":");
        jLabel135.setName("jLabel135"); // NOI18N
        FormInput.add(jLabel135);
        jLabel135.setBounds(0, 370, 130, 23);

        jLabel136.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel136.setText("Riwayat Operasi");
        jLabel136.setName("jLabel136"); // NOI18N
        FormInput.add(jLabel136);
        jLabel136.setBounds(44, 370, 94, 23);

        RiwayatOperasi.setFocusTraversalPolicyProvider(true);
        RiwayatOperasi.setName("RiwayatOperasi"); // NOI18N
        RiwayatOperasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatOperasiKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatOperasi);
        RiwayatOperasi.setBounds(134, 370, 251, 23);

        jLabel137.setText("Riwayat Transfusi :");
        jLabel137.setName("jLabel137"); // NOI18N
        FormInput.add(jLabel137);
        jLabel137.setBounds(415, 370, 103, 23);

        RiwayatTransfusi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatTransfusi.setName("RiwayatTransfusi"); // NOI18N
        RiwayatTransfusi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatTransfusiKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatTransfusi);
        RiwayatTransfusi.setBounds(522, 370, 70, 23);

        jLabel138.setText("Reaksi :");
        jLabel138.setName("jLabel138"); // NOI18N
        FormInput.add(jLabel138);
        jLabel138.setBounds(622, 370, 49, 23);

        ReaksiTransfusi.setFocusTraversalPolicyProvider(true);
        ReaksiTransfusi.setName("ReaksiTransfusi"); // NOI18N
        ReaksiTransfusi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ReaksiTransfusiKeyPressed(evt);
            }
        });
        FormInput.add(ReaksiTransfusi);
        ReaksiTransfusi.setBounds(675, 370, 179, 23);

        jLabel139.setText(":");
        jLabel139.setName("jLabel139"); // NOI18N
        FormInput.add(jLabel139);
        jLabel139.setBounds(0, 400, 199, 23);

        jLabel140.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel140.setText("Obat Yang Saat Ini Digunakan");
        jLabel140.setName("jLabel140"); // NOI18N
        FormInput.add(jLabel140);
        jLabel140.setBounds(44, 400, 163, 23);

        ObatSaatIni.setFocusTraversalPolicyProvider(true);
        ObatSaatIni.setName("ObatSaatIni"); // NOI18N
        ObatSaatIni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ObatSaatIniKeyPressed(evt);
            }
        });
        FormInput.add(ObatSaatIni);
        ObatSaatIni.setBounds(203, 400, 651, 23);

        jLabel141.setText(":");
        jLabel141.setName("jLabel141"); // NOI18N
        FormInput.add(jLabel141);
        jLabel141.setBounds(0, 430, 196, 23);

        jLabel142.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel142.setText("Riwayat Alergi Obat/Makanan");
        jLabel142.setName("jLabel142"); // NOI18N
        FormInput.add(jLabel142);
        jLabel142.setBounds(44, 430, 160, 23);

        Alergi.setFocusTraversalPolicyProvider(true);
        Alergi.setName("Alergi"); // NOI18N
        Alergi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlergiKeyPressed(evt);
            }
        });
        FormInput.add(Alergi);
        Alergi.setBounds(200, 430, 654, 23);

        jLabel143.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel143.setText("Riwayat Penyakit Keluarga :");
        jLabel143.setName("jLabel143"); // NOI18N
        FormInput.add(jLabel143);
        jLabel143.setBounds(44, 460, 400, 23);

        jLabel144.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel144.setText("Asma");
        jLabel144.setName("jLabel144"); // NOI18N
        FormInput.add(jLabel144);
        jLabel144.setBounds(99, 480, 43, 23);

        RpkAsma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkAsma.setName("RpkAsma"); // NOI18N
        RpkAsma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkAsmaKeyPressed(evt);
            }
        });
        FormInput.add(RpkAsma);
        RpkAsma.setBounds(138, 480, 70, 23);

        jLabel145.setText("Hipertensi :");
        jLabel145.setName("jLabel145"); // NOI18N
        FormInput.add(jLabel145);
        jLabel145.setBounds(244, 480, 66, 23);

        RpkHipertensi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkHipertensi.setName("RpkHipertensi"); // NOI18N
        RpkHipertensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkHipertensiKeyPressed(evt);
            }
        });
        FormInput.add(RpkHipertensi);
        RpkHipertensi.setBounds(314, 480, 70, 23);

        jLabel146.setText("Jantung :");
        jLabel146.setName("jLabel146"); // NOI18N
        FormInput.add(jLabel146);
        jLabel146.setBounds(420, 480, 56, 23);

        RpkJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkJantung.setName("RpkJantung"); // NOI18N
        RpkJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkJantungKeyPressed(evt);
            }
        });
        FormInput.add(RpkJantung);
        RpkJantung.setBounds(480, 480, 70, 23);

        jLabel147.setText("Diabetes Melitus :");
        jLabel147.setName("jLabel147"); // NOI18N
        FormInput.add(jLabel147);
        jLabel147.setBounds(586, 480, 97, 23);

        RpkDiabetes.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkDiabetes.setName("RpkDiabetes"); // NOI18N
        RpkDiabetes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkDiabetesKeyPressed(evt);
            }
        });
        FormInput.add(RpkDiabetes);
        RpkDiabetes.setBounds(687, 480, 70, 23);

        jLabel148.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel148.setText("Thalasemia");
        jLabel148.setName("jLabel148"); // NOI18N
        FormInput.add(jLabel148);
        jLabel148.setBounds(99, 510, 71, 23);

        RpkThalasemia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkThalasemia.setName("RpkThalasemia"); // NOI18N
        RpkThalasemia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkThalasemiaKeyPressed(evt);
            }
        });
        FormInput.add(RpkThalasemia);
        RpkThalasemia.setBounds(166, 510, 70, 23);

        jLabel149.setText("TBC :");
        jLabel149.setName("jLabel149"); // NOI18N
        FormInput.add(jLabel149);
        jLabel149.setBounds(266, 510, 37, 23);

        RpkTBC.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RpkTBC.setName("RpkTBC"); // NOI18N
        RpkTBC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkTBCKeyPressed(evt);
            }
        });
        FormInput.add(RpkTBC);
        RpkTBC.setBounds(307, 510, 70, 23);

        jLabel150.setText("Lain-lain :");
        jLabel150.setName("jLabel150"); // NOI18N
        FormInput.add(jLabel150);
        jLabel150.setBounds(407, 510, 58, 23);

        RpkLainnya.setFocusTraversalPolicyProvider(true);
        RpkLainnya.setName("RpkLainnya"); // NOI18N
        RpkLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RpkLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(RpkLainnya);
        RpkLainnya.setBounds(469, 510, 385, 23);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 540, 880, 1);

        jLabel151.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel151.setText("II. RIWAYAT KEHAMILAN DAN KELAHIRAN");
        jLabel151.setName("jLabel151"); // NOI18N
        FormInput.add(jLabel151);
        jLabel151.setBounds(10, 540, 380, 23);

        jLabel152.setText(":");
        jLabel152.setName("jLabel152"); // NOI18N
        FormInput.add(jLabel152);
        jLabel152.setBounds(0, 560, 92, 23);

        jLabel153.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel153.setText("Anak Ke");
        jLabel153.setName("jLabel153"); // NOI18N
        FormInput.add(jLabel153);
        jLabel153.setBounds(44, 560, 56, 23);

        AnakKe.setFocusTraversalPolicyProvider(true);
        AnakKe.setName("AnakKe"); // NOI18N
        AnakKe.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AnakKeKeyPressed(evt);
            }
        });
        FormInput.add(AnakKe);
        AnakKe.setBounds(96, 560, 35, 23);

        jLabel154.setText("Dari :");
        jLabel154.setName("jLabel154"); // NOI18N
        FormInput.add(jLabel154);
        jLabel154.setBounds(167, 560, 37, 23);

        JumlahSaudara.setFocusTraversalPolicyProvider(true);
        JumlahSaudara.setName("JumlahSaudara"); // NOI18N
        JumlahSaudara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JumlahSaudaraKeyPressed(evt);
            }
        });
        FormInput.add(JumlahSaudara);
        JumlahSaudara.setBounds(208, 560, 35, 23);

        jLabel155.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel155.setText("Bersaudara");
        jLabel155.setName("jLabel155"); // NOI18N
        FormInput.add(jLabel155);
        jLabel155.setBounds(245, 560, 59, 23);

        jLabel156.setText("Usia Kehamilan :");
        jLabel156.setName("jLabel156"); // NOI18N
        FormInput.add(jLabel156);
        jLabel156.setBounds(340, 560, 92, 23);

        UsiaKehamilan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Aterm", "Preterm", "Postterm" }));
        UsiaKehamilan.setName("UsiaKehamilan"); // NOI18N
        UsiaKehamilan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsiaKehamilanKeyPressed(evt);
            }
        });
        FormInput.add(UsiaKehamilan);
        UsiaKehamilan.setBounds(436, 560, 85, 23);

        MingguKehamilan.setFocusTraversalPolicyProvider(true);
        MingguKehamilan.setName("MingguKehamilan"); // NOI18N
        MingguKehamilan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MingguKehamilanKeyPressed(evt);
            }
        });
        FormInput.add(MingguKehamilan);
        MingguKehamilan.setBounds(524, 560, 35, 23);

        jLabel157.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel157.setText("Minggu");
        jLabel157.setName("jLabel157"); // NOI18N
        FormInput.add(jLabel157);
        jLabel157.setBounds(561, 560, 39, 23);

        jLabel158.setText("Cara Lahir :");
        jLabel158.setName("jLabel158"); // NOI18N
        FormInput.add(jLabel158);
        jLabel158.setBounds(636, 560, 67, 23);

        CaraLahir.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Spontan", "Sectio Caesarea", "Vakum", "Forsep" }));
        CaraLahir.setName("CaraLahir"); // NOI18N
        CaraLahir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CaraLahirKeyPressed(evt);
            }
        });
        FormInput.add(CaraLahir);
        CaraLahir.setBounds(707, 560, 120, 23);

        jLabel159.setText(":");
        jLabel159.setName("jLabel159"); // NOI18N
        FormInput.add(jLabel159);
        jLabel159.setBounds(0, 590, 141, 23);

        jLabel160.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel160.setText("Menangis Spontan");
        jLabel160.setName("jLabel160"); // NOI18N
        FormInput.add(jLabel160);
        jLabel160.setBounds(44, 590, 105, 23);

        MenangisSpontan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak" }));
        MenangisSpontan.setName("MenangisSpontan"); // NOI18N
        MenangisSpontan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenangisSpontanKeyPressed(evt);
            }
        });
        FormInput.add(MenangisSpontan);
        MenangisSpontan.setBounds(145, 590, 70, 23);

        jLabel161.setText("BB Lahir :");
        jLabel161.setName("jLabel161"); // NOI18N
        FormInput.add(jLabel161);
        jLabel161.setBounds(251, 590, 58, 23);

        BBLahir.setFocusTraversalPolicyProvider(true);
        BBLahir.setName("BBLahir"); // NOI18N
        BBLahir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBLahirKeyPressed(evt);
            }
        });
        FormInput.add(BBLahir);
        BBLahir.setBounds(313, 590, 50, 23);

        jLabel162.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel162.setText("Gram");
        jLabel162.setName("jLabel162"); // NOI18N
        FormInput.add(jLabel162);
        jLabel162.setBounds(365, 590, 30, 23);

        jLabel163.setText("PB Lahir :");
        jLabel163.setName("jLabel163"); // NOI18N
        FormInput.add(jLabel163);
        jLabel163.setBounds(431, 590, 57, 23);

        PBLahir.setFocusTraversalPolicyProvider(true);
        PBLahir.setName("PBLahir"); // NOI18N
        PBLahir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PBLahirKeyPressed(evt);
            }
        });
        FormInput.add(PBLahir);
        PBLahir.setBounds(492, 590, 45, 23);

        jLabel164.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel164.setText("Cm");
        jLabel164.setName("jLabel164"); // NOI18N
        FormInput.add(jLabel164);
        jLabel164.setBounds(539, 590, 20, 23);

        jLabel165.setText("Riwayat Kuning :");
        jLabel165.setName("jLabel165"); // NOI18N
        FormInput.add(jLabel165);
        jLabel165.setBounds(595, 590, 92, 23);

        RiwayatKuning.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RiwayatKuning.setName("RiwayatKuning"); // NOI18N
        RiwayatKuning.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatKuningKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatKuning);
        RiwayatKuning.setBounds(691, 590, 70, 23);

        jLabel166.setText(":");
        jLabel166.setName("jLabel166"); // NOI18N
        FormInput.add(jLabel166);
        jLabel166.setBounds(0, 620, 135, 23);

        jLabel167.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel167.setText("Kelainan Bawaan");
        jLabel167.setName("jLabel167"); // NOI18N
        FormInput.add(jLabel167);
        jLabel167.setBounds(44, 620, 99, 23);

        KelainanBawaan.setFocusTraversalPolicyProvider(true);
        KelainanBawaan.setName("KelainanBawaan"); // NOI18N
        KelainanBawaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelainanBawaanKeyPressed(evt);
            }
        });
        FormInput.add(KelainanBawaan);
        KelainanBawaan.setBounds(139, 620, 715, 23);

        jSeparator4.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator4.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator4.setName("jSeparator4"); // NOI18N
        FormInput.add(jSeparator4);
        jSeparator4.setBounds(0, 650, 880, 1);

        jLabel168.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel168.setText("III. RIWAYAT IMUNISASI");
        jLabel168.setName("jLabel168"); // NOI18N
        FormInput.add(jLabel168);
        jLabel168.setBounds(10, 650, 380, 23);

        jLabel169.setText(":");
        jLabel169.setName("jLabel169"); // NOI18N
        FormInput.add(jLabel169);
        jLabel169.setBounds(0, 670, 132, 23);

        jLabel170.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel170.setText("Status Imunisasi");
        jLabel170.setName("jLabel170"); // NOI18N
        FormInput.add(jLabel170);
        jLabel170.setBounds(44, 670, 96, 23);

        StatusImunisasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Lengkap Sesuai Usia", "Tidak Lengkap", "Tidak Pernah", "Tidak Tahu" }));
        StatusImunisasi.setName("StatusImunisasi"); // NOI18N
        StatusImunisasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusImunisasiKeyPressed(evt);
            }
        });
        FormInput.add(StatusImunisasi);
        StatusImunisasi.setBounds(136, 670, 140, 23);

        jLabel171.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel171.setText("Imunisasi Yang Sudah Didapat :");
        jLabel171.setName("jLabel171"); // NOI18N
        FormInput.add(jLabel171);
        jLabel171.setBounds(44, 700, 400, 23);

        jLabel172.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel172.setText("Hepatitis B");
        jLabel172.setName("jLabel172"); // NOI18N
        FormInput.add(jLabel172);
        jLabel172.setBounds(99, 720, 68, 23);

        ImunisasiHepatitisB.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiHepatitisB.setName("ImunisasiHepatitisB"); // NOI18N
        ImunisasiHepatitisB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiHepatitisBKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiHepatitisB);
        ImunisasiHepatitisB.setBounds(163, 720, 70, 23);

        jLabel173.setText("BCG :");
        jLabel173.setName("jLabel173"); // NOI18N
        FormInput.add(jLabel173);
        jLabel173.setBounds(257, 720, 38, 23);

        ImunisasiBCG.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiBCG.setName("ImunisasiBCG"); // NOI18N
        ImunisasiBCG.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiBCGKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiBCG);
        ImunisasiBCG.setBounds(299, 720, 70, 23);

        jLabel174.setText("Polio :");
        jLabel174.setName("jLabel174"); // NOI18N
        FormInput.add(jLabel174);
        jLabel174.setBounds(393, 720, 40, 23);

        ImunisasiPolio.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiPolio.setName("ImunisasiPolio"); // NOI18N
        ImunisasiPolio.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiPolioKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiPolio);
        ImunisasiPolio.setBounds(437, 720, 70, 23);

        jLabel175.setText("DPT-HB-Hib :");
        jLabel175.setName("jLabel175"); // NOI18N
        FormInput.add(jLabel175);
        jLabel175.setBounds(531, 720, 75, 23);

        ImunisasiDPT.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiDPT.setName("ImunisasiDPT"); // NOI18N
        ImunisasiDPT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiDPTKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiDPT);
        ImunisasiDPT.setBounds(610, 720, 70, 23);

        jLabel176.setText("Campak/MR :");
        jLabel176.setName("jLabel176"); // NOI18N
        FormInput.add(jLabel176);
        jLabel176.setBounds(704, 720, 76, 23);

        ImunisasiCampak.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiCampak.setName("ImunisasiCampak"); // NOI18N
        ImunisasiCampak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiCampakKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiCampak);
        ImunisasiCampak.setBounds(784, 720, 70, 23);

        jLabel177.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel177.setText("PCV");
        jLabel177.setName("jLabel177"); // NOI18N
        FormInput.add(jLabel177);
        jLabel177.setBounds(99, 750, 35, 23);

        ImunisasiPCV.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiPCV.setName("ImunisasiPCV"); // NOI18N
        ImunisasiPCV.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiPCVKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiPCV);
        ImunisasiPCV.setBounds(130, 750, 70, 23);

        jLabel178.setText("Rotavirus :");
        jLabel178.setName("jLabel178"); // NOI18N
        FormInput.add(jLabel178);
        jLabel178.setBounds(230, 750, 63, 23);

        ImunisasiRotavirus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiRotavirus.setName("ImunisasiRotavirus"); // NOI18N
        ImunisasiRotavirus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiRotavirusKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiRotavirus);
        ImunisasiRotavirus.setBounds(297, 750, 70, 23);

        jLabel179.setText("Influenza :");
        jLabel179.setName("jLabel179"); // NOI18N
        FormInput.add(jLabel179);
        jLabel179.setBounds(397, 750, 63, 23);

        ImunisasiInfluenza.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        ImunisasiInfluenza.setName("ImunisasiInfluenza"); // NOI18N
        ImunisasiInfluenza.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiInfluenzaKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiInfluenza);
        ImunisasiInfluenza.setBounds(464, 750, 70, 23);

        jLabel180.setText("Lain-lain :");
        jLabel180.setName("jLabel180"); // NOI18N
        FormInput.add(jLabel180);
        jLabel180.setBounds(564, 750, 58, 23);

        ImunisasiLainnya.setFocusTraversalPolicyProvider(true);
        ImunisasiLainnya.setName("ImunisasiLainnya"); // NOI18N
        ImunisasiLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ImunisasiLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(ImunisasiLainnya);
        ImunisasiLainnya.setBounds(626, 750, 228, 23);

        jSeparator5.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator5.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator5.setName("jSeparator5"); // NOI18N
        FormInput.add(jSeparator5);
        jSeparator5.setBounds(0, 780, 880, 1);

        jLabel181.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel181.setText("IV. RIWAYAT TUMBUH KEMBANG");
        jLabel181.setName("jLabel181"); // NOI18N
        FormInput.add(jLabel181);
        jLabel181.setBounds(10, 780, 380, 23);

        jLabel182.setText(":");
        jLabel182.setName("jLabel182"); // NOI18N
        FormInput.add(jLabel182);
        jLabel182.setBounds(0, 800, 157, 23);

        jLabel183.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel183.setText("Usia Mulai Tengkurap");
        jLabel183.setName("jLabel183"); // NOI18N
        FormInput.add(jLabel183);
        jLabel183.setBounds(44, 800, 121, 23);

        UsiaTengkurap.setFocusTraversalPolicyProvider(true);
        UsiaTengkurap.setName("UsiaTengkurap"); // NOI18N
        UsiaTengkurap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsiaTengkurapKeyPressed(evt);
            }
        });
        FormInput.add(UsiaTengkurap);
        UsiaTengkurap.setBounds(161, 800, 141, 23);

        jLabel184.setText("Duduk :");
        jLabel184.setName("jLabel184"); // NOI18N
        FormInput.add(jLabel184);
        jLabel184.setBounds(332, 800, 49, 23);

        UsiaDuduk.setFocusTraversalPolicyProvider(true);
        UsiaDuduk.setName("UsiaDuduk"); // NOI18N
        UsiaDuduk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsiaDudukKeyPressed(evt);
            }
        });
        FormInput.add(UsiaDuduk);
        UsiaDuduk.setBounds(385, 800, 141, 23);

        jLabel185.setText("Berdiri :");
        jLabel185.setName("jLabel185"); // NOI18N
        FormInput.add(jLabel185);
        jLabel185.setBounds(556, 800, 49, 23);

        UsiaBerdiri.setFocusTraversalPolicyProvider(true);
        UsiaBerdiri.setName("UsiaBerdiri"); // NOI18N
        UsiaBerdiri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsiaBerdiriKeyPressed(evt);
            }
        });
        FormInput.add(UsiaBerdiri);
        UsiaBerdiri.setBounds(609, 800, 245, 23);

        jLabel186.setText(":");
        jLabel186.setName("jLabel186"); // NOI18N
        FormInput.add(jLabel186);
        jLabel186.setBounds(0, 830, 144, 23);

        jLabel187.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel187.setText("Usia Mulai Berjalan");
        jLabel187.setName("jLabel187"); // NOI18N
        FormInput.add(jLabel187);
        jLabel187.setBounds(44, 830, 108, 23);

        UsiaBerjalan.setFocusTraversalPolicyProvider(true);
        UsiaBerjalan.setName("UsiaBerjalan"); // NOI18N
        UsiaBerjalan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsiaBerjalanKeyPressed(evt);
            }
        });
        FormInput.add(UsiaBerjalan);
        UsiaBerjalan.setBounds(148, 830, 137, 23);

        jLabel188.setText("Bicara :");
        jLabel188.setName("jLabel188"); // NOI18N
        FormInput.add(jLabel188);
        jLabel188.setBounds(315, 830, 47, 23);

        UsiaBicara.setFocusTraversalPolicyProvider(true);
        UsiaBicara.setName("UsiaBicara"); // NOI18N
        UsiaBicara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsiaBicaraKeyPressed(evt);
            }
        });
        FormInput.add(UsiaBicara);
        UsiaBicara.setBounds(366, 830, 137, 23);

        jLabel189.setText("Gigi Pertama :");
        jLabel189.setName("jLabel189"); // NOI18N
        FormInput.add(jLabel189);
        jLabel189.setBounds(533, 830, 80, 23);

        UsiaGigiPertama.setFocusTraversalPolicyProvider(true);
        UsiaGigiPertama.setName("UsiaGigiPertama"); // NOI18N
        UsiaGigiPertama.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsiaGigiPertamaKeyPressed(evt);
            }
        });
        FormInput.add(UsiaGigiPertama);
        UsiaGigiPertama.setBounds(617, 830, 237, 23);

        jLabel190.setText(":");
        jLabel190.setName("jLabel190"); // NOI18N
        FormInput.add(jLabel190);
        jLabel190.setBounds(0, 860, 132, 23);

        jLabel191.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel191.setText("ASI Sampai Usia");
        jLabel191.setName("jLabel191"); // NOI18N
        FormInput.add(jLabel191);
        jLabel191.setBounds(44, 860, 96, 23);

        ASISampai.setFocusTraversalPolicyProvider(true);
        ASISampai.setName("ASISampai"); // NOI18N
        ASISampai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ASISampaiKeyPressed(evt);
            }
        });
        FormInput.add(ASISampai);
        ASISampai.setBounds(136, 860, 122, 23);

        jLabel192.setText("Susu Formula Mulai :");
        jLabel192.setName("jLabel192"); // NOI18N
        FormInput.add(jLabel192);
        jLabel192.setBounds(288, 860, 112, 23);

        SusuFormula.setFocusTraversalPolicyProvider(true);
        SusuFormula.setName("SusuFormula"); // NOI18N
        SusuFormula.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SusuFormulaKeyPressed(evt);
            }
        });
        FormInput.add(SusuFormula);
        SusuFormula.setBounds(404, 860, 122, 23);

        jLabel193.setText("MP-ASI Mulai :");
        jLabel193.setName("jLabel193"); // NOI18N
        FormInput.add(jLabel193);
        jLabel193.setBounds(556, 860, 82, 23);

        MPASI.setFocusTraversalPolicyProvider(true);
        MPASI.setName("MPASI"); // NOI18N
        MPASI.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MPASIKeyPressed(evt);
            }
        });
        FormInput.add(MPASI);
        MPASI.setBounds(642, 860, 212, 23);

        jLabel194.setText(":");
        jLabel194.setName("jLabel194"); // NOI18N
        FormInput.add(jLabel194);
        jLabel194.setBounds(0, 890, 177, 23);

        jLabel195.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel195.setText("Gangguan Perkembangan");
        jLabel195.setName("jLabel195"); // NOI18N
        FormInput.add(jLabel195);
        jLabel195.setBounds(44, 890, 141, 23);

        GangguanPerkembangan.setFocusTraversalPolicyProvider(true);
        GangguanPerkembangan.setName("GangguanPerkembangan"); // NOI18N
        GangguanPerkembangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GangguanPerkembanganKeyPressed(evt);
            }
        });
        FormInput.add(GangguanPerkembangan);
        GangguanPerkembangan.setBounds(181, 890, 673, 23);

        jSeparator6.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator6.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator6.setName("jSeparator6"); // NOI18N
        FormInput.add(jSeparator6);
        jSeparator6.setBounds(0, 920, 880, 1);

        jLabel196.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel196.setText("V. KEADAAN UMUM");
        jLabel196.setName("jLabel196"); // NOI18N
        FormInput.add(jLabel196);
        jLabel196.setBounds(10, 920, 380, 23);

        jLabel197.setText(":");
        jLabel197.setName("jLabel197"); // NOI18N
        FormInput.add(jLabel197);
        jLabel197.setBounds(0, 940, 103, 23);

        jLabel198.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel198.setText("Kesadaran");
        jLabel198.setName("jLabel198"); // NOI18N
        FormInput.add(jLabel198);
        jLabel198.setBounds(44, 940, 67, 23);

        Kesadaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Compos Mentis", "Apatis", "Somnolen", "Sopor", "Koma" }));
        Kesadaran.setName("Kesadaran"); // NOI18N
        Kesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesadaranKeyPressed(evt);
            }
        });
        FormInput.add(Kesadaran);
        Kesadaran.setBounds(107, 940, 115, 23);

        jLabel199.setText("GCS E :");
        jLabel199.setName("jLabel199"); // NOI18N
        FormInput.add(jLabel199);
        jLabel199.setBounds(248, 940, 47, 23);

        GCSE.setFocusTraversalPolicyProvider(true);
        GCSE.setName("GCSE"); // NOI18N
        GCSE.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GCSEKeyPressed(evt);
            }
        });
        FormInput.add(GCSE);
        GCSE.setBounds(299, 940, 28, 23);

        jLabel200.setText("M :");
        jLabel200.setName("jLabel200"); // NOI18N
        FormInput.add(jLabel200);
        jLabel200.setBounds(333, 940, 20, 23);

        GCSM.setFocusTraversalPolicyProvider(true);
        GCSM.setName("GCSM"); // NOI18N
        GCSM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GCSMKeyPressed(evt);
            }
        });
        FormInput.add(GCSM);
        GCSM.setBounds(357, 940, 28, 23);

        jLabel201.setText("V :");
        jLabel201.setName("jLabel201"); // NOI18N
        FormInput.add(jLabel201);
        jLabel201.setBounds(391, 940, 18, 23);

        GCSV.setFocusTraversalPolicyProvider(true);
        GCSV.setName("GCSV"); // NOI18N
        GCSV.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GCSVKeyPressed(evt);
            }
        });
        FormInput.add(GCSV);
        GCSV.setBounds(413, 940, 28, 23);

        jLabel202.setText("TD :");
        jLabel202.setName("jLabel202"); // NOI18N
        FormInput.add(jLabel202);
        jLabel202.setBounds(467, 940, 31, 23);

        TD.setFocusTraversalPolicyProvider(true);
        TD.setName("TD"); // NOI18N
        TD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDKeyPressed(evt);
            }
        });
        FormInput.add(TD);
        TD.setBounds(502, 940, 50, 23);

        jLabel203.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel203.setText("mmHg");
        jLabel203.setName("jLabel203"); // NOI18N
        FormInput.add(jLabel203);
        jLabel203.setBounds(554, 940, 36, 23);

        jLabel204.setText("Nadi :");
        jLabel204.setName("jLabel204"); // NOI18N
        FormInput.add(jLabel204);
        jLabel204.setBounds(616, 940, 39, 23);

        Nadi.setFocusTraversalPolicyProvider(true);
        Nadi.setName("Nadi"); // NOI18N
        Nadi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NadiKeyPressed(evt);
            }
        });
        FormInput.add(Nadi);
        Nadi.setBounds(659, 940, 35, 23);

        jLabel205.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel205.setText("x/mnt");
        jLabel205.setName("jLabel205"); // NOI18N
        FormInput.add(jLabel205);
        jLabel205.setBounds(696, 940, 33, 23);

        jLabel206.setText("Suhu :");
        jLabel206.setName("jLabel206"); // NOI18N
        FormInput.add(jLabel206);
        jLabel206.setBounds(754, 940, 42, 23);

        Suhu.setFocusTraversalPolicyProvider(true);
        Suhu.setName("Suhu"); // NOI18N
        Suhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SuhuKeyPressed(evt);
            }
        });
        FormInput.add(Suhu);
        Suhu.setBounds(800, 940, 35, 23);

        jLabel207.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel207.setText("°C");
        jLabel207.setName("jLabel207"); // NOI18N
        FormInput.add(jLabel207);
        jLabel207.setBounds(837, 940, 17, 23);

        jLabel208.setText(":");
        jLabel208.setName("jLabel208"); // NOI18N
        FormInput.add(jLabel208);
        jLabel208.setBounds(0, 970, 132, 23);

        jLabel209.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel209.setText("Frekuensi Napas");
        jLabel209.setName("jLabel209"); // NOI18N
        FormInput.add(jLabel209);
        jLabel209.setBounds(44, 970, 96, 23);

        RR.setFocusTraversalPolicyProvider(true);
        RR.setName("RR"); // NOI18N
        RR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RRKeyPressed(evt);
            }
        });
        FormInput.add(RR);
        RR.setBounds(136, 970, 40, 23);

        jLabel210.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel210.setText("x/mnt");
        jLabel210.setName("jLabel210"); // NOI18N
        FormInput.add(jLabel210);
        jLabel210.setBounds(178, 970, 33, 23);

        jLabel211.setText("SpO2 :");
        jLabel211.setName("jLabel211"); // NOI18N
        FormInput.add(jLabel211);
        jLabel211.setBounds(239, 970, 43, 23);

        SPO2.setFocusTraversalPolicyProvider(true);
        SPO2.setName("SPO2"); // NOI18N
        SPO2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SPO2KeyPressed(evt);
            }
        });
        FormInput.add(SPO2);
        SPO2.setBounds(286, 970, 40, 23);

        jLabel212.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel212.setText("%");
        jLabel212.setName("jLabel212"); // NOI18N
        FormInput.add(jLabel212);
        jLabel212.setBounds(328, 970, 10, 23);

        jLabel213.setText("BB :");
        jLabel213.setName("jLabel213"); // NOI18N
        FormInput.add(jLabel213);
        jLabel213.setBounds(366, 970, 30, 23);

        BB.setFocusTraversalPolicyProvider(true);
        BB.setName("BB"); // NOI18N
        BB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBKeyPressed(evt);
            }
        });
        FormInput.add(BB);
        BB.setBounds(400, 970, 40, 23);

        jLabel214.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel214.setText("Kg");
        jLabel214.setName("jLabel214"); // NOI18N
        FormInput.add(jLabel214);
        jLabel214.setBounds(442, 970, 17, 23);

        jLabel215.setText("TB/PB :");
        jLabel215.setName("jLabel215"); // NOI18N
        FormInput.add(jLabel215);
        jLabel215.setBounds(487, 970, 47, 23);

        TB.setFocusTraversalPolicyProvider(true);
        TB.setName("TB"); // NOI18N
        TB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TBKeyPressed(evt);
            }
        });
        FormInput.add(TB);
        TB.setBounds(538, 970, 40, 23);

        jLabel216.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel216.setText("Cm");
        jLabel216.setName("jLabel216"); // NOI18N
        FormInput.add(jLabel216);
        jLabel216.setBounds(580, 970, 20, 23);

        jLabel217.setText("LK :");
        jLabel217.setName("jLabel217"); // NOI18N
        FormInput.add(jLabel217);
        jLabel217.setBounds(628, 970, 29, 23);

        LingkarKepala.setFocusTraversalPolicyProvider(true);
        LingkarKepala.setName("LingkarKepala"); // NOI18N
        LingkarKepala.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LingkarKepalaKeyPressed(evt);
            }
        });
        FormInput.add(LingkarKepala);
        LingkarKepala.setBounds(661, 970, 40, 23);

        jLabel218.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel218.setText("Cm");
        jLabel218.setName("jLabel218"); // NOI18N
        FormInput.add(jLabel218);
        jLabel218.setBounds(703, 970, 20, 23);

        jLabel219.setText("LILA :");
        jLabel219.setName("jLabel219"); // NOI18N
        FormInput.add(jLabel219);
        jLabel219.setBounds(751, 970, 39, 23);

        LILA.setFocusTraversalPolicyProvider(true);
        LILA.setName("LILA"); // NOI18N
        LILA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LILAKeyPressed(evt);
            }
        });
        FormInput.add(LILA);
        LILA.setBounds(794, 970, 40, 23);

        jLabel220.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel220.setText("Cm");
        jLabel220.setName("jLabel220"); // NOI18N
        FormInput.add(jLabel220);
        jLabel220.setBounds(836, 970, 20, 23);

        jLabel221.setText(":");
        jLabel221.setName("jLabel221"); // NOI18N
        FormInput.add(jLabel221);
        jLabel221.setBounds(0, 1000, 138, 23);

        jLabel222.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel222.setText("Status Fungsional");
        jLabel222.setName("jLabel222"); // NOI18N
        FormInput.add(jLabel222);
        jLabel222.setBounds(44, 1000, 102, 23);

        StatusFungsional.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Mandiri Sesuai Usia", "Dibantu Sebagian", "Dibantu Penuh" }));
        StatusFungsional.setName("StatusFungsional"); // NOI18N
        StatusFungsional.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusFungsionalKeyPressed(evt);
            }
        });
        FormInput.add(StatusFungsional);
        StatusFungsional.setBounds(142, 1000, 135, 23);

        jLabel223.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel223.setText("Aktivitas sehari-hari dibandingkan kemampuan anak seusianya");
        jLabel223.setName("jLabel223"); // NOI18N
        FormInput.add(jLabel223);
        jLabel223.setBounds(289, 1000, 308, 23);

        jSeparator7.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator7.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator7.setName("jSeparator7"); // NOI18N
        FormInput.add(jSeparator7);
        jSeparator7.setBounds(0, 1030, 880, 1);

        jLabel224.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel224.setText("VI. PEMERIKSAAN FISIK");
        jLabel224.setName("jLabel224"); // NOI18N
        FormInput.add(jLabel224);
        jLabel224.setBounds(10, 1030, 380, 23);

        jLabel225.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel225.setText("Sistem Pernapasan :");
        jLabel225.setName("jLabel225"); // NOI18N
        FormInput.add(jLabel225);
        jLabel225.setBounds(44, 1050, 400, 23);

        jLabel226.setText(":");
        jLabel226.setName("jLabel226"); // NOI18N
        FormInput.add(jLabel226);
        jLabel226.setBounds(0, 1070, 169, 23);

        jLabel227.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel227.setText("Bentuk Dada");
        jLabel227.setName("jLabel227"); // NOI18N
        FormInput.add(jLabel227);
        jLabel227.setBounds(99, 1070, 78, 23);

        BentukDada.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Simetris", "Asimetris" }));
        BentukDada.setName("BentukDada"); // NOI18N
        BentukDada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BentukDadaKeyPressed(evt);
            }
        });
        FormInput.add(BentukDada);
        BentukDada.setBounds(173, 1070, 85, 23);

        jLabel228.setText("Suara Napas :");
        jLabel228.setName("jLabel228"); // NOI18N
        FormInput.add(jLabel228);
        jLabel228.setBounds(294, 1070, 78, 23);

        SuaraNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Vesikuler", "Stridor", "Ronchi", "Wheezing", "Grunting" }));
        SuaraNapas.setName("SuaraNapas"); // NOI18N
        SuaraNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SuaraNapasKeyPressed(evt);
            }
        });
        FormInput.add(SuaraNapas);
        SuaraNapas.setBounds(376, 1070, 90, 23);

        jLabel229.setText("Obstruksi :");
        jLabel229.setName("jLabel229"); // NOI18N
        FormInput.add(jLabel229);
        jLabel229.setBounds(502, 1070, 63, 23);

        Obstruksi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        Obstruksi.setName("Obstruksi"); // NOI18N
        Obstruksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ObstruksiKeyPressed(evt);
            }
        });
        FormInput.add(Obstruksi);
        Obstruksi.setBounds(569, 1070, 90, 23);

        jLabel230.setText("Jenis :");
        jLabel230.setName("jLabel230"); // NOI18N
        FormInput.add(jLabel230);
        jLabel230.setBounds(695, 1070, 41, 23);

        JenisNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Dispnea", "Kussmaul", "Cheyne-Stokes" }));
        JenisNapas.setName("JenisNapas"); // NOI18N
        JenisNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisNapasKeyPressed(evt);
            }
        });
        FormInput.add(JenisNapas);
        JenisNapas.setBounds(740, 1070, 110, 23);

        jLabel231.setText(":");
        jLabel231.setName("jLabel231"); // NOI18N
        FormInput.add(jLabel231);
        jLabel231.setBounds(0, 1100, 169, 23);

        jLabel232.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel232.setText("Irama Napas");
        jLabel232.setName("jLabel232"); // NOI18N
        FormInput.add(jLabel232);
        jLabel232.setBounds(99, 1100, 78, 23);

        IramaNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Bradipnea", "Takipnea" }));
        IramaNapas.setName("IramaNapas"); // NOI18N
        IramaNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IramaNapasKeyPressed(evt);
            }
        });
        FormInput.add(IramaNapas);
        IramaNapas.setBounds(173, 1100, 90, 23);

        jLabel233.setText("Batuk :");
        jLabel233.setName("jLabel233"); // NOI18N
        FormInput.add(jLabel233);
        jLabel233.setBounds(285, 1100, 45, 23);

        Batuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        Batuk.setName("Batuk"); // NOI18N
        Batuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BatukKeyPressed(evt);
            }
        });
        FormInput.add(Batuk);
        Batuk.setBounds(334, 1100, 90, 23);

        jLabel234.setText("Sekret :");
        jLabel234.setName("jLabel234"); // NOI18N
        FormInput.add(jLabel234);
        jLabel234.setBounds(446, 1100, 48, 23);

        Sekret.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        Sekret.setName("Sekret"); // NOI18N
        Sekret.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SekretKeyPressed(evt);
            }
        });
        FormInput.add(Sekret);
        Sekret.setBounds(498, 1100, 90, 23);

        jLabel235.setText("Pernapasan Cuping Hidung :");
        jLabel235.setName("jLabel235"); // NOI18N
        FormInput.add(jLabel235);
        jLabel235.setBounds(611, 1100, 149, 23);

        CupingHidung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        CupingHidung.setName("CupingHidung"); // NOI18N
        CupingHidung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CupingHidungKeyPressed(evt);
            }
        });
        FormInput.add(CupingHidung);
        CupingHidung.setBounds(764, 1100, 90, 23);

        jLabel236.setText(":");
        jLabel236.setName("jLabel236"); // NOI18N
        FormInput.add(jLabel236);
        jLabel236.setBounds(0, 1130, 174, 23);

        jLabel237.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel237.setText("Retraksi Dada");
        jLabel237.setName("jLabel237"); // NOI18N
        FormInput.add(jLabel237);
        jLabel237.setBounds(99, 1130, 83, 23);

        RetraksiDada.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ringan", "Sedang", "Berat" }));
        RetraksiDada.setName("RetraksiDada"); // NOI18N
        RetraksiDada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RetraksiDadaKeyPressed(evt);
            }
        });
        FormInput.add(RetraksiDada);
        RetraksiDada.setBounds(178, 1130, 90, 23);

        KetRetraksiDada.setFocusTraversalPolicyProvider(true);
        KetRetraksiDada.setName("KetRetraksiDada"); // NOI18N
        KetRetraksiDada.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetRetraksiDadaKeyPressed(evt);
            }
        });
        FormInput.add(KetRetraksiDada);
        KetRetraksiDada.setBounds(271, 1130, 583, 23);

        jLabel238.setText(":");
        jLabel238.setName("jLabel238"); // NOI18N
        FormInput.add(jLabel238);
        jLabel238.setBounds(0, 1160, 191, 23);

        jLabel239.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel239.setText("Alat Bantu Napas");
        jLabel239.setName("jLabel239"); // NOI18N
        FormInput.add(jLabel239);
        jLabel239.setBounds(99, 1160, 100, 23);

        AlatBantuNapas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Nasal Kanul", "Masker", "HFNC", "CPAP", "Ventilator" }));
        AlatBantuNapas.setName("AlatBantuNapas"); // NOI18N
        AlatBantuNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlatBantuNapasKeyPressed(evt);
            }
        });
        FormInput.add(AlatBantuNapas);
        AlatBantuNapas.setBounds(195, 1160, 95, 23);

        jLabel240.setText("Setting :");
        jLabel240.setName("jLabel240"); // NOI18N
        FormInput.add(jLabel240);
        jLabel240.setBounds(320, 1160, 51, 23);

        KetAlatBantuNapas.setFocusTraversalPolicyProvider(true);
        KetAlatBantuNapas.setName("KetAlatBantuNapas"); // NOI18N
        KetAlatBantuNapas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetAlatBantuNapasKeyPressed(evt);
            }
        });
        FormInput.add(KetAlatBantuNapas);
        KetAlatBantuNapas.setBounds(375, 1160, 199, 23);

        jLabel241.setText("Ukuran/Jenis Airway :");
        jLabel241.setName("jLabel241"); // NOI18N
        FormInput.add(jLabel241);
        jLabel241.setBounds(604, 1160, 116, 23);

        UkuranAirway.setFocusTraversalPolicyProvider(true);
        UkuranAirway.setName("UkuranAirway"); // NOI18N
        UkuranAirway.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UkuranAirwayKeyPressed(evt);
            }
        });
        FormInput.add(UkuranAirway);
        UkuranAirway.setBounds(724, 1160, 130, 23);

        jLabel242.setText(":");
        jLabel242.setName("jLabel242"); // NOI18N
        FormInput.add(jLabel242);
        jLabel242.setBounds(0, 1190, 131, 23);

        jLabel243.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel243.setText("WSD");
        jLabel243.setName("jLabel243"); // NOI18N
        FormInput.add(jLabel243);
        jLabel243.setBounds(99, 1190, 40, 23);

        WSD.setFocusTraversalPolicyProvider(true);
        WSD.setName("WSD"); // NOI18N
        WSD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WSDKeyPressed(evt);
            }
        });
        FormInput.add(WSD);
        WSD.setBounds(135, 1190, 719, 23);

        jLabel244.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel244.setText("Sistem Kardiovaskuler :");
        jLabel244.setName("jLabel244"); // NOI18N
        FormInput.add(jLabel244);
        jLabel244.setBounds(44, 1220, 400, 23);

        jLabel245.setText(":");
        jLabel245.setName("jLabel245"); // NOI18N
        FormInput.add(jLabel245);
        jLabel245.setBounds(0, 1240, 164, 23);

        jLabel246.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel246.setText("Nadi Perifer");
        jLabel246.setName("jLabel246"); // NOI18N
        FormInput.add(jLabel246);
        jLabel246.setBounds(99, 1240, 73, 23);

        NadiPerifer.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Teraba Kuat", "Teraba Lemah", "Tidak Teraba" }));
        NadiPerifer.setName("NadiPerifer"); // NOI18N
        NadiPerifer.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NadiPeriferKeyPressed(evt);
            }
        });
        FormInput.add(NadiPerifer);
        NadiPerifer.setBounds(168, 1240, 110, 23);

        jLabel247.setText("Irama Jantung :");
        jLabel247.setName("jLabel247"); // NOI18N
        FormInput.add(jLabel247);
        jLabel247.setBounds(314, 1240, 88, 23);

        IramaJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Reguler", "Irreguler" }));
        IramaJantung.setName("IramaJantung"); // NOI18N
        IramaJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IramaJantungKeyPressed(evt);
            }
        });
        FormInput.add(IramaJantung);
        IramaJantung.setBounds(406, 1240, 85, 23);

        jLabel248.setText("Bunyi Jantung :");
        jLabel248.setName("jLabel248"); // NOI18N
        FormInput.add(jLabel248);
        jLabel248.setBounds(527, 1240, 86, 23);

        BunyiJantung.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Murmur", "Gallop" }));
        BunyiJantung.setName("BunyiJantung"); // NOI18N
        BunyiJantung.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BunyiJantungKeyPressed(evt);
            }
        });
        FormInput.add(BunyiJantung);
        BunyiJantung.setBounds(617, 1240, 80, 23);

        jLabel249.setText("CRT :");
        jLabel249.setName("jLabel249"); // NOI18N
        FormInput.add(jLabel249);
        jLabel249.setBounds(733, 1240, 37, 23);

        CRT.setFocusTraversalPolicyProvider(true);
        CRT.setName("CRT"); // NOI18N
        CRT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CRTKeyPressed(evt);
            }
        });
        FormInput.add(CRT);
        CRT.setBounds(774, 1240, 40, 23);

        jLabel250.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel250.setText("Detik");
        jLabel250.setName("jLabel250"); // NOI18N
        FormInput.add(jLabel250);
        jLabel250.setBounds(816, 1240, 29, 23);

        jLabel251.setText(":");
        jLabel251.setName("jLabel251"); // NOI18N
        FormInput.add(jLabel251);
        jLabel251.setBounds(0, 1270, 131, 23);

        jLabel252.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel252.setText("Akral");
        jLabel252.setName("jLabel252"); // NOI18N
        FormInput.add(jLabel252);
        jLabel252.setBounds(99, 1270, 40, 23);

        Akral.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Hangat", "Dingin" }));
        Akral.setName("Akral"); // NOI18N
        Akral.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AkralKeyPressed(evt);
            }
        });
        FormInput.add(Akral);
        Akral.setBounds(135, 1270, 75, 23);

        jLabel253.setText("Sianosis :");
        jLabel253.setName("jLabel253"); // NOI18N
        FormInput.add(jLabel253);
        jLabel253.setBounds(246, 1270, 56, 23);

        Sianosis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Perifer", "Sentral" }));
        Sianosis.setName("Sianosis"); // NOI18N
        Sianosis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SianosisKeyPressed(evt);
            }
        });
        FormInput.add(Sianosis);
        Sianosis.setBounds(306, 1270, 75, 23);

        jLabel254.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel254.setText("Akses Vaskuler :");
        jLabel254.setName("jLabel254"); // NOI18N
        FormInput.add(jLabel254);
        jLabel254.setBounds(44, 1300, 400, 23);

        jLabel255.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel255.setText("IV Perifer");
        jLabel255.setName("jLabel255"); // NOI18N
        FormInput.add(jLabel255);
        jLabel255.setBounds(99, 1320, 62, 23);

        AksesIVPerifer.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        AksesIVPerifer.setName("AksesIVPerifer"); // NOI18N
        AksesIVPerifer.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AksesIVPeriferKeyPressed(evt);
            }
        });
        FormInput.add(AksesIVPerifer);
        AksesIVPerifer.setBounds(157, 1320, 70, 23);

        jLabel256.setText("CVC :");
        jLabel256.setName("jLabel256"); // NOI18N
        FormInput.add(jLabel256);
        jLabel256.setBounds(263, 1320, 37, 23);

        AksesCVC.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        AksesCVC.setName("AksesCVC"); // NOI18N
        AksesCVC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AksesCVCKeyPressed(evt);
            }
        });
        FormInput.add(AksesCVC);
        AksesCVC.setBounds(304, 1320, 70, 23);

        jLabel257.setText("Arteri Line :");
        jLabel257.setName("jLabel257"); // NOI18N
        FormInput.add(jLabel257);
        jLabel257.setBounds(410, 1320, 67, 23);

        AksesArteriLine.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        AksesArteriLine.setName("AksesArteriLine"); // NOI18N
        AksesArteriLine.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AksesArteriLineKeyPressed(evt);
            }
        });
        FormInput.add(AksesArteriLine);
        AksesArteriLine.setBounds(481, 1320, 70, 23);

        jLabel258.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel258.setText("Intraosseus");
        jLabel258.setName("jLabel258"); // NOI18N
        FormInput.add(jLabel258);
        jLabel258.setBounds(99, 1350, 72, 23);

        AksesIntraosseus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        AksesIntraosseus.setName("AksesIntraosseus"); // NOI18N
        AksesIntraosseus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AksesIntraosseusKeyPressed(evt);
            }
        });
        FormInput.add(AksesIntraosseus);
        AksesIntraosseus.setBounds(167, 1350, 70, 23);

        jLabel259.setText("Lokasi/Tanggal :");
        jLabel259.setName("jLabel259"); // NOI18N
        FormInput.add(jLabel259);
        jLabel259.setBounds(267, 1350, 90, 23);

        KetAksesVaskuler.setFocusTraversalPolicyProvider(true);
        KetAksesVaskuler.setName("KetAksesVaskuler"); // NOI18N
        KetAksesVaskuler.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetAksesVaskulerKeyPressed(evt);
            }
        });
        FormInput.add(KetAksesVaskuler);
        KetAksesVaskuler.setBounds(361, 1350, 493, 23);

        jLabel260.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel260.setText("Sistem Persyarafan :");
        jLabel260.setName("jLabel260"); // NOI18N
        FormInput.add(jLabel260);
        jLabel260.setBounds(44, 1380, 400, 23);

        jLabel261.setText(":");
        jLabel261.setName("jLabel261"); // NOI18N
        FormInput.add(jLabel261);
        jLabel261.setBounds(0, 1400, 161, 23);

        jLabel262.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel262.setText("Ubun-ubun");
        jLabel262.setName("jLabel262"); // NOI18N
        FormInput.add(jLabel262);
        jLabel262.setBounds(99, 1400, 70, 23);

        UbunUbun.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Datar", "Cekung", "Cembung", "Sudah Menutup" }));
        UbunUbun.setName("UbunUbun"); // NOI18N
        UbunUbun.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UbunUbunKeyPressed(evt);
            }
        });
        FormInput.add(UbunUbun);
        UbunUbun.setBounds(165, 1400, 115, 23);

        jLabel263.setText("Tangis :");
        jLabel263.setName("jLabel263"); // NOI18N
        FormInput.add(jLabel263);
        jLabel263.setBounds(310, 1400, 49, 23);

        Tangis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Kuat", "Lemah", "Merintih", "Tidak Menangis" }));
        Tangis.setName("Tangis"); // NOI18N
        Tangis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TangisKeyPressed(evt);
            }
        });
        FormInput.add(Tangis);
        Tangis.setBounds(363, 1400, 115, 23);

        jLabel264.setText("Kejang :");
        jLabel264.setName("jLabel264"); // NOI18N
        FormInput.add(jLabel264);
        jLabel264.setBounds(508, 1400, 51, 23);

        Kejang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Kejang.setName("Kejang"); // NOI18N
        Kejang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KejangKeyPressed(evt);
            }
        });
        FormInput.add(Kejang);
        Kejang.setBounds(563, 1400, 70, 23);

        jLabel265.setText("Pupil :");
        jLabel265.setName("jLabel265"); // NOI18N
        FormInput.add(jLabel265);
        jLabel265.setBounds(663, 1400, 41, 23);

        Pupil.setFocusTraversalPolicyProvider(true);
        Pupil.setName("Pupil"); // NOI18N
        Pupil.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PupilKeyPressed(evt);
            }
        });
        FormInput.add(Pupil);
        Pupil.setBounds(708, 1400, 146, 23);

        jLabel266.setText(":");
        jLabel266.setName("jLabel266"); // NOI18N
        FormInput.add(jLabel266);
        jLabel266.setBounds(0, 1430, 189, 23);

        jLabel267.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel267.setText("Refleks Fisiologis");
        jLabel267.setName("jLabel267"); // NOI18N
        FormInput.add(jLabel267);
        jLabel267.setBounds(99, 1430, 98, 23);

        RefleksFisiologis.setFocusTraversalPolicyProvider(true);
        RefleksFisiologis.setName("RefleksFisiologis"); // NOI18N
        RefleksFisiologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RefleksFisiologisKeyPressed(evt);
            }
        });
        FormInput.add(RefleksFisiologis);
        RefleksFisiologis.setBounds(193, 1430, 259, 23);

        jLabel268.setText("Refleks Patologis :");
        jLabel268.setName("jLabel268"); // NOI18N
        FormInput.add(jLabel268);
        jLabel268.setBounds(482, 1430, 99, 23);

        RefleksPatologis.setFocusTraversalPolicyProvider(true);
        RefleksPatologis.setName("RefleksPatologis"); // NOI18N
        RefleksPatologis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RefleksPatologisKeyPressed(evt);
            }
        });
        FormInput.add(RefleksPatologis);
        RefleksPatologis.setBounds(585, 1430, 269, 23);

        jLabel269.setText(":");
        jLabel269.setName("jLabel269"); // NOI18N
        FormInput.add(jLabel269);
        jLabel269.setBounds(0, 1460, 241, 23);

        jLabel270.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel270.setText("Tanda Rangsang Meningeal");
        jLabel270.setName("jLabel270"); // NOI18N
        FormInput.add(jLabel270);
        jLabel270.setBounds(99, 1460, 150, 23);

        RangsangMeningeal.setFocusTraversalPolicyProvider(true);
        RangsangMeningeal.setName("RangsangMeningeal"); // NOI18N
        RangsangMeningeal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RangsangMeningealKeyPressed(evt);
            }
        });
        FormInput.add(RangsangMeningeal);
        RangsangMeningeal.setBounds(245, 1460, 609, 23);

        jLabel271.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel271.setText("Sistem Pencernaan dan Perkemihan :");
        jLabel271.setName("jLabel271"); // NOI18N
        FormInput.add(jLabel271);
        jLabel271.setBounds(44, 1490, 400, 23);

        jLabel272.setText(":");
        jLabel272.setName("jLabel272"); // NOI18N
        FormInput.add(jLabel272);
        jLabel272.setBounds(0, 1510, 174, 23);

        jLabel273.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel273.setText("Mukosa Mulut");
        jLabel273.setName("jLabel273"); // NOI18N
        FormInput.add(jLabel273);
        jLabel273.setBounds(99, 1510, 83, 23);

        MukosaMulut.setFocusTraversalPolicyProvider(true);
        MukosaMulut.setName("MukosaMulut"); // NOI18N
        MukosaMulut.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MukosaMulutKeyPressed(evt);
            }
        });
        FormInput.add(MukosaMulut);
        MukosaMulut.setBounds(178, 1510, 134, 23);

        jLabel274.setText("Abdomen :");
        jLabel274.setName("jLabel274"); // NOI18N
        FormInput.add(jLabel274);
        jLabel274.setBounds(342, 1510, 63, 23);

        Abdomen.setFocusTraversalPolicyProvider(true);
        Abdomen.setName("Abdomen"); // NOI18N
        Abdomen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AbdomenKeyPressed(evt);
            }
        });
        FormInput.add(Abdomen);
        Abdomen.setBounds(409, 1510, 134, 23);

        jLabel275.setText("Peristaltik :");
        jLabel275.setName("jLabel275"); // NOI18N
        FormInput.add(jLabel275);
        jLabel275.setBounds(573, 1510, 64, 23);

        Peristaltik.setFocusTraversalPolicyProvider(true);
        Peristaltik.setName("Peristaltik"); // NOI18N
        Peristaltik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeristaltikKeyPressed(evt);
            }
        });
        FormInput.add(Peristaltik);
        Peristaltik.setBounds(641, 1510, 213, 23);

        jLabel276.setText(":");
        jLabel276.setName("jLabel276"); // NOI18N
        FormInput.add(jLabel276);
        jLabel276.setBounds(0, 1540, 175, 23);

        jLabel277.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel277.setText("Selang Makan");
        jLabel277.setName("jLabel277"); // NOI18N
        FormInput.add(jLabel277);
        jLabel277.setBounds(99, 1540, 84, 23);

        SelangMakan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "NGT", "OGT" }));
        SelangMakan.setName("SelangMakan"); // NOI18N
        SelangMakan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SelangMakanKeyPressed(evt);
            }
        });
        FormInput.add(SelangMakan);
        SelangMakan.setBounds(179, 1540, 90, 23);

        jLabel278.setText("BAB :");
        jLabel278.setName("jLabel278"); // NOI18N
        FormInput.add(jLabel278);
        jLabel278.setBounds(299, 1540, 37, 23);

        BAB.setFocusTraversalPolicyProvider(true);
        BAB.setName("BAB"); // NOI18N
        BAB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BABKeyPressed(evt);
            }
        });
        FormInput.add(BAB);
        BAB.setBounds(340, 1540, 162, 23);

        jLabel279.setText("Diet :");
        jLabel279.setName("jLabel279"); // NOI18N
        FormInput.add(jLabel279);
        jLabel279.setBounds(532, 1540, 37, 23);

        Diet.setFocusTraversalPolicyProvider(true);
        Diet.setName("Diet"); // NOI18N
        Diet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DietKeyPressed(evt);
            }
        });
        FormInput.add(Diet);
        Diet.setBounds(573, 1540, 281, 23);

        jLabel280.setText(":");
        jLabel280.setName("jLabel280"); // NOI18N
        FormInput.add(jLabel280);
        jLabel280.setBounds(0, 1570, 171, 23);

        jLabel281.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel281.setText("Produksi Urin");
        jLabel281.setName("jLabel281"); // NOI18N
        FormInput.add(jLabel281);
        jLabel281.setBounds(99, 1570, 80, 23);

        ProduksiUrin.setFocusTraversalPolicyProvider(true);
        ProduksiUrin.setName("ProduksiUrin"); // NOI18N
        ProduksiUrin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ProduksiUrinKeyPressed(evt);
            }
        });
        FormInput.add(ProduksiUrin);
        ProduksiUrin.setBounds(175, 1570, 115, 23);

        jLabel282.setText("Intake Oral :");
        jLabel282.setName("jLabel282"); // NOI18N
        FormInput.add(jLabel282);
        jLabel282.setBounds(309, 1570, 72, 23);

        IntakeOral.setFocusTraversalPolicyProvider(true);
        IntakeOral.setName("IntakeOral"); // NOI18N
        IntakeOral.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IntakeOralKeyPressed(evt);
            }
        });
        FormInput.add(IntakeOral);
        IntakeOral.setBounds(385, 1570, 50, 23);

        jLabel283.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel283.setText("cc/hari");
        jLabel283.setName("jLabel283"); // NOI18N
        FormInput.add(jLabel283);
        jLabel283.setBounds(437, 1570, 37, 23);

        jLabel284.setText("Parenteral :");
        jLabel284.setName("jLabel284"); // NOI18N
        FormInput.add(jLabel284);
        jLabel284.setBounds(493, 1570, 67, 23);

        IntakeParenteral.setFocusTraversalPolicyProvider(true);
        IntakeParenteral.setName("IntakeParenteral"); // NOI18N
        IntakeParenteral.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IntakeParenteralKeyPressed(evt);
            }
        });
        FormInput.add(IntakeParenteral);
        IntakeParenteral.setBounds(564, 1570, 50, 23);

        jLabel285.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel285.setText("cc/hari");
        jLabel285.setName("jLabel285"); // NOI18N
        FormInput.add(jLabel285);
        jLabel285.setBounds(616, 1570, 37, 23);

        jLabel286.setText("Kateter :");
        jLabel286.setName("jLabel286"); // NOI18N
        FormInput.add(jLabel286);
        jLabel286.setBounds(672, 1570, 52, 23);

        Kateter.setFocusTraversalPolicyProvider(true);
        Kateter.setName("Kateter"); // NOI18N
        Kateter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KateterKeyPressed(evt);
            }
        });
        FormInput.add(Kateter);
        Kateter.setBounds(728, 1570, 126, 23);

        jLabel287.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel287.setText("Sistem Muskuloskeletal dan Integumen :");
        jLabel287.setName("jLabel287"); // NOI18N
        FormInput.add(jLabel287);
        jLabel287.setBounds(44, 1600, 400, 23);

        jLabel288.setText(":");
        jLabel288.setName("jLabel288"); // NOI18N
        FormInput.add(jLabel288);
        jLabel288.setBounds(0, 1620, 162, 23);

        jLabel289.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel289.setText("Pergerakan");
        jLabel289.setName("jLabel289"); // NOI18N
        FormInput.add(jLabel289);
        jLabel289.setBounds(99, 1620, 71, 23);

        Pergerakan.setFocusTraversalPolicyProvider(true);
        Pergerakan.setName("Pergerakan"); // NOI18N
        Pergerakan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PergerakanKeyPressed(evt);
            }
        });
        FormInput.add(Pergerakan);
        Pergerakan.setBounds(166, 1620, 186, 23);

        jLabel290.setText("Kekuatan Otot :");
        jLabel290.setName("jLabel290"); // NOI18N
        FormInput.add(jLabel290);
        jLabel290.setBounds(382, 1620, 87, 23);

        KekuatanOtot.setFocusTraversalPolicyProvider(true);
        KekuatanOtot.setName("KekuatanOtot"); // NOI18N
        KekuatanOtot.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KekuatanOtotKeyPressed(evt);
            }
        });
        FormInput.add(KekuatanOtot);
        KekuatanOtot.setBounds(473, 1620, 186, 23);

        jLabel291.setText("Turgor Kulit :");
        jLabel291.setName("jLabel291"); // NOI18N
        FormInput.add(jLabel291);
        jLabel291.setBounds(690, 1620, 75, 23);

        TurgorKulit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Baik", "Menurun" }));
        TurgorKulit.setName("TurgorKulit"); // NOI18N
        TurgorKulit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TurgorKulitKeyPressed(evt);
            }
        });
        FormInput.add(TurgorKulit);
        TurgorKulit.setBounds(769, 1620, 85, 23);

        jLabel292.setText(":");
        jLabel292.setName("jLabel292"); // NOI18N
        FormInput.add(jLabel292);
        jLabel292.setBounds(0, 1650, 163, 23);

        jLabel293.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel293.setText("Warna Kulit");
        jLabel293.setName("jLabel293"); // NOI18N
        FormInput.add(jLabel293);
        jLabel293.setBounds(99, 1650, 72, 23);

        WarnaKulit.setFocusTraversalPolicyProvider(true);
        WarnaKulit.setName("WarnaKulit"); // NOI18N
        WarnaKulit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WarnaKulitKeyPressed(evt);
            }
        });
        FormInput.add(WarnaKulit);
        WarnaKulit.setBounds(167, 1650, 205, 23);

        jLabel294.setText("Luka/Dekubitus :");
        jLabel294.setName("jLabel294"); // NOI18N
        FormInput.add(jLabel294);
        jLabel294.setBounds(402, 1650, 93, 23);

        Luka.setFocusTraversalPolicyProvider(true);
        Luka.setName("Luka"); // NOI18N
        Luka.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LukaKeyPressed(evt);
            }
        });
        FormInput.add(Luka);
        Luka.setBounds(499, 1650, 355, 23);

        jSeparator8.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator8.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator8.setName("jSeparator8"); // NOI18N
        FormInput.add(jSeparator8);
        jSeparator8.setBounds(0, 1680, 880, 1);

        jLabel295.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel295.setText("VII. PSIKOLOGIS, SOSIAL, SPIRITUAL DAN EKONOMI");
        jLabel295.setName("jLabel295"); // NOI18N
        FormInput.add(jLabel295);
        jLabel295.setBounds(10, 1680, 380, 23);

        jLabel296.setText(":");
        jLabel296.setName("jLabel296"); // NOI18N
        FormInput.add(jLabel296);
        jLabel296.setBounds(0, 1700, 181, 23);

        jLabel297.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel297.setText("Respon Anak Saat Dirawat");
        jLabel297.setName("jLabel297"); // NOI18N
        FormInput.add(jLabel297);
        jLabel297.setBounds(44, 1700, 145, 23);

        ResponAnak.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tenang/Kooperatif", "Takut/Menangis", "Menolak", "Tidak Dapat Dinilai" }));
        ResponAnak.setName("ResponAnak"); // NOI18N
        ResponAnak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ResponAnakKeyPressed(evt);
            }
        });
        FormInput.add(ResponAnak);
        ResponAnak.setBounds(185, 1700, 130, 23);

        jLabel298.setText("Kecemasan Orang Tua :");
        jLabel298.setName("jLabel298"); // NOI18N
        FormInput.add(jLabel298);
        jLabel298.setBounds(351, 1700, 127, 23);

        KecemasanOrangTua.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ringan", "Sedang", "Berat" }));
        KecemasanOrangTua.setName("KecemasanOrangTua"); // NOI18N
        KecemasanOrangTua.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KecemasanOrangTuaKeyPressed(evt);
            }
        });
        FormInput.add(KecemasanOrangTua);
        KecemasanOrangTua.setBounds(482, 1700, 75, 23);

        jLabel299.setText("Tinggal Dengan :");
        jLabel299.setName("jLabel299"); // NOI18N
        FormInput.add(jLabel299);
        jLabel299.setBounds(593, 1700, 94, 23);

        TinggalDengan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Orang Tua", "Keluarga Lain", "Panti/Asrama" }));
        TinggalDengan.setName("TinggalDengan"); // NOI18N
        TinggalDengan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TinggalDenganKeyPressed(evt);
            }
        });
        FormInput.add(TinggalDengan);
        TinggalDengan.setBounds(691, 1700, 105, 23);

        jLabel300.setText(":");
        jLabel300.setName("jLabel300"); // NOI18N
        FormInput.add(jLabel300);
        jLabel300.setBounds(0, 1730, 85, 23);

        jLabel301.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel301.setText("Agama");
        jLabel301.setName("jLabel301"); // NOI18N
        FormInput.add(jLabel301);
        jLabel301.setBounds(44, 1730, 49, 23);

        Agama.setEditable(false);
        Agama.setHighlighter(null);
        Agama.setName("Agama"); // NOI18N
        FormInput.add(Agama);
        Agama.setBounds(89, 1730, 176, 23);

        jLabel302.setText("Kebutuhan Spiritual Keluarga :");
        jLabel302.setName("jLabel302"); // NOI18N
        FormInput.add(jLabel302);
        jLabel302.setBounds(295, 1730, 158, 23);

        KebutuhanSpiritual.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        KebutuhanSpiritual.setName("KebutuhanSpiritual"); // NOI18N
        KebutuhanSpiritual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KebutuhanSpiritualKeyPressed(evt);
            }
        });
        FormInput.add(KebutuhanSpiritual);
        KebutuhanSpiritual.setBounds(457, 1730, 90, 23);

        KetKebutuhanSpiritual.setFocusTraversalPolicyProvider(true);
        KetKebutuhanSpiritual.setName("KetKebutuhanSpiritual"); // NOI18N
        KetKebutuhanSpiritual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKebutuhanSpiritualKeyPressed(evt);
            }
        });
        FormInput.add(KetKebutuhanSpiritual);
        KetKebutuhanSpiritual.setBounds(550, 1730, 304, 23);

        jLabel303.setText(":");
        jLabel303.setName("jLabel303"); // NOI18N
        FormInput.add(jLabel303);
        jLabel303.setBounds(0, 1760, 193, 23);

        jLabel304.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel304.setText("Nilai/Kepercayaan Perawatan");
        jLabel304.setName("jLabel304"); // NOI18N
        FormInput.add(jLabel304);
        jLabel304.setBounds(44, 1760, 158, 23);

        NilaiKepercayaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Ada", "Ada" }));
        NilaiKepercayaan.setName("NilaiKepercayaan"); // NOI18N
        NilaiKepercayaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NilaiKepercayaanKeyPressed(evt);
            }
        });
        FormInput.add(NilaiKepercayaan);
        NilaiKepercayaan.setBounds(197, 1760, 90, 23);

        KetNilaiKepercayaan.setFocusTraversalPolicyProvider(true);
        KetNilaiKepercayaan.setName("KetNilaiKepercayaan"); // NOI18N
        KetNilaiKepercayaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetNilaiKepercayaanKeyPressed(evt);
            }
        });
        FormInput.add(KetNilaiKepercayaan);
        KetNilaiKepercayaan.setBounds(290, 1760, 564, 23);

        jLabel305.setText(":");
        jLabel305.setName("jLabel305"); // NOI18N
        FormInput.add(jLabel305);
        jLabel305.setBounds(0, 1790, 198, 23);

        jLabel306.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel306.setText("Pekerjaan Penanggung Jawab");
        jLabel306.setName("jLabel306"); // NOI18N
        FormInput.add(jLabel306);
        jLabel306.setBounds(44, 1790, 162, 23);

        Pekerjaan.setEditable(false);
        Pekerjaan.setHighlighter(null);
        Pekerjaan.setName("Pekerjaan"); // NOI18N
        FormInput.add(Pekerjaan);
        Pekerjaan.setBounds(202, 1790, 120, 23);

        jLabel307.setText("Cara Bayar :");
        jLabel307.setName("jLabel307"); // NOI18N
        FormInput.add(jLabel307);
        jLabel307.setBounds(350, 1790, 70, 23);

        CaraBayar.setEditable(false);
        CaraBayar.setHighlighter(null);
        CaraBayar.setName("CaraBayar"); // NOI18N
        FormInput.add(CaraBayar);
        CaraBayar.setBounds(424, 1790, 120, 23);

        jLabel308.setText("Kendala Biaya :");
        jLabel308.setName("jLabel308"); // NOI18N
        FormInput.add(jLabel308);
        jLabel308.setBounds(572, 1790, 85, 23);

        KendalaBiaya.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KendalaBiaya.setName("KendalaBiaya"); // NOI18N
        KendalaBiaya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KendalaBiayaKeyPressed(evt);
            }
        });
        FormInput.add(KendalaBiaya);
        KendalaBiaya.setBounds(661, 1790, 70, 23);

        KetKendalaBiaya.setFocusTraversalPolicyProvider(true);
        KetKendalaBiaya.setName("KetKendalaBiaya"); // NOI18N
        KetKendalaBiaya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKendalaBiayaKeyPressed(evt);
            }
        });
        FormInput.add(KetKendalaBiaya);
        KetKendalaBiaya.setBounds(734, 1790, 120, 23);

        jSeparator9.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator9.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator9.setName("jSeparator9"); // NOI18N
        FormInput.add(jSeparator9);
        jSeparator9.setBounds(0, 1820, 880, 1);

        jLabel309.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel309.setText("VIII. PEMERIKSAAN PENUNJANG");
        jLabel309.setName("jLabel309"); // NOI18N
        FormInput.add(jLabel309);
        jLabel309.setBounds(10, 1820, 380, 23);

        jLabel310.setText(":");
        jLabel310.setName("jLabel310"); // NOI18N
        FormInput.add(jLabel310);
        jLabel310.setBounds(0, 1840, 117, 23);

        jLabel311.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel311.setText("Laboratorium");
        jLabel311.setName("jLabel311"); // NOI18N
        FormInput.add(jLabel311);
        jLabel311.setBounds(44, 1840, 81, 23);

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
        scrollPane2.setBounds(121, 1840, 733, 43);

        jLabel312.setText(":");
        jLabel312.setName("jLabel312"); // NOI18N
        FormInput.add(jLabel312);
        jLabel312.setBounds(0, 1890, 96, 23);

        jLabel313.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel313.setText("Radiologi");
        jLabel313.setName("jLabel313"); // NOI18N
        FormInput.add(jLabel313);
        jLabel313.setBounds(44, 1890, 60, 23);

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
        scrollPane3.setBounds(100, 1890, 754, 43);

        jSeparator10.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator10.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator10.setName("jSeparator10"); // NOI18N
        FormInput.add(jSeparator10);
        jSeparator10.setBounds(0, 1940, 880, 1);

        jLabel314.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel314.setText("IX. KEBUTUHAN EDUKASI ORANG TUA/KELUARGA");
        jLabel314.setName("jLabel314"); // NOI18N
        FormInput.add(jLabel314);
        jLabel314.setBounds(10, 1940, 380, 23);

        jLabel315.setText(":");
        jLabel315.setName("jLabel315"); // NOI18N
        FormInput.add(jLabel315);
        jLabel315.setBounds(0, 1960, 143, 23);

        jLabel316.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel316.setText("Bahasa Sehari-hari");
        jLabel316.setName("jLabel316"); // NOI18N
        FormInput.add(jLabel316);
        jLabel316.setBounds(44, 1960, 107, 23);

        Bahasa.setEditable(false);
        Bahasa.setHighlighter(null);
        Bahasa.setName("Bahasa"); // NOI18N
        FormInput.add(Bahasa);
        Bahasa.setBounds(147, 1960, 120, 23);

        jLabel317.setText("Perlu Penerjemah :");
        jLabel317.setName("jLabel317"); // NOI18N
        FormInput.add(jLabel317);
        jLabel317.setBounds(291, 1960, 103, 23);

        Penerjemah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        Penerjemah.setName("Penerjemah"); // NOI18N
        Penerjemah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenerjemahKeyPressed(evt);
            }
        });
        FormInput.add(Penerjemah);
        Penerjemah.setBounds(398, 1960, 70, 23);

        KetPenerjemah.setFocusTraversalPolicyProvider(true);
        KetPenerjemah.setName("KetPenerjemah"); // NOI18N
        KetPenerjemah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetPenerjemahKeyPressed(evt);
            }
        });
        FormInput.add(KetPenerjemah);
        KetPenerjemah.setBounds(471, 1960, 120, 23);

        jLabel318.setText("Pendidikan Orang Tua :");
        jLabel318.setName("jLabel318"); // NOI18N
        FormInput.add(jLabel318);
        jLabel318.setBounds(615, 1960, 125, 23);

        PendidikanOrangTua.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "SD", "SMP", "SLTA", "Akademi/PT", "Pasca Sarjana" }));
        PendidikanOrangTua.setName("PendidikanOrangTua"); // NOI18N
        PendidikanOrangTua.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PendidikanOrangTuaKeyPressed(evt);
            }
        });
        FormInput.add(PendidikanOrangTua);
        PendidikanOrangTua.setBounds(744, 1960, 110, 23);

        jLabel319.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel319.setText("Hambatan Edukasi :");
        jLabel319.setName("jLabel319"); // NOI18N
        FormInput.add(jLabel319);
        jLabel319.setBounds(44, 1990, 160, 23);

        jLabel320.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel320.setText("Bahasa");
        jLabel320.setName("jLabel320"); // NOI18N
        FormInput.add(jLabel320);
        jLabel320.setBounds(99, 2010, 51, 23);

        HambatanBahasa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanBahasa.setName("HambatanBahasa"); // NOI18N
        HambatanBahasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanBahasaKeyPressed(evt);
            }
        });
        FormInput.add(HambatanBahasa);
        HambatanBahasa.setBounds(145, 2010, 70, 23);

        jLabel321.setText("Cemas :");
        jLabel321.setName("jLabel321"); // NOI18N
        FormInput.add(jLabel321);
        jLabel321.setBounds(237, 2010, 50, 23);

        HambatanCemas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanCemas.setName("HambatanCemas"); // NOI18N
        HambatanCemas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanCemasKeyPressed(evt);
            }
        });
        FormInput.add(HambatanCemas);
        HambatanCemas.setBounds(291, 2010, 70, 23);

        jLabel322.setText("Kognitif :");
        jLabel322.setName("jLabel322"); // NOI18N
        FormInput.add(jLabel322);
        jLabel322.setBounds(382, 2010, 54, 23);

        HambatanKognitif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanKognitif.setName("HambatanKognitif"); // NOI18N
        HambatanKognitif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanKognitifKeyPressed(evt);
            }
        });
        FormInput.add(HambatanKognitif);
        HambatanKognitif.setBounds(440, 2010, 70, 23);

        jLabel323.setText("Pendengaran :");
        jLabel323.setName("jLabel323"); // NOI18N
        FormInput.add(jLabel323);
        jLabel323.setBounds(531, 2010, 81, 23);

        HambatanPendengaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanPendengaran.setName("HambatanPendengaran"); // NOI18N
        HambatanPendengaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanPendengaranKeyPressed(evt);
            }
        });
        FormInput.add(HambatanPendengaran);
        HambatanPendengaran.setBounds(616, 2010, 70, 23);

        jLabel324.setText("Penglihatan :");
        jLabel324.setName("jLabel324"); // NOI18N
        FormInput.add(jLabel324);
        jLabel324.setBounds(706, 2010, 74, 23);

        HambatanPenglihatan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanPenglihatan.setName("HambatanPenglihatan"); // NOI18N
        HambatanPenglihatan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanPenglihatanKeyPressed(evt);
            }
        });
        FormInput.add(HambatanPenglihatan);
        HambatanPenglihatan.setBounds(784, 2010, 70, 23);

        HambatanEmosi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanEmosi.setName("HambatanEmosi"); // NOI18N
        HambatanEmosi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanEmosiKeyPressed(evt);
            }
        });
        FormInput.add(HambatanEmosi);
        HambatanEmosi.setBounds(139, 2040, 70, 23);

        jLabel325.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel325.setText("Emosi");
        jLabel325.setName("jLabel325"); // NOI18N
        FormInput.add(jLabel325);
        jLabel325.setBounds(99, 2040, 45, 23);

        jLabel326.setText("Buta Huruf :");
        jLabel326.setName("jLabel326"); // NOI18N
        FormInput.add(jLabel326);
        jLabel326.setBounds(240, 2040, 70, 23);

        HambatanButaHuruf.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanButaHuruf.setName("HambatanButaHuruf"); // NOI18N
        HambatanButaHuruf.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanButaHurufKeyPressed(evt);
            }
        });
        FormInput.add(HambatanButaHuruf);
        HambatanButaHuruf.setBounds(314, 2040, 70, 23);

        jLabel327.setText("Budaya/Spiritual/Agama :");
        jLabel327.setName("jLabel327"); // NOI18N
        FormInput.add(jLabel327);
        jLabel327.setBounds(414, 2040, 134, 23);

        HambatanBudaya.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanBudaya.setName("HambatanBudaya"); // NOI18N
        HambatanBudaya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanBudayaKeyPressed(evt);
            }
        });
        FormInput.add(HambatanBudaya);
        HambatanBudaya.setBounds(552, 2040, 70, 23);

        jLabel328.setText("Lain-lain :");
        jLabel328.setName("jLabel328"); // NOI18N
        FormInput.add(jLabel328);
        jLabel328.setBounds(652, 2040, 58, 23);

        KetHambatan.setFocusTraversalPolicyProvider(true);
        KetHambatan.setName("KetHambatan"); // NOI18N
        KetHambatan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetHambatanKeyPressed(evt);
            }
        });
        FormInput.add(KetHambatan);
        KetHambatan.setBounds(714, 2040, 140, 23);

        jLabel329.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel329.setText("Cara Belajar Yang Disukai :");
        jLabel329.setName("jLabel329"); // NOI18N
        FormInput.add(jLabel329);
        jLabel329.setBounds(44, 2070, 400, 23);

        jLabel330.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel330.setText("Menulis");
        jLabel330.setName("jLabel330"); // NOI18N
        FormInput.add(jLabel330);
        jLabel330.setBounds(99, 2090, 53, 23);

        BelajarMenulis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarMenulis.setName("BelajarMenulis"); // NOI18N
        BelajarMenulis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarMenulisKeyPressed(evt);
            }
        });
        FormInput.add(BelajarMenulis);
        BelajarMenulis.setBounds(147, 2090, 70, 23);

        jLabel331.setText("Diskusi :");
        jLabel331.setName("jLabel331"); // NOI18N
        FormInput.add(jLabel331);
        jLabel331.setBounds(253, 2090, 51, 23);

        BelajarDiskusi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarDiskusi.setName("BelajarDiskusi"); // NOI18N
        BelajarDiskusi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarDiskusiKeyPressed(evt);
            }
        });
        FormInput.add(BelajarDiskusi);
        BelajarDiskusi.setBounds(308, 2090, 70, 23);

        jLabel332.setText("Mendengar :");
        jLabel332.setName("jLabel332"); // NOI18N
        FormInput.add(jLabel332);
        jLabel332.setBounds(414, 2090, 72, 23);

        BelajarMendengar.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarMendengar.setName("BelajarMendengar"); // NOI18N
        BelajarMendengar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarMendengarKeyPressed(evt);
            }
        });
        FormInput.add(BelajarMendengar);
        BelajarMendengar.setBounds(490, 2090, 70, 23);

        jLabel333.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel333.setText("Demonstrasi");
        jLabel333.setName("jLabel333"); // NOI18N
        FormInput.add(jLabel333);
        jLabel333.setBounds(99, 2120, 76, 23);

        BelajarDemonstrasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarDemonstrasi.setName("BelajarDemonstrasi"); // NOI18N
        BelajarDemonstrasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarDemonstrasiKeyPressed(evt);
            }
        });
        FormInput.add(BelajarDemonstrasi);
        BelajarDemonstrasi.setBounds(171, 2120, 70, 23);

        jLabel334.setText("Membaca :");
        jLabel334.setName("jLabel334"); // NOI18N
        FormInput.add(jLabel334);
        jLabel334.setBounds(590, 2090, 64, 23);

        BelajarMembaca.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarMembaca.setName("BelajarMembaca"); // NOI18N
        BelajarMembaca.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarMembacaKeyPressed(evt);
            }
        });
        FormInput.add(BelajarMembaca);
        BelajarMembaca.setBounds(660, 2090, 70, 23);

        jLabel335.setText("Audio/Visual :");
        jLabel335.setName("jLabel335"); // NOI18N
        FormInput.add(jLabel335);
        jLabel335.setBounds(451, 2120, 77, 23);

        BelajarAudioVisual.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BelajarAudioVisual.setName("BelajarAudioVisual"); // NOI18N
        BelajarAudioVisual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BelajarAudioVisualKeyPressed(evt);
            }
        });
        FormInput.add(BelajarAudioVisual);
        BelajarAudioVisual.setBounds(532, 2120, 70, 23);

        jLabel336.setText(":");
        jLabel336.setName("jLabel336"); // NOI18N
        FormInput.add(jLabel336);
        jLabel336.setBounds(0, 2150, 180, 23);

        jLabel337.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel337.setText("Informasi Yang Diinginkan");
        jLabel337.setName("jLabel337"); // NOI18N
        FormInput.add(jLabel337);
        jLabel337.setBounds(44, 2150, 144, 23);

        jLabel900.setText("Proses Penyakit :");
        jLabel900.setName("jLabel900"); // NOI18N
        FormInput.add(jLabel900);
        jLabel900.setBounds(186, 2150, 89, 23);

        InfoProsesPenyakit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        InfoProsesPenyakit.setName("InfoProsesPenyakit"); // NOI18N
        InfoProsesPenyakit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InfoProsesPenyakitKeyPressed(evt);
            }
        });
        FormInput.add(InfoProsesPenyakit);
        InfoProsesPenyakit.setBounds(279, 2150, 70, 23);

        jLabel338.setText("Terapi/Obat :");
        jLabel338.setName("jLabel338"); // NOI18N
        FormInput.add(jLabel338);
        jLabel338.setBounds(385, 2150, 75, 23);

        InfoTerapiObat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        InfoTerapiObat.setName("InfoTerapiObat"); // NOI18N
        InfoTerapiObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InfoTerapiObatKeyPressed(evt);
            }
        });
        FormInput.add(InfoTerapiObat);
        InfoTerapiObat.setBounds(464, 2150, 70, 23);

        jLabel339.setText("Perawatan Di Rumah :");
        jLabel339.setName("jLabel339"); // NOI18N
        FormInput.add(jLabel339);
        jLabel339.setBounds(570, 2150, 119, 23);

        InfoPerawatanRumah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        InfoPerawatanRumah.setName("InfoPerawatanRumah"); // NOI18N
        InfoPerawatanRumah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InfoPerawatanRumahKeyPressed(evt);
            }
        });
        FormInput.add(InfoPerawatanRumah);
        InfoPerawatanRumah.setBounds(693, 2150, 70, 23);

        jLabel340.setText(":");
        jLabel340.setName("jLabel340"); // NOI18N
        FormInput.add(jLabel340);
        jLabel340.setBounds(0, 2180, 142, 23);

        jLabel341.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel341.setText("Informasi Lain-lain");
        jLabel341.setName("jLabel341"); // NOI18N
        FormInput.add(jLabel341);
        jLabel341.setBounds(44, 2180, 107, 23);

        KetInfoLainnya.setFocusTraversalPolicyProvider(true);
        KetInfoLainnya.setName("KetInfoLainnya"); // NOI18N
        KetInfoLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetInfoLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(KetInfoLainnya);
        KetInfoLainnya.setBounds(146, 2180, 708, 23);

        jSeparator11.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator11.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator11.setName("jSeparator11"); // NOI18N
        FormInput.add(jSeparator11);
        jSeparator11.setBounds(0, 2210, 880, 1);

        jLabel342.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel342.setText("X. RISIKO JATUH (HUMPTY DUMPTY)");
        jLabel342.setName("jLabel342"); // NOI18N
        FormInput.add(jLabel342);
        jLabel342.setBounds(10, 2210, 380, 23);

        jLabel343.setText(":");
        jLabel343.setName("jLabel343"); // NOI18N
        FormInput.add(jLabel343);
        jLabel343.setBounds(0, 2230, 296, 23);

        jLabel344.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel344.setText("Umur");
        jLabel344.setName("jLabel344"); // NOI18N
        FormInput.add(jLabel344);
        jLabel344.setBounds(99, 2230, 197, 23);

        SkalaHD1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Kurang Dari 3 Tahun", "3 - < 7 Tahun", "7 - < 13 Tahun", ">= 13 Tahun" }));
        SkalaHD1.setName("SkalaHD1"); // NOI18N
        SkalaHD1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaHD1ItemStateChanged(evt);
            }
        });
        SkalaHD1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaHD1KeyPressed(evt);
            }
        });
        FormInput.add(SkalaHD1);
        SkalaHD1.setBounds(300, 2230, 350, 23);

        jLabel345.setText("Nilai :");
        jLabel345.setName("jLabel345"); // NOI18N
        FormInput.add(jLabel345);
        jLabel345.setBounds(686, 2230, 38, 23);

        NilaiHD1.setEditable(false);
        NilaiHD1.setHighlighter(null);
        NilaiHD1.setName("NilaiHD1"); // NOI18N
        FormInput.add(NilaiHD1);
        NilaiHD1.setBounds(728, 2230, 40, 23);

        jLabel346.setText(":");
        jLabel346.setName("jLabel346"); // NOI18N
        FormInput.add(jLabel346);
        jLabel346.setBounds(0, 2260, 296, 23);

        jLabel347.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel347.setText("Jenis Kelamin");
        jLabel347.setName("jLabel347"); // NOI18N
        FormInput.add(jLabel347);
        jLabel347.setBounds(99, 2260, 197, 23);

        SkalaHD2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Laki-Laki", "Perempuan" }));
        SkalaHD2.setName("SkalaHD2"); // NOI18N
        SkalaHD2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaHD2ItemStateChanged(evt);
            }
        });
        SkalaHD2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaHD2KeyPressed(evt);
            }
        });
        FormInput.add(SkalaHD2);
        SkalaHD2.setBounds(300, 2260, 350, 23);

        jLabel348.setText("Nilai :");
        jLabel348.setName("jLabel348"); // NOI18N
        FormInput.add(jLabel348);
        jLabel348.setBounds(686, 2260, 38, 23);

        NilaiHD2.setEditable(false);
        NilaiHD2.setHighlighter(null);
        NilaiHD2.setName("NilaiHD2"); // NOI18N
        FormInput.add(NilaiHD2);
        NilaiHD2.setBounds(728, 2260, 40, 23);

        jLabel349.setText(":");
        jLabel349.setName("jLabel349"); // NOI18N
        FormInput.add(jLabel349);
        jLabel349.setBounds(0, 2290, 296, 23);

        jLabel350.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel350.setText("Diagnosa");
        jLabel350.setName("jLabel350"); // NOI18N
        FormInput.add(jLabel350);
        jLabel350.setBounds(99, 2290, 197, 23);

        SkalaHD3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Neurologi", "Respiratori, Dehidrasi, Anemia, Anoreksia, Sinkop", "Perilaku", "Lain-lain" }));
        SkalaHD3.setName("SkalaHD3"); // NOI18N
        SkalaHD3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaHD3ItemStateChanged(evt);
            }
        });
        SkalaHD3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaHD3KeyPressed(evt);
            }
        });
        FormInput.add(SkalaHD3);
        SkalaHD3.setBounds(300, 2290, 350, 23);

        jLabel351.setText("Nilai :");
        jLabel351.setName("jLabel351"); // NOI18N
        FormInput.add(jLabel351);
        jLabel351.setBounds(686, 2290, 38, 23);

        NilaiHD3.setEditable(false);
        NilaiHD3.setHighlighter(null);
        NilaiHD3.setName("NilaiHD3"); // NOI18N
        FormInput.add(NilaiHD3);
        NilaiHD3.setBounds(728, 2290, 40, 23);

        jLabel352.setText(":");
        jLabel352.setName("jLabel352"); // NOI18N
        FormInput.add(jLabel352);
        jLabel352.setBounds(0, 2320, 296, 23);

        jLabel353.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel353.setText("Gangguan Kognitif");
        jLabel353.setName("jLabel353"); // NOI18N
        FormInput.add(jLabel353);
        jLabel353.setBounds(99, 2320, 197, 23);

        SkalaHD4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Keterbatasan Daya Pikir", "Pelupa, Berkurangnya Orientasi Sekitar", "Dapat Menggunakan Daya Pikir Tanpa Hambatan" }));
        SkalaHD4.setName("SkalaHD4"); // NOI18N
        SkalaHD4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaHD4ItemStateChanged(evt);
            }
        });
        SkalaHD4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaHD4KeyPressed(evt);
            }
        });
        FormInput.add(SkalaHD4);
        SkalaHD4.setBounds(300, 2320, 350, 23);

        jLabel354.setText("Nilai :");
        jLabel354.setName("jLabel354"); // NOI18N
        FormInput.add(jLabel354);
        jLabel354.setBounds(686, 2320, 38, 23);

        NilaiHD4.setEditable(false);
        NilaiHD4.setHighlighter(null);
        NilaiHD4.setName("NilaiHD4"); // NOI18N
        FormInput.add(NilaiHD4);
        NilaiHD4.setBounds(728, 2320, 40, 23);

        jLabel355.setText(":");
        jLabel355.setName("jLabel355"); // NOI18N
        FormInput.add(jLabel355);
        jLabel355.setBounds(0, 2350, 296, 23);

        jLabel356.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel356.setText("Faktor Lingkungan");
        jLabel356.setName("jLabel356"); // NOI18N
        FormInput.add(jLabel356);
        jLabel356.setBounds(99, 2350, 197, 23);

        SkalaHD5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Riwayat Jatuh/Bayi-Balita Ditempatkan Di Tempat Tidur", "Menggunakan Alat Bantu/Bayi-Balita Dalam Ayunan", "Pasien Di Tempat Tidur Standar", "Area Pasien Rawat Jalan" }));
        SkalaHD5.setName("SkalaHD5"); // NOI18N
        SkalaHD5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaHD5ItemStateChanged(evt);
            }
        });
        SkalaHD5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaHD5KeyPressed(evt);
            }
        });
        FormInput.add(SkalaHD5);
        SkalaHD5.setBounds(300, 2350, 350, 23);

        jLabel357.setText("Nilai :");
        jLabel357.setName("jLabel357"); // NOI18N
        FormInput.add(jLabel357);
        jLabel357.setBounds(686, 2350, 38, 23);

        NilaiHD5.setEditable(false);
        NilaiHD5.setHighlighter(null);
        NilaiHD5.setName("NilaiHD5"); // NOI18N
        FormInput.add(NilaiHD5);
        NilaiHD5.setBounds(728, 2350, 40, 23);

        jLabel358.setText(":");
        jLabel358.setName("jLabel358"); // NOI18N
        FormInput.add(jLabel358);
        jLabel358.setBounds(0, 2380, 296, 23);

        jLabel359.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel359.setText("Respon Pembedahan, Sedasi, Anestesi");
        jLabel359.setName("jLabel359"); // NOI18N
        FormInput.add(jLabel359);
        jLabel359.setBounds(99, 2380, 203, 23);

        SkalaHD6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Dalam 24 Jam", "Dalam 48 Jam", "Lebih Dari 48 Jam/Tidak Ada Respon" }));
        SkalaHD6.setName("SkalaHD6"); // NOI18N
        SkalaHD6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaHD6ItemStateChanged(evt);
            }
        });
        SkalaHD6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaHD6KeyPressed(evt);
            }
        });
        FormInput.add(SkalaHD6);
        SkalaHD6.setBounds(300, 2380, 350, 23);

        jLabel360.setText("Nilai :");
        jLabel360.setName("jLabel360"); // NOI18N
        FormInput.add(jLabel360);
        jLabel360.setBounds(686, 2380, 38, 23);

        NilaiHD6.setEditable(false);
        NilaiHD6.setHighlighter(null);
        NilaiHD6.setName("NilaiHD6"); // NOI18N
        FormInput.add(NilaiHD6);
        NilaiHD6.setBounds(728, 2380, 40, 23);

        jLabel361.setText(":");
        jLabel361.setName("jLabel361"); // NOI18N
        FormInput.add(jLabel361);
        jLabel361.setBounds(0, 2410, 296, 23);

        jLabel362.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel362.setText("Penggunaan Obat-obatan");
        jLabel362.setName("jLabel362"); // NOI18N
        FormInput.add(jLabel362);
        jLabel362.setBounds(99, 2410, 197, 23);

        SkalaHD7.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Bersamaan Sedatif, Barbiturat, Antidepresan, Diuretik, Narkotik", "Salah Satu Dari Obat Di Atas", "Obat-obatan Lainnya/Tanpa Obat" }));
        SkalaHD7.setName("SkalaHD7"); // NOI18N
        SkalaHD7.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaHD7ItemStateChanged(evt);
            }
        });
        SkalaHD7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaHD7KeyPressed(evt);
            }
        });
        FormInput.add(SkalaHD7);
        SkalaHD7.setBounds(300, 2410, 350, 23);

        jLabel363.setText("Nilai :");
        jLabel363.setName("jLabel363"); // NOI18N
        FormInput.add(jLabel363);
        jLabel363.setBounds(686, 2410, 38, 23);

        NilaiHD7.setEditable(false);
        NilaiHD7.setHighlighter(null);
        NilaiHD7.setName("NilaiHD7"); // NOI18N
        FormInput.add(NilaiHD7);
        NilaiHD7.setBounds(728, 2410, 40, 23);

        jLabel364.setText(":");
        jLabel364.setName("jLabel364"); // NOI18N
        FormInput.add(jLabel364);
        jLabel364.setBounds(0, 2440, 296, 23);

        jLabel365.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel365.setText("Total Skor");
        jLabel365.setName("jLabel365"); // NOI18N
        FormInput.add(jLabel365);
        jLabel365.setBounds(99, 2440, 197, 23);

        TotalHD.setEditable(false);
        TotalHD.setHighlighter(null);
        TotalHD.setName("TotalHD"); // NOI18N
        FormInput.add(TotalHD);
        TotalHD.setBounds(300, 2440, 40, 23);

        jLabel366.setText("Kategori :");
        jLabel366.setName("jLabel366"); // NOI18N
        FormInput.add(jLabel366);
        jLabel366.setBounds(370, 2440, 58, 23);

        KategoriHD.setEditable(false);
        KategoriHD.setHighlighter(null);
        KategoriHD.setName("KategoriHD"); // NOI18N
        FormInput.add(KategoriHD);
        KategoriHD.setBounds(432, 2440, 422, 23);

        jSeparator12.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator12.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator12.setName("jSeparator12"); // NOI18N
        FormInput.add(jSeparator12);
        jSeparator12.setBounds(0, 2470, 880, 1);

        jLabel367.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel367.setText("XI. SKRINING GIZI (STRONG Kids)");
        jLabel367.setName("jLabel367"); // NOI18N
        FormInput.add(jLabel367);
        jLabel367.setBounds(10, 2470, 380, 23);

        jLabel368.setText(":");
        jLabel368.setName("jLabel368"); // NOI18N
        FormInput.add(jLabel368);
        jLabel368.setBounds(0, 2490, 296, 23);

        jLabel369.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel369.setText("Status Gizi Kurang/Buruk Secara Klinis");
        jLabel369.setName("jLabel369"); // NOI18N
        FormInput.add(jLabel369);
        jLabel369.setBounds(99, 2490, 202, 23);

        SkalaSK1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaSK1.setName("SkalaSK1"); // NOI18N
        SkalaSK1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaSK1ItemStateChanged(evt);
            }
        });
        SkalaSK1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaSK1KeyPressed(evt);
            }
        });
        FormInput.add(SkalaSK1);
        SkalaSK1.setBounds(300, 2490, 70, 23);

        jLabel370.setText("Nilai :");
        jLabel370.setName("jLabel370"); // NOI18N
        FormInput.add(jLabel370);
        jLabel370.setBounds(406, 2490, 38, 23);

        NilaiSK1.setEditable(false);
        NilaiSK1.setHighlighter(null);
        NilaiSK1.setName("NilaiSK1"); // NOI18N
        FormInput.add(NilaiSK1);
        NilaiSK1.setBounds(448, 2490, 40, 23);

        jLabel371.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel371.setText("Kurus, mata cekung, edema, rambut/otot tipis, iga gambang");
        jLabel371.setName("jLabel371"); // NOI18N
        FormInput.add(jLabel371);
        jLabel371.setBounds(500, 2490, 299, 23);

        jLabel372.setText(":");
        jLabel372.setName("jLabel372"); // NOI18N
        FormInput.add(jLabel372);
        jLabel372.setBounds(0, 2520, 296, 23);

        jLabel373.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel373.setText("Penurunan BB/BB Tidak Naik");
        jLabel373.setName("jLabel373"); // NOI18N
        FormInput.add(jLabel373);
        jLabel373.setBounds(99, 2520, 197, 23);

        SkalaSK2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaSK2.setName("SkalaSK2"); // NOI18N
        SkalaSK2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaSK2ItemStateChanged(evt);
            }
        });
        SkalaSK2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaSK2KeyPressed(evt);
            }
        });
        FormInput.add(SkalaSK2);
        SkalaSK2.setBounds(300, 2520, 70, 23);

        jLabel374.setText("Nilai :");
        jLabel374.setName("jLabel374"); // NOI18N
        FormInput.add(jLabel374);
        jLabel374.setBounds(406, 2520, 38, 23);

        NilaiSK2.setEditable(false);
        NilaiSK2.setHighlighter(null);
        NilaiSK2.setName("NilaiSK2"); // NOI18N
        FormInput.add(NilaiSK2);
        NilaiSK2.setBounds(448, 2520, 40, 23);

        jLabel375.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel375.setText("1 bulan terakhir/bayi < 1 th 3 bulan, tidak tahu = Ya");
        jLabel375.setName("jLabel375"); // NOI18N
        FormInput.add(jLabel375);
        jLabel375.setBounds(500, 2520, 261, 23);

        jLabel376.setText(":");
        jLabel376.setName("jLabel376"); // NOI18N
        FormInput.add(jLabel376);
        jLabel376.setBounds(0, 2550, 296, 23);

        jLabel377.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel377.setText("Diare/Muntah/Asupan Berkurang");
        jLabel377.setName("jLabel377"); // NOI18N
        FormInput.add(jLabel377);
        jLabel377.setBounds(99, 2550, 197, 23);

        SkalaSK3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaSK3.setName("SkalaSK3"); // NOI18N
        SkalaSK3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaSK3ItemStateChanged(evt);
            }
        });
        SkalaSK3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaSK3KeyPressed(evt);
            }
        });
        FormInput.add(SkalaSK3);
        SkalaSK3.setBounds(300, 2550, 70, 23);

        jLabel378.setText("Nilai :");
        jLabel378.setName("jLabel378"); // NOI18N
        FormInput.add(jLabel378);
        jLabel378.setBounds(406, 2550, 38, 23);

        NilaiSK3.setEditable(false);
        NilaiSK3.setHighlighter(null);
        NilaiSK3.setName("NilaiSK3"); // NOI18N
        FormInput.add(NilaiSK3);
        NilaiSK3.setBounds(448, 2550, 40, 23);

        jLabel379.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel379.setText("Diare >= 5x/hari, muntah > 3x/hari, asupan turun 1 minggu");
        jLabel379.setName("jLabel379"); // NOI18N
        FormInput.add(jLabel379);
        jLabel379.setBounds(500, 2550, 299, 23);

        jLabel380.setText(":");
        jLabel380.setName("jLabel380"); // NOI18N
        FormInput.add(jLabel380);
        jLabel380.setBounds(0, 2580, 296, 23);

        jLabel381.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel381.setText("Penyakit Berisiko Malnutrisi");
        jLabel381.setName("jLabel381"); // NOI18N
        FormInput.add(jLabel381);
        jLabel381.setBounds(99, 2580, 197, 23);

        SkalaSK4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        SkalaSK4.setName("SkalaSK4"); // NOI18N
        SkalaSK4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkalaSK4ItemStateChanged(evt);
            }
        });
        SkalaSK4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaSK4KeyPressed(evt);
            }
        });
        FormInput.add(SkalaSK4);
        SkalaSK4.setBounds(300, 2580, 70, 23);

        jLabel382.setText("Nilai :");
        jLabel382.setName("jLabel382"); // NOI18N
        FormInput.add(jLabel382);
        jLabel382.setBounds(406, 2580, 38, 23);

        NilaiSK4.setEditable(false);
        NilaiSK4.setHighlighter(null);
        NilaiSK4.setName("NilaiSK4"); // NOI18N
        FormInput.add(NilaiSK4);
        NilaiSK4.setBounds(448, 2580, 40, 23);

        jLabel383.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel383.setText("Lihat daftar penyakit berisiko di bawah");
        jLabel383.setName("jLabel383"); // NOI18N
        FormInput.add(jLabel383);
        jLabel383.setBounds(500, 2580, 192, 23);

        jLabel384.setText(":");
        jLabel384.setName("jLabel384"); // NOI18N
        FormInput.add(jLabel384);
        jLabel384.setBounds(0, 2610, 296, 23);

        jLabel385.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel385.setText("Total Skor");
        jLabel385.setName("jLabel385"); // NOI18N
        FormInput.add(jLabel385);
        jLabel385.setBounds(99, 2610, 197, 23);

        TotalSK.setEditable(false);
        TotalSK.setHighlighter(null);
        TotalSK.setName("TotalSK"); // NOI18N
        FormInput.add(TotalSK);
        TotalSK.setBounds(300, 2610, 40, 23);

        jLabel386.setText("Kategori :");
        jLabel386.setName("jLabel386"); // NOI18N
        FormInput.add(jLabel386);
        jLabel386.setBounds(370, 2610, 58, 23);

        KategoriSK.setEditable(false);
        KategoriSK.setHighlighter(null);
        KategoriSK.setName("KategoriSK"); // NOI18N
        FormInput.add(KategoriSK);
        KategoriSK.setBounds(432, 2610, 422, 23);

        jLabel387.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel387.setText("Penyakit Berisiko Malnutrisi :");
        jLabel387.setName("jLabel387"); // NOI18N
        FormInput.add(jLabel387);
        jLabel387.setBounds(44, 2640, 400, 23);

        jLabel388.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel388.setText("Diare Kronik");
        jLabel388.setName("jLabel388"); // NOI18N
        FormInput.add(jLabel388);
        jLabel388.setBounds(99, 2660, 75, 23);

        BerisikoDiareKronik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoDiareKronik.setName("BerisikoDiareKronik"); // NOI18N
        BerisikoDiareKronik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoDiareKronikKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoDiareKronik);
        BerisikoDiareKronik.setBounds(170, 2660, 70, 23);

        jLabel389.setText("Penyakit Jantung Bawaan :");
        jLabel389.setName("jLabel389"); // NOI18N
        FormInput.add(jLabel389);
        jLabel389.setBounds(276, 2660, 142, 23);

        BerisikoPJB.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoPJB.setName("BerisikoPJB"); // NOI18N
        BerisikoPJB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoPJBKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoPJB);
        BerisikoPJB.setBounds(422, 2660, 70, 23);

        jLabel390.setText("HIV :");
        jLabel390.setName("jLabel390"); // NOI18N
        FormInput.add(jLabel390);
        jLabel390.setBounds(528, 2660, 35, 23);

        BerisikoHIV.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoHIV.setName("BerisikoHIV"); // NOI18N
        BerisikoHIV.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoHIVKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoHIV);
        BerisikoHIV.setBounds(567, 2660, 70, 23);

        jLabel391.setText("Kanker :");
        jLabel391.setName("jLabel391"); // NOI18N
        FormInput.add(jLabel391);
        jLabel391.setBounds(673, 2660, 51, 23);

        BerisikoKanker.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoKanker.setName("BerisikoKanker"); // NOI18N
        BerisikoKanker.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoKankerKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoKanker);
        BerisikoKanker.setBounds(728, 2660, 70, 23);

        jLabel392.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel392.setText("Penyakit Hati Kronik");
        jLabel392.setName("jLabel392"); // NOI18N
        FormInput.add(jLabel392);
        jLabel392.setBounds(99, 2690, 114, 23);

        BerisikoHatiKronik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoHatiKronik.setName("BerisikoHatiKronik"); // NOI18N
        BerisikoHatiKronik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoHatiKronikKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoHatiKronik);
        BerisikoHatiKronik.setBounds(209, 2690, 70, 23);

        jLabel393.setText("Penyakit Ginjal Kronik :");
        jLabel393.setName("jLabel393"); // NOI18N
        FormInput.add(jLabel393);
        jLabel393.setBounds(315, 2690, 123, 23);

        BerisikoGinjalKronik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoGinjalKronik.setName("BerisikoGinjalKronik"); // NOI18N
        BerisikoGinjalKronik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoGinjalKronikKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoGinjalKronik);
        BerisikoGinjalKronik.setBounds(442, 2690, 70, 23);

        jLabel394.setText("TB Paru :");
        jLabel394.setName("jLabel394"); // NOI18N
        FormInput.add(jLabel394);
        jLabel394.setBounds(548, 2690, 56, 23);

        BerisikoTBParu.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoTBParu.setName("BerisikoTBParu"); // NOI18N
        BerisikoTBParu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoTBParuKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoTBParu);
        BerisikoTBParu.setBounds(608, 2690, 70, 23);

        jLabel395.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel395.setText("Kelainan Anatomi Mulut");
        jLabel395.setName("jLabel395"); // NOI18N
        FormInput.add(jLabel395);
        jLabel395.setBounds(99, 2720, 131, 23);

        BerisikoKelainanMulut.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoKelainanMulut.setName("BerisikoKelainanMulut"); // NOI18N
        BerisikoKelainanMulut.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoKelainanMulutKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoKelainanMulut);
        BerisikoKelainanMulut.setBounds(226, 2720, 70, 23);

        jLabel396.setText("Trauma :");
        jLabel396.setName("jLabel396"); // NOI18N
        FormInput.add(jLabel396);
        jLabel396.setBounds(332, 2720, 55, 23);

        BerisikoTrauma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoTrauma.setName("BerisikoTrauma"); // NOI18N
        BerisikoTrauma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoTraumaKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoTrauma);
        BerisikoTrauma.setBounds(391, 2720, 70, 23);

        jLabel397.setText("Kelainan Metabolik Bawaan :");
        jLabel397.setName("jLabel397"); // NOI18N
        FormInput.add(jLabel397);
        jLabel397.setBounds(497, 2720, 150, 23);

        BerisikoMetabolik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoMetabolik.setName("BerisikoMetabolik"); // NOI18N
        BerisikoMetabolik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoMetabolikKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoMetabolik);
        BerisikoMetabolik.setBounds(651, 2720, 70, 23);

        jLabel398.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel398.setText("Retardasi Mental");
        jLabel398.setName("jLabel398"); // NOI18N
        FormInput.add(jLabel398);
        jLabel398.setBounds(99, 2750, 97, 23);

        BerisikoRetardasiMental.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoRetardasiMental.setName("BerisikoRetardasiMental"); // NOI18N
        BerisikoRetardasiMental.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoRetardasiMentalKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoRetardasiMental);
        BerisikoRetardasiMental.setBounds(192, 2750, 70, 23);

        jLabel399.setText("Keterlambatan Perkembangan :");
        jLabel399.setName("jLabel399"); // NOI18N
        FormInput.add(jLabel399);
        jLabel399.setBounds(298, 2750, 164, 23);

        BerisikoKeterlambatanPerkembangan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoKeterlambatanPerkembangan.setName("BerisikoKeterlambatanPerkembangan"); // NOI18N
        BerisikoKeterlambatanPerkembangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoKeterlambatanPerkembanganKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoKeterlambatanPerkembangan);
        BerisikoKeterlambatanPerkembangan.setBounds(466, 2750, 70, 23);

        jLabel400.setText("Rencana/Pasca Operasi Mayor :");
        jLabel400.setName("jLabel400"); // NOI18N
        FormInput.add(jLabel400);
        jLabel400.setBounds(572, 2750, 164, 23);

        BerisikoOperasiMayor.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoOperasiMayor.setName("BerisikoOperasiMayor"); // NOI18N
        BerisikoOperasiMayor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoOperasiMayorKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoOperasiMayor);
        BerisikoOperasiMayor.setBounds(740, 2750, 70, 23);

        jLabel401.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel401.setText("Terpasang Stoma");
        jLabel401.setName("jLabel401"); // NOI18N
        FormInput.add(jLabel401);
        jLabel401.setBounds(99, 2780, 101, 23);

        BerisikoStoma.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoStoma.setName("BerisikoStoma"); // NOI18N
        BerisikoStoma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoStomaKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoStoma);
        BerisikoStoma.setBounds(196, 2780, 70, 23);

        jLabel402.setText("Luka Bakar :");
        jLabel402.setName("jLabel402"); // NOI18N
        FormInput.add(jLabel402);
        jLabel402.setBounds(296, 2780, 71, 23);

        BerisikoLukaBakar.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        BerisikoLukaBakar.setName("BerisikoLukaBakar"); // NOI18N
        BerisikoLukaBakar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerisikoLukaBakarKeyPressed(evt);
            }
        });
        FormInput.add(BerisikoLukaBakar);
        BerisikoLukaBakar.setBounds(371, 2780, 70, 23);

        jLabel403.setText("Lain-lain :");
        jLabel403.setName("jLabel403"); // NOI18N
        FormInput.add(jLabel403);
        jLabel403.setBounds(471, 2780, 58, 23);

        KetBerisiko.setFocusTraversalPolicyProvider(true);
        KetBerisiko.setName("KetBerisiko"); // NOI18N
        KetBerisiko.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetBerisikoKeyPressed(evt);
            }
        });
        FormInput.add(KetBerisiko);
        KetBerisiko.setBounds(533, 2780, 321, 23);

        jLabel404.setText(":");
        jLabel404.setName("jLabel404"); // NOI18N
        FormInput.add(jLabel404);
        jLabel404.setBounds(0, 2810, 156, 23);

        jLabel405.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel405.setText("Diberitahukan Ke Gizi");
        jLabel405.setName("jLabel405"); // NOI18N
        FormInput.add(jLabel405);
        jLabel405.setBounds(44, 2810, 120, 23);

        DiberitahukanGizi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DiberitahukanGizi.setName("DiberitahukanGizi"); // NOI18N
        DiberitahukanGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiberitahukanGiziKeyPressed(evt);
            }
        });
        FormInput.add(DiberitahukanGizi);
        DiberitahukanGizi.setBounds(160, 2810, 70, 23);

        jLabel406.setText("Jam :");
        jLabel406.setName("jLabel406"); // NOI18N
        FormInput.add(jLabel406);
        jLabel406.setBounds(266, 2810, 37, 23);

        JamDiberitahukanGizi.setFocusTraversalPolicyProvider(true);
        JamDiberitahukanGizi.setName("JamDiberitahukanGizi"); // NOI18N
        JamDiberitahukanGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamDiberitahukanGiziKeyPressed(evt);
            }
        });
        FormInput.add(JamDiberitahukanGizi);
        JamDiberitahukanGizi.setBounds(307, 2810, 50, 23);

        jLabel407.setText("Dibaca & Diketahui Ahli Gizi :");
        jLabel407.setName("jLabel407"); // NOI18N
        FormInput.add(jLabel407);
        jLabel407.setBounds(393, 2810, 152, 23);

        DibacaAhliGizi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DibacaAhliGizi.setName("DibacaAhliGizi"); // NOI18N
        DibacaAhliGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DibacaAhliGiziKeyPressed(evt);
            }
        });
        FormInput.add(DibacaAhliGizi);
        DibacaAhliGizi.setBounds(549, 2810, 70, 23);

        jLabel408.setText("Jam :");
        jLabel408.setName("jLabel408"); // NOI18N
        FormInput.add(jLabel408);
        jLabel408.setBounds(655, 2810, 37, 23);

        JamDibacaAhliGizi.setFocusTraversalPolicyProvider(true);
        JamDibacaAhliGizi.setName("JamDibacaAhliGizi"); // NOI18N
        JamDibacaAhliGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamDibacaAhliGiziKeyPressed(evt);
            }
        });
        FormInput.add(JamDibacaAhliGizi);
        JamDibacaAhliGizi.setBounds(696, 2810, 50, 23);

        jSeparator13.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator13.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator13.setName("jSeparator13"); // NOI18N
        FormInput.add(jSeparator13);
        jSeparator13.setBounds(0, 2840, 880, 1);

        jLabel409.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel409.setText("XII. SKRINING NYERI");
        jLabel409.setName("jLabel409"); // NOI18N
        FormInput.add(jLabel409);
        jLabel409.setBounds(10, 2840, 380, 23);

        jSeparator15.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator15.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator15.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator15.setName("jSeparator15"); // NOI18N
        FormInput.add(jSeparator15);
        jSeparator15.setBounds(365, 2855, 1, 140);

        PanelWall.setBackground(new java.awt.Color(29, 29, 29));
        PanelWall.setBackgroundImage(new javax.swing.ImageIcon(getClass().getResource("/picture/nyeri.png"))); // NOI18N
        PanelWall.setBackgroundImageType(usu.widget.constan.BackgroundConstan.BACKGROUND_IMAGE_STRECT);
        PanelWall.setPreferredSize(new java.awt.Dimension(200, 200));
        PanelWall.setRound(false);
        PanelWall.setWarna(new java.awt.Color(110, 110, 110));
        PanelWall.setLayout(null);
        FormInput.add(PanelWall);
        PanelWall.setBounds(40, 2860, 320, 130);

        jLabel410.setText(":");
        jLabel410.setName("jLabel410"); // NOI18N
        FormInput.add(jLabel410);
        jLabel410.setBounds(370, 2860, 79, 23);

        jLabel411.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel411.setText("Keluhan Nyeri");
        jLabel411.setName("jLabel411"); // NOI18N
        FormInput.add(jLabel411);
        jLabel411.setBounds(374, 2860, 84, 23);

        KeluhanNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KeluhanNyeri.setName("KeluhanNyeri"); // NOI18N
        KeluhanNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanNyeriKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanNyeri);
        KeluhanNyeri.setBounds(453, 2860, 70, 23);

        jLabel412.setText("Alat Ukur :");
        jLabel412.setName("jLabel412"); // NOI18N
        FormInput.add(jLabel412);
        jLabel412.setBounds(550, 2860, 62, 23);

        AlatUkurNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "FLACC", "Wong Baker Face", "NRS", "Comfort Scale" }));
        AlatUkurNyeri.setName("AlatUkurNyeri"); // NOI18N
        AlatUkurNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlatUkurNyeriKeyPressed(evt);
            }
        });
        FormInput.add(AlatUkurNyeri);
        AlatUkurNyeri.setBounds(616, 2860, 125, 23);

        jLabel413.setText("Skala :");
        jLabel413.setName("jLabel413"); // NOI18N
        FormInput.add(jLabel413);
        jLabel413.setBounds(767, 2860, 43, 23);

        SkalaNyeri.setFocusTraversalPolicyProvider(true);
        SkalaNyeri.setName("SkalaNyeri"); // NOI18N
        SkalaNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkalaNyeriKeyPressed(evt);
            }
        });
        FormInput.add(SkalaNyeri);
        SkalaNyeri.setBounds(814, 2860, 40, 23);

        jLabel414.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel414.setText("Kategori");
        jLabel414.setName("jLabel414"); // NOI18N
        FormInput.add(jLabel414);
        jLabel414.setBounds(374, 2890, 54, 23);

        KategoriNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Nyeri", "Nyeri Ringan", "Nyeri Sedang", "Nyeri Berat" }));
        KategoriNyeri.setName("KategoriNyeri"); // NOI18N
        KategoriNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KategoriNyeriKeyPressed(evt);
            }
        });
        FormInput.add(KategoriNyeri);
        KategoriNyeri.setBounds(426, 2890, 105, 23);

        jLabel415.setText(":");
        jLabel415.setName("jLabel415"); // NOI18N
        FormInput.add(jLabel415);
        jLabel415.setBounds(0, 3000, 155, 23);

        jLabel416.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel416.setText("Alat Ukur Sesuai Usia");
        jLabel416.setName("jLabel416"); // NOI18N
        FormInput.add(jLabel416);
        jLabel416.setBounds(44, 3000, 119, 23);

        jLabel417.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel417.setText("FLACC < 3 th/belum bisa bicara, Wong Baker Face 3-9 th, NRS > 9 th, Comfort Scale bila terventilasi");
        jLabel417.setName("jLabel417"); // NOI18N
        FormInput.add(jLabel417);
        jLabel417.setBounds(159, 3000, 497, 23);

        jLabel418.setText(":");
        jLabel418.setName("jLabel418"); // NOI18N
        FormInput.add(jLabel418);
        jLabel418.setBounds(370, 2920, 71, 23);

        jLabel419.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel419.setText("Lokasi Nyeri");
        jLabel419.setName("jLabel419"); // NOI18N
        FormInput.add(jLabel419);
        jLabel419.setBounds(374, 2920, 75, 23);

        LokasiNyeri.setFocusTraversalPolicyProvider(true);
        LokasiNyeri.setName("LokasiNyeri"); // NOI18N
        LokasiNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LokasiNyeriKeyPressed(evt);
            }
        });
        FormInput.add(LokasiNyeri);
        LokasiNyeri.setBounds(445, 2920, 163, 23);

        jLabel420.setText("Lama Nyeri :");
        jLabel420.setName("jLabel420"); // NOI18N
        FormInput.add(jLabel420);
        jLabel420.setBounds(638, 2920, 72, 23);

        LamaNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "< 3 Bulan - Akut", ">= 3 Bulan - Kronik" }));
        LamaNyeri.setName("LamaNyeri"); // NOI18N
        LamaNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaNyeriKeyPressed(evt);
            }
        });
        FormInput.add(LamaNyeri);
        LamaNyeri.setBounds(714, 2920, 140, 23);

        jLabel421.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel421.setText("Memperingan/Memperberat Nyeri :");
        jLabel421.setName("jLabel421"); // NOI18N
        FormInput.add(jLabel421);
        jLabel421.setBounds(44, 3030, 400, 23);

        jLabel422.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel422.setText("Kompres Hangat/Dingin");
        jLabel422.setName("jLabel422"); // NOI18N
        FormInput.add(jLabel422);
        jLabel422.setBounds(99, 3050, 132, 23);

        PeringanNyeriKompres.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriKompres.setName("PeringanNyeriKompres"); // NOI18N
        PeringanNyeriKompres.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriKompresKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriKompres);
        PeringanNyeriKompres.setBounds(227, 3050, 70, 23);

        jLabel423.setText("Digendong/Dipeluk :");
        jLabel423.setName("jLabel423"); // NOI18N
        FormInput.add(jLabel423);
        jLabel423.setBounds(333, 3050, 110, 23);

        PeringanNyeriDigendong.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriDigendong.setName("PeringanNyeriDigendong"); // NOI18N
        PeringanNyeriDigendong.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriDigendongKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriDigendong);
        PeringanNyeriDigendong.setBounds(447, 3050, 70, 23);

        jLabel424.setText("Minum Obat :");
        jLabel424.setName("jLabel424"); // NOI18N
        FormInput.add(jLabel424);
        jLabel424.setBounds(553, 3050, 77, 23);

        PeringanNyeriMinumObat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriMinumObat.setName("PeringanNyeriMinumObat"); // NOI18N
        PeringanNyeriMinumObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriMinumObatKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriMinumObat);
        PeringanNyeriMinumObat.setBounds(634, 3050, 70, 23);

        jLabel425.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel425.setText("Berubah Posisi");
        jLabel425.setName("jLabel425"); // NOI18N
        FormInput.add(jLabel425);
        jLabel425.setBounds(99, 3080, 87, 23);

        PeringanNyeriPosisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        PeringanNyeriPosisi.setName("PeringanNyeriPosisi"); // NOI18N
        PeringanNyeriPosisi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PeringanNyeriPosisiKeyPressed(evt);
            }
        });
        FormInput.add(PeringanNyeriPosisi);
        PeringanNyeriPosisi.setBounds(182, 3080, 70, 23);

        jLabel426.setText("Lain-lain :");
        jLabel426.setName("jLabel426"); // NOI18N
        FormInput.add(jLabel426);
        jLabel426.setBounds(282, 3080, 58, 23);

        KetPeringanNyeri.setFocusTraversalPolicyProvider(true);
        KetPeringanNyeri.setName("KetPeringanNyeri"); // NOI18N
        KetPeringanNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetPeringanNyeriKeyPressed(evt);
            }
        });
        FormInput.add(KetPeringanNyeri);
        KetPeringanNyeri.setBounds(344, 3080, 510, 23);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 3110, 880, 1);

        jLabel427.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel427.setText("XIII. DIAGNOSIS DAN RENCANA KEPERAWATAN");
        jLabel427.setName("jLabel427"); // NOI18N
        FormInput.add(jLabel427);
        jLabel427.setBounds(10, 3110, 380, 23);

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
        Scroll8.setBounds(10, 3130, 400, 143);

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
        BtnTambahMasalah.setBounds(363, 3280, 28, 23);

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
        BtnAllMasalah.setBounds(331, 3280, 28, 23);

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
        BtnCariMasalah.setBounds(299, 3280, 28, 23);

        TCariMasalah.setToolTipText("Alt+C");
        TCariMasalah.setName("TCariMasalah"); // NOI18N
        TCariMasalah.setPreferredSize(new java.awt.Dimension(140, 23));
        TCariMasalah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariMasalahKeyPressed(evt);
            }
        });
        FormInput.add(TCariMasalah);
        TCariMasalah.setBounds(80, 3280, 215, 23);

        label12.setText("Key Word :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(60, 23));
        FormInput.add(label12);
        label12.setBounds(16, 3280, 60, 23);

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
        TabRencanaKeperawatan.setBounds(433, 3130, 420, 143);

        label13.setText("Key Word :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(60, 23));
        FormInput.add(label13);
        label13.setBounds(439, 3280, 60, 23);

        TCariRencana.setToolTipText("Alt+C");
        TCariRencana.setName("TCariRencana"); // NOI18N
        TCariRencana.setPreferredSize(new java.awt.Dimension(215, 23));
        TCariRencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariRencanaKeyPressed(evt);
            }
        });
        FormInput.add(TCariRencana);
        TCariRencana.setBounds(503, 3280, 235, 23);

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
        BtnCariRencana.setBounds(742, 3280, 28, 23);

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
        BtnAllRencana.setBounds(774, 3280, 28, 23);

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
        BtnTambahRencana.setBounds(806, 3280, 28, 23);

        jLabel901.setText(":");
        jLabel901.setName("jLabel901"); // NOI18N
        FormInput.add(jLabel901);
        jLabel901.setBounds(0, 280, 134, 23);

        jLabel902.setText(":");
        jLabel902.setName("jLabel902"); // NOI18N
        FormInput.add(jLabel902);
        jLabel902.setBounds(0, 310, 162, 23);

        jLabel903.setText(":");
        jLabel903.setName("jLabel903"); // NOI18N
        FormInput.add(jLabel903);
        jLabel903.setBounds(0, 480, 134, 23);

        jLabel904.setText(":");
        jLabel904.setName("jLabel904"); // NOI18N
        FormInput.add(jLabel904);
        jLabel904.setBounds(0, 510, 162, 23);

        jLabel905.setText(":");
        jLabel905.setName("jLabel905"); // NOI18N
        FormInput.add(jLabel905);
        jLabel905.setBounds(0, 720, 159, 23);

        jLabel906.setText(":");
        jLabel906.setName("jLabel906"); // NOI18N
        FormInput.add(jLabel906);
        jLabel906.setBounds(0, 750, 126, 23);

        jLabel907.setText(":");
        jLabel907.setName("jLabel907"); // NOI18N
        FormInput.add(jLabel907);
        jLabel907.setBounds(0, 1320, 153, 23);

        jLabel908.setText(":");
        jLabel908.setName("jLabel908"); // NOI18N
        FormInput.add(jLabel908);
        jLabel908.setBounds(0, 1350, 163, 23);

        jLabel909.setText(":");
        jLabel909.setName("jLabel909"); // NOI18N
        FormInput.add(jLabel909);
        jLabel909.setBounds(0, 2010, 141, 23);

        jLabel910.setText(":");
        jLabel910.setName("jLabel910"); // NOI18N
        FormInput.add(jLabel910);
        jLabel910.setBounds(0, 2040, 135, 23);

        jLabel911.setText(":");
        jLabel911.setName("jLabel911"); // NOI18N
        FormInput.add(jLabel911);
        jLabel911.setBounds(0, 2090, 143, 23);

        jLabel912.setText(":");
        jLabel912.setName("jLabel912"); // NOI18N
        FormInput.add(jLabel912);
        jLabel912.setBounds(0, 2120, 167, 23);

        jLabel913.setText(":");
        jLabel913.setName("jLabel913"); // NOI18N
        FormInput.add(jLabel913);
        jLabel913.setBounds(0, 2660, 166, 23);

        jLabel914.setText(":");
        jLabel914.setName("jLabel914"); // NOI18N
        FormInput.add(jLabel914);
        jLabel914.setBounds(0, 2690, 205, 23);

        jLabel915.setText(":");
        jLabel915.setName("jLabel915"); // NOI18N
        FormInput.add(jLabel915);
        jLabel915.setBounds(0, 2720, 222, 23);

        jLabel916.setText(":");
        jLabel916.setName("jLabel916"); // NOI18N
        FormInput.add(jLabel916);
        jLabel916.setBounds(0, 2750, 188, 23);

        jLabel917.setText(":");
        jLabel917.setName("jLabel917"); // NOI18N
        FormInput.add(jLabel917);
        jLabel917.setBounds(0, 2780, 192, 23);

        jLabel918.setText(":");
        jLabel918.setName("jLabel918"); // NOI18N
        FormInput.add(jLabel918);
        jLabel918.setBounds(0, 3050, 223, 23);

        jLabel919.setText(":");
        jLabel919.setName("jLabel919"); // NOI18N
        FormInput.add(jLabel919);
        jLabel919.setBounds(0, 3080, 178, 23);

        jLabel920.setText(":");
        jLabel920.setName("jLabel920"); // NOI18N
        FormInput.add(jLabel920);
        jLabel920.setBounds(370, 2890, 52, 23);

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
                                                append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN INTENSIF ANAK (PICU)<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='9%'><b>PASIEN & PETUGAS</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>I. RIWAYAT KESEHATAN</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='12%'><b>II-IV. KELAHIRAN, IMUNISASI & TUMBUH KEMBANG</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='16%'><b>V-VI. KEADAAN UMUM & PEMERIKSAAN FISIK</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='14%'><b>VII-IX. PSIKOSOSIAL, PENUNJANG & EDUKASI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='14%'><b>X-XI. RISIKO JATUH & SKRINING GIZI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>XII. SKRINING NYERI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='12%'><b>XIII. MASALAH & RENCANA KEPERAWATAN</b></td>").
                                        append("</tr>");
                            for(i=0;i<tabMode.getRowCount();i++){
                                teksmasalah="";
                                ps2=koneksi.prepareStatement(
                                    "select master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak inner join penilaian_awal_keperawatan_intensif_anak_masalah on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                                    "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah");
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
                                    "select master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak inner join penilaian_awal_keperawatan_intensif_anak_rencana on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                                    "where penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana");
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
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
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
                                                            append("<td width='40%' valign='top'>Pekerjaan PJ</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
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
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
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
                                                            append("<td width='40%' valign='top'>Keluhan Utama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lama Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Penyakit Sekarang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Kejang/Epilepsi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Jantung Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Thalasemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Diare</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD DBD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pernah Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Kapan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Dimana</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Sakit Apa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Transfusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Reaksi Transfusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Obat Yang Saat Ini Digunakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Alergi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Thalasemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Anak Ke</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dari Bersaudara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Kehamilan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Kehamilan (Minggu)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Cara Lahir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Menangis Spontan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BB Lahir (Gram)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>PB Lahir (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Kuning</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kelainan Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Status Imunisasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Hepatitis B</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi BCG</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Polio</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi DPT-HB-Hib</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Campak/MR</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi PCV</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Rotavirus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Influenza</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Tengkurap</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Duduk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Berdiri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Gigi Pertama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>ASI Sampai Usia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Susu Formula Mulai</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>MP-ASI Mulai</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Gangguan Perkembangan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kesadaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS E</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS M</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS V</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>TD (mmHg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nadi (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Suhu (°C)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RR (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>SpO2 (%)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BB (Kg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>TB/PB (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lingkar Kepala (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>LILA (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Status Fungsional</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bentuk Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Suara Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Obstruksi Jalan Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jenis Pernapasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,97).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Irama Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,98).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,99).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,100).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pernapasan Cuping Hidung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,101).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Batuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,102).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sekret</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,103).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,104).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Setting Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,105).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Ukuran/Jenis Airway</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,106).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>WSD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,107).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nadi Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,108).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Irama Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,109).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bunyi Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,110).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>CRT (Detik)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,111).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akral</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,112).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sianosis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,113).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses IV Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,114).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses CVC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,115).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses Arteri Line</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,116).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses Intraosseus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,117).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lokasi/Tanggal Akses Vaskuler</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,118).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Ubun-ubun</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,119).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tangis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,120).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kejang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,121).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pupil</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,122).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Refleks Fisiologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,123).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Refleks Patologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,124).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tanda Rangsang Meningeal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,125).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Mukosa Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,126).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,127).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peristaltik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,128).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Selang Makan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,129).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,130).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Produksi Urin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,131).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Intake Oral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,132).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Intake Parenteral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,133).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Bantu Kateter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,134).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Diet</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,135).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pergerakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,136).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kekuatan Otot</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,137).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Turgor Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,138).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Warna Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,139).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Luka/Dekubitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,140).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Respon Anak Saat Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,141).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kecemasan Orang Tua</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,142).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,143).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kebutuhan Spiritual Keluarga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,144).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Kebutuhan Spiritual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,145).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai/Kepercayaan Terkait Perawatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,146).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Nilai/Kepercayaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,147).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,148).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,149).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Laboratorium</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,150).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Radiologi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,151).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Perlu Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,152).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bahasa Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,153).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pendidikan Orang Tua</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,154).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,155).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Cemas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,156).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,157).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,158).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,159).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Emosi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,160).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Buta Huruf</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,161).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Budaya/Spiritual/Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,162).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,163).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Menulis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,164).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Diskusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,165).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Mendengar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,166).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Demonstrasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,167).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Membaca</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,168).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Audio/Visual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,169).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Proses Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,170).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Terapi/Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,171).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Perawatan Di Rumah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,172).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,173).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Umur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,174).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,175).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Jenis Kelamin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,176).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,177).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Diagnosa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,178).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,179).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Gangguan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,180).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,181).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Faktor Lingkungan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,182).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,183).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Respon Pembedahan, Sedasi, Anestesi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,184).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,185).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Penggunaan Obat-obatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,186).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 7</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,187).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Total Skor Humpty Dumpty</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,188).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Status Gizi Klinis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,189).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,190).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Penurunan BB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,191).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,192).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Diare/Muntah/Asupan Berkurang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,193).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,194).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Penyakit Berisiko Malnutrisi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,195).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,196).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Total Skor STRONGkids</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,197).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Diare Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,198).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Jantung Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,199).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko HIV</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,200).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kanker</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,201).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Hati Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,202).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Ginjal Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,203).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko TB Paru</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,204).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kelainan Anatomi Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,205).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Trauma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,206).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kelainan Metabolik Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,207).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Retardasi Mental</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,208).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Keterlambatan Perkembangan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,209).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Rencana/Pasca Operasi Mayor</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,210).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Terpasang Stoma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,211).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Luka Bakar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,212).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Penyakit Berisiko Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,213).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Diberitahukan Ke Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,214).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jam Diberitahukan Ke Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,215).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sudah Dibaca & Diketahui Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,216).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jam Dibaca Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,217).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,218).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Ukur Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,219).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Skala Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,220).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kategori Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,221).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lokasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,222).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lama Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,223).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Kompres Hangat/Dingin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,224).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Digendong/Dipeluk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,225).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Minum Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,226).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Berubah Posisi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,227).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,228).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("Masalah Keperawatan :<br>").append(teksmasalah).append("<br>").
                                                    append("Rencana Keperawatan :<br>").append(teksrencana).append(tbObat.getValueAt(i,229).toString()).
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

                            f = new File("DataPenilaianAwalKeperawatanIntensifAnak.html");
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
                                                append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN INTENSIF ANAK (PICU)<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='9%'><b>PASIEN & PETUGAS</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>I. RIWAYAT KESEHATAN</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='12%'><b>II-IV. KELAHIRAN, IMUNISASI & TUMBUH KEMBANG</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='16%'><b>V-VI. KEADAAN UMUM & PEMERIKSAAN FISIK</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='14%'><b>VII-IX. PSIKOSOSIAL, PENUNJANG & EDUKASI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='14%'><b>X-XI. RISIKO JATUH & SKRINING GIZI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>XII. SKRINING NYERI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='12%'><b>XIII. MASALAH & RENCANA KEPERAWATAN</b></td>").
                                        append("</tr>");
                            for(i=0;i<tabMode.getRowCount();i++){
                                teksmasalah="";
                                ps2=koneksi.prepareStatement(
                                    "select master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak inner join penilaian_awal_keperawatan_intensif_anak_masalah on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                                    "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah");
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
                                    "select master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak inner join penilaian_awal_keperawatan_intensif_anak_rencana on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                                    "where penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana");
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
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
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
                                                            append("<td width='40%' valign='top'>Pekerjaan PJ</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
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
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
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
                                                            append("<td width='40%' valign='top'>Keluhan Utama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lama Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Penyakit Sekarang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Kejang/Epilepsi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Jantung Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Thalasemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Diare</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD DBD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pernah Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Kapan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Dimana</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Sakit Apa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Transfusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Reaksi Transfusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Obat Yang Saat Ini Digunakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Alergi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Thalasemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Anak Ke</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dari Bersaudara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Kehamilan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Kehamilan (Minggu)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Cara Lahir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Menangis Spontan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BB Lahir (Gram)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>PB Lahir (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Kuning</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kelainan Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Status Imunisasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Hepatitis B</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi BCG</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Polio</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi DPT-HB-Hib</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Campak/MR</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi PCV</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Rotavirus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Influenza</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Tengkurap</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Duduk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Berdiri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Gigi Pertama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>ASI Sampai Usia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Susu Formula Mulai</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>MP-ASI Mulai</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Gangguan Perkembangan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kesadaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS E</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS M</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS V</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>TD (mmHg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nadi (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Suhu (°C)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RR (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>SpO2 (%)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BB (Kg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>TB/PB (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lingkar Kepala (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>LILA (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Status Fungsional</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bentuk Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Suara Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Obstruksi Jalan Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jenis Pernapasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,97).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Irama Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,98).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,99).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,100).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pernapasan Cuping Hidung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,101).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Batuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,102).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sekret</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,103).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,104).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Setting Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,105).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Ukuran/Jenis Airway</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,106).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>WSD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,107).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nadi Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,108).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Irama Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,109).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bunyi Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,110).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>CRT (Detik)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,111).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akral</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,112).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sianosis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,113).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses IV Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,114).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses CVC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,115).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses Arteri Line</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,116).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses Intraosseus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,117).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lokasi/Tanggal Akses Vaskuler</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,118).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Ubun-ubun</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,119).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tangis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,120).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kejang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,121).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pupil</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,122).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Refleks Fisiologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,123).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Refleks Patologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,124).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tanda Rangsang Meningeal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,125).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Mukosa Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,126).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,127).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peristaltik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,128).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Selang Makan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,129).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,130).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Produksi Urin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,131).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Intake Oral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,132).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Intake Parenteral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,133).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Bantu Kateter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,134).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Diet</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,135).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pergerakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,136).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kekuatan Otot</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,137).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Turgor Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,138).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Warna Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,139).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Luka/Dekubitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,140).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Respon Anak Saat Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,141).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kecemasan Orang Tua</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,142).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,143).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kebutuhan Spiritual Keluarga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,144).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Kebutuhan Spiritual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,145).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai/Kepercayaan Terkait Perawatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,146).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Nilai/Kepercayaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,147).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,148).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,149).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Laboratorium</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,150).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Radiologi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,151).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Perlu Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,152).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bahasa Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,153).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pendidikan Orang Tua</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,154).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,155).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Cemas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,156).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,157).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,158).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,159).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Emosi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,160).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Buta Huruf</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,161).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Budaya/Spiritual/Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,162).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,163).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Menulis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,164).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Diskusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,165).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Mendengar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,166).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Demonstrasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,167).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Membaca</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,168).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Audio/Visual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,169).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Proses Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,170).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Terapi/Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,171).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Perawatan Di Rumah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,172).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,173).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Umur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,174).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,175).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Jenis Kelamin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,176).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,177).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Diagnosa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,178).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,179).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Gangguan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,180).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,181).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Faktor Lingkungan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,182).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,183).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Respon Pembedahan, Sedasi, Anestesi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,184).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,185).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Penggunaan Obat-obatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,186).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 7</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,187).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Total Skor Humpty Dumpty</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,188).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Status Gizi Klinis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,189).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,190).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Penurunan BB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,191).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,192).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Diare/Muntah/Asupan Berkurang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,193).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,194).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Penyakit Berisiko Malnutrisi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,195).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,196).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Total Skor STRONGkids</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,197).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Diare Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,198).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Jantung Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,199).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko HIV</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,200).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kanker</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,201).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Hati Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,202).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Ginjal Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,203).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko TB Paru</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,204).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kelainan Anatomi Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,205).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Trauma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,206).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kelainan Metabolik Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,207).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Retardasi Mental</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,208).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Keterlambatan Perkembangan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,209).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Rencana/Pasca Operasi Mayor</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,210).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Terpasang Stoma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,211).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Luka Bakar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,212).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Penyakit Berisiko Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,213).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Diberitahukan Ke Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,214).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jam Diberitahukan Ke Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,215).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sudah Dibaca & Diketahui Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,216).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jam Dibaca Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,217).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,218).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Ukur Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,219).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Skala Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,220).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kategori Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,221).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lokasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,222).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lama Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,223).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Kompres Hangat/Dingin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,224).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Digendong/Dipeluk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,225).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Minum Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,226).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Berubah Posisi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,227).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,228).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("Masalah Keperawatan :<br>").append(teksmasalah).append("<br>").
                                                    append("Rencana Keperawatan :<br>").append(teksrencana).append(tbObat.getValueAt(i,229).toString()).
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

                            f = new File("DataPenilaianAwalKeperawatanIntensifAnak.wps");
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
                                                append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL KEPERAWATAN INTENSIF ANAK (PICU)<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='9%'><b>PASIEN & PETUGAS</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='13%'><b>I. RIWAYAT KESEHATAN</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='12%'><b>II-IV. KELAHIRAN, IMUNISASI & TUMBUH KEMBANG</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='16%'><b>V-VI. KEADAAN UMUM & PEMERIKSAAN FISIK</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='14%'><b>VII-IX. PSIKOSOSIAL, PENUNJANG & EDUKASI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='14%'><b>X-XI. RISIKO JATUH & SKRINING GIZI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='10%'><b>XII. SKRINING NYERI</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='12%'><b>XIII. MASALAH & RENCANA KEPERAWATAN</b></td>").
                                        append("</tr>");
                            for(i=0;i<tabMode.getRowCount();i++){
                                teksmasalah="";
                                ps2=koneksi.prepareStatement(
                                    "select master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak inner join penilaian_awal_keperawatan_intensif_anak_masalah on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                                    "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah");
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
                                    "select master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak inner join penilaian_awal_keperawatan_intensif_anak_rencana on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                                    "where penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana");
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
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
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
                                                            append("<td width='40%' valign='top'>Pekerjaan PJ</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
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
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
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
                                                            append("<td width='40%' valign='top'>Keluhan Utama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lama Keluhan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Penyakit Sekarang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Kejang/Epilepsi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Jantung Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Thalasemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Diare</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD DBD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPD Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pernah Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Kapan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Dimana</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dirawat Sakit Apa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Operasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Transfusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Reaksi Transfusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Obat Yang Saat Ini Digunakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Alergi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Asma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Hipertensi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Diabetes Melitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Thalasemia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK TBC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RPK Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Anak Ke</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Dari Bersaudara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Kehamilan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Kehamilan (Minggu)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Cara Lahir</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Menangis Spontan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BB Lahir (Gram)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>PB Lahir (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Riwayat Kuning</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kelainan Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Status Imunisasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Hepatitis B</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi BCG</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Polio</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi DPT-HB-Hib</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Campak/MR</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi PCV</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Rotavirus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Influenza</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Imunisasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Tengkurap</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Duduk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Berdiri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Berjalan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Bicara</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Usia Gigi Pertama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>ASI Sampai Usia</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Susu Formula Mulai</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>MP-ASI Mulai</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Gangguan Perkembangan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kesadaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS E</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS M</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>GCS V</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>TD (mmHg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nadi (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Suhu (°C)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>RR (x/mnt)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>SpO2 (%)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BB (Kg)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,89).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>TB/PB (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,90).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lingkar Kepala (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,91).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>LILA (Cm)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,92).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Status Fungsional</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,93).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bentuk Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,94).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Suara Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,95).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Obstruksi Jalan Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,96).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jenis Pernapasan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,97).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Irama Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,98).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,99).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Retraksi Dada</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,100).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pernapasan Cuping Hidung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,101).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Batuk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,102).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sekret</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,103).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,104).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Setting Alat Bantu Napas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,105).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Ukuran/Jenis Airway</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,106).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>WSD</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,107).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nadi Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,108).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Irama Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,109).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bunyi Jantung</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,110).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>CRT (Detik)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,111).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akral</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,112).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sianosis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,113).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses IV Perifer</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,114).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses CVC</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,115).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses Arteri Line</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,116).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Akses Intraosseus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,117).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lokasi/Tanggal Akses Vaskuler</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,118).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Ubun-ubun</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,119).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tangis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,120).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kejang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,121).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pupil</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,122).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Refleks Fisiologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,123).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Refleks Patologis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,124).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tanda Rangsang Meningeal</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,125).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Mukosa Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,126).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Abdomen</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,127).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peristaltik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,128).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Selang Makan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,129).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>BAB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,130).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Produksi Urin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,131).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Intake Oral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,132).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Intake Parenteral (cc/hari)</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,133).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Bantu Kateter</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,134).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Diet</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,135).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pergerakan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,136).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kekuatan Otot</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,137).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Turgor Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,138).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Warna Kulit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,139).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Luka/Dekubitus</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,140).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Respon Anak Saat Dirawat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,141).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kecemasan Orang Tua</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,142).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Tinggal Dengan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,143).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kebutuhan Spiritual Keluarga</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,144).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Kebutuhan Spiritual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,145).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai/Kepercayaan Terkait Perawatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,146).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Nilai/Kepercayaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,147).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,148).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keterangan Kendala Biaya</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,149).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Laboratorium</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,150).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Radiologi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,151).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Perlu Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,152).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Bahasa Penerjemah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,153).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Pendidikan Orang Tua</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,154).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Bahasa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,155).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Cemas</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,156).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,157).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Pendengaran</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,158).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Penglihatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,159).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Emosi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,160).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Buta Huruf</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,161).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Budaya/Spiritual/Agama</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,162).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Hambatan Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,163).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Menulis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,164).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Diskusi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,165).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Mendengar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,166).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Demonstrasi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,167).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Membaca</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,168).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Belajar Audio/Visual</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,169).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Proses Penyakit</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,170).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Terapi/Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,171).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Perawatan Di Rumah</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,172).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Informasi Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,173).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Umur</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,174).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,175).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Jenis Kelamin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,176).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,177).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Diagnosa</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,178).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,179).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Gangguan Kognitif</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,180).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,181).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Faktor Lingkungan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,182).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 5</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,183).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Respon Pembedahan, Sedasi, Anestesi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,184).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 6</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,185).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Humpty Dumpty Penggunaan Obat-obatan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,186).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai Humpty Dumpty 7</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,187).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Total Skor Humpty Dumpty</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,188).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Status Gizi Klinis</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,189).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 1</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,190).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Penurunan BB</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,191).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 2</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,192).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Diare/Muntah/Asupan Berkurang</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,193).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 3</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,194).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>STRONGkids Penyakit Berisiko Malnutrisi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,195).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Nilai STRONGkids 4</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,196).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Total Skor STRONGkids</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,197).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Diare Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,198).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Jantung Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,199).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko HIV</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,200).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kanker</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,201).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Hati Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,202).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Penyakit Ginjal Kronik</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,203).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko TB Paru</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,204).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kelainan Anatomi Mulut</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,205).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Trauma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,206).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Kelainan Metabolik Bawaan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,207).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Retardasi Mental</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,208).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Keterlambatan Perkembangan</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,209).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Rencana/Pasca Operasi Mayor</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,210).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Terpasang Stoma</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,211).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Berisiko Luka Bakar</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,212).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Penyakit Berisiko Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,213).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Diberitahukan Ke Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,214).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jam Diberitahukan Ke Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,215).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Sudah Dibaca & Diketahui Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,216).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Jam Dibaca Ahli Gizi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,217).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("<table width='100%' border='0' cellpadding='0' cellspacing='0'align='center'>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Keluhan Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,218).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Alat Ukur Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,219).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Skala Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,220).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Kategori Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,221).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lokasi Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,222).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Lama Nyeri</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,223).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Kompres Hangat/Dingin</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,224).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Digendong/Dipeluk</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,225).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Minum Obat</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,226).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Berubah Posisi</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,227).toString()).append("</td>").
                                                        append("</tr>").
                                                        append("<tr class='isi2'>").
                                                            append("<td width='40%' valign='top'>Peringan Nyeri Lain-lain</td><td valign='top'>:&nbsp;</td><td width='59%' valign='top'>").append(tbObat.getValueAt(i,228).toString()).append("</td>").
                                                        append("</tr>").
                                                    append("</table>").
                                                append("</td>").
                                                append("<td valign='top' cellpadding='0' cellspacing='0'>").
                                                    append("Masalah Keperawatan :<br>").append(teksmasalah).append("<br>").
                                                    append("Rencana Keperawatan :<br>").append(teksrencana).append(tbObat.getValueAt(i,229).toString()).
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

                            f = new File("DataPenilaianAwalKeperawatanIntensifAnak.xls");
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
                                "\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Tgl.Lahir\";\"J.K.\";\"Agama\";\"Bahasa\";\"Pekerjaan PJ\";\"Cara Bayar\";\"Tanggal\";\"NIP\";\"Nama Petugas\";\"Kode Dokter\";\"DPJP\";\"Cara Masuk\";\"Keterangan Cara Masuk\";\"Anamnesis\";\"Keterangan Anamnesis\";\"Diagnosis Medis\";\"Kondisi Saat Tiba\";\"Keterangan Kondisi Tiba\";\"Macam Kasus\";\"Keterangan Kasus Trauma\";\"Keluhan Utama\";\"Lama Keluhan\";\"Riwayat Penyakit Sekarang\";\"RPD Asma\";\"RPD Kejang/Epilepsi\";\"RPD Jantung Bawaan\";\"RPD TBC\";\"RPD Thalasemia\";\"RPD Diare\";\"RPD DBD\";\"RPD Lain-lain\";\"Pernah Dirawat\";\"Dirawat Kapan\";\"Dirawat Dimana\";\"Dirawat Sakit Apa\";\"Riwayat Operasi\";\"Riwayat Transfusi\";\"Reaksi Transfusi\";\"Obat Yang Saat Ini Digunakan\";\"Riwayat Alergi\";\"RPK Asma\";\"RPK Hipertensi\";\"RPK Jantung\";\"RPK Diabetes Melitus\";\"RPK Thalasemia\";\"RPK TBC\";\"RPK Lain-lain\";\"Anak Ke\";\"Dari Bersaudara\";\"Usia Kehamilan\";\"Usia Kehamilan (Minggu)\";\"Cara Lahir\";\"Menangis Spontan\";\"BB Lahir (Gram)\";\"PB Lahir (Cm)\";\"Riwayat Kuning\";\"Kelainan Bawaan\";\"Status Imunisasi\";\"Imunisasi Hepatitis B\";\"Imunisasi BCG\";\"Imunisasi Polio\";\"Imunisasi DPT-HB-Hib\";\"Imunisasi Campak/MR\";\"Imunisasi PCV\";\"Imunisasi Rotavirus\";\"Imunisasi Influenza\";\"Imunisasi Lain-lain\";\"Usia Tengkurap\";\"Usia Duduk\";\"Usia Berdiri\";\"Usia Berjalan\";\"Usia Bicara\";\"Usia Gigi Pertama\";\"ASI Sampai Usia\";\"Susu Formula Mulai\";\"MP-ASI Mulai\";\"Gangguan Perkembangan\";\"Kesadaran\";\"GCS E\";\"GCS M\";\"GCS V\";\"TD (mmHg)\";\"Nadi (x/mnt)\";\"Suhu (°C)\";\"RR (x/mnt)\";\"SpO2 (%)\";\"BB (Kg)\";\"TB/PB (Cm)\";\"Lingkar Kepala (Cm)\";\"LILA (Cm)\";\"Status Fungsional\";\"Bentuk Dada\";\"Suara Napas\";\"Obstruksi Jalan Napas\";\"Jenis Pernapasan\";\"Irama Napas\";\"Retraksi Dada\";\"Keterangan Retraksi Dada\";\"Pernapasan Cuping Hidung\";\"Batuk\";\"Sekret\";\"Alat Bantu Napas\";\"Setting Alat Bantu Napas\";\"Ukuran/Jenis Airway\";\"WSD\";\"Nadi Perifer\";\"Irama Jantung\";\"Bunyi Jantung\";\"CRT (Detik)\";\"Akral\";\"Sianosis\";\"Akses IV Perifer\";\"Akses CVC\";\"Akses Arteri Line\";\"Akses Intraosseus\";\"Lokasi/Tanggal Akses Vaskuler\";\"Ubun-ubun\";\"Tangis\";\"Kejang\";\"Pupil\";\"Refleks Fisiologis\";\"Refleks Patologis\";\"Tanda Rangsang Meningeal\";\"Mukosa Mulut\";\"Abdomen\";\"Peristaltik\";\"Selang Makan\";\"BAB\";\"Produksi Urin\";\"Intake Oral (cc/hari)\";\"Intake Parenteral (cc/hari)\";\"Alat Bantu Kateter\";\"Diet\";\"Pergerakan\";\"Kekuatan Otot\";\"Turgor Kulit\";\"Warna Kulit\";\"Luka/Dekubitus\";\"Respon Anak Saat Dirawat\";\"Kecemasan Orang Tua\";\"Tinggal Dengan\";\"Kebutuhan Spiritual Keluarga\";\"Keterangan Kebutuhan Spiritual\";\"Nilai/Kepercayaan Terkait Perawatan\";\"Keterangan Nilai/Kepercayaan\";\"Kendala Biaya\";\"Keterangan Kendala Biaya\";\"Laboratorium\";\"Radiologi\";\"Perlu Penerjemah\";\"Bahasa Penerjemah\";\"Pendidikan Orang Tua\";\"Hambatan Bahasa\";\"Hambatan Cemas\";\"Hambatan Kognitif\";\"Hambatan Pendengaran\";\"Hambatan Penglihatan\";\"Hambatan Emosi\";\"Hambatan Buta Huruf\";\"Hambatan Budaya/Spiritual/Agama\";\"Hambatan Lain-lain\";\"Belajar Menulis\";\"Belajar Diskusi\";\"Belajar Mendengar\";\"Belajar Demonstrasi\";\"Belajar Membaca\";\"Belajar Audio/Visual\";\"Informasi Proses Penyakit\";\"Informasi Terapi/Obat\";\"Informasi Perawatan Di Rumah\";\"Informasi Lain-lain\";\"Humpty Dumpty Umur\";\"Nilai Humpty Dumpty 1\";\"Humpty Dumpty Jenis Kelamin\";\"Nilai Humpty Dumpty 2\";\"Humpty Dumpty Diagnosa\";\"Nilai Humpty Dumpty 3\";\"Humpty Dumpty Gangguan Kognitif\";\"Nilai Humpty Dumpty 4\";\"Humpty Dumpty Faktor Lingkungan\";\"Nilai Humpty Dumpty 5\";\"Humpty Dumpty Respon Pembedahan, Sedasi, Anestesi\";\"Nilai Humpty Dumpty 6\";\"Humpty Dumpty Penggunaan Obat-obatan\";\"Nilai Humpty Dumpty 7\";\"Total Skor Humpty Dumpty\";\"STRONGkids Status Gizi Klinis\";\"Nilai STRONGkids 1\";\"STRONGkids Penurunan BB\";\"Nilai STRONGkids 2\";\"STRONGkids Diare/Muntah/Asupan Berkurang\";\"Nilai STRONGkids 3\";\"STRONGkids Penyakit Berisiko Malnutrisi\";\"Nilai STRONGkids 4\";\"Total Skor STRONGkids\";\"Berisiko Diare Kronik\";\"Berisiko Penyakit Jantung Bawaan\";\"Berisiko HIV\";\"Berisiko Kanker\";\"Berisiko Penyakit Hati Kronik\";\"Berisiko Penyakit Ginjal Kronik\";\"Berisiko TB Paru\";\"Berisiko Kelainan Anatomi Mulut\";\"Berisiko Trauma\";\"Berisiko Kelainan Metabolik Bawaan\";\"Berisiko Retardasi Mental\";\"Berisiko Keterlambatan Perkembangan\";\"Berisiko Rencana/Pasca Operasi Mayor\";\"Berisiko Terpasang Stoma\";\"Berisiko Luka Bakar\";\"Penyakit Berisiko Lain-lain\";\"Diberitahukan Ke Gizi\";\"Jam Diberitahukan Ke Gizi\";\"Sudah Dibaca & Diketahui Ahli Gizi\";\"Jam Dibaca Ahli Gizi\";\"Keluhan Nyeri\";\"Alat Ukur Nyeri\";\"Skala Nyeri\";\"Kategori Nyeri\";\"Lokasi Nyeri\";\"Lama Nyeri\";\"Peringan Nyeri Kompres Hangat/Dingin\";\"Peringan Nyeri Digendong/Dipeluk\";\"Peringan Nyeri Minum Obat\";\"Peringan Nyeri Berubah Posisi\";\"Peringan Nyeri Lain-lain\";\"Rencana Keperawatan Lainnya\"\n"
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
                                    .append(tbObat.getValueAt(i,191).toString()).append("\";\"")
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
                                    .append(tbObat.getValueAt(i,229).toString()).append("\n")
                                ;
                            }
                            f = new File("DataPenilaianAwalKeperawatanIntensifAnak.csv");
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
        Valid.pindah(evt,KetKasusTrauma,KeluhanUtama);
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

    private void KeluhanUtamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanUtamaKeyPressed
        Valid.pindah(evt,DiagnosisMedis,LamaKeluhan);
    }//GEN-LAST:event_KeluhanUtamaKeyPressed

    private void LamaKeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaKeluhanKeyPressed
        Valid.pindah(evt,KeluhanUtama,RiwayatPenyakitSekarang);
    }//GEN-LAST:event_LamaKeluhanKeyPressed

    private void RiwayatPenyakitSekarangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatPenyakitSekarangKeyPressed
        Valid.pindah2(evt,LamaKeluhan,RpdAsma);
    }//GEN-LAST:event_RiwayatPenyakitSekarangKeyPressed

    private void RpdAsmaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdAsmaKeyPressed
        Valid.pindah(evt,RiwayatPenyakitSekarang,RpdKejang);
    }//GEN-LAST:event_RpdAsmaKeyPressed

    private void RpdKejangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdKejangKeyPressed
        Valid.pindah(evt,RpdAsma,RpdJantungBawaan);
    }//GEN-LAST:event_RpdKejangKeyPressed

    private void RpdJantungBawaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdJantungBawaanKeyPressed
        Valid.pindah(evt,RpdKejang,RpdTBC);
    }//GEN-LAST:event_RpdJantungBawaanKeyPressed

    private void RpdTBCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdTBCKeyPressed
        Valid.pindah(evt,RpdJantungBawaan,RpdThalasemia);
    }//GEN-LAST:event_RpdTBCKeyPressed

    private void RpdThalasemiaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdThalasemiaKeyPressed
        Valid.pindah(evt,RpdTBC,RpdDiare);
    }//GEN-LAST:event_RpdThalasemiaKeyPressed

    private void RpdDiareKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdDiareKeyPressed
        Valid.pindah(evt,RpdThalasemia,RpdDBD);
    }//GEN-LAST:event_RpdDiareKeyPressed

    private void RpdDBDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdDBDKeyPressed
        Valid.pindah(evt,RpdDiare,RpdLainnya);
    }//GEN-LAST:event_RpdDBDKeyPressed

    private void RpdLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpdLainnyaKeyPressed
        Valid.pindah(evt,RpdDBD,PernahDirawat);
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
        Valid.pindah(evt,DirawatSakit,RiwayatTransfusi);
    }//GEN-LAST:event_RiwayatOperasiKeyPressed

    private void RiwayatTransfusiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatTransfusiKeyPressed
        Valid.pindah(evt,RiwayatOperasi,ReaksiTransfusi);
    }//GEN-LAST:event_RiwayatTransfusiKeyPressed

    private void ReaksiTransfusiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ReaksiTransfusiKeyPressed
        Valid.pindah(evt,RiwayatTransfusi,ObatSaatIni);
    }//GEN-LAST:event_ReaksiTransfusiKeyPressed

    private void ObatSaatIniKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ObatSaatIniKeyPressed
        Valid.pindah(evt,ReaksiTransfusi,Alergi);
    }//GEN-LAST:event_ObatSaatIniKeyPressed

    private void AlergiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlergiKeyPressed
        Valid.pindah(evt,ObatSaatIni,RpkAsma);
    }//GEN-LAST:event_AlergiKeyPressed

    private void RpkAsmaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkAsmaKeyPressed
        Valid.pindah(evt,Alergi,RpkHipertensi);
    }//GEN-LAST:event_RpkAsmaKeyPressed

    private void RpkHipertensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkHipertensiKeyPressed
        Valid.pindah(evt,RpkAsma,RpkJantung);
    }//GEN-LAST:event_RpkHipertensiKeyPressed

    private void RpkJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkJantungKeyPressed
        Valid.pindah(evt,RpkHipertensi,RpkDiabetes);
    }//GEN-LAST:event_RpkJantungKeyPressed

    private void RpkDiabetesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkDiabetesKeyPressed
        Valid.pindah(evt,RpkJantung,RpkThalasemia);
    }//GEN-LAST:event_RpkDiabetesKeyPressed

    private void RpkThalasemiaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkThalasemiaKeyPressed
        Valid.pindah(evt,RpkDiabetes,RpkTBC);
    }//GEN-LAST:event_RpkThalasemiaKeyPressed

    private void RpkTBCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkTBCKeyPressed
        Valid.pindah(evt,RpkThalasemia,RpkLainnya);
    }//GEN-LAST:event_RpkTBCKeyPressed

    private void RpkLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RpkLainnyaKeyPressed
        Valid.pindah(evt,RpkTBC,AnakKe);
    }//GEN-LAST:event_RpkLainnyaKeyPressed

    private void AnakKeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AnakKeKeyPressed
        Valid.pindah(evt,RpkLainnya,JumlahSaudara);
    }//GEN-LAST:event_AnakKeKeyPressed

    private void JumlahSaudaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JumlahSaudaraKeyPressed
        Valid.pindah(evt,AnakKe,UsiaKehamilan);
    }//GEN-LAST:event_JumlahSaudaraKeyPressed

    private void UsiaKehamilanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsiaKehamilanKeyPressed
        Valid.pindah(evt,JumlahSaudara,MingguKehamilan);
    }//GEN-LAST:event_UsiaKehamilanKeyPressed

    private void MingguKehamilanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MingguKehamilanKeyPressed
        Valid.pindah(evt,UsiaKehamilan,CaraLahir);
    }//GEN-LAST:event_MingguKehamilanKeyPressed

    private void CaraLahirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CaraLahirKeyPressed
        Valid.pindah(evt,MingguKehamilan,MenangisSpontan);
    }//GEN-LAST:event_CaraLahirKeyPressed

    private void MenangisSpontanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenangisSpontanKeyPressed
        Valid.pindah(evt,CaraLahir,BBLahir);
    }//GEN-LAST:event_MenangisSpontanKeyPressed

    private void BBLahirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BBLahirKeyPressed
        Valid.pindah(evt,MenangisSpontan,PBLahir);
    }//GEN-LAST:event_BBLahirKeyPressed

    private void PBLahirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PBLahirKeyPressed
        Valid.pindah(evt,BBLahir,RiwayatKuning);
    }//GEN-LAST:event_PBLahirKeyPressed

    private void RiwayatKuningKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatKuningKeyPressed
        Valid.pindah(evt,PBLahir,KelainanBawaan);
    }//GEN-LAST:event_RiwayatKuningKeyPressed

    private void KelainanBawaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelainanBawaanKeyPressed
        Valid.pindah(evt,RiwayatKuning,StatusImunisasi);
    }//GEN-LAST:event_KelainanBawaanKeyPressed

    private void StatusImunisasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusImunisasiKeyPressed
        Valid.pindah(evt,KelainanBawaan,ImunisasiHepatitisB);
    }//GEN-LAST:event_StatusImunisasiKeyPressed

    private void ImunisasiHepatitisBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiHepatitisBKeyPressed
        Valid.pindah(evt,StatusImunisasi,ImunisasiBCG);
    }//GEN-LAST:event_ImunisasiHepatitisBKeyPressed

    private void ImunisasiBCGKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiBCGKeyPressed
        Valid.pindah(evt,ImunisasiHepatitisB,ImunisasiPolio);
    }//GEN-LAST:event_ImunisasiBCGKeyPressed

    private void ImunisasiPolioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiPolioKeyPressed
        Valid.pindah(evt,ImunisasiBCG,ImunisasiDPT);
    }//GEN-LAST:event_ImunisasiPolioKeyPressed

    private void ImunisasiDPTKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiDPTKeyPressed
        Valid.pindah(evt,ImunisasiPolio,ImunisasiCampak);
    }//GEN-LAST:event_ImunisasiDPTKeyPressed

    private void ImunisasiCampakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiCampakKeyPressed
        Valid.pindah(evt,ImunisasiDPT,ImunisasiPCV);
    }//GEN-LAST:event_ImunisasiCampakKeyPressed

    private void ImunisasiPCVKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiPCVKeyPressed
        Valid.pindah(evt,ImunisasiCampak,ImunisasiRotavirus);
    }//GEN-LAST:event_ImunisasiPCVKeyPressed

    private void ImunisasiRotavirusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiRotavirusKeyPressed
        Valid.pindah(evt,ImunisasiPCV,ImunisasiInfluenza);
    }//GEN-LAST:event_ImunisasiRotavirusKeyPressed

    private void ImunisasiInfluenzaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiInfluenzaKeyPressed
        Valid.pindah(evt,ImunisasiRotavirus,ImunisasiLainnya);
    }//GEN-LAST:event_ImunisasiInfluenzaKeyPressed

    private void ImunisasiLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ImunisasiLainnyaKeyPressed
        Valid.pindah(evt,ImunisasiInfluenza,UsiaTengkurap);
    }//GEN-LAST:event_ImunisasiLainnyaKeyPressed

    private void UsiaTengkurapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsiaTengkurapKeyPressed
        Valid.pindah(evt,ImunisasiLainnya,UsiaDuduk);
    }//GEN-LAST:event_UsiaTengkurapKeyPressed

    private void UsiaDudukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsiaDudukKeyPressed
        Valid.pindah(evt,UsiaTengkurap,UsiaBerdiri);
    }//GEN-LAST:event_UsiaDudukKeyPressed

    private void UsiaBerdiriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsiaBerdiriKeyPressed
        Valid.pindah(evt,UsiaDuduk,UsiaBerjalan);
    }//GEN-LAST:event_UsiaBerdiriKeyPressed

    private void UsiaBerjalanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsiaBerjalanKeyPressed
        Valid.pindah(evt,UsiaBerdiri,UsiaBicara);
    }//GEN-LAST:event_UsiaBerjalanKeyPressed

    private void UsiaBicaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsiaBicaraKeyPressed
        Valid.pindah(evt,UsiaBerjalan,UsiaGigiPertama);
    }//GEN-LAST:event_UsiaBicaraKeyPressed

    private void UsiaGigiPertamaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsiaGigiPertamaKeyPressed
        Valid.pindah(evt,UsiaBicara,ASISampai);
    }//GEN-LAST:event_UsiaGigiPertamaKeyPressed

    private void ASISampaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ASISampaiKeyPressed
        Valid.pindah(evt,UsiaGigiPertama,SusuFormula);
    }//GEN-LAST:event_ASISampaiKeyPressed

    private void SusuFormulaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SusuFormulaKeyPressed
        Valid.pindah(evt,ASISampai,MPASI);
    }//GEN-LAST:event_SusuFormulaKeyPressed

    private void MPASIKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MPASIKeyPressed
        Valid.pindah(evt,SusuFormula,GangguanPerkembangan);
    }//GEN-LAST:event_MPASIKeyPressed

    private void GangguanPerkembanganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GangguanPerkembanganKeyPressed
        Valid.pindah(evt,MPASI,Kesadaran);
    }//GEN-LAST:event_GangguanPerkembanganKeyPressed

    private void KesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesadaranKeyPressed
        Valid.pindah(evt,GangguanPerkembangan,GCSE);
    }//GEN-LAST:event_KesadaranKeyPressed

    private void GCSEKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GCSEKeyPressed
        Valid.pindah(evt,Kesadaran,GCSM);
    }//GEN-LAST:event_GCSEKeyPressed

    private void GCSMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GCSMKeyPressed
        Valid.pindah(evt,GCSE,GCSV);
    }//GEN-LAST:event_GCSMKeyPressed

    private void GCSVKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GCSVKeyPressed
        Valid.pindah(evt,GCSM,TD);
    }//GEN-LAST:event_GCSVKeyPressed

    private void TDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDKeyPressed
        Valid.pindah(evt,GCSV,Nadi);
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
        Valid.pindah(evt,TB,LILA);
    }//GEN-LAST:event_LingkarKepalaKeyPressed

    private void LILAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LILAKeyPressed
        Valid.pindah(evt,LingkarKepala,StatusFungsional);
    }//GEN-LAST:event_LILAKeyPressed

    private void StatusFungsionalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusFungsionalKeyPressed
        Valid.pindah(evt,LILA,BentukDada);
    }//GEN-LAST:event_StatusFungsionalKeyPressed

    private void BentukDadaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BentukDadaKeyPressed
        Valid.pindah(evt,StatusFungsional,SuaraNapas);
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
        Valid.pindah(evt,AlatBantuNapas,UkuranAirway);
    }//GEN-LAST:event_KetAlatBantuNapasKeyPressed

    private void UkuranAirwayKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UkuranAirwayKeyPressed
        Valid.pindah(evt,KetAlatBantuNapas,WSD);
    }//GEN-LAST:event_UkuranAirwayKeyPressed

    private void WSDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WSDKeyPressed
        Valid.pindah(evt,UkuranAirway,NadiPerifer);
    }//GEN-LAST:event_WSDKeyPressed

    private void NadiPeriferKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NadiPeriferKeyPressed
        Valid.pindah(evt,WSD,IramaJantung);
    }//GEN-LAST:event_NadiPeriferKeyPressed

    private void IramaJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IramaJantungKeyPressed
        Valid.pindah(evt,NadiPerifer,BunyiJantung);
    }//GEN-LAST:event_IramaJantungKeyPressed

    private void BunyiJantungKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BunyiJantungKeyPressed
        Valid.pindah(evt,IramaJantung,CRT);
    }//GEN-LAST:event_BunyiJantungKeyPressed

    private void CRTKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CRTKeyPressed
        Valid.pindah(evt,BunyiJantung,Akral);
    }//GEN-LAST:event_CRTKeyPressed

    private void AkralKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AkralKeyPressed
        Valid.pindah(evt,CRT,Sianosis);
    }//GEN-LAST:event_AkralKeyPressed

    private void SianosisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SianosisKeyPressed
        Valid.pindah(evt,Akral,AksesIVPerifer);
    }//GEN-LAST:event_SianosisKeyPressed

    private void AksesIVPeriferKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AksesIVPeriferKeyPressed
        Valid.pindah(evt,Sianosis,AksesCVC);
    }//GEN-LAST:event_AksesIVPeriferKeyPressed

    private void AksesCVCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AksesCVCKeyPressed
        Valid.pindah(evt,AksesIVPerifer,AksesArteriLine);
    }//GEN-LAST:event_AksesCVCKeyPressed

    private void AksesArteriLineKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AksesArteriLineKeyPressed
        Valid.pindah(evt,AksesCVC,AksesIntraosseus);
    }//GEN-LAST:event_AksesArteriLineKeyPressed

    private void AksesIntraosseusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AksesIntraosseusKeyPressed
        Valid.pindah(evt,AksesArteriLine,KetAksesVaskuler);
    }//GEN-LAST:event_AksesIntraosseusKeyPressed

    private void KetAksesVaskulerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetAksesVaskulerKeyPressed
        Valid.pindah(evt,AksesIntraosseus,UbunUbun);
    }//GEN-LAST:event_KetAksesVaskulerKeyPressed

    private void UbunUbunKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UbunUbunKeyPressed
        Valid.pindah(evt,KetAksesVaskuler,Tangis);
    }//GEN-LAST:event_UbunUbunKeyPressed

    private void TangisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TangisKeyPressed
        Valid.pindah(evt,UbunUbun,Kejang);
    }//GEN-LAST:event_TangisKeyPressed

    private void KejangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KejangKeyPressed
        Valid.pindah(evt,Tangis,Pupil);
    }//GEN-LAST:event_KejangKeyPressed

    private void PupilKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PupilKeyPressed
        Valid.pindah(evt,Kejang,RefleksFisiologis);
    }//GEN-LAST:event_PupilKeyPressed

    private void RefleksFisiologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RefleksFisiologisKeyPressed
        Valid.pindah(evt,Pupil,RefleksPatologis);
    }//GEN-LAST:event_RefleksFisiologisKeyPressed

    private void RefleksPatologisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RefleksPatologisKeyPressed
        Valid.pindah(evt,RefleksFisiologis,RangsangMeningeal);
    }//GEN-LAST:event_RefleksPatologisKeyPressed

    private void RangsangMeningealKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RangsangMeningealKeyPressed
        Valid.pindah(evt,RefleksPatologis,MukosaMulut);
    }//GEN-LAST:event_RangsangMeningealKeyPressed

    private void MukosaMulutKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MukosaMulutKeyPressed
        Valid.pindah(evt,RangsangMeningeal,Abdomen);
    }//GEN-LAST:event_MukosaMulutKeyPressed

    private void AbdomenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AbdomenKeyPressed
        Valid.pindah(evt,MukosaMulut,Peristaltik);
    }//GEN-LAST:event_AbdomenKeyPressed

    private void PeristaltikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeristaltikKeyPressed
        Valid.pindah(evt,Abdomen,SelangMakan);
    }//GEN-LAST:event_PeristaltikKeyPressed

    private void SelangMakanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SelangMakanKeyPressed
        Valid.pindah(evt,Peristaltik,BAB);
    }//GEN-LAST:event_SelangMakanKeyPressed

    private void BABKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BABKeyPressed
        Valid.pindah(evt,SelangMakan,Diet);
    }//GEN-LAST:event_BABKeyPressed

    private void DietKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DietKeyPressed
        Valid.pindah(evt,BAB,ProduksiUrin);
    }//GEN-LAST:event_DietKeyPressed

    private void ProduksiUrinKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ProduksiUrinKeyPressed
        Valid.pindah(evt,Diet,IntakeOral);
    }//GEN-LAST:event_ProduksiUrinKeyPressed

    private void IntakeOralKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IntakeOralKeyPressed
        Valid.pindah(evt,ProduksiUrin,IntakeParenteral);
    }//GEN-LAST:event_IntakeOralKeyPressed

    private void IntakeParenteralKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IntakeParenteralKeyPressed
        Valid.pindah(evt,IntakeOral,Kateter);
    }//GEN-LAST:event_IntakeParenteralKeyPressed

    private void KateterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KateterKeyPressed
        Valid.pindah(evt,IntakeParenteral,Pergerakan);
    }//GEN-LAST:event_KateterKeyPressed

    private void PergerakanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PergerakanKeyPressed
        Valid.pindah(evt,Kateter,KekuatanOtot);
    }//GEN-LAST:event_PergerakanKeyPressed

    private void KekuatanOtotKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KekuatanOtotKeyPressed
        Valid.pindah(evt,Pergerakan,TurgorKulit);
    }//GEN-LAST:event_KekuatanOtotKeyPressed

    private void TurgorKulitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TurgorKulitKeyPressed
        Valid.pindah(evt,KekuatanOtot,WarnaKulit);
    }//GEN-LAST:event_TurgorKulitKeyPressed

    private void WarnaKulitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WarnaKulitKeyPressed
        Valid.pindah(evt,TurgorKulit,Luka);
    }//GEN-LAST:event_WarnaKulitKeyPressed

    private void LukaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LukaKeyPressed
        Valid.pindah(evt,WarnaKulit,ResponAnak);
    }//GEN-LAST:event_LukaKeyPressed

    private void ResponAnakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ResponAnakKeyPressed
        Valid.pindah(evt,Luka,KecemasanOrangTua);
    }//GEN-LAST:event_ResponAnakKeyPressed

    private void KecemasanOrangTuaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KecemasanOrangTuaKeyPressed
        Valid.pindah(evt,ResponAnak,TinggalDengan);
    }//GEN-LAST:event_KecemasanOrangTuaKeyPressed

    private void TinggalDenganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TinggalDenganKeyPressed
        Valid.pindah(evt,KecemasanOrangTua,KebutuhanSpiritual);
    }//GEN-LAST:event_TinggalDenganKeyPressed

    private void KebutuhanSpiritualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KebutuhanSpiritualKeyPressed
        Valid.pindah(evt,TinggalDengan,KetKebutuhanSpiritual);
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
        Valid.pindah(evt,KendalaBiaya,Laboratorium);
    }//GEN-LAST:event_KetKendalaBiayaKeyPressed

    private void LaboratoriumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LaboratoriumKeyPressed
        Valid.pindah2(evt,KetKendalaBiaya,Radiologi);
    }//GEN-LAST:event_LaboratoriumKeyPressed

    private void RadiologiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RadiologiKeyPressed
        Valid.pindah2(evt,Laboratorium,Penerjemah);
    }//GEN-LAST:event_RadiologiKeyPressed

    private void PenerjemahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenerjemahKeyPressed
        Valid.pindah(evt,Radiologi,KetPenerjemah);
    }//GEN-LAST:event_PenerjemahKeyPressed

    private void KetPenerjemahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetPenerjemahKeyPressed
        Valid.pindah(evt,Penerjemah,PendidikanOrangTua);
    }//GEN-LAST:event_KetPenerjemahKeyPressed

    private void PendidikanOrangTuaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PendidikanOrangTuaKeyPressed
        Valid.pindah(evt,KetPenerjemah,HambatanBahasa);
    }//GEN-LAST:event_PendidikanOrangTuaKeyPressed

    private void HambatanBahasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanBahasaKeyPressed
        Valid.pindah(evt,PendidikanOrangTua,HambatanCemas);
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
        Valid.pindah(evt,HambatanPendengaran,HambatanEmosi);
    }//GEN-LAST:event_HambatanPenglihatanKeyPressed

    private void HambatanEmosiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanEmosiKeyPressed
        Valid.pindah(evt,HambatanPenglihatan,HambatanButaHuruf);
    }//GEN-LAST:event_HambatanEmosiKeyPressed

    private void HambatanButaHurufKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanButaHurufKeyPressed
        Valid.pindah(evt,HambatanEmosi,HambatanBudaya);
    }//GEN-LAST:event_HambatanButaHurufKeyPressed

    private void HambatanBudayaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanBudayaKeyPressed
        Valid.pindah(evt,HambatanButaHuruf,KetHambatan);
    }//GEN-LAST:event_HambatanBudayaKeyPressed

    private void KetHambatanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetHambatanKeyPressed
        Valid.pindah(evt,HambatanBudaya,BelajarMenulis);
    }//GEN-LAST:event_KetHambatanKeyPressed

    private void BelajarMenulisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarMenulisKeyPressed
        Valid.pindah(evt,KetHambatan,BelajarDiskusi);
    }//GEN-LAST:event_BelajarMenulisKeyPressed

    private void BelajarDiskusiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarDiskusiKeyPressed
        Valid.pindah(evt,BelajarMenulis,BelajarMendengar);
    }//GEN-LAST:event_BelajarDiskusiKeyPressed

    private void BelajarMendengarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarMendengarKeyPressed
        Valid.pindah(evt,BelajarDiskusi,BelajarDemonstrasi);
    }//GEN-LAST:event_BelajarMendengarKeyPressed

    private void BelajarDemonstrasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarDemonstrasiKeyPressed
        Valid.pindah(evt,BelajarMendengar,BelajarMembaca);
    }//GEN-LAST:event_BelajarDemonstrasiKeyPressed

    private void BelajarMembacaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarMembacaKeyPressed
        Valid.pindah(evt,BelajarDemonstrasi,BelajarAudioVisual);
    }//GEN-LAST:event_BelajarMembacaKeyPressed

    private void BelajarAudioVisualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BelajarAudioVisualKeyPressed
        Valid.pindah(evt,BelajarMembaca,InfoProsesPenyakit);
    }//GEN-LAST:event_BelajarAudioVisualKeyPressed

    private void InfoProsesPenyakitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InfoProsesPenyakitKeyPressed
        Valid.pindah(evt,BelajarAudioVisual,InfoTerapiObat);
    }//GEN-LAST:event_InfoProsesPenyakitKeyPressed

    private void InfoTerapiObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InfoTerapiObatKeyPressed
        Valid.pindah(evt,InfoProsesPenyakit,InfoPerawatanRumah);
    }//GEN-LAST:event_InfoTerapiObatKeyPressed

    private void InfoPerawatanRumahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InfoPerawatanRumahKeyPressed
        Valid.pindah(evt,InfoTerapiObat,KetInfoLainnya);
    }//GEN-LAST:event_InfoPerawatanRumahKeyPressed

    private void KetInfoLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetInfoLainnyaKeyPressed
        Valid.pindah(evt,InfoPerawatanRumah,SkalaHD1);
    }//GEN-LAST:event_KetInfoLainnyaKeyPressed

    private void SkalaHD1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaHD1KeyPressed
        Valid.pindah(evt,KetInfoLainnya,SkalaHD2);
    }//GEN-LAST:event_SkalaHD1KeyPressed

    private void SkalaHD2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaHD2KeyPressed
        Valid.pindah(evt,SkalaHD1,SkalaHD3);
    }//GEN-LAST:event_SkalaHD2KeyPressed

    private void SkalaHD3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaHD3KeyPressed
        Valid.pindah(evt,SkalaHD2,SkalaHD4);
    }//GEN-LAST:event_SkalaHD3KeyPressed

    private void SkalaHD4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaHD4KeyPressed
        Valid.pindah(evt,SkalaHD3,SkalaHD5);
    }//GEN-LAST:event_SkalaHD4KeyPressed

    private void SkalaHD5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaHD5KeyPressed
        Valid.pindah(evt,SkalaHD4,SkalaHD6);
    }//GEN-LAST:event_SkalaHD5KeyPressed

    private void SkalaHD6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaHD6KeyPressed
        Valid.pindah(evt,SkalaHD5,SkalaHD7);
    }//GEN-LAST:event_SkalaHD6KeyPressed

    private void SkalaHD7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaHD7KeyPressed
        Valid.pindah(evt,SkalaHD6,SkalaSK1);
    }//GEN-LAST:event_SkalaHD7KeyPressed

    private void SkalaSK1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaSK1KeyPressed
        Valid.pindah(evt,SkalaHD7,SkalaSK2);
    }//GEN-LAST:event_SkalaSK1KeyPressed

    private void SkalaSK2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaSK2KeyPressed
        Valid.pindah(evt,SkalaSK1,SkalaSK3);
    }//GEN-LAST:event_SkalaSK2KeyPressed

    private void SkalaSK3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaSK3KeyPressed
        Valid.pindah(evt,SkalaSK2,SkalaSK4);
    }//GEN-LAST:event_SkalaSK3KeyPressed

    private void SkalaSK4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkalaSK4KeyPressed
        Valid.pindah(evt,SkalaSK3,BerisikoDiareKronik);
    }//GEN-LAST:event_SkalaSK4KeyPressed

    private void BerisikoDiareKronikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoDiareKronikKeyPressed
        Valid.pindah(evt,SkalaSK4,BerisikoPJB);
    }//GEN-LAST:event_BerisikoDiareKronikKeyPressed

    private void BerisikoPJBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoPJBKeyPressed
        Valid.pindah(evt,BerisikoDiareKronik,BerisikoHIV);
    }//GEN-LAST:event_BerisikoPJBKeyPressed

    private void BerisikoHIVKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoHIVKeyPressed
        Valid.pindah(evt,BerisikoPJB,BerisikoKanker);
    }//GEN-LAST:event_BerisikoHIVKeyPressed

    private void BerisikoKankerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoKankerKeyPressed
        Valid.pindah(evt,BerisikoHIV,BerisikoHatiKronik);
    }//GEN-LAST:event_BerisikoKankerKeyPressed

    private void BerisikoHatiKronikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoHatiKronikKeyPressed
        Valid.pindah(evt,BerisikoKanker,BerisikoGinjalKronik);
    }//GEN-LAST:event_BerisikoHatiKronikKeyPressed

    private void BerisikoGinjalKronikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoGinjalKronikKeyPressed
        Valid.pindah(evt,BerisikoHatiKronik,BerisikoTBParu);
    }//GEN-LAST:event_BerisikoGinjalKronikKeyPressed

    private void BerisikoTBParuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoTBParuKeyPressed
        Valid.pindah(evt,BerisikoGinjalKronik,BerisikoKelainanMulut);
    }//GEN-LAST:event_BerisikoTBParuKeyPressed

    private void BerisikoKelainanMulutKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoKelainanMulutKeyPressed
        Valid.pindah(evt,BerisikoTBParu,BerisikoTrauma);
    }//GEN-LAST:event_BerisikoKelainanMulutKeyPressed

    private void BerisikoTraumaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoTraumaKeyPressed
        Valid.pindah(evt,BerisikoKelainanMulut,BerisikoMetabolik);
    }//GEN-LAST:event_BerisikoTraumaKeyPressed

    private void BerisikoMetabolikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoMetabolikKeyPressed
        Valid.pindah(evt,BerisikoTrauma,BerisikoRetardasiMental);
    }//GEN-LAST:event_BerisikoMetabolikKeyPressed

    private void BerisikoRetardasiMentalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoRetardasiMentalKeyPressed
        Valid.pindah(evt,BerisikoMetabolik,BerisikoKeterlambatanPerkembangan);
    }//GEN-LAST:event_BerisikoRetardasiMentalKeyPressed

    private void BerisikoKeterlambatanPerkembanganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoKeterlambatanPerkembanganKeyPressed
        Valid.pindah(evt,BerisikoRetardasiMental,BerisikoOperasiMayor);
    }//GEN-LAST:event_BerisikoKeterlambatanPerkembanganKeyPressed

    private void BerisikoOperasiMayorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoOperasiMayorKeyPressed
        Valid.pindah(evt,BerisikoKeterlambatanPerkembangan,BerisikoStoma);
    }//GEN-LAST:event_BerisikoOperasiMayorKeyPressed

    private void BerisikoStomaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoStomaKeyPressed
        Valid.pindah(evt,BerisikoOperasiMayor,BerisikoLukaBakar);
    }//GEN-LAST:event_BerisikoStomaKeyPressed

    private void BerisikoLukaBakarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerisikoLukaBakarKeyPressed
        Valid.pindah(evt,BerisikoStoma,KetBerisiko);
    }//GEN-LAST:event_BerisikoLukaBakarKeyPressed

    private void KetBerisikoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetBerisikoKeyPressed
        Valid.pindah(evt,BerisikoLukaBakar,DiberitahukanGizi);
    }//GEN-LAST:event_KetBerisikoKeyPressed

    private void DiberitahukanGiziKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiberitahukanGiziKeyPressed
        Valid.pindah(evt,KetBerisiko,JamDiberitahukanGizi);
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
        Valid.pindah(evt,KategoriNyeri,LamaNyeri);
    }//GEN-LAST:event_LokasiNyeriKeyPressed

    private void LamaNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaNyeriKeyPressed
        Valid.pindah(evt,LokasiNyeri,PeringanNyeriKompres);
    }//GEN-LAST:event_LamaNyeriKeyPressed

    private void PeringanNyeriKompresKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriKompresKeyPressed
        Valid.pindah(evt,LamaNyeri,PeringanNyeriDigendong);
    }//GEN-LAST:event_PeringanNyeriKompresKeyPressed

    private void PeringanNyeriDigendongKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriDigendongKeyPressed
        Valid.pindah(evt,PeringanNyeriKompres,PeringanNyeriMinumObat);
    }//GEN-LAST:event_PeringanNyeriDigendongKeyPressed

    private void PeringanNyeriMinumObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriMinumObatKeyPressed
        Valid.pindah(evt,PeringanNyeriDigendong,PeringanNyeriPosisi);
    }//GEN-LAST:event_PeringanNyeriMinumObatKeyPressed

    private void PeringanNyeriPosisiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PeringanNyeriPosisiKeyPressed
        Valid.pindah(evt,PeringanNyeriMinumObat,KetPeringanNyeri);
    }//GEN-LAST:event_PeringanNyeriPosisiKeyPressed

    private void KetPeringanNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetPeringanNyeriKeyPressed
        Valid.pindah(evt,PeringanNyeriPosisi,TCariMasalah);
    }//GEN-LAST:event_KetPeringanNyeriKeyPressed

    private void SkalaHD1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaHD1ItemStateChanged
        hitungHD();
    }//GEN-LAST:event_SkalaHD1ItemStateChanged

    private void SkalaHD2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaHD2ItemStateChanged
        hitungHD();
    }//GEN-LAST:event_SkalaHD2ItemStateChanged

    private void SkalaHD3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaHD3ItemStateChanged
        hitungHD();
    }//GEN-LAST:event_SkalaHD3ItemStateChanged

    private void SkalaHD4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaHD4ItemStateChanged
        hitungHD();
    }//GEN-LAST:event_SkalaHD4ItemStateChanged

    private void SkalaHD5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaHD5ItemStateChanged
        hitungHD();
    }//GEN-LAST:event_SkalaHD5ItemStateChanged

    private void SkalaHD6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaHD6ItemStateChanged
        hitungHD();
    }//GEN-LAST:event_SkalaHD6ItemStateChanged

    private void SkalaHD7ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaHD7ItemStateChanged
        hitungHD();
    }//GEN-LAST:event_SkalaHD7ItemStateChanged

    private void SkalaSK1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaSK1ItemStateChanged
        hitungSK();
    }//GEN-LAST:event_SkalaSK1ItemStateChanged

    private void SkalaSK2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaSK2ItemStateChanged
        hitungSK();
    }//GEN-LAST:event_SkalaSK2ItemStateChanged

    private void SkalaSK3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaSK3ItemStateChanged
        hitungSK();
    }//GEN-LAST:event_SkalaSK3ItemStateChanged

    private void SkalaSK4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkalaSK4ItemStateChanged
        hitungSK();
    }//GEN-LAST:event_SkalaSK4ItemStateChanged

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->{
            if(new File("./cache/masalahkeperawatanintensifanak.iyem").exists()&&(Valid.daysOld("./cache/masalahkeperawatanintensifanak.iyem")<30)){
                tampilMasalah2();
            }else{
                tampilMasalah();
            }
            if(!(new File("./cache/rencanakeperawatanintensifanak.iyem").exists()&&(Valid.daysOld("./cache/rencanakeperawatanintensifanak.iyem")<30))){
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
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),11).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),10).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString()));
                try {
                    teksmasalah="";
                    ps2=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak "+
                        "inner join penilaian_awal_keperawatan_intensif_anak_masalah on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah");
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
                        "select master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak "+
                        "inner join penilaian_awal_keperawatan_intensif_anak_rencana on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                        "where penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana");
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
                Valid.MyReportqry("rptCetakPenilaianAwalKeperawatanIntensifAnak.jasper","report","::[ Laporan Pengkajian Awal Keperawatan Intensif Anak (PICU) ]::",
                            "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,"+
                            "pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaanpj,"+
                            "penjab.png_jawab,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,penilaian_awal_keperawatan_intensif_anak.tanggal,penilaian_awal_keperawatan_intensif_anak.nip,petugas.nama,"+
                            "penilaian_awal_keperawatan_intensif_anak.kd_dokter,dokter.nm_dokter,"+
                            "penilaian_awal_keperawatan_intensif_anak.cara_masuk,penilaian_awal_keperawatan_intensif_anak.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_anak.informasi,"+
                            "penilaian_awal_keperawatan_intensif_anak.ket_informasi,penilaian_awal_keperawatan_intensif_anak.diagnosis_medis,penilaian_awal_keperawatan_intensif_anak.kondisi_tiba,"+
                            "penilaian_awal_keperawatan_intensif_anak.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_anak.kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keluhan_utama,"+
                            "penilaian_awal_keperawatan_intensif_anak.lama_keluhan,penilaian_awal_keperawatan_intensif_anak.riwayat_penyakit_sekarang,penilaian_awal_keperawatan_intensif_anak.rpd_asma,penilaian_awal_keperawatan_intensif_anak.rpd_kejang_epilepsi,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpd_jantung_bawaan,penilaian_awal_keperawatan_intensif_anak.rpd_tbc,penilaian_awal_keperawatan_intensif_anak.rpd_thalasemia,penilaian_awal_keperawatan_intensif_anak.rpd_diare,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpd_dbd,penilaian_awal_keperawatan_intensif_anak.rpd_lainnya,penilaian_awal_keperawatan_intensif_anak.pernah_dirawat,penilaian_awal_keperawatan_intensif_anak.dirawat_kapan,"+
                            "penilaian_awal_keperawatan_intensif_anak.dirawat_dimana,penilaian_awal_keperawatan_intensif_anak.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_anak.riwayat_operasi,penilaian_awal_keperawatan_intensif_anak.riwayat_transfusi,"+
                            "penilaian_awal_keperawatan_intensif_anak.reaksi_transfusi,penilaian_awal_keperawatan_intensif_anak.obat_saat_ini,penilaian_awal_keperawatan_intensif_anak.alergi,penilaian_awal_keperawatan_intensif_anak.rpk_asma,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpk_hipertensi,penilaian_awal_keperawatan_intensif_anak.rpk_jantung,penilaian_awal_keperawatan_intensif_anak.rpk_diabetes,penilaian_awal_keperawatan_intensif_anak.rpk_thalasemia,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpk_tbc,penilaian_awal_keperawatan_intensif_anak.rpk_lainnya,penilaian_awal_keperawatan_intensif_anak.anak_ke,penilaian_awal_keperawatan_intensif_anak.jumlah_saudara,"+
                            "penilaian_awal_keperawatan_intensif_anak.usia_kehamilan,penilaian_awal_keperawatan_intensif_anak.minggu_kehamilan,penilaian_awal_keperawatan_intensif_anak.cara_lahir,penilaian_awal_keperawatan_intensif_anak.menangis_spontan,"+
                            "penilaian_awal_keperawatan_intensif_anak.bb_lahir,penilaian_awal_keperawatan_intensif_anak.pb_lahir,penilaian_awal_keperawatan_intensif_anak.riwayat_kuning,penilaian_awal_keperawatan_intensif_anak.kelainan_bawaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.status_imunisasi,penilaian_awal_keperawatan_intensif_anak.imunisasi_hepatitis_b,penilaian_awal_keperawatan_intensif_anak.imunisasi_bcg,penilaian_awal_keperawatan_intensif_anak.imunisasi_polio,"+
                            "penilaian_awal_keperawatan_intensif_anak.imunisasi_dpt_hb_hib,penilaian_awal_keperawatan_intensif_anak.imunisasi_campak_mr,penilaian_awal_keperawatan_intensif_anak.imunisasi_pcv,penilaian_awal_keperawatan_intensif_anak.imunisasi_rotavirus,"+
                            "penilaian_awal_keperawatan_intensif_anak.imunisasi_influenza,penilaian_awal_keperawatan_intensif_anak.imunisasi_lainnya,penilaian_awal_keperawatan_intensif_anak.usia_tengkurap,penilaian_awal_keperawatan_intensif_anak.usia_duduk,"+
                            "penilaian_awal_keperawatan_intensif_anak.usia_berdiri,penilaian_awal_keperawatan_intensif_anak.usia_berjalan,penilaian_awal_keperawatan_intensif_anak.usia_bicara,penilaian_awal_keperawatan_intensif_anak.usia_gigi_pertama,"+
                            "penilaian_awal_keperawatan_intensif_anak.asi_sampai_usia,penilaian_awal_keperawatan_intensif_anak.susu_formula_mulai,penilaian_awal_keperawatan_intensif_anak.mpasi_mulai,penilaian_awal_keperawatan_intensif_anak.gangguan_perkembangan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kesadaran,penilaian_awal_keperawatan_intensif_anak.gcs_e,penilaian_awal_keperawatan_intensif_anak.gcs_m,penilaian_awal_keperawatan_intensif_anak.gcs_v,"+
                            "penilaian_awal_keperawatan_intensif_anak.td,penilaian_awal_keperawatan_intensif_anak.nadi,penilaian_awal_keperawatan_intensif_anak.suhu,penilaian_awal_keperawatan_intensif_anak.rr,"+
                            "penilaian_awal_keperawatan_intensif_anak.spo2,penilaian_awal_keperawatan_intensif_anak.bb,penilaian_awal_keperawatan_intensif_anak.tb,penilaian_awal_keperawatan_intensif_anak.lingkar_kepala,"+
                            "penilaian_awal_keperawatan_intensif_anak.lila,penilaian_awal_keperawatan_intensif_anak.status_fungsional,penilaian_awal_keperawatan_intensif_anak.bentuk_dada,penilaian_awal_keperawatan_intensif_anak.suara_napas,"+
                            "penilaian_awal_keperawatan_intensif_anak.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_anak.jenis_napas,penilaian_awal_keperawatan_intensif_anak.irama_napas,penilaian_awal_keperawatan_intensif_anak.retraksi_dada,"+
                            "penilaian_awal_keperawatan_intensif_anak.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_anak.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_anak.batuk,penilaian_awal_keperawatan_intensif_anak.sekret,"+
                            "penilaian_awal_keperawatan_intensif_anak.alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.ukuran_jenis_airway,penilaian_awal_keperawatan_intensif_anak.wsd,"+
                            "penilaian_awal_keperawatan_intensif_anak.nadi_perifer,penilaian_awal_keperawatan_intensif_anak.irama_jantung,penilaian_awal_keperawatan_intensif_anak.bunyi_jantung,penilaian_awal_keperawatan_intensif_anak.crt,"+
                            "penilaian_awal_keperawatan_intensif_anak.akral,penilaian_awal_keperawatan_intensif_anak.sianosis,penilaian_awal_keperawatan_intensif_anak.akses_iv_perifer,penilaian_awal_keperawatan_intensif_anak.akses_cvc,"+
                            "penilaian_awal_keperawatan_intensif_anak.akses_arteri_line,penilaian_awal_keperawatan_intensif_anak.akses_intraosseus,penilaian_awal_keperawatan_intensif_anak.keterangan_akses_vaskuler,penilaian_awal_keperawatan_intensif_anak.ubun_ubun,"+
                            "penilaian_awal_keperawatan_intensif_anak.tangis,penilaian_awal_keperawatan_intensif_anak.kejang,penilaian_awal_keperawatan_intensif_anak.pupil,penilaian_awal_keperawatan_intensif_anak.refleks_fisiologis,"+
                            "penilaian_awal_keperawatan_intensif_anak.refleks_patologis,penilaian_awal_keperawatan_intensif_anak.rangsang_meningeal,penilaian_awal_keperawatan_intensif_anak.mukosa_mulut,penilaian_awal_keperawatan_intensif_anak.abdomen,"+
                            "penilaian_awal_keperawatan_intensif_anak.peristaltik,penilaian_awal_keperawatan_intensif_anak.selang_makan,penilaian_awal_keperawatan_intensif_anak.bab,penilaian_awal_keperawatan_intensif_anak.produksi_urin,"+
                            "penilaian_awal_keperawatan_intensif_anak.intake_oral,penilaian_awal_keperawatan_intensif_anak.intake_parenteral,penilaian_awal_keperawatan_intensif_anak.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_anak.diet,"+
                            "penilaian_awal_keperawatan_intensif_anak.pergerakan,penilaian_awal_keperawatan_intensif_anak.kekuatan_otot,penilaian_awal_keperawatan_intensif_anak.turgor_kulit,penilaian_awal_keperawatan_intensif_anak.warna_kulit,"+
                            "penilaian_awal_keperawatan_intensif_anak.luka_dekubitus,penilaian_awal_keperawatan_intensif_anak.respon_anak,penilaian_awal_keperawatan_intensif_anak.kecemasan_orang_tua,penilaian_awal_keperawatan_intensif_anak.tinggal_dengan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_anak.keterangan_nilai_kepercayaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kendala_biaya,penilaian_awal_keperawatan_intensif_anak.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_anak.laboratorium,penilaian_awal_keperawatan_intensif_anak.radiologi,"+
                            "penilaian_awal_keperawatan_intensif_anak.perlu_penerjemah,penilaian_awal_keperawatan_intensif_anak.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_anak.pendidikan_orang_tua,penilaian_awal_keperawatan_intensif_anak.hambatan_bahasa,"+
                            "penilaian_awal_keperawatan_intensif_anak.hambatan_cemas,penilaian_awal_keperawatan_intensif_anak.hambatan_kognitif,penilaian_awal_keperawatan_intensif_anak.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_anak.hambatan_penglihatan,"+
                            "penilaian_awal_keperawatan_intensif_anak.hambatan_emosi,penilaian_awal_keperawatan_intensif_anak.hambatan_buta_huruf,penilaian_awal_keperawatan_intensif_anak.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_anak.hambatan_lainnya,"+
                            "penilaian_awal_keperawatan_intensif_anak.belajar_menulis,penilaian_awal_keperawatan_intensif_anak.belajar_diskusi,penilaian_awal_keperawatan_intensif_anak.belajar_mendengar,penilaian_awal_keperawatan_intensif_anak.belajar_demonstrasi,"+
                            "penilaian_awal_keperawatan_intensif_anak.belajar_membaca,penilaian_awal_keperawatan_intensif_anak.belajar_audio_visual,penilaian_awal_keperawatan_intensif_anak.info_proses_penyakit,penilaian_awal_keperawatan_intensif_anak.info_terapi_obat,"+
                            "penilaian_awal_keperawatan_intensif_anak.info_perawatan_di_rumah,penilaian_awal_keperawatan_intensif_anak.info_lainnya,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala1,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai1,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala3,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai3,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala5,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai5,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala7,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai7,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_total,penilaian_awal_keperawatan_intensif_anak.strongkids_skala1,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai1,penilaian_awal_keperawatan_intensif_anak.strongkids_skala2,"+
                            "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai2,penilaian_awal_keperawatan_intensif_anak.strongkids_skala3,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai3,penilaian_awal_keperawatan_intensif_anak.strongkids_skala4,"+
                            "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai4,penilaian_awal_keperawatan_intensif_anak.strongkids_total,penilaian_awal_keperawatan_intensif_anak.berisiko_diare_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_penyakit_jantung_bawaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_hiv,penilaian_awal_keperawatan_intensif_anak.berisiko_kanker,penilaian_awal_keperawatan_intensif_anak.berisiko_hati_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_ginjal_kronik,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_tb_paru,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_anatomi_mulut,penilaian_awal_keperawatan_intensif_anak.berisiko_trauma,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_metabolik,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_retardasi_mental,penilaian_awal_keperawatan_intensif_anak.berisiko_keterlambatan_perkembangan,penilaian_awal_keperawatan_intensif_anak.berisiko_operasi_mayor,penilaian_awal_keperawatan_intensif_anak.berisiko_stoma,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_luka_bakar,penilaian_awal_keperawatan_intensif_anak.berisiko_lainnya,penilaian_awal_keperawatan_intensif_anak.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_anak.jam_diberitahukan_ke_gizi,"+
                            "penilaian_awal_keperawatan_intensif_anak.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.keluhan_nyeri,penilaian_awal_keperawatan_intensif_anak.alat_ukur_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_anak.skala_nyeri,penilaian_awal_keperawatan_intensif_anak.kategori_nyeri,penilaian_awal_keperawatan_intensif_anak.lokasi_nyeri,penilaian_awal_keperawatan_intensif_anak.lama_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_digendong,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_minum_obat,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_berubah_posisi,"+
                            "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_anak.rencana "+
                            "from reg_periksa "+
                            "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                            "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                            "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                            "inner join penilaian_awal_keperawatan_intensif_anak on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_anak.no_rawat "+
                            "inner join petugas on penilaian_awal_keperawatan_intensif_anak.nip=petugas.nip "+
                            "inner join dokter on penilaian_awal_keperawatan_intensif_anak.kd_dokter=dokter.kd_dokter "+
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
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("finger","#1A");
                    try {
                        teksmasalah="";
                        ps2=koneksi.prepareStatement(
                            "select master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak "+
                            "inner join penilaian_awal_keperawatan_intensif_anak_masalah on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                            "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah");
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
                            "select master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak "+
                            "inner join penilaian_awal_keperawatan_intensif_anak_rencana on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                            "where penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana");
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
                    if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalKeperawatanIntensifAnakTTE.jasper","report","::[ Laporan Pengkajian Awal Keperawatan Intensif Anak (PICU) ]::",
                                "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,"+
                            "pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaanpj,"+
                            "penjab.png_jawab,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,penilaian_awal_keperawatan_intensif_anak.tanggal,penilaian_awal_keperawatan_intensif_anak.nip,petugas.nama,"+
                            "penilaian_awal_keperawatan_intensif_anak.kd_dokter,dokter.nm_dokter,"+
                            "penilaian_awal_keperawatan_intensif_anak.cara_masuk,penilaian_awal_keperawatan_intensif_anak.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_anak.informasi,"+
                            "penilaian_awal_keperawatan_intensif_anak.ket_informasi,penilaian_awal_keperawatan_intensif_anak.diagnosis_medis,penilaian_awal_keperawatan_intensif_anak.kondisi_tiba,"+
                            "penilaian_awal_keperawatan_intensif_anak.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_anak.kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keluhan_utama,"+
                            "penilaian_awal_keperawatan_intensif_anak.lama_keluhan,penilaian_awal_keperawatan_intensif_anak.riwayat_penyakit_sekarang,penilaian_awal_keperawatan_intensif_anak.rpd_asma,penilaian_awal_keperawatan_intensif_anak.rpd_kejang_epilepsi,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpd_jantung_bawaan,penilaian_awal_keperawatan_intensif_anak.rpd_tbc,penilaian_awal_keperawatan_intensif_anak.rpd_thalasemia,penilaian_awal_keperawatan_intensif_anak.rpd_diare,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpd_dbd,penilaian_awal_keperawatan_intensif_anak.rpd_lainnya,penilaian_awal_keperawatan_intensif_anak.pernah_dirawat,penilaian_awal_keperawatan_intensif_anak.dirawat_kapan,"+
                            "penilaian_awal_keperawatan_intensif_anak.dirawat_dimana,penilaian_awal_keperawatan_intensif_anak.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_anak.riwayat_operasi,penilaian_awal_keperawatan_intensif_anak.riwayat_transfusi,"+
                            "penilaian_awal_keperawatan_intensif_anak.reaksi_transfusi,penilaian_awal_keperawatan_intensif_anak.obat_saat_ini,penilaian_awal_keperawatan_intensif_anak.alergi,penilaian_awal_keperawatan_intensif_anak.rpk_asma,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpk_hipertensi,penilaian_awal_keperawatan_intensif_anak.rpk_jantung,penilaian_awal_keperawatan_intensif_anak.rpk_diabetes,penilaian_awal_keperawatan_intensif_anak.rpk_thalasemia,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpk_tbc,penilaian_awal_keperawatan_intensif_anak.rpk_lainnya,penilaian_awal_keperawatan_intensif_anak.anak_ke,penilaian_awal_keperawatan_intensif_anak.jumlah_saudara,"+
                            "penilaian_awal_keperawatan_intensif_anak.usia_kehamilan,penilaian_awal_keperawatan_intensif_anak.minggu_kehamilan,penilaian_awal_keperawatan_intensif_anak.cara_lahir,penilaian_awal_keperawatan_intensif_anak.menangis_spontan,"+
                            "penilaian_awal_keperawatan_intensif_anak.bb_lahir,penilaian_awal_keperawatan_intensif_anak.pb_lahir,penilaian_awal_keperawatan_intensif_anak.riwayat_kuning,penilaian_awal_keperawatan_intensif_anak.kelainan_bawaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.status_imunisasi,penilaian_awal_keperawatan_intensif_anak.imunisasi_hepatitis_b,penilaian_awal_keperawatan_intensif_anak.imunisasi_bcg,penilaian_awal_keperawatan_intensif_anak.imunisasi_polio,"+
                            "penilaian_awal_keperawatan_intensif_anak.imunisasi_dpt_hb_hib,penilaian_awal_keperawatan_intensif_anak.imunisasi_campak_mr,penilaian_awal_keperawatan_intensif_anak.imunisasi_pcv,penilaian_awal_keperawatan_intensif_anak.imunisasi_rotavirus,"+
                            "penilaian_awal_keperawatan_intensif_anak.imunisasi_influenza,penilaian_awal_keperawatan_intensif_anak.imunisasi_lainnya,penilaian_awal_keperawatan_intensif_anak.usia_tengkurap,penilaian_awal_keperawatan_intensif_anak.usia_duduk,"+
                            "penilaian_awal_keperawatan_intensif_anak.usia_berdiri,penilaian_awal_keperawatan_intensif_anak.usia_berjalan,penilaian_awal_keperawatan_intensif_anak.usia_bicara,penilaian_awal_keperawatan_intensif_anak.usia_gigi_pertama,"+
                            "penilaian_awal_keperawatan_intensif_anak.asi_sampai_usia,penilaian_awal_keperawatan_intensif_anak.susu_formula_mulai,penilaian_awal_keperawatan_intensif_anak.mpasi_mulai,penilaian_awal_keperawatan_intensif_anak.gangguan_perkembangan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kesadaran,penilaian_awal_keperawatan_intensif_anak.gcs_e,penilaian_awal_keperawatan_intensif_anak.gcs_m,penilaian_awal_keperawatan_intensif_anak.gcs_v,"+
                            "penilaian_awal_keperawatan_intensif_anak.td,penilaian_awal_keperawatan_intensif_anak.nadi,penilaian_awal_keperawatan_intensif_anak.suhu,penilaian_awal_keperawatan_intensif_anak.rr,"+
                            "penilaian_awal_keperawatan_intensif_anak.spo2,penilaian_awal_keperawatan_intensif_anak.bb,penilaian_awal_keperawatan_intensif_anak.tb,penilaian_awal_keperawatan_intensif_anak.lingkar_kepala,"+
                            "penilaian_awal_keperawatan_intensif_anak.lila,penilaian_awal_keperawatan_intensif_anak.status_fungsional,penilaian_awal_keperawatan_intensif_anak.bentuk_dada,penilaian_awal_keperawatan_intensif_anak.suara_napas,"+
                            "penilaian_awal_keperawatan_intensif_anak.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_anak.jenis_napas,penilaian_awal_keperawatan_intensif_anak.irama_napas,penilaian_awal_keperawatan_intensif_anak.retraksi_dada,"+
                            "penilaian_awal_keperawatan_intensif_anak.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_anak.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_anak.batuk,penilaian_awal_keperawatan_intensif_anak.sekret,"+
                            "penilaian_awal_keperawatan_intensif_anak.alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.ukuran_jenis_airway,penilaian_awal_keperawatan_intensif_anak.wsd,"+
                            "penilaian_awal_keperawatan_intensif_anak.nadi_perifer,penilaian_awal_keperawatan_intensif_anak.irama_jantung,penilaian_awal_keperawatan_intensif_anak.bunyi_jantung,penilaian_awal_keperawatan_intensif_anak.crt,"+
                            "penilaian_awal_keperawatan_intensif_anak.akral,penilaian_awal_keperawatan_intensif_anak.sianosis,penilaian_awal_keperawatan_intensif_anak.akses_iv_perifer,penilaian_awal_keperawatan_intensif_anak.akses_cvc,"+
                            "penilaian_awal_keperawatan_intensif_anak.akses_arteri_line,penilaian_awal_keperawatan_intensif_anak.akses_intraosseus,penilaian_awal_keperawatan_intensif_anak.keterangan_akses_vaskuler,penilaian_awal_keperawatan_intensif_anak.ubun_ubun,"+
                            "penilaian_awal_keperawatan_intensif_anak.tangis,penilaian_awal_keperawatan_intensif_anak.kejang,penilaian_awal_keperawatan_intensif_anak.pupil,penilaian_awal_keperawatan_intensif_anak.refleks_fisiologis,"+
                            "penilaian_awal_keperawatan_intensif_anak.refleks_patologis,penilaian_awal_keperawatan_intensif_anak.rangsang_meningeal,penilaian_awal_keperawatan_intensif_anak.mukosa_mulut,penilaian_awal_keperawatan_intensif_anak.abdomen,"+
                            "penilaian_awal_keperawatan_intensif_anak.peristaltik,penilaian_awal_keperawatan_intensif_anak.selang_makan,penilaian_awal_keperawatan_intensif_anak.bab,penilaian_awal_keperawatan_intensif_anak.produksi_urin,"+
                            "penilaian_awal_keperawatan_intensif_anak.intake_oral,penilaian_awal_keperawatan_intensif_anak.intake_parenteral,penilaian_awal_keperawatan_intensif_anak.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_anak.diet,"+
                            "penilaian_awal_keperawatan_intensif_anak.pergerakan,penilaian_awal_keperawatan_intensif_anak.kekuatan_otot,penilaian_awal_keperawatan_intensif_anak.turgor_kulit,penilaian_awal_keperawatan_intensif_anak.warna_kulit,"+
                            "penilaian_awal_keperawatan_intensif_anak.luka_dekubitus,penilaian_awal_keperawatan_intensif_anak.respon_anak,penilaian_awal_keperawatan_intensif_anak.kecemasan_orang_tua,penilaian_awal_keperawatan_intensif_anak.tinggal_dengan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_anak.keterangan_nilai_kepercayaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kendala_biaya,penilaian_awal_keperawatan_intensif_anak.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_anak.laboratorium,penilaian_awal_keperawatan_intensif_anak.radiologi,"+
                            "penilaian_awal_keperawatan_intensif_anak.perlu_penerjemah,penilaian_awal_keperawatan_intensif_anak.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_anak.pendidikan_orang_tua,penilaian_awal_keperawatan_intensif_anak.hambatan_bahasa,"+
                            "penilaian_awal_keperawatan_intensif_anak.hambatan_cemas,penilaian_awal_keperawatan_intensif_anak.hambatan_kognitif,penilaian_awal_keperawatan_intensif_anak.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_anak.hambatan_penglihatan,"+
                            "penilaian_awal_keperawatan_intensif_anak.hambatan_emosi,penilaian_awal_keperawatan_intensif_anak.hambatan_buta_huruf,penilaian_awal_keperawatan_intensif_anak.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_anak.hambatan_lainnya,"+
                            "penilaian_awal_keperawatan_intensif_anak.belajar_menulis,penilaian_awal_keperawatan_intensif_anak.belajar_diskusi,penilaian_awal_keperawatan_intensif_anak.belajar_mendengar,penilaian_awal_keperawatan_intensif_anak.belajar_demonstrasi,"+
                            "penilaian_awal_keperawatan_intensif_anak.belajar_membaca,penilaian_awal_keperawatan_intensif_anak.belajar_audio_visual,penilaian_awal_keperawatan_intensif_anak.info_proses_penyakit,penilaian_awal_keperawatan_intensif_anak.info_terapi_obat,"+
                            "penilaian_awal_keperawatan_intensif_anak.info_perawatan_di_rumah,penilaian_awal_keperawatan_intensif_anak.info_lainnya,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala1,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai1,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala3,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai3,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala5,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai5,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala7,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai7,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_total,penilaian_awal_keperawatan_intensif_anak.strongkids_skala1,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai1,penilaian_awal_keperawatan_intensif_anak.strongkids_skala2,"+
                            "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai2,penilaian_awal_keperawatan_intensif_anak.strongkids_skala3,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai3,penilaian_awal_keperawatan_intensif_anak.strongkids_skala4,"+
                            "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai4,penilaian_awal_keperawatan_intensif_anak.strongkids_total,penilaian_awal_keperawatan_intensif_anak.berisiko_diare_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_penyakit_jantung_bawaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_hiv,penilaian_awal_keperawatan_intensif_anak.berisiko_kanker,penilaian_awal_keperawatan_intensif_anak.berisiko_hati_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_ginjal_kronik,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_tb_paru,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_anatomi_mulut,penilaian_awal_keperawatan_intensif_anak.berisiko_trauma,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_metabolik,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_retardasi_mental,penilaian_awal_keperawatan_intensif_anak.berisiko_keterlambatan_perkembangan,penilaian_awal_keperawatan_intensif_anak.berisiko_operasi_mayor,penilaian_awal_keperawatan_intensif_anak.berisiko_stoma,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_luka_bakar,penilaian_awal_keperawatan_intensif_anak.berisiko_lainnya,penilaian_awal_keperawatan_intensif_anak.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_anak.jam_diberitahukan_ke_gizi,"+
                            "penilaian_awal_keperawatan_intensif_anak.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.keluhan_nyeri,penilaian_awal_keperawatan_intensif_anak.alat_ukur_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_anak.skala_nyeri,penilaian_awal_keperawatan_intensif_anak.kategori_nyeri,penilaian_awal_keperawatan_intensif_anak.lokasi_nyeri,penilaian_awal_keperawatan_intensif_anak.lama_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_digendong,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_minum_obat,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_berubah_posisi,"+
                            "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_anak.rencana "+
                            "from reg_periksa "+
                            "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                            "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                            "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                            "inner join penilaian_awal_keperawatan_intensif_anak on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_anak.no_rawat "+
                            "inner join petugas on penilaian_awal_keperawatan_intensif_anak.nip=petugas.nip "+
                            "inner join dokter on penilaian_awal_keperawatan_intensif_anak.kd_dokter=dokter.kd_dokter "+
                            "where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                        File f = new File("./report/rptCetakPenilaianAwalKeperawatanIntensifAnakTTE.pdf");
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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalKeperawatanIntensifAnak"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalKeperawatanIntensifAnak"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalKeperawatanIntensifAnak"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalKeperawatanIntensifAnak"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("RMPenilaianAwalKeperawatanIntensifAnak"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#");
                try {
                    teksmasalah="";
                    ps2=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak "+
                        "inner join penilaian_awal_keperawatan_intensif_anak_masalah on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah");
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
                        "select master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak "+
                        "inner join penilaian_awal_keperawatan_intensif_anak_rencana on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                        "where penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana");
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
                if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalKeperawatanIntensifAnakTTE.jasper","report","::[ Laporan Pengkajian Awal Keperawatan Intensif Anak (PICU) ]::",
                            "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,"+
                            "pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaanpj,"+
                            "penjab.png_jawab,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,penilaian_awal_keperawatan_intensif_anak.tanggal,penilaian_awal_keperawatan_intensif_anak.nip,petugas.nama,"+
                            "penilaian_awal_keperawatan_intensif_anak.kd_dokter,dokter.nm_dokter,"+
                            "penilaian_awal_keperawatan_intensif_anak.cara_masuk,penilaian_awal_keperawatan_intensif_anak.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_anak.informasi,"+
                            "penilaian_awal_keperawatan_intensif_anak.ket_informasi,penilaian_awal_keperawatan_intensif_anak.diagnosis_medis,penilaian_awal_keperawatan_intensif_anak.kondisi_tiba,"+
                            "penilaian_awal_keperawatan_intensif_anak.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_anak.kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keluhan_utama,"+
                            "penilaian_awal_keperawatan_intensif_anak.lama_keluhan,penilaian_awal_keperawatan_intensif_anak.riwayat_penyakit_sekarang,penilaian_awal_keperawatan_intensif_anak.rpd_asma,penilaian_awal_keperawatan_intensif_anak.rpd_kejang_epilepsi,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpd_jantung_bawaan,penilaian_awal_keperawatan_intensif_anak.rpd_tbc,penilaian_awal_keperawatan_intensif_anak.rpd_thalasemia,penilaian_awal_keperawatan_intensif_anak.rpd_diare,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpd_dbd,penilaian_awal_keperawatan_intensif_anak.rpd_lainnya,penilaian_awal_keperawatan_intensif_anak.pernah_dirawat,penilaian_awal_keperawatan_intensif_anak.dirawat_kapan,"+
                            "penilaian_awal_keperawatan_intensif_anak.dirawat_dimana,penilaian_awal_keperawatan_intensif_anak.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_anak.riwayat_operasi,penilaian_awal_keperawatan_intensif_anak.riwayat_transfusi,"+
                            "penilaian_awal_keperawatan_intensif_anak.reaksi_transfusi,penilaian_awal_keperawatan_intensif_anak.obat_saat_ini,penilaian_awal_keperawatan_intensif_anak.alergi,penilaian_awal_keperawatan_intensif_anak.rpk_asma,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpk_hipertensi,penilaian_awal_keperawatan_intensif_anak.rpk_jantung,penilaian_awal_keperawatan_intensif_anak.rpk_diabetes,penilaian_awal_keperawatan_intensif_anak.rpk_thalasemia,"+
                            "penilaian_awal_keperawatan_intensif_anak.rpk_tbc,penilaian_awal_keperawatan_intensif_anak.rpk_lainnya,penilaian_awal_keperawatan_intensif_anak.anak_ke,penilaian_awal_keperawatan_intensif_anak.jumlah_saudara,"+
                            "penilaian_awal_keperawatan_intensif_anak.usia_kehamilan,penilaian_awal_keperawatan_intensif_anak.minggu_kehamilan,penilaian_awal_keperawatan_intensif_anak.cara_lahir,penilaian_awal_keperawatan_intensif_anak.menangis_spontan,"+
                            "penilaian_awal_keperawatan_intensif_anak.bb_lahir,penilaian_awal_keperawatan_intensif_anak.pb_lahir,penilaian_awal_keperawatan_intensif_anak.riwayat_kuning,penilaian_awal_keperawatan_intensif_anak.kelainan_bawaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.status_imunisasi,penilaian_awal_keperawatan_intensif_anak.imunisasi_hepatitis_b,penilaian_awal_keperawatan_intensif_anak.imunisasi_bcg,penilaian_awal_keperawatan_intensif_anak.imunisasi_polio,"+
                            "penilaian_awal_keperawatan_intensif_anak.imunisasi_dpt_hb_hib,penilaian_awal_keperawatan_intensif_anak.imunisasi_campak_mr,penilaian_awal_keperawatan_intensif_anak.imunisasi_pcv,penilaian_awal_keperawatan_intensif_anak.imunisasi_rotavirus,"+
                            "penilaian_awal_keperawatan_intensif_anak.imunisasi_influenza,penilaian_awal_keperawatan_intensif_anak.imunisasi_lainnya,penilaian_awal_keperawatan_intensif_anak.usia_tengkurap,penilaian_awal_keperawatan_intensif_anak.usia_duduk,"+
                            "penilaian_awal_keperawatan_intensif_anak.usia_berdiri,penilaian_awal_keperawatan_intensif_anak.usia_berjalan,penilaian_awal_keperawatan_intensif_anak.usia_bicara,penilaian_awal_keperawatan_intensif_anak.usia_gigi_pertama,"+
                            "penilaian_awal_keperawatan_intensif_anak.asi_sampai_usia,penilaian_awal_keperawatan_intensif_anak.susu_formula_mulai,penilaian_awal_keperawatan_intensif_anak.mpasi_mulai,penilaian_awal_keperawatan_intensif_anak.gangguan_perkembangan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kesadaran,penilaian_awal_keperawatan_intensif_anak.gcs_e,penilaian_awal_keperawatan_intensif_anak.gcs_m,penilaian_awal_keperawatan_intensif_anak.gcs_v,"+
                            "penilaian_awal_keperawatan_intensif_anak.td,penilaian_awal_keperawatan_intensif_anak.nadi,penilaian_awal_keperawatan_intensif_anak.suhu,penilaian_awal_keperawatan_intensif_anak.rr,"+
                            "penilaian_awal_keperawatan_intensif_anak.spo2,penilaian_awal_keperawatan_intensif_anak.bb,penilaian_awal_keperawatan_intensif_anak.tb,penilaian_awal_keperawatan_intensif_anak.lingkar_kepala,"+
                            "penilaian_awal_keperawatan_intensif_anak.lila,penilaian_awal_keperawatan_intensif_anak.status_fungsional,penilaian_awal_keperawatan_intensif_anak.bentuk_dada,penilaian_awal_keperawatan_intensif_anak.suara_napas,"+
                            "penilaian_awal_keperawatan_intensif_anak.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_anak.jenis_napas,penilaian_awal_keperawatan_intensif_anak.irama_napas,penilaian_awal_keperawatan_intensif_anak.retraksi_dada,"+
                            "penilaian_awal_keperawatan_intensif_anak.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_anak.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_anak.batuk,penilaian_awal_keperawatan_intensif_anak.sekret,"+
                            "penilaian_awal_keperawatan_intensif_anak.alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.ukuran_jenis_airway,penilaian_awal_keperawatan_intensif_anak.wsd,"+
                            "penilaian_awal_keperawatan_intensif_anak.nadi_perifer,penilaian_awal_keperawatan_intensif_anak.irama_jantung,penilaian_awal_keperawatan_intensif_anak.bunyi_jantung,penilaian_awal_keperawatan_intensif_anak.crt,"+
                            "penilaian_awal_keperawatan_intensif_anak.akral,penilaian_awal_keperawatan_intensif_anak.sianosis,penilaian_awal_keperawatan_intensif_anak.akses_iv_perifer,penilaian_awal_keperawatan_intensif_anak.akses_cvc,"+
                            "penilaian_awal_keperawatan_intensif_anak.akses_arteri_line,penilaian_awal_keperawatan_intensif_anak.akses_intraosseus,penilaian_awal_keperawatan_intensif_anak.keterangan_akses_vaskuler,penilaian_awal_keperawatan_intensif_anak.ubun_ubun,"+
                            "penilaian_awal_keperawatan_intensif_anak.tangis,penilaian_awal_keperawatan_intensif_anak.kejang,penilaian_awal_keperawatan_intensif_anak.pupil,penilaian_awal_keperawatan_intensif_anak.refleks_fisiologis,"+
                            "penilaian_awal_keperawatan_intensif_anak.refleks_patologis,penilaian_awal_keperawatan_intensif_anak.rangsang_meningeal,penilaian_awal_keperawatan_intensif_anak.mukosa_mulut,penilaian_awal_keperawatan_intensif_anak.abdomen,"+
                            "penilaian_awal_keperawatan_intensif_anak.peristaltik,penilaian_awal_keperawatan_intensif_anak.selang_makan,penilaian_awal_keperawatan_intensif_anak.bab,penilaian_awal_keperawatan_intensif_anak.produksi_urin,"+
                            "penilaian_awal_keperawatan_intensif_anak.intake_oral,penilaian_awal_keperawatan_intensif_anak.intake_parenteral,penilaian_awal_keperawatan_intensif_anak.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_anak.diet,"+
                            "penilaian_awal_keperawatan_intensif_anak.pergerakan,penilaian_awal_keperawatan_intensif_anak.kekuatan_otot,penilaian_awal_keperawatan_intensif_anak.turgor_kulit,penilaian_awal_keperawatan_intensif_anak.warna_kulit,"+
                            "penilaian_awal_keperawatan_intensif_anak.luka_dekubitus,penilaian_awal_keperawatan_intensif_anak.respon_anak,penilaian_awal_keperawatan_intensif_anak.kecemasan_orang_tua,penilaian_awal_keperawatan_intensif_anak.tinggal_dengan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_anak.keterangan_nilai_kepercayaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.kendala_biaya,penilaian_awal_keperawatan_intensif_anak.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_anak.laboratorium,penilaian_awal_keperawatan_intensif_anak.radiologi,"+
                            "penilaian_awal_keperawatan_intensif_anak.perlu_penerjemah,penilaian_awal_keperawatan_intensif_anak.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_anak.pendidikan_orang_tua,penilaian_awal_keperawatan_intensif_anak.hambatan_bahasa,"+
                            "penilaian_awal_keperawatan_intensif_anak.hambatan_cemas,penilaian_awal_keperawatan_intensif_anak.hambatan_kognitif,penilaian_awal_keperawatan_intensif_anak.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_anak.hambatan_penglihatan,"+
                            "penilaian_awal_keperawatan_intensif_anak.hambatan_emosi,penilaian_awal_keperawatan_intensif_anak.hambatan_buta_huruf,penilaian_awal_keperawatan_intensif_anak.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_anak.hambatan_lainnya,"+
                            "penilaian_awal_keperawatan_intensif_anak.belajar_menulis,penilaian_awal_keperawatan_intensif_anak.belajar_diskusi,penilaian_awal_keperawatan_intensif_anak.belajar_mendengar,penilaian_awal_keperawatan_intensif_anak.belajar_demonstrasi,"+
                            "penilaian_awal_keperawatan_intensif_anak.belajar_membaca,penilaian_awal_keperawatan_intensif_anak.belajar_audio_visual,penilaian_awal_keperawatan_intensif_anak.info_proses_penyakit,penilaian_awal_keperawatan_intensif_anak.info_terapi_obat,"+
                            "penilaian_awal_keperawatan_intensif_anak.info_perawatan_di_rumah,penilaian_awal_keperawatan_intensif_anak.info_lainnya,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala1,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai1,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala3,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai3,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala5,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai5,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala7,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai7,"+
                            "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_total,penilaian_awal_keperawatan_intensif_anak.strongkids_skala1,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai1,penilaian_awal_keperawatan_intensif_anak.strongkids_skala2,"+
                            "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai2,penilaian_awal_keperawatan_intensif_anak.strongkids_skala3,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai3,penilaian_awal_keperawatan_intensif_anak.strongkids_skala4,"+
                            "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai4,penilaian_awal_keperawatan_intensif_anak.strongkids_total,penilaian_awal_keperawatan_intensif_anak.berisiko_diare_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_penyakit_jantung_bawaan,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_hiv,penilaian_awal_keperawatan_intensif_anak.berisiko_kanker,penilaian_awal_keperawatan_intensif_anak.berisiko_hati_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_ginjal_kronik,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_tb_paru,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_anatomi_mulut,penilaian_awal_keperawatan_intensif_anak.berisiko_trauma,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_metabolik,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_retardasi_mental,penilaian_awal_keperawatan_intensif_anak.berisiko_keterlambatan_perkembangan,penilaian_awal_keperawatan_intensif_anak.berisiko_operasi_mayor,penilaian_awal_keperawatan_intensif_anak.berisiko_stoma,"+
                            "penilaian_awal_keperawatan_intensif_anak.berisiko_luka_bakar,penilaian_awal_keperawatan_intensif_anak.berisiko_lainnya,penilaian_awal_keperawatan_intensif_anak.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_anak.jam_diberitahukan_ke_gizi,"+
                            "penilaian_awal_keperawatan_intensif_anak.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.keluhan_nyeri,penilaian_awal_keperawatan_intensif_anak.alat_ukur_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_anak.skala_nyeri,penilaian_awal_keperawatan_intensif_anak.kategori_nyeri,penilaian_awal_keperawatan_intensif_anak.lokasi_nyeri,penilaian_awal_keperawatan_intensif_anak.lama_nyeri,"+
                            "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_digendong,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_minum_obat,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_berubah_posisi,"+
                            "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_anak.rencana "+
                            "from reg_periksa "+
                            "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                            "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                            "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                            "inner join penilaian_awal_keperawatan_intensif_anak on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_anak.no_rawat "+
                            "inner join petugas on penilaian_awal_keperawatan_intensif_anak.nip=petugas.nip "+
                            "inner join dokter on penilaian_awal_keperawatan_intensif_anak.kd_dokter=dokter.kd_dokter "+
                            "where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                    File f = new File("./report/rptCetakPenilaianAwalKeperawatanIntensifAnakTTE.pdf");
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
                                try (FileOutputStream fos = new FileOutputStream(new File("RMPenilaianAwalKeperawatanIntensifAnak"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                    byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                    fos.write(fileBytes);
                                    WindowPhrase.dispose();
                                    JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                    Desktop.getDesktop().browse(new File("RMPenilaianAwalKeperawatanIntensifAnak"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
            masalahkeperawatan=new MasterMasalahKeperawatanIntensifAnak(null,false);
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
            rencanakeperawatan=new MasterRencanaKeperawatanIntensifAnak(null,false);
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
            RMPenilaianAwalKeperawatanIntensifAnak dialog = new RMPenilaianAwalKeperawatanIntensifAnak(new javax.swing.JFrame(), true);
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
    private widget.TextBox ASISampai;
    private widget.TextBox Abdomen;
    private widget.TextBox Agama;
    private widget.ComboBox Akral;
    private widget.ComboBox AksesArteriLine;
    private widget.ComboBox AksesCVC;
    private widget.ComboBox AksesIVPerifer;
    private widget.ComboBox AksesIntraosseus;
    private widget.ComboBox AlatBantuNapas;
    private widget.ComboBox AlatUkurNyeri;
    private widget.TextBox Alergi;
    private widget.TextBox AnakKe;
    private widget.TextBox BAB;
    private widget.TextBox BB;
    private widget.TextBox BBLahir;
    private widget.TextBox Bahasa;
    private widget.ComboBox Batuk;
    private widget.ComboBox BelajarAudioVisual;
    private widget.ComboBox BelajarDemonstrasi;
    private widget.ComboBox BelajarDiskusi;
    private widget.ComboBox BelajarMembaca;
    private widget.ComboBox BelajarMendengar;
    private widget.ComboBox BelajarMenulis;
    private widget.ComboBox BentukDada;
    private widget.ComboBox BerisikoDiareKronik;
    private widget.ComboBox BerisikoGinjalKronik;
    private widget.ComboBox BerisikoHIV;
    private widget.ComboBox BerisikoHatiKronik;
    private widget.ComboBox BerisikoKanker;
    private widget.ComboBox BerisikoKelainanMulut;
    private widget.ComboBox BerisikoKeterlambatanPerkembangan;
    private widget.ComboBox BerisikoLukaBakar;
    private widget.ComboBox BerisikoMetabolik;
    private widget.ComboBox BerisikoOperasiMayor;
    private widget.ComboBox BerisikoPJB;
    private widget.ComboBox BerisikoRetardasiMental;
    private widget.ComboBox BerisikoStoma;
    private widget.ComboBox BerisikoTBParu;
    private widget.ComboBox BerisikoTrauma;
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
    private widget.TextBox CaraBayar;
    private widget.ComboBox CaraLahir;
    private widget.ComboBox CaraMasuk;
    private widget.CekBox ChkAccor;
    private widget.ComboBox CupingHidung;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextArea DetailRencana;
    private widget.TextBox DiagnosisMedis;
    private widget.ComboBox DibacaAhliGizi;
    private widget.ComboBox DiberitahukanGizi;
    private widget.TextBox Diet;
    private widget.TextBox DirawatDimana;
    private widget.TextBox DirawatKapan;
    private widget.TextBox DirawatSakit;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormMasalahRencana;
    private widget.PanelBiasa FormMenu;
    private widget.TextBox GCSE;
    private widget.TextBox GCSM;
    private widget.TextBox GCSV;
    private widget.TextBox GangguanPerkembangan;
    private widget.ComboBox HambatanBahasa;
    private widget.ComboBox HambatanBudaya;
    private widget.ComboBox HambatanButaHuruf;
    private widget.ComboBox HambatanCemas;
    private widget.ComboBox HambatanEmosi;
    private widget.ComboBox HambatanKognitif;
    private widget.ComboBox HambatanPendengaran;
    private widget.ComboBox HambatanPenglihatan;
    private widget.ComboBox ImunisasiBCG;
    private widget.ComboBox ImunisasiCampak;
    private widget.ComboBox ImunisasiDPT;
    private widget.ComboBox ImunisasiHepatitisB;
    private widget.ComboBox ImunisasiInfluenza;
    private widget.TextBox ImunisasiLainnya;
    private widget.ComboBox ImunisasiPCV;
    private widget.ComboBox ImunisasiPolio;
    private widget.ComboBox ImunisasiRotavirus;
    private widget.ComboBox InfoPerawatanRumah;
    private widget.ComboBox InfoProsesPenyakit;
    private widget.ComboBox InfoTerapiObat;
    private widget.ComboBox Informasi;
    private widget.TextBox IntakeOral;
    private widget.TextBox IntakeParenteral;
    private widget.ComboBox IramaJantung;
    private widget.ComboBox IramaNapas;
    private widget.TextBox JamDibacaAhliGizi;
    private widget.TextBox JamDiberitahukanGizi;
    private widget.ComboBox JenisNapas;
    private widget.TextBox Jk;
    private widget.TextBox JumlahSaudara;
    private widget.ComboBox KasusTrauma;
    private widget.TextBox KategoriHD;
    private widget.ComboBox KategoriNyeri;
    private widget.TextBox KategoriSK;
    private widget.TextBox Kateter;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPetugas;
    private widget.ComboBox KebutuhanSpiritual;
    private widget.ComboBox KecemasanOrangTua;
    private widget.ComboBox Kejang;
    private widget.TextBox KekuatanOtot;
    private widget.TextBox KelainanBawaan;
    private widget.ComboBox KeluhanNyeri;
    private widget.TextBox KeluhanUtama;
    private widget.ComboBox KendalaBiaya;
    private widget.ComboBox Kesadaran;
    private widget.TextBox KetAksesVaskuler;
    private widget.TextBox KetAlatBantuNapas;
    private widget.TextBox KetAnamnesis;
    private widget.TextBox KetBerisiko;
    private widget.TextBox KetCaraMasuk;
    private widget.TextBox KetHambatan;
    private widget.TextBox KetInfoLainnya;
    private widget.TextBox KetKasusTrauma;
    private widget.TextBox KetKebutuhanSpiritual;
    private widget.TextBox KetKendalaBiaya;
    private widget.TextBox KetKondisiTiba;
    private widget.TextBox KetNilaiKepercayaan;
    private widget.TextBox KetPenerjemah;
    private widget.TextBox KetPeringanNyeri;
    private widget.TextBox KetRetraksiDada;
    private widget.ComboBox KondisiTiba;
    private widget.Label LCount;
    private widget.TextBox LILA;
    private widget.TextArea Laboratorium;
    private widget.TextBox LamaKeluhan;
    private widget.ComboBox LamaNyeri;
    private widget.TextBox LingkarKepala;
    private widget.editorpane LoadHTML;
    private widget.TextBox LokasiNyeri;
    private widget.TextBox Luka;
    private widget.TextBox MPASI;
    private widget.ComboBox MenangisSpontan;
    private widget.TextBox MingguKehamilan;
    private widget.TextBox MukosaMulut;
    private widget.TextBox Nadi;
    private widget.ComboBox NadiPerifer;
    private widget.TextBox NilaiHD1;
    private widget.TextBox NilaiHD2;
    private widget.TextBox NilaiHD3;
    private widget.TextBox NilaiHD4;
    private widget.TextBox NilaiHD5;
    private widget.TextBox NilaiHD6;
    private widget.TextBox NilaiHD7;
    private widget.ComboBox NilaiKepercayaan;
    private widget.TextBox NilaiSK1;
    private widget.TextBox NilaiSK2;
    private widget.TextBox NilaiSK3;
    private widget.TextBox NilaiSK4;
    private widget.TextBox NmDokter;
    private widget.TextBox NmPetugas;
    private widget.TextBox ObatSaatIni;
    private widget.ComboBox Obstruksi;
    private widget.TextBox PBLahir;
    private widget.PanelBiasa PanelAccor;
    private usu.widget.glass.PanelGlass PanelWall;
    private widget.TextBox Pekerjaan;
    private widget.ComboBox PendidikanOrangTua;
    private widget.ComboBox Penerjemah;
    private widget.TextBox Pergerakan;
    private widget.ComboBox PeringanNyeriDigendong;
    private widget.ComboBox PeringanNyeriKompres;
    private widget.ComboBox PeringanNyeriMinumObat;
    private widget.ComboBox PeringanNyeriPosisi;
    private widget.TextBox Peristaltik;
    private widget.ComboBox PernahDirawat;
    private widget.PasswordBox Phrase;
    private widget.TextBox ProduksiUrin;
    private widget.TextBox Pupil;
    private widget.TextBox RR;
    private widget.TextArea Radiologi;
    private widget.TextBox RangsangMeningeal;
    private widget.TextBox ReaksiTransfusi;
    private widget.TextBox RefleksFisiologis;
    private widget.TextBox RefleksPatologis;
    private widget.TextArea Rencana;
    private widget.ComboBox ResponAnak;
    private widget.ComboBox RetraksiDada;
    private widget.ComboBox RiwayatKuning;
    private widget.TextBox RiwayatOperasi;
    private widget.TextArea RiwayatPenyakitSekarang;
    private widget.ComboBox RiwayatTransfusi;
    private widget.ComboBox RpdAsma;
    private widget.ComboBox RpdDBD;
    private widget.ComboBox RpdDiare;
    private widget.ComboBox RpdJantungBawaan;
    private widget.ComboBox RpdKejang;
    private widget.TextBox RpdLainnya;
    private widget.ComboBox RpdTBC;
    private widget.ComboBox RpdThalasemia;
    private widget.ComboBox RpkAsma;
    private widget.ComboBox RpkDiabetes;
    private widget.ComboBox RpkHipertensi;
    private widget.ComboBox RpkJantung;
    private widget.TextBox RpkLainnya;
    private widget.ComboBox RpkTBC;
    private widget.ComboBox RpkThalasemia;
    private widget.TextBox SPO2;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll10;
    private widget.ScrollPane Scroll7;
    private widget.ScrollPane Scroll8;
    private widget.ScrollPane Scroll9;
    private widget.ComboBox Sekret;
    private widget.ComboBox SelangMakan;
    private widget.ComboBox Sianosis;
    private widget.ComboBox SkalaHD1;
    private widget.ComboBox SkalaHD2;
    private widget.ComboBox SkalaHD3;
    private widget.ComboBox SkalaHD4;
    private widget.ComboBox SkalaHD5;
    private widget.ComboBox SkalaHD6;
    private widget.ComboBox SkalaHD7;
    private widget.TextBox SkalaNyeri;
    private widget.ComboBox SkalaSK1;
    private widget.ComboBox SkalaSK2;
    private widget.ComboBox SkalaSK3;
    private widget.ComboBox SkalaSK4;
    private widget.ComboBox StatusFungsional;
    private widget.ComboBox StatusImunisasi;
    private widget.ComboBox SuaraNapas;
    private widget.TextBox Suhu;
    private widget.TextBox SusuFormula;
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
    private widget.TextBox TanggalRegistrasi;
    private widget.ComboBox Tangis;
    private widget.Tanggal TglAsuhan;
    private widget.TextBox TglLahir;
    private widget.ComboBox TinggalDengan;
    private widget.TextBox TotalHD;
    private widget.TextBox TotalSK;
    private widget.ComboBox TurgorKulit;
    private widget.TextBox URLSertisign;
    private widget.ComboBox UbunUbun;
    private widget.TextBox UkuranAirway;
    private widget.TextBox UsiaBerdiri;
    private widget.TextBox UsiaBerjalan;
    private widget.TextBox UsiaBicara;
    private widget.TextBox UsiaDuduk;
    private widget.TextBox UsiaGigiPertama;
    private widget.ComboBox UsiaKehamilan;
    private widget.TextBox UsiaTengkurap;
    private widget.TextBox WSD;
    private widget.TextBox WarnaKulit;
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
    private widget.Label jLabel156;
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
    private widget.Label jLabel176;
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
    private widget.Label jLabel200;
    private widget.Label jLabel201;
    private widget.Label jLabel202;
    private widget.Label jLabel203;
    private widget.Label jLabel204;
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
    private widget.Label jLabel225;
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
    private widget.Label jLabel238;
    private widget.Label jLabel239;
    private widget.Label jLabel240;
    private widget.Label jLabel241;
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
    private widget.Label jLabel316;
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
    private widget.Label jLabel352;
    private widget.Label jLabel353;
    private widget.Label jLabel354;
    private widget.Label jLabel355;
    private widget.Label jLabel356;
    private widget.Label jLabel357;
    private widget.Label jLabel358;
    private widget.Label jLabel359;
    private widget.Label jLabel360;
    private widget.Label jLabel361;
    private widget.Label jLabel362;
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
    private widget.Label jLabel382;
    private widget.Label jLabel383;
    private widget.Label jLabel384;
    private widget.Label jLabel385;
    private widget.Label jLabel386;
    private widget.Label jLabel387;
    private widget.Label jLabel388;
    private widget.Label jLabel389;
    private widget.Label jLabel390;
    private widget.Label jLabel391;
    private widget.Label jLabel392;
    private widget.Label jLabel393;
    private widget.Label jLabel394;
    private widget.Label jLabel395;
    private widget.Label jLabel396;
    private widget.Label jLabel397;
    private widget.Label jLabel398;
    private widget.Label jLabel399;
    private widget.Label jLabel400;
    private widget.Label jLabel401;
    private widget.Label jLabel402;
    private widget.Label jLabel403;
    private widget.Label jLabel404;
    private widget.Label jLabel405;
    private widget.Label jLabel406;
    private widget.Label jLabel407;
    private widget.Label jLabel408;
    private widget.Label jLabel409;
    private widget.Label jLabel410;
    private widget.Label jLabel411;
    private widget.Label jLabel412;
    private widget.Label jLabel413;
    private widget.Label jLabel414;
    private widget.Label jLabel415;
    private widget.Label jLabel416;
    private widget.Label jLabel417;
    private widget.Label jLabel418;
    private widget.Label jLabel419;
    private widget.Label jLabel420;
    private widget.Label jLabel421;
    private widget.Label jLabel422;
    private widget.Label jLabel423;
    private widget.Label jLabel424;
    private widget.Label jLabel425;
    private widget.Label jLabel426;
    private widget.Label jLabel427;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel900;
    private widget.Label jLabel901;
    private widget.Label jLabel902;
    private widget.Label jLabel903;
    private widget.Label jLabel904;
    private widget.Label jLabel905;
    private widget.Label jLabel906;
    private widget.Label jLabel907;
    private widget.Label jLabel908;
    private widget.Label jLabel909;
    private widget.Label jLabel910;
    private widget.Label jLabel911;
    private widget.Label jLabel912;
    private widget.Label jLabel913;
    private widget.Label jLabel914;
    private widget.Label jLabel915;
    private widget.Label jLabel916;
    private widget.Label jLabel917;
    private widget.Label jLabel918;
    private widget.Label jLabel919;
    private widget.Label jLabel920;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator11;
    private javax.swing.JSeparator jSeparator12;
    private javax.swing.JSeparator jSeparator13;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator15;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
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
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,"+
                        "pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaanpj,"+
                        "penjab.png_jawab,penilaian_awal_keperawatan_intensif_anak.tanggal,penilaian_awal_keperawatan_intensif_anak.nip,petugas.nama,"+
                        "penilaian_awal_keperawatan_intensif_anak.kd_dokter,dokter.nm_dokter,"+
                        "penilaian_awal_keperawatan_intensif_anak.cara_masuk,penilaian_awal_keperawatan_intensif_anak.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_anak.informasi,"+
                        "penilaian_awal_keperawatan_intensif_anak.ket_informasi,penilaian_awal_keperawatan_intensif_anak.diagnosis_medis,penilaian_awal_keperawatan_intensif_anak.kondisi_tiba,"+
                        "penilaian_awal_keperawatan_intensif_anak.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_anak.kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keluhan_utama,"+
                        "penilaian_awal_keperawatan_intensif_anak.lama_keluhan,penilaian_awal_keperawatan_intensif_anak.riwayat_penyakit_sekarang,penilaian_awal_keperawatan_intensif_anak.rpd_asma,penilaian_awal_keperawatan_intensif_anak.rpd_kejang_epilepsi,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpd_jantung_bawaan,penilaian_awal_keperawatan_intensif_anak.rpd_tbc,penilaian_awal_keperawatan_intensif_anak.rpd_thalasemia,penilaian_awal_keperawatan_intensif_anak.rpd_diare,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpd_dbd,penilaian_awal_keperawatan_intensif_anak.rpd_lainnya,penilaian_awal_keperawatan_intensif_anak.pernah_dirawat,penilaian_awal_keperawatan_intensif_anak.dirawat_kapan,"+
                        "penilaian_awal_keperawatan_intensif_anak.dirawat_dimana,penilaian_awal_keperawatan_intensif_anak.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_anak.riwayat_operasi,penilaian_awal_keperawatan_intensif_anak.riwayat_transfusi,"+
                        "penilaian_awal_keperawatan_intensif_anak.reaksi_transfusi,penilaian_awal_keperawatan_intensif_anak.obat_saat_ini,penilaian_awal_keperawatan_intensif_anak.alergi,penilaian_awal_keperawatan_intensif_anak.rpk_asma,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpk_hipertensi,penilaian_awal_keperawatan_intensif_anak.rpk_jantung,penilaian_awal_keperawatan_intensif_anak.rpk_diabetes,penilaian_awal_keperawatan_intensif_anak.rpk_thalasemia,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpk_tbc,penilaian_awal_keperawatan_intensif_anak.rpk_lainnya,penilaian_awal_keperawatan_intensif_anak.anak_ke,penilaian_awal_keperawatan_intensif_anak.jumlah_saudara,"+
                        "penilaian_awal_keperawatan_intensif_anak.usia_kehamilan,penilaian_awal_keperawatan_intensif_anak.minggu_kehamilan,penilaian_awal_keperawatan_intensif_anak.cara_lahir,penilaian_awal_keperawatan_intensif_anak.menangis_spontan,"+
                        "penilaian_awal_keperawatan_intensif_anak.bb_lahir,penilaian_awal_keperawatan_intensif_anak.pb_lahir,penilaian_awal_keperawatan_intensif_anak.riwayat_kuning,penilaian_awal_keperawatan_intensif_anak.kelainan_bawaan,"+
                        "penilaian_awal_keperawatan_intensif_anak.status_imunisasi,penilaian_awal_keperawatan_intensif_anak.imunisasi_hepatitis_b,penilaian_awal_keperawatan_intensif_anak.imunisasi_bcg,penilaian_awal_keperawatan_intensif_anak.imunisasi_polio,"+
                        "penilaian_awal_keperawatan_intensif_anak.imunisasi_dpt_hb_hib,penilaian_awal_keperawatan_intensif_anak.imunisasi_campak_mr,penilaian_awal_keperawatan_intensif_anak.imunisasi_pcv,penilaian_awal_keperawatan_intensif_anak.imunisasi_rotavirus,"+
                        "penilaian_awal_keperawatan_intensif_anak.imunisasi_influenza,penilaian_awal_keperawatan_intensif_anak.imunisasi_lainnya,penilaian_awal_keperawatan_intensif_anak.usia_tengkurap,penilaian_awal_keperawatan_intensif_anak.usia_duduk,"+
                        "penilaian_awal_keperawatan_intensif_anak.usia_berdiri,penilaian_awal_keperawatan_intensif_anak.usia_berjalan,penilaian_awal_keperawatan_intensif_anak.usia_bicara,penilaian_awal_keperawatan_intensif_anak.usia_gigi_pertama,"+
                        "penilaian_awal_keperawatan_intensif_anak.asi_sampai_usia,penilaian_awal_keperawatan_intensif_anak.susu_formula_mulai,penilaian_awal_keperawatan_intensif_anak.mpasi_mulai,penilaian_awal_keperawatan_intensif_anak.gangguan_perkembangan,"+
                        "penilaian_awal_keperawatan_intensif_anak.kesadaran,penilaian_awal_keperawatan_intensif_anak.gcs_e,penilaian_awal_keperawatan_intensif_anak.gcs_m,penilaian_awal_keperawatan_intensif_anak.gcs_v,"+
                        "penilaian_awal_keperawatan_intensif_anak.td,penilaian_awal_keperawatan_intensif_anak.nadi,penilaian_awal_keperawatan_intensif_anak.suhu,penilaian_awal_keperawatan_intensif_anak.rr,"+
                        "penilaian_awal_keperawatan_intensif_anak.spo2,penilaian_awal_keperawatan_intensif_anak.bb,penilaian_awal_keperawatan_intensif_anak.tb,penilaian_awal_keperawatan_intensif_anak.lingkar_kepala,"+
                        "penilaian_awal_keperawatan_intensif_anak.lila,penilaian_awal_keperawatan_intensif_anak.status_fungsional,penilaian_awal_keperawatan_intensif_anak.bentuk_dada,penilaian_awal_keperawatan_intensif_anak.suara_napas,"+
                        "penilaian_awal_keperawatan_intensif_anak.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_anak.jenis_napas,penilaian_awal_keperawatan_intensif_anak.irama_napas,penilaian_awal_keperawatan_intensif_anak.retraksi_dada,"+
                        "penilaian_awal_keperawatan_intensif_anak.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_anak.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_anak.batuk,penilaian_awal_keperawatan_intensif_anak.sekret,"+
                        "penilaian_awal_keperawatan_intensif_anak.alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.ukuran_jenis_airway,penilaian_awal_keperawatan_intensif_anak.wsd,"+
                        "penilaian_awal_keperawatan_intensif_anak.nadi_perifer,penilaian_awal_keperawatan_intensif_anak.irama_jantung,penilaian_awal_keperawatan_intensif_anak.bunyi_jantung,penilaian_awal_keperawatan_intensif_anak.crt,"+
                        "penilaian_awal_keperawatan_intensif_anak.akral,penilaian_awal_keperawatan_intensif_anak.sianosis,penilaian_awal_keperawatan_intensif_anak.akses_iv_perifer,penilaian_awal_keperawatan_intensif_anak.akses_cvc,"+
                        "penilaian_awal_keperawatan_intensif_anak.akses_arteri_line,penilaian_awal_keperawatan_intensif_anak.akses_intraosseus,penilaian_awal_keperawatan_intensif_anak.keterangan_akses_vaskuler,penilaian_awal_keperawatan_intensif_anak.ubun_ubun,"+
                        "penilaian_awal_keperawatan_intensif_anak.tangis,penilaian_awal_keperawatan_intensif_anak.kejang,penilaian_awal_keperawatan_intensif_anak.pupil,penilaian_awal_keperawatan_intensif_anak.refleks_fisiologis,"+
                        "penilaian_awal_keperawatan_intensif_anak.refleks_patologis,penilaian_awal_keperawatan_intensif_anak.rangsang_meningeal,penilaian_awal_keperawatan_intensif_anak.mukosa_mulut,penilaian_awal_keperawatan_intensif_anak.abdomen,"+
                        "penilaian_awal_keperawatan_intensif_anak.peristaltik,penilaian_awal_keperawatan_intensif_anak.selang_makan,penilaian_awal_keperawatan_intensif_anak.bab,penilaian_awal_keperawatan_intensif_anak.produksi_urin,"+
                        "penilaian_awal_keperawatan_intensif_anak.intake_oral,penilaian_awal_keperawatan_intensif_anak.intake_parenteral,penilaian_awal_keperawatan_intensif_anak.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_anak.diet,"+
                        "penilaian_awal_keperawatan_intensif_anak.pergerakan,penilaian_awal_keperawatan_intensif_anak.kekuatan_otot,penilaian_awal_keperawatan_intensif_anak.turgor_kulit,penilaian_awal_keperawatan_intensif_anak.warna_kulit,"+
                        "penilaian_awal_keperawatan_intensif_anak.luka_dekubitus,penilaian_awal_keperawatan_intensif_anak.respon_anak,penilaian_awal_keperawatan_intensif_anak.kecemasan_orang_tua,penilaian_awal_keperawatan_intensif_anak.tinggal_dengan,"+
                        "penilaian_awal_keperawatan_intensif_anak.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_anak.keterangan_nilai_kepercayaan,"+
                        "penilaian_awal_keperawatan_intensif_anak.kendala_biaya,penilaian_awal_keperawatan_intensif_anak.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_anak.laboratorium,penilaian_awal_keperawatan_intensif_anak.radiologi,"+
                        "penilaian_awal_keperawatan_intensif_anak.perlu_penerjemah,penilaian_awal_keperawatan_intensif_anak.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_anak.pendidikan_orang_tua,penilaian_awal_keperawatan_intensif_anak.hambatan_bahasa,"+
                        "penilaian_awal_keperawatan_intensif_anak.hambatan_cemas,penilaian_awal_keperawatan_intensif_anak.hambatan_kognitif,penilaian_awal_keperawatan_intensif_anak.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_anak.hambatan_penglihatan,"+
                        "penilaian_awal_keperawatan_intensif_anak.hambatan_emosi,penilaian_awal_keperawatan_intensif_anak.hambatan_buta_huruf,penilaian_awal_keperawatan_intensif_anak.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_anak.hambatan_lainnya,"+
                        "penilaian_awal_keperawatan_intensif_anak.belajar_menulis,penilaian_awal_keperawatan_intensif_anak.belajar_diskusi,penilaian_awal_keperawatan_intensif_anak.belajar_mendengar,penilaian_awal_keperawatan_intensif_anak.belajar_demonstrasi,"+
                        "penilaian_awal_keperawatan_intensif_anak.belajar_membaca,penilaian_awal_keperawatan_intensif_anak.belajar_audio_visual,penilaian_awal_keperawatan_intensif_anak.info_proses_penyakit,penilaian_awal_keperawatan_intensif_anak.info_terapi_obat,"+
                        "penilaian_awal_keperawatan_intensif_anak.info_perawatan_di_rumah,penilaian_awal_keperawatan_intensif_anak.info_lainnya,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala1,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai1,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala3,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai3,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala5,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai5,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala7,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai7,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_total,penilaian_awal_keperawatan_intensif_anak.strongkids_skala1,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai1,penilaian_awal_keperawatan_intensif_anak.strongkids_skala2,"+
                        "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai2,penilaian_awal_keperawatan_intensif_anak.strongkids_skala3,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai3,penilaian_awal_keperawatan_intensif_anak.strongkids_skala4,"+
                        "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai4,penilaian_awal_keperawatan_intensif_anak.strongkids_total,penilaian_awal_keperawatan_intensif_anak.berisiko_diare_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_penyakit_jantung_bawaan,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_hiv,penilaian_awal_keperawatan_intensif_anak.berisiko_kanker,penilaian_awal_keperawatan_intensif_anak.berisiko_hati_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_ginjal_kronik,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_tb_paru,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_anatomi_mulut,penilaian_awal_keperawatan_intensif_anak.berisiko_trauma,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_metabolik,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_retardasi_mental,penilaian_awal_keperawatan_intensif_anak.berisiko_keterlambatan_perkembangan,penilaian_awal_keperawatan_intensif_anak.berisiko_operasi_mayor,penilaian_awal_keperawatan_intensif_anak.berisiko_stoma,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_luka_bakar,penilaian_awal_keperawatan_intensif_anak.berisiko_lainnya,penilaian_awal_keperawatan_intensif_anak.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_anak.jam_diberitahukan_ke_gizi,"+
                        "penilaian_awal_keperawatan_intensif_anak.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.keluhan_nyeri,penilaian_awal_keperawatan_intensif_anak.alat_ukur_nyeri,"+
                        "penilaian_awal_keperawatan_intensif_anak.skala_nyeri,penilaian_awal_keperawatan_intensif_anak.kategori_nyeri,penilaian_awal_keperawatan_intensif_anak.lokasi_nyeri,penilaian_awal_keperawatan_intensif_anak.lama_nyeri,"+
                        "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_digendong,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_minum_obat,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_berubah_posisi,"+
                        "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_anak.rencana "+
                        "from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                        "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                        "inner join penilaian_awal_keperawatan_intensif_anak on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_anak.no_rawat "+
                        "inner join petugas on penilaian_awal_keperawatan_intensif_anak.nip=petugas.nip "+
                        "inner join dokter on penilaian_awal_keperawatan_intensif_anak.kd_dokter=dokter.kd_dokter "+
                        "where penilaian_awal_keperawatan_intensif_anak.tanggal between ? and ? order by penilaian_awal_keperawatan_intensif_anak.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.tgl_lahir,"+
                        "pasien.jk,pasien.agama,bahasa_pasien.nama_bahasa,pasien.pekerjaanpj,"+
                        "penjab.png_jawab,penilaian_awal_keperawatan_intensif_anak.tanggal,penilaian_awal_keperawatan_intensif_anak.nip,petugas.nama,"+
                        "penilaian_awal_keperawatan_intensif_anak.kd_dokter,dokter.nm_dokter,"+
                        "penilaian_awal_keperawatan_intensif_anak.cara_masuk,penilaian_awal_keperawatan_intensif_anak.keterangan_cara_masuk,penilaian_awal_keperawatan_intensif_anak.informasi,"+
                        "penilaian_awal_keperawatan_intensif_anak.ket_informasi,penilaian_awal_keperawatan_intensif_anak.diagnosis_medis,penilaian_awal_keperawatan_intensif_anak.kondisi_tiba,"+
                        "penilaian_awal_keperawatan_intensif_anak.keterangan_kondisi_tiba,penilaian_awal_keperawatan_intensif_anak.kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keterangan_kasus_trauma,penilaian_awal_keperawatan_intensif_anak.keluhan_utama,"+
                        "penilaian_awal_keperawatan_intensif_anak.lama_keluhan,penilaian_awal_keperawatan_intensif_anak.riwayat_penyakit_sekarang,penilaian_awal_keperawatan_intensif_anak.rpd_asma,penilaian_awal_keperawatan_intensif_anak.rpd_kejang_epilepsi,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpd_jantung_bawaan,penilaian_awal_keperawatan_intensif_anak.rpd_tbc,penilaian_awal_keperawatan_intensif_anak.rpd_thalasemia,penilaian_awal_keperawatan_intensif_anak.rpd_diare,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpd_dbd,penilaian_awal_keperawatan_intensif_anak.rpd_lainnya,penilaian_awal_keperawatan_intensif_anak.pernah_dirawat,penilaian_awal_keperawatan_intensif_anak.dirawat_kapan,"+
                        "penilaian_awal_keperawatan_intensif_anak.dirawat_dimana,penilaian_awal_keperawatan_intensif_anak.dirawat_sakit_apa,penilaian_awal_keperawatan_intensif_anak.riwayat_operasi,penilaian_awal_keperawatan_intensif_anak.riwayat_transfusi,"+
                        "penilaian_awal_keperawatan_intensif_anak.reaksi_transfusi,penilaian_awal_keperawatan_intensif_anak.obat_saat_ini,penilaian_awal_keperawatan_intensif_anak.alergi,penilaian_awal_keperawatan_intensif_anak.rpk_asma,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpk_hipertensi,penilaian_awal_keperawatan_intensif_anak.rpk_jantung,penilaian_awal_keperawatan_intensif_anak.rpk_diabetes,penilaian_awal_keperawatan_intensif_anak.rpk_thalasemia,"+
                        "penilaian_awal_keperawatan_intensif_anak.rpk_tbc,penilaian_awal_keperawatan_intensif_anak.rpk_lainnya,penilaian_awal_keperawatan_intensif_anak.anak_ke,penilaian_awal_keperawatan_intensif_anak.jumlah_saudara,"+
                        "penilaian_awal_keperawatan_intensif_anak.usia_kehamilan,penilaian_awal_keperawatan_intensif_anak.minggu_kehamilan,penilaian_awal_keperawatan_intensif_anak.cara_lahir,penilaian_awal_keperawatan_intensif_anak.menangis_spontan,"+
                        "penilaian_awal_keperawatan_intensif_anak.bb_lahir,penilaian_awal_keperawatan_intensif_anak.pb_lahir,penilaian_awal_keperawatan_intensif_anak.riwayat_kuning,penilaian_awal_keperawatan_intensif_anak.kelainan_bawaan,"+
                        "penilaian_awal_keperawatan_intensif_anak.status_imunisasi,penilaian_awal_keperawatan_intensif_anak.imunisasi_hepatitis_b,penilaian_awal_keperawatan_intensif_anak.imunisasi_bcg,penilaian_awal_keperawatan_intensif_anak.imunisasi_polio,"+
                        "penilaian_awal_keperawatan_intensif_anak.imunisasi_dpt_hb_hib,penilaian_awal_keperawatan_intensif_anak.imunisasi_campak_mr,penilaian_awal_keperawatan_intensif_anak.imunisasi_pcv,penilaian_awal_keperawatan_intensif_anak.imunisasi_rotavirus,"+
                        "penilaian_awal_keperawatan_intensif_anak.imunisasi_influenza,penilaian_awal_keperawatan_intensif_anak.imunisasi_lainnya,penilaian_awal_keperawatan_intensif_anak.usia_tengkurap,penilaian_awal_keperawatan_intensif_anak.usia_duduk,"+
                        "penilaian_awal_keperawatan_intensif_anak.usia_berdiri,penilaian_awal_keperawatan_intensif_anak.usia_berjalan,penilaian_awal_keperawatan_intensif_anak.usia_bicara,penilaian_awal_keperawatan_intensif_anak.usia_gigi_pertama,"+
                        "penilaian_awal_keperawatan_intensif_anak.asi_sampai_usia,penilaian_awal_keperawatan_intensif_anak.susu_formula_mulai,penilaian_awal_keperawatan_intensif_anak.mpasi_mulai,penilaian_awal_keperawatan_intensif_anak.gangguan_perkembangan,"+
                        "penilaian_awal_keperawatan_intensif_anak.kesadaran,penilaian_awal_keperawatan_intensif_anak.gcs_e,penilaian_awal_keperawatan_intensif_anak.gcs_m,penilaian_awal_keperawatan_intensif_anak.gcs_v,"+
                        "penilaian_awal_keperawatan_intensif_anak.td,penilaian_awal_keperawatan_intensif_anak.nadi,penilaian_awal_keperawatan_intensif_anak.suhu,penilaian_awal_keperawatan_intensif_anak.rr,"+
                        "penilaian_awal_keperawatan_intensif_anak.spo2,penilaian_awal_keperawatan_intensif_anak.bb,penilaian_awal_keperawatan_intensif_anak.tb,penilaian_awal_keperawatan_intensif_anak.lingkar_kepala,"+
                        "penilaian_awal_keperawatan_intensif_anak.lila,penilaian_awal_keperawatan_intensif_anak.status_fungsional,penilaian_awal_keperawatan_intensif_anak.bentuk_dada,penilaian_awal_keperawatan_intensif_anak.suara_napas,"+
                        "penilaian_awal_keperawatan_intensif_anak.obstruksi_jalan_napas,penilaian_awal_keperawatan_intensif_anak.jenis_napas,penilaian_awal_keperawatan_intensif_anak.irama_napas,penilaian_awal_keperawatan_intensif_anak.retraksi_dada,"+
                        "penilaian_awal_keperawatan_intensif_anak.keterangan_retraksi_dada,penilaian_awal_keperawatan_intensif_anak.pernapasan_cuping_hidung,penilaian_awal_keperawatan_intensif_anak.batuk,penilaian_awal_keperawatan_intensif_anak.sekret,"+
                        "penilaian_awal_keperawatan_intensif_anak.alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.keterangan_alat_bantu_napas,penilaian_awal_keperawatan_intensif_anak.ukuran_jenis_airway,penilaian_awal_keperawatan_intensif_anak.wsd,"+
                        "penilaian_awal_keperawatan_intensif_anak.nadi_perifer,penilaian_awal_keperawatan_intensif_anak.irama_jantung,penilaian_awal_keperawatan_intensif_anak.bunyi_jantung,penilaian_awal_keperawatan_intensif_anak.crt,"+
                        "penilaian_awal_keperawatan_intensif_anak.akral,penilaian_awal_keperawatan_intensif_anak.sianosis,penilaian_awal_keperawatan_intensif_anak.akses_iv_perifer,penilaian_awal_keperawatan_intensif_anak.akses_cvc,"+
                        "penilaian_awal_keperawatan_intensif_anak.akses_arteri_line,penilaian_awal_keperawatan_intensif_anak.akses_intraosseus,penilaian_awal_keperawatan_intensif_anak.keterangan_akses_vaskuler,penilaian_awal_keperawatan_intensif_anak.ubun_ubun,"+
                        "penilaian_awal_keperawatan_intensif_anak.tangis,penilaian_awal_keperawatan_intensif_anak.kejang,penilaian_awal_keperawatan_intensif_anak.pupil,penilaian_awal_keperawatan_intensif_anak.refleks_fisiologis,"+
                        "penilaian_awal_keperawatan_intensif_anak.refleks_patologis,penilaian_awal_keperawatan_intensif_anak.rangsang_meningeal,penilaian_awal_keperawatan_intensif_anak.mukosa_mulut,penilaian_awal_keperawatan_intensif_anak.abdomen,"+
                        "penilaian_awal_keperawatan_intensif_anak.peristaltik,penilaian_awal_keperawatan_intensif_anak.selang_makan,penilaian_awal_keperawatan_intensif_anak.bab,penilaian_awal_keperawatan_intensif_anak.produksi_urin,"+
                        "penilaian_awal_keperawatan_intensif_anak.intake_oral,penilaian_awal_keperawatan_intensif_anak.intake_parenteral,penilaian_awal_keperawatan_intensif_anak.alat_bantu_kateter,penilaian_awal_keperawatan_intensif_anak.diet,"+
                        "penilaian_awal_keperawatan_intensif_anak.pergerakan,penilaian_awal_keperawatan_intensif_anak.kekuatan_otot,penilaian_awal_keperawatan_intensif_anak.turgor_kulit,penilaian_awal_keperawatan_intensif_anak.warna_kulit,"+
                        "penilaian_awal_keperawatan_intensif_anak.luka_dekubitus,penilaian_awal_keperawatan_intensif_anak.respon_anak,penilaian_awal_keperawatan_intensif_anak.kecemasan_orang_tua,penilaian_awal_keperawatan_intensif_anak.tinggal_dengan,"+
                        "penilaian_awal_keperawatan_intensif_anak.kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.keterangan_kebutuhan_spiritual,penilaian_awal_keperawatan_intensif_anak.nilai_kepercayaan,penilaian_awal_keperawatan_intensif_anak.keterangan_nilai_kepercayaan,"+
                        "penilaian_awal_keperawatan_intensif_anak.kendala_biaya,penilaian_awal_keperawatan_intensif_anak.keterangan_kendala_biaya,penilaian_awal_keperawatan_intensif_anak.laboratorium,penilaian_awal_keperawatan_intensif_anak.radiologi,"+
                        "penilaian_awal_keperawatan_intensif_anak.perlu_penerjemah,penilaian_awal_keperawatan_intensif_anak.bahasa_penerjemah,penilaian_awal_keperawatan_intensif_anak.pendidikan_orang_tua,penilaian_awal_keperawatan_intensif_anak.hambatan_bahasa,"+
                        "penilaian_awal_keperawatan_intensif_anak.hambatan_cemas,penilaian_awal_keperawatan_intensif_anak.hambatan_kognitif,penilaian_awal_keperawatan_intensif_anak.hambatan_pendengaran,penilaian_awal_keperawatan_intensif_anak.hambatan_penglihatan,"+
                        "penilaian_awal_keperawatan_intensif_anak.hambatan_emosi,penilaian_awal_keperawatan_intensif_anak.hambatan_buta_huruf,penilaian_awal_keperawatan_intensif_anak.hambatan_budaya_spiritual_agama,penilaian_awal_keperawatan_intensif_anak.hambatan_lainnya,"+
                        "penilaian_awal_keperawatan_intensif_anak.belajar_menulis,penilaian_awal_keperawatan_intensif_anak.belajar_diskusi,penilaian_awal_keperawatan_intensif_anak.belajar_mendengar,penilaian_awal_keperawatan_intensif_anak.belajar_demonstrasi,"+
                        "penilaian_awal_keperawatan_intensif_anak.belajar_membaca,penilaian_awal_keperawatan_intensif_anak.belajar_audio_visual,penilaian_awal_keperawatan_intensif_anak.info_proses_penyakit,penilaian_awal_keperawatan_intensif_anak.info_terapi_obat,"+
                        "penilaian_awal_keperawatan_intensif_anak.info_perawatan_di_rumah,penilaian_awal_keperawatan_intensif_anak.info_lainnya,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala1,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai1,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai2,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala3,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai3,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai4,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala5,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai5,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai6,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_skala7,penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_nilai7,"+
                        "penilaian_awal_keperawatan_intensif_anak.humpty_dumpty_total,penilaian_awal_keperawatan_intensif_anak.strongkids_skala1,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai1,penilaian_awal_keperawatan_intensif_anak.strongkids_skala2,"+
                        "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai2,penilaian_awal_keperawatan_intensif_anak.strongkids_skala3,penilaian_awal_keperawatan_intensif_anak.strongkids_nilai3,penilaian_awal_keperawatan_intensif_anak.strongkids_skala4,"+
                        "penilaian_awal_keperawatan_intensif_anak.strongkids_nilai4,penilaian_awal_keperawatan_intensif_anak.strongkids_total,penilaian_awal_keperawatan_intensif_anak.berisiko_diare_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_penyakit_jantung_bawaan,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_hiv,penilaian_awal_keperawatan_intensif_anak.berisiko_kanker,penilaian_awal_keperawatan_intensif_anak.berisiko_hati_kronik,penilaian_awal_keperawatan_intensif_anak.berisiko_ginjal_kronik,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_tb_paru,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_anatomi_mulut,penilaian_awal_keperawatan_intensif_anak.berisiko_trauma,penilaian_awal_keperawatan_intensif_anak.berisiko_kelainan_metabolik,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_retardasi_mental,penilaian_awal_keperawatan_intensif_anak.berisiko_keterlambatan_perkembangan,penilaian_awal_keperawatan_intensif_anak.berisiko_operasi_mayor,penilaian_awal_keperawatan_intensif_anak.berisiko_stoma,"+
                        "penilaian_awal_keperawatan_intensif_anak.berisiko_luka_bakar,penilaian_awal_keperawatan_intensif_anak.berisiko_lainnya,penilaian_awal_keperawatan_intensif_anak.diberitahukan_ke_gizi,penilaian_awal_keperawatan_intensif_anak.jam_diberitahukan_ke_gizi,"+
                        "penilaian_awal_keperawatan_intensif_anak.dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.jam_dibaca_ahli_gizi,penilaian_awal_keperawatan_intensif_anak.keluhan_nyeri,penilaian_awal_keperawatan_intensif_anak.alat_ukur_nyeri,"+
                        "penilaian_awal_keperawatan_intensif_anak.skala_nyeri,penilaian_awal_keperawatan_intensif_anak.kategori_nyeri,penilaian_awal_keperawatan_intensif_anak.lokasi_nyeri,penilaian_awal_keperawatan_intensif_anak.lama_nyeri,"+
                        "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_kompres,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_digendong,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_minum_obat,penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_berubah_posisi,"+
                        "penilaian_awal_keperawatan_intensif_anak.peringan_nyeri_lainnya,penilaian_awal_keperawatan_intensif_anak.rencana "+
                        "from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                        "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                        "inner join penilaian_awal_keperawatan_intensif_anak on reg_periksa.no_rawat=penilaian_awal_keperawatan_intensif_anak.no_rawat "+
                        "inner join petugas on penilaian_awal_keperawatan_intensif_anak.nip=petugas.nip "+
                        "inner join dokter on penilaian_awal_keperawatan_intensif_anak.kd_dokter=dokter.kd_dokter "+
                        "where penilaian_awal_keperawatan_intensif_anak.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "penilaian_awal_keperawatan_intensif_anak.nip like ? or petugas.nama like ?) order by penilaian_awal_keperawatan_intensif_anak.tanggal");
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
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),
                        rs.getString("jk").replaceAll("L","Laki-Laki").replaceAll("P","Perempuan"),rs.getString("agama"),rs.getString("nama_bahasa"),rs.getString("pekerjaanpj"),
                        rs.getString("png_jawab"),rs.getString("tanggal"),rs.getString("nip"),rs.getString("nama"),
                        rs.getString("kd_dokter"),rs.getString("nm_dokter"),rs.getString("cara_masuk"),rs.getString("keterangan_cara_masuk"),
                        rs.getString("informasi"),rs.getString("ket_informasi"),rs.getString("diagnosis_medis"),rs.getString("kondisi_tiba"),
                        rs.getString("keterangan_kondisi_tiba"),rs.getString("kasus_trauma"),rs.getString("keterangan_kasus_trauma"),rs.getString("keluhan_utama"),
                        rs.getString("lama_keluhan"),rs.getString("riwayat_penyakit_sekarang"),rs.getString("rpd_asma"),rs.getString("rpd_kejang_epilepsi"),
                        rs.getString("rpd_jantung_bawaan"),rs.getString("rpd_tbc"),rs.getString("rpd_thalasemia"),rs.getString("rpd_diare"),
                        rs.getString("rpd_dbd"),rs.getString("rpd_lainnya"),rs.getString("pernah_dirawat"),rs.getString("dirawat_kapan"),
                        rs.getString("dirawat_dimana"),rs.getString("dirawat_sakit_apa"),rs.getString("riwayat_operasi"),rs.getString("riwayat_transfusi"),
                        rs.getString("reaksi_transfusi"),rs.getString("obat_saat_ini"),rs.getString("alergi"),rs.getString("rpk_asma"),
                        rs.getString("rpk_hipertensi"),rs.getString("rpk_jantung"),rs.getString("rpk_diabetes"),rs.getString("rpk_thalasemia"),
                        rs.getString("rpk_tbc"),rs.getString("rpk_lainnya"),rs.getString("anak_ke"),rs.getString("jumlah_saudara"),
                        rs.getString("usia_kehamilan"),rs.getString("minggu_kehamilan"),rs.getString("cara_lahir"),rs.getString("menangis_spontan"),
                        rs.getString("bb_lahir"),rs.getString("pb_lahir"),rs.getString("riwayat_kuning"),rs.getString("kelainan_bawaan"),
                        rs.getString("status_imunisasi"),rs.getString("imunisasi_hepatitis_b"),rs.getString("imunisasi_bcg"),rs.getString("imunisasi_polio"),
                        rs.getString("imunisasi_dpt_hb_hib"),rs.getString("imunisasi_campak_mr"),rs.getString("imunisasi_pcv"),rs.getString("imunisasi_rotavirus"),
                        rs.getString("imunisasi_influenza"),rs.getString("imunisasi_lainnya"),rs.getString("usia_tengkurap"),rs.getString("usia_duduk"),
                        rs.getString("usia_berdiri"),rs.getString("usia_berjalan"),rs.getString("usia_bicara"),rs.getString("usia_gigi_pertama"),
                        rs.getString("asi_sampai_usia"),rs.getString("susu_formula_mulai"),rs.getString("mpasi_mulai"),rs.getString("gangguan_perkembangan"),
                        rs.getString("kesadaran"),rs.getString("gcs_e"),rs.getString("gcs_m"),rs.getString("gcs_v"),
                        rs.getString("td"),rs.getString("nadi"),rs.getString("suhu"),rs.getString("rr"),
                        rs.getString("spo2"),rs.getString("bb"),rs.getString("tb"),rs.getString("lingkar_kepala"),
                        rs.getString("lila"),rs.getString("status_fungsional"),rs.getString("bentuk_dada"),rs.getString("suara_napas"),
                        rs.getString("obstruksi_jalan_napas"),rs.getString("jenis_napas"),rs.getString("irama_napas"),rs.getString("retraksi_dada"),
                        rs.getString("keterangan_retraksi_dada"),rs.getString("pernapasan_cuping_hidung"),rs.getString("batuk"),rs.getString("sekret"),
                        rs.getString("alat_bantu_napas"),rs.getString("keterangan_alat_bantu_napas"),rs.getString("ukuran_jenis_airway"),rs.getString("wsd"),
                        rs.getString("nadi_perifer"),rs.getString("irama_jantung"),rs.getString("bunyi_jantung"),rs.getString("crt"),
                        rs.getString("akral"),rs.getString("sianosis"),rs.getString("akses_iv_perifer"),rs.getString("akses_cvc"),
                        rs.getString("akses_arteri_line"),rs.getString("akses_intraosseus"),rs.getString("keterangan_akses_vaskuler"),rs.getString("ubun_ubun"),
                        rs.getString("tangis"),rs.getString("kejang"),rs.getString("pupil"),rs.getString("refleks_fisiologis"),
                        rs.getString("refleks_patologis"),rs.getString("rangsang_meningeal"),rs.getString("mukosa_mulut"),rs.getString("abdomen"),
                        rs.getString("peristaltik"),rs.getString("selang_makan"),rs.getString("bab"),rs.getString("produksi_urin"),
                        rs.getString("intake_oral"),rs.getString("intake_parenteral"),rs.getString("alat_bantu_kateter"),rs.getString("diet"),
                        rs.getString("pergerakan"),rs.getString("kekuatan_otot"),rs.getString("turgor_kulit"),rs.getString("warna_kulit"),
                        rs.getString("luka_dekubitus"),rs.getString("respon_anak"),rs.getString("kecemasan_orang_tua"),rs.getString("tinggal_dengan"),
                        rs.getString("kebutuhan_spiritual"),rs.getString("keterangan_kebutuhan_spiritual"),rs.getString("nilai_kepercayaan"),rs.getString("keterangan_nilai_kepercayaan"),
                        rs.getString("kendala_biaya"),rs.getString("keterangan_kendala_biaya"),rs.getString("laboratorium"),rs.getString("radiologi"),
                        rs.getString("perlu_penerjemah"),rs.getString("bahasa_penerjemah"),rs.getString("pendidikan_orang_tua"),rs.getString("hambatan_bahasa"),
                        rs.getString("hambatan_cemas"),rs.getString("hambatan_kognitif"),rs.getString("hambatan_pendengaran"),rs.getString("hambatan_penglihatan"),
                        rs.getString("hambatan_emosi"),rs.getString("hambatan_buta_huruf"),rs.getString("hambatan_budaya_spiritual_agama"),rs.getString("hambatan_lainnya"),
                        rs.getString("belajar_menulis"),rs.getString("belajar_diskusi"),rs.getString("belajar_mendengar"),rs.getString("belajar_demonstrasi"),
                        rs.getString("belajar_membaca"),rs.getString("belajar_audio_visual"),rs.getString("info_proses_penyakit"),rs.getString("info_terapi_obat"),
                        rs.getString("info_perawatan_di_rumah"),rs.getString("info_lainnya"),rs.getString("humpty_dumpty_skala1"),rs.getString("humpty_dumpty_nilai1"),
                        rs.getString("humpty_dumpty_skala2"),rs.getString("humpty_dumpty_nilai2"),rs.getString("humpty_dumpty_skala3"),rs.getString("humpty_dumpty_nilai3"),
                        rs.getString("humpty_dumpty_skala4"),rs.getString("humpty_dumpty_nilai4"),rs.getString("humpty_dumpty_skala5"),rs.getString("humpty_dumpty_nilai5"),
                        rs.getString("humpty_dumpty_skala6"),rs.getString("humpty_dumpty_nilai6"),rs.getString("humpty_dumpty_skala7"),rs.getString("humpty_dumpty_nilai7"),
                        rs.getString("humpty_dumpty_total"),rs.getString("strongkids_skala1"),rs.getString("strongkids_nilai1"),rs.getString("strongkids_skala2"),
                        rs.getString("strongkids_nilai2"),rs.getString("strongkids_skala3"),rs.getString("strongkids_nilai3"),rs.getString("strongkids_skala4"),
                        rs.getString("strongkids_nilai4"),rs.getString("strongkids_total"),rs.getString("berisiko_diare_kronik"),rs.getString("berisiko_penyakit_jantung_bawaan"),
                        rs.getString("berisiko_hiv"),rs.getString("berisiko_kanker"),rs.getString("berisiko_hati_kronik"),rs.getString("berisiko_ginjal_kronik"),
                        rs.getString("berisiko_tb_paru"),rs.getString("berisiko_kelainan_anatomi_mulut"),rs.getString("berisiko_trauma"),rs.getString("berisiko_kelainan_metabolik"),
                        rs.getString("berisiko_retardasi_mental"),rs.getString("berisiko_keterlambatan_perkembangan"),rs.getString("berisiko_operasi_mayor"),rs.getString("berisiko_stoma"),
                        rs.getString("berisiko_luka_bakar"),rs.getString("berisiko_lainnya"),rs.getString("diberitahukan_ke_gizi"),rs.getString("jam_diberitahukan_ke_gizi"),
                        rs.getString("dibaca_ahli_gizi"),rs.getString("jam_dibaca_ahli_gizi"),rs.getString("keluhan_nyeri"),rs.getString("alat_ukur_nyeri"),
                        rs.getString("skala_nyeri"),rs.getString("kategori_nyeri"),rs.getString("lokasi_nyeri"),rs.getString("lama_nyeri"),
                        rs.getString("peringan_nyeri_kompres"),rs.getString("peringan_nyeri_digendong"),rs.getString("peringan_nyeri_minum_obat"),rs.getString("peringan_nyeri_berubah_posisi"),
                        rs.getString("peringan_nyeri_lainnya"),rs.getString("rencana")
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
        KeluhanUtama.setText("");
        LamaKeluhan.setText("");
        RiwayatPenyakitSekarang.setText("");
        RpdAsma.setSelectedIndex(0);
        RpdKejang.setSelectedIndex(0);
        RpdJantungBawaan.setSelectedIndex(0);
        RpdTBC.setSelectedIndex(0);
        RpdThalasemia.setSelectedIndex(0);
        RpdDiare.setSelectedIndex(0);
        RpdDBD.setSelectedIndex(0);
        RpdLainnya.setText("");
        PernahDirawat.setSelectedIndex(0);
        DirawatKapan.setText("");
        DirawatDimana.setText("");
        DirawatSakit.setText("");
        RiwayatOperasi.setText("");
        RiwayatTransfusi.setSelectedIndex(0);
        ReaksiTransfusi.setText("");
        ObatSaatIni.setText("");
        Alergi.setText("");
        RpkAsma.setSelectedIndex(0);
        RpkHipertensi.setSelectedIndex(0);
        RpkJantung.setSelectedIndex(0);
        RpkDiabetes.setSelectedIndex(0);
        RpkThalasemia.setSelectedIndex(0);
        RpkTBC.setSelectedIndex(0);
        RpkLainnya.setText("");
        AnakKe.setText("");
        JumlahSaudara.setText("");
        UsiaKehamilan.setSelectedIndex(0);
        MingguKehamilan.setText("");
        CaraLahir.setSelectedIndex(0);
        MenangisSpontan.setSelectedIndex(0);
        BBLahir.setText("");
        PBLahir.setText("");
        RiwayatKuning.setSelectedIndex(0);
        KelainanBawaan.setText("");
        StatusImunisasi.setSelectedIndex(0);
        ImunisasiHepatitisB.setSelectedIndex(0);
        ImunisasiBCG.setSelectedIndex(0);
        ImunisasiPolio.setSelectedIndex(0);
        ImunisasiDPT.setSelectedIndex(0);
        ImunisasiCampak.setSelectedIndex(0);
        ImunisasiPCV.setSelectedIndex(0);
        ImunisasiRotavirus.setSelectedIndex(0);
        ImunisasiInfluenza.setSelectedIndex(0);
        ImunisasiLainnya.setText("");
        UsiaTengkurap.setText("");
        UsiaDuduk.setText("");
        UsiaBerdiri.setText("");
        UsiaBerjalan.setText("");
        UsiaBicara.setText("");
        UsiaGigiPertama.setText("");
        ASISampai.setText("");
        SusuFormula.setText("");
        MPASI.setText("");
        GangguanPerkembangan.setText("");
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
        LILA.setText("");
        StatusFungsional.setSelectedIndex(0);
        BentukDada.setSelectedIndex(0);
        SuaraNapas.setSelectedIndex(0);
        Obstruksi.setSelectedIndex(0);
        JenisNapas.setSelectedIndex(0);
        IramaNapas.setSelectedIndex(0);
        RetraksiDada.setSelectedIndex(0);
        KetRetraksiDada.setText("");
        CupingHidung.setSelectedIndex(0);
        Batuk.setSelectedIndex(0);
        Sekret.setSelectedIndex(0);
        AlatBantuNapas.setSelectedIndex(0);
        KetAlatBantuNapas.setText("");
        UkuranAirway.setText("");
        WSD.setText("");
        NadiPerifer.setSelectedIndex(0);
        IramaJantung.setSelectedIndex(0);
        BunyiJantung.setSelectedIndex(0);
        CRT.setText("");
        Akral.setSelectedIndex(0);
        Sianosis.setSelectedIndex(0);
        AksesIVPerifer.setSelectedIndex(0);
        AksesCVC.setSelectedIndex(0);
        AksesArteriLine.setSelectedIndex(0);
        AksesIntraosseus.setSelectedIndex(0);
        KetAksesVaskuler.setText("");
        UbunUbun.setSelectedIndex(0);
        Tangis.setSelectedIndex(0);
        Kejang.setSelectedIndex(0);
        Pupil.setText("");
        RefleksFisiologis.setText("");
        RefleksPatologis.setText("");
        RangsangMeningeal.setText("");
        MukosaMulut.setText("");
        Abdomen.setText("");
        Peristaltik.setText("");
        SelangMakan.setSelectedIndex(0);
        BAB.setText("");
        ProduksiUrin.setText("");
        IntakeOral.setText("");
        IntakeParenteral.setText("");
        Kateter.setText("");
        Diet.setText("");
        Pergerakan.setText("");
        KekuatanOtot.setText("");
        TurgorKulit.setSelectedIndex(0);
        WarnaKulit.setText("");
        Luka.setText("");
        ResponAnak.setSelectedIndex(0);
        KecemasanOrangTua.setSelectedIndex(0);
        TinggalDengan.setSelectedIndex(0);
        KebutuhanSpiritual.setSelectedIndex(0);
        KetKebutuhanSpiritual.setText("");
        NilaiKepercayaan.setSelectedIndex(0);
        KetNilaiKepercayaan.setText("");
        KendalaBiaya.setSelectedIndex(0);
        KetKendalaBiaya.setText("");
        Laboratorium.setText("");
        Radiologi.setText("");
        Penerjemah.setSelectedIndex(0);
        KetPenerjemah.setText("");
        PendidikanOrangTua.setSelectedIndex(0);
        HambatanBahasa.setSelectedIndex(0);
        HambatanCemas.setSelectedIndex(0);
        HambatanKognitif.setSelectedIndex(0);
        HambatanPendengaran.setSelectedIndex(0);
        HambatanPenglihatan.setSelectedIndex(0);
        HambatanEmosi.setSelectedIndex(0);
        HambatanButaHuruf.setSelectedIndex(0);
        HambatanBudaya.setSelectedIndex(0);
        KetHambatan.setText("");
        BelajarMenulis.setSelectedIndex(0);
        BelajarDiskusi.setSelectedIndex(0);
        BelajarMendengar.setSelectedIndex(0);
        BelajarDemonstrasi.setSelectedIndex(0);
        BelajarMembaca.setSelectedIndex(0);
        BelajarAudioVisual.setSelectedIndex(0);
        InfoProsesPenyakit.setSelectedIndex(0);
        InfoTerapiObat.setSelectedIndex(0);
        InfoPerawatanRumah.setSelectedIndex(0);
        KetInfoLainnya.setText("");
        SkalaHD3.setSelectedIndex(0);
        SkalaHD4.setSelectedIndex(0);
        SkalaHD5.setSelectedIndex(0);
        SkalaHD6.setSelectedIndex(0);
        SkalaHD7.setSelectedIndex(0);
        SkalaSK1.setSelectedIndex(0);
        NilaiSK1.setText("0");
        SkalaSK2.setSelectedIndex(0);
        NilaiSK2.setText("0");
        SkalaSK3.setSelectedIndex(0);
        NilaiSK3.setText("0");
        SkalaSK4.setSelectedIndex(0);
        NilaiSK4.setText("0");
        TotalSK.setText("0");
        BerisikoDiareKronik.setSelectedIndex(0);
        BerisikoPJB.setSelectedIndex(0);
        BerisikoHIV.setSelectedIndex(0);
        BerisikoKanker.setSelectedIndex(0);
        BerisikoHatiKronik.setSelectedIndex(0);
        BerisikoGinjalKronik.setSelectedIndex(0);
        BerisikoTBParu.setSelectedIndex(0);
        BerisikoKelainanMulut.setSelectedIndex(0);
        BerisikoTrauma.setSelectedIndex(0);
        BerisikoMetabolik.setSelectedIndex(0);
        BerisikoRetardasiMental.setSelectedIndex(0);
        BerisikoKeterlambatanPerkembangan.setSelectedIndex(0);
        BerisikoOperasiMayor.setSelectedIndex(0);
        BerisikoStoma.setSelectedIndex(0);
        BerisikoLukaBakar.setSelectedIndex(0);
        KetBerisiko.setText("");
        DiberitahukanGizi.setSelectedIndex(0);
        JamDiberitahukanGizi.setText("");
        DibacaAhliGizi.setSelectedIndex(0);
        JamDibacaAhliGizi.setText("");
        KeluhanNyeri.setSelectedIndex(0);
        AlatUkurNyeri.setSelectedIndex(0);
        SkalaNyeri.setText("");
        KategoriNyeri.setSelectedIndex(0);
        LokasiNyeri.setText("");
        LamaNyeri.setSelectedIndex(0);
        PeringanNyeriKompres.setSelectedIndex(0);
        PeringanNyeriDigendong.setSelectedIndex(0);
        PeringanNyeriMinumObat.setSelectedIndex(0);
        PeringanNyeriPosisi.setSelectedIndex(0);
        KetPeringanNyeri.setText("");
        Rencana.setText("");
        hitungHD();
        KategoriSK.setText("Risiko Rendah");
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
            KdPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            NmPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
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
            KeluhanUtama.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            LamaKeluhan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            RiwayatPenyakitSekarang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            RpdAsma.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            RpdKejang.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            RpdJantungBawaan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            RpdTBC.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            RpdThalasemia.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            RpdDiare.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            RpdDBD.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            RpdLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),33).toString());
            PernahDirawat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString());
            DirawatKapan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),35).toString());
            DirawatDimana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString());
            DirawatSakit.setText(tbObat.getValueAt(tbObat.getSelectedRow(),37).toString());
            RiwayatOperasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),38).toString());
            RiwayatTransfusi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString());
            ReaksiTransfusi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),40).toString());
            ObatSaatIni.setText(tbObat.getValueAt(tbObat.getSelectedRow(),41).toString());
            Alergi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),42).toString());
            RpkAsma.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),43).toString());
            RpkHipertensi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),44).toString());
            RpkJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),45).toString());
            RpkDiabetes.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),46).toString());
            RpkThalasemia.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),47).toString());
            RpkTBC.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),48).toString());
            RpkLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),49).toString());
            AnakKe.setText(tbObat.getValueAt(tbObat.getSelectedRow(),50).toString());
            JumlahSaudara.setText(tbObat.getValueAt(tbObat.getSelectedRow(),51).toString());
            UsiaKehamilan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),52).toString());
            MingguKehamilan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),53).toString());
            CaraLahir.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),54).toString());
            MenangisSpontan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),55).toString());
            BBLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),56).toString());
            PBLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),57).toString());
            RiwayatKuning.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),58).toString());
            KelainanBawaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),59).toString());
            StatusImunisasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),60).toString());
            ImunisasiHepatitisB.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),61).toString());
            ImunisasiBCG.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),62).toString());
            ImunisasiPolio.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),63).toString());
            ImunisasiDPT.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),64).toString());
            ImunisasiCampak.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),65).toString());
            ImunisasiPCV.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),66).toString());
            ImunisasiRotavirus.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),67).toString());
            ImunisasiInfluenza.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),68).toString());
            ImunisasiLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),69).toString());
            UsiaTengkurap.setText(tbObat.getValueAt(tbObat.getSelectedRow(),70).toString());
            UsiaDuduk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),71).toString());
            UsiaBerdiri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),72).toString());
            UsiaBerjalan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),73).toString());
            UsiaBicara.setText(tbObat.getValueAt(tbObat.getSelectedRow(),74).toString());
            UsiaGigiPertama.setText(tbObat.getValueAt(tbObat.getSelectedRow(),75).toString());
            ASISampai.setText(tbObat.getValueAt(tbObat.getSelectedRow(),76).toString());
            SusuFormula.setText(tbObat.getValueAt(tbObat.getSelectedRow(),77).toString());
            MPASI.setText(tbObat.getValueAt(tbObat.getSelectedRow(),78).toString());
            GangguanPerkembangan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),79).toString());
            Kesadaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),80).toString());
            GCSE.setText(tbObat.getValueAt(tbObat.getSelectedRow(),81).toString());
            GCSM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),82).toString());
            GCSV.setText(tbObat.getValueAt(tbObat.getSelectedRow(),83).toString());
            TD.setText(tbObat.getValueAt(tbObat.getSelectedRow(),84).toString());
            Nadi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),85).toString());
            Suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),86).toString());
            RR.setText(tbObat.getValueAt(tbObat.getSelectedRow(),87).toString());
            SPO2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),88).toString());
            BB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),89).toString());
            TB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),90).toString());
            LingkarKepala.setText(tbObat.getValueAt(tbObat.getSelectedRow(),91).toString());
            LILA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),92).toString());
            StatusFungsional.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),93).toString());
            BentukDada.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),94).toString());
            SuaraNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),95).toString());
            Obstruksi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),96).toString());
            JenisNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),97).toString());
            IramaNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),98).toString());
            RetraksiDada.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),99).toString());
            KetRetraksiDada.setText(tbObat.getValueAt(tbObat.getSelectedRow(),100).toString());
            CupingHidung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),101).toString());
            Batuk.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),102).toString());
            Sekret.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),103).toString());
            AlatBantuNapas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),104).toString());
            KetAlatBantuNapas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),105).toString());
            UkuranAirway.setText(tbObat.getValueAt(tbObat.getSelectedRow(),106).toString());
            WSD.setText(tbObat.getValueAt(tbObat.getSelectedRow(),107).toString());
            NadiPerifer.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),108).toString());
            IramaJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),109).toString());
            BunyiJantung.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),110).toString());
            CRT.setText(tbObat.getValueAt(tbObat.getSelectedRow(),111).toString());
            Akral.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),112).toString());
            Sianosis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),113).toString());
            AksesIVPerifer.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),114).toString());
            AksesCVC.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),115).toString());
            AksesArteriLine.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),116).toString());
            AksesIntraosseus.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),117).toString());
            KetAksesVaskuler.setText(tbObat.getValueAt(tbObat.getSelectedRow(),118).toString());
            UbunUbun.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),119).toString());
            Tangis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),120).toString());
            Kejang.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),121).toString());
            Pupil.setText(tbObat.getValueAt(tbObat.getSelectedRow(),122).toString());
            RefleksFisiologis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),123).toString());
            RefleksPatologis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),124).toString());
            RangsangMeningeal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),125).toString());
            MukosaMulut.setText(tbObat.getValueAt(tbObat.getSelectedRow(),126).toString());
            Abdomen.setText(tbObat.getValueAt(tbObat.getSelectedRow(),127).toString());
            Peristaltik.setText(tbObat.getValueAt(tbObat.getSelectedRow(),128).toString());
            SelangMakan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),129).toString());
            BAB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),130).toString());
            ProduksiUrin.setText(tbObat.getValueAt(tbObat.getSelectedRow(),131).toString());
            IntakeOral.setText(tbObat.getValueAt(tbObat.getSelectedRow(),132).toString());
            IntakeParenteral.setText(tbObat.getValueAt(tbObat.getSelectedRow(),133).toString());
            Kateter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),134).toString());
            Diet.setText(tbObat.getValueAt(tbObat.getSelectedRow(),135).toString());
            Pergerakan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),136).toString());
            KekuatanOtot.setText(tbObat.getValueAt(tbObat.getSelectedRow(),137).toString());
            TurgorKulit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),138).toString());
            WarnaKulit.setText(tbObat.getValueAt(tbObat.getSelectedRow(),139).toString());
            Luka.setText(tbObat.getValueAt(tbObat.getSelectedRow(),140).toString());
            ResponAnak.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),141).toString());
            KecemasanOrangTua.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),142).toString());
            TinggalDengan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),143).toString());
            KebutuhanSpiritual.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),144).toString());
            KetKebutuhanSpiritual.setText(tbObat.getValueAt(tbObat.getSelectedRow(),145).toString());
            NilaiKepercayaan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),146).toString());
            KetNilaiKepercayaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),147).toString());
            KendalaBiaya.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),148).toString());
            KetKendalaBiaya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),149).toString());
            Laboratorium.setText(tbObat.getValueAt(tbObat.getSelectedRow(),150).toString());
            Radiologi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),151).toString());
            Penerjemah.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),152).toString());
            KetPenerjemah.setText(tbObat.getValueAt(tbObat.getSelectedRow(),153).toString());
            PendidikanOrangTua.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),154).toString());
            HambatanBahasa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),155).toString());
            HambatanCemas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),156).toString());
            HambatanKognitif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),157).toString());
            HambatanPendengaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),158).toString());
            HambatanPenglihatan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),159).toString());
            HambatanEmosi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),160).toString());
            HambatanButaHuruf.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),161).toString());
            HambatanBudaya.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),162).toString());
            KetHambatan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),163).toString());
            BelajarMenulis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),164).toString());
            BelajarDiskusi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),165).toString());
            BelajarMendengar.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),166).toString());
            BelajarDemonstrasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),167).toString());
            BelajarMembaca.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),168).toString());
            BelajarAudioVisual.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),169).toString());
            InfoProsesPenyakit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),170).toString());
            InfoTerapiObat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),171).toString());
            InfoPerawatanRumah.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),172).toString());
            KetInfoLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),173).toString());
            SkalaHD1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),174).toString());
            NilaiHD1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),175).toString());
            SkalaHD2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),176).toString());
            NilaiHD2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),177).toString());
            SkalaHD3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),178).toString());
            NilaiHD3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),179).toString());
            SkalaHD4.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),180).toString());
            NilaiHD4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),181).toString());
            SkalaHD5.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),182).toString());
            NilaiHD5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),183).toString());
            SkalaHD6.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),184).toString());
            NilaiHD6.setText(tbObat.getValueAt(tbObat.getSelectedRow(),185).toString());
            SkalaHD7.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),186).toString());
            NilaiHD7.setText(tbObat.getValueAt(tbObat.getSelectedRow(),187).toString());
            TotalHD.setText(tbObat.getValueAt(tbObat.getSelectedRow(),188).toString());
            SkalaSK1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),189).toString());
            NilaiSK1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),190).toString());
            SkalaSK2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),191).toString());
            NilaiSK2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),192).toString());
            SkalaSK3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),193).toString());
            NilaiSK3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),194).toString());
            SkalaSK4.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),195).toString());
            NilaiSK4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),196).toString());
            TotalSK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),197).toString());
            BerisikoDiareKronik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),198).toString());
            BerisikoPJB.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),199).toString());
            BerisikoHIV.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),200).toString());
            BerisikoKanker.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),201).toString());
            BerisikoHatiKronik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),202).toString());
            BerisikoGinjalKronik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),203).toString());
            BerisikoTBParu.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),204).toString());
            BerisikoKelainanMulut.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),205).toString());
            BerisikoTrauma.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),206).toString());
            BerisikoMetabolik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),207).toString());
            BerisikoRetardasiMental.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),208).toString());
            BerisikoKeterlambatanPerkembangan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),209).toString());
            BerisikoOperasiMayor.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),210).toString());
            BerisikoStoma.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),211).toString());
            BerisikoLukaBakar.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),212).toString());
            KetBerisiko.setText(tbObat.getValueAt(tbObat.getSelectedRow(),213).toString());
            DiberitahukanGizi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),214).toString());
            JamDiberitahukanGizi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),215).toString());
            DibacaAhliGizi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),216).toString());
            JamDibacaAhliGizi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),217).toString());
            KeluhanNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),218).toString());
            AlatUkurNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),219).toString());
            SkalaNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),220).toString());
            KategoriNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),221).toString());
            LokasiNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),222).toString());
            LamaNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),223).toString());
            PeringanNyeriKompres.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),224).toString());
            PeringanNyeriDigendong.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),225).toString());
            PeringanNyeriMinumObat.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),226).toString());
            PeringanNyeriPosisi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),227).toString());
            KetPeringanNyeri.setText(tbObat.getValueAt(tbObat.getSelectedRow(),228).toString());
            Rencana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),229).toString());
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
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.agama,pasien.pekerjaanpj,bahasa_pasien.nama_bahasa,penjab.png_jawab,"+
                    "reg_periksa.tgl_registrasi,reg_periksa.jam_reg,reg_periksa.umurdaftar,reg_periksa.sttsumur,alergi_pasien.alergi,dpjp_ranap.kd_dokter,dokter.nm_dokter "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                    "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj left join alergi_pasien on alergi_pasien.no_rkm_medis=pasien.no_rkm_medis "+
                    "left join dpjp_ranap on dpjp_ranap.no_rawat=reg_periksa.no_rawat left join dokter on dpjp_ranap.kd_dokter=dokter.kd_dokter "+
                    "where reg_periksa.no_rawat=?");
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
                    Pekerjaan.setText(rs.getString("pekerjaanpj"));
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
                    if(rs.getString("jk").equals("L")){
                        SkalaHD2.setSelectedIndex(0);
                    }else{
                        SkalaHD2.setSelectedIndex(1);
                    }
                    if(!rs.getString("sttsumur").equals("Th")){
                        SkalaHD1.setSelectedIndex(0);
                        if(rs.getString("sttsumur").equals("Hr")&&(rs.getInt("umurdaftar")<29)){
                            JOptionPane.showMessageDialog(null,"Pasien berumur di bawah 29 hari, gunakan pengkajian awal keperawatan neonatus...!!!");
                        }
                    }else if(rs.getInt("umurdaftar")<3){
                        SkalaHD1.setSelectedIndex(0);
                    }else if(rs.getInt("umurdaftar")<7){
                        SkalaHD1.setSelectedIndex(1);
                    }else if(rs.getInt("umurdaftar")<13){
                        SkalaHD1.setSelectedIndex(2);
                    }else{
                        SkalaHD1.setSelectedIndex(3);
                        if(rs.getInt("umurdaftar")>=18){
                            JOptionPane.showMessageDialog(null,"Pasien berumur 18 tahun ke atas, gunakan Pengkajian Awal Keperawatan Intensif Dewasa...!!!");
                        }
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
        BtnSimpan.setEnabled(akses.getpenilaian_awal_keperawatan_intensif_anak());
        BtnHapus.setEnabled(akses.getpenilaian_awal_keperawatan_intensif_anak());
        BtnEdit.setEnabled(akses.getpenilaian_awal_keperawatan_intensif_anak());
        BtnTambahMasalah.setEnabled(akses.getmaster_masalah_keperawatan_intensif_anak());
        BtnTambahRencana.setEnabled(akses.getmaster_rencana_keperawatan_intensif_anak());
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
            file=new File("./cache/masalahkeperawatanintensifanak.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select master_masalah_keperawatan_intensif_anak.kode_masalah,master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak order by master_masalah_keperawatan_intensif_anak.kode_masalah");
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
                fileWriter.write("{\"masalahkeperawatanintensifanak\":["+iyembuilder+"]}");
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
            
            myObj = new FileReader("./cache/masalahkeperawatanintensifanak.iyem");
            root = mapper.readTree(myObj);
            response = root.path("masalahkeperawatanintensifanak");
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
            file=new File("./cache/rencanakeperawatanintensifanak.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select master_rencana_keperawatan_intensif_anak.kode_masalah,master_rencana_keperawatan_intensif_anak.kode_rencana,master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak order by master_rencana_keperawatan_intensif_anak.kode_rencana");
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
                fileWriter.write("{\"rencanakeperawatanintensifanak\":["+iyembuilder+"]}");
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

            myObj = new FileReader("./cache/rencanakeperawatanintensifanak.iyem");
            root = mapper.readTree(myObj);
            response = root.path("rencanakeperawatanintensifanak");
            if(response.isArray()){
                for(i=0;i<tbMasalahKeperawatan.getRowCount();i++){
                    if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                        for(JsonNode list:response){
                            if(list.path("KodeMasalah").asText().toLowerCase().equals(tbMasalahKeperawatan.getValueAt(i,1).toString())&&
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
            DetailRencana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),229).toString());
            try {
                Valid.tabelKosong(tabModeDetailMasalah);
                ps=koneksi.prepareStatement(
                        "select master_masalah_keperawatan_intensif_anak.kode_masalah,master_masalah_keperawatan_intensif_anak.nama_masalah from master_masalah_keperawatan_intensif_anak "+
                        "inner join penilaian_awal_keperawatan_intensif_anak_masalah on penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah=master_masalah_keperawatan_intensif_anak.kode_masalah "+
                        "where penilaian_awal_keperawatan_intensif_anak_masalah.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_masalah.kode_masalah");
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
                        "select master_rencana_keperawatan_intensif_anak.kode_rencana,master_rencana_keperawatan_intensif_anak.rencana_keperawatan from master_rencana_keperawatan_intensif_anak "+
                        "inner join penilaian_awal_keperawatan_intensif_anak_rencana on penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana=master_rencana_keperawatan_intensif_anak.kode_rencana "+
                        "where penilaian_awal_keperawatan_intensif_anak_rencana.no_rawat=? order by penilaian_awal_keperawatan_intensif_anak_rencana.kode_rencana");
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
        if(Sequel.mengedittf("penilaian_awal_keperawatan_intensif_anak","no_rawat=?","no_rawat=?,tanggal=?,nip=?,kd_dokter=?,cara_masuk=?,keterangan_cara_masuk=?,"+
                "informasi=?,ket_informasi=?,diagnosis_medis=?,kondisi_tiba=?,keterangan_kondisi_tiba=?,kasus_trauma=?,"+
                "keterangan_kasus_trauma=?,keluhan_utama=?,lama_keluhan=?,riwayat_penyakit_sekarang=?,rpd_asma=?,rpd_kejang_epilepsi=?,"+
                "rpd_jantung_bawaan=?,rpd_tbc=?,rpd_thalasemia=?,rpd_diare=?,rpd_dbd=?,rpd_lainnya=?,"+
                "pernah_dirawat=?,dirawat_kapan=?,dirawat_dimana=?,dirawat_sakit_apa=?,riwayat_operasi=?,riwayat_transfusi=?,"+
                "reaksi_transfusi=?,obat_saat_ini=?,alergi=?,rpk_asma=?,rpk_hipertensi=?,rpk_jantung=?,"+
                "rpk_diabetes=?,rpk_thalasemia=?,rpk_tbc=?,rpk_lainnya=?,anak_ke=?,jumlah_saudara=?,"+
                "usia_kehamilan=?,minggu_kehamilan=?,cara_lahir=?,menangis_spontan=?,bb_lahir=?,pb_lahir=?,"+
                "riwayat_kuning=?,kelainan_bawaan=?,status_imunisasi=?,imunisasi_hepatitis_b=?,imunisasi_bcg=?,imunisasi_polio=?,"+
                "imunisasi_dpt_hb_hib=?,imunisasi_campak_mr=?,imunisasi_pcv=?,imunisasi_rotavirus=?,imunisasi_influenza=?,imunisasi_lainnya=?,"+
                "usia_tengkurap=?,usia_duduk=?,usia_berdiri=?,usia_berjalan=?,usia_bicara=?,usia_gigi_pertama=?,"+
                "asi_sampai_usia=?,susu_formula_mulai=?,mpasi_mulai=?,gangguan_perkembangan=?,kesadaran=?,gcs_e=?,"+
                "gcs_m=?,gcs_v=?,td=?,nadi=?,suhu=?,rr=?,"+
                "spo2=?,bb=?,tb=?,lingkar_kepala=?,lila=?,status_fungsional=?,"+
                "bentuk_dada=?,suara_napas=?,obstruksi_jalan_napas=?,jenis_napas=?,irama_napas=?,retraksi_dada=?,"+
                "keterangan_retraksi_dada=?,pernapasan_cuping_hidung=?,batuk=?,sekret=?,alat_bantu_napas=?,keterangan_alat_bantu_napas=?,"+
                "ukuran_jenis_airway=?,wsd=?,nadi_perifer=?,irama_jantung=?,bunyi_jantung=?,crt=?,"+
                "akral=?,sianosis=?,akses_iv_perifer=?,akses_cvc=?,akses_arteri_line=?,akses_intraosseus=?,"+
                "keterangan_akses_vaskuler=?,ubun_ubun=?,tangis=?,kejang=?,pupil=?,refleks_fisiologis=?,"+
                "refleks_patologis=?,rangsang_meningeal=?,mukosa_mulut=?,abdomen=?,peristaltik=?,selang_makan=?,"+
                "bab=?,produksi_urin=?,intake_oral=?,intake_parenteral=?,alat_bantu_kateter=?,diet=?,"+
                "pergerakan=?,kekuatan_otot=?,turgor_kulit=?,warna_kulit=?,luka_dekubitus=?,respon_anak=?,"+
                "kecemasan_orang_tua=?,tinggal_dengan=?,kebutuhan_spiritual=?,keterangan_kebutuhan_spiritual=?,nilai_kepercayaan=?,keterangan_nilai_kepercayaan=?,"+
                "kendala_biaya=?,keterangan_kendala_biaya=?,laboratorium=?,radiologi=?,perlu_penerjemah=?,bahasa_penerjemah=?,"+
                "pendidikan_orang_tua=?,hambatan_bahasa=?,hambatan_cemas=?,hambatan_kognitif=?,hambatan_pendengaran=?,hambatan_penglihatan=?,"+
                "hambatan_emosi=?,hambatan_buta_huruf=?,hambatan_budaya_spiritual_agama=?,hambatan_lainnya=?,belajar_menulis=?,belajar_diskusi=?,"+
                "belajar_mendengar=?,belajar_demonstrasi=?,belajar_membaca=?,belajar_audio_visual=?,info_proses_penyakit=?,info_terapi_obat=?,"+
                "info_perawatan_di_rumah=?,info_lainnya=?,humpty_dumpty_skala1=?,humpty_dumpty_nilai1=?,humpty_dumpty_skala2=?,humpty_dumpty_nilai2=?,"+
                "humpty_dumpty_skala3=?,humpty_dumpty_nilai3=?,humpty_dumpty_skala4=?,humpty_dumpty_nilai4=?,humpty_dumpty_skala5=?,humpty_dumpty_nilai5=?,"+
                "humpty_dumpty_skala6=?,humpty_dumpty_nilai6=?,humpty_dumpty_skala7=?,humpty_dumpty_nilai7=?,humpty_dumpty_total=?,strongkids_skala1=?,"+
                "strongkids_nilai1=?,strongkids_skala2=?,strongkids_nilai2=?,strongkids_skala3=?,strongkids_nilai3=?,strongkids_skala4=?,"+
                "strongkids_nilai4=?,strongkids_total=?,berisiko_diare_kronik=?,berisiko_penyakit_jantung_bawaan=?,berisiko_hiv=?,berisiko_kanker=?,"+
                "berisiko_hati_kronik=?,berisiko_ginjal_kronik=?,berisiko_tb_paru=?,berisiko_kelainan_anatomi_mulut=?,berisiko_trauma=?,berisiko_kelainan_metabolik=?,"+
                "berisiko_retardasi_mental=?,berisiko_keterlambatan_perkembangan=?,berisiko_operasi_mayor=?,berisiko_stoma=?,berisiko_luka_bakar=?,berisiko_lainnya=?,"+
                "diberitahukan_ke_gizi=?,jam_diberitahukan_ke_gizi=?,dibaca_ahli_gizi=?,jam_dibaca_ahli_gizi=?,keluhan_nyeri=?,alat_ukur_nyeri=?,"+
                "skala_nyeri=?,kategori_nyeri=?,lokasi_nyeri=?,lama_nyeri=?,peringan_nyeri_kompres=?,peringan_nyeri_digendong=?,"+
                "peringan_nyeri_minum_obat=?,peringan_nyeri_berubah_posisi=?,peringan_nyeri_lainnya=?,rencana=?",221,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdPetugas.getText(),KdDokter.getText(),
                CaraMasuk.getSelectedItem().toString(),KetCaraMasuk.getText(),Informasi.getSelectedItem().toString(),KetAnamnesis.getText(),
                DiagnosisMedis.getText(),KondisiTiba.getSelectedItem().toString(),KetKondisiTiba.getText(),KasusTrauma.getSelectedItem().toString(),
                KetKasusTrauma.getText(),KeluhanUtama.getText(),LamaKeluhan.getText(),RiwayatPenyakitSekarang.getText(),
                RpdAsma.getSelectedItem().toString(),RpdKejang.getSelectedItem().toString(),RpdJantungBawaan.getSelectedItem().toString(),RpdTBC.getSelectedItem().toString(),
                RpdThalasemia.getSelectedItem().toString(),RpdDiare.getSelectedItem().toString(),RpdDBD.getSelectedItem().toString(),RpdLainnya.getText(),
                PernahDirawat.getSelectedItem().toString(),DirawatKapan.getText(),DirawatDimana.getText(),DirawatSakit.getText(),
                RiwayatOperasi.getText(),RiwayatTransfusi.getSelectedItem().toString(),ReaksiTransfusi.getText(),ObatSaatIni.getText(),
                Alergi.getText(),RpkAsma.getSelectedItem().toString(),RpkHipertensi.getSelectedItem().toString(),RpkJantung.getSelectedItem().toString(),
                RpkDiabetes.getSelectedItem().toString(),RpkThalasemia.getSelectedItem().toString(),RpkTBC.getSelectedItem().toString(),RpkLainnya.getText(),
                AnakKe.getText(),JumlahSaudara.getText(),UsiaKehamilan.getSelectedItem().toString(),MingguKehamilan.getText(),
                CaraLahir.getSelectedItem().toString(),MenangisSpontan.getSelectedItem().toString(),BBLahir.getText(),PBLahir.getText(),
                RiwayatKuning.getSelectedItem().toString(),KelainanBawaan.getText(),StatusImunisasi.getSelectedItem().toString(),ImunisasiHepatitisB.getSelectedItem().toString(),
                ImunisasiBCG.getSelectedItem().toString(),ImunisasiPolio.getSelectedItem().toString(),ImunisasiDPT.getSelectedItem().toString(),ImunisasiCampak.getSelectedItem().toString(),
                ImunisasiPCV.getSelectedItem().toString(),ImunisasiRotavirus.getSelectedItem().toString(),ImunisasiInfluenza.getSelectedItem().toString(),ImunisasiLainnya.getText(),
                UsiaTengkurap.getText(),UsiaDuduk.getText(),UsiaBerdiri.getText(),UsiaBerjalan.getText(),
                UsiaBicara.getText(),UsiaGigiPertama.getText(),ASISampai.getText(),SusuFormula.getText(),
                MPASI.getText(),GangguanPerkembangan.getText(),Kesadaran.getSelectedItem().toString(),GCSE.getText(),
                GCSM.getText(),GCSV.getText(),TD.getText(),Nadi.getText(),
                Suhu.getText(),RR.getText(),SPO2.getText(),BB.getText(),
                TB.getText(),LingkarKepala.getText(),LILA.getText(),StatusFungsional.getSelectedItem().toString(),
                BentukDada.getSelectedItem().toString(),SuaraNapas.getSelectedItem().toString(),Obstruksi.getSelectedItem().toString(),JenisNapas.getSelectedItem().toString(),
                IramaNapas.getSelectedItem().toString(),RetraksiDada.getSelectedItem().toString(),KetRetraksiDada.getText(),CupingHidung.getSelectedItem().toString(),
                Batuk.getSelectedItem().toString(),Sekret.getSelectedItem().toString(),AlatBantuNapas.getSelectedItem().toString(),KetAlatBantuNapas.getText(),
                UkuranAirway.getText(),WSD.getText(),NadiPerifer.getSelectedItem().toString(),IramaJantung.getSelectedItem().toString(),
                BunyiJantung.getSelectedItem().toString(),CRT.getText(),Akral.getSelectedItem().toString(),Sianosis.getSelectedItem().toString(),
                AksesIVPerifer.getSelectedItem().toString(),AksesCVC.getSelectedItem().toString(),AksesArteriLine.getSelectedItem().toString(),AksesIntraosseus.getSelectedItem().toString(),
                KetAksesVaskuler.getText(),UbunUbun.getSelectedItem().toString(),Tangis.getSelectedItem().toString(),Kejang.getSelectedItem().toString(),
                Pupil.getText(),RefleksFisiologis.getText(),RefleksPatologis.getText(),RangsangMeningeal.getText(),
                MukosaMulut.getText(),Abdomen.getText(),Peristaltik.getText(),SelangMakan.getSelectedItem().toString(),
                BAB.getText(),ProduksiUrin.getText(),IntakeOral.getText(),IntakeParenteral.getText(),
                Kateter.getText(),Diet.getText(),Pergerakan.getText(),KekuatanOtot.getText(),
                TurgorKulit.getSelectedItem().toString(),WarnaKulit.getText(),Luka.getText(),ResponAnak.getSelectedItem().toString(),
                KecemasanOrangTua.getSelectedItem().toString(),TinggalDengan.getSelectedItem().toString(),KebutuhanSpiritual.getSelectedItem().toString(),KetKebutuhanSpiritual.getText(),
                NilaiKepercayaan.getSelectedItem().toString(),KetNilaiKepercayaan.getText(),KendalaBiaya.getSelectedItem().toString(),KetKendalaBiaya.getText(),
                Laboratorium.getText(),Radiologi.getText(),Penerjemah.getSelectedItem().toString(),KetPenerjemah.getText(),
                PendidikanOrangTua.getSelectedItem().toString(),HambatanBahasa.getSelectedItem().toString(),HambatanCemas.getSelectedItem().toString(),HambatanKognitif.getSelectedItem().toString(),
                HambatanPendengaran.getSelectedItem().toString(),HambatanPenglihatan.getSelectedItem().toString(),HambatanEmosi.getSelectedItem().toString(),HambatanButaHuruf.getSelectedItem().toString(),
                HambatanBudaya.getSelectedItem().toString(),KetHambatan.getText(),BelajarMenulis.getSelectedItem().toString(),BelajarDiskusi.getSelectedItem().toString(),
                BelajarMendengar.getSelectedItem().toString(),BelajarDemonstrasi.getSelectedItem().toString(),BelajarMembaca.getSelectedItem().toString(),BelajarAudioVisual.getSelectedItem().toString(),
                InfoProsesPenyakit.getSelectedItem().toString(),InfoTerapiObat.getSelectedItem().toString(),InfoPerawatanRumah.getSelectedItem().toString(),KetInfoLainnya.getText(),
                SkalaHD1.getSelectedItem().toString(),NilaiHD1.getText(),SkalaHD2.getSelectedItem().toString(),NilaiHD2.getText(),
                SkalaHD3.getSelectedItem().toString(),NilaiHD3.getText(),SkalaHD4.getSelectedItem().toString(),NilaiHD4.getText(),
                SkalaHD5.getSelectedItem().toString(),NilaiHD5.getText(),SkalaHD6.getSelectedItem().toString(),NilaiHD6.getText(),
                SkalaHD7.getSelectedItem().toString(),NilaiHD7.getText(),TotalHD.getText(),SkalaSK1.getSelectedItem().toString(),
                NilaiSK1.getText(),SkalaSK2.getSelectedItem().toString(),NilaiSK2.getText(),SkalaSK3.getSelectedItem().toString(),
                NilaiSK3.getText(),SkalaSK4.getSelectedItem().toString(),NilaiSK4.getText(),TotalSK.getText(),
                BerisikoDiareKronik.getSelectedItem().toString(),BerisikoPJB.getSelectedItem().toString(),BerisikoHIV.getSelectedItem().toString(),BerisikoKanker.getSelectedItem().toString(),
                BerisikoHatiKronik.getSelectedItem().toString(),BerisikoGinjalKronik.getSelectedItem().toString(),BerisikoTBParu.getSelectedItem().toString(),BerisikoKelainanMulut.getSelectedItem().toString(),
                BerisikoTrauma.getSelectedItem().toString(),BerisikoMetabolik.getSelectedItem().toString(),BerisikoRetardasiMental.getSelectedItem().toString(),BerisikoKeterlambatanPerkembangan.getSelectedItem().toString(),
                BerisikoOperasiMayor.getSelectedItem().toString(),BerisikoStoma.getSelectedItem().toString(),BerisikoLukaBakar.getSelectedItem().toString(),KetBerisiko.getText(),
                DiberitahukanGizi.getSelectedItem().toString(),JamDiberitahukanGizi.getText(),DibacaAhliGizi.getSelectedItem().toString(),JamDibacaAhliGizi.getText(),
                KeluhanNyeri.getSelectedItem().toString(),AlatUkurNyeri.getSelectedItem().toString(),SkalaNyeri.getText(),KategoriNyeri.getSelectedItem().toString(),
                LokasiNyeri.getText(),LamaNyeri.getSelectedItem().toString(),PeringanNyeriKompres.getSelectedItem().toString(),PeringanNyeriDigendong.getSelectedItem().toString(),
                PeringanNyeriMinumObat.getSelectedItem().toString(),PeringanNyeriPosisi.getSelectedItem().toString(),KetPeringanNyeri.getText(),Rencana.getText(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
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
                tbObat.setValueAt(KeluhanUtama.getText(),tbObat.getSelectedRow(),23);
                tbObat.setValueAt(LamaKeluhan.getText(),tbObat.getSelectedRow(),24);
                tbObat.setValueAt(RiwayatPenyakitSekarang.getText(),tbObat.getSelectedRow(),25);
                tbObat.setValueAt(RpdAsma.getSelectedItem().toString(),tbObat.getSelectedRow(),26);
                tbObat.setValueAt(RpdKejang.getSelectedItem().toString(),tbObat.getSelectedRow(),27);
                tbObat.setValueAt(RpdJantungBawaan.getSelectedItem().toString(),tbObat.getSelectedRow(),28);
                tbObat.setValueAt(RpdTBC.getSelectedItem().toString(),tbObat.getSelectedRow(),29);
                tbObat.setValueAt(RpdThalasemia.getSelectedItem().toString(),tbObat.getSelectedRow(),30);
                tbObat.setValueAt(RpdDiare.getSelectedItem().toString(),tbObat.getSelectedRow(),31);
                tbObat.setValueAt(RpdDBD.getSelectedItem().toString(),tbObat.getSelectedRow(),32);
                tbObat.setValueAt(RpdLainnya.getText(),tbObat.getSelectedRow(),33);
                tbObat.setValueAt(PernahDirawat.getSelectedItem().toString(),tbObat.getSelectedRow(),34);
                tbObat.setValueAt(DirawatKapan.getText(),tbObat.getSelectedRow(),35);
                tbObat.setValueAt(DirawatDimana.getText(),tbObat.getSelectedRow(),36);
                tbObat.setValueAt(DirawatSakit.getText(),tbObat.getSelectedRow(),37);
                tbObat.setValueAt(RiwayatOperasi.getText(),tbObat.getSelectedRow(),38);
                tbObat.setValueAt(RiwayatTransfusi.getSelectedItem().toString(),tbObat.getSelectedRow(),39);
                tbObat.setValueAt(ReaksiTransfusi.getText(),tbObat.getSelectedRow(),40);
                tbObat.setValueAt(ObatSaatIni.getText(),tbObat.getSelectedRow(),41);
                tbObat.setValueAt(Alergi.getText(),tbObat.getSelectedRow(),42);
                tbObat.setValueAt(RpkAsma.getSelectedItem().toString(),tbObat.getSelectedRow(),43);
                tbObat.setValueAt(RpkHipertensi.getSelectedItem().toString(),tbObat.getSelectedRow(),44);
                tbObat.setValueAt(RpkJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),45);
                tbObat.setValueAt(RpkDiabetes.getSelectedItem().toString(),tbObat.getSelectedRow(),46);
                tbObat.setValueAt(RpkThalasemia.getSelectedItem().toString(),tbObat.getSelectedRow(),47);
                tbObat.setValueAt(RpkTBC.getSelectedItem().toString(),tbObat.getSelectedRow(),48);
                tbObat.setValueAt(RpkLainnya.getText(),tbObat.getSelectedRow(),49);
                tbObat.setValueAt(AnakKe.getText(),tbObat.getSelectedRow(),50);
                tbObat.setValueAt(JumlahSaudara.getText(),tbObat.getSelectedRow(),51);
                tbObat.setValueAt(UsiaKehamilan.getSelectedItem().toString(),tbObat.getSelectedRow(),52);
                tbObat.setValueAt(MingguKehamilan.getText(),tbObat.getSelectedRow(),53);
                tbObat.setValueAt(CaraLahir.getSelectedItem().toString(),tbObat.getSelectedRow(),54);
                tbObat.setValueAt(MenangisSpontan.getSelectedItem().toString(),tbObat.getSelectedRow(),55);
                tbObat.setValueAt(BBLahir.getText(),tbObat.getSelectedRow(),56);
                tbObat.setValueAt(PBLahir.getText(),tbObat.getSelectedRow(),57);
                tbObat.setValueAt(RiwayatKuning.getSelectedItem().toString(),tbObat.getSelectedRow(),58);
                tbObat.setValueAt(KelainanBawaan.getText(),tbObat.getSelectedRow(),59);
                tbObat.setValueAt(StatusImunisasi.getSelectedItem().toString(),tbObat.getSelectedRow(),60);
                tbObat.setValueAt(ImunisasiHepatitisB.getSelectedItem().toString(),tbObat.getSelectedRow(),61);
                tbObat.setValueAt(ImunisasiBCG.getSelectedItem().toString(),tbObat.getSelectedRow(),62);
                tbObat.setValueAt(ImunisasiPolio.getSelectedItem().toString(),tbObat.getSelectedRow(),63);
                tbObat.setValueAt(ImunisasiDPT.getSelectedItem().toString(),tbObat.getSelectedRow(),64);
                tbObat.setValueAt(ImunisasiCampak.getSelectedItem().toString(),tbObat.getSelectedRow(),65);
                tbObat.setValueAt(ImunisasiPCV.getSelectedItem().toString(),tbObat.getSelectedRow(),66);
                tbObat.setValueAt(ImunisasiRotavirus.getSelectedItem().toString(),tbObat.getSelectedRow(),67);
                tbObat.setValueAt(ImunisasiInfluenza.getSelectedItem().toString(),tbObat.getSelectedRow(),68);
                tbObat.setValueAt(ImunisasiLainnya.getText(),tbObat.getSelectedRow(),69);
                tbObat.setValueAt(UsiaTengkurap.getText(),tbObat.getSelectedRow(),70);
                tbObat.setValueAt(UsiaDuduk.getText(),tbObat.getSelectedRow(),71);
                tbObat.setValueAt(UsiaBerdiri.getText(),tbObat.getSelectedRow(),72);
                tbObat.setValueAt(UsiaBerjalan.getText(),tbObat.getSelectedRow(),73);
                tbObat.setValueAt(UsiaBicara.getText(),tbObat.getSelectedRow(),74);
                tbObat.setValueAt(UsiaGigiPertama.getText(),tbObat.getSelectedRow(),75);
                tbObat.setValueAt(ASISampai.getText(),tbObat.getSelectedRow(),76);
                tbObat.setValueAt(SusuFormula.getText(),tbObat.getSelectedRow(),77);
                tbObat.setValueAt(MPASI.getText(),tbObat.getSelectedRow(),78);
                tbObat.setValueAt(GangguanPerkembangan.getText(),tbObat.getSelectedRow(),79);
                tbObat.setValueAt(Kesadaran.getSelectedItem().toString(),tbObat.getSelectedRow(),80);
                tbObat.setValueAt(GCSE.getText(),tbObat.getSelectedRow(),81);
                tbObat.setValueAt(GCSM.getText(),tbObat.getSelectedRow(),82);
                tbObat.setValueAt(GCSV.getText(),tbObat.getSelectedRow(),83);
                tbObat.setValueAt(TD.getText(),tbObat.getSelectedRow(),84);
                tbObat.setValueAt(Nadi.getText(),tbObat.getSelectedRow(),85);
                tbObat.setValueAt(Suhu.getText(),tbObat.getSelectedRow(),86);
                tbObat.setValueAt(RR.getText(),tbObat.getSelectedRow(),87);
                tbObat.setValueAt(SPO2.getText(),tbObat.getSelectedRow(),88);
                tbObat.setValueAt(BB.getText(),tbObat.getSelectedRow(),89);
                tbObat.setValueAt(TB.getText(),tbObat.getSelectedRow(),90);
                tbObat.setValueAt(LingkarKepala.getText(),tbObat.getSelectedRow(),91);
                tbObat.setValueAt(LILA.getText(),tbObat.getSelectedRow(),92);
                tbObat.setValueAt(StatusFungsional.getSelectedItem().toString(),tbObat.getSelectedRow(),93);
                tbObat.setValueAt(BentukDada.getSelectedItem().toString(),tbObat.getSelectedRow(),94);
                tbObat.setValueAt(SuaraNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),95);
                tbObat.setValueAt(Obstruksi.getSelectedItem().toString(),tbObat.getSelectedRow(),96);
                tbObat.setValueAt(JenisNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),97);
                tbObat.setValueAt(IramaNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),98);
                tbObat.setValueAt(RetraksiDada.getSelectedItem().toString(),tbObat.getSelectedRow(),99);
                tbObat.setValueAt(KetRetraksiDada.getText(),tbObat.getSelectedRow(),100);
                tbObat.setValueAt(CupingHidung.getSelectedItem().toString(),tbObat.getSelectedRow(),101);
                tbObat.setValueAt(Batuk.getSelectedItem().toString(),tbObat.getSelectedRow(),102);
                tbObat.setValueAt(Sekret.getSelectedItem().toString(),tbObat.getSelectedRow(),103);
                tbObat.setValueAt(AlatBantuNapas.getSelectedItem().toString(),tbObat.getSelectedRow(),104);
                tbObat.setValueAt(KetAlatBantuNapas.getText(),tbObat.getSelectedRow(),105);
                tbObat.setValueAt(UkuranAirway.getText(),tbObat.getSelectedRow(),106);
                tbObat.setValueAt(WSD.getText(),tbObat.getSelectedRow(),107);
                tbObat.setValueAt(NadiPerifer.getSelectedItem().toString(),tbObat.getSelectedRow(),108);
                tbObat.setValueAt(IramaJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),109);
                tbObat.setValueAt(BunyiJantung.getSelectedItem().toString(),tbObat.getSelectedRow(),110);
                tbObat.setValueAt(CRT.getText(),tbObat.getSelectedRow(),111);
                tbObat.setValueAt(Akral.getSelectedItem().toString(),tbObat.getSelectedRow(),112);
                tbObat.setValueAt(Sianosis.getSelectedItem().toString(),tbObat.getSelectedRow(),113);
                tbObat.setValueAt(AksesIVPerifer.getSelectedItem().toString(),tbObat.getSelectedRow(),114);
                tbObat.setValueAt(AksesCVC.getSelectedItem().toString(),tbObat.getSelectedRow(),115);
                tbObat.setValueAt(AksesArteriLine.getSelectedItem().toString(),tbObat.getSelectedRow(),116);
                tbObat.setValueAt(AksesIntraosseus.getSelectedItem().toString(),tbObat.getSelectedRow(),117);
                tbObat.setValueAt(KetAksesVaskuler.getText(),tbObat.getSelectedRow(),118);
                tbObat.setValueAt(UbunUbun.getSelectedItem().toString(),tbObat.getSelectedRow(),119);
                tbObat.setValueAt(Tangis.getSelectedItem().toString(),tbObat.getSelectedRow(),120);
                tbObat.setValueAt(Kejang.getSelectedItem().toString(),tbObat.getSelectedRow(),121);
                tbObat.setValueAt(Pupil.getText(),tbObat.getSelectedRow(),122);
                tbObat.setValueAt(RefleksFisiologis.getText(),tbObat.getSelectedRow(),123);
                tbObat.setValueAt(RefleksPatologis.getText(),tbObat.getSelectedRow(),124);
                tbObat.setValueAt(RangsangMeningeal.getText(),tbObat.getSelectedRow(),125);
                tbObat.setValueAt(MukosaMulut.getText(),tbObat.getSelectedRow(),126);
                tbObat.setValueAt(Abdomen.getText(),tbObat.getSelectedRow(),127);
                tbObat.setValueAt(Peristaltik.getText(),tbObat.getSelectedRow(),128);
                tbObat.setValueAt(SelangMakan.getSelectedItem().toString(),tbObat.getSelectedRow(),129);
                tbObat.setValueAt(BAB.getText(),tbObat.getSelectedRow(),130);
                tbObat.setValueAt(ProduksiUrin.getText(),tbObat.getSelectedRow(),131);
                tbObat.setValueAt(IntakeOral.getText(),tbObat.getSelectedRow(),132);
                tbObat.setValueAt(IntakeParenteral.getText(),tbObat.getSelectedRow(),133);
                tbObat.setValueAt(Kateter.getText(),tbObat.getSelectedRow(),134);
                tbObat.setValueAt(Diet.getText(),tbObat.getSelectedRow(),135);
                tbObat.setValueAt(Pergerakan.getText(),tbObat.getSelectedRow(),136);
                tbObat.setValueAt(KekuatanOtot.getText(),tbObat.getSelectedRow(),137);
                tbObat.setValueAt(TurgorKulit.getSelectedItem().toString(),tbObat.getSelectedRow(),138);
                tbObat.setValueAt(WarnaKulit.getText(),tbObat.getSelectedRow(),139);
                tbObat.setValueAt(Luka.getText(),tbObat.getSelectedRow(),140);
                tbObat.setValueAt(ResponAnak.getSelectedItem().toString(),tbObat.getSelectedRow(),141);
                tbObat.setValueAt(KecemasanOrangTua.getSelectedItem().toString(),tbObat.getSelectedRow(),142);
                tbObat.setValueAt(TinggalDengan.getSelectedItem().toString(),tbObat.getSelectedRow(),143);
                tbObat.setValueAt(KebutuhanSpiritual.getSelectedItem().toString(),tbObat.getSelectedRow(),144);
                tbObat.setValueAt(KetKebutuhanSpiritual.getText(),tbObat.getSelectedRow(),145);
                tbObat.setValueAt(NilaiKepercayaan.getSelectedItem().toString(),tbObat.getSelectedRow(),146);
                tbObat.setValueAt(KetNilaiKepercayaan.getText(),tbObat.getSelectedRow(),147);
                tbObat.setValueAt(KendalaBiaya.getSelectedItem().toString(),tbObat.getSelectedRow(),148);
                tbObat.setValueAt(KetKendalaBiaya.getText(),tbObat.getSelectedRow(),149);
                tbObat.setValueAt(Laboratorium.getText(),tbObat.getSelectedRow(),150);
                tbObat.setValueAt(Radiologi.getText(),tbObat.getSelectedRow(),151);
                tbObat.setValueAt(Penerjemah.getSelectedItem().toString(),tbObat.getSelectedRow(),152);
                tbObat.setValueAt(KetPenerjemah.getText(),tbObat.getSelectedRow(),153);
                tbObat.setValueAt(PendidikanOrangTua.getSelectedItem().toString(),tbObat.getSelectedRow(),154);
                tbObat.setValueAt(HambatanBahasa.getSelectedItem().toString(),tbObat.getSelectedRow(),155);
                tbObat.setValueAt(HambatanCemas.getSelectedItem().toString(),tbObat.getSelectedRow(),156);
                tbObat.setValueAt(HambatanKognitif.getSelectedItem().toString(),tbObat.getSelectedRow(),157);
                tbObat.setValueAt(HambatanPendengaran.getSelectedItem().toString(),tbObat.getSelectedRow(),158);
                tbObat.setValueAt(HambatanPenglihatan.getSelectedItem().toString(),tbObat.getSelectedRow(),159);
                tbObat.setValueAt(HambatanEmosi.getSelectedItem().toString(),tbObat.getSelectedRow(),160);
                tbObat.setValueAt(HambatanButaHuruf.getSelectedItem().toString(),tbObat.getSelectedRow(),161);
                tbObat.setValueAt(HambatanBudaya.getSelectedItem().toString(),tbObat.getSelectedRow(),162);
                tbObat.setValueAt(KetHambatan.getText(),tbObat.getSelectedRow(),163);
                tbObat.setValueAt(BelajarMenulis.getSelectedItem().toString(),tbObat.getSelectedRow(),164);
                tbObat.setValueAt(BelajarDiskusi.getSelectedItem().toString(),tbObat.getSelectedRow(),165);
                tbObat.setValueAt(BelajarMendengar.getSelectedItem().toString(),tbObat.getSelectedRow(),166);
                tbObat.setValueAt(BelajarDemonstrasi.getSelectedItem().toString(),tbObat.getSelectedRow(),167);
                tbObat.setValueAt(BelajarMembaca.getSelectedItem().toString(),tbObat.getSelectedRow(),168);
                tbObat.setValueAt(BelajarAudioVisual.getSelectedItem().toString(),tbObat.getSelectedRow(),169);
                tbObat.setValueAt(InfoProsesPenyakit.getSelectedItem().toString(),tbObat.getSelectedRow(),170);
                tbObat.setValueAt(InfoTerapiObat.getSelectedItem().toString(),tbObat.getSelectedRow(),171);
                tbObat.setValueAt(InfoPerawatanRumah.getSelectedItem().toString(),tbObat.getSelectedRow(),172);
                tbObat.setValueAt(KetInfoLainnya.getText(),tbObat.getSelectedRow(),173);
                tbObat.setValueAt(SkalaHD1.getSelectedItem().toString(),tbObat.getSelectedRow(),174);
                tbObat.setValueAt(NilaiHD1.getText(),tbObat.getSelectedRow(),175);
                tbObat.setValueAt(SkalaHD2.getSelectedItem().toString(),tbObat.getSelectedRow(),176);
                tbObat.setValueAt(NilaiHD2.getText(),tbObat.getSelectedRow(),177);
                tbObat.setValueAt(SkalaHD3.getSelectedItem().toString(),tbObat.getSelectedRow(),178);
                tbObat.setValueAt(NilaiHD3.getText(),tbObat.getSelectedRow(),179);
                tbObat.setValueAt(SkalaHD4.getSelectedItem().toString(),tbObat.getSelectedRow(),180);
                tbObat.setValueAt(NilaiHD4.getText(),tbObat.getSelectedRow(),181);
                tbObat.setValueAt(SkalaHD5.getSelectedItem().toString(),tbObat.getSelectedRow(),182);
                tbObat.setValueAt(NilaiHD5.getText(),tbObat.getSelectedRow(),183);
                tbObat.setValueAt(SkalaHD6.getSelectedItem().toString(),tbObat.getSelectedRow(),184);
                tbObat.setValueAt(NilaiHD6.getText(),tbObat.getSelectedRow(),185);
                tbObat.setValueAt(SkalaHD7.getSelectedItem().toString(),tbObat.getSelectedRow(),186);
                tbObat.setValueAt(NilaiHD7.getText(),tbObat.getSelectedRow(),187);
                tbObat.setValueAt(TotalHD.getText(),tbObat.getSelectedRow(),188);
                tbObat.setValueAt(SkalaSK1.getSelectedItem().toString(),tbObat.getSelectedRow(),189);
                tbObat.setValueAt(NilaiSK1.getText(),tbObat.getSelectedRow(),190);
                tbObat.setValueAt(SkalaSK2.getSelectedItem().toString(),tbObat.getSelectedRow(),191);
                tbObat.setValueAt(NilaiSK2.getText(),tbObat.getSelectedRow(),192);
                tbObat.setValueAt(SkalaSK3.getSelectedItem().toString(),tbObat.getSelectedRow(),193);
                tbObat.setValueAt(NilaiSK3.getText(),tbObat.getSelectedRow(),194);
                tbObat.setValueAt(SkalaSK4.getSelectedItem().toString(),tbObat.getSelectedRow(),195);
                tbObat.setValueAt(NilaiSK4.getText(),tbObat.getSelectedRow(),196);
                tbObat.setValueAt(TotalSK.getText(),tbObat.getSelectedRow(),197);
                tbObat.setValueAt(BerisikoDiareKronik.getSelectedItem().toString(),tbObat.getSelectedRow(),198);
                tbObat.setValueAt(BerisikoPJB.getSelectedItem().toString(),tbObat.getSelectedRow(),199);
                tbObat.setValueAt(BerisikoHIV.getSelectedItem().toString(),tbObat.getSelectedRow(),200);
                tbObat.setValueAt(BerisikoKanker.getSelectedItem().toString(),tbObat.getSelectedRow(),201);
                tbObat.setValueAt(BerisikoHatiKronik.getSelectedItem().toString(),tbObat.getSelectedRow(),202);
                tbObat.setValueAt(BerisikoGinjalKronik.getSelectedItem().toString(),tbObat.getSelectedRow(),203);
                tbObat.setValueAt(BerisikoTBParu.getSelectedItem().toString(),tbObat.getSelectedRow(),204);
                tbObat.setValueAt(BerisikoKelainanMulut.getSelectedItem().toString(),tbObat.getSelectedRow(),205);
                tbObat.setValueAt(BerisikoTrauma.getSelectedItem().toString(),tbObat.getSelectedRow(),206);
                tbObat.setValueAt(BerisikoMetabolik.getSelectedItem().toString(),tbObat.getSelectedRow(),207);
                tbObat.setValueAt(BerisikoRetardasiMental.getSelectedItem().toString(),tbObat.getSelectedRow(),208);
                tbObat.setValueAt(BerisikoKeterlambatanPerkembangan.getSelectedItem().toString(),tbObat.getSelectedRow(),209);
                tbObat.setValueAt(BerisikoOperasiMayor.getSelectedItem().toString(),tbObat.getSelectedRow(),210);
                tbObat.setValueAt(BerisikoStoma.getSelectedItem().toString(),tbObat.getSelectedRow(),211);
                tbObat.setValueAt(BerisikoLukaBakar.getSelectedItem().toString(),tbObat.getSelectedRow(),212);
                tbObat.setValueAt(KetBerisiko.getText(),tbObat.getSelectedRow(),213);
                tbObat.setValueAt(DiberitahukanGizi.getSelectedItem().toString(),tbObat.getSelectedRow(),214);
                tbObat.setValueAt(JamDiberitahukanGizi.getText(),tbObat.getSelectedRow(),215);
                tbObat.setValueAt(DibacaAhliGizi.getSelectedItem().toString(),tbObat.getSelectedRow(),216);
                tbObat.setValueAt(JamDibacaAhliGizi.getText(),tbObat.getSelectedRow(),217);
                tbObat.setValueAt(KeluhanNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),218);
                tbObat.setValueAt(AlatUkurNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),219);
                tbObat.setValueAt(SkalaNyeri.getText(),tbObat.getSelectedRow(),220);
                tbObat.setValueAt(KategoriNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),221);
                tbObat.setValueAt(LokasiNyeri.getText(),tbObat.getSelectedRow(),222);
                tbObat.setValueAt(LamaNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),223);
                tbObat.setValueAt(PeringanNyeriKompres.getSelectedItem().toString(),tbObat.getSelectedRow(),224);
                tbObat.setValueAt(PeringanNyeriDigendong.getSelectedItem().toString(),tbObat.getSelectedRow(),225);
                tbObat.setValueAt(PeringanNyeriMinumObat.getSelectedItem().toString(),tbObat.getSelectedRow(),226);
                tbObat.setValueAt(PeringanNyeriPosisi.getSelectedItem().toString(),tbObat.getSelectedRow(),227);
                tbObat.setValueAt(KetPeringanNyeri.getText(),tbObat.getSelectedRow(),228);
                tbObat.setValueAt(Rencana.getText(),tbObat.getSelectedRow(),229);
                Sequel.meghapus("penilaian_awal_keperawatan_intensif_anak_masalah","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                Sequel.meghapus("penilaian_awal_keperawatan_intensif_anak_rencana","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                Valid.tabelKosong(tabModeDetailMasalah);
                Valid.tabelKosong(tabModeDetailRencana);
                for (i = 0; i < tbMasalahKeperawatan.getRowCount(); i++) {
                    if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                        if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_anak_masalah","?,?,''",2,new String[]{TNoRw.getText(),tbMasalahKeperawatan.getValueAt(i,1).toString()})==true){
                            tabModeDetailMasalah.addRow(new Object[]{
                                tbMasalahKeperawatan.getValueAt(i,1).toString(),tbMasalahKeperawatan.getValueAt(i,2).toString()
                            });
                        }
                    }
                }

                for (i = 0; i < tbRencanaKeperawatan.getRowCount(); i++) {
                    if(tbRencanaKeperawatan.getValueAt(i,0).toString().equals("true")){
                        if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_anak_rencana","?,?,''",2,new String[]{TNoRw.getText(),tbRencanaKeperawatan.getValueAt(i,1).toString()})==true){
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
        if(Sequel.queryu2tf("delete from penilaian_awal_keperawatan_intensif_anak where no_rawat=?",1,new String[]{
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
        if(Sequel.menyimpantf("penilaian_awal_keperawatan_intensif_anak","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','',''","No.Rawat",220,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdPetugas.getText(),KdDokter.getText(),
                CaraMasuk.getSelectedItem().toString(),KetCaraMasuk.getText(),Informasi.getSelectedItem().toString(),KetAnamnesis.getText(),
                DiagnosisMedis.getText(),KondisiTiba.getSelectedItem().toString(),KetKondisiTiba.getText(),KasusTrauma.getSelectedItem().toString(),
                KetKasusTrauma.getText(),KeluhanUtama.getText(),LamaKeluhan.getText(),RiwayatPenyakitSekarang.getText(),
                RpdAsma.getSelectedItem().toString(),RpdKejang.getSelectedItem().toString(),RpdJantungBawaan.getSelectedItem().toString(),RpdTBC.getSelectedItem().toString(),
                RpdThalasemia.getSelectedItem().toString(),RpdDiare.getSelectedItem().toString(),RpdDBD.getSelectedItem().toString(),RpdLainnya.getText(),
                PernahDirawat.getSelectedItem().toString(),DirawatKapan.getText(),DirawatDimana.getText(),DirawatSakit.getText(),
                RiwayatOperasi.getText(),RiwayatTransfusi.getSelectedItem().toString(),ReaksiTransfusi.getText(),ObatSaatIni.getText(),
                Alergi.getText(),RpkAsma.getSelectedItem().toString(),RpkHipertensi.getSelectedItem().toString(),RpkJantung.getSelectedItem().toString(),
                RpkDiabetes.getSelectedItem().toString(),RpkThalasemia.getSelectedItem().toString(),RpkTBC.getSelectedItem().toString(),RpkLainnya.getText(),
                AnakKe.getText(),JumlahSaudara.getText(),UsiaKehamilan.getSelectedItem().toString(),MingguKehamilan.getText(),
                CaraLahir.getSelectedItem().toString(),MenangisSpontan.getSelectedItem().toString(),BBLahir.getText(),PBLahir.getText(),
                RiwayatKuning.getSelectedItem().toString(),KelainanBawaan.getText(),StatusImunisasi.getSelectedItem().toString(),ImunisasiHepatitisB.getSelectedItem().toString(),
                ImunisasiBCG.getSelectedItem().toString(),ImunisasiPolio.getSelectedItem().toString(),ImunisasiDPT.getSelectedItem().toString(),ImunisasiCampak.getSelectedItem().toString(),
                ImunisasiPCV.getSelectedItem().toString(),ImunisasiRotavirus.getSelectedItem().toString(),ImunisasiInfluenza.getSelectedItem().toString(),ImunisasiLainnya.getText(),
                UsiaTengkurap.getText(),UsiaDuduk.getText(),UsiaBerdiri.getText(),UsiaBerjalan.getText(),
                UsiaBicara.getText(),UsiaGigiPertama.getText(),ASISampai.getText(),SusuFormula.getText(),
                MPASI.getText(),GangguanPerkembangan.getText(),Kesadaran.getSelectedItem().toString(),GCSE.getText(),
                GCSM.getText(),GCSV.getText(),TD.getText(),Nadi.getText(),
                Suhu.getText(),RR.getText(),SPO2.getText(),BB.getText(),
                TB.getText(),LingkarKepala.getText(),LILA.getText(),StatusFungsional.getSelectedItem().toString(),
                BentukDada.getSelectedItem().toString(),SuaraNapas.getSelectedItem().toString(),Obstruksi.getSelectedItem().toString(),JenisNapas.getSelectedItem().toString(),
                IramaNapas.getSelectedItem().toString(),RetraksiDada.getSelectedItem().toString(),KetRetraksiDada.getText(),CupingHidung.getSelectedItem().toString(),
                Batuk.getSelectedItem().toString(),Sekret.getSelectedItem().toString(),AlatBantuNapas.getSelectedItem().toString(),KetAlatBantuNapas.getText(),
                UkuranAirway.getText(),WSD.getText(),NadiPerifer.getSelectedItem().toString(),IramaJantung.getSelectedItem().toString(),
                BunyiJantung.getSelectedItem().toString(),CRT.getText(),Akral.getSelectedItem().toString(),Sianosis.getSelectedItem().toString(),
                AksesIVPerifer.getSelectedItem().toString(),AksesCVC.getSelectedItem().toString(),AksesArteriLine.getSelectedItem().toString(),AksesIntraosseus.getSelectedItem().toString(),
                KetAksesVaskuler.getText(),UbunUbun.getSelectedItem().toString(),Tangis.getSelectedItem().toString(),Kejang.getSelectedItem().toString(),
                Pupil.getText(),RefleksFisiologis.getText(),RefleksPatologis.getText(),RangsangMeningeal.getText(),
                MukosaMulut.getText(),Abdomen.getText(),Peristaltik.getText(),SelangMakan.getSelectedItem().toString(),
                BAB.getText(),ProduksiUrin.getText(),IntakeOral.getText(),IntakeParenteral.getText(),
                Kateter.getText(),Diet.getText(),Pergerakan.getText(),KekuatanOtot.getText(),
                TurgorKulit.getSelectedItem().toString(),WarnaKulit.getText(),Luka.getText(),ResponAnak.getSelectedItem().toString(),
                KecemasanOrangTua.getSelectedItem().toString(),TinggalDengan.getSelectedItem().toString(),KebutuhanSpiritual.getSelectedItem().toString(),KetKebutuhanSpiritual.getText(),
                NilaiKepercayaan.getSelectedItem().toString(),KetNilaiKepercayaan.getText(),KendalaBiaya.getSelectedItem().toString(),KetKendalaBiaya.getText(),
                Laboratorium.getText(),Radiologi.getText(),Penerjemah.getSelectedItem().toString(),KetPenerjemah.getText(),
                PendidikanOrangTua.getSelectedItem().toString(),HambatanBahasa.getSelectedItem().toString(),HambatanCemas.getSelectedItem().toString(),HambatanKognitif.getSelectedItem().toString(),
                HambatanPendengaran.getSelectedItem().toString(),HambatanPenglihatan.getSelectedItem().toString(),HambatanEmosi.getSelectedItem().toString(),HambatanButaHuruf.getSelectedItem().toString(),
                HambatanBudaya.getSelectedItem().toString(),KetHambatan.getText(),BelajarMenulis.getSelectedItem().toString(),BelajarDiskusi.getSelectedItem().toString(),
                BelajarMendengar.getSelectedItem().toString(),BelajarDemonstrasi.getSelectedItem().toString(),BelajarMembaca.getSelectedItem().toString(),BelajarAudioVisual.getSelectedItem().toString(),
                InfoProsesPenyakit.getSelectedItem().toString(),InfoTerapiObat.getSelectedItem().toString(),InfoPerawatanRumah.getSelectedItem().toString(),KetInfoLainnya.getText(),
                SkalaHD1.getSelectedItem().toString(),NilaiHD1.getText(),SkalaHD2.getSelectedItem().toString(),NilaiHD2.getText(),
                SkalaHD3.getSelectedItem().toString(),NilaiHD3.getText(),SkalaHD4.getSelectedItem().toString(),NilaiHD4.getText(),
                SkalaHD5.getSelectedItem().toString(),NilaiHD5.getText(),SkalaHD6.getSelectedItem().toString(),NilaiHD6.getText(),
                SkalaHD7.getSelectedItem().toString(),NilaiHD7.getText(),TotalHD.getText(),SkalaSK1.getSelectedItem().toString(),
                NilaiSK1.getText(),SkalaSK2.getSelectedItem().toString(),NilaiSK2.getText(),SkalaSK3.getSelectedItem().toString(),
                NilaiSK3.getText(),SkalaSK4.getSelectedItem().toString(),NilaiSK4.getText(),TotalSK.getText(),
                BerisikoDiareKronik.getSelectedItem().toString(),BerisikoPJB.getSelectedItem().toString(),BerisikoHIV.getSelectedItem().toString(),BerisikoKanker.getSelectedItem().toString(),
                BerisikoHatiKronik.getSelectedItem().toString(),BerisikoGinjalKronik.getSelectedItem().toString(),BerisikoTBParu.getSelectedItem().toString(),BerisikoKelainanMulut.getSelectedItem().toString(),
                BerisikoTrauma.getSelectedItem().toString(),BerisikoMetabolik.getSelectedItem().toString(),BerisikoRetardasiMental.getSelectedItem().toString(),BerisikoKeterlambatanPerkembangan.getSelectedItem().toString(),
                BerisikoOperasiMayor.getSelectedItem().toString(),BerisikoStoma.getSelectedItem().toString(),BerisikoLukaBakar.getSelectedItem().toString(),KetBerisiko.getText(),
                DiberitahukanGizi.getSelectedItem().toString(),JamDiberitahukanGizi.getText(),DibacaAhliGizi.getSelectedItem().toString(),JamDibacaAhliGizi.getText(),
                KeluhanNyeri.getSelectedItem().toString(),AlatUkurNyeri.getSelectedItem().toString(),SkalaNyeri.getText(),KategoriNyeri.getSelectedItem().toString(),
                LokasiNyeri.getText(),LamaNyeri.getSelectedItem().toString(),PeringanNyeriKompres.getSelectedItem().toString(),PeringanNyeriDigendong.getSelectedItem().toString(),
                PeringanNyeriMinumObat.getSelectedItem().toString(),PeringanNyeriPosisi.getSelectedItem().toString(),KetPeringanNyeri.getText(),Rencana.getText()
            })==true){
                if(!Alergi.getText().equals("")){
                    Sequel.menyimpan2("alergi_pasien","?,?",2,new String[]{TNoRM.getText(),Alergi.getText()},"no_rkm_medis=?","alergi=?",2,new String[]{Alergi.getText(),TNoRM.getText()});
                }
                tabMode.addRow(new Object[]{
                    TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),
                    Jk.getText(),Agama.getText(),Bahasa.getText(),Pekerjaan.getText(),
                    CaraBayar.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdPetugas.getText(),NmPetugas.getText(),
                    KdDokter.getText(),NmDokter.getText(),CaraMasuk.getSelectedItem().toString(),KetCaraMasuk.getText(),
                    Informasi.getSelectedItem().toString(),KetAnamnesis.getText(),DiagnosisMedis.getText(),KondisiTiba.getSelectedItem().toString(),
                    KetKondisiTiba.getText(),KasusTrauma.getSelectedItem().toString(),KetKasusTrauma.getText(),KeluhanUtama.getText(),
                    LamaKeluhan.getText(),RiwayatPenyakitSekarang.getText(),RpdAsma.getSelectedItem().toString(),RpdKejang.getSelectedItem().toString(),
                    RpdJantungBawaan.getSelectedItem().toString(),RpdTBC.getSelectedItem().toString(),RpdThalasemia.getSelectedItem().toString(),RpdDiare.getSelectedItem().toString(),
                    RpdDBD.getSelectedItem().toString(),RpdLainnya.getText(),PernahDirawat.getSelectedItem().toString(),DirawatKapan.getText(),
                    DirawatDimana.getText(),DirawatSakit.getText(),RiwayatOperasi.getText(),RiwayatTransfusi.getSelectedItem().toString(),
                    ReaksiTransfusi.getText(),ObatSaatIni.getText(),Alergi.getText(),RpkAsma.getSelectedItem().toString(),
                    RpkHipertensi.getSelectedItem().toString(),RpkJantung.getSelectedItem().toString(),RpkDiabetes.getSelectedItem().toString(),RpkThalasemia.getSelectedItem().toString(),
                    RpkTBC.getSelectedItem().toString(),RpkLainnya.getText(),AnakKe.getText(),JumlahSaudara.getText(),
                    UsiaKehamilan.getSelectedItem().toString(),MingguKehamilan.getText(),CaraLahir.getSelectedItem().toString(),MenangisSpontan.getSelectedItem().toString(),
                    BBLahir.getText(),PBLahir.getText(),RiwayatKuning.getSelectedItem().toString(),KelainanBawaan.getText(),
                    StatusImunisasi.getSelectedItem().toString(),ImunisasiHepatitisB.getSelectedItem().toString(),ImunisasiBCG.getSelectedItem().toString(),ImunisasiPolio.getSelectedItem().toString(),
                    ImunisasiDPT.getSelectedItem().toString(),ImunisasiCampak.getSelectedItem().toString(),ImunisasiPCV.getSelectedItem().toString(),ImunisasiRotavirus.getSelectedItem().toString(),
                    ImunisasiInfluenza.getSelectedItem().toString(),ImunisasiLainnya.getText(),UsiaTengkurap.getText(),UsiaDuduk.getText(),
                    UsiaBerdiri.getText(),UsiaBerjalan.getText(),UsiaBicara.getText(),UsiaGigiPertama.getText(),
                    ASISampai.getText(),SusuFormula.getText(),MPASI.getText(),GangguanPerkembangan.getText(),
                    Kesadaran.getSelectedItem().toString(),GCSE.getText(),GCSM.getText(),GCSV.getText(),
                    TD.getText(),Nadi.getText(),Suhu.getText(),RR.getText(),
                    SPO2.getText(),BB.getText(),TB.getText(),LingkarKepala.getText(),
                    LILA.getText(),StatusFungsional.getSelectedItem().toString(),BentukDada.getSelectedItem().toString(),SuaraNapas.getSelectedItem().toString(),
                    Obstruksi.getSelectedItem().toString(),JenisNapas.getSelectedItem().toString(),IramaNapas.getSelectedItem().toString(),RetraksiDada.getSelectedItem().toString(),
                    KetRetraksiDada.getText(),CupingHidung.getSelectedItem().toString(),Batuk.getSelectedItem().toString(),Sekret.getSelectedItem().toString(),
                    AlatBantuNapas.getSelectedItem().toString(),KetAlatBantuNapas.getText(),UkuranAirway.getText(),WSD.getText(),
                    NadiPerifer.getSelectedItem().toString(),IramaJantung.getSelectedItem().toString(),BunyiJantung.getSelectedItem().toString(),CRT.getText(),
                    Akral.getSelectedItem().toString(),Sianosis.getSelectedItem().toString(),AksesIVPerifer.getSelectedItem().toString(),AksesCVC.getSelectedItem().toString(),
                    AksesArteriLine.getSelectedItem().toString(),AksesIntraosseus.getSelectedItem().toString(),KetAksesVaskuler.getText(),UbunUbun.getSelectedItem().toString(),
                    Tangis.getSelectedItem().toString(),Kejang.getSelectedItem().toString(),Pupil.getText(),RefleksFisiologis.getText(),
                    RefleksPatologis.getText(),RangsangMeningeal.getText(),MukosaMulut.getText(),Abdomen.getText(),
                    Peristaltik.getText(),SelangMakan.getSelectedItem().toString(),BAB.getText(),ProduksiUrin.getText(),
                    IntakeOral.getText(),IntakeParenteral.getText(),Kateter.getText(),Diet.getText(),
                    Pergerakan.getText(),KekuatanOtot.getText(),TurgorKulit.getSelectedItem().toString(),WarnaKulit.getText(),
                    Luka.getText(),ResponAnak.getSelectedItem().toString(),KecemasanOrangTua.getSelectedItem().toString(),TinggalDengan.getSelectedItem().toString(),
                    KebutuhanSpiritual.getSelectedItem().toString(),KetKebutuhanSpiritual.getText(),NilaiKepercayaan.getSelectedItem().toString(),KetNilaiKepercayaan.getText(),
                    KendalaBiaya.getSelectedItem().toString(),KetKendalaBiaya.getText(),Laboratorium.getText(),Radiologi.getText(),
                    Penerjemah.getSelectedItem().toString(),KetPenerjemah.getText(),PendidikanOrangTua.getSelectedItem().toString(),HambatanBahasa.getSelectedItem().toString(),
                    HambatanCemas.getSelectedItem().toString(),HambatanKognitif.getSelectedItem().toString(),HambatanPendengaran.getSelectedItem().toString(),HambatanPenglihatan.getSelectedItem().toString(),
                    HambatanEmosi.getSelectedItem().toString(),HambatanButaHuruf.getSelectedItem().toString(),HambatanBudaya.getSelectedItem().toString(),KetHambatan.getText(),
                    BelajarMenulis.getSelectedItem().toString(),BelajarDiskusi.getSelectedItem().toString(),BelajarMendengar.getSelectedItem().toString(),BelajarDemonstrasi.getSelectedItem().toString(),
                    BelajarMembaca.getSelectedItem().toString(),BelajarAudioVisual.getSelectedItem().toString(),InfoProsesPenyakit.getSelectedItem().toString(),InfoTerapiObat.getSelectedItem().toString(),
                    InfoPerawatanRumah.getSelectedItem().toString(),KetInfoLainnya.getText(),SkalaHD1.getSelectedItem().toString(),NilaiHD1.getText(),
                    SkalaHD2.getSelectedItem().toString(),NilaiHD2.getText(),SkalaHD3.getSelectedItem().toString(),NilaiHD3.getText(),
                    SkalaHD4.getSelectedItem().toString(),NilaiHD4.getText(),SkalaHD5.getSelectedItem().toString(),NilaiHD5.getText(),
                    SkalaHD6.getSelectedItem().toString(),NilaiHD6.getText(),SkalaHD7.getSelectedItem().toString(),NilaiHD7.getText(),
                    TotalHD.getText(),SkalaSK1.getSelectedItem().toString(),NilaiSK1.getText(),SkalaSK2.getSelectedItem().toString(),
                    NilaiSK2.getText(),SkalaSK3.getSelectedItem().toString(),NilaiSK3.getText(),SkalaSK4.getSelectedItem().toString(),
                    NilaiSK4.getText(),TotalSK.getText(),BerisikoDiareKronik.getSelectedItem().toString(),BerisikoPJB.getSelectedItem().toString(),
                    BerisikoHIV.getSelectedItem().toString(),BerisikoKanker.getSelectedItem().toString(),BerisikoHatiKronik.getSelectedItem().toString(),BerisikoGinjalKronik.getSelectedItem().toString(),
                    BerisikoTBParu.getSelectedItem().toString(),BerisikoKelainanMulut.getSelectedItem().toString(),BerisikoTrauma.getSelectedItem().toString(),BerisikoMetabolik.getSelectedItem().toString(),
                    BerisikoRetardasiMental.getSelectedItem().toString(),BerisikoKeterlambatanPerkembangan.getSelectedItem().toString(),BerisikoOperasiMayor.getSelectedItem().toString(),BerisikoStoma.getSelectedItem().toString(),
                    BerisikoLukaBakar.getSelectedItem().toString(),KetBerisiko.getText(),DiberitahukanGizi.getSelectedItem().toString(),JamDiberitahukanGizi.getText(),
                    DibacaAhliGizi.getSelectedItem().toString(),JamDibacaAhliGizi.getText(),KeluhanNyeri.getSelectedItem().toString(),AlatUkurNyeri.getSelectedItem().toString(),
                    SkalaNyeri.getText(),KategoriNyeri.getSelectedItem().toString(),LokasiNyeri.getText(),LamaNyeri.getSelectedItem().toString(),
                    PeringanNyeriKompres.getSelectedItem().toString(),PeringanNyeriDigendong.getSelectedItem().toString(),PeringanNyeriMinumObat.getSelectedItem().toString(),PeringanNyeriPosisi.getSelectedItem().toString(),
                    KetPeringanNyeri.getText(),Rencana.getText()
                });
                LCount.setText(""+tabMode.getRowCount());
                Valid.tabelKosong(tabModeDetailMasalah);
                Valid.tabelKosong(tabModeDetailRencana);
                for (i = 0; i < tbMasalahKeperawatan.getRowCount(); i++) {
                    if(tbMasalahKeperawatan.getValueAt(i,0).toString().equals("true")){
                        if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_anak_masalah","?,?,''",2,new String[]{TNoRw.getText(),tbMasalahKeperawatan.getValueAt(i,1).toString()})==true){
                            tabModeDetailMasalah.addRow(new Object[]{
                                tbMasalahKeperawatan.getValueAt(i,1).toString(),tbMasalahKeperawatan.getValueAt(i,2).toString()
                            });
                        }
                    }
                }

                for (i = 0; i < tbRencanaKeperawatan.getRowCount(); i++) {
                    if(tbRencanaKeperawatan.getValueAt(i,0).toString().equals("true")){
                        if(Sequel.menyimpantf2("penilaian_awal_keperawatan_intensif_anak_rencana","?,?,''",2,new String[]{TNoRw.getText(),tbRencanaKeperawatan.getValueAt(i,1).toString()})==true){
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
    
    private void hitungHD() {
        skor=0;
        if(SkalaHD1.getSelectedIndex()==0){
            NilaiHD1.setText("4");
            skor=skor+4;
        }else if(SkalaHD1.getSelectedIndex()==1){
            NilaiHD1.setText("3");
            skor=skor+3;
        }else if(SkalaHD1.getSelectedIndex()==2){
            NilaiHD1.setText("2");
            skor=skor+2;
        }else if(SkalaHD1.getSelectedIndex()==3){
            NilaiHD1.setText("1");
            skor=skor+1;
        }
        if(SkalaHD2.getSelectedIndex()==0){
            NilaiHD2.setText("2");
            skor=skor+2;
        }else if(SkalaHD2.getSelectedIndex()==1){
            NilaiHD2.setText("1");
            skor=skor+1;
        }
        if(SkalaHD3.getSelectedIndex()==0){
            NilaiHD3.setText("4");
            skor=skor+4;
        }else if(SkalaHD3.getSelectedIndex()==1){
            NilaiHD3.setText("3");
            skor=skor+3;
        }else if(SkalaHD3.getSelectedIndex()==2){
            NilaiHD3.setText("2");
            skor=skor+2;
        }else if(SkalaHD3.getSelectedIndex()==3){
            NilaiHD3.setText("1");
            skor=skor+1;
        }
        if(SkalaHD4.getSelectedIndex()==0){
            NilaiHD4.setText("3");
            skor=skor+3;
        }else if(SkalaHD4.getSelectedIndex()==1){
            NilaiHD4.setText("2");
            skor=skor+2;
        }else if(SkalaHD4.getSelectedIndex()==2){
            NilaiHD4.setText("1");
            skor=skor+1;
        }
        if(SkalaHD5.getSelectedIndex()==0){
            NilaiHD5.setText("4");
            skor=skor+4;
        }else if(SkalaHD5.getSelectedIndex()==1){
            NilaiHD5.setText("3");
            skor=skor+3;
        }else if(SkalaHD5.getSelectedIndex()==2){
            NilaiHD5.setText("2");
            skor=skor+2;
        }else if(SkalaHD5.getSelectedIndex()==3){
            NilaiHD5.setText("1");
            skor=skor+1;
        }
        if(SkalaHD6.getSelectedIndex()==0){
            NilaiHD6.setText("3");
            skor=skor+3;
        }else if(SkalaHD6.getSelectedIndex()==1){
            NilaiHD6.setText("2");
            skor=skor+2;
        }else if(SkalaHD6.getSelectedIndex()==2){
            NilaiHD6.setText("1");
            skor=skor+1;
        }
        if(SkalaHD7.getSelectedIndex()==0){
            NilaiHD7.setText("3");
            skor=skor+3;
        }else if(SkalaHD7.getSelectedIndex()==1){
            NilaiHD7.setText("2");
            skor=skor+2;
        }else if(SkalaHD7.getSelectedIndex()==2){
            NilaiHD7.setText("1");
            skor=skor+1;
        }
        TotalHD.setText(""+skor);
        if(skor>=12){
            KategoriHD.setText("Risiko Tinggi");
        }else{
            KategoriHD.setText("Risiko Rendah");
        }
    }

    private void hitungSK() {
        skor=0;
        if(SkalaSK1.getSelectedIndex()==0){
            NilaiSK1.setText("0");
        }else if(SkalaSK1.getSelectedIndex()==1){
            NilaiSK1.setText("1");
            skor=skor+1;
        }
        if(SkalaSK2.getSelectedIndex()==0){
            NilaiSK2.setText("0");
        }else if(SkalaSK2.getSelectedIndex()==1){
            NilaiSK2.setText("1");
            skor=skor+1;
        }
        if(SkalaSK3.getSelectedIndex()==0){
            NilaiSK3.setText("0");
        }else if(SkalaSK3.getSelectedIndex()==1){
            NilaiSK3.setText("1");
            skor=skor+1;
        }
        if(SkalaSK4.getSelectedIndex()==0){
            NilaiSK4.setText("0");
        }else if(SkalaSK4.getSelectedIndex()==1){
            NilaiSK4.setText("2");
            skor=skor+2;
        }
        TotalSK.setText(""+skor);
        if(skor>=4){
            KategoriSK.setText("Risiko Tinggi, Rujuk Ahli Gizi");
        }else if(skor>=1){
            KategoriSK.setText("Risiko Sedang, Rujuk Ahli Gizi");
        }else{
            KategoriSK.setText("Risiko Rendah");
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
