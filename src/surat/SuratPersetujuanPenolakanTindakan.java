/*
 * By Mas Khanza
 */


package surat;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.WindowConstants;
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
 * @author windiartohugroho
 */
public final class SuratPersetujuanPenolakanTindakan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private StringBuilder htmlContent;
    private String pilihan="";
    private DlgCariDokter dokter;
    private DlgCariPetugas petugas;
    private MasterCariTemplatePersetujuanPenolakanTindakan template;
    private String finger="",finger2="",lokasifile="",lokasifile2="",json="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private String TANGGALMUNDUR="yes",jamFoto1="",jamFoto2="";
    private DlgCariDokter dokterPemberi;
    private DlgCariPetugas petugasPemberi;
    private boolean muatData=false;
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public SuratPersetujuanPenolakanTindakan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Pernyataan","No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Tanggal","Diagnosa","Ya/Tidak","Tindakan Kedokteran","Ya/Tidak",
            "Indikasi Tindakan","Ya/Tidak","Tata Cara","Ya/Tidak","Tujuan","Ya/Tidak","Risiko","Ya/Tidak","Komplikasi","Ya/Tidak","Prognosis","Ya/Tidak",
            "Alternatif & Resikonya","Ya/Tidak","Lain-lain","Ya/Tidak","Biaya","Ya/Tidak","Kode Dokter","Nama Dokter","Nip","Saksi II Perawat",
            "Penerima Informasi","Alasan Jika Diwakilkan","J.K. P.I","Tgl.Lahir P.I.","Umur P.I.","Alamat Penerima Informasi", "No.H.P. P.I",
            "Hubungan Dengan Pasien","Pernyataan","Saksi I Keluarga","Pemberi Informasi","Jenis Pemberi Informasi"
        }){
          @Override 
              public boolean isCellEditable(int rowIndex, int colIndex){
                  return false;
              }              
              Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Boolean.class, java.lang.Object.class, 
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Boolean.class, java.lang.Object.class, 
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Boolean.class, java.lang.Object.class, 
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Boolean.class, java.lang.Object.class, 
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Boolean.class, java.lang.Object.class, 
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 45; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(95);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(25);
            }else if(i==6){
                column.setPreferredWidth(125);
            }else if(i==7){
                column.setPreferredWidth(200);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(200);
            }else if(i==10){
                column.setPreferredWidth(50);
            }else if(i==11){
                column.setPreferredWidth(200);
            }else if(i==12){
                column.setPreferredWidth(50);
            }else if(i==13){
                column.setPreferredWidth(200);
            }else if(i==14){
                column.setPreferredWidth(50);
            }else if(i==15){
                column.setPreferredWidth(200);
            }else if(i==16){
                column.setPreferredWidth(50);
            }else if(i==17){
                column.setPreferredWidth(200);
            }else if(i==18){
                column.setPreferredWidth(50);
            }else if(i==19){
                column.setPreferredWidth(200);
            }else if(i==20){
                column.setPreferredWidth(50);
            }else if(i==21){
                column.setPreferredWidth(200);
            }else if(i==22){
                column.setPreferredWidth(50);
            }else if(i==23){
                column.setPreferredWidth(200);
            }else if(i==24){
                column.setPreferredWidth(50);
            }else if(i==25){
                column.setPreferredWidth(200);
            }else if(i==26){
                column.setPreferredWidth(50);
            }else if(i==27){
                column.setPreferredWidth(90);
            }else if(i==28){
                column.setPreferredWidth(50);
            }else if(i==29){
                column.setPreferredWidth(90);
            }else if(i==30){
                column.setPreferredWidth(150);
            }else if(i==31){
                column.setPreferredWidth(90);
            }else if(i==32){
                column.setPreferredWidth(150);
            }else if(i==33){
                column.setPreferredWidth(150);
            }else if(i==34){
                column.setPreferredWidth(150);
            }else if(i==35){
                column.setPreferredWidth(45);
            }else if(i==36){
                column.setPreferredWidth(70);
            }else if(i==37){
                column.setPreferredWidth(55);
            }else if(i==38){
                column.setPreferredWidth(150);
            }else if(i==39){
                column.setPreferredWidth(100);
            }else if(i==40){
                column.setPreferredWidth(130);
            }else if(i==41){
                column.setPreferredWidth(100);
            }else if(i==42){
                column.setPreferredWidth(150);
            }else if(i==43){
                column.setPreferredWidth(150);
            }else if(i==44){
                column.setPreferredWidth(100);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        NoPenyataan.setDocument(new batasInput((byte)20).getKata(NoPenyataan));
        Diagnosa.setDocument(new batasInput((int)200).getKata(Diagnosa));
        TindakanKedokteran.setDocument(new batasInput((int)200).getKata(TindakanKedokteran));
        IndikasiTindakan.setDocument(new batasInput((int)200).getKata(IndikasiTindakan));
        TataCara.setDocument(new batasInput((int)400).getKata(TataCara));
        Tujuan.setDocument(new batasInput((int)200).getKata(Tujuan));
        Risiko.setDocument(new batasInput((int)200).getKata(Risiko));
        Komplikasi.setDocument(new batasInput((int)200).getKata(Komplikasi));
        Prognosis.setDocument(new batasInput((int)200).getKata(Prognosis));
        AlternatifResiko.setDocument(new batasInput((int)200).getKata(AlternatifResiko));
        LainLain.setDocument(new batasInput((int)200).getKata(LainLain));
        Biaya.setDocument(new batasInput((byte)12).getOnlyAngka(Biaya));
        AlasanDiwakilkan.setDocument(new batasInput((int)40).getKata(AlasanDiwakilkan));
        PenerimaInformasi.setDocument(new batasInput((int)50).getKata(PenerimaInformasi));
        AlamatPenerima.setDocument(new batasInput((int)100).getKata(AlamatPenerima));
        NoHPPenerima.setDocument(new batasInput((int)40).getKata(NoHPPenerima));
        UmurPenerima.setDocument(new batasInput((byte)3).getOnlyAngka(UmurPenerima));
        SaksiKeluarga.setDocument(new batasInput((int)50).getKata(SaksiKeluarga));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        
        ChkAccor.setSelected(false);
        isPhoto();
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML2.setEditable(true);
        LoadHTML2.setEditorKit(kit);
        LoadHTML3.setEditable(true);
        LoadHTML3.setEditorKit(kit);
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
        LoadHTML2.setDocument(kit.createDefaultDocument());
        LoadHTML3.setDocument(kit.createDefaultDocument());
        jam();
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

        jPopupMenu1 = new widget.PopupMenu();
        MnSuratESign = new widget.MenuItem();
        MnSuratSertisign = new widget.MenuItem();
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
        jSeparator14 = new javax.swing.JSeparator();
        scrollPane7 = new widget.ScrollPane();
        Diagnosa = new javax.swing.JTextArea();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        label14 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        label11 = new widget.Label();
        jLabel11 = new widget.Label();
        jLabel36 = new widget.Label();
        HubunganDenganPasien = new widget.ComboBox();
        TglPernyataan = new widget.Tanggal();
        Jam = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        ChkKejadian = new widget.CekBox();
        jLabel9 = new widget.Label();
        NoPenyataan = new widget.TextBox();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel99 = new widget.Label();
        jLabel82 = new widget.Label();
        jLabel83 = new widget.Label();
        scrollPane8 = new widget.ScrollPane();
        TindakanKedokteran = new javax.swing.JTextArea();
        jLabel84 = new widget.Label();
        jLabel85 = new widget.Label();
        scrollPane9 = new widget.ScrollPane();
        IndikasiTindakan = new javax.swing.JTextArea();
        scrollPane10 = new widget.ScrollPane();
        TataCara = new javax.swing.JTextArea();
        jLabel86 = new widget.Label();
        scrollPane11 = new widget.ScrollPane();
        Risiko = new javax.swing.JTextArea();
        scrollPane12 = new widget.ScrollPane();
        Tujuan = new javax.swing.JTextArea();
        jLabel87 = new widget.Label();
        jLabel88 = new widget.Label();
        jLabel89 = new widget.Label();
        scrollPane13 = new widget.ScrollPane();
        Komplikasi = new javax.swing.JTextArea();
        scrollPane14 = new widget.ScrollPane();
        Prognosis = new javax.swing.JTextArea();
        jLabel90 = new widget.Label();
        jLabel91 = new widget.Label();
        scrollPane15 = new widget.ScrollPane();
        AlternatifResiko = new javax.swing.JTextArea();
        scrollPane16 = new widget.ScrollPane();
        LainLain = new javax.swing.JTextArea();
        jLabel12 = new widget.Label();
        Biaya = new widget.TextBox();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel100 = new widget.Label();
        jLabel13 = new widget.Label();
        AlasanDiwakilkan = new widget.TextBox();
        PenerimaInformasi = new widget.TextBox();
        jLabel37 = new widget.Label();
        AlamatPenerima = new widget.TextBox();
        jLabel38 = new widget.Label();
        jLabel39 = new widget.Label();
        TglLahirPenerima = new widget.Tanggal();
        jLabel40 = new widget.Label();
        UmurPenerima = new widget.TextBox();
        jLabel14 = new widget.Label();
        JKPenerima = new widget.ComboBox();
        jLabel41 = new widget.Label();
        NoHPPenerima = new widget.TextBox();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel101 = new widget.Label();
        label15 = new widget.Label();
        KdPerawat = new widget.TextBox();
        NmPerawat = new widget.TextBox();
        BtnPerawat = new widget.Button();
        jLabel42 = new widget.Label();
        SaksiKeluarga = new widget.TextBox();
        BtnTemplate = new widget.Button();
        labelPemberi = new widget.Label();
        JenisPemberi = new widget.ComboBox();
        NmPemberi = new widget.TextBox();
        BtnPemberi = new widget.Button();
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
        FormPhoto = new widget.PanelBiasa();
        FormPass3 = new widget.PanelBiasa();
        btnAmbil = new widget.Button();
        BtnRefreshPhoto1 = new widget.Button();
        BtnPrint1 = new widget.Button();
        TabData = new widget.TabPane();
        Scroll5 = new widget.ScrollPane();
        LoadHTML2 = new widget.editorpane();
        Scroll6 = new widget.ScrollPane();
        LoadHTML3 = new widget.editorpane();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnSuratESign.setBackground(new java.awt.Color(255, 255, 254));
        MnSuratESign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSuratESign.setForeground(new java.awt.Color(50, 50, 50));
        MnSuratESign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnSuratESign.setText("Surat Persetujuan Penolakan Tindakan PDF E-Sign");
        MnSuratESign.setName("MnSuratESign"); // NOI18N
        MnSuratESign.setPreferredSize(new java.awt.Dimension(315, 26));
        MnSuratESign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratESignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnSuratESign);

        MnSuratSertisign.setBackground(new java.awt.Color(255, 255, 254));
        MnSuratSertisign.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSuratSertisign.setForeground(new java.awt.Color(50, 50, 50));
        MnSuratSertisign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnSuratSertisign.setText("Surat Persetujuan Penolakan Tindakan PDF Sertisign");
        MnSuratSertisign.setName("MnSuratSertisign"); // NOI18N
        MnSuratSertisign.setPreferredSize(new java.awt.Dimension(330, 26));
        MnSuratSertisign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratSertisignActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnSuratSertisign);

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Pernyataan Persetujuan/Penolakan Tindakan Kedokteran ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(870, 633));
        FormInput.setLayout(null);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 861, 880, 0);

        scrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane7.setName("scrollPane7"); // NOI18N

        Diagnosa.setColumns(20);
        Diagnosa.setRows(5);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        scrollPane7.setViewportView(Diagnosa);

        FormInput.add(scrollPane7);
        scrollPane7.setBounds(44, 110, 400, 43);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(84, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(319, 10, 250, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(217, 10, 100, 23);

        label14.setText("Dokter :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 40, 80, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdDokter);
        KdDokter.setBounds(84, 40, 70, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(156, 40, 120, 23);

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
        BtnDokter.setBounds(278, 40, 28, 23);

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
        jLabel10.setBounds(0, 10, 80, 23);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(312, 40, 57, 23);

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(740, 10, 30, 23);

        jLabel36.setText("Alasan Jika Diwakilkan :");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(0, 520, 175, 23);

        HubunganDenganPasien.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Diri Sendiri", "Suami", "Istri", "Orang Tua", "Anak", "Saudara Kandung", "Teman", "Lain-lain" }));
        HubunganDenganPasien.setName("HubunganDenganPasien"); // NOI18N
        HubunganDenganPasien.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                HubunganDenganPasienItemStateChanged(evt);
            }
        });
        HubunganDenganPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HubunganDenganPasienKeyPressed(evt);
            }
        });
        FormInput.add(HubunganDenganPasien);
        HubunganDenganPasien.setBounds(179, 490, 140, 23);

        TglPernyataan.setForeground(new java.awt.Color(50, 70, 50));
        TglPernyataan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "11-02-2026" }));
        TglPernyataan.setDisplayFormat("dd-MM-yyyy");
        TglPernyataan.setName("TglPernyataan"); // NOI18N
        TglPernyataan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPernyataanKeyPressed(evt);
            }
        });
        FormInput.add(TglPernyataan);
        TglPernyataan.setBounds(371, 40, 90, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeyPressed(evt);
            }
        });
        FormInput.add(Jam);
        Jam.setBounds(464, 40, 62, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit"); // NOI18N
        Menit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitKeyPressed(evt);
            }
        });
        FormInput.add(Menit);
        Menit.setBounds(528, 40, 62, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik"); // NOI18N
        Detik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikKeyPressed(evt);
            }
        });
        FormInput.add(Detik);
        Detik.setBounds(592, 40, 62, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian"); // NOI18N
        FormInput.add(ChkKejadian);
        ChkKejadian.setBounds(656, 40, 23, 23);

        jLabel9.setText("No.Pernyataan :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(683, 40, 90, 23);

        NoPenyataan.setHighlighter(null);
        NoPenyataan.setName("NoPenyataan"); // NOI18N
        NoPenyataan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoPenyataanKeyPressed(evt);
            }
        });
        FormInput.add(NoPenyataan);
        NoPenyataan.setBounds(777, 40, 105, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 70, 880, 1);

        jLabel99.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel99.setText("A. JENIS INFORMASI");
        jLabel99.setName("jLabel99"); // NOI18N
        FormInput.add(jLabel99);
        jLabel99.setBounds(10, 70, 180, 23);

        jLabel82.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel82.setText("Diagnosa :");
        jLabel82.setName("jLabel82"); // NOI18N
        FormInput.add(jLabel82);
        jLabel82.setBounds(44, 90, 150, 23);

        jLabel83.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel83.setText("Tindakan Kedokteran :");
        jLabel83.setName("jLabel83"); // NOI18N
        FormInput.add(jLabel83);
        jLabel83.setBounds(454, 90, 150, 23);

        scrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane8.setName("scrollPane8"); // NOI18N

        TindakanKedokteran.setColumns(20);
        TindakanKedokteran.setRows(5);
        TindakanKedokteran.setName("TindakanKedokteran"); // NOI18N
        TindakanKedokteran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TindakanKedokteranKeyPressed(evt);
            }
        });
        scrollPane8.setViewportView(TindakanKedokteran);

        FormInput.add(scrollPane8);
        scrollPane8.setBounds(454, 110, 400, 43);

        jLabel84.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel84.setText("Tata Cara :");
        jLabel84.setName("jLabel84"); // NOI18N
        FormInput.add(jLabel84);
        jLabel84.setBounds(454, 160, 150, 23);

        jLabel85.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel85.setText("Indikasi Tindakan :");
        jLabel85.setName("jLabel85"); // NOI18N
        FormInput.add(jLabel85);
        jLabel85.setBounds(44, 160, 150, 23);

        scrollPane9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane9.setName("scrollPane9"); // NOI18N

        IndikasiTindakan.setColumns(20);
        IndikasiTindakan.setRows(5);
        IndikasiTindakan.setName("IndikasiTindakan"); // NOI18N
        IndikasiTindakan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IndikasiTindakanKeyPressed(evt);
            }
        });
        scrollPane9.setViewportView(IndikasiTindakan);

        FormInput.add(scrollPane9);
        scrollPane9.setBounds(44, 180, 400, 43);

        scrollPane10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane10.setName("scrollPane10"); // NOI18N

        TataCara.setColumns(20);
        TataCara.setRows(5);
        TataCara.setName("TataCara"); // NOI18N
        TataCara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TataCaraKeyPressed(evt);
            }
        });
        scrollPane10.setViewportView(TataCara);

        FormInput.add(scrollPane10);
        scrollPane10.setBounds(454, 180, 400, 43);

        jLabel86.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel86.setText("Risiko :");
        jLabel86.setName("jLabel86"); // NOI18N
        FormInput.add(jLabel86);
        jLabel86.setBounds(454, 230, 150, 23);

        scrollPane11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane11.setName("scrollPane11"); // NOI18N

        Risiko.setColumns(20);
        Risiko.setRows(5);
        Risiko.setName("Risiko"); // NOI18N
        Risiko.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RisikoKeyPressed(evt);
            }
        });
        scrollPane11.setViewportView(Risiko);

        FormInput.add(scrollPane11);
        scrollPane11.setBounds(454, 250, 400, 43);

        scrollPane12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane12.setName("scrollPane12"); // NOI18N

        Tujuan.setColumns(20);
        Tujuan.setRows(5);
        Tujuan.setName("Tujuan"); // NOI18N
        Tujuan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TujuanKeyPressed(evt);
            }
        });
        scrollPane12.setViewportView(Tujuan);

        FormInput.add(scrollPane12);
        scrollPane12.setBounds(44, 250, 400, 43);

        jLabel87.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel87.setText("Tujuan :");
        jLabel87.setName("jLabel87"); // NOI18N
        FormInput.add(jLabel87);
        jLabel87.setBounds(44, 230, 150, 23);

        jLabel88.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel88.setText("Prognosis :");
        jLabel88.setName("jLabel88"); // NOI18N
        FormInput.add(jLabel88);
        jLabel88.setBounds(454, 300, 150, 23);

        jLabel89.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel89.setText("Komplikasi :");
        jLabel89.setName("jLabel89"); // NOI18N
        FormInput.add(jLabel89);
        jLabel89.setBounds(44, 300, 150, 23);

        scrollPane13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane13.setName("scrollPane13"); // NOI18N

        Komplikasi.setColumns(20);
        Komplikasi.setRows(5);
        Komplikasi.setName("Komplikasi"); // NOI18N
        Komplikasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KomplikasiKeyPressed(evt);
            }
        });
        scrollPane13.setViewportView(Komplikasi);

        FormInput.add(scrollPane13);
        scrollPane13.setBounds(44, 320, 400, 43);

        scrollPane14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane14.setName("scrollPane14"); // NOI18N

        Prognosis.setColumns(20);
        Prognosis.setRows(5);
        Prognosis.setName("Prognosis"); // NOI18N
        Prognosis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PrognosisKeyPressed(evt);
            }
        });
        scrollPane14.setViewportView(Prognosis);

        FormInput.add(scrollPane14);
        scrollPane14.setBounds(454, 320, 400, 43);

        jLabel90.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel90.setText("Lain-lain :");
        jLabel90.setName("jLabel90"); // NOI18N
        FormInput.add(jLabel90);
        jLabel90.setBounds(454, 370, 150, 23);

        jLabel91.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel91.setText("Alternatif & Resikonya :");
        jLabel91.setName("jLabel91"); // NOI18N
        FormInput.add(jLabel91);
        jLabel91.setBounds(44, 370, 150, 23);

        scrollPane15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane15.setName("scrollPane15"); // NOI18N

        AlternatifResiko.setColumns(20);
        AlternatifResiko.setRows(5);
        AlternatifResiko.setName("AlternatifResiko"); // NOI18N
        AlternatifResiko.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlternatifResikoKeyPressed(evt);
            }
        });
        scrollPane15.setViewportView(AlternatifResiko);

        FormInput.add(scrollPane15);
        scrollPane15.setBounds(44, 390, 400, 43);

        scrollPane16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane16.setName("scrollPane16"); // NOI18N

        LainLain.setColumns(20);
        LainLain.setRows(5);
        LainLain.setName("LainLain"); // NOI18N
        LainLain.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LainLainKeyPressed(evt);
            }
        });
        scrollPane16.setViewportView(LainLain);

        FormInput.add(scrollPane16);
        scrollPane16.setBounds(454, 390, 400, 43);

        jLabel12.setText("Biaya :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 440, 77, 23);

        Biaya.setHighlighter(null);
        Biaya.setName("Biaya"); // NOI18N
        Biaya.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BiayaKeyPressed(evt);
            }
        });
        FormInput.add(Biaya);
        Biaya.setBounds(81, 440, 140, 23);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 470, 880, 1);

        jLabel100.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel100.setText("B. PENERIMA INFORMASI");
        jLabel100.setName("jLabel100"); // NOI18N
        FormInput.add(jLabel100);
        jLabel100.setBounds(10, 470, 180, 23);

        jLabel13.setText("Hubungan Dengan Pasien :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(0, 490, 175, 23);

        AlasanDiwakilkan.setHighlighter(null);
        AlasanDiwakilkan.setName("AlasanDiwakilkan"); // NOI18N
        AlasanDiwakilkan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlasanDiwakilkanKeyPressed(evt);
            }
        });
        FormInput.add(AlasanDiwakilkan);
        AlasanDiwakilkan.setBounds(179, 520, 280, 23);

        PenerimaInformasi.setHighlighter(null);
        PenerimaInformasi.setName("PenerimaInformasi"); // NOI18N
        PenerimaInformasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenerimaInformasiKeyPressed(evt);
            }
        });
        FormInput.add(PenerimaInformasi);
        PenerimaInformasi.setBounds(179, 550, 280, 23);

        jLabel37.setText("Penerima Informasi :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(0, 550, 175, 23);

        AlamatPenerima.setHighlighter(null);
        AlamatPenerima.setName("AlamatPenerima"); // NOI18N
        AlamatPenerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlamatPenerimaKeyPressed(evt);
            }
        });
        FormInput.add(AlamatPenerima);
        AlamatPenerima.setBounds(554, 490, 300, 23);

        jLabel38.setText("Tgl.Lahir :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(460, 520, 90, 23);

        jLabel39.setText("Alamat :");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(460, 490, 90, 23);

        TglLahirPenerima.setForeground(new java.awt.Color(50, 70, 50));
        TglLahirPenerima.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "11-02-2026" }));
        TglLahirPenerima.setDisplayFormat("dd-MM-yyyy");
        TglLahirPenerima.setName("TglLahirPenerima"); // NOI18N
        TglLahirPenerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglLahirPenerimaKeyPressed(evt);
            }
        });
        FormInput.add(TglLahirPenerima);
        TglLahirPenerima.setBounds(554, 520, 90, 23);

        jLabel40.setText("Umur (Tahun) :");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(670, 550, 100, 23);

        UmurPenerima.setHighlighter(null);
        UmurPenerima.setName("UmurPenerima"); // NOI18N
        UmurPenerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UmurPenerimaKeyPressed(evt);
            }
        });
        FormInput.add(UmurPenerima);
        UmurPenerima.setBounds(774, 550, 80, 23);

        jLabel14.setText("J.K. :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(460, 550, 90, 23);

        JKPenerima.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "LAKI-LAKI", "PEREMPUAN" }));
        JKPenerima.setName("JKPenerima"); // NOI18N
        JKPenerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JKPenerimaKeyPressed(evt);
            }
        });
        FormInput.add(JKPenerima);
        JKPenerima.setBounds(554, 550, 115, 23);

        jLabel41.setText("No.HP :");
        jLabel41.setName("jLabel41"); // NOI18N
        FormInput.add(jLabel41);
        jLabel41.setBounds(650, 520, 50, 23);

        NoHPPenerima.setHighlighter(null);
        NoHPPenerima.setName("NoHPPenerima"); // NOI18N
        NoHPPenerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoHPPenerimaKeyPressed(evt);
            }
        });
        FormInput.add(NoHPPenerima);
        NoHPPenerima.setBounds(704, 520, 150, 23);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 580, 880, 1);

        jLabel101.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel101.setText("C. SAKSI-SAKSI");
        jLabel101.setName("jLabel101"); // NOI18N
        FormInput.add(jLabel101);
        jLabel101.setBounds(10, 580, 180, 23);

        label15.setText("Saksi II Perawat :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(0, 600, 130, 23);

        KdPerawat.setEditable(false);
        KdPerawat.setName("KdPerawat"); // NOI18N
        KdPerawat.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPerawat);
        KdPerawat.setBounds(134, 600, 100, 23);

        NmPerawat.setEditable(false);
        NmPerawat.setName("NmPerawat"); // NOI18N
        NmPerawat.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPerawat);
        NmPerawat.setBounds(236, 600, 193, 23);

        BtnPerawat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPerawat.setMnemonic('2');
        BtnPerawat.setToolTipText("Alt+2");
        BtnPerawat.setName("BtnPerawat"); // NOI18N
        BtnPerawat.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPerawat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPerawatActionPerformed(evt);
            }
        });
        BtnPerawat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPerawatKeyPressed(evt);
            }
        });
        FormInput.add(BtnPerawat);
        BtnPerawat.setBounds(431, 600, 28, 23);

        jLabel42.setText("Saksi I Keluarga :");
        jLabel42.setName("jLabel42"); // NOI18N
        FormInput.add(jLabel42);
        jLabel42.setBounds(460, 600, 110, 23);

        SaksiKeluarga.setHighlighter(null);
        SaksiKeluarga.setName("SaksiKeluarga"); // NOI18N
        SaksiKeluarga.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SaksiKeluargaKeyPressed(evt);
            }
        });
        FormInput.add(SaksiKeluarga);
        SaksiKeluarga.setBounds(574, 600, 280, 23);

        BtnTemplate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnTemplate.setMnemonic('2');
        BtnTemplate.setToolTipText("Alt+2");
        BtnTemplate.setName("BtnTemplate"); // NOI18N
        BtnTemplate.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnTemplate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTemplateActionPerformed(evt);
            }
        });
        FormInput.add(BtnTemplate);
        BtnTemplate.setBounds(224, 440, 28, 23);

        labelPemberi.setText("Pemberi Informasi :");
        labelPemberi.setName("labelPemberi"); // NOI18N
        FormInput.add(labelPemberi);
        labelPemberi.setBounds(300, 440, 120, 23);

        JenisPemberi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Dokter", "Perawat" }));
        JenisPemberi.setName("JenisPemberi"); // NOI18N
        JenisPemberi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                JenisPemberiItemStateChanged(evt);
            }
        });
        JenisPemberi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisPemberiKeyPressed(evt);
            }
        });
        FormInput.add(JenisPemberi);
        JenisPemberi.setBounds(424, 440, 80, 23);

        NmPemberi.setEditable(false);
        NmPemberi.setName("NmPemberi"); // NOI18N
        NmPemberi.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPemberi);
        NmPemberi.setBounds(508, 440, 316, 23);

        BtnPemberi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPemberi.setToolTipText("Pilih pemberi informasi");
        BtnPemberi.setName("BtnPemberi"); // NOI18N
        BtnPemberi.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPemberi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPemberiActionPerformed(evt);
            }
        });
        BtnPemberi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPemberiKeyPressed(evt);
            }
        });
        FormInput.add(BtnPemberi);
        BtnPemberi.setBounds(826, 440, 28, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Pernyataan", internalFrame2);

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

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "11-02-2026" }));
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
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "11-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(205, 23));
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
        PanelAccor.setPreferredSize(new java.awt.Dimension(430, 43));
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

        FormPhoto.setBackground(new java.awt.Color(255, 255, 255));
        FormPhoto.setBorder(null);
        FormPhoto.setName("FormPhoto"); // NOI18N
        FormPhoto.setPreferredSize(new java.awt.Dimension(115, 73));
        FormPhoto.setLayout(new java.awt.BorderLayout());

        FormPass3.setBackground(new java.awt.Color(255, 255, 255));
        FormPass3.setBorder(null);
        FormPass3.setName("FormPass3"); // NOI18N
        FormPass3.setPreferredSize(new java.awt.Dimension(115, 40));

        btnAmbil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        btnAmbil.setMnemonic('U');
        btnAmbil.setText("Ambil");
        btnAmbil.setToolTipText("Alt+U");
        btnAmbil.setName("btnAmbil"); // NOI18N
        btnAmbil.setPreferredSize(new java.awt.Dimension(100, 30));
        btnAmbil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAmbilActionPerformed(evt);
            }
        });
        FormPass3.add(btnAmbil);

        BtnRefreshPhoto1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/refresh.png"))); // NOI18N
        BtnRefreshPhoto1.setMnemonic('U');
        BtnRefreshPhoto1.setText("Refresh");
        BtnRefreshPhoto1.setToolTipText("Alt+U");
        BtnRefreshPhoto1.setName("BtnRefreshPhoto1"); // NOI18N
        BtnRefreshPhoto1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnRefreshPhoto1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRefreshPhoto1ActionPerformed(evt);
            }
        });
        FormPass3.add(BtnRefreshPhoto1);

        BtnPrint1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item (copy).png"))); // NOI18N
        BtnPrint1.setMnemonic('T');
        BtnPrint1.setText("Surat");
        BtnPrint1.setToolTipText("Alt+T");
        BtnPrint1.setName("BtnPrint1"); // NOI18N
        BtnPrint1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrint1ActionPerformed(evt);
            }
        });
        FormPass3.add(BtnPrint1);

        FormPhoto.add(FormPass3, java.awt.BorderLayout.PAGE_END);

        TabData.setBackground(new java.awt.Color(254, 255, 254));
        TabData.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabData.setName("TabData"); // NOI18N
        TabData.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabDataMouseClicked(evt);
            }
        });

        Scroll5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);
        Scroll5.setPreferredSize(new java.awt.Dimension(200, 200));

        LoadHTML2.setBorder(null);
        LoadHTML2.setName("LoadHTML2"); // NOI18N
        Scroll5.setViewportView(LoadHTML2);

        TabData.addTab("Bukti Pembuat Pernyataan", Scroll5);

        Scroll6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll6.setName("Scroll6"); // NOI18N
        Scroll6.setOpaque(true);
        Scroll6.setPreferredSize(new java.awt.Dimension(200, 200));

        LoadHTML3.setBorder(null);
        LoadHTML3.setName("LoadHTML3"); // NOI18N
        Scroll6.setViewportView(LoadHTML3);

        TabData.addTab("Bukti Saksi I Keluarga", Scroll6);

        FormPhoto.add(TabData, java.awt.BorderLayout.CENTER);

        PanelAccor.add(FormPhoto, java.awt.BorderLayout.CENTER);

        internalFrame3.add(PanelAccor, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Data Pernyataan", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else if(Diagnosa.getText().trim().equals("")){
            Valid.textKosong(Diagnosa,"Diagnosa");
        }else if(TindakanKedokteran.getText().trim().equals("")){
            Valid.textKosong(TindakanKedokteran,"Tindakan");
        }else if(PenerimaInformasi.getText().trim().equals("")){
            Valid.textKosong(PenerimaInformasi,"Penerima Informasi");
        }else if(NmPemberi.getText().trim().equals("")){
            Valid.textKosong(BtnPemberi,"Pemberi Informasi");
        }else if(NmPerawat.getText().trim().equals("")){
            Valid.textKosong(NmPerawat,"Saksi II Perawat");
        }else if(SaksiKeluarga.getText().trim().equals("")){
            Valid.textKosong(SaksiKeluarga,"Saksi I Keluarga");
        }else if(Biaya.getText().trim().equals("")){
            Valid.textKosong(Biaya,"Biaya");
        }else{
            if(Sequel.menyimpantf("persetujuan_penolakan_tindakan","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Pernyataan",39,new String[]{
                    NoPenyataan.getText(),TNoRw.getText(),Valid.SetTgl(TglPernyataan.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),Diagnosa.getText(),"false",TindakanKedokteran.getText(),"false",
                    IndikasiTindakan.getText(),"false",TataCara.getText(),"false",Tujuan.getText(),"false",Risiko.getText(),"false",Komplikasi.getText(),"false",Prognosis.getText(), 
                    "false",AlternatifResiko.getText(),"false",Biaya.getText(),"false",LainLain.getText(),"false",KdDokter.getText(),KdPerawat.getText(),PenerimaInformasi.getText(),
                    AlasanDiwakilkan.getText(),JKPenerima.getSelectedItem().toString().substring(0,1),Valid.SetTgl(TglLahirPenerima.getSelectedItem()+""),UmurPenerima.getText(),
                    AlamatPenerima.getText(),NoHPPenerima.getText(),HubunganDenganPasien.getSelectedItem().toString(),"Belum Dikonfirmasi",SaksiKeluarga.getText(),NmPemberi.getText(),JenisPemberi.getSelectedItem().toString()
                })==true){
                runBackground(() ->tampil());
                emptTeks();
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,SaksiKeluarga,BtnBatal);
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
                if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString())){
                    hapus();
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh dokter yang bersangkutan..!!");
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
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else if(Diagnosa.getText().trim().equals("")){
            Valid.textKosong(Diagnosa,"Diagnosa");
        }else if(TindakanKedokteran.getText().trim().equals("")){
            Valid.textKosong(TindakanKedokteran,"Tindakan");
        }else if(PenerimaInformasi.getText().trim().equals("")){
            Valid.textKosong(PenerimaInformasi,"Penerima Informasi");
        }else if(NmPemberi.getText().trim().equals("")){
            Valid.textKosong(BtnPemberi,"Pemberi Informasi");
        }else if(NmPerawat.getText().trim().equals("")){
            Valid.textKosong(NmPerawat,"Saksi II Perawat");
        }else if(SaksiKeluarga.getText().trim().equals("")){
            Valid.textKosong(SaksiKeluarga,"Saksi I Keluarga");
        }else if(Biaya.getText().trim().equals("")){
            Valid.textKosong(Biaya,"Biaya");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh dokter yang bersangkutan..!!");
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
                        ".isi td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                        ".isi2 td{font: 11px tahoma;height:12px;background: #ffffff;color:#323232;}"+                    
                        ".isi3 td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                        ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
                );
                bg.close();

                File f;            
                BufferedWriter bw; 
                
                if(TCari.getText().trim().equals("")){
                    ps=koneksi.prepareStatement(
                            "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,"+
                            "persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                            "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,"+
                            "persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                            "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,"+
                            "persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,"+
                            "persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,persetujuan_penolakan_tindakan.alamat_penerima_informasi,"+
                            "persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,"+
                        "persetujuan_penolakan_tindakan.pemberi_informasi,persetujuan_penolakan_tindakan.jenis_pemberi_informasi "+
                            "from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat "+
                            "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                            "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter "+
                            "inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip where "+
                            "persetujuan_penolakan_tindakan.tanggal between ? and ? order by persetujuan_penolakan_tindakan.tanggal");
                }else{
                    ps=koneksi.prepareStatement(
                            "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,"+
                            "persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                            "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,"+
                            "persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                            "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,"+
                            "persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,"+
                            "persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,persetujuan_penolakan_tindakan.alamat_penerima_informasi,"+
                            "persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,"+
                        "persetujuan_penolakan_tindakan.pemberi_informasi,persetujuan_penolakan_tindakan.jenis_pemberi_informasi "+
                            "from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat "+
                            "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                            "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter "+
                            "inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip where "+
                            "persetujuan_penolakan_tindakan.tanggal between ? and ? and (persetujuan_penolakan_tindakan.no_pernyataan like ? or reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                            "petugas.nip like ? or petugas.nama like ? or persetujuan_penolakan_tindakan.kd_dokter like ? or dokter.nm_dokter like ?) order by persetujuan_penolakan_tindakan.tanggal");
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
                        ps.setString(9,"%"+TCari.getText()+"%");
                        ps.setString(10,"%"+TCari.getText()+"%");
                    } 
                    rs=ps.executeQuery();
                    pilihan = (String)JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                    if(pilihan==null){
                        pilihan="";
                    }
                    switch (pilihan) {
                        case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.Pernyataan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.Rawat</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.RM</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nama Pasien</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tgl.Lahir</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>J.K.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tanggal</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Diagnosa</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tindakan Kedokteran</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Indikasi Tindakan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tata Cara</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tujuan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Risiko</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Komplikasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Prognosis</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alternatif & Resikonya</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Lain-lain</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Biaya</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Kode Dokter</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nama Dokter</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nip</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Saksi II Perawat</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Penerima Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alasan Jika Diwakilkan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>J.K. P.I</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tgl.Lahir P.I.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Umur P.I.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alamat Penerima Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.H.P. P.I</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Hubungan Dengan Pasien</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Pernyataan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Saksi I Keluarga</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Pemberi Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Jenis Pemberi Informasi</td>").
                                    append("</tr>");
                                while(rs.next()){
                                    htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(rs.getString("no_pernyataan")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_rawat")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_rkm_medis")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nm_pasien")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("tgl_lahir")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jk")).append("</td>").
                                            append("<td valign='top'>").append(tglJam(rs.getString("tanggal"))).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("diagnosa")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("diagnosa_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tindakan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tindakan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("indikasi_tindakan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("indikasi_tindakan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tata_cara")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tata_cara_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tujuan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tujuan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("risiko")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("risiko_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("komplikasi")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("komplikasi_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("prognosis")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("prognosis_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("alternatif_dan_risikonya")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("alternatif_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("lain_lain")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("lain_lain_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("biaya")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("biaya_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("kd_dokter")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nm_dokter")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nip")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nama")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("alasan_diwakilkan_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jk_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("tanggal_lahir_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("umur_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("alamat_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_hp")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("hubungan_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("pernyataan")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("saksi_keluarga")).append("</td>"). 
                                            append("<td valign='top'>").append(rs.getString("pemberi_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jenis_pemberi_informasi")).append("</td>").
                                        append("</tr>");
                                }
                                f = new File("PersetujuanPenolakanTindakan.html");            
                                bw = new BufferedWriter(new FileWriter(f));            
                                bw.write("<html>"+
                                            "<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" /></head>"+
                                            "<body>"+
                                                "<table width='3600px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                                    htmlContent.toString()+
                                                "</table>"+
                                            "</body>"+                   
                                         "</html>"
                                );
                                htmlContent=null;

                                bw.close();                         
                                Desktop.getDesktop().browse(f.toURI());
                            break;
                        case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.Pernyataan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.Rawat</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.RM</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nama Pasien</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tgl.Lahir</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>J.K.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tanggal</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Diagnosa</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tindakan Kedokteran</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Indikasi Tindakan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tata Cara</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tujuan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Risiko</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Komplikasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Prognosis</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alternatif & Resikonya</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Lain-lain</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Biaya</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Kode Dokter</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nama Dokter</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nip</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Saksi II Perawat</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Penerima Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alasan Jika Diwakilkan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>J.K. P.I</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tgl.Lahir P.I.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Umur P.I.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alamat Penerima Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.H.P. P.I</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Hubungan Dengan Pasien</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Pernyataan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Saksi I Keluarga</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Pemberi Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Jenis Pemberi Informasi</td>").
                                    append("</tr>");
                                while(rs.next()){
                                    htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(rs.getString("no_pernyataan")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_rawat")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_rkm_medis")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nm_pasien")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("tgl_lahir")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jk")).append("</td>").
                                            append("<td valign='top'>").append(tglJam(rs.getString("tanggal"))).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("diagnosa")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("diagnosa_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tindakan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tindakan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("indikasi_tindakan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("indikasi_tindakan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tata_cara")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tata_cara_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tujuan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tujuan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("risiko")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("risiko_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("komplikasi")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("komplikasi_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("prognosis")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("prognosis_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("alternatif_dan_risikonya")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("alternatif_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("lain_lain")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("lain_lain_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("biaya")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("biaya_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("kd_dokter")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nm_dokter")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nip")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nama")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("alasan_diwakilkan_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jk_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("tanggal_lahir_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("umur_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("alamat_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_hp")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("hubungan_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("pernyataan")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("saksi_keluarga")).append("</td>"). 
                                            append("<td valign='top'>").append(rs.getString("pemberi_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jenis_pemberi_informasi")).append("</td>").
                                        append("</tr>");
                                }
                                f = new File("PersetujuanPenolakanTindakan.wps");            
                                bw = new BufferedWriter(new FileWriter(f));            
                                bw.write("<html>"+
                                            "<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" /></head>"+
                                            "<body>"+
                                                "<table width='3600px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                                    htmlContent.toString()+
                                                "</table>"+
                                            "</body>"+                   
                                         "</html>"
                                );
                                htmlContent=null;

                                bw.close();                         
                                Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.Pernyataan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.Rawat</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.RM</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nama Pasien</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tgl.Lahir</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>J.K.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tanggal</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Diagnosa</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tindakan Kedokteran</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Indikasi Tindakan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tata Cara</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tujuan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Risiko</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Komplikasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Prognosis</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alternatif & Resikonya</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Lain-lain</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Biaya</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Ya/Tidak</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Kode Dokter</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nama Dokter</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Nip</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Saksi II Perawat</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Penerima Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alasan Jika Diwakilkan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>J.K. P.I</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Tgl.Lahir P.I.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Umur P.I.</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Alamat Penerima Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>No.H.P. P.I</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Hubungan Dengan Pasien</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Pernyataan</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Saksi I Keluarga</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Pemberi Informasi</td>").
                                        append("<td valign='middle' bgcolor='#FFFAF8' align='center'>Jenis Pemberi Informasi</td>").
                                    append("</tr>");
                                while(rs.next()){
                                    htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(rs.getString("no_pernyataan")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_rawat")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_rkm_medis")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nm_pasien")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("tgl_lahir")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jk")).append("</td>").
                                            append("<td valign='top'>").append(tglJam(rs.getString("tanggal"))).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("diagnosa")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("diagnosa_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tindakan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tindakan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("indikasi_tindakan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("indikasi_tindakan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tata_cara")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tata_cara_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("tujuan")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("tujuan_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("risiko")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("risiko_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("komplikasi")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("komplikasi_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("prognosis")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("prognosis_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("alternatif_dan_risikonya")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("alternatif_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("lain_lain")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("lain_lain_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("biaya")).append("</td>").
                                            append("<td valign='top' align='center'><input type=checkbox ").append(rs.getString("biaya_konfirmasi").replaceAll("true","checked").replaceAll("false","")).append("></td>").
                                            append("<td valign='top'>").append(rs.getString("kd_dokter")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nm_dokter")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nip")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("nama")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("alasan_diwakilkan_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jk_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("tanggal_lahir_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("umur_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("alamat_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("no_hp")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("hubungan_penerima_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("pernyataan")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("saksi_keluarga")).append("</td>"). 
                                            append("<td valign='top'>").append(rs.getString("pemberi_informasi")).append("</td>").
                                            append("<td valign='top'>").append(rs.getString("jenis_pemberi_informasi")).append("</td>").
                                        append("</tr>");
                                }
                                f = new File("PersetujuanPenolakanTindakan.xls");
                                bw = new BufferedWriter(new FileWriter(f));            
                                bw.write("<html>"+
                                            "<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" /></head>"+
                                            "<body>"+
                                                "<table width='3600px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                                    htmlContent.toString()+
                                                "</table>"+
                                            "</body>"+                   
                                         "</html>"
                                );
                                htmlContent=null;

                                bw.close();                         
                                Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append(                             
                                    "\"No.Pernyataan\";\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Tgl.Lahir\";\"J.K.\";\"Tanggal\";\"Diagnosa\";\"Ya/Tidak\";\"Tindakan Kedokteran\";\"Ya/Tidak\";\"Indikasi Tindakan\";\"Ya/Tidak\";\"Tata Cara\";\"Ya/Tidak\";\"Tujuan\";\"Ya/Tidak\";\"Risiko\";\"Ya/Tidak\";\"Komplikasi\";\"Ya/Tidak\";\"Prognosis\";\"Ya/Tidak\";\"Alternatif & Resikonya\";\"Ya/Tidak\";\"Lain-lain\";\"Ya/Tidak\";\"Biaya\";\"Ya/Tidak\";\"Kode Dokter\";\"Nama Dokter\";\"Nip\";\"Saksi II Perawat\";\"Penerima Informasi\";\"Alasan Jika Diwakilkan\";\"J.K. P.I\";\"Tgl.Lahir P.I.\";\"Umur P.I.\";\"Alamat Penerima Informasi\";\"No.H.P. P.I\";\"Hubungan Dengan Pasien\";\"Pernyataan\";\"Saksi I Keluarga\";\"Pemberi Informasi\";\"Jenis Pemberi Informasi\"\n"
                                ); 
                                while(rs.next()){
                                    htmlContent.append("\"").append(rs.getString("no_pernyataan")).append("\";\"").append(rs.getString("no_rawat")).append("\";\" ").append(rs.getString("no_rkm_medis")).append("\";\"").append(rs.getString("nm_pasien")).append("\";\"").append(rs.getString("tgl_lahir")).append("\";\"").append(rs.getString("jk")).append("\";\"").append(tglJam(rs.getString("tanggal"))).append("\";\"").append(rs.getString("diagnosa")).append("\";\"").append(rs.getString("diagnosa_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("tindakan")).append("\";\"").append(rs.getString("tindakan_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("indikasi_tindakan")).append("\";\"").append(rs.getString("indikasi_tindakan_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("tata_cara")).append("\";\"").append(rs.getString("tata_cara_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("tujuan")).append("\";\"").append(rs.getString("tujuan_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("risiko")).append("\";\"").append(rs.getString("risiko_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("komplikasi")).append("\";\"").append(rs.getString("komplikasi_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("prognosis")).append("\";\"").append(rs.getString("prognosis_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("alternatif_dan_risikonya")).append("\";\"").append(rs.getString("alternatif_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("lain_lain")).append("\";\"").append(rs.getString("lain_lain_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("biaya")).append("\";\"").append(rs.getString("biaya_konfirmasi").replaceAll("true","Ya").replaceAll("false","Tidak")).append("\";\"").append(rs.getString("kd_dokter")).append("\";\"").append(rs.getString("nm_dokter")).append("\";\"").append(rs.getString("nip")).append("\";\"").append(rs.getString("nama")).append("\";\"").append(rs.getString("penerima_informasi")).append("\";\"").append(rs.getString("alasan_diwakilkan_penerima_informasi")).append("\";\"").append(rs.getString("jk_penerima_informasi")).append("\";\"").append(rs.getString("tanggal_lahir_penerima_informasi")).append("\";\"").append(rs.getString("umur_penerima_informasi")).append("\";\"").append(rs.getString("alamat_penerima_informasi")).append("\";\"").append(rs.getString("no_hp")).append("\";\"").append(rs.getString("hubungan_penerima_informasi")).append("\";\"").append(rs.getString("pernyataan")).append("\";\"").append(rs.getString("saksi_keluarga")).append("\";\"").append(rs.getString("pemberi_informasi")).append("\";\"").append(rs.getString("jenis_pemberi_informasi")).append("\"\n");
                                }
                                f = new File("PersetujuanPenolakanTindakan.csv");            
                                bw = new BufferedWriter(new FileWriter(f));            
                                bw.write(htmlContent.toString());
                                htmlContent=null;

                                bw.close();                         
                                Valid.panggilUrl2(f.toString());
                            break; 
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
                isPhoto();
                panggilPhoto();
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

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{
            Valid.pindah(evt,TCari,BtnDokter);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        String namaDokterLama=NmDokter.getText();
                        KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                        NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                        if((JenisPemberi.getSelectedIndex()==0)&&(NmPemberi.getText().trim().equals("")||NmPemberi.getText().equals(namaDokterLama))){
                            NmPemberi.setText(NmDokter.getText());
                        }
                        KdDokter.requestFocus();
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
            dokter.emptTeks();
        }  
        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }    
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        //Valid.pindah(evt,Kesimpulandokter,TglAsuhan);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void HubunganDenganPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HubunganDenganPasienKeyPressed
        Valid.pindah(evt,BtnPemberi,AlasanDiwakilkan);
    }//GEN-LAST:event_HubunganDenganPasienKeyPressed

    private void TglPernyataanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPernyataanKeyPressed
        Valid.pindah(evt,BtnDokter,Jam);
    }//GEN-LAST:event_TglPernyataanKeyPressed

    private void JamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamKeyPressed
        Valid.pindah(evt,TglPernyataan,Menit);
    }//GEN-LAST:event_JamKeyPressed

    private void MenitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitKeyPressed
        Valid.pindah(evt,Jam,Detik);
    }//GEN-LAST:event_MenitKeyPressed

    private void DetikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikKeyPressed
        Valid.pindah(evt,Menit,HubunganDenganPasien);
    }//GEN-LAST:event_DetikKeyPressed

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        Valid.pindah2(evt,NoPenyataan,TindakanKedokteran);
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void TindakanKedokteranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TindakanKedokteranKeyPressed
        Valid.pindah2(evt,Diagnosa,IndikasiTindakan);
    }//GEN-LAST:event_TindakanKedokteranKeyPressed

    private void IndikasiTindakanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IndikasiTindakanKeyPressed
        Valid.pindah2(evt,TindakanKedokteran,TataCara);
    }//GEN-LAST:event_IndikasiTindakanKeyPressed

    private void TataCaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TataCaraKeyPressed
        Valid.pindah2(evt,IndikasiTindakan,Tujuan);
    }//GEN-LAST:event_TataCaraKeyPressed

    private void RisikoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RisikoKeyPressed
        Valid.pindah2(evt,Tujuan,Komplikasi);
    }//GEN-LAST:event_RisikoKeyPressed

    private void TujuanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TujuanKeyPressed
        Valid.pindah2(evt,TataCara,Risiko);
    }//GEN-LAST:event_TujuanKeyPressed

    private void KomplikasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KomplikasiKeyPressed
        Valid.pindah2(evt,Risiko,Prognosis);
    }//GEN-LAST:event_KomplikasiKeyPressed

    private void PrognosisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PrognosisKeyPressed
        Valid.pindah2(evt,Komplikasi,AlternatifResiko);
    }//GEN-LAST:event_PrognosisKeyPressed

    private void AlternatifResikoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlternatifResikoKeyPressed
        Valid.pindah2(evt,Prognosis,LainLain);
    }//GEN-LAST:event_AlternatifResikoKeyPressed

    private void LainLainKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LainLainKeyPressed
        Valid.pindah2(evt,AlternatifResiko,Biaya);
    }//GEN-LAST:event_LainLainKeyPressed

    private void TglLahirPenerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglLahirPenerimaKeyPressed
        Valid.pindah(evt,AlamatPenerima,NoHPPenerima);
    }//GEN-LAST:event_TglLahirPenerimaKeyPressed

    private void JKPenerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JKPenerimaKeyPressed
        Valid.pindah(evt,NoHPPenerima,UmurPenerima);
    }//GEN-LAST:event_JKPenerimaKeyPressed

    private void BtnPerawatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPerawatActionPerformed
        if (petugas == null || !petugas.isDisplayable()) {
            petugas=new DlgCariPetugas(null,false);
            petugas.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            petugas.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(petugas.getTable().getSelectedRow()!= -1){                   
                        KdPerawat.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),0).toString());
                        NmPerawat.setText(petugas.getTable().getValueAt(petugas.getTable().getSelectedRow(),1).toString());
                        KdPerawat.requestFocus();
                    } 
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
    }//GEN-LAST:event_BtnPerawatActionPerformed

    private void BtnPerawatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPerawatKeyPressed
        Valid.pindah(evt,UmurPenerima,SaksiKeluarga);
    }//GEN-LAST:event_BtnPerawatKeyPressed

    private void NoPenyataanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoPenyataanKeyPressed
        Valid.pindah(evt,TglPernyataan,Diagnosa);
    }//GEN-LAST:event_NoPenyataanKeyPressed

    private void BiayaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BiayaKeyPressed
        Valid.pindah(evt,LainLain,JenisPemberi);
    }//GEN-LAST:event_BiayaKeyPressed

    private void AlasanDiwakilkanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlasanDiwakilkanKeyPressed
        Valid.pindah(evt,HubunganDenganPasien,PenerimaInformasi);
    }//GEN-LAST:event_AlasanDiwakilkanKeyPressed

    private void PenerimaInformasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenerimaInformasiKeyPressed
        Valid.pindah(evt,AlamatPenerima,AlamatPenerima);
    }//GEN-LAST:event_PenerimaInformasiKeyPressed

    private void AlamatPenerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlamatPenerimaKeyPressed
        Valid.pindah(evt,PenerimaInformasi,NoHPPenerima);
    }//GEN-LAST:event_AlamatPenerimaKeyPressed

    private void NoHPPenerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoHPPenerimaKeyPressed
        Valid.pindah(evt,TglLahirPenerima,JKPenerima);
    }//GEN-LAST:event_NoHPPenerimaKeyPressed

    private void UmurPenerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UmurPenerimaKeyPressed
        Valid.pindah(evt,JKPenerima,BtnPerawat);
    }//GEN-LAST:event_UmurPenerimaKeyPressed

    private void SaksiKeluargaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SaksiKeluargaKeyPressed
        Valid.pindah(evt,BtnPerawat,BtnSimpan);
    }//GEN-LAST:event_SaksiKeluargaKeyPressed

    private void HubunganDenganPasienItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_HubunganDenganPasienItemStateChanged
        if(this.isActive()==true){
            if(HubunganDenganPasien.getSelectedIndex()==0){
                try {
                    ps=koneksi.prepareStatement("select concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) asal,"+
                                "TIMESTAMPDIFF(YEAR, pasien.tgl_lahir, CURDATE()) as tahun,pasien.tgl_lahir,pasien.no_tlp,pasien.umur "+
                                "from pasien inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel "+
                                "inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec "+
                                "inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab "+
                                "inner join penjab on pasien.kd_pj=penjab.kd_pj "+
                                "where pasien.no_rkm_medis=?");
                    try {            
                        ps.setString(1,TNoRM.getText());
                        rs=ps.executeQuery();
                        while(rs.next()){
                            PenerimaInformasi.setText(TPasien.getText());
                            AlamatPenerima.setText(rs.getString("asal"));
                            TglLahirPenerima.setDate(rs.getDate("tgl_lahir"));
                            NoHPPenerima.setText(rs.getString("no_tlp"));
                            JKPenerima.setSelectedItem(Jk.getText());
                            UmurPenerima.setText(rs.getString("umur"));
                        }
                    } catch (Exception ex) {
                        System.out.println(ex);
                    }finally{
                        if(rs != null ){
                            rs.close();
                        }

                        if(ps != null ){
                            ps.close();
                        }
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
            }else{
                PenerimaInformasi.setText("");
                AlamatPenerima.setText("");
                TglLahirPenerima.setDate(new Date());
                NoHPPenerima.setText("");
                JKPenerima.setSelectedIndex(0);
                UmurPenerima.setText("");
            }
        }
    }//GEN-LAST:event_HubunganDenganPasienItemStateChanged

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isPhoto();
            panggilPhoto();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Silahkan pilih No.Pernyataan..!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void btnAmbilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAmbilActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            TCari.requestFocus();
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(tbObat.getValueAt(tbObat.getSelectedRow(),41).toString().equals("Belum Dikonfirmasi")){
                    Sequel.queryu("delete from antripersetujuan");
                    Sequel.queryu("insert into antripersetujuan values('"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"','"+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"')");
                    Sequel.queryu("delete from bukti_persetujuan_penolakan_tindakan_penerimainformasi where no_pernyataan='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'");
                    Sequel.queryu("delete from bukti_persetujuan_penolakan_tindakan_saksikeluarga where no_pernyataan='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'");
                }else{
                    JOptionPane.showMessageDialog(rootPane,"Sudah terkonfirmasi oleh pasien/keluarga/pendamping..!!");
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih No.Pernyataan terlebih dahulu..!!");
            }   
        }
    }//GEN-LAST:event_btnAmbilActionPerformed

    private void BtnRefreshPhoto1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRefreshPhoto1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            panggilPhoto();
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih No.Pernyataan terlebih dahulu..!!");
        }
    }//GEN-LAST:event_BtnRefreshPhoto1ActionPerformed

    private void JenisPemberiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_JenisPemberiItemStateChanged
        if((evt.getStateChange()==java.awt.event.ItemEvent.SELECTED)&&(!muatData)){
            if(JenisPemberi.getSelectedIndex()==0){
                NmPemberi.setText(NmDokter.getText());
            }else{
                NmPemberi.setText("");
            }
        }
    }//GEN-LAST:event_JenisPemberiItemStateChanged

    private void JenisPemberiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JenisPemberiKeyPressed
        Valid.pindah(evt,Biaya,BtnPemberi);
    }//GEN-LAST:event_JenisPemberiKeyPressed

    private void BtnPemberiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPemberiActionPerformed
        if(JenisPemberi.getSelectedIndex()==0){
            if (dokterPemberi == null || !dokterPemberi.isDisplayable()) {
                dokterPemberi=new DlgCariDokter(null,false);
                dokterPemberi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                dokterPemberi.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        if(dokterPemberi.getTable().getSelectedRow()!= -1){
                            NmPemberi.setText(dokterPemberi.getTable().getValueAt(dokterPemberi.getTable().getSelectedRow(),1).toString());
                            BtnPemberi.requestFocus();
                        }
                        dokterPemberi=null;
                    }
                });
                dokterPemberi.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                dokterPemberi.setLocationRelativeTo(internalFrame1);
            }

            if (dokterPemberi == null) return;
            if (!dokterPemberi.isVisible()) {
                dokterPemberi.isCek();
                dokterPemberi.emptTeks();
            }
            if (dokterPemberi.isVisible()) {
                dokterPemberi.toFront();
                return;
            }
            dokterPemberi.setVisible(true);
        }else{
            if (petugasPemberi == null || !petugasPemberi.isDisplayable()) {
                petugasPemberi=new DlgCariPetugas(null,false);
                petugasPemberi.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                petugasPemberi.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        if(petugasPemberi.getTable().getSelectedRow()!= -1){
                            NmPemberi.setText(petugasPemberi.getTable().getValueAt(petugasPemberi.getTable().getSelectedRow(),1).toString());
                            BtnPemberi.requestFocus();
                        }
                        petugasPemberi=null;
                    }
                });
                petugasPemberi.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                petugasPemberi.setLocationRelativeTo(internalFrame1);
            }

            if (petugasPemberi == null) return;
            if (!petugasPemberi.isVisible()) {
                petugasPemberi.isCek();
                petugasPemberi.emptTeks();
            }
            if (petugasPemberi.isVisible()) {
                petugasPemberi.toFront();
                return;
            }
            petugasPemberi.setVisible(true);
        }
    }//GEN-LAST:event_BtnPemberiActionPerformed

    private void BtnPemberiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPemberiKeyPressed
        Valid.pindah(evt,JenisPemberi,HubunganDenganPasien);
    }//GEN-LAST:event_BtnPemberiKeyPressed

    private void BtnTemplateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTemplateActionPerformed
        if (template == null || !template.isDisplayable()) {
            template=new MasterCariTemplatePersetujuanPenolakanTindakan(null,false);
            template.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            template.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(template.getTable().getSelectedRow()!= -1){                   
                        Diagnosa.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),1).toString());
                        TindakanKedokteran.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),2).toString());
                        IndikasiTindakan.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),3).toString());
                        TataCara.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),4).toString());
                        Tujuan.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),5).toString());
                        Risiko.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),6).toString());
                        Komplikasi.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),7).toString());
                        Prognosis.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),8).toString());
                        AlternatifResiko.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),9).toString());
                        LainLain.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),10).toString());
                        Biaya.setText(template.getTable().getValueAt(template.getTable().getSelectedRow(),11).toString());
                    } 
                    LainLain.requestFocus();
                    template=null;
                }
            });

            template.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            template.setLocationRelativeTo(internalFrame1);
        }
            
        if (template == null) return;
        if (!template.isVisible()) {
            template.isCek();    
            template.emptTeks();
        }  
        if (template.isVisible()) {
            template.toFront();
            return;
        }    
        template.setVisible(true);
    }//GEN-LAST:event_BtnTemplateActionPerformed

    /** Tanggal & jam foto bukti persetujuan diambil ("dd-MM-yyyy HH:mm:ss"); "" bila belum ada / kolom waktu_persetujuan belum dibuat (jalankan sql/04_jam_persetujuan_penolakan_tindakan.sql). */
    private String waktuBukti(String tabel,String nopernyataan) {
        String hasil="";
        try {
            PreparedStatement psw=koneksi.prepareStatement("select date_format("+tabel+".waktu_persetujuan,'%d-%m-%Y %H:%i:%s') from "+tabel+" where "+tabel+".no_pernyataan=?");
            try {
                psw.setString(1,nopernyataan);
                ResultSet rsw=psw.executeQuery();
                if(rsw.next()){
                    hasil=rsw.getString(1)==null?"":rsw.getString(1);
                }
                rsw.close();
            } finally {
                psw.close();
            }
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
        return hasil;
    }

    private void BtnPrint1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrint1ActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(lokasifile.equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, Silahkan ambil photo bukti persetujuan penolakan tindakan terlebih dahulu..!!!!");
            }else{
                Map<String, Object> param = new HashMap<>();
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("photo_penerima","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile);
                param.put("photo_saksi","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile2);
                param.put("waktu_penerima",waktuCetak("bukti_persetujuan_penolakan_tindakan_penerimainformasi",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                param.put("waktu_saksi",waktuCetak("bukti_persetujuan_penolakan_tindakan_saksikeluarga",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()));
                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
                finger2=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),29).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()));
                param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+"\nID "+(finger2.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),31).toString():finger2)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()));
                Valid.MyReportqry("rptSuratPersetujuanPenolakanTindakan.jasper","report","::[ Surat Persetujuan Penolakan Tindakan ]::",
                    "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.tmp_lahir,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab,', ',propinsi.nm_prop) as alamat,persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
		    "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,"+
                    "persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
		    "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,"+
                    "persetujuan_penolakan_tindakan.alamat_penerima_informasi,persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,persetujuan_penolakan_tindakan.pemberi_informasi,persetujuan_penolakan_tindakan.jenis_pemberi_informasi,reg_periksa.umurdaftar,reg_periksa.sttsumur from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
		    "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab inner join propinsi on pasien.kd_prop=propinsi.kd_prop "+
                    "where persetujuan_penolakan_tindakan.no_pernyataan='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu..!!!!");
        }
    }//GEN-LAST:event_BtnPrint1ActionPerformed

    private void MnSuratESignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratESignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(lokasifile.equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, Silahkan ambil photo bukti persetujuan penolakan tindakan terlebih dahulu..!!!!");
            }else{
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString())||akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
                    WindowPhrase.setAlwaysOnTop(true);
                    WindowPhrase.setLocationRelativeTo(internalFrame1);
                    WindowPhrase.setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter atau petugas yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu..!!!!");
        }
    }//GEN-LAST:event_MnSuratESignActionPerformed

    private void MnSuratSertisignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratSertisignActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(lokasifile.equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, Silahkan ambil photo bukti persetujuan penolakan tindakan terlebih dahulu..!!!!");
            }else{
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString())){
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("photo_penerima","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile);
                    param.put("photo_saksi","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile2);
                    finger2=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
                    param.put("finger","#1A");
                    param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+"\nID "+(finger2.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),31).toString():finger2)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()));
                    if(Valid.MyReportqryPDF2("rptSuratPersetujuanPenolakanTindakanTTE.jasper","report","::[ Surat Persetujuan Penolakan Tindakan ]::",
                        "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.tmp_lahir,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab,', ',propinsi.nm_prop) as alamat,persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                        "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                        "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,"+
                        "persetujuan_penolakan_tindakan.alamat_penerima_informasi,persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,reg_periksa.umurdaftar,reg_periksa.sttsumur from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                        "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab inner join propinsi on pasien.kd_prop=propinsi.kd_prop "+
                        "where persetujuan_penolakan_tindakan.no_pernyataan='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                        File f = new File("./report/rptSuratPersetujuanPenolakanTindakanTTE.pdf");
                        try {
                            HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                            post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                            post.addHeader("Accept","application/json");
                            MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                .addTextBody("signer",Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?", akses.getkode()))
                                .addTextBody("keyword","#1A")
                                .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()))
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
                }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
                    Map<String, Object> param = new HashMap<>();
                    param.put("namars",akses.getnamars());
                    param.put("alamatrs",akses.getalamatrs());
                    param.put("kotars",akses.getkabupatenrs());
                    param.put("propinsirs",akses.getpropinsirs());
                    param.put("kontakrs",akses.getkontakrs());
                    param.put("emailrs",akses.getemailrs());
                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                    param.put("photo_penerima","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile);
                    param.put("photo_saksi","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile2);
                    finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
                    param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),29).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()));
                    param.put("finger2","#1A");
                    if(Valid.MyReportqryPDF2("rptSuratPersetujuanPenolakanTindakanTTE.jasper","report","::[ Surat Persetujuan Penolakan Tindakan ]::",
                        "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.tmp_lahir,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab,', ',propinsi.nm_prop) as alamat,persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                        "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                        "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,"+
                        "persetujuan_penolakan_tindakan.alamat_penerima_informasi,persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,reg_periksa.umurdaftar,reg_periksa.sttsumur from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                        "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab inner join propinsi on pasien.kd_prop=propinsi.kd_prop "+
                        "where persetujuan_penolakan_tindakan.no_pernyataan='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                        File f = new File("./report/rptSuratPersetujuanPenolakanTindakanTTE.pdf");
                        try {
                            HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                            post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                            post.addHeader("Accept","application/json");
                            MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                .addTextBody("signer",Sequel.cariIsi("select petugas.email from petugas where petugas.nip=?", akses.getkode()))
                                .addTextBody("keyword","#1A")
                                .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()))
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
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu..!!!!");
        }
    }//GEN-LAST:event_MnSuratSertisignActionPerformed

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
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+".pdf").toURI());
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
                if(lokasifile.equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, Silahkan ambil photo bukti persetujuan penolakan tindakan terlebih dahulu..!!!!");
                }else{
                    if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString())){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        param.put("photo_penerima","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile);
                        param.put("photo_saksi","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile2);
                        finger2=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
                        param.put("finger","#");
                        param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+"\nID "+(finger2.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),31).toString():finger2)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()));
                        if(Valid.MyReportqryPDF2("rptSuratPersetujuanPenolakanTindakanTTE.jasper","report","::[ Surat Persetujuan Penolakan Tindakan ]::",
                            "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.tmp_lahir,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab,', ',propinsi.nm_prop) as alamat,persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                            "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                            "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,"+
                            "persetujuan_penolakan_tindakan.alamat_penerima_informasi,persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,reg_periksa.umurdaftar,reg_periksa.sttsumur from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                            "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab inner join propinsi on pasien.kd_prop=propinsi.kd_prop "+
                            "where persetujuan_penolakan_tindakan.no_pernyataan='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                            File f = new File("./report/rptSuratPersetujuanPenolakanTindakanTTE.pdf");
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
                                         "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),29).toString()+" Tanggal "+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()))+"," +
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
                                        try (FileOutputStream fos = new FileOutputStream(new File("SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+"_"+TNoRM.getText().trim().replaceAll(" ","")+"_"+TPasien.getText().trim().replaceAll(" ","")+".pdf"))) {
                                            byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                            fos.write(fileBytes);
                                            WindowPhrase.dispose();
                                            JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                            Desktop.getDesktop().browse(new File("SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+"_"+TNoRM.getText().trim().replaceAll(" ","")+"_"+TPasien.getText().trim().replaceAll(" ","")+".pdf").toURI());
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
                    }else if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString())){
                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        param.put("photo_penerima","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile);
                        param.put("photo_saksi","http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile2);
                        finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
                        param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),30).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),29).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()));
                        param.put("finger2","#");
                        if(Valid.MyReportqryPDF2("rptSuratPersetujuanPenolakanTindakanTTE.jasper","report","::[ Surat Persetujuan Penolakan Tindakan ]::",
                            "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,pasien.tmp_lahir,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab,', ',propinsi.nm_prop) as alamat,persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                            "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,"+
                            "persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                            "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,"+
                            "persetujuan_penolakan_tindakan.alamat_penerima_informasi,persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,reg_periksa.umurdaftar,reg_periksa.sttsumur from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                            "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab inner join propinsi on pasien.kd_prop=propinsi.kd_prop "+
                            "where persetujuan_penolakan_tindakan.no_pernyataan='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param)){
                            File f = new File("./report/rptSuratPersetujuanPenolakanTindakanTTE.pdf");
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
                                         "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),32).toString()+" ID "+tbObat.getValueAt(tbObat.getSelectedRow(),31).toString()+" Tanggal "+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()))+"," +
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
                                        try (FileOutputStream fos = new FileOutputStream(new File("SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+"_"+TNoRM.getText().trim().replaceAll(" ","")+"_"+TPasien.getText().trim().replaceAll(" ","")+".pdf"))) {
                                            byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                            fos.write(fileBytes);
                                            WindowPhrase.dispose();
                                            JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                            Desktop.getDesktop().browse(new File("SuratPersetujuanPenolakanTindakan"+TNoRw.getText().trim().replaceAll("/","")+"_"+TNoRM.getText().trim().replaceAll(" ","")+"_"+TPasien.getText().trim().replaceAll(" ","")+".pdf").toURI());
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
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu..!!!!");
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

    private void TabDataMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabDataMouseClicked
        if(TabData.getSelectedIndex()==0){
            if(lokasifile.equals("")){
                LoadHTML2.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
            }else{
                LoadHTML2.setText("<html><body><center><img src='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile+"' alt='photo' width='450' height='550'/>"+captionJam(jamFoto1)+"</center></body></html>");
            } 
        }else{
            if(lokasifile2.equals("")){
                LoadHTML3.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
            }else{
                LoadHTML3.setText("<html><body><center><img src='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile2+"' alt='photo' width='450' height='550'/>"+captionJam(jamFoto2)+"</center></body></html>");
            } 
        }
    }//GEN-LAST:event_TabDataMouseClicked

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
            SuratPersetujuanPenolakanTindakan dialog = new SuratPersetujuanPenolakanTindakan(new javax.swing.JFrame(), true);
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
    private widget.TextBox AlamatPenerima;
    private widget.TextBox AlasanDiwakilkan;
    private javax.swing.JTextArea AlternatifResiko;
    private widget.TextBox Biaya;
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
    private widget.Button BtnPemberi;
    private widget.Button BtnPerawat;
    private widget.Button BtnPrint;
    private widget.Button BtnPrint1;
    private widget.Button BtnRefreshPhoto1;
    private widget.Button BtnSimpan;
    private widget.Button BtnSimpanTandaTangan;
    private widget.Button BtnTemplate;
    private widget.CekBox ChkAccor;
    private widget.CekBox ChkKejadian;
    private widget.ComboBox Detik;
    private widget.ComboBox Jam;
    private widget.ComboBox Menit;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private javax.swing.JTextArea Diagnosa;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormPass3;
    private widget.PanelBiasa FormPhoto;
    private widget.ComboBox HubunganDenganPasien;
    private javax.swing.JTextArea IndikasiTindakan;
    private widget.ComboBox JKPenerima;
    private widget.ComboBox JenisPemberi;
    private widget.TextBox Jk;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPerawat;
    private javax.swing.JTextArea Komplikasi;
    private widget.Label LCount;
    private javax.swing.JTextArea LainLain;
    private widget.editorpane LoadHTML2;
    private widget.editorpane LoadHTML3;
    private widget.MenuItem MnSuratESign;
    private widget.MenuItem MnSuratSertisign;
    private widget.TextBox NmDokter;
    private widget.TextBox NmPemberi;
    private widget.TextBox NmPerawat;
    private widget.TextBox NoHPPenerima;
    private widget.TextBox NoPenyataan;
    private widget.PanelBiasa PanelAccor;
    private widget.TextBox PenerimaInformasi;
    private widget.PasswordBox Phrase;
    private javax.swing.JTextArea Prognosis;
    private javax.swing.JTextArea Risiko;
    private widget.TextBox SaksiKeluarga;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll5;
    private widget.ScrollPane Scroll6;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabData;
    private widget.TabPane TabRawat;
    private javax.swing.JTextArea TataCara;
    private widget.TextBox TglLahir;
    private widget.Tanggal TglLahirPenerima;
    private widget.Tanggal TglPernyataan;
    private javax.swing.JTextArea TindakanKedokteran;
    private javax.swing.JTextArea Tujuan;
    private widget.TextBox URLSertisign;
    private widget.TextBox UmurPenerima;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.Button btnAmbil;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel10;
    private widget.Label jLabel100;
    private widget.Label jLabel101;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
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
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel82;
    private widget.Label jLabel83;
    private widget.Label jLabel84;
    private widget.Label jLabel85;
    private widget.Label jLabel86;
    private widget.Label jLabel87;
    private widget.Label jLabel88;
    private widget.Label jLabel89;
    private widget.Label jLabel9;
    private widget.Label jLabel90;
    private widget.Label jLabel91;
    private widget.Label jLabel99;
    private widget.PopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private widget.Label label11;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label labelPemberi;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane10;
    private widget.ScrollPane scrollPane11;
    private widget.ScrollPane scrollPane12;
    private widget.ScrollPane scrollPane13;
    private widget.ScrollPane scrollPane14;
    private widget.ScrollPane scrollPane15;
    private widget.ScrollPane scrollPane16;
    private widget.ScrollPane scrollPane7;
    private widget.ScrollPane scrollPane8;
    private widget.ScrollPane scrollPane9;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,"+
                        "persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                        "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,"+
                        "persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                        "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,"+
                        "persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,"+
                        "persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,persetujuan_penolakan_tindakan.alamat_penerima_informasi,"+
                        "persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,"+
                        "persetujuan_penolakan_tindakan.pemberi_informasi,persetujuan_penolakan_tindakan.jenis_pemberi_informasi "+
                        "from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat "+
                        "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                        "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter "+
                        "inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip where "+
                        "persetujuan_penolakan_tindakan.tanggal between ? and ? order by persetujuan_penolakan_tindakan.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                        "select persetujuan_penolakan_tindakan.no_pernyataan,reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,"+
                        "persetujuan_penolakan_tindakan.tanggal,persetujuan_penolakan_tindakan.diagnosa,persetujuan_penolakan_tindakan.diagnosa_konfirmasi,persetujuan_penolakan_tindakan.tindakan,"+
                        "persetujuan_penolakan_tindakan.tindakan_konfirmasi,persetujuan_penolakan_tindakan.indikasi_tindakan,persetujuan_penolakan_tindakan.indikasi_tindakan_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.tata_cara,persetujuan_penolakan_tindakan.tata_cara_konfirmasi,persetujuan_penolakan_tindakan.tujuan,persetujuan_penolakan_tindakan.tujuan_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.risiko,persetujuan_penolakan_tindakan.risiko_konfirmasi,persetujuan_penolakan_tindakan.komplikasi,persetujuan_penolakan_tindakan.komplikasi_konfirmasi,"+
                        "persetujuan_penolakan_tindakan.prognosis,persetujuan_penolakan_tindakan.prognosis_konfirmasi,persetujuan_penolakan_tindakan.alternatif_dan_risikonya,"+
                        "persetujuan_penolakan_tindakan.alternatif_konfirmasi,persetujuan_penolakan_tindakan.biaya,persetujuan_penolakan_tindakan.biaya_konfirmasi,persetujuan_penolakan_tindakan.lain_lain,"+
                        "persetujuan_penolakan_tindakan.lain_lain_konfirmasi,persetujuan_penolakan_tindakan.kd_dokter,dokter.nm_dokter,persetujuan_penolakan_tindakan.nip,petugas.nama,"+
                        "persetujuan_penolakan_tindakan.penerima_informasi,persetujuan_penolakan_tindakan.alasan_diwakilkan_penerima_informasi,persetujuan_penolakan_tindakan.jk_penerima_informasi,"+
                        "persetujuan_penolakan_tindakan.tanggal_lahir_penerima_informasi,persetujuan_penolakan_tindakan.umur_penerima_informasi,persetujuan_penolakan_tindakan.alamat_penerima_informasi,"+
                        "persetujuan_penolakan_tindakan.no_hp,persetujuan_penolakan_tindakan.hubungan_penerima_informasi,persetujuan_penolakan_tindakan.pernyataan,persetujuan_penolakan_tindakan.saksi_keluarga,"+
                        "persetujuan_penolakan_tindakan.pemberi_informasi,persetujuan_penolakan_tindakan.jenis_pemberi_informasi "+
                        "from persetujuan_penolakan_tindakan inner join reg_periksa on persetujuan_penolakan_tindakan.no_rawat=reg_periksa.no_rawat "+
                        "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                        "inner join dokter on dokter.kd_dokter=persetujuan_penolakan_tindakan.kd_dokter "+
                        "inner join petugas on petugas.nip=persetujuan_penolakan_tindakan.nip where "+
                        "persetujuan_penolakan_tindakan.tanggal between ? and ? and (persetujuan_penolakan_tindakan.no_pernyataan like ? or reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or "+
                        "petugas.nip like ? or petugas.nama like ? or persetujuan_penolakan_tindakan.kd_dokter like ? or dokter.nm_dokter like ?) order by persetujuan_penolakan_tindakan.tanggal");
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
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,"%"+TCari.getText()+"%");
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_pernyataan"),rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getDate("tgl_lahir"),rs.getString("jk"),tglJam(rs.getString("tanggal")),
                        rs.getString("diagnosa"),rs.getBoolean("diagnosa_konfirmasi"),rs.getString("tindakan"),rs.getBoolean("tindakan_konfirmasi"),rs.getString("indikasi_tindakan"),
                        rs.getBoolean("indikasi_tindakan_konfirmasi"),rs.getString("tata_cara"),rs.getBoolean("tata_cara_konfirmasi"),rs.getString("tujuan"),rs.getBoolean("tujuan_konfirmasi"),
                        rs.getString("risiko"),rs.getBoolean("risiko_konfirmasi"),rs.getString("komplikasi"),rs.getBoolean("komplikasi_konfirmasi"),rs.getString("prognosis"),rs.getBoolean("prognosis_konfirmasi"),
                        rs.getString("alternatif_dan_risikonya"),rs.getBoolean("alternatif_konfirmasi"),rs.getString("lain_lain"),rs.getBoolean("lain_lain_konfirmasi"),
                        rs.getString("biaya"),rs.getBoolean("biaya_konfirmasi"),rs.getString("kd_dokter"),rs.getString("nm_dokter"),rs.getString("nip"),rs.getString("nama"),
                        rs.getString("penerima_informasi"),rs.getString("alasan_diwakilkan_penerima_informasi"),rs.getString("jk_penerima_informasi"),rs.getString("tanggal_lahir_penerima_informasi"),
                        rs.getString("umur_penerima_informasi"),rs.getString("alamat_penerima_informasi"),rs.getString("no_hp"),rs.getString("hubungan_penerima_informasi"),rs.getString("pernyataan"),
                        rs.getString("saksi_keluarga"),rs.getString("pemberi_informasi"),rs.getString("jenis_pemberi_informasi")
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
        HubunganDenganPasien.setSelectedIndex(0);
        TglPernyataan.setDate(new Date());
        ChkKejadian.setSelected(true);
        TabRawat.setSelectedIndex(0);
        Diagnosa.setText("");
        TindakanKedokteran.setText("");
        IndikasiTindakan.setText("");
        TataCara.setText("");
        Tujuan.setText("");
        Risiko.setText("");
        Komplikasi.setText("");
        Prognosis.setText("");
        AlternatifResiko.setText("");
        LainLain.setText("");
        Biaya.setText("0");
        HubunganDenganPasien.setSelectedIndex(0);
        AlasanDiwakilkan.setText("");
        PenerimaInformasi.setText("");
        AlamatPenerima.setText("");
        TglLahirPenerima.setDate(new Date());
        NoHPPenerima.setText("");
        JKPenerima.setSelectedIndex(0);
        UmurPenerima.setText("");
        KdPerawat.setText("");
        NmPerawat.setText("");
        SaksiKeluarga.setText("");
        muatData=true;
        JenisPemberi.setSelectedIndex(0);
        muatData=false;
        NmPemberi.setText(NmDokter.getText());
        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(persetujuan_penolakan_tindakan.no_pernyataan,3),signed)),0) from persetujuan_penolakan_tindakan where persetujuan_penolakan_tindakan.tanggal between '"+Valid.SetTgl(TglPernyataan.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(TglPernyataan.getSelectedItem()+"")+" 23:59:59' ",
                "PM"+TglPernyataan.getSelectedItem().toString().substring(6,10)+TglPernyataan.getSelectedItem().toString().substring(3,5)+TglPernyataan.getSelectedItem().toString().substring(0,2),3,NoPenyataan);
        TabRawat.setSelectedIndex(0);
        NoPenyataan.requestFocus();
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            NoPenyataan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString()); 
            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            TindakanKedokteran.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            IndikasiTindakan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            TataCara.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            Tujuan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            Risiko.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            Komplikasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            Prognosis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            AlternatifResiko.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            LainLain.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            Biaya.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            KdPerawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            NmPerawat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            PenerimaInformasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),33).toString());
            AlasanDiwakilkan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),34).toString());
            if(tbObat.getValueAt(tbObat.getSelectedRow(),35).toString().equals("L")){
                JKPenerima.setSelectedIndex(0);
            }else{
                JKPenerima.setSelectedIndex(1);
            }
            UmurPenerima.setText(tbObat.getValueAt(tbObat.getSelectedRow(),37).toString());
            AlamatPenerima.setText(tbObat.getValueAt(tbObat.getSelectedRow(),38).toString());
            NoHPPenerima.setText(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString());
            HubunganDenganPasien.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),40).toString());
            SaksiKeluarga.setText(tbObat.getValueAt(tbObat.getSelectedRow(),42).toString());
            muatData=true;
            JenisPemberi.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),44).toString());
            muatData=false;
            NmPemberi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),43).toString());
            Valid.SetTgl2(TglPernyataan,tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            isiJamDariTabel(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Valid.SetTgl2(TglLahirPenerima,tbObat.getValueAt(tbObat.getSelectedRow(),36).toString());
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien, if(pasien.jk='L','LAKI-LAKI','PEREMPUAN') as jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi, "+
                    "concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) asal,TIMESTAMPDIFF(YEAR, pasien.tgl_lahir, CURDATE()) as tahun,"+
                    "pasien.no_tlp,pasien.umur from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel "+
                    "inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec "+
                    "inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab "+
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
                    PenerimaInformasi.setText(rs.getString("nm_pasien"));
                    AlamatPenerima.setText(rs.getString("asal"));
                    TglLahirPenerima.setDate(rs.getDate("tgl_lahir"));
                    NoHPPenerima.setText(rs.getString("no_tlp"));
                    JKPenerima.setSelectedItem(rs.getString("jk"));
                    UmurPenerima.setText(rs.getString("umur"));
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
        runBackground(() ->tampil());
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpersetujuan_penolakan_tindakan());
        BtnHapus.setEnabled(akses.getpersetujuan_penolakan_tindakan());
        BtnEdit.setEnabled(akses.getpersetujuan_penolakan_tindakan());
        BtnEdit.setEnabled(akses.getpersetujuan_penolakan_tindakan());
        if(akses.getjml2()>=1){
            KdDokter.setEditable(false);
            BtnDokter.setEnabled(false);
            KdDokter.setText(akses.getkode());
            NmDokter.setText(Sequel.CariDokter(KdDokter.getText()));
            if(NmDokter.getText().equals("")){
                KdDokter.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan Dokter...!!");
            }
            if((JenisPemberi.getSelectedIndex()==0)&&NmPemberi.getText().trim().equals("")){
                NmPemberi.setText(NmDokter.getText());
            }
        }
        if(TANGGALMUNDUR.equals("no")){
            if(!akses.getkode().equals("Admin Utama")){
                TglPernyataan.setEditable(false);
                TglPernyataan.setEnabled(false);
                ChkKejadian.setEnabled(false);
                Jam.setEnabled(false);
                Menit.setEnabled(false);
                Detik.setEnabled(false);
            }
        }
    }
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from persetujuan_penolakan_tindakan where no_pernyataan=?",1,new String[]{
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
        if(Sequel.mengedittf("persetujuan_penolakan_tindakan","no_pernyataan=?","no_pernyataan=?,no_rawat=?,tanggal=?,diagnosa=?,diagnosa_konfirmasi=?,tindakan=?,tindakan_konfirmasi=?,indikasi_tindakan=?,indikasi_tindakan_konfirmasi=?,tata_cara=?,tata_cara_konfirmasi=?,tujuan=?,tujuan_konfirmasi=?,risiko=?,risiko_konfirmasi=?,komplikasi=?,komplikasi_konfirmasi=?,prognosis=?,prognosis_konfirmasi=?,alternatif_dan_risikonya=?,alternatif_konfirmasi=?,biaya=?,biaya_konfirmasi=?,lain_lain=?,lain_lain_konfirmasi=?,kd_dokter=?,nip=?,penerima_informasi=?,alasan_diwakilkan_penerima_informasi=?,jk_penerima_informasi=?,tanggal_lahir_penerima_informasi=?,umur_penerima_informasi=?,alamat_penerima_informasi=?,no_hp=?,hubungan_penerima_informasi=?,pernyataan=?,saksi_keluarga=?,pemberi_informasi=?,jenis_pemberi_informasi=?",40,new String[]{
                NoPenyataan.getText(),TNoRw.getText(),Valid.SetTgl(TglPernyataan.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),Diagnosa.getText(),"false",TindakanKedokteran.getText(),"false",
                IndikasiTindakan.getText(),"false",TataCara.getText(),"false",Tujuan.getText(),"false",Risiko.getText(),"false",Komplikasi.getText(),"false",Prognosis.getText(), 
                "false",AlternatifResiko.getText(),"false",Biaya.getText(),"false",LainLain.getText(),"false",KdDokter.getText(),KdPerawat.getText(),PenerimaInformasi.getText(),
                AlasanDiwakilkan.getText(),JKPenerima.getSelectedItem().toString().substring(0,1),Valid.SetTgl(TglLahirPenerima.getSelectedItem()+""),UmurPenerima.getText(),
                AlamatPenerima.getText(),NoHPPenerima.getText(),HubunganDenganPasien.getSelectedItem().toString(),"Belum Dikonfirmasi",SaksiKeluarga.getText(),NmPemberi.getText(),JenisPemberi.getSelectedItem().toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
               runBackground(() ->tampil());
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
    
    private void isPhoto(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(430,HEIGHT));
            FormPhoto.setVisible(true);  
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){    
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormPhoto.setVisible(false);  
            ChkAccor.setVisible(true);
        }
    }

    private void panggilPhoto() {
        if(FormPhoto.isVisible()==true){
            lokasifile="";
            try {
                ps=koneksi.prepareStatement("select bukti_persetujuan_penolakan_tindakan_penerimainformasi.photo from bukti_persetujuan_penolakan_tindakan_penerimainformasi where bukti_persetujuan_penolakan_tindakan_penerimainformasi.no_pernyataan=?");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        if(rs.getString("photo").equals("")||rs.getString("photo").equals("-")){
                            lokasifile="";
                        }else{
                            lokasifile=rs.getString("photo");
                        }  
                    }else{
                        lokasifile="";
                    }
                } catch (Exception e) {
                    lokasifile="";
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

            jamFoto1=waktuBukti("bukti_persetujuan_penolakan_tindakan_penerimainformasi",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            jamFoto2=waktuBukti("bukti_persetujuan_penolakan_tindakan_saksikeluarga",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            lokasifile2="";
            try {
                ps=koneksi.prepareStatement("select bukti_persetujuan_penolakan_tindakan_saksikeluarga.photo from bukti_persetujuan_penolakan_tindakan_saksikeluarga where bukti_persetujuan_penolakan_tindakan_saksikeluarga.no_pernyataan=?");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        if(rs.getString("photo").equals("")||rs.getString("photo").equals("-")){
                            lokasifile2="";
                        }else{
                            lokasifile2=rs.getString("photo");
                        }  
                    }else{
                        lokasifile2="";
                    }
                } catch (Exception e) {
                    lokasifile2="";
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
            
            if(TabData.getSelectedIndex()==0){
                if(lokasifile.equals("")){
                    LoadHTML2.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
                }else{
                    LoadHTML2.setText("<html><body><center><img src='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile+"' alt='photo' width='450' height='550'/>"+captionJam(jamFoto1)+"</center></body></html>");
                } 
            }else{
                if(lokasifile2.equals("")){
                    LoadHTML3.setText("<html><body><center><br><br><font face='tahoma' size='2' color='#434343'>Kosong</font></center></body></html>");
                }else{
                    LoadHTML3.setText("<html><body><center><img src='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/persetujuantindakan/"+lokasifile2+"' alt='photo' width='450' height='550'/>"+captionJam(jamFoto2)+"</center></body></html>");
                } 
            }
        }
    }
    
    /** "yyyy-MM-dd HH:mm:ss.0" (kolom datetime) -> "yyyy-MM-dd HH:mm:ss" agar tabel tidak menampilkan pecahan detik. */
    private String tglJam(String tanggal){
        if(tanggal==null){
            return null;
        }
        return tanggal.length()>19?tanggal.substring(0,19):tanggal;
    }

    /** Jam berjalan (real time) selama kotak "kejadian" dicentang; bila tidak, jam diisi manual. */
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

                Date now = Calendar.getInstance().getTime();

                if(ChkKejadian.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkKejadian.isSelected()==false){
                    nilai_jam =Jam.getSelectedIndex();
                    nilai_menit =Menit.getSelectedIndex();
                    nilai_detik =Detik.getSelectedIndex();
                }

                if (nilai_jam <= 9) {
                    nol_jam = "0";
                }
                if (nilai_menit <= 9) {
                    nol_menit = "0";
                }
                if (nilai_detik <= 9) {
                    nol_detik = "0";
                }
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                Jam.setSelectedItem(jam);
                Menit.setSelectedItem(menit);
                Detik.setSelectedItem(detik);
            }
        };
        new Timer(1000, taskPerformer).start();
    }

    /** Isi Jam/Menit/Detik dari nilai kolom Tanggal tabel ("yyyy-MM-dd HH:mm:ss"); data lama (tanggal saja) -> 00:00:00. */
    private void isiJamDariTabel(String tanggal){
        ChkKejadian.setSelected(false);
        String jamTeks="00",menitTeks="00",detikTeks="00";
        try {
            if(tanggal.length()>=19){
                jamTeks=tanggal.substring(11,13);
                menitTeks=tanggal.substring(14,16);
                detikTeks=tanggal.substring(17,19);
            }
        } catch (Exception e) {
            jamTeks="00";menitTeks="00";detikTeks="00";
        }
        Jam.setSelectedItem(jamTeks);
        Menit.setSelectedItem(menitTeks);
        Detik.setSelectedItem(detikTeks);
    }

    /** Jam pada foto di panel: hanya bila foto bukti punya catatan waktu. */
    private String captionJam(String waktu){
        if(waktu==null||waktu.trim().equals("")){
            return "";
        }
        return "<br><font face='tahoma' size='2' color='#434343'>Tgl/Jam : "+waktu+"</font>";
    }

    /** Tanggal & jam pada surat sendiri (kolom tanggal bertipe datetime), "" bila yang tersimpan hanya tanggal. */
    private String waktuSurat(String nopernyataan) {
        String hasil="";
        try {
            PreparedStatement psw=koneksi.prepareStatement("select if(time(persetujuan_penolakan_tindakan.tanggal)='00:00:00','',date_format(persetujuan_penolakan_tindakan.tanggal,'%d-%m-%Y %H:%i:%s')) from persetujuan_penolakan_tindakan where persetujuan_penolakan_tindakan.no_pernyataan=?");
            try {
                psw.setString(1,nopernyataan);
                ResultSet rsw=psw.executeQuery();
                if(rsw.next()){
                    hasil=rsw.getString(1)==null?"":rsw.getString(1);
                }
                rsw.close();
            } finally {
                psw.close();
            }
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
        return hasil;
    }

    /** Jam untuk surat cetak: jam foto bukti bila ada, selain itu jam pada surat. */
    private String waktuCetak(String tabel,String nopernyataan) {
        String hasil=waktuBukti(tabel,nopernyataan);
        if(hasil.equals("")){
            hasil=waktuSurat(nopernyataan);
        }
        return hasil;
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
