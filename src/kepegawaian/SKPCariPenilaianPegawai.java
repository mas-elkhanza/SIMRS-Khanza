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
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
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
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.HyperlinkEvent;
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

public class SKPCariPenilaianPegawai extends javax.swing.JDialog {
    private final validasi Valid=new validasi();
    private String json="",emailpenandatangan="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private final Connection koneksi=koneksiDB.condb();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private final sekuel Sequel=new sekuel();
    private StringBuilder htmlContent;
    private int i=0;
    private DlgCariPegawai pegawai;
    private DlgCariSKPKategoriPenilaian kategori;

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public SKPCariPenilaianPegawai(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);

        NoPenilaian.setDocument(new batasInput((int)20).getKata(NoPenilaian));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));

        ChkInput.setSelected(false);
        isForm();

        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML2.setEditable(true);
        LoadHTML2.setEditorKit(kit);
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
                ".isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}"+
                ".head td{border-right: 1px solid #777777;font: 8.5px tahoma;height:10px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                "a{text-decoration:none;color:#323232;}"
        );

        Document doc = kit.createDefaultDocument();
        LoadHTML2.setDocument(doc);
        LoadHTML2.setEditable(false);
        LoadHTML2.addHyperlinkListener(e -> {
            if (HyperlinkEvent.EventType.ACTIVATED.equals(e.getEventType())) {
                NoPenilaian.setText(e.getDescription());
                NoPenilaian.requestFocus();
            }
        });
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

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
        scrollPane1 = new widget.ScrollPane();
        LoadHTML2 = new widget.editorpane();
        jPanel1 = new javax.swing.JPanel();
        panelisi1 = new widget.panelisi();
        jLabel11 = new widget.Label();
        Status = new widget.ComboBox();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        BtnPrint = new widget.Button();
        label9 = new widget.Label();
        LTotal = new widget.Label();
        BtnKeluar = new widget.Button();
        panelisi4 = new widget.panelisi();
        jLabel9 = new widget.Label();
        KdKategori = new widget.TextBox();
        btnKategori = new widget.Button();
        NmKategori = new widget.TextBox();
        jLabel10 = new widget.Label();
        Sasaran = new widget.ComboBox();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        FormInput = new widget.panelisi();
        label11 = new widget.Label();
        Tanggal1 = new widget.Tanggal();
        label12 = new widget.Label();
        Tanggal2 = new widget.Tanggal();
        label13 = new widget.Label();
        KdPenilai = new widget.TextBox();
        NmPenilai = new widget.TextBox();
        btnPenilai = new widget.Button();
        label17 = new widget.Label();
        KdDInilai = new widget.TextBox();
        NmDinilai = new widget.TextBox();
        btnDinilai = new widget.Button();
        NoPenilaian = new widget.TextBox();
        label15 = new widget.Label();
        BtnHapus = new widget.Button();
        BtnFormulir = new widget.Button();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Cari Data Penilaian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        LoadHTML2.setBorder(null);
        LoadHTML2.setName("LoadHTML2"); // NOI18N
        scrollPane1.setViewportView(LoadHTML2);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(816, 100));
        jPanel1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        jLabel11.setText("Status :");
        jLabel11.setName("jLabel11"); // NOI18N
        jLabel11.setPreferredSize(new java.awt.Dimension(47, 23));
        panelisi1.add(jLabel11);

        Status.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Proses Penilaian", "Keluar Hasil" }));
        Status.setName("Status"); // NOI18N
        Status.setPreferredSize(new java.awt.Dimension(130, 23));
        Status.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusKeyPressed(evt);
            }
        });
        panelisi1.add(Status);

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(62, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(185, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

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
        panelisi1.add(BtnCari);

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
        panelisi1.add(BtnAll);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(28, 23));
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

        label9.setText("Record :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(50, 23));
        panelisi1.add(label9);

        LTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotal.setText("0");
        LTotal.setName("LTotal"); // NOI18N
        LTotal.setPreferredSize(new java.awt.Dimension(57, 23));
        panelisi1.add(LTotal);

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

        jPanel1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi4.setLayout(null);

        jLabel9.setText("Kategori :");
        jLabel9.setName("jLabel9"); // NOI18N
        panelisi4.add(jLabel9);
        jLabel9.setBounds(0, 10, 62, 23);

        KdKategori.setEditable(false);
        KdKategori.setHighlighter(null);
        KdKategori.setName("KdKategori"); // NOI18N
        panelisi4.add(KdKategori);
        KdKategori.setBounds(66, 10, 70, 23);

        btnKategori.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnKategori.setMnemonic('1');
        btnKategori.setToolTipText("Alt+1");
        btnKategori.setName("btnKategori"); // NOI18N
        btnKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKategoriActionPerformed(evt);
            }
        });
        btnKategori.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnKategoriKeyPressed(evt);
            }
        });
        panelisi4.add(btnKategori);
        btnKategori.setBounds(360, 10, 28, 23);

        NmKategori.setEditable(false);
        NmKategori.setName("NmKategori"); // NOI18N
        panelisi4.add(NmKategori);
        NmKategori.setBounds(138, 10, 220, 23);

        jLabel10.setText("Sasaran :");
        jLabel10.setName("jLabel10"); // NOI18N
        panelisi4.add(jLabel10);
        jLabel10.setBounds(390, 10, 60, 23);

        Sasaran.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "1. Mengidentifikasi Pasien Dengan Benar", "2. Meningkatkan Komunikasi Yang Efektif", "3. Meningkatkan Keamanan Obat-obatan Yang Harus Diwaspadai", "4. Memastikan Lokasi Pembedahan Yang Benar, Prosedur Yang Benar, Pembedahan Pada Pasien Yang Benar", "5. Mengurangi Risiko Infeksi Akibat Perawatan Kesehatan", "6. Mengurangi Risiko Cidera Pasien Akibat Terjatuh" }));
        Sasaran.setName("Sasaran"); // NOI18N
        Sasaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SasaranKeyPressed(evt);
            }
        });
        panelisi4.add(Sasaran);
        Sasaran.setBounds(454, 10, 302, 23);

        jPanel1.add(panelisi4, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel1, java.awt.BorderLayout.PAGE_END);

        PanelInput.setBackground(new java.awt.Color(255, 255, 255));
        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 95));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('M');
        ChkInput.setText(".: Filter Data");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 74));
        FormInput.setLayout(null);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(0, 40, 60, 23);

        Tanggal1.setDisplayFormat("dd-MM-yyyy");
        Tanggal1.setName("Tanggal1"); // NOI18N
        Tanggal1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal1KeyPressed(evt);
            }
        });
        FormInput.add(Tanggal1);
        Tanggal1.setBounds(64, 40, 90, 23);

        label12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label12.setText("s.d.");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label12);
        label12.setBounds(157, 40, 27, 23);

        Tanggal2.setDisplayFormat("dd-MM-yyyy");
        Tanggal2.setName("Tanggal2"); // NOI18N
        Tanggal2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal2KeyPressed(evt);
            }
        });
        FormInput.add(Tanggal2);
        Tanggal2.setBounds(187, 40, 90, 23);

        label13.setText("Yang Menilai :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label13);
        label13.setBounds(290, 10, 90, 23);

        KdPenilai.setEditable(false);
        KdPenilai.setName("KdPenilai"); // NOI18N
        KdPenilai.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPenilai);
        KdPenilai.setBounds(384, 10, 120, 23);

        NmPenilai.setEditable(false);
        NmPenilai.setName("NmPenilai"); // NOI18N
        NmPenilai.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPenilai);
        NmPenilai.setBounds(506, 10, 220, 23);

        btnPenilai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPenilai.setMnemonic('2');
        btnPenilai.setToolTipText("Alt+2");
        btnPenilai.setName("btnPenilai"); // NOI18N
        btnPenilai.setPreferredSize(new java.awt.Dimension(28, 23));
        btnPenilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPenilaiActionPerformed(evt);
            }
        });
        btnPenilai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnPenilaiKeyPressed(evt);
            }
        });
        FormInput.add(btnPenilai);
        btnPenilai.setBounds(728, 10, 28, 23);

        label17.setText("Yang Dinilai :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label17);
        label17.setBounds(290, 40, 90, 23);

        KdDInilai.setEditable(false);
        KdDInilai.setName("KdDInilai"); // NOI18N
        KdDInilai.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDInilai);
        KdDInilai.setBounds(384, 40, 120, 23);

        NmDinilai.setEditable(false);
        NmDinilai.setName("NmDinilai"); // NOI18N
        NmDinilai.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDinilai);
        NmDinilai.setBounds(506, 40, 220, 23);

        btnDinilai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnDinilai.setMnemonic('2');
        btnDinilai.setToolTipText("Alt+2");
        btnDinilai.setName("btnDinilai"); // NOI18N
        btnDinilai.setPreferredSize(new java.awt.Dimension(28, 23));
        btnDinilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDinilaiActionPerformed(evt);
            }
        });
        btnDinilai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnDinilaiKeyPressed(evt);
            }
        });
        FormInput.add(btnDinilai);
        btnDinilai.setBounds(728, 40, 28, 23);

        NoPenilaian.setName("NoPenilaian"); // NOI18N
        NoPenilaian.setPreferredSize(new java.awt.Dimension(207, 23));
        NoPenilaian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoPenilaianKeyPressed(evt);
            }
        });
        FormInput.add(NoPenilaian);
        NoPenilaian.setBounds(64, 10, 151, 23);

        label15.setText("Nomor :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(label15);
        label15.setBounds(0, 10, 60, 23);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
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
        FormInput.add(BtnHapus);
        BtnHapus.setBounds(218, 10, 28, 23);

        BtnFormulir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item (copy).png"))); // NOI18N
        BtnFormulir.setToolTipText("Formulir Pengkajian SKP");
        BtnFormulir.setName("BtnFormulir"); // NOI18N
        BtnFormulir.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnFormulir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFormulirActionPerformed(evt);
            }
        });
        BtnFormulir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnFormulirKeyPressed(evt);
            }
        });
        FormInput.add(BtnFormulir);
        BtnFormulir.setBounds(249, 10, 28, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Status.requestFocus();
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
        NoPenilaian.setText("");
        KdPenilai.setText("");
        NmPenilai.setText("");
        KdDInilai.setText("");
        NmDinilai.setText("");
        KdKategori.setText("");
        NmKategori.setText("");
        Sasaran.setSelectedIndex(0);
        Status.setSelectedIndex(0);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(LTotal.getText().equals("0")){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try {
                File g = new File("filepenilaian.css");
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                    ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".head td{border-right: 1px solid #777777;font: 8.5px tahoma;height:10px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi a{text-decoration:none;color:#8b9b95;padding:0 0 0 0px;font-family: Tahoma;font-size: 8.5px;}"+
                    ".isi2 td{font: 8.5px tahoma;height:12px;background: #ffffff;color:#323232;}"+
                    ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
                );
                bg.close();

                File f;
                BufferedWriter bw;
                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (Word)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<body>").
                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'>").
                                            append("<td valign='top' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN PENGKAJIAN PETUGAS/DOKTER DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                    append("</table>");
                        f = new File("LaporanPenilaianSKP.html");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML2.getText().replaceAll("<head>","<head><link href=\"filepenilaian.css\" rel=\"stylesheet\" type=\"text/css\" />").replaceAll("<body>",htmlContent.toString()));
                        bw.close();
                        htmlContent=null;
                        Desktop.getDesktop().browse(f.toURI());
                        break;
                    case "Laporan 2 (WPS)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<body>").
                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'>").
                                            append("<td valign='top' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN PENGKAJIAN PETUGAS/DOKTER DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                    append("</table>");
                        f = new File("LaporanPenilaianSKP.wps");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML2.getText().replaceAll("<head>","<head><link href=\"filepenilaian.css\" rel=\"stylesheet\" type=\"text/css\" />").replaceAll("<body>",htmlContent.toString()));
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 3 (Excel)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<body>").
                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'>").
                                            append("<td valign='top' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN PENGKAJIAN PETUGAS/DOKTER DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                    append("</table>");
                        f = new File("LaporanPenilaianSKP.xls");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML2.getText().replaceAll("<head>","<head><link href=\"filepenilaian.css\" rel=\"stylesheet\" type=\"text/css\" />").replaceAll("<body>",htmlContent.toString()));
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 4 (Word)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<body>").
                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>").
                                        append("<tr class='isi2'>").
                                            append("<td valign='top' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN PENGKAJIAN PETUGAS/DOKTER DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                    append("</table>");
                        f = new File("LaporanPenilaianSKP.doc");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML2.getText().replaceAll("<head>","<head><link href=\"filepenilaian.css\" rel=\"stylesheet\" type=\"text/css\" />").replaceAll("<body>",htmlContent.toString()));
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            }
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void Tanggal2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal2KeyPressed
        Valid.pindah2(evt,Tanggal1,btnPenilai);
    }//GEN-LAST:event_Tanggal2KeyPressed

    private void Tanggal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal1KeyPressed
        Valid.pindah2(evt,BtnFormulir,Tanggal2);
    }//GEN-LAST:event_Tanggal1KeyPressed

    private void btnPenilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPenilaiActionPerformed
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
                    btnPenilai.requestFocus();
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
    }//GEN-LAST:event_btnPenilaiActionPerformed

    private void btnDinilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDinilaiActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KdDInilai.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NmDinilai.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                    }
                    btnDinilai.requestFocus();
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
    }//GEN-LAST:event_btnDinilaiActionPerformed

    private void NoPenilaianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoPenilaianKeyPressed
        Valid.pindah(evt,TCari,BtnHapus);
    }//GEN-LAST:event_NoPenilaianKeyPressed

    private void btnKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKategoriActionPerformed
        if (kategori == null || !kategori.isDisplayable()) {
            kategori=new DlgCariSKPKategoriPenilaian(null,false);
            kategori.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            kategori.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(kategori.getTable().getSelectedRow()!= -1){
                        KdKategori.setText(kategori.getTable().getValueAt(kategori.getTable().getSelectedRow(),0).toString());
                        NmKategori.setText(kategori.getTable().getValueAt(kategori.getTable().getSelectedRow(),1).toString());
                    }
                    btnKategori.requestFocus();
                    kategori=null;
                }
            });

            kategori.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kategori.setLocationRelativeTo(internalFrame1);
        }
        if (kategori == null) return;
        if (!kategori.isVisible()) {
            kategori.isCek();
            kategori.emptTeks();
        }

        if (kategori.isVisible()) {
            kategori.toFront();
            return;
        }
        kategori.setVisible(true);
    }//GEN-LAST:event_btnKategoriActionPerformed

    private void btnKategoriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnKategoriKeyPressed
        Valid.pindah(evt,btnDinilai,Sasaran);
    }//GEN-LAST:event_btnKategoriKeyPressed

    private void SasaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SasaranKeyPressed
        Valid.pindah(evt,btnKategori,Status);
    }//GEN-LAST:event_SasaranKeyPressed

    private void StatusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusKeyPressed
        Valid.pindah(evt,Sasaran,TCari);
    }//GEN-LAST:event_StatusKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(KdDInilai.getText().equals("")){
            htmlContent = new StringBuilder();
            htmlContent.append("<tr class='head'>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='95px'>No.Pengkajian</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='200px'>Yang Dinilai</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='200px'>Yang Menilai</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='105px'>Tanggal</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='300px'>Keterangan</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='100px'>Status</td>").
                        append("</tr>");
            LoadHTML2.setText(
                        "<html>"+
                          "<table width='100%' border='0' align='left' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                           htmlContent.toString()+
                          "</table>"+
                        "</html>");
            htmlContent=null;
        }else{
            runBackground(() ->tampil());
        }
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

    private void btnPenilaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnPenilaiKeyPressed
        Valid.pindah(evt,Tanggal2,btnDinilai);
    }//GEN-LAST:event_btnPenilaiKeyPressed

    private void btnDinilaiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnDinilaiKeyPressed
        Valid.pindah(evt,btnPenilai,btnKategori);
    }//GEN-LAST:event_btnDinilaiKeyPressed

    private void BtnFormulirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFormulirActionPerformed
        String pilihan =(String)JOptionPane.showInputDialog(null,"Silahkan pilih cetakan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan","Laporan PDF E-Sign","Laporan PDF Sertisign"},"Laporan");
        if(pilihan==null){
            pilihan="";
        }
        if(pilihan.equals("Laporan")){
            if(NoPenilaian.getText().trim().equals("")){
                Valid.textKosong(NoPenilaian,"No.Pengkajian");
            }else if(ceksukses==true){
                JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
            }else{
                try {
                    ps=koneksi.prepareStatement(
                        "select skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,sha1(sidikjari_penilai.sidikjari) as finger_penilai,"+
                        "skp_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,sha1(sidikjari_dinilai.sidikjari) as finger_dinilai from skp_penilaian "+
                        "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "left join sidikjari as sidikjari_penilai on sidikjari_penilai.id=penilai.id left join sidikjari as sidikjari_dinilai on sidikjari_dinilai.id=dinilai.id "+
                        "where skp_penilaian.nomor_penilaian=? limit 1"
                    );
                    try {
                        ps.setString(1,NoPenilaian.getText().trim());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            Map<String, Object> param = new HashMap<>();
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_penilai")+"\nID "+(rs.getString("finger_penilai")==null?rs.getString("nik_penilai"):rs.getString("finger_penilai"))+"\n"+rs.getString("tanggal").substring(0,10));
                            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_dinilai")+"\nID "+(rs.getString("finger_dinilai")==null?rs.getString("nik_dinilai"):rs.getString("finger_dinilai"))+"\n"+rs.getString("tanggal").substring(0,10));
                            Valid.MyReportqry("rptFormulirSKPPenilaianPegawai.jasper","report","::[ Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                                "select skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,skp_penilaian.nik_dinilai,"+
                                "dinilai.nama as nama_dinilai,dinilai.jbtn,departemen.nama as departemen,skp_penilaian.keterangan,skp_kategori_penilaian.sasaran,"+
                                "skp_kategori_penilaian.nama_kategori,skp_kriteria_penilaian.nama_kriteria,skp_detail_penilaian.skala_penilaian from skp_penilaian "+
                                "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                                "inner join departemen on departemen.dep_id=dinilai.departemen "+
                                "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                                "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                                "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                                "where skp_penilaian.nomor_penilaian='"+NoPenilaian.getText().trim()+"' "+
                                "order by skp_kategori_penilaian.sasaran,skp_kategori_penilaian.kode_kategori,skp_kriteria_penilaian.kode_kriteria",param
                            );
                        }else{
                            JOptionPane.showMessageDialog(null,"Maaf, No.Pengkajian tidak ditemukan atau belum ada kriteria yang dinilai...!!!!");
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
                    System.out.println("Notifikasi : "+e);
                }
            }
        }else if(pilihan.equals("Laporan PDF E-Sign")){
            if(NoPenilaian.getText().trim().equals("")){
                Valid.textKosong(NoPenilaian,"No.Pengkajian");
            }else if(ceksukses==true){
                JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
            }else{
                boolean bisatandatangan=false;
                try {
                    ps=koneksi.prepareStatement(
                        "select skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,sha1(sidikjari_penilai.sidikjari) as finger_penilai,"+
                        "skp_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,sha1(sidikjari_dinilai.sidikjari) as finger_dinilai from skp_penilaian "+
                        "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "left join sidikjari as sidikjari_penilai on sidikjari_penilai.id=penilai.id left join sidikjari as sidikjari_dinilai on sidikjari_dinilai.id=dinilai.id "+
                        "where skp_penilaian.nomor_penilaian=? limit 1"
                    );
                    try {
                        ps.setString(1,NoPenilaian.getText().trim());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            if(akses.getkode().equals(rs.getString("nik_penilai"))||akses.getkode().equals(rs.getString("nik_dinilai"))){
                                bisatandatangan=true;
                            }
                        }else{
                            JOptionPane.showMessageDialog(null,"Maaf, No.Pengkajian tidak ditemukan atau belum ada kriteria yang dinilai...!!!!");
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
                    System.out.println("Notifikasi : "+e);
                }
                if(bisatandatangan){
                    WindowPhrase.setAlwaysOnTop(true);
                    WindowPhrase.setLocationRelativeTo(internalFrame1);
                    WindowPhrase.setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter atau petugas yang bersangkutan..!!");
                }
            }
        }else if(pilihan.equals("Laporan PDF Sertisign")){
            if(NoPenilaian.getText().trim().equals("")){
                Valid.textKosong(NoPenilaian,"No.Pengkajian");
            }else if(ceksukses==true){
                JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
            }else{
                try {
                    ps=koneksi.prepareStatement(
                        "select skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,sha1(sidikjari_penilai.sidikjari) as finger_penilai,"+
                        "skp_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,sha1(sidikjari_dinilai.sidikjari) as finger_dinilai from skp_penilaian "+
                        "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "left join sidikjari as sidikjari_penilai on sidikjari_penilai.id=penilai.id left join sidikjari as sidikjari_dinilai on sidikjari_dinilai.id=dinilai.id "+
                        "where skp_penilaian.nomor_penilaian=? limit 1"
                    );
                    try {
                        ps.setString(1,NoPenilaian.getText().trim());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            if(akses.getkode().equals(rs.getString("nik_penilai"))){
                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                param.put("finger","#1A");
                                param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_dinilai")+"\nID "+(rs.getString("finger_dinilai")==null?rs.getString("nik_dinilai"):rs.getString("finger_dinilai"))+"\n"+rs.getString("tanggal").substring(0,10));
                                if(Valid.MyReportqryPDF2("rptFormulirSKPPenilaianPegawaiTTE.jasper","report","::[ Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                                    "select skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,skp_penilaian.nik_dinilai,"+
                                    "dinilai.nama as nama_dinilai,dinilai.jbtn,departemen.nama as departemen,skp_penilaian.keterangan,skp_kategori_penilaian.sasaran,"+
                                    "skp_kategori_penilaian.nama_kategori,skp_kriteria_penilaian.nama_kriteria,skp_detail_penilaian.skala_penilaian from skp_penilaian "+
                                    "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                                    "inner join departemen on departemen.dep_id=dinilai.departemen "+
                                    "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                                    "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                                    "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                                    "where skp_penilaian.nomor_penilaian='"+NoPenilaian.getText().trim()+"' "+
                                    "order by skp_kategori_penilaian.sasaran,skp_kategori_penilaian.kode_kategori,skp_kriteria_penilaian.kode_kriteria",param
                                )){
                                    File f = new File("./report/rptFormulirSKPPenilaianPegawaiTTE.pdf");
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
                                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_penilai")+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+rs.getString("tanggal").substring(0,10))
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
                            }else if(akses.getkode().equals(rs.getString("nik_dinilai"))){
                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_penilai")+"\nID "+(rs.getString("finger_penilai")==null?rs.getString("nik_penilai"):rs.getString("finger_penilai"))+"\n"+rs.getString("tanggal").substring(0,10));
                                param.put("finger2","#1A");
                                if(Valid.MyReportqryPDF2("rptFormulirSKPPenilaianPegawaiTTE.jasper","report","::[ Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                                    "select skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,skp_penilaian.nik_dinilai,"+
                                    "dinilai.nama as nama_dinilai,dinilai.jbtn,departemen.nama as departemen,skp_penilaian.keterangan,skp_kategori_penilaian.sasaran,"+
                                    "skp_kategori_penilaian.nama_kategori,skp_kriteria_penilaian.nama_kriteria,skp_detail_penilaian.skala_penilaian from skp_penilaian "+
                                    "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                                    "inner join departemen on departemen.dep_id=dinilai.departemen "+
                                    "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                                    "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                                    "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                                    "where skp_penilaian.nomor_penilaian='"+NoPenilaian.getText().trim()+"' "+
                                    "order by skp_kategori_penilaian.sasaran,skp_kategori_penilaian.kode_kategori,skp_kriteria_penilaian.kode_kriteria",param
                                )){
                                    File f = new File("./report/rptFormulirSKPPenilaianPegawaiTTE.pdf");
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
                                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_dinilai")+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+rs.getString("tanggal").substring(0,10))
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
                            JOptionPane.showMessageDialog(null,"Maaf, No.Pengkajian tidak ditemukan atau belum ada kriteria yang dinilai...!!!!");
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
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }//GEN-LAST:event_BtnFormulirActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf").toURI());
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
            if(NoPenilaian.getText().trim().equals("")){
                Valid.textKosong(NoPenilaian,"No.Pengkajian");
            }else if(ceksukses==true){
                JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
            }else{
                try {
                    ps=koneksi.prepareStatement(
                        "select skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,sha1(sidikjari_penilai.sidikjari) as finger_penilai,"+
                        "skp_penilaian.nik_dinilai,dinilai.nama as nama_dinilai,sha1(sidikjari_dinilai.sidikjari) as finger_dinilai from skp_penilaian "+
                        "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "left join sidikjari as sidikjari_penilai on sidikjari_penilai.id=penilai.id left join sidikjari as sidikjari_dinilai on sidikjari_dinilai.id=dinilai.id "+
                        "where skp_penilaian.nomor_penilaian=? limit 1"
                    );
                    try {
                        ps.setString(1,NoPenilaian.getText().trim());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            if(akses.getkode().equals(rs.getString("nik_penilai"))){
                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                param.put("finger","#");
                                param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_dinilai")+"\nID "+(rs.getString("finger_dinilai")==null?rs.getString("nik_dinilai"):rs.getString("finger_dinilai"))+"\n"+rs.getString("tanggal").substring(0,10));
                                if(Valid.MyReportqryPDF2("rptFormulirSKPPenilaianPegawaiTTE.jasper","report","::[ Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                                    "select skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,skp_penilaian.nik_dinilai,"+
                                    "dinilai.nama as nama_dinilai,dinilai.jbtn,departemen.nama as departemen,skp_penilaian.keterangan,skp_kategori_penilaian.sasaran,"+
                                    "skp_kategori_penilaian.nama_kategori,skp_kriteria_penilaian.nama_kriteria,skp_detail_penilaian.skala_penilaian from skp_penilaian "+
                                    "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                                    "inner join departemen on departemen.dep_id=dinilai.departemen "+
                                    "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                                    "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                                    "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                                    "where skp_penilaian.nomor_penilaian='"+NoPenilaian.getText().trim()+"' "+
                                    "order by skp_kategori_penilaian.sasaran,skp_kategori_penilaian.kode_kategori,skp_kriteria_penilaian.kode_kriteria",param
                                )){
                                    File f = new File("./report/rptFormulirSKPPenilaianPegawaiTTE.pdf");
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
                                                 "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+rs.getString("nama_penilai")+" ID "+rs.getString("nik_penilai")+" Tanggal "+rs.getString("tanggal").substring(0,10))+"," +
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
                                                try (FileOutputStream fos = new FileOutputStream(new File("SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf"))) {
                                                    byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                                    fos.write(fileBytes);
                                                    WindowPhrase.dispose();
                                                    JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                                    Desktop.getDesktop().browse(new File("SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf").toURI());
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
                            }else if(akses.getkode().equals(rs.getString("nik_dinilai"))){
                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nama_penilai")+"\nID "+(rs.getString("finger_penilai")==null?rs.getString("nik_penilai"):rs.getString("finger_penilai"))+"\n"+rs.getString("tanggal").substring(0,10));
                                param.put("finger2","#");
                                if(Valid.MyReportqryPDF2("rptFormulirSKPPenilaianPegawaiTTE.jasper","report","::[ Pengkajian Petugas/Dokter Dalam Implementasi Sasaran Keselamatan Pasien ]::",
                                    "select skp_penilaian.nomor_penilaian,skp_penilaian.tanggal,skp_penilaian.nik_penilai,penilai.nama as nama_penilai,skp_penilaian.nik_dinilai,"+
                                    "dinilai.nama as nama_dinilai,dinilai.jbtn,departemen.nama as departemen,skp_penilaian.keterangan,skp_kategori_penilaian.sasaran,"+
                                    "skp_kategori_penilaian.nama_kategori,skp_kriteria_penilaian.nama_kriteria,skp_detail_penilaian.skala_penilaian from skp_penilaian "+
                                    "inner join pegawai as penilai on penilai.nik=skp_penilaian.nik_penilai inner join pegawai as dinilai on dinilai.nik=skp_penilaian.nik_dinilai "+
                                    "inner join departemen on departemen.dep_id=dinilai.departemen "+
                                    "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                                    "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                                    "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                                    "where skp_penilaian.nomor_penilaian='"+NoPenilaian.getText().trim()+"' "+
                                    "order by skp_kategori_penilaian.sasaran,skp_kategori_penilaian.kode_kategori,skp_kriteria_penilaian.kode_kriteria",param
                                )){
                                    File f = new File("./report/rptFormulirSKPPenilaianPegawaiTTE.pdf");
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
                                                 "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+rs.getString("nama_dinilai")+" ID "+rs.getString("nik_dinilai")+" Tanggal "+rs.getString("tanggal").substring(0,10))+"," +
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
                                                try (FileOutputStream fos = new FileOutputStream(new File("SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf"))) {
                                                    byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                                    fos.write(fileBytes);
                                                    WindowPhrase.dispose();
                                                    JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                                    Desktop.getDesktop().browse(new File("SKPCariPenilaianPegawai"+NoPenilaian.getText().trim().replaceAll("/","")+".pdf").toURI());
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
                            JOptionPane.showMessageDialog(null,"Maaf, No.Pengkajian tidak ditemukan atau belum ada kriteria yang dinilai...!!!!");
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
                    System.out.println("Notifikasi : "+e);
                }
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void BtnFormulirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnFormulirKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnFormulirActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnHapus,Tanggal1);
        }
    }//GEN-LAST:event_BtnFormulirKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(NoPenilaian.getText().trim().equals("")){
            Valid.textKosong(NoPenilaian,"No.Pengkajian");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            boolean dihapus=false;
            try {
                ps=koneksi.prepareStatement("select skp_penilaian.nik_penilai,skp_penilaian.status from skp_penilaian where skp_penilaian.nomor_penilaian=?");
                try {
                    ps.setString(1,NoPenilaian.getText().trim());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        if(!(akses.getkode().equals("Admin Utama")||akses.getkode().equals(rs.getString("nik_penilai")))){
                            JOptionPane.showMessageDialog(null,"Maaf, hanya Admin Utama atau petugas yang menilai yang bisa menghapus pengkajian ini...!!!!");
                        }else if("Keluar Hasil".equals(rs.getString("status"))){
                            JOptionPane.showMessageDialog(null,"Maaf, pengkajian ini sudah masuk rekapitulasi. Silahkan hapus rekapitulasinya terlebih dahulu...!!!!");
                        }else{
                            dihapus=Sequel.meghapustf("skp_penilaian","nomor_penilaian",NoPenilaian.getText().trim());
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Maaf, No.Pengkajian tidak ditemukan...!!!!");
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
                System.out.println("Notifikasi : "+e);
            }
            if(dihapus==true){
                runBackground(() ->tampil());
            }
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt,NoPenilaian,BtnFormulir);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SKPCariPenilaianPegawai dialog = new SKPCariPenilaianPegawai(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnFormulir;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpanTandaTangan;
    private widget.CekBox ChkInput;
    private widget.panelisi FormInput;
    private widget.TextBox KdDInilai;
    private widget.TextBox KdKategori;
    private widget.TextBox KdPenilai;
    private widget.Label LTotal;
    private widget.editorpane LoadHTML2;
    private widget.TextBox NmDinilai;
    private widget.TextBox NmKategori;
    private widget.TextBox NmPenilai;
    private widget.TextBox NoPenilaian;
    private javax.swing.JPanel PanelInput;
    private widget.PasswordBox Phrase;
    private widget.ComboBox Sasaran;
    private widget.ComboBox Status;
    private widget.TextBox TCari;
    private widget.Tanggal Tanggal1;
    private widget.Tanggal Tanggal2;
    private widget.TextBox URLSertisign;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.Button btnDinilai;
    private widget.Button btnKategori;
    private widget.Button btnPenilai;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel1;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label15;
    private widget.Label label17;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi4;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollPane1;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        try {
            htmlContent = new StringBuilder();
            htmlContent.append("<tr class='head'>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='95px'>No.Pengkajian</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='200px'>Yang Dinilai</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='200px'>Yang Menilai</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='105px'>Tanggal</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='300px'>Keterangan</td>").
                            append("<td valign='top' bgcolor='#FFFAFA' align='center' width='100px'>Status</td>").
                        append("</tr>");
            ps=koneksi.prepareStatement(
                "select skp_penilaian.nomor_penilaian,skp_penilaian.nik_dinilai,dinilai.nama as dinilai,skp_penilaian.nik_penilai,penilai.nama as penilai,skp_penilaian.tanggal,skp_penilaian.keterangan,"+
                "skp_penilaian.status from skp_penilaian inner join pegawai as dinilai on skp_penilaian.nik_dinilai=dinilai.nik inner join pegawai as penilai on skp_penilaian.nik_penilai=penilai.nik "+
                "where skp_penilaian.tanggal between '"+Valid.SetTgl(Tanggal1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(Tanggal2.getSelectedItem()+"")+" 23:59:59' "+
                (!Status.getSelectedItem().toString().equals("Semua")?"and skp_penilaian.status='"+Status.getSelectedItem().toString()+"' ":"")+
                (!KdPenilai.getText().equals("")?"and skp_penilaian.nik_penilai='"+KdPenilai.getText()+"' ":"")+
                (!KdDInilai.getText().equals("")?"and skp_penilaian.nik_dinilai='"+KdDInilai.getText()+"' ":"")+
                (!NoPenilaian.getText().equals("")?"and skp_penilaian.nomor_penilaian='"+NoPenilaian.getText()+"' ":"")+" order by skp_penilaian.tanggal"
            );
            ps2=koneksi.prepareStatement(
                "select skp_detail_penilaian.kode_kriteria,skp_kriteria_penilaian.nama_kriteria,skp_detail_penilaian.skala_penilaian,skp_kategori_penilaian.nama_kategori,"+
                "skp_kategori_penilaian.sasaran from skp_detail_penilaian inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori where skp_detail_penilaian.nomor_penilaian=? "+
                (!Sasaran.getSelectedItem().toString().equals("Semua")?"and skp_kategori_penilaian.sasaran=? ":"")+
                (!KdKategori.getText().equals("")?"and skp_kategori_penilaian.kode_kategori=? ":"")+
                (TCari.getText().trim().equals("")?"":"and (skp_detail_penilaian.kode_kriteria like ? or skp_kriteria_penilaian.nama_kriteria like ?) ")+
                "order by skp_kategori_penilaian.sasaran"
            );
            try {
                i=2;
                if(!Sasaran.getSelectedItem().toString().equals("Semua")){
                    ps2.setString(i,Sasaran.getSelectedItem().toString().substring(0,1));
                    i++;
                }
                if(!KdKategori.getText().equals("")){
                    ps2.setString(i,KdKategori.getText());
                    i++;
                }
                if(!TCari.getText().trim().equals("")){
                    ps2.setString(i,"%"+TCari.getText().trim()+"%");
                    ps2.setString(i+1,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    htmlContent.append("<tr class='isi'>").
                                    append("<td valign='top' align='center' rowspan='2'><a href='").append(rs.getString("nomor_penilaian")).append("'>").append(rs.getString("nomor_penilaian")).append("</a></td>").
                                    append("<td valign='top' align='left'>").append(rs.getString("nik_dinilai")).append(" ").append(rs.getString("dinilai")).append("</td>").
                                    append("<td valign='top' align='left'>").append(rs.getString("nik_penilai")).append(" ").append(rs.getString("penilai")).append("</td>").
                                    append("<td valign='top' align='center'>").append(rs.getString("tanggal")).append("</td>").
                                    append("<td valign='top' align='left'>").append(rs.getString("keterangan")).append("</td>").
                                    append("<td valign='top' align='center'>").append(rs.getString("status")).append("</td>").
                                append("</tr>").
                                append("<tr class='isi'>").
                                    append("<td valign='top' align='center' colspan='5'>").
                                        append("<table width='100%' border='0' align='left' cellpadding='3px' cellspacing='0' class='tbl_form'>").
                                            append("<tr class='isi'>").
                                                append("<td valign='top' bgcolor='#FFFAFA' align='center' width='8%'>Kode</td>").
                                                append("<td valign='top' bgcolor='#FFFAFA' align='center' width='37%'>Kriteria</td>").
                                                append("<td valign='top' bgcolor='#FFFAFA' align='center' width='4%'>Skala</td>").
                                                append("<td valign='top' bgcolor='#FFFAFA' align='center' width='26%'>Kategori</td>").
                                                append("<td valign='top' bgcolor='#FFFAFA' align='center' width='25%'>Sasaran</td>").
                                            append("</tr>");
                    ps2.setString(1,rs.getString("nomor_penilaian"));
                    try {
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' align='center'>").append(rs2.getString("kode_kriteria")).append("</td>").
                                            append("<td valign='top'>").append(rs2.getString("nama_kriteria")).append("</td>").
                                            append("<td valign='top' align='center'>").append(rs2.getString("skala_penilaian")).append("</td>").
                                            append("<td valign='top'>").append(rs2.getString("nama_kategori")).append("</td>").
                                            append("<td valign='top'>").
                                                append(rs2.getString("sasaran").replaceAll("1","1. Mengidentifikasi Pasien Dengan Benar").
                                                replaceAll("2","2. Meningkatkan Komunikasi Yang Efektif").
                                                replaceAll("3","3. Meningkatkan Keamanan Obat-obatan Yang Harus Diwaspadai").
                                                replaceAll("4","4. Memastikan Lokasi Pembedahan Yang Benar, Prosedur Yang Benar, Pembedahan Pada Pasien Yang Benar").
                                                replaceAll("5","5. Mengurangi Risiko Infeksi Akibat Perawatan Kesehatan").
                                                replaceAll("6","6. Mengurangi Risiko Cidera Pasien Akibat Terjatuh")).
                                            append("</td>").
                                        append("</tr>");
                        }
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                    }
                    htmlContent.append("</table>").
                                append("</td>").
                                append("</tr>");

                }
                rs.last();
                LTotal.setText(rs.getRow()+"");
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
                if(ps2!=null){
                    ps2.close();
                }
            }
            LoadHTML2.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='left' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>");
            htmlContent=null;
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }

    public void isCek(){
        TCari.requestFocus();
    }

    public void setDinilai(String nik,String nama,Date tanggal1,Date tanggal2){
        KdDInilai.setText(nik);
        NmDinilai.setText(nama);
        Tanggal1.setDate(tanggal1);
        Tanggal2.setDate(tanggal2);
        ChkInput.setSelected(true);
        isForm();
    }

    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,96));
            FormInput.setVisible(true);
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);
            ChkInput.setVisible(true);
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
        super.dispose();
    }
}
