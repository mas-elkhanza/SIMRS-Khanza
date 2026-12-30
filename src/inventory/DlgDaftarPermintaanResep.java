package inventory;
import bridging.ApotekBPJSInputResepObat;
import bridging.BPJSDataSEP;
import fungsi.BackgroundMusic;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import fungsi.lokasidepoutama;
import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;
import permintaan.DlgPermintaanPelayananInformasiObat;
import rekammedis.RMKonselingFarmasi;
import rekammedis.RMRiwayatPerawatan;
import simrskhanza.DlgCariBangsal;
import simrskhanza.DlgCariPoli;
import simrskhanza.DlgInputResepPulang;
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

public class DlgDaftarPermintaanResep extends javax.swing.JDialog {
    private Timer timerJam;
    private final DefaultTableModel tabMode,tabMode2,tabMode3,tabMode4,tabMode5,tabMode6,tabMode7,tabMode8;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String json="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps,ps2,ps3;
    private ResultSet rs,rs2,rs3;
    private RMRiwayatPerawatan resume;
    private DlgPemberianObat pemberianobat;
    private DlgPiutang piutangjual;
    private InventoryTelaahResep telaahresep;
    private InventoryResepLuar resepluar;
    private RMKonselingFarmasi konselingfamasi;
    private DlgPermintaanPelayananInformasiObat pio;
    private BPJSDataSEP datasep;
    private ApotekBPJSInputResepObat apol;
    private DlgCariObat obatralan;
    private DlgCariObat2 obatranap;
    private DlgInputStokPasien stokpasien;
    private DlgInputResepPulang reseppulang;
    private String bangsal="",aktifkanparsial="no",kamar="",alarm="",DEPOAKTIFOBAT="",rincianobat="",
            formalarm="",nol_detik,detik,NoResep="",TglPeresepan="",JamPeresepan="",finger="",
            NoRawat="",NoRM="",Pasien="",DokterPeresep="",Status="",KodeDokter="",Ruang="",KodeRuang="";
    private int jmlparsial=0,nilai_detik,resepbaru=0,i=0,baris=0;
    private BackgroundMusic music;
    private boolean aktif=false,semua,ceksukses=false;
    private DlgCariDokter dokter;
    private DlgCariPoli poli;
    private DlgCariBangsal ruang;
    
    /** Creates new form 
     * @param parent
     * @param modal */
    public DlgDaftarPermintaanResep(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);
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
        
        tabMode=new DefaultTableModel(null,new Object[]{
                "No.Resep","Tgl.Peresepan","Jam Peresepan","No.Rawat","No.RM","Pasien & Tanggal Lahir","Dokter Peresep",
                "Status","Kode Dokter","Poli/Unit","Kode Poli","Jenis Bayar","Tgl.Validasi","Jam Validasi",
                "Tgl.Penyerahan","Jam Penyerahan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbResepRalan.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbResepRalan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbResepRalan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i <16; i++) {
            TableColumn column = tbResepRalan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(75);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(85);
            }else if(i==3){
                column.setPreferredWidth(105);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(190);
            }else if(i==6){
                column.setPreferredWidth(190);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==9){
                column.setPreferredWidth(140);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(120);
            }else if(i==12){
                column.setPreferredWidth(65);
            }else if(i==13){
                column.setPreferredWidth(70);
            }else if(i==14){
                column.setPreferredWidth(85);
            }else if(i==15){
                column.setPreferredWidth(90);
            }
        }
        tbResepRalan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new Object[]{
                "No.Resep","Tgl.Resep","Poli/Unit","Status","Pasien & Tanggal Lahir","Dokter Peresep"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDetailResepRalan.setModel(tabMode2);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbDetailResepRalan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDetailResepRalan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbDetailResepRalan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(75);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(350);
            }else if(i==5){
                column.setPreferredWidth(190);
            }
        }
        tbDetailResepRalan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode3=new DefaultTableModel(null,new Object[]{
                "No.Resep","Tgl.Peresepan","Jam Peresepan","No.Rawat","No.RM","Pasien & Tanggal Lahir","Dokter Peresep",
                "Status","Kode Dokter","Ruang/Kamar","Kode Bangsal","Jenis Bayar","Tgl.Validasi","Jam Validasi"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbResepRanap.setModel(tabMode3);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbResepRanap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbResepRanap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i <14; i++) {
            TableColumn column = tbResepRanap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(75);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(85);
            }else if(i==3){
                column.setPreferredWidth(105);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(190);
            }else if(i==6){
                column.setPreferredWidth(190);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==9){
                column.setPreferredWidth(140);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(120);
            }else if(i==12){
                column.setPreferredWidth(65);
            }else if(i==13){
                column.setPreferredWidth(70);
            }
        }
        tbResepRanap.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode4=new DefaultTableModel(null,new Object[]{
                "No.Resep","Tgl.Resep","Ruang/Kamar","Status","Pasien & Tanggal Lahir","Dokter Peresep"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDetailResepRanap.setModel(tabMode4);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbDetailResepRanap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDetailResepRanap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbDetailResepRanap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(75);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(350);
            }else if(i==5){
                column.setPreferredWidth(190);
            }
        }
        tbDetailResepRanap.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode5=new DefaultTableModel(null,new Object[]{
                "No.Permintaan","Tanggal","Jam","No.Rawat","No.RM","Pasien & Tanggal Lahir","Dokter Yang Meminta",
                "Status","Kode Dokter","Ruang/Kamar","Kode Bangsal","Jenis Bayar"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPermintaanStok.setModel(tabMode5);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbPermintaanStok.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPermintaanStok.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i <12; i++) {
            TableColumn column = tbPermintaanStok.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(95);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(85);
            }else if(i==3){
                column.setPreferredWidth(105);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(190);
            }else if(i==6){
                column.setPreferredWidth(190);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==9){
                column.setPreferredWidth(140);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(120);
            }
        }
        tbPermintaanStok.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode6=new DefaultTableModel(null,new Object[]{
                "No.Permintaan","Tanggal","Ruang/Kamar","Status","Pasien & Tanggal Lahir","Dokter Yang Meminta"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDetailPermintaanStok.setModel(tabMode6);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbDetailPermintaanStok.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDetailPermintaanStok.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbDetailPermintaanStok.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(95);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(350);
            }else if(i==5){
                column.setPreferredWidth(1030);
            }
        }
        tbDetailPermintaanStok.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode7=new DefaultTableModel(null,new Object[]{
                "No.Permintaan","Tanggal","Jam","No.Rawat","No.RM","Pasien & Tanggal Lahir","Dokter Yang Meminta",
                "Status","Kode Dokter","Ruang/Kamar","Kode Bangsal","Jenis Bayar"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPermintaanResepPulang.setModel(tabMode7);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbPermintaanResepPulang.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPermintaanResepPulang.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i <12; i++) {
            TableColumn column = tbPermintaanResepPulang.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(95);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(85);
            }else if(i==3){
                column.setPreferredWidth(105);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(190);
            }else if(i==6){
                column.setPreferredWidth(190);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==9){
                column.setPreferredWidth(140);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(120);
            }
        }
        tbPermintaanResepPulang.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode8=new DefaultTableModel(null,new Object[]{
                "No.Permintaan","Tanggal","Ruang/Kamar","Status","Pasien & Tanggal Lahir","Dokter Yang Meminta"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDetailPermintaanResepPulang.setModel(tabMode8);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbDetailPermintaanResepPulang.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDetailPermintaanResepPulang.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 6; i++) {
            TableColumn column = tbDetailPermintaanResepPulang.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(95);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setPreferredWidth(100);
            }else if(i==4){
                column.setPreferredWidth(350);
            }else if(i==5){
                column.setPreferredWidth(270);
            }
        }
        tbDetailPermintaanResepPulang.setDefaultRenderer(Object.class, new WarnaTable());
        
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        
        try {
            aktifkanparsial=koneksiDB.AKTIFKANBILLINGPARSIAL();
            alarm=koneksiDB.ALARMAPOTEK();
            formalarm=koneksiDB.FORMALARMAPOTEK();
        } catch (Exception ex) {
            aktifkanparsial="no";
            alarm="no";
            formalarm="ralan + ranap";
        }
        
        if(alarm.equals("yes")){
            jam();
        }
        
        try {
            DEPOAKTIFOBAT = koneksiDB.DEPOAKTIFOBAT();
        } catch (Exception e) {
            System.out.println("E : "+e);
            DEPOAKTIFOBAT = "";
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
        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N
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
        jPanel2 = new javax.swing.JPanel();
        panelisi2 = new widget.panelisi();
        jLabel20 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel12 = new widget.Label();
        cmbStatus = new widget.ComboBox();
        label9 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        panelisi1 = new widget.panelisi();
        BtnTambah = new widget.Button();
        BtnEdit = new widget.Button();
        BtnHapus = new widget.Button();
        BtnPenyerahan = new widget.Button();
        BtnPrint = new widget.Button();
        BtnRekap = new widget.Button();
        label10 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        TabPilihRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        TabRawatJalan = new widget.TabPane();
        scrollPane1 = new widget.ScrollPane();
        tbResepRalan = new widget.Table();
        scrollPane2 = new widget.ScrollPane();
        tbDetailResepRalan = new widget.Table();
        panelGlass8 = new widget.panelisi();
        jLabel14 = new widget.Label();
        CrDokter = new widget.TextBox();
        BtnSeek3 = new widget.Button();
        jLabel16 = new widget.Label();
        CrPoli = new widget.TextBox();
        BtnSeek4 = new widget.Button();
        internalFrame3 = new widget.InternalFrame();
        TabRawatInap = new widget.TabPane();
        scrollPane3 = new widget.ScrollPane();
        tbResepRanap = new widget.Table();
        scrollPane4 = new widget.ScrollPane();
        tbDetailResepRanap = new widget.Table();
        scrollPane5 = new widget.ScrollPane();
        tbPermintaanStok = new widget.Table();
        scrollPane6 = new widget.ScrollPane();
        tbDetailPermintaanStok = new widget.Table();
        scrollPane7 = new widget.ScrollPane();
        tbPermintaanResepPulang = new widget.Table();
        scrollPane8 = new widget.ScrollPane();
        tbDetailPermintaanResepPulang = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel15 = new widget.Label();
        CrDokter2 = new widget.TextBox();
        BtnSeek5 = new widget.Button();
        jLabel17 = new widget.Label();
        Kamar = new widget.TextBox();
        BtnSeek6 = new widget.Button();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        ScrollMenu = new widget.ScrollPane();
        FormMenu = new widget.PanelBiasa();
        BtnRiwayat = new widget.Button();
        BtnPemberianObat = new widget.Button();
        BtnPiutangObat = new widget.Button();
        BtnTelaahResep = new widget.Button();
        BtnResepAwal = new widget.Button();
        BtnResepLuar = new widget.Button();
        BtnKonselingFarmasi = new widget.Button();
        BtnInformasiObat = new widget.Button();
        BtnSEPBPJS = new widget.Button();
        BtnObat23HariBPJS = new widget.Button();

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
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowDeactivated(java.awt.event.WindowEvent evt) {
                formWindowDeactivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Peresepan Obat Oleh Dokter ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        jPanel2.setName("jPanel2"); // NOI18N
        jPanel2.setOpaque(false);
        jPanel2.setPreferredSize(new java.awt.Dimension(816, 100));
        jPanel2.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi2.setBackground(new java.awt.Color(255, 150, 255));
        panelisi2.setName("panelisi2"); // NOI18N
        panelisi2.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        jLabel20.setText("Tgl.Peresepan :");
        jLabel20.setName("jLabel20"); // NOI18N
        jLabel20.setPreferredSize(new java.awt.Dimension(85, 23));
        panelisi2.add(jLabel20);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "07-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi2.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(24, 23));
        panelisi2.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "07-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi2.add(DTPCari2);

        jLabel12.setText("Status :");
        jLabel12.setName("jLabel12"); // NOI18N
        jLabel12.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi2.add(jLabel12);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Belum Terlayani", "Sudah Terlayani" }));
        cmbStatus.setName("cmbStatus"); // NOI18N
        cmbStatus.setPreferredSize(new java.awt.Dimension(130, 23));
        panelisi2.add(cmbStatus);

        label9.setText("Key Word :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi2.add(label9);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(210, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi2.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('1');
        BtnCari.setToolTipText("Alt+1");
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
        panelisi2.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(28, 23));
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
        panelisi2.add(BtnAll);

        jPanel2.add(panelisi2, java.awt.BorderLayout.PAGE_START);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        BtnTambah.setMnemonic('S');
        BtnTambah.setText("Validasi");
        BtnTambah.setToolTipText("Alt+S");
        BtnTambah.setName("BtnTambah"); // NOI18N
        BtnTambah.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahActionPerformed(evt);
            }
        });
        BtnTambah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTambahKeyPressed(evt);
            }
        });
        panelisi1.add(BtnTambah);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('U');
        BtnEdit.setText("Ubah");
        BtnEdit.setToolTipText("Alt+U");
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
        panelisi1.add(BtnEdit);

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
        panelisi1.add(BtnHapus);

        BtnPenyerahan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Agenda-1-16x16.png"))); // NOI18N
        BtnPenyerahan.setMnemonic('H');
        BtnPenyerahan.setText("Penyerahan");
        BtnPenyerahan.setToolTipText("Alt+H");
        BtnPenyerahan.setName("BtnPenyerahan"); // NOI18N
        BtnPenyerahan.setPreferredSize(new java.awt.Dimension(115, 30));
        BtnPenyerahan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPenyerahanActionPerformed(evt);
            }
        });
        BtnPenyerahan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPenyerahanKeyPressed(evt);
            }
        });
        panelisi1.add(BtnPenyerahan);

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
        panelisi1.add(BtnPrint);

        BtnRekap.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/preview-16x16.png"))); // NOI18N
        BtnRekap.setMnemonic('R');
        BtnRekap.setText("Rekap");
        BtnRekap.setToolTipText("Alt+R");
        BtnRekap.setName("BtnRekap"); // NOI18N
        BtnRekap.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnRekap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRekapActionPerformed(evt);
            }
        });
        BtnRekap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnRekapKeyPressed(evt);
            }
        });
        panelisi1.add(BtnRekap);

        label10.setText("Record :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(55, 23));
        panelisi1.add(label10);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(43, 23));
        panelisi1.add(LCount);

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
        panelisi1.add(BtnKeluar);

        jPanel2.add(panelisi1, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel2, java.awt.BorderLayout.PAGE_END);

        TabPilihRawat.setBackground(new java.awt.Color(255, 255, 253));
        TabPilihRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabPilihRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabPilihRawat.setName("TabPilihRawat"); // NOI18N
        TabPilihRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabPilihRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout());

        TabRawatJalan.setBackground(new java.awt.Color(255, 255, 253));
        TabRawatJalan.setForeground(new java.awt.Color(50, 50, 50));
        TabRawatJalan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawatJalan.setName("TabRawatJalan"); // NOI18N
        TabRawatJalan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatJalanMouseClicked(evt);
            }
        });

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        tbResepRalan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbResepRalan.setName("tbResepRalan"); // NOI18N
        tbResepRalan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbResepRalanMouseClicked(evt);
            }
        });
        tbResepRalan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbResepRalanKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(tbResepRalan);

        TabRawatJalan.addTab("Resep Rawat Jalan", scrollPane1);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane2.setName("scrollPane2"); // NOI18N
        scrollPane2.setOpaque(true);

        tbDetailResepRalan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDetailResepRalan.setName("tbDetailResepRalan"); // NOI18N
        scrollPane2.setViewportView(tbDetailResepRalan);

        TabRawatJalan.addTab("Detail Rawat Jalan", scrollPane2);

        internalFrame2.add(TabRawatJalan, java.awt.BorderLayout.CENTER);

        panelGlass8.setBorder(null);
        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 41));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel14.setText("Dokter :");
        jLabel14.setName("jLabel14"); // NOI18N
        jLabel14.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass8.add(jLabel14);

        CrDokter.setEditable(false);
        CrDokter.setName("CrDokter"); // NOI18N
        CrDokter.setPreferredSize(new java.awt.Dimension(295, 23));
        panelGlass8.add(CrDokter);

        BtnSeek3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek3.setMnemonic('6');
        BtnSeek3.setToolTipText("ALt+6");
        BtnSeek3.setName("BtnSeek3"); // NOI18N
        BtnSeek3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek3ActionPerformed(evt);
            }
        });
        panelGlass8.add(BtnSeek3);

        jLabel16.setText("Unit :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass8.add(jLabel16);

        CrPoli.setEditable(false);
        CrPoli.setName("CrPoli"); // NOI18N
        CrPoli.setPreferredSize(new java.awt.Dimension(295, 23));
        panelGlass8.add(CrPoli);

        BtnSeek4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek4.setMnemonic('5');
        BtnSeek4.setToolTipText("ALt+5");
        BtnSeek4.setName("BtnSeek4"); // NOI18N
        BtnSeek4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek4ActionPerformed(evt);
            }
        });
        panelGlass8.add(BtnSeek4);

        internalFrame2.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        TabPilihRawat.addTab("Rawat Jalan", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout());

        TabRawatInap.setBackground(new java.awt.Color(255, 255, 253));
        TabRawatInap.setForeground(new java.awt.Color(50, 50, 50));
        TabRawatInap.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawatInap.setName("TabRawatInap"); // NOI18N
        TabRawatInap.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatInapMouseClicked(evt);
            }
        });

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane3.setName("scrollPane3"); // NOI18N
        scrollPane3.setOpaque(true);

        tbResepRanap.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbResepRanap.setName("tbResepRanap"); // NOI18N
        tbResepRanap.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbResepRanapMouseClicked(evt);
            }
        });
        tbResepRanap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbResepRanapKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(tbResepRanap);

        TabRawatInap.addTab("Resep Rawat Inap", scrollPane3);

        scrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane4.setName("scrollPane4"); // NOI18N
        scrollPane4.setOpaque(true);

        tbDetailResepRanap.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDetailResepRanap.setName("tbDetailResepRanap"); // NOI18N
        scrollPane4.setViewportView(tbDetailResepRanap);

        TabRawatInap.addTab("Detail Rawat Inap", scrollPane4);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane5.setName("scrollPane5"); // NOI18N
        scrollPane5.setOpaque(true);

        tbPermintaanStok.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbPermintaanStok.setName("tbPermintaanStok"); // NOI18N
        tbPermintaanStok.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPermintaanStokMouseClicked(evt);
            }
        });
        tbPermintaanStok.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbPermintaanStokKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(tbPermintaanStok);

        TabRawatInap.addTab("Permintaan Stok Pasien", scrollPane5);

        scrollPane6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane6.setName("scrollPane6"); // NOI18N
        scrollPane6.setOpaque(true);

        tbDetailPermintaanStok.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDetailPermintaanStok.setName("tbDetailPermintaanStok"); // NOI18N
        scrollPane6.setViewportView(tbDetailPermintaanStok);

        TabRawatInap.addTab("Detail Stok Pasien", scrollPane6);

        scrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane7.setName("scrollPane7"); // NOI18N
        scrollPane7.setOpaque(true);

        tbPermintaanResepPulang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbPermintaanResepPulang.setName("tbPermintaanResepPulang"); // NOI18N
        tbPermintaanResepPulang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPermintaanResepPulangMouseClicked(evt);
            }
        });
        tbPermintaanResepPulang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbPermintaanResepPulangKeyPressed(evt);
            }
        });
        scrollPane7.setViewportView(tbPermintaanResepPulang);

        TabRawatInap.addTab("Permintaan Resep Pulang", scrollPane7);

        scrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane8.setName("scrollPane8"); // NOI18N
        scrollPane8.setOpaque(true);

        tbDetailPermintaanResepPulang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDetailPermintaanResepPulang.setName("tbDetailPermintaanResepPulang"); // NOI18N
        scrollPane8.setViewportView(tbDetailPermintaanResepPulang);

        TabRawatInap.addTab("Detail Resep Pulang", scrollPane8);

        internalFrame3.add(TabRawatInap, java.awt.BorderLayout.CENTER);

        panelGlass9.setBorder(null);
        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 41));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel15.setText("Dokter :");
        jLabel15.setName("jLabel15"); // NOI18N
        jLabel15.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass9.add(jLabel15);

        CrDokter2.setEditable(false);
        CrDokter2.setName("CrDokter2"); // NOI18N
        CrDokter2.setPreferredSize(new java.awt.Dimension(295, 23));
        panelGlass9.add(CrDokter2);

        BtnSeek5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek5.setMnemonic('6');
        BtnSeek5.setToolTipText("ALt+6");
        BtnSeek5.setName("BtnSeek5"); // NOI18N
        BtnSeek5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek5ActionPerformed(evt);
            }
        });
        panelGlass9.add(BtnSeek5);

        jLabel17.setText("Ruang/Kamar :");
        jLabel17.setName("jLabel17"); // NOI18N
        jLabel17.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel17);

        Kamar.setEditable(false);
        Kamar.setName("Kamar"); // NOI18N
        Kamar.setPreferredSize(new java.awt.Dimension(295, 23));
        panelGlass9.add(Kamar);

        BtnSeek6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek6.setMnemonic('5');
        BtnSeek6.setToolTipText("ALt+5");
        BtnSeek6.setName("BtnSeek6"); // NOI18N
        BtnSeek6.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek6ActionPerformed(evt);
            }
        });
        panelGlass9.add(BtnSeek6);

        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabPilihRawat.addTab("Rawat Inap", internalFrame3);

        internalFrame1.add(TabPilihRawat, java.awt.BorderLayout.CENTER);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(155, 43));
        PanelAccor.setLayout(new java.awt.BorderLayout());

        ChkAccor.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccor.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(250, 255, 248)));
        ChkAccor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setFocusable(false);
        ChkAccor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor.setName("ChkAccor"); // NOI18N
        ChkAccor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorActionPerformed(evt);
            }
        });
        PanelAccor.add(ChkAccor, java.awt.BorderLayout.EAST);

        ScrollMenu.setBorder(null);
        ScrollMenu.setName("ScrollMenu"); // NOI18N
        ScrollMenu.setOpaque(true);

        FormMenu.setBackground(new java.awt.Color(255, 255, 255));
        FormMenu.setBorder(null);
        FormMenu.setName("FormMenu"); // NOI18N
        FormMenu.setPreferredSize(new java.awt.Dimension(137, 230));
        FormMenu.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 1, 1));

        BtnRiwayat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnRiwayat.setText("Riwayat Pasien");
        BtnRiwayat.setFocusPainted(false);
        BtnRiwayat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnRiwayat.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnRiwayat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnRiwayat.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnRiwayat.setName("BtnRiwayat"); // NOI18N
        BtnRiwayat.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnRiwayat.setRoundRect(false);
        BtnRiwayat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRiwayatActionPerformed(evt);
            }
        });
        FormMenu.add(BtnRiwayat);

        BtnPemberianObat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnPemberianObat.setText("Obat Tervalidasi");
        BtnPemberianObat.setFocusPainted(false);
        BtnPemberianObat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnPemberianObat.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnPemberianObat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnPemberianObat.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnPemberianObat.setName("BtnPemberianObat"); // NOI18N
        BtnPemberianObat.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnPemberianObat.setRoundRect(false);
        BtnPemberianObat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPemberianObatActionPerformed(evt);
            }
        });
        FormMenu.add(BtnPemberianObat);

        BtnPiutangObat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnPiutangObat.setText("Piutang Obat");
        BtnPiutangObat.setFocusPainted(false);
        BtnPiutangObat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnPiutangObat.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnPiutangObat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnPiutangObat.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnPiutangObat.setName("BtnPiutangObat"); // NOI18N
        BtnPiutangObat.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnPiutangObat.setRoundRect(false);
        BtnPiutangObat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPiutangObatActionPerformed(evt);
            }
        });
        FormMenu.add(BtnPiutangObat);

        BtnTelaahResep.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnTelaahResep.setText("Pengkajian Resep");
        BtnTelaahResep.setFocusPainted(false);
        BtnTelaahResep.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnTelaahResep.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnTelaahResep.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnTelaahResep.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnTelaahResep.setName("BtnTelaahResep"); // NOI18N
        BtnTelaahResep.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnTelaahResep.setRoundRect(false);
        BtnTelaahResep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTelaahResepActionPerformed(evt);
            }
        });
        FormMenu.add(BtnTelaahResep);

        BtnResepAwal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnResepAwal.setText("Cetak Resep Awal");
        BtnResepAwal.setFocusPainted(false);
        BtnResepAwal.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnResepAwal.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnResepAwal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnResepAwal.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnResepAwal.setName("BtnResepAwal"); // NOI18N
        BtnResepAwal.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnResepAwal.setRoundRect(false);
        BtnResepAwal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnResepAwalActionPerformed(evt);
            }
        });
        FormMenu.add(BtnResepAwal);

        BtnResepLuar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnResepLuar.setText("Resep Luar");
        BtnResepLuar.setFocusPainted(false);
        BtnResepLuar.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnResepLuar.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnResepLuar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnResepLuar.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnResepLuar.setName("BtnResepLuar"); // NOI18N
        BtnResepLuar.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnResepLuar.setRoundRect(false);
        BtnResepLuar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnResepLuarActionPerformed(evt);
            }
        });
        FormMenu.add(BtnResepLuar);

        BtnKonselingFarmasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnKonselingFarmasi.setText("Konseling Farmasi");
        BtnKonselingFarmasi.setFocusPainted(false);
        BtnKonselingFarmasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnKonselingFarmasi.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnKonselingFarmasi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnKonselingFarmasi.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnKonselingFarmasi.setName("BtnKonselingFarmasi"); // NOI18N
        BtnKonselingFarmasi.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnKonselingFarmasi.setRoundRect(false);
        BtnKonselingFarmasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKonselingFarmasiActionPerformed(evt);
            }
        });
        FormMenu.add(BtnKonselingFarmasi);

        BtnInformasiObat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnInformasiObat.setText("Informasi Obat");
        BtnInformasiObat.setFocusPainted(false);
        BtnInformasiObat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnInformasiObat.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnInformasiObat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnInformasiObat.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnInformasiObat.setName("BtnInformasiObat"); // NOI18N
        BtnInformasiObat.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnInformasiObat.setRoundRect(false);
        BtnInformasiObat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnInformasiObatActionPerformed(evt);
            }
        });
        FormMenu.add(BtnInformasiObat);

        BtnSEPBPJS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnSEPBPJS.setText("Data SEP BPJS");
        BtnSEPBPJS.setFocusPainted(false);
        BtnSEPBPJS.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnSEPBPJS.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnSEPBPJS.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnSEPBPJS.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnSEPBPJS.setName("BtnSEPBPJS"); // NOI18N
        BtnSEPBPJS.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnSEPBPJS.setRoundRect(false);
        BtnSEPBPJS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSEPBPJSActionPerformed(evt);
            }
        });
        FormMenu.add(BtnSEPBPJS);

        BtnObat23HariBPJS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnObat23HariBPJS.setText("Obat ApOL BPJS");
        BtnObat23HariBPJS.setFocusPainted(false);
        BtnObat23HariBPJS.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnObat23HariBPJS.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnObat23HariBPJS.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnObat23HariBPJS.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnObat23HariBPJS.setName("BtnObat23HariBPJS"); // NOI18N
        BtnObat23HariBPJS.setPreferredSize(new java.awt.Dimension(135, 23));
        BtnObat23HariBPJS.setRoundRect(false);
        BtnObat23HariBPJS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnObat23HariBPJSActionPerformed(evt);
            }
        });
        FormMenu.add(BtnObat23HariBPJS);

        ScrollMenu.setViewportView(FormMenu);

        PanelAccor.add(ScrollMenu, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.WEST);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            pilihTab();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbResepRalan.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        pilihTab();
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            pilihTab();
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void tbResepRalanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbResepRalanMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
            if(evt.getClickCount()==2){
                if(akses.getberi_obat()==true){
                    BtnTambahActionPerformed(null);
                }
            }
        }
}//GEN-LAST:event_tbResepRalanMouseClicked

    private void tbResepRalanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbResepRalanKeyPressed
        if(tabMode.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
                if(akses.getberi_obat()==true){
                    BtnTambahActionPerformed(null);
                }                    
            }
        }
}//GEN-LAST:event_tbResepRalanKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(ceksukses==false){
            if(TabPilihRawat.getSelectedIndex()==0){
                if(TabRawatJalan.getSelectedIndex()==0){
                    if(tabMode.getRowCount()==0){            
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                       // BtnBatal.requestFocus();
                    }else if(tabMode.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='16' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli/Unit</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Poli</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Penyerahan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Penyerahan</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,11).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,12).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,13).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,14).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,15).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1760px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResep.html");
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
                                                    append("<td valign='top' colspan='16' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli/Unit</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Poli</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Penyerahan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Penyerahan</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,11).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,12).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,13).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,14).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,15).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1760px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResep.wps");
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
                                                    append("<td valign='top' colspan='16' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli/Unit</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Poli</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Penyerahan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Penyerahan</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,11).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,12).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,13).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,14).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRalan.getValueAt(i,15).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1760px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResep.xls");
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
                                        "\"No.Resep\";\"Tgl.Peresepan\";\"Jam Peresepan\";\"No.Rawat\";\"No.RM\";\"Pasien & Tanggal Lahir\";\"Dokter Peresep\";\"Status\";\"Kode Dokter\";\"Poli/Unit\";\"Kode Poli\";\"Jenis Bayar\";\"Tgl.Validasi\";\"Jam Validasi\";\"Tgl.Penyerahan\";\"Jam Penyerahan\"\n"
                                    );
                                    for(i=0;i<tabMode.getRowCount();i++){
                                        htmlContent.append("\"").append(tbResepRalan.getValueAt(i,0).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,1).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,2).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,3).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,4).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,5).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,6).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,7).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,8).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,9).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,10).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,11).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,12).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,13).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,14).toString()).append("\";\"").append(tbResepRalan.getValueAt(i,15).toString()).append("\"\n");
                                    }
                                    f = new File("LaporanDaftarPermintaanResep.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(i=0;i<tabMode.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode.getValueAt(i,5).toString())).append("\",").
                                                        append("\"temp7\":\"").append(Valid.teksJson(tabMode.getValueAt(i,6).toString())).append("\",").
                                                        append("\"temp8\":\"").append(Valid.teksJson(tabMode.getValueAt(i,7).toString())).append("\",").
                                                        append("\"temp9\":\"").append(Valid.teksJson(tabMode.getValueAt(i,8).toString())).append("\",").
                                                        append("\"temp10\":\"").append(Valid.teksJson(tabMode.getValueAt(i,9).toString())).append("\",").
                                                        append("\"temp11\":\"").append(Valid.teksJson(tabMode.getValueAt(i,10).toString())).append("\",").
                                                        append("\"temp12\":\"").append(Valid.teksJson(tabMode.getValueAt(i,11).toString())).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("emailrs",akses.getemailrs());   
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarPermintaanResep.jasper","report","::[ Laporan Daftar Permintaan Resep ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }   
                }else if(TabRawatJalan.getSelectedIndex()==1){
                    if(tabMode2.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                        TCari.requestFocus();
                    }else if(tabMode2.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli/Unit</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode2.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarResepObat.html");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli/Unit</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode2.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarResepObat.wps");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli/Unit</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode2.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRalan.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarResepObat.xls");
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
                                        "\"No.Resep\";\"Tgl.Resep\";\"Poli/Unit\";\"Status\";\"Pasien & Tanggal Lahir\";\"Dokter Peresep\"\n"
                                    );
                                    for(i=0;i<tabMode2.getRowCount();i++){
                                        htmlContent.append("\"").append(tbDetailResepRalan.getValueAt(i,0).toString()).append("\";\"").append(tbDetailResepRalan.getValueAt(i,1).toString()).append("\";\"").append(tbDetailResepRalan.getValueAt(i,2).toString()).append("\";\"").append(tbDetailResepRalan.getValueAt(i,3).toString()).append("\";\"").append(tbDetailResepRalan.getValueAt(i,4).toString()).append("\";\"").append(tbDetailResepRalan.getValueAt(i,5).toString()).append("\"\n");
                                    }
                                    f = new File("DaftarResepObat.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(int i=0;i<tabMode2.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,5).toString())).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                        param.put("namars",akses.getnamars());
                                        param.put("alamatrs",akses.getalamatrs());
                                        param.put("kotars",akses.getkabupatenrs());
                                        param.put("propinsirs",akses.getpropinsirs());
                                        param.put("kontakrs",akses.getkontakrs());
                                        param.put("emailrs",akses.getemailrs());   
                                        param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarResep.jasper","report","::[ Daftar Resep Obat ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(TabRawatInap.getSelectedIndex()==0){
                    if(tabMode3.getRowCount()==0){            
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                       // BtnBatal.requestFocus();
                    }else if(tabMode3.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='14' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Validasi</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode3.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,11).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,12).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1540px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResep3.html");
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
                                                    append("<td valign='top' colspan='14' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Validasi</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode3.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,11).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,12).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1540px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResep3.wps");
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
                                                    append("<td valign='top' colspan='14' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Peresepan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Validasi</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Validasi</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode3.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,11).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,12).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbResepRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1540px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResep3.xls");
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
                                        "\"No.Resep\";\"Tgl.Peresepan\";\"Jam Peresepan\";\"No.Rawat\";\"No.RM\";\"Pasien & Tanggal Lahir\";\"Dokter Peresep\";\"Status\";\"Kode Dokter\";\"Ruang/Kamar\";\"Kode Bangsal\";\"Jenis Bayar\";\"Tgl.Validasi\";\"Jam Validasi\"\n"
                                    );
                                    for(i=0;i<tabMode3.getRowCount();i++){
                                        htmlContent.append("\"").append(tbResepRanap.getValueAt(i,0).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,1).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,2).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,3).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,4).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,5).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,6).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,7).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,8).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,9).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,10).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,11).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,12).toString()).append("\";\"").append(tbResepRanap.getValueAt(i,13).toString()).append("\"\n");
                                    }
                                    f = new File("LaporanDaftarPermintaanResep3.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(int i=0;i<tabMode3.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,5).toString())).append("\",").
                                                        append("\"temp7\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,6).toString())).append("\",").
                                                        append("\"temp8\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,7).toString())).append("\",").
                                                        append("\"temp9\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,8).toString())).append("\",").
                                                        append("\"temp10\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,9).toString())).append("\",").
                                                        append("\"temp12\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,11).toString())).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("emailrs",akses.getemailrs());   
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarPermintaanResep2.jasper","report","::[ Laporan Daftar Permintaan Resep ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }   
                }else if(TabRawatInap.getSelectedIndex()==1){
                    if(tabMode4.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                        TCari.requestFocus();
                    }else if(tabMode4.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode4.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarResepObat4.html");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode4.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarResepObat4.wps");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode4.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailResepRanap.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarResepObat4.xls");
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
                                        "\"No.Resep\";\"Tgl.Resep\";\"Ruang/Kamar\";\"Status\";\"Pasien & Tanggal Lahir\";\"Dokter Peresep\"\n"
                                    );
                                    for(i=0;i<tabMode4.getRowCount();i++){
                                        htmlContent.append("\"").append(tbDetailResepRanap.getValueAt(i,0).toString()).append("\";\"").append(tbDetailResepRanap.getValueAt(i,1).toString()).append("\";\"").append(tbDetailResepRanap.getValueAt(i,2).toString()).append("\";\"").append(tbDetailResepRanap.getValueAt(i,3).toString()).append("\";\"").append(tbDetailResepRanap.getValueAt(i,4).toString()).append("\";\"").append(tbDetailResepRanap.getValueAt(i,5).toString()).append("\"\n");
                                    }
                                    f = new File("DaftarResepObat4.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(int i=0;i<tabMode4.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,5).toString())).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("emailrs",akses.getemailrs());   
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarResep2.jasper","report","::[ Daftar Resep Obat ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }else if(TabRawatInap.getSelectedIndex()==2){
                    if(tabMode5.getRowCount()==0){            
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                       // BtnBatal.requestFocus();
                    }else if(tabMode5.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='12' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN STOK PASIEN<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode5.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanStokPasien.html");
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
                                                    append("<td valign='top' colspan='12' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN STOK PASIEN<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode5.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanStokPasien.wps");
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
                                                    append("<td valign='top' colspan='12' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN STOK PASIEN<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode5.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanStok.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanStokPasien.xls");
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
                                        "\"No.Permintaan\";\"Tanggal\";\"Jam\";\"No.Rawat\";\"No.RM\";\"Pasien & Tanggal Lahir\";\"Dokter Yang Meminta\";\"Status\";\"Kode Dokter\";\"Ruang/Kamar\";\"Kode Bangsal\";\"Jenis Bayar\"\n"
                                    );
                                    for(i=0;i<tabMode5.getRowCount();i++){
                                        htmlContent.append("\"").append(tbPermintaanStok.getValueAt(i,0).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,1).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,2).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,3).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,4).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,5).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,6).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,7).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,8).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,9).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,10).toString()).append("\";\"").append(tbPermintaanStok.getValueAt(i,11).toString()).append("\"\n");
                                    }
                                    f = new File("LaporanDaftarPermintaanStokPasien.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(int i=0;i<tabMode5.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,5).toString())).append("\",").
                                                        append("\"temp7\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,6).toString())).append("\",").
                                                        append("\"temp8\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,7).toString())).append("\",").
                                                        append("\"temp9\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,8).toString())).append("\",").
                                                        append("\"temp10\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,9).toString())).append("\",").
                                                        append("\"temp12\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,11).toString())).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("emailrs",akses.getemailrs());   
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarPermintaanResep3.jasper","report","::[ Laporan Daftar Permintaan Stok Pasien ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }   
                }else if(TabRawatInap.getSelectedIndex()==3){
                    if(tabMode6.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                        TCari.requestFocus();
                    }else if(tabMode6.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR PERMINTAAN STOK OBAT PASIEN<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode6.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarPermintaanStokObatPasien2.html");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR PERMINTAAN STOK OBAT PASIEN<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode6.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarPermintaanStokObatPasien2.wps");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR PERMINTAAN STOK OBAT PASIEN<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode6.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanStok.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarPermintaanStokObatPasien2.xls");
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
                                        "\"No.Permintaan\";\"Tanggal\";\"Ruang/Kamar\";\"Status\";\"Pasien & Tanggal Lahir\";\"Dokter Yang Meminta\"\n"
                                    );
                                    for(i=0;i<tabMode6.getRowCount();i++){
                                        htmlContent.append("\"").append(tbDetailPermintaanStok.getValueAt(i,0).toString()).append("\";\"").append(tbDetailPermintaanStok.getValueAt(i,1).toString()).append("\";\"").append(tbDetailPermintaanStok.getValueAt(i,2).toString()).append("\";\"").append(tbDetailPermintaanStok.getValueAt(i,3).toString()).append("\";\"").append(tbDetailPermintaanStok.getValueAt(i,4).toString()).append("\";\"").append(tbDetailPermintaanStok.getValueAt(i,5).toString()).append("\"\n");
                                    }
                                    f = new File("DaftarPermintaanStokObatPasien2.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(int i=0;i<tabMode6.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,5).toString().replaceAll("✓","v").replaceAll("✕","x"))).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("emailrs",akses.getemailrs());   
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarResep3.jasper","report","::[ Daftar Permintaan Stok Obat Pasien ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }else if(TabRawatInap.getSelectedIndex()==4){
                    if(tabMode7.getRowCount()==0){            
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                       // BtnBatal.requestFocus();
                    }else if(tabMode7.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='12' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP PULANG<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode7.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResepPulang.html");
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
                                                    append("<td valign='top' colspan='12' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP PULANG<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode7.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResepPulang.wps");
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
                                                    append("<td valign='top' colspan='12' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>LAPORAN DAFTAR PERMINTAAN RESEP PULANG<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bangsal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode7.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,5).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,6).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,7).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,8).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,9).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,10).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbPermintaanResepPulang.getValueAt(i,11).toString()).append("</td>").
                                                    append("</tr>");
                                    }
                                    LoadHTML.setText(
                                        "<html>"+
                                          "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                           htmlContent.toString()+
                                          "</table>"+
                                        "</html>"
                                    );
                                    htmlContent=null;

                                    f = new File("LaporanDaftarPermintaanResepPulang.xls");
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
                                        "\"No.Permintaan\";\"Tanggal\";\"Jam\";\"No.Rawat\";\"No.RM\";\"Pasien & Tanggal Lahir\";\"Dokter Yang Meminta\";\"Status\";\"Kode Dokter\";\"Ruang/Kamar\";\"Kode Bangsal\";\"Jenis Bayar\"\n"
                                    );
                                    for(i=0;i<tabMode7.getRowCount();i++){
                                        htmlContent.append("\"").append(tbPermintaanResepPulang.getValueAt(i,0).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,1).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,2).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,3).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,4).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,5).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,6).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,7).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,8).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,9).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,10).toString()).append("\";\"").append(tbPermintaanResepPulang.getValueAt(i,11).toString()).append("\"\n");
                                    }
                                    f = new File("LaporanDaftarPermintaanResepPulang.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(int i=0;i<tabMode7.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,5).toString())).append("\",").
                                                        append("\"temp7\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,6).toString())).append("\",").
                                                        append("\"temp8\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,7).toString())).append("\",").
                                                        append("\"temp9\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,8).toString())).append("\",").
                                                        append("\"temp10\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,9).toString())).append("\",").
                                                        append("\"temp12\":\"").append(Valid.teksJson(tabMode7.getValueAt(i,11).toString())).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("emailrs",akses.getemailrs());   
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarPermintaanResepPulang.jasper","report","::[ Laporan Daftar Permintaan Resep Pulang ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }   
                }else if(TabRawatInap.getSelectedIndex()==5){
                    if(tabMode8.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                        TCari.requestFocus();
                    }else if(tabMode8.getRowCount()!=0){
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                            String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                            if(pilihan==null){
                                pilihan="";
                            }
                            switch (pilihan) {
                                case "Laporan 1 (HTML)":
                                    htmlContent = new StringBuilder();
                                    htmlContent.append("<tr class='isi2'>").
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR PERMINTAAN RESEP PULANG<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode8.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarPermintaanResepPulang2.html");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR PERMINTAAN RESEP PULANG<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode8.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarPermintaanResepPulang2.wps");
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
                                                    append("<td valign='top' colspan='6' align='center'>").
                                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                        append("<font size='2' face='Tahoma'>DAFTAR PERMINTAAN RESEP PULANG<br><br></font>").
                                                    append("</td>").
                                                append("</tr>").
                                                append("<tr class='isi'>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Kamar</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien & Tanggal Lahir</b></td>").
                                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Yang Meminta</b></td>").
                                                append("</tr>");
                                    for(i=0;i<tabMode8.getRowCount();i++){
                                        htmlContent.append("<tr class='isi'>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,0).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,1).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,2).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,3).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,4).toString()).append("</td>").
                                                        append("<td valign='top'>").append(tbDetailPermintaanResepPulang.getValueAt(i,5).toString()).append("</td>").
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

                                    f = new File("DaftarPermintaanResepPulang2.xls");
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
                                        "\"No.Permintaan\";\"Tanggal\";\"Ruang/Kamar\";\"Status\";\"Pasien & Tanggal Lahir\";\"Dokter Yang Meminta\"\n"
                                    );
                                    for(i=0;i<tabMode8.getRowCount();i++){
                                        htmlContent.append("\"").append(tbDetailPermintaanResepPulang.getValueAt(i,0).toString()).append("\";\"").append(tbDetailPermintaanResepPulang.getValueAt(i,1).toString()).append("\";\"").append(tbDetailPermintaanResepPulang.getValueAt(i,2).toString()).append("\";\"").append(tbDetailPermintaanResepPulang.getValueAt(i,3).toString()).append("\";\"").append(tbDetailPermintaanResepPulang.getValueAt(i,4).toString()).append("\";\"").append(tbDetailPermintaanResepPulang.getValueAt(i,5).toString()).append("\"\n");
                                    }
                                    f = new File("DaftarPermintaanResepPulang2.csv");
                                    bw = new BufferedWriter(new FileWriter(f));
                                    bw.write(htmlContent.toString());
                                    bw.close();
                                    htmlContent=null;
                                    Valid.panggilUrl2(f.toString());
                                    break;
                                case "Laporan 5 (Jasper)":
                                    StringBuilder iyemcetak = new StringBuilder();

                                    for(int i=0;i<tabMode8.getRowCount();i++){  
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode8.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode8.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode8.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode8.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode8.getValueAt(i,4).toString())).append("\",").
                                                        append("\"temp6\":\"").append(Valid.teksJson(tabMode8.getValueAt(i,5).toString())).append("\"").
                                                    append("},");
                                    }

                                    Map<String, Object> param = new HashMap<>();  
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("emailrs",akses.getemailrs());   
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                                    Valid.MyReportjson("rptDaftarResepPulang.jasper","report","::[ Daftar Permintaan Resep Pulang ]::",iyemcetak,param);
                                    iyemcetak=null;
                                    break;
                            }
                        }catch(Exception e){
                            System.out.println("Notifikasi : "+e);
                        }
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }
            } 
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }       
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            //Valid.pindah(evt,BtnEdit,BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            CrDokter.setText("");
            CrPoli.setText("");
            TCari.setText("");
            pilihRalan();
        }else if(TabPilihRawat.getSelectedIndex()==1){
            CrDokter2.setText("");
            Kamar.setText("");
            TCari.setText("");
            pilihRanap();
        }
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
            dispose();  
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){            
            dispose();              
        }else{Valid.pindah(evt,BtnAll,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(akses.getberi_obat()==true){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            JOptionPane.showMessageDialog(rootPane,"Resep sudah tervalidasi ..!!");
                        }else {
                            jmlparsial=0;
                            if(aktifkanparsial.equals("yes")){
                                jmlparsial=Sequel.cariInteger("select count(set_input_parsial.kd_pj) from set_input_parsial where set_input_parsial.kd_pj=?",Sequel.cariIsi("select reg_periksa.kd_pj from reg_periksa where reg_periksa.no_rawat=?",NoRawat));
                            }
                            if(jmlparsial>0){
                                Sequel.queryu("delete from antriapotek2");
                                Sequel.queryu("insert into antriapotek2 values('"+NoResep+"','1','"+NoRawat+"')");
                                panggilform();
                            }else{
                                if(Sequel.cariRegistrasi(NoRawat)>0){
                                    JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi ..!!");
                                }else{ 
                                    Sequel.queryu("delete from antriapotek2");
                                    Sequel.queryu("insert into antriapotek2 values('"+NoResep+"','1','"+NoRawat+"')");
                                    panggilform();                             
                                }
                            }               
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk mengvalidasi...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(akses.getberi_obat()==true){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            JOptionPane.showMessageDialog(rootPane,"Resep sudah tervalidasi ..!!");
                        }else {                           
                            if(Sequel.cariRegistrasi(NoRawat)>0){
                                JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi ..!!");
                            }else{ 
                                panggilform2();                             
                            }                
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk mengvalidasi...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(akses.getstok_obat_pasien()==true){
                    if(tabMode5.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan stok pasien yang mau divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            JOptionPane.showMessageDialog(rootPane,"Permintaan Stok Pasien sudah tervalidasi ..!!");
                        }else {                           
                            if(Sequel.cariRegistrasi(NoRawat)>0){
                                JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi ..!!");
                            }else{ 
                                panggilform3();                             
                            }                
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk mengvalidasi...!!!!");
                    TCari.requestFocus();
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(akses.getresep_pulang()==true){
                    if(tabMode7.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan resep pulang yang mau divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            JOptionPane.showMessageDialog(rootPane,"Permintaan Resep Pulang sudah tervalidasi ..!!");
                        }else {                           
                            if(Sequel.cariRegistrasi(NoRawat)>0){
                                JOptionPane.showMessageDialog(rootPane,"Data billing sudah terverifikasi ..!!");
                            }else{ 
                                panggilform4();                             
                            }                
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk mengvalidasi...!!!!");
                    TCari.requestFocus();
                }
            } else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep Pulang...!!!!");
                TCari.requestFocus();
            }      
        }            
}//GEN-LAST:event_BtnTambahActionPerformed

    private void BtnTambahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTambahKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTambahActionPerformed(null);
        }else{
           Valid.pindah(evt,BtnEdit,BtnKeluar);
        }
}//GEN-LAST:event_BtnTambahKeyPressed
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void TabRawatJalanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatJalanMouseClicked
        pilihRalan();
    }//GEN-LAST:event_TabRawatJalanMouseClicked

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau diubah..!!");
                }else{
                    if(Status.equals("Sudah Terlayani")){
                        JOptionPane.showMessageDialog(rootPane,"Resep sudah tervalidasi ..!!");
                    }else {
                        DlgPeresepanDokter resep=new DlgPeresepanDokter(null,false);
                        resep.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        resep.setLocationRelativeTo(internalFrame1);
                        resep.MatikanJam();
                        resep.setNoRm(NoRawat,Valid.SetTgl2(TglPeresepan),JamPeresepan.substring(0,2),JamPeresepan.substring(3,5),JamPeresepan.substring(6,8),KodeDokter,DokterPeresep,"ralan");
                        resep.isCek();
                        resep.tampilobat3(NoResep);
                        TeksKosong();
                        resep.setVisible(true);                         
                    }                    
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau divalidasi..!!");
                }else{
                    if(Status.equals("Sudah Terlayani")){
                        JOptionPane.showMessageDialog(rootPane,"Resep sudah tervalidasi ..!!");
                    }else {
                        kamar=Sequel.cariIsi("select kd_bangsal from kamar inner join kamar_inap on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                "where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1 ",NoRawat); 
                        bangsal=Sequel.cariIsi("select set_depo_ranap.kd_depo from set_depo_ranap where set_depo_ranap.kd_bangsal=?",kamar);
                        if(bangsal.equals("")){
                            if(lokasidepoutama.getDepoDefault().equals("")){
                                lokasidepoutama.SetLokasiDepoUtama();
                            }
                            if(lokasidepoutama.getAsalStok().equals("Gunakan Stok Bangsal")){
                                akses.setkdbangsal(kamar);
                            }else{
                                akses.setkdbangsal(lokasidepoutama.getDepoDefault());
                            }
                        }else{
                            akses.setkdbangsal(bangsal);
                        }
                        DlgPeresepanDokter resep=new DlgPeresepanDokter(null,false);
                        resep.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        resep.setLocationRelativeTo(internalFrame1);
                        resep.MatikanJam();
                        resep.setNoRm(NoRawat,Valid.SetTgl2(TglPeresepan),JamPeresepan.substring(0,2),JamPeresepan.substring(3,5),JamPeresepan.substring(6,8),KodeDokter,DokterPeresep,"ranap");
                        resep.isCek();
                        resep.tampilobat3(NoResep);
                        TeksKosong();
                        resep.setVisible(true);                          
                    }                    
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(tabMode5.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan stok yang mau divalidasi..!!");
                }else{
                    if(Status.equals("Sudah Terlayani")){
                        JOptionPane.showMessageDialog(rootPane,"Permintaan stok sudah tervalidasi ..!!");
                    }else {
                        kamar=Sequel.cariIsi("select kd_bangsal from kamar inner join kamar_inap on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                "where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1 ",NoRawat); 
                        bangsal=Sequel.cariIsi("select set_depo_ranap.kd_depo from set_depo_ranap where set_depo_ranap.kd_bangsal=?",kamar);
                        if(bangsal.equals("")){
                            if(lokasidepoutama.getDepoDefault().equals("")){
                                lokasidepoutama.SetLokasiDepoUtama();
                            }
                            if(lokasidepoutama.getAsalStok().equals("Gunakan Stok Bangsal")){
                                akses.setkdbangsal(kamar);
                            }else{
                                akses.setkdbangsal(lokasidepoutama.getDepoDefault());
                            }
                        }else{
                            akses.setkdbangsal(bangsal);
                        }
                        DlgPermintaanStokPasien permintaan=new DlgPermintaanStokPasien(null,false);
                        permintaan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        permintaan.setLocationRelativeTo(internalFrame1);
                        permintaan.isCek();
                        permintaan.setNoRm(NoRawat,DTPCari1.getDate()); 
                        permintaan.tampilObat2(NoResep);
                        permintaan.setVisible(true);
                        this.setCursor(Cursor.getDefaultCursor());
                        TeksKosong();
                        permintaan.setVisible(true);                          
                    }                    
                }
            }else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(tabMode7.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan stok yang mau divalidasi..!!");
                }else{
                    if(Status.equals("Sudah Terlayani")){
                        JOptionPane.showMessageDialog(rootPane,"Permintaan stok sudah tervalidasi ..!!");
                    }else {
                        kamar=Sequel.cariIsi("select kd_bangsal from kamar inner join kamar_inap on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                "where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc limit 1 ",NoRawat); 
                        bangsal=Sequel.cariIsi("select set_depo_ranap.kd_depo from set_depo_ranap where set_depo_ranap.kd_bangsal=?",kamar);
                        if(bangsal.equals("")){
                            if(lokasidepoutama.getDepoDefault().equals("")){
                                lokasidepoutama.SetLokasiDepoUtama();
                            }
                            if(lokasidepoutama.getAsalStok().equals("Gunakan Stok Bangsal")){
                                akses.setkdbangsal(kamar);
                            }else{
                                akses.setkdbangsal(lokasidepoutama.getDepoDefault());
                            }
                        }else{
                            akses.setkdbangsal(bangsal);
                        }
                        DlgPermintaanResepPulang permintaan=new DlgPermintaanResepPulang(null,false);
                        permintaan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        permintaan.setLocationRelativeTo(internalFrame1);
                        permintaan.isCek();
                        permintaan.setNoRm(NoRawat,DTPCari1.getDate()); 
                        permintaan.tampilObat2(NoResep);
                        permintaan.setVisible(true);
                        this.setCursor(Cursor.getDefaultCursor());
                        TeksKosong();
                        permintaan.setVisible(true);                          
                    }                    
                }
            }else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep...!!!!");
                TCari.requestFocus();
            }  
        }
            
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnTambah, BtnPrint);
        }
    }//GEN-LAST:event_BtnEditKeyPressed

    private void BtnRekapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRekapActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        DlgResepObat resep=new DlgResepObat(null,false);
        resep.tampil2();
        resep.emptTeks();
        resep.isCek();
        resep.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        resep.setLocationRelativeTo(internalFrame1);
        resep.setVisible(true);
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnRekapActionPerformed

    private void BtnRekapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnRekapKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnRekapKeyPressed

    private void TabPilihRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabPilihRawatMouseClicked
        pilihTab();
    }//GEN-LAST:event_TabPilihRawatMouseClicked

    private void tbResepRanapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbResepRanapMouseClicked
        if(tabMode3.getRowCount()!=0){
            try {
                getData2();
            } catch (java.lang.NullPointerException e) {
            }
            if(evt.getClickCount()==2){
                if(akses.getberi_obat()==true){
                    BtnTambahActionPerformed(null);
                }
            }
        }
    }//GEN-LAST:event_tbResepRanapMouseClicked

    private void tbResepRanapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbResepRanapKeyPressed
        if(tabMode3.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData2();
                } catch (java.lang.NullPointerException e) {
                }
                if(akses.getberi_obat()==true){
                    BtnTambahActionPerformed(null);
                }                    
            }
        }
    }//GEN-LAST:event_tbResepRanapKeyPressed

    private void TabRawatInapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatInapMouseClicked
        pilihRanap();
    }//GEN-LAST:event_TabRawatInapMouseClicked

    private void BtnSeek3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek3ActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        if(TabPilihRawat.getSelectedIndex()==0){
                            CrDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                            CrDokter.requestFocus();
                        }else if(TabPilihRawat.getSelectedIndex()==1){
                            CrDokter2.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                            CrDokter2.requestFocus();
                        }
                    }
                    dokter=null;
                }
            });

            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        if (!dokter.isVisible()) {
            dokter.isCek();
            dokter.TCari.requestFocus();
        }

        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnSeek3ActionPerformed

    private void BtnSeek4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek4ActionPerformed
        if (poli == null || !poli.isDisplayable()) {
            poli=new DlgCariPoli(null,false);
            poli.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            poli.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(poli.getTable().getSelectedRow()!= -1){
                        CrPoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),1).toString());
                        CrPoli.requestFocus();
                    }
                    poli=null;
                }
            });

            poli.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            poli.setLocationRelativeTo(internalFrame1);
        }
        if (poli == null) return;
        if (!poli.isVisible()) {
            poli.isCek();
        }

        if (poli.isVisible()) {
            poli.toFront();
            return;
        }
        poli.setVisible(true);
    }//GEN-LAST:event_BtnSeek4ActionPerformed

    private void BtnSeek5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek5ActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        if(TabPilihRawat.getSelectedIndex()==0){
                            CrDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                            CrDokter.requestFocus();
                        }else if(TabPilihRawat.getSelectedIndex()==1){
                            CrDokter2.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                            CrDokter2.requestFocus();
                        }
                    }
                    dokter=null;
                }
            });

            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        if (!dokter.isVisible()) {
            dokter.isCek();
            dokter.TCari.requestFocus();
        }

        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnSeek5ActionPerformed

    private void BtnSeek6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek6ActionPerformed
        if (ruang == null || !ruang.isDisplayable()) {
            ruang=new DlgCariBangsal(null,false);
            ruang.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            ruang.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(ruang.getTable().getSelectedRow()!= -1){
                        Kamar.setText(ruang.getTable().getValueAt(ruang.getTable().getSelectedRow(),1).toString());
                        Kamar.requestFocus();
                    }
                    ruang=null;
                }
            });

            ruang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            ruang.setLocationRelativeTo(internalFrame1);
        }
        if (ruang == null) return;
        if (!ruang.isVisible()) {
            ruang.isCek();
            ruang.emptTeks();
        }

        if (ruang.isVisible()) {
            ruang.toFront();
            return;
        }
        ruang.setVisible(true);
    }//GEN-LAST:event_BtnSeek6ActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(akses.getresep_dokter()==true){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau dihapus..!!");
                    }else{
                        if(akses.getkode().equals("Admin Utama")){
                            if(Sequel.meghapustf("resep_obat","no_resep",NoResep)==true){
                                TeksKosong();
                                if(tbResepRalan.getSelectedRow()!= -1){
                                    tabMode.removeRow(tbResepRalan.getSelectedRow());
                                }
                            }
                        }else{
                            if(Status.equals("Sudah Terlayani")){
                                JOptionPane.showMessageDialog(rootPane,"Resep sudah tervalidasi ..!!");
                            }else {
                                if(Sequel.meghapustf("resep_obat","no_resep",NoResep)==true){
                                    TeksKosong();
                                    if(tbResepRalan.getSelectedRow()!= -1){
                                        tabMode.removeRow(tbResepRalan.getSelectedRow());
                                    }
                                }   
                            } 
                        }                   
                    }
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(akses.getresep_dokter()==true){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau dihapus..!!");
                    }else{
                        if(akses.getkode().equals("Admin Utama")){
                            if(Sequel.meghapustf("resep_obat","no_resep",NoResep)==true){
                                TeksKosong();
                                if(tbResepRanap.getSelectedRow()!= -1){
                                    tabMode3.removeRow(tbResepRanap.getSelectedRow());
                                }
                            }
                        }else{
                            if(Status.equals("Sudah Terlayani")){
                                JOptionPane.showMessageDialog(rootPane,"Resep sudah tervalidasi ..!!");
                            }else {
                                if(Sequel.meghapustf("resep_obat","no_resep",NoResep)==true){
                                    TeksKosong();
                                    if(tbResepRanap.getSelectedRow()!= -1){
                                        tabMode3.removeRow(tbResepRanap.getSelectedRow());
                                    }
                                } 
                            } 
                        }                   
                    }
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(akses.getpermintaan_stok_obat_pasien()==true){
                    if(tabMode5.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan stok yang mau dihapus..!!");
                    }else{
                        if(akses.getkode().equals("Admin Utama")){
                            if(Sequel.meghapustf("permintaan_stok_obat_pasien","no_permintaan",NoResep)==true){
                                TeksKosong();
                                if(tbPermintaanStok.getSelectedRow()!= -1){
                                    tabMode5.removeRow(tbPermintaanStok.getSelectedRow());
                                }
                            } 
                        }else{
                            if(Status.equals("Sudah Terlayani")){
                                JOptionPane.showMessageDialog(rootPane,"permintaan stok sudah tervalidasi ..!!");
                            }else {
                                if(Sequel.meghapustf("permintaan_stok_obat_pasien","no_permintaan",NoResep)==true){
                                    TeksKosong();
                                    if(tbPermintaanStok.getSelectedRow()!= -1){
                                        tabMode5.removeRow(tbPermintaanStok.getSelectedRow());
                                    }
                                }
                            } 
                        }                   
                    }
                }
            }else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(akses.getpermintaan_resep_pulang()==true){
                    if(tabMode7.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan stok yang mau dihapus..!!");
                    }else{
                        if(akses.getkode().equals("Admin Utama")){
                            if(Sequel.meghapustf("permintaan_resep_pulang","no_permintaan",NoResep)==true){
                                TeksKosong();
                                if(tbPermintaanResepPulang.getSelectedRow()!= -1){
                                    tabMode7.removeRow(tbPermintaanResepPulang.getSelectedRow());
                                }
                            }
                        }else{
                            if(Status.equals("Sudah Terlayani")){
                                JOptionPane.showMessageDialog(rootPane,"permintaan resep pulang sudah tervalidasi ..!!");
                            }else {
                                if(Sequel.meghapustf("permintaan_resep_pulang","no_permintaan",NoResep)==true){
                                    TeksKosong();
                                    if(tbPermintaanResepPulang.getSelectedRow()!= -1){
                                        tabMode7.removeRow(tbPermintaanResepPulang.getSelectedRow());
                                    }
                                }
                            } 
                        }                   
                    }
                }
            }else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep Pulag...!!!!");
                TCari.requestFocus();
            }   
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_SPACE) {
            BtnHapusActionPerformed(null);
        } else {
            Valid.pindah(evt, BtnHapus, BtnEdit);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        aktif=true;
    }//GEN-LAST:event_formWindowActivated

    private void formWindowDeactivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowDeactivated
        aktif=false;
    }//GEN-LAST:event_formWindowDeactivated

    private void tbPermintaanStokMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPermintaanStokMouseClicked
        if(tabMode5.getRowCount()!=0){
            try {
                getData3();
            } catch (java.lang.NullPointerException e) {
            }
            if(evt.getClickCount()==2){
                if(akses.getstok_obat_pasien()==true){
                    BtnTambahActionPerformed(null);
                }
            }
        }
    }//GEN-LAST:event_tbPermintaanStokMouseClicked

    private void tbPermintaanStokKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPermintaanStokKeyPressed
        if(tabMode5.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData3();
                } catch (java.lang.NullPointerException e) {
                }
                if(akses.getstok_obat_pasien()==true){
                    BtnTambahActionPerformed(null);
                }                    
            }
        }
    }//GEN-LAST:event_tbPermintaanStokKeyPressed

    private void BtnPenyerahanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPenyerahanActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(akses.getberi_obat()==true){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau diserahkan..!!");
                    }else{
                        Sequel.queryu("delete from antriapotek3");
                        Sequel.queryu("insert into antriapotek3 values('"+NoResep+"','1','"+NoRawat+"')");
                        Sequel.queryu("delete from bukti_penyerahan_resep_obat where no_resep='"+NoResep+"'");
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk mengvalidasi...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            JOptionPane.showMessageDialog(null,"Maaf, Penyerahan resep hanya untuk rawat jalan..!!!!");
            TCari.requestFocus();
        }
    }//GEN-LAST:event_BtnPenyerahanActionPerformed

    private void BtnPenyerahanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPenyerahanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPenyerahanActionPerformed(null);
        }else{
           Valid.pindah(evt,BtnHapus,BtnPrint);
        }
    }//GEN-LAST:event_BtnPenyerahanKeyPressed

    private void tbPermintaanResepPulangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPermintaanResepPulangMouseClicked
        if(tabMode7.getRowCount()!=0){
            try {
                getData4();
            } catch (java.lang.NullPointerException e) {
            }
            if(evt.getClickCount()==2){
                if(akses.getresep_pulang()==true){
                    BtnTambahActionPerformed(null);
                }
            }
        }
    }//GEN-LAST:event_tbPermintaanResepPulangMouseClicked

    private void tbPermintaanResepPulangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPermintaanResepPulangKeyPressed
        if(tabMode7.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData4();
                } catch (java.lang.NullPointerException e) {
                }
                if(akses.getresep_pulang()==true){
                    BtnTambahActionPerformed(null);
                }                    
            }
        }
    }//GEN-LAST:event_tbPermintaanResepPulangKeyPressed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        isMenu();
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void BtnPemberianObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPemberianObatActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(akses.getberi_obat()==true){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang sudah divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            if (pemberianobat == null || !pemberianobat.isDisplayable()) {
                                pemberianobat=new DlgPemberianObat(null,false);
                                pemberianobat.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                                pemberianobat.addWindowListener(new WindowAdapter() {
                                    @Override
                                    public void windowClosed(WindowEvent e) {
                                        pemberianobat=null;
                                    }
                                }); 

                                pemberianobat.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                                pemberianobat.setLocationRelativeTo(internalFrame1);
                            }
                            if (pemberianobat == null) return;
                            if (!pemberianobat.isVisible()) {
                                pemberianobat.isCek();
                                pemberianobat.setNoRm3(NoRawat,DTPCari1.getDate(),DTPCari2.getDate(),"ralan");
                                pemberianobat.tampilPO3();  
                            }

                            if (pemberianobat.isVisible()) {
                                pemberianobat.toFront();
                                return;
                            }
                            pemberianobat.setVisible(true);
                        }else{
                            JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data yang sudah divalidasi..!!");
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk melihat data yang sudah divalidasi...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(akses.getberi_obat()==true){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang sudah divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            if (pemberianobat == null || !pemberianobat.isDisplayable()) {
                                pemberianobat=new DlgPemberianObat(null,false);
                                pemberianobat.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                                pemberianobat.addWindowListener(new WindowAdapter() {
                                    @Override
                                    public void windowClosed(WindowEvent e) {
                                        pemberianobat=null;
                                    }
                                }); 

                                pemberianobat.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                                pemberianobat.setLocationRelativeTo(internalFrame1);
                            }
                            if (pemberianobat == null) return;
                            if (!pemberianobat.isVisible()) {
                                pemberianobat.isCek();
                                pemberianobat.setNoRm3(NoRawat,DTPCari1.getDate(),DTPCari2.getDate(),"ranap");
                                pemberianobat.tampilPO3();  
                            }

                            if (pemberianobat.isVisible()) {
                                pemberianobat.toFront();
                                return;
                            }
                            pemberianobat.setVisible(true);
                        }else{
                            JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data yang sudah divalidasi..!!");
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk melihat data yang sudah divalidasi...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(akses.getstok_obat_pasien()==true){
                    if(tabMode5.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan stok pasien yang sudah divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                            DlgStokPasien opname=new DlgStokPasien(null,false);
                            opname.isCek();
                            opname.setNoRm2(NoRawat,DTPCari1.getDate(),DTPCari2.getDate());
                            opname.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            opname.setLocationRelativeTo(internalFrame1);
                            opname.setAlwaysOnTop(false);
                            opname.setVisible(true);
                            this.setCursor(Cursor.getDefaultCursor());
                        }else{
                            JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data yang sudah divalidasi..!!");
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk melihat data yang sudah divalidasi...!!!!");
                    TCari.requestFocus();
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(akses.getresep_pulang()==true){
                    if(tabMode7.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data permintaan resep pulang yang sudah divalidasi..!!");
                    }else{
                        if(Status.equals("Sudah Terlayani")){
                            DlgResepPulang reseppulang=new DlgResepPulang(null,false);
                            reseppulang.isCek();
                            reseppulang.setNoRm(NoRawat,NoRM,Pasien,DTPCari1.getDate(),DTPCari2.getDate());
                            reseppulang.tampil2();
                            reseppulang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            reseppulang.setLocationRelativeTo(internalFrame1);
                            reseppulang.setVisible(true);
                        }else {                           
                            JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data yang sudah divalidasi..!!");               
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk mengvalidasi...!!!!");
                    TCari.requestFocus();
                }
            } else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep Pulang...!!!!");
                TCari.requestFocus();
            }      
        }
    }//GEN-LAST:event_BtnPemberianObatActionPerformed

    private void BtnPiutangObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPiutangObatActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (piutangjual == null || !piutangjual.isDisplayable()) {
                        piutangjual=new DlgPiutang(null,false);
                        piutangjual.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        piutangjual.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                piutangjual=null;
                            }
                        }); 

                        piutangjual.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        piutangjual.setLocationRelativeTo(internalFrame1);
                    }
                    if (piutangjual == null) return;
                    if (!piutangjual.isVisible()) {
                        piutangjual.isCek();
                        piutangjual.emptTeks();
                        piutangjual.setPasien(NoRawat,NoRM,Pasien);  
                    }

                    if (piutangjual.isVisible()) {
                        piutangjual.toFront();
                        return;
                    }
                    piutangjual.setVisible(true);
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (piutangjual == null || !piutangjual.isDisplayable()) {
                        piutangjual=new DlgPiutang(null,false);
                        piutangjual.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        piutangjual.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                piutangjual=null;
                            }
                        }); 

                        piutangjual.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        piutangjual.setLocationRelativeTo(internalFrame1);
                    }
                    if (piutangjual == null) return;
                    if (!piutangjual.isVisible()) {
                        piutangjual.isCek();
                        piutangjual.emptTeks();
                        piutangjual.setPasien(NoRawat,NoRM,Pasien);  
                    }

                    if (piutangjual.isVisible()) {
                        piutangjual.toFront();
                        return;
                    }
                    piutangjual.setVisible(true);
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(tabMode5.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (piutangjual == null || !piutangjual.isDisplayable()) {
                        piutangjual=new DlgPiutang(null,false);
                        piutangjual.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        piutangjual.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                piutangjual=null;
                            }
                        }); 

                        piutangjual.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        piutangjual.setLocationRelativeTo(internalFrame1);
                    }
                    if (piutangjual == null) return;
                    if (!piutangjual.isVisible()) {
                        piutangjual.isCek();
                        piutangjual.emptTeks();
                        piutangjual.setPasien(NoRawat,NoRM,Pasien);  
                    }

                    if (piutangjual.isVisible()) {
                        piutangjual.toFront();
                        return;
                    }
                    piutangjual.setVisible(true);
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(tabMode7.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (piutangjual == null || !piutangjual.isDisplayable()) {
                        piutangjual=new DlgPiutang(null,false);
                        piutangjual.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        piutangjual.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                piutangjual=null;
                            }
                        }); 

                        piutangjual.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        piutangjual.setLocationRelativeTo(internalFrame1);
                    }
                    if (piutangjual == null) return;
                    if (!piutangjual.isVisible()) {
                        piutangjual.isCek();
                        piutangjual.emptTeks();
                        piutangjual.setPasien(NoRawat,NoRM,Pasien);  
                    }

                    if (piutangjual.isVisible()) {
                        piutangjual.toFront();
                        return;
                    }
                    piutangjual.setVisible(true);
                }
            } else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep Pulang...!!!!");
                TCari.requestFocus();
            }      
        }
    }//GEN-LAST:event_BtnPiutangObatActionPerformed

    private void BtnKonselingFarmasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKonselingFarmasiActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dilakukan konseling..!!");
                }else{
                    if (konselingfamasi == null || !konselingfamasi.isDisplayable()) {
                        konselingfamasi=new RMKonselingFarmasi(null,false);
                        konselingfamasi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        konselingfamasi.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                konselingfamasi=null;
                            }
                        }); 

                        konselingfamasi.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        konselingfamasi.setLocationRelativeTo(internalFrame1);
                    }
                    if (konselingfamasi == null) return;
                    if (!konselingfamasi.isVisible()) {
                        konselingfamasi.isCek();
                        konselingfamasi.emptTeks();
                        konselingfamasi.setNoRm(NoRawat,DTPCari2.getDate());  
                    }

                    if (konselingfamasi.isVisible()) {
                        konselingfamasi.toFront();
                        return;
                    }
                    konselingfamasi.setVisible(true);
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dilakukan konseling..!!");
                }else{
                    if (konselingfamasi == null || !konselingfamasi.isDisplayable()) {
                        konselingfamasi=new RMKonselingFarmasi(null,false);
                        konselingfamasi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        konselingfamasi.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                konselingfamasi=null;
                            }
                        }); 

                        konselingfamasi.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        konselingfamasi.setLocationRelativeTo(internalFrame1);
                    }
                    if (konselingfamasi == null) return;
                    if (!konselingfamasi.isVisible()) {
                        konselingfamasi.isCek();
                        konselingfamasi.emptTeks();
                        konselingfamasi.setNoRm(NoRawat,DTPCari2.getDate());  
                    }

                    if (konselingfamasi.isVisible()) {
                        konselingfamasi.toFront();
                        return;
                    }
                    konselingfamasi.setVisible(true);
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(tabMode5.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dilakukan konseling..!!");
                }else{
                    if (konselingfamasi == null || !konselingfamasi.isDisplayable()) {
                        konselingfamasi=new RMKonselingFarmasi(null,false);
                        konselingfamasi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        konselingfamasi.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                konselingfamasi=null;
                            }
                        }); 

                        konselingfamasi.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        konselingfamasi.setLocationRelativeTo(internalFrame1);
                    }
                    if (konselingfamasi == null) return;
                    if (!konselingfamasi.isVisible()) {
                        konselingfamasi.isCek();
                        konselingfamasi.emptTeks();
                        konselingfamasi.setNoRm(NoRawat,DTPCari2.getDate());  
                    }

                    if (konselingfamasi.isVisible()) {
                        konselingfamasi.toFront();
                        return;
                    }
                    konselingfamasi.setVisible(true);
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            } else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }      
        }
    }//GEN-LAST:event_BtnKonselingFarmasiActionPerformed

    private void BtnRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRiwayatActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(akses.getberi_obat()==true){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data..!!");
                    }else{
                        if (resume == null || !resume.isDisplayable()) {
                            resume=new RMRiwayatPerawatan(null,true);
                            resume.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                            resume.addWindowListener(new WindowAdapter() {
                                @Override
                                public void windowClosed(WindowEvent e) {
                                    resume=null;
                                }
                            }); 

                            resume.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            resume.setLocationRelativeTo(internalFrame1);
                        }
                        if (resume == null) return;
                        if (!resume.isVisible()) {
                            resume.setNoRm(NoRM,Pasien); 
                        }

                        if (resume.isVisible()) {
                            resume.toFront();
                            return;
                        }
                        resume.setVisible(true);
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk melihat data yang sudah divalidasi...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(akses.getberi_obat()==true){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data..!!");
                    }else{
                        if (resume == null || !resume.isDisplayable()) {
                            resume=new RMRiwayatPerawatan(null,true);
                            resume.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                            resume.addWindowListener(new WindowAdapter() {
                                @Override
                                public void windowClosed(WindowEvent e) {
                                    resume=null;
                                }
                            }); 

                            resume.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            resume.setLocationRelativeTo(internalFrame1);
                        }
                        if (resume == null) return;
                        if (!resume.isVisible()) {
                            resume.setNoRm(NoRM,Pasien); 
                        }

                        if (resume.isVisible()) {
                            resume.toFront();
                            return;
                        }
                        resume.setVisible(true);
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk melihat data yang sudah divalidasi...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(akses.getstok_obat_pasien()==true){
                    if(tabMode5.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data..!!");
                    }else{
                        if (resume == null || !resume.isDisplayable()) {
                            resume=new RMRiwayatPerawatan(null,true);
                            resume.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                            resume.addWindowListener(new WindowAdapter() {
                                @Override
                                public void windowClosed(WindowEvent e) {
                                    resume=null;
                                }
                            }); 

                            resume.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            resume.setLocationRelativeTo(internalFrame1);
                        }
                        if (resume == null) return;
                        if (!resume.isVisible()) {
                            resume.setNoRm(NoRM,Pasien); 
                        }

                        if (resume.isVisible()) {
                            resume.toFront();
                            return;
                        }
                        resume.setVisible(true);
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk melihat data yang sudah divalidasi...!!!!");
                    TCari.requestFocus();
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(akses.getresep_pulang()==true){
                    if(tabMode7.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data..!!");
                    }else{
                        if (resume == null || !resume.isDisplayable()) {
                            resume=new RMRiwayatPerawatan(null,true);
                            resume.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                            resume.addWindowListener(new WindowAdapter() {
                                @Override
                                public void windowClosed(WindowEvent e) {
                                    resume=null;
                                }
                            }); 

                            resume.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            resume.setLocationRelativeTo(internalFrame1);
                        }
                        if (resume == null) return;
                        if (!resume.isVisible()) {
                            resume.setNoRm(NoRM,Pasien); 
                        }

                        if (resume.isVisible()) {
                            resume.toFront();
                            return;
                        }
                        resume.setVisible(true);
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Anda tidak punya hak akses untuk mengvalidasi...!!!!");
                    TCari.requestFocus();
                }
            } else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep Pulang...!!!!");
                TCari.requestFocus();
            }      
        }
    }//GEN-LAST:event_BtnRiwayatActionPerformed

    private void BtnInformasiObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnInformasiObatActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (pio == null || !pio.isDisplayable()) {
                        pio=new DlgPermintaanPelayananInformasiObat(null,false);
                        pio.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        pio.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                pio=null;
                            }
                        }); 

                        pio.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        pio.setLocationRelativeTo(internalFrame1);
                    }
                    if (pio == null) return;
                    if (!pio.isVisible()) {
                        pio.isCek();
                        pio.emptTeks();
                        pio.setNoRm(NoRawat,NoRM,Pasien);
                    }

                    if (pio.isVisible()) {
                        pio.toFront();
                        return;
                    }
                    pio.setVisible(true);
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (pio == null || !pio.isDisplayable()) {
                        pio=new DlgPermintaanPelayananInformasiObat(null,false);
                        pio.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        pio.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                pio=null;
                            }
                        }); 

                        pio.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        pio.setLocationRelativeTo(internalFrame1);
                    }
                    if (pio == null) return;
                    if (!pio.isVisible()) {
                        pio.isCek();
                        pio.emptTeks();
                        pio.setNoRm(NoRawat,NoRM,Pasien);
                    }

                    if (pio.isVisible()) {
                        pio.toFront();
                        return;
                    }
                    pio.setVisible(true);
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(tabMode5.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (pio == null || !pio.isDisplayable()) {
                        pio=new DlgPermintaanPelayananInformasiObat(null,false);
                        pio.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        pio.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                pio=null;
                            }
                        }); 

                        pio.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        pio.setLocationRelativeTo(internalFrame1);
                    }
                    if (pio == null) return;
                    if (!pio.isVisible()) {
                        pio.isCek();
                        pio.emptTeks();
                        pio.setNoRm(NoRawat,NoRM,Pasien);
                    }

                    if (pio.isVisible()) {
                        pio.toFront();
                        return;
                    }
                    pio.setVisible(true);
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(tabMode7.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                }else{
                    if (pio == null || !pio.isDisplayable()) {
                        pio=new DlgPermintaanPelayananInformasiObat(null,false);
                        pio.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        pio.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                pio=null;
                            }
                        }); 

                        pio.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        pio.setLocationRelativeTo(internalFrame1);
                    }
                    if (pio == null) return;
                    if (!pio.isVisible()) {
                        pio.isCek();
                        pio.emptTeks();
                        pio.setNoRm(NoRawat,NoRM,Pasien);
                    }

                    if (pio.isVisible()) {
                        pio.toFront();
                        return;
                    }
                    pio.setVisible(true);
                }
            } else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep Pulang...!!!!");
                TCari.requestFocus();
            }      
        }
    }//GEN-LAST:event_BtnInformasiObatActionPerformed

    private void BtnSEPBPJSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSEPBPJSActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien terlebih dahulu..!!");
                }else{
                    if (datasep == null || !datasep.isDisplayable()) {
                        datasep=new BPJSDataSEP(null,false);
                        datasep.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        datasep.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                datasep=null;
                            }
                        }); 

                        datasep.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        datasep.setLocationRelativeTo(internalFrame1);
                    }
                    if (datasep == null) return;
                    if (!datasep.isVisible()) {
                        datasep.isCek();
                        datasep.setNoRm3(NoRawat,DTPCari1.getDate()); 
                    }

                    if (datasep.isVisible()) {
                        datasep.toFront();
                        return;
                    }
                    datasep.setVisible(true);
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, hanya untuk rawat jalan kebutuhan klaim 23 hari...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            JOptionPane.showMessageDialog(null,"Maaf, hanya untuk rawat jalan kebutuhan klaim obat Apotek Online BPJS...!!!!");     
        }
    }//GEN-LAST:event_BtnSEPBPJSActionPerformed

    private void BtnObat23HariBPJSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnObat23HariBPJSActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien terlebih dahulu..!!");
                }else{
                    if(Status.equals("Sudah Terlayani")){
                        try {
                            ps3=koneksi.prepareStatement("select bridging_sep.no_sep,bridging_sep.no_kartu,bridging_sep.kdpolitujuan,bridging_sep.nmpolitujuan,bridging_sep.kddpjp,bridging_sep.nmdpdjp,bridging_sep.tglsep from bridging_sep where bridging_sep.no_rawat=?");
                            try {
                                ps3.setString(1,NoRawat);
                                rs3=ps3.executeQuery();
                                if(rs3.next()){
                                    if (apol == null || !apol.isDisplayable()) {
                                        apol=new ApotekBPJSInputResepObat(null,false);
                                        apol.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                                        apol.addWindowListener(new WindowAdapter() {
                                            @Override
                                            public void windowClosed(WindowEvent e) {
                                                apol=null;
                                            }
                                        }); 

                                        apol.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                                        apol.setLocationRelativeTo(internalFrame1);
                                    }
                                    if (apol == null) return;
                                    if (!apol.isVisible()) {
                                        apol.setNoRm(NoRawat,NoRM,Pasien,TglPeresepan,JamPeresepan,NoResep,rs3.getString("no_sep"),rs3.getString("no_kartu"),rs3.getString("kdpolitujuan"),rs3.getString("nmpolitujuan"),rs3.getString("kddpjp"),rs3.getString("nmdpdjp"),rs3.getString("tglsep"));
                                    }
                                    if (apol.isVisible()) {
                                        apol.toFront();
                                        return;
                                    }
                                    apol.setVisible(true);
                                }else{
                                    JOptionPane.showMessageDialog(null,"Maaf, data SEP tidak ditemukan...!!!!");
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi : "+e);
                            } finally{
                                if(rs3!=null){
                                    rs3.close();
                                }   
                                if(ps3!=null){
                                    ps3.close();
                                }   
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi : "+e);
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data yang sudah divalidasi..!!");
                    }
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, hanya untuk rawat jalan kebutuhan klaim obat Apotek Online BPJS...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data resep dokter yang mau divalidasi..!!");
                }else{
                    if(Status.equals("Sudah Terlayani")){
                        try {
                            ps3=koneksi.prepareStatement("select bridging_sep.no_sep,bridging_sep.no_kartu,bridging_sep.kddpjp,bridging_sep.nmdpdjp,bridging_sep.tglsep from bridging_sep where bridging_sep.no_rawat=?");
                            try {
                                ps3.setString(1,NoRawat);
                                rs3=ps3.executeQuery();
                                if(rs3.next()){
                                    if (apol == null || !apol.isDisplayable()) {
                                        apol=new ApotekBPJSInputResepObat(null,false);
                                        apol.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                                        apol.addWindowListener(new WindowAdapter() {
                                            @Override
                                            public void windowClosed(WindowEvent e) {
                                                apol=null;
                                            }
                                        }); 

                                        apol.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                                        apol.setLocationRelativeTo(internalFrame1);
                                    }
                                    if (apol == null) return;
                                    if (!apol.isVisible()) {
                                        apol.setNoRm(NoRawat,NoRM,Pasien,TglPeresepan,JamPeresepan,NoResep,rs3.getString("no_sep"),rs3.getString("no_kartu"),KodeRuang,Ruang,rs3.getString("kddpjp"),rs3.getString("nmdpdjp"),rs3.getString("tglsep"));
                                    }
                                    if (apol.isVisible()) {
                                        apol.toFront();
                                        return;
                                    }
                                    apol.setVisible(true);
                                }else{
                                    JOptionPane.showMessageDialog(null,"Maaf, data SEP tidak ditemukan...!!!!");
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi : "+e);
                            } finally{
                                if(rs3!=null){
                                    rs3.close();
                                }   
                                if(ps3!=null){
                                    ps3.close();
                                }   
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi : "+e);
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data yang sudah divalidasi..!!");
                    }
                }
            }else {
                JOptionPane.showMessageDialog(null,"Maaf, hanya untuk rawat inap kebutuhan klaim obat Apotek Online BPJS...!!!!");
                TCari.requestFocus();
            }    
        }
    }//GEN-LAST:event_BtnObat23HariBPJSActionPerformed

    private void BtnResepLuarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnResepLuarActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dibuatkan resep luar..!!");
                }else{
                    if (resepluar == null || !resepluar.isDisplayable()) {
                        resepluar=new InventoryResepLuar(null,false);
                        resepluar.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        resepluar.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                resepluar=null;
                            }
                        }); 

                        resepluar.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        resepluar.setLocationRelativeTo(internalFrame1);
                    }
                    if (resepluar == null) return;
                    if (!resepluar.isVisible()) {
                        resepluar.isCek();
                        resepluar.setNoRm(NoRawat,KodeDokter,DokterPeresep,NoRM+" "+Pasien); 
                    }

                    if (resepluar.isVisible()) {
                        resepluar.toFront();
                        return;
                    }
                    resepluar.setVisible(true);
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dibuatkan resep luar..!!");
                }else{
                    if (resepluar == null || !resepluar.isDisplayable()) {
                        resepluar=new InventoryResepLuar(null,false);
                        resepluar.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        resepluar.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                resepluar=null;
                            }
                        }); 

                        resepluar.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        resepluar.setLocationRelativeTo(internalFrame1);
                    }
                    if (resepluar == null) return;
                    if (!resepluar.isVisible()) {
                        resepluar.isCek();
                        resepluar.setNoRm(NoRawat,KodeDokter,DokterPeresep,NoRM+" "+Pasien); 
                    }

                    if (resepluar.isVisible()) {
                        resepluar.toFront();
                        return;
                    }
                    resepluar.setVisible(true);
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(tabMode5.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dibuatkan resep luar..!!");
                }else{
                    if (resepluar == null || !resepluar.isDisplayable()) {
                        resepluar=new InventoryResepLuar(null,false);
                        resepluar.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        resepluar.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                resepluar=null;
                            }
                        }); 

                        resepluar.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        resepluar.setLocationRelativeTo(internalFrame1);
                    }
                    if (resepluar == null) return;
                    if (!resepluar.isVisible()) {
                        resepluar.isCek();
                        resepluar.setNoRm(NoRawat,KodeDokter,DokterPeresep,NoRM+" "+Pasien); 
                    }

                    if (resepluar.isVisible()) {
                        resepluar.toFront();
                        return;
                    }
                    resepluar.setVisible(true);
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Stok...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                if(tabMode7.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dibuatkan resep luar..!!");
                }else{
                    if (resepluar == null || !resepluar.isDisplayable()) {
                        resepluar=new InventoryResepLuar(null,false);
                        resepluar.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        resepluar.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                resepluar=null;
                            }
                        }); 

                        resepluar.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        resepluar.setLocationRelativeTo(internalFrame1);
                    }
                    if (resepluar == null) return;
                    if (!resepluar.isVisible()) {
                        resepluar.isCek();
                        resepluar.setNoRm(NoRawat,KodeDokter,DokterPeresep,NoRM+" "+Pasien); 
                    }

                    if (resepluar.isVisible()) {
                        resepluar.toFront();
                        return;
                    }
                    resepluar.setVisible(true);
                }
            }else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Permintaan Resep Pulang...!!!!");
                TCari.requestFocus();
            }      
        }
    }//GEN-LAST:event_BtnResepLuarActionPerformed

    private void BtnResepAwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnResepAwalActionPerformed
        String pilihan =(String)JOptionPane.showInputDialog(null,"Silahkan pilih cetakan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan","Laporan PDF E-Sign","Laporan PDF Sertisign"},"Laporan");
        if(pilihan==null){
            pilihan="";
        }
        if(pilihan.equals("Laporan")){
            if(TabPilihRawat.getSelectedIndex()==0){
                if(TabRawatJalan.getSelectedIndex()==0){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                        StringBuilder iyemcetak = new StringBuilder();
                        try {
                            i=0;
                            ps=koneksi.prepareStatement(
                                "select databarang.nama_brng,resep_dokter.aturan_pakai,resep_dokter.jml,kodesatuan.satuan "+
                                "from resep_obat inner join resep_dokter on resep_obat.no_resep=resep_dokter.no_resep "+
                                "inner join databarang on databarang.kode_brng=resep_dokter.kode_brng "+
                                "inner join kodesatuan on kodesatuan.kode_sat=databarang.kode_sat "+
                                "where resep_obat.no_resep=? and resep_dokter.aturan_pakai<>''");
                            try {
                                ps.setString(1,NoResep);
                                rs=ps.executeQuery();
                                while(rs.next()){
                                    iyemcetak.append("{").
                                                    append("\"no\":\"").append(i).append("\",").
                                                    append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_brng"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(rs.getString("satuan"))).append("\"").
                                                append("},");
                                    i++;
                                }
                            } catch (Exception e) {
                                System.out.println("Notif 1 : "+e);
                            } finally{
                                if(rs!=null){
                                    rs.close();
                                }
                                if(ps!=null){
                                    ps.close();
                                }
                            }

                            ps=koneksi.prepareStatement(
                                "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,resep_dokter_racikan.aturan_pakai,"+
                                "resep_dokter_racikan.jml_dr,metode_racik.nm_racik " +
                                "from resep_obat inner join resep_dokter_racikan on resep_dokter_racikan.no_resep=resep_obat.no_resep "+
                                "inner join metode_racik on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where resep_obat.no_resep=?");
                            try {
                                ps.setString(1,NoResep);
                                rs=ps.executeQuery();
                                while(rs.next()){
                                    rincianobat="";
                                    ps2=koneksi.prepareStatement(
                                        "select databarang.nama_brng,resep_dokter_racikan_detail.jml from resep_dokter_racikan_detail "+
                                        "inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                        "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                    try {
                                        ps2.setString(1,NoResep);
                                        ps2.setString(2,rs.getString("no_racik"));
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+","+rincianobat;
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi Detail Racikan : "+e);
                                    } finally{
                                        if(rs2!=null){
                                            rs2.close();
                                        }
                                        if(ps2!=null){
                                            ps2.close();
                                        }
                                    }
                                    rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                    iyemcetak.append("{").
                                                    append("\"no\":\"").append(i).append("\",").
                                                    append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml_dr"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(rs.getString("nm_racik"))).append("\"").
                                                append("},");
                                    i++;
                                }
                            } catch (Exception e) {
                                System.out.println("Notif Racikan : "+e);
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

                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",Sequel.cariIsi("select reg_periksa.kd_pj from reg_periksa where reg_periksa.no_rawat=?",NoRawat)));
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("tanggal",TglPeresepan);
                        param.put("norawat",NoRawat);
                        param.put("pasien",Pasien);
                        param.put("norm",NoRM);
                        param.put("peresep",DokterPeresep);
                        param.put("noresep",NoResep);
                        finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KodeDokter);
                        param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPeresep+"\nID "+(finger.equals("")?KodeDokter:finger)+"\n"+Valid.SetTgl3(TglPeresepan));
                        param.put("jam",JamPeresepan);
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportjson("rptLembarObat2.jasper","report","::[ Lembar Pemberian Obat ]::",iyemcetak,param);
                        iyemcetak=null;
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }else if(TabRawatJalan.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(TabRawatInap.getSelectedIndex()==0){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                        StringBuilder iyemcetak = new StringBuilder();
                        try {
                            i=0;
                            ps=koneksi.prepareStatement(
                                "select databarang.nama_brng,resep_dokter.aturan_pakai,resep_dokter.jml,kodesatuan.satuan "+
                                "from resep_obat inner join resep_dokter on resep_obat.no_resep=resep_dokter.no_resep "+
                                "inner join databarang on databarang.kode_brng=resep_dokter.kode_brng "+
                                "inner join kodesatuan on kodesatuan.kode_sat=databarang.kode_sat "+
                                "where resep_obat.no_resep=? and resep_dokter.aturan_pakai<>''");
                            try {
                                ps.setString(1,NoResep);
                                rs=ps.executeQuery();
                                while(rs.next()){
                                    iyemcetak.append("{").
                                                    append("\"no\":\"").append(i).append("\",").
                                                    append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_brng"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(rs.getString("satuan"))).append("\"").
                                                append("},");
                                    i++;
                                }
                            } catch (Exception e) {
                                System.out.println("Notif 1 : "+e);
                            } finally{
                                if(rs!=null){
                                    rs.close();
                                }
                                if(ps!=null){
                                    ps.close();
                                }
                            }

                            ps=koneksi.prepareStatement(
                                "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,resep_dokter_racikan.aturan_pakai,"+
                                "resep_dokter_racikan.jml_dr,metode_racik.nm_racik " +
                                "from resep_obat inner join resep_dokter_racikan on resep_dokter_racikan.no_resep=resep_obat.no_resep "+
                                "inner join metode_racik on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where resep_obat.no_resep=?");
                            try {
                                ps.setString(1,NoResep);
                                rs=ps.executeQuery();
                                while(rs.next()){
                                    rincianobat="";
                                    ps2=koneksi.prepareStatement(
                                        "select databarang.nama_brng,resep_dokter_racikan_detail.jml from resep_dokter_racikan_detail "+
                                        "inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                        "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                    try {
                                        ps2.setString(1,NoResep);
                                        ps2.setString(2,rs.getString("no_racik"));
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+","+rincianobat;
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi Detail Racikan : "+e);
                                    } finally{
                                        if(rs2!=null){
                                            rs2.close();
                                        }
                                        if(ps2!=null){
                                            ps2.close();
                                        }
                                    }
                                    rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                    iyemcetak.append("{").
                                                    append("\"no\":\"").append(i).append("\",").
                                                    append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml_dr"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(rs.getString("nm_racik"))).append("\"").
                                                append("},");
                                    i++;
                                }
                            } catch (Exception e) {
                                System.out.println("Notif Racikan : "+e);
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

                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",Sequel.cariIsi("select reg_periksa.kd_pj from reg_periksa where reg_periksa.no_rawat=?",NoRawat)));
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("tanggal",TglPeresepan);
                        param.put("norawat",NoRawat);
                        param.put("pasien",Pasien);
                        param.put("norm",NoRM);
                        param.put("peresep",DokterPeresep);
                        param.put("noresep",NoResep);
                        finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KodeDokter);
                        param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPeresep+"\nID "+(finger.equals("")?KodeDokter:finger)+"\n"+Valid.SetTgl3(TglPeresepan));
                        param.put("jam",JamPeresepan);
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportjson("rptLembarObat2.jasper","report","::[ Lembar Pemberian Obat ]::",iyemcetak,param);
                        iyemcetak=null;
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }else if(TabRawatInap.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka daftar resep Rawat Jalan/Rawat Inap...!!!!");
                    TCari.requestFocus();
                }
            }
        }else if(pilihan.equals("Laporan PDF E-Sign")){
            if(TabPilihRawat.getSelectedIndex()==0){
                if(TabRawatJalan.getSelectedIndex()==0){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            WindowPhrase.setAlwaysOnTop(true);
                            WindowPhrase.setLocationRelativeTo(internalFrame1);
                            WindowPhrase.setVisible(true);
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                }else if(TabRawatJalan.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(TabRawatInap.getSelectedIndex()==0){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            WindowPhrase.setAlwaysOnTop(true);
                            WindowPhrase.setLocationRelativeTo(internalFrame1);
                            WindowPhrase.setVisible(true);
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                }else if(TabRawatInap.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka daftar resep Rawat Jalan/Rawat Inap...!!!!");
                    TCari.requestFocus();
                }
            }
        }else if(pilihan.equals("Laporan PDF Sertisign")){
            if(TabPilihRawat.getSelectedIndex()==0){
                if(TabRawatJalan.getSelectedIndex()==0){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                i=0;
                                ps=koneksi.prepareStatement(
                                    "select databarang.nama_brng,resep_dokter.aturan_pakai,resep_dokter.jml,kodesatuan.satuan "+
                                    "from resep_obat inner join resep_dokter on resep_obat.no_resep=resep_dokter.no_resep "+
                                    "inner join databarang on databarang.kode_brng=resep_dokter.kode_brng "+
                                    "inner join kodesatuan on kodesatuan.kode_sat=databarang.kode_sat "+
                                    "where resep_obat.no_resep=? and resep_dokter.aturan_pakai<>''");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_brng"))).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("satuan"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 1 : "+e);
                                } finally{
                                    if(rs!=null){
                                        rs.close();
                                    }
                                    if(ps!=null){
                                        ps.close();
                                    }
                                }

                                ps=koneksi.prepareStatement(
                                    "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,resep_dokter_racikan.aturan_pakai,"+
                                    "resep_dokter_racikan.jml_dr,metode_racik.nm_racik " +
                                    "from resep_obat inner join resep_dokter_racikan on resep_dokter_racikan.no_resep=resep_obat.no_resep "+
                                    "inner join metode_racik on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where resep_obat.no_resep=?");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        rincianobat="";
                                        ps2=koneksi.prepareStatement(
                                            "select databarang.nama_brng,resep_dokter_racikan_detail.jml from resep_dokter_racikan_detail "+
                                            "inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                            "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                        try {
                                            ps2.setString(1,NoResep);
                                            ps2.setString(2,rs.getString("no_racik"));
                                            rs2=ps2.executeQuery();
                                            while(rs2.next()){
                                                rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+","+rincianobat;
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi Detail Racikan : "+e);
                                        } finally{
                                            if(rs2!=null){
                                                rs2.close();
                                            }
                                            if(ps2!=null){
                                                ps2.close();
                                            }
                                        }
                                        rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml_dr"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("nm_racik"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif Racikan : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",Sequel.cariIsi("select reg_periksa.kd_pj from reg_periksa where reg_periksa.no_rawat=?",NoRawat)));
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("tanggal",TglPeresepan);
                            param.put("norawat",NoRawat);
                            param.put("pasien",Pasien);
                            param.put("norm",NoRM);
                            param.put("peresep",DokterPeresep);
                            param.put("noresep",NoResep);
                            param.put("finger","#1A");
                            param.put("jam",JamPeresepan);
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            if(Valid.MyReportjsonPDF2("rptLembarObat2TTE.jasper","report","::[ Lembar Pemberian Obat ]::",iyemcetak,param)){
                                File f = new File("./report/rptLembarObat2TTE.pdf");
                                try {
                                    HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                                    post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                                    post.addHeader("Accept","application/json");
                                    MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                        .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                        .addTextBody("signer",Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?", akses.getkode()))
                                        .addTextBody("keyword","#1A")
                                        .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPeresep+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(TglPeresepan))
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
                            iyemcetak=null;
                            this.setCursor(Cursor.getDefaultCursor());
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                }else if(TabRawatJalan.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(TabRawatInap.getSelectedIndex()==0){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                i=0;
                                ps=koneksi.prepareStatement(
                                    "select databarang.nama_brng,resep_dokter.aturan_pakai,resep_dokter.jml,kodesatuan.satuan "+
                                    "from resep_obat inner join resep_dokter on resep_obat.no_resep=resep_dokter.no_resep "+
                                    "inner join databarang on databarang.kode_brng=resep_dokter.kode_brng "+
                                    "inner join kodesatuan on kodesatuan.kode_sat=databarang.kode_sat "+
                                    "where resep_obat.no_resep=? and resep_dokter.aturan_pakai<>''");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_brng"))).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("satuan"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 1 : "+e);
                                } finally{
                                    if(rs!=null){
                                        rs.close();
                                    }
                                    if(ps!=null){
                                        ps.close();
                                    }
                                }

                                ps=koneksi.prepareStatement(
                                    "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,resep_dokter_racikan.aturan_pakai,"+
                                    "resep_dokter_racikan.jml_dr,metode_racik.nm_racik " +
                                    "from resep_obat inner join resep_dokter_racikan on resep_dokter_racikan.no_resep=resep_obat.no_resep "+
                                    "inner join metode_racik on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where resep_obat.no_resep=?");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        rincianobat="";
                                        ps2=koneksi.prepareStatement(
                                            "select databarang.nama_brng,resep_dokter_racikan_detail.jml from resep_dokter_racikan_detail "+
                                            "inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                            "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                        try {
                                            ps2.setString(1,NoResep);
                                            ps2.setString(2,rs.getString("no_racik"));
                                            rs2=ps2.executeQuery();
                                            while(rs2.next()){
                                                rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+","+rincianobat;
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi Detail Racikan : "+e);
                                        } finally{
                                            if(rs2!=null){
                                                rs2.close();
                                            }
                                            if(ps2!=null){
                                                ps2.close();
                                            }
                                        }
                                        rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml_dr"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("nm_racik"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif Racikan : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",Sequel.cariIsi("select reg_periksa.kd_pj from reg_periksa where reg_periksa.no_rawat=?",NoRawat)));
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("tanggal",TglPeresepan);
                            param.put("norawat",NoRawat);
                            param.put("pasien",Pasien);
                            param.put("norm",NoRM);
                            param.put("peresep",DokterPeresep);
                            param.put("noresep",NoResep);
                            param.put("finger","#1A");
                            param.put("jam",JamPeresepan);
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            if(Valid.MyReportjsonPDF2("rptLembarObat2TTE.jasper","report","::[ Lembar Pemberian Obat ]::",iyemcetak,param)){
                                File f = new File("./report/rptLembarObat2TTE.pdf");
                                try {
                                    HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                                    post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                                    post.addHeader("Accept","application/json");
                                    MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                        .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                        .addTextBody("signer",Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?", akses.getkode()))
                                        .addTextBody("keyword","#1A")
                                        .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPeresep+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(TglPeresepan))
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
                            iyemcetak=null;
                            this.setCursor(Cursor.getDefaultCursor());
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                }else if(TabRawatInap.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka daftar resep Rawat Jalan/Rawat Inap...!!!!");
                    TCari.requestFocus();
                }
            }
        }
    }//GEN-LAST:event_BtnResepAwalActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf").toURI());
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
            if(TabPilihRawat.getSelectedIndex()==0){
                if(TabRawatJalan.getSelectedIndex()==0){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                i=0;
                                ps=koneksi.prepareStatement(
                                    "select databarang.nama_brng,resep_dokter.aturan_pakai,resep_dokter.jml,kodesatuan.satuan "+
                                    "from resep_obat inner join resep_dokter on resep_obat.no_resep=resep_dokter.no_resep "+
                                    "inner join databarang on databarang.kode_brng=resep_dokter.kode_brng "+
                                    "inner join kodesatuan on kodesatuan.kode_sat=databarang.kode_sat "+
                                    "where resep_obat.no_resep=? and resep_dokter.aturan_pakai<>''");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_brng"))).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("satuan"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 1 : "+e);
                                } finally{
                                    if(rs!=null){
                                        rs.close();
                                    }
                                    if(ps!=null){
                                        ps.close();
                                    }
                                }

                                ps=koneksi.prepareStatement(
                                    "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,resep_dokter_racikan.aturan_pakai,"+
                                    "resep_dokter_racikan.jml_dr,metode_racik.nm_racik " +
                                    "from resep_obat inner join resep_dokter_racikan on resep_dokter_racikan.no_resep=resep_obat.no_resep "+
                                    "inner join metode_racik on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where resep_obat.no_resep=?");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        rincianobat="";
                                        ps2=koneksi.prepareStatement(
                                            "select databarang.nama_brng,resep_dokter_racikan_detail.jml from resep_dokter_racikan_detail "+
                                            "inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                            "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                        try {
                                            ps2.setString(1,NoResep);
                                            ps2.setString(2,rs.getString("no_racik"));
                                            rs2=ps2.executeQuery();
                                            while(rs2.next()){
                                                rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+","+rincianobat;
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi Detail Racikan : "+e);
                                        } finally{
                                            if(rs2!=null){
                                                rs2.close();
                                            }
                                            if(ps2!=null){
                                                ps2.close();
                                            }
                                        }
                                        rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml_dr"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("nm_racik"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif Racikan : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",Sequel.cariIsi("select reg_periksa.kd_pj from reg_periksa where reg_periksa.no_rawat=?",NoRawat)));
                            param.put("tanggal",TglPeresepan);
                            param.put("norawat",NoRawat);
                            param.put("pasien",Pasien);
                            param.put("norm",NoRM);
                            param.put("peresep",DokterPeresep);
                            param.put("noresep",NoResep);
                            param.put("finger","#");
                            param.put("jam",JamPeresepan);
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            if(Valid.MyReportjsonPDF2("rptLembarObat2TTE.jasper","report","::[ Lembar Pemberian Obat ]::",iyemcetak,param)){
                                File f = new File("./report/rptLembarObat2TTE.pdf");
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
                                             "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+DokterPeresep+" ID "+KodeDokter+" Tanggal "+Valid.SetTgl3(TglPeresepan))+"," +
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
                                            try (FileOutputStream fos = new FileOutputStream(new File("DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf"))) {
                                                byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                                fos.write(fileBytes);
                                                WindowPhrase.dispose();
                                                JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                                Desktop.getDesktop().browse(new File("DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf").toURI());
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
                            iyemcetak=null;
                            this.setCursor(Cursor.getDefaultCursor());
                        }
                    }
                }else if(TabRawatJalan.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(TabRawatInap.getSelectedIndex()==0){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                        TCari.requestFocus();
                    }else if(NoRawat.equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dimasukkan piutang..!!");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                i=0;
                                ps=koneksi.prepareStatement(
                                    "select databarang.nama_brng,resep_dokter.aturan_pakai,resep_dokter.jml,kodesatuan.satuan "+
                                    "from resep_obat inner join resep_dokter on resep_obat.no_resep=resep_dokter.no_resep "+
                                    "inner join databarang on databarang.kode_brng=resep_dokter.kode_brng "+
                                    "inner join kodesatuan on kodesatuan.kode_sat=databarang.kode_sat "+
                                    "where resep_obat.no_resep=? and resep_dokter.aturan_pakai<>''");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_brng"))).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("satuan"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 1 : "+e);
                                } finally{
                                    if(rs!=null){
                                        rs.close();
                                    }
                                    if(ps!=null){
                                        ps.close();
                                    }
                                }

                                ps=koneksi.prepareStatement(
                                    "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,resep_dokter_racikan.aturan_pakai,"+
                                    "resep_dokter_racikan.jml_dr,metode_racik.nm_racik " +
                                    "from resep_obat inner join resep_dokter_racikan on resep_dokter_racikan.no_resep=resep_obat.no_resep "+
                                    "inner join metode_racik on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where resep_obat.no_resep=?");
                                try {
                                    ps.setString(1,NoResep);
                                    rs=ps.executeQuery();
                                    while(rs.next()){
                                        rincianobat="";
                                        ps2=koneksi.prepareStatement(
                                            "select databarang.nama_brng,resep_dokter_racikan_detail.jml from resep_dokter_racikan_detail "+
                                            "inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                            "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                        try {
                                            ps2.setString(1,NoResep);
                                            ps2.setString(2,rs.getString("no_racik"));
                                            rs2=ps2.executeQuery();
                                            while(rs2.next()){
                                                rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+","+rincianobat;
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi Detail Racikan : "+e);
                                        } finally{
                                            if(rs2!=null){
                                                rs2.close();
                                            }
                                            if(ps2!=null){
                                                ps2.close();
                                            }
                                        }
                                        rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs.getString("jml_dr"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs.getString("nm_racik"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif Racikan : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",Sequel.cariIsi("select reg_periksa.kd_pj from reg_periksa where reg_periksa.no_rawat=?",NoRawat)));
                            param.put("tanggal",TglPeresepan);
                            param.put("norawat",NoRawat);
                            param.put("pasien",Pasien);
                            param.put("norm",NoRM);
                            param.put("peresep",DokterPeresep);
                            param.put("noresep",NoResep);
                            param.put("finger","#");
                            param.put("jam",JamPeresepan);
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            if(Valid.MyReportjsonPDF2("rptLembarObat2TTE.jasper","report","::[ Lembar Pemberian Obat ]::",iyemcetak,param)){
                                File f = new File("./report/rptLembarObat2TTE.pdf");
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
                                             "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+DokterPeresep+" ID "+KodeDokter+" Tanggal "+Valid.SetTgl3(TglPeresepan))+"," +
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
                                            try (FileOutputStream fos = new FileOutputStream(new File("DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf"))) {
                                                byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                                fos.write(fileBytes);
                                                WindowPhrase.dispose();
                                                JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                                Desktop.getDesktop().browse(new File("DlgDaftarPermintaanResep"+NoRawat.replaceAll("/","")+".pdf").toURI());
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
                            iyemcetak=null;
                            this.setCursor(Cursor.getDefaultCursor());
                        }
                    }
                }else if(TabRawatInap.getSelectedIndex()==1){
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                    TCari.requestFocus();
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan buka daftar resep Rawat Jalan/Rawat Inap...!!!!");
                    TCari.requestFocus();
                }
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void BtnTelaahResepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTelaahResepActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dilakukan konseling..!!");
                }else{
                    if (telaahresep == null || !telaahresep.isDisplayable()) {
                        telaahresep=new InventoryTelaahResep(null,false);
                        telaahresep.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        telaahresep.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                telaahresep=null;
                            }
                        }); 

                        telaahresep.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        telaahresep.setLocationRelativeTo(internalFrame1);
                    }
                    if (telaahresep == null) return;
                    if (!telaahresep.isVisible()) {
                        telaahresep.emptTeks();
                        telaahresep.isCek();
                    }

                    if (telaahresep.isVisible()) {
                        telaahresep.toFront();
                        return;
                    }
                    telaahresep.setVisible(true);
                    telaahresep.setNoRm(NoResep,NoRawat,DTPCari2.getDate());
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dilakukan konseling..!!");
                }else{
                    if (telaahresep == null || !telaahresep.isDisplayable()) {
                        telaahresep=new InventoryTelaahResep(null,false);
                        telaahresep.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        telaahresep.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                telaahresep=null;
                            }
                        }); 

                        telaahresep.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        telaahresep.setLocationRelativeTo(internalFrame1);
                    }
                    if (telaahresep == null) return;
                    if (!telaahresep.isVisible()) {
                        telaahresep.emptTeks();
                        telaahresep.isCek();
                        telaahresep.setNoRm(NoResep,NoRawat,DTPCari2.getDate());
                    }

                    if (telaahresep.isVisible()) {
                        telaahresep.toFront();
                        return;
                    }
                    telaahresep.setVisible(true);
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==2){
                if(tabMode5.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                    TCari.requestFocus();
                }else if(NoRawat.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan pilih data pasien yang mau dilakukan konseling..!!");
                }else{
                    if (telaahresep == null || !telaahresep.isDisplayable()) {
                        telaahresep=new InventoryTelaahResep(null,false);
                        telaahresep.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        telaahresep.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                telaahresep=null;
                            }
                        }); 

                        telaahresep.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        telaahresep.setLocationRelativeTo(internalFrame1);
                    }
                    if (telaahresep == null) return;
                    if (!telaahresep.isVisible()) {
                        telaahresep.emptTeks();
                        telaahresep.isCek();
                        telaahresep.setNoRm(NoResep,NoRawat,DTPCari2.getDate());
                    }

                    if (telaahresep.isVisible()) {
                        telaahresep.toFront();
                        return;
                    }
                    telaahresep.setVisible(true);
                }
            } else if(TabRawatInap.getSelectedIndex()==3){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }else if(TabRawatInap.getSelectedIndex()==4){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            } else if(TabRawatInap.getSelectedIndex()==5){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan buka Daftar Resep...!!!!");
                TCari.requestFocus();
            }      
        }
    }//GEN-LAST:event_BtnTelaahResepActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        pilihTab();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        pilihTab();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        pilihTab();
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
            DlgDaftarPermintaanResep dialog = new DlgDaftarPermintaanResep(new javax.swing.JFrame(), true);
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
    private widget.editorpane LoadHTML;
    private widget.Button BtnAll;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnInformasiObat;
    private widget.Button BtnKeluar;
    private widget.Button BtnKonselingFarmasi;
    private widget.Button BtnObat23HariBPJS;
    private widget.Button BtnPemberianObat;
    private widget.Button BtnPenyerahan;
    private widget.Button BtnPiutangObat;
    private widget.Button BtnPrint;
    private widget.Button BtnRekap;
    private widget.Button BtnResepAwal;
    private widget.Button BtnResepLuar;
    private widget.Button BtnRiwayat;
    private widget.Button BtnSEPBPJS;
    private widget.Button BtnSeek3;
    private widget.Button BtnSeek4;
    private widget.Button BtnSeek5;
    private widget.Button BtnSeek6;
    private widget.Button BtnSimpanTandaTangan;
    private widget.Button BtnTambah;
    private widget.Button BtnTelaahResep;
    private widget.CekBox ChkAccor;
    private widget.TextBox CrDokter;
    private widget.TextBox CrDokter2;
    private widget.TextBox CrPoli;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormMenu;
    private widget.TextBox Kamar;
    private widget.Label LCount;
    private widget.PanelBiasa PanelAccor;
    private widget.PasswordBox Phrase;
    private widget.ScrollPane ScrollMenu;
    private widget.TextBox TCari;
    private widget.TabPane TabPilihRawat;
    private widget.TabPane TabRawatInap;
    private widget.TabPane TabRawatJalan;
    private widget.TextBox URLSertisign;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.ComboBox cmbStatus;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel12;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private javax.swing.JPanel jPanel2;
    private widget.Label label10;
    private widget.Label label9;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi2;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane4;
    private widget.ScrollPane scrollPane5;
    private widget.ScrollPane scrollPane6;
    private widget.ScrollPane scrollPane7;
    private widget.ScrollPane scrollPane8;
    private widget.Table tbDetailPermintaanResepPulang;
    private widget.Table tbDetailPermintaanStok;
    private widget.Table tbDetailResepRalan;
    private widget.Table tbDetailResepRanap;
    private widget.Table tbPermintaanResepPulang;
    private widget.Table tbPermintaanStok;
    private widget.Table tbResepRalan;
    private widget.Table tbResepRanap;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        if(ceksukses==false){
            ceksukses=true;
            Valid.tabelKosong(tabMode);
            new SwingWorker<Void, Object[]>() {
                @Override
                protected Void doInBackground() {
                    try{  
                        semua=CrDokter.getText().trim().equals("")&&CrPoli.getText().trim().equals("")&&TCari.getText().trim().equals("");
                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,"+
                                    " resep_obat.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir,"+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,poliklinik.nm_poli, "+
                                    " reg_periksa.kd_poli,penjab.png_jawab,if(resep_obat.tgl_perawatan='0000-00-00','',resep_obat.tgl_perawatan) as tgl_perawatan,"+
                                    " if(resep_obat.jam='00:00:00','',resep_obat.jam) as jam,"+
                                    " if(resep_obat.tgl_penyerahan='0000-00-00','',resep_obat.tgl_penyerahan) as tgl_penyerahan,"+
                                    " if(resep_obat.jam_penyerahan='00:00:00','',resep_obat.jam_penyerahan) as jam_penyerahan from resep_obat "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " where resep_obat.tgl_peresepan<>'0000-00-00' and resep_obat.status='ralan' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and poliklinik.nm_poli like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                                    "penjab.png_jawab like ?)")+" order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }else{
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,"+
                                    " resep_obat.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir,"+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,poliklinik.nm_poli, "+
                                    " reg_periksa.kd_poli,penjab.png_jawab,if(resep_obat.tgl_perawatan='0000-00-00','',resep_obat.tgl_perawatan) as tgl_perawatan,"+
                                    " if(resep_obat.jam='00:00:00','',resep_obat.jam) as jam,"+
                                    " if(resep_obat.tgl_penyerahan='0000-00-00','',resep_obat.tgl_penyerahan) as tgl_penyerahan,"+
                                    " if(resep_obat.jam_penyerahan='00:00:00','',resep_obat.jam_penyerahan) as jam_penyerahan from resep_obat "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join set_depo_ralan on set_depo_ralan.kd_poli=reg_periksa.kd_poli "+
                                    " where set_depo_ralan.kd_bangsal='"+DEPOAKTIFOBAT+"' and resep_obat.tgl_peresepan<>'0000-00-00' and resep_obat.status='ralan' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and poliklinik.nm_poli like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                                    "penjab.png_jawab like ?)")+" order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter.getText().trim()+"%");
                                ps.setString(4,"%"+CrPoli.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            } 
                            rs=ps.executeQuery();
                            i=0;
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){
                                    i++;
                                    publish(new Object[]{
                                        rs.getString("no_resep"),rs.getString("tgl_peresepan"),rs.getString("jam_peresepan"),rs.getString("no_rawat"),
                                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                        rs.getString("kd_dokter"),rs.getString("nm_poli"),rs.getString("kd_poli"),rs.getString("png_jawab"),
                                        rs.getString("tgl_perawatan"),rs.getString("jam"),rs.getString("tgl_penyerahan"),rs.getString("jam_penyerahan")
                                    });
                                }  
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        i++;
                                        publish(new Object[]{
                                            rs.getString("no_resep"),rs.getString("tgl_peresepan"),rs.getString("jam_peresepan"),rs.getString("no_rawat"),
                                            rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                            rs.getString("kd_dokter"),rs.getString("nm_poli"),rs.getString("kd_poli"),rs.getString("png_jawab"),
                                            rs.getString("tgl_perawatan"),rs.getString("jam"),rs.getString("tgl_penyerahan"),rs.getString("jam_penyerahan")
                                        });
                                    }                    
                                }  
                            }   
                        } catch(Exception ex){
                            System.out.println("Notifikasi RS : "+ex);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }                
                    }catch(Exception e){
                        System.out.println("Notifikasi PS : "+e);
                    } 
                    return null;
                }
                
                @Override
                protected void process(List<Object[]> data) {
                    for (Object[] row : data) {
                        tabMode.addRow(row);
                    }
                }

                @Override
                protected void done() {
                    LCount.setText(""+i);
                    ceksukses = false;
                }
            }.execute();
        }   
    }

    public void emptTeks() {
        TCari.setText("");
        TCari.requestFocus();
    }

    private void getData() {
        if(tbResepRalan.getSelectedRow()!= -1){
            NoResep=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),0).toString();
            TglPeresepan=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),1).toString();
            JamPeresepan=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),2).toString();
            NoRawat=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),3).toString();
            NoRM=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),4).toString();
            Pasien=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),5).toString();
            DokterPeresep=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),6).toString();
            Status=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),7).toString();
            KodeDokter=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),8).toString();
            Ruang=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),9).toString();
            KodeRuang=tbResepRalan.getValueAt(tbResepRalan.getSelectedRow(),10).toString();
            baris=tbResepRalan.getSelectedRow();
        }
    }
    
    private void getData2() {
        if(tbResepRanap.getSelectedRow()!= -1){
            NoResep=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),0).toString();
            TglPeresepan=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),1).toString();
            JamPeresepan=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),2).toString();
            NoRawat=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),3).toString();
            NoRM=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),4).toString();
            Pasien=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),5).toString();
            DokterPeresep=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),6).toString();
            Status=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),7).toString();
            KodeDokter=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),8).toString();
            Ruang=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),9).toString();
            KodeRuang=tbResepRanap.getValueAt(tbResepRanap.getSelectedRow(),10).toString();
            baris=tbResepRanap.getSelectedRow();
        }
    }

    private void getData3() {
        if(tbPermintaanStok.getSelectedRow()!= -1){
            NoResep=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),0).toString();
            TglPeresepan=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),1).toString();
            JamPeresepan=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),2).toString();
            NoRawat=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),3).toString();
            NoRM=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),4).toString();
            Pasien=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),5).toString();
            DokterPeresep=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),6).toString();
            Status=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),7).toString();
            KodeDokter=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),8).toString();
            Ruang=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),9).toString();
            KodeRuang=tbPermintaanStok.getValueAt(tbPermintaanStok.getSelectedRow(),10).toString();
            baris=tbPermintaanStok.getSelectedRow();
        }
    }
    
    private void getData4() {
        if(tbPermintaanResepPulang.getSelectedRow()!= -1){
            NoResep=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),0).toString();
            TglPeresepan=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),1).toString();
            JamPeresepan=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),2).toString();
            NoRawat=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),3).toString();
            NoRM=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),4).toString();
            Pasien=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),5).toString();
            DokterPeresep=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),6).toString();
            Status=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),7).toString();
            KodeDokter=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),8).toString();
            Ruang=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),9).toString();
            KodeRuang=tbPermintaanResepPulang.getValueAt(tbPermintaanResepPulang.getSelectedRow(),10).toString();
            baris=tbPermintaanResepPulang.getSelectedRow();
        }
    }
    
    public JTable getTable(){
        return tbResepRalan;
    }
    
    public void isCek(){
        BtnEdit.setEnabled(akses.getresep_dokter());
        BtnPrint.setEnabled(akses.getresep_dokter());
        BtnRekap.setEnabled(akses.getresep_obat());
        BtnPiutangObat.setEnabled(akses.getpiutang_obat());
        BtnKonselingFarmasi.setEnabled(akses.getkonseling_farmasi());
        BtnInformasiObat.setEnabled(akses.getpelayanan_informasi_obat());
        BtnRiwayat.setEnabled(akses.getresume_pasien()); 
        BtnSEPBPJS.setEnabled(akses.getbpjs_sep()); 
        BtnResepLuar.setEnabled(akses.getresep_luar()); 
        BtnObat23HariBPJS.setEnabled(akses.getbpjs_obat_23hari_apotek()); 
        BtnTelaahResep.setEnabled(akses.gettelaah_resep()); 
    }
    
    public void setCari(String cari){
        TCari.setText(cari);
    }

    private void tampil2() {
        if(ceksukses==false){
            ceksukses=true;
            Valid.tabelKosong(tabMode2);
            new SwingWorker<Void, Object[]>() {
                @Override
                protected Void doInBackground() {
                    try{  
                        semua=CrDokter.getText().trim().equals("")&&CrPoli.getText().trim().equals("")&&TCari.getText().trim().equals("");
                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.no_rawat,pasien.no_rkm_medis,pasien.tgl_lahir,"+
                                    " pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " poliklinik.nm_poli,resep_obat.status as status_asal,penjab.png_jawab from resep_obat "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " where resep_obat.tgl_peresepan<>'0000-00-00' and resep_obat.status='ralan' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and poliklinik.nm_poli like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                                    "penjab.png_jawab like ?) ")+"order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }else{
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.no_rawat,pasien.no_rkm_medis,pasien.tgl_lahir,"+
                                    " pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " poliklinik.nm_poli,resep_obat.status as status_asal,penjab.png_jawab from resep_obat "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join set_depo_ralan on set_depo_ralan.kd_poli=reg_periksa.kd_poli "+
                                    " where set_depo_ralan.kd_bangsal='"+DEPOAKTIFOBAT+"' and resep_obat.tgl_peresepan<>'0000-00-00' and resep_obat.status='ralan' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and poliklinik.nm_poli like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                                    "penjab.png_jawab like ?) ")+"order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter.getText().trim()+"%");
                                ps.setString(4,"%"+CrPoli.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            }

                            rs=ps.executeQuery();
                            i=0;
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){
                                    publish(new Object[]{
                                        rs.getString("no_resep"),rs.getString("tgl_peresepan")+" "+rs.getString("jam_peresepan"),
                                        rs.getString("nm_poli"),rs.getString("status"),
                                        rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                        rs.getString("nm_dokter")
                                    });
                                    publish(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});
                                    ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter.jml,"+
                                        "databarang.kode_sat,resep_dokter.aturan_pakai from resep_dokter inner join databarang on "+
                                        "resep_dokter.kode_brng=databarang.kode_brng where resep_dokter.no_resep=? order by databarang.kode_brng");
                                    try {
                                        ps2.setString(1,rs.getString("no_resep"));
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            publish(new Object[]{
                                                "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("aturan_pakai")
                                            });
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi 2 : "+e);
                                    } finally{
                                        if(rs2!=null){
                                            rs2.close();
                                        }
                                        if(ps2!=null){
                                            ps2.close();
                                        }
                                    }
                                    ps2=koneksi.prepareStatement(
                                            "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,"+
                                            "resep_dokter_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                            "resep_dokter_racikan.jml_dr,resep_dokter_racikan.aturan_pakai,"+
                                            "resep_dokter_racikan.keterangan from resep_dokter_racikan inner join metode_racik "+
                                            "on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where "+
                                            "resep_dokter_racikan.no_resep=? ");
                                    try {
                                        ps2.setString(1,rs.getString("no_resep"));
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            publish(new Object[]{
                                                "","",rs2.getString("jml_dr")+" "+rs2.getString("metode"),"No.Racik : "+rs2.getString("no_racik"),rs2.getString("nama_racik"),rs2.getString("aturan_pakai")
                                            });
                                            ps3=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter_racikan_detail.jml,"+
                                                "databarang.kode_sat from resep_dokter_racikan_detail inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                                "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                            try {
                                                ps3.setString(1,rs.getString("no_resep"));
                                                ps3.setString(2,rs2.getString("no_racik"));
                                                rs3=ps3.executeQuery();
                                                while(rs3.next()){
                                                    publish(new Object[]{
                                                        "","","   "+rs3.getString("jml")+" "+rs3.getString("kode_sat"),"   "+rs3.getString("kode_brng"),"   "+rs3.getString("nama_brng"),""
                                                    });
                                                }
                                            } catch (Exception e) {
                                                System.out.println("Notifikasi 3 : "+e);
                                            } finally{
                                                if(rs3!=null){
                                                    rs3.close();
                                                }
                                                if(ps3!=null){
                                                    ps3.close();
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi 2 : "+e);
                                    } finally{
                                        if(rs2!=null){
                                            rs2.close();
                                        }
                                        if(ps2!=null){
                                            ps2.close();
                                        }
                                    }
                                    i++;
                                }
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        publish(new Object[]{
                                            rs.getString("no_resep"),rs.getString("tgl_peresepan")+" "+rs.getString("jam_peresepan"),
                                            rs.getString("nm_poli"),rs.getString("status"),
                                            rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                            rs.getString("nm_dokter")
                                        });
                                        publish(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});
                                        ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter.jml,"+
                                            "databarang.kode_sat,resep_dokter.aturan_pakai from resep_dokter inner join databarang on "+
                                            "resep_dokter.kode_brng=databarang.kode_brng where resep_dokter.no_resep=? order by databarang.kode_brng");
                                        try {
                                            ps2.setString(1,rs.getString("no_resep"));
                                            rs2=ps2.executeQuery();
                                            while(rs2.next()){
                                                publish(new Object[]{
                                                    "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("aturan_pakai")
                                                });
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi 2 : "+e);
                                        } finally{
                                            if(rs2!=null){
                                                rs2.close();
                                            }
                                            if(ps2!=null){
                                                ps2.close();
                                            }
                                        }
                                        ps2=koneksi.prepareStatement(
                                                "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,"+
                                                "resep_dokter_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                                "resep_dokter_racikan.jml_dr,resep_dokter_racikan.aturan_pakai,"+
                                                "resep_dokter_racikan.keterangan from resep_dokter_racikan inner join metode_racik "+
                                                "on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where "+
                                                "resep_dokter_racikan.no_resep=? ");
                                        try {
                                            ps2.setString(1,rs.getString("no_resep"));
                                            rs2=ps2.executeQuery();
                                            while(rs2.next()){
                                                publish(new Object[]{
                                                    "","",rs2.getString("jml_dr")+" "+rs2.getString("metode"),"No.Racik : "+rs2.getString("no_racik"),rs2.getString("nama_racik"),rs2.getString("aturan_pakai")
                                                });
                                                ps3=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter_racikan_detail.jml,"+
                                                    "databarang.kode_sat from resep_dokter_racikan_detail inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                                    "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                                try {
                                                    ps3.setString(1,rs.getString("no_resep"));
                                                    ps3.setString(2,rs2.getString("no_racik"));
                                                    rs3=ps3.executeQuery();
                                                    while(rs3.next()){
                                                        publish(new Object[]{
                                                            "","","   "+rs3.getString("jml")+" "+rs3.getString("kode_sat"),"   "+rs3.getString("kode_brng"),"   "+rs3.getString("nama_brng"),""
                                                        });
                                                    }
                                                } catch (Exception e) {
                                                    System.out.println("Notifikasi 3 : "+e);
                                                } finally{
                                                    if(rs3!=null){
                                                        rs3.close();
                                                    }
                                                    if(ps3!=null){
                                                        ps3.close();
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi 2 : "+e);
                                        } finally{
                                            if(rs2!=null){
                                                rs2.close();
                                            }
                                            if(ps2!=null){
                                                ps2.close();
                                            }
                                        }
                                        i++;
                                    }
                                }
                            }
                            LCount.setText(""+i);
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }                
                    }catch(SQLException e){
                        System.out.println("Notifikasi : "+e);
                    }
                    return null;
                }
                @Override
                protected void process(List<Object[]> data) {
                    for (Object[] row : data) {
                        tabMode2.addRow(row);
                    }
                }

                @Override
                protected void done() {
                    LCount.setText(""+i);
                    ceksukses = false;
                }
            }.execute();
        }  
    }

    private void panggilform() {
        if (obatralan == null || !obatralan.isDisplayable()) {
            obatralan=new DlgCariObat(null,false);
            obatralan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            obatralan.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    TeksKosong();
                    if(obatralan.sukses==true){
                        tbResepRalan.setValueAt("Sudah Terlayani",baris, 7);
                    }
                    obatralan=null;
                }
            }); 

            obatralan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            obatralan.setLocationRelativeTo(internalFrame1);
        }
        if (obatralan == null) return;
        if (!obatralan.isVisible()) {
            obatralan.setNoRm(NoRawat,NoRM,Pasien,TglPeresepan,JamPeresepan);
            obatralan.isCek();
            obatralan.tampilobat3(NoResep); 
        }

        if (obatralan.isVisible()) {
            obatralan.toFront();
            return;
        }
        obatralan.setVisible(true); 
    }
    
    private void TeksKosong(){
        NoResep="";
        TglPeresepan="";
        JamPeresepan="";
        NoRawat="";
        NoRM="";
        Pasien="";
        DokterPeresep="";
        Status="";
        KodeDokter="";
        Ruang="";
        KodeRuang="";
        baris=0;
    }
    
    private void panggilform2() {
        kamar=KodeRuang;
        bangsal=Sequel.cariIsi("select set_depo_ranap.kd_depo from set_depo_ranap where set_depo_ranap.kd_bangsal=?",kamar);
        if(bangsal.equals("")){
            if(lokasidepoutama.getDepoDefault().equals("")){
                lokasidepoutama.SetLokasiDepoUtama();
            }
            if(lokasidepoutama.getAsalStok().equals("Gunakan Stok Bangsal")){
                akses.setkdbangsal(kamar);
            }else{
                akses.setkdbangsal(lokasidepoutama.getDepoDefault());
            }
        }else{
            akses.setkdbangsal(bangsal);
        }
        if (obatranap == null || !obatranap.isDisplayable()) {
            obatranap=new DlgCariObat2(null,false);
            obatranap.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            obatranap.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    TeksKosong();
                    obatranap=null;
                }
            }); 

            obatranap.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            obatranap.setLocationRelativeTo(internalFrame1);
        }
        if (obatranap == null) return;
        if (!obatranap.isVisible()) {
            obatranap.setNoRm(NoRawat,NoRM,Pasien,Valid.SetTgl2(TglPeresepan));
            obatranap.isCek();
            obatranap.tampilobat3(NoResep);  
        }

        if (obatranap.isVisible()) {
            obatranap.toFront();
            return;
        }
        obatranap.setVisible(true);
    }
    
    private void panggilform3() {
        kamar=KodeRuang;
        bangsal=Sequel.cariIsi("select set_depo_ranap.kd_depo from set_depo_ranap where set_depo_ranap.kd_bangsal=?",kamar);
        if(bangsal.equals("")){
            if(lokasidepoutama.getDepoDefault().equals("")){
                lokasidepoutama.SetLokasiDepoUtama();
            }
            if(lokasidepoutama.getAsalStok().equals("Gunakan Stok Bangsal")){
                akses.setkdbangsal(kamar);
            }else{
                akses.setkdbangsal(lokasidepoutama.getDepoDefault());
            }
        }else{
            akses.setkdbangsal(bangsal);
        }
        if (stokpasien == null || !stokpasien.isDisplayable()) {
            stokpasien=new DlgInputStokPasien(null,false);
            stokpasien.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            stokpasien.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    TeksKosong();
                    stokpasien=null;
                }
            }); 

            stokpasien.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            stokpasien.setLocationRelativeTo(internalFrame1);
        }
        if (stokpasien == null) return;
        if (!stokpasien.isVisible()) {
            stokpasien.setNoRm(NoRawat,NoRM+" "+Pasien);
            stokpasien.isCek();
            stokpasien.tampil3(NoResep); 
        }

        if (stokpasien.isVisible()) {
            stokpasien.toFront();
            return;
        }
        stokpasien.setVisible(true);
    }
    
    private void panggilform4() {
        kamar=KodeRuang;
        bangsal=Sequel.cariIsi("select set_depo_ranap.kd_depo from set_depo_ranap where set_depo_ranap.kd_bangsal=?",kamar);
        if(bangsal.equals("")){
            if(lokasidepoutama.getDepoDefault().equals("")){
                lokasidepoutama.SetLokasiDepoUtama();
            }
            if(lokasidepoutama.getAsalStok().equals("Gunakan Stok Bangsal")){
                akses.setkdbangsal(kamar);
            }else{
                akses.setkdbangsal(lokasidepoutama.getDepoDefault());
            }
        }else{
            akses.setkdbangsal(bangsal);
        }
        if (reseppulang == null || !reseppulang.isDisplayable()) {
            reseppulang=new DlgInputResepPulang(null,false);
            reseppulang.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            reseppulang.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    TeksKosong();
                    reseppulang=null;
                }
            }); 

            reseppulang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            reseppulang.setLocationRelativeTo(internalFrame1);
        }
        if (reseppulang == null) return;
        if (!reseppulang.isVisible()) {
            reseppulang.setNoRm(NoRawat,NoRM,Pasien,"-",DTPCari1.getSelectedItem().toString(),Sequel.cariIsi("select current_time()"));
            reseppulang.isCek();
            reseppulang.tampil3(NoResep);  
        }

        if (reseppulang.isVisible()) {
            reseppulang.toFront();
            return;
        }
        reseppulang.setVisible(true);       
    }
    
    private void pilihTab(){
        if(TabPilihRawat.getSelectedIndex()==0){
            pilihRalan();
        }else if(TabPilihRawat.getSelectedIndex()==1){
            pilihRanap();
        }
    }
    
    private void pilihRalan(){
        if(TabRawatJalan.getSelectedIndex()==0){
            tampil();
        }else if(TabRawatJalan.getSelectedIndex()==1){
            tampil2();
        }
    }
    
    private void pilihRanap(){
        if(TabRawatInap.getSelectedIndex()==0){
            tampil3();
        }else if(TabRawatInap.getSelectedIndex()==1){
            tampil4();
        }else if(TabRawatInap.getSelectedIndex()==2){
            tampil5();
        }else if(TabRawatInap.getSelectedIndex()==3){
            tampil6();
        }else if(TabRawatInap.getSelectedIndex()==4){
            tampil7();
        }else if(TabRawatInap.getSelectedIndex()==5){
            tampil8();
        }
    }
    
    private void tampil3() {
        if(ceksukses==false){
            ceksukses=true;
            Valid.tabelKosong(tabMode3);
            new SwingWorker<Void, Object[]>() {
                @Override
                protected Void doInBackground() {
                    try{  
                        semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,"+
                                    " resep_obat.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab,"+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','',resep_obat.tgl_perawatan) as tgl_perawatan,"+
                                    " if(resep_obat.jam='00:00:00','',resep_obat.jam) as jam from resep_obat  "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " where resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }else{
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,"+
                                    " resep_obat.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab,"+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','',resep_obat.tgl_perawatan) as tgl_perawatan,"+
                                    " if(resep_obat.jam='00:00:00','',resep_obat.jam) as jam from resep_obat  "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                                    " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                                ps.setString(4,"%"+Kamar.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            }

                            rs=ps.executeQuery();
                            i=0;
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){
                                    i++;
                                    publish(new Object[]{
                                        rs.getString("no_resep"),rs.getString("tgl_peresepan"),rs.getString("jam_peresepan"),rs.getString("no_rawat"),
                                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                        rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab"),
                                        rs.getString("tgl_perawatan"),rs.getString("jam")
                                    });
                                }
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        i++;
                                        publish(new Object[]{
                                            rs.getString("no_resep"),rs.getString("tgl_peresepan"),rs.getString("jam_peresepan"),rs.getString("no_rawat"),
                                            rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                            rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab"),
                                            rs.getString("tgl_perawatan"),rs.getString("jam")
                                        });
                                    }                  
                                } 
                            }               
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }      

                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,"+
                                    " resep_obat.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab,"+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','',resep_obat.tgl_perawatan) as tgl_perawatan,"+
                                    " if(resep_obat.jam='00:00:00','',resep_obat.jam) as jam from resep_obat  "+
                                    " inner join ranap_gabung on ranap_gabung.no_rawat2=resep_obat.no_rawat "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " where resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }else{
                            ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,"+
                                    " resep_obat.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab,"+
                                    " if(resep_obat.tgl_perawatan='0000-00-00','',resep_obat.tgl_perawatan) as tgl_perawatan,"+
                                    " if(resep_obat.jam='00:00:00','',resep_obat.jam) as jam from resep_obat  "+
                                    " inner join ranap_gabung on ranap_gabung.no_rawat2=resep_obat.no_rawat "+
                                    " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                                    " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                                ps.setString(4,"%"+Kamar.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            }

                            rs=ps.executeQuery();
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){
                                    i++;
                                    publish(new Object[]{
                                        rs.getString("no_resep"),rs.getString("tgl_peresepan"),rs.getString("jam_peresepan"),rs.getString("no_rawat"),
                                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                        rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab"),
                                        rs.getString("tgl_perawatan"),rs.getString("jam")
                                    });
                                } 
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        i++;
                                        publish(new Object[]{
                                            rs.getString("no_resep"),rs.getString("tgl_peresepan"),rs.getString("jam_peresepan"),rs.getString("no_rawat"),
                                            rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                            rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab"),
                                            rs.getString("tgl_perawatan"),rs.getString("jam")
                                        });
                                    }                  
                                }
                            }   
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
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
                    return null;
                }
                
                @Override
                protected void process(List<Object[]> data) {
                    for (Object[] row : data) {
                        tabMode3.addRow(row);
                    }
                }

                @Override
                protected void done() {
                    LCount.setText(""+i);
                    ceksukses = false;
                }
            }.execute(); 
        } 
    }
    
    private void tampil4() {
        Valid.tabelKosong(tabMode4);
        try{  
            semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
            if(DEPOAKTIFOBAT.equals("")){
                ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.no_rawat,pasien.no_rkm_medis,pasien.tgl_lahir,"+
                        " pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                        " bangsal.nm_bangsal,resep_obat.status as status_asal,penjab.png_jawab from resep_obat "+
                        " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " where resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
            }else{
                ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.no_rawat,pasien.no_rkm_medis,pasien.tgl_lahir,"+
                        " pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                        " bangsal.nm_bangsal,resep_obat.status as status_asal,penjab.png_jawab from resep_obat "+
                        " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                        " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
            }
                
            try{
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                i=0;
                if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                    while(rs.next()){
                        tabMode4.addRow(new Object[]{
                            rs.getString("no_resep"),rs.getString("tgl_peresepan")+" "+rs.getString("jam_peresepan"),
                            rs.getString("nm_bangsal"),rs.getString("status"),
                            rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                            rs.getString("nm_dokter")
                        });
                        tabMode4.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                        ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter.jml,"+
                            "databarang.kode_sat,resep_dokter.aturan_pakai from resep_dokter inner join databarang on "+
                            "resep_dokter.kode_brng=databarang.kode_brng where resep_dokter.no_resep=? order by databarang.kode_brng");
                        try {
                            ps2.setString(1,rs.getString("no_resep"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode4.addRow(new Object[]{
                                    "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("aturan_pakai")
                                });
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        ps2=koneksi.prepareStatement(
                                "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,"+
                                "resep_dokter_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                "resep_dokter_racikan.jml_dr,resep_dokter_racikan.aturan_pakai,"+
                                "resep_dokter_racikan.keterangan from resep_dokter_racikan inner join metode_racik "+
                                "on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where "+
                                "resep_dokter_racikan.no_resep=? ");
                        try {
                            ps2.setString(1,rs.getString("no_resep"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode4.addRow(new Object[]{
                                    "","",rs2.getString("jml_dr")+" "+rs2.getString("metode"),"No.Racik : "+rs2.getString("no_racik"),rs2.getString("nama_racik"),rs2.getString("aturan_pakai")
                                });
                                ps3=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter_racikan_detail.jml,"+
                                    "databarang.kode_sat from resep_dokter_racikan_detail inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                    "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                try {
                                    ps3.setString(1,rs.getString("no_resep"));
                                    ps3.setString(2,rs2.getString("no_racik"));
                                    rs3=ps3.executeQuery();
                                    while(rs3.next()){
                                        tabMode4.addRow(new Object[]{
                                            "","","   "+rs3.getString("jml")+" "+rs3.getString("kode_sat"),"   "+rs3.getString("kode_brng"),"   "+rs3.getString("nama_brng"),""
                                        });
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notifikasi 3 : "+e);
                                } finally{
                                    if(rs3!=null){
                                        rs3.close();
                                    }
                                    if(ps3!=null){
                                        ps3.close();
                                    }
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        i++;
                    }
                }else{
                    while(rs.next()){
                        if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                            tabMode4.addRow(new Object[]{
                                rs.getString("no_resep"),rs.getString("tgl_peresepan")+" "+rs.getString("jam_peresepan"),
                                rs.getString("nm_bangsal"),rs.getString("status"),
                                rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                rs.getString("nm_dokter")
                            });
                            tabMode4.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                            ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter.jml,"+
                                "databarang.kode_sat,resep_dokter.aturan_pakai from resep_dokter inner join databarang on "+
                                "resep_dokter.kode_brng=databarang.kode_brng where resep_dokter.no_resep=? order by databarang.kode_brng");
                            try {
                                ps2.setString(1,rs.getString("no_resep"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode4.addRow(new Object[]{
                                        "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("aturan_pakai")
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            ps2=koneksi.prepareStatement(
                                    "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,"+
                                    "resep_dokter_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                    "resep_dokter_racikan.jml_dr,resep_dokter_racikan.aturan_pakai,"+
                                    "resep_dokter_racikan.keterangan from resep_dokter_racikan inner join metode_racik "+
                                    "on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where "+
                                    "resep_dokter_racikan.no_resep=? ");
                            try {
                                ps2.setString(1,rs.getString("no_resep"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode4.addRow(new Object[]{
                                        "","",rs2.getString("jml_dr")+" "+rs2.getString("metode"),"No.Racik : "+rs2.getString("no_racik"),rs2.getString("nama_racik"),rs2.getString("aturan_pakai")
                                    });
                                    ps3=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter_racikan_detail.jml,"+
                                        "databarang.kode_sat from resep_dokter_racikan_detail inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                        "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                    try {
                                        ps3.setString(1,rs.getString("no_resep"));
                                        ps3.setString(2,rs2.getString("no_racik"));
                                        rs3=ps3.executeQuery();
                                        while(rs3.next()){
                                            tabMode4.addRow(new Object[]{
                                                "","","   "+rs3.getString("jml")+" "+rs3.getString("kode_sat"),"   "+rs3.getString("kode_brng"),"   "+rs3.getString("nama_brng"),""
                                            });
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi 3 : "+e);
                                    } finally{
                                        if(rs3!=null){
                                            rs3.close();
                                        }
                                        if(ps3!=null){
                                            ps3.close();
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            i++;
                        }
                    }
                }
                    
                LCount.setText(""+i++);
            } catch(Exception ex){
                System.out.println("Notifikasi : "+ex);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            } 
            
            if(DEPOAKTIFOBAT.equals("")){
                ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.no_rawat,pasien.no_rkm_medis,pasien.tgl_lahir,"+
                        " pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                        " bangsal.nm_bangsal,resep_obat.status as status_asal,penjab.png_jawab from resep_obat "+
                        " inner join ranap_gabung on ranap_gabung.no_rawat2=resep_obat.no_rawat "+
                        " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " where resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
            }else{
                ps=koneksi.prepareStatement("select resep_obat.no_resep,resep_obat.tgl_peresepan,resep_obat.jam_peresepan,resep_obat.no_rawat,pasien.no_rkm_medis,pasien.tgl_lahir,"+
                        " pasien.nm_pasien,resep_obat.kd_dokter,dokter.nm_dokter,if(resep_obat.tgl_perawatan='0000-00-00','Belum Terlayani','Sudah Terlayani') as status,"+
                        " bangsal.nm_bangsal,resep_obat.status as status_asal,penjab.png_jawab from resep_obat "+
                        " inner join ranap_gabung on ranap_gabung.no_rawat2=resep_obat.no_rawat "+
                        " inner join reg_periksa on resep_obat.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on resep_obat.kd_dokter=dokter.kd_dokter "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                        " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and resep_obat.tgl_peresepan<>'0000-00-00' and kamar_inap.stts_pulang='-' and resep_obat.status='ranap' and resep_obat.tgl_peresepan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(resep_obat.no_resep like ? or resep_obat.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by resep_obat.no_resep order by resep_obat.tgl_peresepan desc,resep_obat.jam_peresepan desc");
            }
                
            try{
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                i=0;
                if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                    while(rs.next()){
                        tabMode4.addRow(new Object[]{
                            rs.getString("no_resep"),rs.getString("tgl_peresepan")+" "+rs.getString("jam_peresepan"),
                            rs.getString("nm_bangsal"),rs.getString("status"),
                            rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                            rs.getString("nm_dokter")
                        });
                        tabMode4.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                        ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter.jml,"+
                            "databarang.kode_sat,resep_dokter.aturan_pakai from resep_dokter inner join databarang on "+
                            "resep_dokter.kode_brng=databarang.kode_brng where resep_dokter.no_resep=? order by databarang.kode_brng");
                        try {
                            ps2.setString(1,rs.getString("no_resep"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode4.addRow(new Object[]{
                                    "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("aturan_pakai")
                                });
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        ps2=koneksi.prepareStatement(
                                "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,"+
                                "resep_dokter_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                "resep_dokter_racikan.jml_dr,resep_dokter_racikan.aturan_pakai,"+
                                "resep_dokter_racikan.keterangan from resep_dokter_racikan inner join metode_racik "+
                                "on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where "+
                                "resep_dokter_racikan.no_resep=? ");
                        try {
                            ps2.setString(1,rs.getString("no_resep"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode4.addRow(new Object[]{
                                    "","",rs2.getString("jml_dr")+" "+rs2.getString("metode"),"No.Racik : "+rs2.getString("no_racik"),rs2.getString("nama_racik"),rs2.getString("aturan_pakai")
                                });
                                ps3=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter_racikan_detail.jml,"+
                                    "databarang.kode_sat from resep_dokter_racikan_detail inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                    "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                try {
                                    ps3.setString(1,rs.getString("no_resep"));
                                    ps3.setString(2,rs2.getString("no_racik"));
                                    rs3=ps3.executeQuery();
                                    while(rs3.next()){
                                        tabMode4.addRow(new Object[]{
                                            "","","   "+rs3.getString("jml")+" "+rs3.getString("kode_sat"),"   "+rs3.getString("kode_brng"),"   "+rs3.getString("nama_brng"),""
                                        });
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notifikasi 3 : "+e);
                                } finally{
                                    if(rs3!=null){
                                        rs3.close();
                                    }
                                    if(ps3!=null){
                                        ps3.close();
                                    }
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        i++;
                    }
                }else{
                    while(rs.next()){
                        if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                            tabMode4.addRow(new Object[]{
                                rs.getString("no_resep"),rs.getString("tgl_peresepan")+" "+rs.getString("jam_peresepan"),
                                rs.getString("nm_bangsal"),rs.getString("status"),
                                rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                rs.getString("nm_dokter")
                            });
                            tabMode4.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                            ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter.jml,"+
                                "databarang.kode_sat,resep_dokter.aturan_pakai from resep_dokter inner join databarang on "+
                                "resep_dokter.kode_brng=databarang.kode_brng where resep_dokter.no_resep=? order by databarang.kode_brng");
                            try {
                                ps2.setString(1,rs.getString("no_resep"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode4.addRow(new Object[]{
                                        "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("aturan_pakai")
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            ps2=koneksi.prepareStatement(
                                    "select resep_dokter_racikan.no_racik,resep_dokter_racikan.nama_racik,"+
                                    "resep_dokter_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                    "resep_dokter_racikan.jml_dr,resep_dokter_racikan.aturan_pakai,"+
                                    "resep_dokter_racikan.keterangan from resep_dokter_racikan inner join metode_racik "+
                                    "on resep_dokter_racikan.kd_racik=metode_racik.kd_racik where "+
                                    "resep_dokter_racikan.no_resep=? ");
                            try {
                                ps2.setString(1,rs.getString("no_resep"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode4.addRow(new Object[]{
                                        "","",rs2.getString("jml_dr")+" "+rs2.getString("metode"),"No.Racik : "+rs2.getString("no_racik"),rs2.getString("nama_racik"),rs2.getString("aturan_pakai")
                                    });
                                    ps3=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,resep_dokter_racikan_detail.jml,"+
                                        "databarang.kode_sat from resep_dokter_racikan_detail inner join databarang on resep_dokter_racikan_detail.kode_brng=databarang.kode_brng "+
                                        "where resep_dokter_racikan_detail.no_resep=? and resep_dokter_racikan_detail.no_racik=? order by databarang.kode_brng");
                                    try {
                                        ps3.setString(1,rs.getString("no_resep"));
                                        ps3.setString(2,rs2.getString("no_racik"));
                                        rs3=ps3.executeQuery();
                                        while(rs3.next()){
                                            tabMode4.addRow(new Object[]{
                                                "","","   "+rs3.getString("jml")+" "+rs3.getString("kode_sat"),"   "+rs3.getString("kode_brng"),"   "+rs3.getString("nama_brng"),""
                                            });
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi 3 : "+e);
                                    } finally{
                                        if(rs3!=null){
                                            rs3.close();
                                        }
                                        if(ps3!=null){
                                            ps3.close();
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            i++;
                        }
                    }
                }
                    
                LCount.setText(""+i++);
            } catch(Exception ex){
                System.out.println("Notifikasi : "+ex);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }  
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }  
    }
    
    private void tampil5() {
        if(ceksukses==false){
            ceksukses=true;
            Valid.tabelKosong(tabMode5);
            new SwingWorker<Void, Object[]>() {
                @Override
                protected Void doInBackground() {
                    try{  
                        semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,"+
                                    " permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_stok_obat_pasien  "+
                                    " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " where kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
                        }else{
                            ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,"+
                                    " permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_stok_obat_pasien  "+
                                    " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                                    " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                                ps.setString(4,"%"+Kamar.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            }

                            rs=ps.executeQuery();
                            i=0;
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){ 
                                    i++;
                                    publish(new Object[]{
                                        rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                        rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                    });
                                } 
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        i++;
                                        publish(new Object[]{
                                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                            rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                            rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                        });
                                    }                  
                                }
                            }               
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }      

                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,"+
                                    " permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_stok_obat_pasien  "+
                                    " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_stok_obat_pasien.no_rawat "+
                                    " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " where kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
                        }else{
                            ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,"+
                                    " permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_stok_obat_pasien  "+
                                    " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_stok_obat_pasien.no_rawat "+
                                    " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                                    " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                                ps.setString(4,"%"+Kamar.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            }

                            rs=ps.executeQuery();
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){
                                    i++;
                                    publish(new Object[]{
                                        rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                        rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                    });
                                } 
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        i++;
                                        publish(new Object[]{
                                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                            rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                            rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                        });  
                                    }                  
                                }
                            }      
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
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
                    return null;
                }
                
                @Override
                protected void process(List<Object[]> data) {
                    for (Object[] row : data) {
                        tabMode5.addRow(row);
                    }
                }

                @Override
                protected void done() {
                    LCount.setText(""+i);
                    ceksukses = false;
                }
            }.execute(); 
        }   
    }
    
    private void tampil6() {
        Valid.tabelKosong(tabMode6);
        try{  
            semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
            if(DEPOAKTIFOBAT.equals("")){
                ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_stok_obat_pasien.status as status_asal,penjab.png_jawab from permintaan_stok_obat_pasien "+
                        " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " where kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
            }else{
                ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_stok_obat_pasien.status as status_asal,penjab.png_jawab from permintaan_stok_obat_pasien "+
                        " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                        " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
            }
                
            try{
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                i=0;
                if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                    while(rs.next()){
                        tabMode6.addRow(new Object[]{
                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                            rs.getString("nm_bangsal"),rs.getString("status"),
                            rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                            rs.getString("nm_dokter")
                        });
                        tabMode6.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                        ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_stok_obat_pasien.jml,"+
                            "databarang.kode_sat,detail_permintaan_stok_obat_pasien.aturan_pakai,detail_permintaan_stok_obat_pasien.jam00,"+
                            "detail_permintaan_stok_obat_pasien.jam01,detail_permintaan_stok_obat_pasien.jam02,detail_permintaan_stok_obat_pasien.jam03,"+
                            "detail_permintaan_stok_obat_pasien.jam04,detail_permintaan_stok_obat_pasien.jam05,detail_permintaan_stok_obat_pasien.jam06,"+
                            "detail_permintaan_stok_obat_pasien.jam07,detail_permintaan_stok_obat_pasien.jam08,detail_permintaan_stok_obat_pasien.jam09,"+
                            "detail_permintaan_stok_obat_pasien.jam10,detail_permintaan_stok_obat_pasien.jam11,detail_permintaan_stok_obat_pasien.jam12,"+
                            "detail_permintaan_stok_obat_pasien.jam13,detail_permintaan_stok_obat_pasien.jam14,detail_permintaan_stok_obat_pasien.jam15,"+
                            "detail_permintaan_stok_obat_pasien.jam16,detail_permintaan_stok_obat_pasien.jam17,detail_permintaan_stok_obat_pasien.jam18,"+
                            "detail_permintaan_stok_obat_pasien.jam19,detail_permintaan_stok_obat_pasien.jam20,detail_permintaan_stok_obat_pasien.jam21,"+
                            "detail_permintaan_stok_obat_pasien.jam22,detail_permintaan_stok_obat_pasien.jam23 "+
                            "from detail_permintaan_stok_obat_pasien inner join databarang on detail_permintaan_stok_obat_pasien.kode_brng=databarang.kode_brng "+
                            "where detail_permintaan_stok_obat_pasien.no_permintaan=? order by databarang.kode_brng");
                        try {
                            ps2.setString(1,rs.getString("no_permintaan"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode6.addRow(new Object[]{
                                    "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),
                                    "00 : "+rs2.getString("jam00").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "01 : "+rs2.getString("jam01").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "02 : "+rs2.getString("jam02").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "03 : "+rs2.getString("jam03").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "04 : "+rs2.getString("jam04").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "05 : "+rs2.getString("jam05").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "06 : "+rs2.getString("jam06").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "07 : "+rs2.getString("jam07").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "08 : "+rs2.getString("jam08").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "09 : "+rs2.getString("jam09").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "10 : "+rs2.getString("jam10").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "11 : "+rs2.getString("jam11").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "12 : "+rs2.getString("jam12").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "13 : "+rs2.getString("jam13").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "14 : "+rs2.getString("jam14").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "15 : "+rs2.getString("jam15").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "16 : "+rs2.getString("jam16").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "17 : "+rs2.getString("jam17").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "18 : "+rs2.getString("jam18").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "19 : "+rs2.getString("jam19").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "20 : "+rs2.getString("jam20").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "21 : "+rs2.getString("jam21").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "22 : "+rs2.getString("jam22").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "23 : "+rs2.getString("jam23").replaceAll("true","✓").replaceAll("false","✕")+"  |  "+
                                    rs2.getString("aturan_pakai")
                                });
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        i++;
                    }
                }else{
                    while(rs.next()){
                        if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                            tabMode6.addRow(new Object[]{
                                rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                                rs.getString("nm_bangsal"),rs.getString("status"),
                                rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                rs.getString("nm_dokter")
                            });
                            tabMode6.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                            ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_stok_obat_pasien.jml,"+
                                "databarang.kode_sat,detail_permintaan_stok_obat_pasien.aturan_pakai,detail_permintaan_stok_obat_pasien.jam00,"+
                                "detail_permintaan_stok_obat_pasien.jam01,detail_permintaan_stok_obat_pasien.jam02,detail_permintaan_stok_obat_pasien.jam03,"+
                                "detail_permintaan_stok_obat_pasien.jam04,detail_permintaan_stok_obat_pasien.jam05,detail_permintaan_stok_obat_pasien.jam06,"+
                                "detail_permintaan_stok_obat_pasien.jam07,detail_permintaan_stok_obat_pasien.jam08,detail_permintaan_stok_obat_pasien.jam09,"+
                                "detail_permintaan_stok_obat_pasien.jam10,detail_permintaan_stok_obat_pasien.jam11,detail_permintaan_stok_obat_pasien.jam12,"+
                                "detail_permintaan_stok_obat_pasien.jam13,detail_permintaan_stok_obat_pasien.jam14,detail_permintaan_stok_obat_pasien.jam15,"+
                                "detail_permintaan_stok_obat_pasien.jam16,detail_permintaan_stok_obat_pasien.jam17,detail_permintaan_stok_obat_pasien.jam18,"+
                                "detail_permintaan_stok_obat_pasien.jam19,detail_permintaan_stok_obat_pasien.jam20,detail_permintaan_stok_obat_pasien.jam21,"+
                                "detail_permintaan_stok_obat_pasien.jam22,detail_permintaan_stok_obat_pasien.jam23 from detail_permintaan_stok_obat_pasien inner join databarang on "+
                                "detail_permintaan_stok_obat_pasien.kode_brng=databarang.kode_brng where detail_permintaan_stok_obat_pasien.no_permintaan=? order by databarang.kode_brng");
                            try {
                                ps2.setString(1,rs.getString("no_permintaan"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode6.addRow(new Object[]{
                                        "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),
                                        "00 : "+rs2.getString("jam00").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "01 : "+rs2.getString("jam01").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "02 : "+rs2.getString("jam02").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "03 : "+rs2.getString("jam03").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "04 : "+rs2.getString("jam04").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "05 : "+rs2.getString("jam05").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "06 : "+rs2.getString("jam06").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "07 : "+rs2.getString("jam07").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "08 : "+rs2.getString("jam08").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "09 : "+rs2.getString("jam09").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "10 : "+rs2.getString("jam10").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "11 : "+rs2.getString("jam11").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "12 : "+rs2.getString("jam12").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "13 : "+rs2.getString("jam13").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "14 : "+rs2.getString("jam14").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "15 : "+rs2.getString("jam15").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "16 : "+rs2.getString("jam16").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "17 : "+rs2.getString("jam17").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "18 : "+rs2.getString("jam18").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "19 : "+rs2.getString("jam19").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "20 : "+rs2.getString("jam20").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "21 : "+rs2.getString("jam21").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "22 : "+rs2.getString("jam22").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "23 : "+rs2.getString("jam23").replaceAll("true","✓").replaceAll("false","✕")+"  |  "+
                                        rs2.getString("aturan_pakai")
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            i++;
                        }
                    }
                }
                    
                LCount.setText(""+i++);
            } catch(Exception ex){
                System.out.println("Notifikasi : "+ex);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }             
            
            if(DEPOAKTIFOBAT.equals("")){
                ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_stok_obat_pasien.status as status_asal,penjab.png_jawab from permintaan_stok_obat_pasien "+
                        " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_stok_obat_pasien.no_rawat "+
                        " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " where kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
            }else{
                ps=koneksi.prepareStatement("select permintaan_stok_obat_pasien.no_permintaan,permintaan_stok_obat_pasien.tgl_permintaan,permintaan_stok_obat_pasien.jam,permintaan_stok_obat_pasien.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_stok_obat_pasien.kd_dokter,dokter.nm_dokter,if(permintaan_stok_obat_pasien.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_stok_obat_pasien.status as status_asal,penjab.png_jawab from permintaan_stok_obat_pasien "+
                        " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_stok_obat_pasien.no_rawat "+
                        " inner join reg_periksa on permintaan_stok_obat_pasien.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_stok_obat_pasien.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                        " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_stok_obat_pasien.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_stok_obat_pasien.no_permintaan like ? or permintaan_stok_obat_pasien.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_stok_obat_pasien.no_permintaan order by permintaan_stok_obat_pasien.tgl_permintaan desc,permintaan_stok_obat_pasien.jam desc");
            }
                
            try{
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                i=0;
                if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                    while(rs.next()){
                        tabMode6.addRow(new Object[]{
                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                            rs.getString("nm_bangsal"),rs.getString("status"),
                            rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                            rs.getString("nm_dokter")
                        });
                        tabMode6.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                        ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_stok_obat_pasien.jml,"+
                            "databarang.kode_sat,detail_permintaan_stok_obat_pasien.aturan_pakai,detail_permintaan_stok_obat_pasien.jam00,"+
                            "detail_permintaan_stok_obat_pasien.jam01,detail_permintaan_stok_obat_pasien.jam02,detail_permintaan_stok_obat_pasien.jam03,"+
                            "detail_permintaan_stok_obat_pasien.jam04,detail_permintaan_stok_obat_pasien.jam05,detail_permintaan_stok_obat_pasien.jam06,"+
                            "detail_permintaan_stok_obat_pasien.jam07,detail_permintaan_stok_obat_pasien.jam08,detail_permintaan_stok_obat_pasien.jam09,"+
                            "detail_permintaan_stok_obat_pasien.jam10,detail_permintaan_stok_obat_pasien.jam11,detail_permintaan_stok_obat_pasien.jam12,"+
                            "detail_permintaan_stok_obat_pasien.jam13,detail_permintaan_stok_obat_pasien.jam14,detail_permintaan_stok_obat_pasien.jam15,"+
                            "detail_permintaan_stok_obat_pasien.jam16,detail_permintaan_stok_obat_pasien.jam17,detail_permintaan_stok_obat_pasien.jam18,"+
                            "detail_permintaan_stok_obat_pasien.jam19,detail_permintaan_stok_obat_pasien.jam20,detail_permintaan_stok_obat_pasien.jam21,"+
                            "detail_permintaan_stok_obat_pasien.jam22,detail_permintaan_stok_obat_pasien.jam23 from detail_permintaan_stok_obat_pasien inner join databarang on "+
                            "detail_permintaan_stok_obat_pasien.kode_brng=databarang.kode_brng where detail_permintaan_stok_obat_pasien.no_permintaan=? order by databarang.kode_brng");
                        try {
                            ps2.setString(1,rs.getString("no_permintaan"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode6.addRow(new Object[]{
                                    "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),
                                    "00 : "+rs2.getString("jam00").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "01 : "+rs2.getString("jam01").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "02 : "+rs2.getString("jam02").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "03 : "+rs2.getString("jam03").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "04 : "+rs2.getString("jam04").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "05 : "+rs2.getString("jam05").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "06 : "+rs2.getString("jam06").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "07 : "+rs2.getString("jam07").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "08 : "+rs2.getString("jam08").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "09 : "+rs2.getString("jam09").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "10 : "+rs2.getString("jam10").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "11 : "+rs2.getString("jam11").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "12 : "+rs2.getString("jam12").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "13 : "+rs2.getString("jam13").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "14 : "+rs2.getString("jam14").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "15 : "+rs2.getString("jam15").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "16 : "+rs2.getString("jam16").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "17 : "+rs2.getString("jam17").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "18 : "+rs2.getString("jam18").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "19 : "+rs2.getString("jam19").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "20 : "+rs2.getString("jam20").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "21 : "+rs2.getString("jam21").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "22 : "+rs2.getString("jam22").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                    "23 : "+rs2.getString("jam23").replaceAll("true","✓").replaceAll("false","✕")+"  |  "+
                                    rs2.getString("aturan_pakai")
                                });
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        i++;
                    }
                }else{
                    while(rs.next()){
                        if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                            tabMode6.addRow(new Object[]{
                                rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                                rs.getString("nm_bangsal"),rs.getString("status"),
                                rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                rs.getString("nm_dokter")
                            });
                            tabMode6.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                            ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_stok_obat_pasien.jml,"+
                                "databarang.kode_sat,detail_permintaan_stok_obat_pasien.aturan_pakai,detail_permintaan_stok_obat_pasien.jam00,"+
                                "detail_permintaan_stok_obat_pasien.jam01,detail_permintaan_stok_obat_pasien.jam02,detail_permintaan_stok_obat_pasien.jam03,"+
                                "detail_permintaan_stok_obat_pasien.jam04,detail_permintaan_stok_obat_pasien.jam05,detail_permintaan_stok_obat_pasien.jam06,"+
                                "detail_permintaan_stok_obat_pasien.jam07,detail_permintaan_stok_obat_pasien.jam08,detail_permintaan_stok_obat_pasien.jam09,"+
                                "detail_permintaan_stok_obat_pasien.jam10,detail_permintaan_stok_obat_pasien.jam11,detail_permintaan_stok_obat_pasien.jam12,"+
                                "detail_permintaan_stok_obat_pasien.jam13,detail_permintaan_stok_obat_pasien.jam14,detail_permintaan_stok_obat_pasien.jam15,"+
                                "detail_permintaan_stok_obat_pasien.jam16,detail_permintaan_stok_obat_pasien.jam17,detail_permintaan_stok_obat_pasien.jam18,"+
                                "detail_permintaan_stok_obat_pasien.jam19,detail_permintaan_stok_obat_pasien.jam20,detail_permintaan_stok_obat_pasien.jam21,"+
                                "detail_permintaan_stok_obat_pasien.jam22,detail_permintaan_stok_obat_pasien.jam23 from detail_permintaan_stok_obat_pasien inner join databarang on "+
                                "detail_permintaan_stok_obat_pasien.kode_brng=databarang.kode_brng where detail_permintaan_stok_obat_pasien.no_permintaan=? order by databarang.kode_brng");
                            try {
                                ps2.setString(1,rs.getString("no_permintaan"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode6.addRow(new Object[]{
                                        "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),
                                        "00 : "+rs2.getString("jam00").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "01 : "+rs2.getString("jam01").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "02 : "+rs2.getString("jam02").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "03 : "+rs2.getString("jam03").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "04 : "+rs2.getString("jam04").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "05 : "+rs2.getString("jam05").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "06 : "+rs2.getString("jam06").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "07 : "+rs2.getString("jam07").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "08 : "+rs2.getString("jam08").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "09 : "+rs2.getString("jam09").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "10 : "+rs2.getString("jam10").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "11 : "+rs2.getString("jam11").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "12 : "+rs2.getString("jam12").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "13 : "+rs2.getString("jam13").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "14 : "+rs2.getString("jam14").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "15 : "+rs2.getString("jam15").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "16 : "+rs2.getString("jam16").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "17 : "+rs2.getString("jam17").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "18 : "+rs2.getString("jam18").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "19 : "+rs2.getString("jam19").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "20 : "+rs2.getString("jam20").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "21 : "+rs2.getString("jam21").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "22 : "+rs2.getString("jam22").replaceAll("true","✓").replaceAll("false","✕")+"  "+
                                        "23 : "+rs2.getString("jam23").replaceAll("true","✓").replaceAll("false","✕")+"  |  "+
                                        rs2.getString("aturan_pakai")
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            i++;
                        }
                    }
                }
                    
                LCount.setText(""+i++);
            } catch(Exception ex){
                System.out.println("Notifikasi : "+ex);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }   
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }  
    }
    
    private void tampil7() {
        if(ceksukses==false){
            ceksukses=true;
            Valid.tabelKosong(tabMode7);
            new SwingWorker<Void, Object[]>() {
                @Override
                protected Void doInBackground() {
                    try{  
                        semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,"+
                                    " permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_resep_pulang  "+
                                    " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " where kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
                        }else{
                            ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,"+
                                    " permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_resep_pulang  "+
                                    " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                                    " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                                ps.setString(4,"%"+Kamar.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            }

                            rs=ps.executeQuery();
                            i=0;
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){
                                    i++;
                                    publish(new Object[]{
                                        rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                        rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                    });
                                }
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        i++;
                                        publish(new Object[]{
                                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                            rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                            rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                        });  
                                    }                  
                                } 
                            }               
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
                        } finally{
                            if(rs!=null){
                                rs.close();
                            }
                            if(ps!=null){
                                ps.close();
                            }
                        }      

                        if(DEPOAKTIFOBAT.equals("")){
                            ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,"+
                                    " permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_resep_pulang  "+
                                    " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_resep_pulang.no_rawat "+
                                    " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " where kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
                        }else{
                            ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,"+
                                    " permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,pasien.tgl_lahir, "+
                                    " if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,"+
                                    " bangsal.nm_bangsal,kamar.kd_bangsal,penjab.png_jawab from permintaan_resep_pulang  "+
                                    " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_resep_pulang.no_rawat "+
                                    " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                                    " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                                    " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                                    " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                                    " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                                    " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                                    " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                                    " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                                    "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                                    " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
                        }

                        try{
                            ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            if(!semua){
                                ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                                ps.setString(4,"%"+Kamar.getText().trim()+"%");
                                ps.setString(5,"%"+TCari.getText()+"%");
                                ps.setString(6,"%"+TCari.getText()+"%");
                                ps.setString(7,"%"+TCari.getText()+"%");
                                ps.setString(8,"%"+TCari.getText()+"%");
                                ps.setString(9,"%"+TCari.getText()+"%");
                            }

                            rs=ps.executeQuery();
                            if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                                while(rs.next()){
                                    i++;
                                    publish(new Object[]{
                                        rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                        rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                    });           
                                }
                            }else{
                                while(rs.next()){
                                    if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                                        i++;
                                        publish(new Object[]{
                                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan"),rs.getString("jam"),rs.getString("no_rawat"),
                                            rs.getString("no_rkm_medis"),rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir"),rs.getString("nm_dokter"),rs.getString("status"),
                                            rs.getString("kd_dokter"),rs.getString("nm_bangsal"),rs.getString("kd_bangsal"),rs.getString("png_jawab")
                                        });   
                                    }                  
                                } 
                            }
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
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
                    return null;
                }
                
                @Override
                protected void process(List<Object[]> data) {
                    for (Object[] row : data) {
                        tabMode7.addRow(row);
                    }
                }

                @Override
                protected void done() {
                    LCount.setText(""+i);
                    ceksukses = false;
                }
            }.execute();
        }   
    }
    
    private void tampil8() {
        Valid.tabelKosong(tabMode8);
        try{  
            semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
            if(DEPOAKTIFOBAT.equals("")){
                ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_resep_pulang.status as status_asal,penjab.png_jawab from permintaan_resep_pulang "+
                        " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " where kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
            }else{
                ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_resep_pulang.status as status_asal,penjab.png_jawab from permintaan_resep_pulang "+
                        " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on reg_periksa.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                        " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
            }
                
            try{
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                i=0;
                if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                    while(rs.next()){
                        tabMode8.addRow(new Object[]{
                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                            rs.getString("nm_bangsal"),rs.getString("status"),
                            rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                            rs.getString("nm_dokter")
                        });
                        tabMode8.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                        ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_resep_pulang.jml,"+
                            "databarang.kode_sat,detail_permintaan_resep_pulang.dosis "+
                            "from detail_permintaan_resep_pulang inner join databarang on detail_permintaan_resep_pulang.kode_brng=databarang.kode_brng "+
                            "where detail_permintaan_resep_pulang.no_permintaan=? order by databarang.kode_brng");
                        try {
                            ps2.setString(1,rs.getString("no_permintaan"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode8.addRow(new Object[]{
                                    "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("dosis")
                                });
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        i++;
                    }
                }else{
                    while(rs.next()){
                        if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                            tabMode8.addRow(new Object[]{
                                rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                                rs.getString("nm_bangsal"),rs.getString("status"),
                                rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                rs.getString("nm_dokter")
                            });
                            tabMode8.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                            ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_resep_pulang.jml,"+
                                "databarang.kode_sat,detail_permintaan_resep_pulang.dosis from detail_permintaan_resep_pulang inner join databarang on "+
                                "detail_permintaan_resep_pulang.kode_brng=databarang.kode_brng where detail_permintaan_resep_pulang.no_permintaan=? order by databarang.kode_brng");
                            try {
                                ps2.setString(1,rs.getString("no_permintaan"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode8.addRow(new Object[]{
                                        "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("dosis")
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            i++;
                        }
                    }
                }
                    
                LCount.setText(""+i++);
            } catch(Exception ex){
                System.out.println("Notifikasi : "+ex);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }             
            
            if(DEPOAKTIFOBAT.equals("")){
                ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_resep_pulang.status as status_asal,penjab.png_jawab from permintaan_resep_pulang "+
                        " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_resep_pulang.no_rawat "+
                        " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " where kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
            }else{
                ps=koneksi.prepareStatement("select permintaan_resep_pulang.no_permintaan,permintaan_resep_pulang.tgl_permintaan,permintaan_resep_pulang.jam,permintaan_resep_pulang.no_rawat,pasien.no_rkm_medis,"+
                        " pasien.nm_pasien,permintaan_resep_pulang.kd_dokter,dokter.nm_dokter,if(permintaan_resep_pulang.status='Belum','Belum Terlayani','Sudah Terlayani') as status,pasien.tgl_lahir,"+
                        " bangsal.nm_bangsal,permintaan_resep_pulang.status as status_asal,penjab.png_jawab from permintaan_resep_pulang "+
                        " inner join ranap_gabung on ranap_gabung.no_rawat2=permintaan_resep_pulang.no_rawat "+
                        " inner join reg_periksa on permintaan_resep_pulang.no_rawat=reg_periksa.no_rawat "+
                        " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        " inner join dokter on permintaan_resep_pulang.kd_dokter=dokter.kd_dokter "+
                        " inner join kamar_inap on ranap_gabung.no_rawat=kamar_inap.no_rawat "+
                        " inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                        " inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        " inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        " inner join set_depo_ranap on set_depo_ranap.kd_bangsal=bangsal.kd_bangsal "+
                        " where set_depo_ranap.kd_depo='"+DEPOAKTIFOBAT+"' and kamar_inap.stts_pulang='-' and permintaan_resep_pulang.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_resep_pulang.no_permintaan like ? or permintaan_resep_pulang.no_rawat like ? or "+
                        "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penjab.png_jawab like ?)")+
                        " group by permintaan_resep_pulang.no_permintaan order by permintaan_resep_pulang.tgl_permintaan desc,permintaan_resep_pulang.jam desc");
            }
                
            try{
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                i=0;
                if(cmbStatus.getSelectedItem().toString().equals("Semua")){
                    while(rs.next()){
                        tabMode8.addRow(new Object[]{
                            rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                            rs.getString("nm_bangsal"),rs.getString("status"),
                            rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                            rs.getString("nm_dokter")
                        });
                        tabMode8.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                        ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_resep_pulang.jml,"+
                            "databarang.kode_sat,detail_permintaan_resep_pulang.dosis from detail_permintaan_resep_pulang inner join databarang on "+
                            "detail_permintaan_resep_pulang.kode_brng=databarang.kode_brng where detail_permintaan_resep_pulang.no_permintaan=? order by databarang.kode_brng");
                        try {
                            ps2.setString(1,rs.getString("no_permintaan"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                tabMode8.addRow(new Object[]{
                                    "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("dosis")
                                });
                            }
                        } catch (Exception e) {
                            System.out.println("Notifikasi 2 : "+e);
                        } finally{
                            if(rs2!=null){
                                rs2.close();
                            }
                            if(ps2!=null){
                                ps2.close();
                            }
                        }
                        i++;
                    }
                }else{
                    while(rs.next()){
                        if(rs.getString("status").equals(cmbStatus.getSelectedItem().toString())){
                            tabMode8.addRow(new Object[]{
                                rs.getString("no_permintaan"),rs.getString("tgl_permintaan")+" "+rs.getString("jam"),
                                rs.getString("nm_bangsal"),rs.getString("status"),rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien")+"/"+rs.getString("tgl_lahir")+" ("+rs.getString("png_jawab")+")",
                                rs.getString("nm_dokter")
                            });
                            tabMode8.addRow(new Object[]{"","","Jumlah","Kode Obat","Nama Obat","Aturan Pakai"});                
                            ps2=koneksi.prepareStatement("select databarang.kode_brng,databarang.nama_brng,detail_permintaan_resep_pulang.jml,"+
                                "databarang.kode_sat,detail_permintaan_resep_pulang.dosis from detail_permintaan_resep_pulang inner join databarang on "+
                                "detail_permintaan_resep_pulang.kode_brng=databarang.kode_brng where detail_permintaan_resep_pulang.no_permintaan=? order by databarang.kode_brng");
                            try {
                                ps2.setString(1,rs.getString("no_permintaan"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode8.addRow(new Object[]{
                                        "","",rs2.getString("jml")+" "+rs2.getString("kode_sat"),rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("dosis")
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notifikasi 2 : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                            i++;
                        }
                    }
                }
                    
                LCount.setText(""+i++);
            } catch(Exception ex){
                System.out.println("Notifikasi : "+ex);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }   
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }  
    }
    
    private void jam(){
        ActionListener taskPerformer = (ActionEvent e) -> {
            if(aktif==true){
                nol_detik = "";
                Date now = Calendar.getInstance().getTime();
                nilai_detik = now.getSeconds();
                if (nilai_detik <= 9) {
                    nol_detik = "0";
                }

                detik = nol_detik + Integer.toString(nilai_detik);
                if(detik.equals("05")){
                    if(formalarm.contains("ralan")){
                        tampil();
                    }
                }else if(detik.equals("15")){
                    if(formalarm.contains("ranap")){
                        tampil3();
                    }
                }else if(detik.equals("25")){
                    if(formalarm.contains("ranap")){
                        tampil5();
                    }
                }else if(detik.equals("35")){
                    if(formalarm.contains("ranap")){
                        tampil7();
                    }
                }else if(detik.equals("45")){
                    resepbaru=0;
                    if(formalarm.contains("ralan")){
                        for(i=0;i<tbResepRalan.getRowCount();i++){
                            if(tbResepRalan.getValueAt(i,7).toString().equals("Belum Terlayani")){
                                resepbaru++;
                            }
                        }
                    }

                    if(formalarm.contains("ranap")){
                        for(i=0;i<tbResepRanap.getRowCount();i++){
                            if(tbResepRanap.getValueAt(i,7).toString().equals("Belum Terlayani")){
                                resepbaru++;
                            }
                        }
                        for(i=0;i<tbPermintaanStok.getRowCount();i++){
                            if(tbPermintaanStok.getValueAt(i,7).toString().equals("Belum Terlayani")){
                                resepbaru++;
                            }
                        }
                        for(i=0;i<tbPermintaanResepPulang.getRowCount();i++){
                            if(tbPermintaanResepPulang.getValueAt(i,7).toString().equals("Belum Terlayani")){
                                resepbaru++;
                            }
                        }
                    }

                    if(resepbaru>0){
                        try {
                            music = new BackgroundMusic("./suara/alarm.mp3");
                            music.start();
                        } catch (Exception ex) {
                            System.out.println(ex);
                        }
                    }
                }
            }                
        };
        // Timer
        timerJam = new javax.swing.Timer(1000, taskPerformer);
        timerJam.start();
    }
    
    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(155,HEIGHT));
            FormMenu.setVisible(true); 
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){  
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormMenu.setVisible(false);    
            ChkAccor.setVisible(true);
        }
    }
    
    @Override
    public void dispose() {
        if (timerJam != null) {
            timerJam.stop();
        }
        super.dispose();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (timerJam != null && !timerJam.isRunning()) {
            timerJam.start();
        }
    }
}
