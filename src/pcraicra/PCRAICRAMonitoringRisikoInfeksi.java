package pcraicra;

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
import java.util.Objects;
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
import kepegawaian.DlgCariPegawai;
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
public final class PCRAICRAMonitoringRisikoInfeksi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeItem,tabModeItemData;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String json="",emailpenandatangan="";
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,jml=0,index=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private StringBuilder htmlContent;
    private String finger="";
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode response;
    private FileReader myObj;
    private boolean[] pilih;
    private String[] kode,nama,hasil,ket,tindakan,pic;
    private PCRAICRACariICRA cariicra;
    private PCRAICRAItemMonitoringInfeksi itemmonitoring;
    private DlgCariPegawai pegawai;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public PCRAICRAMonitoringRisikoInfeksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.Monitoring","No.ICRA","Nama Proyek","Lokasi Proyek","Pelaksana","Kelas ICRA","Perlu Izin","Keputusan Pengkajian",
                "Persyaratan Pengkajian","Tgl.Monitoring","Lokasi Pengukuran","Partikel PM2.5","Tek.Diferensial","Suhu","Kelembapan",
                "Temuan","Tindak Lanjut","Kesimpulan","Pengawas","NIP PPI","Tim PPI"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 21; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(95);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(60);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(200);
            }else if(i==9){
                column.setPreferredWidth(125);
            }else if(i==10){
                column.setPreferredWidth(130);
            }else if(i==11){
                column.setPreferredWidth(80);
            }else if(i==12){
                column.setPreferredWidth(85);
            }else if(i==13){
                column.setPreferredWidth(50);
            }else if(i==14){
                column.setPreferredWidth(70);
            }else if(i==15){
                column.setPreferredWidth(200);
            }else if(i==16){
                column.setPreferredWidth(200);
            }else if(i==17){
                column.setPreferredWidth(130);
            }else if(i==18){
                column.setPreferredWidth(120);
            }else if(i==19){
                column.setPreferredWidth(90);
            }else if(i==20){
                column.setPreferredWidth(140);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeItemData=new DefaultTableModel(null,new Object[]{
                "Kode","Item Monitoring","Hasil","Keterangan","Tindakan Koreksi","PIC"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbItemData.setModel(tabModeItemData);
        tbItemData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItemData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (i = 0; i < 6; i++) {
            TableColumn column = tbItemData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(320);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(200);
            }else if(i==5){
                column.setPreferredWidth(150);
            }
        }
        tbItemData.setDefaultRenderer(Object.class, new WarnaTable());

        ChkAccor.setSelected(false);
        isMenu();

        tabModeItem=new DefaultTableModel(null,new Object[]{
                "P","Kode","Item Monitoring","Hasil","Keterangan","Tindakan Koreksi","PIC"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0||colIndex==3||colIndex==4||colIndex==5||colIndex==6) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };

        tbItem.setModel(tabModeItem);
        tbItem.putClientProperty("terminateEditOnFocusLost",Boolean.TRUE);
        tbItem.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItem.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 7; i++) {
            TableColumn column = tbItem.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==2){
                column.setPreferredWidth(390);
            }else if(i==3){
                column.setPreferredWidth(80);
                column.setCellEditor(new javax.swing.DefaultCellEditor(new javax.swing.JComboBox(new String[]{"Sesuai","Tidak Sesuai","Tidak Berlaku"})));
            }else if(i==4){
                column.setPreferredWidth(200);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(150);
            }
        }
        tbItem.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        TCariItem.setDocument(new batasInput((int)100).getKata(TCariItem));
        NoMonitoring.setDocument(new batasInput((int)20).getKata(NoMonitoring));
        LokasiPengukuran.setDocument(new batasInput((int)100).getKata(LokasiPengukuran));
        Partikel.setDocument(new batasInput((int)10).getKata(Partikel));
        TekananDiferensial.setDocument(new batasInput((int)10).getKata(TekananDiferensial));
        Suhu.setDocument(new batasInput((int)10).getKata(Suhu));
        Kelembapan.setDocument(new batasInput((int)10).getKata(Kelembapan));
        Temuan.setDocument(new batasInput((int)250).getKata(Temuan));
        TindakLanjut.setDocument(new batasInput((int)250).getKata(TindakLanjut));
        PengawasPelaksana.setDocument(new batasInput((int)50).getKata(PengawasPelaksana));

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
        NoMonitoring = new widget.TextBox();
        icLabel2 = new widget.Label();
        TanggalMonitoring = new widget.Tanggal();
        icLabel3 = new widget.Label();
        NoICRA = new widget.TextBox();
        BtnICRA = new widget.Button();
        icLabel4 = new widget.Label();
        NamaProyek = new widget.TextBox();
        icLabel5 = new widget.Label();
        LokasiProyek = new widget.TextBox();
        icLabel6 = new widget.Label();
        Pelaksana = new widget.TextBox();
        icLabel7 = new widget.Label();
        NamaKewaspadaan = new widget.TextBox();
        icLabel8 = new widget.Label();
        PerluIzin = new widget.TextBox();
        icLabel9 = new widget.Label();
        KeputusanPengkajian = new widget.TextBox();
        icLabel10 = new widget.Label();
        PersyaratanPengkajian = new widget.TextBox();
        icSep1 = new javax.swing.JSeparator();
        icLabel11 = new widget.Label();
        ScrollItem = new widget.ScrollPane();
        tbItem = new widget.Table();
        icLabelCariItem = new widget.Label();
        TCariItem = new widget.TextBox();
        BtnCariItem = new widget.Button();
        BtnAllItem = new widget.Button();
        BtnTambahItem = new widget.Button();
        icSep2 = new javax.swing.JSeparator();
        icLabel12 = new widget.Label();
        LokasiPengukuran = new widget.TextBox();
        icLabel13 = new widget.Label();
        icLabel14 = new widget.Label();
        Partikel = new widget.TextBox();
        icLabel15 = new widget.Label();
        icLabel16 = new widget.Label();
        TekananDiferensial = new widget.TextBox();
        icLabel17 = new widget.Label();
        icLabel18 = new widget.Label();
        Suhu = new widget.TextBox();
        icLabel19 = new widget.Label();
        icLabel20 = new widget.Label();
        Kelembapan = new widget.TextBox();
        icLabel21 = new widget.Label();
        icSep3 = new javax.swing.JSeparator();
        icLabel22 = new widget.Label();
        Temuan = new widget.TextBox();
        icLabel23 = new widget.Label();
        TindakLanjut = new widget.TextBox();
        icLabel24 = new widget.Label();
        Kesimpulan = new widget.ComboBox();
        icLabel25 = new widget.Label();
        icSep4 = new javax.swing.JSeparator();
        icLabel26 = new widget.Label();
        KodePPI = new widget.TextBox();
        icLabel27 = new widget.Label();
        NamaPPI = new widget.TextBox();
        BtnPPI = new widget.Button();
        icLabel28 = new widget.Label();
        PengawasPelaksana = new widget.TextBox();
        icLabel30 = new widget.Label();
        icLabel31 = new widget.Label();
        NoPCRA = new widget.TextBox();
        icLabel32 = new widget.Label();
        icLabel33 = new widget.Label();
        icLabel34 = new widget.Label();
        icLabel35 = new widget.Label();
        icLabel36 = new widget.Label();
        icLabel37 = new widget.Label();
        icLabel38 = new widget.Label();
        icLabel39 = new widget.Label();
        icLabel40 = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormMenu = new widget.PanelBiasa();
        jLabelMonitoringData = new widget.Label();
        TNoMonitoringData = new widget.TextBox();
        TNamaProyekData = new widget.TextBox();
        scrollRelasiData = new widget.ScrollPane();
        FormRelasiData = new widget.PanelBiasa();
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
        MnFormulir.setText("Formulir Monitoring ICRA");
        MnFormulir.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulir.setName("MnFormulir"); // NOI18N
        MnFormulir.setPreferredSize(new java.awt.Dimension(190, 26));
        MnFormulir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnFormulirActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnFormulir);

        MnFormulirESign.setBackground(new java.awt.Color(255, 255, 254));
        MnFormulirESign.setForeground(new java.awt.Color(50, 50, 50));
        MnFormulirESign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnFormulirESign.setText("Formulir Monitoring ICRA PDF E-Sign");
        MnFormulirESign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulirESign.setName("MnFormulirESign"); // NOI18N
        MnFormulirESign.setPreferredSize(new java.awt.Dimension(235, 26));
        MnFormulirESign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnFormulirESignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnFormulirESign);

        MnFormulirSertisign.setBackground(new java.awt.Color(255, 255, 254));
        MnFormulirSertisign.setForeground(new java.awt.Color(50, 50, 50));
        MnFormulirSertisign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnFormulirSertisign.setText("Formulir Monitoring ICRA PDF Sertisign");
        MnFormulirSertisign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulirSertisign.setName("MnFormulirSertisign"); // NOI18N
        MnFormulirSertisign.setPreferredSize(new java.awt.Dimension(255, 26));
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Pengendalian Infeksi/ICRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(870, 673));
        FormInput.setLayout(null);

        icLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel1.setText("No.Monitoring");
        icLabel1.setName("icLabel1"); // NOI18N
        FormInput.add(icLabel1);
        icLabel1.setBounds(15, 10, 105, 23);

        NoMonitoring.setHighlighter(null);
        NoMonitoring.setName("NoMonitoring"); // NOI18N
        NoMonitoring.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoMonitoringKeyPressed(evt);
            }
        });
        FormInput.add(NoMonitoring);
        NoMonitoring.setBounds(94, 10, 120, 23);

        icLabel2.setText("Tanggal :");
        icLabel2.setName("icLabel2"); // NOI18N
        FormInput.add(icLabel2);
        icLabel2.setBounds(223, 10, 60, 23);

        TanggalMonitoring.setForeground(new java.awt.Color(50, 70, 50));
        TanggalMonitoring.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-12-2026 13:32:25" }));
        TanggalMonitoring.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TanggalMonitoring.setName("TanggalMonitoring"); // NOI18N
        TanggalMonitoring.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalMonitoringKeyPressed(evt);
            }
        });
        FormInput.add(TanggalMonitoring);
        TanggalMonitoring.setBounds(287, 10, 140, 23);

        icLabel3.setText("No.ICRA :");
        icLabel3.setName("icLabel3"); // NOI18N
        FormInput.add(icLabel3);
        icLabel3.setBounds(439, 10, 62, 23);

        NoICRA.setEditable(false);
        NoICRA.setHighlighter(null);
        NoICRA.setName("NoICRA"); // NOI18N
        NoICRA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoICRAKeyPressed(evt);
            }
        });
        FormInput.add(NoICRA);
        NoICRA.setBounds(505, 10, 120, 23);

        BtnICRA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnICRA.setMnemonic('2');
        BtnICRA.setToolTipText("Alt+2");
        BtnICRA.setName("BtnICRA"); // NOI18N
        BtnICRA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnICRAActionPerformed(evt);
            }
        });
        BtnICRA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnICRAKeyPressed(evt);
            }
        });
        FormInput.add(BtnICRA);
        BtnICRA.setBounds(628, 10, 28, 23);

        icLabel4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel4.setText("Nama Proyek");
        icLabel4.setName("icLabel4"); // NOI18N
        FormInput.add(icLabel4);
        icLabel4.setBounds(15, 40, 105, 23);

        NamaProyek.setEditable(false);
        NamaProyek.setHighlighter(null);
        NamaProyek.setName("NamaProyek"); // NOI18N
        FormInput.add(NamaProyek);
        NamaProyek.setBounds(90, 40, 395, 23);

        icLabel5.setText("Lokasi :");
        icLabel5.setName("icLabel5"); // NOI18N
        FormInput.add(icLabel5);
        icLabel5.setBounds(500, 40, 50, 23);

        LokasiProyek.setEditable(false);
        LokasiProyek.setHighlighter(null);
        LokasiProyek.setName("LokasiProyek"); // NOI18N
        FormInput.add(LokasiProyek);
        LokasiProyek.setBounds(554, 40, 300, 23);

        icLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel6.setText("Pelaksana");
        icLabel6.setName("icLabel6"); // NOI18N
        FormInput.add(icLabel6);
        icLabel6.setBounds(15, 70, 75, 23);

        Pelaksana.setEditable(false);
        Pelaksana.setHighlighter(null);
        Pelaksana.setName("Pelaksana"); // NOI18N
        FormInput.add(Pelaksana);
        Pelaksana.setBounds(75, 70, 370, 23);

        icLabel7.setText("Kelas ICRA :");
        icLabel7.setName("icLabel7"); // NOI18N
        FormInput.add(icLabel7);
        icLabel7.setBounds(455, 70, 80, 23);

        NamaKewaspadaan.setEditable(false);
        NamaKewaspadaan.setHighlighter(null);
        NamaKewaspadaan.setName("NamaKewaspadaan"); // NOI18N
        FormInput.add(NamaKewaspadaan);
        NamaKewaspadaan.setBounds(539, 70, 170, 23);

        icLabel8.setText("Perlu Izin :");
        icLabel8.setName("icLabel8"); // NOI18N
        FormInput.add(icLabel8);
        icLabel8.setBounds(720, 70, 70, 23);

        PerluIzin.setEditable(false);
        PerluIzin.setHighlighter(null);
        PerluIzin.setName("PerluIzin"); // NOI18N
        FormInput.add(PerluIzin);
        PerluIzin.setBounds(794, 70, 60, 23);

        icLabel9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel9.setText("Keputusan");
        icLabel9.setName("icLabel9"); // NOI18N
        FormInput.add(icLabel9);
        icLabel9.setBounds(15, 100, 80, 23);

        KeputusanPengkajian.setEditable(false);
        KeputusanPengkajian.setHighlighter(null);
        KeputusanPengkajian.setName("KeputusanPengkajian"); // NOI18N
        FormInput.add(KeputusanPengkajian);
        KeputusanPengkajian.setBounds(77, 100, 208, 23);

        icLabel10.setText("Persyaratan :");
        icLabel10.setName("icLabel10"); // NOI18N
        FormInput.add(icLabel10);
        icLabel10.setBounds(285, 100, 95, 23);

        PersyaratanPengkajian.setEditable(false);
        PersyaratanPengkajian.setHighlighter(null);
        PersyaratanPengkajian.setName("PersyaratanPengkajian"); // NOI18N
        FormInput.add(PersyaratanPengkajian);
        PersyaratanPengkajian.setBounds(384, 100, 470, 23);

        icSep1.setBackground(new java.awt.Color(239, 244, 234));
        icSep1.setForeground(new java.awt.Color(239, 244, 234));
        icSep1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep1.setName("icSep1"); // NOI18N
        FormInput.add(icSep1);
        icSep1.setBounds(0, 130, 880, 1);

        icLabel11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel11.setText("I. CHECKLIST KEPATUHAN PENGENDALIAN");
        icLabel11.setName("icLabel11"); // NOI18N
        FormInput.add(icLabel11);
        icLabel11.setBounds(15, 130, 500, 23);

        ScrollItem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 253)));
        ScrollItem.setName("ScrollItem"); // NOI18N
        ScrollItem.setOpaque(true);

        tbItem.setName("tbItem"); // NOI18N
        ScrollItem.setViewportView(tbItem);

        FormInput.add(ScrollItem);
        ScrollItem.setBounds(40, 150, 814, 273);

        icLabelCariItem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabelCariItem.setText("Key Word");
        icLabelCariItem.setName("icLabelCariItem"); // NOI18N
        FormInput.add(icLabelCariItem);
        icLabelCariItem.setBounds(40, 430, 62, 23);

        TCariItem.setHighlighter(null);
        TCariItem.setName("TCariItem"); // NOI18N
        TCariItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariItemKeyPressed(evt);
            }
        });
        FormInput.add(TCariItem);
        TCariItem.setBounds(98, 430, 660, 23);

        BtnCariItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariItem.setMnemonic('1');
        BtnCariItem.setToolTipText("Alt+1");
        BtnCariItem.setName("BtnCariItem"); // NOI18N
        BtnCariItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariItemActionPerformed(evt);
            }
        });
        BtnCariItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariItemKeyPressed(evt);
            }
        });
        FormInput.add(BtnCariItem);
        BtnCariItem.setBounds(762, 430, 28, 23);

        BtnAllItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAllItem.setMnemonic('2');
        BtnAllItem.setToolTipText("Alt+2");
        BtnAllItem.setName("BtnAllItem"); // NOI18N
        BtnAllItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllItemActionPerformed(evt);
            }
        });
        BtnAllItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllItemKeyPressed(evt);
            }
        });
        FormInput.add(BtnAllItem);
        BtnAllItem.setBounds(794, 430, 28, 23);

        BtnTambahItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        BtnTambahItem.setMnemonic('3');
        BtnTambahItem.setToolTipText("Alt+3");
        BtnTambahItem.setName("BtnTambahItem"); // NOI18N
        BtnTambahItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahItemActionPerformed(evt);
            }
        });
        FormInput.add(BtnTambahItem);
        BtnTambahItem.setBounds(826, 430, 28, 23);

        icSep2.setBackground(new java.awt.Color(239, 244, 234));
        icSep2.setForeground(new java.awt.Color(239, 244, 234));
        icSep2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep2.setName("icSep2"); // NOI18N
        FormInput.add(icSep2);
        icSep2.setBounds(0, 460, 880, 1);

        icLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel12.setText("II. PENGUKURAN KUALITAS UDARA (OPSIONAL)");
        icLabel12.setName("icLabel12"); // NOI18N
        FormInput.add(icLabel12);
        icLabel12.setBounds(15, 460, 500, 23);

        LokasiPengukuran.setHighlighter(null);
        LokasiPengukuran.setName("LokasiPengukuran"); // NOI18N
        LokasiPengukuran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LokasiPengukuranKeyPressed(evt);
            }
        });
        FormInput.add(LokasiPengukuran);
        LokasiPengukuran.setBounds(107, 480, 170, 23);

        icLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel13.setText("Lokasi Ukur");
        icLabel13.setName("icLabel13"); // NOI18N
        FormInput.add(icLabel13);
        icLabel13.setBounds(40, 480, 105, 23);

        icLabel14.setText("Partikel PM2.5 :");
        icLabel14.setName("icLabel14"); // NOI18N
        FormInput.add(icLabel14);
        icLabel14.setBounds(283, 480, 90, 23);

        Partikel.setHighlighter(null);
        Partikel.setName("Partikel"); // NOI18N
        Partikel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PartikelKeyPressed(evt);
            }
        });
        FormInput.add(Partikel);
        Partikel.setBounds(377, 480, 45, 23);

        icLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel15.setText("ug/m3");
        icLabel15.setName("icLabel15"); // NOI18N
        FormInput.add(icLabel15);
        icLabel15.setBounds(424, 480, 40, 23);

        icLabel16.setText("T.Diferensial :");
        icLabel16.setName("icLabel16"); // NOI18N
        FormInput.add(icLabel16);
        icLabel16.setBounds(450, 480, 95, 23);

        TekananDiferensial.setHighlighter(null);
        TekananDiferensial.setName("TekananDiferensial"); // NOI18N
        TekananDiferensial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TekananDiferensialKeyPressed(evt);
            }
        });
        FormInput.add(TekananDiferensial);
        TekananDiferensial.setBounds(549, 480, 45, 23);

        icLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel17.setText("Pa");
        icLabel17.setName("icLabel17"); // NOI18N
        FormInput.add(icLabel17);
        icLabel17.setBounds(596, 480, 25, 23);

        icLabel18.setText("Suhu :");
        icLabel18.setName("icLabel18"); // NOI18N
        FormInput.add(icLabel18);
        icLabel18.setBounds(614, 480, 45, 23);

        Suhu.setHighlighter(null);
        Suhu.setName("Suhu"); // NOI18N
        Suhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SuhuKeyPressed(evt);
            }
        });
        FormInput.add(Suhu);
        Suhu.setBounds(663, 480, 40, 23);

        icLabel19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel19.setText("C");
        icLabel19.setName("icLabel19"); // NOI18N
        FormInput.add(icLabel19);
        icLabel19.setBounds(705, 480, 15, 23);

        icLabel20.setText("Kelembapan :");
        icLabel20.setName("icLabel20"); // NOI18N
        FormInput.add(icLabel20);
        icLabel20.setBounds(716, 480, 80, 23);

        Kelembapan.setHighlighter(null);
        Kelembapan.setName("Kelembapan"); // NOI18N
        Kelembapan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelembapanKeyPressed(evt);
            }
        });
        FormInput.add(Kelembapan);
        Kelembapan.setBounds(800, 480, 40, 23);

        icLabel21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel21.setText("%");
        icLabel21.setName("icLabel21"); // NOI18N
        FormInput.add(icLabel21);
        icLabel21.setBounds(842, 480, 15, 23);

        icSep3.setBackground(new java.awt.Color(239, 244, 234));
        icSep3.setForeground(new java.awt.Color(239, 244, 234));
        icSep3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep3.setName("icSep3"); // NOI18N
        FormInput.add(icSep3);
        icSep3.setBounds(0, 510, 880, 1);

        icLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel22.setText("III. TEMUAN DAN TINDAK LANJUT");
        icLabel22.setName("icLabel22"); // NOI18N
        FormInput.add(icLabel22);
        icLabel22.setBounds(15, 510, 500, 23);

        Temuan.setHighlighter(null);
        Temuan.setName("Temuan"); // NOI18N
        Temuan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TemuanKeyPressed(evt);
            }
        });
        FormInput.add(Temuan);
        Temuan.setBounds(90, 530, 764, 23);

        icLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel23.setText("Temuan");
        icLabel23.setName("icLabel23"); // NOI18N
        FormInput.add(icLabel23);
        icLabel23.setBounds(40, 530, 105, 23);

        TindakLanjut.setHighlighter(null);
        TindakLanjut.setName("TindakLanjut"); // NOI18N
        TindakLanjut.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TindakLanjutKeyPressed(evt);
            }
        });
        FormInput.add(TindakLanjut);
        TindakLanjut.setBounds(116, 560, 738, 23);

        icLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel24.setText("Tindak Lanjut");
        icLabel24.setName("icLabel24"); // NOI18N
        FormInput.add(icLabel24);
        icLabel24.setBounds(40, 560, 105, 23);

        Kesimpulan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Patuh", "Perlu Perbaikan", "Pekerjaan Dihentikan" }));
        Kesimpulan.setName("Kesimpulan"); // NOI18N
        Kesimpulan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesimpulanKeyPressed(evt);
            }
        });
        FormInput.add(Kesimpulan);
        Kesimpulan.setBounds(107, 590, 150, 23);

        icLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel25.setText("Kesimpulan");
        icLabel25.setName("icLabel25"); // NOI18N
        FormInput.add(icLabel25);
        icLabel25.setBounds(40, 590, 105, 23);

        icSep4.setBackground(new java.awt.Color(239, 244, 234));
        icSep4.setForeground(new java.awt.Color(239, 244, 234));
        icSep4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep4.setName("icSep4"); // NOI18N
        FormInput.add(icSep4);
        icSep4.setBounds(0, 620, 880, 1);

        icLabel26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel26.setText("IV. PETUGAS PEMANTAU");
        icLabel26.setName("icLabel26"); // NOI18N
        FormInput.add(icLabel26);
        icLabel26.setBounds(15, 620, 500, 23);

        KodePPI.setEditable(false);
        KodePPI.setHighlighter(null);
        KodePPI.setName("KodePPI"); // NOI18N
        KodePPI.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodePPIKeyPressed(evt);
            }
        });
        FormInput.add(KodePPI);
        KodePPI.setBounds(88, 640, 100, 23);

        icLabel27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel27.setText("Tim PPI ");
        icLabel27.setName("icLabel27"); // NOI18N
        FormInput.add(icLabel27);
        icLabel27.setBounds(40, 640, 105, 23);

        NamaPPI.setEditable(false);
        NamaPPI.setHighlighter(null);
        NamaPPI.setName("NamaPPI"); // NOI18N
        FormInput.add(NamaPPI);
        NamaPPI.setBounds(191, 640, 220, 23);

        BtnPPI.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPPI.setMnemonic('2');
        BtnPPI.setToolTipText("Alt+2");
        BtnPPI.setName("BtnPPI"); // NOI18N
        BtnPPI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPPIActionPerformed(evt);
            }
        });
        BtnPPI.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPPIKeyPressed(evt);
            }
        });
        FormInput.add(BtnPPI);
        BtnPPI.setBounds(413, 640, 28, 23);

        icLabel28.setText("Pengawas (Pelaksana/Kotraktor) :");
        icLabel28.setName("icLabel28"); // NOI18N
        FormInput.add(icLabel28);
        icLabel28.setBounds(450, 640, 180, 23);

        PengawasPelaksana.setHighlighter(null);
        PengawasPelaksana.setName("PengawasPelaksana"); // NOI18N
        PengawasPelaksana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PengawasPelaksanaKeyPressed(evt);
            }
        });
        FormInput.add(PengawasPelaksana);
        PengawasPelaksana.setBounds(634, 640, 220, 23);

        icLabel30.setText(":");
        icLabel30.setName("icLabel30"); // NOI18N
        FormInput.add(icLabel30);
        icLabel30.setBounds(0, 10, 90, 23);

        icLabel31.setText("No.PCRA :");
        icLabel31.setName("icLabel31"); // NOI18N
        FormInput.add(icLabel31);
        icLabel31.setBounds(668, 10, 62, 23);

        NoPCRA.setEditable(false);
        NoPCRA.setHighlighter(null);
        NoPCRA.setName("NoPCRA"); // NOI18N
        FormInput.add(NoPCRA);
        NoPCRA.setBounds(734, 10, 120, 23);

        icLabel32.setText(":");
        icLabel32.setName("icLabel32"); // NOI18N
        FormInput.add(icLabel32);
        icLabel32.setBounds(0, 40, 86, 23);

        icLabel33.setText(":");
        icLabel33.setName("icLabel33"); // NOI18N
        FormInput.add(icLabel33);
        icLabel33.setBounds(0, 70, 71, 23);

        icLabel34.setText(":");
        icLabel34.setName("icLabel34"); // NOI18N
        FormInput.add(icLabel34);
        icLabel34.setBounds(0, 100, 73, 23);

        icLabel35.setText(":");
        icLabel35.setName("icLabel35"); // NOI18N
        FormInput.add(icLabel35);
        icLabel35.setBounds(0, 430, 94, 23);

        icLabel36.setText(":");
        icLabel36.setName("icLabel36"); // NOI18N
        FormInput.add(icLabel36);
        icLabel36.setBounds(0, 480, 103, 23);

        icLabel37.setText(":");
        icLabel37.setName("icLabel37"); // NOI18N
        FormInput.add(icLabel37);
        icLabel37.setBounds(0, 530, 86, 23);

        icLabel38.setText(":");
        icLabel38.setName("icLabel38"); // NOI18N
        FormInput.add(icLabel38);
        icLabel38.setBounds(0, 560, 112, 23);

        icLabel39.setText(":");
        icLabel39.setName("icLabel39"); // NOI18N
        FormInput.add(icLabel39);
        icLabel39.setBounds(0, 590, 103, 23);

        icLabel40.setText(":");
        icLabel40.setName("icLabel40"); // NOI18N
        FormInput.add(icLabel40);
        icLabel40.setBounds(0, 640, 84, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Monitoring", internalFrame2);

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

        jLabelMonitoringData.setText("No.Monitoring :");
        jLabelMonitoringData.setName("jLabelMonitoringData"); // NOI18N
        jLabelMonitoringData.setPreferredSize(new java.awt.Dimension(92, 23));
        FormMenu.add(jLabelMonitoringData);

        TNoMonitoringData.setEditable(false);
        TNoMonitoringData.setHighlighter(null);
        TNoMonitoringData.setName("TNoMonitoringData"); // NOI18N
        TNoMonitoringData.setPreferredSize(new java.awt.Dimension(112, 23));
        FormMenu.add(TNoMonitoringData);

        TNamaProyekData.setEditable(false);
        TNamaProyekData.setBackground(new java.awt.Color(245, 250, 240));
        TNamaProyekData.setHighlighter(null);
        TNamaProyekData.setName("TNamaProyekData"); // NOI18N
        TNamaProyekData.setPreferredSize(new java.awt.Dimension(220, 23));
        FormMenu.add(TNamaProyekData);

        PanelAccor.add(FormMenu, java.awt.BorderLayout.NORTH);

        scrollRelasiData.setBorder(null);
        scrollRelasiData.setName("scrollRelasiData"); // NOI18N
        scrollRelasiData.setOpaque(true);

        FormRelasiData.setBackground(new java.awt.Color(255, 255, 255));
        FormRelasiData.setBorder(null);
        FormRelasiData.setName("FormRelasiData"); // NOI18N
        FormRelasiData.setPreferredSize(new java.awt.Dimension(440, 420));
        FormRelasiData.setLayout(new java.awt.GridLayout(1, 1, 1, 1));

        scrollItemData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Hasil Checklist Monitoring : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollItemData.setName("scrollItemData"); // NOI18N
        scrollItemData.setOpaque(true);

        tbItemData.setName("tbItemData"); // NOI18N
        scrollItemData.setViewportView(tbItemData);

        FormRelasiData.add(scrollItemData);

        scrollRelasiData.setViewportView(FormRelasiData);

        PanelAccor.add(scrollRelasiData, java.awt.BorderLayout.CENTER);

        internalFrame3.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Monitoring :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-12-2026" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-12-2026" }));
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

        TabRawat.addTab("Data Monitoring", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        jml=0;
        for (i = 0; i < tbItem.getRowCount(); i++) {
            if(tbItem.getValueAt(i,0).toString().equals("true")){
                jml++;
            }
        }
        if(jml==0){
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu item monitoring..!!");
        }else if(NoMonitoring.getText().trim().equals("")){
            Valid.textKosong(NoMonitoring,"No.Monitoring");
        }else if(NoICRA.getText().trim().equals("")){
            Valid.textKosong(BtnICRA,"No.ICRA");
        }else if(KodePPI.getText().trim().equals("")||NamaPPI.getText().trim().equals("")){
            Valid.textKosong(BtnPPI,"Petugas Pemantau (Tim PPI)");
        }else{
            if(Sequel.menyimpantf("pcra_icra_monitoring_infeksi","?,?,?,?,?,?,?,?,?,?,?,?,?","Data",13,new String[]{
                    NoMonitoring.getText(),NoICRA.getText(),Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),
                    LokasiPengukuran.getText(),Partikel.getText(),TekananDiferensial.getText(),Suhu.getText(),Kelembapan.getText(),Temuan.getText(),TindakLanjut.getText(),
                    Kesimpulan.getSelectedItem().toString(),PengawasPelaksana.getText(),KodePPI.getText()
                })==true){
                    for (i = 0; i < tbItem.getRowCount(); i++) {
                        if(tbItem.getValueAt(i,0).toString().equals("true")){
                            Sequel.menyimpantf2("pcra_icra_monitoring_infeksi_item","?,?,?,?,?,?",6,new String[]{
                                NoMonitoring.getText(),tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString(),tbItem.getValueAt(i,5).toString(),tbItem.getValueAt(i,6).toString()
                            });
                        }
                    }
                    tabMode.addRow(new Object[]{
                        NoMonitoring.getText(),NoICRA.getText(),NamaProyek.getText(),LokasiProyek.getText(),Pelaksana.getText(),NamaKewaspadaan.getText(),PerluIzin.getText(),KeputusanPengkajian.getText(),
                        PersyaratanPengkajian.getText(),Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),LokasiPengukuran.getText(),
                        Partikel.getText(),TekananDiferensial.getText(),Suhu.getText(),Kelembapan.getText(),Temuan.getText(),TindakLanjut.getText(),Kesimpulan.getSelectedItem().toString(),PengawasPelaksana.getText(),
                        KodePPI.getText(),NamaPPI.getText()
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
            Valid.pindah(evt,PengawasPelaksana,BtnBatal);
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
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString(),Sequel.ambiltanggalsekarang())==true){
                        hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh Tim PPI yang bersangkutan..!!");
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
        jml=0;
        for (i = 0; i < tbItem.getRowCount(); i++) {
            if(tbItem.getValueAt(i,0).toString().equals("true")){
                jml++;
            }
        }
        if(jml==0){
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu item monitoring..!!");
        }else if(NoMonitoring.getText().trim().equals("")){
            Valid.textKosong(NoMonitoring,"No.Monitoring");
        }else if(NoICRA.getText().trim().equals("")){
            Valid.textKosong(BtnICRA,"No.ICRA");
        }else if(KodePPI.getText().trim().equals("")||NamaPPI.getText().trim().equals("")){
            Valid.textKosong(BtnPPI,"Petugas Pemantau (Tim PPI)");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString(),Sequel.ambiltanggalsekarang())==true){
                            ganti();
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh Tim PPI yang bersangkutan..!!");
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
                                        append("<td valign='top' colspan='21' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA MONITORING PENGENDALIAN INFEKSI/ICRA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Monitoring</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Pelaksana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Kelas ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Perlu Izin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Persyaratan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Monitoring</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Lokasi Pengukuran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Partikel PM2.5</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tek.Diferensial</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Suhu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='70px'><b>Kelembapan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Temuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Tindak Lanjut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Pengawas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Tim PPI</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2605px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAMonitoring.html");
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
                                        append("<td valign='top' colspan='21' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA MONITORING PENGENDALIAN INFEKSI/ICRA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Monitoring</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Pelaksana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Kelas ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Perlu Izin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Persyaratan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Monitoring</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Lokasi Pengukuran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Partikel PM2.5</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tek.Diferensial</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Suhu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='70px'><b>Kelembapan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Temuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Tindak Lanjut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Pengawas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Tim PPI</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2605px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAMonitoring.wps");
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
                                        append("<td valign='top' colspan='21' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA MONITORING PENGENDALIAN INFEKSI/ICRA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Monitoring</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Pelaksana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Kelas ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Perlu Izin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Persyaratan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Monitoring</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Lokasi Pengukuran</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Partikel PM2.5</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tek.Diferensial</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Suhu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='70px'><b>Kelembapan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Temuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Tindak Lanjut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Pengawas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Tim PPI</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2605px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAMonitoring.xls");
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
                            "\"No.Monitoring\";\"No.ICRA\";\"Nama Proyek\";\"Lokasi Proyek\";\"Pelaksana\";\"Kelas ICRA\";\"Perlu Izin\";\"Keputusan Pengkajian\";\"Persyaratan Pengkajian\";\"Tgl.Monitoring\";\"Lokasi Pengukuran\";\"Partikel PM2.5\";\"Tek.Diferensial\";\"Suhu\";\"Kelembapan\";\"Temuan\";\"Tindak Lanjut\";\"Kesimpulan\";\"Pengawas\";\"NIP PPI\";\"Tim PPI\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\";\"").append(tbObat.getValueAt(i,14).toString()).append("\";\"").append(tbObat.getValueAt(i,15).toString()).append("\";\"").append(tbObat.getValueAt(i,16).toString()).append("\";\"").append(tbObat.getValueAt(i,17).toString()).append("\";\"").append(tbObat.getValueAt(i,18).toString()).append("\";\"").append(tbObat.getValueAt(i,19).toString()).append("\";\"").append(tbObat.getValueAt(i,20).toString()).append("\"\n");
                        }
                        f = new File("DataPCRAICRAMonitoring.csv");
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
            Valid.pindah(evt, BtnCari, NoMonitoring);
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

    private void MnFormulirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String nomonitoring=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),20).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),19).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
            Valid.MyReportqry("rptFormulirPCRAICRAMonitoring.jasper","report","::[ Formulir Monitoring Pengendalian Infeksi/ICRA ]::",
                "select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,"+
                "pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_monitoring_infeksi.lokasi_pengukuran,pcra_icra_monitoring_infeksi.partikel,pcra_icra_monitoring_infeksi.tekanan_diferensial,pcra_icra_monitoring_infeksi.suhu,"+
                "pcra_icra_monitoring_infeksi.kelembapan,pcra_icra_monitoring_infeksi.temuan,pcra_icra_monitoring_infeksi.tindak_lanjut,pcra_icra_monitoring_infeksi.kesimpulan,pcra_icra_monitoring_infeksi.pengawas_pelaksana,pegawai.nama,"+
                "pcra_icra_item_monitoring_infeksi.nama_item,pcra_icra_monitoring_infeksi_item.hasil,pcra_icra_monitoring_infeksi_item.keterangan,pcra_icra_monitoring_infeksi_item.tindakan_koreksi,"+
                "pcra_icra_monitoring_infeksi_item.pic from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                "inner join pegawai on pegawai.nik=pcra_icra_monitoring_infeksi.nik_ppi inner join pcra_icra_monitoring_infeksi_item on pcra_icra_monitoring_infeksi_item.no_monitoring=pcra_icra_monitoring_infeksi.no_monitoring "+
                "inner join pcra_icra_item_monitoring_infeksi on pcra_icra_item_monitoring_infeksi.kode_item=pcra_icra_monitoring_infeksi_item.kode_item where pcra_icra_monitoring_infeksi.no_monitoring='"+nomonitoring+"' "+
                "order by pcra_icra_item_monitoring_infeksi.kode_item",param
            );
        }
    }//GEN-LAST:event_MnFormulirActionPerformed

    private void MnFormulirESignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirESignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString())){
                WindowPhrase.setAlwaysOnTop(true);
                WindowPhrase.setLocationRelativeTo(internalFrame1);
                WindowPhrase.setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter atau petugas yang bersangkutan..!!");
            }
        }
    }//GEN-LAST:event_MnFormulirESignActionPerformed

    private void MnFormulirSertisignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirSertisignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString())){
                String nomonitoring=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#1A");
                if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAMonitoringTTE.jasper","report","::[ Formulir Monitoring Pengendalian Infeksi/ICRA ]::",
                    "select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,"+
                    "pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_monitoring_infeksi.lokasi_pengukuran,pcra_icra_monitoring_infeksi.partikel,pcra_icra_monitoring_infeksi.tekanan_diferensial,pcra_icra_monitoring_infeksi.suhu,"+
                    "pcra_icra_monitoring_infeksi.kelembapan,pcra_icra_monitoring_infeksi.temuan,pcra_icra_monitoring_infeksi.tindak_lanjut,pcra_icra_monitoring_infeksi.kesimpulan,pcra_icra_monitoring_infeksi.pengawas_pelaksana,pegawai.nama,"+
                    "pcra_icra_item_monitoring_infeksi.nama_item,pcra_icra_monitoring_infeksi_item.hasil,pcra_icra_monitoring_infeksi_item.keterangan,pcra_icra_monitoring_infeksi_item.tindakan_koreksi,"+
                    "pcra_icra_monitoring_infeksi_item.pic from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                    "inner join pegawai on pegawai.nik=pcra_icra_monitoring_infeksi.nik_ppi inner join pcra_icra_monitoring_infeksi_item on pcra_icra_monitoring_infeksi_item.no_monitoring=pcra_icra_monitoring_infeksi.no_monitoring "+
                    "inner join pcra_icra_item_monitoring_infeksi on pcra_icra_item_monitoring_infeksi.kode_item=pcra_icra_monitoring_infeksi_item.kode_item where pcra_icra_monitoring_infeksi.no_monitoring='"+nomonitoring+"' "+
                    "order by pcra_icra_item_monitoring_infeksi.kode_item",param
                )){
                    File f = new File("./report/rptFormulirPCRAICRAMonitoringTTE.pdf");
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
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),20).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))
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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("PCRAICRAMonitoringRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "PCRAICRAMonitoringRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("PCRAICRAMonitoringRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "PCRAICRAMonitoringRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("PCRAICRAMonitoringRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString())){
                    String nomonitoring=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("finger","#");
                    if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAMonitoringTTE.jasper","report","::[ Formulir Monitoring Pengendalian Infeksi/ICRA ]::",
                        "select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,"+
                        "pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_monitoring_infeksi.lokasi_pengukuran,pcra_icra_monitoring_infeksi.partikel,pcra_icra_monitoring_infeksi.tekanan_diferensial,pcra_icra_monitoring_infeksi.suhu,"+
                        "pcra_icra_monitoring_infeksi.kelembapan,pcra_icra_monitoring_infeksi.temuan,pcra_icra_monitoring_infeksi.tindak_lanjut,pcra_icra_monitoring_infeksi.kesimpulan,pcra_icra_monitoring_infeksi.pengawas_pelaksana,pegawai.nama,"+
                        "pcra_icra_item_monitoring_infeksi.nama_item,pcra_icra_monitoring_infeksi_item.hasil,pcra_icra_monitoring_infeksi_item.keterangan,pcra_icra_monitoring_infeksi_item.tindakan_koreksi,"+
                        "pcra_icra_monitoring_infeksi_item.pic from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                        "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                        "inner join pegawai on pegawai.nik=pcra_icra_monitoring_infeksi.nik_ppi inner join pcra_icra_monitoring_infeksi_item on pcra_icra_monitoring_infeksi_item.no_monitoring=pcra_icra_monitoring_infeksi.no_monitoring "+
                        "inner join pcra_icra_item_monitoring_infeksi on pcra_icra_item_monitoring_infeksi.kode_item=pcra_icra_monitoring_infeksi_item.kode_item where pcra_icra_monitoring_infeksi.no_monitoring='"+nomonitoring+"' "+
                        "order by pcra_icra_item_monitoring_infeksi.kode_item",param
                    )){
                        File f = new File("./report/rptFormulirPCRAICRAMonitoringTTE.pdf");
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
                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),20).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+" Tanggal "+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))+"," +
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
                                    try (FileOutputStream fos = new FileOutputStream(new File("PCRAICRAMonitoringRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                        fos.write(fileBytes);
                                        WindowPhrase.dispose();
                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                        Desktop.getDesktop().browse(new File("PCRAICRAMonitoringRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void TCariItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariItemKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampilItem2());
        }else if((evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN)||(evt.getKeyCode()==KeyEvent.VK_TAB)){
            LokasiPengukuran.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            NoICRA.requestFocus();
        }
    }//GEN-LAST:event_TCariItemKeyPressed

    private void BtnCariItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariItemActionPerformed
        runBackground(() ->tampilItem2());
    }//GEN-LAST:event_BtnCariItemActionPerformed

    private void BtnCariItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariItemKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            runBackground(() ->tampilItem2());
        }
    }//GEN-LAST:event_BtnCariItemKeyPressed

    private void BtnAllItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllItemActionPerformed
        TCariItem.setText("");
        runBackground(() ->tampilItem());
    }//GEN-LAST:event_BtnAllItemActionPerformed

    private void BtnAllItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllItemKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllItemActionPerformed(null);
        }
    }//GEN-LAST:event_BtnAllItemKeyPressed

    private void BtnTambahItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahItemActionPerformed
        if (itemmonitoring == null || !itemmonitoring.isDisplayable()) {
            itemmonitoring=new PCRAICRAItemMonitoringInfeksi(null,false);
            itemmonitoring.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            itemmonitoring.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    itemmonitoring=null;
                }
            });

            itemmonitoring.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            itemmonitoring.setLocationRelativeTo(internalFrame1);
        }
        if (itemmonitoring == null) return;
        if (itemmonitoring.isVisible()) {
            itemmonitoring.toFront();
            return;
        }
        itemmonitoring.setVisible(true);
    }//GEN-LAST:event_BtnTambahItemActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(Valid.daysOld("./cache/pcraicraitemmonitoring.iyem")>30){
            tampilItem();
        }

        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCariItem.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCariItem.getText().length()>2){
                        runBackground(() ->tampilItem2());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCariItem.getText().length()>2){
                        runBackground(() ->tampilItem2());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCariItem.getText().length()>2){
                        runBackground(() ->tampilItem2());
                    }
                }
            });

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

    private void NoMonitoringKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoMonitoringKeyPressed
        Valid.pindah(evt,TCari,TanggalMonitoring);
    }//GEN-LAST:event_NoMonitoringKeyPressed

    private void TanggalMonitoringKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalMonitoringKeyPressed
        Valid.pindah2(evt,NoMonitoring,NoICRA);
    }//GEN-LAST:event_TanggalMonitoringKeyPressed

    private void NoICRAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoICRAKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnICRAActionPerformed(null);
        }else{
            Valid.pindah(evt,TanggalMonitoring,TCariItem);
        }
    }//GEN-LAST:event_NoICRAKeyPressed

    private void BtnICRAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnICRAActionPerformed
        if (cariicra == null || !cariicra.isDisplayable()) {
            cariicra=new PCRAICRACariICRA(null,false);
            cariicra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            cariicra.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(cariicra.getTable().getSelectedRow()!= -1){
                        NoICRA.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),0).toString());
                        NoPCRA.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),1).toString());
                        NamaProyek.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),2).toString());
                        LokasiProyek.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),3).toString());
                        Pelaksana.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),4).toString());
                        NamaKewaspadaan.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),21).toString());
                        PerluIzin.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),22).toString());
                        KeputusanPengkajian.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),24).toString());
                        PersyaratanPengkajian.setText(cariicra.getTable().getValueAt(cariicra.getTable().getSelectedRow(),25).toString());
                    }
                    LokasiPengukuran.requestFocus();
                    cariicra=null;
                }
            });

            cariicra.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            cariicra.setLocationRelativeTo(internalFrame1);
        }
        if (cariicra == null) return;
        if (!cariicra.isVisible()) {
            cariicra.isCek();
        }
        if (cariicra.isVisible()) {
            cariicra.toFront();
            return;
        }
        cariicra.setVisible(true);
    }//GEN-LAST:event_BtnICRAActionPerformed

    private void BtnICRAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnICRAKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnICRAActionPerformed(null);
        }
    }//GEN-LAST:event_BtnICRAKeyPressed

    private void LokasiPengukuranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LokasiPengukuranKeyPressed
        Valid.pindah(evt,TCariItem,Partikel);
    }//GEN-LAST:event_LokasiPengukuranKeyPressed

    private void PartikelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PartikelKeyPressed
        Valid.pindah(evt,LokasiPengukuran,TekananDiferensial);
    }//GEN-LAST:event_PartikelKeyPressed

    private void TekananDiferensialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TekananDiferensialKeyPressed
        Valid.pindah(evt,Partikel,Suhu);
    }//GEN-LAST:event_TekananDiferensialKeyPressed

    private void SuhuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SuhuKeyPressed
        Valid.pindah(evt,TekananDiferensial,Kelembapan);
    }//GEN-LAST:event_SuhuKeyPressed

    private void KelembapanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelembapanKeyPressed
        Valid.pindah(evt,Suhu,Temuan);
    }//GEN-LAST:event_KelembapanKeyPressed

    private void TemuanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TemuanKeyPressed
        Valid.pindah(evt,Kelembapan,TindakLanjut);
    }//GEN-LAST:event_TemuanKeyPressed

    private void TindakLanjutKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TindakLanjutKeyPressed
        Valid.pindah(evt,Temuan,Kesimpulan);
    }//GEN-LAST:event_TindakLanjutKeyPressed

    private void KesimpulanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesimpulanKeyPressed
        Valid.pindah(evt,TindakLanjut,KodePPI);
    }//GEN-LAST:event_KesimpulanKeyPressed

    private void KodePPIKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodePPIKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnPPIActionPerformed(null);
        }else{
            Valid.pindah(evt,Kesimpulan,PengawasPelaksana);
        }
    }//GEN-LAST:event_KodePPIKeyPressed

    private void BtnPPIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPPIActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KodePPI.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NamaPPI.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                    }
                    KodePPI.requestFocus();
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
    }//GEN-LAST:event_BtnPPIActionPerformed

    private void BtnPPIKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPPIKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPPIActionPerformed(null);
        }else{
            Valid.pindah(evt,Kesimpulan,PengawasPelaksana);
        }
    }//GEN-LAST:event_BtnPPIKeyPressed

    private void PengawasPelaksanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PengawasPelaksanaKeyPressed
        Valid.pindah(evt,KodePPI,BtnSimpan);
    }//GEN-LAST:event_PengawasPelaksanaKeyPressed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            PCRAICRAMonitoringRisikoInfeksi dialog = new PCRAICRAMonitoringRisikoInfeksi(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isMenu();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data yang mau ditampilkan...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnAll;
    private widget.Button BtnAllItem;
    private widget.Button BtnBatal;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnCariItem;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnICRA;
    private widget.Button BtnKeluar;
    private widget.Button BtnPPI;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.Button BtnTambahItem;
    private widget.CekBox ChkAccor;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormMenu;
    private widget.PanelBiasa FormRelasiData;
    private widget.TextBox Kelembapan;
    private widget.TextBox KeputusanPengkajian;
    private widget.ComboBox Kesimpulan;
    private widget.TextBox KodePPI;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox LokasiPengukuran;
    private widget.TextBox LokasiProyek;
    private widget.MenuItem MnFormulir;
    private widget.MenuItem MnFormulirESign;
    private widget.MenuItem MnFormulirSertisign;
    private widget.TextBox NamaKewaspadaan;
    private widget.TextBox NamaPPI;
    private widget.TextBox NamaProyek;
    private widget.TextBox NoICRA;
    private widget.TextBox NoMonitoring;
    private widget.TextBox NoPCRA;
    private widget.PanelBiasa PanelAccor;
    private widget.TextBox Partikel;
    private widget.TextBox Pelaksana;
    private widget.TextBox PengawasPelaksana;
    private widget.TextBox PerluIzin;
    private widget.TextBox PersyaratanPengkajian;
    private widget.PasswordBox Phrase;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollItem;
    private widget.TextBox Suhu;
    private widget.TextBox TCari;
    private widget.TextBox TCariItem;
    private widget.TextBox TNamaProyekData;
    private widget.TextBox TNoMonitoringData;
    private widget.TabPane TabRawat;
    private widget.Tanggal TanggalMonitoring;
    private widget.TextBox TekananDiferensial;
    private widget.TextBox Temuan;
    private widget.TextBox TindakLanjut;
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
    private widget.Label icLabel24;
    private widget.Label icLabel25;
    private widget.Label icLabel26;
    private widget.Label icLabel27;
    private widget.Label icLabel28;
    private widget.Label icLabel3;
    private widget.Label icLabel30;
    private widget.Label icLabel31;
    private widget.Label icLabel32;
    private widget.Label icLabel33;
    private widget.Label icLabel34;
    private widget.Label icLabel35;
    private widget.Label icLabel36;
    private widget.Label icLabel37;
    private widget.Label icLabel38;
    private widget.Label icLabel39;
    private widget.Label icLabel4;
    private widget.Label icLabel40;
    private widget.Label icLabel5;
    private widget.Label icLabel6;
    private widget.Label icLabel7;
    private widget.Label icLabel8;
    private widget.Label icLabel9;
    private widget.Label icLabelCariItem;
    private javax.swing.JSeparator icSep1;
    private javax.swing.JSeparator icSep2;
    private javax.swing.JSeparator icSep3;
    private javax.swing.JSeparator icSep4;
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
    private widget.Label jLabelMonitoringData;
    private widget.PopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollItemData;
    private widget.ScrollPane scrollRelasiData;
    private widget.Table tbItem;
    private widget.Table tbItemData;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.no_icra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_pengkajian_risiko_infeksi.keputusan,"+
                    "pcra_icra_pengkajian_risiko_infeksi.persyaratan,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.lokasi_pengukuran,pcra_icra_monitoring_infeksi.partikel,pcra_icra_monitoring_infeksi.tekanan_diferensial,"+
                    "pcra_icra_monitoring_infeksi.suhu,pcra_icra_monitoring_infeksi.kelembapan,pcra_icra_monitoring_infeksi.temuan,pcra_icra_monitoring_infeksi.tindak_lanjut,pcra_icra_monitoring_infeksi.kesimpulan,pcra_icra_monitoring_infeksi.pengawas_pelaksana,"+
                    "pcra_icra_monitoring_infeksi.nik_ppi,pegawai.nama from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai on pegawai.nik=pcra_icra_monitoring_infeksi.nik_ppi "+
                    "where pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ? order by pcra_icra_monitoring_infeksi.tanggal_monitoring"
                );
            }else{
                ps=koneksi.prepareStatement(
                    "select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.no_icra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_pengkajian_risiko_infeksi.keputusan,"+
                    "pcra_icra_pengkajian_risiko_infeksi.persyaratan,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.lokasi_pengukuran,pcra_icra_monitoring_infeksi.partikel,pcra_icra_monitoring_infeksi.tekanan_diferensial,"+
                    "pcra_icra_monitoring_infeksi.suhu,pcra_icra_monitoring_infeksi.kelembapan,pcra_icra_monitoring_infeksi.temuan,pcra_icra_monitoring_infeksi.tindak_lanjut,pcra_icra_monitoring_infeksi.kesimpulan,pcra_icra_monitoring_infeksi.pengawas_pelaksana,"+
                    "pcra_icra_monitoring_infeksi.nik_ppi,pegawai.nama from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai on pegawai.nik=pcra_icra_monitoring_infeksi.nik_ppi "+
                    "where pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ? and (pcra_icra_monitoring_infeksi.no_monitoring like ? or pcra_icra_monitoring_infeksi.no_icra like ? or "+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_kelas_kewaspadaan.nama_kewaspadaan like ? or pcra_icra_monitoring_infeksi.kesimpulan "+
                    "like ?) order by pcra_icra_monitoring_infeksi.tanggal_monitoring"
                );
            }

            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_monitoring"),rs.getString("no_icra"),rs.getString("nama_proyek"),rs.getString("lokasi_proyek"),rs.getString("pelaksana_proyek"),rs.getString("nama_kewaspadaan"),
                        rs.getString("perlu_izin"),rs.getString("keputusan"),rs.getString("persyaratan"),rs.getString("tanggal_monitoring"),rs.getString("lokasi_pengukuran"),rs.getString("partikel"),
                        rs.getString("tekanan_diferensial"),rs.getString("suhu"),rs.getString("kelembapan"),rs.getString("temuan"),rs.getString("tindak_lanjut"),rs.getString("kesimpulan"),
                        rs.getString("pengawas_pelaksana"),rs.getString("nik_ppi"),rs.getString("nama")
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

    private void emptTeks() {
        NoICRA.setText("");
        NamaProyek.setText("");
        LokasiProyek.setText("");
        Pelaksana.setText("");
        NamaKewaspadaan.setText("");
        PerluIzin.setText("");
        KeputusanPengkajian.setText("");
        PersyaratanPengkajian.setText("");
        LokasiPengukuran.setText("");
        Partikel.setText("");
        TekananDiferensial.setText("");
        Suhu.setText("");
        Kelembapan.setText("");
        Temuan.setText("");
        TindakLanjut.setText("");
        PengawasPelaksana.setText("");
        TanggalMonitoring.setDate(new Date());
        Kesimpulan.setSelectedIndex(0);
        TCariItem.setText("");
        Valid.tabelKosong(tabModeItem);
        tampilItem2();
        NoMonitoring.requestFocus();
        TabRawat.setSelectedIndex(0);
        Valid.autoNomer3(
            "select ifnull(MAX(CONVERT(RIGHT(pcra_icra_monitoring_infeksi.no_monitoring,3),signed)),0) from pcra_icra_monitoring_infeksi where date_format(pcra_icra_monitoring_infeksi.tanggal_monitoring,'%Y-%m-%d')='"+Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+"' ",
            "MIC"+TanggalMonitoring.getSelectedItem().toString().substring(6,10)+TanggalMonitoring.getSelectedItem().toString().substring(3,5)+TanggalMonitoring.getSelectedItem().toString().substring(0,2),3,NoMonitoring
        );
    }

    private void getData() {
        if((ceksukses==false)&&(tbObat.getSelectedRow()!= -1)){
            NoMonitoring.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            NoICRA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            NamaProyek.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            LokasiProyek.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Pelaksana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            NamaKewaspadaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            PerluIzin.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            KeputusanPengkajian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            PersyaratanPengkajian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            LokasiPengukuran.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            Partikel.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            TekananDiferensial.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            Suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            Kelembapan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            Temuan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            TindakLanjut.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            PengawasPelaksana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            Valid.SetTgl2(TanggalMonitoring,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Kesimpulan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            Valid.tabelKosong(tabModeItem);
            for (i = 0; i < tbItemData.getRowCount(); i++) {
                tabModeItem.addRow(new Object[]{
                    true,tbItemData.getValueAt(i,0).toString(),tbItemData.getValueAt(i,1).toString(),tbItemData.getValueAt(i,2).toString(),tbItemData.getValueAt(i,3).toString(),
                    tbItemData.getValueAt(i,4).toString(),tbItemData.getValueAt(i,5).toString()
                });
            }
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(470,HEIGHT));
            FormMenu.setVisible(true);
            scrollRelasiData.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormMenu.setVisible(false);
            scrollRelasiData.setVisible(false);
            ChkAccor.setVisible(true);
        }
    }

    private void tampilData() {
        if((ceksukses==false)&&(tbObat.getSelectedRow()!= -1)){
            TNoMonitoringData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNamaProyekData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            try {
                Valid.tabelKosong(tabModeItemData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_item_monitoring_infeksi.kode_item,pcra_icra_item_monitoring_infeksi.nama_item,pcra_icra_monitoring_infeksi_item.hasil,pcra_icra_monitoring_infeksi_item.keterangan,"+
                    "pcra_icra_monitoring_infeksi_item.tindakan_koreksi,pcra_icra_monitoring_infeksi_item.pic "+
                    "from pcra_icra_monitoring_infeksi_item inner join pcra_icra_item_monitoring_infeksi on pcra_icra_item_monitoring_infeksi.kode_item=pcra_icra_monitoring_infeksi_item.kode_item "+
                    "where pcra_icra_monitoring_infeksi_item.no_monitoring=? order by pcra_icra_item_monitoring_infeksi.kode_item"
                );
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeItemData.addRow(new Object[]{
                            rs.getString("kode_item"),rs.getString("nama_item"),rs.getString("hasil"),Objects.toString(rs.getString("keterangan"),""),
                            Objects.toString(rs.getString("tindakan_koreksi"),""),Objects.toString(rs.getString("pic"),"")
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

    private void ganti() {
        if(Sequel.mengedittf2("pcra_icra_monitoring_infeksi","no_monitoring=?","no_icra=?,tanggal_monitoring=?,lokasi_pengukuran=?,partikel=?,tekanan_diferensial=?,suhu=?,kelembapan=?,temuan=?,tindak_lanjut=?,kesimpulan=?,pengawas_pelaksana=?,nik_ppi=?,no_monitoring=?",14,new String[]{
            NoICRA.getText(),Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),LokasiPengukuran.getText(),Partikel.getText(),TekananDiferensial.getText(),Suhu.getText(),Kelembapan.getText(),Temuan.getText(),
            TindakLanjut.getText(),Kesimpulan.getSelectedItem().toString(),PengawasPelaksana.getText(),KodePPI.getText(),NoMonitoring.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            Valid.tabelKosong(tabModeItemData);
            Sequel.meghapus("pcra_icra_monitoring_infeksi_item","no_monitoring",NoMonitoring.getText());
            for (i = 0; i < tbItem.getRowCount(); i++) {
                if(tbItem.getValueAt(i,0).toString().equals("true")){
                    if(Sequel.menyimpantf2("pcra_icra_monitoring_infeksi_item","?,?,?,?,?,?",6,new String[]{
                            NoMonitoring.getText(),tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString(),tbItem.getValueAt(i,5).toString(),tbItem.getValueAt(i,6).toString()
                        })==true){
                            tabModeItemData.addRow(new Object[]{
                                tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,2).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString(),tbItem.getValueAt(i,5).toString(),tbItem.getValueAt(i,6).toString()
                            });
                    }
                }
            }
            int baris=tbObat.getSelectedRow();
            tabMode.setValueAt(NoMonitoring.getText(),baris,0);
            tabMode.setValueAt(NoICRA.getText(),baris,1);
            tabMode.setValueAt(NamaProyek.getText(),baris,2);
            tabMode.setValueAt(LokasiProyek.getText(),baris,3);
            tabMode.setValueAt(Pelaksana.getText(),baris,4);
            tabMode.setValueAt(NamaKewaspadaan.getText(),baris,5);
            tabMode.setValueAt(PerluIzin.getText(),baris,6);
            tabMode.setValueAt(KeputusanPengkajian.getText(),baris,7);
            tabMode.setValueAt(PersyaratanPengkajian.getText(),baris,8);
            tabMode.setValueAt(Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),baris,9);
            tabMode.setValueAt(LokasiPengukuran.getText(),baris,10);
            tabMode.setValueAt(Partikel.getText(),baris,11);
            tabMode.setValueAt(TekananDiferensial.getText(),baris,12);
            tabMode.setValueAt(Suhu.getText(),baris,13);
            tabMode.setValueAt(Kelembapan.getText(),baris,14);
            tabMode.setValueAt(Temuan.getText(),baris,15);
            tabMode.setValueAt(TindakLanjut.getText(),baris,16);
            tabMode.setValueAt(Kesimpulan.getSelectedItem().toString(),baris,17);
            tabMode.setValueAt(PengawasPelaksana.getText(),baris,18);
            tabMode.setValueAt(KodePPI.getText(),baris,19);
            tabMode.setValueAt(NamaPPI.getText(),baris,20);
            TNoMonitoringData.setText(NoMonitoring.getText());
            TNamaProyekData.setText(NamaProyek.getText());
            emptTeks();
            TabRawat.setSelectedIndex(1);
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from pcra_icra_monitoring_infeksi where no_monitoring=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TNoMonitoringData.setText("");
            TNamaProyekData.setText("");
            Valid.tabelKosong(tabModeItemData);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getpcra_icra_monitoring_infeksi());
        BtnHapus.setEnabled(akses.getpcra_icra_monitoring_infeksi());
        BtnEdit.setEnabled(akses.getpcra_icra_monitoring_infeksi());
        BtnTambahItem.setEnabled(akses.getpcra_icra_item_monitoring_infeksi());
        if(akses.getjml2()>=1){
            KodePPI.setEditable(false);
            BtnPPI.setEnabled(false);
            KodePPI.setText(akses.getkode());
            NamaPPI.setText(Sequel.CariPegawai(KodePPI.getText()));
        }
    }

    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void tampilItem() {
        try{
            Valid.tabelKosong(tabModeItem);
            file=new File("./cache/pcraicraitemmonitoring.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select pcra_icra_item_monitoring_infeksi.kode_item,pcra_icra_item_monitoring_infeksi.nama_item from pcra_icra_item_monitoring_infeksi order by pcra_icra_item_monitoring_infeksi.kode_item"
            );
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    tabModeItem.addRow(new Object[]{false,rs.getString(1),rs.getString(2),"Sesuai","","",""});
                    iyembuilder.append("{\"Kode\":\"").append(rs.getString(1).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Nama\":\"").append(rs.getString(2).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
                fileWriter.write("{\"pcraicraitemmonitoring\":["+iyembuilder+"]}");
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

    private void tampilItem2() {
        try{
            jml=0;
            for(i=0;i<tbItem.getRowCount();i++){
                if(tbItem.getValueAt(i,0).toString().equals("true")||!tbItem.getValueAt(i,3).toString().equals("Sesuai")||!tbItem.getValueAt(i,4).toString().equals("")||
                        !tbItem.getValueAt(i,5).toString().equals("")||!tbItem.getValueAt(i,6).toString().equals("")){
                    jml++;
                }
            }

            pilih=new boolean[jml];
            kode=new String[jml];
            nama=new String[jml];
            hasil=new String[jml];
            ket=new String[jml];
            tindakan=new String[jml];
            pic=new String[jml];

            index=0;
            for(i=0;i<tbItem.getRowCount();i++){
                if(tbItem.getValueAt(i,0).toString().equals("true")||!tbItem.getValueAt(i,3).toString().equals("Sesuai")||!tbItem.getValueAt(i,4).toString().equals("")||
                        !tbItem.getValueAt(i,5).toString().equals("")||!tbItem.getValueAt(i,6).toString().equals("")){
                    pilih[index]=Boolean.parseBoolean(tbItem.getValueAt(i,0).toString());
                    kode[index]=tbItem.getValueAt(i,1).toString();
                    nama[index]=tbItem.getValueAt(i,2).toString();
                    hasil[index]=tbItem.getValueAt(i,3).toString();
                    ket[index]=tbItem.getValueAt(i,4).toString();
                    tindakan[index]=tbItem.getValueAt(i,5).toString();
                    pic[index]=tbItem.getValueAt(i,6).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabModeItem);

            for(i=0;i<jml;i++){
                tabModeItem.addRow(new Object[] {
                    pilih[i],kode[i],nama[i],hasil[i],ket[i],tindakan[i],pic[i]
                });
            }

            pilih=null;
            kode=null;
            nama=null;
            hasil=null;
            ket=null;
            tindakan=null;
            pic=null;

            myObj = new FileReader("./cache/pcraicraitemmonitoring.iyem");
            root = mapper.readTree(myObj);
            response = root.path("pcraicraitemmonitoring");
            if(response.isArray()){
                if(TCariItem.getText().trim().equals("")){
                    for(JsonNode list:response){
                        tabModeItem.addRow(new Object[]{
                            false,list.path("Kode").asText(),list.path("Nama").asText(),"Sesuai","","",""
                        });
                    }
                }else{
                    String cari=TCariItem.getText().toLowerCase();
                    for(JsonNode list:response){
                        if(list.path("Kode").asText().toLowerCase().contains(cari)||list.path("Nama").asText().toLowerCase().contains(cari)){
                            tabModeItem.addRow(new Object[]{
                                false,list.path("Kode").asText(),list.path("Nama").asText(),"Sesuai","","",""
                            });
                        }
                    }
                }
            }
            myObj.close();
        }catch(Exception e){
            if(e.toString().contains("java.io.FileNotFoundException")){
                tampilItem();
            }else{
                System.out.println("Notifikasi : "+e);
            }
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            response = null;
            root = null;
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
        if(cariicra!=null){
            cariicra.dispose();
        }
        if(itemmonitoring!=null){
            itemmonitoring.dispose();
        }
        if(pegawai!=null){
            pegawai.dispose();
        }
        super.dispose();
    }
}
