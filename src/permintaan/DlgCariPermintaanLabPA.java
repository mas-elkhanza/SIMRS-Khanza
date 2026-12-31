package permintaan;
import fungsi.BackgroundMusic;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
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
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;
import rekammedis.RMRiwayatPerawatan;
import simrskhanza.DlgCariBangsal;
import simrskhanza.DlgCariPoli;
import simrskhanza.DlgPeriksaLaboratoriumPA;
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
import java.util.Objects;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;

public class DlgCariPermintaanLabPA extends javax.swing.JDialog {
    private Timer timerJam;
    private final DefaultTableModel tabMode,tabMode2,tabMode3,tabMode4;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String json="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private RMRiwayatPerawatan riwayat;
    private Connection koneksi=koneksiDB.condb();
    private int i,nilai_detik,permintaanbaru=0;
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private BackgroundMusic music;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private Date now;
    private boolean aktif=false,semua;
    private String pilihan="",alarm="",formalarm="",nol_detik,detik,tglsampel="",tglhasil="",norm="",kamar="",namakamar="",InformasiTambahan,DiagnosaKlinis,
                    tanggalbahan,diperolehdengan,lokasijaringan,diawetkandengan,pernahdilakukandi,tanggalpa,diagnosapa,nomorpa,
                    NoPermintaan="",NoRawat="",Pasien="",Permintaan="",JamPermintaan="",Sampel="",JamSampel="",Hasil="",JamHasil="",KodeDokter="",DokterPerujuk="",Ruang="",
                    itempermintaan="",finger="";
    private DlgCariDokter dokter;
    private DlgCariPoli poli;
    private DlgCariBangsal ruang;
    
    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public DlgCariPermintaanLabPA(java.awt.Frame parent, boolean modal) {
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

        WindowAmbilSampel.setSize(530,80);
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Permintaan","No.Rawat","Pasien","Permintaan","Jam","Sampel","Jam","Hasil","Jam",
            "Kode Dokter","Dokter Perujuk","Poli Registrasi","Informasi Tambahan","Diagnosis Klinis",
            "Kode Bayar","Jenis Bayar","Tgl.Bahan","Diperoleh Dengan","Lokasi Jaringan","Diawetkan Dengan",
            "Pernah Dilakukan PA Di","Pada Tanggal","Dengan Nomor PA","Dengan Diagnosa PA","Permintaan Pemeriksaan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbLabRalan.setModel(tabMode);

        tbLabRalan.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbLabRalan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 25; i++) {
            TableColumn column = tbLabRalan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(50);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(130);
            }else if(i==12){
                column.setPreferredWidth(130);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==15){
                column.setPreferredWidth(110);
            }else if(i==16){
                column.setPreferredWidth(60);
            }else if(i==17){
                column.setPreferredWidth(130);
            }else if(i==18){
                column.setPreferredWidth(130);
            }else if(i==19){
                column.setPreferredWidth(130);
            }else if(i==20){
                column.setPreferredWidth(150);
            }else if(i==21){
                column.setPreferredWidth(75);
            }else if(i==22){
                column.setPreferredWidth(95);
            }else if(i==23){
                column.setPreferredWidth(150);
            }else if(i==24){
                column.setPreferredWidth(200);
            }
        }
        tbLabRalan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new Object[]{
                "No.Permintaan","No.Rawat","Pasien","Pemeriksaan","Permintaan","Jam","Sampel","Jam","Hasil",
                "Jam","Kode Dokter","Dokter Perujuk","Poli Registrasi","Informasi Tambahan","Diagnosis Klinis","Kode Bayar","Jenis Bayar",
                "Tgl.Bahan","Diperoleh Dengan","Lokasi Jaringan","Diawetkan Dengan",
            "Pernah Dilakukan PA Di","Pada Tanggal","Dengan Nomor PA","Dengan Diagnosa PA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbLabRalan2.setModel(tabMode2);

        tbLabRalan2.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbLabRalan2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 25; i++) {
            TableColumn column = tbLabRalan2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(50);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(50);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(50);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(130);
            }else if(i==13){
                column.setPreferredWidth(130);
            }else if(i==14){
                column.setPreferredWidth(150);
            }else if(i==15){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==16){
                column.setPreferredWidth(110);
            }else if(i==17){
                column.setPreferredWidth(60);
            }else if(i==18){
                column.setPreferredWidth(130);
            }else if(i==19){
                column.setPreferredWidth(130);
            }else if(i==20){
                column.setPreferredWidth(130);
            }else if(i==21){
                column.setPreferredWidth(150);
            }else if(i==22){
                column.setPreferredWidth(75);
            }else if(i==23){
                column.setPreferredWidth(95);
            }else if(i==24){
                column.setPreferredWidth(150);
            }
        }
        tbLabRalan2.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode3=new DefaultTableModel(null,new Object[]{
            "No.Permintaan","No.Rawat","Pasien","Permintaan","Jam","Sampel","Jam","Hasil","Jam","Kode Dokter",
            "Dokter Perujuk","Kamar Terakhir","Informasi Tambahan","Diagnosis Klinis","Kode Bayar","Jenis Bayar",
            "Tgl.Bahan","Diperoleh Dengan","Lokasi Jaringan","Diawetkan Dengan","Pernah Dilakukan PA Di","Pada Tanggal",
            "Dengan Nomor PA","Dengan Diagnosa PA","Permintaan Pemeriksaan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbLabRanap.setModel(tabMode3);

        tbLabRanap.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbLabRanap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 25; i++) {
            TableColumn column = tbLabRanap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(50);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(130);
            }else if(i==12){
                column.setPreferredWidth(130);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==15){
                column.setPreferredWidth(110);
            }else if(i==16){
                column.setPreferredWidth(60);
            }else if(i==17){
                column.setPreferredWidth(130);
            }else if(i==18){
                column.setPreferredWidth(130);
            }else if(i==19){
                column.setPreferredWidth(130);
            }else if(i==20){
                column.setPreferredWidth(150);
            }else if(i==21){
                column.setPreferredWidth(75);
            }else if(i==22){
                column.setPreferredWidth(95);
            }else if(i==23){
                column.setPreferredWidth(150);
            }else if(i==24){
                column.setPreferredWidth(200);
            }
        }
        tbLabRanap.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode4=new DefaultTableModel(null,new Object[]{
                "No.Permintaan","No.Rawat","Pasien","Pemeriksaan","Permintaan","Jam","Sampel","Jam","Hasil","Jam","Kode Dokter",
                "Dokter Perujuk","Kamar Terakhir","Informasi Tambahan","Diagnosis Klinis","Kode Bayar","Jenis Bayar","Tgl.Bahan",
                "Diperoleh Dengan","Lokasi Jaringan","Diawetkan Dengan","Pernah Dilakukan PA Di","Pada Tanggal",
                "Dengan Nomor PA","Dengan Diagnosa PA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbLabRanap2.setModel(tabMode4);

        tbLabRanap2.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbLabRanap2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 25; i++) {
            TableColumn column = tbLabRanap2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(50);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(50);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(50);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(130);
            }else if(i==13){
                column.setPreferredWidth(130);
            }else if(i==14){
                column.setPreferredWidth(150);
            }else if(i==15){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==16){
                column.setPreferredWidth(110);
            }else if(i==17){
                column.setPreferredWidth(60);
            }else if(i==18){
                column.setPreferredWidth(130);
            }else if(i==19){
                column.setPreferredWidth(130);
            }else if(i==20){
                column.setPreferredWidth(130);
            }else if(i==21){
                column.setPreferredWidth(150);
            }else if(i==22){
                column.setPreferredWidth(75);
            }else if(i==23){
                column.setPreferredWidth(95);
            }else if(i==24){
                column.setPreferredWidth(150);
            }
        }
        tbLabRanap2.setDefaultRenderer(Object.class, new WarnaTable());
        
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        
        try {
            alarm=koneksiDB.ALARMLAB();
            formalarm=koneksiDB.FORMALARMLAB();
        } catch (Exception ex) {
            alarm="no";
            formalarm="ralan + ranap";
        }
        
        if(alarm.equals("yes")){
            jam();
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
        WindowAmbilSampel = new javax.swing.JDialog();
        internalFrame5 = new widget.InternalFrame();
        BtnCloseIn4 = new widget.Button();
        BtnSimpan4 = new widget.Button();
        jLabel26 = new widget.Label();
        TanggalPulang = new widget.Tanggal();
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
        panelGlass8 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        panelisi1 = new widget.panelisi();
        BtnHapus = new widget.Button();
        BtnSampel = new widget.Button();
        BtnHasil = new widget.Button();
        BtnAll = new widget.Button();
        BtnPrint = new widget.Button();
        jLabel10 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        TabPilihRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        panelGlass9 = new widget.panelisi();
        jLabel14 = new widget.Label();
        CrDokter = new widget.TextBox();
        BtnSeek3 = new widget.Button();
        jLabel16 = new widget.Label();
        CrPoli = new widget.TextBox();
        BtnSeek4 = new widget.Button();
        TabRawatJalan = new widget.TabPane();
        scrollPane1 = new widget.ScrollPane();
        tbLabRalan = new widget.Table();
        scrollPane2 = new widget.ScrollPane();
        tbLabRalan2 = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        panelGlass10 = new widget.panelisi();
        jLabel15 = new widget.Label();
        CrDokter2 = new widget.TextBox();
        BtnSeek5 = new widget.Button();
        jLabel17 = new widget.Label();
        Kamar = new widget.TextBox();
        BtnSeek6 = new widget.Button();
        jLabel18 = new widget.Label();
        cmbStatus = new widget.ComboBox();
        TabRawatInap = new widget.TabPane();
        scrollPane3 = new widget.ScrollPane();
        tbLabRanap = new widget.Table();
        scrollPane4 = new widget.ScrollPane();
        tbLabRanap2 = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        ScrollMenu = new widget.ScrollPane();
        FormMenu = new widget.PanelBiasa();
        BtnRiwayatPasien = new widget.Button();
        BtnCetakHasilLab = new widget.Button();
        BtnBarcodePermintaan = new widget.Button();
        BtnBarcodePermintaan2 = new widget.Button();

        WindowAmbilSampel.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowAmbilSampel.setName("WindowAmbilSampel"); // NOI18N
        WindowAmbilSampel.setUndecorated(true);
        WindowAmbilSampel.setResizable(false);

        internalFrame5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Update Waktu Pengambilan Sampel ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(null);

        BtnCloseIn4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseIn4.setMnemonic('U');
        BtnCloseIn4.setText("Tutup");
        BtnCloseIn4.setToolTipText("Alt+U");
        BtnCloseIn4.setName("BtnCloseIn4"); // NOI18N
        BtnCloseIn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseIn4ActionPerformed(evt);
            }
        });
        internalFrame5.add(BtnCloseIn4);
        BtnCloseIn4.setBounds(410, 30, 100, 30);

        BtnSimpan4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan4.setMnemonic('S');
        BtnSimpan4.setText("Simpan");
        BtnSimpan4.setToolTipText("Alt+S");
        BtnSimpan4.setName("BtnSimpan4"); // NOI18N
        BtnSimpan4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpan4ActionPerformed(evt);
            }
        });
        internalFrame5.add(BtnSimpan4);
        BtnSimpan4.setBounds(305, 30, 100, 30);

        jLabel26.setText("Tanggal & Jam :");
        jLabel26.setName("jLabel26"); // NOI18N
        internalFrame5.add(jLabel26);
        jLabel26.setBounds(6, 32, 100, 23);

        TanggalPulang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "21-11-2026 22:47:38" }));
        TanggalPulang.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TanggalPulang.setName("TanggalPulang"); // NOI18N
        TanggalPulang.setPreferredSize(new java.awt.Dimension(95, 23));
        internalFrame5.add(TanggalPulang);
        TanggalPulang.setBounds(110, 32, 150, 23);

        WindowAmbilSampel.getContentPane().add(internalFrame5, java.awt.BorderLayout.CENTER);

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Permintaan Laboratorium Patologi Anatomi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        jPanel2.setName("jPanel2"); // NOI18N
        jPanel2.setOpaque(false);
        jPanel2.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 3, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass8.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(90, 23));
        Tgl1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tgl1KeyPressed(evt);
            }
        });
        panelGlass8.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(25, 23));
        panelGlass8.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(90, 23));
        Tgl2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tgl2KeyPressed(evt);
            }
        });
        panelGlass8.add(Tgl2);

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(112, 23));
        panelGlass8.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(318, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass8.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('5');
        BtnCari.setToolTipText("Alt+5");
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
        panelGlass8.add(BtnCari);

        jPanel2.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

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

        BtnSampel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/file-edit-16x16.png"))); // NOI18N
        BtnSampel.setMnemonic('P');
        BtnSampel.setText("Sampel");
        BtnSampel.setToolTipText("Alt+P");
        BtnSampel.setName("BtnSampel"); // NOI18N
        BtnSampel.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSampel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSampelActionPerformed(evt);
            }
        });
        BtnSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSampelKeyPressed(evt);
            }
        });
        panelisi1.add(BtnSampel);

        BtnHasil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Agenda-1-16x16.png"))); // NOI18N
        BtnHasil.setMnemonic('I');
        BtnHasil.setText("Hasil");
        BtnHasil.setToolTipText("Alt+I");
        BtnHasil.setName("BtnHasil"); // NOI18N
        BtnHasil.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHasil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHasilActionPerformed(evt);
            }
        });
        BtnHasil.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHasilKeyPressed(evt);
            }
        });
        panelisi1.add(BtnHasil);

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
        panelisi1.add(BtnAll);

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

        jLabel10.setText("Record :");
        jLabel10.setName("jLabel10"); // NOI18N
        jLabel10.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi1.add(jLabel10);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(53, 23));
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

        jPanel2.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        internalFrame1.add(jPanel2, java.awt.BorderLayout.PAGE_END);

        TabPilihRawat.setBackground(new java.awt.Color(255, 255, 254));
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

        panelGlass9.setBorder(null);
        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 41));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel14.setText("Dokter :");
        jLabel14.setName("jLabel14"); // NOI18N
        jLabel14.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass9.add(jLabel14);

        CrDokter.setEditable(false);
        CrDokter.setName("CrDokter"); // NOI18N
        CrDokter.setPreferredSize(new java.awt.Dimension(245, 23));
        panelGlass9.add(CrDokter);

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
        panelGlass9.add(BtnSeek3);

        jLabel16.setText("Unit/Poli :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel16);

        CrPoli.setEditable(false);
        CrPoli.setName("CrPoli"); // NOI18N
        CrPoli.setPreferredSize(new java.awt.Dimension(245, 23));
        panelGlass9.add(CrPoli);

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
        panelGlass9.add(BtnSeek4);

        internalFrame2.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabRawatJalan.setBackground(new java.awt.Color(255, 255, 254));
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

        tbLabRalan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbLabRalan.setName("tbLabRalan"); // NOI18N
        tbLabRalan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLabRalanMouseClicked(evt);
            }
        });
        tbLabRalan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbLabRalanKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(tbLabRalan);

        TabRawatJalan.addTab("Data Permintaan", scrollPane1);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane2.setName("scrollPane2"); // NOI18N
        scrollPane2.setOpaque(true);

        tbLabRalan2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbLabRalan2.setName("tbLabRalan2"); // NOI18N
        tbLabRalan2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLabRalan2MouseClicked(evt);
            }
        });
        tbLabRalan2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbLabRalan2KeyPressed(evt);
            }
        });
        scrollPane2.setViewportView(tbLabRalan2);

        TabRawatJalan.addTab("Item Permintaan", scrollPane2);

        internalFrame2.add(TabRawatJalan, java.awt.BorderLayout.CENTER);

        TabPilihRawat.addTab("Rawat Jalan", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout());

        panelGlass10.setBorder(null);
        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 41));
        panelGlass10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel15.setText("Dokter :");
        jLabel15.setName("jLabel15"); // NOI18N
        jLabel15.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass10.add(jLabel15);

        CrDokter2.setEditable(false);
        CrDokter2.setName("CrDokter2"); // NOI18N
        CrDokter2.setPreferredSize(new java.awt.Dimension(170, 23));
        panelGlass10.add(CrDokter2);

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
        panelGlass10.add(BtnSeek5);

        jLabel17.setText("Ruang :");
        jLabel17.setName("jLabel17"); // NOI18N
        jLabel17.setPreferredSize(new java.awt.Dimension(54, 23));
        panelGlass10.add(jLabel17);

        Kamar.setEditable(false);
        Kamar.setName("Kamar"); // NOI18N
        Kamar.setPreferredSize(new java.awt.Dimension(170, 23));
        panelGlass10.add(Kamar);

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
        panelGlass10.add(BtnSeek6);

        jLabel18.setText("Status :");
        jLabel18.setName("jLabel18"); // NOI18N
        jLabel18.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass10.add(jLabel18);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Belum Pulang" }));
        cmbStatus.setName("cmbStatus"); // NOI18N
        cmbStatus.setPreferredSize(new java.awt.Dimension(120, 23));
        panelGlass10.add(cmbStatus);

        internalFrame3.add(panelGlass10, java.awt.BorderLayout.PAGE_END);

        TabRawatInap.setBackground(new java.awt.Color(255, 255, 254));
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

        tbLabRanap.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbLabRanap.setName("tbLabRanap"); // NOI18N
        tbLabRanap.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLabRanapMouseClicked(evt);
            }
        });
        tbLabRanap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbLabRanapKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(tbLabRanap);

        TabRawatInap.addTab("Data Permintaan", scrollPane3);

        scrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollPane4.setName("scrollPane4"); // NOI18N
        scrollPane4.setOpaque(true);

        tbLabRanap2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbLabRanap2.setName("tbLabRanap2"); // NOI18N
        tbLabRanap2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbLabRanap2MouseClicked(evt);
            }
        });
        tbLabRanap2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbLabRanap2KeyPressed(evt);
            }
        });
        scrollPane4.setViewportView(tbLabRanap2);

        TabRawatInap.addTab("Item Permintaan", scrollPane4);

        internalFrame3.add(TabRawatInap, java.awt.BorderLayout.CENTER);

        TabPilihRawat.addTab("Rawat Inap", internalFrame3);

        internalFrame1.add(TabPilihRawat, java.awt.BorderLayout.CENTER);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(175, 43));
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
        FormMenu.setPreferredSize(new java.awt.Dimension(115, 43));
        FormMenu.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 1, 1));

        BtnRiwayatPasien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnRiwayatPasien.setText("Riwayat Perawatan");
        BtnRiwayatPasien.setFocusPainted(false);
        BtnRiwayatPasien.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnRiwayatPasien.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnRiwayatPasien.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnRiwayatPasien.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnRiwayatPasien.setName("BtnRiwayatPasien"); // NOI18N
        BtnRiwayatPasien.setPreferredSize(new java.awt.Dimension(160, 23));
        BtnRiwayatPasien.setRoundRect(false);
        BtnRiwayatPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRiwayatPasienActionPerformed(evt);
            }
        });
        FormMenu.add(BtnRiwayatPasien);

        BtnCetakHasilLab.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnCetakHasilLab.setText("Cetak Permintaan Lab");
        BtnCetakHasilLab.setFocusPainted(false);
        BtnCetakHasilLab.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnCetakHasilLab.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnCetakHasilLab.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnCetakHasilLab.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnCetakHasilLab.setName("BtnCetakHasilLab"); // NOI18N
        BtnCetakHasilLab.setPreferredSize(new java.awt.Dimension(160, 23));
        BtnCetakHasilLab.setRoundRect(false);
        BtnCetakHasilLab.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCetakHasilLabActionPerformed(evt);
            }
        });
        FormMenu.add(BtnCetakHasilLab);

        BtnBarcodePermintaan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnBarcodePermintaan.setText("Barcode No.Permintaan");
        BtnBarcodePermintaan.setFocusPainted(false);
        BtnBarcodePermintaan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnBarcodePermintaan.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnBarcodePermintaan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnBarcodePermintaan.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnBarcodePermintaan.setName("BtnBarcodePermintaan"); // NOI18N
        BtnBarcodePermintaan.setPreferredSize(new java.awt.Dimension(160, 23));
        BtnBarcodePermintaan.setRoundRect(false);
        BtnBarcodePermintaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBarcodePermintaanActionPerformed(evt);
            }
        });
        FormMenu.add(BtnBarcodePermintaan);

        BtnBarcodePermintaan2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item.png"))); // NOI18N
        BtnBarcodePermintaan2.setText("Barcode No.Permintaan 2");
        BtnBarcodePermintaan2.setFocusPainted(false);
        BtnBarcodePermintaan2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        BtnBarcodePermintaan2.setGlassColor(new java.awt.Color(255, 255, 255));
        BtnBarcodePermintaan2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnBarcodePermintaan2.setMargin(new java.awt.Insets(1, 1, 1, 1));
        BtnBarcodePermintaan2.setName("BtnBarcodePermintaan2"); // NOI18N
        BtnBarcodePermintaan2.setPreferredSize(new java.awt.Dimension(160, 23));
        BtnBarcodePermintaan2.setRoundRect(false);
        BtnBarcodePermintaan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBarcodePermintaan2ActionPerformed(evt);
            }
        });
        FormMenu.add(BtnBarcodePermintaan2);

        ScrollMenu.setViewportView(FormMenu);

        PanelAccor.add(ScrollMenu, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.WEST);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void Tgl1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl1KeyPressed
        Valid.pindah(evt,BtnKeluar,Tgl2);
    }//GEN-LAST:event_Tgl1KeyPressed

    private void Tgl2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl2KeyPressed
        Valid.pindah(evt, Tgl1,TCari);
    }//GEN-LAST:event_Tgl2KeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            pilihTab();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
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
            Valid.pindah(evt, BtnHapus, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));        
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    TCari.requestFocus();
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

                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan Pemeriksaan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataPermintaanLaboratoriumPA.html");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan Pemeriksaan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataPermintaanLaboratoriumPA.wps");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan Pemeriksaan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataPermintaanLaboratoriumPA.xls");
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
                                    "\"No.Permintaan\";\"No.Rawat\";\"Pasien\";\"Permintaan\";\"Jam\";\"Sampel\";\"Jam\";\"Hasil\";\"Jam\";\"Kode Dokter\";\"Dokter Perujuk\";\"Poli Registrasi\";\"Informasi Tambahan\";\"Diagnosis Klinis\";\"Kode Bayar\";\"Jenis Bayar\";\"Tgl.Bahan\";\"Diperoleh Dengan\";\"Lokasi Jaringan\";\"Diawetkan Dengan\";\"Pernah Dilakukan PA Di\";\"Pada Tanggal\";\"Dengan Nomor PA\";\"Dengan Diagnosa PA\";\"Permintaan Pemeriksaan\"\n"
                                );
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("\"").append(tbLabRalan.getValueAt(i,0).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,1).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,2).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,3).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,4).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,5).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,6).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,7).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,8).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,9).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,10).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,11).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,12).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,13).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,14).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,15).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,16).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,17).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,18).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,19).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,20).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,21).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,22).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,23).toString()).append("\";\"").append(tbLabRalan.getValueAt(i,24).toString()).append("\"\n");
                                }
                                f = new File("DataPermintaanLaboratoriumPA.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (Jasper)":
                    
                                StringBuilder iyemcetak = new StringBuilder();
                                int row=tabMode.getRowCount();
                                for(i=0;i<row;i++){  
                                    tglsampel="";
                                    try {
                                        tglsampel=tabMode.getValueAt(i,5).toString();
                                    } catch (Exception e) {
                                        tglsampel="";
                                    }
                                    tglhasil="";
                                    try {
                                        tglhasil=tabMode.getValueAt(i,7).toString();
                                    } catch (Exception e) {
                                        tglhasil="";
                                    }
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(i,0).toString())).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(i,1).toString())).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(i,2).toString())).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(i,3).toString())).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode.getValueAt(i,4).toString())).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tglsampel)).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabMode.getValueAt(i,6).toString())).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tglhasil)).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabMode.getValueAt(i,8).toString())).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabMode.getValueAt(i,9).toString())).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabMode.getValueAt(i,10).toString())).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabMode.getValueAt(i,11).toString())).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode.getValueAt(i,12).toString())).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode.getValueAt(i,13).toString())).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode.getValueAt(i,14).toString())).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabMode.getValueAt(i,15).toString())).append("\",").
                                                    append("\"temp17\":\"").append(Valid.teksJson(tabMode.getValueAt(i,16).toString())).append("\",").
                                                    append("\"temp18\":\"").append(Valid.teksJson(tabMode.getValueAt(i,17).toString())).append("\",").
                                                    append("\"temp19\":\"").append(Valid.teksJson(tabMode.getValueAt(i,18).toString())).append("\",").
                                                    append("\"temp20\":\"").append(Valid.teksJson(tabMode.getValueAt(i,19).toString())).append("\",").
                                                    append("\"temp21\":\"").append(Valid.teksJson(tabMode.getValueAt(i,20).toString())).append("\",").
                                                    append("\"temp22\":\"").append(Valid.teksJson(tabMode.getValueAt(i,21).toString())).append("\",").
                                                    append("\"temp23\":\"").append(Valid.teksJson(tabMode.getValueAt(i,22).toString())).append("\",").
                                                    append("\"temp24\":\"").append(Valid.teksJson(tabMode.getValueAt(i,23).toString())).append("\",").
                                                    append("\"temp25\":\"").append(Valid.teksJson(tabMode.getValueAt(i,24).toString())).append("\"").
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
                                Valid.MyReportjson("rptLapPermintaanLabPA.jasper","report","::[ Data Permintaan Laboratorium PA ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                if(tabMode2.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    TCari.requestFocus();
                }else if(tabMode2.getRowCount()!=0){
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA DETAIL PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataDetailPermintaanLaboratoriumPA.html");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA DETAIL PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataDetailPermintaanLaboratoriumPA.wps");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA DETAIL PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Poli Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRalan2.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataDetailPermintaanLaboratoriumPA.xls");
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
                                    "\"No.Permintaan\";\"No.Rawat\";\"Pasien\";\"Pemeriksaan\";\"Permintaan\";\"Jam\";\"Sampel\";\"Jam\";\"Hasil\";\"Jam\";\"Kode Dokter\";\"Dokter Perujuk\";\"Poli Registrasi\";\"Informasi Tambahan\";\"Diagnosis Klinis\";\"Kode Bayar\";\"Jenis Bayar\";\"Tgl.Bahan\";\"Diperoleh Dengan\";\"Lokasi Jaringan\";\"Diawetkan Dengan\";\"Pernah Dilakukan PA Di\";\"Pada Tanggal\";\"Dengan Nomor PA\";\"Dengan Diagnosa PA\"\n"
                                );
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("\"").append(tbLabRalan2.getValueAt(i,0).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,1).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,2).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,3).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,4).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,5).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,6).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,7).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,8).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,9).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,10).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,11).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,12).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,13).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,14).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,15).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,16).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,17).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,18).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,19).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,20).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,21).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,22).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,23).toString()).append("\";\"").append(tbLabRalan2.getValueAt(i,24).toString()).append("\"\n");
                                }
                                f = new File("DataDetailPermintaanLaboratoriumPA.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (Jasper)":
                    
                                StringBuilder iyemcetak = new StringBuilder();
                                int row=tabMode2.getRowCount();
                                for(i=0;i<row;i++){  
                                    tglsampel="";
                                    try {
                                        tglsampel=tabMode2.getValueAt(i,6).toString();
                                    } catch (Exception e) {
                                        tglsampel="";
                                    }
                                    tglhasil="";
                                    try {
                                        tglhasil=tabMode2.getValueAt(i,8).toString();
                                    } catch (Exception e) {
                                        tglhasil="";
                                    }
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,0).toString())).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,1).toString())).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,2).toString())).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,3).toString())).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,4).toString())).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,5).toString())).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tglsampel)).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,7).toString())).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tglhasil)).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,9).toString())).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,10).toString())).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,11).toString())).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,12).toString())).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,13).toString())).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,14).toString())).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,15).toString())).append("\",").
                                                    append("\"temp17\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,16).toString())).append("\",").
                                                    append("\"temp18\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,17).toString())).append("\",").
                                                    append("\"temp19\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,18).toString())).append("\",").
                                                    append("\"temp20\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,19).toString())).append("\",").
                                                    append("\"temp21\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,20).toString())).append("\",").
                                                    append("\"temp22\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,21).toString())).append("\",").
                                                    append("\"temp23\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,22).toString())).append("\",").
                                                    append("\"temp24\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,23).toString())).append("\",").
                                                    append("\"temp25\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,24).toString())).append("\"").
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
                                Valid.MyReportjson("rptLapPermintaanLabPA2.jasper","report","::[ Data Detail Permintaan Laboratorium PA ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }
            } 
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    TCari.requestFocus();
                }else if(tabMode3.getRowCount()!=0){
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar Terakhir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan Pemeriksaan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode3.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataPermintaanLaboratoriumPA3.html");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar Terakhir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan Pemeriksaan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode3.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataPermintaanLaboratoriumPA3.wps");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar Terakhir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan Pemeriksaan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode3.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataPermintaanLaboratoriumPA3.xls");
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
                                    "\"No.Permintaan\";\"No.Rawat\";\"Pasien\";\"Permintaan\";\"Jam\";\"Sampel\";\"Jam\";\"Hasil\";\"Jam\";\"Kode Dokter\";\"Dokter Perujuk\";\"Kamar Terakhir\";\"Informasi Tambahan\";\"Diagnosis Klinis\";\"Kode Bayar\";\"Jenis Bayar\";\"Tgl.Bahan\";\"Diperoleh Dengan\";\"Lokasi Jaringan\";\"Diawetkan Dengan\";\"Pernah Dilakukan PA Di\";\"Pada Tanggal\";\"Dengan Nomor PA\";\"Dengan Diagnosa PA\";\"Permintaan Pemeriksaan\"\n"
                                );
                                for(i=0;i<tabMode3.getRowCount();i++){
                                    htmlContent.append("\"").append(tbLabRanap.getValueAt(i,0).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,1).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,2).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,3).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,4).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,5).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,6).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,7).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,8).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,9).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,10).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,11).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,12).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,13).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,14).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,15).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,16).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,17).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,18).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,19).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,20).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,21).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,22).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,23).toString()).append("\";\"").append(tbLabRanap.getValueAt(i,24).toString()).append("\"\n");
                                }
                                f = new File("DataPermintaanLaboratoriumPA3.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (Jasper)":
                    
                                StringBuilder iyemcetak = new StringBuilder();
                                int row=tabMode3.getRowCount();
                                for(i=0;i<row;i++){  
                                    tglsampel="";
                                    try {
                                        tglsampel=tabMode3.getValueAt(i,5).toString();
                                    } catch (Exception e) {
                                        tglsampel="";
                                    }
                                    tglhasil="";
                                    try {
                                        tglhasil=tabMode3.getValueAt(i,7).toString();
                                    } catch (Exception e) {
                                        tglhasil="";
                                    }
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,0).toString())).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,1).toString())).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,2).toString())).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,3).toString())).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,4).toString())).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tglsampel)).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,6).toString())).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tglhasil)).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,8).toString())).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,9).toString())).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,10).toString())).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,11).toString())).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,12).toString())).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,13).toString())).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,14).toString())).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,15).toString())).append("\",").
                                                    append("\"temp17\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,16).toString())).append("\",").
                                                    append("\"temp18\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,17).toString())).append("\",").
                                                    append("\"temp19\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,18).toString())).append("\",").
                                                    append("\"temp20\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,19).toString())).append("\",").
                                                    append("\"temp21\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,20).toString())).append("\",").
                                                    append("\"temp22\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,21).toString())).append("\",").
                                                    append("\"temp23\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,22).toString())).append("\",").
                                                    append("\"temp24\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,23).toString())).append("\",").
                                                    append("\"temp25\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,24).toString())).append("\"").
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
                                Valid.MyReportjson("rptLapPermintaanLabPA3.jasper","report","::[ Data Permintaan Laboratorium PA ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                if(tabMode4.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    TCari.requestFocus();
                }else if(tabMode4.getRowCount()!=0){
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA DETAIL PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar Terakhir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode4.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataDetailPermintaanLaboratoriumPA4.html");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA DETAIL PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar Terakhir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode4.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataDetailPermintaanLaboratoriumPA4.wps");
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
                                                append("<td valign='top' colspan='25' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>DATA DETAIL PERMINTAAN LABORATORIUM PA<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Permintaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar Terakhir</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Informasi Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Klinis</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Bahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diperoleh Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Jaringan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diawetkan Dengan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pernah Dilakukan PA Di</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pada Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Nomor PA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dengan Diagnosa PA</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode4.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,19).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,20).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,21).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,22).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,23).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbLabRanap2.getValueAt(i,24).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2750px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataDetailPermintaanLaboratoriumPA4.xls");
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
                                    "\"No.Permintaan\";\"No.Rawat\";\"Pasien\";\"Pemeriksaan\";\"Permintaan\";\"Jam\";\"Sampel\";\"Jam\";\"Hasil\";\"Jam\";\"Kode Dokter\";\"Dokter Perujuk\";\"Kamar Terakhir\";\"Informasi Tambahan\";\"Diagnosis Klinis\";\"Kode Bayar\";\"Jenis Bayar\";\"Tgl.Bahan\";\"Diperoleh Dengan\";\"Lokasi Jaringan\";\"Diawetkan Dengan\";\"Pernah Dilakukan PA Di\";\"Pada Tanggal\";\"Dengan Nomor PA\";\"Dengan Diagnosa PA\"\n"
                                );
                                for(i=0;i<tabMode4.getRowCount();i++){
                                    htmlContent.append("\"").append(tbLabRanap2.getValueAt(i,0).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,1).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,2).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,3).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,4).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,5).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,6).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,7).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,8).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,9).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,10).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,11).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,12).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,13).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,14).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,15).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,16).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,17).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,18).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,19).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,20).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,21).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,22).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,23).toString()).append("\";\"").append(tbLabRanap2.getValueAt(i,24).toString()).append("\"\n");
                                }
                                f = new File("DataDetailPermintaanLaboratoriumPA4.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (Jasper)":
                    
                                StringBuilder iyemcetak = new StringBuilder();
                                int row=tabMode4.getRowCount();
                                for(i=0;i<row;i++){  
                                    tglsampel="";
                                    try {
                                        tglsampel=tabMode4.getValueAt(i,6).toString();
                                    } catch (Exception e) {
                                        tglsampel="";
                                    }
                                    tglhasil="";
                                    try {
                                        tglhasil=tabMode4.getValueAt(i,8).toString();
                                    } catch (Exception e) {
                                        tglhasil="";
                                    }
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,0).toString())).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,1).toString())).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,2).toString())).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,3).toString())).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,4).toString())).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,5).toString())).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tglsampel)).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,7).toString())).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tglhasil)).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,9).toString())).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,10).toString())).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,11).toString())).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,12).toString())).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,13).toString())).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,14).toString())).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,15).toString())).append("\",").
                                                    append("\"temp17\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,16).toString())).append("\",").
                                                    append("\"temp18\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,17).toString())).append("\",").
                                                    append("\"temp19\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,18).toString())).append("\",").
                                                    append("\"temp20\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,19).toString())).append("\",").
                                                    append("\"temp21\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,20).toString())).append("\",").
                                                    append("\"temp22\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,21).toString())).append("\",").
                                                    append("\"temp23\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,22).toString())).append("\",").
                                                    append("\"temp24\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,23).toString())).append("\",").
                                                    append("\"temp25\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,24).toString())).append("\"").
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
                                Valid.MyReportjson("rptLapPermintaanLabPA4.jasper","report","::[ Data Detail Permintaan Laboratorium PA ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }
            }
        }                       
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        WindowAmbilSampel.dispose();
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            WindowAmbilSampel.dispose();
            dispose();
        }else{Valid.pindah(evt,BtnPrint,BtnHapus);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
    if(TabPilihRawat.getSelectedIndex()==0){
        if(TabRawatJalan.getSelectedIndex()==0){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TCari,"No.Permintaan");
                }else{
                    if(Sampel.equals("")||akses.getkode().equals("Admin Utama")){
                        if(Sequel.cariInteger("select count(permintaan_pemeriksaan_labpa.noorder) from permintaan_pemeriksaan_labpa where permintaan_pemeriksaan_labpa.stts_bayar='Sudah' and permintaan_pemeriksaan_labpa.noorder=?",NoPermintaan)>0){
                            JOptionPane.showMessageDialog(null,"Maaf, Tidak boleh dihapus karena sudah ada tindakan yang sudah dibayar.\nSilahkan hubungi kasir...!!!!");
                        }else{
                            Sequel.meghapus("permintaan_labpa","noorder",NoPermintaan);
                            TeksKosong();
                            runBackground(() ->tampil());
                        } 
                    }else{
                        JOptionPane.showMessageDialog(null,"Maaf, Sudah dilakukan pengambilan sampel...!!!!");
                    }  
                }
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            }
        }else if(TabRawatJalan.getSelectedIndex()==1){
            JOptionPane.showMessageDialog(null,"Hanya bisa dilakukan hapus di Data Permintaan..!!!");
            TabRawatJalan.setSelectedIndex(0);
            TCari.requestFocus();
        } 
    }else if(TabPilihRawat.getSelectedIndex()==1){
        if(TabRawatInap.getSelectedIndex()==0){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TCari,"No.Permintaan");
                }else{
                    if(Sampel.equals("")||akses.getkode().equals("Admin Utama")){
                        if(Sequel.cariInteger("select count(permintaan_pemeriksaan_labpa.noorder) from permintaan_pemeriksaan_labpa where permintaan_pemeriksaan_labpa.stts_bayar='Sudah' and permintaan_pemeriksaan_labpa.noorder=?",NoPermintaan)>0){
                            JOptionPane.showMessageDialog(null,"Maaf, Tidak boleh dihapus karena sudah ada tindakan yang sudah dibayar.\nSilahkan hubungi kasir...!!!!");
                        }else{
                            Sequel.meghapus("permintaan_labpa","noorder",NoPermintaan);
                            TeksKosong();
                            runBackground(() ->tampil3());
                        }  
                    }else{
                        JOptionPane.showMessageDialog(null,"Maaf, Sudah dilakukan pengambilan sampel...!!!!");
                    } 
                }
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            }
        }else if(TabRawatInap.getSelectedIndex()==1){
            JOptionPane.showMessageDialog(null,"Hanya bisa dilakukan hapus di Data Permintaan..!!!");
            TabRawatInap.setSelectedIndex(0);
            TCari.requestFocus();
        } 
    }                
}//GEN-LAST:event_BtnHapusActionPerformed

private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari,BtnAll);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

private void tbLabRalanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLabRalanMouseClicked
    if(tabMode.getRowCount()!=0){
        try {
            getData();
        } catch (java.lang.NullPointerException e) {
        }
    }
}//GEN-LAST:event_tbLabRalanMouseClicked

private void tbLabRalanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbLabRalanKeyPressed
   if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbLabRalanKeyPressed

    private void TabRawatJalanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatJalanMouseClicked
        TeksKosong();
        if(TabRawatJalan.getSelectedIndex()==0){
            if(tabMode.getRowCount()==0){
                runBackground(() -> tampil());
            }
        }else if(TabRawatJalan.getSelectedIndex()==1){
            if(tabMode2.getRowCount()==0){
                runBackground(() -> tampil2());
            }
        }
    }//GEN-LAST:event_TabRawatJalanMouseClicked

    private void tbLabRalan2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLabRalan2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbLabRalan2MouseClicked

    private void tbLabRalan2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbLabRalan2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbLabRalan2KeyPressed

    private void BtnHasilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHasilActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(!NoRawat.equals("")){
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{ 
                        if(Sampel.equals("")){
                            JOptionPane.showMessageDialog(rootPane,"Maaf, silahkan ambil sampel terlebih dahulu..!!");
                        }else{
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                            DlgPeriksaLaboratoriumPA dlgro=new DlgPeriksaLaboratoriumPA(null,false);
                            dlgro.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            dlgro.setLocationRelativeTo(internalFrame1);
                            dlgro.emptTeks();
                            dlgro.isCek(); 
                            dlgro.setOrder(NoPermintaan,NoRawat,"Ralan");
                            dlgro.setDokterPerujuk(KodeDokter,DokterPerujuk);
                            TeksKosong();
                            dlgro.setVisible(true);
                            this.setCursor(Cursor.getDefaultCursor());
                        }
                    }
                }else{            
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                } 
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih Data Permintaan...!!!!");
                TabRawatJalan.setSelectedIndex(0);
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(!NoRawat.equals("")){
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{ 
                        if(Sampel.equals("")){
                            JOptionPane.showMessageDialog(rootPane,"Maaf, silahkan ambil sampel terlebih dahulu..!!");
                        }else{
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                            DlgPeriksaLaboratoriumPA dlgro=new DlgPeriksaLaboratoriumPA(null,false);
                            dlgro.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                            dlgro.setLocationRelativeTo(internalFrame1);
                            dlgro.emptTeks();
                            dlgro.isCek(); 
                            dlgro.setOrder(NoPermintaan,NoRawat,"Ranap");
                            dlgro.setDokterPerujuk(KodeDokter,DokterPerujuk);
                            TeksKosong();
                            dlgro.setVisible(true);
                            this.setCursor(Cursor.getDefaultCursor());
                        }
                    }
                }else{            
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                } 
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih Data Permintaan...!!!!");
                TabRawatInap.setSelectedIndex(0);
                TCari.requestFocus();
            }
        }             
    }//GEN-LAST:event_BtnHasilActionPerformed

    private void BtnHasilKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHasilKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnHasilKeyPressed

    private void BtnSampelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSampelActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(!NoRawat.equals("")){
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{ 
                        TanggalPulang.setDate(new Date());
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));        
                        WindowAmbilSampel.setLocationRelativeTo(internalFrame1);
                        WindowAmbilSampel.setVisible(true);
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }else{            
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }   
            }else if(TabRawatJalan.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih Data Permintaan...!!!!");
                TabRawatJalan.setSelectedIndex(0);
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(!NoRawat.equals("")){
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{ 
                        TanggalPulang.setDate(new Date());
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));        
                        WindowAmbilSampel.setLocationRelativeTo(internalFrame1);
                        WindowAmbilSampel.setVisible(true);
                        this.setCursor(Cursor.getDefaultCursor());
                    }
                }else{            
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }   
            }else if(TabRawatInap.getSelectedIndex()==1){
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih Data Permintaan...!!!!");
                TabRawatInap.setSelectedIndex(0);
                TCari.requestFocus();
            }
        }                        
    }//GEN-LAST:event_BtnSampelActionPerformed

    private void BtnSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSampelKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnSampelKeyPressed

    private void BtnCloseIn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseIn4ActionPerformed
        WindowAmbilSampel.dispose();
    }//GEN-LAST:event_BtnCloseIn4ActionPerformed

    private void BtnSimpan4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpan4ActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TanggalPulang,"No.Permintaan");
                }else{
                    if(Sequel.mengedittf("permintaan_labpa","noorder=?","tgl_sampel=?,jam_sampel=?",3,new String[]{
                        Valid.SetTgl(TanggalPulang.getSelectedItem()+""),TanggalPulang.getSelectedItem().toString().substring(11,19),NoPermintaan
                        })==true){
                            WindowAmbilSampel.dispose();
                            pilihan = (String)JOptionPane.showInputDialog(null,"Waktu pengambilan sampel berhasil disimpan, apakah ada yang ingin dicetak..?","Konfirmasi",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Tidak Ada","Barcode No.Permintaan 1","Barcode No.Permintaan 2","Lembar Permintaan Lab","Lembar Permintaan Lab & Barcode No.Permintaan 1","Lembar Permintaan Lab & Barcode No.Permintaan 2"},"Tidak Ada");
                            switch (pilihan) {
                                case "Tidak Ada":
                                    break;
                                case "Barcode No.Permintaan 1":
                                    BtnBarcodePermintaanActionPerformed(evt);
                                    break;
                                case "Barcode No.Permintaan 2":
                                    BtnBarcodePermintaan2ActionPerformed(evt);
                                    break;
                                case "Lembar Permintaan Lab":
                                    BtnCetakHasilLabActionPerformed(evt);
                                    break;
                                case "Lembar Permintaan Lab & Barcode No.Permintaan 1":
                                    BtnBarcodePermintaanActionPerformed(evt);
                                    getData();
                                    getData2();
                                    BtnCetakHasilLabActionPerformed(evt);
                                    break;
                                case "Lembar Permintaan Lab & Barcode No.Permintaan 2":
                                    BtnBarcodePermintaan2ActionPerformed(evt);
                                    getData();
                                    getData2();
                                    BtnCetakHasilLabActionPerformed(evt);
                                    break;
                            }  
                            Sequel.queryu("delete from antrilabpa");
                            Sequel.queryu("insert into antrilabpa values('1')");
                            TeksKosong();
                            tbLabRalan.setValueAt(Valid.SetTgl(TanggalPulang.getSelectedItem()+""),tbLabRalan.getSelectedRow(),5);
                            tbLabRalan.setValueAt(TanggalPulang.getSelectedItem().toString().substring(11,19),tbLabRalan.getSelectedRow(),6);
                    }
                }
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            }  
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TanggalPulang,"No.Permintaan");
                }else{
                    if(Sequel.mengedittf("permintaan_labpa","noorder=?","tgl_sampel=?,jam_sampel=?",3,new String[]{
                        Valid.SetTgl(TanggalPulang.getSelectedItem()+""),TanggalPulang.getSelectedItem().toString().substring(11,19),NoPermintaan
                        })==true){
                            WindowAmbilSampel.dispose();
                            pilihan = (String)JOptionPane.showInputDialog(null,"Waktu pengambilan sampel berhasil disimpan, Apakah ada yang ingin dicetak..?","Konfirmasi",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Tidak Ada","Barcode No.Permintaan 1","Barcode No.Permintaan 2","Lembar Permintaan Lab & Barcode No.Permintaan 1","Lembar Permintaan Lab & Barcode No.Permintaan 2"},"Tidak Ada");
                            switch (pilihan) {
                                case "Tidak Ada":
                                    break;
                                case "Barcode No.Permintaan 1":
                                    BtnBarcodePermintaanActionPerformed(evt);
                                    break;
                                case "Barcode No.Permintaan 2":
                                    BtnBarcodePermintaan2ActionPerformed(evt);
                                    break;
                                case "Lembar Permintaan Lab & Barcode No.Permintaan 1":
                                    BtnBarcodePermintaanActionPerformed(evt);
                                    BtnCetakHasilLabActionPerformed(null);
                                    break;
                                case "Lembar Permintaan Lab & Barcode No.Permintaan 2":
                                    BtnBarcodePermintaan2ActionPerformed(evt);
                                    BtnCetakHasilLabActionPerformed(null);
                                    break;
                            }  
                            TeksKosong();
                            tbLabRanap.setValueAt(Valid.SetTgl(TanggalPulang.getSelectedItem()+""),tbLabRanap.getSelectedRow(),5);
                            tbLabRanap.setValueAt(TanggalPulang.getSelectedItem().toString().substring(11,19),tbLabRanap.getSelectedRow(),6);
                    }
                }
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            }  
        }
            
    }//GEN-LAST:event_BtnSimpan4ActionPerformed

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

    private void TabPilihRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabPilihRawatMouseClicked
        TeksKosong();
        if(TabPilihRawat.getSelectedIndex()==0){
            if(TabRawatJalan.getSelectedIndex()==0){
                if(tabMode.getRowCount()==0){
                    runBackground(() -> tampil());
                }
            }else if(TabRawatJalan.getSelectedIndex()==1){
                if(tabMode2.getRowCount()==0){
                    runBackground(() -> tampil2());
                }
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(TabRawatInap.getSelectedIndex()==0){
                if(tabMode3.getRowCount()==0){
                    runBackground(() -> tampil3());
                }
            }else if(TabRawatInap.getSelectedIndex()==1){
                if(tabMode4.getRowCount()==0){
                    runBackground(() -> tampil4());
                }
            }
        }
    }//GEN-LAST:event_TabPilihRawatMouseClicked

    private void tbLabRanapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLabRanapMouseClicked
        if(tabMode3.getRowCount()!=0){
            try {
                getData2();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbLabRanapMouseClicked

    private void tbLabRanapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbLabRanapKeyPressed
        if(tabMode3.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData2();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbLabRanapKeyPressed

    private void tbLabRanap2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbLabRanap2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbLabRanap2MouseClicked

    private void tbLabRanap2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbLabRanap2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbLabRanap2KeyPressed

    private void TabRawatInapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatInapMouseClicked
        TeksKosong();
        if(TabRawatInap.getSelectedIndex()==0){
            if(tabMode3.getRowCount()==0){
                runBackground(() -> tampil3());
            }
        }else if(TabRawatInap.getSelectedIndex()==1){
            if(tabMode4.getRowCount()==0){
                runBackground(() -> tampil4());
            }
        }
    }//GEN-LAST:event_TabRawatInapMouseClicked

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        aktif=true;
    }//GEN-LAST:event_formWindowActivated

    private void formWindowDeactivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowDeactivated
        aktif=false;
    }//GEN-LAST:event_formWindowDeactivated

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        isMenu();
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void BtnCetakHasilLabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCetakHasilLabActionPerformed
        if(evt!=null&&evt.getSource()==BtnCetakHasilLab){
            pilihan = (String)JOptionPane.showInputDialog(null,"Silahkan pilih cetakan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan","Laporan PDF E-Sign","Laporan PDF Sertisign"},"Laporan");
            if(pilihan==null){
                pilihan="";
            }
        }else{
            pilihan="Laporan";
        }
        if(pilihan.equals("Laporan")){
            if(TabPilihRawat.getSelectedIndex()==0){
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{
                        StringBuilder iyemcetak = new StringBuilder();
                        try {
                            ps2=koneksi.prepareStatement(
                                    "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                                    "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                                    "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                                    "where permintaan_pemeriksaan_labpa.noorder=?");
                            try {
                                ps2.setString(1,NoPermintaan);
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nm_perawatan"))).append("\"").
                                                append("},");
                                }
                            } catch (Exception e) {
                                System.out.println("Notif 2 : "+e);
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

                        Map<String, Object> param = new HashMap<>();
                        param.put("noperiksa",NoPermintaan);
                        norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                        param.put("norm",norm);
                        param.put("pekerjaan",Sequel.cariIsi("select pasien.pekerjaan from pasien where pasien.no_rkm_medis=?",norm));
                        param.put("noktp",Sequel.cariIsi("select pasien.no_ktp from pasien where pasien.no_rkm_medis=?",norm));
                        param.put("namapasien",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                        param.put("jkel",Sequel.cariIsi("select pasien.jk from pasien where pasien.no_rkm_medis=? ",norm));
                        param.put("umur",Sequel.cariIsi("select umur from pasien where no_rkm_medis=?",norm));
                        param.put("lahir",Sequel.cariIsi("select DATE_FORMAT(pasien.tgl_lahir,'%d-%m-%Y') from pasien where pasien.no_rkm_medis=? ",norm));
                        param.put("pengirim",DokterPerujuk);
                        param.put("tanggal",Valid.SetTgl3(Permintaan));
                        param.put("alamat",Sequel.cariIsi("select concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat from pasien inner join kelurahan inner join kecamatan inner join kabupaten on pasien.kd_kel=kelurahan.kd_kel and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kab=kabupaten.kd_kab where no_rkm_medis=? ",norm));
                        kamar="Poli";
                        namakamar=Sequel.cariIsi("select poliklinik.nm_poli from poliklinik inner join reg_periksa on poliklinik.kd_poli=reg_periksa.kd_poli "+
                                "where reg_periksa.no_rawat=?",NoRawat);
                        param.put("kamar",kamar);
                        param.put("namakamar",namakamar);
                        param.put("jam",JamPermintaan);
                        param.put("informasitambahan",InformasiTambahan);
                        param.put("diagnosa",DiagnosaKlinis);
                        param.put("tanggalbahan",tanggalbahan);
                        param.put("diperolehdengan",diperolehdengan);
                        param.put("lokasijaringan",lokasijaringan);
                        param.put("diawetkandengan",diawetkandengan);
                        param.put("pernahdilakukandi",pernahdilakukandi);
                        param.put("tanggalpa",(pernahdilakukandi.equals("")?"":tanggalpa));
                        param.put("diagnosapa",diagnosapa);
                        param.put("nomorpa",nomorpa);
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KodeDokter);
                        param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPerujuk+"\nID "+(finger.equals("")?KodeDokter:finger)+"\n"+Valid.SetTgl3(Permintaan));

                        Valid.MyReportjson("rptPermintaanLabPA.jasper","report","::[ Permintaan Laboratorium Patologi Anatomi ]::",iyemcetak,param);
                        iyemcetak=null;
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{

                        StringBuilder iyemcetak = new StringBuilder();
                        try {
                            ps2=koneksi.prepareStatement(
                                    "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                                    "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                                    "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                                    "where permintaan_pemeriksaan_labpa.noorder=?");
                            try {
                                ps2.setString(1,NoPermintaan);
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nm_perawatan"))).append("\"").
                                                append("},");
                                }
                            } catch (Exception e) {
                                System.out.println("Notif 2 : "+e);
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

                        Map<String, Object> param = new HashMap<>();
                        param.put("noperiksa",NoPermintaan);
                        norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                        param.put("norm",norm);
                        param.put("pekerjaan",Sequel.cariIsi("select pasien.pekerjaan from pasien where pasien.no_rkm_medis=?",norm));
                        param.put("noktp",Sequel.cariIsi("select pasien.no_ktp from pasien where pasien.no_rkm_medis=?",norm));
                        param.put("namapasien",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                        param.put("jkel",Sequel.cariIsi("select pasien.jk from pasien where pasien.no_rkm_medis=? ",norm));
                        param.put("umur",Sequel.cariIsi("select umur from pasien where no_rkm_medis=?",norm));
                        param.put("lahir",Sequel.cariIsi("select DATE_FORMAT(pasien.tgl_lahir,'%d-%m-%Y') from pasien where pasien.no_rkm_medis=? ",norm));
                        param.put("pengirim",DokterPerujuk);
                        param.put("tanggal",Valid.SetTgl3(Permintaan));
                        param.put("alamat",Sequel.cariIsi("select concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat from pasien inner join kelurahan inner join kecamatan inner join kabupaten on pasien.kd_kel=kelurahan.kd_kel and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kab=kabupaten.kd_kab where no_rkm_medis=? ",norm));
                        kamar=Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc,kamar_inap.jam_masuk desc limit 1",NoRawat);
                        namakamar=kamar+", "+Sequel.cariIsi("select bangsal.nm_bangsal from bangsal inner join kamar on bangsal.kd_bangsal=kamar.kd_bangsal "+
                                " where kamar.kd_kamar=? ",kamar);
                        kamar="Kamar";
                        param.put("kamar",kamar);
                        param.put("informasitambahan",InformasiTambahan);
                        param.put("diagnosa",DiagnosaKlinis);
                        param.put("tanggalbahan",tanggalbahan);
                        param.put("diperolehdengan",diperolehdengan);
                        param.put("lokasijaringan",lokasijaringan);
                        param.put("diawetkandengan",diawetkandengan);
                        param.put("pernahdilakukandi",pernahdilakukandi);
                        param.put("tanggalpa",(pernahdilakukandi.equals("")?"":tanggalpa));
                        param.put("diagnosapa",diagnosapa);
                        param.put("nomorpa",nomorpa);
                        param.put("namakamar",namakamar);
                        param.put("jam",JamPermintaan);
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KodeDokter);
                        param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPerujuk+"\nID "+(finger.equals("")?KodeDokter:finger)+"\n"+Valid.SetTgl3(Permintaan));

                        Valid.MyReportjson("rptPermintaanLabPA.jasper","report","::[ Permintaan Laboratorium Patologi Anatomi ]::",iyemcetak,param);
                        iyemcetak=null;
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }
        }else if(pilihan.equals("Laporan PDF E-Sign")){
            if(TabPilihRawat.getSelectedIndex()==0){
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            WindowPhrase.setAlwaysOnTop(true);
                            WindowPhrase.setLocationRelativeTo(internalFrame1);
                            WindowPhrase.setVisible(true);
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            WindowPhrase.setAlwaysOnTop(true);
                            WindowPhrase.setLocationRelativeTo(internalFrame1);
                            WindowPhrase.setVisible(true);
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }
        }else if(pilihan.equals("Laporan PDF Sertisign")){
            if(TabPilihRawat.getSelectedIndex()==0){
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                ps2=koneksi.prepareStatement(
                                        "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                                        "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                                        "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                                        "where permintaan_pemeriksaan_labpa.noorder=?");
                                try {
                                    ps2.setString(1,NoPermintaan);
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nm_perawatan"))).append("\"").
                                                    append("},");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 2 : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("noperiksa",NoPermintaan);
                            norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                            param.put("norm",norm);
                            param.put("namapasien",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("jkel",Sequel.cariIsi("select pasien.jk from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("umur",Sequel.cariIsi("select umur from pasien where no_rkm_medis=?",norm));
                            param.put("pengirim",DokterPerujuk);
                            param.put("tanggal",Valid.SetTgl3(Permintaan));
                            param.put("alamat",Sequel.cariIsi("select concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat from pasien inner join kelurahan inner join kecamatan inner join kabupaten on pasien.kd_kel=kelurahan.kd_kel and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kab=kabupaten.kd_kab where no_rkm_medis=? ",norm));
                            kamar="Poli";
                            namakamar=Sequel.cariIsi("select poliklinik.nm_poli from poliklinik inner join reg_periksa on poliklinik.kd_poli=reg_periksa.kd_poli "+
                                    "where reg_periksa.no_rawat=?",NoRawat);
                            param.put("kamar",kamar);
                            param.put("namakamar",namakamar);
                            param.put("jam",JamPermintaan);
                            param.put("informasitambahan",InformasiTambahan);
                            param.put("diagnosa",DiagnosaKlinis);
                            param.put("tanggalbahan",tanggalbahan);
                            param.put("diperolehdengan",diperolehdengan);
                            param.put("lokasijaringan",lokasijaringan);
                            param.put("diawetkandengan",diawetkandengan);
                            param.put("pernahdilakukandi",pernahdilakukandi);
                            param.put("tanggalpa",(pernahdilakukandi.equals("")?"":tanggalpa));
                            param.put("diagnosapa",diagnosapa);
                            param.put("nomorpa",nomorpa);
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            param.put("finger","#1A");

                            if(Valid.MyReportjsonPDF2("rptPermintaanLabPATTE.jasper","report","::[ Permintaan Laboratorium Patologi Anatomi ]::",iyemcetak,param)){
                                File f = new File("./report/rptPermintaanLabPATTE.pdf");
                                try {
                                    HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                                    post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                                    post.addHeader("Accept","application/json");
                                    MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                        .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                        .addTextBody("signer",Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?", akses.getkode()))
                                        .addTextBody("keyword","#1A")
                                        .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPerujuk+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(Permintaan))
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
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){

                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                ps2=koneksi.prepareStatement(
                                        "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                                        "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                                        "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                                        "where permintaan_pemeriksaan_labpa.noorder=?");
                                try {
                                    ps2.setString(1,NoPermintaan);
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nm_perawatan"))).append("\"").
                                                    append("},");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 2 : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("noperiksa",NoPermintaan);
                            norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                            param.put("norm",norm);
                            param.put("namapasien",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("jkel",Sequel.cariIsi("select pasien.jk from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("umur",Sequel.cariIsi("select umur from pasien where no_rkm_medis=?",norm));
                            param.put("pengirim",DokterPerujuk);
                            param.put("tanggal",Valid.SetTgl3(Permintaan));
                            param.put("alamat",Sequel.cariIsi("select concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat from pasien inner join kelurahan inner join kecamatan inner join kabupaten on pasien.kd_kel=kelurahan.kd_kel and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kab=kabupaten.kd_kab where no_rkm_medis=? ",norm));
                            kamar=Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc,kamar_inap.jam_masuk desc limit 1",NoRawat);
                            namakamar=kamar+", "+Sequel.cariIsi("select bangsal.nm_bangsal from bangsal inner join kamar on bangsal.kd_bangsal=kamar.kd_bangsal "+
                                    " where kamar.kd_kamar=? ",kamar);
                            kamar="Kamar";
                            param.put("kamar",kamar);
                            param.put("informasitambahan",InformasiTambahan);
                            param.put("diagnosa",DiagnosaKlinis);
                            param.put("tanggalbahan",tanggalbahan);
                            param.put("diperolehdengan",diperolehdengan);
                            param.put("lokasijaringan",lokasijaringan);
                            param.put("diawetkandengan",diawetkandengan);
                            param.put("pernahdilakukandi",pernahdilakukandi);
                            param.put("tanggalpa",(pernahdilakukandi.equals("")?"":tanggalpa));
                            param.put("diagnosapa",diagnosapa);
                            param.put("nomorpa",nomorpa);
                            param.put("namakamar",namakamar);
                            param.put("jam",JamPermintaan);
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            param.put("finger","#1A");

                            if(Valid.MyReportjsonPDF2("rptPermintaanLabPATTE.jasper","report","::[ Permintaan Laboratorium Patologi Anatomi ]::",iyemcetak,param)){
                                File f = new File("./report/rptPermintaanLabPATTE.pdf");
                                try {
                                    HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                                    post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                                    post.addHeader("Accept","application/json");
                                    MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                        .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                        .addTextBody("signer",Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?", akses.getkode()))
                                        .addTextBody("keyword","#1A")
                                        .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+DokterPerujuk+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(Permintaan))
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
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                        }
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }
        }
    }//GEN-LAST:event_BtnCetakHasilLabActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf").toURI());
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
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){
                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                ps2=koneksi.prepareStatement(
                                        "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                                        "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                                        "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                                        "where permintaan_pemeriksaan_labpa.noorder=?");
                                try {
                                    ps2.setString(1,NoPermintaan);
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nm_perawatan"))).append("\"").
                                                    append("},");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 2 : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("noperiksa",NoPermintaan);
                            norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                            param.put("norm",norm);
                            param.put("namapasien",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("jkel",Sequel.cariIsi("select pasien.jk from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("umur",Sequel.cariIsi("select umur from pasien where no_rkm_medis=?",norm));
                            param.put("pengirim",DokterPerujuk);
                            param.put("tanggal",Valid.SetTgl3(Permintaan));
                            param.put("alamat",Sequel.cariIsi("select concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat from pasien inner join kelurahan inner join kecamatan inner join kabupaten on pasien.kd_kel=kelurahan.kd_kel and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kab=kabupaten.kd_kab where no_rkm_medis=? ",norm));
                            kamar="Poli";
                            namakamar=Sequel.cariIsi("select poliklinik.nm_poli from poliklinik inner join reg_periksa on poliklinik.kd_poli=reg_periksa.kd_poli "+
                                    "where reg_periksa.no_rawat=?",NoRawat);
                            param.put("kamar",kamar);
                            param.put("namakamar",namakamar);
                            param.put("jam",JamPermintaan);
                            param.put("informasitambahan",InformasiTambahan);
                            param.put("diagnosa",DiagnosaKlinis);
                            param.put("tanggalbahan",tanggalbahan);
                            param.put("diperolehdengan",diperolehdengan);
                            param.put("lokasijaringan",lokasijaringan);
                            param.put("diawetkandengan",diawetkandengan);
                            param.put("pernahdilakukandi",pernahdilakukandi);
                            param.put("tanggalpa",(pernahdilakukandi.equals("")?"":tanggalpa));
                            param.put("diagnosapa",diagnosapa);
                            param.put("nomorpa",nomorpa);
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            param.put("finger","#");

                            if(Valid.MyReportjsonPDF2("rptPermintaanLabPATTE.jasper","report","::[ Permintaan Laboratorium Patologi Anatomi ]::",iyemcetak,param)){
                                File f = new File("./report/rptPermintaanLabPATTE.pdf");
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
                                             "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+DokterPerujuk+" ID "+KodeDokter+" Tanggal "+Valid.SetTgl3(Permintaan))+"," +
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
                                            try (FileOutputStream fos = new FileOutputStream(new File("DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf"))) {
                                                byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                                fos.write(fileBytes);
                                                WindowPhrase.dispose();
                                                JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                                Desktop.getDesktop().browse(new File("DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf").toURI());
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
                        }
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }else if(TabPilihRawat.getSelectedIndex()==1){
                if(!NoRawat.equals("")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if(NoPermintaan.trim().equals("")){
                        Valid.textKosong(TCari,"No.Permintaan");
                    }else{
                        if(akses.getkode().equals(KodeDokter)){

                            StringBuilder iyemcetak = new StringBuilder();
                            try {
                                ps2=koneksi.prepareStatement(
                                        "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                                        "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                                        "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                                        "where permintaan_pemeriksaan_labpa.noorder=?");
                                try {
                                    ps2.setString(1,NoPermintaan);
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nm_perawatan"))).append("\"").
                                                    append("},");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif 2 : "+e);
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

                            Map<String, Object> param = new HashMap<>();
                            param.put("noperiksa",NoPermintaan);
                            norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                            param.put("norm",norm);
                            param.put("namapasien",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("jkel",Sequel.cariIsi("select pasien.jk from pasien where pasien.no_rkm_medis=? ",norm));
                            param.put("umur",Sequel.cariIsi("select umur from pasien where no_rkm_medis=?",norm));
                            param.put("pengirim",DokterPerujuk);
                            param.put("tanggal",Valid.SetTgl3(Permintaan));
                            param.put("alamat",Sequel.cariIsi("select concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat from pasien inner join kelurahan inner join kecamatan inner join kabupaten on pasien.kd_kel=kelurahan.kd_kel and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kab=kabupaten.kd_kab where no_rkm_medis=? ",norm));
                            kamar=Sequel.cariIsi("select ifnull(kamar_inap.kd_kamar,'') from kamar_inap where kamar_inap.no_rawat=? order by kamar_inap.tgl_masuk desc,kamar_inap.jam_masuk desc limit 1",NoRawat);
                            namakamar=kamar+", "+Sequel.cariIsi("select bangsal.nm_bangsal from bangsal inner join kamar on bangsal.kd_bangsal=kamar.kd_bangsal "+
                                    " where kamar.kd_kamar=? ",kamar);
                            kamar="Kamar";
                            param.put("kamar",kamar);
                            param.put("informasitambahan",InformasiTambahan);
                            param.put("diagnosa",DiagnosaKlinis);
                            param.put("tanggalbahan",tanggalbahan);
                            param.put("diperolehdengan",diperolehdengan);
                            param.put("lokasijaringan",lokasijaringan);
                            param.put("diawetkandengan",diawetkandengan);
                            param.put("pernahdilakukandi",pernahdilakukandi);
                            param.put("tanggalpa",(pernahdilakukandi.equals("")?"":tanggalpa));
                            param.put("diagnosapa",diagnosapa);
                            param.put("nomorpa",nomorpa);
                            param.put("namakamar",namakamar);
                            param.put("jam",JamPermintaan);
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            param.put("finger","#");

                            if(Valid.MyReportjsonPDF2("rptPermintaanLabPATTE.jasper","report","::[ Permintaan Laboratorium Patologi Anatomi ]::",iyemcetak,param)){
                                File f = new File("./report/rptPermintaanLabPATTE.pdf");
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
                                             "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+DokterPerujuk+" ID "+KodeDokter+" Tanggal "+Valid.SetTgl3(Permintaan))+"," +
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
                                            try (FileOutputStream fos = new FileOutputStream(new File("DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf"))) {
                                                byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                                fos.write(fileBytes);
                                                WindowPhrase.dispose();
                                                JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                                Desktop.getDesktop().browse(new File("DlgCariPermintaanLabPA"+NoPermintaan.replaceAll("/","")+".pdf").toURI());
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
                        }
                    }
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                    TCari.requestFocus();
                }
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void BtnBarcodePermintaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBarcodePermintaanActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TCari,"No.Permintaan");
                }else{ 
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    Map<String, Object> param = new HashMap<>();
                    norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                    param.put("nama",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                    param.put("alamat",Sequel.cariIsi("select date_format(tgl_lahir,'%d/%m/%Y') from pasien where no_rkm_medis=?",norm));
                    param.put("norm",norm);
                    param.put("parameter","%"+TCari.getText().trim()+"%");     
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());   
                    Valid.MyReportqry("rptBarcodePermintaanLab.jasper","report","::[ Barcode No.Permintaan Lab ]::",
                            "select noorder from permintaan_labpa where no_rawat='"+NoRawat+"'",param); 
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                } 
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            } 
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TCari,"No.Permintaan");
                }else{ 
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    Map<String, Object> param = new HashMap<>();
                    norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                    param.put("nama",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                    param.put("alamat",Sequel.cariIsi("select date_format(tgl_lahir,'%d/%m/%Y') from pasien where no_rkm_medis=?",norm));
                    param.put("norm",norm);
                    param.put("parameter","%"+TCari.getText().trim()+"%");     
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());   
                    Valid.MyReportqry("rptBarcodePermintaanLab.jasper","report","::[ Barcode No.Permintaan Lab ]::",
                            "select noorder from permintaan_labpa where no_rawat='"+NoRawat+"'",param); 
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                } 
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            } 
        }
    }//GEN-LAST:event_BtnBarcodePermintaanActionPerformed

    private void BtnBarcodePermintaan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBarcodePermintaan2ActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TCari,"No.Permintaan");
                }else{ 
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    Map<String, Object> param = new HashMap<>();
                    norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                    param.put("nama",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                    param.put("alamat",Sequel.cariIsi("select date_format(tgl_lahir,'%d/%m/%Y') from pasien where no_rkm_medis=?",norm));
                    param.put("norm",norm);
                    param.put("parameter","%"+TCari.getText().trim()+"%");     
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());   
                    Valid.MyReportqry("rptBarcodePermintaanLab2.jasper","report","::[ Barcode No.Permintaan Lab ]::",
                            "select noorder from permintaan_labpa where no_rawat='"+NoRawat+"'",param); 
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                } 
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            } 
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")){
                    Valid.textKosong(TCari,"No.Permintaan");
                }else{ 
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    Map<String, Object> param = new HashMap<>();
                    norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                    param.put("nama",Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                    param.put("alamat",Sequel.cariIsi("select date_format(tgl_lahir,'%d/%m/%Y') from pasien where no_rkm_medis=?",norm));
                    param.put("norm",norm);
                    param.put("parameter","%"+TCari.getText().trim()+"%");     
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());   
                    Valid.MyReportqry("rptBarcodePermintaanLab2.jasper","report","::[ Barcode No.Permintaan Lab ]::",
                            "select noorder from permintaan_labpa where no_rawat='"+NoRawat+"'",param); 
                    TeksKosong();
                    this.setCursor(Cursor.getDefaultCursor());
                } 
            }else{            
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data permintaan...!!!!");
                TCari.requestFocus();
            } 
        }    
    }//GEN-LAST:event_BtnBarcodePermintaan2ActionPerformed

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

    private void BtnRiwayatPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRiwayatPasienActionPerformed
        if(TabPilihRawat.getSelectedIndex()==0){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")||DiagnosaKlinis.trim().equals("")){
                    Valid.textKosong(TCari,"No.Rawat");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if (riwayat == null || !riwayat.isDisplayable()) {
                        riwayat=new RMRiwayatPerawatan(null,false);
                        riwayat.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        riwayat.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                riwayat=null;
                            }
                        });

                        riwayat.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        riwayat.setLocationRelativeTo(internalFrame1);
                    }
                    if (!riwayat.isVisible()) {
                        norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                        riwayat.setNoRm(norm, Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                    }

                    if (riwayat.isVisible()) {
                        riwayat.toFront();
                    }else{
                        riwayat.setVisible(true);
                    }
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
                TCari.requestFocus();
            }
        }else if(TabPilihRawat.getSelectedIndex()==1){
            if(!NoRawat.equals("")){
                if(NoPermintaan.trim().equals("")||DiagnosaKlinis.trim().equals("")){
                    Valid.textKosong(TCari,"No.Rawat");
                }else{
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    if (riwayat == null || !riwayat.isDisplayable()) {
                        riwayat=new RMRiwayatPerawatan(null,false);
                        riwayat.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        riwayat.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                riwayat=null;
                            }
                        });

                        riwayat.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                        riwayat.setLocationRelativeTo(internalFrame1);
                    }
                    if (!riwayat.isVisible()) {
                        norm=Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=? ",NoRawat);
                        riwayat.setNoRm(norm, Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=? ",norm));
                    }

                    if (riwayat.isVisible()) {
                        riwayat.toFront();
                    }else{
                        riwayat.setVisible(true);
                    }
                    this.setCursor(Cursor.getDefaultCursor());
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data...!!!!");
                TCari.requestFocus();
            }
        }
    }//GEN-LAST:event_BtnRiwayatPasienActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgCariPermintaanLabPA dialog = new DlgCariPermintaanLabPA(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBarcodePermintaan;
    private widget.Button BtnBarcodePermintaan2;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnCetakHasilLab;
    private widget.Button BtnCloseIn4;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnHapus;
    private widget.Button BtnHasil;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnRiwayatPasien;
    private widget.Button BtnSampel;
    private widget.Button BtnSeek3;
    private widget.Button BtnSeek4;
    private widget.Button BtnSeek5;
    private widget.Button BtnSeek6;
    private widget.Button BtnSimpan4;
    private widget.Button BtnSimpanTandaTangan;
    private widget.CekBox ChkAccor;
    private widget.TextBox CrDokter;
    private widget.TextBox CrDokter2;
    private widget.TextBox CrPoli;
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
    private widget.Tanggal TanggalPulang;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.TextBox URLSertisign;
    private javax.swing.JDialog WindowAmbilSampel;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.ComboBox cmbStatus;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel26;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private javax.swing.JPanel jPanel2;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane4;
    private widget.Table tbLabRalan;
    private widget.Table tbLabRalan2;
    private widget.Table tbLabRanap;
    private widget.Table tbLabRanap2;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try {
            semua=CrDokter.getText().trim().equals("")&&CrPoli.getText().trim().equals("")&&TCari.getText().trim().equals("");
            ps=koneksi.prepareStatement(
                    "select permintaan_labpa.noorder,permintaan_labpa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,permintaan_labpa.tgl_permintaan,"+
                    "if(permintaan_labpa.jam_permintaan='00:00:00','',permintaan_labpa.jam_permintaan) as jam_permintaan,reg_periksa.kd_pj,penjab.png_jawab,"+
                    "if(permintaan_labpa.tgl_sampel='0000-00-00','',permintaan_labpa.tgl_sampel) as tgl_sampel,if(permintaan_labpa.jam_sampel='00:00:00','',permintaan_labpa.jam_sampel) as jam_sampel,"+
                    "if(permintaan_labpa.tgl_hasil='0000-00-00','',permintaan_labpa.tgl_hasil) as tgl_hasil,if(permintaan_labpa.jam_hasil='00:00:00','',permintaan_labpa.jam_hasil) as jam_hasil,"+
                    "permintaan_labpa.dokter_perujuk,dokter.nm_dokter,poliklinik.nm_poli,permintaan_labpa.informasi_tambahan,permintaan_labpa.diagnosa_klinis, "+
                    "permintaan_labpa.pengambilan_bahan,permintaan_labpa.diperoleh_dengan,permintaan_labpa.lokasi_jaringan,permintaan_labpa.diawetkan_dengan,permintaan_labpa.pernah_dilakukan_di,"+
                    "if(permintaan_labpa.tanggal_pa_sebelumnya='0000-00-00','',permintaan_labpa.tanggal_pa_sebelumnya) as tanggal_pa_sebelumnya,permintaan_labpa.nomor_pa_sebelumnya,permintaan_labpa.diagnosa_pa_sebelumnya "+
                    "from permintaan_labpa inner join reg_periksa on permintaan_labpa.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on permintaan_labpa.dokter_perujuk=dokter.kd_dokter "+
                    "inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli "+
                    "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                    "where permintaan_labpa.status='ralan' and permintaan_labpa.tgl_permintaan between ? and ? "+
                    (semua?"":"and dokter.nm_dokter like ? and poliklinik.nm_poli like ? and "+
                    "(permintaan_labpa.noorder like ? or permintaan_labpa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                    "pasien.nm_pasien like ? or permintaan_labpa.diagnosa_klinis like ? or penjab.png_jawab like ?)")+
                    "order by permintaan_labpa.tgl_permintaan,permintaan_labpa.jam_permintaan desc");
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter.getText().trim()+"%");
                    ps.setString(4,"%"+CrPoli.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,"%"+TCari.getText()+"%");
                }   
                    
                rs=ps.executeQuery();
                while(rs.next()){
                    itempermintaan="";
                    ps2=koneksi.prepareStatement(
                            "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                            "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                            "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                            "where permintaan_pemeriksaan_labpa.noorder=?");
                    try {
                        ps2.setString(1,rs.getString("noorder"));
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            itempermintaan=rs2.getString("nm_perawatan")+", "+itempermintaan;
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    itempermintaan=itempermintaan.substring(0,itempermintaan.length()-2);
                    tabMode.addRow(new Object[]{
                        rs.getString("noorder"),rs.getString("no_rawat"),rs.getString("no_rkm_medis")+" "+
                        rs.getString("nm_pasien"),rs.getString("tgl_permintaan"),rs.getString("jam_permintaan"),
                        rs.getString("tgl_sampel"),rs.getString("jam_sampel"),rs.getString("tgl_hasil"),
                        rs.getString("jam_hasil"),rs.getString("dokter_perujuk"),rs.getString("nm_dokter"),
                        rs.getString("nm_poli"),rs.getString("informasi_tambahan"),rs.getString("diagnosa_klinis"),
                        rs.getString("kd_pj"),rs.getString("png_jawab"),rs.getString("pengambilan_bahan"),
                        rs.getString("diperoleh_dengan"),rs.getString("lokasi_jaringan"),rs.getString("diawetkan_dengan"),
                        rs.getString("pernah_dilakukan_di"),rs.getString("tanggal_pa_sebelumnya"),rs.getString("nomor_pa_sebelumnya"),
                        rs.getString("diagnosa_pa_sebelumnya"),itempermintaan
                    });
                }
                rs.last();
                LCount.setText(""+rs.getRow());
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
    
    private void tampil2() {
        Valid.tabelKosong(tabMode2);  
        try {
            semua=CrDokter.getText().trim().equals("")&&CrPoli.getText().trim().equals("")&&TCari.getText().trim().equals("");
            ps=koneksi.prepareStatement(
                "select permintaan_labpa.noorder,permintaan_labpa.no_rawat,reg_periksa.no_rkm_medis,reg_periksa.kd_pj,"+
                "pasien.nm_pasien,jns_perawatan_lab.nm_perawatan,permintaan_labpa.tgl_permintaan,penjab.png_jawab,"+
                "if(permintaan_labpa.jam_permintaan='00:00:00','',permintaan_labpa.jam_permintaan) as jam_permintaan,permintaan_labpa.tgl_sampel,"+
                "if(permintaan_labpa.jam_sampel='00:00:00','',permintaan_labpa.jam_sampel) as jam_sampel, permintaan_labpa.tgl_hasil,"+
                "if(permintaan_labpa.jam_hasil='00:00:00','',permintaan_labpa.jam_hasil) as jam_hasil,"+
                "permintaan_labpa.dokter_perujuk,dokter.nm_dokter,poliklinik.nm_poli,permintaan_labpa.informasi_tambahan,"+
                "permintaan_labpa.diagnosa_klinis,permintaan_labpa.pengambilan_bahan,permintaan_labpa.diperoleh_dengan,"+
                "permintaan_labpa.lokasi_jaringan,permintaan_labpa.diawetkan_dengan,permintaan_labpa.pernah_dilakukan_di,"+
                "if(permintaan_labpa.tanggal_pa_sebelumnya='0000-00-00','',permintaan_labpa.tanggal_pa_sebelumnya) as tanggal_pa_sebelumnya,"+
                "permintaan_labpa.nomor_pa_sebelumnya,permintaan_labpa.diagnosa_pa_sebelumnya "+
                "from permintaan_labpa inner join reg_periksa on permintaan_labpa.no_rawat=reg_periksa.no_rawat "+
                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                "inner join permintaan_pemeriksaan_labpa on permintaan_labpa.noorder=permintaan_pemeriksaan_labpa.noorder "+
                "inner join poliklinik on reg_periksa.kd_poli=poliklinik.kd_poli "+
                "inner join jns_perawatan_lab on jns_perawatan_lab.kd_jenis_prw=permintaan_pemeriksaan_labpa.kd_jenis_prw "+
                "inner join dokter on permintaan_labpa.dokter_perujuk=dokter.kd_dokter "+
                "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                "where permintaan_labpa.status='ralan' and permintaan_labpa.tgl_permintaan between ? and ? "+
                (semua?"":"and dokter.nm_dokter like ? and poliklinik.nm_poli like ? and "+
                "(permintaan_labpa.noorder like ? or permintaan_labpa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                "pasien.nm_pasien like ? or jns_perawatan_lab.nm_perawatan like ? or "+
                "permintaan_labpa.diagnosa_klinis like ? or penjab.png_jawab like ?)")+
                "order by permintaan_labpa.tgl_permintaan,permintaan_labpa.jam_permintaan desc");
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter.getText().trim()+"%");
                    ps.setString(4,"%"+CrPoli.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,"%"+TCari.getText()+"%");
                    ps.setString(11,"%"+TCari.getText()+"%");
                }
                
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode2.addRow(new Object[]{
                        rs.getString("noorder"),rs.getString("no_rawat"),rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien"),
                        rs.getString("nm_perawatan"),rs.getString("tgl_permintaan"),rs.getString("jam_permintaan"),Objects.toString(rs.getString("tgl_sampel"),""),
                        rs.getString("jam_sampel"),Objects.toString(rs.getString("tgl_hasil"),""),rs.getString("jam_hasil"),rs.getString("dokter_perujuk"),
                        rs.getString("nm_dokter"),rs.getString("nm_poli"),rs.getString("informasi_tambahan"),
                        rs.getString("diagnosa_klinis"),rs.getString("kd_pj"),rs.getString("png_jawab"),rs.getString("pengambilan_bahan"),
                        rs.getString("diperoleh_dengan"),rs.getString("lokasi_jaringan"),rs.getString("diawetkan_dengan"),
                        rs.getString("pernah_dilakukan_di"),rs.getString("tanggal_pa_sebelumnya"),rs.getString("nomor_pa_sebelumnya"),
                        rs.getString("diagnosa_pa_sebelumnya")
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
            LCount.setText(""+tabMode2.getRowCount());
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }            
    }
    
    
    private void getData() {
        if(tbLabRalan.getSelectedRow()!= -1){
            NoPermintaan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),0).toString();
            NoRawat=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),1).toString();
            Pasien=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),2).toString();
            Permintaan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),3).toString();
            JamPermintaan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),4).toString();
            Sampel=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),5).toString();
            JamSampel=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),6).toString();
            Hasil=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),7).toString();
            JamHasil=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),8).toString();
            KodeDokter=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),9).toString();
            DokterPerujuk=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),10).toString();
            Ruang=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),11).toString();
            InformasiTambahan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),12).toString();
            DiagnosaKlinis=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),13).toString();
            tanggalbahan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),16).toString();
            diperolehdengan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),17).toString();
            lokasijaringan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),18).toString();
            diawetkandengan=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),19).toString();
            pernahdilakukandi=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),20).toString();
            tanggalpa=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),21).toString();
            nomorpa=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),22).toString();
            diagnosapa=tbLabRalan.getValueAt(tbLabRalan.getSelectedRow(),23).toString();
        }
    }
    
    private void getData2() {
        if(tbLabRanap.getSelectedRow()!= -1){
            NoPermintaan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),0).toString();
            NoRawat=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),1).toString();
            Pasien=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),2).toString();
            Permintaan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),3).toString();
            JamPermintaan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),4).toString();
            Sampel=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),5).toString();
            JamSampel=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),6).toString();
            Hasil=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),7).toString();
            JamHasil=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),8).toString();
            KodeDokter=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),9).toString();
            DokterPerujuk=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),10).toString();
            Ruang=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),11).toString();
            InformasiTambahan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),12).toString();
            DiagnosaKlinis=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),13).toString();
            tanggalbahan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),16).toString();
            diperolehdengan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),17).toString();
            lokasijaringan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),18).toString();
            diawetkandengan=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),19).toString();
            pernahdilakukandi=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),20).toString();
            tanggalpa=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),21).toString();
            nomorpa=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),22).toString();
            diagnosapa=tbLabRanap.getValueAt(tbLabRanap.getSelectedRow(),23).toString();
        }
    }
    
    private void TeksKosong() {
        NoPermintaan="";
        NoRawat="";
        Pasien="";
        Permintaan="";
        JamPermintaan="";
        Sampel="";
        JamSampel="";
        Hasil="";
        JamHasil="";
        KodeDokter="";
        DokterPerujuk="";
        Ruang="";
    }
    
    public void isCek(){
        BtnCetakHasilLab.setEnabled(akses.getpermintaan_lab());
        BtnHasil.setEnabled(akses.getpemeriksaan_lab_pa());
        BtnSampel.setEnabled(akses.getpemeriksaan_lab_pa());
        BtnHapus.setEnabled(akses.getpermintaan_lab());
        BtnPrint.setEnabled(akses.getpermintaan_lab());
        BtnRiwayatPasien.setEnabled(akses.getresume_pasien());
    }
    
    public void setPasien(String pasien){
        TCari.setText(pasien);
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
            runBackground(() ->tampil());
        }else if(TabRawatJalan.getSelectedIndex()==1){
            runBackground(() ->tampil2());
        }
    }
    
    private void pilihRanap(){
        if(TabRawatInap.getSelectedIndex()==0){
            runBackground(() ->tampil3());
        }else if(TabRawatInap.getSelectedIndex()==1){
            runBackground(() ->tampil4());
        }
    }
    
    private void tampil3() {
        Valid.tabelKosong(tabMode3);
        try {
            semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
            if(cmbStatus.getSelectedIndex()==0){
                ps=koneksi.prepareStatement(
                    "select permintaan_labpa.noorder,permintaan_labpa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,permintaan_labpa.tgl_permintaan,"+
                    "if(permintaan_labpa.jam_permintaan='00:00:00','',permintaan_labpa.jam_permintaan) as jam_permintaan,reg_periksa.kd_pj,penjab.png_jawab,"+
                    "if(permintaan_labpa.tgl_sampel='0000-00-00','',permintaan_labpa.tgl_sampel) as tgl_sampel,if(permintaan_labpa.jam_sampel='00:00:00','',permintaan_labpa.jam_sampel) as jam_sampel,"+
                    "if(permintaan_labpa.tgl_hasil='0000-00-00','',permintaan_labpa.tgl_hasil) as tgl_hasil,if(permintaan_labpa.jam_hasil='00:00:00','',permintaan_labpa.jam_hasil) as jam_hasil,"+
                    "permintaan_labpa.dokter_perujuk,dokter.nm_dokter,concat(ifnull(ki_last.kd_kamar,''),' ',ifnull(bangsal.nm_bangsal,'Ranap Gabung')) as nm_bangsal,permintaan_labpa.informasi_tambahan,permintaan_labpa.diagnosa_klinis,"+
                    "permintaan_labpa.pengambilan_bahan,permintaan_labpa.diperoleh_dengan,permintaan_labpa.lokasi_jaringan,permintaan_labpa.diawetkan_dengan,permintaan_labpa.pernah_dilakukan_di,"+
                    "if(permintaan_labpa.tanggal_pa_sebelumnya='0000-00-00','',permintaan_labpa.tanggal_pa_sebelumnya) as tanggal_pa_sebelumnya,permintaan_labpa.nomor_pa_sebelumnya,permintaan_labpa.diagnosa_pa_sebelumnya "+
                    "from permintaan_labpa inner join reg_periksa on permintaan_labpa.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on permintaan_labpa.dokter_perujuk=dokter.kd_dokter "+
                    "left join (select kamar_inap.no_rawat,kamar_inap.kd_kamar from kamar_inap "+
                    "inner join (select no_rawat,max(concat(tgl_masuk,' ',jam_masuk)) as max_masuk from kamar_inap group by no_rawat) latest "+
                    "on kamar_inap.no_rawat=latest.no_rawat and concat(kamar_inap.tgl_masuk,' ',kamar_inap.jam_masuk)=latest.max_masuk) ki_last "+
                    "on reg_periksa.no_rawat=ki_last.no_rawat "+
                    "left join kamar on ki_last.kd_kamar=kamar.kd_kamar "+
                    "left join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                    "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                    "where permintaan_labpa.status='ranap' and permintaan_labpa.tgl_permintaan between ? and ? "+
                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                    "(permintaan_labpa.noorder like ? or permintaan_labpa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                    "pasien.nm_pasien like ? or permintaan_labpa.diagnosa_klinis like ? or penjab.png_jawab like ? )")+
                    "group by permintaan_labpa.noorder order by permintaan_labpa.tgl_permintaan desc,permintaan_labpa.jam_permintaan desc"
                );
            }else{
                ps=koneksi.prepareStatement(
                    "select permintaan_labpa.noorder,permintaan_labpa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,permintaan_labpa.tgl_permintaan,"+
                    "if(permintaan_labpa.jam_permintaan='00:00:00','',permintaan_labpa.jam_permintaan) as jam_permintaan,reg_periksa.kd_pj,penjab.png_jawab,"+
                    "if(permintaan_labpa.tgl_sampel='0000-00-00','',permintaan_labpa.tgl_sampel) as tgl_sampel,if(permintaan_labpa.jam_sampel='00:00:00','',permintaan_labpa.jam_sampel) as jam_sampel,"+
                    "if(permintaan_labpa.tgl_hasil='0000-00-00','',permintaan_labpa.tgl_hasil) as tgl_hasil,if(permintaan_labpa.jam_hasil='00:00:00','',permintaan_labpa.jam_hasil) as jam_hasil,"+
                    "permintaan_labpa.dokter_perujuk,dokter.nm_dokter,concat(ifnull(ki_last.kd_kamar,''),' ',ifnull(bangsal.nm_bangsal,'Ranap Gabung')) as nm_bangsal,permintaan_labpa.informasi_tambahan,permintaan_labpa.diagnosa_klinis,"+
                    "permintaan_labpa.pengambilan_bahan,permintaan_labpa.diperoleh_dengan,permintaan_labpa.lokasi_jaringan,permintaan_labpa.diawetkan_dengan,permintaan_labpa.pernah_dilakukan_di,"+
                    "if(permintaan_labpa.tanggal_pa_sebelumnya='0000-00-00','',permintaan_labpa.tanggal_pa_sebelumnya) as tanggal_pa_sebelumnya,permintaan_labpa.nomor_pa_sebelumnya,permintaan_labpa.diagnosa_pa_sebelumnya "+
                    "from permintaan_labpa inner join reg_periksa on permintaan_labpa.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on permintaan_labpa.dokter_perujuk=dokter.kd_dokter "+
                    "left join (select kamar_inap.no_rawat,kamar_inap.kd_kamar from kamar_inap "+
                    "inner join (select no_rawat,max(concat(tgl_masuk,' ',jam_masuk)) as max_masuk from kamar_inap where stts_pulang='-' group by no_rawat) latest "+
                    "on kamar_inap.no_rawat=latest.no_rawat and concat(kamar_inap.tgl_masuk,' ',kamar_inap.jam_masuk)=latest.max_masuk "+
                    "where kamar_inap.stts_pulang='-') ki_last "+
                    "on reg_periksa.no_rawat=ki_last.no_rawat "+
                    "left join kamar on ki_last.kd_kamar=kamar.kd_kamar "+
                    "left join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                    "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                    "where permintaan_labpa.status='ranap' and permintaan_labpa.tgl_permintaan between ? and ? "+
                    (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                    "(permintaan_labpa.noorder like ? or permintaan_labpa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                    "pasien.nm_pasien like ? or permintaan_labpa.diagnosa_klinis like ? or penjab.png_jawab like ? )")+
                    "group by permintaan_labpa.noorder order by permintaan_labpa.tgl_permintaan desc,permintaan_labpa.jam_permintaan desc"
                );
            }
                
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,"%"+TCari.getText()+"%");
                }
                    
                rs=ps.executeQuery();
                while(rs.next()){
                    itempermintaan="";
                    ps2=koneksi.prepareStatement(
                            "select permintaan_pemeriksaan_labpa.kd_jenis_prw,jns_perawatan_lab.nm_perawatan "+
                            "from permintaan_pemeriksaan_labpa inner join jns_perawatan_lab on "+
                            "permintaan_pemeriksaan_labpa.kd_jenis_prw=jns_perawatan_lab.kd_jenis_prw "+
                            "where permintaan_pemeriksaan_labpa.noorder=?");
                    try {
                        ps2.setString(1,rs.getString("noorder"));
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            itempermintaan=rs2.getString("nm_perawatan")+", "+itempermintaan;
                        }
                    } catch (Exception e) {
                        System.out.println("Notif 2 : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    itempermintaan=itempermintaan.substring(0,itempermintaan.length()-2);
                    tabMode3.addRow(new Object[]{
                        rs.getString("noorder"),rs.getString("no_rawat"),rs.getString("no_rkm_medis")+" "+
                        rs.getString("nm_pasien"),rs.getString("tgl_permintaan"),rs.getString("jam_permintaan"),
                        rs.getString("tgl_sampel"),rs.getString("jam_sampel"),rs.getString("tgl_hasil"),
                        rs.getString("jam_hasil"),rs.getString("dokter_perujuk"),rs.getString("nm_dokter"),
                        rs.getString("nm_bangsal"),rs.getString("informasi_tambahan"),rs.getString("diagnosa_klinis"),
                        rs.getString("kd_pj"),rs.getString("png_jawab"),rs.getString("pengambilan_bahan"),
                        rs.getString("diperoleh_dengan"),rs.getString("lokasi_jaringan"),rs.getString("diawetkan_dengan"),
                        rs.getString("pernah_dilakukan_di"),rs.getString("tanggal_pa_sebelumnya"),rs.getString("nomor_pa_sebelumnya"),
                        rs.getString("diagnosa_pa_sebelumnya"),itempermintaan
                    });
                }
                rs.last();
                LCount.setText(""+rs.getRow());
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
 
    private void tampil4() {
        Valid.tabelKosong(tabMode4);  
        try {
            semua=CrDokter2.getText().trim().equals("")&&Kamar.getText().trim().equals("")&&TCari.getText().trim().equals("");
            if(cmbStatus.getSelectedIndex()==0){
                ps=koneksi.prepareStatement(
                        "select distinct permintaan_labpa.noorder,permintaan_labpa.no_rawat,reg_periksa.no_rkm_medis,reg_periksa.kd_pj,"+
                        "pasien.nm_pasien,jns_perawatan_lab.nm_perawatan,permintaan_labpa.tgl_permintaan,penjab.png_jawab,"+
                        "if(permintaan_labpa.jam_permintaan='00:00:00','',permintaan_labpa.jam_permintaan) as jam_permintaan,permintaan_labpa.tgl_sampel,"+
                        "if(permintaan_labpa.jam_sampel='00:00:00','',permintaan_labpa.jam_sampel) as jam_sampel,permintaan_labpa.tgl_hasil,"+
                        "if(permintaan_labpa.jam_hasil='00:00:00','',permintaan_labpa.jam_hasil) as jam_hasil,"+
                        "permintaan_labpa.dokter_perujuk,dokter.nm_dokter,concat(ifnull(ki_last.kd_kamar,''),' ',ifnull(bangsal.nm_bangsal,'Ranap Gabung')) as nm_bangsal,"+
                        "permintaan_labpa.informasi_tambahan,permintaan_labpa.diagnosa_klinis,permintaan_labpa.pengambilan_bahan,"+
                        "permintaan_labpa.diperoleh_dengan,permintaan_labpa.lokasi_jaringan,permintaan_labpa.diawetkan_dengan,"+
                        "permintaan_labpa.pernah_dilakukan_di,if(permintaan_labpa.tanggal_pa_sebelumnya='0000-00-00','',permintaan_labpa.tanggal_pa_sebelumnya) as tanggal_pa_sebelumnya,"+
                        "permintaan_labpa.nomor_pa_sebelumnya,permintaan_labpa.diagnosa_pa_sebelumnya "+
                        "from permintaan_labpa inner join reg_periksa on permintaan_labpa.no_rawat=reg_periksa.no_rawat "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join permintaan_pemeriksaan_labpa on permintaan_labpa.noorder=permintaan_pemeriksaan_labpa.noorder "+
                        "left join (select kamar_inap.no_rawat,kamar_inap.kd_kamar from kamar_inap "+
                        "inner join (select no_rawat,max(concat(tgl_masuk,' ',jam_masuk)) as max_masuk from kamar_inap group by no_rawat) latest "+
                        "on kamar_inap.no_rawat=latest.no_rawat and concat(kamar_inap.tgl_masuk,' ',kamar_inap.jam_masuk)=latest.max_masuk) ki_last "+
                        "on reg_periksa.no_rawat=ki_last.no_rawat "+
                        "left join kamar on ki_last.kd_kamar=kamar.kd_kamar "+
                        "left join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        "inner join jns_perawatan_lab on jns_perawatan_lab.kd_jenis_prw=permintaan_pemeriksaan_labpa.kd_jenis_prw "+
                        "inner join dokter on permintaan_labpa.dokter_perujuk=dokter.kd_dokter "+
                        "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        "where permintaan_labpa.status='ranap' and permintaan_labpa.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_labpa.noorder like ? or permintaan_labpa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                        "pasien.nm_pasien like ? or jns_perawatan_lab.nm_perawatan like ? or "+
                        "permintaan_labpa.diagnosa_klinis like ? or penjab.png_jawab like ?)")+
                        "group by permintaan_labpa.noorder,permintaan_pemeriksaan_labpa.kd_jenis_prw order by permintaan_labpa.tgl_permintaan desc,permintaan_labpa.jam_permintaan desc"
                );
            }else{
                ps=koneksi.prepareStatement(
                        "select distinct permintaan_labpa.noorder,permintaan_labpa.no_rawat,reg_periksa.no_rkm_medis,reg_periksa.kd_pj,"+
                        "pasien.nm_pasien,jns_perawatan_lab.nm_perawatan,permintaan_labpa.tgl_permintaan,penjab.png_jawab,"+
                        "if(permintaan_labpa.jam_permintaan='00:00:00','',permintaan_labpa.jam_permintaan) as jam_permintaan,permintaan_labpa.tgl_sampel,"+
                        "if(permintaan_labpa.jam_sampel='00:00:00','',permintaan_labpa.jam_sampel) as jam_sampel,permintaan_labpa.tgl_hasil,"+
                        "if(permintaan_labpa.jam_hasil='00:00:00','',permintaan_labpa.jam_hasil) as jam_hasil,"+
                        "permintaan_labpa.dokter_perujuk,dokter.nm_dokter,concat(ifnull(ki_last.kd_kamar,''),' ',ifnull(bangsal.nm_bangsal,'Ranap Gabung')) as nm_bangsal,"+
                        "permintaan_labpa.informasi_tambahan,permintaan_labpa.diagnosa_klinis,permintaan_labpa.pengambilan_bahan,"+
                        "permintaan_labpa.diperoleh_dengan,permintaan_labpa.lokasi_jaringan,permintaan_labpa.diawetkan_dengan,"+
                        "permintaan_labpa.pernah_dilakukan_di,if(permintaan_labpa.tanggal_pa_sebelumnya='0000-00-00','',permintaan_labpa.tanggal_pa_sebelumnya) as tanggal_pa_sebelumnya,"+
                        "permintaan_labpa.nomor_pa_sebelumnya,permintaan_labpa.diagnosa_pa_sebelumnya "+
                        "from permintaan_labpa inner join reg_periksa on permintaan_labpa.no_rawat=reg_periksa.no_rawat "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join permintaan_pemeriksaan_labpa on permintaan_labpa.noorder=permintaan_pemeriksaan_labpa.noorder "+
                        "left join (select kamar_inap.no_rawat,kamar_inap.kd_kamar from kamar_inap "+
                        "inner join (select no_rawat,max(concat(tgl_masuk,' ',jam_masuk)) as max_masuk from kamar_inap where stts_pulang='-' group by no_rawat) latest "+
                        "on kamar_inap.no_rawat=latest.no_rawat and concat(kamar_inap.tgl_masuk,' ',kamar_inap.jam_masuk)=latest.max_masuk "+
                        "where kamar_inap.stts_pulang='-') ki_last "+
                        "on reg_periksa.no_rawat=ki_last.no_rawat "+
                        "left join kamar on ki_last.kd_kamar=kamar.kd_kamar "+
                        "left join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        "inner join jns_perawatan_lab on jns_perawatan_lab.kd_jenis_prw=permintaan_pemeriksaan_labpa.kd_jenis_prw "+
                        "inner join dokter on permintaan_labpa.dokter_perujuk=dokter.kd_dokter "+
                        "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        "where permintaan_labpa.status='ranap' and permintaan_labpa.tgl_permintaan between ? and ? "+
                        (semua?"":"and dokter.nm_dokter like ? and bangsal.nm_bangsal like ? and "+
                        "(permintaan_labpa.noorder like ? or permintaan_labpa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                        "pasien.nm_pasien like ? or jns_perawatan_lab.nm_perawatan like ? or "+
                        "permintaan_labpa.diagnosa_klinis like ? or penjab.png_jawab like ?)")+
                        "group by permintaan_labpa.noorder,permintaan_pemeriksaan_labpa.kd_jenis_prw order by permintaan_labpa.tgl_permintaan desc,permintaan_labpa.jam_permintaan desc"
                );
            }
                
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                if(!semua){
                    ps.setString(3,"%"+CrDokter2.getText().trim()+"%");
                    ps.setString(4,"%"+Kamar.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,"%"+TCari.getText()+"%");
                    ps.setString(11,"%"+TCari.getText()+"%");
                }
                    
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode4.addRow(new Object[]{
                        rs.getString("noorder"),rs.getString("no_rawat"),rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien"),
                        rs.getString("nm_perawatan"),rs.getString("tgl_permintaan"),rs.getString("jam_permintaan"),Objects.toString(rs.getString("tgl_sampel"),""),rs.getString("jam_sampel"),
                        Objects.toString(rs.getString("tgl_hasil"),""),rs.getString("jam_hasil"),rs.getString("dokter_perujuk"),rs.getString("nm_dokter"),
                        rs.getString("nm_bangsal"),rs.getString("informasi_tambahan"),rs.getString("diagnosa_klinis"),
                        rs.getString("kd_pj"),rs.getString("png_jawab"),rs.getString("pengambilan_bahan"),
                        rs.getString("diperoleh_dengan"),rs.getString("lokasi_jaringan"),rs.getString("diawetkan_dengan"),
                        rs.getString("pernah_dilakukan_di"),rs.getString("tanggal_pa_sebelumnya"),rs.getString("nomor_pa_sebelumnya"),
                        rs.getString("diagnosa_pa_sebelumnya")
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
            LCount.setText(""+tabMode4.getRowCount());
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }            
    }
    
    private void jam(){
        ActionListener taskPerformer = (ActionEvent e) -> {
            if(aktif==true){
                nol_detik = "";
                now = Calendar.getInstance().getTime();
                nilai_detik = now.getSeconds();
                if (nilai_detik <= 9) {
                    nol_detik = "0";
                }

                detik = nol_detik + Integer.toString(nilai_detik);
                if(detik.equals("05")){
                    if(formalarm.contains("ralan")){
                        runBackground(() ->tampil());
                    }
                }else if(detik.equals("15")){
                    if(formalarm.contains("ranap")){
                        runBackground(() ->tampil3());
                    }
                }else if(detik.equals("25")){
                    permintaanbaru=0;
                    if(formalarm.contains("ralan")){
                        for(i=0;i<tbLabRalan.getRowCount();i++){
                            if((!tbLabRalan.getValueAt(i,0).toString().equals(""))&&tbLabRalan.getValueAt(i,5).toString().equals("")){
                                permintaanbaru++;
                            }
                        }
                    }

                    if(formalarm.contains("ranap")){
                        for(i=0;i<tbLabRanap.getRowCount();i++){
                            if((!tbLabRanap.getValueAt(i,0).toString().equals(""))&&tbLabRanap.getValueAt(i,5).toString().equals("")){
                                permintaanbaru++;
                            }
                        }
                    }

                    if(permintaanbaru>0){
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
            PanelAccor.setPreferredSize(new Dimension(175,HEIGHT));
            FormMenu.setVisible(true); 
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){  
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormMenu.setVisible(false);    
            ChkAccor.setVisible(true);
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
        if (timerJam != null) {
            timerJam.stop();
        }
        executor.shutdownNow();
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
