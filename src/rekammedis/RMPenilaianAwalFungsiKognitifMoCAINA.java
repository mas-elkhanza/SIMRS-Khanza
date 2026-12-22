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
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
public final class RMPenilaianAwalFungsiKognitifMoCAINA extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,skor=0;
    private DlgCariPetugas petugas;
    private DlgCariDokter dokter;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private StringBuilder htmlContent;
    private String finger="",json="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private String TANGGALMUNDUR="yes";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMPenilaianAwalFungsiKognitifMoCAINA(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","NIP","Nama Petugas","Tanggal","Kode Dokter","Nama Dokter P.J.","Pendidikan","Bahasa","Lama Sekolah (Tahun)","Dominan Tangan","Informan/Pendamping","Hubungan Informan",
            "Diagnosis Stroke Iskemik","Diagnosis Stroke Hemoragik","Diagnosis Demensia","Diagnosis Lainnya","Onset & Perjalanan Keluhan","Tanggal Kejadian Stroke","Fase Stroke","Keluhan Lupa","Keluhan Sulit Perhatian","Keluhan Bingung/Orientasi",
            "Keluhan Sulit Bicara","Keluhan Perubahan Perilaku","Keluhan Kognitif Lainnya","Faktor Nyeri","Faktor Lelah/Mengantuk","Faktor Delirium Akut","Faktor Gangguan Tidur","Faktor Depresi/Cemas","Faktor Obat Sedatif","Hambatan Afasia",
            "Hambatan Disartria","Hambatan Hemiparesis/Kelemahan Tangan","Hambatan Gangguan Penglihatan/Pendengaran","Catatan Kondisi","Kesadaran","Keterangan Kesadaran","Kooperatif","Kontak","Komunikasi","Keterangan Komunikasi","Sensorik/Motorik",
            "Keputusan Melakukan Tes","Alasan Keputusan Tes","Skor Visuospasial/Eksekutif","Catatan Visuospasial/Eksekutif","Skor Penamaan","Catatan Penamaan","Skor Atensi","Catatan Atensi","Skor Bahasa","Catatan Bahasa","Skor Abstraksi",
            "Catatan Abstraksi","Skor Memori Tertunda","Catatan Memori Tertunda","Skor Orientasi","Catatan Orientasi","Total Skor Mentah","Tambahan Pendidikan","Skor Akhir","Cut-off","Acuan Cut-off","Hasil Skrining","Ranah Memori Terganggu",
            "Ranah Atensi Terganggu","Ranah Eksekutif Terganggu","Ranah Visuospasial Terganggu","Ranah Bahasa Terganggu","Ranah Orientasi Terganggu","Ranah Abstraksi Terganggu","Dampak Aktivitas Harian","Contoh Dampak","Informasi Keluarga/Pendamping",
            "Interpretasi Pemeriksa","Kesimpulan","Rencana Evaluasi Dokter/Sp.N","Rencana Pemeriksaan Neuropsikologi","Rencana Rehabilitasi Kognitif","Rencana Evaluasi Penyebab Reversibel","Rencana Edukasi Keluarga","Waktu Evaluasi Ulang",
            "Alasan Evaluasi Ulang","Catatan/Instruksi"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 89; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(90);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(115);
            }else if(i==8){
                column.setPreferredWidth(90);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(90);
            }else if(i==11){
                column.setPreferredWidth(100);
            }else if(i==12){
                column.setPreferredWidth(120);
            }else if(i==13){
                column.setPreferredWidth(93);
            }else if(i==14){
                column.setPreferredWidth(200);
            }else if(i==15){
                column.setPreferredWidth(150);
            }else if(i==16){
                column.setPreferredWidth(132);
            }else if(i==17){
                column.setPreferredWidth(146);
            }else if(i==18){
                column.setPreferredWidth(107);
            }else if(i==19){
                column.setPreferredWidth(200);
            }else if(i==20){
                column.setPreferredWidth(250);
            }else if(i==21){
                column.setPreferredWidth(130);
            }else if(i==22){
                column.setPreferredWidth(86);
            }else if(i==23){
                column.setPreferredWidth(76);
            }else if(i==24){
                column.setPreferredWidth(123);
            }else if(i==25){
                column.setPreferredWidth(139);
            }else if(i==26){
                column.setPreferredWidth(106);
            }else if(i==27){
                column.setPreferredWidth(146);
            }else if(i==28){
                column.setPreferredWidth(200);
            }else if(i==29){
                column.setPreferredWidth(69);
            }else if(i==30){
                column.setPreferredWidth(128);
            }else if(i==31){
                column.setPreferredWidth(109);
            }else if(i==32){
                column.setPreferredWidth(122);
            }else if(i==33){
                column.setPreferredWidth(117);
            }else if(i==34){
                column.setPreferredWidth(104);
            }else if(i==35){
                column.setPreferredWidth(92);
            }else if(i==36){
                column.setPreferredWidth(104);
            }else if(i==37){
                column.setPreferredWidth(220);
            }else if(i==38){
                column.setPreferredWidth(241);
            }else if(i==39){
                column.setPreferredWidth(200);
            }else if(i==40){
                column.setPreferredWidth(84);
            }else if(i==41){
                column.setPreferredWidth(180);
            }else if(i==42){
                column.setPreferredWidth(60);
            }else if(i==43){
                column.setPreferredWidth(45);
            }else if(i==44){
                column.setPreferredWidth(86);
            }else if(i==45){
                column.setPreferredWidth(180);
            }else if(i==46){
                column.setPreferredWidth(200);
            }else if(i==47){
                column.setPreferredWidth(165);
            }else if(i==48){
                column.setPreferredWidth(200);
            }else if(i==49){
                column.setPreferredWidth(141);
            }else if(i==50){
                column.setPreferredWidth(200);
            }else if(i==51){
                column.setPreferredWidth(86);
            }else if(i==52){
                column.setPreferredWidth(200);
            }else if(i==53){
                column.setPreferredWidth(65);
            }else if(i==54){
                column.setPreferredWidth(200);
            }else if(i==55){
                column.setPreferredWidth(70);
            }else if(i==56){
                column.setPreferredWidth(200);
            }else if(i==57){
                column.setPreferredWidth(79);
            }else if(i==58){
                column.setPreferredWidth(200);
            }else if(i==59){
                column.setPreferredWidth(118);
            }else if(i==60){
                column.setPreferredWidth(200);
            }else if(i==61){
                column.setPreferredWidth(78);
            }else if(i==62){
                column.setPreferredWidth(200);
            }else if(i==63){
                column.setPreferredWidth(99);
            }else if(i==64){
                column.setPreferredWidth(117);
            }else if(i==65){
                column.setPreferredWidth(60);
            }else if(i==66){
                column.setPreferredWidth(43);
            }else if(i==67){
                column.setPreferredWidth(200);
            }else if(i==68){
                column.setPreferredWidth(137);
            }else if(i==69){
                column.setPreferredWidth(136);
            }else if(i==70){
                column.setPreferredWidth(130);
            }else if(i==71){
                column.setPreferredWidth(144);
            }else if(i==72){
                column.setPreferredWidth(159);
            }else if(i==73){
                column.setPreferredWidth(135);
            }else if(i==74){
                column.setPreferredWidth(143);
            }else if(i==75){
                column.setPreferredWidth(144);
            }else if(i==76){
                column.setPreferredWidth(129);
            }else if(i==77){
                column.setPreferredWidth(200);
            }else if(i==78){
                column.setPreferredWidth(250);
            }else if(i==79){
                column.setPreferredWidth(250);
            }else if(i==80){
                column.setPreferredWidth(255);
            }else if(i==81){
                column.setPreferredWidth(157);
            }else if(i==82){
                column.setPreferredWidth(191);
            }else if(i==83){
                column.setPreferredWidth(150);
            }else if(i==84){
                column.setPreferredWidth(198);
            }else if(i==85){
                column.setPreferredWidth(138);
            }else if(i==86){
                column.setPreferredWidth(130);
            }else if(i==87){
                column.setPreferredWidth(200);
            }else if(i==88){
                column.setPreferredWidth(250);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        LamaSekolah.setDocument(new batasInput((byte)2).getOnlyAngka(LamaSekolah));
        Informan.setDocument(new batasInput((byte)50).getKata(Informan));
        HubunganInforman.setDocument(new batasInput((byte)30).getKata(HubunganInforman));
        DiagnosisLainnya.setDocument(new batasInput((byte)100).getKata(DiagnosisLainnya));
        OnsetKeluhan.setDocument(new batasInput((int)500).getKata(OnsetKeluhan));
        TanggalKejadianStroke.setDocument(new batasInput((byte)20).getKata(TanggalKejadianStroke));
        KeluhanLainnya.setDocument(new batasInput((byte)100).getKata(KeluhanLainnya));
        CatatanKondisi.setDocument(new batasInput((int)200).getKata(CatatanKondisi));
        KetKesadaran.setDocument(new batasInput((byte)50).getKata(KetKesadaran));
        KetKomunikasi.setDocument(new batasInput((byte)50).getKata(KetKomunikasi));
        SensorikMotorik.setDocument(new batasInput((int)200).getKata(SensorikMotorik));
        AlasanKeputusanTes.setDocument(new batasInput((int)200).getKata(AlasanKeputusanTes));
        CatatanVisuospasial.setDocument(new batasInput((byte)100).getKata(CatatanVisuospasial));
        CatatanPenamaan.setDocument(new batasInput((byte)100).getKata(CatatanPenamaan));
        CatatanAtensi.setDocument(new batasInput((byte)100).getKata(CatatanAtensi));
        CatatanBahasa.setDocument(new batasInput((byte)100).getKata(CatatanBahasa));
        CatatanAbstraksi.setDocument(new batasInput((byte)100).getKata(CatatanAbstraksi));
        CatatanMemoriTertunda.setDocument(new batasInput((byte)100).getKata(CatatanMemoriTertunda));
        CatatanOrientasi.setDocument(new batasInput((byte)100).getKata(CatatanOrientasi));
        CutOff.setDocument(new batasInput((byte)2).getOnlyAngka(CutOff));
        AcuanCutOff.setDocument(new batasInput((byte)100).getKata(AcuanCutOff));
        ContohDampak.setDocument(new batasInput((int)200).getKata(ContohDampak));
        InformasiKeluarga.setDocument(new batasInput((int)500).getKata(InformasiKeluarga));
        InterpretasiPemeriksa.setDocument(new batasInput((int)1000).getKata(InterpretasiPemeriksa));
        WaktuEvaluasiUlang.setDocument(new batasInput((byte)30).getKata(WaktuEvaluasiUlang));
        AlasanEvaluasiUlang.setDocument(new batasInput((int)200).getKata(AlasanEvaluasiUlang));
        CatatanInstruksi.setDocument(new batasInput((int)1000).getKata(CatatanInstruksi));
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
        jPopupMenu1 = new widget.PopupMenu();
        MnPenilaianFungsiKognitif = new widget.MenuItem();
        MnPenilaianFungsiKognitifESign = new widget.MenuItem();
        MnPenilaianFungsiKognitifSertisign = new widget.MenuItem();
        WindowURLSertisign = new javax.swing.JDialog();
        internalFrame9 = new widget.InternalFrame();
        jLabel47 = new widget.Label();
        panelisi6 = new widget.panelisi();
        BtnCloseUrl = new widget.Button();
        BtnBukaURL = new widget.Button();
        jLabel48 = new widget.Label();
        URLSertisign = new widget.TextBox();
        BtnDownloadFile = new widget.Button();
        BtnDownloadBukaFile = new widget.Button();
        WindowPhrase = new javax.swing.JDialog();
        internalFrame8 = new widget.InternalFrame();
        jLabel50 = new widget.Label();
        panelisi5 = new widget.panelisi();
        BtnClosePhrase = new widget.Button();
        BtnSimpanTandaTangan = new widget.Button();
        jLabel51 = new widget.Label();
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
        jLabel11 = new widget.Label();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        label15 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel100 = new widget.Label();
        jLabel101 = new widget.Label();
        jLabel102 = new widget.Label();
        Pendidikan = new widget.TextBox();
        jLabel103 = new widget.Label();
        LamaSekolah = new widget.TextBox();
        jLabel104 = new widget.Label();
        jLabel105 = new widget.Label();
        Bahasa = new widget.TextBox();
        jLabel106 = new widget.Label();
        jLabel107 = new widget.Label();
        DominanTangan = new widget.ComboBox();
        jLabel108 = new widget.Label();
        Informan = new widget.TextBox();
        jLabel109 = new widget.Label();
        HubunganInforman = new widget.TextBox();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel110 = new widget.Label();
        jLabel111 = new widget.Label();
        jLabel112 = new widget.Label();
        jLabel113 = new widget.Label();
        DiagnosisStrokeIskemik = new widget.ComboBox();
        jLabel114 = new widget.Label();
        DiagnosisStrokeHemoragik = new widget.ComboBox();
        jLabel115 = new widget.Label();
        DiagnosisDemensia = new widget.ComboBox();
        jLabel116 = new widget.Label();
        jLabel117 = new widget.Label();
        DiagnosisLainnya = new widget.TextBox();
        jLabel118 = new widget.Label();
        jLabel119 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        OnsetKeluhan = new widget.TextArea();
        jLabel120 = new widget.Label();
        jLabel121 = new widget.Label();
        TanggalKejadianStroke = new widget.TextBox();
        jLabel122 = new widget.Label();
        FaseStroke = new widget.ComboBox();
        jLabel123 = new widget.Label();
        jLabel124 = new widget.Label();
        jLabel125 = new widget.Label();
        KeluhanLupa = new widget.ComboBox();
        jLabel126 = new widget.Label();
        KeluhanSulitPerhatian = new widget.ComboBox();
        jLabel127 = new widget.Label();
        KeluhanBingungOrientasi = new widget.ComboBox();
        jLabel128 = new widget.Label();
        jLabel129 = new widget.Label();
        KeluhanSulitBicara = new widget.ComboBox();
        jLabel130 = new widget.Label();
        KeluhanPerubahanPerilaku = new widget.ComboBox();
        jLabel131 = new widget.Label();
        KeluhanLainnya = new widget.TextBox();
        jLabel132 = new widget.Label();
        jLabel133 = new widget.Label();
        jLabel134 = new widget.Label();
        FaktorNyeri = new widget.ComboBox();
        jLabel135 = new widget.Label();
        FaktorLelahMengantuk = new widget.ComboBox();
        jLabel136 = new widget.Label();
        FaktorDeliriumAkut = new widget.ComboBox();
        jLabel137 = new widget.Label();
        jLabel138 = new widget.Label();
        FaktorGangguanTidur = new widget.ComboBox();
        jLabel139 = new widget.Label();
        FaktorDepresiCemas = new widget.ComboBox();
        jLabel140 = new widget.Label();
        FaktorObatSedatif = new widget.ComboBox();
        jLabel141 = new widget.Label();
        jLabel142 = new widget.Label();
        jLabel143 = new widget.Label();
        HambatanAfasia = new widget.ComboBox();
        jLabel144 = new widget.Label();
        HambatanDisartria = new widget.ComboBox();
        jLabel145 = new widget.Label();
        HambatanHemiparesis = new widget.ComboBox();
        jLabel146 = new widget.Label();
        jLabel147 = new widget.Label();
        HambatanPenglihatanPendengaran = new widget.ComboBox();
        jLabel148 = new widget.Label();
        jLabel149 = new widget.Label();
        CatatanKondisi = new widget.TextBox();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel150 = new widget.Label();
        jLabel151 = new widget.Label();
        jLabel152 = new widget.Label();
        Kesadaran = new widget.ComboBox();
        KetKesadaran = new widget.TextBox();
        jLabel153 = new widget.Label();
        Kooperatif = new widget.ComboBox();
        jLabel154 = new widget.Label();
        Kontak = new widget.ComboBox();
        jLabel155 = new widget.Label();
        jLabel156 = new widget.Label();
        Komunikasi = new widget.ComboBox();
        KetKomunikasi = new widget.TextBox();
        jLabel157 = new widget.Label();
        SensorikMotorik = new widget.TextBox();
        jLabel158 = new widget.Label();
        jLabel159 = new widget.Label();
        KeputusanTes = new widget.ComboBox();
        jLabel160 = new widget.Label();
        AlasanKeputusanTes = new widget.TextBox();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel161 = new widget.Label();
        jLabel162 = new widget.Label();
        jLabel163 = new widget.Label();
        SkorVisuospasial = new widget.ComboBox();
        jLabel164 = new widget.Label();
        jLabel165 = new widget.Label();
        CatatanVisuospasial = new widget.TextBox();
        jLabel166 = new widget.Label();
        jLabel167 = new widget.Label();
        SkorPenamaan = new widget.ComboBox();
        jLabel168 = new widget.Label();
        jLabel169 = new widget.Label();
        CatatanPenamaan = new widget.TextBox();
        jLabel170 = new widget.Label();
        jLabel171 = new widget.Label();
        SkorAtensi = new widget.ComboBox();
        jLabel172 = new widget.Label();
        jLabel173 = new widget.Label();
        CatatanAtensi = new widget.TextBox();
        jLabel174 = new widget.Label();
        jLabel175 = new widget.Label();
        SkorBahasa = new widget.ComboBox();
        jLabel176 = new widget.Label();
        jLabel177 = new widget.Label();
        CatatanBahasa = new widget.TextBox();
        jLabel178 = new widget.Label();
        jLabel179 = new widget.Label();
        SkorAbstraksi = new widget.ComboBox();
        jLabel180 = new widget.Label();
        jLabel181 = new widget.Label();
        CatatanAbstraksi = new widget.TextBox();
        jLabel182 = new widget.Label();
        jLabel183 = new widget.Label();
        SkorMemoriTertunda = new widget.ComboBox();
        jLabel184 = new widget.Label();
        jLabel185 = new widget.Label();
        CatatanMemoriTertunda = new widget.TextBox();
        jLabel186 = new widget.Label();
        jLabel187 = new widget.Label();
        SkorOrientasi = new widget.ComboBox();
        jLabel188 = new widget.Label();
        jLabel189 = new widget.Label();
        CatatanOrientasi = new widget.TextBox();
        jLabel190 = new widget.Label();
        jLabel191 = new widget.Label();
        TotalSkor = new widget.TextBox();
        jLabel192 = new widget.Label();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel193 = new widget.Label();
        jLabel194 = new widget.Label();
        jLabel195 = new widget.Label();
        TambahanPendidikan = new widget.ComboBox();
        jLabel196 = new widget.Label();
        jLabel197 = new widget.Label();
        SkorAkhir = new widget.TextBox();
        jLabel198 = new widget.Label();
        jLabel199 = new widget.Label();
        CutOff = new widget.TextBox();
        jLabel200 = new widget.Label();
        HasilSkrining = new widget.TextBox();
        jLabel201 = new widget.Label();
        jLabel202 = new widget.Label();
        AcuanCutOff = new widget.TextBox();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel203 = new widget.Label();
        jLabel204 = new widget.Label();
        jLabel205 = new widget.Label();
        jLabel206 = new widget.Label();
        RanahMemori = new widget.ComboBox();
        jLabel207 = new widget.Label();
        RanahAtensi = new widget.ComboBox();
        jLabel208 = new widget.Label();
        RanahEksekutif = new widget.ComboBox();
        jLabel209 = new widget.Label();
        jLabel210 = new widget.Label();
        RanahVisuospasial = new widget.ComboBox();
        jLabel211 = new widget.Label();
        RanahBahasa = new widget.ComboBox();
        jLabel212 = new widget.Label();
        RanahOrientasi = new widget.ComboBox();
        jLabel213 = new widget.Label();
        jLabel214 = new widget.Label();
        RanahAbstraksi = new widget.ComboBox();
        jLabel215 = new widget.Label();
        jLabel216 = new widget.Label();
        DampakAktivitas = new widget.ComboBox();
        jLabel217 = new widget.Label();
        ContohDampak = new widget.TextBox();
        jLabel218 = new widget.Label();
        jLabel219 = new widget.Label();
        scrollPane2 = new widget.ScrollPane();
        InformasiKeluarga = new widget.TextArea();
        jLabel220 = new widget.Label();
        jLabel221 = new widget.Label();
        scrollPane3 = new widget.ScrollPane();
        InterpretasiPemeriksa = new widget.TextArea();
        jSeparator7 = new javax.swing.JSeparator();
        jLabel222 = new widget.Label();
        jLabel223 = new widget.Label();
        jLabel224 = new widget.Label();
        Kesimpulan = new widget.ComboBox();
        jLabel225 = new widget.Label();
        jLabel226 = new widget.Label();
        jLabel227 = new widget.Label();
        RencanaEvaluasiDokter = new widget.ComboBox();
        jLabel228 = new widget.Label();
        RencanaNeuropsikologi = new widget.ComboBox();
        jLabel229 = new widget.Label();
        RencanaRehabilitasiKognitif = new widget.ComboBox();
        jLabel230 = new widget.Label();
        jLabel231 = new widget.Label();
        RencanaEvaluasiReversibel = new widget.ComboBox();
        jLabel232 = new widget.Label();
        RencanaEdukasiKeluarga = new widget.ComboBox();
        jLabel233 = new widget.Label();
        jLabel234 = new widget.Label();
        WaktuEvaluasiUlang = new widget.TextBox();
        jLabel235 = new widget.Label();
        AlasanEvaluasiUlang = new widget.TextBox();
        jLabel236 = new widget.Label();
        jLabel237 = new widget.Label();
        scrollPane4 = new widget.ScrollPane();
        CatatanInstruksi = new widget.TextArea();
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

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        TanggalRegistrasi.setHighlighter(null);
        TanggalRegistrasi.setName("TanggalRegistrasi"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianFungsiKognitif.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianFungsiKognitif.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianFungsiKognitif.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianFungsiKognitif.setText("Formulir Pengkajian Awal Fungsi Kognitif MoCA-INA");
        MnPenilaianFungsiKognitif.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianFungsiKognitif.setName("MnPenilaianFungsiKognitif"); // NOI18N
        MnPenilaianFungsiKognitif.setPreferredSize(new java.awt.Dimension(360, 26));
        MnPenilaianFungsiKognitif.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianFungsiKognitifActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianFungsiKognitif);

        MnPenilaianFungsiKognitifESign.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianFungsiKognitifESign.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianFungsiKognitifESign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianFungsiKognitifESign.setText("Formulir Pengkajian Awal Fungsi Kognitif MoCA-INA PDF E-Sign");
        MnPenilaianFungsiKognitifESign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianFungsiKognitifESign.setName("MnPenilaianFungsiKognitifESign"); // NOI18N
        MnPenilaianFungsiKognitifESign.setPreferredSize(new java.awt.Dimension(420, 26));
        MnPenilaianFungsiKognitifESign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianFungsiKognitifESignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianFungsiKognitifESign);

        MnPenilaianFungsiKognitifSertisign.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianFungsiKognitifSertisign.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianFungsiKognitifSertisign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianFungsiKognitifSertisign.setText("Formulir Pengkajian Awal Fungsi Kognitif MoCA-INA PDF Sertisign");
        MnPenilaianFungsiKognitifSertisign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianFungsiKognitifSertisign.setName("MnPenilaianFungsiKognitifSertisign"); // NOI18N
        MnPenilaianFungsiKognitifSertisign.setPreferredSize(new java.awt.Dimension(450, 26));
        MnPenilaianFungsiKognitifSertisign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianFungsiKognitifSertisignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianFungsiKognitifSertisign);

        WindowURLSertisign.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowURLSertisign.setModal(true);
        WindowURLSertisign.setName("WindowURLSertisign"); // NOI18N
        WindowURLSertisign.setUndecorated(true);
        WindowURLSertisign.setResizable(false);

        internalFrame9.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ URL File Hasil Tanda Tangan Sertisign ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame9.setName("internalFrame9"); // NOI18N
        internalFrame9.setLayout(new java.awt.BorderLayout());

        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel47.setText("%");
        jLabel47.setName("jLabel47"); // NOI18N
        internalFrame9.add(jLabel47, java.awt.BorderLayout.CENTER);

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

        jLabel48.setText("URL :");
        jLabel48.setName("jLabel48"); // NOI18N
        panelisi6.add(jLabel48);
        jLabel48.setBounds(0, 10, 40, 23);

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

        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel50.setText("%");
        jLabel50.setName("jLabel50"); // NOI18N
        internalFrame8.add(jLabel50, java.awt.BorderLayout.CENTER);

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

        jLabel51.setText("Masukkan Passphrase :");
        jLabel51.setName("jLabel51"); // NOI18N
        panelisi5.add(jLabel51);
        jLabel51.setBounds(0, 10, 130, 23);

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pengkajian Awal Fungsi Kognitif MoCA-INA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setPreferredSize(new java.awt.Dimension(467, 500));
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
        TabRawat.setPreferredSize(new java.awt.Dimension(457, 480));

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setPreferredSize(new java.awt.Dimension(102, 480));
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(870, 1553));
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
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(74, 40, 100, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(176, 40, 180, 23);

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
        BtnPetugas.setBounds(358, 40, 28, 23);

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

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(740, 10, 30, 23);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(394, 40, 52, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-12-2026 08:56:03" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(450, 40, 140, 23);

        label15.setText("Dokter P.J. :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(0, 70, 70, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDokter);
        KdDokter.setBounds(74, 70, 100, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(176, 70, 180, 23);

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
        BtnDokter.setBounds(358, 70, 28, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 100, 880, 1);

        jLabel100.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel100.setText("I. IDENTITAS DAN PENGKAJIAN AWAL");
        jLabel100.setName("jLabel100"); // NOI18N
        FormInput.add(jLabel100);
        jLabel100.setBounds(10, 100, 380, 23);

        jLabel101.setText(":");
        jLabel101.setName("jLabel101"); // NOI18N
        FormInput.add(jLabel101);
        jLabel101.setBounds(0, 120, 196, 23);

        jLabel102.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel102.setText("Pendidikan Formal");
        jLabel102.setName("jLabel102"); // NOI18N
        FormInput.add(jLabel102);
        jLabel102.setBounds(44, 120, 146, 23);

        Pendidikan.setEditable(false);
        Pendidikan.setHighlighter(null);
        Pendidikan.setName("Pendidikan"); // NOI18N
        FormInput.add(Pendidikan);
        Pendidikan.setBounds(200, 120, 130, 23);

        jLabel103.setText("Lama Sekolah :");
        jLabel103.setName("jLabel103"); // NOI18N
        FormInput.add(jLabel103);
        jLabel103.setBounds(334, 120, 86, 23);

        LamaSekolah.setFocusTraversalPolicyProvider(true);
        LamaSekolah.setName("LamaSekolah"); // NOI18N
        LamaSekolah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LamaSekolahKeyPressed(evt);
            }
        });
        FormInput.add(LamaSekolah);
        LamaSekolah.setBounds(424, 120, 40, 23);

        jLabel104.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel104.setText("Tahun");
        jLabel104.setName("jLabel104"); // NOI18N
        FormInput.add(jLabel104);
        jLabel104.setBounds(468, 120, 40, 23);

        jLabel105.setText("Bahasa Sehari-hari :");
        jLabel105.setName("jLabel105"); // NOI18N
        FormInput.add(jLabel105);
        jLabel105.setBounds(512, 120, 118, 23);

        Bahasa.setEditable(false);
        Bahasa.setHighlighter(null);
        Bahasa.setName("Bahasa"); // NOI18N
        FormInput.add(Bahasa);
        Bahasa.setBounds(634, 120, 220, 23);

        jLabel106.setText(":");
        jLabel106.setName("jLabel106"); // NOI18N
        FormInput.add(jLabel106);
        jLabel106.setBounds(0, 150, 196, 23);

        jLabel107.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel107.setText("Dominan Tangan");
        jLabel107.setName("jLabel107"); // NOI18N
        FormInput.add(jLabel107);
        jLabel107.setBounds(44, 150, 146, 23);

        DominanTangan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Kanan", "Kiri" }));
        DominanTangan.setName("DominanTangan"); // NOI18N
        DominanTangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DominanTanganKeyPressed(evt);
            }
        });
        FormInput.add(DominanTangan);
        DominanTangan.setBounds(200, 150, 80, 23);

        jLabel108.setText("Informan/Pendamping :");
        jLabel108.setName("jLabel108"); // NOI18N
        FormInput.add(jLabel108);
        jLabel108.setBounds(284, 150, 136, 23);

        Informan.setFocusTraversalPolicyProvider(true);
        Informan.setName("Informan"); // NOI18N
        Informan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InformanKeyPressed(evt);
            }
        });
        FormInput.add(Informan);
        Informan.setBounds(424, 150, 200, 23);

        jLabel109.setText("Hubungan :");
        jLabel109.setName("jLabel109"); // NOI18N
        FormInput.add(jLabel109);
        jLabel109.setBounds(628, 150, 72, 23);

        HubunganInforman.setFocusTraversalPolicyProvider(true);
        HubunganInforman.setName("HubunganInforman"); // NOI18N
        HubunganInforman.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HubunganInformanKeyPressed(evt);
            }
        });
        FormInput.add(HubunganInforman);
        HubunganInforman.setBounds(704, 150, 150, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 180, 880, 1);

        jLabel110.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel110.setText("II. KONTEKS KLINIS / KONDISI SAAT PEMERIKSAAN");
        jLabel110.setName("jLabel110"); // NOI18N
        FormInput.add(jLabel110);
        jLabel110.setBounds(10, 180, 380, 23);

        jLabel111.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel111.setText("Diagnosis Kerja/Rujukan :");
        jLabel111.setName("jLabel111"); // NOI18N
        FormInput.add(jLabel111);
        jLabel111.setBounds(44, 200, 400, 23);

        jLabel112.setText(":");
        jLabel112.setName("jLabel112"); // NOI18N
        FormInput.add(jLabel112);
        jLabel112.setBounds(0, 220, 256, 23);

        jLabel113.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel113.setText("Stroke Iskemik");
        jLabel113.setName("jLabel113"); // NOI18N
        FormInput.add(jLabel113);
        jLabel113.setBounds(99, 220, 151, 23);

        DiagnosisStrokeIskemik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DiagnosisStrokeIskemik.setName("DiagnosisStrokeIskemik"); // NOI18N
        DiagnosisStrokeIskemik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisStrokeIskemikKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosisStrokeIskemik);
        DiagnosisStrokeIskemik.setBounds(260, 220, 70, 23);

        jLabel114.setText("Stroke Hemoragik :");
        jLabel114.setName("jLabel114"); // NOI18N
        FormInput.add(jLabel114);
        jLabel114.setBounds(334, 220, 182, 23);

        DiagnosisStrokeHemoragik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DiagnosisStrokeHemoragik.setName("DiagnosisStrokeHemoragik"); // NOI18N
        DiagnosisStrokeHemoragik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisStrokeHemoragikKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosisStrokeHemoragik);
        DiagnosisStrokeHemoragik.setBounds(520, 220, 70, 23);

        jLabel115.setText("Demensia :");
        jLabel115.setName("jLabel115"); // NOI18N
        FormInput.add(jLabel115);
        jLabel115.setBounds(594, 220, 186, 23);

        DiagnosisDemensia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        DiagnosisDemensia.setName("DiagnosisDemensia"); // NOI18N
        DiagnosisDemensia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisDemensiaKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosisDemensia);
        DiagnosisDemensia.setBounds(784, 220, 70, 23);

        jLabel116.setText(":");
        jLabel116.setName("jLabel116"); // NOI18N
        FormInput.add(jLabel116);
        jLabel116.setBounds(0, 250, 256, 23);

        jLabel117.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel117.setText("Lain-lain");
        jLabel117.setName("jLabel117"); // NOI18N
        FormInput.add(jLabel117);
        jLabel117.setBounds(99, 250, 151, 23);

        DiagnosisLainnya.setFocusTraversalPolicyProvider(true);
        DiagnosisLainnya.setName("DiagnosisLainnya"); // NOI18N
        DiagnosisLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosisLainnya);
        DiagnosisLainnya.setBounds(260, 250, 594, 23);

        jLabel118.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel118.setText("Onset & Perjalanan Keluhan");
        jLabel118.setName("jLabel118"); // NOI18N
        FormInput.add(jLabel118);
        jLabel118.setBounds(44, 280, 150, 23);

        jLabel119.setText(":");
        jLabel119.setName("jLabel119"); // NOI18N
        FormInput.add(jLabel119);
        jLabel119.setBounds(0, 280, 196, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        OnsetKeluhan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        OnsetKeluhan.setColumns(20);
        OnsetKeluhan.setRows(5);
        OnsetKeluhan.setName("OnsetKeluhan"); // NOI18N
        OnsetKeluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                OnsetKeluhanKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(OnsetKeluhan);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(200, 280, 654, 43);

        jLabel120.setText(":");
        jLabel120.setName("jLabel120"); // NOI18N
        FormInput.add(jLabel120);
        jLabel120.setBounds(0, 330, 196, 23);

        jLabel121.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel121.setText("Tanggal Kejadian Stroke");
        jLabel121.setName("jLabel121"); // NOI18N
        FormInput.add(jLabel121);
        jLabel121.setBounds(44, 330, 146, 23);

        TanggalKejadianStroke.setFocusTraversalPolicyProvider(true);
        TanggalKejadianStroke.setName("TanggalKejadianStroke"); // NOI18N
        TanggalKejadianStroke.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKejadianStrokeKeyPressed(evt);
            }
        });
        FormInput.add(TanggalKejadianStroke);
        TanggalKejadianStroke.setBounds(200, 330, 130, 23);

        jLabel122.setText("Fase Stroke :");
        jLabel122.setName("jLabel122"); // NOI18N
        FormInput.add(jLabel122);
        jLabel122.setBounds(334, 330, 86, 23);

        FaseStroke.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Akut", "Subakut", "Fase Pemulihan", "Sekuele/Kronis" }));
        FaseStroke.setName("FaseStroke"); // NOI18N
        FaseStroke.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaseStrokeKeyPressed(evt);
            }
        });
        FormInput.add(FaseStroke);
        FaseStroke.setBounds(424, 330, 130, 23);

        jLabel123.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel123.setText("Keluhan Kognitif :");
        jLabel123.setName("jLabel123"); // NOI18N
        FormInput.add(jLabel123);
        jLabel123.setBounds(44, 360, 400, 23);

        jLabel124.setText(":");
        jLabel124.setName("jLabel124"); // NOI18N
        FormInput.add(jLabel124);
        jLabel124.setBounds(0, 380, 256, 23);

        jLabel125.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel125.setText("Lupa");
        jLabel125.setName("jLabel125"); // NOI18N
        FormInput.add(jLabel125);
        jLabel125.setBounds(99, 380, 151, 23);

        KeluhanLupa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KeluhanLupa.setName("KeluhanLupa"); // NOI18N
        KeluhanLupa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanLupaKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanLupa);
        KeluhanLupa.setBounds(260, 380, 70, 23);

        jLabel126.setText("Sulit Perhatian :");
        jLabel126.setName("jLabel126"); // NOI18N
        FormInput.add(jLabel126);
        jLabel126.setBounds(334, 380, 182, 23);

        KeluhanSulitPerhatian.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KeluhanSulitPerhatian.setName("KeluhanSulitPerhatian"); // NOI18N
        KeluhanSulitPerhatian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanSulitPerhatianKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanSulitPerhatian);
        KeluhanSulitPerhatian.setBounds(520, 380, 70, 23);

        jLabel127.setText("Bingung/Orientasi :");
        jLabel127.setName("jLabel127"); // NOI18N
        FormInput.add(jLabel127);
        jLabel127.setBounds(594, 380, 186, 23);

        KeluhanBingungOrientasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KeluhanBingungOrientasi.setName("KeluhanBingungOrientasi"); // NOI18N
        KeluhanBingungOrientasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanBingungOrientasiKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanBingungOrientasi);
        KeluhanBingungOrientasi.setBounds(784, 380, 70, 23);

        jLabel128.setText(":");
        jLabel128.setName("jLabel128"); // NOI18N
        FormInput.add(jLabel128);
        jLabel128.setBounds(0, 410, 256, 23);

        jLabel129.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel129.setText("Sulit Bicara");
        jLabel129.setName("jLabel129"); // NOI18N
        FormInput.add(jLabel129);
        jLabel129.setBounds(99, 410, 151, 23);

        KeluhanSulitBicara.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KeluhanSulitBicara.setName("KeluhanSulitBicara"); // NOI18N
        KeluhanSulitBicara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanSulitBicaraKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanSulitBicara);
        KeluhanSulitBicara.setBounds(260, 410, 70, 23);

        jLabel130.setText("Perubahan Perilaku :");
        jLabel130.setName("jLabel130"); // NOI18N
        FormInput.add(jLabel130);
        jLabel130.setBounds(334, 410, 182, 23);

        KeluhanPerubahanPerilaku.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        KeluhanPerubahanPerilaku.setName("KeluhanPerubahanPerilaku"); // NOI18N
        KeluhanPerubahanPerilaku.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanPerubahanPerilakuKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanPerubahanPerilaku);
        KeluhanPerubahanPerilaku.setBounds(520, 410, 70, 23);

        jLabel131.setText("Lain-lain :");
        jLabel131.setName("jLabel131"); // NOI18N
        FormInput.add(jLabel131);
        jLabel131.setBounds(594, 410, 56, 23);

        KeluhanLainnya.setFocusTraversalPolicyProvider(true);
        KeluhanLainnya.setName("KeluhanLainnya"); // NOI18N
        KeluhanLainnya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanLainnyaKeyPressed(evt);
            }
        });
        FormInput.add(KeluhanLainnya);
        KeluhanLainnya.setBounds(654, 410, 200, 23);

        jLabel132.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel132.setText("Faktor Yang Memengaruhi :");
        jLabel132.setName("jLabel132"); // NOI18N
        FormInput.add(jLabel132);
        jLabel132.setBounds(44, 440, 400, 23);

        jLabel133.setText(":");
        jLabel133.setName("jLabel133"); // NOI18N
        FormInput.add(jLabel133);
        jLabel133.setBounds(0, 460, 256, 23);

        jLabel134.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel134.setText("Nyeri");
        jLabel134.setName("jLabel134"); // NOI18N
        FormInput.add(jLabel134);
        jLabel134.setBounds(99, 460, 151, 23);

        FaktorNyeri.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        FaktorNyeri.setName("FaktorNyeri"); // NOI18N
        FaktorNyeri.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaktorNyeriKeyPressed(evt);
            }
        });
        FormInput.add(FaktorNyeri);
        FaktorNyeri.setBounds(260, 460, 70, 23);

        jLabel135.setText("Lelah/Mengantuk :");
        jLabel135.setName("jLabel135"); // NOI18N
        FormInput.add(jLabel135);
        jLabel135.setBounds(334, 460, 182, 23);

        FaktorLelahMengantuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        FaktorLelahMengantuk.setName("FaktorLelahMengantuk"); // NOI18N
        FaktorLelahMengantuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaktorLelahMengantukKeyPressed(evt);
            }
        });
        FormInput.add(FaktorLelahMengantuk);
        FaktorLelahMengantuk.setBounds(520, 460, 70, 23);

        jLabel136.setText("Delirium Akut :");
        jLabel136.setName("jLabel136"); // NOI18N
        FormInput.add(jLabel136);
        jLabel136.setBounds(594, 460, 186, 23);

        FaktorDeliriumAkut.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        FaktorDeliriumAkut.setName("FaktorDeliriumAkut"); // NOI18N
        FaktorDeliriumAkut.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaktorDeliriumAkutKeyPressed(evt);
            }
        });
        FormInput.add(FaktorDeliriumAkut);
        FaktorDeliriumAkut.setBounds(784, 460, 70, 23);

        jLabel137.setText(":");
        jLabel137.setName("jLabel137"); // NOI18N
        FormInput.add(jLabel137);
        jLabel137.setBounds(0, 490, 256, 23);

        jLabel138.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel138.setText("Gangguan Tidur");
        jLabel138.setName("jLabel138"); // NOI18N
        FormInput.add(jLabel138);
        jLabel138.setBounds(99, 490, 151, 23);

        FaktorGangguanTidur.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        FaktorGangguanTidur.setName("FaktorGangguanTidur"); // NOI18N
        FaktorGangguanTidur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaktorGangguanTidurKeyPressed(evt);
            }
        });
        FormInput.add(FaktorGangguanTidur);
        FaktorGangguanTidur.setBounds(260, 490, 70, 23);

        jLabel139.setText("Depresi/Cemas :");
        jLabel139.setName("jLabel139"); // NOI18N
        FormInput.add(jLabel139);
        jLabel139.setBounds(334, 490, 182, 23);

        FaktorDepresiCemas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        FaktorDepresiCemas.setName("FaktorDepresiCemas"); // NOI18N
        FaktorDepresiCemas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaktorDepresiCemasKeyPressed(evt);
            }
        });
        FormInput.add(FaktorDepresiCemas);
        FaktorDepresiCemas.setBounds(520, 490, 70, 23);

        jLabel140.setText("Obat Sedatif :");
        jLabel140.setName("jLabel140"); // NOI18N
        FormInput.add(jLabel140);
        jLabel140.setBounds(594, 490, 186, 23);

        FaktorObatSedatif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        FaktorObatSedatif.setName("FaktorObatSedatif"); // NOI18N
        FaktorObatSedatif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FaktorObatSedatifKeyPressed(evt);
            }
        });
        FormInput.add(FaktorObatSedatif);
        FaktorObatSedatif.setBounds(784, 490, 70, 23);

        jLabel141.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel141.setText("Hambatan Pemeriksaan :");
        jLabel141.setName("jLabel141"); // NOI18N
        FormInput.add(jLabel141);
        jLabel141.setBounds(44, 520, 400, 23);

        jLabel142.setText(":");
        jLabel142.setName("jLabel142"); // NOI18N
        FormInput.add(jLabel142);
        jLabel142.setBounds(0, 540, 256, 23);

        jLabel143.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel143.setText("Afasia");
        jLabel143.setName("jLabel143"); // NOI18N
        FormInput.add(jLabel143);
        jLabel143.setBounds(99, 540, 151, 23);

        HambatanAfasia.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanAfasia.setName("HambatanAfasia"); // NOI18N
        HambatanAfasia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanAfasiaKeyPressed(evt);
            }
        });
        FormInput.add(HambatanAfasia);
        HambatanAfasia.setBounds(260, 540, 70, 23);

        jLabel144.setText("Disartria :");
        jLabel144.setName("jLabel144"); // NOI18N
        FormInput.add(jLabel144);
        jLabel144.setBounds(334, 540, 182, 23);

        HambatanDisartria.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanDisartria.setName("HambatanDisartria"); // NOI18N
        HambatanDisartria.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanDisartriaKeyPressed(evt);
            }
        });
        FormInput.add(HambatanDisartria);
        HambatanDisartria.setBounds(520, 540, 70, 23);

        jLabel145.setText("Hemiparesis/Kelemahan Tangan :");
        jLabel145.setName("jLabel145"); // NOI18N
        FormInput.add(jLabel145);
        jLabel145.setBounds(594, 540, 186, 23);

        HambatanHemiparesis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanHemiparesis.setName("HambatanHemiparesis"); // NOI18N
        HambatanHemiparesis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanHemiparesisKeyPressed(evt);
            }
        });
        FormInput.add(HambatanHemiparesis);
        HambatanHemiparesis.setBounds(784, 540, 70, 23);

        jLabel146.setText(":");
        jLabel146.setName("jLabel146"); // NOI18N
        FormInput.add(jLabel146);
        jLabel146.setBounds(0, 570, 516, 23);

        jLabel147.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel147.setText("Gangguan Penglihatan/Pendengaran");
        jLabel147.setName("jLabel147"); // NOI18N
        FormInput.add(jLabel147);
        jLabel147.setBounds(99, 570, 411, 23);

        HambatanPenglihatanPendengaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        HambatanPenglihatanPendengaran.setName("HambatanPenglihatanPendengaran"); // NOI18N
        HambatanPenglihatanPendengaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HambatanPenglihatanPendengaranKeyPressed(evt);
            }
        });
        FormInput.add(HambatanPenglihatanPendengaran);
        HambatanPenglihatanPendengaran.setBounds(520, 570, 70, 23);

        jLabel148.setText(":");
        jLabel148.setName("jLabel148"); // NOI18N
        FormInput.add(jLabel148);
        jLabel148.setBounds(0, 600, 196, 23);

        jLabel149.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel149.setText("Catatan Kondisi");
        jLabel149.setName("jLabel149"); // NOI18N
        FormInput.add(jLabel149);
        jLabel149.setBounds(44, 600, 146, 23);

        CatatanKondisi.setFocusTraversalPolicyProvider(true);
        CatatanKondisi.setName("CatatanKondisi"); // NOI18N
        CatatanKondisi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanKondisiKeyPressed(evt);
            }
        });
        FormInput.add(CatatanKondisi);
        CatatanKondisi.setBounds(200, 600, 654, 23);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 630, 880, 1);

        jLabel150.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel150.setText("III. OBSERVASI KLINIS SEBELUM TES");
        jLabel150.setName("jLabel150"); // NOI18N
        FormInput.add(jLabel150);
        jLabel150.setBounds(10, 630, 380, 23);

        jLabel151.setText(":");
        jLabel151.setName("jLabel151"); // NOI18N
        FormInput.add(jLabel151);
        jLabel151.setBounds(0, 650, 196, 23);

        jLabel152.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel152.setText("Kesadaran");
        jLabel152.setName("jLabel152"); // NOI18N
        FormInput.add(jLabel152);
        jLabel152.setBounds(44, 650, 146, 23);

        Kesadaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Compos Mentis", "Mengantuk", "Fluktuatif", "Lainnya" }));
        Kesadaran.setName("Kesadaran"); // NOI18N
        Kesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesadaranKeyPressed(evt);
            }
        });
        FormInput.add(Kesadaran);
        Kesadaran.setBounds(200, 650, 120, 23);

        KetKesadaran.setFocusTraversalPolicyProvider(true);
        KetKesadaran.setName("KetKesadaran"); // NOI18N
        KetKesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKesadaranKeyPressed(evt);
            }
        });
        FormInput.add(KetKesadaran);
        KetKesadaran.setBounds(324, 650, 180, 23);

        jLabel153.setText("Kooperatif :");
        jLabel153.setName("jLabel153"); // NOI18N
        FormInput.add(jLabel153);
        jLabel153.setBounds(508, 650, 78, 23);

        Kooperatif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Baik", "Cukup", "Kurang" }));
        Kooperatif.setName("Kooperatif"); // NOI18N
        Kooperatif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KooperatifKeyPressed(evt);
            }
        });
        FormInput.add(Kooperatif);
        Kooperatif.setBounds(590, 650, 70, 23);

        jLabel154.setText("Kontak :");
        jLabel154.setName("jLabel154"); // NOI18N
        FormInput.add(jLabel154);
        jLabel154.setBounds(664, 650, 116, 23);

        Kontak.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Baik", "Kurang" }));
        Kontak.setName("Kontak"); // NOI18N
        Kontak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KontakKeyPressed(evt);
            }
        });
        FormInput.add(Kontak);
        Kontak.setBounds(784, 650, 70, 23);

        jLabel155.setText(":");
        jLabel155.setName("jLabel155"); // NOI18N
        FormInput.add(jLabel155);
        jLabel155.setBounds(0, 680, 196, 23);

        jLabel156.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel156.setText("Komunikasi");
        jLabel156.setName("jLabel156"); // NOI18N
        FormInput.add(jLabel156);
        jLabel156.setBounds(44, 680, 146, 23);

        Komunikasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Lancar", "Afasia Ekspresif", "Afasia Reseptif", "Disartria", "Lainnya" }));
        Komunikasi.setName("Komunikasi"); // NOI18N
        Komunikasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KomunikasiKeyPressed(evt);
            }
        });
        FormInput.add(Komunikasi);
        Komunikasi.setBounds(200, 680, 120, 23);

        KetKomunikasi.setFocusTraversalPolicyProvider(true);
        KetKomunikasi.setName("KetKomunikasi"); // NOI18N
        KetKomunikasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKomunikasiKeyPressed(evt);
            }
        });
        FormInput.add(KetKomunikasi);
        KetKomunikasi.setBounds(324, 680, 180, 23);

        jLabel157.setText("Sensorik/Motorik :");
        jLabel157.setName("jLabel157"); // NOI18N
        FormInput.add(jLabel157);
        jLabel157.setBounds(508, 680, 108, 23);

        SensorikMotorik.setFocusTraversalPolicyProvider(true);
        SensorikMotorik.setName("SensorikMotorik"); // NOI18N
        SensorikMotorik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SensorikMotorikKeyPressed(evt);
            }
        });
        FormInput.add(SensorikMotorik);
        SensorikMotorik.setBounds(620, 680, 234, 23);

        jLabel158.setText(":");
        jLabel158.setName("jLabel158"); // NOI18N
        FormInput.add(jLabel158);
        jLabel158.setBounds(0, 710, 196, 23);

        jLabel159.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel159.setText("Keputusan Melakukan Tes");
        jLabel159.setName("jLabel159"); // NOI18N
        FormInput.add(jLabel159);
        jLabel159.setBounds(44, 710, 146, 23);

        KeputusanTes.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Dapat Dilakukan Lengkap", "Dilakukan Dengan Keterbatasan", "Ditunda/Tidak Dapat Dinilai" }));
        KeputusanTes.setName("KeputusanTes"); // NOI18N
        KeputusanTes.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                KeputusanTesItemStateChanged(evt);
            }
        });
        KeputusanTes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeputusanTesKeyPressed(evt);
            }
        });
        FormInput.add(KeputusanTes);
        KeputusanTes.setBounds(200, 710, 210, 23);

        jLabel160.setText("Alasan :");
        jLabel160.setName("jLabel160"); // NOI18N
        FormInput.add(jLabel160);
        jLabel160.setBounds(414, 710, 46, 23);

        AlasanKeputusanTes.setFocusTraversalPolicyProvider(true);
        AlasanKeputusanTes.setName("AlasanKeputusanTes"); // NOI18N
        AlasanKeputusanTes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlasanKeputusanTesKeyPressed(evt);
            }
        });
        FormInput.add(AlasanKeputusanTes);
        AlasanKeputusanTes.setBounds(464, 710, 390, 23);

        jSeparator4.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator4.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator4.setName("jSeparator4"); // NOI18N
        FormInput.add(jSeparator4);
        jSeparator4.setBounds(0, 740, 880, 1);

        jLabel161.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel161.setText("IV. SKOR PER DOMAIN MoCA-INA");
        jLabel161.setName("jLabel161"); // NOI18N
        FormInput.add(jLabel161);
        jLabel161.setBounds(10, 740, 380, 23);

        jLabel162.setText(":");
        jLabel162.setName("jLabel162"); // NOI18N
        FormInput.add(jLabel162);
        jLabel162.setBounds(0, 760, 196, 23);

        jLabel163.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel163.setText("Visuospasial/Eksekutif");
        jLabel163.setName("jLabel163"); // NOI18N
        FormInput.add(jLabel163);
        jLabel163.setBounds(44, 760, 146, 23);

        SkorVisuospasial.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4", "5" }));
        SkorVisuospasial.setName("SkorVisuospasial"); // NOI18N
        SkorVisuospasial.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkorVisuospasialItemStateChanged(evt);
            }
        });
        SkorVisuospasial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorVisuospasialKeyPressed(evt);
            }
        });
        FormInput.add(SkorVisuospasial);
        SkorVisuospasial.setBounds(200, 760, 50, 23);

        jLabel164.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel164.setText("/ 5");
        jLabel164.setName("jLabel164"); // NOI18N
        FormInput.add(jLabel164);
        jLabel164.setBounds(254, 760, 30, 23);

        jLabel165.setText("Catatan/Kesalahan :");
        jLabel165.setName("jLabel165"); // NOI18N
        FormInput.add(jLabel165);
        jLabel165.setBounds(288, 760, 112, 23);

        CatatanVisuospasial.setFocusTraversalPolicyProvider(true);
        CatatanVisuospasial.setName("CatatanVisuospasial"); // NOI18N
        CatatanVisuospasial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanVisuospasialKeyPressed(evt);
            }
        });
        FormInput.add(CatatanVisuospasial);
        CatatanVisuospasial.setBounds(404, 760, 450, 23);

        jLabel166.setText(":");
        jLabel166.setName("jLabel166"); // NOI18N
        FormInput.add(jLabel166);
        jLabel166.setBounds(0, 790, 196, 23);

        jLabel167.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel167.setText("Penamaan");
        jLabel167.setName("jLabel167"); // NOI18N
        FormInput.add(jLabel167);
        jLabel167.setBounds(44, 790, 146, 23);

        SkorPenamaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3" }));
        SkorPenamaan.setName("SkorPenamaan"); // NOI18N
        SkorPenamaan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkorPenamaanItemStateChanged(evt);
            }
        });
        SkorPenamaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorPenamaanKeyPressed(evt);
            }
        });
        FormInput.add(SkorPenamaan);
        SkorPenamaan.setBounds(200, 790, 50, 23);

        jLabel168.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel168.setText("/ 3");
        jLabel168.setName("jLabel168"); // NOI18N
        FormInput.add(jLabel168);
        jLabel168.setBounds(254, 790, 30, 23);

        jLabel169.setText("Catatan/Kesalahan :");
        jLabel169.setName("jLabel169"); // NOI18N
        FormInput.add(jLabel169);
        jLabel169.setBounds(288, 790, 112, 23);

        CatatanPenamaan.setFocusTraversalPolicyProvider(true);
        CatatanPenamaan.setName("CatatanPenamaan"); // NOI18N
        CatatanPenamaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanPenamaanKeyPressed(evt);
            }
        });
        FormInput.add(CatatanPenamaan);
        CatatanPenamaan.setBounds(404, 790, 450, 23);

        jLabel170.setText(":");
        jLabel170.setName("jLabel170"); // NOI18N
        FormInput.add(jLabel170);
        jLabel170.setBounds(0, 820, 196, 23);

        jLabel171.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel171.setText("Atensi");
        jLabel171.setName("jLabel171"); // NOI18N
        FormInput.add(jLabel171);
        jLabel171.setBounds(44, 820, 146, 23);

        SkorAtensi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4", "5", "6" }));
        SkorAtensi.setName("SkorAtensi"); // NOI18N
        SkorAtensi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkorAtensiItemStateChanged(evt);
            }
        });
        SkorAtensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorAtensiKeyPressed(evt);
            }
        });
        FormInput.add(SkorAtensi);
        SkorAtensi.setBounds(200, 820, 50, 23);

        jLabel172.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel172.setText("/ 6");
        jLabel172.setName("jLabel172"); // NOI18N
        FormInput.add(jLabel172);
        jLabel172.setBounds(254, 820, 30, 23);

        jLabel173.setText("Catatan/Kesalahan :");
        jLabel173.setName("jLabel173"); // NOI18N
        FormInput.add(jLabel173);
        jLabel173.setBounds(288, 820, 112, 23);

        CatatanAtensi.setFocusTraversalPolicyProvider(true);
        CatatanAtensi.setName("CatatanAtensi"); // NOI18N
        CatatanAtensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanAtensiKeyPressed(evt);
            }
        });
        FormInput.add(CatatanAtensi);
        CatatanAtensi.setBounds(404, 820, 450, 23);

        jLabel174.setText(":");
        jLabel174.setName("jLabel174"); // NOI18N
        FormInput.add(jLabel174);
        jLabel174.setBounds(0, 850, 196, 23);

        jLabel175.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel175.setText("Bahasa");
        jLabel175.setName("jLabel175"); // NOI18N
        FormInput.add(jLabel175);
        jLabel175.setBounds(44, 850, 146, 23);

        SkorBahasa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3" }));
        SkorBahasa.setName("SkorBahasa"); // NOI18N
        SkorBahasa.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkorBahasaItemStateChanged(evt);
            }
        });
        SkorBahasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorBahasaKeyPressed(evt);
            }
        });
        FormInput.add(SkorBahasa);
        SkorBahasa.setBounds(200, 850, 50, 23);

        jLabel176.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel176.setText("/ 3");
        jLabel176.setName("jLabel176"); // NOI18N
        FormInput.add(jLabel176);
        jLabel176.setBounds(254, 850, 30, 23);

        jLabel177.setText("Catatan/Kesalahan :");
        jLabel177.setName("jLabel177"); // NOI18N
        FormInput.add(jLabel177);
        jLabel177.setBounds(288, 850, 112, 23);

        CatatanBahasa.setFocusTraversalPolicyProvider(true);
        CatatanBahasa.setName("CatatanBahasa"); // NOI18N
        CatatanBahasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanBahasaKeyPressed(evt);
            }
        });
        FormInput.add(CatatanBahasa);
        CatatanBahasa.setBounds(404, 850, 450, 23);

        jLabel178.setText(":");
        jLabel178.setName("jLabel178"); // NOI18N
        FormInput.add(jLabel178);
        jLabel178.setBounds(0, 880, 196, 23);

        jLabel179.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel179.setText("Abstraksi");
        jLabel179.setName("jLabel179"); // NOI18N
        FormInput.add(jLabel179);
        jLabel179.setBounds(44, 880, 146, 23);

        SkorAbstraksi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2" }));
        SkorAbstraksi.setName("SkorAbstraksi"); // NOI18N
        SkorAbstraksi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkorAbstraksiItemStateChanged(evt);
            }
        });
        SkorAbstraksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorAbstraksiKeyPressed(evt);
            }
        });
        FormInput.add(SkorAbstraksi);
        SkorAbstraksi.setBounds(200, 880, 50, 23);

        jLabel180.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel180.setText("/ 2");
        jLabel180.setName("jLabel180"); // NOI18N
        FormInput.add(jLabel180);
        jLabel180.setBounds(254, 880, 30, 23);

        jLabel181.setText("Catatan/Kesalahan :");
        jLabel181.setName("jLabel181"); // NOI18N
        FormInput.add(jLabel181);
        jLabel181.setBounds(288, 880, 112, 23);

        CatatanAbstraksi.setFocusTraversalPolicyProvider(true);
        CatatanAbstraksi.setName("CatatanAbstraksi"); // NOI18N
        CatatanAbstraksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanAbstraksiKeyPressed(evt);
            }
        });
        FormInput.add(CatatanAbstraksi);
        CatatanAbstraksi.setBounds(404, 880, 450, 23);

        jLabel182.setText(":");
        jLabel182.setName("jLabel182"); // NOI18N
        FormInput.add(jLabel182);
        jLabel182.setBounds(0, 910, 196, 23);

        jLabel183.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel183.setText("Memori Tertunda");
        jLabel183.setName("jLabel183"); // NOI18N
        FormInput.add(jLabel183);
        jLabel183.setBounds(44, 910, 146, 23);

        SkorMemoriTertunda.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4", "5" }));
        SkorMemoriTertunda.setName("SkorMemoriTertunda"); // NOI18N
        SkorMemoriTertunda.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkorMemoriTertundaItemStateChanged(evt);
            }
        });
        SkorMemoriTertunda.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorMemoriTertundaKeyPressed(evt);
            }
        });
        FormInput.add(SkorMemoriTertunda);
        SkorMemoriTertunda.setBounds(200, 910, 50, 23);

        jLabel184.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel184.setText("/ 5");
        jLabel184.setName("jLabel184"); // NOI18N
        FormInput.add(jLabel184);
        jLabel184.setBounds(254, 910, 30, 23);

        jLabel185.setText("Catatan/Kesalahan :");
        jLabel185.setName("jLabel185"); // NOI18N
        FormInput.add(jLabel185);
        jLabel185.setBounds(288, 910, 112, 23);

        CatatanMemoriTertunda.setFocusTraversalPolicyProvider(true);
        CatatanMemoriTertunda.setName("CatatanMemoriTertunda"); // NOI18N
        CatatanMemoriTertunda.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanMemoriTertundaKeyPressed(evt);
            }
        });
        FormInput.add(CatatanMemoriTertunda);
        CatatanMemoriTertunda.setBounds(404, 910, 450, 23);

        jLabel186.setText(":");
        jLabel186.setName("jLabel186"); // NOI18N
        FormInput.add(jLabel186);
        jLabel186.setBounds(0, 940, 196, 23);

        jLabel187.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel187.setText("Orientasi");
        jLabel187.setName("jLabel187"); // NOI18N
        FormInput.add(jLabel187);
        jLabel187.setBounds(44, 940, 146, 23);

        SkorOrientasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1", "2", "3", "4", "5", "6" }));
        SkorOrientasi.setName("SkorOrientasi"); // NOI18N
        SkorOrientasi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                SkorOrientasiItemStateChanged(evt);
            }
        });
        SkorOrientasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SkorOrientasiKeyPressed(evt);
            }
        });
        FormInput.add(SkorOrientasi);
        SkorOrientasi.setBounds(200, 940, 50, 23);

        jLabel188.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel188.setText("/ 6");
        jLabel188.setName("jLabel188"); // NOI18N
        FormInput.add(jLabel188);
        jLabel188.setBounds(254, 940, 30, 23);

        jLabel189.setText("Catatan/Kesalahan :");
        jLabel189.setName("jLabel189"); // NOI18N
        FormInput.add(jLabel189);
        jLabel189.setBounds(288, 940, 112, 23);

        CatatanOrientasi.setFocusTraversalPolicyProvider(true);
        CatatanOrientasi.setName("CatatanOrientasi"); // NOI18N
        CatatanOrientasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanOrientasiKeyPressed(evt);
            }
        });
        FormInput.add(CatatanOrientasi);
        CatatanOrientasi.setBounds(404, 940, 450, 23);

        jLabel190.setText(":");
        jLabel190.setName("jLabel190"); // NOI18N
        FormInput.add(jLabel190);
        jLabel190.setBounds(0, 970, 196, 23);

        jLabel191.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel191.setText("Total Skor Mentah");
        jLabel191.setName("jLabel191"); // NOI18N
        FormInput.add(jLabel191);
        jLabel191.setBounds(44, 970, 146, 23);

        TotalSkor.setEditable(false);
        TotalSkor.setHighlighter(null);
        TotalSkor.setName("TotalSkor"); // NOI18N
        FormInput.add(TotalSkor);
        TotalSkor.setBounds(200, 970, 50, 23);

        jLabel192.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel192.setText("/ 30");
        jLabel192.setName("jLabel192"); // NOI18N
        FormInput.add(jLabel192);
        jLabel192.setBounds(254, 970, 30, 23);

        jSeparator5.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator5.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator5.setName("jSeparator5"); // NOI18N
        FormInput.add(jSeparator5);
        jSeparator5.setBounds(0, 1000, 880, 1);

        jLabel193.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel193.setText("V. PENYESUAIAN SKOR DAN HASIL");
        jLabel193.setName("jLabel193"); // NOI18N
        FormInput.add(jLabel193);
        jLabel193.setBounds(10, 1000, 380, 23);

        jLabel194.setText(":");
        jLabel194.setName("jLabel194"); // NOI18N
        FormInput.add(jLabel194);
        jLabel194.setBounds(0, 1020, 196, 23);

        jLabel195.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel195.setText("Tambahan Pendidikan");
        jLabel195.setName("jLabel195"); // NOI18N
        FormInput.add(jLabel195);
        jLabel195.setBounds(44, 1020, 146, 23);

        TambahanPendidikan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0", "1" }));
        TambahanPendidikan.setName("TambahanPendidikan"); // NOI18N
        TambahanPendidikan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                TambahanPendidikanItemStateChanged(evt);
            }
        });
        TambahanPendidikan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TambahanPendidikanKeyPressed(evt);
            }
        });
        FormInput.add(TambahanPendidikan);
        TambahanPendidikan.setBounds(200, 1020, 50, 23);

        jLabel196.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel196.setText("Poin");
        jLabel196.setName("jLabel196"); // NOI18N
        FormInput.add(jLabel196);
        jLabel196.setBounds(254, 1020, 30, 23);

        jLabel197.setText("Skor Akhir :");
        jLabel197.setName("jLabel197"); // NOI18N
        FormInput.add(jLabel197);
        jLabel197.setBounds(288, 1020, 112, 23);

        SkorAkhir.setEditable(false);
        SkorAkhir.setHighlighter(null);
        SkorAkhir.setName("SkorAkhir"); // NOI18N
        FormInput.add(SkorAkhir);
        SkorAkhir.setBounds(404, 1020, 50, 23);

        jLabel198.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel198.setText("/ 30");
        jLabel198.setName("jLabel198"); // NOI18N
        FormInput.add(jLabel198);
        jLabel198.setBounds(458, 1020, 30, 23);

        jLabel199.setText("Cut-off :");
        jLabel199.setName("jLabel199"); // NOI18N
        FormInput.add(jLabel199);
        jLabel199.setBounds(492, 1020, 64, 23);

        CutOff.setFocusTraversalPolicyProvider(true);
        CutOff.setName("CutOff"); // NOI18N
        CutOff.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CutOffKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                CutOffKeyReleased(evt);
            }
        });
        FormInput.add(CutOff);
        CutOff.setBounds(560, 1020, 40, 23);

        jLabel200.setText("Hasil Skrining :");
        jLabel200.setName("jLabel200"); // NOI18N
        FormInput.add(jLabel200);
        jLabel200.setBounds(604, 1020, 86, 23);

        HasilSkrining.setEditable(false);
        HasilSkrining.setHighlighter(null);
        HasilSkrining.setName("HasilSkrining"); // NOI18N
        FormInput.add(HasilSkrining);
        HasilSkrining.setBounds(694, 1020, 160, 23);

        jLabel201.setText(":");
        jLabel201.setName("jLabel201"); // NOI18N
        FormInput.add(jLabel201);
        jLabel201.setBounds(0, 1050, 196, 23);

        jLabel202.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel202.setText("Acuan Cut-off");
        jLabel202.setName("jLabel202"); // NOI18N
        FormInput.add(jLabel202);
        jLabel202.setBounds(44, 1050, 146, 23);

        AcuanCutOff.setFocusTraversalPolicyProvider(true);
        AcuanCutOff.setName("AcuanCutOff"); // NOI18N
        AcuanCutOff.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AcuanCutOffKeyPressed(evt);
            }
        });
        FormInput.add(AcuanCutOff);
        AcuanCutOff.setBounds(200, 1050, 654, 23);

        jSeparator6.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator6.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator6.setName("jSeparator6"); // NOI18N
        FormInput.add(jSeparator6);
        jSeparator6.setBounds(0, 1080, 880, 1);

        jLabel203.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel203.setText("VI. INTERPRETASI KLINIS");
        jLabel203.setName("jLabel203"); // NOI18N
        FormInput.add(jLabel203);
        jLabel203.setBounds(10, 1080, 380, 23);

        jLabel204.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel204.setText("Ranah Yang Tampak Terganggu :");
        jLabel204.setName("jLabel204"); // NOI18N
        FormInput.add(jLabel204);
        jLabel204.setBounds(44, 1100, 400, 23);

        jLabel205.setText(":");
        jLabel205.setName("jLabel205"); // NOI18N
        FormInput.add(jLabel205);
        jLabel205.setBounds(0, 1120, 256, 23);

        jLabel206.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel206.setText("Memori");
        jLabel206.setName("jLabel206"); // NOI18N
        FormInput.add(jLabel206);
        jLabel206.setBounds(99, 1120, 151, 23);

        RanahMemori.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RanahMemori.setName("RanahMemori"); // NOI18N
        RanahMemori.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RanahMemoriKeyPressed(evt);
            }
        });
        FormInput.add(RanahMemori);
        RanahMemori.setBounds(260, 1120, 70, 23);

        jLabel207.setText("Atensi :");
        jLabel207.setName("jLabel207"); // NOI18N
        FormInput.add(jLabel207);
        jLabel207.setBounds(334, 1120, 182, 23);

        RanahAtensi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RanahAtensi.setName("RanahAtensi"); // NOI18N
        RanahAtensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RanahAtensiKeyPressed(evt);
            }
        });
        FormInput.add(RanahAtensi);
        RanahAtensi.setBounds(520, 1120, 70, 23);

        jLabel208.setText("Eksekutif :");
        jLabel208.setName("jLabel208"); // NOI18N
        FormInput.add(jLabel208);
        jLabel208.setBounds(594, 1120, 186, 23);

        RanahEksekutif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RanahEksekutif.setName("RanahEksekutif"); // NOI18N
        RanahEksekutif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RanahEksekutifKeyPressed(evt);
            }
        });
        FormInput.add(RanahEksekutif);
        RanahEksekutif.setBounds(784, 1120, 70, 23);

        jLabel209.setText(":");
        jLabel209.setName("jLabel209"); // NOI18N
        FormInput.add(jLabel209);
        jLabel209.setBounds(0, 1150, 256, 23);

        jLabel210.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel210.setText("Visuospasial");
        jLabel210.setName("jLabel210"); // NOI18N
        FormInput.add(jLabel210);
        jLabel210.setBounds(99, 1150, 151, 23);

        RanahVisuospasial.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RanahVisuospasial.setName("RanahVisuospasial"); // NOI18N
        RanahVisuospasial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RanahVisuospasialKeyPressed(evt);
            }
        });
        FormInput.add(RanahVisuospasial);
        RanahVisuospasial.setBounds(260, 1150, 70, 23);

        jLabel211.setText("Bahasa :");
        jLabel211.setName("jLabel211"); // NOI18N
        FormInput.add(jLabel211);
        jLabel211.setBounds(334, 1150, 182, 23);

        RanahBahasa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RanahBahasa.setName("RanahBahasa"); // NOI18N
        RanahBahasa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RanahBahasaKeyPressed(evt);
            }
        });
        FormInput.add(RanahBahasa);
        RanahBahasa.setBounds(520, 1150, 70, 23);

        jLabel212.setText("Orientasi :");
        jLabel212.setName("jLabel212"); // NOI18N
        FormInput.add(jLabel212);
        jLabel212.setBounds(594, 1150, 186, 23);

        RanahOrientasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RanahOrientasi.setName("RanahOrientasi"); // NOI18N
        RanahOrientasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RanahOrientasiKeyPressed(evt);
            }
        });
        FormInput.add(RanahOrientasi);
        RanahOrientasi.setBounds(784, 1150, 70, 23);

        jLabel213.setText(":");
        jLabel213.setName("jLabel213"); // NOI18N
        FormInput.add(jLabel213);
        jLabel213.setBounds(0, 1180, 256, 23);

        jLabel214.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel214.setText("Abstraksi");
        jLabel214.setName("jLabel214"); // NOI18N
        FormInput.add(jLabel214);
        jLabel214.setBounds(99, 1180, 151, 23);

        RanahAbstraksi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RanahAbstraksi.setName("RanahAbstraksi"); // NOI18N
        RanahAbstraksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RanahAbstraksiKeyPressed(evt);
            }
        });
        FormInput.add(RanahAbstraksi);
        RanahAbstraksi.setBounds(260, 1180, 70, 23);

        jLabel215.setText(":");
        jLabel215.setName("jLabel215"); // NOI18N
        FormInput.add(jLabel215);
        jLabel215.setBounds(0, 1210, 196, 23);

        jLabel216.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel216.setText("Dampak Aktivitas Harian");
        jLabel216.setName("jLabel216"); // NOI18N
        FormInput.add(jLabel216);
        jLabel216.setBounds(44, 1210, 146, 23);

        DampakAktivitas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak Tampak", "Ringan", "Sedang", "Berat" }));
        DampakAktivitas.setName("DampakAktivitas"); // NOI18N
        DampakAktivitas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DampakAktivitasKeyPressed(evt);
            }
        });
        FormInput.add(DampakAktivitas);
        DampakAktivitas.setBounds(200, 1210, 110, 23);

        jLabel217.setText("Contoh :");
        jLabel217.setName("jLabel217"); // NOI18N
        FormInput.add(jLabel217);
        jLabel217.setBounds(314, 1210, 106, 23);

        ContohDampak.setFocusTraversalPolicyProvider(true);
        ContohDampak.setName("ContohDampak"); // NOI18N
        ContohDampak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ContohDampakKeyPressed(evt);
            }
        });
        FormInput.add(ContohDampak);
        ContohDampak.setBounds(424, 1210, 430, 23);

        jLabel218.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel218.setText("Informasi Keluarga");
        jLabel218.setName("jLabel218"); // NOI18N
        FormInput.add(jLabel218);
        jLabel218.setBounds(44, 1240, 150, 23);

        jLabel219.setText(":");
        jLabel219.setName("jLabel219"); // NOI18N
        FormInput.add(jLabel219);
        jLabel219.setBounds(0, 1240, 196, 23);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane2.setName("scrollPane2"); // NOI18N

        InformasiKeluarga.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        InformasiKeluarga.setColumns(20);
        InformasiKeluarga.setRows(5);
        InformasiKeluarga.setName("InformasiKeluarga"); // NOI18N
        InformasiKeluarga.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InformasiKeluargaKeyPressed(evt);
            }
        });
        scrollPane2.setViewportView(InformasiKeluarga);

        FormInput.add(scrollPane2);
        scrollPane2.setBounds(200, 1240, 654, 43);

        jLabel220.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel220.setText("Interpretasi Pemeriksa");
        jLabel220.setName("jLabel220"); // NOI18N
        FormInput.add(jLabel220);
        jLabel220.setBounds(44, 1290, 150, 23);

        jLabel221.setText(":");
        jLabel221.setName("jLabel221"); // NOI18N
        FormInput.add(jLabel221);
        jLabel221.setBounds(0, 1290, 196, 23);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        InterpretasiPemeriksa.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        InterpretasiPemeriksa.setColumns(20);
        InterpretasiPemeriksa.setRows(5);
        InterpretasiPemeriksa.setName("InterpretasiPemeriksa"); // NOI18N
        InterpretasiPemeriksa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InterpretasiPemeriksaKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(InterpretasiPemeriksa);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(200, 1290, 654, 43);

        jSeparator7.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator7.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator7.setName("jSeparator7"); // NOI18N
        FormInput.add(jSeparator7);
        jSeparator7.setBounds(0, 1340, 880, 1);

        jLabel222.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel222.setText("VII. KESIMPULAN DAN RENCANA TINDAK LANJUT");
        jLabel222.setName("jLabel222"); // NOI18N
        FormInput.add(jLabel222);
        jLabel222.setBounds(10, 1340, 380, 23);

        jLabel223.setText(":");
        jLabel223.setName("jLabel223"); // NOI18N
        FormInput.add(jLabel223);
        jLabel223.setBounds(0, 1360, 196, 23);

        jLabel224.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel224.setText("Kesimpulan");
        jLabel224.setName("jLabel224"); // NOI18N
        FormInput.add(jLabel224);
        jLabel224.setBounds(44, 1360, 146, 23);

        Kesimpulan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Skrining Tidak Menunjukkan Penurunan Bermakna", "Terdapat Indikasi Gangguan Kognitif", "Hasil Belum Dapat Dinilai" }));
        Kesimpulan.setName("Kesimpulan"); // NOI18N
        Kesimpulan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesimpulanKeyPressed(evt);
            }
        });
        FormInput.add(Kesimpulan);
        Kesimpulan.setBounds(200, 1360, 330, 23);

        jLabel225.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel225.setText("Rencana :");
        jLabel225.setName("jLabel225"); // NOI18N
        FormInput.add(jLabel225);
        jLabel225.setBounds(44, 1390, 400, 23);

        jLabel226.setText(":");
        jLabel226.setName("jLabel226"); // NOI18N
        FormInput.add(jLabel226);
        jLabel226.setBounds(0, 1410, 256, 23);

        jLabel227.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel227.setText("Evaluasi Dokter/Sp.N");
        jLabel227.setName("jLabel227"); // NOI18N
        FormInput.add(jLabel227);
        jLabel227.setBounds(99, 1410, 151, 23);

        RencanaEvaluasiDokter.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaEvaluasiDokter.setName("RencanaEvaluasiDokter"); // NOI18N
        RencanaEvaluasiDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaEvaluasiDokterKeyPressed(evt);
            }
        });
        FormInput.add(RencanaEvaluasiDokter);
        RencanaEvaluasiDokter.setBounds(260, 1410, 70, 23);

        jLabel228.setText("Pemeriksaan Neuropsikologi :");
        jLabel228.setName("jLabel228"); // NOI18N
        FormInput.add(jLabel228);
        jLabel228.setBounds(334, 1410, 182, 23);

        RencanaNeuropsikologi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaNeuropsikologi.setName("RencanaNeuropsikologi"); // NOI18N
        RencanaNeuropsikologi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaNeuropsikologiKeyPressed(evt);
            }
        });
        FormInput.add(RencanaNeuropsikologi);
        RencanaNeuropsikologi.setBounds(520, 1410, 70, 23);

        jLabel229.setText("Rehabilitasi Kognitif :");
        jLabel229.setName("jLabel229"); // NOI18N
        FormInput.add(jLabel229);
        jLabel229.setBounds(594, 1410, 186, 23);

        RencanaRehabilitasiKognitif.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaRehabilitasiKognitif.setName("RencanaRehabilitasiKognitif"); // NOI18N
        RencanaRehabilitasiKognitif.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaRehabilitasiKognitifKeyPressed(evt);
            }
        });
        FormInput.add(RencanaRehabilitasiKognitif);
        RencanaRehabilitasiKognitif.setBounds(784, 1410, 70, 23);

        jLabel230.setText(":");
        jLabel230.setName("jLabel230"); // NOI18N
        FormInput.add(jLabel230);
        jLabel230.setBounds(0, 1440, 256, 23);

        jLabel231.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel231.setText("Evaluasi Penyebab Reversibel");
        jLabel231.setName("jLabel231"); // NOI18N
        FormInput.add(jLabel231);
        jLabel231.setBounds(99, 1440, 151, 23);

        RencanaEvaluasiReversibel.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaEvaluasiReversibel.setName("RencanaEvaluasiReversibel"); // NOI18N
        RencanaEvaluasiReversibel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaEvaluasiReversibelKeyPressed(evt);
            }
        });
        FormInput.add(RencanaEvaluasiReversibel);
        RencanaEvaluasiReversibel.setBounds(260, 1440, 70, 23);

        jLabel232.setText("Edukasi Keluarga :");
        jLabel232.setName("jLabel232"); // NOI18N
        FormInput.add(jLabel232);
        jLabel232.setBounds(334, 1440, 182, 23);

        RencanaEdukasiKeluarga.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak", "Ya" }));
        RencanaEdukasiKeluarga.setName("RencanaEdukasiKeluarga"); // NOI18N
        RencanaEdukasiKeluarga.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaEdukasiKeluargaKeyPressed(evt);
            }
        });
        FormInput.add(RencanaEdukasiKeluarga);
        RencanaEdukasiKeluarga.setBounds(520, 1440, 70, 23);

        jLabel233.setText(":");
        jLabel233.setName("jLabel233"); // NOI18N
        FormInput.add(jLabel233);
        jLabel233.setBounds(0, 1470, 196, 23);

        jLabel234.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel234.setText("Evaluasi Ulang");
        jLabel234.setName("jLabel234"); // NOI18N
        FormInput.add(jLabel234);
        jLabel234.setBounds(44, 1470, 146, 23);

        WaktuEvaluasiUlang.setFocusTraversalPolicyProvider(true);
        WaktuEvaluasiUlang.setName("WaktuEvaluasiUlang"); // NOI18N
        WaktuEvaluasiUlang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WaktuEvaluasiUlangKeyPressed(evt);
            }
        });
        FormInput.add(WaktuEvaluasiUlang);
        WaktuEvaluasiUlang.setBounds(200, 1470, 130, 23);

        jLabel235.setText("Alasan :");
        jLabel235.setName("jLabel235"); // NOI18N
        FormInput.add(jLabel235);
        jLabel235.setBounds(334, 1470, 86, 23);

        AlasanEvaluasiUlang.setFocusTraversalPolicyProvider(true);
        AlasanEvaluasiUlang.setName("AlasanEvaluasiUlang"); // NOI18N
        AlasanEvaluasiUlang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlasanEvaluasiUlangKeyPressed(evt);
            }
        });
        FormInput.add(AlasanEvaluasiUlang);
        AlasanEvaluasiUlang.setBounds(424, 1470, 430, 23);

        jLabel236.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel236.setText("Catatan/Instruksi");
        jLabel236.setName("jLabel236"); // NOI18N
        FormInput.add(jLabel236);
        jLabel236.setBounds(44, 1500, 150, 23);

        jLabel237.setText(":");
        jLabel237.setName("jLabel237"); // NOI18N
        FormInput.add(jLabel237);
        jLabel237.setBounds(0, 1500, 196, 23);

        scrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane4.setName("scrollPane4"); // NOI18N

        CatatanInstruksi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        CatatanInstruksi.setColumns(20);
        CatatanInstruksi.setRows(5);
        CatatanInstruksi.setName("CatatanInstruksi"); // NOI18N
        CatatanInstruksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanInstruksiKeyPressed(evt);
            }
        });
        scrollPane4.setViewportView(CatatanInstruksi);

        FormInput.add(scrollPane4);
        scrollPane4.setBounds(200, 1500, 654, 43);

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
        tbObat.setComponentPopupMenu(jPopupMenu1);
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
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-12-2026" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-12-2026" }));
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
            Valid.textKosong(BtnDokter,"Dokter Penanggung Jawab");
        }else if(CutOff.getText().trim().equals("")){
            Valid.textKosong(CutOff,"Cut-off");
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
            Valid.pindah(evt,CatatanInstruksi,BtnBatal);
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
                if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString(),Sequel.ambiltanggalsekarang())==true){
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
            Valid.textKosong(BtnDokter,"Dokter Penanggung Jawab");
        }else if(CutOff.getText().trim().equals("")){
            Valid.textKosong(CutOff,"Cut-off");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString(),Sequel.ambiltanggalsekarang())==true){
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

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='89' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL FUNGSI KOGNITIF MoCA-INA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='105px'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Petugas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='115px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>Kode Dokter</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Dokter P.J.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>Pendidikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='120px'><b>Lama Sekolah (Tahun)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='93px'><b>Dominan Tangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Informan/Pendamping</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Hubungan Informan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='132px'><b>Diagnosis Stroke Iskemik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='146px'><b>Diagnosis Stroke Hemoragik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Diagnosis Demensia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Diagnosis Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Onset & Perjalanan Keluhan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Tanggal Kejadian Stroke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Fase Stroke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Keluhan Lupa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='123px'><b>Keluhan Sulit Perhatian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='139px'><b>Keluhan Bingung/Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='106px'><b>Keluhan Sulit Bicara</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='146px'><b>Keluhan Perubahan Perilaku</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Keluhan Kognitif Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>Faktor Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='128px'><b>Faktor Lelah/Mengantuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='109px'><b>Faktor Delirium Akut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='122px'><b>Faktor Gangguan Tidur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='117px'><b>Faktor Depresi/Cemas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='104px'><b>Faktor Obat Sedatif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='92px'><b>Hambatan Afasia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='104px'><b>Hambatan Disartria</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='220px'><b>Hambatan Hemiparesis/Kelemahan Tangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='241px'><b>Hambatan Gangguan Penglihatan/Pendengaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Kondisi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='84px'><b>Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='180px'><b>Keterangan Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Kooperatif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='45px'><b>Kontak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Komunikasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='180px'><b>Keterangan Komunikasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Sensorik/Motorik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='165px'><b>Keputusan Melakukan Tes</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Alasan Keputusan Tes</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='141px'><b>Skor Visuospasial/Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Visuospasial/Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Skor Penamaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Penamaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Skor Atensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Atensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>Skor Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='79px'><b>Skor Abstraksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Abstraksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='118px'><b>Skor Memori Tertunda</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Memori Tertunda</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='78px'><b>Skor Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='99px'><b>Total Skor Mentah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='117px'><b>Tambahan Pendidikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Skor Akhir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='43px'><b>Cut-off</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Acuan Cut-off</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='137px'><b>Hasil Skrining</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='136px'><b>Ranah Memori Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Ranah Atensi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>Ranah Eksekutif Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='159px'><b>Ranah Visuospasial Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='135px'><b>Ranah Bahasa Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='143px'><b>Ranah Orientasi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>Ranah Abstraksi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='129px'><b>Dampak Aktivitas Harian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Contoh Dampak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Informasi Keluarga/Pendamping</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Interpretasi Pemeriksa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='255px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='157px'><b>Rencana Evaluasi Dokter/Sp.N</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='191px'><b>Rencana Pemeriksaan Neuropsikologi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Rencana Rehabilitasi Kognitif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='198px'><b>Rencana Evaluasi Penyebab Reversibel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Rencana Edukasi Keluarga</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Waktu Evaluasi Ulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Alasan Evaluasi Ulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Catatan/Instruksi</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='12532px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalFungsiKognitifMoCAINA.html");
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
                                        append("<td valign='top' colspan='89' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL FUNGSI KOGNITIF MoCA-INA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='105px'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Petugas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='115px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>Kode Dokter</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Dokter P.J.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>Pendidikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='120px'><b>Lama Sekolah (Tahun)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='93px'><b>Dominan Tangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Informan/Pendamping</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Hubungan Informan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='132px'><b>Diagnosis Stroke Iskemik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='146px'><b>Diagnosis Stroke Hemoragik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Diagnosis Demensia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Diagnosis Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Onset & Perjalanan Keluhan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Tanggal Kejadian Stroke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Fase Stroke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Keluhan Lupa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='123px'><b>Keluhan Sulit Perhatian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='139px'><b>Keluhan Bingung/Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='106px'><b>Keluhan Sulit Bicara</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='146px'><b>Keluhan Perubahan Perilaku</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Keluhan Kognitif Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>Faktor Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='128px'><b>Faktor Lelah/Mengantuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='109px'><b>Faktor Delirium Akut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='122px'><b>Faktor Gangguan Tidur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='117px'><b>Faktor Depresi/Cemas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='104px'><b>Faktor Obat Sedatif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='92px'><b>Hambatan Afasia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='104px'><b>Hambatan Disartria</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='220px'><b>Hambatan Hemiparesis/Kelemahan Tangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='241px'><b>Hambatan Gangguan Penglihatan/Pendengaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Kondisi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='84px'><b>Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='180px'><b>Keterangan Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Kooperatif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='45px'><b>Kontak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Komunikasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='180px'><b>Keterangan Komunikasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Sensorik/Motorik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='165px'><b>Keputusan Melakukan Tes</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Alasan Keputusan Tes</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='141px'><b>Skor Visuospasial/Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Visuospasial/Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Skor Penamaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Penamaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Skor Atensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Atensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>Skor Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='79px'><b>Skor Abstraksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Abstraksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='118px'><b>Skor Memori Tertunda</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Memori Tertunda</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='78px'><b>Skor Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='99px'><b>Total Skor Mentah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='117px'><b>Tambahan Pendidikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Skor Akhir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='43px'><b>Cut-off</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Acuan Cut-off</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='137px'><b>Hasil Skrining</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='136px'><b>Ranah Memori Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Ranah Atensi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>Ranah Eksekutif Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='159px'><b>Ranah Visuospasial Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='135px'><b>Ranah Bahasa Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='143px'><b>Ranah Orientasi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>Ranah Abstraksi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='129px'><b>Dampak Aktivitas Harian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Contoh Dampak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Informasi Keluarga/Pendamping</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Interpretasi Pemeriksa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='255px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='157px'><b>Rencana Evaluasi Dokter/Sp.N</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='191px'><b>Rencana Pemeriksaan Neuropsikologi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Rencana Rehabilitasi Kognitif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='198px'><b>Rencana Evaluasi Penyebab Reversibel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Rencana Edukasi Keluarga</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Waktu Evaluasi Ulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Alasan Evaluasi Ulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Catatan/Instruksi</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='12532px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalFungsiKognitifMoCAINA.wps");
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
                                        append("<td valign='top' colspan='89' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PENGKAJIAN AWAL FUNGSI KOGNITIF MoCA-INA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='105px'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Petugas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='115px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>Kode Dokter</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Nama Dokter P.J.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='90px'><b>Pendidikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='100px'><b>Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='120px'><b>Lama Sekolah (Tahun)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='93px'><b>Dominan Tangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Informan/Pendamping</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Hubungan Informan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='132px'><b>Diagnosis Stroke Iskemik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='146px'><b>Diagnosis Stroke Hemoragik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='107px'><b>Diagnosis Demensia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Diagnosis Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Onset & Perjalanan Keluhan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Tanggal Kejadian Stroke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Fase Stroke</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='76px'><b>Keluhan Lupa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='123px'><b>Keluhan Sulit Perhatian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='139px'><b>Keluhan Bingung/Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='106px'><b>Keluhan Sulit Bicara</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='146px'><b>Keluhan Perubahan Perilaku</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Keluhan Kognitif Lainnya</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='69px'><b>Faktor Nyeri</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='128px'><b>Faktor Lelah/Mengantuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='109px'><b>Faktor Delirium Akut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='122px'><b>Faktor Gangguan Tidur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='117px'><b>Faktor Depresi/Cemas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='104px'><b>Faktor Obat Sedatif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='92px'><b>Hambatan Afasia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='104px'><b>Hambatan Disartria</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='220px'><b>Hambatan Hemiparesis/Kelemahan Tangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='241px'><b>Hambatan Gangguan Penglihatan/Pendengaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Kondisi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='84px'><b>Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='180px'><b>Keterangan Kesadaran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Kooperatif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='45px'><b>Kontak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Komunikasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='180px'><b>Keterangan Komunikasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Sensorik/Motorik</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='165px'><b>Keputusan Melakukan Tes</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Alasan Keputusan Tes</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='141px'><b>Skor Visuospasial/Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Visuospasial/Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='86px'><b>Skor Penamaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Penamaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='65px'><b>Skor Atensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Atensi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='70px'><b>Skor Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Bahasa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='79px'><b>Skor Abstraksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Abstraksi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='118px'><b>Skor Memori Tertunda</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Memori Tertunda</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='78px'><b>Skor Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Catatan Orientasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='99px'><b>Total Skor Mentah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='117px'><b>Tambahan Pendidikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='60px'><b>Skor Akhir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='43px'><b>Cut-off</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Acuan Cut-off</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='137px'><b>Hasil Skrining</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='136px'><b>Ranah Memori Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Ranah Atensi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>Ranah Eksekutif Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='159px'><b>Ranah Visuospasial Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='135px'><b>Ranah Bahasa Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='143px'><b>Ranah Orientasi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='144px'><b>Ranah Abstraksi Terganggu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='129px'><b>Dampak Aktivitas Harian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Contoh Dampak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Informasi Keluarga/Pendamping</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Interpretasi Pemeriksa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='255px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='157px'><b>Rencana Evaluasi Dokter/Sp.N</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='191px'><b>Rencana Pemeriksaan Neuropsikologi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='150px'><b>Rencana Rehabilitasi Kognitif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='198px'><b>Rencana Evaluasi Penyebab Reversibel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='138px'><b>Rencana Edukasi Keluarga</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='130px'><b>Waktu Evaluasi Ulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='200px'><b>Alasan Evaluasi Ulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center' width='250px'><b>Catatan/Instruksi</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,24).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,39).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,40).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,41).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,42).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,43).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,44).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,45).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,46).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,47).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,48).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,49).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,50).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,51).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,52).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,53).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,54).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,55).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,56).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,57).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,58).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,59).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,60).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,61).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,62).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,63).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,64).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,65).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,66).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,67).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,68).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,69).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,70).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,71).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,72).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,73).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,74).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,75).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,76).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,77).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,78).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,79).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,80).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,81).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,82).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,83).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,84).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,85).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,86).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,87).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,88).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='12532px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPenilaianAwalFungsiKognitifMoCAINA.xls");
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
                            "\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Tgl.Lahir\";\"J.K.\";\"NIP\";\"Nama Petugas\";\"Tanggal\";\"Kode Dokter\";\"Nama Dokter P.J.\";\"Pendidikan\";\"Bahasa\";\"Lama Sekolah (Tahun)\";\"Dominan Tangan\";\"Informan/Pendamping\";\"Hubungan Informan\";\"Diagnosis Stroke Iskemik\";\"Diagnosis Stroke Hemoragik\";\"Diagnosis Demensia\";\"Diagnosis Lainnya\";\"Onset & Perjalanan Keluhan\";\"Tanggal Kejadian Stroke\";\"Fase Stroke\";\"Keluhan Lupa\";\"Keluhan Sulit Perhatian\";\"Keluhan Bingung/Orientasi\";\"Keluhan Sulit Bicara\";\"Keluhan Perubahan Perilaku\";\"Keluhan Kognitif Lainnya\";\"Faktor Nyeri\";\"Faktor Lelah/Mengantuk\";\"Faktor Delirium Akut\";\"Faktor Gangguan Tidur\";\"Faktor Depresi/Cemas\";\"Faktor Obat Sedatif\";\"Hambatan Afasia\";\"Hambatan Disartria\";\"Hambatan Hemiparesis/Kelemahan Tangan\";\"Hambatan Gangguan Penglihatan/Pendengaran\";\"Catatan Kondisi\";\"Kesadaran\";\"Keterangan Kesadaran\";\"Kooperatif\";\"Kontak\";\"Komunikasi\";\"Keterangan Komunikasi\";\"Sensorik/Motorik\";\"Keputusan Melakukan Tes\";\"Alasan Keputusan Tes\";\"Skor Visuospasial/Eksekutif\";\"Catatan Visuospasial/Eksekutif\";\"Skor Penamaan\";\"Catatan Penamaan\";\"Skor Atensi\";\"Catatan Atensi\";\"Skor Bahasa\";\"Catatan Bahasa\";\"Skor Abstraksi\";\"Catatan Abstraksi\";\"Skor Memori Tertunda\";\"Catatan Memori Tertunda\";\"Skor Orientasi\";\"Catatan Orientasi\";\"Total Skor Mentah\";\"Tambahan Pendidikan\";\"Skor Akhir\";\"Cut-off\";\"Acuan Cut-off\";\"Hasil Skrining\";\"Ranah Memori Terganggu\";\"Ranah Atensi Terganggu\";\"Ranah Eksekutif Terganggu\";\"Ranah Visuospasial Terganggu\";\"Ranah Bahasa Terganggu\";\"Ranah Orientasi Terganggu\";\"Ranah Abstraksi Terganggu\";\"Dampak Aktivitas Harian\";\"Contoh Dampak\";\"Informasi Keluarga/Pendamping\";\"Interpretasi Pemeriksa\";\"Kesimpulan\";\"Rencana Evaluasi Dokter/Sp.N\";\"Rencana Pemeriksaan Neuropsikologi\";\"Rencana Rehabilitasi Kognitif\";\"Rencana Evaluasi Penyebab Reversibel\";\"Rencana Edukasi Keluarga\";\"Waktu Evaluasi Ulang\";\"Alasan Evaluasi Ulang\";\"Catatan/Instruksi\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\";\"").append(tbObat.getValueAt(i,14).toString()).append("\";\"").append(tbObat.getValueAt(i,15).toString()).append("\";\"").append(tbObat.getValueAt(i,16).toString()).append("\";\"").append(tbObat.getValueAt(i,17).toString()).append("\";\"").append(tbObat.getValueAt(i,18).toString()).append("\";\"").append(tbObat.getValueAt(i,19).toString()).append("\";\"").append(tbObat.getValueAt(i,20).toString()).append("\";\"").append(tbObat.getValueAt(i,21).toString()).append("\";\"").append(tbObat.getValueAt(i,22).toString()).append("\";\"").append(tbObat.getValueAt(i,23).toString()).append("\";\"").append(tbObat.getValueAt(i,24).toString()).append("\";\"").append(tbObat.getValueAt(i,25).toString()).append("\";\"").append(tbObat.getValueAt(i,26).toString()).append("\";\"").append(tbObat.getValueAt(i,27).toString()).append("\";\"").append(tbObat.getValueAt(i,28).toString()).append("\";\"").append(tbObat.getValueAt(i,29).toString()).append("\";\"").append(tbObat.getValueAt(i,30).toString()).append("\";\"").append(tbObat.getValueAt(i,31).toString()).append("\";\"").append(tbObat.getValueAt(i,32).toString()).append("\";\"").append(tbObat.getValueAt(i,33).toString()).append("\";\"").append(tbObat.getValueAt(i,34).toString()).append("\";\"").append(tbObat.getValueAt(i,35).toString()).append("\";\"").append(tbObat.getValueAt(i,36).toString()).append("\";\"").append(tbObat.getValueAt(i,37).toString()).append("\";\"").append(tbObat.getValueAt(i,38).toString()).append("\";\"").append(tbObat.getValueAt(i,39).toString()).append("\";\"").append(tbObat.getValueAt(i,40).toString()).append("\";\"").append(tbObat.getValueAt(i,41).toString()).append("\";\"").append(tbObat.getValueAt(i,42).toString()).append("\";\"").append(tbObat.getValueAt(i,43).toString()).append("\";\"").append(tbObat.getValueAt(i,44).toString()).append("\";\"").append(tbObat.getValueAt(i,45).toString()).append("\";\"").append(tbObat.getValueAt(i,46).toString()).append("\";\"").append(tbObat.getValueAt(i,47).toString()).append("\";\"").append(tbObat.getValueAt(i,48).toString()).append("\";\"").append(tbObat.getValueAt(i,49).toString()).append("\";\"").append(tbObat.getValueAt(i,50).toString()).append("\";\"").append(tbObat.getValueAt(i,51).toString()).append("\";\"").append(tbObat.getValueAt(i,52).toString()).append("\";\"").append(tbObat.getValueAt(i,53).toString()).append("\";\"").append(tbObat.getValueAt(i,54).toString()).append("\";\"").append(tbObat.getValueAt(i,55).toString()).append("\";\"").append(tbObat.getValueAt(i,56).toString()).append("\";\"").append(tbObat.getValueAt(i,57).toString()).append("\";\"").append(tbObat.getValueAt(i,58).toString()).append("\";\"").append(tbObat.getValueAt(i,59).toString()).append("\";\"").append(tbObat.getValueAt(i,60).toString()).append("\";\"").append(tbObat.getValueAt(i,61).toString()).append("\";\"").append(tbObat.getValueAt(i,62).toString()).append("\";\"").append(tbObat.getValueAt(i,63).toString()).append("\";\"").append(tbObat.getValueAt(i,64).toString()).append("\";\"").append(tbObat.getValueAt(i,65).toString()).append("\";\"").append(tbObat.getValueAt(i,66).toString()).append("\";\"").append(tbObat.getValueAt(i,67).toString()).append("\";\"").append(tbObat.getValueAt(i,68).toString()).append("\";\"").append(tbObat.getValueAt(i,69).toString()).append("\";\"").append(tbObat.getValueAt(i,70).toString()).append("\";\"").append(tbObat.getValueAt(i,71).toString()).append("\";\"").append(tbObat.getValueAt(i,72).toString()).append("\";\"").append(tbObat.getValueAt(i,73).toString()).append("\";\"").append(tbObat.getValueAt(i,74).toString()).append("\";\"").append(tbObat.getValueAt(i,75).toString()).append("\";\"").append(tbObat.getValueAt(i,76).toString()).append("\";\"").append(tbObat.getValueAt(i,77).toString()).append("\";\"").append(tbObat.getValueAt(i,78).toString()).append("\";\"").append(tbObat.getValueAt(i,79).toString()).append("\";\"").append(tbObat.getValueAt(i,80).toString()).append("\";\"").append(tbObat.getValueAt(i,81).toString()).append("\";\"").append(tbObat.getValueAt(i,82).toString()).append("\";\"").append(tbObat.getValueAt(i,83).toString()).append("\";\"").append(tbObat.getValueAt(i,84).toString()).append("\";\"").append(tbObat.getValueAt(i,85).toString()).append("\";\"").append(tbObat.getValueAt(i,86).toString()).append("\";\"").append(tbObat.getValueAt(i,87).toString()).append("\";\"").append(tbObat.getValueAt(i,88).toString()).append("\"\n");
                        }

                        f = new File("DataPenilaianAwalFungsiKognitifMoCAINA.csv");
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
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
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
                    getData();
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
        Valid.pindah(evt,TNoRw,TglAsuhan);
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
        Valid.pindah2(evt,BtnPetugas,BtnDokter);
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
        Valid.pindah(evt,TglAsuhan,LamaSekolah);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void LamaSekolahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LamaSekolahKeyPressed
        Valid.pindah(evt,BtnDokter,DominanTangan);
    }//GEN-LAST:event_LamaSekolahKeyPressed

    private void DominanTanganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DominanTanganKeyPressed
        Valid.pindah(evt,LamaSekolah,Informan);
    }//GEN-LAST:event_DominanTanganKeyPressed

    private void InformanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InformanKeyPressed
        Valid.pindah(evt,DominanTangan,HubunganInforman);
    }//GEN-LAST:event_InformanKeyPressed

    private void HubunganInformanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HubunganInformanKeyPressed
        Valid.pindah(evt,Informan,DiagnosisStrokeIskemik);
    }//GEN-LAST:event_HubunganInformanKeyPressed

    private void DiagnosisStrokeIskemikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisStrokeIskemikKeyPressed
        Valid.pindah(evt,HubunganInforman,DiagnosisStrokeHemoragik);
    }//GEN-LAST:event_DiagnosisStrokeIskemikKeyPressed

    private void DiagnosisStrokeHemoragikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisStrokeHemoragikKeyPressed
        Valid.pindah(evt,DiagnosisStrokeIskemik,DiagnosisDemensia);
    }//GEN-LAST:event_DiagnosisStrokeHemoragikKeyPressed

    private void DiagnosisDemensiaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisDemensiaKeyPressed
        Valid.pindah(evt,DiagnosisStrokeHemoragik,DiagnosisLainnya);
    }//GEN-LAST:event_DiagnosisDemensiaKeyPressed

    private void DiagnosisLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisLainnyaKeyPressed
        Valid.pindah(evt,DiagnosisDemensia,OnsetKeluhan);
    }//GEN-LAST:event_DiagnosisLainnyaKeyPressed

    private void OnsetKeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_OnsetKeluhanKeyPressed
        Valid.pindah2(evt,DiagnosisLainnya,TanggalKejadianStroke);
    }//GEN-LAST:event_OnsetKeluhanKeyPressed

    private void TanggalKejadianStrokeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKejadianStrokeKeyPressed
        Valid.pindah(evt,OnsetKeluhan,FaseStroke);
    }//GEN-LAST:event_TanggalKejadianStrokeKeyPressed

    private void FaseStrokeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaseStrokeKeyPressed
        Valid.pindah(evt,TanggalKejadianStroke,KeluhanLupa);
    }//GEN-LAST:event_FaseStrokeKeyPressed

    private void KeluhanLupaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanLupaKeyPressed
        Valid.pindah(evt,FaseStroke,KeluhanSulitPerhatian);
    }//GEN-LAST:event_KeluhanLupaKeyPressed

    private void KeluhanSulitPerhatianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanSulitPerhatianKeyPressed
        Valid.pindah(evt,KeluhanLupa,KeluhanBingungOrientasi);
    }//GEN-LAST:event_KeluhanSulitPerhatianKeyPressed

    private void KeluhanBingungOrientasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanBingungOrientasiKeyPressed
        Valid.pindah(evt,KeluhanSulitPerhatian,KeluhanSulitBicara);
    }//GEN-LAST:event_KeluhanBingungOrientasiKeyPressed

    private void KeluhanSulitBicaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanSulitBicaraKeyPressed
        Valid.pindah(evt,KeluhanBingungOrientasi,KeluhanPerubahanPerilaku);
    }//GEN-LAST:event_KeluhanSulitBicaraKeyPressed

    private void KeluhanPerubahanPerilakuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanPerubahanPerilakuKeyPressed
        Valid.pindah(evt,KeluhanSulitBicara,KeluhanLainnya);
    }//GEN-LAST:event_KeluhanPerubahanPerilakuKeyPressed

    private void KeluhanLainnyaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanLainnyaKeyPressed
        Valid.pindah(evt,KeluhanPerubahanPerilaku,FaktorNyeri);
    }//GEN-LAST:event_KeluhanLainnyaKeyPressed

    private void FaktorNyeriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaktorNyeriKeyPressed
        Valid.pindah(evt,KeluhanLainnya,FaktorLelahMengantuk);
    }//GEN-LAST:event_FaktorNyeriKeyPressed

    private void FaktorLelahMengantukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaktorLelahMengantukKeyPressed
        Valid.pindah(evt,FaktorNyeri,FaktorDeliriumAkut);
    }//GEN-LAST:event_FaktorLelahMengantukKeyPressed

    private void FaktorDeliriumAkutKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaktorDeliriumAkutKeyPressed
        Valid.pindah(evt,FaktorLelahMengantuk,FaktorGangguanTidur);
    }//GEN-LAST:event_FaktorDeliriumAkutKeyPressed

    private void FaktorGangguanTidurKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaktorGangguanTidurKeyPressed
        Valid.pindah(evt,FaktorDeliriumAkut,FaktorDepresiCemas);
    }//GEN-LAST:event_FaktorGangguanTidurKeyPressed

    private void FaktorDepresiCemasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaktorDepresiCemasKeyPressed
        Valid.pindah(evt,FaktorGangguanTidur,FaktorObatSedatif);
    }//GEN-LAST:event_FaktorDepresiCemasKeyPressed

    private void FaktorObatSedatifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FaktorObatSedatifKeyPressed
        Valid.pindah(evt,FaktorDepresiCemas,HambatanAfasia);
    }//GEN-LAST:event_FaktorObatSedatifKeyPressed

    private void HambatanAfasiaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanAfasiaKeyPressed
        Valid.pindah(evt,FaktorObatSedatif,HambatanDisartria);
    }//GEN-LAST:event_HambatanAfasiaKeyPressed

    private void HambatanDisartriaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanDisartriaKeyPressed
        Valid.pindah(evt,HambatanAfasia,HambatanHemiparesis);
    }//GEN-LAST:event_HambatanDisartriaKeyPressed

    private void HambatanHemiparesisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanHemiparesisKeyPressed
        Valid.pindah(evt,HambatanDisartria,HambatanPenglihatanPendengaran);
    }//GEN-LAST:event_HambatanHemiparesisKeyPressed

    private void HambatanPenglihatanPendengaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HambatanPenglihatanPendengaranKeyPressed
        Valid.pindah(evt,HambatanHemiparesis,CatatanKondisi);
    }//GEN-LAST:event_HambatanPenglihatanPendengaranKeyPressed

    private void CatatanKondisiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanKondisiKeyPressed
        Valid.pindah(evt,HambatanPenglihatanPendengaran,Kesadaran);
    }//GEN-LAST:event_CatatanKondisiKeyPressed

    private void KesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesadaranKeyPressed
        Valid.pindah(evt,CatatanKondisi,KetKesadaran);
    }//GEN-LAST:event_KesadaranKeyPressed

    private void KetKesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKesadaranKeyPressed
        Valid.pindah(evt,Kesadaran,Kooperatif);
    }//GEN-LAST:event_KetKesadaranKeyPressed

    private void KooperatifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KooperatifKeyPressed
        Valid.pindah(evt,KetKesadaran,Kontak);
    }//GEN-LAST:event_KooperatifKeyPressed

    private void KontakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KontakKeyPressed
        Valid.pindah(evt,Kooperatif,Komunikasi);
    }//GEN-LAST:event_KontakKeyPressed

    private void KomunikasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KomunikasiKeyPressed
        Valid.pindah(evt,Kontak,KetKomunikasi);
    }//GEN-LAST:event_KomunikasiKeyPressed

    private void KetKomunikasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKomunikasiKeyPressed
        Valid.pindah(evt,Komunikasi,SensorikMotorik);
    }//GEN-LAST:event_KetKomunikasiKeyPressed

    private void SensorikMotorikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SensorikMotorikKeyPressed
        Valid.pindah(evt,KetKomunikasi,KeputusanTes);
    }//GEN-LAST:event_SensorikMotorikKeyPressed

    private void KeputusanTesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeputusanTesKeyPressed
        Valid.pindah(evt,SensorikMotorik,AlasanKeputusanTes);
    }//GEN-LAST:event_KeputusanTesKeyPressed

    private void AlasanKeputusanTesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlasanKeputusanTesKeyPressed
        Valid.pindah(evt,KeputusanTes,SkorVisuospasial);
    }//GEN-LAST:event_AlasanKeputusanTesKeyPressed

    private void SkorVisuospasialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorVisuospasialKeyPressed
        Valid.pindah(evt,AlasanKeputusanTes,CatatanVisuospasial);
    }//GEN-LAST:event_SkorVisuospasialKeyPressed

    private void CatatanVisuospasialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanVisuospasialKeyPressed
        Valid.pindah(evt,SkorVisuospasial,SkorPenamaan);
    }//GEN-LAST:event_CatatanVisuospasialKeyPressed

    private void SkorPenamaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorPenamaanKeyPressed
        Valid.pindah(evt,CatatanVisuospasial,CatatanPenamaan);
    }//GEN-LAST:event_SkorPenamaanKeyPressed

    private void CatatanPenamaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanPenamaanKeyPressed
        Valid.pindah(evt,SkorPenamaan,SkorAtensi);
    }//GEN-LAST:event_CatatanPenamaanKeyPressed

    private void SkorAtensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorAtensiKeyPressed
        Valid.pindah(evt,CatatanPenamaan,CatatanAtensi);
    }//GEN-LAST:event_SkorAtensiKeyPressed

    private void CatatanAtensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanAtensiKeyPressed
        Valid.pindah(evt,SkorAtensi,SkorBahasa);
    }//GEN-LAST:event_CatatanAtensiKeyPressed

    private void SkorBahasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorBahasaKeyPressed
        Valid.pindah(evt,CatatanAtensi,CatatanBahasa);
    }//GEN-LAST:event_SkorBahasaKeyPressed

    private void CatatanBahasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanBahasaKeyPressed
        Valid.pindah(evt,SkorBahasa,SkorAbstraksi);
    }//GEN-LAST:event_CatatanBahasaKeyPressed

    private void SkorAbstraksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorAbstraksiKeyPressed
        Valid.pindah(evt,CatatanBahasa,CatatanAbstraksi);
    }//GEN-LAST:event_SkorAbstraksiKeyPressed

    private void CatatanAbstraksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanAbstraksiKeyPressed
        Valid.pindah(evt,SkorAbstraksi,SkorMemoriTertunda);
    }//GEN-LAST:event_CatatanAbstraksiKeyPressed

    private void SkorMemoriTertundaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorMemoriTertundaKeyPressed
        Valid.pindah(evt,CatatanAbstraksi,CatatanMemoriTertunda);
    }//GEN-LAST:event_SkorMemoriTertundaKeyPressed

    private void CatatanMemoriTertundaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanMemoriTertundaKeyPressed
        Valid.pindah(evt,SkorMemoriTertunda,SkorOrientasi);
    }//GEN-LAST:event_CatatanMemoriTertundaKeyPressed

    private void SkorOrientasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SkorOrientasiKeyPressed
        Valid.pindah(evt,CatatanMemoriTertunda,CatatanOrientasi);
    }//GEN-LAST:event_SkorOrientasiKeyPressed

    private void CatatanOrientasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanOrientasiKeyPressed
        Valid.pindah(evt,SkorOrientasi,TambahanPendidikan);
    }//GEN-LAST:event_CatatanOrientasiKeyPressed

    private void TambahanPendidikanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TambahanPendidikanKeyPressed
        Valid.pindah(evt,CatatanOrientasi,CutOff);
    }//GEN-LAST:event_TambahanPendidikanKeyPressed

    private void CutOffKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CutOffKeyPressed
        Valid.pindah(evt,TambahanPendidikan,AcuanCutOff);
    }//GEN-LAST:event_CutOffKeyPressed

    private void AcuanCutOffKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AcuanCutOffKeyPressed
        Valid.pindah(evt,CutOff,RanahMemori);
    }//GEN-LAST:event_AcuanCutOffKeyPressed

    private void RanahMemoriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RanahMemoriKeyPressed
        Valid.pindah(evt,AcuanCutOff,RanahAtensi);
    }//GEN-LAST:event_RanahMemoriKeyPressed

    private void RanahAtensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RanahAtensiKeyPressed
        Valid.pindah(evt,RanahMemori,RanahEksekutif);
    }//GEN-LAST:event_RanahAtensiKeyPressed

    private void RanahEksekutifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RanahEksekutifKeyPressed
        Valid.pindah(evt,RanahAtensi,RanahVisuospasial);
    }//GEN-LAST:event_RanahEksekutifKeyPressed

    private void RanahVisuospasialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RanahVisuospasialKeyPressed
        Valid.pindah(evt,RanahEksekutif,RanahBahasa);
    }//GEN-LAST:event_RanahVisuospasialKeyPressed

    private void RanahBahasaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RanahBahasaKeyPressed
        Valid.pindah(evt,RanahVisuospasial,RanahOrientasi);
    }//GEN-LAST:event_RanahBahasaKeyPressed

    private void RanahOrientasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RanahOrientasiKeyPressed
        Valid.pindah(evt,RanahBahasa,RanahAbstraksi);
    }//GEN-LAST:event_RanahOrientasiKeyPressed

    private void RanahAbstraksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RanahAbstraksiKeyPressed
        Valid.pindah(evt,RanahOrientasi,DampakAktivitas);
    }//GEN-LAST:event_RanahAbstraksiKeyPressed

    private void DampakAktivitasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DampakAktivitasKeyPressed
        Valid.pindah(evt,RanahAbstraksi,ContohDampak);
    }//GEN-LAST:event_DampakAktivitasKeyPressed

    private void ContohDampakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ContohDampakKeyPressed
        Valid.pindah(evt,DampakAktivitas,InformasiKeluarga);
    }//GEN-LAST:event_ContohDampakKeyPressed

    private void InformasiKeluargaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InformasiKeluargaKeyPressed
        Valid.pindah2(evt,ContohDampak,InterpretasiPemeriksa);
    }//GEN-LAST:event_InformasiKeluargaKeyPressed

    private void InterpretasiPemeriksaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InterpretasiPemeriksaKeyPressed
        Valid.pindah2(evt,InformasiKeluarga,Kesimpulan);
    }//GEN-LAST:event_InterpretasiPemeriksaKeyPressed

    private void KesimpulanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesimpulanKeyPressed
        Valid.pindah(evt,InterpretasiPemeriksa,RencanaEvaluasiDokter);
    }//GEN-LAST:event_KesimpulanKeyPressed

    private void RencanaEvaluasiDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaEvaluasiDokterKeyPressed
        Valid.pindah(evt,Kesimpulan,RencanaNeuropsikologi);
    }//GEN-LAST:event_RencanaEvaluasiDokterKeyPressed

    private void RencanaNeuropsikologiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaNeuropsikologiKeyPressed
        Valid.pindah(evt,RencanaEvaluasiDokter,RencanaRehabilitasiKognitif);
    }//GEN-LAST:event_RencanaNeuropsikologiKeyPressed

    private void RencanaRehabilitasiKognitifKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaRehabilitasiKognitifKeyPressed
        Valid.pindah(evt,RencanaNeuropsikologi,RencanaEvaluasiReversibel);
    }//GEN-LAST:event_RencanaRehabilitasiKognitifKeyPressed

    private void RencanaEvaluasiReversibelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaEvaluasiReversibelKeyPressed
        Valid.pindah(evt,RencanaRehabilitasiKognitif,RencanaEdukasiKeluarga);
    }//GEN-LAST:event_RencanaEvaluasiReversibelKeyPressed

    private void RencanaEdukasiKeluargaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaEdukasiKeluargaKeyPressed
        Valid.pindah(evt,RencanaEvaluasiReversibel,WaktuEvaluasiUlang);
    }//GEN-LAST:event_RencanaEdukasiKeluargaKeyPressed

    private void WaktuEvaluasiUlangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WaktuEvaluasiUlangKeyPressed
        Valid.pindah(evt,RencanaEdukasiKeluarga,AlasanEvaluasiUlang);
    }//GEN-LAST:event_WaktuEvaluasiUlangKeyPressed

    private void AlasanEvaluasiUlangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlasanEvaluasiUlangKeyPressed
        Valid.pindah(evt,WaktuEvaluasiUlang,CatatanInstruksi);
    }//GEN-LAST:event_AlasanEvaluasiUlangKeyPressed

    private void CatatanInstruksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanInstruksiKeyPressed
        Valid.pindah2(evt,AlasanEvaluasiUlang,BtnSimpan);
    }//GEN-LAST:event_CatatanInstruksiKeyPressed

    private void SkorVisuospasialItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkorVisuospasialItemStateChanged
        isTotal();
    }//GEN-LAST:event_SkorVisuospasialItemStateChanged

    private void SkorPenamaanItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkorPenamaanItemStateChanged
        isTotal();
    }//GEN-LAST:event_SkorPenamaanItemStateChanged

    private void SkorAtensiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkorAtensiItemStateChanged
        isTotal();
    }//GEN-LAST:event_SkorAtensiItemStateChanged

    private void SkorBahasaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkorBahasaItemStateChanged
        isTotal();
    }//GEN-LAST:event_SkorBahasaItemStateChanged

    private void SkorAbstraksiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkorAbstraksiItemStateChanged
        isTotal();
    }//GEN-LAST:event_SkorAbstraksiItemStateChanged

    private void SkorMemoriTertundaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkorMemoriTertundaItemStateChanged
        isTotal();
    }//GEN-LAST:event_SkorMemoriTertundaItemStateChanged

    private void SkorOrientasiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_SkorOrientasiItemStateChanged
        isTotal();
    }//GEN-LAST:event_SkorOrientasiItemStateChanged

    private void TambahanPendidikanItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_TambahanPendidikanItemStateChanged
        isTotal();
    }//GEN-LAST:event_TambahanPendidikanItemStateChanged

    private void KeputusanTesItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_KeputusanTesItemStateChanged
        isTotal();
    }//GEN-LAST:event_KeputusanTesItemStateChanged

    private void CutOffKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CutOffKeyReleased
        isTotal();
    }//GEN-LAST:event_CutOffKeyReleased

    private void MnPenilaianFungsiKognitifActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianFungsiKognitifActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()));
            Valid.MyReportqry("rptCetakPenilaianAwalFungsiKognitifMoCAINA.jasper","report","::[ Formulir Pengkajian Awal Fungsi Kognitif MoCA-INA ]::",
                "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,"+
                "pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,pasien.pnd,"+
                "bahasa_pasien.nama_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.tanggal,penilaian_awal_fungsi_kognitif_moca_ina.nip,petugas.nama,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter,dokter.nm_dokter,penilaian_awal_fungsi_kognitif_moca_ina.lama_sekolah,penilaian_awal_fungsi_kognitif_moca_ina.dominan_tangan,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.informan,penilaian_awal_fungsi_kognitif_moca_ina.hubungan_informan,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_iskemik,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_hemoragik,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_demensia,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.onset_perjalanan_keluhan,penilaian_awal_fungsi_kognitif_moca_ina.tanggal_kejadian_stroke,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.fase_stroke,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_lupa,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_perhatian,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_bingung_orientasi,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_bicara,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_perubahan_perilaku,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_kognitif_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.faktor_nyeri,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.faktor_lelah_mengantuk,penilaian_awal_fungsi_kognitif_moca_ina.faktor_delirium_akut,penilaian_awal_fungsi_kognitif_moca_ina.faktor_gangguan_tidur,penilaian_awal_fungsi_kognitif_moca_ina.faktor_depresi_cemas,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.faktor_obat_sedatif,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_afasia,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_disartria,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_hemiparesis,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.hambatan_gangguan_penglihatan_pendengaran,penilaian_awal_fungsi_kognitif_moca_ina.catatan_kondisi,penilaian_awal_fungsi_kognitif_moca_ina.kesadaran,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_kesadaran,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.kooperatif,penilaian_awal_fungsi_kognitif_moca_ina.kontak,penilaian_awal_fungsi_kognitif_moca_ina.komunikasi,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_komunikasi,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.sensorik_motorik,penilaian_awal_fungsi_kognitif_moca_ina.keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.alasan_keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.skor_visuospasial_eksekutif,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.catatan_visuospasial_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.skor_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.catatan_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.skor_atensi,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.catatan_atensi,penilaian_awal_fungsi_kognitif_moca_ina.skor_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.catatan_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.skor_abstraksi,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.catatan_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.skor_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.catatan_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.skor_orientasi,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.catatan_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.total_skor_mentah,penilaian_awal_fungsi_kognitif_moca_ina.tambahan_pendidikan,penilaian_awal_fungsi_kognitif_moca_ina.skor_akhir,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.cut_off,penilaian_awal_fungsi_kognitif_moca_ina.acuan_cut_off,penilaian_awal_fungsi_kognitif_moca_ina.hasil_skrining,penilaian_awal_fungsi_kognitif_moca_ina.ranah_memori,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.ranah_atensi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.ranah_visuospasial,penilaian_awal_fungsi_kognitif_moca_ina.ranah_bahasa,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.ranah_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.dampak_aktivitas_harian,penilaian_awal_fungsi_kognitif_moca_ina.contoh_dampak,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.informasi_keluarga,penilaian_awal_fungsi_kognitif_moca_ina.interpretasi_pemeriksa,penilaian_awal_fungsi_kognitif_moca_ina.kesimpulan,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_dokter,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.rencana_pemeriksaan_neuropsikologi,penilaian_awal_fungsi_kognitif_moca_ina.rencana_rehabilitasi_kognitif,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_penyebab_reversibel,penilaian_awal_fungsi_kognitif_moca_ina.rencana_edukasi_keluarga,"+
                "penilaian_awal_fungsi_kognitif_moca_ina.waktu_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.alasan_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.catatan_instruksi from reg_periksa "+
                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                "inner join penilaian_awal_fungsi_kognitif_moca_ina on reg_periksa.no_rawat=penilaian_awal_fungsi_kognitif_moca_ina.no_rawat inner join petugas on penilaian_awal_fungsi_kognitif_moca_ina.nip=petugas.nip "+
                "inner join dokter on penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter=dokter.kd_dokter "+
                "where penilaian_awal_fungsi_kognitif_moca_ina.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param
            );
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }//GEN-LAST:event_MnPenilaianFungsiKognitifActionPerformed

    private void MnPenilaianFungsiKognitifESignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianFungsiKognitifESignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                WindowPhrase.setAlwaysOnTop(true);
                WindowPhrase.setLocationRelativeTo(internalFrame1);
                WindowPhrase.setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }//GEN-LAST:event_MnPenilaianFungsiKognitifESignActionPerformed

    private void MnPenilaianFungsiKognitifSertisignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianFungsiKognitifSertisignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#1A");
                if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalFungsiKognitifMoCAINATTE.jasper","report","::[ Formulir Pengkajian Awal Fungsi Kognitif MoCA-INA ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,"+
                        "pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,pasien.pnd,"+
                        "bahasa_pasien.nama_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.tanggal,penilaian_awal_fungsi_kognitif_moca_ina.nip,petugas.nama,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter,dokter.nm_dokter,penilaian_awal_fungsi_kognitif_moca_ina.lama_sekolah,penilaian_awal_fungsi_kognitif_moca_ina.dominan_tangan,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.informan,penilaian_awal_fungsi_kognitif_moca_ina.hubungan_informan,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_iskemik,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_hemoragik,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_demensia,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.onset_perjalanan_keluhan,penilaian_awal_fungsi_kognitif_moca_ina.tanggal_kejadian_stroke,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.fase_stroke,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_lupa,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_perhatian,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_bingung_orientasi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_bicara,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_perubahan_perilaku,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_kognitif_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.faktor_nyeri,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.faktor_lelah_mengantuk,penilaian_awal_fungsi_kognitif_moca_ina.faktor_delirium_akut,penilaian_awal_fungsi_kognitif_moca_ina.faktor_gangguan_tidur,penilaian_awal_fungsi_kognitif_moca_ina.faktor_depresi_cemas,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.faktor_obat_sedatif,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_afasia,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_disartria,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_hemiparesis,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.hambatan_gangguan_penglihatan_pendengaran,penilaian_awal_fungsi_kognitif_moca_ina.catatan_kondisi,penilaian_awal_fungsi_kognitif_moca_ina.kesadaran,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_kesadaran,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.kooperatif,penilaian_awal_fungsi_kognitif_moca_ina.kontak,penilaian_awal_fungsi_kognitif_moca_ina.komunikasi,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_komunikasi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.sensorik_motorik,penilaian_awal_fungsi_kognitif_moca_ina.keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.alasan_keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.skor_visuospasial_eksekutif,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_visuospasial_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.skor_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.catatan_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.skor_atensi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_atensi,penilaian_awal_fungsi_kognitif_moca_ina.skor_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.catatan_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.skor_abstraksi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.skor_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.catatan_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.skor_orientasi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.total_skor_mentah,penilaian_awal_fungsi_kognitif_moca_ina.tambahan_pendidikan,penilaian_awal_fungsi_kognitif_moca_ina.skor_akhir,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.cut_off,penilaian_awal_fungsi_kognitif_moca_ina.acuan_cut_off,penilaian_awal_fungsi_kognitif_moca_ina.hasil_skrining,penilaian_awal_fungsi_kognitif_moca_ina.ranah_memori,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.ranah_atensi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.ranah_visuospasial,penilaian_awal_fungsi_kognitif_moca_ina.ranah_bahasa,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.ranah_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.dampak_aktivitas_harian,penilaian_awal_fungsi_kognitif_moca_ina.contoh_dampak,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.informasi_keluarga,penilaian_awal_fungsi_kognitif_moca_ina.interpretasi_pemeriksa,penilaian_awal_fungsi_kognitif_moca_ina.kesimpulan,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_dokter,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.rencana_pemeriksaan_neuropsikologi,penilaian_awal_fungsi_kognitif_moca_ina.rencana_rehabilitasi_kognitif,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_penyebab_reversibel,penilaian_awal_fungsi_kognitif_moca_ina.rencana_edukasi_keluarga,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.waktu_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.alasan_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.catatan_instruksi from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                        "inner join penilaian_awal_fungsi_kognitif_moca_ina on reg_periksa.no_rawat=penilaian_awal_fungsi_kognitif_moca_ina.no_rawat inner join petugas on penilaian_awal_fungsi_kognitif_moca_ina.nip=petugas.nip "+
                        "inner join dokter on penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter=dokter.kd_dokter "+
                        "where penilaian_awal_fungsi_kognitif_moca_ina.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param
                    )){
                    File f = new File("./report/rptCetakPenilaianAwalFungsiKognitifMoCAINATTE.pdf");
                    try {
                        HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                        post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                        post.addHeader("Accept","application/json");
                        MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                            .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                            .addTextBody("signer",Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?", akses.getkode()))
                            .addTextBody("keyword","#1A")
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()))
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
                    json="";
                    root=null;
                }
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }
    }//GEN-LAST:event_MnPenilaianFungsiKognitifSertisignActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalFungsiKognitifMoCAINA"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalFungsiKognitifMoCAINA"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMPenilaianAwalFungsiKognitifMoCAINA"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMPenilaianAwalFungsiKognitifMoCAINA"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("RMPenilaianAwalFungsiKognitifMoCAINA"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                if(Valid.MyReportqryPDF2("rptCetakPenilaianAwalFungsiKognitifMoCAINATTE.jasper","report","::[ Formulir Pengkajian Awal Fungsi Kognitif MoCA-INA ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,"+
                        "pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,pasien.pnd,"+
                        "bahasa_pasien.nama_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.tanggal,penilaian_awal_fungsi_kognitif_moca_ina.nip,petugas.nama,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter,dokter.nm_dokter,penilaian_awal_fungsi_kognitif_moca_ina.lama_sekolah,penilaian_awal_fungsi_kognitif_moca_ina.dominan_tangan,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.informan,penilaian_awal_fungsi_kognitif_moca_ina.hubungan_informan,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_iskemik,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_hemoragik,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_demensia,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.onset_perjalanan_keluhan,penilaian_awal_fungsi_kognitif_moca_ina.tanggal_kejadian_stroke,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.fase_stroke,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_lupa,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_perhatian,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_bingung_orientasi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_bicara,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_perubahan_perilaku,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_kognitif_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.faktor_nyeri,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.faktor_lelah_mengantuk,penilaian_awal_fungsi_kognitif_moca_ina.faktor_delirium_akut,penilaian_awal_fungsi_kognitif_moca_ina.faktor_gangguan_tidur,penilaian_awal_fungsi_kognitif_moca_ina.faktor_depresi_cemas,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.faktor_obat_sedatif,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_afasia,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_disartria,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_hemiparesis,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.hambatan_gangguan_penglihatan_pendengaran,penilaian_awal_fungsi_kognitif_moca_ina.catatan_kondisi,penilaian_awal_fungsi_kognitif_moca_ina.kesadaran,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_kesadaran,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.kooperatif,penilaian_awal_fungsi_kognitif_moca_ina.kontak,penilaian_awal_fungsi_kognitif_moca_ina.komunikasi,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_komunikasi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.sensorik_motorik,penilaian_awal_fungsi_kognitif_moca_ina.keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.alasan_keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.skor_visuospasial_eksekutif,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_visuospasial_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.skor_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.catatan_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.skor_atensi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_atensi,penilaian_awal_fungsi_kognitif_moca_ina.skor_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.catatan_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.skor_abstraksi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.skor_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.catatan_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.skor_orientasi,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.catatan_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.total_skor_mentah,penilaian_awal_fungsi_kognitif_moca_ina.tambahan_pendidikan,penilaian_awal_fungsi_kognitif_moca_ina.skor_akhir,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.cut_off,penilaian_awal_fungsi_kognitif_moca_ina.acuan_cut_off,penilaian_awal_fungsi_kognitif_moca_ina.hasil_skrining,penilaian_awal_fungsi_kognitif_moca_ina.ranah_memori,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.ranah_atensi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.ranah_visuospasial,penilaian_awal_fungsi_kognitif_moca_ina.ranah_bahasa,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.ranah_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.dampak_aktivitas_harian,penilaian_awal_fungsi_kognitif_moca_ina.contoh_dampak,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.informasi_keluarga,penilaian_awal_fungsi_kognitif_moca_ina.interpretasi_pemeriksa,penilaian_awal_fungsi_kognitif_moca_ina.kesimpulan,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_dokter,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.rencana_pemeriksaan_neuropsikologi,penilaian_awal_fungsi_kognitif_moca_ina.rencana_rehabilitasi_kognitif,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_penyebab_reversibel,penilaian_awal_fungsi_kognitif_moca_ina.rencana_edukasi_keluarga,"+
                        "penilaian_awal_fungsi_kognitif_moca_ina.waktu_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.alasan_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.catatan_instruksi from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                        "inner join penilaian_awal_fungsi_kognitif_moca_ina on reg_periksa.no_rawat=penilaian_awal_fungsi_kognitif_moca_ina.no_rawat inner join petugas on penilaian_awal_fungsi_kognitif_moca_ina.nip=petugas.nip "+
                        "inner join dokter on penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter=dokter.kd_dokter "+
                        "where penilaian_awal_fungsi_kognitif_moca_ina.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param
                    )){
                    File f = new File("./report/rptCetakPenilaianAwalFungsiKognitifMoCAINATTE.pdf");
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
                                 "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+" Tanggal "+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString()))+"," +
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
                                try (FileOutputStream fos = new FileOutputStream(new File("RMPenilaianAwalFungsiKognitifMoCAINA"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                    byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                    fos.write(fileBytes);
                                    WindowPhrase.dispose();
                                    JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                    Desktop.getDesktop().browse(new File("RMPenilaianAwalFungsiKognitifMoCAINA"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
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
        }
    }//GEN-LAST:event_formWindowOpened

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMPenilaianAwalFungsiKognitifMoCAINA dialog = new RMPenilaianAwalFungsiKognitifMoCAINA(new javax.swing.JFrame(), true);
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
    private widget.TextBox AcuanCutOff;
    private widget.TextBox AlasanEvaluasiUlang;
    private widget.TextBox AlasanKeputusanTes;
    private widget.TextBox Bahasa;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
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
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.TextBox CatatanAbstraksi;
    private widget.TextBox CatatanAtensi;
    private widget.TextBox CatatanBahasa;
    private widget.TextArea CatatanInstruksi;
    private widget.TextBox CatatanKondisi;
    private widget.TextBox CatatanMemoriTertunda;
    private widget.TextBox CatatanOrientasi;
    private widget.TextBox CatatanPenamaan;
    private widget.TextBox CatatanVisuospasial;
    private widget.TextBox ContohDampak;
    private widget.TextBox CutOff;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.ComboBox DampakAktivitas;
    private widget.ComboBox DiagnosisDemensia;
    private widget.TextBox DiagnosisLainnya;
    private widget.ComboBox DiagnosisStrokeHemoragik;
    private widget.ComboBox DiagnosisStrokeIskemik;
    private widget.ComboBox DominanTangan;
    private widget.ComboBox FaktorDeliriumAkut;
    private widget.ComboBox FaktorDepresiCemas;
    private widget.ComboBox FaktorGangguanTidur;
    private widget.ComboBox FaktorLelahMengantuk;
    private widget.ComboBox FaktorNyeri;
    private widget.ComboBox FaktorObatSedatif;
    private widget.ComboBox FaseStroke;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox HambatanAfasia;
    private widget.ComboBox HambatanDisartria;
    private widget.ComboBox HambatanHemiparesis;
    private widget.ComboBox HambatanPenglihatanPendengaran;
    private widget.TextBox HasilSkrining;
    private widget.TextBox HubunganInforman;
    private widget.TextBox Informan;
    private widget.TextArea InformasiKeluarga;
    private widget.TextArea InterpretasiPemeriksa;
    private widget.TextBox Jk;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPetugas;
    private widget.ComboBox KeluhanBingungOrientasi;
    private widget.TextBox KeluhanLainnya;
    private widget.ComboBox KeluhanLupa;
    private widget.ComboBox KeluhanPerubahanPerilaku;
    private widget.ComboBox KeluhanSulitBicara;
    private widget.ComboBox KeluhanSulitPerhatian;
    private widget.ComboBox KeputusanTes;
    private widget.ComboBox Kesadaran;
    private widget.ComboBox Kesimpulan;
    private widget.TextBox KetKesadaran;
    private widget.TextBox KetKomunikasi;
    private widget.ComboBox Komunikasi;
    private widget.ComboBox Kontak;
    private widget.ComboBox Kooperatif;
    private widget.Label LCount;
    private widget.TextBox LamaSekolah;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnPenilaianFungsiKognitif;
    private widget.MenuItem MnPenilaianFungsiKognitifESign;
    private widget.MenuItem MnPenilaianFungsiKognitifSertisign;
    private widget.TextBox NmDokter;
    private widget.TextBox NmPetugas;
    private widget.TextArea OnsetKeluhan;
    private widget.TextBox Pendidikan;
    private widget.PasswordBox Phrase;
    private widget.ComboBox RanahAbstraksi;
    private widget.ComboBox RanahAtensi;
    private widget.ComboBox RanahBahasa;
    private widget.ComboBox RanahEksekutif;
    private widget.ComboBox RanahMemori;
    private widget.ComboBox RanahOrientasi;
    private widget.ComboBox RanahVisuospasial;
    private widget.ComboBox RencanaEdukasiKeluarga;
    private widget.ComboBox RencanaEvaluasiDokter;
    private widget.ComboBox RencanaEvaluasiReversibel;
    private widget.ComboBox RencanaNeuropsikologi;
    private widget.ComboBox RencanaRehabilitasiKognitif;
    private widget.ScrollPane Scroll;
    private widget.TextBox SensorikMotorik;
    private widget.ComboBox SkorAbstraksi;
    private widget.TextBox SkorAkhir;
    private widget.ComboBox SkorAtensi;
    private widget.ComboBox SkorBahasa;
    private widget.ComboBox SkorMemoriTertunda;
    private widget.ComboBox SkorOrientasi;
    private widget.ComboBox SkorPenamaan;
    private widget.ComboBox SkorVisuospasial;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabRawat;
    private widget.ComboBox TambahanPendidikan;
    private widget.TextBox TanggalKejadianStroke;
    private widget.TextBox TanggalRegistrasi;
    private widget.Tanggal TglAsuhan;
    private widget.TextBox TglLahir;
    private widget.TextBox TotalSkor;
    private widget.TextBox URLSertisign;
    private widget.TextBox WaktuEvaluasiUlang;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel100;
    private widget.Label jLabel101;
    private widget.Label jLabel102;
    private widget.Label jLabel103;
    private widget.Label jLabel104;
    private widget.Label jLabel105;
    private widget.Label jLabel106;
    private widget.Label jLabel107;
    private widget.Label jLabel108;
    private widget.Label jLabel109;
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
    private widget.Label jLabel47;
    private widget.Label jLabel48;
    private widget.Label jLabel50;
    private widget.Label jLabel51;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.PopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private widget.Label label11;
    private widget.Label label14;
    private widget.Label label15;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane4;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.pnd,bahasa_pasien.nama_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.tanggal,penilaian_awal_fungsi_kognitif_moca_ina.nip,petugas.nama,penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter,dokter.nm_dokter,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.lama_sekolah,penilaian_awal_fungsi_kognitif_moca_ina.dominan_tangan,penilaian_awal_fungsi_kognitif_moca_ina.informan,penilaian_awal_fungsi_kognitif_moca_ina.hubungan_informan,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_iskemik,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_hemoragik,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_demensia,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.onset_perjalanan_keluhan,penilaian_awal_fungsi_kognitif_moca_ina.tanggal_kejadian_stroke,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.fase_stroke,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_lupa,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_perhatian,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_bingung_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_bicara,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.keluhan_perubahan_perilaku,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_kognitif_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.faktor_nyeri,penilaian_awal_fungsi_kognitif_moca_ina.faktor_lelah_mengantuk,penilaian_awal_fungsi_kognitif_moca_ina.faktor_delirium_akut,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.faktor_gangguan_tidur,penilaian_awal_fungsi_kognitif_moca_ina.faktor_depresi_cemas,penilaian_awal_fungsi_kognitif_moca_ina.faktor_obat_sedatif,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_afasia,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_disartria,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.hambatan_hemiparesis,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_gangguan_penglihatan_pendengaran,penilaian_awal_fungsi_kognitif_moca_ina.catatan_kondisi,penilaian_awal_fungsi_kognitif_moca_ina.kesadaran,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_kesadaran,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.kooperatif,penilaian_awal_fungsi_kognitif_moca_ina.kontak,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.komunikasi,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_komunikasi,penilaian_awal_fungsi_kognitif_moca_ina.sensorik_motorik,penilaian_awal_fungsi_kognitif_moca_ina.keputusan_tes,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.alasan_keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.skor_visuospasial_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.catatan_visuospasial_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.skor_penamaan,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.skor_atensi,penilaian_awal_fungsi_kognitif_moca_ina.catatan_atensi,penilaian_awal_fungsi_kognitif_moca_ina.skor_bahasa,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.skor_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.catatan_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.skor_memori_tertunda,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.skor_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.catatan_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.total_skor_mentah,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.tambahan_pendidikan,penilaian_awal_fungsi_kognitif_moca_ina.skor_akhir,penilaian_awal_fungsi_kognitif_moca_ina.cut_off,penilaian_awal_fungsi_kognitif_moca_ina.acuan_cut_off,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.hasil_skrining,penilaian_awal_fungsi_kognitif_moca_ina.ranah_memori,penilaian_awal_fungsi_kognitif_moca_ina.ranah_atensi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_eksekutif,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.ranah_visuospasial,penilaian_awal_fungsi_kognitif_moca_ina.ranah_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.ranah_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_abstraksi,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.dampak_aktivitas_harian,penilaian_awal_fungsi_kognitif_moca_ina.contoh_dampak,penilaian_awal_fungsi_kognitif_moca_ina.informasi_keluarga,penilaian_awal_fungsi_kognitif_moca_ina.interpretasi_pemeriksa,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.kesimpulan,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_dokter,penilaian_awal_fungsi_kognitif_moca_ina.rencana_pemeriksaan_neuropsikologi,penilaian_awal_fungsi_kognitif_moca_ina.rencana_rehabilitasi_kognitif,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_penyebab_reversibel,penilaian_awal_fungsi_kognitif_moca_ina.rencana_edukasi_keluarga,penilaian_awal_fungsi_kognitif_moca_ina.waktu_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.alasan_evaluasi_ulang,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_instruksi "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                    "inner join penilaian_awal_fungsi_kognitif_moca_ina on reg_periksa.no_rawat=penilaian_awal_fungsi_kognitif_moca_ina.no_rawat inner join petugas on penilaian_awal_fungsi_kognitif_moca_ina.nip=petugas.nip "+
                    "inner join dokter on penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter=dokter.kd_dokter where penilaian_awal_fungsi_kognitif_moca_ina.tanggal between ? and ? "+
                    "order by penilaian_awal_fungsi_kognitif_moca_ina.tanggal"
                );
            }else{
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,"+
                    "pasien.tgl_lahir,pasien.pnd,bahasa_pasien.nama_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.tanggal,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.nip,petugas.nama,penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter,dokter.nm_dokter,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.lama_sekolah,penilaian_awal_fungsi_kognitif_moca_ina.dominan_tangan,penilaian_awal_fungsi_kognitif_moca_ina.informan,penilaian_awal_fungsi_kognitif_moca_ina.hubungan_informan,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_iskemik,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_stroke_hemoragik,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_demensia,penilaian_awal_fungsi_kognitif_moca_ina.diagnosis_lainnya,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.onset_perjalanan_keluhan,penilaian_awal_fungsi_kognitif_moca_ina.tanggal_kejadian_stroke,penilaian_awal_fungsi_kognitif_moca_ina.fase_stroke,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_lupa,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_perhatian,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_bingung_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_sulit_bicara,penilaian_awal_fungsi_kognitif_moca_ina.keluhan_perubahan_perilaku,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.keluhan_kognitif_lainnya,penilaian_awal_fungsi_kognitif_moca_ina.faktor_nyeri,penilaian_awal_fungsi_kognitif_moca_ina.faktor_lelah_mengantuk,penilaian_awal_fungsi_kognitif_moca_ina.faktor_delirium_akut,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.faktor_gangguan_tidur,penilaian_awal_fungsi_kognitif_moca_ina.faktor_depresi_cemas,penilaian_awal_fungsi_kognitif_moca_ina.faktor_obat_sedatif,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_afasia,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.hambatan_disartria,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_hemiparesis,penilaian_awal_fungsi_kognitif_moca_ina.hambatan_gangguan_penglihatan_pendengaran,penilaian_awal_fungsi_kognitif_moca_ina.catatan_kondisi,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.kesadaran,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_kesadaran,penilaian_awal_fungsi_kognitif_moca_ina.kooperatif,penilaian_awal_fungsi_kognitif_moca_ina.kontak,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.komunikasi,penilaian_awal_fungsi_kognitif_moca_ina.keterangan_komunikasi,penilaian_awal_fungsi_kognitif_moca_ina.sensorik_motorik,penilaian_awal_fungsi_kognitif_moca_ina.keputusan_tes,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.alasan_keputusan_tes,penilaian_awal_fungsi_kognitif_moca_ina.skor_visuospasial_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.catatan_visuospasial_eksekutif,penilaian_awal_fungsi_kognitif_moca_ina.skor_penamaan,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_penamaan,penilaian_awal_fungsi_kognitif_moca_ina.skor_atensi,penilaian_awal_fungsi_kognitif_moca_ina.catatan_atensi,penilaian_awal_fungsi_kognitif_moca_ina.skor_bahasa,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.skor_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.catatan_abstraksi,penilaian_awal_fungsi_kognitif_moca_ina.skor_memori_tertunda,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_memori_tertunda,penilaian_awal_fungsi_kognitif_moca_ina.skor_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.catatan_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.total_skor_mentah,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.tambahan_pendidikan,penilaian_awal_fungsi_kognitif_moca_ina.skor_akhir,penilaian_awal_fungsi_kognitif_moca_ina.cut_off,penilaian_awal_fungsi_kognitif_moca_ina.acuan_cut_off,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.hasil_skrining,penilaian_awal_fungsi_kognitif_moca_ina.ranah_memori,penilaian_awal_fungsi_kognitif_moca_ina.ranah_atensi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_eksekutif,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.ranah_visuospasial,penilaian_awal_fungsi_kognitif_moca_ina.ranah_bahasa,penilaian_awal_fungsi_kognitif_moca_ina.ranah_orientasi,penilaian_awal_fungsi_kognitif_moca_ina.ranah_abstraksi,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.dampak_aktivitas_harian,penilaian_awal_fungsi_kognitif_moca_ina.contoh_dampak,penilaian_awal_fungsi_kognitif_moca_ina.informasi_keluarga,penilaian_awal_fungsi_kognitif_moca_ina.interpretasi_pemeriksa,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.kesimpulan,penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_dokter,penilaian_awal_fungsi_kognitif_moca_ina.rencana_pemeriksaan_neuropsikologi,penilaian_awal_fungsi_kognitif_moca_ina.rencana_rehabilitasi_kognitif,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.rencana_evaluasi_penyebab_reversibel,penilaian_awal_fungsi_kognitif_moca_ina.rencana_edukasi_keluarga,penilaian_awal_fungsi_kognitif_moca_ina.waktu_evaluasi_ulang,penilaian_awal_fungsi_kognitif_moca_ina.alasan_evaluasi_ulang,"+
                    "penilaian_awal_fungsi_kognitif_moca_ina.catatan_instruksi "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                    "inner join penilaian_awal_fungsi_kognitif_moca_ina on reg_periksa.no_rawat=penilaian_awal_fungsi_kognitif_moca_ina.no_rawat inner join petugas on penilaian_awal_fungsi_kognitif_moca_ina.nip=petugas.nip "+
                    "inner join dokter on penilaian_awal_fungsi_kognitif_moca_ina.kd_dokter=dokter.kd_dokter where penilaian_awal_fungsi_kognitif_moca_ina.tanggal between ? and ? and "+
                    "(reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penilaian_awal_fungsi_kognitif_moca_ina.nip like ? or petugas.nama like ? or dokter.nm_dokter like ?) "+
                    "order by penilaian_awal_fungsi_kognitif_moca_ina.tanggal"
                );
            }

            try {
                if(TCari.getText().trim().equals("")){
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
                    ps.setString(8,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tgl_lahir"),
                        rs.getString("jk").replaceAll("L","Laki-Laki").replaceAll("P","Perempuan"),rs.getString("nip"),rs.getString("nama"),rs.getString("tanggal"),
                        rs.getString("kd_dokter"),rs.getString("nm_dokter"),rs.getString("pnd"),rs.getString("nama_bahasa"),
                        rs.getString("lama_sekolah"),rs.getString("dominan_tangan"),rs.getString("informan"),rs.getString("hubungan_informan"),
                        rs.getString("diagnosis_stroke_iskemik"),rs.getString("diagnosis_stroke_hemoragik"),rs.getString("diagnosis_demensia"),rs.getString("diagnosis_lainnya"),
                        rs.getString("onset_perjalanan_keluhan"),rs.getString("tanggal_kejadian_stroke"),rs.getString("fase_stroke"),rs.getString("keluhan_lupa"),
                        rs.getString("keluhan_sulit_perhatian"),rs.getString("keluhan_bingung_orientasi"),rs.getString("keluhan_sulit_bicara"),rs.getString("keluhan_perubahan_perilaku"),
                        rs.getString("keluhan_kognitif_lainnya"),rs.getString("faktor_nyeri"),rs.getString("faktor_lelah_mengantuk"),rs.getString("faktor_delirium_akut"),
                        rs.getString("faktor_gangguan_tidur"),rs.getString("faktor_depresi_cemas"),rs.getString("faktor_obat_sedatif"),rs.getString("hambatan_afasia"),
                        rs.getString("hambatan_disartria"),rs.getString("hambatan_hemiparesis"),rs.getString("hambatan_gangguan_penglihatan_pendengaran"),rs.getString("catatan_kondisi"),
                        rs.getString("kesadaran"),rs.getString("keterangan_kesadaran"),rs.getString("kooperatif"),rs.getString("kontak"),
                        rs.getString("komunikasi"),rs.getString("keterangan_komunikasi"),rs.getString("sensorik_motorik"),rs.getString("keputusan_tes"),
                        rs.getString("alasan_keputusan_tes"),rs.getString("skor_visuospasial_eksekutif"),rs.getString("catatan_visuospasial_eksekutif"),rs.getString("skor_penamaan"),
                        rs.getString("catatan_penamaan"),rs.getString("skor_atensi"),rs.getString("catatan_atensi"),rs.getString("skor_bahasa"),
                        rs.getString("catatan_bahasa"),rs.getString("skor_abstraksi"),rs.getString("catatan_abstraksi"),rs.getString("skor_memori_tertunda"),
                        rs.getString("catatan_memori_tertunda"),rs.getString("skor_orientasi"),rs.getString("catatan_orientasi"),rs.getString("total_skor_mentah"),
                        rs.getString("tambahan_pendidikan"),rs.getString("skor_akhir"),rs.getString("cut_off"),rs.getString("acuan_cut_off"),
                        rs.getString("hasil_skrining"),rs.getString("ranah_memori"),rs.getString("ranah_atensi"),rs.getString("ranah_eksekutif"),
                        rs.getString("ranah_visuospasial"),rs.getString("ranah_bahasa"),rs.getString("ranah_orientasi"),rs.getString("ranah_abstraksi"),
                        rs.getString("dampak_aktivitas_harian"),rs.getString("contoh_dampak"),rs.getString("informasi_keluarga"),rs.getString("interpretasi_pemeriksa"),
                        rs.getString("kesimpulan"),rs.getString("rencana_evaluasi_dokter"),rs.getString("rencana_pemeriksaan_neuropsikologi"),rs.getString("rencana_rehabilitasi_kognitif"),
                        rs.getString("rencana_evaluasi_penyebab_reversibel"),rs.getString("rencana_edukasi_keluarga"),rs.getString("waktu_evaluasi_ulang"),rs.getString("alasan_evaluasi_ulang"),
                        rs.getString("catatan_instruksi")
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
        LamaSekolah.setText("");
        DominanTangan.setSelectedIndex(0);
        Informan.setText("");
        HubunganInforman.setText("");
        DiagnosisStrokeIskemik.setSelectedIndex(0);
        DiagnosisStrokeHemoragik.setSelectedIndex(0);
        DiagnosisDemensia.setSelectedIndex(0);
        DiagnosisLainnya.setText("");
        OnsetKeluhan.setText("");
        TanggalKejadianStroke.setText("");
        FaseStroke.setSelectedIndex(0);
        KeluhanLupa.setSelectedIndex(0);
        KeluhanSulitPerhatian.setSelectedIndex(0);
        KeluhanBingungOrientasi.setSelectedIndex(0);
        KeluhanSulitBicara.setSelectedIndex(0);
        KeluhanPerubahanPerilaku.setSelectedIndex(0);
        KeluhanLainnya.setText("");
        FaktorNyeri.setSelectedIndex(0);
        FaktorLelahMengantuk.setSelectedIndex(0);
        FaktorDeliriumAkut.setSelectedIndex(0);
        FaktorGangguanTidur.setSelectedIndex(0);
        FaktorDepresiCemas.setSelectedIndex(0);
        FaktorObatSedatif.setSelectedIndex(0);
        HambatanAfasia.setSelectedIndex(0);
        HambatanDisartria.setSelectedIndex(0);
        HambatanHemiparesis.setSelectedIndex(0);
        HambatanPenglihatanPendengaran.setSelectedIndex(0);
        CatatanKondisi.setText("");
        Kesadaran.setSelectedIndex(0);
        KetKesadaran.setText("");
        Kooperatif.setSelectedIndex(0);
        Kontak.setSelectedIndex(0);
        Komunikasi.setSelectedIndex(0);
        KetKomunikasi.setText("");
        SensorikMotorik.setText("");
        KeputusanTes.setSelectedIndex(0);
        AlasanKeputusanTes.setText("");
        SkorVisuospasial.setSelectedIndex(0);
        CatatanVisuospasial.setText("");
        SkorPenamaan.setSelectedIndex(0);
        CatatanPenamaan.setText("");
        SkorAtensi.setSelectedIndex(0);
        CatatanAtensi.setText("");
        SkorBahasa.setSelectedIndex(0);
        CatatanBahasa.setText("");
        SkorAbstraksi.setSelectedIndex(0);
        CatatanAbstraksi.setText("");
        SkorMemoriTertunda.setSelectedIndex(0);
        CatatanMemoriTertunda.setText("");
        SkorOrientasi.setSelectedIndex(0);
        CatatanOrientasi.setText("");
        TotalSkor.setText("0");
        TambahanPendidikan.setSelectedIndex(0);
        SkorAkhir.setText("0");
        CutOff.setText("26");
        AcuanCutOff.setText("");
        HasilSkrining.setText("Di Bawah Cut-off");
        RanahMemori.setSelectedIndex(0);
        RanahAtensi.setSelectedIndex(0);
        RanahEksekutif.setSelectedIndex(0);
        RanahVisuospasial.setSelectedIndex(0);
        RanahBahasa.setSelectedIndex(0);
        RanahOrientasi.setSelectedIndex(0);
        RanahAbstraksi.setSelectedIndex(0);
        DampakAktivitas.setSelectedIndex(0);
        ContohDampak.setText("");
        InformasiKeluarga.setText("");
        InterpretasiPemeriksa.setText("");
        Kesimpulan.setSelectedIndex(0);
        RencanaEvaluasiDokter.setSelectedIndex(0);
        RencanaNeuropsikologi.setSelectedIndex(0);
        RencanaRehabilitasiKognitif.setSelectedIndex(0);
        RencanaEvaluasiReversibel.setSelectedIndex(0);
        RencanaEdukasiKeluarga.setSelectedIndex(0);
        WaktuEvaluasiUlang.setText("");
        AlasanEvaluasiUlang.setText("");
        CatatanInstruksi.setText("");
        TabRawat.setSelectedIndex(0);
        LamaSekolah.requestFocus();
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Pendidikan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            Bahasa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            LamaSekolah.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            DominanTangan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            Informan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            HubunganInforman.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            DiagnosisStrokeIskemik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            DiagnosisStrokeHemoragik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            DiagnosisDemensia.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            DiagnosisLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            OnsetKeluhan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            TanggalKejadianStroke.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            FaseStroke.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            KeluhanLupa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            KeluhanSulitPerhatian.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            KeluhanBingungOrientasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            KeluhanSulitBicara.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            KeluhanPerubahanPerilaku.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            KeluhanLainnya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            FaktorNyeri.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            FaktorLelahMengantuk.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            FaktorDeliriumAkut.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            FaktorGangguanTidur.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            FaktorDepresiCemas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),33).toString());
            FaktorObatSedatif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString());
            HambatanAfasia.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),35).toString());
            HambatanDisartria.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),36).toString());
            HambatanHemiparesis.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),37).toString());
            HambatanPenglihatanPendengaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),38).toString());
            CatatanKondisi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString());
            Kesadaran.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),40).toString());
            KetKesadaran.setText(tbObat.getValueAt(tbObat.getSelectedRow(),41).toString());
            Kooperatif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),42).toString());
            Kontak.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),43).toString());
            Komunikasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),44).toString());
            KetKomunikasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),45).toString());
            SensorikMotorik.setText(tbObat.getValueAt(tbObat.getSelectedRow(),46).toString());
            KeputusanTes.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),47).toString());
            AlasanKeputusanTes.setText(tbObat.getValueAt(tbObat.getSelectedRow(),48).toString());
            SkorVisuospasial.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),49).toString());
            CatatanVisuospasial.setText(tbObat.getValueAt(tbObat.getSelectedRow(),50).toString());
            SkorPenamaan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),51).toString());
            CatatanPenamaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),52).toString());
            SkorAtensi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),53).toString());
            CatatanAtensi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),54).toString());
            SkorBahasa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),55).toString());
            CatatanBahasa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),56).toString());
            SkorAbstraksi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),57).toString());
            CatatanAbstraksi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),58).toString());
            SkorMemoriTertunda.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),59).toString());
            CatatanMemoriTertunda.setText(tbObat.getValueAt(tbObat.getSelectedRow(),60).toString());
            SkorOrientasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),61).toString());
            CatatanOrientasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),62).toString());
            TotalSkor.setText(tbObat.getValueAt(tbObat.getSelectedRow(),63).toString());
            TambahanPendidikan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),64).toString());
            SkorAkhir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),65).toString());
            CutOff.setText(tbObat.getValueAt(tbObat.getSelectedRow(),66).toString());
            AcuanCutOff.setText(tbObat.getValueAt(tbObat.getSelectedRow(),67).toString());
            HasilSkrining.setText(tbObat.getValueAt(tbObat.getSelectedRow(),68).toString());
            RanahMemori.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),69).toString());
            RanahAtensi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),70).toString());
            RanahEksekutif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),71).toString());
            RanahVisuospasial.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),72).toString());
            RanahBahasa.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),73).toString());
            RanahOrientasi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),74).toString());
            RanahAbstraksi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),75).toString());
            DampakAktivitas.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),76).toString());
            ContohDampak.setText(tbObat.getValueAt(tbObat.getSelectedRow(),77).toString());
            InformasiKeluarga.setText(tbObat.getValueAt(tbObat.getSelectedRow(),78).toString());
            InterpretasiPemeriksa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),79).toString());
            Kesimpulan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),80).toString());
            RencanaEvaluasiDokter.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),81).toString());
            RencanaNeuropsikologi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),82).toString());
            RencanaRehabilitasiKognitif.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),83).toString());
            RencanaEvaluasiReversibel.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),84).toString());
            RencanaEdukasiKeluarga.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),85).toString());
            WaktuEvaluasiUlang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),86).toString());
            AlasanEvaluasiUlang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),87).toString());
            CatatanInstruksi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),88).toString());
            Valid.SetTgl2(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            TanggalRegistrasi.setText("");
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.pnd,bahasa_pasien.nama_bahasa,reg_periksa.tgl_registrasi,reg_periksa.jam_reg "+
                "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis inner join bahasa_pasien on bahasa_pasien.id=pasien.bahasa_pasien "+
                "where reg_periksa.no_rawat=?"
            );
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk").replaceAll("L","Laki-Laki").replaceAll("P","Perempuan"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    Pendidikan.setText(rs.getString("pnd"));
                    Bahasa.setText(rs.getString("nama_bahasa"));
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

    public void setNoRm(String norwt,Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);
        isRawat();
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_awal_fungsi_kognitif_moca_ina());
        BtnHapus.setEnabled(akses.getpenilaian_awal_fungsi_kognitif_moca_ina());
        BtnEdit.setEnabled(akses.getpenilaian_awal_fungsi_kognitif_moca_ina());
        BtnPrint.setEnabled(akses.getpenilaian_awal_fungsi_kognitif_moca_ina());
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

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_awal_fungsi_kognitif_moca_ina where no_rawat=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        if(Sequel.mengedittf("penilaian_awal_fungsi_kognitif_moca_ina","no_rawat=?","no_rawat=?,tanggal=?,nip=?,kd_dokter=?,lama_sekolah=?,dominan_tangan=?,"+
                "informan=?,hubungan_informan=?,diagnosis_stroke_iskemik=?,diagnosis_stroke_hemoragik=?,diagnosis_demensia=?,diagnosis_lainnya=?,"+
                "onset_perjalanan_keluhan=?,tanggal_kejadian_stroke=?,fase_stroke=?,keluhan_lupa=?,keluhan_sulit_perhatian=?,keluhan_bingung_orientasi=?,"+
                "keluhan_sulit_bicara=?,keluhan_perubahan_perilaku=?,keluhan_kognitif_lainnya=?,faktor_nyeri=?,faktor_lelah_mengantuk=?,faktor_delirium_akut=?,"+
                "faktor_gangguan_tidur=?,faktor_depresi_cemas=?,faktor_obat_sedatif=?,hambatan_afasia=?,hambatan_disartria=?,hambatan_hemiparesis=?,"+
                "hambatan_gangguan_penglihatan_pendengaran=?,catatan_kondisi=?,kesadaran=?,keterangan_kesadaran=?,kooperatif=?,kontak=?,"+
                "komunikasi=?,keterangan_komunikasi=?,sensorik_motorik=?,keputusan_tes=?,alasan_keputusan_tes=?,skor_visuospasial_eksekutif=?,"+
                "catatan_visuospasial_eksekutif=?,skor_penamaan=?,catatan_penamaan=?,skor_atensi=?,catatan_atensi=?,skor_bahasa=?,"+
                "catatan_bahasa=?,skor_abstraksi=?,catatan_abstraksi=?,skor_memori_tertunda=?,catatan_memori_tertunda=?,skor_orientasi=?,"+
                "catatan_orientasi=?,total_skor_mentah=?,tambahan_pendidikan=?,skor_akhir=?,cut_off=?,acuan_cut_off=?,"+
                "hasil_skrining=?,ranah_memori=?,ranah_atensi=?,ranah_eksekutif=?,ranah_visuospasial=?,ranah_bahasa=?,"+
                "ranah_orientasi=?,ranah_abstraksi=?,dampak_aktivitas_harian=?,contoh_dampak=?,informasi_keluarga=?,interpretasi_pemeriksa=?,"+
                "kesimpulan=?,rencana_evaluasi_dokter=?,rencana_pemeriksaan_neuropsikologi=?,rencana_rehabilitasi_kognitif=?,rencana_evaluasi_penyebab_reversibel=?,rencana_edukasi_keluarga=?,"+
                "waktu_evaluasi_ulang=?,alasan_evaluasi_ulang=?,catatan_instruksi=?",82,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdPetugas.getText(),KdDokter.getText(),
                LamaSekolah.getText(),DominanTangan.getSelectedItem().toString(),Informan.getText(),HubunganInforman.getText(),
                DiagnosisStrokeIskemik.getSelectedItem().toString(),DiagnosisStrokeHemoragik.getSelectedItem().toString(),DiagnosisDemensia.getSelectedItem().toString(),DiagnosisLainnya.getText(),
                OnsetKeluhan.getText(),TanggalKejadianStroke.getText(),FaseStroke.getSelectedItem().toString(),KeluhanLupa.getSelectedItem().toString(),
                KeluhanSulitPerhatian.getSelectedItem().toString(),KeluhanBingungOrientasi.getSelectedItem().toString(),KeluhanSulitBicara.getSelectedItem().toString(),KeluhanPerubahanPerilaku.getSelectedItem().toString(),
                KeluhanLainnya.getText(),FaktorNyeri.getSelectedItem().toString(),FaktorLelahMengantuk.getSelectedItem().toString(),FaktorDeliriumAkut.getSelectedItem().toString(),
                FaktorGangguanTidur.getSelectedItem().toString(),FaktorDepresiCemas.getSelectedItem().toString(),FaktorObatSedatif.getSelectedItem().toString(),HambatanAfasia.getSelectedItem().toString(),
                HambatanDisartria.getSelectedItem().toString(),HambatanHemiparesis.getSelectedItem().toString(),HambatanPenglihatanPendengaran.getSelectedItem().toString(),CatatanKondisi.getText(),
                Kesadaran.getSelectedItem().toString(),KetKesadaran.getText(),Kooperatif.getSelectedItem().toString(),Kontak.getSelectedItem().toString(),
                Komunikasi.getSelectedItem().toString(),KetKomunikasi.getText(),SensorikMotorik.getText(),KeputusanTes.getSelectedItem().toString(),
                AlasanKeputusanTes.getText(),SkorVisuospasial.getSelectedItem().toString(),CatatanVisuospasial.getText(),SkorPenamaan.getSelectedItem().toString(),
                CatatanPenamaan.getText(),SkorAtensi.getSelectedItem().toString(),CatatanAtensi.getText(),SkorBahasa.getSelectedItem().toString(),
                CatatanBahasa.getText(),SkorAbstraksi.getSelectedItem().toString(),CatatanAbstraksi.getText(),SkorMemoriTertunda.getSelectedItem().toString(),
                CatatanMemoriTertunda.getText(),SkorOrientasi.getSelectedItem().toString(),CatatanOrientasi.getText(),TotalSkor.getText(),
                TambahanPendidikan.getSelectedItem().toString(),SkorAkhir.getText(),CutOff.getText(),AcuanCutOff.getText(),
                HasilSkrining.getText(),RanahMemori.getSelectedItem().toString(),RanahAtensi.getSelectedItem().toString(),RanahEksekutif.getSelectedItem().toString(),
                RanahVisuospasial.getSelectedItem().toString(),RanahBahasa.getSelectedItem().toString(),RanahOrientasi.getSelectedItem().toString(),RanahAbstraksi.getSelectedItem().toString(),
                DampakAktivitas.getSelectedItem().toString(),ContohDampak.getText(),InformasiKeluarga.getText(),InterpretasiPemeriksa.getText(),
                Kesimpulan.getSelectedItem().toString(),RencanaEvaluasiDokter.getSelectedItem().toString(),RencanaNeuropsikologi.getSelectedItem().toString(),RencanaRehabilitasiKognitif.getSelectedItem().toString(),
                RencanaEvaluasiReversibel.getSelectedItem().toString(),RencanaEdukasiKeluarga.getSelectedItem().toString(),WaktuEvaluasiUlang.getText(),AlasanEvaluasiUlang.getText(),
                CatatanInstruksi.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
               tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
               tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
               tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
               tbObat.setValueAt(TglLahir.getText(),tbObat.getSelectedRow(),3);
               tbObat.setValueAt(Jk.getText(),tbObat.getSelectedRow(),4);
               tbObat.setValueAt(KdPetugas.getText(),tbObat.getSelectedRow(),5);
               tbObat.setValueAt(NmPetugas.getText(),tbObat.getSelectedRow(),6);
               tbObat.setValueAt(Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),tbObat.getSelectedRow(),7);
               tbObat.setValueAt(KdDokter.getText(),tbObat.getSelectedRow(),8);
               tbObat.setValueAt(NmDokter.getText(),tbObat.getSelectedRow(),9);
               tbObat.setValueAt(Pendidikan.getText(),tbObat.getSelectedRow(),10);
               tbObat.setValueAt(Bahasa.getText(),tbObat.getSelectedRow(),11);
               tbObat.setValueAt(LamaSekolah.getText(),tbObat.getSelectedRow(),12);
               tbObat.setValueAt(DominanTangan.getSelectedItem().toString(),tbObat.getSelectedRow(),13);
               tbObat.setValueAt(Informan.getText(),tbObat.getSelectedRow(),14);
               tbObat.setValueAt(HubunganInforman.getText(),tbObat.getSelectedRow(),15);
               tbObat.setValueAt(DiagnosisStrokeIskemik.getSelectedItem().toString(),tbObat.getSelectedRow(),16);
               tbObat.setValueAt(DiagnosisStrokeHemoragik.getSelectedItem().toString(),tbObat.getSelectedRow(),17);
               tbObat.setValueAt(DiagnosisDemensia.getSelectedItem().toString(),tbObat.getSelectedRow(),18);
               tbObat.setValueAt(DiagnosisLainnya.getText(),tbObat.getSelectedRow(),19);
               tbObat.setValueAt(OnsetKeluhan.getText(),tbObat.getSelectedRow(),20);
               tbObat.setValueAt(TanggalKejadianStroke.getText(),tbObat.getSelectedRow(),21);
               tbObat.setValueAt(FaseStroke.getSelectedItem().toString(),tbObat.getSelectedRow(),22);
               tbObat.setValueAt(KeluhanLupa.getSelectedItem().toString(),tbObat.getSelectedRow(),23);
               tbObat.setValueAt(KeluhanSulitPerhatian.getSelectedItem().toString(),tbObat.getSelectedRow(),24);
               tbObat.setValueAt(KeluhanBingungOrientasi.getSelectedItem().toString(),tbObat.getSelectedRow(),25);
               tbObat.setValueAt(KeluhanSulitBicara.getSelectedItem().toString(),tbObat.getSelectedRow(),26);
               tbObat.setValueAt(KeluhanPerubahanPerilaku.getSelectedItem().toString(),tbObat.getSelectedRow(),27);
               tbObat.setValueAt(KeluhanLainnya.getText(),tbObat.getSelectedRow(),28);
               tbObat.setValueAt(FaktorNyeri.getSelectedItem().toString(),tbObat.getSelectedRow(),29);
               tbObat.setValueAt(FaktorLelahMengantuk.getSelectedItem().toString(),tbObat.getSelectedRow(),30);
               tbObat.setValueAt(FaktorDeliriumAkut.getSelectedItem().toString(),tbObat.getSelectedRow(),31);
               tbObat.setValueAt(FaktorGangguanTidur.getSelectedItem().toString(),tbObat.getSelectedRow(),32);
               tbObat.setValueAt(FaktorDepresiCemas.getSelectedItem().toString(),tbObat.getSelectedRow(),33);
               tbObat.setValueAt(FaktorObatSedatif.getSelectedItem().toString(),tbObat.getSelectedRow(),34);
               tbObat.setValueAt(HambatanAfasia.getSelectedItem().toString(),tbObat.getSelectedRow(),35);
               tbObat.setValueAt(HambatanDisartria.getSelectedItem().toString(),tbObat.getSelectedRow(),36);
               tbObat.setValueAt(HambatanHemiparesis.getSelectedItem().toString(),tbObat.getSelectedRow(),37);
               tbObat.setValueAt(HambatanPenglihatanPendengaran.getSelectedItem().toString(),tbObat.getSelectedRow(),38);
               tbObat.setValueAt(CatatanKondisi.getText(),tbObat.getSelectedRow(),39);
               tbObat.setValueAt(Kesadaran.getSelectedItem().toString(),tbObat.getSelectedRow(),40);
               tbObat.setValueAt(KetKesadaran.getText(),tbObat.getSelectedRow(),41);
               tbObat.setValueAt(Kooperatif.getSelectedItem().toString(),tbObat.getSelectedRow(),42);
               tbObat.setValueAt(Kontak.getSelectedItem().toString(),tbObat.getSelectedRow(),43);
               tbObat.setValueAt(Komunikasi.getSelectedItem().toString(),tbObat.getSelectedRow(),44);
               tbObat.setValueAt(KetKomunikasi.getText(),tbObat.getSelectedRow(),45);
               tbObat.setValueAt(SensorikMotorik.getText(),tbObat.getSelectedRow(),46);
               tbObat.setValueAt(KeputusanTes.getSelectedItem().toString(),tbObat.getSelectedRow(),47);
               tbObat.setValueAt(AlasanKeputusanTes.getText(),tbObat.getSelectedRow(),48);
               tbObat.setValueAt(SkorVisuospasial.getSelectedItem().toString(),tbObat.getSelectedRow(),49);
               tbObat.setValueAt(CatatanVisuospasial.getText(),tbObat.getSelectedRow(),50);
               tbObat.setValueAt(SkorPenamaan.getSelectedItem().toString(),tbObat.getSelectedRow(),51);
               tbObat.setValueAt(CatatanPenamaan.getText(),tbObat.getSelectedRow(),52);
               tbObat.setValueAt(SkorAtensi.getSelectedItem().toString(),tbObat.getSelectedRow(),53);
               tbObat.setValueAt(CatatanAtensi.getText(),tbObat.getSelectedRow(),54);
               tbObat.setValueAt(SkorBahasa.getSelectedItem().toString(),tbObat.getSelectedRow(),55);
               tbObat.setValueAt(CatatanBahasa.getText(),tbObat.getSelectedRow(),56);
               tbObat.setValueAt(SkorAbstraksi.getSelectedItem().toString(),tbObat.getSelectedRow(),57);
               tbObat.setValueAt(CatatanAbstraksi.getText(),tbObat.getSelectedRow(),58);
               tbObat.setValueAt(SkorMemoriTertunda.getSelectedItem().toString(),tbObat.getSelectedRow(),59);
               tbObat.setValueAt(CatatanMemoriTertunda.getText(),tbObat.getSelectedRow(),60);
               tbObat.setValueAt(SkorOrientasi.getSelectedItem().toString(),tbObat.getSelectedRow(),61);
               tbObat.setValueAt(CatatanOrientasi.getText(),tbObat.getSelectedRow(),62);
               tbObat.setValueAt(TotalSkor.getText(),tbObat.getSelectedRow(),63);
               tbObat.setValueAt(TambahanPendidikan.getSelectedItem().toString(),tbObat.getSelectedRow(),64);
               tbObat.setValueAt(SkorAkhir.getText(),tbObat.getSelectedRow(),65);
               tbObat.setValueAt(CutOff.getText(),tbObat.getSelectedRow(),66);
               tbObat.setValueAt(AcuanCutOff.getText(),tbObat.getSelectedRow(),67);
               tbObat.setValueAt(HasilSkrining.getText(),tbObat.getSelectedRow(),68);
               tbObat.setValueAt(RanahMemori.getSelectedItem().toString(),tbObat.getSelectedRow(),69);
               tbObat.setValueAt(RanahAtensi.getSelectedItem().toString(),tbObat.getSelectedRow(),70);
               tbObat.setValueAt(RanahEksekutif.getSelectedItem().toString(),tbObat.getSelectedRow(),71);
               tbObat.setValueAt(RanahVisuospasial.getSelectedItem().toString(),tbObat.getSelectedRow(),72);
               tbObat.setValueAt(RanahBahasa.getSelectedItem().toString(),tbObat.getSelectedRow(),73);
               tbObat.setValueAt(RanahOrientasi.getSelectedItem().toString(),tbObat.getSelectedRow(),74);
               tbObat.setValueAt(RanahAbstraksi.getSelectedItem().toString(),tbObat.getSelectedRow(),75);
               tbObat.setValueAt(DampakAktivitas.getSelectedItem().toString(),tbObat.getSelectedRow(),76);
               tbObat.setValueAt(ContohDampak.getText(),tbObat.getSelectedRow(),77);
               tbObat.setValueAt(InformasiKeluarga.getText(),tbObat.getSelectedRow(),78);
               tbObat.setValueAt(InterpretasiPemeriksa.getText(),tbObat.getSelectedRow(),79);
               tbObat.setValueAt(Kesimpulan.getSelectedItem().toString(),tbObat.getSelectedRow(),80);
               tbObat.setValueAt(RencanaEvaluasiDokter.getSelectedItem().toString(),tbObat.getSelectedRow(),81);
               tbObat.setValueAt(RencanaNeuropsikologi.getSelectedItem().toString(),tbObat.getSelectedRow(),82);
               tbObat.setValueAt(RencanaRehabilitasiKognitif.getSelectedItem().toString(),tbObat.getSelectedRow(),83);
               tbObat.setValueAt(RencanaEvaluasiReversibel.getSelectedItem().toString(),tbObat.getSelectedRow(),84);
               tbObat.setValueAt(RencanaEdukasiKeluarga.getSelectedItem().toString(),tbObat.getSelectedRow(),85);
               tbObat.setValueAt(WaktuEvaluasiUlang.getText(),tbObat.getSelectedRow(),86);
               tbObat.setValueAt(AlasanEvaluasiUlang.getText(),tbObat.getSelectedRow(),87);
               tbObat.setValueAt(CatatanInstruksi.getText(),tbObat.getSelectedRow(),88);
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }

    private void simpan() {
        if(Sequel.menyimpantf("penilaian_awal_fungsi_kognitif_moca_ina","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','','',''","No.Rawat",81,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),KdPetugas.getText(),KdDokter.getText(),
                LamaSekolah.getText(),DominanTangan.getSelectedItem().toString(),Informan.getText(),HubunganInforman.getText(),
                DiagnosisStrokeIskemik.getSelectedItem().toString(),DiagnosisStrokeHemoragik.getSelectedItem().toString(),DiagnosisDemensia.getSelectedItem().toString(),DiagnosisLainnya.getText(),
                OnsetKeluhan.getText(),TanggalKejadianStroke.getText(),FaseStroke.getSelectedItem().toString(),KeluhanLupa.getSelectedItem().toString(),
                KeluhanSulitPerhatian.getSelectedItem().toString(),KeluhanBingungOrientasi.getSelectedItem().toString(),KeluhanSulitBicara.getSelectedItem().toString(),KeluhanPerubahanPerilaku.getSelectedItem().toString(),
                KeluhanLainnya.getText(),FaktorNyeri.getSelectedItem().toString(),FaktorLelahMengantuk.getSelectedItem().toString(),FaktorDeliriumAkut.getSelectedItem().toString(),
                FaktorGangguanTidur.getSelectedItem().toString(),FaktorDepresiCemas.getSelectedItem().toString(),FaktorObatSedatif.getSelectedItem().toString(),HambatanAfasia.getSelectedItem().toString(),
                HambatanDisartria.getSelectedItem().toString(),HambatanHemiparesis.getSelectedItem().toString(),HambatanPenglihatanPendengaran.getSelectedItem().toString(),CatatanKondisi.getText(),
                Kesadaran.getSelectedItem().toString(),KetKesadaran.getText(),Kooperatif.getSelectedItem().toString(),Kontak.getSelectedItem().toString(),
                Komunikasi.getSelectedItem().toString(),KetKomunikasi.getText(),SensorikMotorik.getText(),KeputusanTes.getSelectedItem().toString(),
                AlasanKeputusanTes.getText(),SkorVisuospasial.getSelectedItem().toString(),CatatanVisuospasial.getText(),SkorPenamaan.getSelectedItem().toString(),
                CatatanPenamaan.getText(),SkorAtensi.getSelectedItem().toString(),CatatanAtensi.getText(),SkorBahasa.getSelectedItem().toString(),
                CatatanBahasa.getText(),SkorAbstraksi.getSelectedItem().toString(),CatatanAbstraksi.getText(),SkorMemoriTertunda.getSelectedItem().toString(),
                CatatanMemoriTertunda.getText(),SkorOrientasi.getSelectedItem().toString(),CatatanOrientasi.getText(),TotalSkor.getText(),
                TambahanPendidikan.getSelectedItem().toString(),SkorAkhir.getText(),CutOff.getText(),AcuanCutOff.getText(),
                HasilSkrining.getText(),RanahMemori.getSelectedItem().toString(),RanahAtensi.getSelectedItem().toString(),RanahEksekutif.getSelectedItem().toString(),
                RanahVisuospasial.getSelectedItem().toString(),RanahBahasa.getSelectedItem().toString(),RanahOrientasi.getSelectedItem().toString(),RanahAbstraksi.getSelectedItem().toString(),
                DampakAktivitas.getSelectedItem().toString(),ContohDampak.getText(),InformasiKeluarga.getText(),InterpretasiPemeriksa.getText(),
                Kesimpulan.getSelectedItem().toString(),RencanaEvaluasiDokter.getSelectedItem().toString(),RencanaNeuropsikologi.getSelectedItem().toString(),RencanaRehabilitasiKognitif.getSelectedItem().toString(),
                RencanaEvaluasiReversibel.getSelectedItem().toString(),RencanaEdukasiKeluarga.getSelectedItem().toString(),WaktuEvaluasiUlang.getText(),AlasanEvaluasiUlang.getText(),
                CatatanInstruksi.getText()
            })==true){
                tabMode.addRow(new Object[]{
                    TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),
                    Jk.getText(),KdPetugas.getText(),NmPetugas.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+"")+" "+TglAsuhan.getSelectedItem().toString().substring(11,19),
                    KdDokter.getText(),NmDokter.getText(),Pendidikan.getText(),Bahasa.getText(),
                    LamaSekolah.getText(),DominanTangan.getSelectedItem().toString(),Informan.getText(),HubunganInforman.getText(),
                    DiagnosisStrokeIskemik.getSelectedItem().toString(),DiagnosisStrokeHemoragik.getSelectedItem().toString(),DiagnosisDemensia.getSelectedItem().toString(),DiagnosisLainnya.getText(),
                    OnsetKeluhan.getText(),TanggalKejadianStroke.getText(),FaseStroke.getSelectedItem().toString(),KeluhanLupa.getSelectedItem().toString(),
                    KeluhanSulitPerhatian.getSelectedItem().toString(),KeluhanBingungOrientasi.getSelectedItem().toString(),KeluhanSulitBicara.getSelectedItem().toString(),KeluhanPerubahanPerilaku.getSelectedItem().toString(),
                    KeluhanLainnya.getText(),FaktorNyeri.getSelectedItem().toString(),FaktorLelahMengantuk.getSelectedItem().toString(),FaktorDeliriumAkut.getSelectedItem().toString(),
                    FaktorGangguanTidur.getSelectedItem().toString(),FaktorDepresiCemas.getSelectedItem().toString(),FaktorObatSedatif.getSelectedItem().toString(),HambatanAfasia.getSelectedItem().toString(),
                    HambatanDisartria.getSelectedItem().toString(),HambatanHemiparesis.getSelectedItem().toString(),HambatanPenglihatanPendengaran.getSelectedItem().toString(),CatatanKondisi.getText(),
                    Kesadaran.getSelectedItem().toString(),KetKesadaran.getText(),Kooperatif.getSelectedItem().toString(),Kontak.getSelectedItem().toString(),
                    Komunikasi.getSelectedItem().toString(),KetKomunikasi.getText(),SensorikMotorik.getText(),KeputusanTes.getSelectedItem().toString(),
                    AlasanKeputusanTes.getText(),SkorVisuospasial.getSelectedItem().toString(),CatatanVisuospasial.getText(),SkorPenamaan.getSelectedItem().toString(),
                    CatatanPenamaan.getText(),SkorAtensi.getSelectedItem().toString(),CatatanAtensi.getText(),SkorBahasa.getSelectedItem().toString(),
                    CatatanBahasa.getText(),SkorAbstraksi.getSelectedItem().toString(),CatatanAbstraksi.getText(),SkorMemoriTertunda.getSelectedItem().toString(),
                    CatatanMemoriTertunda.getText(),SkorOrientasi.getSelectedItem().toString(),CatatanOrientasi.getText(),TotalSkor.getText(),
                    TambahanPendidikan.getSelectedItem().toString(),SkorAkhir.getText(),CutOff.getText(),AcuanCutOff.getText(),
                    HasilSkrining.getText(),RanahMemori.getSelectedItem().toString(),RanahAtensi.getSelectedItem().toString(),RanahEksekutif.getSelectedItem().toString(),
                    RanahVisuospasial.getSelectedItem().toString(),RanahBahasa.getSelectedItem().toString(),RanahOrientasi.getSelectedItem().toString(),RanahAbstraksi.getSelectedItem().toString(),
                    DampakAktivitas.getSelectedItem().toString(),ContohDampak.getText(),InformasiKeluarga.getText(),InterpretasiPemeriksa.getText(),
                    Kesimpulan.getSelectedItem().toString(),RencanaEvaluasiDokter.getSelectedItem().toString(),RencanaNeuropsikologi.getSelectedItem().toString(),RencanaRehabilitasiKognitif.getSelectedItem().toString(),
                    RencanaEvaluasiReversibel.getSelectedItem().toString(),RencanaEdukasiKeluarga.getSelectedItem().toString(),WaktuEvaluasiUlang.getText(),AlasanEvaluasiUlang.getText(),
                    CatatanInstruksi.getText()
                });
                LCount.setText(""+tabMode.getRowCount());
                emptTeks();
        }
    }

    private void isTotal() {
        try {
            skor=SkorVisuospasial.getSelectedIndex()+SkorPenamaan.getSelectedIndex()+SkorAtensi.getSelectedIndex()+SkorBahasa.getSelectedIndex()+SkorAbstraksi.getSelectedIndex()+SkorMemoriTertunda.getSelectedIndex()+SkorOrientasi.getSelectedIndex();
            TotalSkor.setText(""+skor);
            skor=skor+TambahanPendidikan.getSelectedIndex();
            if(skor>30){
                skor=30;
            }
            SkorAkhir.setText(""+skor);
            if(KeputusanTes.getSelectedItem().toString().equals("Ditunda/Tidak Dapat Dinilai")){
                HasilSkrining.setText("Tidak Dapat Diinterpretasi");
            }else if(skor>=Integer.parseInt(CutOff.getText().trim())){
                HasilSkrining.setText("Dalam Rentang Normal");
            }else{
                HasilSkrining.setText("Di Bawah Cut-off");
            }
        } catch (Exception e) {
            HasilSkrining.setText("Tidak Dapat Diinterpretasi");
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
        executor.shutdownNow();
        if(petugas!=null){
            petugas.dispose();
        }
        if(dokter!=null){
            dokter.dispose();
        }
        super.dispose();
    }
}
