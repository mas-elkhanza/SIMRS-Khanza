/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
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
import kepegawaian.DlgCariDokter;
import laporan.DlgCariPenyakit;

/**
 *
 * @author perpustakaan
 */
public final class SatuSehatRujukBalik extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private ApiSatuSehatRujukan api=new ApiSatuSehatRujukan();
    private String json="",idorganisasi="",idasuransi="",idfaskes="",idcondition="",terkirim="";
    private JsonNode root;
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariDokter dokter;
    private DlgCariPenyakit penyakit;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public SatuSehatRujukBalik(java.awt.Frame parent, boolean modal) {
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
            "No.Rawat","No.RM","Nama Pasien","Tanggal","Kode Diagnosa","Nama Diagnosa","Dokter Perujuk",
            "Faskes Tujuan","No.Rujuk Balik","ID Service Request"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(81);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(160);
            }else if(i==7){
                column.setPreferredWidth(200);
            }else if(i==8){
                column.setPreferredWidth(160);
            }else if(i==9){
                column.setPreferredWidth(220);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        IDFaskes.setDocument(new batasInput((byte)40).getKata(IDFaskes));
        Kriteria.setDocument(new batasInput((int)2000).getKata(Kriteria));
        Instruksi.setDocument(new batasInput((int)500).getKata(Instruksi));

        try {
            idorganisasi=koneksiDB.IDSATUSEHAT();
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
        Status = new widget.TextBox();
        jLabel3 = new widget.Label();
        NoKartu = new widget.TextBox();
        jLabel4 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel5 = new widget.Label();
        IDEncounter = new widget.TextBox();
        jLabel6 = new widget.Label();
        IDPasien = new widget.TextBox();
        jLabel7 = new widget.Label();
        KdPenyakit = new widget.TextBox();
        NmPenyakit = new widget.TextBox();
        BtnDiagnosa = new widget.Button();
        jLabel8 = new widget.Label();
        IDFaskes = new widget.TextBox();
        BtnFaskes = new widget.Button();
        NmFaskes = new widget.TextBox();
        jLabel9 = new widget.Label();
        AlamatFaskes = new widget.TextBox();
        jLabel10 = new widget.Label();
        TenagaMedis = new widget.ComboBox();
        jLabel11 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        Kriteria = new widget.TextArea();
        jLabel12 = new widget.Label();
        Instruksi = new widget.TextBox();
        jLabelInfo = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel13 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel14 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel15 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel16 = new widget.Label();
        LCount = new widget.Label();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnEdit = new widget.Button();
        BtnHapus = new widget.Button();
        BtnBatal = new widget.Button();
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
        MnAmbilNomor.setText("Ambil No.Rujuk Balik");
        MnAmbilNomor.setName("MnAmbilNomor"); // NOI18N
        MnAmbilNomor.setPreferredSize(new java.awt.Dimension(250, 28));
        MnAmbilNomor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnAmbilNomorActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnAmbilNomor);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rujuk Balik Satu Sehat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 391));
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

        jLabel2.setText("Status Rawat :");
        jLabel2.setName("jLabel2"); // NOI18N
        FormInput.add(jLabel2);
        jLabel2.setBounds(0, 40, 120, 23);

        Status.setEditable(false);
        Status.setBackground(new java.awt.Color(245, 250, 240));
        Status.setHighlighter(null);
        Status.setName("Status"); // NOI18N
        FormInput.add(Status);
        Status.setBounds(124, 40, 125, 23);

        jLabel3.setText("No.Kartu :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(254, 40, 85, 23);

        NoKartu.setEditable(false);
        NoKartu.setBackground(new java.awt.Color(245, 250, 240));
        NoKartu.setHighlighter(null);
        NoKartu.setName("NoKartu"); // NOI18N
        FormInput.add(NoKartu);
        NoKartu.setBounds(343, 40, 391, 23);

        jLabel4.setText("Dokter Perujuk :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 70, 120, 23);

        KdDokter.setEditable(false);
        KdDokter.setBackground(new java.awt.Color(245, 250, 240));
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(124, 70, 125, 23);

        NmDokter.setEditable(false);
        NmDokter.setBackground(new java.awt.Color(245, 250, 240));
        NmDokter.setHighlighter(null);
        NmDokter.setName("NmDokter"); // NOI18N
        FormInput.add(NmDokter);
        NmDokter.setBounds(251, 70, 453, 23);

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
        BtnDokter.setBounds(706, 70, 28, 23);

        jLabel5.setText("ID Encounter :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 100, 120, 23);

        IDEncounter.setEditable(false);
        IDEncounter.setBackground(new java.awt.Color(245, 250, 240));
        IDEncounter.setHighlighter(null);
        IDEncounter.setName("IDEncounter"); // NOI18N
        FormInput.add(IDEncounter);
        IDEncounter.setBounds(124, 100, 342, 23);

        jLabel6.setText("ID Pasien :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput.add(jLabel6);
        jLabel6.setBounds(470, 100, 74, 23);

        IDPasien.setEditable(false);
        IDPasien.setBackground(new java.awt.Color(245, 250, 240));
        IDPasien.setHighlighter(null);
        IDPasien.setName("IDPasien"); // NOI18N
        FormInput.add(IDPasien);
        IDPasien.setBounds(548, 100, 186, 23);

        jLabel7.setText("Diagnosa :");
        jLabel7.setName("jLabel7"); // NOI18N
        FormInput.add(jLabel7);
        jLabel7.setBounds(0, 130, 120, 23);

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

        jLabel8.setText("ID Faskes Tujuan :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(0, 160, 120, 23);

        IDFaskes.setName("IDFaskes"); // NOI18N
        IDFaskes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IDFaskesKeyPressed(evt);
            }
        });
        FormInput.add(IDFaskes);
        IDFaskes.setBounds(124, 160, 125, 23);

        BtnFaskes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnFaskes.setMnemonic('4');
        BtnFaskes.setToolTipText("Alt+4 : Cek faskes tujuan di Satu Sehat");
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
        BtnFaskes.setBounds(251, 160, 28, 23);

        NmFaskes.setEditable(false);
        NmFaskes.setBackground(new java.awt.Color(245, 250, 240));
        NmFaskes.setHighlighter(null);
        NmFaskes.setName("NmFaskes"); // NOI18N
        FormInput.add(NmFaskes);
        NmFaskes.setBounds(281, 160, 453, 23);

        jLabel9.setText("Alamat Faskes :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 190, 120, 23);

        AlamatFaskes.setEditable(false);
        AlamatFaskes.setBackground(new java.awt.Color(245, 250, 240));
        AlamatFaskes.setHighlighter(null);
        AlamatFaskes.setName("AlamatFaskes"); // NOI18N
        FormInput.add(AlamatFaskes);
        AlamatFaskes.setBounds(124, 190, 610, 23);

        jLabel10.setText("Tenaga Medis :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 220, 120, 23);

        TenagaMedis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "158965000 - Medical practitioner", "106289002 - Dentist", "224535009 - Registered nurse", "309453006 - Registered midwife" }));
        TenagaMedis.setName("TenagaMedis"); // NOI18N
        TenagaMedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TenagaMedisKeyPressed(evt);
            }
        });
        FormInput.add(TenagaMedis);
        TenagaMedis.setBounds(124, 220, 330, 23);

        jLabel11.setText("Kriteria Rujuk Balik :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 250, 120, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        Kriteria.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Kriteria.setColumns(20);
        Kriteria.setRows(5);
        Kriteria.setName("Kriteria"); // NOI18N
        Kriteria.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KriteriaKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(Kriteria);
        FormInput.add(scrollPane1);
        scrollPane1.setBounds(124, 250, 610, 73);

        jLabel12.setText("Instruksi Pasien :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 328, 120, 23);

        Instruksi.setName("Instruksi"); // NOI18N
        Instruksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InstruksiKeyPressed(evt);
            }
        });
        FormInput.add(Instruksi);
        Instruksi.setBounds(124, 328, 610, 23);

        jLabelInfo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelInfo.setText("* ID faskes tujuan adalah ID Organization Satu Sehat, terisi otomatis bila kunjungan ini berasal dari rujukan masuk Satu Sehat");
        jLabelInfo.setName("jLabelInfo"); // NOI18N
        FormInput.add(jLabelInfo);
        jLabelInfo.setBounds(124, 358, 622, 23);
        scrollInput.setViewportView(FormInput);
        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);
        TabRawat.addTab("Input Rujuk Balik", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diganti ataupun dicetak");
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

        jLabel13.setText("Tanggal :");
        jLabel13.setName("jLabel13"); // NOI18N
        jLabel13.setPreferredSize(new java.awt.Dimension(52, 23));
        panelGlass9.add(jLabel13);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel14.setText("s.d.");
        jLabel14.setName("jLabel14"); // NOI18N
        jLabel14.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel14);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel15.setText("Key Word :");
        jLabel15.setName("jLabel15"); // NOI18N
        jLabel15.setPreferredSize(new java.awt.Dimension(59, 23));
        panelGlass9.add(jLabel15);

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

        jLabel16.setText("Record :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setPreferredSize(new java.awt.Dimension(47, 23));
        panelGlass9.add(jLabel16);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(LCount);
        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);
        TabRawat.addTab("Data Rujuk Balik", internalFrame3);
        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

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

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
            return;
        }
        if((!TNoRM.getText().equals(""))&&IDPasien.getText().trim().equals("")){
            tampilIDPasien();
        }
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(IDPasien.getText().trim().equals("")){
            Valid.textKosong(IDPasien,"ID Pasien Satu Sehat");
        }else if(KdDokter.getText().trim().equals("")||NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter Perujuk");
        }else if(KdPenyakit.getText().trim().equals("")||NmPenyakit.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa,"Diagnosa Rujuk Balik");
        }else if(IDFaskes.getText().trim().equals("")||NmFaskes.getText().trim().equals("")){
            Valid.textKosong(IDFaskes,"Faskes Tujuan");
        }else if(!IDFaskes.getText().trim().equals(idfaskes)){
            JOptionPane.showMessageDialog(null,"Maaf, ID Satu Sehat faskes tujuan berubah. Silahkan cek dulu faskes tujuan..!!");
            BtnFaskes.requestFocus();
        }else if(Kriteria.getText().trim().equals("")){
            Valid.textKosong(Kriteria,"Kriteria Rujuk Balik");
        }else if(Instruksi.getText().trim().equals("")){
            Valid.textKosong(Instruksi,"Instruksi Pasien");
        }else if(Sequel.cariInteger("select count(satu_sehat_rujuk_balik.no_rawat) from satu_sehat_rujuk_balik where satu_sehat_rujuk_balik.no_rawat=?",TNoRw.getText())>0){
            JOptionPane.showMessageDialog(null,"Maaf, rujuk balik pasien ini sudah terkirim ke Satu Sehat..!!");
        }else{
            int reply = JOptionPane.showConfirmDialog(rootPane,"Pasien akan dirujuk balik ke "+NmFaskes.getText()+". Data yang mau dikirim sudah benar..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                runBackground(() ->kirimRujukBalik());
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
            setNoRm(TNoRw.getText(),Status.getText());
        }
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        TabRawat.setSelectedIndex(1);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnFaskesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFaskesActionPerformed
        if(IDFaskes.getText().trim().equals("")){
            Valid.textKosong(IDFaskes,"ID Satu Sehat Faskes Tujuan");
        }else{
            runBackground(() ->cekFaskes());
        }
    }//GEN-LAST:event_BtnFaskesActionPerformed

    private void MnResumeKlinisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnResumeKlinisActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            tampilResume(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujuk balik yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnResumeKlinisActionPerformed

    private void MnAmbilNomorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnAmbilNomorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            int baris=tbObat.getSelectedRow();
            runBackground(() ->ambilNomor(baris));
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujuk balik terlebih dahulu...!!!!");
        }
    }//GEN-LAST:event_MnAmbilNomorActionPerformed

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
        if (penyakit == null || !penyakit.isDisplayable()) {
            penyakit=new DlgCariPenyakit(null,false);
            penyakit.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penyakit.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penyakit.getTable().getSelectedRow()!= -1){
                        KdPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),0).toString());
                        NmPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),1).toString());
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

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus di Data Rujuk Balik..!!");
            TabRawat.setSelectedIndex(1);
        }else if(!tbObat.getValueAt(tbObat.getSelectedRow(),9).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, rujuk balik yang sudah terkirim ke Satu Sehat tidak bisa dihapus..!!");
        }else if(JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data yang mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            if(Sequel.meghapustf("satu_sehat_rujuk_balik","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString())==true){
                tabMode.removeRow(tbObat.getSelectedRow());
                LCount.setText(""+tabMode.getRowCount());
            }
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnBatal,BtnEdit);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if((tbObat.getSelectedRow()== -1)||(!TNoRw.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()))){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau diganti di Data Rujuk Balik..!!");
            TabRawat.setSelectedIndex(1);
        }else if(!terkirim.equals(getTerkirim())){
            JOptionPane.showMessageDialog(null,"Maaf, hanya Kriteria Rujuk Balik yang bisa diganti karena isian yang lain sudah terkirim ke Satu Sehat..!!");
        }else if(Kriteria.getText().trim().equals("")){
            Valid.textKosong(Kriteria,"Kriteria Rujuk Balik");
        }else if(Sequel.mengedittf("satu_sehat_rujuk_balik","no_rawat=?","kriteria=?",2,new String[]{BridgingLogAPI.teks(Kriteria.getText(),2000),TNoRw.getText()})==true){
            JOptionPane.showMessageDialog(null,"Kriteria rujuk balik berhasil diganti. Bila resume klinisnya sudah dibuat, silahkan sesuaikan juga kriterianya..!!");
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
                            append("<td valign='top' colspan='10' align='center'>").
                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                append("<font size='2' face='Tahoma'>DATA RUJUK BALIK SATU SEHAT<br><br></font>").
                            append("</td>").
                        append("</tr>").
                        append("<tr class='isi'>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Faskes Tujuan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujuk Balik</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Service Request</b></td>").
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
                            append("</tr>");
            }
            LoadHTML.setText(
                "<html>"+
                  "<table width='1500px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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
                    f = new File("DataRujukBalikSatuSehat.html");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Desktop.getDesktop().browse(f.toURI());
                    break;
                case "Laporan 2 (WPS)":
                    f = new File("DataRujukBalikSatuSehat.wps");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUK BALIK SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 3 (Excel)":
                    f = new File("DataRujukBalikSatuSehat.xls");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUK BALIK SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 4 (CSV)":
                    f = new File("DataRujukBalikSatuSehat.csv");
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
        Valid.pindah(evt,BtnDokter,IDFaskes);
    }//GEN-LAST:event_BtnDiagnosaKeyPressed

    private void IDFaskesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IDFaskesKeyPressed
        Valid.pindah(evt,BtnDiagnosa,BtnFaskes);
    }//GEN-LAST:event_IDFaskesKeyPressed

    private void BtnFaskesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnFaskesKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnFaskesActionPerformed(null);
        }else{
            Valid.pindah(evt,IDFaskes,TenagaMedis);
        }
    }//GEN-LAST:event_BtnFaskesKeyPressed

    private void TenagaMedisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TenagaMedisKeyPressed
        Valid.pindah(evt,BtnFaskes,Kriteria);
    }//GEN-LAST:event_TenagaMedisKeyPressed

    private void KriteriaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KriteriaKeyPressed
        Valid.pindah2(evt,TenagaMedis,Instruksi);
    }//GEN-LAST:event_KriteriaKeyPressed

    private void InstruksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InstruksiKeyPressed
        Valid.pindah(evt,Kriteria,BtnSimpan);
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
            SatuSehatRujukBalik dialog = new SatuSehatRujukBalik(new javax.swing.JFrame(), true);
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
    private widget.TextBox AlamatFaskes;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDiagnosa;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnFaskes;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.TextBox IDEncounter;
    private widget.TextBox IDFaskes;
    private widget.TextBox IDPasien;
    private widget.TextBox Instruksi;
    private widget.TextBox KdDokter;
    private widget.TextBox KdPenyakit;
    private widget.TextArea Kriteria;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnAmbilNomor;
    private widget.MenuItem MnResumeKlinis;
    private widget.TextBox NmDokter;
    private widget.TextBox NmFaskes;
    private widget.TextBox NmPenyakit;
    private widget.TextBox NoKartu;
    private widget.ScrollPane Scroll;
    private widget.TextBox Status;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabRawat;
    private widget.ComboBox TenagaMedis;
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
    private widget.Label jLabel1;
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
    private widget.ScrollPane scrollPane1;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujuk_balik.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,satu_sehat_rujuk_balik.tanggal,satu_sehat_rujuk_balik.kd_penyakit,satu_sehat_rujuk_balik.nm_penyakit,"+
                    "dokter.nm_dokter,satu_sehat_rujuk_balik.nm_faskes_tujuan,satu_sehat_rujuk_balik.no_rujuk_balik,satu_sehat_rujuk_balik.id_servicerequest from satu_sehat_rujuk_balik "+
                    "inner join reg_periksa on reg_periksa.no_rawat=satu_sehat_rujuk_balik.no_rawat inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                    "inner join dokter on dokter.kd_dokter=satu_sehat_rujuk_balik.kd_dokter where satu_sehat_rujuk_balik.tanggal between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (satu_sehat_rujuk_balik.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? or satu_sehat_rujuk_balik.nm_penyakit like ? or "+
                    "satu_sehat_rujuk_balik.nm_faskes_tujuan like ? or satu_sehat_rujuk_balik.no_rujuk_balik like ?) ")+"order by satu_sehat_rujuk_balik.tanggal");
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
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("tanggal"),rs.getString("kd_penyakit"),rs.getString("nm_penyakit"),
                        rs.getString("nm_dokter"),rs.getString("nm_faskes_tujuan"),rs.getString("no_rujuk_balik"),rs.getString("id_servicerequest")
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

    public void setNoRm(String norawat,String status) {
        TabRawat.setSelectedIndex(0);
        emptTeks();
        TNoRw.setText(norawat);
        Status.setText(status);
        isRawat();
        TCari.setText(norawat);
        if(TPasien.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, data registrasi pasien tidak ditemukan..!!");
        }else if(IDEncounter.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Encounter Satu Sehat pasien ini belum terkirim. Silahkan kirim dulu melalui menu Kirim Encounter Satu Sehat...!!!!");
        }
        runBackground(() ->{
            tampilIDPasien();
            if(!IDFaskes.getText().equals("")){
                cekFaskes();
            }
        });
    }

    private void getData() {
        if((tbObat.getSelectedRow()== -1)||(ceksukses==true)){
            return;
        }
        emptTeks();
        TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
        Status.setText(Sequel.cariIsi("select reg_periksa.status_lanjut from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
        isRawat();
        try {
            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujuk_balik.kd_dokter,dokter.nm_dokter,satu_sehat_rujuk_balik.id_pasien,satu_sehat_rujuk_balik.kd_penyakit,satu_sehat_rujuk_balik.nm_penyakit,satu_sehat_rujuk_balik.id_faskes_tujuan,"+
                    "satu_sehat_rujuk_balik.nm_faskes_tujuan,satu_sehat_rujuk_balik.alamat_tujuan,satu_sehat_rujuk_balik.kriteria,satu_sehat_rujuk_balik.instruksi_pasien,satu_sehat_rujuk_balik.kd_tenaga_medis "+
                    "from satu_sehat_rujuk_balik inner join dokter on dokter.kd_dokter=satu_sehat_rujuk_balik.kd_dokter where satu_sehat_rujuk_balik.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    KdDokter.setText(rs.getString("kd_dokter"));
                    NmDokter.setText(rs.getString("nm_dokter"));
                    IDPasien.setText(rs.getString("id_pasien"));
                    KdPenyakit.setText(rs.getString("kd_penyakit"));
                    NmPenyakit.setText(rs.getString("nm_penyakit"));
                    IDFaskes.setText(rs.getString("id_faskes_tujuan"));
                    idfaskes=IDFaskes.getText();
                    NmFaskes.setText(rs.getString("nm_faskes_tujuan"));
                    AlamatFaskes.setText(rs.getString("alamat_tujuan"));
                    Kriteria.setText(rs.getString("kriteria"));
                    Instruksi.setText(rs.getString("instruksi_pasien"));
                    for(i=0;i<TenagaMedis.getItemCount();i++){
                        if(TenagaMedis.getItemAt(i).toString().startsWith(rs.getString("kd_tenaga_medis")+" - ")){
                            TenagaMedis.setSelectedIndex(i);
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
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
        terkirim=getTerkirim();
    }

    //isian yang ikut terkirim ke Satu Sehat
    private String getTerkirim() {
        return KdDokter.getText()+"|"+KdPenyakit.getText()+"|"+IDFaskes.getText()+"|"+Instruksi.getText()+"|"+TenagaMedis.getSelectedItem();
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.no_peserta,reg_periksa.kd_dokter,dokter.nm_dokter,ifnull(satu_sehat_encounter.id_encounter,'') as id_encounter,"+
                    "ifnull(satu_sehat_mapping_penjab.id_organization,'') as id_organization,ifnull(satu_sehat_rujukan_masuk.id_faskes_perujuk,'') as id_faskes_perujuk,"+
                    "ifnull(satu_sehat_rujukan_masuk.nm_faskes_perujuk,'') as nm_faskes_perujuk from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                    "inner join dokter on dokter.kd_dokter=reg_periksa.kd_dokter left join satu_sehat_encounter on satu_sehat_encounter.no_rawat=reg_periksa.no_rawat "+
                    "left join satu_sehat_mapping_penjab on satu_sehat_mapping_penjab.kd_pj=reg_periksa.kd_pj "+
                    "left join satu_sehat_rujukan_masuk on satu_sehat_rujukan_masuk.no_rawat=reg_periksa.no_rawat where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    NoKartu.setText(rs.getString("no_peserta"));
                    KdDokter.setText(rs.getString("kd_dokter"));
                    NmDokter.setText(rs.getString("nm_dokter"));
                    IDEncounter.setText(rs.getString("id_encounter"));
                    idasuransi=rs.getString("id_organization");
                    IDFaskes.setText(rs.getString("id_faskes_perujuk"));
                    NmFaskes.setText(rs.getString("nm_faskes_perujuk"));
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

            if(Status.getText().equals("Ranap")){
                ps=koneksi.prepareStatement(
                        "select dpjp_ranap.kd_dokter,dokter.nm_dokter from dpjp_ranap inner join dokter on dokter.kd_dokter=dpjp_ranap.kd_dokter where dpjp_ranap.no_rawat=? limit 1");
                try {
                    ps.setString(1,TNoRw.getText());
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
                ps.setString(1,TNoRw.getText());
                ps.setString(2,Status.getText());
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
    }

    private void cekFaskes() {
        NmFaskes.setText("");
        AlamatFaskes.setText("");
        idfaskes=IDFaskes.getText().trim();
        root=api.get("/Organization/"+idfaskes);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Faskes tujuan tidak ditemukan. "+api.getPesan()+"..!!");
        }else{
            String alamat="";
            for(JsonNode list:root.path("address").path(0).path("line")){
                alamat=alamat+(alamat.equals("")?"":", ")+list.asText();
            }
            if(!root.path("address").path(0).path("city").asText().equals("")){
                alamat=alamat+(alamat.equals("")?"":", ")+root.path("address").path(0).path("city").asText();
            }
            NmFaskes.setText(root.path("name").asText());
            AlamatFaskes.setText(alamat);
        }
    }

    private void kirimRujukBalik() {
        if(cekCondition()==false){
            return;
        }
        json="{" +
                "\"resourceType\": \"ServiceRequest\"," +
                "\"identifier\": [" +
                    "{" +
                        "\"system\": \"http://sys-ids.kemkes.go.id/servicerequest/"+idorganisasi+"\"," +
                        "\"value\": \""+System.currentTimeMillis()+"\"" +
                    "}" +
                    (idasuransi.equals("")||NoKartu.getText().trim().equals("")||NoKartu.getText().trim().equals("-")?"":
                    ",{" +
                        "\"system\": \"https://sys-ids.kemkes.go.id/insurance-subscriber/"+idasuransi+"\"," +
                        "\"value\": \""+Valid.teksJson(NoKartu.getText().trim())+"\"" +
                    "}") +
                "]," +
                "\"status\": \"active\"," +
                "\"intent\": \"original-order\"," +
                "\"priority\": \"routine\"," +
                "\"occurrenceDateTime\": \""+getWaktu()+"\"," +
                "\"category\": [" +
                    "{" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://snomed.info/sct\"," +
                                "\"code\": \"3457005\"," +
                                "\"display\": \"Patient referral\"" +
                            "}" +
                        "]" +
                    "}," +
                    "{" +
                        "\"coding\": [" +
                            "{" +
                                "\"system\": \"http://terminology.kemkes.go.id/CodeSystem/clinical-term\"," +
                                "\"code\": \"SR000007\"," +
                                "\"display\": \"Rujuk balik\"" +
                            "}" +
                        "]" +
                    "}" +
                "]," +
                "\"code\": {" +
                    "\"coding\": [" +
                        "{" +
                            "\"system\": \"http://snomed.info/sct\"," +
                            "\"code\": \"737492002\"," +
                            "\"display\": \"Outpatient care management\"" +
                        "}" +
                    "]," +
                    "\"text\": \"Rujuk balik pasien untuk perawatan dan pengobatan lanjutan\"" +
                "}," +
                "\"subject\": {" +
                    "\"reference\": \"Patient/"+IDPasien.getText()+"\"," +
                    "\"display\": \""+Valid.teksJson(TPasien.getText())+"\"" +
                "}," +
                "\"encounter\": {" +
                    "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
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
                        "\"reference\": \"Organization/"+IDFaskes.getText().trim()+"\"," +
                        "\"display\": \""+Valid.teksJson(NmFaskes.getText())+"\"" +
                    "}" +
                "]," +
                "\"reasonReference\": [" +
                    "{" +
                        "\"reference\": \"Condition/"+idcondition+"\"" +
                    "}" +
                "]," +
                "\"patientInstruction\": \""+Valid.teksJson(Instruksi.getText())+"\"" +
             "}";
        root=api.post("/ServiceRequest",json);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Rujuk balik gagal dikirim. "+api.getPesan()+(api.isTerputus()==true?". Rujuk balik mungkin sudah diterima, silahkan cek dulu di Satu Sehat sebelum mengirim ulang":"")+"..!!");
            return;
        }
        String idrujukan=root.path("id").asText();
        if(idrujukan.equals("")){
            JOptionPane.showMessageDialog(null,"Rujuk balik tidak mendapat ID dari Satu Sehat. Silahkan cek di Monitoring API sebelum mengirim ulang..!!");
            return;
        }
        String nomor=getNomorRujukan(root);
        if(Sequel.menyimpantf2("satu_sehat_rujuk_balik","?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Rujuk Balik",17,new String[]{
                TNoRw.getText(),KdDokter.getText(),IDPasien.getText(),IDEncounter.getText(),KdPenyakit.getText(),NmPenyakit.getText(),idcondition,IDFaskes.getText().trim(),BridgingLogAPI.teks(NmFaskes.getText(),150),
                BridgingLogAPI.teks(AlamatFaskes.getText(),250),NoKartu.getText(),BridgingLogAPI.teks(Kriteria.getText(),2000),BridgingLogAPI.teks(Instruksi.getText(),500),getKode(TenagaMedis),getNama(TenagaMedis),idrujukan,nomor
            })==false){
            JOptionPane.showMessageDialog(null,"Rujuk balik sudah terkirim ke Satu Sehat dengan ID "+idrujukan+", tetapi gagal tersimpan di SIMRS.\nSilahkan catat ID tersebut dan hubungi administrator, jangan dikirim ulang...!!!!");
            idfaskes="";
            return;
        }
        //nomor rujuk balik bisa terbit beberapa saat setelah diterima Satu Sehat
        for(int ulang=0;(ulang<5)&&nomor.equals("");ulang++){
            tunggu(2000);
            root=api.get("/ServiceRequest/"+idrujukan);
            if(root!=null){
                nomor=getNomorRujukan(root);
            }
        }
        Sequel.mengedittf("satu_sehat_rujuk_balik","no_rawat=?","no_rujuk_balik=?",2,new String[]{nomor,TNoRw.getText()});
        JOptionPane.showMessageDialog(null,"Rujuk balik berhasil dikirim.\n"+(nomor.equals("")?"No.Rujuk Balik belum terbit, silahkan ambil lagi melalui klik kanan di Data Rujuk Balik":"No.Rujuk Balik : "+nomor));
        String norawat=TNoRw.getText();
        SwingUtilities.invokeLater(() -> tampilResume(norawat));
    }

    private void ambilNomor(int baris) {
        root=api.get("/ServiceRequest/"+tbObat.getValueAt(baris,9).toString());
        if(root==null){
            JOptionPane.showMessageDialog(null,"No.Rujuk Balik gagal diambil. "+api.getPesan()+"..!!");
        }else if(getNomorRujukan(root).equals("")){
            JOptionPane.showMessageDialog(null,"No.Rujuk Balik belum terbit. Silahkan coba beberapa saat lagi..!!");
        }else if(Sequel.mengedittf("satu_sehat_rujuk_balik","no_rawat=?","no_rujuk_balik=?",2,new String[]{getNomorRujukan(root),tbObat.getValueAt(baris,0).toString()})==true){
            tbObat.setValueAt(getNomorRujukan(root),baris,8);
            JOptionPane.showMessageDialog(null,"No.Rujuk Balik : "+getNomorRujukan(root));
        }
    }

    private String getNomorRujukan(JsonNode rujukan) {
        for(JsonNode list:rujukan.path("identifier")){
            if(list.path("system").asText().contains("srb-number")){
                return list.path("value").asText();
            }
        }
        return "";
    }

    //rujuk balik mengacu ke Condition diagnosa, dikirim dulu bila belum ada
    private boolean cekCondition() {
        String status=Status.getText();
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
        try {
            ps=koneksi.prepareStatement(
                    "select date_format(satu_sehat_rujuk_balik.tanggal,'%d-%m-%Y') as tanggal,satu_sehat_rujuk_balik.kd_dokter,satu_sehat_rujuk_balik.kd_penyakit,satu_sehat_rujuk_balik.nm_penyakit,"+
                    "satu_sehat_rujuk_balik.id_faskes_tujuan,satu_sehat_rujuk_balik.nm_faskes_tujuan,satu_sehat_rujuk_balik.alamat_tujuan,satu_sehat_rujuk_balik.kriteria,satu_sehat_rujuk_balik.no_rujuk_balik,"+
                    "reg_periksa.status_lanjut,ifnull((select bridging_sep.no_sep from bridging_sep where bridging_sep.no_rawat=satu_sehat_rujuk_balik.no_rawat order by bridging_sep.tglsep desc limit 1),'') as no_sep "+
                    "from satu_sehat_rujuk_balik inner join reg_periksa on reg_periksa.no_rawat=satu_sehat_rujuk_balik.no_rawat where satu_sehat_rujuk_balik.no_rawat=?");
            try {
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                if(rs.next()){
                    BridgingResumeKlinisRujukan resume=new BridgingResumeKlinisRujukan(null,false);
                    resume.isCek();
                    resume.setNoRm("Rujuk Balik",norawat,rs.getString("status_lanjut"),rs.getString("no_rujuk_balik"),rs.getString("no_sep"),rs.getString("tanggal"),idorganisasi,
                        rs.getString("id_faskes_tujuan"),rs.getString("nm_faskes_tujuan"),rs.getString("alamat_tujuan"),rs.getString("kd_dokter"),rs.getString("kd_penyakit")+" - "+rs.getString("nm_penyakit"),rs.getString("kriteria"));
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

    private String getWaktu() {
        SimpleDateFormat formatutc = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        formatutc.setTimeZone(TimeZone.getTimeZone("UTC"));
        return formatutc.format(new Date())+"+00:00";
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

    private synchronized void tampilIDPasien() {
        IDPasien.setText(api.tampilIDPasien(Sequel.cariIsi("select pasien.no_ktp from pasien where pasien.no_rkm_medis=?",TNoRM.getText())));
    }

    public void emptTeks() {
        TNoRw.setText("");
        TNoRM.setText("");
        TPasien.setText("");
        Status.setText("");
        NoKartu.setText("");
        KdDokter.setText("");
        NmDokter.setText("");
        IDEncounter.setText("");
        IDPasien.setText("");
        KdPenyakit.setText("");
        NmPenyakit.setText("");
        IDFaskes.setText("");
        NmFaskes.setText("");
        AlamatFaskes.setText("");
        Kriteria.setText("");
        Instruksi.setText("");
        idasuransi="";
        idcondition="";
        idfaskes="";
        terkirim="";
        TenagaMedis.setSelectedIndex(0);
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnHapus.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnEdit.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnPrint.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnFaskes.setEnabled(akses.getsisrute_rujukan_keluar());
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
        executor.shutdownNow();
        super.dispose();
    }
}
