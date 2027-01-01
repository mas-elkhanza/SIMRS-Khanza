/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fungsi.BackgroundMusic;
import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.UUID;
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
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;
import laporan.DlgCariICD9;
import laporan.DlgCariPenyakit;

/**
 *
 * @author perpustakaan
 */
public final class SatuSehatRujukanKeluar extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeKriteria,tabModeFaskes;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,urutan=0;
    private ApiSatuSehatRujukan api=new ApiSatuSehatRujukan();
    private String json="",idorganisasi="",idtaskkriteria="",idtaskfaskes="",idcareplan="",idcondition="",jsonkriteria="",diagnosakriteria="",pencarianfaskes="",idtasktunggu="",diagnosatunggu="",alarm="";
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode kuesioner;
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false,otomatis = false;
    private Timer timerJam;
    private DlgCariDokter dokter;
    private DlgCariPenyakit penyakit;
    private DlgCariICD9 prosedur;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public SatuSehatRujukanKeluar(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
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

        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Jenis","Tanggal","Kode Diagnosa","Nama Diagnosa",
            "Dokter Perujuk","Kelompok Layanan","Faskes Tujuan","No.Rujukan Nasional","ID Service Request","Status",
            "Jawaban","Respon(Menit)"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(120);
            }else if(i==5){
                column.setPreferredWidth(81);
            }else if(i==6){
                column.setPreferredWidth(180);
            }else if(i==7){
                column.setPreferredWidth(160);
            }else if(i==8){
                column.setPreferredWidth(200);
            }else if(i==9){
                column.setPreferredWidth(180);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(220);
            }else if(i==12){
                column.setPreferredWidth(70);
            }else if(i==13){
                column.setPreferredWidth(85);
            }else if(i==14){
                column.setPreferredWidth(75);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeKriteria=new DefaultTableModel(null,new Object[]{
            "P","Link ID","Kriteria Rujukan","Tipe","Prosedur ICD-9-CM","ID Grup","Grup"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return (colIndex==0)||((colIndex==4)&&(!getValueAt(rowIndex,3).toString().equals("boolean")));
            }
            Class[] types = new Class[] {
                java.lang.Boolean.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,
                java.lang.Object.class,java.lang.Object.class
            };
            @Override
            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        };
        tbKriteria.setModel(tabModeKriteria);
        tbKriteria.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKriteria.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 7; i++) {
            TableColumn column = tbKriteria.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(75);
            }else if(i==2){
                column.setPreferredWidth(300);
            }else if(i==3){
                column.setPreferredWidth(50);
            }else if(i==4){
                column.setPreferredWidth(102);
            }else if(i==5){
                column.setPreferredWidth(60);
            }else if(i==6){
                column.setPreferredWidth(160);
            }
        }
        tbKriteria.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeFaskes=new DefaultTableModel(null,new Object[]{
            "P","ID Faskes","Kode BPJS","Kode Kemenkes","Nama Faskes","Strata","Jarak(Km)",
            "Tempat Tidur","ID Task","Jawaban","Catatan"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return colIndex==0;
            }
            Class[] types = new Class[] {
                java.lang.Boolean.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,
                java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,
                java.lang.Object.class
            };
            @Override
            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        };
        tbFaskes.setModel(tabModeFaskes);
        tbFaskes.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbFaskes.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbFaskes.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(86);
            }else if(i==4){
                column.setPreferredWidth(200);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(58);
            }else if(i==7){
                column.setPreferredWidth(200);
            }else if(i==8){
                column.setPreferredWidth(220);
            }else if(i==9){
                column.setPreferredWidth(85);
            }else if(i==10){
                column.setPreferredWidth(200);
            }
        }
        tbFaskes.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        NoAmbulans.setDocument(new batasInput((byte)20).getKata(NoAmbulans));
        Keterangan.setDocument(new batasInput((int)500).getKata(Keterangan));
        Instruksi.setDocument(new batasInput((int)500).getKata(Instruksi));

        try {
            idorganisasi=koneksiDB.IDSATUSEHAT();
            alarm=koneksiDB.ALARMRSISRUTE();
            if(alarm==null){
                alarm="yes";
            }
        } catch (Exception e) {
            System.out.println("E : "+e);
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
        jPopupMenu1 = new widget.PopupMenu();
        MnResumeKlinis = new widget.MenuItem();
        MnAmbilNomor = new widget.MenuItem();
        MnBukaRujukan = new widget.MenuItem();
        MnRekap = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel1 = new widget.Label();
        TNoRw = new widget.TextBox();
        TNoRM = new widget.TextBox();
        TPasien = new widget.TextBox();
        jLabel2 = new widget.Label();
        Jenis = new widget.TextBox();
        jLabel3 = new widget.Label();
        Status = new widget.TextBox();
        jLabel4 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel5 = new widget.Label();
        IDDokter = new widget.TextBox();
        jLabel6 = new widget.Label();
        IDEncounter = new widget.TextBox();
        jLabel7 = new widget.Label();
        IDPasien = new widget.TextBox();
        jLabel8 = new widget.Label();
        KdPenyakit = new widget.TextBox();
        NmPenyakit = new widget.TextBox();
        BtnDiagnosa = new widget.Button();
        jLabel9 = new widget.Label();
        KelompokLayanan = new widget.ComboBox();
        jLabel10 = new widget.Label();
        LayananTujuan = new widget.ComboBox();
        jLabel11 = new widget.Label();
        ScrollKriteria = new widget.ScrollPane();
        tbKriteria = new widget.Table();
        BtnKriteria = new widget.Button();
        BtnProsedur = new widget.Button();
        jLabel12 = new widget.Label();
        Propinsi = new widget.ComboBox();
        jLabel13 = new widget.Label();
        Kabupaten = new widget.ComboBox();
        jLabel14 = new widget.Label();
        ScrollFaskes = new widget.ScrollPane();
        tbFaskes = new widget.Table();
        BtnFaskes = new widget.Button();
        BtnPermintaan = new widget.Button();
        BtnJawaban = new widget.Button();
        BtnBatalkan = new widget.Button();
        jLabel15 = new widget.Label();
        Transportasi = new widget.ComboBox();
        jLabel16 = new widget.Label();
        NoAmbulans = new widget.TextBox();
        jLabel17 = new widget.Label();
        TenagaMedis = new widget.ComboBox();
        jLabel18 = new widget.Label();
        Keterangan = new widget.TextBox();
        jLabel19 = new widget.Label();
        Instruksi = new widget.TextBox();
        jLabelInfo = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel20 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        CmbStatus = new widget.ComboBox();
        jLabel25 = new widget.Label();
        CmbJenis = new widget.ComboBox();
        jLabel24 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel22 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel23 = new widget.Label();
        LCount = new widget.Label();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnEdit = new widget.Button();
        BtnHapus = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnResumeKlinis.setBackground(new java.awt.Color(255, 255, 254));
        MnResumeKlinis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnResumeKlinis.setForeground(new java.awt.Color(50, 50, 50));
        MnResumeKlinis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnResumeKlinis.setText("Surat Pengantar & Resume Klinis");
        MnResumeKlinis.setName("MnResumeKlinis"); // NOI18N
        MnResumeKlinis.setPreferredSize(new java.awt.Dimension(250, 28));
        MnResumeKlinis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnResumeKlinisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnResumeKlinis);

        MnAmbilNomor.setBackground(new java.awt.Color(255, 255, 254));
        MnAmbilNomor.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnAmbilNomor.setForeground(new java.awt.Color(50, 50, 50));
        MnAmbilNomor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnAmbilNomor.setText("Ambil No.Rujukan Nasional");
        MnAmbilNomor.setName("MnAmbilNomor"); // NOI18N
        MnAmbilNomor.setPreferredSize(new java.awt.Dimension(250, 28));
        MnAmbilNomor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnAmbilNomorActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnAmbilNomor);

        MnBukaRujukan.setBackground(new java.awt.Color(255, 255, 254));
        MnBukaRujukan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnBukaRujukan.setForeground(new java.awt.Color(50, 50, 50));
        MnBukaRujukan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnBukaRujukan.setText("Lanjutkan Proses Rujukan");
        MnBukaRujukan.setName("MnBukaRujukan"); // NOI18N
        MnBukaRujukan.setPreferredSize(new java.awt.Dimension(250, 28));
        MnBukaRujukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnBukaRujukanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnBukaRujukan);

        MnRekap.setBackground(new java.awt.Color(255, 255, 254));
        MnRekap.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRekap.setForeground(new java.awt.Color(50, 50, 50));
        MnRekap.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRekap.setText("Rekap Respon Rujukan");
        MnRekap.setName("MnRekap"); // NOI18N
        MnRekap.setPreferredSize(new java.awt.Dimension(250, 28));
        MnRekap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRekapActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnRekap);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rujukan IGD & Rawat Inap Satu Sehat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.setPreferredSize(new java.awt.Dimension(457, 480));
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setPreferredSize(new java.awt.Dimension(102, 480));
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBorder(null);
        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(750, 708));
        FormInput.setLayout(null);

        jLabel1.setText("No.Rawat :");
        jLabel1.setName("jLabel1"); // NOI18N
        FormInput.add(jLabel1);
        jLabel1.setBounds(0, 10, 120, 23);

        TNoRw.setEditable(false);
        TNoRw.setBackground(new java.awt.Color(245, 250, 240));
        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        FormInput.add(TNoRw);
        TNoRw.setBounds(124, 10, 125, 23);

        TNoRM.setEditable(false);
        TNoRM.setBackground(new java.awt.Color(245, 250, 240));
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(251, 10, 90, 23);

        TPasien.setEditable(false);
        TPasien.setBackground(new java.awt.Color(245, 250, 240));
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(343, 10, 391, 23);

        jLabel2.setText("Jenis Rujukan :");
        jLabel2.setName("jLabel2"); // NOI18N
        FormInput.add(jLabel2);
        jLabel2.setBounds(0, 40, 120, 23);

        Jenis.setEditable(false);
        Jenis.setBackground(new java.awt.Color(245, 250, 240));
        Jenis.setHighlighter(null);
        Jenis.setName("Jenis"); // NOI18N
        FormInput.add(Jenis);
        Jenis.setBounds(124, 40, 125, 23);

        jLabel3.setText("Status :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(254, 40, 60, 23);

        Status.setEditable(false);
        Status.setBackground(new java.awt.Color(245, 250, 240));
        Status.setHighlighter(null);
        Status.setName("Status"); // NOI18N
        FormInput.add(Status);
        Status.setBounds(318, 40, 416, 23);

        jLabel4.setText("Dokter Perujuk :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 70, 120, 23);

        KdDokter.setEditable(false);
        KdDokter.setBackground(new java.awt.Color(245, 250, 240));
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(124, 70, 100, 23);

        NmDokter.setEditable(false);
        NmDokter.setBackground(new java.awt.Color(245, 250, 240));
        NmDokter.setHighlighter(null);
        NmDokter.setName("NmDokter"); // NOI18N
        FormInput.add(NmDokter);
        NmDokter.setBounds(226, 70, 210, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('1');
        BtnDokter.setToolTipText("Alt+1");
        BtnDokter.setName("BtnDokter"); // NOI18N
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
        BtnDokter.setBounds(438, 70, 28, 23);

        jLabel5.setText("ID Dokter :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(470, 70, 74, 23);

        IDDokter.setEditable(false);
        IDDokter.setBackground(new java.awt.Color(245, 250, 240));
        IDDokter.setHighlighter(null);
        IDDokter.setName("IDDokter"); // NOI18N
        FormInput.add(IDDokter);
        IDDokter.setBounds(548, 70, 186, 23);

        jLabel6.setText("ID Encounter :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput.add(jLabel6);
        jLabel6.setBounds(0, 100, 120, 23);

        IDEncounter.setEditable(false);
        IDEncounter.setBackground(new java.awt.Color(245, 250, 240));
        IDEncounter.setHighlighter(null);
        IDEncounter.setName("IDEncounter"); // NOI18N
        FormInput.add(IDEncounter);
        IDEncounter.setBounds(124, 100, 342, 23);

        jLabel7.setText("ID Pasien :");
        jLabel7.setName("jLabel7"); // NOI18N
        FormInput.add(jLabel7);
        jLabel7.setBounds(470, 100, 74, 23);

        IDPasien.setEditable(false);
        IDPasien.setBackground(new java.awt.Color(245, 250, 240));
        IDPasien.setHighlighter(null);
        IDPasien.setName("IDPasien"); // NOI18N
        FormInput.add(IDPasien);
        IDPasien.setBounds(548, 100, 186, 23);

        jLabel8.setText("Diagnosa Rujukan :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(0, 130, 120, 23);

        KdPenyakit.setEditable(false);
        KdPenyakit.setBackground(new java.awt.Color(245, 250, 240));
        KdPenyakit.setHighlighter(null);
        KdPenyakit.setName("KdPenyakit"); // NOI18N
        FormInput.add(KdPenyakit);
        KdPenyakit.setBounds(124, 130, 80, 23);

        NmPenyakit.setEditable(false);
        NmPenyakit.setBackground(new java.awt.Color(245, 250, 240));
        NmPenyakit.setHighlighter(null);
        NmPenyakit.setName("NmPenyakit"); // NOI18N
        FormInput.add(NmPenyakit);
        NmPenyakit.setBounds(206, 130, 498, 23);

        BtnDiagnosa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDiagnosa.setMnemonic('2');
        BtnDiagnosa.setToolTipText("Alt+2");
        BtnDiagnosa.setName("BtnDiagnosa"); // NOI18N
        BtnDiagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDiagnosaActionPerformed(evt);
            }
        });
        BtnDiagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(BtnDiagnosa);
        BtnDiagnosa.setBounds(706, 130, 28, 23);

        jLabel9.setText("Kelompok Layanan :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 160, 120, 23);

        KelompokLayanan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " ", "TK000563 - Kelompok Layanan Jantung dan Pembuluh Darah", "TK000564 - Kelompok Layanan Paru-Pernapasan", "TK000565 - Kelompok Layanan Uronefro-Ginjal", "TK000566 - Kelompok Layanan Neonatus", "TK000567 - Kelompok Layanan Neoplasma", "TK000568 - Kelompok Layanan Ibu dan Ginekologi", "TK000569 - Kelompok Layanan Muskuloskeletal dan Jaringan Lunak", "TK000570 - Kelompok Layanan THT", "TK000571 - Kelompok Layanan Mata", "TK000572 - Kelompok Layanan Kulit dan Kelamin", "TK000573 - Kelompok Layanan Saraf Neurosain", "TK000574 - Kelompok Layanan Infeksi dan Parasit", "TK000575 - Kelompok Layanan Pencernaan dan Hepatobiliar", "TK000576 - Kelompok Layanan Hematologi", "TK000577 - Kelompok Layanan Alergi dan Rhematologi", "TK000578 - Kelompok Layanan Rekonstruksi dan Estetika", "TK000579 - Kelompok Layanan Keracunan", "TK000580 - Kelompok Layanan Endocrine, Nutrition, dan Metabolik", "TK000581 - Kelompok Layanan Luka Bakar - Burn", "TK000582 - Kelompok Layanan Trauma", "TK000583 - Kelompok Layanan Jiwa", "TK000584 - Kelompok Layanan Gigi dan Mulut", "TK000585 - Kelompok Layanan Forensik", "TK000586 - Kelompok Layanan Rehabilitasi" }));
        KelompokLayanan.setName("KelompokLayanan"); // NOI18N
        KelompokLayanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelompokLayananKeyPressed(evt);
            }
        });
        FormInput.add(KelompokLayanan);
        KelompokLayanan.setBounds(124, 160, 610, 23);

        jLabel10.setText("Layanan Tujuan :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 190, 120, 23);

        LayananTujuan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " ", "LY007 - Gawat Darurat", "LY001 - Umum - Pelayanan medik dasar/umum", "LY010 - Spesialis - Penyakit dalam", "LY011 - Spesialis - Kesehatan anak", "LY012 - Spesialis - Bedah", "LY013 - Spesialis - Obstetri dan ginekologi", "LY014 - Anestesi", "LY015 - Radiologi", "LY018 - Rehabilitasi Medik", "LY019 - Spesialis - Mata", "LY020 - Spesialis - Paru", "LY021 - Spesialis - Kulit dan Kelamin", "LY022 - Spesialis - Kedokteran Jiwa/Psikiatri", "LY023 - Spesialis - Orthopedi", "LY024 - Spesialis - THT-KL", "LY025 - Spesialis - Saraf", "LY026 - Spesialis - Jantung dan Pembuluh Darah", "LY028 - Spesialis - Urologi", "LY644 - Spesialis - Emergensi" }));
        LayananTujuan.setName("LayananTujuan"); // NOI18N
        LayananTujuan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LayananTujuanKeyPressed(evt);
            }
        });
        FormInput.add(LayananTujuan);
        LayananTujuan.setBounds(124, 190, 610, 23);

        jLabel11.setText("Kriteria Rujukan :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 220, 120, 23);

        ScrollKriteria.setName("ScrollKriteria"); // NOI18N
        ScrollKriteria.setOpaque(true);

        tbKriteria.setToolTipText("Silahkan centang kriteria sebagai alasan rujukan");
        tbKriteria.setName("tbKriteria"); // NOI18N
        tbKriteria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbKriteriaMouseClicked(evt);
            }
        });
        ScrollKriteria.setViewportView(tbKriteria);
        FormInput.add(ScrollKriteria);
        ScrollKriteria.setBounds(124, 220, 580, 95);

        BtnKriteria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnKriteria.setMnemonic('3');
        BtnKriteria.setToolTipText("Alt+3 : Ambil Kriteria Rujukan");
        BtnKriteria.setName("BtnKriteria"); // NOI18N
        BtnKriteria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKriteriaActionPerformed(evt);
            }
        });
        BtnKriteria.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKriteriaKeyPressed(evt);
            }
        });
        FormInput.add(BtnKriteria);
        BtnKriteria.setBounds(706, 220, 28, 23);

        BtnProsedur.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnProsedur.setMnemonic('4');
        BtnProsedur.setToolTipText("Alt+4 : Pilih Prosedur");
        BtnProsedur.setName("BtnProsedur"); // NOI18N
        BtnProsedur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnProsedurActionPerformed(evt);
            }
        });
        BtnProsedur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnProsedurKeyPressed(evt);
            }
        });
        FormInput.add(BtnProsedur);
        BtnProsedur.setBounds(706, 246, 28, 23);

        jLabel12.setText("Provinsi Tujuan :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 320, 120, 23);

        Propinsi.setName("Propinsi"); // NOI18N
        Propinsi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                PropinsiItemStateChanged(evt);
            }
        });
        Propinsi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PropinsiKeyPressed(evt);
            }
        });
        FormInput.add(Propinsi);
        Propinsi.setBounds(124, 320, 232, 23);

        jLabel13.setText("Kabupaten/Kota :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(360, 320, 100, 23);

        Kabupaten.setName("Kabupaten"); // NOI18N
        Kabupaten.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KabupatenKeyPressed(evt);
            }
        });
        FormInput.add(Kabupaten);
        Kabupaten.setBounds(464, 320, 240, 23);

        jLabel14.setText("Faskes Tersedia :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(0, 350, 120, 23);

        ScrollFaskes.setName("ScrollFaskes"); // NOI18N
        ScrollFaskes.setOpaque(true);

        tbFaskes.setToolTipText("Silahkan centang faskes yang mau dimintai persetujuan");
        tbFaskes.setName("tbFaskes"); // NOI18N
        ScrollFaskes.setViewportView(tbFaskes);
        FormInput.add(ScrollFaskes);
        ScrollFaskes.setBounds(124, 350, 580, 170);

        BtnFaskes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnFaskes.setMnemonic('5');
        BtnFaskes.setToolTipText("Alt+5 : Cari Faskes Rujukan");
        BtnFaskes.setName("BtnFaskes"); // NOI18N
        BtnFaskes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFaskesActionPerformed(evt);
            }
        });
        BtnFaskes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnFaskesKeyPressed(evt);
            }
        });
        FormInput.add(BtnFaskes);
        BtnFaskes.setBounds(706, 350, 28, 23);

        BtnPermintaan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnPermintaan.setMnemonic('6');
        BtnPermintaan.setText("Kirim Permintaan");
        BtnPermintaan.setToolTipText("Alt+6 : Kirim permintaan rujukan ke faskes yang dicentang");
        BtnPermintaan.setName("BtnPermintaan"); // NOI18N
        BtnPermintaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPermintaanActionPerformed(evt);
            }
        });
        BtnPermintaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPermintaanKeyPressed(evt);
            }
        });
        FormInput.add(BtnPermintaan);
        BtnPermintaan.setBounds(124, 525, 160, 23);

        BtnJawaban.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/refresh.png"))); // NOI18N
        BtnJawaban.setMnemonic('7');
        BtnJawaban.setText("Cek Jawaban");
        BtnJawaban.setToolTipText("Alt+7 : Cek jawaban faskes tujuan");
        BtnJawaban.setName("BtnJawaban"); // NOI18N
        BtnJawaban.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnJawabanActionPerformed(evt);
            }
        });
        BtnJawaban.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnJawabanKeyPressed(evt);
            }
        });
        FormInput.add(BtnJawaban);
        BtnJawaban.setBounds(289, 525, 130, 23);

        BtnBatalkan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnBatalkan.setMnemonic('8');
        BtnBatalkan.setText("Batalkan Permintaan");
        BtnBatalkan.setToolTipText("Alt+8 : Batalkan permintaan yang dicentang");
        BtnBatalkan.setName("BtnBatalkan"); // NOI18N
        BtnBatalkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalkanActionPerformed(evt);
            }
        });
        BtnBatalkan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalkanKeyPressed(evt);
            }
        });
        FormInput.add(BtnBatalkan);
        BtnBatalkan.setBounds(424, 525, 170, 23);

        jLabel15.setText("Transportasi :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 555, 120, 23);

        Transportasi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "49122002 - Ambulance", "1285128001 - Emergency and resuscitation ambulance", "465341007 - Automobile ambulance", "71783008 - Car", "90748009 - Motorcycle", "74964007 - Other" }));
        Transportasi.setName("Transportasi"); // NOI18N
        Transportasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TransportasiKeyPressed(evt);
            }
        });
        FormInput.add(Transportasi);
        Transportasi.setBounds(124, 555, 330, 23);

        jLabel16.setText("No.Reg.Ambulans :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(458, 555, 106, 23);

        NoAmbulans.setName("NoAmbulans"); // NOI18N
        NoAmbulans.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoAmbulansKeyPressed(evt);
            }
        });
        FormInput.add(NoAmbulans);
        NoAmbulans.setBounds(568, 555, 166, 23);

        jLabel17.setText("Tenaga Medis :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(0, 585, 120, 23);

        TenagaMedis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "158965000 - Medical practitioner", "106289002 - Dentist", "224535009 - Registered nurse", "309453006 - Registered midwife" }));
        TenagaMedis.setName("TenagaMedis"); // NOI18N
        TenagaMedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TenagaMedisKeyPressed(evt);
            }
        });
        FormInput.add(TenagaMedis);
        TenagaMedis.setBounds(124, 585, 330, 23);

        jLabel18.setText("Keterangan :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(0, 615, 120, 23);

        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        FormInput.add(Keterangan);
        Keterangan.setBounds(124, 615, 610, 23);

        jLabel19.setText("Instruksi Pasien :");
        jLabel19.setName("jLabel19"); // NOI18N
        FormInput.add(jLabel19);
        jLabel19.setBounds(0, 645, 120, 23);

        Instruksi.setName("Instruksi"); // NOI18N
        Instruksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InstruksiKeyPressed(evt);
            }
        });
        FormInput.add(Instruksi);
        Instruksi.setBounds(124, 645, 610, 23);

        jLabelInfo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelInfo.setText("1. Ambil kriteria, 2. Cari faskes, 3. Kirim permintaan, 4. Cek jawaban, 5. Centang faskes yang menerima, 6. Simpan. Batas jawaban faskes 15 menit");
        jLabelInfo.setName("jLabelInfo"); // NOI18N
        FormInput.add(jLabelInfo);
        jLabelInfo.setBounds(124, 675, 622, 23);
        scrollInput.setViewportView(FormInput);
        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);
        TabRawat.addTab("Input Rujukan", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diganti, dihapus ataupun dicetak");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbObatKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbObat);
        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel20.setText("Tanggal :");
        jLabel20.setName("jLabel20"); // NOI18N
        jLabel20.setPreferredSize(new java.awt.Dimension(52, 23));
        panelGlass9.add(jLabel20);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel24.setText("Jenis :");
        jLabel24.setName("jLabel24"); // NOI18N
        jLabel24.setPreferredSize(new java.awt.Dimension(38, 23));
        panelGlass9.add(jLabel24);

        CmbJenis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "IGD", "Ranap" }));
        CmbJenis.setName("CmbJenis"); // NOI18N
        CmbJenis.setPreferredSize(new java.awt.Dimension(72, 23));
        panelGlass9.add(CmbJenis);

        jLabel25.setText("Status :");
        jLabel25.setName("jLabel25"); // NOI18N
        jLabel25.setPreferredSize(new java.awt.Dimension(44, 23));
        panelGlass9.add(jLabel25);

        CmbStatus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Belum Dikirim", "Menunggu", "Diterima", "Ditolak", "Tidak Dijawab", "Dibatalkan", "Terkirim" }));
        CmbStatus.setName("CmbStatus"); // NOI18N
        CmbStatus.setPreferredSize(new java.awt.Dimension(108, 23));
        panelGlass9.add(CmbStatus);

        jLabel22.setText("Key Word :");
        jLabel22.setName("jLabel22"); // NOI18N
        jLabel22.setPreferredSize(new java.awt.Dimension(59, 23));
        panelGlass9.add(jLabel22);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(160, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('9');
        BtnCari.setToolTipText("Alt+9");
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

        jLabel23.setText("Record :");
        jLabel23.setName("jLabel23"); // NOI18N
        jLabel23.setPreferredSize(new java.awt.Dimension(47, 23));
        panelGlass9.add(jLabel23);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(LCount);
        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);
        TabRawat.addTab("Data Rujukan", internalFrame3);
        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S : Kirim rujukan ke faskes yang sudah menerima");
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

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        int pilih=getPilihan();
        if(cekData()==false){
            return;
        }else if(pilih== -1){
            JOptionPane.showMessageDialog(null,"Silahkan centang satu saja faskes yang jawabannya Diterima..!!");
            tbFaskes.requestFocus();
        }else if(idcareplan.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, rencana rujukan belum terkirim. Silahkan kirim permintaan dulu ke faskes tujuan..!!");
        }else if(getKode(LayananTujuan).equals("")){
            Valid.textKosong(LayananTujuan,"Layanan Tujuan");
        }else if(Keterangan.getText().trim().equals("")){
            Valid.textKosong(Keterangan,"Keterangan");
        }else if(Instruksi.getText().trim().equals("")){
            Valid.textKosong(Instruksi,"Instruksi Pasien");
        }else{
            int reply = JOptionPane.showConfirmDialog(rootPane,"Rujukan akan dikirim ke "+tbFaskes.getValueAt(pilih,4).toString()+". Data yang mau dikirim sudah benar..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                runBackground(() ->kirimRujukan(pilih));
            }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(TNoRw.getText().equals("")){
            emptTeks();
            TabRawat.setSelectedIndex(0);
        }else{
            setNoRm(TNoRw.getText(),Jenis.getText());
            //kuesioner kriteria tetap ada karena hanya diberikan sekali oleh Satu Sehat, yang dikosongkan isiannya
            for(i=0;i<tbKriteria.getRowCount();i++){
                tbKriteria.setValueAt(false,i,0);
                tbKriteria.setValueAt("",i,4);
            }
            KelompokLayanan.setSelectedIndex(0);
            if(Jenis.getText().equals("Ranap")){
                LayananTujuan.setSelectedIndex(0);
            }
            Transportasi.setSelectedIndex(0);
            TenagaMedis.setSelectedIndex(0);
            NoAmbulans.setText("");
            Keterangan.setText("");
            Instruksi.setText("");
        }
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(TabRawat.getSelectedIndex()==0){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus di Data Rujukan..!!");
            TabRawat.setSelectedIndex(1);
            runBackground(() ->tampil());
        }else if(tbObat.getSelectedRow()!= -1){
            if(!tbObat.getValueAt(tbObat.getSelectedRow(),11).toString().equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, rujukan yang sudah terkirim ke Satu Sehat tidak bisa dihapus..!!");
            }else if(Sequel.cariInteger("select count(satu_sehat_rujukan_keluar_faskes.id_faskes) from satu_sehat_rujukan_keluar_faskes where satu_sehat_rujukan_keluar_faskes.jawaban in ('Menunggu','Diterima') and satu_sehat_rujukan_keluar_faskes.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString())>0){
                JOptionPane.showMessageDialog(null,"Maaf, masih ada permintaan rujukan yang berjalan. Silahkan batalkan dulu permintaan tersebut..!!");
            }else{
                int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data yang mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                if (reply == JOptionPane.YES_OPTION) {
                    String norawat=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
                    if(Sequel.meghapustf("satu_sehat_rujukan_keluar","no_rawat",norawat)==true){
                        tabMode.removeRow(tbObat.getSelectedRow());
                        LCount.setText(""+tabMode.getRowCount());
                        //isian pasien yang datanya dihapus dikembalikan seperti baru dibuka
                        if(TNoRw.getText().equals(norawat)){
                            setNoRm(norawat,Jenis.getText());
                            TabRawat.setSelectedIndex(1);
                        }
                    }
                }
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus..!!");
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        CmbJenis.setSelectedIndex(0);
        CmbStatus.setSelectedIndex(0);
        TabRawat.setSelectedIndex(1);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKriteriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKriteriaActionPerformed
        if(cekData()==true){
            if(Sequel.cariInteger("select count(satu_sehat_rujukan_keluar.no_rawat) from satu_sehat_rujukan_keluar where satu_sehat_rujukan_keluar.status='Terkirim' and satu_sehat_rujukan_keluar.no_rawat=?",TNoRw.getText())>0){
                JOptionPane.showMessageDialog(null,"Maaf, kunjungan ini sudah memiliki rujukan yang terkirim ke Satu Sehat..!!");
            }else if(Sequel.cariInteger("select count(satu_sehat_rujukan_keluar_faskes.id_faskes) from satu_sehat_rujukan_keluar_faskes where satu_sehat_rujukan_keluar_faskes.jawaban in ('Menunggu','Diterima') and satu_sehat_rujukan_keluar_faskes.no_rawat=?",TNoRw.getText())>0){
                JOptionPane.showMessageDialog(null,"Maaf, masih ada permintaan rujukan yang berjalan. Silahkan batalkan dulu permintaan tersebut..!!");
            }else{
                runBackground(() ->ambilKriteria());
            }
        }
    }//GEN-LAST:event_BtnKriteriaActionPerformed

    private void BtnFaskesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFaskesActionPerformed
        if(cekData()==false){
            return;
        }else if(idtaskkriteria.equals("")||(!diagnosakriteria.equals(KdPenyakit.getText()))){
            JOptionPane.showMessageDialog(null,"Silahkan ambil dulu kriteria rujukan sesuai diagnosa..!!");
            BtnKriteria.requestFocus();
        }else if(getKode(KelompokLayanan).equals("")){
            Valid.textKosong(KelompokLayanan,"Kelompok Layanan");
        }else if(cekKriteria()==false){
            tbKriteria.requestFocus();
        }else if(getKode(Propinsi).equals("")){
            Valid.textKosong(Propinsi,"Provinsi Tujuan");
        }else if(getKode(Kabupaten).equals("")){
            Valid.textKosong(Kabupaten,"Kabupaten/Kota Tujuan");
        }else if(adaPermintaan("Menunggu")||adaPermintaan("Diterima")){
            JOptionPane.showMessageDialog(null,"Maaf, masih ada permintaan rujukan yang berjalan. Silahkan batalkan dulu sebelum mencari faskes lain..!!");
        }else{
            runBackground(() ->cariFaskes());
        }
    }//GEN-LAST:event_BtnFaskesActionPerformed

    private void BtnPermintaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPermintaanActionPerformed
        if(cekData()==false){
            return;
        }else if(idtaskfaskes.equals("")||(!pencarianfaskes.equals(getPencarian()))){
            JOptionPane.showMessageDialog(null,"Maaf, isian rujukan berubah atau faskes belum dicari. Silahkan cari dulu faskes rujukan..!!");
            BtnFaskes.requestFocus();
        }else if(getKode(LayananTujuan).equals("")){
            Valid.textKosong(LayananTujuan,"Layanan Tujuan");
        }else{
            int pilih=0;
            for(i=0;i<tbFaskes.getRowCount();i++){
                if(tbFaskes.getValueAt(i,0).toString().equals("true")){
                    if(tbFaskes.getValueAt(i,1).toString().equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, "+tbFaskes.getValueAt(i,4).toString()+" belum memiliki ID Satu Sehat. Silahkan pilih faskes yang lain..!!");
                        return;
                    }else if(tbFaskes.getValueAt(i,9).toString().equals("Menunggu")||tbFaskes.getValueAt(i,9).toString().equals("Diterima")){
                        JOptionPane.showMessageDialog(null,"Maaf, permintaan ke "+tbFaskes.getValueAt(i,4).toString()+" sudah terkirim..!!");
                        return;
                    }
                    pilih++;
                }
            }
            if(pilih==0){
                JOptionPane.showMessageDialog(null,"Silahkan centang dulu faskes yang mau dimintai persetujuan..!!");
                tbFaskes.requestFocus();
            }else if(JOptionPane.showConfirmDialog(rootPane,"Permintaan rujukan akan dikirim ke "+pilih+" faskes. Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                runBackground(() ->kirimPermintaan());
            }
        }
    }//GEN-LAST:event_BtnPermintaanActionPerformed

    private void BtnJawabanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnJawabanActionPerformed
        if(cekData()==true){
            if((adaPermintaan("Menunggu")==false)&&(adaPermintaan("Diterima")==false)&&(adaPermintaan("Tidak Dijawab")==false)){
                JOptionPane.showMessageDialog(null,"Belum ada permintaan rujukan yang terkirim..!!");
            }else{
                runBackground(() ->cekJawaban());
            }
        }
    }//GEN-LAST:event_BtnJawabanActionPerformed

    private void BtnBatalkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalkanActionPerformed
        if(cekData()==true){
            int pilih=0;
            for(i=0;i<tbFaskes.getRowCount();i++){
                if(tbFaskes.getValueAt(i,0).toString().equals("true")&&(tbFaskes.getValueAt(i,9).toString().equals("Menunggu")||tbFaskes.getValueAt(i,9).toString().equals("Diterima")||tbFaskes.getValueAt(i,9).toString().equals("Tidak Dijawab"))){
                    pilih++;
                }
            }
            if(pilih==0){
                JOptionPane.showMessageDialog(null,"Silahkan centang dulu faskes yang permintaannya mau dibatalkan..!!");
            }else if(JOptionPane.showConfirmDialog(rootPane,"Permintaan rujukan ke "+pilih+" faskes akan dibatalkan. Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                runBackground(() ->batalkanPermintaan());
            }
        }
    }//GEN-LAST:event_BtnBatalkanActionPerformed

    private void tbKriteriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbKriteriaMouseClicked
        //kuesioner rawat inap hanya boleh satu kriteria, konfirmasi kegawatdaruratan IGD bisa lebih dari satu
        if((tbKriteria.getSelectedRow()!= -1)&&(tbKriteria.getSelectedColumn()==0)&&Jenis.getText().equals("Ranap")){
            for(i=0;i<tbKriteria.getRowCount();i++){
                if(i!=tbKriteria.getSelectedRow()){
                    tbKriteria.setValueAt(false,i,0);
                }
            }
        }
    }//GEN-LAST:event_tbKriteriaMouseClicked

    private void MnResumeKlinisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnResumeKlinisActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            if(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString().equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, rujukan belum terkirim ke Satu Sehat..!!");
            }else{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                tampilResume(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                this.setCursor(Cursor.getDefaultCursor());
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnResumeKlinisActionPerformed

    private void MnAmbilNomorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnAmbilNomorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            if(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString().equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, rujukan belum terkirim ke Satu Sehat..!!");
            }else{
                int baris=tbObat.getSelectedRow();
                runBackground(() ->ambilNomor(baris));
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan terlebih dahulu...!!!!");
        }
    }//GEN-LAST:event_MnAmbilNomorActionPerformed

    private void MnRekapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRekapActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else{
            tampilRekap();
        }
    }//GEN-LAST:event_MnRekapActionPerformed

    private void MnBukaRujukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnBukaRujukanActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()!= -1){
            setNoRm(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan terlebih dahulu...!!!!");
        }
    }//GEN-LAST:event_MnBukaRujukanActionPerformed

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
                        tampilIDDokter();
                    }
                    BtnDokter.requestFocus();
                    dokter=null;
                }
            });
            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        dokter.isCek();
        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDiagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDiagnosaActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
            return;
        }
        if (penyakit == null || !penyakit.isDisplayable()) {
            penyakit=new DlgCariPenyakit(null,false);
            penyakit.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penyakit.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penyakit.getTable().getSelectedRow()!= -1){
                        KdPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),0).toString());
                        NmPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),1).toString());
                        emptDiagnosa();
                    }
                    BtnDiagnosa.requestFocus();
                    penyakit=null;
                }
            });

            penyakit.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penyakit.dispose();
                    }
                }
            });
            penyakit.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penyakit.setLocationRelativeTo(internalFrame1);
        }
        if (penyakit == null) return;
        if (penyakit.isVisible()) {
            penyakit.toFront();
            return;
        }
        penyakit.isCek();
        penyakit.setVisible(true);
    }//GEN-LAST:event_BtnDiagnosaActionPerformed

    private void BtnProsedurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProsedurActionPerformed
        if((tbKriteria.getSelectedRow()== -1)||tbKriteria.getValueAt(tbKriteria.getSelectedRow(),3).toString().equals("boolean")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu kriteria tindakan medis yang mau diisi prosedurnya..!!");
            tbKriteria.requestFocus();
            return;
        }
        if (prosedur == null || !prosedur.isDisplayable()) {
            prosedur=new DlgCariICD9(null,false);
            prosedur.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            prosedur.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if((prosedur.getTable().getSelectedRow()!= -1)&&(tbKriteria.getSelectedRow()!= -1)){
                        for(i=0;i<tbKriteria.getRowCount();i++){
                            tbKriteria.setValueAt(i==tbKriteria.getSelectedRow(),i,0);
                        }
                        tbKriteria.setValueAt(prosedur.getTable().getValueAt(prosedur.getTable().getSelectedRow(),0).toString(),tbKriteria.getSelectedRow(),4);
                    }
                    BtnProsedur.requestFocus();
                    prosedur=null;
                }
            });

            prosedur.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        prosedur.dispose();
                    }
                }
            });
            prosedur.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            prosedur.setLocationRelativeTo(internalFrame1);
        }
        if (prosedur == null) return;
        if (prosedur.isVisible()) {
            prosedur.toFront();
            return;
        }
        prosedur.isCek();
        prosedur.setVisible(true);
    }//GEN-LAST:event_BtnProsedurActionPerformed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if((tbObat.getSelectedRow()== -1)||(!TNoRw.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()))){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau diganti di Data Rujukan..!!");
            TabRawat.setSelectedIndex(1);
        }else if(Status.getText().startsWith("Terkirim")){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan yang sudah terkirim ke Satu Sehat tidak bisa diganti..!!");
        }else if(Sequel.mengedittf("satu_sehat_rujukan_keluar","no_rawat=?","kd_layanan=?,nm_layanan=?,kd_transportasi=?,nm_transportasi=?,no_ambulans=?,kd_tenaga_medis=?,nm_tenaga_medis=?,keterangan=?,instruksi_pasien=?",10,new String[]{
                getKode(LayananTujuan),getNama(LayananTujuan),getKode(Transportasi),getNama(Transportasi),BridgingLogAPI.teks(NoAmbulans.getText(),20),getKode(TenagaMedis),getNama(TenagaMedis),
                BridgingLogAPI.teks(Keterangan.getText(),500),BridgingLogAPI.teks(Instruksi.getText(),500),TNoRw.getText()
            })==true){
            JOptionPane.showMessageDialog(null,"Data rujukan berhasil diganti. Data ini belum dikirim, silahkan lanjutkan proses rujukannya..!!");
        }
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnHapus,BtnPrint);
        }
    }//GEN-LAST:event_BtnEditKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            getData();
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                getData();
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                getData();
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try{
            htmlContent = new StringBuilder();
            htmlContent.append("<tr class='isi2'>").
                            append("<td valign='top' colspan='15' align='center'>").
                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                append("<font size='2' face='Tahoma'>DATA RUJUKAN IGD DAN RAWAT INAP SATU SEHAT<br><br></font>").
                            append("</td>").
                        append("</tr>").
                        append("<tr class='isi'>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelompok Layanan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Faskes Tujuan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Service Request</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jawaban</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Respon(Menit)</b></td>").
                        append("</tr>");
            for (i = 0; i < tbObat.getRowCount(); i++) {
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
                            append("</tr>");
            }
            LoadHTML.setText(
                "<html>"+
                  "<table width='1900px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                   htmlContent.toString()+
                  "</table>"+
                "</html>"
            );
            htmlContent=null;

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
                    f = new File("DataRujukanSatuSehat.html");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Desktop.getDesktop().browse(f.toURI());
                    break;
                case "Laporan 2 (WPS)":
                    f = new File("DataRujukanSatuSehat.wps");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUKAN IGD DAN RAWAT INAP SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 3 (Excel)":
                    f = new File("DataRujukanSatuSehat.xls");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUKAN IGD DAN RAWAT INAP SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 4 (CSV)":
                    f = new File("DataRujukanSatuSehat.csv");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("\\s+"," ").replaceAll("\\s*</td>\\s*<td[^>]*>\\s*","\";\"").replaceAll("\\s*<tr[^>]*>\\s*<td[^>]*>\\s*","\"").replaceAll("\\s*</td>\\s*</tr>","\"\n").replaceAll("<br>"," ").replaceAll("<[^>]*>","").replaceAll("&nbsp;|&#160;"," ").replaceAll("&lt;","<").replaceAll("&gt;",">").replaceAll("&quot;","\"\"").replaceAll("&amp;","&").trim());
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampil());
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void PropinsiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_PropinsiItemStateChanged
        if(evt.getStateChange()==java.awt.event.ItemEvent.SELECTED){
            tampilKabupaten();
        }
    }//GEN-LAST:event_PropinsiItemStateChanged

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
            Valid.pindah(evt,TCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        Valid.pindah(evt,TNoRw,BtnDiagnosa);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void BtnDiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDiagnosaKeyPressed
        Valid.pindah(evt,BtnDokter,KelompokLayanan);
    }//GEN-LAST:event_BtnDiagnosaKeyPressed

    private void KelompokLayananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelompokLayananKeyPressed
        Valid.pindah(evt,BtnDiagnosa,LayananTujuan);
    }//GEN-LAST:event_KelompokLayananKeyPressed

    private void LayananTujuanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LayananTujuanKeyPressed
        Valid.pindah(evt,KelompokLayanan,BtnKriteria);
    }//GEN-LAST:event_LayananTujuanKeyPressed

    private void BtnKriteriaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKriteriaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKriteriaActionPerformed(null);
        }else{
            Valid.pindah(evt,LayananTujuan,BtnProsedur);
        }
    }//GEN-LAST:event_BtnKriteriaKeyPressed

    private void BtnProsedurKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnProsedurKeyPressed
        Valid.pindah(evt,BtnKriteria,Propinsi);
    }//GEN-LAST:event_BtnProsedurKeyPressed

    private void PropinsiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PropinsiKeyPressed
        Valid.pindah(evt,BtnProsedur,Kabupaten);
    }//GEN-LAST:event_PropinsiKeyPressed

    private void KabupatenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KabupatenKeyPressed
        Valid.pindah(evt,Propinsi,BtnFaskes);
    }//GEN-LAST:event_KabupatenKeyPressed

    private void BtnFaskesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnFaskesKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnFaskesActionPerformed(null);
        }else{
            Valid.pindah(evt,Kabupaten,BtnPermintaan);
        }
    }//GEN-LAST:event_BtnFaskesKeyPressed

    private void BtnPermintaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPermintaanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPermintaanActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnFaskes,BtnJawaban);
        }
    }//GEN-LAST:event_BtnPermintaanKeyPressed

    private void BtnJawabanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnJawabanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnJawabanActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnPermintaan,BtnBatalkan);
        }
    }//GEN-LAST:event_BtnJawabanKeyPressed

    private void BtnBatalkanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalkanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnBatalkanActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnJawaban,Transportasi);
        }
    }//GEN-LAST:event_BtnBatalkanKeyPressed

    private void TransportasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TransportasiKeyPressed
        Valid.pindah(evt,BtnBatalkan,NoAmbulans);
    }//GEN-LAST:event_TransportasiKeyPressed

    private void NoAmbulansKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoAmbulansKeyPressed
        Valid.pindah(evt,Transportasi,TenagaMedis);
    }//GEN-LAST:event_NoAmbulansKeyPressed

    private void TenagaMedisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TenagaMedisKeyPressed
        Valid.pindah(evt,NoAmbulans,Keterangan);
    }//GEN-LAST:event_TenagaMedisKeyPressed

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        Valid.pindah(evt,TenagaMedis,Instruksi);
    }//GEN-LAST:event_KeteranganKeyPressed

    private void InstruksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InstruksiKeyPressed
        Valid.pindah(evt,Keterangan,BtnSimpan);
    }//GEN-LAST:event_InstruksiKeyPressed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,Instruksi,BtnBatal);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnBatalActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnSimpan,BtnHapus);
        }
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnBatal,BtnEdit);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnEdit,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnPrint,BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{
            Valid.pindah(evt,BtnAll,TCari);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        jam();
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
            SatuSehatRujukanKeluar dialog = new SatuSehatRujukanKeluar(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBatal;
    private widget.Button BtnBatalkan;
    private widget.Button BtnCari;
    private widget.Button BtnDiagnosa;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnFaskes;
    private widget.Button BtnHapus;
    private widget.Button BtnJawaban;
    private widget.Button BtnKeluar;
    private widget.Button BtnKriteria;
    private widget.Button BtnPermintaan;
    private widget.Button BtnPrint;
    private widget.Button BtnProsedur;
    private widget.Button BtnSimpan;
    private widget.ComboBox CmbJenis;
    private widget.ComboBox CmbStatus;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.TextBox IDDokter;
    private widget.TextBox IDEncounter;
    private widget.TextBox IDPasien;
    private widget.TextBox Instruksi;
    private widget.TextBox Jenis;
    private widget.ComboBox Kabupaten;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPenyakit;
    private widget.ComboBox KelompokLayanan;
    private widget.TextBox Keterangan;
    private widget.Label LCount;
    private widget.ComboBox LayananTujuan;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnAmbilNomor;
    private widget.MenuItem MnBukaRujukan;
    private widget.MenuItem MnRekap;
    private widget.MenuItem MnResumeKlinis;
    private widget.TextBox NmDokter;
    private widget.TextBox NmPenyakit;
    private widget.TextBox NoAmbulans;
    private widget.ComboBox Propinsi;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollFaskes;
    private widget.ScrollPane ScrollKriteria;
    private widget.TextBox Status;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabRawat;
    private widget.ComboBox TenagaMedis;
    private widget.ComboBox Transportasi;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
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
    private widget.Label jLabel1;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel2;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private widget.Label jLabelInfo;
    private widget.PopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.Table tbFaskes;
    private widget.Table tbKriteria;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujukan_keluar.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,satu_sehat_rujukan_keluar.jenis,satu_sehat_rujukan_keluar.tanggal,satu_sehat_rujukan_keluar.kd_penyakit,"+
                    "satu_sehat_rujukan_keluar.nm_penyakit,dokter.nm_dokter,satu_sehat_rujukan_keluar.nm_kelompok,satu_sehat_rujukan_keluar.nm_faskes_tujuan,satu_sehat_rujukan_keluar.no_rujukan_satusehat,"+
                    "satu_sehat_rujukan_keluar.id_servicerequest,satu_sehat_rujukan_keluar.status,ifnull((select satu_sehat_rujukan_keluar_faskes.jawaban from satu_sehat_rujukan_keluar_faskes "+
                    "where satu_sehat_rujukan_keluar_faskes.no_rawat=satu_sehat_rujukan_keluar.no_rawat and satu_sehat_rujukan_keluar_faskes.jawaban<>'' "+
                    "order by field(satu_sehat_rujukan_keluar_faskes.jawaban,'Diterima','Menunggu','Tidak Dijawab','Ditolak','Dibatalkan') limit 1),'Belum Dikirim') as jawaban,"+
                    "ifnull((select min(timestampdiff(minute,satu_sehat_rujukan_keluar_faskes.waktu_kirim,satu_sehat_rujukan_keluar_faskes.waktu_jawab)) from satu_sehat_rujukan_keluar_faskes "+
                    "where satu_sehat_rujukan_keluar_faskes.no_rawat=satu_sehat_rujukan_keluar.no_rawat and satu_sehat_rujukan_keluar_faskes.waktu_jawab is not null),'') as respon from satu_sehat_rujukan_keluar inner join reg_periksa on reg_periksa.no_rawat=satu_sehat_rujukan_keluar.no_rawat "+
                    "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join dokter on dokter.kd_dokter=satu_sehat_rujukan_keluar.kd_dokter where satu_sehat_rujukan_keluar.tanggal between ? and ? "+
                    (CmbJenis.getSelectedIndex()==0?"":"and satu_sehat_rujukan_keluar.jenis='"+CmbJenis.getSelectedItem()+"' ")+
                    (TCari.getText().trim().equals("")?"":"and (satu_sehat_rujukan_keluar.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? or satu_sehat_rujukan_keluar.kd_penyakit like ? or "+
                    "satu_sehat_rujukan_keluar.nm_penyakit like ? or satu_sehat_rujukan_keluar.nm_faskes_tujuan like ? or satu_sehat_rujukan_keluar.no_rujukan_satusehat like ?) ")+
                    "order by satu_sehat_rujukan_keluar.tanggal");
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
                    ps.setString(9,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    if((CmbStatus.getSelectedIndex()==0)||CmbStatus.getSelectedItem().toString().equals(rs.getString("status").equals("Terkirim")?"Terkirim":rs.getString("jawaban"))){
                        tabMode.addRow(new Object[]{
                            rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("jenis"),rs.getString("tanggal"),rs.getString("kd_penyakit"),rs.getString("nm_penyakit"),
                            rs.getString("nm_dokter"),rs.getString("nm_kelompok"),rs.getString("nm_faskes_tujuan"),rs.getString("no_rujukan_satusehat"),rs.getString("id_servicerequest"),rs.getString("status"),
                            rs.getString("jawaban"),rs.getString("respon")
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
        LCount.setText(""+tabMode.getRowCount());
    }

    public void setNoRm(String norawat,String jenis) {
        TabRawat.setSelectedIndex(0);
        isRawat(norawat,jenis);
        TCari.setText(norawat);
        if(TPasien.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, data registrasi pasien tidak ditemukan..!!");
        }else if(IDEncounter.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Encounter Satu Sehat pasien ini belum terkirim. Silahkan kirim dulu melalui menu Kirim Encounter Satu Sehat...!!!!");
        }
        runBackground(() ->{
            tampilIDPasien();
            tampilIDDokter();
        });
    }

    private void getData() {
        if((tbObat.getSelectedRow()!= -1)&&(ceksukses==false)){
            isRawat(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
        }
    }

    private void isRawat(String norawat,String jenis) {
        emptTeks();
        Jenis.setText(jenis);
        TNoRw.setText(norawat);
        //tujuan rujukan IGD adalah layanan gawat darurat
        if(jenis.equals("IGD")){
            setPilihan(LayananTujuan,"LY007");
        }
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,reg_periksa.kd_dokter,dokter.nm_dokter,ifnull(satu_sehat_encounter.id_encounter,'') as id_encounter from reg_periksa "+
                    "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis inner join dokter on dokter.kd_dokter=reg_periksa.kd_dokter "+
                    "left join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    KdDokter.setText(rs.getString("kd_dokter"));
                    NmDokter.setText(rs.getString("nm_dokter"));
                    IDEncounter.setText(rs.getString("id_encounter"));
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

            if(jenis.equals("Ranap")){
                ps=koneksi.prepareStatement(
                        "select dpjp_ranap.kd_dokter,dokter.nm_dokter from dpjp_ranap inner join dokter on dokter.kd_dokter=dpjp_ranap.kd_dokter where dpjp_ranap.no_rawat=? limit 1");
                try {
                    ps.setString(1,norawat);
                    rs=ps.executeQuery();
                    if(rs.next()){
                        KdDokter.setText(rs.getString("kd_dokter"));
                        NmDokter.setText(rs.getString("nm_dokter"));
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
            }

            ps=koneksi.prepareStatement(
                    "select diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit from diagnosa_pasien inner join penyakit on penyakit.kd_penyakit=diagnosa_pasien.kd_penyakit "+
                    "where diagnosa_pasien.no_rawat=? and diagnosa_pasien.prioritas='1' order by if(diagnosa_pasien.status=?,0,1) limit 1");
            try {
                ps.setString(1,norawat);
                ps.setString(2,(jenis.equals("Ranap")?"Ranap":"Ralan"));
                rs=ps.executeQuery();
                if(rs.next()){
                    KdPenyakit.setText(rs.getString("kd_penyakit"));
                    NmPenyakit.setText(rs.getString("nm_penyakit"));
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
        tampilTersimpan();
    }

    //proses yang belum selesai dibuka kembali dari database, kuesioner tidak diberikan ulang oleh Satu Sehat untuk kunjungan yang sama
    private void tampilTersimpan() {
        try {
            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujukan_keluar.kd_dokter,dokter.nm_dokter,satu_sehat_rujukan_keluar.kd_penyakit,satu_sehat_rujukan_keluar.nm_penyakit,satu_sehat_rujukan_keluar.id_condition,"+
                    "satu_sehat_rujukan_keluar.kd_kelompok,satu_sehat_rujukan_keluar.kd_layanan,satu_sehat_rujukan_keluar.kd_prop,satu_sehat_rujukan_keluar.kd_kab,satu_sehat_rujukan_keluar.id_task_kriteria,"+
                    "satu_sehat_rujukan_keluar.json_kriteria,satu_sehat_rujukan_keluar.id_task_faskes,satu_sehat_rujukan_keluar.id_careplan,satu_sehat_rujukan_keluar.kd_transportasi,satu_sehat_rujukan_keluar.no_ambulans,"+
                    "satu_sehat_rujukan_keluar.kd_tenaga_medis,satu_sehat_rujukan_keluar.keterangan,satu_sehat_rujukan_keluar.instruksi_pasien,satu_sehat_rujukan_keluar.no_rujukan_satusehat,satu_sehat_rujukan_keluar.status "+
                    "from satu_sehat_rujukan_keluar inner join dokter on dokter.kd_dokter=satu_sehat_rujukan_keluar.kd_dokter where satu_sehat_rujukan_keluar.no_rawat=? and satu_sehat_rujukan_keluar.jenis=?");
            try {
                ps.setString(1,TNoRw.getText());
                ps.setString(2,Jenis.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    KdDokter.setText(rs.getString("kd_dokter"));
                    NmDokter.setText(rs.getString("nm_dokter"));
                    KdPenyakit.setText(rs.getString("kd_penyakit"));
                    NmPenyakit.setText(rs.getString("nm_penyakit"));
                    idcondition=rs.getString("id_condition");
                    idtaskkriteria=rs.getString("id_task_kriteria");
                    jsonkriteria=rs.getString("json_kriteria");
                    diagnosakriteria=rs.getString("kd_penyakit");
                    //kriteria sudah diminta tetapi kuesionernya belum diterima
                    if(jsonkriteria.equals("")){
                        idtasktunggu=idtaskkriteria;
                        diagnosatunggu=diagnosakriteria;
                        idtaskkriteria="";
                        diagnosakriteria="";
                    }
                    idtaskfaskes=rs.getString("id_task_faskes");
                    idcareplan=rs.getString("id_careplan");
                    NoAmbulans.setText(rs.getString("no_ambulans"));
                    Keterangan.setText(rs.getString("keterangan"));
                    Instruksi.setText(rs.getString("instruksi_pasien"));
                    Status.setText(rs.getString("status")+(rs.getString("no_rujukan_satusehat").equals("")?"":", No.Rujukan Nasional : "+rs.getString("no_rujukan_satusehat")));
                    if(!jsonkriteria.equals("")){
                        tampilKriteria();
                    }
                    setPilihan(KelompokLayanan,rs.getString("kd_kelompok"));
                    setPilihan(LayananTujuan,rs.getString("kd_layanan"));
                    setPilihan(Transportasi,rs.getString("kd_transportasi"));
                    setPilihan(TenagaMedis,rs.getString("kd_tenaga_medis"));
                    if(!rs.getString("kd_prop").equals("")){
                        setPilihan(Propinsi,rs.getString("kd_prop"));
                        setPilihan(Kabupaten,rs.getString("kd_kab"));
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

            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujukan_keluar_kriteria.link_id,satu_sehat_rujukan_keluar_kriteria.kode_prosedur from satu_sehat_rujukan_keluar_kriteria "+
                    "where satu_sehat_rujukan_keluar_kriteria.no_rawat=? and satu_sehat_rujukan_keluar_kriteria.dipilih='true'");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                    for(i=0;i<tbKriteria.getRowCount();i++){
                        if(tbKriteria.getValueAt(i,1).toString().equals(rs.getString("link_id"))){
                            tbKriteria.setValueAt(true,i,0);
                            tbKriteria.setValueAt(rs.getString("kode_prosedur"),i,4);
                        }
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
        if(!idtaskkriteria.equals("")){
            tampilFaskes();
            pencarianfaskes=getPencarian();
        }
    }

    private void tampilFaskes() {
        Valid.tabelKosong(tabModeFaskes);
        try {
            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujukan_keluar_faskes.id_faskes,satu_sehat_rujukan_keluar_faskes.kd_bpjs,satu_sehat_rujukan_keluar_faskes.kd_kemenkes,satu_sehat_rujukan_keluar_faskes.nm_faskes,"+
                    "satu_sehat_rujukan_keluar_faskes.strata,satu_sehat_rujukan_keluar_faskes.jarak,satu_sehat_rujukan_keluar_faskes.tempat_tidur,satu_sehat_rujukan_keluar_faskes.id_task,satu_sehat_rujukan_keluar_faskes.jawaban,satu_sehat_rujukan_keluar_faskes.catatan "+
                    "from satu_sehat_rujukan_keluar_faskes where satu_sehat_rujukan_keluar_faskes.no_rawat=? "+
                    "order by if(satu_sehat_rujukan_keluar_faskes.jarak='',1,0),satu_sehat_rujukan_keluar_faskes.jarak+0,satu_sehat_rujukan_keluar_faskes.urutan");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                    tabModeFaskes.addRow(new Object[]{
                        false,rs.getString("id_faskes"),rs.getString("kd_bpjs"),rs.getString("kd_kemenkes"),rs.getString("nm_faskes"),rs.getString("strata"),
                        rs.getString("jarak"),rs.getString("tempat_tidur"),rs.getString("id_task"),rs.getString("jawaban"),rs.getString("catatan")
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
    }

    //kuesioner kriteria dan wilayah ada di dalam contained Task
    private boolean tampilKriteria() {
        boolean ada=false;
        Valid.tabelKosong(tabModeKriteria);
        Propinsi.removeAllItems();
        try {
            kuesioner=mapper.readTree(jsonkriteria).path("contained");
            for(JsonNode data:kuesioner){
                if(data.path("resourceType").asText().equals("Questionnaire")){
                    if(data.path("title").asText().toLowerCase().contains("wilayah")||data.toString().contains("administrative-area")){
                        for(JsonNode grup:data.path("item")){
                            for(JsonNode list:grup.path("item")){
                                if(list.path("linkId").asText().equals("1.1")){
                                    for(JsonNode pilihan:list.path("answerOption")){
                                        Propinsi.addItem(pilihan.path("valueCoding").path("code").asText()+" - "+pilihan.path("valueCoding").path("display").asText());
                                    }
                                }
                            }
                        }
                    }else{
                        for(JsonNode grup:data.path("item")){
                            if(grup.path("item").size()>0){
                                for(JsonNode list:grup.path("item")){
                                    tabModeKriteria.addRow(new Object[]{
                                        false,list.path("linkId").asText(),list.path("text").asText(),list.path("type").asText(),"",grup.path("linkId").asText(),grup.path("text").asText()
                                    });
                                    ada=true;
                                }
                            }else{
                                tabModeKriteria.addRow(new Object[]{
                                    false,grup.path("linkId").asText(),grup.path("text").asText(),grup.path("type").asText(),"",grup.path("linkId").asText(),grup.path("text").asText()
                                });
                                ada=true;
                            }
                        }
                    }
                }
            }
            setPilihan(Propinsi,koneksiDB.PROPINSISATUSEHAT());
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
        return ada;
    }

    private void tampilKabupaten() {
        Kabupaten.removeAllItems();
        Kabupaten.addItem(" ");
        if((kuesioner!=null)&&(!getKode(Propinsi).equals(""))){
            for(JsonNode data:kuesioner){
                for(JsonNode grup:data.path("item")){
                    for(JsonNode list:grup.path("item")){
                        if(list.path("linkId").asText().equals("1.2")){
                            for(JsonNode pilihan:list.path("answerOption")){
                                if(pilihan.path("valueCoding").path("code").asText().startsWith(getKode(Propinsi))){
                                    Kabupaten.addItem(pilihan.path("valueCoding").path("code").asText()+" - "+pilihan.path("valueCoding").path("display").asText());
                                }
                            }
                        }
                    }
                }
            }
            setPilihan(Kabupaten,koneksiDB.KABUPATENSATUSEHAT());
        }
    }

    private void ambilKriteria() {
        if((!idtaskkriteria.equals(""))&&diagnosakriteria.equals(KdPenyakit.getText())){
            if(tbKriteria.getRowCount()==0){
                tampilKriteria();
                tampilFaskes();
            }
            return;
        }
        String waktu=getWaktu(),diagnosa=KdPenyakit.getText(),namadiagnosa=NmPenyakit.getText();
        json="{" +
                "\"resourceType\": \"Task\"," +
                "\"identifier\": [" +
                    "{" +
                        "\"system\": \"http://sys-ids.kemkes.go.id/task/"+idorganisasi+"\"," +
                        "\"value\": \""+getNomorUnik()+"\"" +
                    "}" +
                "]," +
                "\"status\": \"requested\"," +
                "\"intent\": \"instance-order\"," +
                "\"priority\": \"routine\"," +
                "\"code\": {" +
                    "\"coding\": [" +
                        "{" +
                            "\"system\": \"http://terminology.kemkes.go.id\"," +
                            "\"code\": \"referral-pre-request\"," +
                            "\"display\": \"Referral pre request\"" +
                        "}" +
                    "]" +
                "}," +
                "\"authoredOn\": \""+waktu+"\"," +
                "\"lastModified\": \""+waktu+"\"," +
                "\"requester\": {" +
                    "\"reference\": \"Organization/"+idorganisasi+"\"" +
                "}," +
                "\"owner\": {" +
                    "\"reference\": \"Organization/"+idorganisasi+"\"" +
                "}," +
                "\"for\": {" +
                    "\"reference\": \"Patient/"+IDPasien.getText()+"\"" +
                "}," +
                "\"encounter\": {" +
                    "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                "}," +
                "\"input\": [" +
                    (Jenis.getText().equals("Ranap")?"":getTipePerawatan()+",") +
                    getDiagnosaUtama() +
                "]" +
             "}";
        //permintaan yang kuesionernya belum diterima dibaca ulang, bukan dikirim lagi
        if((!idtasktunggu.equals(""))&&diagnosatunggu.equals(diagnosa)){
            root=api.get("/Task/"+idtasktunggu);
        }else{
            root=api.post("/Task",json);
        }
        if(root==null){
            JOptionPane.showMessageDialog(null,"Kriteria rujukan gagal diambil. "+api.getPesan()+"..!!");
            return;
        }
        String idtask=root.path("id").asText();
        if(!idtask.equals(idtasktunggu)){
            idtasktunggu=idtask;
            diagnosatunggu=diagnosa;
            if(Sequel.cariInteger("select count(satu_sehat_rujukan_keluar.no_rawat) from satu_sehat_rujukan_keluar where satu_sehat_rujukan_keluar.no_rawat=?",TNoRw.getText())==0){
                simpanKriteria(diagnosa,namadiagnosa,idtask,"");
            }
        }
        //kuesioner dilampirkan setelah Task selesai diproses Satu Sehat
        for(int ulang=0;(ulang<6)&&(root!=null)&&(!root.toString().contains("\"Questionnaire\""))&&(!root.path("status").asText().equals("completed"));ulang++){
            tunggu(1500);
            root=api.get("/Task/"+idtask);
        }
        if(root==null){
            JOptionPane.showMessageDialog(null,"Kriteria rujukan gagal diambil. "+api.getPesan()+". Silahkan klik lagi Ambil Kriteria Rujukan..!!");
            return;
        }else if(!root.toString().contains("\"Questionnaire\"")){
            if(root.path("status").asText().equals("completed")){
                idtasktunggu="";
                JOptionPane.showMessageDialog(null,"Satu Sehat tidak memberikan kuesioner kriteria. Kuesioner hanya diberikan sekali untuk satu kunjungan, pastikan kunjungan ini belum pernah dimintakan kriteria..!!");
            }else{
                JOptionPane.showMessageDialog(null,"Kriteria rujukan masih diproses Satu Sehat. Silahkan tunggu sebentar lalu klik lagi Ambil Kriteria Rujukan..!!");
            }
            return;
        }
        String lama=jsonkriteria;
        jsonkriteria=getASCII(root.toString());
        if(tampilKriteria()==false){
            jsonkriteria=lama;
            JOptionPane.showMessageDialog(null,"Tidak ada kriteria rujukan untuk diagnosa ini..!!");
            return;
        }
        Sequel.meghapus("satu_sehat_rujukan_keluar","no_rawat",TNoRw.getText());
        idtasktunggu="";
        diagnosatunggu="";
        idtaskkriteria=idtask;
        diagnosakriteria=diagnosa;
        idtaskfaskes="";
        idcareplan="";
        idcondition="";
        pencarianfaskes="";
        Valid.tabelKosong(tabModeFaskes);
        if(simpanKriteria(diagnosa,namadiagnosa,idtaskkriteria,jsonkriteria)==true){
            Status.setText("Proses, silahkan pilih kriteria rujukan");
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, kriteria rujukan gagal disimpan..!!");
        }
    }

    private boolean simpanKriteria(String diagnosa,String namadiagnosa,String idtask,String kriteria) {
        return Sequel.menyimpantf2("satu_sehat_rujukan_keluar","?,?,now(),?,?,?,?,?,?,'','','','','','','','','',?,?,'','','','','','','','','','','','','','','','Proses'","No.Rawat",10,new String[]{
            TNoRw.getText(),Jenis.getText(),KdDokter.getText(),IDDokter.getText(),IDPasien.getText(),IDEncounter.getText(),diagnosa,namadiagnosa,idtask,kriteria
        });
    }

    private void cariFaskes() {
        String waktu=getWaktu();
        json="{" +
                "\"resourceType\": \"Task\"," +
                "\"identifier\": [" +
                    "{" +
                        "\"system\": \"http://sys-ids.kemkes.go.id/task/"+idorganisasi+"\"," +
                        "\"value\": \""+getNomorUnik()+"\"" +
                    "}" +
                "]," +
                "\"status\": \"requested\"," +
                "\"intent\": \"instance-order\"," +
                "\"priority\": \"routine\"," +
                "\"code\": {" +
                    "\"coding\": [" +
                        "{" +
                            "\"system\": \"http://terminology.kemkes.go.id\"," +
                            "\"code\": \"request-referral-candidate\"," +
                            "\"display\": \"Request for referral candidate\"" +
                        "}" +
                    "]" +
                "}," +
                "\"for\": {" +
                    "\"reference\": \"Patient/"+IDPasien.getText()+"\"" +
                "}," +
                "\"encounter\": {" +
                    "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                "}," +
                "\"authoredOn\": \""+waktu+"\"," +
                "\"lastModified\": \""+waktu+"\"," +
                "\"requester\": {" +
                    "\"reference\": \"Organization/"+idorganisasi+"\"" +
                "}," +
                "\"owner\": {" +
                    "\"reference\": \"Organization/"+idorganisasi+"\"" +
                "}," +
                "\"input\": [" +
                    getDiagnosaUtama()+"," +
                    "{" +
                        "\"type\": {" +
                            "\"coding\": [" +
                                "{" +
                                    "\"system\": \"http://terminology.kemkes.go.id\"," +
                                    "\"code\": \"referral-criteria\"," +
                                    "\"display\": \"Referral criteria\"" +
                                "}" +
                            "]" +
                        "}," +
                        "\"valueReference\": {" +
                            "\"reference\": \"#qr-criteria\"," +
                            "\"display\": \"Respon Kriteria Rujukan\"" +
                        "}" +
                    "}," +
                    "{" +
                        "\"type\": {" +
                            "\"coding\": [" +
                                "{" +
                                    "\"system\": \"http://terminology.kemkes.go.id\"," +
                                    "\"code\": \"area\"," +
                                    "\"display\": \"Area\"" +
                                "}" +
                            "]" +
                        "}," +
                        "\"valueReference\": {" +
                            "\"reference\": \"#qr-area\"," +
                            "\"display\": \"Jejaring Wilayah Rujukan\"" +
                        "}" +
                    "}," +
                    getTipePerawatan()+"," +
                    "{" +
                        "\"type\": {" +
                            "\"coding\": [" +
                                "{" +
                                    "\"system\": \"http://terminology.kemkes.go.id\"," +
                                    "\"code\": \"TK000562\"," +
                                    "\"display\": \"Kelompok Layanan\"" +
                                "}" +
                            "]" +
                        "}," +
                        "\"valueCoding\": {" +
                            "\"system\": \"http://terminology.kemkes.go.id\"," +
                            "\"code\": \""+getKode(KelompokLayanan)+"\"," +
                            "\"display\": \""+Valid.teksJson(getNama(KelompokLayanan))+"\"" +
                        "}" +
                    "}" +
                "]," +
                "\"contained\": [" +
                    "{" +
                        "\"resourceType\": \"QuestionnaireResponse\"," +
                        "\"id\": \"qr-criteria\"," +
                        "\"questionnaire\": \"https://fhir.kemkes.go.id/Questionnaire/Q100\"," +
                        "\"status\": \"completed\"," +
                        "\"subject\": {" +
                            "\"reference\": \"Patient/"+IDPasien.getText()+"\"" +
                        "}," +
                        "\"encounter\": {" +
                            "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                        "}," +
                        "\"item\": ["+getKriteria()+"]" +
                    "}," +
                    "{" +
                        "\"resourceType\": \"QuestionnaireResponse\"," +
                        "\"id\": \"qr-area\"," +
                        "\"questionnaire\": \"https://fhir.kemkes.go.id/Questionnaire/Q101\"," +
                        "\"status\": \"completed\"," +
                        "\"subject\": {" +
                            "\"reference\": \"Patient/"+IDPasien.getText()+"\"" +
                        "}," +
                        "\"encounter\": {" +
                            "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                        "}," +
                        "\"item\": [" +
                            "{" +
                                "\"linkId\": \"1\"," +
                                "\"text\": \"Jejaring wilayah rujukan\"," +
                                "\"item\": [" +
                                    "{" +
                                        "\"linkId\": \"1.1\"," +
                                        "\"text\": \"Provinsi\"," +
                                        "\"answer\": [" +
                                            "{" +
                                                "\"valueCoding\": {" +
                                                    "\"system\": \"http://sys-ids.kemkes.go.id/administrative-area\"," +
                                                    "\"code\": \""+getKode(Propinsi)+"\"," +
                                                    "\"display\": \""+Valid.teksJson(getNama(Propinsi))+"\"" +
                                                "}" +
                                            "}" +
                                        "]" +
                                    "}," +
                                    "{" +
                                        "\"linkId\": \"1.2\"," +
                                        "\"text\": \"Kabupaten/Kota\"," +
                                        "\"answer\": [" +
                                            "{" +
                                                "\"valueCoding\": {" +
                                                    "\"system\": \"http://sys-ids.kemkes.go.id/administrative-area\"," +
                                                    "\"code\": \""+getKode(Kabupaten)+"\"," +
                                                    "\"display\": \""+Valid.teksJson(getNama(Kabupaten))+"\"" +
                                                "}" +
                                            "}" +
                                        "]" +
                                    "}" +
                                "]" +
                            "}" +
                        "]" +
                    "}" +
                "]" +
             "}";
        pencarianfaskes="";
        String pencarian=getPencarian();
        root=api.post("/Task",json);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Faskes rujukan gagal dicari. "+api.getPesan()+"..!!");
            return;
        }
        String idtask=root.path("id").asText();
        for(int ulang=0;(ulang<6)&&(root!=null)&&(root.path("output").size()==0)&&(!root.path("status").asText().equals("completed"));ulang++){
            tunggu(1500);
            root=api.get("/Task/"+idtask);
        }
        if(root==null){
            JOptionPane.showMessageDialog(null,"Faskes rujukan gagal dicari. "+api.getPesan()+"..!!");
            return;
        }else if((root.path("output").size()==0)&&(!root.path("status").asText().equals("completed"))){
            JOptionPane.showMessageDialog(null,"Faskes rujukan masih dicari oleh Satu Sehat. Silahkan ulangi beberapa saat lagi..!!");
            return;
        }
        //permintaan lama yang tidak dijawab ditutup supaya tidak diterima belakangan setelah pasien dialihkan
        for(int r=0;r<tbFaskes.getRowCount();r++){
            if(tbFaskes.getValueAt(r,9).toString().equals("Tidak Dijawab")){
                batalkan(tbFaskes.getValueAt(r,1).toString(),tbFaskes.getValueAt(r,8).toString());
            }
        }
        Sequel.meghapus("satu_sehat_rujukan_keluar_faskes","no_rawat",TNoRw.getText());
        Sequel.meghapus("satu_sehat_rujukan_keluar_kriteria","no_rawat",TNoRw.getText());
        idtaskfaskes=idtask;
        idcareplan="";
        Sequel.mengedittf("satu_sehat_rujukan_keluar","no_rawat=?","kd_kelompok=?,nm_kelompok=?,kd_layanan=?,nm_layanan=?,kd_prop=?,nm_prop=?,kd_kab=?,nm_kab=?,id_task_faskes=?,id_careplan=''",10,new String[]{
            getKode(KelompokLayanan),getNama(KelompokLayanan),getKode(LayananTujuan),getNama(LayananTujuan),getKode(Propinsi),getNama(Propinsi),getKode(Kabupaten),getNama(Kabupaten),idtaskfaskes,TNoRw.getText()
        });
        for(int r=0;r<tbKriteria.getRowCount();r++){
            Sequel.menyimpan2("satu_sehat_rujukan_keluar_kriteria","?,?,?,?,?,?","Kriteria",6,new String[]{
                TNoRw.getText(),tbKriteria.getValueAt(r,1).toString(),BridgingLogAPI.teks(tbKriteria.getValueAt(r,2).toString(),500),tbKriteria.getValueAt(r,3).toString(),tbKriteria.getValueAt(r,0).toString(),
                (tbKriteria.getValueAt(r,0).toString().equals("true")?tbKriteria.getValueAt(r,4).toString().trim():"")
            });
        }
        int nomor=0;
        for(JsonNode list:root.path("output")){
            if(list.path("type").path("coding").path(0).path("code").asText().contains("candidate")){
                String jarak="",strata="",kodebpjs="",kodekemenkes="",bed="";
                int kosong=0,semua=0;
                for(JsonNode atribut:list.path("extension")){
                    for(JsonNode isi:atribut.path("extension")){
                        switch (isi.path("url").asText()) {
                            case "distance":
                                jarak=isi.path("valueQuantity").path("value").asText();
                                break;
                            case "strata":
                                strata=isi.path("valueCode").asText();
                                break;
                            case "bpjs-code":
                                kodebpjs=isi.path("valueCode").asText();
                                break;
                            case "kemkes-code":
                                kodekemenkes=isi.path("valueCode").asText();
                                break;
                            case "bed-availability":
                                String kategori="",ruang="",tersedia="",total="";
                                for(JsonNode detail:isi.path("extension")){
                                    switch (detail.path("url").asText()) {
                                        case "category":
                                            kategori=detail.path("valueString").asText();
                                            break;
                                        case "name":
                                            ruang=detail.path("valueString").asText();
                                            break;
                                        case "available":
                                            tersedia=detail.path("valueInteger").asText();
                                            break;
                                        case "total":
                                            total=detail.path("valueInteger").asText();
                                            break;
                                    }
                                }
                                if(!(kategori+ruang).trim().equals("")){
                                    bed=bed+(bed.equals("")?"":", ")+(kategori+" "+ruang).trim()+" : "+tersedia+"/"+total;
                                    try {
                                        kosong=kosong+Integer.parseInt(tersedia);
                                        semua=semua+Integer.parseInt(total);
                                    } catch (Exception e) {
                                        System.out.println("Notif : "+e);
                                    }
                                }
                                break;
                        }
                    }
                }
                nomor++;
                String idfaskes=list.path("valueReference").path("reference").asText().replaceAll("Organization/","").replaceAll("null","");
                Sequel.menyimpan2("satu_sehat_rujukan_keluar_faskes","?,?,?,?,?,?,?,?,?,'','',null,null,''","Faskes",9,new String[]{
                    TNoRw.getText(),String.valueOf(nomor),idfaskes,kodebpjs.replaceAll("null",""),kodekemenkes.replaceAll("null",""),
                    BridgingLogAPI.teks(list.path("valueReference").path("display").asText(),150),BridgingLogAPI.teks(strata.replaceAll("null",""),20),BridgingLogAPI.teks(jarak.replaceAll("null",""),20),BridgingLogAPI.teks((bed.equals("")?"":"Kosong "+kosong+" dari "+semua+", ")+bed,500)
                });
            }
        }
        tampilFaskes();
        pencarianfaskes=pencarian;
        if(nomor==0){
            JOptionPane.showMessageDialog(null,"Tidak ada faskes rujukan yang sesuai dengan kriteria dan wilayah tersebut..!!");
        }else{
            Status.setText("Proses, "+nomor+" faskes ditemukan. Silahkan centang faskes lalu Kirim Permintaan");
        }
    }

    private void kirimPermintaan() {
        String waktu=getWaktu(),idrencana=(idcareplan.equals("")?"urn:uuid:"+UUID.randomUUID().toString():"CarePlan/"+idcareplan);
        JsonNode taskfaskes=null;
        if(Jenis.getText().equals("Ranap")){
            if(cekCondition()==false){
                return;
            }
            if(idcareplan.equals("")){
                taskfaskes=api.get("/Task/"+idtaskfaskes);
                if(taskfaskes==null){
                    JOptionPane.showMessageDialog(null,"Rekomendasi faskes rujukan gagal diambil. "+api.getPesan()+"..!!");
                    return;
                }
            }
        }
        StringBuilder task = new StringBuilder();
        int jumlah=0;
        int[] baris=new int[tbFaskes.getRowCount()];
        for(int r=0;r<tbFaskes.getRowCount();r++){
            if(tbFaskes.getValueAt(r,0).toString().equals("true")){
                task.append(jumlah==0?"":",").append("{").
                        append("\"fullUrl\": \"urn:uuid:").append(UUID.randomUUID().toString()).append("\",").
                        append("\"resource\": {").
                            append("\"resourceType\": \"Task\",").
                            append("\"identifier\": [").
                                append("{").
                                    append("\"system\": \"http://sys-ids.kemkes.go.id/task/").append(idorganisasi).append("\",").
                                    append("\"value\": \"").append(getNomorUnik()).append("\"").
                                append("}").
                            append("],").
                            append("\"status\": \"requested\",").
                            append("\"intent\": \"instance-order\",").
                            append("\"priority\": \"routine\",").
                            append("\"code\": {").
                                append("\"coding\": [").
                                    append("{").
                                        append("\"system\": \"http://terminology.kemkes.go.id\",").
                                        append("\"code\": \"referral-approval-request\",").
                                        append("\"display\": \"Referral approval request\"").
                                    append("}").
                                append("]").
                            append("},").
                            append("\"for\": {").
                                append("\"reference\": \"Patient/").append(IDPasien.getText()).append("\"").
                            append("},").
                            append("\"encounter\": {").
                                append("\"reference\": \"Encounter/").append(IDEncounter.getText()).append("\"").
                            append("},").
                            append("\"authoredOn\": \"").append(waktu).append("\",").
                            append("\"lastModified\": \"").append(waktu).append("\",").
                            append("\"requester\": {").
                                append("\"reference\": \"Organization/").append(idorganisasi).append("\"").
                            append("},").
                            append("\"owner\": {").
                                append("\"reference\": \"Organization/").append(tbFaskes.getValueAt(r,1).toString()).append("\"").
                            append("},").
                            append("\"basedOn\": [").
                                append("{").
                                    append("\"reference\": \"").append(idrencana).append("\"").
                                append("}").
                            append("],").
                            append(Jenis.getText().equals("Ranap")?"\"reasonReference\": {\"reference\": \"Condition/"+idcondition+"\"},":"").
                            append("\"input\": [").
                                append("{").
                                    append("\"type\": {").
                                        append("\"coding\": [").
                                            append("{").
                                                append("\"system\": \"http://terminology.kemkes.go.id\",").
                                                append("\"code\": \"referral-task\",").
                                                append("\"display\": \"Referral Task\"").
                                            append("}").
                                        append("]").
                                    append("},").
                                    append("\"valueReference\": {").
                                        append("\"reference\": \"Organization/").append(tbFaskes.getValueAt(r,1).toString()).append("\",").
                                        append("\"display\": \"").append(Valid.teksJson(tbFaskes.getValueAt(r,4).toString())).append("\"").
                                    append("}").
                                append("}").
                            append("]").
                        append("},").
                        append("\"request\": {").
                            append("\"method\": \"POST\",").
                            append("\"url\": \"Task\"").
                        append("}").
                    append("}");
                baris[jumlah]=r;
                jumlah++;
            }
        }
        json="{" +
                "\"resourceType\": \"Bundle\"," +
                "\"meta\": {" +
                    "\"tag\": [" +
                        "{" +
                            "\"system\": \"http://terminology.kemkes.go.id\"," +
                            "\"code\": \"referral-approval\"," +
                            "\"display\": \"Referral approval\"" +
                        "}" +
                    "]" +
                "}," +
                "\"type\": \"transaction\"," +
                "\"entry\": [" +
                    task.toString()+(idcareplan.equals("")?","+getCarePlan(idrencana):"")+(taskfaskes==null?"":","+getRekomendasi(taskfaskes)) +
                "]" +
             "}";
        task=null;
        root=api.post("",json);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Permintaan rujukan gagal dikirim. "+api.getPesan()+(api.isTerputus()==true?". Permintaan mungkin sudah diterima, silahkan cek dulu di Monitoring API sebelum mengirim ulang":"")+"..!!");
            return;
        }
        int terkirim=0;
        for(int r=0;r<jumlah;r++){
            String idtask=getID(root.path("entry").path(r),"Task");
            if(!idtask.equals("")){
                terkirim++;
                //permintaan lama ke faskes yang sama ditutup supaya tidak diterima dua kali
                if(tbFaskes.getValueAt(baris[r],9).toString().equals("Tidak Dijawab")){
                    batalkan(tbFaskes.getValueAt(baris[r],1).toString(),tbFaskes.getValueAt(baris[r],8).toString());
                }
                Sequel.mengedittf("satu_sehat_rujukan_keluar_faskes","no_rawat=? and id_faskes=?","id_task=?,jawaban='Menunggu',waktu_kirim=now(),waktu_jawab=null,catatan=''",3,new String[]{
                    idtask,TNoRw.getText(),tbFaskes.getValueAt(baris[r],1).toString()
                });
            }
        }
        if(idcareplan.equals("")){
            idcareplan=getID(root.path("entry").path(jumlah),"CarePlan");
        }
        Sequel.mengedittf("satu_sehat_rujukan_keluar","no_rawat=?","id_careplan=?,id_condition=?,kd_layanan=?,nm_layanan=?,keterangan=?,instruksi_pasien=?",7,new String[]{
            idcareplan,idcondition,getKode(LayananTujuan),getNama(LayananTujuan),BridgingLogAPI.teks(Keterangan.getText(),500),BridgingLogAPI.teks(Instruksi.getText(),500),TNoRw.getText()
        });
        tampilFaskes();
        if(idcareplan.equals("")){
            JOptionPane.showMessageDialog(null,"Permintaan terkirim, tetapi ID rencana rujukan tidak ditemukan di respon Satu Sehat. Silahkan cek di Monitoring API..!!");
        }else if(terkirim==jumlah){
            Status.setText("Proses, menunggu jawaban faskes tujuan");
            JOptionPane.showMessageDialog(null,"Permintaan rujukan berhasil dikirim ke "+terkirim+" faskes. Silahkan tunggu jawaban faskes tujuan paling lama 15 menit, jawaban dicek otomatis tiap menit selama form ini terbuka..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Permintaan terkirim, tetapi ID dari "+(jumlah-terkirim)+" faskes tidak ditemukan di respon Satu Sehat. Silahkan cek di Monitoring API..!!");
        }
    }

    private boolean cekJawaban() {
        int gagal=0,diterima=0,menunggu=0,berubah=0;
        for(int r=0;r<tbFaskes.getRowCount();r++){
            if(tbFaskes.getValueAt(r,9).toString().equals("Menunggu")||tbFaskes.getValueAt(r,9).toString().equals("Diterima")||tbFaskes.getValueAt(r,9).toString().equals("Tidak Dijawab")){
                root=api.get("/Task/"+tbFaskes.getValueAt(r,8).toString());
                if(root==null){
                    gagal++;
                }else{
                    String jawaban="Menunggu",catatan="";
                    if(root.path("status").asText().equals("cancelled")){
                        jawaban="Dibatalkan";
                    }else{
                        for(JsonNode list:root.path("output")){
                            if(list.path("type").path("coding").path(0).path("code").asText().equals("response-referral-task")){
                                if(list.path("valueCoding").path("code").asText().equals("accepted")){
                                    jawaban="Diterima";
                                }else if(list.path("valueCoding").path("code").asText().equals("rejected")){
                                    jawaban="Ditolak";
                                }
                            }
                        }
                    }
                    if(jawaban.equals("Menunggu")&&(Sequel.cariInteger("select count(satu_sehat_rujukan_keluar_faskes.id_faskes) from satu_sehat_rujukan_keluar_faskes where satu_sehat_rujukan_keluar_faskes.waktu_kirim<=date_sub(now(),interval 15 minute) and satu_sehat_rujukan_keluar_faskes.id_task=?",tbFaskes.getValueAt(r,8).toString())>0)){
                        jawaban="Tidak Dijawab";
                    }
                    for(JsonNode list:root.path("note")){
                        catatan=list.path("text").asText();
                    }
                    if(jawaban.equals("Diterima")){
                        diterima++;
                    }else if(jawaban.equals("Menunggu")){
                        menunggu++;
                    }
                    if(!jawaban.equals(tbFaskes.getValueAt(r,9).toString())){
                        berubah++;
                        Sequel.mengedittf("satu_sehat_rujukan_keluar_faskes","no_rawat=? and id_faskes=?","jawaban=?,catatan=?,waktu_jawab="+(jawaban.equals("Diterima")||jawaban.equals("Ditolak")?"greatest(waktu_kirim,'"+getTanggal(root.path("meta").path("lastUpdated").asText())+"')":"waktu_jawab"),4,new String[]{
                            jawaban,BridgingLogAPI.teks(catatan,250),TNoRw.getText(),tbFaskes.getValueAt(r,1).toString()
                        });
                        tbFaskes.setValueAt(jawaban,r,9);
                        tbFaskes.setValueAt(BridgingLogAPI.teks(catatan,250),r,10);
                    }
                }
            }
        }
        if((gagal>0)&&(otomatis==false)){
            JOptionPane.showMessageDialog(null,"Jawaban dari "+gagal+" faskes gagal diambil. "+api.getPesan()+"..!!");
        }
        if(Status.getText().startsWith("Terkirim")){
            return false;
        }else if(diterima>0){
            Status.setText("Proses, "+diterima+" faskes menerima. Silahkan centang satu faskes lalu klik Simpan");
        }else if((menunggu>0)||(gagal>0)){
            Status.setText("Proses, menunggu jawaban faskes tujuan");
        }else{
            Status.setText("Proses, tidak ada faskes yang menerima. Silahkan pilih faskes lain lalu Kirim Permintaan");
        }
        return berubah>0;
    }

    //rujukan IGD dan rawat inap harus dijawab dalam 15 menit, jawaban dicek otomatis selama form terbuka
    private void jam() {
        timerJam = new Timer(60000,(ActionEvent e) -> {
            if((ceksukses==false)&&(!Status.getText().startsWith("Terkirim"))&&adaPermintaan("Menunggu")){
                otomatis=true;
                runBackground(() ->{
                    boolean berubah=false;
                    try {
                        api.setCatat(false);
                        berubah=cekJawaban();
                    } finally {
                        api.setCatat(true);
                        otomatis=false;
                    }
                    if((berubah==true)&&(!alarm.equals("no"))){
                        new BackgroundMusic("./suara/alarm.mp3").start();
                    }
                });
            }
        });
        timerJam.start();
    }

    private boolean adaPermintaan(String jawaban) {
        for(int r=0;r<tbFaskes.getRowCount();r++){
            if(tbFaskes.getValueAt(r,9).toString().equals(jawaban)){
                return true;
            }
        }
        return false;
    }

    //waktu Satu Sehat memakai UTC
    private String getTanggal(String waktu) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX").parse(waktu.replaceAll("\\.[0-9]+","")));
        } catch (Exception e) {
            return Sequel.cariIsi("select now()");
        }
    }

    private void tampilRekap() {
        int total=0,diterima=0,ditolak=0,tidakdijawab=0,dibatalkan=0,menunggu=0,direspon=0,tepat=0;
        double menit=0;
        try {
            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujukan_keluar_faskes.jawaban,timestampdiff(minute,satu_sehat_rujukan_keluar_faskes.waktu_kirim,satu_sehat_rujukan_keluar_faskes.waktu_jawab) as respon "+
                    "from satu_sehat_rujukan_keluar_faskes inner join satu_sehat_rujukan_keluar on satu_sehat_rujukan_keluar.no_rawat=satu_sehat_rujukan_keluar_faskes.no_rawat "+
                    "where satu_sehat_rujukan_keluar_faskes.id_task<>'' and satu_sehat_rujukan_keluar.tanggal between ? and ? "+
                    (CmbJenis.getSelectedIndex()==0?"":"and satu_sehat_rujukan_keluar.jenis='"+CmbJenis.getSelectedItem()+"'"));
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    total++;
                    switch (rs.getString("jawaban")) {
                        case "Diterima":
                            diterima++;
                            break;
                        case "Ditolak":
                            ditolak++;
                            break;
                        case "Tidak Dijawab":
                            tidakdijawab++;
                            break;
                        case "Dibatalkan":
                            dibatalkan++;
                            break;
                        default:
                            menunggu++;
                            break;
                    }
                    if(rs.getString("respon")!=null){
                        direspon++;
                        menit=menit+rs.getDouble("respon");
                        if(rs.getDouble("respon")<=15){
                            tepat++;
                        }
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
        JOptionPane.showMessageDialog(null,"Rekap Respon Rujukan "+DTPCari1.getSelectedItem()+" s.d. "+DTPCari2.getSelectedItem()+"\n\n"+
            "Permintaan ke Faskes : "+total+"\nDiterima : "+diterima+"\nDitolak : "+ditolak+"\nTidak Dijawab : "+tidakdijawab+"\nDibatalkan : "+dibatalkan+"\nMenunggu : "+menunggu+"\n\n"+
            "Rata-rata Waktu Respon : "+(direspon==0?"-":Math.round(menit/direspon)+" menit")+"\nRespon <= 15 Menit : "+(direspon==0?"-":Math.round(tepat*100.0/direspon)+" %"));
    }

    private void batalkanPermintaan() {
        int gagal=0;
        for(int r=0;r<tbFaskes.getRowCount();r++){
            if(tbFaskes.getValueAt(r,0).toString().equals("true")&&(tbFaskes.getValueAt(r,9).toString().equals("Menunggu")||tbFaskes.getValueAt(r,9).toString().equals("Diterima")||tbFaskes.getValueAt(r,9).toString().equals("Tidak Dijawab"))){
                if(batalkan(tbFaskes.getValueAt(r,1).toString(),tbFaskes.getValueAt(r,8).toString())==false){
                    gagal++;
                }
            }
        }
        tampilFaskes();
        if(gagal>0){
            JOptionPane.showMessageDialog(null,"Ada "+gagal+" permintaan yang gagal dibatalkan. "+api.getPesan()+"..!!");
        }
    }

    private boolean batalkan(String idfaskes,String idtask) {
        json="[" +
                "{" +
                    "\"op\": \"replace\"," +
                    "\"path\": \"/status\"," +
                    "\"value\": \"cancelled\"" +
                "}" +
             "]";
        if(api.patch("/Task/"+idtask,json)==null){
            return false;
        }
        return Sequel.mengedittf("satu_sehat_rujukan_keluar_faskes","no_rawat=? and id_faskes=?","jawaban='Dibatalkan'",2,new String[]{TNoRw.getText(),idfaskes});
    }

    private void kirimRujukan(int pilih) {
        String norawat=TNoRw.getText(),idfaskes=tbFaskes.getValueAt(pilih,1).toString(),namafaskes=tbFaskes.getValueAt(pilih,4).toString(),
               kodefaskes=(tbFaskes.getValueAt(pilih,3).toString().equals("")?idfaskes:tbFaskes.getValueAt(pilih,3).toString());
        if(Jenis.getText().equals("Ranap")&&(cekCondition()==false)){
            return;
        }
        json="{" +
                "\"resourceType\": \"ServiceRequest\"," +
                "\"identifier\": [" +
                    "{" +
                        "\"system\": \"http://sys-ids.kemkes.go.id/servicerequest/"+idorganisasi+"\"," +
                        "\"value\": \""+getNomorUnik()+"\"" +
                    "}" +
                "]," +
                "\"status\": \"active\"," +
                "\"intent\": \"original-order\"," +
                "\"priority\": \"stat\"," +
                "\"occurrenceDateTime\": \""+getWaktu()+"\"," +
                "\"basedOn\": [" +
                    "{" +
                        "\"reference\": \"CarePlan/"+idcareplan+"\"" +
                    "}" +
                "]," +
                "\"category\": [" +
                    "{" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://snomed.info/sct\"," +
                                "\"code\": \"3457005\"," +
                                "\"display\": \"Patient referral\"" +
                            "}" +
                        "]" +
                    "}" +
                "]," +
                "\"code\": {" +
                    "\"coding\": [" +
                        "{" +
                            "\"system\": \"http://snomed.info/sct\"," +
                            "\"code\": \""+(Jenis.getText().equals("Ranap")?"737481003":"385868005")+"\"," +
                            "\"display\": \""+(Jenis.getText().equals("Ranap")?"Inpatient care management":"Emergency treatment management")+"\"" +
                        "}" +
                    "]," +
                    "\"text\": \""+Valid.teksJson(Keterangan.getText())+"\"" +
                "}," +
                "\"requester\": {" +
                    "\"reference\": \"Organization/"+idorganisasi+"\"" +
                "}," +
                "\"performerType\": {" +
                    "\"coding\": [" +
                        "{" +
                            "\"system\": \"http://snomed.info/sct\"," +
                            "\"code\": \""+getKode(TenagaMedis)+"\"," +
                            "\"display\": \""+getNama(TenagaMedis)+"\"" +
                        "}" +
                    "]" +
                "}," +
                "\"performer\": [" +
                    "{" +
                        "\"reference\": \"Organization/"+idfaskes+"\"" +
                    "}" +
                "]," +
                "\"subject\": {" +
                    "\"reference\": \"Patient/"+IDPasien.getText()+"\"" +
                "}," +
                "\"encounter\": {" +
                    "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                "}," +
                "\"locationCode\": [" +
                    "{" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://terminology.hl7.org/CodeSystem/v3-RoleCode\"," +
                                "\"code\": \"HOSP\"," +
                                "\"display\": \"Hospital\"" +
                            "}" +
                        "]" +
                    "}," +
                    "{" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://snomed.info/sct\"," +
                                "\"code\": \""+getKode(Transportasi)+"\"," +
                                "\"display\": \""+getNama(Transportasi)+"\"" +
                            "}" +
                        "]" +
                        (NoAmbulans.getText().trim().equals("")?"":",\"text\": \""+Valid.teksJson(NoAmbulans.getText().trim())+"\"") +
                    "}" +
                "]," +
                (Jenis.getText().equals("Ranap")?"\"reasonReference\": [{\"reference\": \"Condition/"+idcondition+"\"}],":"") +
                "\"supportingInfo\": [" +
                    "{" +
                        "\"reference\": \"Task/"+idtaskfaskes+"\"," +
                        "\"display\": \"Task Respon Kandidat Faskes Rujukan\"" +
                    "}" +
                "]," +
                "\"patientInstruction\": \""+Valid.teksJson(Instruksi.getText())+"\"" +
             "}";
        root=api.post("/ServiceRequest",json);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Rujukan gagal dikirim. "+api.getPesan()+(api.isTerputus()==true?". Rujukan mungkin sudah diterima, silahkan cek dulu di Satu Sehat sebelum mengirim ulang":"")+"..!!");
            return;
        }
        String idrujukan=root.path("id").asText();
        if(idrujukan.equals("")){
            JOptionPane.showMessageDialog(null,"Rujukan tidak mendapat ID dari Satu Sehat. Silahkan cek di Monitoring API sebelum mengirim ulang..!!");
            return;
        }
        String nomor=getNomorRujukan(root);
        boolean simpan=Sequel.mengedittf("satu_sehat_rujukan_keluar","no_rawat=?","tanggal=now(),kd_dokter=?,id_dokter=?,kd_layanan=?,nm_layanan=?,kd_transportasi=?,nm_transportasi=?,no_ambulans=?,kd_tenaga_medis=?,nm_tenaga_medis=?,"+
            "keterangan=?,instruksi_pasien=?,id_faskes_tujuan=?,kd_faskes_tujuan=?,nm_faskes_tujuan=?,id_servicerequest=?,no_rujukan_satusehat=?,status='Terkirim'",17,new String[]{
            KdDokter.getText(),IDDokter.getText(),getKode(LayananTujuan),getNama(LayananTujuan),getKode(Transportasi),getNama(Transportasi),BridgingLogAPI.teks(NoAmbulans.getText(),20),getKode(TenagaMedis),getNama(TenagaMedis),
            BridgingLogAPI.teks(Keterangan.getText(),500),BridgingLogAPI.teks(Instruksi.getText(),500),idfaskes,kodefaskes,namafaskes,idrujukan,nomor,TNoRw.getText()
        });
        Status.setText("Terkirim");
        if(simpan==false){
            JOptionPane.showMessageDialog(null,"Rujukan sudah terkirim ke Satu Sehat dengan ID "+idrujukan+", tetapi gagal tersimpan di SIMRS.\nSilahkan catat ID tersebut dan hubungi administrator, jangan dikirim ulang...!!!!");
            return;
        }
        //nomor nasional bisa terbit beberapa saat setelah rujukan diterima
        for(int ulang=0;(ulang<5)&&nomor.equals("");ulang++){
            tunggu(2000);
            root=api.get("/ServiceRequest/"+idrujukan);
            if(root!=null){
                nomor=getNomorRujukan(root);
            }
        }
        Sequel.mengedittf("satu_sehat_rujukan_keluar","no_rawat=?","no_rujukan_satusehat=?,alamat_tujuan=?",3,new String[]{nomor,BridgingLogAPI.teks(getAlamat(idfaskes),250),TNoRw.getText()});
        for(int r=0;r<tbFaskes.getRowCount();r++){
            if((!tbFaskes.getValueAt(r,1).toString().equals(idfaskes))&&(tbFaskes.getValueAt(r,9).toString().equals("Menunggu")||tbFaskes.getValueAt(r,9).toString().equals("Tidak Dijawab")||tbFaskes.getValueAt(r,9).toString().equals("Diterima"))){
                batalkan(tbFaskes.getValueAt(r,1).toString(),tbFaskes.getValueAt(r,8).toString());
            }
        }
        tampilFaskes();
        Status.setText("Terkirim"+(nomor.equals("")?"":", No.Rujukan Nasional : "+nomor));
        JOptionPane.showMessageDialog(null,"Rujukan berhasil dikirim.\n"+(nomor.equals("")?"No.Rujukan Nasional belum terbit, silahkan ambil lagi melalui klik kanan di Data Rujukan":"No.Rujukan Nasional : "+nomor));
        SwingUtilities.invokeLater(() -> tampilResume(norawat));
    }

    private void ambilNomor(int baris) {
        root=api.get("/ServiceRequest/"+tbObat.getValueAt(baris,11).toString());
        if(root==null){
            JOptionPane.showMessageDialog(null,"No.Rujukan Nasional gagal diambil. "+api.getPesan()+"..!!");
        }else if(getNomorRujukan(root).equals("")){
            JOptionPane.showMessageDialog(null,"No.Rujukan Nasional belum terbit. Silahkan coba beberapa saat lagi..!!");
        }else if(Sequel.mengedittf("satu_sehat_rujukan_keluar","no_rawat=?","no_rujukan_satusehat=?",2,new String[]{getNomorRujukan(root),tbObat.getValueAt(baris,0).toString()})==true){
            tbObat.setValueAt(getNomorRujukan(root),baris,10);
            JOptionPane.showMessageDialog(null,"No.Rujukan Nasional : "+getNomorRujukan(root));
        }
    }

    private String getNomorRujukan(JsonNode rujukan) {
        for(JsonNode list:rujukan.path("identifier")){
            if(list.path("system").asText().contains("referral-number-satusehat")){
                return list.path("value").asText();
            }
        }
        return "";
    }

    private String getAlamat(String idfaskes) {
        String alamat="";
        JsonNode faskes=api.get("/Organization/"+idfaskes);
        if(faskes!=null){
            for(JsonNode list:faskes.path("address").path(0).path("line")){
                alamat=alamat+(alamat.equals("")?"":", ")+list.asText();
            }
            if(!faskes.path("address").path(0).path("city").asText().equals("")){
                alamat=alamat+(alamat.equals("")?"":", ")+faskes.path("address").path(0).path("city").asText();
            }
        }
        return alamat;
    }

    private String getID(JsonNode entry,String resource) {
        if(!entry.path("response").path("resourceID").asText().equals("")){
            return entry.path("response").path("resourceID").asText();
        }
        String lokasi=entry.path("response").path("location").asText();
        if(lokasi.contains(resource+"/")){
            lokasi=lokasi.substring(lokasi.indexOf(resource+"/")+resource.length()+1);
            return (lokasi.contains("/")?lokasi.substring(0,lokasi.indexOf("/")):lokasi);
        }
        return entry.path("resource").path("id").asText();
    }

    private String getTipePerawatan() {
        return "{" +
                    "\"type\": {" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://snomed.info/sct\"," +
                                "\"code\": \"119270007\"," +
                                "\"display\": \"Management procedure\"" +
                            "}" +
                        "]" +
                    "}," +
                    "\"valueCoding\": {" +
                        "\"system\": \"http://snomed.info/sct\"," +
                        "\"code\": \""+(Jenis.getText().equals("Ranap")?"737481003":"385868005")+"\"," +
                        "\"display\": \""+(Jenis.getText().equals("Ranap")?"Inpatient care management":"Emergency treatment management")+"\"" +
                    "}" +
               "}";
    }

    private String getDiagnosaUtama() {
        return "{" +
                    "\"type\": {" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://terminology.kemkes.go.id\"," +
                                "\"code\": \"primary-diagnosis\"," +
                                "\"display\": \"Primary diagnosis\"" +
                            "}" +
                        "]" +
                    "}," +
                    "\"valueCoding\": {" +
                        "\"system\": \"http://hl7.org/fhir/sid/icd-10\"," +
                        "\"code\": \""+KdPenyakit.getText()+"\"," +
                        "\"display\": \""+Valid.teksJson(NmPenyakit.getText())+"\"" +
                    "}" +
               "}";
    }

    //kuesioner rawat inap langsung berisi item, kuesioner IGD dikelompokkan per grup
    private String getKriteria() {
        StringBuilder kriteria = new StringBuilder();
        String grup="";
        for(int r=0;r<tbKriteria.getRowCount();r++){
            String jawaban="";
            if(tbKriteria.getValueAt(r,3).toString().equals("boolean")){
                jawaban="\"valueBoolean\": "+tbKriteria.getValueAt(r,0).toString();
            }else if(tbKriteria.getValueAt(r,0).toString().equals("true")){
                jawaban="\"valueString\": \""+Valid.teksJson(tbKriteria.getValueAt(r,4).toString().trim())+"\"";
            }
            if(Jenis.getText().equals("Ranap")){
                kriteria.append(r==0?"":",");
            }else if(!grup.equals(tbKriteria.getValueAt(r,5).toString())){
                if(!grup.equals("")){
                    kriteria.append("]},");
                }
                grup=tbKriteria.getValueAt(r,5).toString();
                kriteria.append("{").
                            append("\"linkId\": \"").append(Valid.teksJson(grup)).append("\",").
                            append("\"text\": \"").append(Valid.teksJson(tbKriteria.getValueAt(r,6).toString())).append("\",").
                            append("\"item\": [");
            }else{
                kriteria.append(",");
            }
            kriteria.append("{").
                        append("\"linkId\": \"").append(Valid.teksJson(tbKriteria.getValueAt(r,1).toString())).append("\",").
                        append("\"text\": \"").append(Valid.teksJson(tbKriteria.getValueAt(r,2).toString())).append("\"").
                        append(jawaban.equals("")?"":",\"answer\": [{"+jawaban+"}]").
                    append("}");
        }
        if(!grup.equals("")){
            kriteria.append("]}");
        }
        String hasil=kriteria.toString();
        kriteria=null;
        return hasil;
    }

    private String getCarePlan(String idrencana) {
        return "{" +
                    "\"fullUrl\": \""+idrencana+"\"," +
                    "\"resource\": {" +
                        "\"resourceType\": \"CarePlan\"," +
                        "\"identifier\": [" +
                            "{" +
                                "\"system\": \"http://sys-ids.kemkes.go.id/careplan/"+idorganisasi+"\"," +
                                "\"value\": \""+TNoRw.getText()+"\"" +
                            "}," +
                            "{" +
                                "\"system\": \"http://sys-ids.kemkes.go.id/careplan/authoring-organization\"," +
                                "\"value\": \""+idorganisasi+"\"" +
                            "}" +
                        "]," +
                        "\"title\": \"Rencana Rujukan Pasien\"," +
                        "\"status\": \"active\"," +
                        "\"intent\": \"plan\"," +
                        "\"category\": [" +
                            "{" +
                                "\"coding\": [" +
                                    "{" +
                                        "\"system\": \""+(Jenis.getText().equals("Ranap")?"http://snomed.info/sct":"http://terminology.kemkes.go.id")+"\"," +
                                        "\"code\": \""+(Jenis.getText().equals("Ranap")?"736353004":"TK000068")+"\"," +
                                        "\"display\": \""+(Jenis.getText().equals("Ranap")?"Inpatient care plan":"Emergency care plan")+"\"" +
                                    "}" +
                                "]" +
                            "}," +
                            "{" +
                                "\"coding\": [" +
                                    "{" +
                                        "\"system\": \"http://snomed.info/sct\"," +
                                        "\"code\": \"3457005\"," +
                                        "\"display\": \"Patient referral\"" +
                                    "}" +
                                "]" +
                            "}" +
                        "]," +
                        "\"description\": \""+Valid.teksJson(Keterangan.getText().trim().equals("")?"Rujukan pasien dengan diagnosa "+KdPenyakit.getText()+" "+NmPenyakit.getText():Keterangan.getText())+"\"," +
                        "\"subject\": {" +
                            "\"reference\": \"Patient/"+IDPasien.getText()+"\"," +
                            "\"display\": \""+Valid.teksJson(TPasien.getText())+"\"" +
                        "}," +
                        "\"encounter\": {" +
                            "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                        "}," +
                        "\"created\": \""+getWaktu()+"\"," +
                        "\"author\": {" +
                            "\"reference\": \"Practitioner/"+IDDokter.getText()+"\"," +
                            "\"display\": \""+Valid.teksJson(NmDokter.getText())+"\"" +
                        "}," +
                        "\"contributor\": [" +
                            "{" +
                                "\"reference\": \"Organization/"+idorganisasi+"\"" +
                            "}" +
                        "]," +
                        "\"activity\": [" +
                            "{" +
                                "\"detail\": {" +
                                    "\"kind\": \"ServiceRequest\"," +
                                    "\"code\": {" +
                                        "\"coding\": [" +
                                            "{" +
                                                "\"system\": \"http://terminology.kemkes.go.id/CodeSystem/clinical-speciality\"," +
                                                "\"code\": \""+getKode(LayananTujuan)+"\"," +
                                                "\"display\": \""+Valid.teksJson(getNama(LayananTujuan))+"\"" +
                                            "}" +
                                        "]," +
                                        "\"text\": \"Permintaan Layanan "+Valid.teksJson(getNama(LayananTujuan))+"\"" +
                                    "}," +
                                    "\"status\": \"not-started\"" +
                                "}" +
                            "}" +
                        "]" +
                    "}," +
                    "\"request\": {" +
                        "\"method\": \"POST\"," +
                        "\"url\": \"CarePlan\"" +
                    "}" +
               "}";
    }

    //rekomendasi faskes disalin dari Task pencarian, strata dan tempat tidur yang tidak lengkap ditolak validasi Satu Sehat
    private String getRekomendasi(JsonNode taskfaskes) {
        ObjectNode salinan=(ObjectNode)taskfaskes;
        salinan.remove("id");
        salinan.remove("meta");
        salinan.remove("text");
        for(JsonNode list:salinan.path("output")){
            for(JsonNode atribut:list.path("extension")){
                if(atribut.path("extension").isArray()){
                    ArrayNode isi=(ArrayNode)atribut.path("extension");
                    for(int r=isi.size()-1;r>=0;r--){
                        if(isi.get(r).path("url").asText().equals("strata")){
                            isi.remove(r);
                        }else if(isi.get(r).path("url").asText().equals("bed-availability")){
                            int lengkap=0;
                            for(JsonNode detail:isi.get(r).path("extension")){
                                if((detail.path("url").asText().equals("category")||detail.path("url").asText().equals("name"))&&(!detail.path("valueString").asText().trim().equals(""))){
                                    lengkap++;
                                }
                            }
                            if(lengkap<2){
                                isi.remove(r);
                            }
                        }
                    }
                }
            }
        }
        salinan.put("status","completed");
        salinan.put("lastModified",getWaktu());
        ArrayNode identifier=salinan.putArray("identifier");
        identifier.addObject().put("system","http://sys-ids.kemkes.go.id/task/"+idorganisasi).put("value",getNomorUnik());
        ArrayNode basedon=salinan.putArray("basedOn");
        basedon.addObject().put("reference","Task/"+idtaskfaskes);
        salinan.putObject("executionPeriod").put("start",getWaktu());
        return "{" +
                    "\"fullUrl\": \"urn:uuid:"+UUID.randomUUID().toString()+"\"," +
                    "\"resource\": "+salinan.toString()+"," +
                    "\"request\": {" +
                        "\"method\": \"POST\"," +
                        "\"url\": \"Task\"" +
                    "}" +
               "}";
    }

    //rujukan rawat inap mengacu ke Condition diagnosa, dikirim dulu bila belum ada
    private boolean cekCondition() {
        String status=(Jenis.getText().equals("Ranap")?"Ranap":"Ralan");
        idcondition=Sequel.cariIsi("select satu_sehat_condition.id_condition from satu_sehat_condition where satu_sehat_condition.no_rawat='"+TNoRw.getText()+"' and satu_sehat_condition.status='"+status+"' and satu_sehat_condition.kd_penyakit=?",KdPenyakit.getText());
        if((idcondition!=null)&&(!idcondition.equals(""))){
            return true;
        }
        json="{" +
                "\"resourceType\": \"Condition\"," +
                "\"clinicalStatus\": {" +
                    "\"coding\": [" +
                        "{" +
                            "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-clinical\"," +
                            "\"code\": \"active\"," +
                            "\"display\": \"Active\"" +
                        "}" +
                    "]" +
                "}," +
                "\"category\": [" +
                    "{" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://terminology.hl7.org/CodeSystem/condition-category\"," +
                                "\"code\": \"encounter-diagnosis\"," +
                                "\"display\": \"Encounter Diagnosis\"" +
                            "}" +
                        "]" +
                    "}" +
                "]," +
                "\"code\": {" +
                    "\"coding\": [" +
                        "{" +
                            "\"system\": \"http://hl7.org/fhir/sid/icd-10\"," +
                            "\"code\": \""+KdPenyakit.getText()+"\"," +
                            "\"display\": \""+Valid.teksJson(NmPenyakit.getText())+"\"" +
                        "}" +
                    "]" +
                "}," +
                "\"subject\": {" +
                    "\"reference\": \"Patient/"+IDPasien.getText()+"\"," +
                    "\"display\": \""+Valid.teksJson(TPasien.getText())+"\"" +
                "}," +
                "\"encounter\": {" +
                    "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"," +
                    "\"display\": \"Diagnosa "+Valid.teksJson(TPasien.getText())+" selama kunjungan/dirawat\"" +
                "}" +
             "}";
        root=api.post("/Condition",json);
        if((root==null)||root.path("id").asText().equals("")){
            JOptionPane.showMessageDialog(null,"Diagnosa rujukan gagal dikirim ke Satu Sehat. "+api.getPesan()+"..!!");
            return false;
        }
        idcondition=root.path("id").asText();
        Sequel.menyimpan("satu_sehat_condition","?,?,?,?",4,new String[]{TNoRw.getText(),KdPenyakit.getText(),status,idcondition},"no_rawat=? and kd_penyakit=? and status=?","id_condition=?",4,new String[]{
            idcondition,TNoRw.getText(),KdPenyakit.getText(),status
        });
        return true;
    }

    private void tampilResume(String norawat) {
        String alasan="";
        try {
            ps=koneksi.prepareStatement(
                    "select concat(satu_sehat_rujukan_keluar_kriteria.kriteria,if(satu_sehat_rujukan_keluar_kriteria.kode_prosedur='','',concat(' : ',satu_sehat_rujukan_keluar_kriteria.kode_prosedur,' ',ifnull(icd9.deskripsi_panjang,'')))) as kriteria "+
                    "from satu_sehat_rujukan_keluar_kriteria left join icd9 on icd9.kode=satu_sehat_rujukan_keluar_kriteria.kode_prosedur "+
                    "where satu_sehat_rujukan_keluar_kriteria.no_rawat=? and satu_sehat_rujukan_keluar_kriteria.dipilih='true'");
            try {
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                while(rs.next()){
                    alasan=alasan+rs.getString("kriteria").trim()+"\n";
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

            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujukan_keluar.jenis,date_format(satu_sehat_rujukan_keluar.tanggal,'%d-%m-%Y') as tanggal,satu_sehat_rujukan_keluar.kd_dokter,satu_sehat_rujukan_keluar.kd_penyakit,"+
                    "satu_sehat_rujukan_keluar.nm_penyakit,satu_sehat_rujukan_keluar.kd_faskes_tujuan,satu_sehat_rujukan_keluar.nm_faskes_tujuan,satu_sehat_rujukan_keluar.alamat_tujuan,"+
                    "satu_sehat_rujukan_keluar.no_rujukan_satusehat,ifnull((select bridging_sep.no_sep from bridging_sep where bridging_sep.no_rawat=satu_sehat_rujukan_keluar.no_rawat and "+
                    "bridging_sep.jnspelayanan=if(satu_sehat_rujukan_keluar.jenis='Ranap','1','2') order by bridging_sep.tglsep desc limit 1),'') as no_sep "+
                    "from satu_sehat_rujukan_keluar where satu_sehat_rujukan_keluar.no_rawat=?");
            try {
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                if(rs.next()){
                    BridgingResumeKlinisRujukan resume=new BridgingResumeKlinisRujukan(null,false);
                    resume.isCek();
                    resume.setNoRm("Rujukan",norawat,(rs.getString("jenis").equals("Ranap")?"Ranap":"Ralan"),rs.getString("no_rujukan_satusehat"),rs.getString("no_sep"),rs.getString("tanggal"),akses.getkodeppkkemenkes(),
                        rs.getString("kd_faskes_tujuan"),rs.getString("nm_faskes_tujuan"),rs.getString("alamat_tujuan"),rs.getString("kd_dokter"),rs.getString("kd_penyakit")+" - "+rs.getString("nm_penyakit"),alasan);
                    resume.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    resume.setLocationRelativeTo(internalFrame1);
                    resume.setVisible(true);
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

    private boolean cekData() {
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
            return false;
        }
        if((!TNoRM.getText().equals(""))&&IDPasien.getText().trim().equals("")){
            tampilIDPasien();
        }
        if((!KdDokter.getText().equals(""))&&IDDokter.getText().trim().equals("")){
            tampilIDDokter();
        }
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(Status.getText().startsWith("Terkirim")){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan pasien ini sudah terkirim ke Satu Sehat..!!");
        }else if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(IDPasien.getText().trim().equals("")){
            Valid.textKosong(IDPasien,"ID Pasien Satu Sehat");
        }else if(KdDokter.getText().trim().equals("")||NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter Perujuk");
        }else if(IDDokter.getText().trim().equals("")){
            Valid.textKosong(IDDokter,"ID Dokter Satu Sehat");
        }else if(KdPenyakit.getText().trim().equals("")||NmPenyakit.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa,"Diagnosa Rujukan");
        }else{
            return true;
        }
        return false;
    }

    private boolean cekKriteria() {
        if(tbKriteria.isEditing()){
            tbKriteria.getCellEditor().stopCellEditing();
        }
        int pilih=0;
        for(i=0;i<tbKriteria.getRowCount();i++){
            if(tbKriteria.getValueAt(i,0).toString().equals("true")){
                pilih++;
                if((!tbKriteria.getValueAt(i,3).toString().equals("boolean"))&&tbKriteria.getValueAt(i,4).toString().trim().equals("")){
                    JOptionPane.showMessageDialog(null,"Silahkan isi dulu kode prosedur pada kriteria "+tbKriteria.getValueAt(i,2).toString()+"..!!");
                    return false;
                }
            }
        }
        if(pilih==0){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu kriteria sebagai alasan rujukan..!!");
            return false;
        }else if((pilih>1)&&Jenis.getText().equals("Ranap")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih salah satu saja kriteria sebagai alasan rujukan..!!");
            return false;
        }
        return true;
    }

    private int getPilihan() {
        int pilih= -1,jumlah=0;
        for(i=0;i<tbFaskes.getRowCount();i++){
            if(tbFaskes.getValueAt(i,0).toString().equals("true")){
                jumlah++;
                if(tbFaskes.getValueAt(i,9).toString().equals("Diterima")){
                    pilih=i;
                }
            }
        }
        return (jumlah==1?pilih: -1);
    }

    private String getPencarian() {
        return KdPenyakit.getText()+"|"+KelompokLayanan.getSelectedItem()+"|"+getKriteria()+"|"+Propinsi.getSelectedItem()+"|"+Kabupaten.getSelectedItem();
    }

    private String getWaktu() {
        SimpleDateFormat formatutc = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        formatutc.setTimeZone(TimeZone.getTimeZone("UTC"));
        return formatutc.format(new Date())+"+00:00";
    }

    //identifier Task harus unik, Task dengan identifier yang sama tidak diproses Satu Sehat
    private String getNomorUnik() {
        urutan++;
        return System.currentTimeMillis()+""+urutan;
    }

    //karakter di luar ASCII ditulis dalam bentuk \\uXXXX yang tetap terbaca sebagai JSON
    private String getASCII(String isi) {
        StringBuilder teks = new StringBuilder(isi.length());
        for(char huruf:isi.toCharArray()){
            if(huruf>126){
                teks.append(String.format("\\u%04x",(int)huruf));
            }else{
                teks.append(huruf);
            }
        }
        String hasil=teks.toString();
        teks=null;
        return hasil;
    }

    private void tunggu(long lama) {
        try {
            Thread.sleep(lama);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private String getKode(widget.ComboBox pilihan) {
        if((pilihan.getSelectedItem()==null)||(!pilihan.getSelectedItem().toString().contains(" - "))){
            return "";
        }
        return pilihan.getSelectedItem().toString().substring(0,pilihan.getSelectedItem().toString().indexOf(" - "));
    }

    private String getNama(widget.ComboBox pilihan) {
        if((pilihan.getSelectedItem()==null)||(!pilihan.getSelectedItem().toString().contains(" - "))){
            return "";
        }
        return pilihan.getSelectedItem().toString().substring(pilihan.getSelectedItem().toString().indexOf(" - ")+3);
    }

    private void setPilihan(widget.ComboBox pilihan,String kode) {
        for(int r=0;r<pilihan.getItemCount();r++){
            if((!kode.equals(""))&&pilihan.getItemAt(r).toString().startsWith(kode+" - ")){
                pilihan.setSelectedIndex(r);
            }
        }
    }

    private synchronized void tampilIDDokter() {
        IDDokter.setText(api.tampilIDPraktisi(Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?",KdDokter.getText())));
    }

    private synchronized void tampilIDPasien() {
        IDPasien.setText(api.tampilIDPasien(Sequel.cariIsi("select pasien.no_ktp from pasien where pasien.no_rkm_medis=?",TNoRM.getText())));
    }

    private void emptDiagnosa() {
        Valid.tabelKosong(tabModeKriteria);
        Valid.tabelKosong(tabModeFaskes);
        idcondition="";
        pencarianfaskes="";
    }

    public void emptTeks() {
        TNoRw.setText("");
        TNoRM.setText("");
        TPasien.setText("");
        Status.setText("");
        KdDokter.setText("");
        NmDokter.setText("");
        IDDokter.setText("");
        IDEncounter.setText("");
        IDPasien.setText("");
        KdPenyakit.setText("");
        NmPenyakit.setText("");
        KelompokLayanan.setSelectedIndex(0);
        LayananTujuan.setSelectedIndex(0);
        Transportasi.setSelectedIndex(0);
        TenagaMedis.setSelectedIndex(0);
        NoAmbulans.setText("");
        Keterangan.setText("");
        Instruksi.setText("");
        idtaskkriteria="";
        idtasktunggu="";
        diagnosatunggu="";
        idtaskfaskes="";
        idcareplan="";
        jsonkriteria="";
        diagnosakriteria="";
        kuesioner=null;
        Propinsi.removeAllItems();
        Kabupaten.removeAllItems();
        emptDiagnosa();
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnHapus.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnEdit.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnPrint.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnKriteria.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnFaskes.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnPermintaan.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnJawaban.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnBatalkan.setEnabled(akses.getsisrute_rujukan_keluar());
    }

    public void tutupInput(){
        TabRawat.setSelectedIndex(1);
        runBackground(() ->tampil());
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
        if(timerJam!=null){
            timerJam.stop();
        }
        executor.shutdownNow();
        super.dispose();
    }
}
