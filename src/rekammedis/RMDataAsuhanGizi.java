/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgRujuk.java
 *
 * Created on 31 Mei 10, 20:19:56
 */

package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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
public final class RMDataAsuhanGizi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,umur=0,umurbulan=0;
    private double beratbadan=0,tinggibadan=0,nilai=0,bakul=0,bakum=0,bakus=0,sd3=0;
    private String finger="",json="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root,standar,baku;
    private FileReader myObj;
    private DlgCariPetugas petugas;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private String alergi_telur, alergi_susu_sapi, alergi_kacang, alergi_gluten, alergi_udang, alergi_ikan, alergi_hazelnut,sttsumur="",jk="",statusgizi="";
    private String TANGGALMUNDUR="yes";
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMDataAsuhanGizi(java.awt.Frame parent, boolean modal) {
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
            "No.Rawat","No.RM","Nama Pasien","J.K.","Tgl.Lahir","Tgl.Asuhan","BB(Kg)","TB(Cm)","IMT(Kg/m²)","LiLA(Cm)","TL(Cm)",
            "ULNA(Cm)","BB Ideal(Kg)","BB/U(SD)","TB/U(SD)","BB/TB(SD)","LiLA/U(SD)","Biokimia","Fisik/Klinis","Telur","Susu Sapi",
            "Kacang","Gluten","Udang","Ikan","Hazelnut","Pola Makan","Riwayat Personal","Diagnosis Gizi","Intervensi Gizi",
            "Monitoring & Evaluasi","NIP","Nama Petugas"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 33; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(25);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(41);
            }else if(i==7){
                column.setPreferredWidth(44);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(52);
            }else if(i==10){
                column.setPreferredWidth(43);
            }else if(i==11){
                column.setPreferredWidth(58);
            }else if(i==12){
                column.setPreferredWidth(68);
            }else if(i==13){
                column.setPreferredWidth(50);
            }else if(i==14){
                column.setPreferredWidth(50);
            }else if(i==15){
                column.setPreferredWidth(55);
            }else if(i==16){
                column.setPreferredWidth(58);
            }else if(i==17){
                column.setPreferredWidth(180);
            }else if(i==18){
                column.setPreferredWidth(180);
            }else if(i==19){
                column.setPreferredWidth(38);
            }else if(i==20){
                column.setPreferredWidth(55);
            }else if(i==21){
                column.setPreferredWidth(44);
            }else if(i==22){
                column.setPreferredWidth(42);
            }else if(i==23){
                column.setPreferredWidth(42);
            }else if(i==24){
                column.setPreferredWidth(38);
            }else if(i==25){
                column.setPreferredWidth(53);
            }else if(i==26){
                column.setPreferredWidth(180);
            }else if(i==27){
                column.setPreferredWidth(180);
            }else if(i==28){
                column.setPreferredWidth(180);
            }else if(i==29){
                column.setPreferredWidth(180);
            }else if(i==30){
                column.setPreferredWidth(180);
            }else if(i==31){
                column.setPreferredWidth(80);
            }else if(i==32){
                column.setPreferredWidth(150);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        BB.setDocument(new batasInput((byte)5).getOnlyAngka(BB));
        TB.setDocument(new batasInput((byte)5).getOnlyAngka(TB));
        IMT.setDocument(new batasInput((byte)5).getKata(IMT));
        LiLA.setDocument(new batasInput((byte)5).getKata(LiLA));
        TL.setDocument(new batasInput((byte)5).getKata(TL));
        ULNA.setDocument(new batasInput((byte)5).getKata(ULNA));
        BBIdeal.setDocument(new batasInput((byte)5).getKata(BBIdeal));
        BBPerU.setDocument(new batasInput((byte)5).getKata(BBPerU));
        TBPerU.setDocument(new batasInput((byte)5).getKata(TBPerU));
        BBPerTB.setDocument(new batasInput((byte)5).getKata(BBPerTB));
        LiLAPerU.setDocument(new batasInput((byte)5).getKata(LiLAPerU));
        Biokimia.setDocument(new batasInput((int)1000).getKata(Biokimia));
        FisikKlinis.setDocument(new batasInput((int)2000).getKata(FisikKlinis));
        RiwayatPersonal.setDocument(new batasInput((int)1000).getKata(RiwayatPersonal));
        PolaMakan.setDocument(new batasInput((int)2000).getKata(PolaMakan));
        DiagnosisGizi.setDocument(new batasInput((int)2000).getKata(DiagnosisGizi));
        IntervensiGizi.setDocument(new batasInput((int)2000).getKata(IntervensiGizi));
        Monitoring.setDocument(new batasInput((int)1000).getKata(Monitoring));
        
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        
        BB.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
            @Override
            public void insertUpdate(DocumentEvent e) {
                isBMI();
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                isBMI();
            }
            @Override
            public void changedUpdate(DocumentEvent e) {
                isBMI();
            }
        });
        
        TB.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
            @Override
            public void insertUpdate(DocumentEvent e) {
                isBMI();
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                isBMI();
            }
            @Override
            public void changedUpdate(DocumentEvent e) {
                isBMI();
            }
        });
        
        ChkInput.setSelected(false);
        isForm();
      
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
        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N
        jPopupMenu1 = new widget.PopupMenu();
        MnAsuhanGizi = new widget.MenuItem();
        MnAsuhanGiziESign = new widget.MenuItem();
        MnAsuhanGiziSertisign = new widget.MenuItem();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        buttonGroup5 = new javax.swing.ButtonGroup();
        buttonGroup6 = new javax.swing.ButtonGroup();
        buttonGroup7 = new javax.swing.ButtonGroup();
        WindowURLSertisign = new javax.swing.JDialog();
        internalFrame9 = new widget.InternalFrame();
        jLabel52 = new widget.Label();
        panelisi6 = new widget.panelisi();
        BtnCloseUrl = new widget.Button();
        BtnBukaURL = new widget.Button();
        jLabel53 = new widget.Label();
        URLSertisign = new widget.TextBox();
        BtnDownloadFile = new widget.Button();
        BtnDownloadBukaFile = new widget.Button();
        WindowPhrase = new javax.swing.JDialog();
        internalFrame8 = new widget.InternalFrame();
        jLabel54 = new widget.Label();
        panelisi5 = new widget.panelisi();
        BtnClosePhrase = new widget.Button();
        BtnSimpanTandaTangan = new widget.Button();
        jLabel55 = new widget.Label();
        Phrase = new widget.PasswordBox();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        jLabel5 = new widget.Label();
        label14 = new widget.Label();
        KdPetugas = new widget.TextBox();
        NmPetugas = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        jLabel9 = new widget.Label();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        DiagnosaMasukRanap = new widget.TextBox();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jLabel11 = new widget.Label();
        jLabel12 = new widget.Label();
        BB = new widget.TextBox();
        jLabel13 = new widget.Label();
        TB = new widget.TextBox();
        jLabel15 = new widget.Label();
        jLabel16 = new widget.Label();
        IMT = new widget.TextBox();
        jLabel17 = new widget.Label();
        jLabel18 = new widget.Label();
        LiLA = new widget.TextBox();
        jLabel22 = new widget.Label();
        TL = new widget.TextBox();
        jLabel20 = new widget.Label();
        jLabel23 = new widget.Label();
        jLabel24 = new widget.Label();
        jLabel25 = new widget.Label();
        ULNA = new widget.TextBox();
        jLabel26 = new widget.Label();
        jLabel14 = new widget.Label();
        BBIdeal = new widget.TextBox();
        jLabel27 = new widget.Label();
        jLabel28 = new widget.Label();
        BBPerU = new widget.TextBox();
        jLabel29 = new widget.Label();
        jLabel30 = new widget.Label();
        TBPerU = new widget.TextBox();
        jLabel31 = new widget.Label();
        jLabel32 = new widget.Label();
        BBPerTB = new widget.TextBox();
        jLabel33 = new widget.Label();
        jLabel34 = new widget.Label();
        LiLAPerU = new widget.TextBox();
        jLabel35 = new widget.Label();
        jLabel56 = new widget.Label();
        StatusGizi = new widget.TextBox();
        jLabel36 = new widget.Label();
        jLabel37 = new widget.Label();
        PolaMakan = new widget.TextBox();
        jLabel38 = new widget.Label();
        jLabel40 = new widget.Label();
        jLabel41 = new widget.Label();
        jLabel42 = new widget.Label();
        jLabel39 = new widget.Label();
        jLabel43 = new widget.Label();
        jLabel44 = new widget.Label();
        TelurYa = new widget.RadioButton();
        TelurTidak = new widget.RadioButton();
        SusuTidak = new widget.RadioButton();
        SusuYa = new widget.RadioButton();
        jLabel45 = new widget.Label();
        jLabel46 = new widget.Label();
        KacangYa = new widget.RadioButton();
        KacangTidak = new widget.RadioButton();
        jLabel47 = new widget.Label();
        GlutenYa = new widget.RadioButton();
        GlutenTidak = new widget.RadioButton();
        jLabel48 = new widget.Label();
        UdangYa = new widget.RadioButton();
        UdangTidak = new widget.RadioButton();
        jLabel49 = new widget.Label();
        IkanYa = new widget.RadioButton();
        IkanTidak = new widget.RadioButton();
        HazelnutYa = new widget.RadioButton();
        HazelnutTidak = new widget.RadioButton();
        jLabel51 = new widget.Label();
        jLabel50 = new widget.Label();
        RiwayatPersonal = new widget.TextBox();
        scrollPane1 = new widget.ScrollPane();
        FisikKlinis = new widget.TextArea();
        scrollPane2 = new widget.ScrollPane();
        Biokimia = new widget.TextArea();
        scrollPane3 = new widget.ScrollPane();
        Monitoring = new widget.TextArea();
        scrollPane4 = new widget.ScrollPane();
        IntervensiGizi = new widget.TextArea();
        scrollPane5 = new widget.ScrollPane();
        DiagnosisGizi = new widget.TextArea();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnAsuhanGizi.setBackground(new java.awt.Color(255, 255, 254));
        MnAsuhanGizi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnAsuhanGizi.setForeground(new java.awt.Color(50, 50, 50));
        MnAsuhanGizi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnAsuhanGizi.setText("Laporan Asuhan Gizi Pasien");
        MnAsuhanGizi.setName("MnAsuhanGizi"); // NOI18N
        MnAsuhanGizi.setPreferredSize(new java.awt.Dimension(220, 26));
        MnAsuhanGizi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnAsuhanGiziActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnAsuhanGizi);

        MnAsuhanGiziESign.setBackground(new java.awt.Color(255, 255, 254));
        MnAsuhanGiziESign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnAsuhanGiziESign.setForeground(new java.awt.Color(50, 50, 50));
        MnAsuhanGiziESign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnAsuhanGiziESign.setText("Laporan Asuhan Gizi Pasien PDF E-Sign");
        MnAsuhanGiziESign.setName("MnAsuhanGiziESign"); // NOI18N
        MnAsuhanGiziESign.setPreferredSize(new java.awt.Dimension(245, 26));
        MnAsuhanGiziESign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnAsuhanGiziESignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnAsuhanGiziESign);

        MnAsuhanGiziSertisign.setBackground(new java.awt.Color(255, 255, 254));
        MnAsuhanGiziSertisign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnAsuhanGiziSertisign.setForeground(new java.awt.Color(50, 50, 50));
        MnAsuhanGiziSertisign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnAsuhanGiziSertisign.setText("Laporan Asuhan Gizi Pasien PDF Sertisign");
        MnAsuhanGiziSertisign.setName("MnAsuhanGiziSertisign"); // NOI18N
        MnAsuhanGiziSertisign.setPreferredSize(new java.awt.Dimension(265, 26));
        MnAsuhanGiziSertisign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnAsuhanGiziSertisignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnAsuhanGiziSertisign);

        WindowURLSertisign.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowURLSertisign.setModal(true);
        WindowURLSertisign.setName("WindowURLSertisign"); // NOI18N
        WindowURLSertisign.setUndecorated(true);
        WindowURLSertisign.setResizable(false);

        internalFrame9.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ URL File Hasil Tanda Tangan Sertisign ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame9.setName("internalFrame9"); // NOI18N
        internalFrame9.setLayout(new java.awt.BorderLayout());

        jLabel52.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel52.setText("%");
        jLabel52.setName("jLabel52"); // NOI18N
        internalFrame9.add(jLabel52, java.awt.BorderLayout.CENTER);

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

        jLabel53.setText("URL :");
        jLabel53.setName("jLabel53"); // NOI18N
        panelisi6.add(jLabel53);
        jLabel53.setBounds(0, 10, 40, 23);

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

        jLabel54.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel54.setText("%");
        jLabel54.setName("jLabel54"); // NOI18N
        internalFrame8.add(jLabel54, java.awt.BorderLayout.CENTER);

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

        jLabel55.setText("Masukkan Passphrase :");
        jLabel55.setName("jLabel55"); // NOI18N
        panelisi5.add(jLabel55);
        jLabel55.setBounds(0, 10, 130, 23);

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Asuhan Gizi Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setAutoCreateRowSorter(false);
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

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(LCount);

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

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Rawat :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(67, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(310, 23));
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
        panelGlass9.add(BtnAll);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 448));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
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
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        scrollInput.setName("scrollInput"); // NOI18N

        FormInput.setBackground(new java.awt.Color(250, 255, 245));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 785));
        FormInput.setLayout(null);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 141, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(331, 10, 280, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(217, 10, 112, 23);

        jLabel5.setText("Diagnosa :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(200, 40, 70, 23);

        label14.setText("Petugas :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 750, 130, 23);

        KdPetugas.setEditable(false);
        KdPetugas.setName("KdPetugas"); // NOI18N
        KdPetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPetugasKeyPressed(evt);
            }
        });
        FormInput.add(KdPetugas);
        KdPetugas.setBounds(134, 750, 130, 23);

        NmPetugas.setEditable(false);
        NmPetugas.setName("NmPetugas"); // NOI18N
        NmPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugas);
        NmPetugas.setBounds(266, 750, 300, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('2');
        BtnDokter.setToolTipText("Alt+2");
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
        BtnDokter.setBounds(569, 750, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(625, 10, 60, 23);

        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(689, 10, 90, 23);

        jLabel9.setText("Biokimia :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 210, 130, 23);

        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(74, 40, 100, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        DiagnosaMasukRanap.setHighlighter(null);
        DiagnosaMasukRanap.setName("DiagnosaMasukRanap"); // NOI18N
        FormInput.add(DiagnosaMasukRanap);
        DiagnosaMasukRanap.setBounds(274, 40, 337, 23);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(625, 40, 60, 23);

        TglAsuhan.setDisplayFormat("dd-MM-yyyy");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setPreferredSize(new java.awt.Dimension(95, 23));
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(689, 40, 90, 23);

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 40, 70, 23);

        jLabel12.setText("BB :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 90, 160, 23);

        BB.setFocusTraversalPolicyProvider(true);
        BB.setName("BB"); // NOI18N
        BB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBKeyPressed(evt);
            }
        });
        FormInput.add(BB);
        BB.setBounds(164, 90, 60, 23);

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel13.setText("Kg");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(227, 90, 30, 23);

        TB.setFocusTraversalPolicyProvider(true);
        TB.setName("TB"); // NOI18N
        TB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TBKeyPressed(evt);
            }
        });
        FormInput.add(TB);
        TB.setBounds(344, 90, 60, 23);

        jLabel15.setText("TB :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(290, 90, 50, 23);

        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel16.setText("Kg/m²");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(583, 90, 50, 23);

        IMT.setFocusTraversalPolicyProvider(true);
        IMT.setName("IMT"); // NOI18N
        IMT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IMTKeyPressed(evt);
            }
        });
        FormInput.add(IMT);
        IMT.setBounds(520, 90, 60, 23);

        jLabel17.setText("IMT :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(456, 90, 60, 23);

        jLabel18.setText("LilA :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(649, 90, 40, 23);

        LiLA.setFocusTraversalPolicyProvider(true);
        LiLA.setName("LiLA"); // NOI18N
        LiLA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LiLAKeyPressed(evt);
            }
        });
        FormInput.add(LiLA);
        LiLA.setBounds(693, 90, 60, 23);

        jLabel22.setText("TL :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(0, 120, 160, 23);

        TL.setFocusTraversalPolicyProvider(true);
        TL.setName("TL"); // NOI18N
        TL.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TLKeyPressed(evt);
            }
        });
        FormInput.add(TL);
        TL.setBounds(164, 120, 60, 23);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setText("Cm");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(756, 90, 30, 23);

        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel23.setText("Cm");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(227, 120, 30, 23);

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setText("Cm");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(407, 90, 30, 23);

        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText("Cm");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(407, 120, 30, 23);

        ULNA.setFocusTraversalPolicyProvider(true);
        ULNA.setName("ULNA"); // NOI18N
        ULNA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ULNAKeyPressed(evt);
            }
        });
        FormInput.add(ULNA);
        ULNA.setBounds(344, 120, 60, 23);

        jLabel26.setText("ULNA :");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(290, 120, 50, 23);

        jLabel14.setText("BB Ideal :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(456, 120, 60, 23);

        BBIdeal.setFocusTraversalPolicyProvider(true);
        BBIdeal.setName("BBIdeal"); // NOI18N
        BBIdeal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBIdealKeyPressed(evt);
            }
        });
        FormInput.add(BBIdeal);
        BBIdeal.setBounds(520, 120, 60, 23);

        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel27.setText("Kg");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(583, 120, 50, 23);

        jLabel28.setText("BB/U :");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(649, 120, 40, 23);

        BBPerU.setFocusTraversalPolicyProvider(true);
        BBPerU.setName("BBPerU"); // NOI18N
        BBPerU.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBPerUKeyPressed(evt);
            }
        });
        FormInput.add(BBPerU);
        BBPerU.setBounds(693, 120, 60, 23);

        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel29.setText("SD");
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(756, 120, 30, 23);

        jLabel30.setText("TB/U :");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(0, 150, 160, 23);

        TBPerU.setFocusTraversalPolicyProvider(true);
        TBPerU.setName("TBPerU"); // NOI18N
        TBPerU.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TBPerUKeyPressed(evt);
            }
        });
        FormInput.add(TBPerU);
        TBPerU.setBounds(164, 150, 60, 23);

        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel31.setText("SD");
        jLabel31.setName("jLabel31"); // NOI18N
        FormInput.add(jLabel31);
        jLabel31.setBounds(227, 150, 30, 23);

        jLabel32.setText("BB/TB :");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(290, 150, 50, 23);

        BBPerTB.setFocusTraversalPolicyProvider(true);
        BBPerTB.setName("BBPerTB"); // NOI18N
        BBPerTB.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BBPerTBKeyPressed(evt);
            }
        });
        FormInput.add(BBPerTB);
        BBPerTB.setBounds(344, 150, 60, 23);

        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel33.setText("SD");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(407, 150, 30, 23);

        jLabel34.setText("LiLA/U :");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(456, 150, 60, 23);

        LiLAPerU.setFocusTraversalPolicyProvider(true);
        LiLAPerU.setName("LiLAPerU"); // NOI18N
        LiLAPerU.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LiLAPerUKeyPressed(evt);
            }
        });
        FormInput.add(LiLAPerU);
        LiLAPerU.setBounds(520, 150, 60, 23);

        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel35.setText("SD");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(583, 150, 50, 23);

        jLabel56.setText("Status Gizi :");
        jLabel56.setName("jLabel56"); // NOI18N
        FormInput.add(jLabel56);
        jLabel56.setBounds(0, 180, 160, 23);

        StatusGizi.setEditable(false);
        StatusGizi.setHighlighter(null);
        StatusGizi.setName("StatusGizi"); // NOI18N
        FormInput.add(StatusGizi);
        StatusGizi.setBounds(164, 180, 615, 23);

        jLabel36.setText("Antropometri :");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(0, 70, 130, 23);

        jLabel37.setText("Fisik/Klinis :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(0, 280, 130, 23);

        PolaMakan.setFocusTraversalPolicyProvider(true);
        PolaMakan.setName("PolaMakan"); // NOI18N
        PolaMakan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PolaMakanKeyPressed(evt);
            }
        });
        FormInput.add(PolaMakan);
        PolaMakan.setBounds(164, 480, 615, 23);

        jLabel38.setText("Riwayat Personal :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(0, 510, 130, 23);

        jLabel40.setText("Diagnosis Gizi :");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(0, 540, 130, 23);

        jLabel41.setText("Intervensi Gizi :");
        jLabel41.setName("jLabel41"); // NOI18N
        FormInput.add(jLabel41);
        jLabel41.setBounds(0, 610, 130, 23);

        jLabel42.setText("Monitoring & Evaluasi :");
        jLabel42.setName("jLabel42"); // NOI18N
        FormInput.add(jLabel42);
        jLabel42.setBounds(0, 680, 130, 23);

        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel39.setText("Telur");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(165, 390, 170, 23);

        jLabel43.setText("Riwayat Gizi :");
        jLabel43.setName("jLabel43"); // NOI18N
        FormInput.add(jLabel43);
        jLabel43.setBounds(0, 350, 130, 23);

        jLabel44.setText("Pola Makan :");
        jLabel44.setName("jLabel44"); // NOI18N
        FormInput.add(jLabel44);
        jLabel44.setBounds(0, 480, 160, 23);

        buttonGroup1.add(TelurYa);
        TelurYa.setText("Ya");
        TelurYa.setName("TelurYa"); // NOI18N
        TelurYa.setPreferredSize(new java.awt.Dimension(40, 20));
        FormInput.add(TelurYa);
        TelurYa.setBounds(340, 390, 45, 23);

        buttonGroup1.add(TelurTidak);
        TelurTidak.setSelected(true);
        TelurTidak.setText("Tidak");
        TelurTidak.setName("TelurTidak"); // NOI18N
        FormInput.add(TelurTidak);
        TelurTidak.setBounds(390, 390, 60, 23);

        buttonGroup2.add(SusuTidak);
        SusuTidak.setSelected(true);
        SusuTidak.setText("Tidak");
        SusuTidak.setName("SusuTidak"); // NOI18N
        FormInput.add(SusuTidak);
        SusuTidak.setBounds(390, 410, 60, 23);

        buttonGroup2.add(SusuYa);
        SusuYa.setText("Ya");
        SusuYa.setName("SusuYa"); // NOI18N
        SusuYa.setPreferredSize(new java.awt.Dimension(40, 20));
        FormInput.add(SusuYa);
        SusuYa.setBounds(340, 410, 45, 23);

        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel45.setText("Susu sapi dan produk olahannya");
        jLabel45.setName("jLabel45"); // NOI18N
        FormInput.add(jLabel45);
        jLabel45.setBounds(165, 410, 170, 23);

        jLabel46.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel46.setText("Kacang kedelai / tanah");
        jLabel46.setName("jLabel46"); // NOI18N
        FormInput.add(jLabel46);
        jLabel46.setBounds(165, 430, 170, 23);

        buttonGroup3.add(KacangYa);
        KacangYa.setText("Ya");
        KacangYa.setName("KacangYa"); // NOI18N
        KacangYa.setPreferredSize(new java.awt.Dimension(40, 20));
        FormInput.add(KacangYa);
        KacangYa.setBounds(340, 430, 45, 23);

        buttonGroup3.add(KacangTidak);
        KacangTidak.setSelected(true);
        KacangTidak.setText("Tidak");
        KacangTidak.setName("KacangTidak"); // NOI18N
        FormInput.add(KacangTidak);
        KacangTidak.setBounds(390, 430, 60, 23);

        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel47.setText("Gluten / gandum");
        jLabel47.setName("jLabel47"); // NOI18N
        FormInput.add(jLabel47);
        jLabel47.setBounds(165, 450, 170, 23);

        buttonGroup4.add(GlutenYa);
        GlutenYa.setText("Ya");
        GlutenYa.setName("GlutenYa"); // NOI18N
        GlutenYa.setPreferredSize(new java.awt.Dimension(40, 20));
        FormInput.add(GlutenYa);
        GlutenYa.setBounds(340, 450, 45, 23);

        buttonGroup4.add(GlutenTidak);
        GlutenTidak.setSelected(true);
        GlutenTidak.setText("Tidak");
        GlutenTidak.setName("GlutenTidak"); // NOI18N
        FormInput.add(GlutenTidak);
        GlutenTidak.setBounds(390, 450, 60, 23);

        jLabel48.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel48.setText("Udang");
        jLabel48.setName("jLabel48"); // NOI18N
        FormInput.add(jLabel48);
        jLabel48.setBounds(545, 390, 100, 23);

        buttonGroup5.add(UdangYa);
        UdangYa.setText("Ya");
        UdangYa.setName("UdangYa"); // NOI18N
        UdangYa.setPreferredSize(new java.awt.Dimension(40, 20));
        FormInput.add(UdangYa);
        UdangYa.setBounds(650, 390, 45, 23);

        buttonGroup5.add(UdangTidak);
        UdangTidak.setSelected(true);
        UdangTidak.setText("Tidak");
        UdangTidak.setName("UdangTidak"); // NOI18N
        FormInput.add(UdangTidak);
        UdangTidak.setBounds(700, 390, 60, 23);

        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel49.setText("Ikan");
        jLabel49.setName("jLabel49"); // NOI18N
        FormInput.add(jLabel49);
        jLabel49.setBounds(545, 410, 100, 23);

        buttonGroup6.add(IkanYa);
        IkanYa.setText("Ya");
        IkanYa.setName("IkanYa"); // NOI18N
        IkanYa.setPreferredSize(new java.awt.Dimension(40, 20));
        FormInput.add(IkanYa);
        IkanYa.setBounds(650, 410, 45, 23);

        buttonGroup6.add(IkanTidak);
        IkanTidak.setSelected(true);
        IkanTidak.setText("Tidak");
        IkanTidak.setName("IkanTidak"); // NOI18N
        FormInput.add(IkanTidak);
        IkanTidak.setBounds(700, 410, 60, 23);

        buttonGroup7.add(HazelnutYa);
        HazelnutYa.setText("Ya");
        HazelnutYa.setName("HazelnutYa"); // NOI18N
        HazelnutYa.setPreferredSize(new java.awt.Dimension(40, 20));
        FormInput.add(HazelnutYa);
        HazelnutYa.setBounds(650, 430, 45, 23);

        buttonGroup7.add(HazelnutTidak);
        HazelnutTidak.setSelected(true);
        HazelnutTidak.setText("Tidak");
        HazelnutTidak.setName("HazelnutTidak"); // NOI18N
        FormInput.add(HazelnutTidak);
        HazelnutTidak.setBounds(700, 430, 60, 23);

        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel51.setText("Hazelnut / almont");
        jLabel51.setName("jLabel51"); // NOI18N
        FormInput.add(jLabel51);
        jLabel51.setBounds(545, 430, 100, 23);

        jLabel50.setText("Alergi Makanan :");
        jLabel50.setName("jLabel50"); // NOI18N
        FormInput.add(jLabel50);
        jLabel50.setBounds(0, 370, 160, 23);

        RiwayatPersonal.setFocusTraversalPolicyProvider(true);
        RiwayatPersonal.setName("RiwayatPersonal"); // NOI18N
        RiwayatPersonal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RiwayatPersonalKeyPressed(evt);
            }
        });
        FormInput.add(RiwayatPersonal);
        RiwayatPersonal.setBounds(134, 510, 645, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        FisikKlinis.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        FisikKlinis.setColumns(20);
        FisikKlinis.setRows(5);
        FisikKlinis.setName("FisikKlinis"); // NOI18N
        FisikKlinis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                FisikKlinisKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(FisikKlinis);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(134, 280, 645, 63);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane2.setName("scrollPane2"); // NOI18N

        Biokimia.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Biokimia.setColumns(20);
        Biokimia.setRows(5);
        Biokimia.setName("Biokimia"); // NOI18N
        Biokimia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BiokimiaKeyPressed(evt);
            }
        });
        scrollPane2.setViewportView(Biokimia);

        FormInput.add(scrollPane2);
        scrollPane2.setBounds(134, 210, 645, 63);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        Monitoring.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Monitoring.setColumns(20);
        Monitoring.setRows(5);
        Monitoring.setName("Monitoring"); // NOI18N
        Monitoring.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MonitoringKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(Monitoring);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(134, 680, 645, 63);

        scrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane4.setName("scrollPane4"); // NOI18N

        IntervensiGizi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        IntervensiGizi.setColumns(20);
        IntervensiGizi.setRows(5);
        IntervensiGizi.setName("IntervensiGizi"); // NOI18N
        IntervensiGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IntervensiGiziKeyPressed(evt);
            }
        });
        scrollPane4.setViewportView(IntervensiGizi);

        FormInput.add(scrollPane4);
        scrollPane4.setBounds(134, 610, 645, 63);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane5.setName("scrollPane5"); // NOI18N

        DiagnosisGizi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        DiagnosisGizi.setColumns(20);
        DiagnosisGizi.setRows(5);
        DiagnosisGizi.setName("DiagnosisGizi"); // NOI18N
        DiagnosisGizi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosisGiziKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(DiagnosisGizi);

        FormInput.add(scrollPane5);
        scrollPane5.setBounds(134, 540, 645, 63);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{            
            Valid.pindah(evt,TCari,DiagnosaMasukRanap);
        }
}//GEN-LAST:event_TNoRwKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(BB.getText().trim().equals("")){
            Valid.textKosong(BB,"Berat Badan");
        }else if(TB.getText().trim().equals("")){
            Valid.textKosong(TB,"Tinggi Badan");
        }else if(IMT.getText().trim().equals("")){
            Valid.textKosong(IMT,"Indeks Masa Tubuh");
        }else if(LiLA.getText().trim().equals("")){
            Valid.textKosong(LiLA,"Lingkar Lengan Atas");
        }else if(TL.getText().trim().equals("")){
            Valid.textKosong(TL,"Tinggi Lutut");
        }else if(ULNA.getText().trim().equals("")){
            Valid.textKosong(ULNA,"ULNA");
        }else if(BBIdeal.getText().trim().equals("")){
            Valid.textKosong(BBIdeal,"Berat Badan Ideal");
        }else if(BBPerU.getText().trim().equals("")){
            Valid.textKosong(BBPerU,"BB/U");
        }else if(TBPerU.getText().trim().equals("")){
            Valid.textKosong(TBPerU,"TB/U");
        }else if(BBPerTB.getText().trim().equals("")){
            Valid.textKosong(BBPerTB,"BB/TB");
        }else if(LiLAPerU.getText().trim().equals("")){
            Valid.textKosong(LiLAPerU,"LilA/U");
        }else if(Biokimia.getText().trim().equals("")){
            Valid.textKosong(Biokimia,"Biokimia");
        }else if(FisikKlinis.getText().trim().equals("")){
            Valid.textKosong(FisikKlinis,"Fisik/Klinis");
        }else if(PolaMakan.getText().trim().equals("")){
            Valid.textKosong(PolaMakan,"Pola Makan");
        }else if(RiwayatPersonal.getText().trim().equals("")){
            Valid.textKosong(RiwayatPersonal,"Riwayat Personal");
        }else if(DiagnosisGizi.getText().trim().equals("")){
            Valid.textKosong(DiagnosisGizi,"Diagnosis Gizi");
        }else if(IntervensiGizi.getText().trim().equals("")){
            Valid.textKosong(IntervensiGizi,"Intervensi Gizi");
        }else if(Monitoring.getText().trim().equals("")){
            Valid.textKosong(Monitoring,"Monitoring & Evaluasi");
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Petugas");
        }else{
            alergi_telur="Tidak"; 
            alergi_susu_sapi="Tidak";
            alergi_kacang="Tidak";
            alergi_gluten="Tidak";
            alergi_udang="Tidak";
            alergi_ikan="Tidak";
            alergi_hazelnut="Tidak";
            if(TelurYa.isSelected()==true){
                alergi_telur="Ya";
            }
            if(SusuYa.isSelected()==true){
                alergi_susu_sapi="Ya";
            }
            if(KacangYa.isSelected()==true){
                alergi_kacang="Ya";
            }
            if(TelurYa.isSelected()==true){
                alergi_telur="Ya";
            }
            if(GlutenYa.isSelected()==true){
                alergi_gluten="Ya";
            }
            if(UdangYa.isSelected()==true){
                alergi_udang="Ya";
            }
            if(IkanYa.isSelected()==true){
                alergi_ikan="Ya";
            }
            if(HazelnutYa.isSelected()==true){
                alergi_hazelnut="Ya";
            }
            
            if(Sequel.menyimpantf("asuhan_gizi","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'','','','','','','','','','','','','','','','','','','',''","No.Rawat",28,new String[]{
                    TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+""),BB.getText(),TB.getText(),IMT.getText(),LiLA.getText(), 
                    TL.getText(),ULNA.getText(),BBIdeal.getText(),BBPerU.getText(),TBPerU.getText(),BBPerTB.getText(),LiLAPerU.getText(), 
                    Biokimia.getText(),FisikKlinis.getText(), alergi_telur, alergi_susu_sapi, alergi_kacang, alergi_gluten, alergi_udang, 
                    alergi_ikan, alergi_hazelnut, PolaMakan.getText(),RiwayatPersonal.getText(),DiagnosisGizi.getText(),IntervensiGizi.getText(),
                    Monitoring.getText(),KdPetugas.getText()
                })==true){
                    tabMode.addRow(new Object[]{
                        TNoRw.getText(),TNoRM.getText(),TPasien.getText(),Jk.getText().substring(0,1),TglLahir.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+""),
                        BB.getText(),TB.getText(),IMT.getText(),LiLA.getText(),TL.getText(),ULNA.getText(),BBIdeal.getText(),BBPerU.getText(),TBPerU.getText(),BBPerTB.getText(),
                        LiLAPerU.getText(),Biokimia.getText(),FisikKlinis.getText(),alergi_telur, alergi_susu_sapi, alergi_kacang, alergi_gluten, alergi_udang, 
                        alergi_ikan, alergi_hazelnut, PolaMakan.getText(),RiwayatPersonal.getText(),DiagnosisGizi.getText(),IntervensiGizi.getText(),Monitoring.getText(),
                        KdPetugas.getText(),NmPetugas.getText()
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
            Valid.pindah(evt,Monitoring,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        ChkInput.setSelected(true);
        isForm(); 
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
                if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
                    hapus();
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
            Valid.textKosong(TNoRw,"Pasien");
        }else if(BB.getText().trim().equals("")){
            Valid.textKosong(BB,"Berat Badan");
        }else if(TB.getText().trim().equals("")){
            Valid.textKosong(TB,"Tinggi Badan");
        }else if(IMT.getText().trim().equals("")){
            Valid.textKosong(IMT,"Indeks Masa Tubuh");
        }else if(LiLA.getText().trim().equals("")){
            Valid.textKosong(LiLA,"Lingkar Lengan Atas");
        }else if(TL.getText().trim().equals("")){
            Valid.textKosong(TL,"Tinggi Lutut");
        }else if(ULNA.getText().trim().equals("")){
            Valid.textKosong(ULNA,"ULNA");
        }else if(BBIdeal.getText().trim().equals("")){
            Valid.textKosong(BBIdeal,"Berat Badan Ideal");
        }else if(BBPerU.getText().trim().equals("")){
            Valid.textKosong(BBPerU,"BB/U");
        }else if(TBPerU.getText().trim().equals("")){
            Valid.textKosong(TBPerU,"TB/U");
        }else if(BBPerTB.getText().trim().equals("")){
            Valid.textKosong(BBPerTB,"BB/TB");
        }else if(LiLAPerU.getText().trim().equals("")){
            Valid.textKosong(LiLAPerU,"LilA/U");
        }else if(Biokimia.getText().trim().equals("")){
            Valid.textKosong(Biokimia,"Biokimia");
        }else if(FisikKlinis.getText().trim().equals("")){
            Valid.textKosong(FisikKlinis,"Fisik/Klinis");
        }else if(PolaMakan.getText().trim().equals("")){
            Valid.textKosong(PolaMakan,"Pola Makan");
        }else if(RiwayatPersonal.getText().trim().equals("")){
            Valid.textKosong(RiwayatPersonal,"Riwayat Personal");
        }else if(DiagnosisGizi.getText().trim().equals("")){
            Valid.textKosong(DiagnosisGizi,"Diagnosis Gizi");
        }else if(IntervensiGizi.getText().trim().equals("")){
            Valid.textKosong(IntervensiGizi,"Intervensi Gizi");
        }else if(Monitoring.getText().trim().equals("")){
            Valid.textKosong(Monitoring,"Monitoring & Evaluasi");
        }else if(NmPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Petugas");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdPetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
                        ganti();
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

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='33' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA ASUHAN GIZI PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Asuhan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB(Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TB(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>IMT(Kg/m²)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>LiLA(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TL(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ULNA(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB Ideal(Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TB/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB/TB(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>LiLA/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Biokimia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Fisik/Klinis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Telur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Susu Sapi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kacang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Gluten</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Udang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hazelnut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pola Makan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Riwayat Personal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Gizi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Intervensi Gizi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Monitoring & Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Petugas</b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='3630px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataAsuhanGiziPasien.html");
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
                                        append("<td valign='top' colspan='33' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA ASUHAN GIZI PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Asuhan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB(Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TB(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>IMT(Kg/m²)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>LiLA(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TL(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ULNA(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB Ideal(Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TB/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB/TB(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>LiLA/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Biokimia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Fisik/Klinis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Telur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Susu Sapi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kacang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Gluten</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Udang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hazelnut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pola Makan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Riwayat Personal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Gizi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Intervensi Gizi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Monitoring & Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Petugas</b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='3630px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataAsuhanGiziPasien.wps");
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
                                        append("<td valign='top' colspan='33' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA ASUHAN GIZI PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>J.K.</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Lahir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Asuhan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB(Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TB(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>IMT(Kg/m²)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>LiLA(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TL(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ULNA(Cm)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB Ideal(Kg)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TB/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>BB/TB(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>LiLA/U(SD)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Biokimia</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Fisik/Klinis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Telur</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Susu Sapi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kacang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Gluten</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Udang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ikan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hazelnut</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pola Makan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Riwayat Personal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosis Gizi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Intervensi Gizi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Monitoring & Evaluasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Petugas</b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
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
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='3630px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataAsuhanGiziPasien.xls");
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
                            "\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"J.K.\";\"Tgl.Lahir\";\"Tgl.Asuhan\";\"BB(Kg)\";\"TB(Cm)\";\"IMT(Kg/m²)\";\"LiLA(Cm)\";\"TL(Cm)\";\"ULNA(Cm)\";\"BB Ideal(Kg)\";\"BB/U(SD)\";\"TB/U(SD)\";\"BB/TB(SD)\";\"LiLA/U(SD)\";\"Biokimia\";\"Fisik/Klinis\";\"Telur\";\"Susu Sapi\";\"Kacang\";\"Gluten\";\"Udang\";\"Ikan\";\"Hazelnut\";\"Pola Makan\";\"Riwayat Personal\";\"Diagnosis Gizi\";\"Intervensi Gizi\";\"Monitoring & Evaluasi\";\"NIP\";\"Nama Petugas\"\n"
                        );
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\";\"").append(tbObat.getValueAt(i,14).toString()).append("\";\"").append(tbObat.getValueAt(i,15).toString()).append("\";\"").append(tbObat.getValueAt(i,16).toString()).append("\";\"").append(tbObat.getValueAt(i,17).toString()).append("\";\"").append(tbObat.getValueAt(i,18).toString()).append("\";\"").append(tbObat.getValueAt(i,19).toString()).append("\";\"").append(tbObat.getValueAt(i,20).toString()).append("\";\"").append(tbObat.getValueAt(i,21).toString()).append("\";\"").append(tbObat.getValueAt(i,22).toString()).append("\";\"").append(tbObat.getValueAt(i,23).toString()).append("\";\"").append(tbObat.getValueAt(i,24).toString()).append("\";\"").append(tbObat.getValueAt(i,25).toString()).append("\";\"").append(tbObat.getValueAt(i,26).toString()).append("\";\"").append(tbObat.getValueAt(i,27).toString()).append("\";\"").append(tbObat.getValueAt(i,28).toString()).append("\";\"").append(tbObat.getValueAt(i,29).toString()).append("\";\"").append(tbObat.getValueAt(i,30).toString()).append("\";\"").append(tbObat.getValueAt(i,31).toString()).append("\";\"").append(tbObat.getValueAt(i,32).toString()).append("\"\n");
                        }
                        f = new File("DataAsuhanGiziPasien.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":
                        Map<String, Object> param = new HashMap<>();
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            if(TCari.getText().equals("")){
                                Valid.MyReportqry("rptDataAsuhanGiziPasien.jasper","report","::[ Data Asuhan Gizi Pasien ]::",
                                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,asuhan_gizi.tanggal,"+
                                    "asuhan_gizi.antropometri_bb,asuhan_gizi.antropometri_tb,asuhan_gizi.antropometri_imt,asuhan_gizi.antropometri_lla,"+
                                    "asuhan_gizi.antropometri_tl,asuhan_gizi.antropometri_ulna,asuhan_gizi.antropometri_bbideal,asuhan_gizi.antropometri_bbperu,"+
                                    "asuhan_gizi.antropometri_tbperu,asuhan_gizi.antropometri_bbpertb,asuhan_gizi.antropometri_llaperu,asuhan_gizi.biokimia,"+
                                    "asuhan_gizi.fisik_klinis,asuhan_gizi.alergi_telur,asuhan_gizi.alergi_susu_sapi,asuhan_gizi.alergi_kacang,asuhan_gizi.alergi_gluten,"+
                                    "asuhan_gizi.alergi_udang,asuhan_gizi.alergi_ikan,asuhan_gizi.alergi_hazelnut,asuhan_gizi.pola_makan,asuhan_gizi.riwayat_personal,"+
                                    "asuhan_gizi.diagnosis,asuhan_gizi.intervensi_gizi,asuhan_gizi.monitoring_evaluasi,asuhan_gizi.nip,petugas.nama "+
                                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    "inner join asuhan_gizi on reg_periksa.no_rawat=asuhan_gizi.no_rawat "+
                                    "inner join petugas on asuhan_gizi.nip=petugas.nip where "+
                                    "asuhan_gizi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' order by asuhan_gizi.tanggal",param);
                            }else{
                                Valid.MyReportqry("rptDataAsuhanGiziPasien.jasper","report","::[ Data Asuhan Gizi Pasien ]::",
                                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,asuhan_gizi.tanggal,"+
                                    "asuhan_gizi.antropometri_bb,asuhan_gizi.antropometri_tb,asuhan_gizi.antropometri_imt,asuhan_gizi.antropometri_lla,"+
                                    "asuhan_gizi.antropometri_tl,asuhan_gizi.antropometri_ulna,asuhan_gizi.antropometri_bbideal,asuhan_gizi.antropometri_bbperu,"+
                                    "asuhan_gizi.antropometri_tbperu,asuhan_gizi.antropometri_bbpertb,asuhan_gizi.antropometri_llaperu,asuhan_gizi.biokimia,"+
                                    "asuhan_gizi.fisik_klinis,asuhan_gizi.alergi_telur,asuhan_gizi.alergi_susu_sapi,asuhan_gizi.alergi_kacang,asuhan_gizi.alergi_gluten,"+
                                    "asuhan_gizi.alergi_udang,asuhan_gizi.alergi_ikan,asuhan_gizi.alergi_hazelnut,asuhan_gizi.pola_makan,asuhan_gizi.riwayat_personal,"+
                                    "asuhan_gizi.diagnosis,asuhan_gizi.intervensi_gizi,asuhan_gizi.monitoring_evaluasi,asuhan_gizi.nip,petugas.nama "+
                                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                    "inner join asuhan_gizi on reg_periksa.no_rawat=asuhan_gizi.no_rawat "+
                                    "inner join petugas on asuhan_gizi.nip=petugas.nip where "+
                                    "asuhan_gizi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' and reg_periksa.no_rawat like '%"+TCari.getText().trim()+"%' or "+
                                    "asuhan_gizi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' and pasien.no_rkm_medis like '%"+TCari.getText().trim()+"%' or "+
                                    "asuhan_gizi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' and pasien.nm_pasien like '%"+TCari.getText().trim()+"%' or "+
                                    "asuhan_gizi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' and asuhan_gizi.nip like '%"+TCari.getText().trim()+"%' or "+
                                    "asuhan_gizi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' and asuhan_gizi.diagnosis like '%"+TCari.getText().trim()+"%' or "+
                                    "asuhan_gizi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+"' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+"' and petugas.nama like '%"+TCari.getText().trim()+"%' order by asuhan_gizi.tanggal",param);
                            }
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
                getData();
            } catch (java.lang.NullPointerException e) {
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
                    ChkInput.setSelected(true);
                    isForm(); 
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void KdPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPetugasKeyPressed
        
    }//GEN-LAST:event_KdPetugasKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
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
                    KdPetugas.requestFocus(); 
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
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        Valid.pindah(evt,Monitoring,BtnSimpan);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void MnAsuhanGiziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnAsuhanGiziActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();    
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("diagnosa",DiagnosaMasukRanap.getText());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),31).toString():finger)+"\n"+TglAsuhan.getSelectedItem());
            Valid.MyReportqry("rptCetakAsuhanGizi.jasper","report","::[ Laporan Asuhan Gizi Pasien ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,asuhan_gizi.tanggal,"+
                        "asuhan_gizi.antropometri_bb,asuhan_gizi.antropometri_tb,asuhan_gizi.antropometri_imt,asuhan_gizi.antropometri_lla,"+
                        "asuhan_gizi.antropometri_tl,asuhan_gizi.antropometri_ulna,asuhan_gizi.antropometri_bbideal,asuhan_gizi.antropometri_bbperu,"+
                        "asuhan_gizi.antropometri_tbperu,asuhan_gizi.antropometri_bbpertb,asuhan_gizi.antropometri_llaperu,asuhan_gizi.biokimia,"+
                        "asuhan_gizi.fisik_klinis,asuhan_gizi.alergi_telur,asuhan_gizi.alergi_susu_sapi,asuhan_gizi.alergi_kacang,asuhan_gizi.alergi_gluten,"+
                        "asuhan_gizi.alergi_udang,asuhan_gizi.alergi_ikan,asuhan_gizi.alergi_hazelnut,asuhan_gizi.pola_makan,asuhan_gizi.riwayat_personal,"+
                        "asuhan_gizi.diagnosis,asuhan_gizi.intervensi_gizi,asuhan_gizi.monitoring_evaluasi,asuhan_gizi.nip,petugas.nama,reg_periksa.umurdaftar,"+
                        "reg_periksa.sttsumur,penjab.png_jawab from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join asuhan_gizi on reg_periksa.no_rawat=asuhan_gizi.no_rawat inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                        "inner join petugas on asuhan_gizi.nip=petugas.nip where asuhan_gizi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnAsuhanGiziActionPerformed

    private void MnAsuhanGiziESignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnAsuhanGiziESignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
                WindowPhrase.setAlwaysOnTop(true);
                WindowPhrase.setLocationRelativeTo(internalFrame1);
                WindowPhrase.setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh petugas yang bersangkutan..!!");
            }
        }
    }//GEN-LAST:event_MnAsuhanGiziESignActionPerformed

    private void MnAsuhanGiziSertisignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnAsuhanGiziSertisignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("diagnosa",DiagnosaMasukRanap.getText());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#1A");
                if(Valid.MyReportqryPDF2("rptCetakAsuhanGiziTTE.jasper","report","::[ Laporan Asuhan Gizi Pasien ]::",
                            "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,asuhan_gizi.tanggal,"+
                            "asuhan_gizi.antropometri_bb,asuhan_gizi.antropometri_tb,asuhan_gizi.antropometri_imt,asuhan_gizi.antropometri_lla,"+
                            "asuhan_gizi.antropometri_tl,asuhan_gizi.antropometri_ulna,asuhan_gizi.antropometri_bbideal,asuhan_gizi.antropometri_bbperu,"+
                            "asuhan_gizi.antropometri_tbperu,asuhan_gizi.antropometri_bbpertb,asuhan_gizi.antropometri_llaperu,asuhan_gizi.biokimia,"+
                            "asuhan_gizi.fisik_klinis,asuhan_gizi.alergi_telur,asuhan_gizi.alergi_susu_sapi,asuhan_gizi.alergi_kacang,asuhan_gizi.alergi_gluten,"+
                            "asuhan_gizi.alergi_udang,asuhan_gizi.alergi_ikan,asuhan_gizi.alergi_hazelnut,asuhan_gizi.pola_makan,asuhan_gizi.riwayat_personal,"+
                            "asuhan_gizi.diagnosis,asuhan_gizi.intervensi_gizi,asuhan_gizi.monitoring_evaluasi,asuhan_gizi.nip,petugas.nama,reg_periksa.umurdaftar,"+
                            "reg_periksa.sttsumur,penjab.png_jawab from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                            "inner join asuhan_gizi on reg_periksa.no_rawat=asuhan_gizi.no_rawat inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                            "inner join petugas on asuhan_gizi.nip=petugas.nip where asuhan_gizi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                    File f = new File("./report/rptCetakAsuhanGiziTTE.pdf");
                    try {
                        HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                        post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                        post.addHeader("Accept","application/json");
                        MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                            .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                            .addTextBody("signer",Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?", akses.getkode()))
                            .addTextBody("keyword","#1A")
                            .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+TglAsuhan.getSelectedItem())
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
    }//GEN-LAST:event_MnAsuhanGiziSertisignActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMDataAsuhanGizi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMDataAsuhanGizi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("RMDataAsuhanGizi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "RMDataAsuhanGizi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("RMDataAsuhanGizi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
                param.put("diagnosa",DiagnosaMasukRanap.getText());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("finger","#");
                if(Valid.MyReportqryPDF2("rptCetakAsuhanGiziTTE.jasper","report","::[ Laporan Asuhan Gizi Pasien ]::",
                            "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,asuhan_gizi.tanggal,"+
                            "asuhan_gizi.antropometri_bb,asuhan_gizi.antropometri_tb,asuhan_gizi.antropometri_imt,asuhan_gizi.antropometri_lla,"+
                            "asuhan_gizi.antropometri_tl,asuhan_gizi.antropometri_ulna,asuhan_gizi.antropometri_bbideal,asuhan_gizi.antropometri_bbperu,"+
                            "asuhan_gizi.antropometri_tbperu,asuhan_gizi.antropometri_bbpertb,asuhan_gizi.antropometri_llaperu,asuhan_gizi.biokimia,"+
                            "asuhan_gizi.fisik_klinis,asuhan_gizi.alergi_telur,asuhan_gizi.alergi_susu_sapi,asuhan_gizi.alergi_kacang,asuhan_gizi.alergi_gluten,"+
                            "asuhan_gizi.alergi_udang,asuhan_gizi.alergi_ikan,asuhan_gizi.alergi_hazelnut,asuhan_gizi.pola_makan,asuhan_gizi.riwayat_personal,"+
                            "asuhan_gizi.diagnosis,asuhan_gizi.intervensi_gizi,asuhan_gizi.monitoring_evaluasi,asuhan_gizi.nip,petugas.nama,reg_periksa.umurdaftar,"+
                            "reg_periksa.sttsumur,penjab.png_jawab from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                            "inner join asuhan_gizi on reg_periksa.no_rawat=asuhan_gizi.no_rawat inner join penjab on reg_periksa.kd_pj=penjab.kd_pj "+
                            "inner join petugas on asuhan_gizi.nip=petugas.nip where asuhan_gizi.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                    File f = new File("./report/rptCetakAsuhanGiziTTE.pdf");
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
                                 "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),31).toString()+" Tanggal "+TglAsuhan.getSelectedItem())+"," +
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
                                try (FileOutputStream fos = new FileOutputStream(new File("RMDataAsuhanGizi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                    byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                    fos.write(fileBytes);
                                    WindowPhrase.dispose();
                                    JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                    Desktop.getDesktop().browse(new File("RMDataAsuhanGizi"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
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
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void BBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BBKeyPressed
        Valid.pindah(evt,TglAsuhan,TB);
    }//GEN-LAST:event_BBKeyPressed

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
        Valid.pindah(evt,TCari,BB);
    }//GEN-LAST:event_TglAsuhanKeyPressed

    private void TBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TBKeyPressed
        Valid.pindah(evt,BB,IMT);
    }//GEN-LAST:event_TBKeyPressed

    private void IMTKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IMTKeyPressed
        Valid.pindah(evt,TB,LiLA);
    }//GEN-LAST:event_IMTKeyPressed

    private void LiLAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LiLAKeyPressed
        Valid.pindah(evt,IMT,TL);
    }//GEN-LAST:event_LiLAKeyPressed

    private void TLKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TLKeyPressed
        Valid.pindah(evt,LiLA,ULNA);
    }//GEN-LAST:event_TLKeyPressed

    private void ULNAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ULNAKeyPressed
        Valid.pindah(evt,TL,BBIdeal);
    }//GEN-LAST:event_ULNAKeyPressed

    private void BBIdealKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BBIdealKeyPressed
        Valid.pindah(evt,ULNA,BBPerU);
    }//GEN-LAST:event_BBIdealKeyPressed

    private void BBPerUKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BBPerUKeyPressed
        Valid.pindah(evt,BBIdeal,TBPerU);
    }//GEN-LAST:event_BBPerUKeyPressed

    private void BBPerTBKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BBPerTBKeyPressed
        Valid.pindah(evt,TBPerU,LiLAPerU);
    }//GEN-LAST:event_BBPerTBKeyPressed

    private void LiLAPerUKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LiLAPerUKeyPressed
        Valid.pindah(evt,BBPerTB,Biokimia);
    }//GEN-LAST:event_LiLAPerUKeyPressed

    private void TBPerUKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TBPerUKeyPressed
        Valid.pindah(evt,BBPerU,BBPerTB);
    }//GEN-LAST:event_TBPerUKeyPressed

    private void PolaMakanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PolaMakanKeyPressed
        Valid.pindah(evt,FisikKlinis,RiwayatPersonal);
    }//GEN-LAST:event_PolaMakanKeyPressed

    private void RiwayatPersonalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RiwayatPersonalKeyPressed
        Valid.pindah(evt,PolaMakan,DiagnosisGizi);
    }//GEN-LAST:event_RiwayatPersonalKeyPressed

    private void FisikKlinisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_FisikKlinisKeyPressed
        Valid.pindah2(evt,Biokimia,PolaMakan);
    }//GEN-LAST:event_FisikKlinisKeyPressed

    private void BiokimiaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BiokimiaKeyPressed
        Valid.pindah2(evt,LiLAPerU,FisikKlinis);
    }//GEN-LAST:event_BiokimiaKeyPressed

    private void MonitoringKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MonitoringKeyPressed
        Valid.pindah2(evt,IntervensiGizi,BtnDokter);
    }//GEN-LAST:event_MonitoringKeyPressed

    private void IntervensiGiziKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IntervensiGiziKeyPressed
        Valid.pindah2(evt,DiagnosisGizi,Monitoring);
    }//GEN-LAST:event_IntervensiGiziKeyPressed

    private void DiagnosisGiziKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosisGiziKeyPressed
        Valid.pindah2(evt,RiwayatPersonal,IntervensiGizi);
    }//GEN-LAST:event_DiagnosisGiziKeyPressed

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
            RMDataAsuhanGizi dialog = new RMDataAsuhanGizi(new javax.swing.JFrame(), true);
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
    private widget.TextBox BB;
    private widget.TextBox BBIdeal;
    private widget.TextBox BBPerTB;
    private widget.TextBox BBPerU;
    private widget.TextArea Biokimia;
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
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox DiagnosaMasukRanap;
    private widget.TextArea DiagnosisGizi;
    private widget.TextArea FisikKlinis;
    private widget.PanelBiasa FormInput;
    private widget.RadioButton GlutenTidak;
    private widget.RadioButton GlutenYa;
    private widget.RadioButton HazelnutTidak;
    private widget.RadioButton HazelnutYa;
    private widget.TextBox IMT;
    private widget.RadioButton IkanTidak;
    private widget.RadioButton IkanYa;
    private widget.TextArea IntervensiGizi;
    private widget.TextBox Jk;
    private widget.RadioButton KacangTidak;
    private widget.RadioButton KacangYa;
    private widget.TextBox KdPetugas;
    private widget.Label LCount;
    private widget.TextBox LiLA;
    private widget.TextBox LiLAPerU;
    private widget.MenuItem MnAsuhanGizi;
    private widget.MenuItem MnAsuhanGiziESign;
    private widget.MenuItem MnAsuhanGiziSertisign;
    private widget.TextArea Monitoring;
    private widget.TextBox NmPetugas;
    private javax.swing.JPanel PanelInput;
    private widget.PasswordBox Phrase;
    private widget.TextBox PolaMakan;
    private widget.TextBox RiwayatPersonal;
    private widget.ScrollPane Scroll;
    private widget.RadioButton SusuTidak;
    private widget.RadioButton SusuYa;
    private widget.TextBox StatusGizi;
    private widget.TextBox TB;
    private widget.TextBox TBPerU;
    private widget.TextBox TCari;
    private widget.TextBox TL;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.RadioButton TelurTidak;
    private widget.RadioButton TelurYa;
    private widget.Tanggal TglAsuhan;
    private widget.TextBox TglLahir;
    private widget.TextBox ULNA;
    private widget.TextBox URLSertisign;
    private widget.RadioButton UdangTidak;
    private widget.RadioButton UdangYa;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel29;
    private widget.Label jLabel30;
    private widget.Label jLabel31;
    private widget.Label jLabel32;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel56;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel40;
    private widget.Label jLabel41;
    private widget.Label jLabel42;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel47;
    private widget.Label jLabel48;
    private widget.Label jLabel49;
    private widget.Label jLabel5;
    private widget.Label jLabel50;
    private widget.Label jLabel51;
    private widget.Label jLabel52;
    private widget.Label jLabel53;
    private widget.Label jLabel54;
    private widget.Label jLabel55;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private widget.PopupMenu jPopupMenu1;
    private widget.Label label11;
    private widget.Label label14;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane4;
    private widget.ScrollPane scrollPane5;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            /*"No.Rawat","No.RM","Nama Pasien","J.K.","Tgl.Lahir","Tgl.Asuhan","BB(Kg)","TB(Cm)","IMT(Kg/m²)","LiLA(Cm)","TL(Cm)",
            "ULNA(Cm)","BB Ideal(Kg)","BB/U(SD)","TB/U(SD)","BB/TB(SD)","LiLA/U(SD)","Biokimia","Fisik/Klinis","Telur","Susu Sapi",
            "Kacang","Gluten","Udang","Ikan","Hazelnut","Pola Makan","Riwayat Personal","Diagnosis Gizi","Intervensi Gizi",
            "Monitoring & Evaluasi","NIP","Nama Petugas"*/
            if(TCari.getText().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,asuhan_gizi.tanggal,"+
                        "asuhan_gizi.antropometri_bb,asuhan_gizi.antropometri_tb,asuhan_gizi.antropometri_imt,asuhan_gizi.antropometri_lla,"+
                        "asuhan_gizi.antropometri_tl,asuhan_gizi.antropometri_ulna,asuhan_gizi.antropometri_bbideal,asuhan_gizi.antropometri_bbperu,"+
                        "asuhan_gizi.antropometri_tbperu,asuhan_gizi.antropometri_bbpertb,asuhan_gizi.antropometri_llaperu,asuhan_gizi.biokimia,"+
                        "asuhan_gizi.fisik_klinis,asuhan_gizi.alergi_telur,asuhan_gizi.alergi_susu_sapi,asuhan_gizi.alergi_kacang,asuhan_gizi.alergi_gluten,"+
                        "asuhan_gizi.alergi_udang,asuhan_gizi.alergi_ikan,asuhan_gizi.alergi_hazelnut,asuhan_gizi.pola_makan,asuhan_gizi.riwayat_personal,"+
                        "asuhan_gizi.diagnosis,asuhan_gizi.intervensi_gizi,asuhan_gizi.monitoring_evaluasi,asuhan_gizi.nip,petugas.nama "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join asuhan_gizi on reg_periksa.no_rawat=asuhan_gizi.no_rawat "+
                        "inner join petugas on asuhan_gizi.nip=petugas.nip where "+
                        "asuhan_gizi.tanggal between ? and ? order by asuhan_gizi.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,asuhan_gizi.tanggal,"+
                        "asuhan_gizi.antropometri_bb,asuhan_gizi.antropometri_tb,asuhan_gizi.antropometri_imt,asuhan_gizi.antropometri_lla,"+
                        "asuhan_gizi.antropometri_tl,asuhan_gizi.antropometri_ulna,asuhan_gizi.antropometri_bbideal,asuhan_gizi.antropometri_bbperu,"+
                        "asuhan_gizi.antropometri_tbperu,asuhan_gizi.antropometri_bbpertb,asuhan_gizi.antropometri_llaperu,asuhan_gizi.biokimia,"+
                        "asuhan_gizi.fisik_klinis,asuhan_gizi.alergi_telur,asuhan_gizi.alergi_susu_sapi,asuhan_gizi.alergi_kacang,asuhan_gizi.alergi_gluten,"+
                        "asuhan_gizi.alergi_udang,asuhan_gizi.alergi_ikan,asuhan_gizi.alergi_hazelnut,asuhan_gizi.pola_makan,asuhan_gizi.riwayat_personal,"+
                        "asuhan_gizi.diagnosis,asuhan_gizi.intervensi_gizi,asuhan_gizi.monitoring_evaluasi,asuhan_gizi.nip,petugas.nama "+
                        "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "inner join asuhan_gizi on reg_periksa.no_rawat=asuhan_gizi.no_rawat "+
                        "inner join petugas on asuhan_gizi.nip=petugas.nip where "+
                        "asuhan_gizi.tanggal between ? and ? and reg_periksa.no_rawat like ? or "+
                        "asuhan_gizi.tanggal between ? and ? and pasien.no_rkm_medis like ? or "+
                        "asuhan_gizi.tanggal between ? and ? and pasien.nm_pasien like ? or "+
                        "asuhan_gizi.tanggal between ? and ? and asuhan_gizi.nip like ? or "+
                        "asuhan_gizi.tanggal between ? and ? and asuhan_gizi.diagnosis like ? or "+
                        "asuhan_gizi.tanggal between ? and ? and petugas.nama like ? order by asuhan_gizi.tanggal");
            }
                
            try {
                if(TCari.getText().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(5,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(8,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(11,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(12,"%"+TCari.getText()+"%");
                    ps.setString(13,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(14,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(15,"%"+TCari.getText()+"%");
                    ps.setString(16,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(17,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(18,"%"+TCari.getText()+"%");
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("jk"),rs.getDate("tgl_lahir"),
                        rs.getString("tanggal"),rs.getString("antropometri_bb"),rs.getString("antropometri_tb"),rs.getString("antropometri_imt"),
                        rs.getString("antropometri_lla"),rs.getString("antropometri_tl"),rs.getString("antropometri_ulna"),rs.getString("antropometri_bbideal"),
                        rs.getString("antropometri_bbperu"),rs.getString("antropometri_tbperu"),rs.getString("antropometri_bbpertb"),rs.getString("antropometri_llaperu"),
                        rs.getString("biokimia"),rs.getString("fisik_klinis"),rs.getString("alergi_telur"),rs.getString("alergi_susu_sapi"),
                        rs.getString("alergi_kacang"),rs.getString("alergi_gluten"),rs.getString("alergi_udang"),rs.getString("alergi_ikan"),
                        rs.getString("alergi_hazelnut"),rs.getString("pola_makan"),rs.getString("riwayat_personal"),rs.getString("diagnosis"),
                        rs.getString("intervensi_gizi"),rs.getString("monitoring_evaluasi"),rs.getString("nip"),rs.getString("nama")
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
        BB.setText("");
        TB.setText("");
        IMT.setText("");
        LiLA.setText("");
        TL.setText("");
        ULNA.setText("");
        BBIdeal.setText("");
        BBPerU.setText("");
        TBPerU.setText("");
        BBPerTB.setText("");
        LiLAPerU.setText("");
        StatusGizi.setText("");
        Biokimia.setText("");
        FisikKlinis.setText("");
        RiwayatPersonal.setText("");
        PolaMakan.setText("");
        DiagnosisGizi.setText("");
        IntervensiGizi.setText("");
        Monitoring.setText("");
        TelurTidak.setSelected(true);
        SusuTidak.setSelected(true);
        KacangTidak.setSelected(true);
        GlutenTidak.setSelected(true);
        UdangTidak.setSelected(true);
        IkanTidak.setSelected(true);
        HazelnutTidak.setSelected(true);
        BB.requestFocus();
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());  
            isRawat();
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());  
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());    
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());    
            BB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());    
            TB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());  
            IMT.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());     
            LiLA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());     
            TL.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());   
            ULNA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());   
            BBIdeal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());  
            BBPerU.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());  
            TBPerU.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());  
            BBPerTB.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());  
            LiLAPerU.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());     
            isStatusGizi();
            Biokimia.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());         
            FisikKlinis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());          
            if(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().equals("Ya")){
                TelurYa.setSelected(true);
            }else{
                TelurTidak.setSelected(true);
            }
            if(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString().equals("Ya")){
                SusuYa.setSelected(true);
            }else{
                SusuTidak.setSelected(true);
            }
            if(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString().equals("Ya")){
                KacangYa.setSelected(true);
            }else{
                KacangTidak.setSelected(true);
            }
            if(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString().equals("Ya")){
                GlutenYa.setSelected(true);
            }else{
                GlutenTidak.setSelected(true);
            }
            if(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString().equals("Ya")){
                UdangYa.setSelected(true);
            }else{
                UdangTidak.setSelected(true);
            }
            if(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString().equals("Ya")){
                IkanYa.setSelected(true);
            }else{
                IkanTidak.setSelected(true);
            }
            if(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString().equals("Ya")){
                HazelnutYa.setSelected(true);
            }else{
                HazelnutTidak.setSelected(true);
            }  
            PolaMakan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            RiwayatPersonal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            DiagnosisGizi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString()); 
            IntervensiGizi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString()); 
            Monitoring.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            Valid.SetTgl(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.jk as jkpasien,pasien.tgl_lahir,reg_periksa.tgl_registrasi,"+
                    "reg_periksa.umurdaftar,reg_periksa.sttsumur from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    umur=rs.getInt("umurdaftar");
                    sttsumur=rs.getString("sttsumur");
                    jk=rs.getString("jkpasien");
                    if(sttsumur.equals("Th")){
                        umurbulan=umur*12;
                    }else if(sttsumur.equals("Bl")){
                        umurbulan=umur;
                    }else{
                        umurbulan=0;
                    }
                    if(umurbulan<24){
                        jLabel30.setText("PB/U :");
                        jLabel32.setText("BB/PB :");
                    }else{
                        jLabel30.setText("TB/U :");
                        jLabel32.setText("BB/TB :");
                    }
                    DiagnosaMasukRanap.setText(Sequel.cariIsi("select kamar_inap.diagnosa_awal from kamar_inap where kamar_inap.no_rawat='"+TNoRw.getText()+"' order by kamar_inap.tgl_masuk asc,kamar_inap.jam_masuk asc limit 1"));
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
        isRawat();
        DTPCari2.setDate(tgl2);              
        ChkInput.setSelected(true);
        isForm();
        runBackground(() ->tampil());
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,this.getHeight()-122));
            scrollInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            scrollInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getasuhan_gizi());
        BtnHapus.setEnabled(akses.getasuhan_gizi());
        BtnEdit.setEnabled(akses.getasuhan_gizi());
        BtnPrint.setEnabled(akses.getasuhan_gizi());   
        if(akses.getjml2()>=1){
            KdPetugas.setEditable(false);
            BtnDokter.setEnabled(false);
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
    
    private void isBMI(){
        beratbadan=Valid.SetAngka(BB.getText());
        tinggibadan=Valid.SetAngka(TB.getText());
        if((beratbadan>0)&&(tinggibadan>0)){
            IMT.setText(""+(Math.round(beratbadan/((tinggibadan/100)*(tinggibadan/100))*10)/10.0));
        }else{
            IMT.setText("");
        }
        if((umurbulan<=60)&&(!jk.equals(""))){
            if(standar==null){
                try {
                    myObj=new FileReader("./cache/standarantropometrianak.iyem");
                    standar=mapper.readTree(myObj);
                    myObj.close();
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
            }
            if(standar!=null){
                if(beratbadan>0){
                    BBPerU.setText(zscore(standar.path("BBU"+jk).path(umurbulan),beratbadan,true));
                }else{
                    BBPerU.setText("");
                }
                if(tinggibadan>0){
                    if(umurbulan<24){
                        TBPerU.setText(zscore(standar.path("PBU"+jk).path(umurbulan),tinggibadan,false));
                        baku=standar.path("BBPB"+jk).path((int)Math.round((tinggibadan-45)*2));
                    }else{
                        TBPerU.setText(zscore(standar.path("TBU"+jk).path(umurbulan-24),tinggibadan,false));
                        baku=standar.path("BBTB"+jk).path((int)Math.round((tinggibadan-65)*2));
                    }
                    if(baku.isMissingNode()==false){
                        BBIdeal.setText(""+(Math.round(baku.path("M").asDouble()*10)/10.0));
                    }else{
                        BBIdeal.setText("");
                    }
                    if(beratbadan>0){
                        BBPerTB.setText(zscore(baku,beratbadan,true));
                    }else{
                        BBPerTB.setText("");
                    }
                }else{
                    TBPerU.setText("");
                    BBPerTB.setText("");
                    BBIdeal.setText("");
                }
            }
        }else if(umurbulan>=216){
            if(tinggibadan>0){
                if((jk.equals("L")&&(tinggibadan<160))||(jk.equals("P")&&(tinggibadan<150))){
                    BBIdeal.setText(""+(Math.round((tinggibadan-100)*10)/10.0));
                }else{
                    BBIdeal.setText(""+(Math.round((tinggibadan-100)*9)/10.0));
                }
            }else{
                BBIdeal.setText("");
            }
        }
        isStatusGizi();
    }

    private String zscore(JsonNode data,double ukuran,boolean dibatasi){
        if(data.isMissingNode()){
            return "";
        }
        bakul=data.path("L").asDouble();
        bakum=data.path("M").asDouble();
        bakus=data.path("S").asDouble();
        nilai=(Math.pow(ukuran/bakum,bakul)-1)/(bakus*bakul);
        if(dibatasi==true){
            if(nilai>3){
                sd3=bakum*Math.pow(1+(bakul*bakus*3),1/bakul);
                nilai=3+((ukuran-sd3)/(sd3-(bakum*Math.pow(1+(bakul*bakus*2),1/bakul))));
            }else if(nilai<-3){
                sd3=bakum*Math.pow(1-(bakul*bakus*3),1/bakul);
                nilai=-3+((ukuran-sd3)/((bakum*Math.pow(1-(bakul*bakus*2),1/bakul))-sd3));
            }
        }
        return ""+(Math.round(nilai*100)/100.0);
    }

    private void isStatusGizi(){
        statusgizi="";
        if(umurbulan<=60){
            try {
                nilai=Double.parseDouble(BBPerU.getText());
                if(nilai<-3){
                    statusgizi="BB/U : Berat Badan Sangat Kurang";
                }else if(nilai<-2){
                    statusgizi="BB/U : Berat Badan Kurang";
                }else if(nilai<=1){
                    statusgizi="BB/U : Berat Badan Normal";
                }else{
                    statusgizi="BB/U : Risiko Berat Badan Lebih";
                }
            } catch (Exception e) {
            }
            try {
                nilai=Double.parseDouble(TBPerU.getText());
                if(nilai<-3){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel30.getText()+" Sangat Pendek";
                }else if(nilai<-2){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel30.getText()+" Pendek";
                }else if(nilai<=3){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel30.getText()+" Normal";
                }else{
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel30.getText()+" Tinggi";
                }
            } catch (Exception e) {
            }
            try {
                nilai=Double.parseDouble(BBPerTB.getText());
                if(nilai<-3){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel32.getText()+" Gizi Buruk";
                }else if(nilai<-2){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel32.getText()+" Gizi Kurang";
                }else if(nilai<=1){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel32.getText()+" Gizi Baik";
                }else if(nilai<=2){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel32.getText()+" Berisiko Gizi Lebih";
                }else if(nilai<=3){
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel32.getText()+" Gizi Lebih";
                }else{
                    statusgizi=statusgizi+(statusgizi.equals("")?"":", ")+jLabel32.getText()+" Obesitas";
                }
            } catch (Exception e) {
            }
        }else if(umurbulan>=216){
            try {
                nilai=Double.parseDouble(IMT.getText());
                if(nilai<17){
                    statusgizi="IMT : Sangat Kurus";
                }else if(nilai<18.5){
                    statusgizi="IMT : Kurus";
                }else if(nilai<=25){
                    statusgizi="IMT : Normal";
                }else if(nilai<=27){
                    statusgizi="IMT : Gemuk";
                }else{
                    statusgizi="IMT : Obesitas";
                }
            } catch (Exception e) {
            }
        }
        StatusGizi.setText(statusgizi);
    }

    private void ganti() {
        alergi_telur="Tidak"; 
        alergi_susu_sapi="Tidak";
        alergi_kacang="Tidak";
        alergi_gluten="Tidak";
        alergi_udang="Tidak";
        alergi_ikan="Tidak";
        alergi_hazelnut="Tidak";
        if(TelurYa.isSelected()==true){
            alergi_telur="Ya";
        }
        if(SusuYa.isSelected()==true){
            alergi_susu_sapi="Ya";
        }
        if(KacangYa.isSelected()==true){
            alergi_kacang="Ya";
        }
        if(TelurYa.isSelected()==true){
            alergi_telur="Ya";
        }
        if(GlutenYa.isSelected()==true){
            alergi_gluten="Ya";
        }
        if(UdangYa.isSelected()==true){
            alergi_udang="Ya";
        }
        if(IkanYa.isSelected()==true){
            alergi_ikan="Ya";
        }
        if(HazelnutYa.isSelected()==true){
            alergi_hazelnut="Ya";
        }

        if(Sequel.mengedittf("asuhan_gizi","no_rawat=? and tanggal=?","no_rawat=?,tanggal=?,antropometri_bb=?,antropometri_tb=?,antropometri_imt=?,antropometri_lla=?,antropometri_tl=?,antropometri_ulna=?,antropometri_bbideal=?,antropometri_bbperu=?,antropometri_tbperu=?,antropometri_bbpertb=?,antropometri_llaperu=?,biokimia=?,fisik_klinis=?,alergi_telur=?,alergi_susu_sapi=?,alergi_kacang=?,alergi_gluten=?,alergi_udang=?,alergi_ikan=?,alergi_hazelnut=?,pola_makan=?,riwayat_personal=?,diagnosis=?,intervensi_gizi=?,monitoring_evaluasi=?,nip=?",30,new String[]{
                TNoRw.getText(),Valid.SetTgl(TglAsuhan.getSelectedItem()+""),BB.getText(),TB.getText(),IMT.getText(),LiLA.getText(), 
                TL.getText(),ULNA.getText(),BBIdeal.getText(),BBPerU.getText(),TBPerU.getText(),BBPerTB.getText(),LiLAPerU.getText(), 
                Biokimia.getText(),FisikKlinis.getText(), alergi_telur, alergi_susu_sapi, alergi_kacang, alergi_gluten, alergi_udang, 
                alergi_ikan, alergi_hazelnut, PolaMakan.getText(),RiwayatPersonal.getText(),DiagnosisGizi.getText(),IntervensiGizi.getText(),
                Monitoring.getText(),KdPetugas.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
            })==true){
                tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
                tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
                tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
                tbObat.setValueAt(Jk.getText().substring(0,1),tbObat.getSelectedRow(),3);
                tbObat.setValueAt(TglLahir.getText(),tbObat.getSelectedRow(),4);
                tbObat.setValueAt(Valid.SetTgl(TglAsuhan.getSelectedItem()+""),tbObat.getSelectedRow(),5);
                tbObat.setValueAt(BB.getText(),tbObat.getSelectedRow(),6);
                tbObat.setValueAt(TB.getText(),tbObat.getSelectedRow(),7);
                tbObat.setValueAt(IMT.getText(),tbObat.getSelectedRow(),8);
                tbObat.setValueAt(LiLA.getText(),tbObat.getSelectedRow(),9);
                tbObat.setValueAt(TL.getText(),tbObat.getSelectedRow(),10);
                tbObat.setValueAt(ULNA.getText(),tbObat.getSelectedRow(),11);
                tbObat.setValueAt(BBIdeal.getText(),tbObat.getSelectedRow(),12);
                tbObat.setValueAt(BBPerU.getText(),tbObat.getSelectedRow(),13);
                tbObat.setValueAt(TBPerU.getText(),tbObat.getSelectedRow(),14);
                tbObat.setValueAt(BBPerTB.getText(),tbObat.getSelectedRow(),15);
                tbObat.setValueAt(LiLAPerU.getText(),tbObat.getSelectedRow(),16);
                tbObat.setValueAt(Biokimia.getText(),tbObat.getSelectedRow(),17);
                tbObat.setValueAt(FisikKlinis.getText(),tbObat.getSelectedRow(),18);
                tbObat.setValueAt(alergi_telur,tbObat.getSelectedRow(),19);
                tbObat.setValueAt(alergi_susu_sapi,tbObat.getSelectedRow(),20);
                tbObat.setValueAt(alergi_kacang,tbObat.getSelectedRow(),21);
                tbObat.setValueAt(alergi_gluten,tbObat.getSelectedRow(),22);
                tbObat.setValueAt(alergi_udang,tbObat.getSelectedRow(),23);
                tbObat.setValueAt(alergi_ikan,tbObat.getSelectedRow(),24);
                tbObat.setValueAt(alergi_hazelnut,tbObat.getSelectedRow(),25);
                tbObat.setValueAt(PolaMakan.getText(),tbObat.getSelectedRow(),26);
                tbObat.setValueAt(RiwayatPersonal.getText(),tbObat.getSelectedRow(),27);
                tbObat.setValueAt(DiagnosisGizi.getText(),tbObat.getSelectedRow(),28);
                tbObat.setValueAt(IntervensiGizi.getText(),tbObat.getSelectedRow(),29);
                tbObat.setValueAt(Monitoring.getText(),tbObat.getSelectedRow(),30);
                tbObat.setValueAt(KdPetugas.getText(),tbObat.getSelectedRow(),31);
                tbObat.setValueAt(NmPetugas.getText(),tbObat.getSelectedRow(),32);
                emptTeks();
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from asuhan_gizi where no_rawat=? and tanggal=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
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
