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
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

/**
 *
 * @author perpustakaan
 */
public final class SatuSehatRujukanMasuk extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private ApiSatuSehatRujukan api=new ApiSatuSehatRujukan();
    private String json="",idorganisasi="",link="";
    private JsonNode root;
    private final Map<String,String> namafaskes=new HashMap<>();
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public SatuSehatRujukanMasuk(java.awt.Frame parent, boolean modal) {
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
        DetailHTML.setEditable(false);
        DetailHTML.setEditorKit(kit);
        DetailHTML.setDocument(kit.createDefaultDocument());

        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "Tanggal","Nama Pasien","ID Pasien","Faskes Perujuk","Jenis","Keterangan","Jawaban",
            "No.Rujukan Nasional","No.Rawat","ID Service Request","ID Task","ID CarePlan","ID Encounter","ID Faskes Perujuk"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(120);
            }else if(i==1){
                column.setPreferredWidth(160);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(250);
            }else if(i==6){
                column.setPreferredWidth(75);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(105);
            }else if(i==9){
                column.setPreferredWidth(220);
            }else if(i==10){
                column.setPreferredWidth(220);
            }else if(i==11){
                column.setPreferredWidth(220);
            }else if(i==12){
                column.setPreferredWidth(220);
            }else if(i==13){
                column.setPreferredWidth(96);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        NoRujukan.setDocument(new batasInput((byte)60).getKata(NoRujukan));
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));

        try {
            idorganisasi=koneksiDB.IDSATUSEHAT();
            link=koneksiDB.URLFHIRSATUSEHAT();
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
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel1 = new widget.Label();
        NoRujukan = new widget.TextBox();
        BtnCariNomor = new widget.Button();
        jLabel2 = new widget.Label();
        Tanggal = new widget.TextBox();
        jLabel3 = new widget.Label();
        Jenis = new widget.TextBox();
        jLabel4 = new widget.Label();
        IDPasien = new widget.TextBox();
        NmPasien = new widget.TextBox();
        jLabel5 = new widget.Label();
        Jawaban = new widget.TextBox();
        jLabel6 = new widget.Label();
        IDFaskes = new widget.TextBox();
        NmFaskes = new widget.TextBox();
        jLabel7 = new widget.Label();
        Keterangan = new widget.TextBox();
        jLabel8 = new widget.Label();
        ScrollDetail = new widget.ScrollPane();
        DetailHTML = new widget.editorpane();
        BtnDetail = new widget.Button();
        jLabel9 = new widget.Label();
        TNoRw = new widget.TextBox();
        TNoRM = new widget.TextBox();
        TPasien = new widget.TextBox();
        jLabelInfo = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel10 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel11 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel12 = new widget.Label();
        CmbJawaban = new widget.ComboBox();
        jLabel13 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel14 = new widget.Label();
        LCount = new widget.Label();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnTerima = new widget.Button();
        BtnTolak = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rujukan Masuk Satu Sehat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 458));
        FormInput.setLayout(null);

        jLabel1.setText("No.Rujukan :");
        jLabel1.setName("jLabel1"); // NOI18N
        FormInput.add(jLabel1);
        jLabel1.setBounds(0, 10, 100, 23);

        NoRujukan.setName("NoRujukan"); // NOI18N
        NoRujukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoRujukanKeyPressed(evt);
            }
        });
        FormInput.add(NoRujukan);
        NoRujukan.setBounds(104, 10, 250, 23);

        BtnCariNomor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariNomor.setMnemonic('1');
        BtnCariNomor.setToolTipText("Alt+1 : Cari No.Rujukan Nasional di Satu Sehat");
        BtnCariNomor.setName("BtnCariNomor"); // NOI18N
        BtnCariNomor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariNomorActionPerformed(evt);
            }
        });
        BtnCariNomor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariNomorKeyPressed(evt);
            }
        });
        FormInput.add(BtnCariNomor);
        BtnCariNomor.setBounds(356, 10, 28, 23);

        jLabel2.setText("Tanggal :");
        jLabel2.setName("jLabel2"); // NOI18N
        FormInput.add(jLabel2);
        jLabel2.setBounds(384, 10, 65, 23);

        Tanggal.setEditable(false);
        Tanggal.setBackground(new java.awt.Color(245, 250, 240));
        Tanggal.setHighlighter(null);
        Tanggal.setName("Tanggal"); // NOI18N
        FormInput.add(Tanggal);
        Tanggal.setBounds(453, 10, 120, 23);

        jLabel3.setText("Jenis :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(577, 10, 75, 23);

        Jenis.setEditable(false);
        Jenis.setBackground(new java.awt.Color(245, 250, 240));
        Jenis.setHighlighter(null);
        Jenis.setName("Jenis"); // NOI18N
        FormInput.add(Jenis);
        Jenis.setBounds(656, 10, 78, 23);

        jLabel4.setText("Pasien Dirujuk :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 40, 100, 23);

        IDPasien.setEditable(false);
        IDPasien.setBackground(new java.awt.Color(245, 250, 240));
        IDPasien.setHighlighter(null);
        IDPasien.setName("IDPasien"); // NOI18N
        FormInput.add(IDPasien);
        IDPasien.setBounds(104, 40, 125, 23);

        NmPasien.setEditable(false);
        NmPasien.setBackground(new java.awt.Color(245, 250, 240));
        NmPasien.setHighlighter(null);
        NmPasien.setName("NmPasien"); // NOI18N
        FormInput.add(NmPasien);
        NmPasien.setBounds(231, 40, 342, 23);

        jLabel5.setText("Jawaban :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(577, 40, 75, 23);

        Jawaban.setEditable(false);
        Jawaban.setBackground(new java.awt.Color(245, 250, 240));
        Jawaban.setHighlighter(null);
        Jawaban.setName("Jawaban"); // NOI18N
        FormInput.add(Jawaban);
        Jawaban.setBounds(656, 40, 78, 23);

        jLabel6.setText("Faskes Perujuk :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput.add(jLabel6);
        jLabel6.setBounds(0, 70, 100, 23);

        IDFaskes.setEditable(false);
        IDFaskes.setBackground(new java.awt.Color(245, 250, 240));
        IDFaskes.setHighlighter(null);
        IDFaskes.setName("IDFaskes"); // NOI18N
        FormInput.add(IDFaskes);
        IDFaskes.setBounds(104, 70, 125, 23);

        NmFaskes.setEditable(false);
        NmFaskes.setBackground(new java.awt.Color(245, 250, 240));
        NmFaskes.setHighlighter(null);
        NmFaskes.setName("NmFaskes"); // NOI18N
        FormInput.add(NmFaskes);
        NmFaskes.setBounds(231, 70, 503, 23);

        jLabel7.setText("Keterangan :");
        jLabel7.setName("jLabel7"); // NOI18N
        FormInput.add(jLabel7);
        jLabel7.setBounds(0, 100, 100, 23);

        Keterangan.setEditable(false);
        Keterangan.setBackground(new java.awt.Color(245, 250, 240));
        Keterangan.setHighlighter(null);
        Keterangan.setName("Keterangan"); // NOI18N
        FormInput.add(Keterangan);
        Keterangan.setBounds(104, 100, 630, 23);

        jLabel8.setText("Detail Rujukan :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(0, 130, 100, 23);

        ScrollDetail.setName("ScrollDetail"); // NOI18N
        ScrollDetail.setOpaque(true);

        DetailHTML.setBorder(null);
        DetailHTML.setName("DetailHTML"); // NOI18N
        ScrollDetail.setViewportView(DetailHTML);
        FormInput.add(ScrollDetail);
        ScrollDetail.setBounds(104, 130, 600, 260);

        BtnDetail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/refresh.png"))); // NOI18N
        BtnDetail.setMnemonic('2');
        BtnDetail.setToolTipText("Alt+2 : Ambil detail rujukan dari Satu Sehat");
        BtnDetail.setName("BtnDetail"); // NOI18N
        BtnDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDetailActionPerformed(evt);
            }
        });
        BtnDetail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDetailKeyPressed(evt);
            }
        });
        FormInput.add(BtnDetail);
        BtnDetail.setBounds(706, 130, 28, 23);

        jLabel9.setText("No.Rawat :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 395, 100, 23);

        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(104, 395, 131, 23);

        TNoRM.setEditable(false);
        TNoRM.setBackground(new java.awt.Color(245, 250, 240));
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(237, 395, 90, 23);

        TPasien.setEditable(false);
        TPasien.setBackground(new java.awt.Color(245, 250, 240));
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(329, 395, 405, 23);

        jLabelInfo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelInfo.setText("* Isi No.Rawat kunjungan pasien di faskes ini lalu klik Simpan, rujukan akan ikut terkirim di Encounter pasien");
        jLabelInfo.setName("jLabelInfo"); // NOI18N
        FormInput.add(jLabelInfo);
        jLabelInfo.setBounds(104, 425, 630, 23);
        scrollInput.setViewportView(FormInput);
        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);
        TabRawat.addTab("Input Rujukan Masuk", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data rujukan masuk");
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

        jLabel10.setText("Tgl.Rujukan :");
        jLabel10.setName("jLabel10"); // NOI18N
        jLabel10.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel10);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel11.setText("s.d.");
        jLabel11.setName("jLabel11"); // NOI18N
        jLabel11.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel11);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel12.setText("Jawaban :");
        jLabel12.setName("jLabel12"); // NOI18N
        jLabel12.setPreferredSize(new java.awt.Dimension(65, 23));
        panelGlass9.add(jLabel12);

        CmbJawaban.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Menunggu", "Diterima", "Ditolak", "Dibatalkan" }));
        CmbJawaban.setName("CmbJawaban"); // NOI18N
        CmbJawaban.setPreferredSize(new java.awt.Dimension(110, 23));
        panelGlass9.add(CmbJawaban);

        jLabel13.setText("Key Word :");
        jLabel13.setName("jLabel13"); // NOI18N
        jLabel13.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel13);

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

        jLabel14.setText("Record :");
        jLabel14.setName("jLabel14"); // NOI18N
        jLabel14.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel14);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(LCount);
        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);
        TabRawat.addTab("Data Rujukan Masuk", internalFrame3);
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

        BtnTerima.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnTerima.setMnemonic('R');
        BtnTerima.setText("Terima");
        BtnTerima.setToolTipText("Alt+R");
        BtnTerima.setName("BtnTerima"); // NOI18N
        BtnTerima.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnTerima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTerimaActionPerformed(evt);
            }
        });
        BtnTerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTerimaKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnTerima);

        BtnTolak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnTolak.setMnemonic('O');
        BtnTolak.setText("Tolak");
        BtnTolak.setToolTipText("Alt+O");
        BtnTolak.setName("BtnTolak"); // NOI18N
        BtnTolak.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnTolak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTolakActionPerformed(evt);
            }
        });
        BtnTolak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTolakKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnTolak);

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

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        TabRawat.setSelectedIndex(1);
        runBackground(() ->tampil());
    }//GEN-LAST:event_formWindowOpened

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data rujukan yang mau disimpan di Data Rujukan Masuk..!!");
            TabRawat.setSelectedIndex(1);
        }else if(TNoRw.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"No.Rawat");
        }else{
            int baris=tbObat.getSelectedRow();
            runBackground(() ->hubungkan(baris));
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else{
            emptTeks();
        }
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus di Data Rujukan Masuk..!!");
            TabRawat.setSelectedIndex(1);
        }else if(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini belum disimpan dengan No.Rawat..!!");
        }else if(JOptionPane.showConfirmDialog(rootPane,"No.Rawat "+tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()+" akan dilepas dari rujukan ini. Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            if(Sequel.meghapustf("satu_sehat_rujukan_masuk","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),8).toString())==true){
                tbObat.setValueAt("",tbObat.getSelectedRow(),8);
                getData();
                JOptionPane.showMessageDialog(null,"No.Rawat berhasil dilepas dari rujukan. Bila Encounter pasien sudah terkirim, silahkan update Encounter tersebut..!!");
            }
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnTerimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTerimaActionPerformed
        jawab(true);
    }//GEN-LAST:event_BtnTerimaActionPerformed

    private void BtnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTolakActionPerformed
        jawab(false);
    }//GEN-LAST:event_BtnTolakActionPerformed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        CmbJawaban.setSelectedIndex(0);
        TabRawat.setSelectedIndex(1);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariNomorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariNomorActionPerformed
        if(NoRujukan.getText().trim().equals("")){
            Valid.textKosong(NoRujukan,"No.Rujukan");
        }else{
            runBackground(() ->cariNomor());
        }
    }//GEN-LAST:event_BtnCariNomorActionPerformed

    private void BtnDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDetailActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data rujukan yang mau dilihat di Data Rujukan Masuk..!!");
            TabRawat.setSelectedIndex(1);
        }else{
            int baris=tbObat.getSelectedRow();
            runBackground(() ->tampilDetail(baris));
        }
    }//GEN-LAST:event_BtnDetailActionPerformed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if((TabRawat.getSelectedIndex()==1)&&(tabMode.getRowCount()==0)){
            runBackground(() ->tampil());
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if((tabMode.getRowCount()!=0)&&(ceksukses==false)){
            getData();
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
                BtnDetailActionPerformed(null);
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if((tabMode.getRowCount()!=0)&&(ceksukses==false)){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                getData();
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                getData();
                TabRawat.setSelectedIndex(0);
                BtnDetailActionPerformed(null);
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try{
            htmlContent = new StringBuilder();
            htmlContent.append("<tr class='isi2'>").
                            append("<td valign='top' colspan='14' align='center'>").
                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                append("<font size='2' face='Tahoma'>DATA RUJUKAN MASUK SATU SEHAT<br><br></font>").
                            append("</td>").
                        append("</tr>").
                        append("<tr class='isi'>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Faskes Perujuk</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jawaban</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Service Request</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Task</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID CarePlan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Encounter</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Faskes Perujuk</b></td>").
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
                            append("</tr>");
            }
            LoadHTML.setText(
                "<html>"+
                  "<table width='2200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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
                    f = new File("DataRujukanMasukSatuSehat.html");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Desktop.getDesktop().browse(f.toURI());
                    break;
                case "Laporan 2 (WPS)":
                    f = new File("DataRujukanMasukSatuSehat.wps");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUKAN MASUK SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 3 (Excel)":
                    f = new File("DataRujukanMasukSatuSehat.xls");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUKAN MASUK SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 4 (CSV)":
                    f = new File("DataRujukanMasukSatuSehat.csv");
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

    private void NoRujukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoRujukanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariNomorActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnKeluar,BtnCariNomor);
        }
    }//GEN-LAST:event_NoRujukanKeyPressed

    private void BtnCariNomorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariNomorKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariNomorActionPerformed(null);
        }else{
            Valid.pindah(evt,NoRujukan,BtnDetail);
        }
    }//GEN-LAST:event_BtnCariNomorKeyPressed

    private void BtnDetailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDetailKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnDetailActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCariNomor,TNoRw);
        }
    }//GEN-LAST:event_BtnDetailKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            isRawat();
        }else{
            Valid.pindah(evt,BtnDetail,BtnSimpan);
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,TNoRw,BtnBatal);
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
            Valid.pindah(evt,BtnBatal,BtnTerima);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnTerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTerimaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTerimaActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnHapus,BtnTolak);
        }
    }//GEN-LAST:event_BtnTerimaKeyPressed

    private void BtnTolakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTolakKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTolakActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnTerima,BtnPrint);
        }
    }//GEN-LAST:event_BtnTolakKeyPressed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnTolak,BtnAll);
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

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SatuSehatRujukanMasuk dialog = new SatuSehatRujukanMasuk(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnCariNomor;
    private widget.Button BtnDetail;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnTerima;
    private widget.Button BtnTolak;
    private widget.ComboBox CmbJawaban;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.editorpane DetailHTML;
    private widget.PanelBiasa FormInput;
    private widget.TextBox IDFaskes;
    private widget.TextBox IDPasien;
    private widget.TextBox Jawaban;
    private widget.TextBox Jenis;
    private widget.TextBox Keterangan;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox NmFaskes;
    private widget.TextBox NmPasien;
    private widget.TextBox NoRujukan;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollDetail;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabRawat;
    private widget.TextBox Tanggal;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel2;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private widget.Label jLabelInfo;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        String awal=Valid.SetTgl(DTPCari1.getSelectedItem()+""),akhir=Valid.SetTgl(DTPCari2.getSelectedItem()+""),
               alamat="/Task?owner="+idorganisasi+"&code=referral-approval-request&_include=Task:based-on&_count=100";
        Map<String,JsonNode> rencana=new HashMap<>();
        //diurutkan dari rujukan terbaru
        Map<String,JsonNode> tugas=new TreeMap<>(Collections.reverseOrder());
        Map<String,String> terhubung=new HashMap<>();
        Set<String> halaman=new HashSet<>();
        while((!alamat.equals(""))&&halaman.add(alamat)&&(halaman.size()<=50)){
            root=api.get(alamat);
            if(root==null){
                LCount.setText("0");
                JOptionPane.showMessageDialog(null,"Rujukan masuk gagal diambil. "+api.getPesan()+"..!!");
                return;
            }
            for(JsonNode list:root.path("entry")){
                if(list.path("resource").path("resourceType").asText().equals("CarePlan")){
                    rencana.put(list.path("resource").path("id").asText(),list.path("resource"));
                }else if(list.path("resource").path("resourceType").asText().equals("Task")){
                    tugas.put(getTanggal(list.path("resource").path("authoredOn").asText())+list.path("resource").path("id").asText(),list.path("resource"));
                }
            }
            alamat="";
            for(JsonNode list:root.path("link")){
                if(list.path("relation").asText().equals("next")){
                    alamat=list.path("url").asText();
                    //halaman berikutnya hanya diambil dari alamat server yang sama
                    if(alamat.startsWith(link)){
                        alamat=alamat.substring(link.length());
                    }else if(alamat.contains("/Task?")){
                        alamat=alamat.substring(alamat.indexOf("/Task?"));
                    }else{
                        alamat="";
                    }
                }
            }
        }
        try {
            ps=koneksi.prepareStatement("select satu_sehat_rujukan_masuk.id_task,satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.tanggal>=?");
            try {
                ps.setString(1,awal+" 00:00:00");
                rs=ps.executeQuery();
                while(rs.next()){
                    terhubung.put(rs.getString("id_task"),rs.getString("no_rawat"));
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
        for(JsonNode task:tugas.values()){
            String tanggal=getTanggal(task.path("authoredOn").asText()),jawaban=getJawaban(task),idcareplan=getID(task.path("basedOn").path(0));
            if((!tanggal.equals(""))&&(tanggal.substring(0,10).compareTo(awal)>=0)&&(tanggal.substring(0,10).compareTo(akhir)<=0)&&(CmbJawaban.getSelectedIndex()==0||jawaban.equals(CmbJawaban.getSelectedItem().toString()))){
                JsonNode careplan=rencana.get(idcareplan);
                String nama=task.path("for").path("display").asText(),keterangan="",jenis="";
                if(careplan!=null){
                    if(nama.equals("")){
                        nama=careplan.path("subject").path("display").asText();
                    }
                    keterangan=careplan.path("description").asText();
                    jenis=careplan.path("category").toString().contains("736353004")?"Ranap":(careplan.path("category").toString().contains("TK000068")?"IGD":"");
                }
                String perujuk=getNamaFaskes(task.path("requester")),norawat=(terhubung.containsKey(task.path("id").asText())?terhubung.get(task.path("id").asText()):"");
                if((nama+" "+getID(task.path("for"))+" "+perujuk+" "+keterangan+" "+norawat).toLowerCase().contains(TCari.getText().trim().toLowerCase())){
                    tabMode.addRow(new Object[]{
                        tanggal,nama,getID(task.path("for")),perujuk,jenis,keterangan,jawaban,"",norawat,"",
                        task.path("id").asText(),idcareplan,getID(task.path("encounter")),getID(task.path("requester"))
                    });
                }
            }
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    //rujukan rawat jalan tidak melalui permintaan persetujuan, dicari langsung dari nomor rujukan
    private void cariNomor() {
        Valid.tabelKosong(tabMode);
        try {
            for(String sistem:new String[]{"referral-number-satusehat","referral-number-pcare","referral-number"}){
                if(tabMode.getRowCount()==0){
                    root=api.get("/ServiceRequest?identifier="+URLEncoder.encode("http://sys-ids.kemkes.go.id/"+sistem+"|"+NoRujukan.getText().trim(),"UTF-8"));
                    if(root==null){
                        JOptionPane.showMessageDialog(null,"Nomor rujukan gagal dicari. "+api.getPesan()+"..!!");
                        return;
                    }
                    for(JsonNode list:root.path("entry")){
                        JsonNode rujukan=list.path("resource");
                        if(rujukan.path("resourceType").asText().equals("ServiceRequest")&&rujukan.path("category").toString().contains("3457005")&&getID(rujukan.path("performer").path(0)).equals(idorganisasi)){
                            tabMode.addRow(new Object[]{
                                getTanggal(rujukan.path("authoredOn").asText().equals("")?rujukan.path("occurrenceDateTime").asText():rujukan.path("authoredOn").asText()),rujukan.path("subject").path("display").asText(),
                                getID(rujukan.path("subject")),getNamaFaskes(rujukan.path("requester")),getJenis(rujukan),rujukan.path("code").path("text").asText(),"",getNomorRujukan(rujukan),
                                Sequel.cariIsi("select satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.id_servicerequest=?",rujukan.path("id").asText()),rujukan.path("id").asText(),"",getID(rujukan.path("basedOn").path(0)),getID(rujukan.path("encounter")),getID(rujukan.path("requester"))
                            });
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Nomor rujukan tidak ditemukan atau tidak ditujukan ke faskes ini..!!");
        }else{
            tbObat.setRowSelectionInterval(0,0);
            getData();
            tampilDetail(0);
        }
    }

    private void jawab(boolean terima) {
        if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu rujukan masuk yang mau dijawab di Data Rujukan Masuk..!!");
            TabRawat.setSelectedIndex(1);
        }else if(!tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().equals("Menunggu")){
            JOptionPane.showMessageDialog(null,"Maaf, hanya rujukan yang masih menunggu yang bisa dijawab..!!");
        }else if(JOptionPane.showConfirmDialog(rootPane,"Rujukan pasien "+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+" dari "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+" akan "+(terima==true?"DITERIMA":"DITOLAK")+". Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            int baris=tbObat.getSelectedRow();
            runBackground(() ->kirimJawaban(baris,terima));
        }
    }

    private void kirimJawaban(int baris,boolean terima) {
        String idtask=tbObat.getValueAt(baris,10).toString();
        //status dibaca ulang karena bisa sudah dibatalkan faskes perujuk
        root=api.get("/Task/"+idtask);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Rujukan gagal dibaca. "+api.getPesan()+"..!!");
            return;
        }else if(!getID(root.path("owner")).equals(idorganisasi)){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini tidak ditujukan ke faskes ini..!!");
            return;
        }else if(!getJawaban(root).equals("Menunggu")){
            tbObat.setValueAt(getJawaban(root),baris,6);
            Jawaban.setText(getJawaban(root));
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini sudah "+getJawaban(root)+"..!!");
            return;
        }
        StringBuilder output = new StringBuilder();
        for(JsonNode list:root.path("output")){
            output.append(list.toString()).append(",");
        }
        json="[" +
                "{" +
                    "\"op\": \"test\"," +
                    "\"path\": \"/status\"," +
                    "\"value\": \""+root.path("status").asText()+"\"" +
                "}," +
                "{" +
                    "\"op\": \"replace\"," +
                    "\"path\": \"/status\"," +
                    "\"value\": \"completed\"" +
                "}," +
                "{" +
                    "\"op\": \"add\"," +
                    "\"path\": \"/output\"," +
                    "\"value\": [" +
                        output.toString() +
                        "{" +
                            "\"type\": {" +
                                "\"coding\": [" +
                                    "{" +
                                        "\"system\": \"http://terminology.kemkes.go.id\"," +
                                        "\"code\": \"response-referral-task\"," +
                                        "\"display\": \"Response referral task\"" +
                                    "}" +
                                "]," +
                                "\"text\": \"Respon atas Task Rujukan\"" +
                            "}," +
                            "\"valueCoding\": {" +
                                "\"system\": \"http://hl7.org/fhir/task-status\"," +
                                "\"code\": \""+(terima==true?"accepted":"rejected")+"\"," +
                                "\"display\": \""+(terima==true?"Accepted":"Rejected")+"\"" +
                            "}" +
                        "}" +
                    "]" +
                "}" +
             "]";
        output=null;
        if(api.patch("/Task/"+idtask,json)==null){
            JOptionPane.showMessageDialog(null,"Jawaban gagal dikirim. "+api.getPesan()+"..!!");
            return;
        }
        root=api.get("/Task/"+idtask);
        if((root!=null)&&getJawaban(root).equals(terima==true?"Diterima":"Ditolak")){
            tbObat.setValueAt(getJawaban(root),baris,6);
            Jawaban.setText(getJawaban(root));
            JOptionPane.showMessageDialog(null,"Jawaban berhasil dikirim, rujukan "+getJawaban(root)+"..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Jawaban sudah dikirim tetapi belum tercatat di Satu Sehat. Silahkan tampilkan ulang rujukan masuk..!!");
        }
    }

    private void tampilDetail(int baris) {
        StringBuilder detail = new StringBuilder();
        cariRujukan(baris);
        NoRujukan.setText(tbObat.getValueAt(baris,7).toString());
        detail.append(getBaris("Tanggal",tbObat.getValueAt(baris,0).toString())).
               append(getBaris("Pasien",tbObat.getValueAt(baris,1).toString()+" ("+tbObat.getValueAt(baris,2).toString()+")")).
               append(getBaris("Faskes Perujuk",tbObat.getValueAt(baris,3).toString())).
               append(getBaris("Jawaban",tbObat.getValueAt(baris,6).toString())).
               append(getBaris("No.Rujukan Nasional",(tbObat.getValueAt(baris,7).toString().equals("")?"Belum ada, faskes perujuk belum mengirim rujukan":tbObat.getValueAt(baris,7).toString())));
        if(!tbObat.getValueAt(baris,11).toString().equals("")){
            root=api.get("/CarePlan/"+tbObat.getValueAt(baris,11).toString());
            if(root!=null){
                detail.append(getBaris("Rencana Rujukan",root.path("title").asText()+". "+root.path("description").asText())).
                       append(getBaris("Dokter Perujuk",root.path("author").path("display").asText()));
                for(JsonNode list:root.path("activity")){
                    detail.append(getBaris("Layanan",list.path("detail").path("code").path("coding").path(0).path("display").asText()));
                }
            }
        }
        if(!tbObat.getValueAt(baris,10).toString().equals("")){
            root=api.get("/Task/"+tbObat.getValueAt(baris,10).toString());
            if((root!=null)&&root.path("reasonReference").path("reference").asText().startsWith("Condition/")){
                root=api.get("/"+root.path("reasonReference").path("reference").asText());
                if(root!=null){
                    detail.append(getBaris("Diagnosa",root.path("code").path("coding").path(0).path("code").asText()+" "+root.path("code").path("coding").path(0).path("display").asText()));
                }
            }
        }
        if(!tbObat.getValueAt(baris,9).toString().equals("")){
            root=api.get("/ServiceRequest/"+tbObat.getValueAt(baris,9).toString());
            if(root!=null){
                for(JsonNode list:root.path("reasonReference")){
                    if(list.path("reference").asText().startsWith("Condition/")&&(!detail.toString().contains(">Diagnosa<"))){
                        JsonNode diagnosa=api.get("/"+list.path("reference").asText());
                        if(diagnosa!=null){
                            detail.append(getBaris("Diagnosa",diagnosa.path("code").path("coding").path(0).path("code").asText()+" "+diagnosa.path("code").path("coding").path(0).path("display").asText()));
                        }
                    }
                }
                for(JsonNode list:root.path("locationCode")){
                    detail.append(getBaris("Transportasi/Lokasi",(list.path("coding").path(0).path("display").asText()+" "+list.path("text").asText()).trim()));
                }
                detail.append(getBaris("Instruksi Pasien",root.path("patientInstruction").asText()));
            }
        }
        DetailHTML.setText("<html><table width='100%' border='0' cellpadding='2px' cellspacing='0'>"+detail.toString()+"</table></html>");
        DetailHTML.setCaretPosition(0);
        detail=null;
    }

    private String getBaris(String judul,String isi) {
        return "<tr class='isi2'><td valign='top' width='20%'>"+judul+"</td><td valign='top' width='1%'>:</td><td valign='top' width='79%'>"+isi.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")+"</td></tr>";
    }

    //rujukan final dicari dari pasien dan kunjungan faskes perujuk yang sama
    private void cariRujukan(int baris) {
        if(tbObat.getValueAt(baris,9).toString().equals("")&&(!tbObat.getValueAt(baris,2).toString().equals(""))&&(!tbObat.getValueAt(baris,12).toString().equals(""))){
            root=api.get("/ServiceRequest?subject="+tbObat.getValueAt(baris,2).toString()+"&encounter="+tbObat.getValueAt(baris,12).toString());
            if(root!=null){
                for(JsonNode list:root.path("entry")){
                    if(list.path("resource").path("category").toString().contains("3457005")&&getID(list.path("resource").path("performer").path(0)).equals(idorganisasi)){
                        tbObat.setValueAt(getNomorRujukan(list.path("resource")),baris,7);
                        tbObat.setValueAt(list.path("resource").path("id").asText(),baris,9);
                    }
                }
            }
        }
    }

    //ID rujukan yang terhubung dikirim sebagai basedOn pada Encounter pasien
    private void hubungkan(int baris) {
        String nik=Sequel.cariIsi("select pasien.no_ktp from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where reg_periksa.no_rawat=?",TNoRw.getText().trim());
        if((nik==null)||nik.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, No.Rawat tidak ditemukan atau No.KTP pasien masih kosong..!!");
            return;
        }
        String idpasien=api.tampilIDPasien(nik);
        if(idpasien.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, ID Satu Sehat pasien tidak ditemukan..!!");
            return;
        }else if(!idpasien.equals(tbObat.getValueAt(baris,2).toString())){
            JOptionPane.showMessageDialog(null,"Maaf, pasien pada No.Rawat tersebut berbeda dengan pasien yang dirujuk..!!");
            return;
        }
        cariRujukan(baris);
        if(tbObat.getValueAt(baris,9).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, faskes perujuk belum mengirim rujukan finalnya ke Satu Sehat. Silahkan ulangi setelah rujukan terkirim..!!");
            return;
        }
        if(Sequel.menyimpantf("satu_sehat_rujukan_masuk","?,?,?,?,?,?,?,now(),?",8,new String[]{
                TNoRw.getText().trim(),tbObat.getValueAt(baris,9).toString(),tbObat.getValueAt(baris,7).toString(),tbObat.getValueAt(baris,10).toString(),tbObat.getValueAt(baris,11).toString(),
                tbObat.getValueAt(baris,13).toString(),BridgingLogAPI.teks(tbObat.getValueAt(baris,3).toString(),150),akses.getkode()
            },"no_rawat=?","id_servicerequest=?,no_rujukan_satusehat=?,id_task=?,id_careplan=?,id_faskes_perujuk=?,nm_faskes_perujuk=?,tanggal=now(),nip=?",8,new String[]{
                tbObat.getValueAt(baris,9).toString(),tbObat.getValueAt(baris,7).toString(),tbObat.getValueAt(baris,10).toString(),tbObat.getValueAt(baris,11).toString(),
                tbObat.getValueAt(baris,13).toString(),BridgingLogAPI.teks(tbObat.getValueAt(baris,3).toString(),150),akses.getkode(),TNoRw.getText().trim()
            })==true){
            tbObat.setValueAt(TNoRw.getText().trim(),baris,8);
            NoRujukan.setText(tbObat.getValueAt(baris,7).toString());
            isRawat();
            JOptionPane.showMessageDialog(null,"Rujukan berhasil dihubungkan dengan No.Rawat "+TNoRw.getText().trim()+". Silahkan kirim atau update Encounter pasien tersebut..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, rujukan gagal dihubungkan..!!");
        }
    }

    private String getJawaban(JsonNode task) {
        for(JsonNode list:task.path("output")){
            if(list.path("type").path("coding").path(0).path("code").asText().equals("response-referral-task")){
                if(list.path("valueCoding").path("code").asText().equals("accepted")){
                    return "Diterima";
                }else if(list.path("valueCoding").path("code").asText().equals("rejected")){
                    return "Ditolak";
                }
            }
        }
        return (task.path("status").asText().equals("cancelled")?"Dibatalkan":"Menunggu");
    }

    private String getJenis(JsonNode rujukan) {
        switch (rujukan.path("code").path("coding").path(0).path("code").asText()) {
            case "737481003":
                return "Ranap";
            case "385868005":
                return "IGD";
            case "737492002":
                return "Ralan";
            default:
                return "";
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

    private String getNamaFaskes(JsonNode faskes) {
        if(!faskes.path("display").asText().equals("")){
            return faskes.path("display").asText();
        }
        String id=getID(faskes);
        if((!id.equals(""))&&(!namafaskes.containsKey(id))){
            JsonNode organisasi=api.get("/Organization/"+id);
            namafaskes.put(id,(organisasi==null?id:organisasi.path("name").asText()));
        }
        return (id.equals("")?"":namafaskes.get(id));
    }

    private String getID(JsonNode referensi) {
        String id=referensi.path("reference").asText();
        return (id.contains("/")?id.substring(id.lastIndexOf("/")+1):"");
    }

    //waktu Satu Sehat memakai UTC
    private String getTanggal(String waktu) {
        try {
            return OffsetDateTime.parse(waktu).atZoneSameInstant(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (Exception e) {
            return "";
        }
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            Tanggal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            NmPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            IDPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            NmFaskes.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Jenis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Keterangan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            Jawaban.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            NoRujukan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            IDFaskes.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            DetailHTML.setText("");
            isRawat();
        }
    }

    private void isRawat() {
        TNoRM.setText("");
        TPasien.setText("");
        if(!TNoRw.getText().trim().equals("")){
            TNoRM.setText(Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText().trim()));
            TPasien.setText(Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis=?",TNoRM.getText()));
        }
    }

    public void emptTeks() {
        NoRujukan.setText("");
        Tanggal.setText("");
        Jenis.setText("");
        Jawaban.setText("");
        IDPasien.setText("");
        NmPasien.setText("");
        IDFaskes.setText("");
        NmFaskes.setText("");
        Keterangan.setText("");
        DetailHTML.setText("");
        TNoRw.setText("");
        TNoRM.setText("");
        TPasien.setText("");
        tbObat.clearSelection();
        TabRawat.setSelectedIndex(0);
        NoRujukan.requestFocus();
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnHapus.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnTerima.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnTolak.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnDetail.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnPrint.setEnabled(akses.getsisrute_rujukan_masuk());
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
