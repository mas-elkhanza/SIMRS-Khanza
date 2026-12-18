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
package kepegawaian;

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

public final class SKPRekapitulasiPenilaianPegawai extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModePengkajian,tabModeDetail;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String json="",emailpenandatangan="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,jml=0,ya1=0,ya2=0,ya3=0,ya4=0,ya5=0,ya6=0,dinilai1=0,dinilai2=0,dinilai3=0,dinilai4=0,dinilai5=0,dinilai6=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private StringBuilder htmlContent;
    private String nomordipilih="",finger="";
    private DlgCariPegawai pegawai;

    /** Creates new form SKPRekapitulasiPenilaianPegawai
     * @param parent
     * @param modal */
    public SKPRekapitulasiPenilaianPegawai(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.Rekapitulasi","Tanggal","NIP Penilai","Yang Menilai","NIP Dinilai","Yang Dinilai","SKP 1","SKP 2","SKP 3","SKP 4","SKP 5","SKP 6","Kesimpulan","Rekomendasi"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(120);
            }else if(i==2){
                column.setPreferredWidth(90);
            }else if(i==3){
                column.setPreferredWidth(160);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else if(i==5){
                column.setPreferredWidth(160);
            }else if(i==12){
                column.setPreferredWidth(250);
            }else if(i==13){
                column.setPreferredWidth(250);
            }else{
                column.setPreferredWidth(45);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePengkajian=new DefaultTableModel(null,new Object[]{
                "P","No.Penilaian","Tanggal","NIP","Yang Menilai","Keterangan","Ya 1","Nilai 1","Ya 2","Nilai 2","Ya 3",
                "Nilai 3","Ya 4","Nilai 4","Ya 5","Nilai 5","Ya 6","Nilai 6","Ya","Tidak","Kriteria Dinilai"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,
                java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,
                java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class,
                java.lang.Integer.class,java.lang.Integer.class,java.lang.Integer.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPengkajian.setModel(tabModePengkajian);
        tbPengkajian.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPengkajian.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 21; i++) {
            TableColumn column = tbPengkajian.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(115);
            }else if(i==2){
                column.setPreferredWidth(120);
            }else if(i==3){
                column.setPreferredWidth(90);
            }else if(i==4){
                column.setPreferredWidth(160);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if((i==6)||(i==8)||(i==10)||(i==12)||(i==14)||(i==16)||(i==18)){
                column.setPreferredWidth(30);
            }else if(i==19){
                column.setPreferredWidth(40);
            }else if(i==20){
                column.setPreferredWidth(85);
            }else{
                column.setPreferredWidth(38);
            }
        }
        tbPengkajian.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDetail=new DefaultTableModel(null,new Object[]{
                "No.Penilaian","Tanggal","NIP","Yang Menilai","Keterangan","Ya 1","Nilai 1","Ya 2","Nilai 2","Ya 3",
                "Nilai 3","Ya 4","Nilai 4","Ya 5","Nilai 5","Ya 6","Nilai 6","Ya","Tidak","Kriteria Dinilai"
            }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbItemData.setModel(tabModeDetail);
        tbItemData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItemData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (i = 0; i < 20; i++) {
            TableColumn column = tbItemData.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(120);
            }else if(i==2){
                column.setPreferredWidth(90);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(180);
            }else if((i==5)||(i==7)||(i==9)||(i==11)||(i==13)||(i==15)||(i==17)){
                column.setPreferredWidth(30);
            }else if(i==18){
                column.setPreferredWidth(40);
            }else if(i==19){
                column.setPreferredWidth(85);
            }else{
                column.setPreferredWidth(38);
            }
        }
        tbItemData.setDefaultRenderer(Object.class, new WarnaTable());

        ChkAccor.setSelected(false);
        isMenu();

        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        TCariPengkajian.setDocument(new batasInput((int)100).getKata(TCariPengkajian));
        NoRekapitulasi.setDocument(new batasInput((int)20).getKata(NoRekapitulasi));
        Kesimpulan.setDocument(new batasInput((int)200).getKata(Kesimpulan));
        Rekomendasi.setDocument(new batasInput((int)200).getKata(Rekomendasi));

        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML.setDocument(doc);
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
        jPopupMenu1 = new widget.PopupMenu();
        MnFormulir = new widget.MenuItem();
        MnFormulirESign = new widget.MenuItem();
        MnFormulirSertisign = new widget.MenuItem();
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
        icLabel1 = new widget.Label();
        NoRekapitulasi = new widget.TextBox();
        icLabel2 = new widget.Label();
        TanggalRekap = new widget.Tanggal();
        icLabel3 = new widget.Label();
        KdPenilai = new widget.TextBox();
        NmPenilai = new widget.TextBox();
        BtnPenilai = new widget.Button();
        icLabel4 = new widget.Label();
        KdDinilai = new widget.TextBox();
        NmDinilai = new widget.TextBox();
        BtnDinilai = new widget.Button();
        icSep1 = new javax.swing.JSeparator();
        icLabel5 = new widget.Label();
        ScrollPengkajian = new widget.ScrollPane();
        tbPengkajian = new widget.Table();
        icLabel6 = new widget.Label();
        TCariPengkajian = new widget.TextBox();
        BtnCariPengkajian = new widget.Button();
        BtnAllPengkajian = new widget.Button();
        icSep2 = new javax.swing.JSeparator();
        icLabel7 = new widget.Label();
        icLabel8 = new widget.Label();
        SKP1 = new widget.TextBox();
        icLabel9 = new widget.Label();
        LSasaran1 = new widget.Label();
        icLabel10 = new widget.Label();
        SKP2 = new widget.TextBox();
        icLabel11 = new widget.Label();
        LSasaran2 = new widget.Label();
        icLabel12 = new widget.Label();
        SKP3 = new widget.TextBox();
        icLabel13 = new widget.Label();
        LSasaran3 = new widget.Label();
        icLabel14 = new widget.Label();
        SKP4 = new widget.TextBox();
        icLabel15 = new widget.Label();
        LSasaran4 = new widget.Label();
        icLabel16 = new widget.Label();
        SKP5 = new widget.TextBox();
        icLabel17 = new widget.Label();
        LSasaran5 = new widget.Label();
        icLabel18 = new widget.Label();
        SKP6 = new widget.TextBox();
        icLabel19 = new widget.Label();
        LSasaran6 = new widget.Label();
        icLabel20 = new widget.Label();
        LTotal = new widget.Label();
        icSep3 = new javax.swing.JSeparator();
        icLabel21 = new widget.Label();
        icLabel22 = new widget.Label();
        scrollKesimpulan = new widget.ScrollPane();
        Kesimpulan = new widget.TextArea();
        icLabel23 = new widget.Label();
        scrollRekomendasi = new widget.ScrollPane();
        Rekomendasi = new widget.TextArea();
        label15 = new widget.Label();
        label16 = new widget.Label();
        label17 = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormMenu = new widget.PanelBiasa();
        jLabelRekapData = new widget.Label();
        TNoRekapData = new widget.TextBox();
        TNamaDinilaiData = new widget.TextBox();
        scrollItemData = new widget.ScrollPane();
        tbItemData = new widget.Table();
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

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnFormulir.setBackground(new java.awt.Color(255, 255, 254));
        MnFormulir.setForeground(new java.awt.Color(50, 50, 50));
        MnFormulir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnFormulir.setText("Formulir Rekapitulasi Pengkajian SKP");
        MnFormulir.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulir.setName("MnFormulir"); // NOI18N
        MnFormulir.setPreferredSize(new java.awt.Dimension(260, 26));
        MnFormulir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnFormulirActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnFormulir);

        MnFormulirESign.setBackground(new java.awt.Color(255, 255, 254));
        MnFormulirESign.setForeground(new java.awt.Color(50, 50, 50));
        MnFormulirESign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnFormulirESign.setText("Formulir Rekapitulasi Pengkajian SKP PDF E-Sign");
        MnFormulirESign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulirESign.setName("MnFormulirESign"); // NOI18N
        MnFormulirESign.setPreferredSize(new java.awt.Dimension(305, 26));
        MnFormulirESign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnFormulirESignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnFormulirESign);

        MnFormulirSertisign.setBackground(new java.awt.Color(255, 255, 254));
        MnFormulirSertisign.setForeground(new java.awt.Color(50, 50, 50));
        MnFormulirSertisign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnFormulirSertisign.setText("Formulir Rekapitulasi Pengkajian SKP PDF Sertisign");
        MnFormulirSertisign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulirSertisign.setName("MnFormulirSertisign"); // NOI18N
        MnFormulirSertisign.setPreferredSize(new java.awt.Dimension(320, 26));
        MnFormulirSertisign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnFormulirSertisignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnFormulirSertisign);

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekapitulasi Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(870, 653));
        FormInput.setLayout(null);

        icLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel1.setText("No.Rekapitulasi");
        icLabel1.setName("icLabel1"); // NOI18N
        FormInput.add(icLabel1);
        icLabel1.setBounds(15, 10, 85, 23);

        NoRekapitulasi.setHighlighter(null);
        NoRekapitulasi.setName("NoRekapitulasi"); // NOI18N
        NoRekapitulasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoRekapitulasiKeyPressed(evt);
            }
        });
        FormInput.add(NoRekapitulasi);
        NoRekapitulasi.setBounds(102, 10, 135, 23);

        icLabel2.setText("Tanggal :");
        icLabel2.setName("icLabel2"); // NOI18N
        FormInput.add(icLabel2);
        icLabel2.setBounds(240, 10, 65, 23);

        TanggalRekap.setForeground(new java.awt.Color(50, 70, 50));
        TanggalRekap.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-12-2026 16:12:05" }));
        TanggalRekap.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TanggalRekap.setName("TanggalRekap"); // NOI18N
        TanggalRekap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalRekapKeyPressed(evt);
            }
        });
        FormInput.add(TanggalRekap);
        TanggalRekap.setBounds(309, 10, 135, 23);

        icLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel3.setText("Yang Menilai");
        icLabel3.setName("icLabel3"); // NOI18N
        FormInput.add(icLabel3);
        icLabel3.setBounds(40, 620, 85, 23);

        KdPenilai.setEditable(false);
        KdPenilai.setHighlighter(null);
        KdPenilai.setName("KdPenilai"); // NOI18N
        KdPenilai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPenilaiKeyPressed(evt);
            }
        });
        FormInput.add(KdPenilai);
        KdPenilai.setBounds(113, 620, 100, 23);

        NmPenilai.setEditable(false);
        NmPenilai.setHighlighter(null);
        NmPenilai.setName("NmPenilai"); // NOI18N
        FormInput.add(NmPenilai);
        NmPenilai.setBounds(217, 620, 193, 23);

        BtnPenilai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPenilai.setMnemonic('2');
        BtnPenilai.setToolTipText("Alt+2");
        BtnPenilai.setName("BtnPenilai"); // NOI18N
        BtnPenilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPenilaiActionPerformed(evt);
            }
        });
        BtnPenilai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPenilaiKeyPressed(evt);
            }
        });
        FormInput.add(BtnPenilai);
        BtnPenilai.setBounds(412, 620, 28, 23);

        icLabel4.setText("Yang Dinilai :");
        icLabel4.setName("icLabel4"); // NOI18N
        FormInput.add(icLabel4);
        icLabel4.setBounds(456, 10, 75, 23);

        KdDinilai.setEditable(false);
        KdDinilai.setHighlighter(null);
        KdDinilai.setName("KdDinilai"); // NOI18N
        KdDinilai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdDinilaiKeyPressed(evt);
            }
        });
        FormInput.add(KdDinilai);
        KdDinilai.setBounds(535, 10, 105, 23);

        NmDinilai.setEditable(false);
        NmDinilai.setHighlighter(null);
        NmDinilai.setName("NmDinilai"); // NOI18N
        FormInput.add(NmDinilai);
        NmDinilai.setBounds(643, 10, 181, 23);

        BtnDinilai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDinilai.setMnemonic('3');
        BtnDinilai.setToolTipText("Alt+3");
        BtnDinilai.setName("BtnDinilai"); // NOI18N
        BtnDinilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDinilaiActionPerformed(evt);
            }
        });
        BtnDinilai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDinilaiKeyPressed(evt);
            }
        });
        FormInput.add(BtnDinilai);
        BtnDinilai.setBounds(826, 10, 28, 23);

        icSep1.setBackground(new java.awt.Color(239, 244, 234));
        icSep1.setForeground(new java.awt.Color(239, 244, 234));
        icSep1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep1.setName("icSep1"); // NOI18N
        FormInput.add(icSep1);
        icSep1.setBounds(0, 40, 880, 1);

        icLabel5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel5.setText("I. PENGKAJIAN YANG DIREKAP (STATUS PROSES PENILAIAN)");
        icLabel5.setName("icLabel5"); // NOI18N
        FormInput.add(icLabel5);
        icLabel5.setBounds(15, 40, 500, 23);

        ScrollPengkajian.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 253)));
        ScrollPengkajian.setName("ScrollPengkajian"); // NOI18N
        ScrollPengkajian.setOpaque(true);

        tbPengkajian.setToolTipText("Silahkan centang pengkajian yang akan direkap");
        tbPengkajian.setName("tbPengkajian"); // NOI18N
        tbPengkajian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPengkajianMouseClicked(evt);
            }
        });
        tbPengkajian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbPengkajianKeyReleased(evt);
            }
        });
        ScrollPengkajian.setViewportView(tbPengkajian);

        FormInput.add(ScrollPengkajian);
        ScrollPengkajian.setBounds(40, 60, 814, 273);

        icLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel6.setText("Key Word");
        icLabel6.setName("icLabel6"); // NOI18N
        FormInput.add(icLabel6);
        icLabel6.setBounds(40, 340, 55, 23);

        TCariPengkajian.setHighlighter(null);
        TCariPengkajian.setName("TCariPengkajian"); // NOI18N
        TCariPengkajian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariPengkajianKeyPressed(evt);
            }
        });
        FormInput.add(TCariPengkajian);
        TCariPengkajian.setBounds(98, 340, 690, 23);

        BtnCariPengkajian.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariPengkajian.setMnemonic('4');
        BtnCariPengkajian.setToolTipText("Alt+4");
        BtnCariPengkajian.setName("BtnCariPengkajian"); // NOI18N
        BtnCariPengkajian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariPengkajianActionPerformed(evt);
            }
        });
        BtnCariPengkajian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariPengkajianKeyPressed(evt);
            }
        });
        FormInput.add(BtnCariPengkajian);
        BtnCariPengkajian.setBounds(793, 340, 28, 23);

        BtnAllPengkajian.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAllPengkajian.setMnemonic('5');
        BtnAllPengkajian.setToolTipText("Alt+5");
        BtnAllPengkajian.setName("BtnAllPengkajian"); // NOI18N
        BtnAllPengkajian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllPengkajianActionPerformed(evt);
            }
        });
        BtnAllPengkajian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllPengkajianKeyPressed(evt);
            }
        });
        FormInput.add(BtnAllPengkajian);
        BtnAllPengkajian.setBounds(826, 340, 28, 23);

        icSep2.setBackground(new java.awt.Color(239, 244, 234));
        icSep2.setForeground(new java.awt.Color(239, 244, 234));
        icSep2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep2.setName("icSep2"); // NOI18N
        FormInput.add(icSep2);
        icSep2.setBounds(0, 370, 880, 1);

        icLabel7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel7.setText("II. REKAPITULASI KEPATUHAN SASARAN KESELAMATAN PASIEN");
        icLabel7.setName("icLabel7"); // NOI18N
        FormInput.add(icLabel7);
        icLabel7.setBounds(15, 370, 500, 23);

        icLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel8.setText("SKP 1");
        icLabel8.setName("icLabel8"); // NOI18N
        FormInput.add(icLabel8);
        icLabel8.setBounds(40, 390, 40, 23);

        SKP1.setEditable(false);
        SKP1.setHighlighter(null);
        SKP1.setName("SKP1"); // NOI18N
        FormInput.add(SKP1);
        SKP1.setBounds(76, 390, 50, 23);

        icLabel9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel9.setText("%");
        icLabel9.setName("icLabel9"); // NOI18N
        FormInput.add(icLabel9);
        icLabel9.setBounds(129, 390, 15, 23);

        LSasaran1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LSasaran1.setText("Mengidentifikasi Pasien Dengan Benar");
        LSasaran1.setName("LSasaran1"); // NOI18N
        FormInput.add(LSasaran1);
        LSasaran1.setBounds(149, 390, 300, 23);

        icLabel10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel10.setText("SKP 2");
        icLabel10.setName("icLabel10"); // NOI18N
        FormInput.add(icLabel10);
        icLabel10.setBounds(40, 420, 40, 23);

        SKP2.setEditable(false);
        SKP2.setHighlighter(null);
        SKP2.setName("SKP2"); // NOI18N
        FormInput.add(SKP2);
        SKP2.setBounds(76, 420, 50, 23);

        icLabel11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel11.setText("%");
        icLabel11.setName("icLabel11"); // NOI18N
        FormInput.add(icLabel11);
        icLabel11.setBounds(129, 420, 15, 23);

        LSasaran2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LSasaran2.setText("Meningkatkan Komunikasi Yang Efektif");
        LSasaran2.setName("LSasaran2"); // NOI18N
        FormInput.add(LSasaran2);
        LSasaran2.setBounds(149, 420, 300, 23);

        icLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel12.setText("SKP 3");
        icLabel12.setName("icLabel12"); // NOI18N
        FormInput.add(icLabel12);
        icLabel12.setBounds(40, 450, 40, 23);

        SKP3.setEditable(false);
        SKP3.setHighlighter(null);
        SKP3.setName("SKP3"); // NOI18N
        FormInput.add(SKP3);
        SKP3.setBounds(76, 450, 50, 23);

        icLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel13.setText("%");
        icLabel13.setName("icLabel13"); // NOI18N
        FormInput.add(icLabel13);
        icLabel13.setBounds(129, 450, 15, 23);

        LSasaran3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LSasaran3.setText("Meningkatkan Keamanan Obat-obatan Yang Diwaspadai");
        LSasaran3.setName("LSasaran3"); // NOI18N
        FormInput.add(LSasaran3);
        LSasaran3.setBounds(149, 450, 310, 23);

        icLabel14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel14.setText("SKP 4");
        icLabel14.setName("icLabel14"); // NOI18N
        FormInput.add(icLabel14);
        icLabel14.setBounds(465, 390, 40, 23);

        SKP4.setEditable(false);
        SKP4.setHighlighter(null);
        SKP4.setName("SKP4"); // NOI18N
        FormInput.add(SKP4);
        SKP4.setBounds(501, 390, 50, 23);

        icLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel15.setText("%");
        icLabel15.setName("icLabel15"); // NOI18N
        FormInput.add(icLabel15);
        icLabel15.setBounds(554, 390, 15, 23);

        LSasaran4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LSasaran4.setText("Tepat Lokasi, Prosedur Dan Pasien Operasi");
        LSasaran4.setName("LSasaran4"); // NOI18N
        FormInput.add(LSasaran4);
        LSasaran4.setBounds(574, 390, 280, 23);

        icLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel16.setText("SKP 5");
        icLabel16.setName("icLabel16"); // NOI18N
        FormInput.add(icLabel16);
        icLabel16.setBounds(465, 420, 40, 23);

        SKP5.setEditable(false);
        SKP5.setHighlighter(null);
        SKP5.setName("SKP5"); // NOI18N
        FormInput.add(SKP5);
        SKP5.setBounds(501, 420, 50, 23);

        icLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel17.setText("%");
        icLabel17.setName("icLabel17"); // NOI18N
        FormInput.add(icLabel17);
        icLabel17.setBounds(554, 420, 15, 23);

        LSasaran5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LSasaran5.setText("Mengurangi Risiko Infeksi Akibat Perawatan Kesehatan");
        LSasaran5.setName("LSasaran5"); // NOI18N
        FormInput.add(LSasaran5);
        LSasaran5.setBounds(574, 420, 280, 23);

        icLabel18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel18.setText("SKP 6");
        icLabel18.setName("icLabel18"); // NOI18N
        FormInput.add(icLabel18);
        icLabel18.setBounds(465, 450, 40, 23);

        SKP6.setEditable(false);
        SKP6.setHighlighter(null);
        SKP6.setName("SKP6"); // NOI18N
        FormInput.add(SKP6);
        SKP6.setBounds(501, 450, 50, 23);

        icLabel19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel19.setText("%");
        icLabel19.setName("icLabel19"); // NOI18N
        FormInput.add(icLabel19);
        icLabel19.setBounds(554, 450, 15, 23);

        LSasaran6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LSasaran6.setText("Mengurangi Risiko Cidera Pasien Akibat Terjatuh");
        LSasaran6.setName("LSasaran6"); // NOI18N
        FormInput.add(LSasaran6);
        LSasaran6.setBounds(574, 450, 280, 23);

        icLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel20.setText("Total :");
        icLabel20.setName("icLabel20"); // NOI18N
        FormInput.add(icLabel20);
        icLabel20.setBounds(40, 480, 50, 23);

        LTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotal.setText("-");
        LTotal.setName("LTotal"); // NOI18N
        FormInput.add(LTotal);
        LTotal.setBounds(76, 480, 736, 23);

        icSep3.setBackground(new java.awt.Color(239, 244, 234));
        icSep3.setForeground(new java.awt.Color(239, 244, 234));
        icSep3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep3.setName("icSep3"); // NOI18N
        FormInput.add(icSep3);
        icSep3.setBounds(0, 510, 880, 1);

        icLabel21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel21.setText("III. KESIMPULAN DAN REKOMENDASI");
        icLabel21.setName("icLabel21"); // NOI18N
        FormInput.add(icLabel21);
        icLabel21.setBounds(15, 510, 500, 23);

        icLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel22.setText("Kesimpulan :");
        icLabel22.setName("icLabel22"); // NOI18N
        FormInput.add(icLabel22);
        icLabel22.setBounds(40, 530, 75, 23);

        scrollKesimpulan.setName("scrollKesimpulan"); // NOI18N

        Kesimpulan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Kesimpulan.setColumns(20);
        Kesimpulan.setRows(5);
        Kesimpulan.setName("Kesimpulan"); // NOI18N
        Kesimpulan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesimpulanKeyPressed(evt);
            }
        });
        scrollKesimpulan.setViewportView(Kesimpulan);

        FormInput.add(scrollKesimpulan);
        scrollKesimpulan.setBounds(40, 550, 400, 63);

        icLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel23.setText("Rekomendasi :");
        icLabel23.setName("icLabel23"); // NOI18N
        FormInput.add(icLabel23);
        icLabel23.setBounds(454, 530, 75, 23);

        scrollRekomendasi.setName("scrollRekomendasi"); // NOI18N

        Rekomendasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Rekomendasi.setColumns(20);
        Rekomendasi.setRows(5);
        Rekomendasi.setName("Rekomendasi"); // NOI18N
        Rekomendasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RekomendasiKeyPressed(evt);
            }
        });
        scrollRekomendasi.setViewportView(Rekomendasi);

        FormInput.add(scrollRekomendasi);
        scrollRekomendasi.setBounds(454, 550, 400, 63);

        label15.setText(":");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(label15);
        label15.setBounds(0, 10, 98, 23);

        label16.setText(":");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(label16);
        label16.setBounds(0, 340, 94, 23);

        label17.setText(":");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(label17);
        label17.setBounds(0, 620, 109, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Rekapitulasi", internalFrame2);

        internalFrame3.setBackground(new java.awt.Color(255, 255, 255));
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

        jLabelRekapData.setText("No.Rekapitulasi :");
        jLabelRekapData.setName("jLabelRekapData"); // NOI18N
        jLabelRekapData.setPreferredSize(new java.awt.Dimension(92, 23));
        FormMenu.add(jLabelRekapData);

        TNoRekapData.setEditable(false);
        TNoRekapData.setHighlighter(null);
        TNoRekapData.setName("TNoRekapData"); // NOI18N
        TNoRekapData.setPreferredSize(new java.awt.Dimension(112, 23));
        FormMenu.add(TNoRekapData);

        TNamaDinilaiData.setEditable(false);
        TNamaDinilaiData.setBackground(new java.awt.Color(245, 250, 240));
        TNamaDinilaiData.setHighlighter(null);
        TNamaDinilaiData.setName("TNamaDinilaiData"); // NOI18N
        TNamaDinilaiData.setPreferredSize(new java.awt.Dimension(240, 23));
        FormMenu.add(TNamaDinilaiData);

        PanelAccor.add(FormMenu, java.awt.BorderLayout.NORTH);

        scrollItemData.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        scrollItemData.setName("scrollItemData"); // NOI18N
        scrollItemData.setOpaque(true);

        tbItemData.setName("tbItemData"); // NOI18N
        scrollItemData.setViewportView(tbItemData);

        PanelAccor.add(scrollItemData, java.awt.BorderLayout.CENTER);

        internalFrame3.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-12-2026" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-12-2026" }));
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

        TabRawat.addTab("Data Rekapitulasi", internalFrame3);

        TabRawat.setSelectedIndex(1);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        jml=0;
        for(i=0;i<tbPengkajian.getRowCount();i++){
            if(tbPengkajian.getValueAt(i,0).toString().equals("true")){
                jml++;
            }
        }
        if(NoRekapitulasi.getText().trim().equals("")){
            Valid.textKosong(NoRekapitulasi,"No.Rekapitulasi");
        }else if(KdPenilai.getText().trim().equals("")||NmPenilai.getText().trim().equals("")){
            Valid.textKosong(BtnPenilai,"Yang Menilai");
        }else if(KdDinilai.getText().trim().equals("")||NmDinilai.getText().trim().equals("")){
            Valid.textKosong(BtnDinilai,"Yang Dinilai");
        }else if(KdPenilai.getText().trim().equals(KdDinilai.getText().trim())){
            JOptionPane.showMessageDialog(null,"Maaf, petugas yang menilai tidak boleh sama dengan petugas yang dinilai..!!");
            BtnDinilai.requestFocus();
        }else if(jml==0){
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu pengkajian yang akan direkap..!!");
        }else if(Kesimpulan.getText().trim().equals("")){
            Valid.textKosong(Kesimpulan,"Kesimpulan");
        }else if(Rekomendasi.getText().trim().equals("")){
            Valid.textKosong(Rekomendasi,"Rekomendasi");
        }else{
            if(Sequel.menyimpantf("skp_rekapitulasi_penilaian","?,?,?,?,?,?,?,?,?,?,?,?","No.Rekapitulasi",12,new String[]{
                NoRekapitulasi.getText(),SKP1.getText(),SKP2.getText(),SKP3.getText(),SKP4.getText(),SKP5.getText(),SKP6.getText(),Kesimpulan.getText(),Rekomendasi.getText(),
                Valid.SetTgl(TanggalRekap.getSelectedItem()+"")+" "+TanggalRekap.getSelectedItem().toString().substring(11,19),KdPenilai.getText(),KdDinilai.getText()
            })==true){
                for(i=0;i<tbPengkajian.getRowCount();i++){
                    if(tbPengkajian.getValueAt(i,0).toString().equals("true")){
                        Sequel.menyimpan2("skp_detail_rekapitulasi_penilaian","?,?",2,new String[]{
                            NoRekapitulasi.getText(),tbPengkajian.getValueAt(i,1).toString()
                        });
                    }
                }
                Sequel.queryu2(
                    "update skp_penilaian inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                    "set skp_penilaian.status='Keluar Hasil' where skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=?",1,new String[]{NoRekapitulasi.getText()}
                );
                tabMode.addRow(new Object[]{
                    NoRekapitulasi.getText(),Valid.SetTgl(TanggalRekap.getSelectedItem()+"")+" "+TanggalRekap.getSelectedItem().toString().substring(11,19),
                    KdPenilai.getText(),NmPenilai.getText(),KdDinilai.getText(),NmDinilai.getText(),SKP1.getText(),SKP2.getText(),SKP3.getText(),
                    SKP4.getText(),SKP5.getText(),SKP6.getText(),Kesimpulan.getText(),Rekomendasi.getText()
                });
                LCount.setText(""+tabMode.getRowCount());
                emptTeks();
            }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,Rekomendasi,BtnBatal);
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
            if(akses.getkode().equals("Admin Utama")||akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString())){
                Sequel.queryu2(
                    "update skp_penilaian inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                    "set skp_penilaian.status='Proses Penilaian' where skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=?",1,new String[]{
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                });
                if(Sequel.queryu2tf("delete from skp_rekapitulasi_penilaian where nomor_rekapitulasi=?",1,new String[]{
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                })==true){
                    tabMode.removeRow(tbObat.getSelectedRow());
                    LCount.setText(""+tabMode.getRowCount());
                    TNoRekapData.setText("");
                    TNamaDinilaiData.setText("");
                    Valid.tabelKosong(tabModeDetail);
                }else{
                    JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
                }
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh penilai yang bersangkutan..!!");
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
        jml=0;
        for(i=0;i<tbPengkajian.getRowCount();i++){
            if(tbPengkajian.getValueAt(i,0).toString().equals("true")){
                jml++;
            }
        }
        if(NoRekapitulasi.getText().trim().equals("")){
            Valid.textKosong(NoRekapitulasi,"No.Rekapitulasi");
        }else if(KdPenilai.getText().trim().equals("")||NmPenilai.getText().trim().equals("")){
            Valid.textKosong(BtnPenilai,"Yang Menilai");
        }else if(KdDinilai.getText().trim().equals("")||NmDinilai.getText().trim().equals("")){
            Valid.textKosong(BtnDinilai,"Yang Dinilai");
        }else if(KdPenilai.getText().trim().equals(KdDinilai.getText().trim())){
            JOptionPane.showMessageDialog(null,"Maaf, petugas yang menilai tidak boleh sama dengan petugas yang dinilai..!!");
            BtnDinilai.requestFocus();
        }else if(jml==0){
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu pengkajian yang akan direkap..!!");
        }else if(Kesimpulan.getText().trim().equals("")){
            Valid.textKosong(Kesimpulan,"Kesimpulan");
        }else if(Rekomendasi.getText().trim().equals("")){
            Valid.textKosong(Rekomendasi,"Rekomendasi");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(!(akses.getkode().equals("Admin Utama")||akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()))){
                    JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh penilai yang bersangkutan..!!");
                }else{
                    if(Sequel.mengedittf2("skp_rekapitulasi_penilaian","nomor_rekapitulasi=?","nomor_rekapitulasi=?,skp_pertama=?,skp_kedua=?,skp_ketiga=?,skp_keempat=?,skp_kelima=?,skp_keenam=?,kesimpulan=?,rekomendasi=?,tanggal=?,nik_penilai=?,nik_dinilai=?",13,new String[]{
                            NoRekapitulasi.getText(),SKP1.getText(),SKP2.getText(),SKP3.getText(),SKP4.getText(),SKP5.getText(),SKP6.getText(),Kesimpulan.getText(),Rekomendasi.getText(),Valid.SetTgl(TanggalRekap.getSelectedItem()+"")+" "+TanggalRekap.getSelectedItem().toString().substring(11,19),
                            KdPenilai.getText(),KdDinilai.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                        })==true){
                        Sequel.queryu2(
                            "update skp_penilaian inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                            "set skp_penilaian.status='Proses Penilaian' where skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=?",1,new String[]{NoRekapitulasi.getText()}
                        );
                        Sequel.meghapus("skp_detail_rekapitulasi_penilaian","nomor_rekapitulasi",NoRekapitulasi.getText());
                        Valid.tabelKosong(tabModeDetail);
                        for(i=0;i<tbPengkajian.getRowCount();i++){
                            if(tbPengkajian.getValueAt(i,0).toString().equals("true")){
                                Sequel.menyimpan2("skp_detail_rekapitulasi_penilaian","?,?",2,new String[]{
                                    NoRekapitulasi.getText(),tbPengkajian.getValueAt(i,1).toString()
                                });
                                tabModeDetail.addRow(new Object[]{
                                    tbPengkajian.getValueAt(i,1),tbPengkajian.getValueAt(i,2),tbPengkajian.getValueAt(i,3),tbPengkajian.getValueAt(i,4),tbPengkajian.getValueAt(i,5),
                                    tbPengkajian.getValueAt(i,6),tbPengkajian.getValueAt(i,7),tbPengkajian.getValueAt(i,8),tbPengkajian.getValueAt(i,9),tbPengkajian.getValueAt(i,10),
                                    tbPengkajian.getValueAt(i,11),tbPengkajian.getValueAt(i,12),tbPengkajian.getValueAt(i,13),tbPengkajian.getValueAt(i,14),tbPengkajian.getValueAt(i,15),
                                    tbPengkajian.getValueAt(i,16),tbPengkajian.getValueAt(i,17),tbPengkajian.getValueAt(i,18),tbPengkajian.getValueAt(i,19),tbPengkajian.getValueAt(i,20)
                                });
                            }
                        }
                        Sequel.queryu2(
                            "update skp_penilaian inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                            "set skp_penilaian.status='Keluar Hasil' where skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=?",1,new String[]{NoRekapitulasi.getText()}
                        );
                        tabMode.setValueAt(NoRekapitulasi.getText(),tbObat.getSelectedRow(),0);
                        tabMode.setValueAt(Valid.SetTgl(TanggalRekap.getSelectedItem()+"")+" "+TanggalRekap.getSelectedItem().toString().substring(11,19),tbObat.getSelectedRow(),1);
                        tabMode.setValueAt(KdPenilai.getText(),tbObat.getSelectedRow(),2);
                        tabMode.setValueAt(NmPenilai.getText(),tbObat.getSelectedRow(),3);
                        tabMode.setValueAt(KdDinilai.getText(),tbObat.getSelectedRow(),4);
                        tabMode.setValueAt(NmDinilai.getText(),tbObat.getSelectedRow(),5);
                        tabMode.setValueAt(SKP1.getText(),tbObat.getSelectedRow(),6);
                        tabMode.setValueAt(SKP2.getText(),tbObat.getSelectedRow(),7);
                        tabMode.setValueAt(SKP3.getText(),tbObat.getSelectedRow(),8);
                        tabMode.setValueAt(SKP4.getText(),tbObat.getSelectedRow(),9);
                        tabMode.setValueAt(SKP5.getText(),tbObat.getSelectedRow(),10);
                        tabMode.setValueAt(SKP6.getText(),tbObat.getSelectedRow(),11);
                        tabMode.setValueAt(Kesimpulan.getText(),tbObat.getSelectedRow(),12);
                        tabMode.setValueAt(Rekomendasi.getText(),tbObat.getSelectedRow(),13);
                        TNoRekapData.setText(NoRekapitulasi.getText());
                        TNamaDinilaiData.setText(NmDinilai.getText());
                        TabRawat.setSelectedIndex(1);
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
        }else{Valid.pindah(evt,BtnAll,TCari);}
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
                                        append("<td valign='top' colspan='14' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA REKAPITULASI PENGKAJIAN PETUGAS/DOKTER DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>No.Rekapitulasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Penilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Yang Menilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Dinilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Yang Dinilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 1 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 2 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 3 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 4 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 5 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 6 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Rekomendasi</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1580px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataSKPRekapitulasiPenilaianPegawai.html");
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
                                            append("<font size='2' face='Tahoma'>DATA REKAPITULASI PENGKAJIAN PETUGAS/DOKTER DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>No.Rekapitulasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Penilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Yang Menilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Dinilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Yang Dinilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 1 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 2 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 3 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 4 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 5 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 6 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Rekomendasi</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1580px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataSKPRekapitulasiPenilaianPegawai.wps");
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
                                            append("<font size='2' face='Tahoma'>DATA REKAPITULASI PENGKAJIAN PETUGAS/DOKTER DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>No.Rekapitulasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Penilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Yang Menilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Dinilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Yang Dinilai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 1 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 2 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 3 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 4 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 5 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>SKP 6 (%)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Rekomendasi</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1580px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataSKPRekapitulasiPenilaianPegawai.xls");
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
                            "\"No.Rekapitulasi\";\"Tanggal\";\"NIP Penilai\";\"Yang Menilai\";\"NIP Dinilai\";\"Yang Dinilai\";\"SKP 1 (%)\";\"SKP 2 (%)\";\"SKP 3 (%)\";\"SKP 4 (%)\";\"SKP 5 (%)\";\"SKP 6 (%)\";\"Kesimpulan\";\"Rekomendasi\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\"\n");
                        }
                        f = new File("DataSKPRekapitulasiPenilaianPegawai.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnAll);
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
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                ChkAccor.setSelected(true);
                isMenu();
                tampilData();
            } catch (java.lang.NullPointerException e) {
            }
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                getData();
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
                    tampilData();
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

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        TabRawat.setSelectedIndex(1);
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

    private void NoRekapitulasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoRekapitulasiKeyPressed
        Valid.pindah(evt,TCari,TanggalRekap);
    }//GEN-LAST:event_NoRekapitulasiKeyPressed

    private void TanggalRekapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalRekapKeyPressed
        Valid.pindah2(evt,NoRekapitulasi,BtnPenilai);
    }//GEN-LAST:event_TanggalRekapKeyPressed

    private void KdPenilaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPenilaiKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnPenilaiActionPerformed(null);
        }else{
            Valid.pindah(evt,TanggalRekap,BtnDinilai);
        }
    }//GEN-LAST:event_KdPenilaiKeyPressed

    private void BtnPenilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPenilaiActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KdPenilai.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NmPenilai.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                    }
                    BtnPenilai.requestFocus();
                    pegawai=null;
                }
            });

            pegawai.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            pegawai.setLocationRelativeTo(internalFrame1);
        }
        if (pegawai == null) return;
        if (!pegawai.isVisible()) {
            pegawai.emptTeks();
        }
        if (pegawai.isVisible()) {
            pegawai.toFront();
            return;
        }
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPenilaiActionPerformed

    private void BtnPenilaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPenilaiKeyPressed
        Valid.pindah(evt,TanggalRekap,BtnDinilai);
    }//GEN-LAST:event_BtnPenilaiKeyPressed

    private void KdDinilaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdDinilaiKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnDinilaiActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnPenilai,TCariPengkajian);
        }
    }//GEN-LAST:event_KdDinilaiKeyPressed

    private void BtnDinilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDinilaiActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KdDinilai.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NmDinilai.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                        Valid.tabelKosong(tabModePengkajian);
                        SKP1.setText("");SKP2.setText("");SKP3.setText("");SKP4.setText("");SKP5.setText("");SKP6.setText("");
                        LSasaran1.setText("Mengidentifikasi Pasien Dengan Benar");
                        LSasaran2.setText("Meningkatkan Komunikasi Efektif");
                        LSasaran3.setText("Keamanan Obat Yang Harus Diwaspadai");
                        LSasaran4.setText("Tepat Lokasi, Prosedur dan Pasien Operasi");
                        LSasaran5.setText("Mengurangi Risiko Infeksi");
                        LSasaran6.setText("Mengurangi Risiko Cedera Akibat Jatuh");
                        LTotal.setText("-");
                        runBackground(() ->tampilPengkajian());
                    }
                    BtnDinilai.requestFocus();
                    pegawai=null;
                }
            });

            pegawai.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            pegawai.setLocationRelativeTo(internalFrame1);
        }
        if (pegawai == null) return;
        if (!pegawai.isVisible()) {
            pegawai.emptTeks();
        }
        if (pegawai.isVisible()) {
            pegawai.toFront();
            return;
        }
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnDinilaiActionPerformed

    private void BtnDinilaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDinilaiKeyPressed
        Valid.pindah(evt,BtnPenilai,TCariPengkajian);
    }//GEN-LAST:event_BtnDinilaiKeyPressed

    private void tbPengkajianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPengkajianMouseClicked
        if(tabModePengkajian.getRowCount()!=0){
            hitung();
        }
    }//GEN-LAST:event_tbPengkajianMouseClicked

    private void tbPengkajianKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPengkajianKeyReleased
        if(tabModePengkajian.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                hitung();
            }
        }
    }//GEN-LAST:event_tbPengkajianKeyReleased

    private void TCariPengkajianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariPengkajianKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariPengkajianActionPerformed(null);
        }else if((evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN)||(evt.getKeyCode()==KeyEvent.VK_TAB)){
            Kesimpulan.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnDinilai.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbPengkajian.requestFocus();
        }
    }//GEN-LAST:event_TCariPengkajianKeyPressed

    private void BtnCariPengkajianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariPengkajianActionPerformed
        if(KdDinilai.getText().trim().equals("")||NmDinilai.getText().trim().equals("")){
            Valid.textKosong(BtnDinilai,"Yang Dinilai");
        }else{
            runBackground(() ->tampilPengkajian());
        }
    }//GEN-LAST:event_BtnCariPengkajianActionPerformed

    private void BtnCariPengkajianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariPengkajianKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariPengkajianActionPerformed(null);
        }else{
            Valid.pindah(evt,TCariPengkajian,BtnAllPengkajian);
        }
    }//GEN-LAST:event_BtnCariPengkajianKeyPressed

    private void BtnAllPengkajianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllPengkajianActionPerformed
        TCariPengkajian.setText("");
        BtnCariPengkajianActionPerformed(null);
    }//GEN-LAST:event_BtnAllPengkajianActionPerformed

    private void BtnAllPengkajianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllPengkajianKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllPengkajianActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCariPengkajian,Kesimpulan);
        }
    }//GEN-LAST:event_BtnAllPengkajianKeyPressed

    private void KesimpulanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesimpulanKeyPressed
        Valid.pindah2(evt,BtnAllPengkajian,Rekomendasi);
    }//GEN-LAST:event_KesimpulanKeyPressed

    private void RekomendasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RekomendasiKeyPressed
        Valid.pindah2(evt,Kesimpulan,BtnSimpan);
    }//GEN-LAST:event_RekomendasiKeyPressed

    private void MnFormulirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),2).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),4).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10));
            Valid.MyReportqry("rptFormulirSKPRekapitulasiPenilaianPegawai.jasper","report","::[ Rekapitulasi Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                "select skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_rekapitulasi_penilaian.tanggal,skp_rekapitulasi_penilaian.nik_penilai,penilai.nama as nama_penilai,"+
                "skp_rekapitulasi_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,dinilai.jbtn,skp_rekapitulasi_penilaian.skp_pertama,skp_rekapitulasi_penilaian.skp_kedua,"+
                "skp_rekapitulasi_penilaian.skp_ketiga,skp_rekapitulasi_penilaian.skp_keempat,skp_rekapitulasi_penilaian.skp_kelima,skp_rekapitulasi_penilaian.skp_keenam,"+
                "skp_rekapitulasi_penilaian.kesimpulan,skp_rekapitulasi_penilaian.rekomendasi,skp_penilaian.nomor_penilaian,skp_penilaian.tanggal as tanggal_penilaian,"+
                "penilai_pengkajian.nama as nama_penilai_pengkajian,skp_penilaian.keterangan,count(skp_detail_penilaian.kode_kriteria) as dinilai,"+
                "sum(if(skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya from skp_rekapitulasi_penilaian "+
                "inner join pegawai as penilai on penilai.nik=skp_rekapitulasi_penilaian.nik_penilai "+
                "inner join pegawai as dinilai on dinilai.nik=skp_rekapitulasi_penilaian.nik_dinilai "+
                "inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=skp_rekapitulasi_penilaian.nomor_rekapitulasi "+
                "inner join skp_penilaian on skp_penilaian.nomor_penilaian=skp_detail_rekapitulasi_penilaian.nomor_penilaian "+
                "inner join pegawai as penilai_pengkajian on penilai_pengkajian.nik=skp_penilaian.nik_penilai "+
                "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                "where skp_rekapitulasi_penilaian.nomor_rekapitulasi='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                "group by skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_penilaian.nomor_penilaian order by skp_penilaian.tanggal",param
            );
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rekapitulasi terlebih dahulu..!!!!");
        }
    }//GEN-LAST:event_MnFormulirActionPerformed

    private void MnFormulirESignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirESignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString())||akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString())){
                WindowPhrase.setAlwaysOnTop(true);
                WindowPhrase.setLocationRelativeTo(internalFrame1);
                WindowPhrase.setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter atau petugas yang bersangkutan..!!");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rekapitulasi terlebih dahulu..!!!!");
        }
    }//GEN-LAST:event_MnFormulirESignActionPerformed

    private void MnFormulirSertisignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirSertisignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString())){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#1A");
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
                param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),4).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10));
                if(Valid.MyReportqryPDF2("rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.jasper","report","::[ Rekapitulasi Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                    "select skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_rekapitulasi_penilaian.tanggal,skp_rekapitulasi_penilaian.nik_penilai,penilai.nama as nama_penilai,"+
                    "skp_rekapitulasi_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,dinilai.jbtn,skp_rekapitulasi_penilaian.skp_pertama,skp_rekapitulasi_penilaian.skp_kedua,"+
                    "skp_rekapitulasi_penilaian.skp_ketiga,skp_rekapitulasi_penilaian.skp_keempat,skp_rekapitulasi_penilaian.skp_kelima,skp_rekapitulasi_penilaian.skp_keenam,"+
                    "skp_rekapitulasi_penilaian.kesimpulan,skp_rekapitulasi_penilaian.rekomendasi,skp_penilaian.nomor_penilaian,skp_penilaian.tanggal as tanggal_penilaian,"+
                    "penilai_pengkajian.nama as nama_penilai_pengkajian,skp_penilaian.keterangan,count(skp_detail_penilaian.kode_kriteria) as dinilai,"+
                    "sum(if(skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya from skp_rekapitulasi_penilaian "+
                    "inner join pegawai as penilai on penilai.nik=skp_rekapitulasi_penilaian.nik_penilai "+
                    "inner join pegawai as dinilai on dinilai.nik=skp_rekapitulasi_penilaian.nik_dinilai "+
                    "inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=skp_rekapitulasi_penilaian.nomor_rekapitulasi "+
                    "inner join skp_penilaian on skp_penilaian.nomor_penilaian=skp_detail_rekapitulasi_penilaian.nomor_penilaian "+
                    "inner join pegawai as penilai_pengkajian on penilai_pengkajian.nik=skp_penilaian.nik_penilai "+
                    "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                    "where skp_rekapitulasi_penilaian.nomor_rekapitulasi='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                    "group by skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_penilaian.nomor_penilaian order by skp_penilaian.tanggal",param
                )){
                    File f = new File("./report/rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.pdf");
                    emailpenandatangan=Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?",akses.getkode());
                    if(emailpenandatangan.equals("")){
                        emailpenandatangan=Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?",akses.getkode());
                    }
                    try {
                        HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                        post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                        post.addHeader("Accept","application/json");
                        MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                            .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                            .addTextBody("signer",emailpenandatangan)
                            .addTextBody("keyword","#1A")
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10))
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
            }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString())){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),2).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10));
                param.put("finger2","#1A");
                if(Valid.MyReportqryPDF2("rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.jasper","report","::[ Rekapitulasi Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                    "select skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_rekapitulasi_penilaian.tanggal,skp_rekapitulasi_penilaian.nik_penilai,penilai.nama as nama_penilai,"+
                    "skp_rekapitulasi_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,dinilai.jbtn,skp_rekapitulasi_penilaian.skp_pertama,skp_rekapitulasi_penilaian.skp_kedua,"+
                    "skp_rekapitulasi_penilaian.skp_ketiga,skp_rekapitulasi_penilaian.skp_keempat,skp_rekapitulasi_penilaian.skp_kelima,skp_rekapitulasi_penilaian.skp_keenam,"+
                    "skp_rekapitulasi_penilaian.kesimpulan,skp_rekapitulasi_penilaian.rekomendasi,skp_penilaian.nomor_penilaian,skp_penilaian.tanggal as tanggal_penilaian,"+
                    "penilai_pengkajian.nama as nama_penilai_pengkajian,skp_penilaian.keterangan,count(skp_detail_penilaian.kode_kriteria) as dinilai,"+
                    "sum(if(skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya from skp_rekapitulasi_penilaian "+
                    "inner join pegawai as penilai on penilai.nik=skp_rekapitulasi_penilaian.nik_penilai "+
                    "inner join pegawai as dinilai on dinilai.nik=skp_rekapitulasi_penilaian.nik_dinilai "+
                    "inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=skp_rekapitulasi_penilaian.nomor_rekapitulasi "+
                    "inner join skp_penilaian on skp_penilaian.nomor_penilaian=skp_detail_rekapitulasi_penilaian.nomor_penilaian "+
                    "inner join pegawai as penilai_pengkajian on penilai_pengkajian.nik=skp_penilaian.nik_penilai "+
                    "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                    "where skp_rekapitulasi_penilaian.nomor_rekapitulasi='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                    "group by skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_penilaian.nomor_penilaian order by skp_penilaian.tanggal",param
                )){
                    File f = new File("./report/rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.pdf");
                    emailpenandatangan=Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?",akses.getkode());
                    if(emailpenandatangan.equals("")){
                        emailpenandatangan=Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?",akses.getkode());
                    }
                    try {
                        HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                        post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                        post.addHeader("Accept","application/json");
                        MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                            .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                            .addTextBody("signer",emailpenandatangan)
                            .addTextBody("keyword","#1A")
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10))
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
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter atau petugas yang bersangkutan..!!");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rekapitulasi terlebih dahulu..!!!!");
        }
    }//GEN-LAST:event_MnFormulirSertisignActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString())){
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("finger","#");
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
                    param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),4).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10));
                    if(Valid.MyReportqryPDF2("rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.jasper","report","::[ Rekapitulasi Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                        "select skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_rekapitulasi_penilaian.tanggal,skp_rekapitulasi_penilaian.nik_penilai,penilai.nama as nama_penilai,"+
                        "skp_rekapitulasi_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,dinilai.jbtn,skp_rekapitulasi_penilaian.skp_pertama,skp_rekapitulasi_penilaian.skp_kedua,"+
                        "skp_rekapitulasi_penilaian.skp_ketiga,skp_rekapitulasi_penilaian.skp_keempat,skp_rekapitulasi_penilaian.skp_kelima,skp_rekapitulasi_penilaian.skp_keenam,"+
                        "skp_rekapitulasi_penilaian.kesimpulan,skp_rekapitulasi_penilaian.rekomendasi,skp_penilaian.nomor_penilaian,skp_penilaian.tanggal as tanggal_penilaian,"+
                        "penilai_pengkajian.nama as nama_penilai_pengkajian,skp_penilaian.keterangan,count(skp_detail_penilaian.kode_kriteria) as dinilai,"+
                        "sum(if(skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya from skp_rekapitulasi_penilaian "+
                        "inner join pegawai as penilai on penilai.nik=skp_rekapitulasi_penilaian.nik_penilai "+
                        "inner join pegawai as dinilai on dinilai.nik=skp_rekapitulasi_penilaian.nik_dinilai "+
                        "inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=skp_rekapitulasi_penilaian.nomor_rekapitulasi "+
                        "inner join skp_penilaian on skp_penilaian.nomor_penilaian=skp_detail_rekapitulasi_penilaian.nomor_penilaian "+
                        "inner join pegawai as penilai_pengkajian on penilai_pengkajian.nik=skp_penilaian.nik_penilai "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "where skp_rekapitulasi_penilaian.nomor_rekapitulasi='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                        "group by skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_penilaian.nomor_penilaian order by skp_penilaian.tanggal",param
                    )){
                        File f = new File("./report/rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.pdf");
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
                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),2).toString()+" Tanggal "+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10))+"," +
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
                                    try (FileOutputStream fos = new FileOutputStream(new File("SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                        fos.write(fileBytes);
                                        WindowPhrase.dispose();
                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                        Desktop.getDesktop().browse(new File("SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString())){
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
                    param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),2).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10));
                    param.put("finger2","#");
                    if(Valid.MyReportqryPDF2("rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.jasper","report","::[ Rekapitulasi Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                        "select skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_rekapitulasi_penilaian.tanggal,skp_rekapitulasi_penilaian.nik_penilai,penilai.nama as nama_penilai,"+
                        "skp_rekapitulasi_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,dinilai.jbtn,skp_rekapitulasi_penilaian.skp_pertama,skp_rekapitulasi_penilaian.skp_kedua,"+
                        "skp_rekapitulasi_penilaian.skp_ketiga,skp_rekapitulasi_penilaian.skp_keempat,skp_rekapitulasi_penilaian.skp_kelima,skp_rekapitulasi_penilaian.skp_keenam,"+
                        "skp_rekapitulasi_penilaian.kesimpulan,skp_rekapitulasi_penilaian.rekomendasi,skp_penilaian.nomor_penilaian,skp_penilaian.tanggal as tanggal_penilaian,"+
                        "penilai_pengkajian.nama as nama_penilai_pengkajian,skp_penilaian.keterangan,count(skp_detail_penilaian.kode_kriteria) as dinilai,"+
                        "sum(if(skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya from skp_rekapitulasi_penilaian "+
                        "inner join pegawai as penilai on penilai.nik=skp_rekapitulasi_penilaian.nik_penilai "+
                        "inner join pegawai as dinilai on dinilai.nik=skp_rekapitulasi_penilaian.nik_dinilai "+
                        "inner join skp_detail_rekapitulasi_penilaian on skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=skp_rekapitulasi_penilaian.nomor_rekapitulasi "+
                        "inner join skp_penilaian on skp_penilaian.nomor_penilaian=skp_detail_rekapitulasi_penilaian.nomor_penilaian "+
                        "inner join pegawai as penilai_pengkajian on penilai_pengkajian.nik=skp_penilaian.nik_penilai "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "where skp_rekapitulasi_penilaian.nomor_rekapitulasi='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"' "+
                        "group by skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_penilaian.nomor_penilaian order by skp_penilaian.tanggal",param
                    )){
                        File f = new File("./report/rptFormulirSKPRekapitulasiPenilaianPegawaiTTE.pdf");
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
                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+" Tanggal "+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString().substring(0,10))+"," +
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
                                    try (FileOutputStream fos = new FileOutputStream(new File("SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                        fos.write(fileBytes);
                                        WindowPhrase.dispose();
                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                        Desktop.getDesktop().browse(new File("SKPRekapitulasiPenilaianPegawai"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rekapitulasi terlebih dahulu..!!!!");
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isMenu();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data yang mau ditampilkan...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SKPRekapitulasiPenilaianPegawai dialog = new SKPRekapitulasiPenilaianPegawai(new javax.swing.JFrame(), true);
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
    private widget.Button BtnAll;
    private widget.Button BtnAllPengkajian;
    private widget.Button BtnBatal;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnCariPengkajian;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDinilai;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPenilai;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.CekBox ChkAccor;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormMenu;
    private widget.TextBox KdDinilai;
    private widget.TextBox KdPenilai;
    private widget.TextArea Kesimpulan;
    private widget.Label LCount;
    private widget.Label LSasaran1;
    private widget.Label LSasaran2;
    private widget.Label LSasaran3;
    private widget.Label LSasaran4;
    private widget.Label LSasaran5;
    private widget.Label LSasaran6;
    private widget.Label LTotal;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnFormulir;
    private widget.MenuItem MnFormulirESign;
    private widget.MenuItem MnFormulirSertisign;
    private widget.TextBox NmDinilai;
    private widget.TextBox NmPenilai;
    private widget.TextBox NoRekapitulasi;
    private widget.PanelBiasa PanelAccor;
    private widget.PasswordBox Phrase;
    private widget.TextArea Rekomendasi;
    private widget.TextBox SKP1;
    private widget.TextBox SKP2;
    private widget.TextBox SKP3;
    private widget.TextBox SKP4;
    private widget.TextBox SKP5;
    private widget.TextBox SKP6;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollPengkajian;
    private widget.TextBox TCari;
    private widget.TextBox TCariPengkajian;
    private widget.TextBox TNamaDinilaiData;
    private widget.TextBox TNoRekapData;
    private widget.TabPane TabRawat;
    private widget.Tanggal TanggalRekap;
    private widget.TextBox URLSertisign;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.Label icLabel1;
    private widget.Label icLabel10;
    private widget.Label icLabel11;
    private widget.Label icLabel12;
    private widget.Label icLabel13;
    private widget.Label icLabel14;
    private widget.Label icLabel15;
    private widget.Label icLabel16;
    private widget.Label icLabel17;
    private widget.Label icLabel18;
    private widget.Label icLabel19;
    private widget.Label icLabel2;
    private widget.Label icLabel20;
    private widget.Label icLabel21;
    private widget.Label icLabel22;
    private widget.Label icLabel23;
    private widget.Label icLabel3;
    private widget.Label icLabel4;
    private widget.Label icLabel5;
    private widget.Label icLabel6;
    private widget.Label icLabel7;
    private widget.Label icLabel8;
    private widget.Label icLabel9;
    private javax.swing.JSeparator icSep1;
    private javax.swing.JSeparator icSep2;
    private javax.swing.JSeparator icSep3;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabelRekapData;
    private widget.PopupMenu jPopupMenu1;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollItemData;
    private widget.ScrollPane scrollKesimpulan;
    private widget.ScrollPane scrollRekomendasi;
    private widget.Table tbItemData;
    private widget.Table tbObat;
    private widget.Table tbPengkajian;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                "select skp_rekapitulasi_penilaian.nomor_rekapitulasi,skp_rekapitulasi_penilaian.tanggal,skp_rekapitulasi_penilaian.nik_penilai,penilai.nama as nama_penilai,"+
                "skp_rekapitulasi_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,skp_rekapitulasi_penilaian.skp_pertama,skp_rekapitulasi_penilaian.skp_kedua,"+
                "skp_rekapitulasi_penilaian.skp_ketiga,skp_rekapitulasi_penilaian.skp_keempat,skp_rekapitulasi_penilaian.skp_kelima,skp_rekapitulasi_penilaian.skp_keenam,"+
                "skp_rekapitulasi_penilaian.kesimpulan,skp_rekapitulasi_penilaian.rekomendasi from skp_rekapitulasi_penilaian "+
                "inner join pegawai as penilai on penilai.nik=skp_rekapitulasi_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_rekapitulasi_penilaian.nik_dinilai "+
                "where skp_rekapitulasi_penilaian.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (skp_rekapitulasi_penilaian.nomor_rekapitulasi like ? or "+
                "skp_rekapitulasi_penilaian.nik_penilai like ? or penilai.nama like ? or skp_rekapitulasi_penilaian.nik_dinilai like ? or dinilai.nama like ? or "+
                "skp_rekapitulasi_penilaian.kesimpulan like ?) ")+"order by skp_rekapitulasi_penilaian.tanggal");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText().trim()+"%");
                    ps.setString(6,"%"+TCari.getText().trim()+"%");
                    ps.setString(7,"%"+TCari.getText().trim()+"%");
                    ps.setString(8,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("nomor_rekapitulasi"),rs.getString("tanggal"),rs.getString("nik_penilai"),rs.getString("nama_penilai"),
                        rs.getString("nik_dinilai"),rs.getString("nama_dinilai"),rs.getString("skp_pertama"),rs.getString("skp_kedua"),
                        rs.getString("skp_ketiga"),rs.getString("skp_keempat"),rs.getString("skp_kelima"),rs.getString("skp_keenam"),
                        rs.getString("kesimpulan"),rs.getString("rekomendasi")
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

    private void tampilPengkajian() {
        nomordipilih="";
        for(i=tbPengkajian.getRowCount()-1;i>=0;i--){
            if(tbPengkajian.getValueAt(i,0).toString().equals("true")){
                nomordipilih=nomordipilih+"|"+tbPengkajian.getValueAt(i,1).toString()+"|";
            }else{
                tabModePengkajian.removeRow(i);
            }
        }
        try{
            ps=koneksi.prepareStatement(
                "select skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,pegawai.nama,skp_penilaian.keterangan,"+
                "sum(if(skp_kategori_penilaian.sasaran='1' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya1,sum(if(skp_kategori_penilaian.sasaran='1',1,0)) as dinilai1,"+
                "sum(if(skp_kategori_penilaian.sasaran='2' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya2,sum(if(skp_kategori_penilaian.sasaran='2',1,0)) as dinilai2,"+
                "sum(if(skp_kategori_penilaian.sasaran='3' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya3,sum(if(skp_kategori_penilaian.sasaran='3',1,0)) as dinilai3,"+
                "sum(if(skp_kategori_penilaian.sasaran='4' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya4,sum(if(skp_kategori_penilaian.sasaran='4',1,0)) as dinilai4,"+
                "sum(if(skp_kategori_penilaian.sasaran='5' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya5,sum(if(skp_kategori_penilaian.sasaran='5',1,0)) as dinilai5,"+
                "sum(if(skp_kategori_penilaian.sasaran='6' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya6,sum(if(skp_kategori_penilaian.sasaran='6',1,0)) as dinilai6 "+
                "from skp_penilaian inner join pegawai on pegawai.nik=skp_penilaian.nik_penilai "+
                "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                "where skp_penilaian.status='Proses Penilaian' and skp_penilaian.nik_dinilai=? "+
                (TCariPengkajian.getText().trim().equals("")?"":"and (skp_penilaian.nomor_penilaian like ? or skp_penilaian.nik_penilai like ? "+
                "or pegawai.nama like ? or skp_penilaian.keterangan like ?) ")+
                "group by skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,pegawai.nama,skp_penilaian.keterangan order by skp_penilaian.tanggal"
            );
            try {
                ps.setString(1,KdDinilai.getText());
                if(!TCariPengkajian.getText().trim().equals("")){
                    ps.setString(2,"%"+TCariPengkajian.getText().trim()+"%");
                    ps.setString(3,"%"+TCariPengkajian.getText().trim()+"%");
                    ps.setString(4,"%"+TCariPengkajian.getText().trim()+"%");
                    ps.setString(5,"%"+TCariPengkajian.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    if(!nomordipilih.contains("|"+rs.getString("nomor_penilaian")+"|")){
                        ya1=rs.getInt("ya1");ya2=rs.getInt("ya2");ya3=rs.getInt("ya3");ya4=rs.getInt("ya4");ya5=rs.getInt("ya5");ya6=rs.getInt("ya6");
                        dinilai1=rs.getInt("dinilai1");dinilai2=rs.getInt("dinilai2");dinilai3=rs.getInt("dinilai3");
                        dinilai4=rs.getInt("dinilai4");dinilai5=rs.getInt("dinilai5");dinilai6=rs.getInt("dinilai6");
                        tabModePengkajian.addRow(new Object[]{
                            false,rs.getString("nomor_penilaian"),rs.getString("tanggal"),rs.getString("nik_penilai"),rs.getString("nama"),rs.getString("keterangan"),ya1,dinilai1,ya2,dinilai2,ya3,dinilai3,ya4,dinilai4,
                            ya5,dinilai5,ya6,dinilai6,(ya1+ya2+ya3+ya4+ya5+ya6),((dinilai1+dinilai2+dinilai3+dinilai4+dinilai5+dinilai6)-(ya1+ya2+ya3+ya4+ya5+ya6)),(dinilai1+dinilai2+dinilai3+dinilai4+dinilai5+dinilai6)
                        });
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
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }

    private void hitung() {
        ya1=0;ya2=0;ya3=0;ya4=0;ya5=0;ya6=0;
        dinilai1=0;dinilai2=0;dinilai3=0;dinilai4=0;dinilai5=0;dinilai6=0;
        for(i=0;i<tbPengkajian.getRowCount();i++){
            if(tbPengkajian.getValueAt(i,0).toString().equals("true")){
                ya1=ya1+Integer.parseInt(tbPengkajian.getValueAt(i,6).toString());
                dinilai1=dinilai1+Integer.parseInt(tbPengkajian.getValueAt(i,7).toString());
                ya2=ya2+Integer.parseInt(tbPengkajian.getValueAt(i,8).toString());
                dinilai2=dinilai2+Integer.parseInt(tbPengkajian.getValueAt(i,9).toString());
                ya3=ya3+Integer.parseInt(tbPengkajian.getValueAt(i,10).toString());
                dinilai3=dinilai3+Integer.parseInt(tbPengkajian.getValueAt(i,11).toString());
                ya4=ya4+Integer.parseInt(tbPengkajian.getValueAt(i,12).toString());
                dinilai4=dinilai4+Integer.parseInt(tbPengkajian.getValueAt(i,13).toString());
                ya5=ya5+Integer.parseInt(tbPengkajian.getValueAt(i,14).toString());
                dinilai5=dinilai5+Integer.parseInt(tbPengkajian.getValueAt(i,15).toString());
                ya6=ya6+Integer.parseInt(tbPengkajian.getValueAt(i,16).toString());
                dinilai6=dinilai6+Integer.parseInt(tbPengkajian.getValueAt(i,17).toString());
            }
        }
        SKP1.setText(dinilai1==0?"-":String.valueOf(Math.round(ya1*1000.0/dinilai1)/10.0));
        SKP2.setText(dinilai2==0?"-":String.valueOf(Math.round(ya2*1000.0/dinilai2)/10.0));
        SKP3.setText(dinilai3==0?"-":String.valueOf(Math.round(ya3*1000.0/dinilai3)/10.0));
        SKP4.setText(dinilai4==0?"-":String.valueOf(Math.round(ya4*1000.0/dinilai4)/10.0));
        SKP5.setText(dinilai5==0?"-":String.valueOf(Math.round(ya5*1000.0/dinilai5)/10.0));
        SKP6.setText(dinilai6==0?"-":String.valueOf(Math.round(ya6*1000.0/dinilai6)/10.0));
        LSasaran1.setText("Mengidentifikasi Pasien Dengan Benar ("+ya1+"/"+dinilai1+")");
        LSasaran2.setText("Meningkatkan Komunikasi Efektif ("+ya2+"/"+dinilai2+")");
        LSasaran3.setText("Keamanan Obat Yang Harus Diwaspadai ("+ya3+"/"+dinilai3+")");
        LSasaran4.setText("Tepat Lokasi, Prosedur dan Pasien Operasi ("+ya4+"/"+dinilai4+")");
        LSasaran5.setText("Mengurangi Risiko Infeksi ("+ya5+"/"+dinilai5+")");
        LSasaran6.setText("Mengurangi Risiko Cedera Akibat Jatuh ("+ya6+"/"+dinilai6+")");
        if((dinilai1+dinilai2+dinilai3+dinilai4+dinilai5+dinilai6)==0){
            LTotal.setText("-");
        }else{
            jml=0;
            if((dinilai1>0)&&(ya1<dinilai1)){
                jml++;
            }
            if((dinilai2>0)&&(ya2<dinilai2)){
                jml++;
            }
            if((dinilai3>0)&&(ya3<dinilai3)){
                jml++;
            }
            if((dinilai4>0)&&(ya4<dinilai4)){
                jml++;
            }
            if((dinilai5>0)&&(ya5<dinilai5)){
                jml++;
            }
            if((dinilai6>0)&&(ya6<dinilai6)){
                jml++;
            }
            LTotal.setText(
                (ya1+ya2+ya3+ya4+ya5+ya6)+" Ya dari "+(dinilai1+dinilai2+dinilai3+dinilai4+dinilai5+dinilai6)+" kriteria dinilai = "+
                (Math.round((ya1+ya2+ya3+ya4+ya5+ya6)*1000.0/(dinilai1+dinilai2+dinilai3+dinilai4+dinilai5+dinilai6))/10.0)+" %"+
                (jml==0?", semua sasaran yang dinilai mencapai target 100 %":", "+jml+" sasaran belum mencapai target 100 %")
            );
        }
    }

    private void emptTeks() {
        KdDinilai.setText("");
        NmDinilai.setText("");
        TCariPengkajian.setText("");
        Kesimpulan.setText("");
        Rekomendasi.setText("");
        Valid.tabelKosong(tabModePengkajian);
        SKP1.setText("");
        SKP2.setText("");
        SKP3.setText("");
        SKP4.setText("");
        SKP5.setText("");
        SKP6.setText("");
        LSasaran1.setText("Mengidentifikasi Pasien Dengan Benar");
        LSasaran2.setText("Meningkatkan Komunikasi Efektif");
        LSasaran3.setText("Keamanan Obat Yang Harus Diwaspadai");
        LSasaran4.setText("Tepat Lokasi, Prosedur dan Pasien Operasi");
        LSasaran5.setText("Mengurangi Risiko Infeksi");
        LSasaran6.setText("Mengurangi Risiko Cedera Akibat Jatuh");
        LTotal.setText("-");
        TanggalRekap.setDate(new Date());
        TabRawat.setSelectedIndex(0);
        Valid.autoNomer3(
            "select ifnull(MAX(CONVERT(RIGHT(skp_rekapitulasi_penilaian.nomor_rekapitulasi,3),signed)),0) from skp_rekapitulasi_penilaian where left(skp_rekapitulasi_penilaian.tanggal,10)='"+Valid.SetTgl(TanggalRekap.getSelectedItem()+"")+"' ",
            "SKP"+TanggalRekap.getSelectedItem().toString().substring(6,10)+TanggalRekap.getSelectedItem().toString().substring(3,5)+TanggalRekap.getSelectedItem().toString().substring(0,2),4,NoRekapitulasi
        );
        NoRekapitulasi.requestFocus();
    }

    private void getData() {
        if((ceksukses==false)&&(tbObat.getSelectedRow()!= -1)){
            NoRekapitulasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            KdDinilai.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            NmDinilai.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Kesimpulan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            Rekomendasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            TCariPengkajian.setText("");
            if(!TNoRekapData.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString())){
                tampilData();
            }
            Valid.tabelKosong(tabModePengkajian);
            for(i=0;i<tbItemData.getRowCount();i++){
                tabModePengkajian.addRow(new Object[]{
                    true,tbItemData.getValueAt(i,0),tbItemData.getValueAt(i,1),tbItemData.getValueAt(i,2),tbItemData.getValueAt(i,3),tbItemData.getValueAt(i,4),
                    tbItemData.getValueAt(i,5),tbItemData.getValueAt(i,6),tbItemData.getValueAt(i,7),tbItemData.getValueAt(i,8),tbItemData.getValueAt(i,9),
                    tbItemData.getValueAt(i,10),tbItemData.getValueAt(i,11),tbItemData.getValueAt(i,12),tbItemData.getValueAt(i,13),tbItemData.getValueAt(i,14),
                    tbItemData.getValueAt(i,15),tbItemData.getValueAt(i,16),tbItemData.getValueAt(i,17),tbItemData.getValueAt(i,18),tbItemData.getValueAt(i,19)
                });
            }
            Valid.SetTgl2(TanggalRekap,tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            hitung();
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(470,HEIGHT));
            FormMenu.setVisible(true);
            scrollItemData.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormMenu.setVisible(false);
            scrollItemData.setVisible(false);
            ChkAccor.setVisible(true);
        }
    }

    private void tampilData() {
        if((ceksukses==false)&&(tbObat.getSelectedRow()!= -1)){
            TNoRekapData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNamaDinilaiData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            try {
                Valid.tabelKosong(tabModeDetail);
                ps=koneksi.prepareStatement(
                    "select skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,pegawai.nama,skp_penilaian.keterangan,"+
                    "sum(if(skp_kategori_penilaian.sasaran='1' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya1,sum(if(skp_kategori_penilaian.sasaran='1',1,0)) as dinilai1,"+
                    "sum(if(skp_kategori_penilaian.sasaran='2' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya2,sum(if(skp_kategori_penilaian.sasaran='2',1,0)) as dinilai2,"+
                    "sum(if(skp_kategori_penilaian.sasaran='3' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya3,sum(if(skp_kategori_penilaian.sasaran='3',1,0)) as dinilai3,"+
                    "sum(if(skp_kategori_penilaian.sasaran='4' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya4,sum(if(skp_kategori_penilaian.sasaran='4',1,0)) as dinilai4,"+
                    "sum(if(skp_kategori_penilaian.sasaran='5' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya5,sum(if(skp_kategori_penilaian.sasaran='5',1,0)) as dinilai5,"+
                    "sum(if(skp_kategori_penilaian.sasaran='6' and skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya6,sum(if(skp_kategori_penilaian.sasaran='6',1,0)) as dinilai6 "+
                    "from skp_detail_rekapitulasi_penilaian inner join skp_penilaian on skp_penilaian.nomor_penilaian=skp_detail_rekapitulasi_penilaian.nomor_penilaian "+
                    "inner join pegawai on pegawai.nik=skp_penilaian.nik_penilai inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                    "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                    "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                    "where skp_detail_rekapitulasi_penilaian.nomor_rekapitulasi=? "+
                    "group by skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,pegawai.nama,skp_penilaian.keterangan order by skp_penilaian.tanggal"
                );
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        ya1=rs.getInt("ya1");ya2=rs.getInt("ya2");ya3=rs.getInt("ya3");ya4=rs.getInt("ya4");ya5=rs.getInt("ya5");ya6=rs.getInt("ya6");
                        dinilai1=rs.getInt("dinilai1");dinilai2=rs.getInt("dinilai2");dinilai3=rs.getInt("dinilai3");
                        dinilai4=rs.getInt("dinilai4");dinilai5=rs.getInt("dinilai5");dinilai6=rs.getInt("dinilai6");
                        tabModeDetail.addRow(new Object[]{
                            rs.getString("nomor_penilaian"),rs.getString("tanggal"),rs.getString("nik_penilai"),rs.getString("nama"),rs.getString("keterangan"),
                            ya1,dinilai1,ya2,dinilai2,ya3,dinilai3,ya4,dinilai4,ya5,dinilai5,ya6,dinilai6,(ya1+ya2+ya3+ya4+ya5+ya6),
                            ((dinilai1+dinilai2+dinilai3+dinilai4+dinilai5+dinilai6)-(ya1+ya2+ya3+ya4+ya5+ya6)),(dinilai1+dinilai2+dinilai3+dinilai4+dinilai5+dinilai6)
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
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getskp_rekapitulasi_penilaian());
        BtnHapus.setEnabled(akses.getskp_rekapitulasi_penilaian());
        BtnEdit.setEnabled(akses.getskp_rekapitulasi_penilaian());
        if(akses.getjml2()>=1){
            KdPenilai.setEditable(false);
            BtnPenilai.setEnabled(false);
            KdPenilai.setText(akses.getkode());
            NmPenilai.setText(Sequel.CariPegawai(KdPenilai.getText()));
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
        if(pegawai!=null){
            pegawai.dispose();
        }
        super.dispose();
    }
}
