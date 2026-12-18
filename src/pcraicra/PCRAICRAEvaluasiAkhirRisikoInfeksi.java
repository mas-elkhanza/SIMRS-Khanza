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
public final class PCRAICRAEvaluasiAkhirRisikoInfeksi extends javax.swing.JDialog {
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
    private String[] kode,nama,hasil,ket;
    private PCRAICRACariICRA cariicra;
    private PCRAICRAItemEvaluasiInfeksi itemevaluasi;
    private DlgCariPegawai pegawai;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public PCRAICRAEvaluasiAkhirRisikoInfeksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.Evaluasi","No.ICRA","Nama Proyek","Lokasi Proyek","Pelaksana","Kelas ICRA","Perlu Izin","Keputusan Pengkajian",
                "Persyaratan Pengkajian","Tgl.Evaluasi","Jenis Sampel","Hasil Sampel","Temuan","Rekomendasi","Kesimpulan","Pengawas",
                "NIP PPI","Tim PPI","NIP IPSRS","IPSRS","NIP K3RS","K3RS"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 22; i++) {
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
                column.setPreferredWidth(110);
            }else if(i==11){
                column.setPreferredWidth(130);
            }else if(i==12){
                column.setPreferredWidth(200);
            }else if(i==13){
                column.setPreferredWidth(200);
            }else if(i==14){
                column.setPreferredWidth(140);
            }else if(i==15){
                column.setPreferredWidth(120);
            }else if(i==16){
                column.setPreferredWidth(90);
            }else if(i==17){
                column.setPreferredWidth(140);
            }else if(i==18){
                column.setPreferredWidth(90);
            }else if(i==19){
                column.setPreferredWidth(140);
            }else if(i==20){
                column.setPreferredWidth(90);
            }else if(i==21){
                column.setPreferredWidth(140);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeItemData=new DefaultTableModel(null,new Object[]{"Kode","Item Evaluasi","Hasil","Keterangan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbItemData.setModel(tabModeItemData);
        tbItemData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItemData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (i = 0; i < 4; i++) {
            TableColumn column = tbItemData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(310);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(250);
            }
        }
        tbItemData.setDefaultRenderer(Object.class, new WarnaTable());

        ChkAccor.setSelected(false);
        isMenu();

        tabModeItem=new DefaultTableModel(null,new Object[]{"P","Kode","Item Evaluasi","Hasil","Keterangan"}){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0||colIndex==3||colIndex==4) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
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

        for (i = 0; i < 5; i++) {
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
                column.setPreferredWidth(308);
            }
        }
        tbItem.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        TCariItem.setDocument(new batasInput((int)100).getKata(TCariItem));
        NoEvaluasi.setDocument(new batasInput((int)20).getKata(NoEvaluasi));
        JenisSampel.setDocument(new batasInput((int)50).getKata(JenisSampel));
        HasilSampel.setDocument(new batasInput((int)100).getKata(HasilSampel));
        Temuan.setDocument(new batasInput((int)250).getKata(Temuan));
        Rekomendasi.setDocument(new batasInput((int)250).getKata(Rekomendasi));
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
        NoEvaluasi = new widget.TextBox();
        icLabel2 = new widget.Label();
        TanggalEvaluasi = new widget.Tanggal();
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
        icSep2 = new javax.swing.JSeparator();
        icLabel12 = new widget.Label();
        icLabel13 = new widget.Label();
        JenisSampel = new widget.TextBox();
        icLabel14 = new widget.Label();
        HasilSampel = new widget.TextBox();
        icSep3 = new javax.swing.JSeparator();
        icLabel15 = new widget.Label();
        Temuan = new widget.TextBox();
        icLabel16 = new widget.Label();
        icLabel17 = new widget.Label();
        Rekomendasi = new widget.TextBox();
        icLabel18 = new widget.Label();
        Kesimpulan = new widget.ComboBox();
        icSep4 = new javax.swing.JSeparator();
        icLabel19 = new widget.Label();
        KodePPI = new widget.TextBox();
        icLabel20 = new widget.Label();
        NamaPPI = new widget.TextBox();
        BtnPPI = new widget.Button();
        KodeIPSRS = new widget.TextBox();
        NamaIPSRS = new widget.TextBox();
        BtnIPSRS = new widget.Button();
        KodeK3RS = new widget.TextBox();
        NamaK3RS = new widget.TextBox();
        BtnK3RS = new widget.Button();
        icLabel23 = new widget.Label();
        PengawasPelaksana = new widget.TextBox();
        icLabel24 = new widget.Label();
        icLabelCariItem = new widget.Label();
        TCariItem = new widget.TextBox();
        BtnCariItem = new widget.Button();
        BtnAllItem = new widget.Button();
        BtnTambahItem = new widget.Button();
        NoPCRA = new widget.TextBox();
        icLabel31 = new widget.Label();
        icLabel30 = new widget.Label();
        icLabel32 = new widget.Label();
        icLabel33 = new widget.Label();
        icLabel34 = new widget.Label();
        icLabel35 = new widget.Label();
        icLabel36 = new widget.Label();
        icLabel37 = new widget.Label();
        icLabel38 = new widget.Label();
        icLabel39 = new widget.Label();
        icLabel40 = new widget.Label();
        icLabel41 = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormMenu = new widget.PanelBiasa();
        jLabelEvaluasiData = new widget.Label();
        TNoEvaluasiData = new widget.TextBox();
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
        MnFormulir.setText("Formulir Evaluasi Akhir ICRA");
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
        MnFormulirESign.setText("Formulir Evaluasi Akhir ICRA PDF E-Sign");
        MnFormulirESign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulirESign.setName("MnFormulirESign"); // NOI18N
        MnFormulirESign.setPreferredSize(new java.awt.Dimension(260, 26));
        MnFormulirESign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnFormulirESignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnFormulirESign);

        MnFormulirSertisign.setBackground(new java.awt.Color(255, 255, 254));
        MnFormulirSertisign.setForeground(new java.awt.Color(50, 50, 50));
        MnFormulirSertisign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnFormulirSertisign.setText("Formulir Evaluasi Akhir ICRA PDF Sertisign");
        MnFormulirSertisign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulirSertisign.setName("MnFormulirSertisign"); // NOI18N
        MnFormulirSertisign.setPreferredSize(new java.awt.Dimension(275, 26));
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Evaluasi Akhir Pengendalian Infeksi/ICRA) ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(870, 703));
        FormInput.setLayout(null);

        icLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel1.setText("No.Evaluasi");
        icLabel1.setName("icLabel1"); // NOI18N
        FormInput.add(icLabel1);
        icLabel1.setBounds(15, 10, 90, 23);

        NoEvaluasi.setHighlighter(null);
        NoEvaluasi.setName("NoEvaluasi"); // NOI18N
        NoEvaluasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoEvaluasiKeyPressed(evt);
            }
        });
        FormInput.add(NoEvaluasi);
        NoEvaluasi.setBounds(82, 10, 125, 23);

        icLabel2.setText("Tanggal :");
        icLabel2.setName("icLabel2"); // NOI18N
        FormInput.add(icLabel2);
        icLabel2.setBounds(218, 10, 60, 23);

        TanggalEvaluasi.setForeground(new java.awt.Color(50, 70, 50));
        TanggalEvaluasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-12-2026 20:47:00" }));
        TanggalEvaluasi.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TanggalEvaluasi.setName("TanggalEvaluasi"); // NOI18N
        TanggalEvaluasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalEvaluasiKeyPressed(evt);
            }
        });
        FormInput.add(TanggalEvaluasi);
        TanggalEvaluasi.setBounds(282, 10, 140, 23);

        icLabel3.setText("No.ICRA :");
        icLabel3.setName("icLabel3"); // NOI18N
        FormInput.add(icLabel3);
        icLabel3.setBounds(432, 10, 62, 23);

        NoICRA.setEditable(false);
        NoICRA.setHighlighter(null);
        NoICRA.setName("NoICRA"); // NOI18N
        NoICRA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoICRAKeyPressed(evt);
            }
        });
        FormInput.add(NoICRA);
        NoICRA.setBounds(498, 10, 125, 23);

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
        BtnICRA.setBounds(626, 10, 28, 23);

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
        icLabel11.setText("I. CHECKLIST PEMERIKSAAN AKHIR PEKERJAAN");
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

        icSep2.setBackground(new java.awt.Color(239, 244, 234));
        icSep2.setForeground(new java.awt.Color(239, 244, 234));
        icSep2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep2.setName("icSep2"); // NOI18N
        FormInput.add(icSep2);
        icSep2.setBounds(0, 460, 880, 1);

        icLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel12.setText("II. PENGAMBILAN SAMPEL (OPSIONAL)");
        icLabel12.setName("icLabel12"); // NOI18N
        FormInput.add(icLabel12);
        icLabel12.setBounds(15, 460, 500, 23);

        icLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel13.setText("Jenis Sampel");
        icLabel13.setName("icLabel13"); // NOI18N
        FormInput.add(icLabel13);
        icLabel13.setBounds(40, 480, 105, 23);

        JenisSampel.setHighlighter(null);
        JenisSampel.setName("JenisSampel"); // NOI18N
        JenisSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisSampelKeyPressed(evt);
            }
        });
        FormInput.add(JenisSampel);
        JenisSampel.setBounds(114, 480, 293, 23);

        icLabel14.setText("Hasil :");
        icLabel14.setName("icLabel14"); // NOI18N
        FormInput.add(icLabel14);
        icLabel14.setBounds(415, 480, 45, 23);

        HasilSampel.setHighlighter(null);
        HasilSampel.setName("HasilSampel"); // NOI18N
        HasilSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HasilSampelKeyPressed(evt);
            }
        });
        FormInput.add(HasilSampel);
        HasilSampel.setBounds(464, 480, 390, 23);

        icSep3.setBackground(new java.awt.Color(239, 244, 234));
        icSep3.setForeground(new java.awt.Color(239, 244, 234));
        icSep3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep3.setName("icSep3"); // NOI18N
        FormInput.add(icSep3);
        icSep3.setBounds(0, 510, 880, 1);

        icLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel15.setText("III. TEMUAN, REKOMENDASI DAN KESIMPULAN");
        icLabel15.setName("icLabel15"); // NOI18N
        FormInput.add(icLabel15);
        icLabel15.setBounds(15, 510, 500, 23);

        Temuan.setHighlighter(null);
        Temuan.setName("Temuan"); // NOI18N
        Temuan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TemuanKeyPressed(evt);
            }
        });
        FormInput.add(Temuan);
        Temuan.setBounds(90, 530, 764, 23);

        icLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel16.setText("Temuan");
        icLabel16.setName("icLabel16"); // NOI18N
        FormInput.add(icLabel16);
        icLabel16.setBounds(40, 530, 105, 23);

        icLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel17.setText("Rekomendasi");
        icLabel17.setName("icLabel17"); // NOI18N
        FormInput.add(icLabel17);
        icLabel17.setBounds(40, 560, 105, 23);

        Rekomendasi.setHighlighter(null);
        Rekomendasi.setName("Rekomendasi"); // NOI18N
        Rekomendasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RekomendasiKeyPressed(evt);
            }
        });
        FormInput.add(Rekomendasi);
        Rekomendasi.setBounds(116, 560, 738, 23);

        icLabel18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel18.setText("Kesimpulan");
        icLabel18.setName("icLabel18"); // NOI18N
        FormInput.add(icLabel18);
        icLabel18.setBounds(40, 590, 105, 23);

        Kesimpulan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Layak Dibuka Kembali", "Layak Dengan Catatan", "Belum Layak" }));
        Kesimpulan.setName("Kesimpulan"); // NOI18N
        Kesimpulan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesimpulanKeyPressed(evt);
            }
        });
        FormInput.add(Kesimpulan);
        Kesimpulan.setBounds(107, 590, 170, 23);

        icSep4.setBackground(new java.awt.Color(239, 244, 234));
        icSep4.setForeground(new java.awt.Color(239, 244, 234));
        icSep4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep4.setName("icSep4"); // NOI18N
        FormInput.add(icSep4);
        icSep4.setBounds(0, 620, 880, 1);

        icLabel19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel19.setText("IV. PETUGAS EVALUASI");
        icLabel19.setName("icLabel19"); // NOI18N
        FormInput.add(icLabel19);
        icLabel19.setBounds(15, 620, 500, 23);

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

        icLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabel20.setText("Tim PPI");
        icLabel20.setName("icLabel20"); // NOI18N
        FormInput.add(icLabel20);
        icLabel20.setBounds(40, 640, 70, 23);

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

        KodeIPSRS.setEditable(false);
        KodeIPSRS.setHighlighter(null);
        KodeIPSRS.setName("KodeIPSRS"); // NOI18N
        KodeIPSRS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodeIPSRSKeyPressed(evt);
            }
        });
        FormInput.add(KodeIPSRS);
        KodeIPSRS.setBounds(88, 670, 100, 23);

        NamaIPSRS.setEditable(false);
        NamaIPSRS.setHighlighter(null);
        NamaIPSRS.setName("NamaIPSRS"); // NOI18N
        FormInput.add(NamaIPSRS);
        NamaIPSRS.setBounds(191, 670, 220, 23);

        BtnIPSRS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnIPSRS.setMnemonic('2');
        BtnIPSRS.setToolTipText("Alt+2");
        BtnIPSRS.setName("BtnIPSRS"); // NOI18N
        BtnIPSRS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnIPSRSActionPerformed(evt);
            }
        });
        BtnIPSRS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnIPSRSKeyPressed(evt);
            }
        });
        FormInput.add(BtnIPSRS);
        BtnIPSRS.setBounds(413, 670, 28, 23);

        KodeK3RS.setEditable(false);
        KodeK3RS.setHighlighter(null);
        KodeK3RS.setName("KodeK3RS"); // NOI18N
        KodeK3RS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodeK3RSKeyPressed(evt);
            }
        });
        FormInput.add(KodeK3RS);
        KodeK3RS.setBounds(501, 640, 100, 23);

        NamaK3RS.setEditable(false);
        NamaK3RS.setHighlighter(null);
        NamaK3RS.setName("NamaK3RS"); // NOI18N
        FormInput.add(NamaK3RS);
        NamaK3RS.setBounds(604, 640, 220, 23);

        BtnK3RS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnK3RS.setMnemonic('2');
        BtnK3RS.setToolTipText("Alt+2");
        BtnK3RS.setName("BtnK3RS"); // NOI18N
        BtnK3RS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnK3RSActionPerformed(evt);
            }
        });
        BtnK3RS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnK3RSKeyPressed(evt);
            }
        });
        FormInput.add(BtnK3RS);
        BtnK3RS.setBounds(826, 640, 28, 23);

        icLabel23.setText("Pengawas (Pelaksana/Kontraktor) :");
        icLabel23.setName("icLabel23"); // NOI18N
        FormInput.add(icLabel23);
        icLabel23.setBounds(455, 670, 181, 23);

        PengawasPelaksana.setHighlighter(null);
        PengawasPelaksana.setName("PengawasPelaksana"); // NOI18N
        PengawasPelaksana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PengawasPelaksanaKeyPressed(evt);
            }
        });
        FormInput.add(PengawasPelaksana);
        PengawasPelaksana.setBounds(640, 670, 214, 23);

        icLabel24.setText("K3RS :");
        icLabel24.setName("icLabel24"); // NOI18N
        FormInput.add(icLabel24);
        icLabel24.setBounds(437, 640, 60, 23);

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

        NoPCRA.setEditable(false);
        NoPCRA.setHighlighter(null);
        NoPCRA.setName("NoPCRA"); // NOI18N
        FormInput.add(NoPCRA);
        NoPCRA.setBounds(729, 10, 125, 23);

        icLabel31.setText("No.PCRA :");
        icLabel31.setName("icLabel31"); // NOI18N
        FormInput.add(icLabel31);
        icLabel31.setBounds(664, 10, 62, 23);

        icLabel30.setText(":");
        icLabel30.setName("icLabel30"); // NOI18N
        FormInput.add(icLabel30);
        icLabel30.setBounds(0, 10, 78, 23);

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
        icLabel36.setBounds(0, 480, 110, 23);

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

        icLabel41.setText("IPSRS :");
        icLabel41.setName("icLabel41"); // NOI18N
        FormInput.add(icLabel41);
        icLabel41.setBounds(0, 670, 84, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Evaluasi", internalFrame2);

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

        jLabelEvaluasiData.setText("No.Evaluasi :");
        jLabelEvaluasiData.setName("jLabelEvaluasiData"); // NOI18N
        jLabelEvaluasiData.setPreferredSize(new java.awt.Dimension(92, 23));
        FormMenu.add(jLabelEvaluasiData);

        TNoEvaluasiData.setEditable(false);
        TNoEvaluasiData.setHighlighter(null);
        TNoEvaluasiData.setName("TNoEvaluasiData"); // NOI18N
        TNoEvaluasiData.setPreferredSize(new java.awt.Dimension(125, 23));
        FormMenu.add(TNoEvaluasiData);

        TNamaProyekData.setEditable(false);
        TNamaProyekData.setBackground(new java.awt.Color(245, 250, 240));
        TNamaProyekData.setHighlighter(null);
        TNamaProyekData.setName("TNamaProyekData"); // NOI18N
        TNamaProyekData.setPreferredSize(new java.awt.Dimension(207, 23));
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

        scrollItemData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Hasil Checklist Evaluasi : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        jLabel19.setText("Tgl.Evaluasi :");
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

        TabRawat.addTab("Data Evaluasi", internalFrame3);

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
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu item evaluasi..!!");
        }else if(NoEvaluasi.getText().trim().equals("")){
            Valid.textKosong(NoEvaluasi,"No.Evaluasi");
        }else if(NoICRA.getText().trim().equals("")){
            Valid.textKosong(BtnICRA,"No.ICRA (proyek)");
        }else if(KodePPI.getText().trim().equals("")||NamaPPI.getText().trim().equals("")){
            Valid.textKosong(BtnPPI,"Petugas Pemantau (Tim PPI)");
        }else if(KodeIPSRS.getText().trim().equals("")||NamaIPSRS.getText().trim().equals("")){
            Valid.textKosong(BtnIPSRS,"Petugas IPSRS");
        }else if(KodeK3RS.getText().trim().equals("")||NamaK3RS.getText().trim().equals("")){
            Valid.textKosong(BtnK3RS,"Petugas K3RS");
        }else{
            if(Sequel.menyimpantf("pcra_icra_evaluasi_akhir","?,?,?,?,?,?,?,?,?,?,?,?","Data",12,new String[]{
                NoEvaluasi.getText(),NoICRA.getText(),Valid.SetTgl(TanggalEvaluasi.getSelectedItem()+"")+" "+TanggalEvaluasi.getSelectedItem().toString().substring(11,19),
                JenisSampel.getText(),HasilSampel.getText(),Temuan.getText(),Rekomendasi.getText(),Kesimpulan.getSelectedItem().toString(),PengawasPelaksana.getText(),
                KodePPI.getText(),KodeIPSRS.getText(),KodeK3RS.getText()
            })==true){
                for (i = 0; i < tbItem.getRowCount(); i++) {
                    if(tbItem.getValueAt(i,0).toString().equals("true")){
                        Sequel.menyimpantf2("pcra_icra_evaluasi_akhir_item","?,?,?,?",4,new String[]{
                            NoEvaluasi.getText(),tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString()
                        });
                    }
                }
                tabMode.addRow(new Object[]{
                    NoEvaluasi.getText(),NoICRA.getText(),NamaProyek.getText(),LokasiProyek.getText(),Pelaksana.getText(),NamaKewaspadaan.getText(),PerluIzin.getText(),KeputusanPengkajian.getText(),
                    PersyaratanPengkajian.getText(),Valid.SetTgl(TanggalEvaluasi.getSelectedItem()+"")+" "+TanggalEvaluasi.getSelectedItem().toString().substring(11,19),JenisSampel.getText(),HasilSampel.getText(),
                    Temuan.getText(),Rekomendasi.getText(),Kesimpulan.getSelectedItem().toString(),PengawasPelaksana.getText(),KodePPI.getText(),NamaPPI.getText(),KodeIPSRS.getText(),NamaIPSRS.getText(),
                    KodeK3RS.getText(),NamaK3RS.getText()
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
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString())){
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
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu item evaluasi..!!");
        }else if(NoEvaluasi.getText().trim().equals("")){
            Valid.textKosong(NoEvaluasi,"No.Evaluasi");
        }else if(NoICRA.getText().trim().equals("")){
            Valid.textKosong(BtnICRA,"No.ICRA (proyek)");
        }else if(KodePPI.getText().trim().equals("")||NamaPPI.getText().trim().equals("")){
            Valid.textKosong(BtnPPI,"Petugas Pemantau (Tim PPI)");
        }else if(KodeIPSRS.getText().trim().equals("")||NamaIPSRS.getText().trim().equals("")){
            Valid.textKosong(BtnIPSRS,"Petugas IPSRS");
        }else if(KodeK3RS.getText().trim().equals("")||NamaK3RS.getText().trim().equals("")){
            Valid.textKosong(BtnK3RS,"Petugas K3RS");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString())){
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
                                        append("<td valign='top' colspan='22' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA EVALUASI AKHIR PENGENDALIAN INFEKSI/ICRA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Pelaksana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Kelas ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Perlu Izin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Persyaratan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Jenis Sampel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Hasil Sampel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Temuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Rekomendasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Pengawas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Tim PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP IPSRS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>IPSRS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP K3RS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>K3RS</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2900px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAEvaluasiAkhir.html");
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
                                        append("<td valign='top' colspan='22' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA EVALUASI AKHIR PENGENDALIAN INFEKSI/ICRA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Pelaksana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Kelas ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Perlu Izin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Persyaratan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Jenis Sampel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Hasil Sampel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Temuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Rekomendasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Pengawas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Tim PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP IPSRS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>IPSRS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP K3RS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>K3RS</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2900px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAEvaluasiAkhir.wps");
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
                                        append("<td valign='top' colspan='22' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA EVALUASI AKHIR PENGENDALIAN INFEKSI/ICRA<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Pelaksana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Kelas ICRA</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Perlu Izin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Persyaratan Pengkajian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Jenis Sampel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Hasil Sampel</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Temuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Rekomendasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kesimpulan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Pengawas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Tim PPI</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP IPSRS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>IPSRS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP K3RS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>K3RS</b></td>").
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2900px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAEvaluasiAkhir.xls");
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
                            "\"No.Evaluasi\";\"No.ICRA\";\"Nama Proyek\";\"Lokasi Proyek\";\"Pelaksana\";\"Kelas ICRA\";\"Perlu Izin\";\"Keputusan Pengkajian\";\"Persyaratan Pengkajian\";\"Tgl.Evaluasi\";\"Jenis Sampel\";\"Hasil Sampel\";\"Temuan\";\"Rekomendasi\";\"Kesimpulan\";\"Pengawas\";\"NIP PPI\";\"Tim PPI\";\"NIP IPSRS\";\"IPSRS\";\"NIP K3RS\";\"K3RS\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\";\"").append(tbObat.getValueAt(i,14).toString()).append("\";\"").append(tbObat.getValueAt(i,15).toString()).append("\";\"").append(tbObat.getValueAt(i,16).toString()).append("\";\"").append(tbObat.getValueAt(i,17).toString()).append("\";\"").append(tbObat.getValueAt(i,18).toString()).append("\";\"").append(tbObat.getValueAt(i,19).toString()).append("\";\"").append(tbObat.getValueAt(i,20).toString()).append("\";\"").append(tbObat.getValueAt(i,21).toString()).append("\"\n");
                        }
                        f = new File("DataPCRAICRAEvaluasiAkhir.csv");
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
            Valid.pindah(evt, BtnCari, NoEvaluasi);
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
            String noevaluasi=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),18).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),21).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),20).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),16).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
            Valid.MyReportqry("rptFormulirPCRAICRAEvaluasiAkhir.jasper","report","::[ Formulir Evaluasi Akhir Pengendalian Infeksi/ICRA ]::",
                "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,"+
                "pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,ppi.nama as nama_ppi,ipsrs.nama as nama_ipsrs,k3rs.nama as nama_k3rs,pcra_icra_item_evaluasi.nama_item,"+
                "pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from pcra_icra_evaluasi_akhir "+
                "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi "+
                "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                "inner join pegawai as k3rs on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs inner join pcra_icra_evaluasi_akhir_item on pcra_icra_evaluasi_akhir_item.no_evaluasi=pcra_icra_evaluasi_akhir.no_evaluasi "+
                "inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                "where pcra_icra_evaluasi_akhir.no_evaluasi='"+noevaluasi+"' order by pcra_icra_item_evaluasi.kode_item",param
            );
        }
    }//GEN-LAST:event_MnFormulirActionPerformed

    private void MnFormulirESignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirESignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString())||akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString())||akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString())){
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
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString())){
                String noevaluasi=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#1A");
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
                param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),21).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),20).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
                param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),16).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAEvaluasiAkhirTTE.jasper","report","::[ Formulir Evaluasi Akhir Pengendalian Infeksi/ICRA ]::",
                    "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,"+
                    "pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,ppi.nama as nama_ppi,ipsrs.nama as nama_ipsrs,k3rs.nama as nama_k3rs,pcra_icra_item_evaluasi.nama_item,"+
                    "pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from pcra_icra_evaluasi_akhir "+
                    "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi "+
                    "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                    "inner join pegawai as k3rs on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs inner join pcra_icra_evaluasi_akhir_item on pcra_icra_evaluasi_akhir_item.no_evaluasi=pcra_icra_evaluasi_akhir.no_evaluasi "+
                    "inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                    "where pcra_icra_evaluasi_akhir.no_evaluasi='"+noevaluasi+"' order by pcra_icra_item_evaluasi.kode_item",param
                )){
                    File f = new File("./report/rptFormulirPCRAICRAEvaluasiAkhirTTE.pdf");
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
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))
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
            }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString())){
                String noevaluasi=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),18).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                param.put("finger2","#1A");
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
                param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),16).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAEvaluasiAkhirTTE.jasper","report","::[ Formulir Evaluasi Akhir Pengendalian Infeksi/ICRA ]::",
                    "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,"+
                    "pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,ppi.nama as nama_ppi,ipsrs.nama as nama_ipsrs,k3rs.nama as nama_k3rs,pcra_icra_item_evaluasi.nama_item,"+
                    "pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from pcra_icra_evaluasi_akhir "+
                    "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi "+
                    "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                    "inner join pegawai as k3rs on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs inner join pcra_icra_evaluasi_akhir_item on pcra_icra_evaluasi_akhir_item.no_evaluasi=pcra_icra_evaluasi_akhir.no_evaluasi "+
                    "inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                    "where pcra_icra_evaluasi_akhir.no_evaluasi='"+noevaluasi+"' order by pcra_icra_item_evaluasi.kode_item",param
                )){
                    File f = new File("./report/rptFormulirPCRAICRAEvaluasiAkhirTTE.pdf");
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
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),21).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))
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
            }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString())){
                String noevaluasi=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),18).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
                param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),21).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),20).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                param.put("finger3","#1A");
                if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAEvaluasiAkhirTTE.jasper","report","::[ Formulir Evaluasi Akhir Pengendalian Infeksi/ICRA ]::",
                    "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,"+
                    "pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,ppi.nama as nama_ppi,ipsrs.nama as nama_ipsrs,k3rs.nama as nama_k3rs,pcra_icra_item_evaluasi.nama_item,"+
                    "pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from pcra_icra_evaluasi_akhir "+
                    "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi "+
                    "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                    "inner join pegawai as k3rs on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs inner join pcra_icra_evaluasi_akhir_item on pcra_icra_evaluasi_akhir_item.no_evaluasi=pcra_icra_evaluasi_akhir.no_evaluasi "+
                    "inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                    "where pcra_icra_evaluasi_akhir.no_evaluasi='"+noevaluasi+"' order by pcra_icra_item_evaluasi.kode_item",param
                )){
                    File f = new File("./report/rptFormulirPCRAICRAEvaluasiAkhirTTE.pdf");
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
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))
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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString())){
                    String noevaluasi=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("finger","#");
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
                    param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),21).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),20).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
                    param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),16).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                    if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAEvaluasiAkhirTTE.jasper","report","::[ Formulir Evaluasi Akhir Pengendalian Infeksi/ICRA ]::",
                        "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,"+
                        "pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,ppi.nama as nama_ppi,ipsrs.nama as nama_ipsrs,k3rs.nama as nama_k3rs,pcra_icra_item_evaluasi.nama_item,"+
                        "pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from pcra_icra_evaluasi_akhir "+
                        "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                        "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                        "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi "+
                        "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                        "inner join pegawai as k3rs on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs inner join pcra_icra_evaluasi_akhir_item on pcra_icra_evaluasi_akhir_item.no_evaluasi=pcra_icra_evaluasi_akhir.no_evaluasi "+
                        "inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                        "where pcra_icra_evaluasi_akhir.no_evaluasi='"+noevaluasi+"' order by pcra_icra_item_evaluasi.kode_item",param
                    )){
                        File f = new File("./report/rptFormulirPCRAICRAEvaluasiAkhirTTE.pdf");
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
                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),18).toString()+" Tanggal "+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))+"," +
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
                                    try (FileOutputStream fos = new FileOutputStream(new File("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                        fos.write(fileBytes);
                                        WindowPhrase.dispose();
                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                        Desktop.getDesktop().browse(new File("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString())){
                    String noevaluasi=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
                    param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),18).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                    param.put("finger2","#");
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
                    param.put("finger3","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),16).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                    if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAEvaluasiAkhirTTE.jasper","report","::[ Formulir Evaluasi Akhir Pengendalian Infeksi/ICRA ]::",
                        "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,"+
                        "pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,ppi.nama as nama_ppi,ipsrs.nama as nama_ipsrs,k3rs.nama as nama_k3rs,pcra_icra_item_evaluasi.nama_item,"+
                        "pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from pcra_icra_evaluasi_akhir "+
                        "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                        "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                        "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi "+
                        "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                        "inner join pegawai as k3rs on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs inner join pcra_icra_evaluasi_akhir_item on pcra_icra_evaluasi_akhir_item.no_evaluasi=pcra_icra_evaluasi_akhir.no_evaluasi "+
                        "inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                        "where pcra_icra_evaluasi_akhir.no_evaluasi='"+noevaluasi+"' order by pcra_icra_item_evaluasi.kode_item",param
                    )){
                        File f = new File("./report/rptFormulirPCRAICRAEvaluasiAkhirTTE.pdf");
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
                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),21).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),20).toString()+" Tanggal "+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))+"," +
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
                                    try (FileOutputStream fos = new FileOutputStream(new File("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                        fos.write(fileBytes);
                                        WindowPhrase.dispose();
                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                        Desktop.getDesktop().browse(new File("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString())){
                    String noevaluasi=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
                    param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),19).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),18).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
                    param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),21).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),20).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10));
                    param.put("finger3","#");
                    if(Valid.MyReportqryPDF2("rptFormulirPCRAICRAEvaluasiAkhirTTE.jasper","report","::[ Formulir Evaluasi Akhir Pengendalian Infeksi/ICRA ]::",
                        "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,"+
                        "pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,ppi.nama as nama_ppi,ipsrs.nama as nama_ipsrs,k3rs.nama as nama_k3rs,pcra_icra_item_evaluasi.nama_item,"+
                        "pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from pcra_icra_evaluasi_akhir "+
                        "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                        "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                        "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi "+
                        "inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                        "inner join pegawai as k3rs on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs inner join pcra_icra_evaluasi_akhir_item on pcra_icra_evaluasi_akhir_item.no_evaluasi=pcra_icra_evaluasi_akhir.no_evaluasi "+
                        "inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                        "where pcra_icra_evaluasi_akhir.no_evaluasi='"+noevaluasi+"' order by pcra_icra_item_evaluasi.kode_item",param
                    )){
                        File f = new File("./report/rptFormulirPCRAICRAEvaluasiAkhirTTE.pdf");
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
                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),17).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),16).toString()+" Tanggal "+tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().substring(0,10))+"," +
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
                                    try (FileOutputStream fos = new FileOutputStream(new File("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                        fos.write(fileBytes);
                                        WindowPhrase.dispose();
                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                        Desktop.getDesktop().browse(new File("PCRAICRAEvaluasiAkhirRisikoInfeksi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
            JenisSampel.requestFocus();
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
        if (itemevaluasi == null || !itemevaluasi.isDisplayable()) {
            itemevaluasi=new PCRAICRAItemEvaluasiInfeksi(null,false);
            itemevaluasi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            itemevaluasi.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    itemevaluasi=null;
                }
            });

            itemevaluasi.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            itemevaluasi.setLocationRelativeTo(internalFrame1);
        }
        if (itemevaluasi == null) return;
        if (itemevaluasi.isVisible()) {
            itemevaluasi.toFront();
            return;
        }
        itemevaluasi.setVisible(true);
    }//GEN-LAST:event_BtnTambahItemActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(Valid.daysOld("./cache/pcraicraitemevaluasi.iyem")>30){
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

    private void NoEvaluasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoEvaluasiKeyPressed
        Valid.pindah(evt,TCari,TanggalEvaluasi);
    }//GEN-LAST:event_NoEvaluasiKeyPressed

    private void TanggalEvaluasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalEvaluasiKeyPressed
        Valid.pindah2(evt,NoEvaluasi,NoICRA);
    }//GEN-LAST:event_TanggalEvaluasiKeyPressed

    private void NoICRAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoICRAKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnICRAActionPerformed(null);
        }else{
            Valid.pindah(evt,TanggalEvaluasi,TCariItem);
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
                    TCariItem.requestFocus();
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
        }else{
            Valid.pindah(evt,TanggalEvaluasi,TCariItem);
        }
    }//GEN-LAST:event_BtnICRAKeyPressed

    private void JenisSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JenisSampelKeyPressed
        Valid.pindah(evt,TCariItem,HasilSampel);
    }//GEN-LAST:event_JenisSampelKeyPressed

    private void HasilSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HasilSampelKeyPressed
        Valid.pindah(evt,JenisSampel,Temuan);
    }//GEN-LAST:event_HasilSampelKeyPressed

    private void TemuanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TemuanKeyPressed
        Valid.pindah(evt,HasilSampel,Rekomendasi);
    }//GEN-LAST:event_TemuanKeyPressed

    private void RekomendasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RekomendasiKeyPressed
        Valid.pindah(evt,Temuan,Kesimpulan);
    }//GEN-LAST:event_RekomendasiKeyPressed

    private void KesimpulanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesimpulanKeyPressed
        Valid.pindah(evt,Rekomendasi,KodePPI);
    }//GEN-LAST:event_KesimpulanKeyPressed

    private void KodePPIKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodePPIKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnPPIActionPerformed(null);
        }else{
            Valid.pindah(evt,Kesimpulan,KodeIPSRS);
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
            Valid.pindah(evt,Kesimpulan,KodeIPSRS);
        }
    }//GEN-LAST:event_BtnPPIKeyPressed

    private void BtnIPSRSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnIPSRSActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KodeIPSRS.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NamaIPSRS.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                    }
                    KodeIPSRS.requestFocus();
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
    }//GEN-LAST:event_BtnIPSRSActionPerformed

    private void BtnIPSRSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnIPSRSKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnIPSRSActionPerformed(null);
        }else{
            Valid.pindah(evt,KodePPI,KodeK3RS);
        }
    }//GEN-LAST:event_BtnIPSRSKeyPressed

    private void KodeK3RSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodeK3RSKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnK3RSActionPerformed(null);
        }else{
            Valid.pindah(evt,KodeIPSRS,PengawasPelaksana);
        }
    }//GEN-LAST:event_KodeK3RSKeyPressed

    private void BtnK3RSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnK3RSActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KodeK3RS.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NamaK3RS.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                    }
                    KodeK3RS.requestFocus();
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
    }//GEN-LAST:event_BtnK3RSActionPerformed

    private void BtnK3RSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnK3RSKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnK3RSActionPerformed(null);
        }else{
            Valid.pindah(evt,KodeIPSRS,PengawasPelaksana);
        }
    }//GEN-LAST:event_BtnK3RSKeyPressed

    private void PengawasPelaksanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PengawasPelaksanaKeyPressed
        Valid.pindah(evt,KodeK3RS,BtnSimpan);
    }//GEN-LAST:event_PengawasPelaksanaKeyPressed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            PCRAICRAEvaluasiAkhirRisikoInfeksi dialog = new PCRAICRAEvaluasiAkhirRisikoInfeksi(new javax.swing.JFrame(), true);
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

    private void KodeIPSRSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodeIPSRSKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnIPSRSActionPerformed(null);
        }else{
            Valid.pindah(evt,KodePPI,KodeK3RS);
        }
    }//GEN-LAST:event_KodeIPSRSKeyPressed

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
    private widget.Button BtnIPSRS;
    private widget.Button BtnK3RS;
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
    private widget.TextBox HasilSampel;
    private widget.TextBox JenisSampel;
    private widget.TextBox KeputusanPengkajian;
    private widget.ComboBox Kesimpulan;
    private widget.TextBox KodeIPSRS;
    private widget.TextBox KodeK3RS;
    private widget.TextBox KodePPI;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox LokasiProyek;
    private widget.MenuItem MnFormulir;
    private widget.MenuItem MnFormulirESign;
    private widget.MenuItem MnFormulirSertisign;
    private widget.TextBox NamaIPSRS;
    private widget.TextBox NamaK3RS;
    private widget.TextBox NamaKewaspadaan;
    private widget.TextBox NamaPPI;
    private widget.TextBox NamaProyek;
    private widget.TextBox NoEvaluasi;
    private widget.TextBox NoICRA;
    private widget.TextBox NoPCRA;
    private widget.PanelBiasa PanelAccor;
    private widget.TextBox Pelaksana;
    private widget.TextBox PengawasPelaksana;
    private widget.TextBox PerluIzin;
    private widget.TextBox PersyaratanPengkajian;
    private widget.PasswordBox Phrase;
    private widget.TextBox Rekomendasi;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollItem;
    private widget.TextBox TCari;
    private widget.TextBox TCariItem;
    private widget.TextBox TNamaProyekData;
    private widget.TextBox TNoEvaluasiData;
    private widget.TabPane TabRawat;
    private widget.Tanggal TanggalEvaluasi;
    private widget.TextBox Temuan;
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
    private widget.Label icLabel23;
    private widget.Label icLabel24;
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
    private widget.Label icLabel41;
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
    private widget.Label jLabelEvaluasiData;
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
                    "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_pengkajian_risiko_infeksi.keputusan,pcra_icra_pengkajian_risiko_infeksi.persyaratan,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_evaluasi_akhir.jenis_sampel,"+
                    "pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,pcra_icra_evaluasi_akhir.nik_ppi,ppi.nama as nama_ppi,pcra_icra_evaluasi_akhir.nik_ipsrs,"+
                    "ipsrs.nama as nama_ipsrs,pcra_icra_evaluasi_akhir.nik_k3rs,k3rs.nama as nama_k3rs from pcra_icra_evaluasi_akhir inner join pcra_icra_pengkajian_risiko_infeksi "+
                    "on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra inner join pcra_icra_kelas_kewaspadaan "+
                    "on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                    "inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs inner join pegawai as k3rs "+
                    "on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs where pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ? "+
                    "order by pcra_icra_evaluasi_akhir.tanggal_evaluasi"
                );
            }else{
                ps=koneksi.prepareStatement(
                    "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_pengkajian_risiko_infeksi.keputusan,pcra_icra_pengkajian_risiko_infeksi.persyaratan,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_evaluasi_akhir.jenis_sampel,"+
                    "pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,pcra_icra_evaluasi_akhir.rekomendasi,pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,pcra_icra_evaluasi_akhir.nik_ppi,ppi.nama as nama_ppi,pcra_icra_evaluasi_akhir.nik_ipsrs,"+
                    "ipsrs.nama as nama_ipsrs,pcra_icra_evaluasi_akhir.nik_k3rs,k3rs.nama as nama_k3rs from pcra_icra_evaluasi_akhir inner join pcra_icra_pengkajian_risiko_infeksi "+
                    "on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra inner join pcra_icra_kelas_kewaspadaan "+
                    "on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                    "inner join pegawai as ppi on ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi inner join pegawai as ipsrs on ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs inner join pegawai as k3rs "+
                    "on k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs where pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ? "+
                    "and (pcra_icra_evaluasi_akhir.no_evaluasi like ? or pcra_icra_evaluasi_akhir.no_icra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_kelas_kewaspadaan.nama_kewaspadaan like ? or pcra_icra_evaluasi_akhir.kesimpulan like ?)"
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
                        rs.getString("no_evaluasi"),rs.getString("no_icra"),rs.getString("nama_proyek"),rs.getString("lokasi_proyek"),rs.getString("pelaksana_proyek"),
                        rs.getString("nama_kewaspadaan"),rs.getString("perlu_izin"),rs.getString("keputusan"),rs.getString("persyaratan"),rs.getString("tanggal_evaluasi"),
                        rs.getString("jenis_sampel"),rs.getString("hasil_sampel"),rs.getString("temuan"),rs.getString("rekomendasi"),rs.getString("kesimpulan"),
                        rs.getString("pengawas_pelaksana"),rs.getString("nik_ppi"),rs.getString("nama_ppi"),rs.getString("nik_ipsrs"),rs.getString("nama_ipsrs"),
                        rs.getString("nik_k3rs"),rs.getString("nama_k3rs")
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
        JenisSampel.setText("");
        HasilSampel.setText("");
        Temuan.setText("");
        Rekomendasi.setText("");
        PengawasPelaksana.setText("");
        KodeIPSRS.setText("");
        NamaIPSRS.setText("");
        KodeK3RS.setText("");
        NamaK3RS.setText("");
        TanggalEvaluasi.setDate(new Date());
        Kesimpulan.setSelectedIndex(0);
        NoPCRA.setText("");
        TCariItem.setText("");
        Valid.tabelKosong(tabModeItem);
        tampilItem2();
        NoEvaluasi.requestFocus();
        TabRawat.setSelectedIndex(0);
        Valid.autoNomer3(
            "select ifnull(MAX(CONVERT(RIGHT(pcra_icra_evaluasi_akhir.no_evaluasi,3),signed)),0) from pcra_icra_evaluasi_akhir where date_format(pcra_icra_evaluasi_akhir.tanggal_evaluasi,'%Y-%m-%d')='"+Valid.SetTgl(TanggalEvaluasi.getSelectedItem()+"")+"' ",
            "ERI"+TanggalEvaluasi.getSelectedItem().toString().substring(6,10)+TanggalEvaluasi.getSelectedItem().toString().substring(3,5)+TanggalEvaluasi.getSelectedItem().toString().substring(0,2),3,NoEvaluasi
        );
    }

    private void getData() {
        if((ceksukses==false)&&(tbObat.getSelectedRow()!= -1)){
            NoEvaluasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            NoICRA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            NamaProyek.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            LokasiProyek.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Pelaksana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            NamaKewaspadaan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            PerluIzin.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            KeputusanPengkajian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            PersyaratanPengkajian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            JenisSampel.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            HasilSampel.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            Temuan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            Rekomendasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            PengawasPelaksana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            KodeIPSRS.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            NamaIPSRS.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            KodeK3RS.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            NamaK3RS.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            Valid.SetTgl2(TanggalEvaluasi,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Kesimpulan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            Valid.tabelKosong(tabModeItem);
            for (i = 0; i < tbItemData.getRowCount(); i++) {
                tabModeItem.addRow(new Object[]{
                    true,tbItemData.getValueAt(i,0).toString(),tbItemData.getValueAt(i,1).toString(),tbItemData.getValueAt(i,2).toString(),tbItemData.getValueAt(i,3).toString()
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
            TNoEvaluasiData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNamaProyekData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            try {
                Valid.tabelKosong(tabModeItemData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_item_evaluasi.kode_item,pcra_icra_item_evaluasi.nama_item,pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan "+
                    "from pcra_icra_evaluasi_akhir_item inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item "+
                    "where pcra_icra_evaluasi_akhir_item.no_evaluasi=?"
                );
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeItemData.addRow(new Object[]{rs.getString("kode_item"),rs.getString("nama_item"),rs.getString("hasil"),rs.getString("keterangan")});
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
        if(Sequel.mengedittf2("pcra_icra_evaluasi_akhir","no_evaluasi=?","no_icra=?,tanggal_evaluasi=?,jenis_sampel=?,hasil_sampel=?,temuan=?,rekomendasi=?,kesimpulan=?,pengawas_pelaksana=?,nik_ppi=?,nik_ipsrs=?,nik_k3rs=?,no_evaluasi=?",13,new String[]{
            NoICRA.getText(),Valid.SetTgl(TanggalEvaluasi.getSelectedItem()+"")+" "+TanggalEvaluasi.getSelectedItem().toString().substring(11,19),JenisSampel.getText(),HasilSampel.getText(),Temuan.getText(),Rekomendasi.getText(),Kesimpulan.getSelectedItem().toString(),
            PengawasPelaksana.getText(),KodePPI.getText(),KodeIPSRS.getText(),KodeK3RS.getText(),NoEvaluasi.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            Valid.tabelKosong(tabModeItemData);
            Sequel.meghapus("pcra_icra_evaluasi_akhir_item","no_evaluasi",NoEvaluasi.getText());
            for (i = 0; i < tbItem.getRowCount(); i++) {
                if(tbItem.getValueAt(i,0).toString().equals("true")){
                    if(Sequel.menyimpantf2("pcra_icra_evaluasi_akhir_item","?,?,?,?",4,new String[]{
                            NoEvaluasi.getText(),tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString()
                        })==true){
                            tabModeItemData.addRow(new Object[]{
                                tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,2).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString()
                            });
                    }
                }
            }
            int baris=tbObat.getSelectedRow();
            tabMode.setValueAt(NoEvaluasi.getText(),baris,0);
            tabMode.setValueAt(NoICRA.getText(),baris,1);
            tabMode.setValueAt(NamaProyek.getText(),baris,2);
            tabMode.setValueAt(LokasiProyek.getText(),baris,3);
            tabMode.setValueAt(Pelaksana.getText(),baris,4);
            tabMode.setValueAt(NamaKewaspadaan.getText(),baris,5);
            tabMode.setValueAt(PerluIzin.getText(),baris,6);
            tabMode.setValueAt(KeputusanPengkajian.getText(),baris,7);
            tabMode.setValueAt(PersyaratanPengkajian.getText(),baris,8);
            tabMode.setValueAt(Valid.SetTgl(TanggalEvaluasi.getSelectedItem()+"")+" "+TanggalEvaluasi.getSelectedItem().toString().substring(11,19),baris,9);
            tabMode.setValueAt(JenisSampel.getText(),baris,10);
            tabMode.setValueAt(HasilSampel.getText(),baris,11);
            tabMode.setValueAt(Temuan.getText(),baris,12);
            tabMode.setValueAt(Rekomendasi.getText(),baris,13);
            tabMode.setValueAt(Kesimpulan.getSelectedItem().toString(),baris,14);
            tabMode.setValueAt(PengawasPelaksana.getText(),baris,15);
            tabMode.setValueAt(KodePPI.getText(),baris,16);
            tabMode.setValueAt(NamaPPI.getText(),baris,17);
            tabMode.setValueAt(KodeIPSRS.getText(),baris,18);
            tabMode.setValueAt(NamaIPSRS.getText(),baris,19);
            tabMode.setValueAt(KodeK3RS.getText(),baris,20);
            tabMode.setValueAt(NamaK3RS.getText(),baris,21);
            TNoEvaluasiData.setText(NoEvaluasi.getText());
            TNamaProyekData.setText(NamaProyek.getText());
            emptTeks();
            TabRawat.setSelectedIndex(1);
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from pcra_icra_evaluasi_akhir where no_evaluasi=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TNoEvaluasiData.setText("");
            TNamaProyekData.setText("");
            Valid.tabelKosong(tabModeItemData);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getpcra_icra_evaluasi_akhir());
        BtnHapus.setEnabled(akses.getpcra_icra_evaluasi_akhir());
        BtnEdit.setEnabled(akses.getpcra_icra_evaluasi_akhir());
        BtnTambahItem.setEnabled(akses.getpcra_icra_item_evaluasi());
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
            file=new File("./cache/pcraicraitemevaluasi.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select pcra_icra_item_evaluasi.kode_item,pcra_icra_item_evaluasi.nama_item from pcra_icra_item_evaluasi"
            );
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    tabModeItem.addRow(new Object[]{false,rs.getString(1),rs.getString(2),"Sesuai",""});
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
                fileWriter.write("{\"pcraicraitemevaluasi\":["+iyembuilder+"]}");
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
                if(tbItem.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            pilih=new boolean[jml];
            kode=new String[jml];
            nama=new String[jml];
            hasil=new String[jml];
            ket=new String[jml];

            index=0;
            for(i=0;i<tbItem.getRowCount();i++){
                if(tbItem.getValueAt(i,0).toString().equals("true")){
                    pilih[index]=Boolean.parseBoolean(tbItem.getValueAt(i,0).toString());
                    kode[index]=tbItem.getValueAt(i,1).toString();
                    nama[index]=tbItem.getValueAt(i,2).toString();
                    hasil[index]=tbItem.getValueAt(i,3).toString();
                    ket[index]=tbItem.getValueAt(i,4).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabModeItem);

            for(i=0;i<jml;i++){
                tabModeItem.addRow(new Object[] {
                    pilih[i],kode[i],nama[i],hasil[i],ket[i]
                });
            }

            pilih=null;
            kode=null;
            nama=null;
            hasil=null;
            ket=null;

            myObj = new FileReader("./cache/pcraicraitemevaluasi.iyem");
            root = mapper.readTree(myObj);
            response = root.path("pcraicraitemevaluasi");
            if(response.isArray()){
                if(TCariItem.getText().trim().equals("")){
                    for(JsonNode list:response){
                        tabModeItem.addRow(new Object[]{
                            false,list.path("Kode").asText(),list.path("Nama").asText(),"Sesuai",""
                        });
                    }
                }else{
                    String cari=TCariItem.getText().toLowerCase();
                    for(JsonNode list:response){
                        if(list.path("Kode").asText().toLowerCase().contains(cari)||list.path("Nama").asText().toLowerCase().contains(cari)){
                            tabModeItem.addRow(new Object[]{
                                false,list.path("Kode").asText(),list.path("Nama").asText(),"Sesuai",""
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
        if(itemevaluasi!=null){
            itemevaluasi.dispose();
        }
        if(pegawai!=null){
            pegawai.dispose();
        }
        super.dispose();
    }
}
