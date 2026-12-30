/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgPerawatan.java
 *
 * Created on May 23, 2010, 6:36:30 PM
 */

package viabarcode;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariPetugas;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import java.awt.Desktop;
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
 * @author dosen
 */
public final class LabKeslingPermintaanPengujianSampel extends javax.swing.JDialog {
    private Timer timerJam;
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String json="";
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private boolean[] pilih; 
    private String[] Kode,NamaParameter,MetodePengujian,Satuan,Kategori;
    private int jml=0,i=0,index=0;
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode response;
    private FileReader myObj;
    private DlgCariPetugas petugas;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private boolean sukses=true;
    private LabKeslingPelanggan pelanggan;
    private LabKeslingCariMasterSampelBakuMutu sampel;

    /** Creates new form DlgPerawatan
     * @param parent
     * @param modal */
    public LabKeslingPermintaanPengujianSampel(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);
        
        Object[] row={"P","Kode","Nama Parameter","Metode Pengujian","Satuan","Kategori"};
        tabMode=new DefaultTableModel(null,row){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbPermintaan.setModel(tabMode);        
        
        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbPermintaan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPermintaan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for(i = 0; i < 6; i++) {
            TableColumn column = tbPermintaan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(300);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(70);
            }
        }
        tbPermintaan.setDefaultRenderer(Object.class, new WarnaTable());

        TNoPermintaan.setDocument(new batasInput((byte)20).getKata(TNoPermintaan));
        LokasiSampling.setDocument(new batasInput((int)100).getKata(LokasiSampling));
        DeskripsiSampling.setDocument(new batasInput((int)100).getKata(DeskripsiSampling));
        JenisSampel.setDocument(new batasInput((int)30).getKata(JenisSampel));
        JmlSampel.setDocument(new batasInput((int)20).getKata(JmlSampel));
        DisamplingOleh.setDocument(new batasInput((int)30).getKata(DisamplingOleh));
        VolumeSampel.setDocument(new batasInput((int)20).getKata(VolumeSampel));
        WadahSampel.setDocument(new batasInput((int)30).getKata(WadahSampel));
        KondisiWadah.setDocument(new batasInput((int)40).getKata(KondisiWadah));
        TCariPeriksa.setDocument(new batasInput((int)100).getKata(TCariPeriksa));
        
        ChkJln.setSelected(true);
        jam();
        ChkInput.setSelected(false);
        isForm();
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        KegiatanUsaha = new widget.TextBox();
        PersonalDihubungi = new widget.TextBox();
        KontakPelanggan = new widget.TextBox();
        Popup = new widget.PopupMenu();
        ppBersihkan = new widget.MenuItem();
        ppSemua = new widget.MenuItem();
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
        panelisi7 = new widget.panelisi();
        BtnClosePhrase = new widget.Button();
        BtnSimpanTandaTangan = new widget.Button();
        jLabel46 = new widget.Label();
        Phrase = new widget.PasswordBox();
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnPrint = new widget.Button();
        label11 = new widget.Label();
        LCount = new widget.Label();
        BtnCari = new widget.Button();
        BtnKeluar = new widget.Button();
        FormInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        PanelInput = new widget.PanelBiasa();
        KodePelanggan = new widget.TextBox();
        NamaPelanggan = new widget.TextBox();
        AlamatPelanggan = new widget.TextBox();
        jLabel9 = new widget.Label();
        WaktuDiterima = new widget.Tanggal();
        CmbJam = new widget.ComboBox();
        CmbMenit = new widget.ComboBox();
        CmbDetik = new widget.ComboBox();
        ChkJln = new widget.CekBox();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        jLabel15 = new widget.Label();
        jLabel4 = new widget.Label();
        TNoPermintaan = new widget.TextBox();
        LokasiSampling = new widget.TextBox();
        jLabel5 = new widget.Label();
        DeskripsiSampling = new widget.TextBox();
        jLabel6 = new widget.Label();
        btnPelanggan = new widget.Button();
        jLabel7 = new widget.Label();
        jLabel16 = new widget.Label();
        WaktuSampling = new widget.Tanggal();
        jLabel8 = new widget.Label();
        JenisSampel = new widget.TextBox();
        JmlSampel = new widget.TextBox();
        jLabel11 = new widget.Label();
        jLabel12 = new widget.Label();
        VolumeSampel = new widget.TextBox();
        WadahSampel = new widget.TextBox();
        jLabel13 = new widget.Label();
        KondisiWadah = new widget.TextBox();
        jLabel14 = new widget.Label();
        jLabel17 = new widget.Label();
        DisamplingOleh = new widget.TextBox();
        jLabel18 = new widget.Label();
        KodeSampel = new widget.TextBox();
        NamaSampel = new widget.TextBox();
        BtnSampel = new widget.Button();
        BakuMutu = new widget.TextBox();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        panelisi5 = new widget.panelisi();
        jLabel19 = new widget.Label();
        KategoriParameter = new widget.ComboBox();
        label10 = new widget.Label();
        TCariPeriksa = new widget.TextBox();
        btnCariPeriksa = new widget.Button();
        BtnAllPeriksa = new widget.Button();
        BtnTambah = new widget.Button();
        Scroll2 = new widget.ScrollPane();
        tbPermintaan = new widget.Table();

        KegiatanUsaha.setEditable(false);
        KegiatanUsaha.setHighlighter(null);
        KegiatanUsaha.setName("KegiatanUsaha"); // NOI18N

        PersonalDihubungi.setEditable(false);
        PersonalDihubungi.setHighlighter(null);
        PersonalDihubungi.setName("PersonalDihubungi"); // NOI18N

        KontakPelanggan.setEditable(false);
        KontakPelanggan.setHighlighter(null);
        KontakPelanggan.setName("KontakPelanggan"); // NOI18N

        Popup.setName("Popup"); // NOI18N

        ppBersihkan.setBackground(new java.awt.Color(255, 255, 254));
        ppBersihkan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppBersihkan.setForeground(new java.awt.Color(50, 50, 50));
        ppBersihkan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppBersihkan.setText("Bersihkan Pilihan");
        ppBersihkan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppBersihkan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppBersihkan.setName("ppBersihkan"); // NOI18N
        ppBersihkan.setPreferredSize(new java.awt.Dimension(200, 25));
        ppBersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppBersihkanActionPerformed(evt);
            }
        });
        Popup.add(ppBersihkan);

        ppSemua.setBackground(new java.awt.Color(255, 255, 254));
        ppSemua.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppSemua.setForeground(new java.awt.Color(50, 50, 50));
        ppSemua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppSemua.setText("Pilih Semua");
        ppSemua.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppSemua.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppSemua.setName("ppSemua"); // NOI18N
        ppSemua.setPreferredSize(new java.awt.Dimension(200, 25));
        ppSemua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppSemuaActionPerformed(evt);
            }
        });
        Popup.add(ppSemua);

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

        panelisi7.setName("panelisi7"); // NOI18N
        panelisi7.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi7.setLayout(null);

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
        panelisi7.add(BtnClosePhrase);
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
        panelisi7.add(BtnSimpanTandaTangan);
        BtnSimpanTandaTangan.setBounds(10, 40, 100, 30);

        jLabel46.setText("Masukkan Passphrase :");
        jLabel46.setName("jLabel46"); // NOI18N
        panelisi7.add(jLabel46);
        jLabel46.setBounds(0, 10, 130, 23);

        Phrase.setForeground(new java.awt.Color(0, 0, 0));
        Phrase.setName("Phrase"); // NOI18N
        Phrase.setOpaque(true);
        panelisi7.add(Phrase);
        Phrase.setBounds(134, 10, 160, 23);

        internalFrame8.add(panelisi7, java.awt.BorderLayout.CENTER);

        WindowPhrase.getContentPane().add(internalFrame8, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Permintaan Pengujian Sampel Laboratorium Kesehatan Lingkungan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(55, 55));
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

        label11.setText("Record :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(label11);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(LCount);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnCari.setMnemonic('C');
        BtnCari.setText("Cari");
        BtnCari.setToolTipText("Alt+C");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(100, 30));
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

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setOpaque(false);
        FormInput.setPreferredSize(new java.awt.Dimension(560, 245));
        FormInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setSelected(true);
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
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
        FormInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        PanelInput.setBorder(null);
        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setPreferredSize(new java.awt.Dimension(660, 213));
        PanelInput.setLayout(null);

        KodePelanggan.setEditable(false);
        KodePelanggan.setHighlighter(null);
        KodePelanggan.setName("KodePelanggan"); // NOI18N
        KodePelanggan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodePelangganKeyPressed(evt);
            }
        });
        PanelInput.add(KodePelanggan);
        KodePelanggan.setBounds(104, 70, 90, 23);

        NamaPelanggan.setEditable(false);
        NamaPelanggan.setHighlighter(null);
        NamaPelanggan.setName("NamaPelanggan"); // NOI18N
        PanelInput.add(NamaPelanggan);
        NamaPelanggan.setBounds(196, 70, 210, 23);

        AlamatPelanggan.setEditable(false);
        AlamatPelanggan.setHighlighter(null);
        AlamatPelanggan.setName("AlamatPelanggan"); // NOI18N
        PanelInput.add(AlamatPelanggan);
        AlamatPelanggan.setBounds(408, 70, 242, 23);

        jLabel9.setText("Sampel Diterima :");
        jLabel9.setName("jLabel9"); // NOI18N
        PanelInput.add(jLabel9);
        jLabel9.setBounds(0, 10, 100, 23);

        WaktuDiterima.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "14-11-2025" }));
        WaktuDiterima.setDisplayFormat("dd-MM-yyyy");
        WaktuDiterima.setName("WaktuDiterima"); // NOI18N
        WaktuDiterima.setOpaque(false);
        WaktuDiterima.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                WaktuDiterimaItemStateChanged(evt);
            }
        });
        WaktuDiterima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WaktuDiterimaKeyPressed(evt);
            }
        });
        PanelInput.add(WaktuDiterima);
        WaktuDiterima.setBounds(104, 40, 90, 23);

        CmbJam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        CmbJam.setName("CmbJam"); // NOI18N
        PanelInput.add(CmbJam);
        CmbJam.setBounds(198, 40, 62, 23);

        CmbMenit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        CmbMenit.setName("CmbMenit"); // NOI18N
        PanelInput.add(CmbMenit);
        CmbMenit.setBounds(264, 40, 62, 23);

        CmbDetik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        CmbDetik.setName("CmbDetik"); // NOI18N
        PanelInput.add(CmbDetik);
        CmbDetik.setBounds(330, 40, 62, 23);

        ChkJln.setBorder(null);
        ChkJln.setSelected(true);
        ChkJln.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkJln.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkJln.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkJln.setName("ChkJln"); // NOI18N
        PanelInput.add(ChkJln);
        ChkJln.setBounds(396, 40, 23, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugasKeyPressed(evt);
            }
        });
        PanelInput.add(KdPetugas);
        KdPetugas.setBounds(104, 10, 105, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setHighlighter(null);
        NmPetugas.setName("NmPetugas"); // NOI18N
        PanelInput.add(NmPetugas);
        NmPetugas.setBounds(211, 10, 200, 23);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('4');
        BtnPetugas.setToolTipText("ALt+4");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        PanelInput.add(BtnPetugas);
        BtnPetugas.setBounds(413, 10, 28, 23);

        jLabel15.setText("Waktu Diterima :");
        jLabel15.setName("jLabel15"); // NOI18N
        PanelInput.add(jLabel15);
        jLabel15.setBounds(0, 40, 100, 23);

        jLabel4.setText("No.Permintaan :");
        jLabel4.setName("jLabel4"); // NOI18N
        PanelInput.add(jLabel4);
        jLabel4.setBounds(446, 40, 100, 23);

        TNoPermintaan.setHighlighter(null);
        TNoPermintaan.setName("TNoPermintaan"); // NOI18N
        TNoPermintaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoPermintaanKeyPressed(evt);
            }
        });
        PanelInput.add(TNoPermintaan);
        TNoPermintaan.setBounds(550, 40, 130, 23);

        LokasiSampling.setHighlighter(null);
        LokasiSampling.setName("LokasiSampling"); // NOI18N
        LokasiSampling.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LokasiSamplingKeyPressed(evt);
            }
        });
        PanelInput.add(LokasiSampling);
        LokasiSampling.setBounds(104, 100, 230, 23);

        jLabel5.setText("Lokasi Sampling :");
        jLabel5.setName("jLabel5"); // NOI18N
        PanelInput.add(jLabel5);
        jLabel5.setBounds(0, 100, 100, 23);

        DeskripsiSampling.setHighlighter(null);
        DeskripsiSampling.setName("DeskripsiSampling"); // NOI18N
        DeskripsiSampling.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DeskripsiSamplingKeyPressed(evt);
            }
        });
        PanelInput.add(DeskripsiSampling);
        DeskripsiSampling.setBounds(450, 100, 230, 23);

        jLabel6.setText("Deskripsi Sampel :");
        jLabel6.setName("jLabel6"); // NOI18N
        PanelInput.add(jLabel6);
        jLabel6.setBounds(341, 100, 105, 23);

        btnPelanggan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPelanggan.setMnemonic('4');
        btnPelanggan.setToolTipText("ALt+4");
        btnPelanggan.setName("btnPelanggan"); // NOI18N
        btnPelanggan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPelangganActionPerformed(evt);
            }
        });
        btnPelanggan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnPelangganKeyPressed(evt);
            }
        });
        PanelInput.add(btnPelanggan);
        btnPelanggan.setBounds(652, 70, 28, 23);

        jLabel7.setText("Pelanggan :");
        jLabel7.setName("jLabel7"); // NOI18N
        PanelInput.add(jLabel7);
        jLabel7.setBounds(0, 70, 100, 23);

        jLabel16.setText("Waktu Sampling :");
        jLabel16.setName("jLabel16"); // NOI18N
        PanelInput.add(jLabel16);
        jLabel16.setBounds(446, 10, 100, 23);

        WaktuSampling.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "14-11-2025 13:48:56" }));
        WaktuSampling.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        WaktuSampling.setName("WaktuSampling"); // NOI18N
        WaktuSampling.setOpaque(false);
        PanelInput.add(WaktuSampling);
        WaktuSampling.setBounds(550, 10, 130, 23);

        jLabel8.setText("Jenis Sampel :");
        jLabel8.setName("jLabel8"); // NOI18N
        PanelInput.add(jLabel8);
        jLabel8.setBounds(0, 130, 100, 23);

        JenisSampel.setHighlighter(null);
        JenisSampel.setName("JenisSampel"); // NOI18N
        JenisSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisSampelKeyPressed(evt);
            }
        });
        PanelInput.add(JenisSampel);
        JenisSampel.setBounds(104, 130, 140, 23);

        JmlSampel.setHighlighter(null);
        JmlSampel.setName("JmlSampel"); // NOI18N
        JmlSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JmlSampelKeyPressed(evt);
            }
        });
        PanelInput.add(JmlSampel);
        JmlSampel.setBounds(330, 130, 59, 23);

        jLabel11.setText("Jml Sampel :");
        jLabel11.setName("jLabel11"); // NOI18N
        PanelInput.add(jLabel11);
        jLabel11.setBounds(246, 130, 80, 23);

        jLabel12.setText("Volume Sampel :");
        jLabel12.setName("jLabel12"); // NOI18N
        PanelInput.add(jLabel12);
        jLabel12.setBounds(0, 160, 100, 23);

        VolumeSampel.setHighlighter(null);
        VolumeSampel.setName("VolumeSampel"); // NOI18N
        VolumeSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                VolumeSampelKeyPressed(evt);
            }
        });
        PanelInput.add(VolumeSampel);
        VolumeSampel.setBounds(104, 160, 100, 23);

        WadahSampel.setHighlighter(null);
        WadahSampel.setName("WadahSampel"); // NOI18N
        WadahSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WadahSampelKeyPressed(evt);
            }
        });
        PanelInput.add(WadahSampel);
        WadahSampel.setBounds(268, 160, 130, 23);

        jLabel13.setText("Wadah :");
        jLabel13.setName("jLabel13"); // NOI18N
        PanelInput.add(jLabel13);
        jLabel13.setBounds(204, 160, 60, 23);

        KondisiWadah.setHighlighter(null);
        KondisiWadah.setName("KondisiWadah"); // NOI18N
        KondisiWadah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KondisiWadahKeyPressed(evt);
            }
        });
        PanelInput.add(KondisiWadah);
        KondisiWadah.setBounds(500, 160, 180, 23);

        jLabel14.setText("Kondisi Wadah :");
        jLabel14.setName("jLabel14"); // NOI18N
        PanelInput.add(jLabel14);
        jLabel14.setBounds(406, 160, 90, 23);

        jLabel17.setText("Sampling Dilakukan Oleh :");
        jLabel17.setName("jLabel17"); // NOI18N
        PanelInput.add(jLabel17);
        jLabel17.setBounds(396, 130, 140, 23);

        DisamplingOleh.setHighlighter(null);
        DisamplingOleh.setName("DisamplingOleh"); // NOI18N
        DisamplingOleh.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DisamplingOlehKeyPressed(evt);
            }
        });
        PanelInput.add(DisamplingOleh);
        DisamplingOleh.setBounds(540, 130, 140, 23);

        jLabel18.setText("Kode Sampel :");
        jLabel18.setName("jLabel18"); // NOI18N
        PanelInput.add(jLabel18);
        jLabel18.setBounds(0, 190, 100, 23);

        KodeSampel.setEditable(false);
        KodeSampel.setHighlighter(null);
        KodeSampel.setName("KodeSampel"); // NOI18N
        KodeSampel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodeSampelKeyPressed(evt);
            }
        });
        PanelInput.add(KodeSampel);
        KodeSampel.setBounds(104, 190, 65, 23);

        NamaSampel.setEditable(false);
        NamaSampel.setHighlighter(null);
        NamaSampel.setName("NamaSampel"); // NOI18N
        PanelInput.add(NamaSampel);
        NamaSampel.setBounds(171, 190, 170, 23);

        BtnSampel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSampel.setMnemonic('4');
        BtnSampel.setToolTipText("ALt+4");
        BtnSampel.setName("BtnSampel"); // NOI18N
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
        PanelInput.add(BtnSampel);
        BtnSampel.setBounds(652, 190, 28, 23);

        BakuMutu.setEditable(false);
        BakuMutu.setHighlighter(null);
        BakuMutu.setName("BakuMutu"); // NOI18N
        PanelInput.add(BakuMutu);
        BakuMutu.setBounds(343, 190, 307, 23);

        scrollInput.setViewportView(PanelInput);

        FormInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(FormInput, java.awt.BorderLayout.PAGE_START);

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(816, 102));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(300, 102));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi5.setName("panelisi5"); // NOI18N
        panelisi5.setPreferredSize(new java.awt.Dimension(100, 43));
        panelisi5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        jLabel19.setText("Kategori Parameter :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(110, 23));
        panelisi5.add(jLabel19);

        KategoriParameter.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Fisika", "Kimia", "Mikrobiologi" }));
        KategoriParameter.setName("KategoriParameter"); // NOI18N
        KategoriParameter.setPreferredSize(new java.awt.Dimension(110, 23));
        panelisi5.add(KategoriParameter);

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(68, 23));
        panelisi5.add(label10);

        TCariPeriksa.setToolTipText("Alt+C");
        TCariPeriksa.setName("TCariPeriksa"); // NOI18N
        TCariPeriksa.setPreferredSize(new java.awt.Dimension(281, 23));
        TCariPeriksa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariPeriksaKeyPressed(evt);
            }
        });
        panelisi5.add(TCariPeriksa);

        btnCariPeriksa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        btnCariPeriksa.setMnemonic('1');
        btnCariPeriksa.setToolTipText("Alt+1");
        btnCariPeriksa.setName("btnCariPeriksa"); // NOI18N
        btnCariPeriksa.setPreferredSize(new java.awt.Dimension(28, 23));
        btnCariPeriksa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariPeriksaActionPerformed(evt);
            }
        });
        btnCariPeriksa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariPeriksaKeyPressed(evt);
            }
        });
        panelisi5.add(btnCariPeriksa);

        BtnAllPeriksa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAllPeriksa.setMnemonic('2');
        BtnAllPeriksa.setToolTipText("Alt+2");
        BtnAllPeriksa.setName("BtnAllPeriksa"); // NOI18N
        BtnAllPeriksa.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAllPeriksa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllPeriksaActionPerformed(evt);
            }
        });
        BtnAllPeriksa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllPeriksaKeyPressed(evt);
            }
        });
        panelisi5.add(BtnAllPeriksa);

        BtnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        BtnTambah.setMnemonic('3');
        BtnTambah.setToolTipText("Alt+3");
        BtnTambah.setName("BtnTambah"); // NOI18N
        BtnTambah.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahActionPerformed(evt);
            }
        });
        panelisi5.add(BtnTambah);

        jPanel3.add(panelisi5, java.awt.BorderLayout.PAGE_END);

        Scroll2.setComponentPopupMenu(Popup);
        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbPermintaan.setComponentPopupMenu(Popup);
        tbPermintaan.setName("tbPermintaan"); // NOI18N
        Scroll2.setViewportView(tbPermintaan);

        jPanel3.add(Scroll2, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel1, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        ChkInput.setSelected(true);
        isForm(); 
        isReset();
        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnCari,TCariPeriksa);}
}//GEN-LAST:event_BtnKeluarKeyPressed

private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));  
    LabKeslingCariPermintaanPengujianSampel form=new LabKeslingCariPermintaanPengujianSampel(null,false);
    form.isCek();
    form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
    form.setLocationRelativeTo(this);
    form.setVisible(true);
    this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnCariActionPerformed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void WaktuDiterimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WaktuDiterimaKeyPressed
        Valid.pindah(evt, KdPetugas, TCariPeriksa);
    }//GEN-LAST:event_WaktuDiterimaKeyPressed

    private void TCariPeriksaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariPeriksaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            btnCariPeriksaActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            btnCariPeriksa.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            TNoPermintaan.requestFocus();
        }
    }//GEN-LAST:event_TCariPeriksaKeyPressed

    private void btnCariPeriksaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariPeriksaActionPerformed
        if(KodeSampel.getText().trim().equals("")||NamaSampel.getText().trim().equals("")){
            Valid.textKosong(BtnSampel,"Kode Sampel");
        }else{
            runBackground(() ->tampil2());
        }
    }//GEN-LAST:event_btnCariPeriksaActionPerformed

    private void btnCariPeriksaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariPeriksaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            if(KodeSampel.getText().trim().equals("")||NamaSampel.getText().trim().equals("")){
                Valid.textKosong(BtnSampel,"Kode Sampel");
            }else{
                runBackground(() ->tampil2());
            }
        }else{
            Valid.pindah(evt, TCariPeriksa, BtnAllPeriksa);
        }
    }//GEN-LAST:event_btnCariPeriksaKeyPressed

    private void BtnAllPeriksaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllPeriksaActionPerformed
        if(KodeSampel.getText().trim().equals("")||NamaSampel.getText().trim().equals("")){
            Valid.textKosong(BtnSampel,"Kode Sampel");
        }else{
            TCariPeriksa.setText("");
            runBackground(() ->LoadPermintaan());
        }
    }//GEN-LAST:event_BtnAllPeriksaActionPerformed

    private void BtnAllPeriksaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllPeriksaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllPeriksaActionPerformed(null);
        }else{
            Valid.pindah(evt, btnCariPeriksa, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllPeriksaKeyPressed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt, KodeSampel,BtnBatal);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        jml=0;
        for(i=0;i<tbPermintaan.getRowCount();i++){
            if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                jml++;
            }
        }
        if(KdPetugas.getText().equals("")||NmPetugas.getText().equals("")){
            Valid.textKosong(BtnPetugas,"Penerima Sampel");
        }else if(KodePelanggan.getText().equals("")||NamaPelanggan.getText().equals("")){
            Valid.textKosong(btnPelanggan,"Pelanggan");
        }else if(TNoPermintaan.getText().equals("")){
            Valid.textKosong(TNoPermintaan,"Nomor Permintaan");
        }else if(LokasiSampling.getText().equals("")){
            Valid.textKosong(LokasiSampling,"Lokasi Sampling");
        }else if(DeskripsiSampling.getText().equals("")){
            Valid.textKosong(DeskripsiSampling,"Deskripsi Sampling");
        }else if(JenisSampel.getText().equals("")){
            Valid.textKosong(JenisSampel,"Jenis Sampel");
        }else if(JmlSampel.getText().equals("")){
            Valid.textKosong(JmlSampel,"Jumlah Sampel");
        }else if(DisamplingOleh.getText().equals("")){
            Valid.textKosong(DisamplingOleh,"Sampling Dilakukan Oleh");
        }else if(VolumeSampel.getText().equals("")){
            Valid.textKosong(VolumeSampel,"Volume Sampel");
        }else if(WadahSampel.getText().equals("")){
            Valid.textKosong(WadahSampel,"Wadah Sampel");
        }else if(KondisiWadah.getText().equals("")){
            Valid.textKosong(KondisiWadah,"Kondisi Wadah");
        }else if(KodeSampel.getText().equals("")||NamaSampel.getText().equals("")){
            Valid.textKosong(BtnSampel,"Sampel");
        }else if(tabMode.getRowCount()==0){
            Valid.textKosong(TCariPeriksa,"Data Permintaan");
        }else if(jml==0){
            Valid.textKosong(TCariPeriksa,"Data Permintaan");
        }else{
            int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data yang mau disimpan..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                ChkJln.setSelected(false);
                try {                    
                    Sequel.AutoComitFalse();
                    sukses=true;
                    if(Sequel.menyimpantf2("labkesling_permintaan_pengujian_sampel","?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Permintaan Baru'","No.Permintaan",14,new String[]{
                            TNoPermintaan.getText(),KodePelanggan.getText(),KdPetugas.getText(),Valid.SetTgl(WaktuSampling.getSelectedItem()+"")+" "+WaktuSampling.getSelectedItem().toString().substring(11,19),
                            Valid.SetTgl(WaktuDiterima.getSelectedItem()+"")+" "+CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem(),LokasiSampling.getText(),DeskripsiSampling.getText(),
                            JenisSampel.getText(),JmlSampel.getText(),DisamplingOleh.getText(),VolumeSampel.getText(),WadahSampel.getText(),KondisiWadah.getText(),KodeSampel.getText()
                        })==true){
                        for(i=0;i<tbPermintaan.getRowCount();i++){ 
                            if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                                Sequel.menyimpan2("labkesling_detail_permintaan_pengujian_sampel","?,?","pemeriksaan radiologi",2,new String[]{
                                    TNoPermintaan.getText(),tbPermintaan.getValueAt(i,1).toString()
                                });
                            }                        
                        } 
                        isReset();
                        emptTeks();
                    }else{
                        autoNomor();
                        if(Sequel.menyimpantf2("labkesling_permintaan_pengujian_sampel","?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Permintaan Baru'","No.Permintaan",14,new String[]{
                                TNoPermintaan.getText(),KodePelanggan.getText(),KdPetugas.getText(),Valid.SetTgl(WaktuSampling.getSelectedItem()+"")+" "+WaktuSampling.getSelectedItem().toString().substring(11,19),
                                Valid.SetTgl(WaktuDiterima.getSelectedItem()+"")+" "+CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem(),LokasiSampling.getText(),DeskripsiSampling.getText(),
                                JenisSampel.getText(),JmlSampel.getText(),DisamplingOleh.getText(),VolumeSampel.getText(),WadahSampel.getText(),KondisiWadah.getText(),KodeSampel.getText()
                            })==true){
                            for(i=0;i<tbPermintaan.getRowCount();i++){ 
                                if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                                    Sequel.menyimpan2("labkesling_detail_permintaan_pengujian_sampel","?,?","pemeriksaan radiologi",2,new String[]{
                                        TNoPermintaan.getText(),tbPermintaan.getValueAt(i,1).toString()
                                    });
                                }                        
                            } 
                            isReset();
                            emptTeks();
                        }else{
                            autoNomor();
                            if(Sequel.menyimpantf2("labkesling_permintaan_pengujian_sampel","?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Permintaan Baru'","No.Permintaan",14,new String[]{
                                    TNoPermintaan.getText(),KodePelanggan.getText(),KdPetugas.getText(),Valid.SetTgl(WaktuSampling.getSelectedItem()+"")+" "+WaktuSampling.getSelectedItem().toString().substring(11,19),
                                    Valid.SetTgl(WaktuDiterima.getSelectedItem()+"")+" "+CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem(),LokasiSampling.getText(),DeskripsiSampling.getText(),
                                    JenisSampel.getText(),JmlSampel.getText(),DisamplingOleh.getText(),VolumeSampel.getText(),WadahSampel.getText(),KondisiWadah.getText(),KodeSampel.getText()
                                })==true){
                                for(i=0;i<tbPermintaan.getRowCount();i++){ 
                                    if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                                        Sequel.menyimpan2("labkesling_detail_permintaan_pengujian_sampel","?,?","pemeriksaan radiologi",2,new String[]{
                                            TNoPermintaan.getText(),tbPermintaan.getValueAt(i,1).toString()
                                        });
                                    }                        
                                } 
                                isReset();
                                emptTeks();
                            }else{
                                autoNomor();
                                if(Sequel.menyimpantf2("labkesling_permintaan_pengujian_sampel","?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Permintaan Baru'","No.Permintaan",14,new String[]{
                                        TNoPermintaan.getText(),KodePelanggan.getText(),KdPetugas.getText(),Valid.SetTgl(WaktuSampling.getSelectedItem()+"")+" "+WaktuSampling.getSelectedItem().toString().substring(11,19),
                                        Valid.SetTgl(WaktuDiterima.getSelectedItem()+"")+" "+CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem(),LokasiSampling.getText(),DeskripsiSampling.getText(),
                                        JenisSampel.getText(),JmlSampel.getText(),DisamplingOleh.getText(),VolumeSampel.getText(),WadahSampel.getText(),KondisiWadah.getText(),KodeSampel.getText()
                                    })==true){
                                    for(i=0;i<tbPermintaan.getRowCount();i++){ 
                                        if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                                            Sequel.menyimpan2("labkesling_detail_permintaan_pengujian_sampel","?,?","pemeriksaan radiologi",2,new String[]{
                                                TNoPermintaan.getText(),tbPermintaan.getValueAt(i,1).toString()
                                            });
                                        }                        
                                    } 
                                    isReset();
                                    emptTeks();
                                }else{
                                    sukses=false;
                                }
                            } 
                        } 
                    }   
                    Sequel.AutoComitTrue();                   
                    if(sukses==true){
                        JOptionPane.showMessageDialog(null,"Proses simpan selesai...!");
                    }else{
                        JOptionPane.showMessageDialog(null,"Proses simpan gagal...!");
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }    
                ChkJln.setSelected(true);            
            }  
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnBatalActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnSimpan,BtnPrint);
        }
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,TCariPeriksa,BtnKeluar);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void KdPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugasKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnPetugasActionPerformed(null);
        }else{            
            Valid.pindah(evt,TCariPeriksa,WaktuDiterima);
        }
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

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        String pilihan =(String)JOptionPane.showInputDialog(null,"Silahkan pilih cetakan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan","Laporan PDF E-Sign","Laporan PDF Sertisign"},"Laporan");
        if(pilihan==null){
            pilihan="";
        }
        if(pilihan.equals("Laporan")){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            jml=0;
            for(i=0;i<tbPermintaan.getRowCount();i++){
                if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }
            if(KdPetugas.getText().equals("")||NmPetugas.getText().equals("")){
                Valid.textKosong(BtnPetugas,"Penerima Sampel");
            }else if(KodePelanggan.getText().equals("")||NamaPelanggan.getText().equals("")){
                Valid.textKosong(btnPelanggan,"Pelanggan");
            }else if(TNoPermintaan.getText().equals("")){
                Valid.textKosong(TNoPermintaan,"Nomor Permintaan");
            }else if(LokasiSampling.getText().equals("")){
                Valid.textKosong(LokasiSampling,"Lokasi Sampling");
            }else if(DeskripsiSampling.getText().equals("")){
                Valid.textKosong(DeskripsiSampling,"Deskripsi Sampling");
            }else if(JenisSampel.getText().equals("")){
                Valid.textKosong(JenisSampel,"Jenis Sampel");
            }else if(JmlSampel.getText().equals("")){
                Valid.textKosong(JmlSampel,"Jumlah Sampel");
            }else if(DisamplingOleh.getText().equals("")){
                Valid.textKosong(DisamplingOleh,"Sampling Dilakukan Oleh");
            }else if(VolumeSampel.getText().equals("")){
                Valid.textKosong(VolumeSampel,"Volume Sampel");
            }else if(WadahSampel.getText().equals("")){
                Valid.textKosong(WadahSampel,"Wadah Sampel");
            }else if(KondisiWadah.getText().equals("")){
                Valid.textKosong(KondisiWadah,"Kondisi Wadah");
            }else if(KodeSampel.getText().equals("")||NamaSampel.getText().equals("")){
                Valid.textKosong(BtnSampel,"Sampel");
            }else if(tabMode.getRowCount()==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else if(jml==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else{
                StringBuilder iyemcetak = new StringBuilder();
                for(i=0;i<tbPermintaan.getRowCount();i++){
                    if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                        iyemcetak.append("{").
                                        append("\"temp1\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,1).toString())).append("\",").
                                        append("\"temp2\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,2).toString())).append("\",").
                                        append("\"temp3\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,3).toString())).append("\",").
                                        append("\"temp4\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,5).toString())).append("\"").
                                    append("},");
                    }
                }

                Map<String, Object> param = new HashMap<>();
                param.put("namapelanggan",NamaPelanggan.getText());
                param.put("alamatpelanggan",AlamatPelanggan.getText());
                param.put("kegiatanusaha",KegiatanUsaha.getText());
                param.put("personaldihubungi",PersonalDihubungi.getText());
                param.put("kontakpelanggan",KontakPelanggan.getText());
                param.put("lokasisampling",LokasiSampling.getText());
                param.put("waktusampling",WaktuSampling.getSelectedItem());
                param.put("jenissampel",JenisSampel.getText());
                param.put("jumlahsampel",JmlSampel.getText());
                param.put("volumesampel",VolumeSampel.getText());
                param.put("wadahsampel",WadahSampel.getText());
                param.put("kondisiwadah",KondisiWadah.getText());
                param.put("kodesampel",KodeSampel.getText()+" "+NamaSampel.getText());
                param.put("petugassampling",DisamplingOleh.getText());
                param.put("waktupenerimaan",WaktuDiterima.getSelectedItem()+" "+CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem());
                param.put("deskripsisampel",DeskripsiSampling.getText());
                param.put("bakumutu",BakuMutu.getText());
                param.put("petugaspelayanan",NmPetugas.getText());
                param.put("nomorpermintaan",TNoPermintaan.getText());
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                String finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KdPetugas.getText());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+NmPetugas.getText()+"\nID "+(finger.equals("")?KdPetugas.getText():finger)+"\n"+WaktuDiterima.getSelectedItem());
                Valid.MyReportjson("rptPermintaanPengujianSampelLaboratKesling.jasper","report","::[ Permintaan Pengujian Sampel Laborat Kesehatan Lingkungan ]::",iyemcetak,param);
                iyemcetak=null;
            }
            this.setCursor(Cursor.getDefaultCursor());
        }else if(pilihan.equals("Laporan PDF E-Sign")){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            jml=0;
            for(i=0;i<tbPermintaan.getRowCount();i++){
                if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }
            if(KdPetugas.getText().equals("")||NmPetugas.getText().equals("")){
                Valid.textKosong(BtnPetugas,"Penerima Sampel");
            }else if(KodePelanggan.getText().equals("")||NamaPelanggan.getText().equals("")){
                Valid.textKosong(btnPelanggan,"Pelanggan");
            }else if(TNoPermintaan.getText().equals("")){
                Valid.textKosong(TNoPermintaan,"Nomor Permintaan");
            }else if(LokasiSampling.getText().equals("")){
                Valid.textKosong(LokasiSampling,"Lokasi Sampling");
            }else if(DeskripsiSampling.getText().equals("")){
                Valid.textKosong(DeskripsiSampling,"Deskripsi Sampling");
            }else if(JenisSampel.getText().equals("")){
                Valid.textKosong(JenisSampel,"Jenis Sampel");
            }else if(JmlSampel.getText().equals("")){
                Valid.textKosong(JmlSampel,"Jumlah Sampel");
            }else if(DisamplingOleh.getText().equals("")){
                Valid.textKosong(DisamplingOleh,"Sampling Dilakukan Oleh");
            }else if(VolumeSampel.getText().equals("")){
                Valid.textKosong(VolumeSampel,"Volume Sampel");
            }else if(WadahSampel.getText().equals("")){
                Valid.textKosong(WadahSampel,"Wadah Sampel");
            }else if(KondisiWadah.getText().equals("")){
                Valid.textKosong(KondisiWadah,"Kondisi Wadah");
            }else if(KodeSampel.getText().equals("")||NamaSampel.getText().equals("")){
                Valid.textKosong(BtnSampel,"Sampel");
            }else if(tabMode.getRowCount()==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else if(jml==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else{
                if(akses.getkode().equals(KdPetugas.getText())){
                    WindowPhrase.setAlwaysOnTop(true);
                    WindowPhrase.setLocationRelativeTo(internalFrame1);
                    WindowPhrase.setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
                }
            }
            this.setCursor(Cursor.getDefaultCursor());
        }else if(pilihan.equals("Laporan PDF Sertisign")){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            jml=0;
            for(i=0;i<tbPermintaan.getRowCount();i++){
                if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }
            if(KdPetugas.getText().equals("")||NmPetugas.getText().equals("")){
                Valid.textKosong(BtnPetugas,"Penerima Sampel");
            }else if(KodePelanggan.getText().equals("")||NamaPelanggan.getText().equals("")){
                Valid.textKosong(btnPelanggan,"Pelanggan");
            }else if(TNoPermintaan.getText().equals("")){
                Valid.textKosong(TNoPermintaan,"Nomor Permintaan");
            }else if(LokasiSampling.getText().equals("")){
                Valid.textKosong(LokasiSampling,"Lokasi Sampling");
            }else if(DeskripsiSampling.getText().equals("")){
                Valid.textKosong(DeskripsiSampling,"Deskripsi Sampling");
            }else if(JenisSampel.getText().equals("")){
                Valid.textKosong(JenisSampel,"Jenis Sampel");
            }else if(JmlSampel.getText().equals("")){
                Valid.textKosong(JmlSampel,"Jumlah Sampel");
            }else if(DisamplingOleh.getText().equals("")){
                Valid.textKosong(DisamplingOleh,"Sampling Dilakukan Oleh");
            }else if(VolumeSampel.getText().equals("")){
                Valid.textKosong(VolumeSampel,"Volume Sampel");
            }else if(WadahSampel.getText().equals("")){
                Valid.textKosong(WadahSampel,"Wadah Sampel");
            }else if(KondisiWadah.getText().equals("")){
                Valid.textKosong(KondisiWadah,"Kondisi Wadah");
            }else if(KodeSampel.getText().equals("")||NamaSampel.getText().equals("")){
                Valid.textKosong(BtnSampel,"Sampel");
            }else if(tabMode.getRowCount()==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else if(jml==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else{
                if(akses.getkode().equals(KdPetugas.getText())){
                    StringBuilder iyemcetak = new StringBuilder();
                    for(i=0;i<tbPermintaan.getRowCount();i++){
                        if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                            iyemcetak.append("{").
                                            append("\"temp1\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,1).toString())).append("\",").
                                            append("\"temp2\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,2).toString())).append("\",").
                                            append("\"temp3\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,3).toString())).append("\",").
                                            append("\"temp4\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,5).toString())).append("\"").
                                        append("},");
                        }
                    }

                    Map<String, Object> param = new HashMap<>();
                    param.put("namapelanggan",NamaPelanggan.getText());
                    param.put("alamatpelanggan",AlamatPelanggan.getText());
                    param.put("kegiatanusaha",KegiatanUsaha.getText());
                    param.put("personaldihubungi",PersonalDihubungi.getText());
                    param.put("kontakpelanggan",KontakPelanggan.getText());
                    param.put("lokasisampling",LokasiSampling.getText());
                    param.put("waktusampling",WaktuSampling.getSelectedItem());
                    param.put("jenissampel",JenisSampel.getText());
                    param.put("jumlahsampel",JmlSampel.getText());
                    param.put("volumesampel",VolumeSampel.getText());
                    param.put("wadahsampel",WadahSampel.getText());
                    param.put("kondisiwadah",KondisiWadah.getText());
                    param.put("kodesampel",KodeSampel.getText()+" "+NamaSampel.getText());
                    param.put("petugassampling",DisamplingOleh.getText());
                    param.put("waktupenerimaan",WaktuDiterima.getSelectedItem()+" "+CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem());
                    param.put("deskripsisampel",DeskripsiSampling.getText());
                    param.put("bakumutu",BakuMutu.getText());
                    param.put("petugaspelayanan",NmPetugas.getText());
                    param.put("nomorpermintaan",TNoPermintaan.getText());
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("finger","#1A");
                    if(Valid.MyReportjsonPDF2("rptPermintaanPengujianSampelLaboratKeslingTTE.jasper","report","::[ Permintaan Pengujian Sampel Laborat Kesehatan Lingkungan ]::",iyemcetak,param)){
                        File f = new File("./report/rptPermintaanPengujianSampelLaboratKeslingTTE.pdf");
                        try {
                            HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                            post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                            post.addHeader("Accept","application/json");
                            MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                .addTextBody("signer",Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?", akses.getkode()))
                                .addTextBody("keyword","#1A")
                                .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+NmPetugas.getText()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+WaktuDiterima.getSelectedItem())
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
                    JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
                }
            }
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("LabKeslingPermintaanPengujianSampel"+TNoPermintaan.getText().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "LabKeslingPermintaanPengujianSampel"+TNoPermintaan.getText().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("LabKeslingPermintaanPengujianSampel"+TNoPermintaan.getText().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "LabKeslingPermintaanPengujianSampel"+TNoPermintaan.getText().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("LabKeslingPermintaanPengujianSampel"+TNoPermintaan.getText().trim().replaceAll("/","")+".pdf").toURI());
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
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            jml=0;
            for(i=0;i<tbPermintaan.getRowCount();i++){
                if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }
            if(KdPetugas.getText().equals("")||NmPetugas.getText().equals("")){
                Valid.textKosong(BtnPetugas,"Penerima Sampel");
            }else if(KodePelanggan.getText().equals("")||NamaPelanggan.getText().equals("")){
                Valid.textKosong(btnPelanggan,"Pelanggan");
            }else if(TNoPermintaan.getText().equals("")){
                Valid.textKosong(TNoPermintaan,"Nomor Permintaan");
            }else if(LokasiSampling.getText().equals("")){
                Valid.textKosong(LokasiSampling,"Lokasi Sampling");
            }else if(DeskripsiSampling.getText().equals("")){
                Valid.textKosong(DeskripsiSampling,"Deskripsi Sampling");
            }else if(JenisSampel.getText().equals("")){
                Valid.textKosong(JenisSampel,"Jenis Sampel");
            }else if(JmlSampel.getText().equals("")){
                Valid.textKosong(JmlSampel,"Jumlah Sampel");
            }else if(DisamplingOleh.getText().equals("")){
                Valid.textKosong(DisamplingOleh,"Sampling Dilakukan Oleh");
            }else if(VolumeSampel.getText().equals("")){
                Valid.textKosong(VolumeSampel,"Volume Sampel");
            }else if(WadahSampel.getText().equals("")){
                Valid.textKosong(WadahSampel,"Wadah Sampel");
            }else if(KondisiWadah.getText().equals("")){
                Valid.textKosong(KondisiWadah,"Kondisi Wadah");
            }else if(KodeSampel.getText().equals("")||NamaSampel.getText().equals("")){
                Valid.textKosong(BtnSampel,"Sampel");
            }else if(tabMode.getRowCount()==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else if(jml==0){
                Valid.textKosong(TCariPeriksa,"Data Permintaan");
            }else{
                if(akses.getkode().equals(KdPetugas.getText())){
                    StringBuilder iyemcetak = new StringBuilder();
                    for(i=0;i<tbPermintaan.getRowCount();i++){
                        if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                            iyemcetak.append("{").
                                            append("\"temp1\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,1).toString())).append("\",").
                                            append("\"temp2\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,2).toString())).append("\",").
                                            append("\"temp3\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,3).toString())).append("\",").
                                            append("\"temp4\":\"").append(Valid.teksJson(tbPermintaan.getValueAt(i,5).toString())).append("\"").
                                        append("},");
                        }
                    }

                    Map<String, Object> param = new HashMap<>();
                    param.put("namapelanggan",NamaPelanggan.getText());
                    param.put("alamatpelanggan",AlamatPelanggan.getText());
                    param.put("kegiatanusaha",KegiatanUsaha.getText());
                    param.put("personaldihubungi",PersonalDihubungi.getText());
                    param.put("kontakpelanggan",KontakPelanggan.getText());
                    param.put("lokasisampling",LokasiSampling.getText());
                    param.put("waktusampling",WaktuSampling.getSelectedItem());
                    param.put("jenissampel",JenisSampel.getText());
                    param.put("jumlahsampel",JmlSampel.getText());
                    param.put("volumesampel",VolumeSampel.getText());
                    param.put("wadahsampel",WadahSampel.getText());
                    param.put("kondisiwadah",KondisiWadah.getText());
                    param.put("kodesampel",KodeSampel.getText()+" "+NamaSampel.getText());
                    param.put("petugassampling",DisamplingOleh.getText());
                    param.put("waktupenerimaan",WaktuDiterima.getSelectedItem()+" "+CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem());
                    param.put("deskripsisampel",DeskripsiSampling.getText());
                    param.put("bakumutu",BakuMutu.getText());
                    param.put("petugaspelayanan",NmPetugas.getText());
                    param.put("nomorpermintaan",TNoPermintaan.getText());
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("finger","#");
                    if(Valid.MyReportjsonPDF2("rptPermintaanPengujianSampelLaboratKeslingTTE.jasper","report","::[ Permintaan Pengujian Sampel Laborat Kesehatan Lingkungan ]::",iyemcetak,param)){
                        File f = new File("./report/rptPermintaanPengujianSampelLaboratKeslingTTE.pdf");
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
                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+NmPetugas.getText()+" ID "+KdPetugas.getText()+" Tanggal "+WaktuDiterima.getSelectedItem())+"," +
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
                                    try (FileOutputStream fos = new FileOutputStream(new File("LabKeslingPermintaanPengujianSampel"+TNoPermintaan.getText().trim().replaceAll("/","")+".pdf"))) {
                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                        fos.write(fileBytes);
                                        WindowPhrase.dispose();
                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                        Desktop.getDesktop().browse(new File("LabKeslingPermintaanPengujianSampel"+TNoPermintaan.getText().trim().replaceAll("/","")+".pdf").toURI());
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
            this.setCursor(Cursor.getDefaultCursor());
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal,BtnCari);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void TNoPermintaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoPermintaanKeyPressed
        Valid.pindah(evt,TCariPeriksa,btnPelanggan);
    }//GEN-LAST:event_TNoPermintaanKeyPressed

    private void LokasiSamplingKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LokasiSamplingKeyPressed
        Valid.pindah(evt,KodePelanggan,DeskripsiSampling);
    }//GEN-LAST:event_LokasiSamplingKeyPressed

    private void DeskripsiSamplingKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DeskripsiSamplingKeyPressed
        Valid.pindah(evt,LokasiSampling,JenisSampel);
    }//GEN-LAST:event_DeskripsiSamplingKeyPressed

    private void WaktuDiterimaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_WaktuDiterimaItemStateChanged
        try {
            autoNomor();
        } catch (Exception e) {
        }
    }//GEN-LAST:event_WaktuDiterimaItemStateChanged

    private void btnPelangganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPelangganActionPerformed
        if (pelanggan == null || !pelanggan.isDisplayable()) {
            pelanggan=new LabKeslingPelanggan(null,false);
            pelanggan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pelanggan.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pelanggan.getTable().getSelectedRow()!= -1){
                        KodePelanggan.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),0).toString());
                        NamaPelanggan.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),1).toString());
                        AlamatPelanggan.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),2).toString());
                        KontakPelanggan.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),4).toString());
                        KegiatanUsaha.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),5).toString());
                        PersonalDihubungi.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),6).toString());
                    }
                    LokasiSampling.requestFocus();
                    pelanggan=null;
                }
            });

            pelanggan.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        pelanggan.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            pelanggan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            pelanggan.setLocationRelativeTo(internalFrame1);
        }
        if (pelanggan == null) return;
        if (!pelanggan.isVisible()) {
            pelanggan.isCek();
        }

        if (pelanggan.isVisible()) {
            pelanggan.toFront();
            return;
        }
        pelanggan.setVisible(true);
    }//GEN-LAST:event_btnPelangganActionPerformed

    private void JenisSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JenisSampelKeyPressed
        Valid.pindah(evt,DeskripsiSampling,JmlSampel);
    }//GEN-LAST:event_JenisSampelKeyPressed

    private void JmlSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JmlSampelKeyPressed
        Valid.pindah(evt,JenisSampel,DisamplingOleh);
    }//GEN-LAST:event_JmlSampelKeyPressed

    private void VolumeSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_VolumeSampelKeyPressed
        Valid.pindah(evt,DisamplingOleh,WadahSampel);
    }//GEN-LAST:event_VolumeSampelKeyPressed

    private void WadahSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WadahSampelKeyPressed
        Valid.pindah(evt,VolumeSampel,KondisiWadah);
    }//GEN-LAST:event_WadahSampelKeyPressed

    private void KondisiWadahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KondisiWadahKeyPressed
        Valid.pindah(evt,WadahSampel,BtnSampel);
    }//GEN-LAST:event_KondisiWadahKeyPressed

    private void DisamplingOlehKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DisamplingOlehKeyPressed
        Valid.pindah(evt,JmlSampel,VolumeSampel);
    }//GEN-LAST:event_DisamplingOlehKeyPressed

    private void BtnSampelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSampelActionPerformed
        if (sampel == null || !sampel.isDisplayable()) {
            sampel=new LabKeslingCariMasterSampelBakuMutu(null,false);
            sampel.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            sampel.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(sampel.getTable().getSelectedRow()!= -1){
                        KodeSampel.setText(sampel.getTable().getValueAt(sampel.getTable().getSelectedRow(),0).toString());
                        NamaSampel.setText(sampel.getTable().getValueAt(sampel.getTable().getSelectedRow(),1).toString());
                        BakuMutu.setText(sampel.getTable().getValueAt(sampel.getTable().getSelectedRow(),2).toString());
                        runBackground(() ->tampil2());
                        autoNomor();
                    }
                    BtnSampel.requestFocus();
                    sampel=null;
                }
            });

            sampel.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        sampel.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            sampel.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            sampel.setLocationRelativeTo(internalFrame1);
        }
        if (sampel == null) return;
        if (!sampel.isVisible()) {
            sampel.isCek();
        }

        if (sampel.isVisible()) {
            sampel.toFront();
            return;
        }
        sampel.setVisible(true);
    }//GEN-LAST:event_BtnSampelActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        try {
            if(Valid.daysOld("./cache/permintaanpengujiansampellabkesling.iyem")>30){
                runBackground(() ->tampil());
            }
        } catch (Exception e) {
        }
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCariPeriksa.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCariPeriksa.getText().length()>2){
                        runBackground(() ->tampil2());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCariPeriksa.getText().length()>2){
                        runBackground(() ->tampil2());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCariPeriksa.getText().length()>2){
                        runBackground(() ->tampil2());
                    }
                }
            });
        }  
    }//GEN-LAST:event_formWindowOpened

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        LabKeslingNilaiNormalBakuMutu form=new LabKeslingNilaiNormalBakuMutu(null,false);
        form.emptTeks();
        form.isCek();
        form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        form.setLocationRelativeTo(internalFrame1);
        form.setAlwaysOnTop(false);
        form.setVisible(true);

    }//GEN-LAST:event_BtnTambahActionPerformed

    private void btnPelangganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnPelangganKeyPressed
        Valid.pindah(evt,TNoPermintaan,LokasiSampling);
    }//GEN-LAST:event_btnPelangganKeyPressed

    private void KodePelangganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodePelangganKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnPelangganActionPerformed(null);
        }else{            
            Valid.pindah(evt,TNoPermintaan,LokasiSampling);
        }
    }//GEN-LAST:event_KodePelangganKeyPressed

    private void KodeSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodeSampelKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnSampelActionPerformed(null);
        }else{            
            Valid.pindah(evt,KondisiWadah,BtnSimpan);
        }
    }//GEN-LAST:event_KodeSampelKeyPressed

    private void BtnSampelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSampelKeyPressed
        Valid.pindah(evt,KondisiWadah,BtnSimpan);
    }//GEN-LAST:event_BtnSampelKeyPressed

    private void ppBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppBersihkanActionPerformed
        for(i=0;i<tbPermintaan.getRowCount();i++){
            tbPermintaan.setValueAt(false,i,0);
        }
    }//GEN-LAST:event_ppBersihkanActionPerformed

    private void ppSemuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppSemuaActionPerformed
        for(i=0;i<tbPermintaan.getRowCount();i++){
            tbPermintaan.setValueAt(true,i,0);
        }
    }//GEN-LAST:event_ppSemuaActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            LabKeslingPermintaanPengujianSampel dialog = new LabKeslingPermintaanPengujianSampel(new javax.swing.JFrame(), true);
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
    private widget.TextBox AlamatPelanggan;
    private widget.TextBox BakuMutu;
    private widget.Button BtnAllPeriksa;
    private widget.Button BtnBatal;
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnKeluar;
    private widget.Button BtnPetugas;
    private widget.Button BtnPrint;
    private widget.Button BtnSampel;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.Button BtnTambah;
    private widget.CekBox ChkInput;
    private widget.CekBox ChkJln;
    private widget.ComboBox CmbDetik;
    private widget.ComboBox CmbJam;
    private widget.ComboBox CmbMenit;
    private widget.TextBox DeskripsiSampling;
    private widget.TextBox DisamplingOleh;
    private javax.swing.JPanel FormInput;
    private widget.TextBox JenisSampel;
    private widget.TextBox JmlSampel;
    private widget.ComboBox KategoriParameter;
    private widget.TextBox KdPetugas;
    private widget.TextBox KegiatanUsaha;
    private widget.TextBox KodePelanggan;
    private widget.TextBox KodeSampel;
    private widget.TextBox KondisiWadah;
    private widget.TextBox KontakPelanggan;
    private widget.Label LCount;
    private widget.TextBox LokasiSampling;
    private widget.TextBox NamaPelanggan;
    private widget.TextBox NamaSampel;
    private widget.TextBox NmPetugas;
    private widget.PanelBiasa PanelInput;
    private widget.TextBox PersonalDihubungi;
    private widget.PasswordBox Phrase;
    private widget.PopupMenu Popup;
    private widget.ScrollPane Scroll2;
    private widget.TextBox TCariPeriksa;
    private widget.TextBox TNoPermintaan;
    private widget.TextBox URLSertisign;
    private widget.TextBox VolumeSampel;
    private widget.TextBox WadahSampel;
    private widget.Tanggal WaktuDiterima;
    private widget.Tanggal WaktuSampling;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.Button btnCariPeriksa;
    private widget.Button btnPelanggan;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel4;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private widget.Label label10;
    private widget.Label label11;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.panelisi panelisi7;
    private widget.MenuItem ppBersihkan;
    private widget.MenuItem ppSemua;
    private widget.ScrollPane scrollInput;
    private widget.Table tbPermintaan;
    // End of variables declaration//GEN-END:variables
    
    
    private void tampil() {
        Valid.tabelKosong(tabMode);
        try {
            file=new File("./cache/permintaanpengujiansampellabkesling.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select labkesling_parameter_pengujian.kode_parameter,labkesling_parameter_pengujian.nama_parameter,labkesling_parameter_pengujian.metode_pengujian,labkesling_parameter_pengujian.satuan,labkesling_parameter_pengujian.kategori,labkesling_nilai_normal_baku_mutu.kode_sampel "+
                "from labkesling_parameter_pengujian inner join labkesling_nilai_normal_baku_mutu on labkesling_nilai_normal_baku_mutu.kode_parameter=labkesling_parameter_pengujian.kode_parameter order by labkesling_nilai_normal_baku_mutu.kode_sampel,labkesling_parameter_pengujian.kode_parameter"
            );
            try{           
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"Kode\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaParameter\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"MetodePengujian\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Satuan\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Kategori\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Sampel\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally{
                if(rs != null){
                    rs.close();
                }
                
                if(ps != null){
                    ps.close();
                }
            }

            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
                fileWriter.write("{\"permintaanpengujiansampellabkesling\":["+iyembuilder+"]}");
                fileWriter.flush();
            }
            
            fileWriter.close();
            iyembuilder=null;
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
        LCount.setText(""+tabMode.getRowCount());
    }
    
    private void tampil2() {   
        try {
            jml=0;
            for(i=0;i<tbPermintaan.getRowCount();i++){
                if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            pilih = new boolean[jml];
            Kode = new String[jml];
            NamaParameter = new String[jml];
            MetodePengujian = new String[jml];
            Satuan = new String[jml];
            Kategori = new String[jml];
            
            index=0; 
            for(i=0;i<tbPermintaan.getRowCount();i++){
                if(tbPermintaan.getValueAt(i,0).toString().equals("true")){
                    pilih[index]=true;
                    Kode[index]=tbPermintaan.getValueAt(i,1).toString();
                    NamaParameter[index]=tbPermintaan.getValueAt(i,2).toString();
                    MetodePengujian[index]=tbPermintaan.getValueAt(i,3).toString();
                    Satuan[index]=tbPermintaan.getValueAt(i,4).toString();
                    Kategori[index]=tbPermintaan.getValueAt(i,5).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabMode);
            for(i=0;i<jml;i++){                
                tabMode.addRow(new Object[] {pilih[i],Kode[i],NamaParameter[i],MetodePengujian[i],Satuan[i],Kategori[i]});
            }  
            
            pilih=null;
            Kode=null;
            NamaParameter=null;
            MetodePengujian=null;
            Satuan=null;
            Kategori=null;
            
            myObj = new FileReader("./cache/permintaanpengujiansampellabkesling.iyem");
            root = mapper.readTree(myObj);
            response = root.path("permintaanpengujiansampellabkesling");
            if(response.isArray()){
                if(TCariPeriksa.getText().trim().equals("")){
                    if(KategoriParameter.getSelectedItem().toString().equals("Semua")){
                        for(JsonNode list:response){
                            if(list.path("Sampel").asText().equals(KodeSampel.getText())){
                                tabMode.addRow(new Object[]{
                                    false,list.path("Kode").asText(),list.path("NamaParameter").asText(),list.path("MetodePengujian").asText(),list.path("Satuan").asText(),list.path("Kategori").asText()
                                });
                            }
                        }
                    }else{
                        for(JsonNode list:response){
                            if(list.path("Sampel").asText().equals(KodeSampel.getText())&&list.path("Kategori").asText().equals(KategoriParameter.getSelectedItem().toString())){
                                tabMode.addRow(new Object[]{
                                    false,list.path("Kode").asText(),list.path("NamaParameter").asText(),list.path("MetodePengujian").asText(),list.path("Satuan").asText(),list.path("Kategori").asText()
                                });
                            }
                        }
                    }   
                }else{
                    if(KategoriParameter.getSelectedItem().toString().equals("Semua")){
                        for(JsonNode list:response){
                            if(list.path("Sampel").asText().equals(KodeSampel.getText())&&(list.path("Kode").asText().toLowerCase().contains(TCariPeriksa.getText().toLowerCase())||list.path("NamaParameter").asText().toLowerCase().contains(TCariPeriksa.getText().toLowerCase())||list.path("MetodePengujian").asText().toLowerCase().contains(TCariPeriksa.getText().toLowerCase()))){
                                tabMode.addRow(new Object[]{
                                    false,list.path("Kode").asText(),list.path("NamaParameter").asText(),list.path("MetodePengujian").asText(),list.path("Satuan").asText(),list.path("Kategori").asText()
                                });
                            }
                        }
                    }else{
                        for(JsonNode list:response){
                            if(list.path("Sampel").asText().equals(KodeSampel.getText())&&(list.path("Kode").asText().toLowerCase().contains(TCariPeriksa.getText().toLowerCase())||list.path("NamaParameter").asText().toLowerCase().contains(TCariPeriksa.getText().toLowerCase())||list.path("MetodePengujian").asText().toLowerCase().contains(TCariPeriksa.getText().toLowerCase()))){
                                if(list.path("Kategori").asText().equals(KategoriParameter.getSelectedItem().toString())){
                                    tabMode.addRow(new Object[]{
                                        false,list.path("Kode").asText(),list.path("NamaParameter").asText(),list.path("MetodePengujian").asText(),list.path("Satuan").asText(),list.path("Kategori").asText()
                                    });
                                }
                            }
                        }
                    }
                        
                }
            }
            myObj.close();
        } catch (Exception ex) {
            if(ex.toString().contains("java.io.FileNotFoundException")){
                tampil();
            }else{
                System.out.println("Notifikasi : "+ex);
            }
        } finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            response = null;
            root = null;
        }
        LCount.setText(""+tabMode.getRowCount());
    }
    
    public void isReset(){
        jml=tbPermintaan.getRowCount();
        for(i=0;i<jml;i++){ 
            tbPermintaan.setValueAt(false,i,0);
        }
        Valid.tabelKosong(tabMode);
    }
    
    public void emptTeks() {
        KodePelanggan.setText("");
        NamaPelanggan.setText("");
        AlamatPelanggan.setText("");
        KegiatanUsaha.setText("");
        PersonalDihubungi.setText("");
        KontakPelanggan.setText("");
        LokasiSampling.setText("");
        DeskripsiSampling.setText("");
        JenisSampel.setText("");
        JmlSampel.setText("");
        DisamplingOleh.setText("");
        VolumeSampel.setText("");
        WadahSampel.setText("");
        KondisiWadah.setText("");
        KodeSampel.setText("");
        NamaSampel.setText("");
        BakuMutu.setText("");
        TNoPermintaan.setText("");
        autoNomor();
        LokasiSampling.requestFocus();
    }
    
    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            @Override
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                // Membuat Date
                //Date dt = new Date();
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkJln.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkJln.isSelected()==false){
                    nilai_jam =CmbJam.getSelectedIndex();
                    nilai_menit =CmbMenit.getSelectedIndex();
                    nilai_detik =CmbDetik.getSelectedIndex();
                }

                // Jika nilai JAM lebih kecil dari 10 (hanya 1 digit)
                if (nilai_jam <= 9) {
                    // Tambahkan "0" didepannya
                    nol_jam = "0";
                }
                // Jika nilai MENIT lebih kecil dari 10 (hanya 1 digit)
                if (nilai_menit <= 9) {
                    // Tambahkan "0" didepannya
                    nol_menit = "0";
                }
                // Jika nilai DETIK lebih kecil dari 10 (hanya 1 digit)
                if (nilai_detik <= 9) {
                    // Tambahkan "0" didepannya
                    nol_detik = "0";
                }
                // Membuat String JAM, MENIT, DETIK
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                // Menampilkan pada Layar
                //tampil_jam.setText("  " + jam + " : " + menit + " : " + detik + "  ");
                CmbJam.setSelectedItem(jam);
                CmbMenit.setSelectedItem(menit);
                CmbDetik.setSelectedItem(detik);
            }
        };
        // Timer
        timerJam = new javax.swing.Timer(1000, taskPerformer);
        timerJam.start();
    }

    public void isCek(){        
        BtnSimpan.setEnabled(akses.getpermintaan_pengujian_sampel_lab_kesehatan_lingkungan());
        BtnPrint.setEnabled(akses.getpermintaan_pengujian_sampel_lab_kesehatan_lingkungan());
        BtnTambah.setEnabled(akses.getnilai_normal_baku_mutu_lab_kesehatan_lingkungan());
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
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            if(internalFrame1.getHeight()>417){
                ChkInput.setVisible(false);
                FormInput.setPreferredSize(new Dimension(WIDTH,245));
                scrollInput.setVisible(true);      
                ChkInput.setVisible(true);
            }else{
                ChkInput.setVisible(false);
                FormInput.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-175));
                scrollInput.setVisible(true);      
                ChkInput.setVisible(true);
            }
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            FormInput.setPreferredSize(new Dimension(WIDTH,20));
            scrollInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
  
    private void autoNomor() {
        if(!KodeSampel.getText().trim().equals("")){
            Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(labkesling_permintaan_pengujian_sampel.no_permintaan,5),signed)),0) from labkesling_permintaan_pengujian_sampel where date_format(labkesling_permintaan_pengujian_sampel.waktu_diterima,'%Y')='"+WaktuDiterima.getSelectedItem().toString().substring(6,10)+"' and labkesling_permintaan_pengujian_sampel.kode_sampel='"+KodeSampel.getText()+"'",KodeSampel.getText()+"/"+WaktuDiterima.getSelectedItem().toString().substring(6,10)+"/PPS/",5,TNoPermintaan);   
        }        
    }
    
    private void LoadPermintaan(){
        tampil();
        tampil2();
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
