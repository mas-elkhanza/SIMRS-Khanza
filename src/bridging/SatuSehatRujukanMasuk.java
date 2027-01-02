/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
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
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import simrskhanza.DlgIGD;
import simrskhanza.DlgReg;

/**
 *
 * @author perpustakaan
 */
public final class SatuSehatRujukanMasuk extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private int i=0;
    private ApiSatuSehatRujukan api=new ApiSatuSehatRujukan();
    private SatuSehatCekNIK cekViaSatuSehat=new SatuSehatCekNIK();
    private String json="",idorganisasi="",alarm="",hari="";
    private String tanggalrujukan="",namapasien="",namafaskes="",jenisrujukan="",jawabanrujukan="",statusregistrasi="",norujukan="",norawat="",
                   idpasien="",idservicerequest="",idtask="",idcareplan="",idfaskes="";
    private int barisdipilih=0;
    private long sisamenit=0;
    private SimpleDateFormat formatsatusehat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX"),formatkhanza = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private JsonNode root;
    private JsonNode response;
    private HashMap<String,String> daftarnama=new HashMap<>();
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false,otomatis = false,aktif = true;
    private Timer timerJam;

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
                "Tgl.Rujukan","Nama Pasien","Faskes Perujuk","Jenis","Jawaban","Sisa Waktu(Menit)","Registrasi",
                "No.Rujukan Nasional","No.Rawat","Keterangan","ID Pasien","ID Service Request","ID Task","ID CarePlan",
                "ID Encounter","ID Faskes Perujuk"
            }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 16; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(120);
            }else if(i==1){
                column.setPreferredWidth(160);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(85);
            }else if(i==5){
                column.setPreferredWidth(97);
            }else if(i==6){
                column.setPreferredWidth(120);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(105);
            }else if(i==9){
                column.setPreferredWidth(250);
            }else if(i==10){
                column.setPreferredWidth(100);
            }else if(i==11){
                column.setPreferredWidth(220);
            }else if(i==12){
                column.setPreferredWidth(220);
            }else if(i==13){
                column.setPreferredWidth(220);
            }else if(i==14){
                column.setPreferredWidth(220);
            }else if(i==15){
                column.setPreferredWidth(96);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));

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
        MnHubungkan = new widget.MenuItem();
        MnLepas = new widget.MenuItem();
        WindowDetail = new javax.swing.JDialog();
        internalFrame3 = new widget.InternalFrame();
        ScrollDetail = new widget.ScrollPane();
        DetailHTML = new widget.editorpane();
        panelGlass10 = new widget.panelisi();
        BtnCloseDetail = new widget.Button();
        internalFrame1 = new widget.InternalFrame();
        internalFrame2 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel3 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel4 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel5 = new widget.Label();
        CmbJenis = new widget.ComboBox();
        jLabel6 = new widget.Label();
        CmbJawaban = new widget.ComboBox();
        jLabel7 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        panelGlass8 = new widget.panelisi();
        jLabel1 = new widget.Label();
        LCount = new widget.Label();
        BtnDetail = new widget.Button();
        BtnTerima = new widget.Button();
        BtnTolak = new widget.Button();
        BtnRegist = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnHubungkan.setBackground(new java.awt.Color(255, 255, 254));
        MnHubungkan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnHubungkan.setForeground(new java.awt.Color(50, 50, 50));
        MnHubungkan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnHubungkan.setText("Hubungkan Dengan No.Rawat");
        MnHubungkan.setName("MnHubungkan"); // NOI18N
        MnHubungkan.setPreferredSize(new java.awt.Dimension(240, 28));
        MnHubungkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnHubungkanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnHubungkan);

        MnLepas.setBackground(new java.awt.Color(255, 255, 254));
        MnLepas.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnLepas.setForeground(new java.awt.Color(50, 50, 50));
        MnLepas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnLepas.setText("Lepas Dari No.Rawat");
        MnLepas.setName("MnLepas"); // NOI18N
        MnLepas.setPreferredSize(new java.awt.Dimension(240, 28));
        MnLepas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnLepasActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnLepas);

        WindowDetail.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowDetail.setName("WindowDetail"); // NOI18N
        WindowDetail.setUndecorated(true);
        WindowDetail.setResizable(false);

        internalFrame3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Detail Rujukan Masuk ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollDetail.setName("ScrollDetail"); // NOI18N
        ScrollDetail.setOpaque(true);
        ScrollDetail.setPreferredSize(new java.awt.Dimension(452, 200));

        DetailHTML.setBorder(null);
        DetailHTML.setName("DetailHTML"); // NOI18N
        ScrollDetail.setViewportView(DetailHTML);

        internalFrame3.add(ScrollDetail, java.awt.BorderLayout.CENTER);

        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 50));
        panelGlass10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 5, 9));

        BtnCloseDetail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseDetail.setMnemonic('U');
        BtnCloseDetail.setText("Tutup");
        BtnCloseDetail.setToolTipText("Alt+U");
        BtnCloseDetail.setName("BtnCloseDetail"); // NOI18N
        BtnCloseDetail.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnCloseDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseDetailActionPerformed(evt);
            }
        });
        BtnCloseDetail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCloseDetailKeyPressed(evt);
            }
        });
        panelGlass10.add(BtnCloseDetail);

        internalFrame3.add(panelGlass10, java.awt.BorderLayout.PAGE_END);

        WindowDetail.getContentPane().add(internalFrame3, java.awt.BorderLayout.CENTER);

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

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik dua kali untuk melihat detail rujukan, klik Regist untuk mendaftarkan pasien");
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

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel3.setText("Tgl.Rujukan :");
        jLabel3.setName("jLabel3"); // NOI18N
        jLabel3.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel3);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "01-01-2027" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel4.setText("s.d.");
        jLabel4.setName("jLabel4"); // NOI18N
        jLabel4.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel4);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "01-01-2027" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel5.setText("Jenis :");
        jLabel5.setName("jLabel5"); // NOI18N
        jLabel5.setPreferredSize(new java.awt.Dimension(40, 23));
        panelGlass9.add(jLabel5);

        CmbJenis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "IGD", "Ranap", "Ralan", "Rujuk Balik" }));
        CmbJenis.setName("CmbJenis"); // NOI18N
        CmbJenis.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(CmbJenis);

        jLabel6.setText("Jawaban :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(57, 23));
        panelGlass9.add(jLabel6);

        CmbJawaban.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Menunggu", "Diterima", "Ditolak", "Tidak Dijawab", "Dibatalkan" }));
        CmbJawaban.setName("CmbJawaban"); // NOI18N
        CmbJawaban.setPreferredSize(new java.awt.Dimension(110, 23));
        panelGlass9.add(CmbJawaban);

        jLabel7.setText("Key Word :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(62, 23));
        panelGlass9.add(jLabel7);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(150, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3 : Cari nama pasien, faskes atau No.Rujukan");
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

        internalFrame2.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        internalFrame1.add(internalFrame2, java.awt.BorderLayout.CENTER);

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel1.setText("Record :");
        jLabel1.setName("jLabel1"); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(48, 30));
        panelGlass8.add(jLabel1);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(80, 30));
        panelGlass8.add(LCount);

        BtnDetail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/preview-16x16.png"))); // NOI18N
        BtnDetail.setMnemonic('D');
        BtnDetail.setText("Detail");
        BtnDetail.setToolTipText("Alt+D");
        BtnDetail.setName("BtnDetail"); // NOI18N
        BtnDetail.setPreferredSize(new java.awt.Dimension(100, 30));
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
        panelGlass8.add(BtnDetail);

        BtnTerima.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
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

        BtnRegist.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/add-file-16x16.png"))); // NOI18N
        BtnRegist.setMnemonic('G');
        BtnRegist.setText("Regist");
        BtnRegist.setToolTipText("Alt+G");
        BtnRegist.setName("BtnRegist"); // NOI18N
        BtnRegist.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnRegist.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRegistActionPerformed(evt);
            }
        });
        BtnRegist.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnRegistKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnRegist);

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
        runBackground(() ->tampil());
        jam();
    }//GEN-LAST:event_formWindowOpened

    private void BtnTerimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTerimaActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
        }else{
            getData();
            if(jawabanrujukan.equals("")){
                JOptionPane.showMessageDialog(null,"Rujukan rawat jalan dan rujuk balik tidak perlu dijawab, silahkan langsung klik Regist..!!");
            }else if(!jawabanrujukan.equals("Menunggu")){
                JOptionPane.showMessageDialog(null,"Maaf, rujukan ini sudah "+jawabanrujukan+"..!!");
            }else{
                aktif=false;
                String catatan=JOptionPane.showInputDialog(rootPane,"Rujukan pasien "+namapasien+" dari "+namafaskes+" akan DITERIMA.\nCatatan untuk faskes perujuk (boleh kosong) :");
                aktif=true;
                if(catatan!=null){
                    runBackground(() ->kirimJawaban("Diterima","accepted","Accepted",BridgingLogAPI.teks(catatan.trim(),250)));
                }
            }
        }
    }//GEN-LAST:event_BtnTerimaActionPerformed

    private void BtnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTolakActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
        }else{
            getData();
            if(jawabanrujukan.equals("")){
                JOptionPane.showMessageDialog(null,"Rujukan rawat jalan dan rujuk balik tidak perlu dijawab, silahkan langsung klik Regist..!!");
            }else if(!jawabanrujukan.equals("Menunggu")){
                JOptionPane.showMessageDialog(null,"Maaf, rujukan ini sudah "+jawabanrujukan+"..!!");
            }else{
                aktif=false;
                String catatan=JOptionPane.showInputDialog(rootPane,"Rujukan pasien "+namapasien+" dari "+namafaskes+" akan DITOLAK.\nAlasan penolakan :");
                aktif=true;
                if(catatan!=null){
                    if(catatan.trim().equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, alasan penolakan harus diisi..!!");
                    }else{
                        runBackground(() ->kirimJawaban("Ditolak","rejected","Rejected",BridgingLogAPI.teks(catatan.trim(),250)));
                    }
                }
            }
        }
    }//GEN-LAST:event_BtnTolakActionPerformed

    private void BtnRegistActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
        }else{
            getData();
            if(statusregistrasi.equals("Sudah Teregistrasi")){
                JOptionPane.showMessageDialog(null,"Pasien sudah teregistrasi dengan No.Rawat "+norawat+"...!!");
            }else{
                int reply=JOptionPane.YES_OPTION;
                aktif=false;
                if(jawabanrujukan.equals("Menunggu")||jawabanrujukan.equals("Ditolak")||jawabanrujukan.equals("Tidak Dijawab")||jawabanrujukan.equals("Dibatalkan")){
                    reply=JOptionPane.showConfirmDialog(rootPane,"Jawaban rujukan ini masih "+jawabanrujukan+", belum Diterima. Tetap didaftarkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                }
                if(reply==JOptionPane.YES_OPTION){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    try {
                        registrasi();
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    }
                    this.setCursor(Cursor.getDefaultCursor());
                }
                aktif=true;
            }
        }
    }//GEN-LAST:event_BtnRegistActionPerformed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        CmbJenis.setSelectedIndex(0);
        CmbJawaban.setSelectedIndex(0);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDetailActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
        }else{
            getData();
            DetailHTML.setText("");
            WindowDetail.setSize(700,550);
            WindowDetail.setLocationRelativeTo(internalFrame1);
            WindowDetail.setVisible(true);
            runBackground(() ->tampilDetail());
        }
    }//GEN-LAST:event_BtnDetailActionPerformed

    private void BtnDetailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDetailKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnDetailActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnTerima);
        }
    }//GEN-LAST:event_BtnDetailKeyPressed

    private void BtnCloseDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseDetailActionPerformed
        WindowDetail.dispose();
    }//GEN-LAST:event_BtnCloseDetailActionPerformed

    private void BtnCloseDetailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCloseDetailKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            WindowDetail.dispose();
        }
    }//GEN-LAST:event_BtnCloseDetailKeyPressed

    private void MnHubungkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnHubungkanActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
        }else{
            getData();
            if(idservicerequest.equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, faskes perujuk belum mengirim rujukan finalnya ke Satu Sehat. Silahkan ulangi setelah No.Rujukan Nasional muncul..!!");
            }else{
                aktif=false;
                String nomorrawat=JOptionPane.showInputDialog(rootPane,"Pasien sudah terdaftar tidak melalui tombol Regist.\nMasukkan No.Rawat pasien :");
                aktif=true;
                if(nomorrawat!=null){
                    runBackground(() ->hubungkan(nomorrawat.trim()));
                }
            }
        }
    }//GEN-LAST:event_MnHubungkanActionPerformed

    private void MnLepasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnLepasActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
        }else{
            getData();
            if(statusregistrasi.equals("Belum Teregistrasi")){
                JOptionPane.showMessageDialog(null,"Maaf, rujukan ini belum terhubung dengan No.Rawat..!!");
            }else{
                aktif=false;
                int reply=JOptionPane.showConfirmDialog(rootPane,"No.Rawat "+norawat+" akan dilepas dari rujukan ini. Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                aktif=true;
                if(reply==JOptionPane.YES_OPTION){
                    Sequel.queryu2("update rujuk_masuk set no_rujuk='-' where no_rawat=? and (no_rujuk=? or no_rujuk=? or no_rujuk=?)",4,new String[]{norawat,norujukan,idservicerequest,idtask});
                    Sequel.meghapus("satu_sehat_rujukan_masuk","no_rawat",norawat);
                    JOptionPane.showMessageDialog(null,"No.Rawat berhasil dilepas dari rujukan. Bila Encounter pasien sudah terkirim, silahkan update Encounter tersebut..!!");
                    runBackground(() ->tampil());
                }
            }
        }
    }//GEN-LAST:event_MnLepasActionPerformed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if((tabMode.getRowCount()!=0)&&(evt.getClickCount()==2)){
            BtnDetailActionPerformed(null);
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if((tabMode.getRowCount()!=0)&&(evt.getKeyCode()==KeyEvent.VK_SPACE)){
            BtnDetailActionPerformed(null);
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

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        aktif=false;
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try{
            htmlContent = new StringBuilder();
            htmlContent.append("<tr class='isi2'>").
                            append("<td valign='top' colspan='16' align='center'>").
                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                append("<font size='2' face='Tahoma'>DATA RUJUKAN MASUK SATU SEHAT<br><br></font>").
                            append("</td>").
                        append("</tr>").
                        append("<tr class='isi'>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Rujukan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Faskes Perujuk</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jawaban</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sisa Waktu(Menit)</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Pasien</b></td>").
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
                                append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString().replaceAll("&","&amp;").replaceAll("<","&lt;")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                            append("</tr>");
            }
            LoadHTML.setText(
                "<html>"+
                  "<table width='2400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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
        aktif=true;
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnDetail);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnTerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTerimaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTerimaActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnDetail,BtnTolak);
        }
    }//GEN-LAST:event_BtnTerimaKeyPressed

    private void BtnTolakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTolakKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTolakActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnTerima,BtnRegist);
        }
    }//GEN-LAST:event_BtnTolakKeyPressed

    private void BtnRegistKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnRegistKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnRegistActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnTolak,BtnPrint);
        }
    }//GEN-LAST:event_BtnRegistKeyPressed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnRegist,BtnAll);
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
            BtnKeluarActionPerformed(null);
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
    private widget.Button BtnCari;
    private widget.Button BtnCloseDetail;
    private widget.Button BtnDetail;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnRegist;
    private widget.Button BtnTerima;
    private widget.Button BtnTolak;
    private widget.ComboBox CmbJawaban;
    private widget.ComboBox CmbJenis;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.editorpane DetailHTML;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnHubungkan;
    private widget.MenuItem MnLepas;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollDetail;
    private widget.TextBox TCari;
    private javax.swing.JDialog WindowDetail;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel1;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.PopupMenu jPopupMenu1;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        String awal=Valid.SetTgl(DTPCari1.getSelectedItem()+""),akhir=Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59",kemarin="",halaman="",
               tanggal="",jawaban="",jenis="",nama="",keterangan="",sisawaktu="",nomor="",pasien="",servicerequest="",task="",nomorrawat="",ktp="",
               rujukandipilih="",taskdipilih="",datapencarian="";
        int baris=0,belumdijawab=0;
        boolean sudahtampil=false;
        Calendar cal = Calendar.getInstance();
        cal.setTime(DTPCari1.getDate());
        cal.add(Calendar.DATE,-1);
        kemarin=new SimpleDateFormat("yyyy-MM-dd").format(cal.getTime());

        if(tbObat.getSelectedRow()!= -1){
            rujukandipilih=tbObat.getValueAt(tbObat.getSelectedRow(),11).toString();
            taskdipilih=tbObat.getValueAt(tbObat.getSelectedRow(),12).toString();
        }
        if(otomatis==false){
            daftarnama.clear();
        }
        Valid.tabelKosong(tabMode);
        halaman="/Task?owner="+idorganisasi+"&code=referral-approval-request&_include=Task:based-on&_lastUpdated=ge"+kemarin+"&_count=100";
        while(!halaman.equals("")){
            root=api.kirim("GET",halaman,"");
            halaman="";
            if(root!=null){
                for(JsonNode list:root.path("entry")){
                    response=list.path("resource");
                    if(response.path("resourceType").asText().equals("Task")){
                        tanggal="";
                        try {
                            tanggal=formatkhanza.format(formatsatusehat.parse(response.path("authoredOn").asText().replaceAll("\\.[0-9]+","")));
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        }
                        sisawaktu="";
                        jawaban=getJawaban(response);
                        if(jawaban.equals("Menunggu")){
                            belumdijawab++;
                            sisawaktu=""+sisamenit;
                        }
                        if((tanggal.compareTo(awal)>=0)&&(tanggal.compareTo(akhir)<=0)){
                            nama="";
                            jenis="";
                            keterangan="";
                            for(JsonNode rencana:root.path("entry")){
                                if(response.path("basedOn").path(0).path("reference").asText().equals("CarePlan/"+rencana.path("resource").path("id").asText())){
                                    nama=rencana.path("resource").path("subject").path("display").asText();
                                    keterangan=rencana.path("resource").path("description").asText();
                                    if(rencana.path("resource").path("category").toString().contains("736353004")){
                                        jenis="Ranap";
                                    }else if(rencana.path("resource").path("category").toString().contains("TK000068")){
                                        jenis="IGD";
                                    }
                                }
                            }
                            if(nama.equals("")){
                                nama=getNama(response.path("for"));
                            }
                            tabMode.addRow(new Object[]{
                                tanggal,nama,getNama(response.path("requester")),jenis,jawaban,sisawaktu,"Belum Teregistrasi","","",keterangan,
                                response.path("for").path("reference").asText().replaceAll("Patient/",""),"",response.path("id").asText(),
                                response.path("basedOn").path(0).path("reference").asText().replaceAll("CarePlan/",""),response.path("encounter").path("reference").asText().replaceAll("Encounter/",""),
                                response.path("requester").path("reference").asText().replaceAll("Organization/","")
                            });
                            if(jawaban.equals("Menunggu")){
                                tabMode.moveRow(tabMode.getRowCount()-1,tabMode.getRowCount()-1,0);
                            }
                        }
                    }
                }
                for(JsonNode list:root.path("link")){
                    if(list.path("relation").asText().equals("next")&&list.path("url").asText().contains("/Task?")){
                        halaman=list.path("url").asText();
                        halaman=halaman.substring(halaman.indexOf("/Task?"));
                    }
                }
            }else if(otomatis==false){
                JOptionPane.showMessageDialog(null,"Permintaan rujukan gagal diambil. "+api.pesan+"..!!");
            }
        }
        if((belumdijawab>0)&&(!alarm.equals("no"))){
            new BackgroundMusic("./suara/alarm.mp3").start();
        }

        halaman="/ServiceRequest?performer=Organization/"+idorganisasi+"&category=http://snomed.info/sct%7C3457005&_lastUpdated=ge"+kemarin+"&_count=100";
        while(!halaman.equals("")){
            root=api.kirim("GET",halaman,"");
            halaman="";
            if(root!=null){
                for(JsonNode list:root.path("entry")){
                    response=list.path("resource");
                    if(response.path("resourceType").asText().equals("ServiceRequest")){
                        sudahtampil=false;
                        for(baris=0;baris<tabMode.getRowCount();baris++){
                            if(tabMode.getValueAt(baris,4).toString().equals("Diterima")&&tabMode.getValueAt(baris,14).toString().equals(response.path("encounter").path("reference").asText().replaceAll("Encounter/",""))){
                                tabMode.setValueAt(getNomorRujukan(response),baris,7);
                                tabMode.setValueAt(response.path("id").asText(),baris,11);
                                sudahtampil=true;
                            }
                        }
                        if(sudahtampil==false){
                            tambahRujukan(response,awal,akhir);
                        }
                    }
                }
                for(JsonNode list:root.path("link")){
                    if(list.path("relation").asText().equals("next")&&list.path("url").asText().contains("/ServiceRequest?")){
                        halaman=list.path("url").asText();
                        halaman=halaman.substring(halaman.indexOf("/ServiceRequest?"));
                    }
                }
            }else if(otomatis==false){
                JOptionPane.showMessageDialog(null,"Data rujukan gagal diambil. "+api.pesan+"..!!");
            }
        }

        for(baris=tabMode.getRowCount()-1;baris>=0;baris--){
            jenis=tabMode.getValueAt(baris,3).toString();
            jawaban=tabMode.getValueAt(baris,4).toString();
            datapencarian=tabMode.getValueAt(baris,1)+" "+tabMode.getValueAt(baris,2)+" "+tabMode.getValueAt(baris,7)+" "+tabMode.getValueAt(baris,9)+" "+tabMode.getValueAt(baris,10);
            if(!jenis.contains(CmbJenis.getSelectedItem().toString().replaceAll("Semua",""))){
                tabMode.removeRow(baris);
            }else if(!jawaban.contains(CmbJawaban.getSelectedItem().toString().replaceAll("Semua",""))){
                tabMode.removeRow(baris);
            }else if(!datapencarian.toLowerCase().contains(TCari.getText().trim().toLowerCase())){
                tabMode.removeRow(baris);
            }
        }

        if(TCari.getText().trim().length()>7){
            for(String sistem:new String[]{"referral-number-satusehat","referral-number-pcare","referral-number"}){
                if(tabMode.getRowCount()==0){
                    root=api.kirim("GET","/ServiceRequest?identifier=http://sys-ids.kemkes.go.id/"+sistem+"%7C"+TCari.getText().trim().replaceAll("[^A-Za-z0-9/.-]",""),"");
                    if(root!=null){
                        for(JsonNode list:root.path("entry")){
                            if(list.path("resource").path("performer").path(0).path("reference").asText().replaceAll("Organization/","").equals(idorganisasi)){
                                tambahRujukan(list.path("resource"),"","9999");
                            }
                        }
                    }
                }
            }
        }

        for(baris=0;baris<tabMode.getRowCount();baris++){
            tanggal=tabMode.getValueAt(baris,0).toString().substring(0,10);
            nomor=tabMode.getValueAt(baris,7).toString();
            pasien=tabMode.getValueAt(baris,10).toString();
            servicerequest=tabMode.getValueAt(baris,11).toString();
            task=tabMode.getValueAt(baris,12).toString();
            nomorrawat="";
            if(!servicerequest.equals("")){
                nomorrawat=Sequel.cariIsi("select satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.id_servicerequest=?",servicerequest);
            }
            if(nomorrawat.equals("")){
                nomorrawat=Sequel.cariIsi(
                    "select rujuk_masuk.no_rawat from rujuk_masuk inner join reg_periksa on reg_periksa.no_rawat=rujuk_masuk.no_rawat where reg_periksa.tgl_registrasi>='"+tanggal+"' and rujuk_masuk.no_rujuk<>'' "+
                    "and (rujuk_masuk.no_rujuk='"+servicerequest+"' or rujuk_masuk.no_rujuk='"+task+"' or rujuk_masuk.no_rujuk=?)",nomor);
                if(!nomorrawat.equals("")){
                    ktp=Sequel.cariIsi("select pasien.no_ktp from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where pasien.no_ktp is not null and reg_periksa.no_rawat=?",nomorrawat);
                    if(ktp.equals("")||pasien.equals("")){
                        nomorrawat="";
                    }else if(!cekViaSatuSehat.tampilIDPasien(ktp).equals(pasien)){
                        nomorrawat="";
                    }else if(!servicerequest.equals("")){
                        Sequel.queryu2("delete from satu_sehat_rujukan_masuk where no_rawat=?",1,new String[]{nomorrawat});
                        Sequel.menyimpan("satu_sehat_rujukan_masuk","?,?,?,?,?,?,?,now(),?",8,new String[]{
                            nomorrawat,servicerequest,nomor,task,tabMode.getValueAt(baris,13).toString(),tabMode.getValueAt(baris,15).toString(),
                            BridgingLogAPI.teks(tabMode.getValueAt(baris,2).toString(),150),akses.getkode()
                        });
                    }
                }
            }
            if(!nomorrawat.equals("")){
                tabMode.setValueAt("Sudah Teregistrasi",baris,6);
                tabMode.setValueAt(nomorrawat,baris,8);
            }
            if((!taskdipilih.equals(""))&&task.equals(taskdipilih)){
                tbObat.setRowSelectionInterval(baris,baris);
            }else if((!rujukandipilih.equals(""))&&servicerequest.equals(rujukandipilih)){
                tbObat.setRowSelectionInterval(baris,baris);
            }
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    private void tambahRujukan(JsonNode rujukan,String awal,String akhir) {
        String kode=rujukan.path("code").path("coding").path(0).path("code").asText(),waktu="",tanggal="",jenis="";
        if(rujukan.path("category").toString().contains("SR000007")){
            jenis="Rujuk Balik";
        }else if(kode.equals("737481003")){
            jenis="Ranap";
        }else if(kode.equals("385868005")){
            jenis="IGD";
        }else if(kode.equals("737492002")){
            jenis="Ralan";
        }
        waktu=rujukan.path("authoredOn").asText();
        if(waktu.equals("")){
            waktu=rujukan.path("occurrenceDateTime").asText();
        }
        if(waktu.equals("")){
            waktu=rujukan.path("meta").path("lastUpdated").asText();
        }
        if(waktu.length()==10){
            waktu=waktu+"T00:00:00+07:00";
        }
        try {
            tanggal=formatkhanza.format(formatsatusehat.parse(waktu.replaceAll("\\.[0-9]+","")));
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
        if((!tanggal.equals(""))&&(tanggal.compareTo(awal)>=0)&&(tanggal.compareTo(akhir)<=0)){
            tabMode.addRow(new Object[]{
                tanggal,getNama(rujukan.path("subject")),getNama(rujukan.path("requester")),jenis,"","","Belum Teregistrasi",getNomorRujukan(rujukan),"",
                rujukan.path("code").path("text").asText(),rujukan.path("subject").path("reference").asText().replaceAll("Patient/",""),rujukan.path("id").asText(),
                "",rujukan.path("basedOn").path(0).path("reference").asText().replaceAll("CarePlan/",""),rujukan.path("encounter").path("reference").asText().replaceAll("Encounter/",""),
                rujukan.path("requester").path("reference").asText().replaceAll("Organization/","")
            });
        }
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            barisdipilih=tbObat.getSelectedRow();
            tanggalrujukan=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
            namapasien=tbObat.getValueAt(tbObat.getSelectedRow(),1).toString();
            namafaskes=tbObat.getValueAt(tbObat.getSelectedRow(),2).toString();
            jenisrujukan=tbObat.getValueAt(tbObat.getSelectedRow(),3).toString();
            jawabanrujukan=tbObat.getValueAt(tbObat.getSelectedRow(),4).toString();
            statusregistrasi=tbObat.getValueAt(tbObat.getSelectedRow(),6).toString();
            norujukan=tbObat.getValueAt(tbObat.getSelectedRow(),7).toString();
            norawat=tbObat.getValueAt(tbObat.getSelectedRow(),8).toString();
            idpasien=tbObat.getValueAt(tbObat.getSelectedRow(),10).toString();
            idservicerequest=tbObat.getValueAt(tbObat.getSelectedRow(),11).toString();
            idtask=tbObat.getValueAt(tbObat.getSelectedRow(),12).toString();
            idcareplan=tbObat.getValueAt(tbObat.getSelectedRow(),13).toString();
            idfaskes=tbObat.getValueAt(tbObat.getSelectedRow(),15).toString();
        }
    }

    private void kirimJawaban(String jawaban,String kodejawaban,String namajawaban,String catatan) {
        String outputlama="",catatanlama="",pesan="";
        root=api.kirim("GET","/Task/"+idtask,"");
        if(root==null){
            JOptionPane.showMessageDialog(null,"Rujukan gagal dibaca. "+api.pesan+"..!!");
            return;
        }
        jawabanrujukan=getJawaban(root);
        if(!jawabanrujukan.equals("Menunggu")){
            tbObat.setValueAt(jawabanrujukan,barisdipilih,4);
            tbObat.setValueAt("",barisdipilih,5);
            JOptionPane.showMessageDialog(null,"Maaf, status rujukan ini "+jawabanrujukan+". Batas waktu jawaban 15 menit..!!");
            return;
        }

        for(JsonNode list:root.path("output")){
            outputlama=outputlama+list.toString()+",";
        }
        for(JsonNode list:root.path("note")){
            catatanlama=catatanlama+list.toString()+",";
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
                        outputlama +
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
                                "\"code\": \""+kodejawaban+"\"," +
                                "\"display\": \""+namajawaban+"\"" +
                            "}" +
                        "}" +
                    "]" +
                "}" +
             "]";
        root=api.kirim("PATCH","/Task/"+idtask,json);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Jawaban gagal dikirim. "+api.pesan+"..!!");
            return;
        }

        tbObat.setValueAt(jawaban,barisdipilih,4);
        tbObat.setValueAt("",barisdipilih,5);
        pesan="Jawaban berhasil dikirim, rujukan "+jawaban+"..!!";
        if(!catatan.equals("")){
            json="[" +
                    "{" +
                        "\"op\": \"add\"," +
                        "\"path\": \"/note\"," +
                        "\"value\": [" +
                            catatanlama +
                            "{" +
                                "\"authorReference\": {" +
                                    "\"reference\": \"Organization/"+idorganisasi+"\"" +
                                "}," +
                                "\"text\": \""+Valid.teksJson(catatan)+"\"" +
                            "}" +
                        "]" +
                    "}" +
                 "]";
            root=api.kirim("PATCH","/Task/"+idtask,json);
            if(root==null){
                pesan=pesan+"\nCatatan tidak diterima Satu Sehat, silahkan sampaikan langsung ke faskes perujuk";
            }
        }
        JOptionPane.showMessageDialog(null,pesan);
    }

    private void tampilDetail() {
        String diagnosa="",catatan="",layanan="",transportasi="",instruksi="",rencana="",dokter="",nik="",lahir="",jk="",alamat="",kontak="";
        if(!idpasien.equals("")){
            root=api.kirim("GET","/Patient/"+idpasien,"");
            if(root!=null){
                lahir=root.path("birthDate").asText();
                alamat=root.path("address").path(0).path("line").path(0).asText();
                if(root.path("gender").asText().equals("male")){
                    jk="Laki-laki";
                }else if(root.path("gender").asText().equals("female")){
                    jk="Perempuan";
                }
                for(JsonNode list:root.path("identifier")){
                    if(list.path("system").asText().equals("https://fhir.kemkes.go.id/id/nik")){
                        nik=list.path("value").asText();
                    }
                }
                for(JsonNode list:root.path("telecom")){
                    if(list.path("system").asText().equals("phone")){
                        kontak=list.path("value").asText();
                    }
                }
            }
        }

        if(!idcareplan.equals("")){
            root=api.kirim("GET","/CarePlan/"+idcareplan,"");
            if(root!=null){
                rencana=root.path("description").asText();
                dokter=root.path("author").path("display").asText();
                for(JsonNode list:root.path("activity")){
                    layanan=layanan+list.path("detail").path("code").path("coding").path(0).path("display").asText()+"<br>";
                }
            }
        }

        if(!idtask.equals("")){
            root=api.kirim("GET","/Task/"+idtask,"");
            if(root!=null){
                diagnosa=root.path("reasonReference").path("reference").asText();
                for(JsonNode list:root.path("note")){
                    catatan=catatan+list.path("text").asText().replaceAll("<","&lt;")+"<br>";
                }
            }
        }

        if(!idservicerequest.equals("")){
            root=api.kirim("GET","/ServiceRequest/"+idservicerequest,"");
            if(root!=null){
                instruksi=root.path("patientInstruction").asText();
                for(JsonNode list:root.path("locationCode")){
                    transportasi=transportasi+list.path("coding").path(0).path("display").asText()+" "+list.path("text").asText()+"<br>";
                }
                if(diagnosa.equals("")){
                    diagnosa=root.path("reasonReference").path(0).path("reference").asText();
                }
            }
        }

        if(!diagnosa.equals("")){
            root=api.kirim("GET","/"+diagnosa,"");
            diagnosa="";
            if(root!=null){
                diagnosa=root.path("code").path("coding").path(0).path("code").asText()+" "+root.path("code").path("coding").path(0).path("display").asText();
            }
        }

        DetailHTML.setText(
            "<html>"+
                "<table width='100%' border='0' cellpadding='2px' cellspacing='0'>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Tgl.Rujukan</td><td valign='top' width='80%'>: "+tanggalrujukan+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Nama Pasien</td><td valign='top' width='80%'>: "+namapasien+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>ID Pasien</td><td valign='top' width='80%'>: "+idpasien+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>NIK</td><td valign='top' width='80%'>: "+nik+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Tgl.Lahir</td><td valign='top' width='80%'>: "+lahir+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Jenis Kelamin</td><td valign='top' width='80%'>: "+jk+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Alamat</td><td valign='top' width='80%'>: "+alamat.replaceAll("<","&lt;")+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>No.Telp</td><td valign='top' width='80%'>: "+kontak+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Faskes Perujuk</td><td valign='top' width='80%'>: "+namafaskes+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Dokter Perujuk</td><td valign='top' width='80%'>: "+dokter+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Jenis Rujukan</td><td valign='top' width='80%'>: "+jenisrujukan+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>No.Rujukan Nasional</td><td valign='top' width='80%'>: "+norujukan+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Jawaban</td><td valign='top' width='80%'>: "+jawabanrujukan+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Catatan</td><td valign='top' width='80%'>: "+catatan+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Diagnosa</td><td valign='top' width='80%'>: "+diagnosa+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Rencana Rujukan</td><td valign='top' width='80%'>: "+rencana.replaceAll("<","&lt;")+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Layanan</td><td valign='top' width='80%'>: "+layanan+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Transportasi</td><td valign='top' width='80%'>: "+transportasi+"</td></tr>"+
                    "<tr class='isi2'><td valign='top' width='20%'>Instruksi Pasien</td><td valign='top' width='80%'>: "+instruksi.replaceAll("<","&lt;")+"</td></tr>"+
                "</table>"+
            "</html>"
        );
        DetailHTML.setCaretPosition(0);
    }

    private void hubungkan(String nomorrawat) {
        String ktp=Sequel.cariIsi("select pasien.no_ktp from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where pasien.no_ktp is not null and reg_periksa.no_rawat=?",nomorrawat);
        if(ktp.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, No.Rawat tidak ditemukan atau No.KTP pasien masih kosong..!!");
        }else if(idpasien.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini tidak memiliki ID pasien Satu Sehat..!!");
        }else if(!cekViaSatuSehat.tampilIDPasien(ktp).equals(idpasien)){
            JOptionPane.showMessageDialog(null,"Maaf, pasien dengan No.Rawat tersebut berbeda dengan pasien yang dirujuk..!!");
        }else{
            Sequel.queryu2("delete from satu_sehat_rujukan_masuk where no_rawat=?",1,new String[]{nomorrawat});
            if(Sequel.menyimpantf2("satu_sehat_rujukan_masuk","?,?,?,?,?,?,?,now(),?","No.Rawat",8,new String[]{
                    nomorrawat,idservicerequest,norujukan,idtask,idcareplan,idfaskes,BridgingLogAPI.teks(namafaskes,150),akses.getkode()
                })==true){
                tbObat.setValueAt("Sudah Teregistrasi",barisdipilih,6);
                tbObat.setValueAt(nomorrawat,barisdipilih,8);
                JOptionPane.showMessageDialog(null,"Rujukan berhasil dihubungkan dengan No.Rawat "+nomorrawat+". Silahkan kirim atau update Encounter pasien tersebut..!!");
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, rujukan gagal dihubungkan..!!");
            }
        }
    }

    private void registrasi() {
        String nik="",nama="",kontak="",alamat="",lahir="",jk="L",nomor="",faskes="",norm="",nokartu="",statuspasien="",pilihan="";
        root=api.kirim("GET","/Patient/"+idpasien,"");
        if(root!=null){
            nama=root.path("name").path(0).path("text").asText().toUpperCase();
            alamat=root.path("address").path(0).path("line").path(0).asText();
            lahir=root.path("birthDate").asText();
            if(root.path("gender").asText().equals("female")){
                jk="P";
            }
            for(JsonNode list:root.path("identifier")){
                if(list.path("system").asText().equals("https://fhir.kemkes.go.id/id/nik")){
                    nik=list.path("value").asText();
                }
            }
            for(JsonNode list:root.path("telecom")){
                if(list.path("system").asText().equals("phone")){
                    kontak=list.path("value").asText();
                }
            }
        }

        if((nik.length()!=16)||nik.contains("*")||nik.contains("#")){
            nik=JOptionPane.showInputDialog(rootPane,"Satu Sehat tidak menampilkan NIK pasien "+namapasien+".\nMasukkan NIK dari KTP/surat rujukan pasien :");
            if((nik==null)||nik.trim().equals("")){
                return;
            }
            nik=nik.trim();
            if(!cekViaSatuSehat.tampilIDPasien(nik).equals(idpasien)){
                JOptionPane.showMessageDialog(null,"Maaf, NIK tersebut tidak ditemukan di Satu Sehat atau bukan pasien yang dirujuk..!!");
                return;
            }
        }

        nomor=norujukan;
        if(nomor.equals("")){
            nomor=idtask;
        }
        if(nomor.equals("")){
            nomor=idservicerequest;
        }
        faskes=BridgingLogAPI.teks(namafaskes.replaceAll("'",""),60);
        nokartu=Sequel.cariIsi("select pasien.no_peserta from pasien where pasien.no_peserta is not null and pasien.no_ktp=?",nik);
        norm=Sequel.cariIsi("select pasien.no_rkm_medis from pasien where pasien.no_ktp=?",nik);
        if(norm.equals("")){
            statuspasien="Pasien Baru";
        }else{
            statuspasien="Pasien Lama, No.RM "+norm;
        }
        pilihan="Via IGD";
        if(idtask.equals("")){
            pilihan="Via Registrasi";
        }
        pilihan=(String)JOptionPane.showInputDialog(null,statuspasien+". Silahkan pilih cara registrasi..!!","Pilihan Registrasi",JOptionPane.QUESTION_MESSAGE,null,new Object[]{
            "Via Registrasi","Via IGD","Via Cek No.Kartu VClaim","Via Cek NIK VClaim","Via Cek Rujukan Kartu PCare di VClaim","Via Cek Rujukan Kartu RS di VClaim"
        },pilihan);
        if(pilihan==null){
            return;
        }
        if(pilihan.contains("Kartu")){
            if(nokartu.equals("")||nokartu.equals("-")){
                nokartu=JOptionPane.showInputDialog(rootPane,"Masukkan No.Kartu JKN pasien :");
                if(nokartu==null){
                    return;
                }
            }
        }
        switch (pilihan) {
            case "Via Registrasi":
                DlgReg reg=new DlgReg(null,false);
                reg.emptTeks();
                reg.isCek();
                tampilForm(reg);
                if(norm.equals("")){
                    reg.setPasien(nama,kontak,alamat,"",lahir,jk,"",nik,nomor,faskes);
                }else{
                    reg.SetPasien(norm,nomor,faskes);
                }
                break;
            case "Via IGD":
                DlgIGD igd=new DlgIGD(null,false);
                igd.emptTeks();
                igd.isCek();
                tampilForm(igd);
                if(norm.equals("")){
                    igd.setPasien(nama,kontak,alamat,"",lahir,jk,"",nik,nomor,faskes);
                }else{
                    igd.SetPasien(norm,nomor,faskes);
                }
                break;
            case "Via Cek No.Kartu VClaim":
                BPJSCekKartu kartu=new BPJSCekKartu(null,false);
                kartu.isCek();
                kartu.SetNoKartu(nokartu.trim());
                kartu.SetNoRujuk(nomor);
                tampilForm(kartu);
                break;
            case "Via Cek NIK VClaim":
                BPJSCekNIK2 ktp=new BPJSCekNIK2(null,false);
                ktp.isCek();
                ktp.SetNoKTP(nik);
                ktp.SetNoRujuk(nomor);
                tampilForm(ktp);
                break;
            case "Via Cek Rujukan Kartu PCare di VClaim":
                BPJSCekRujukanKartuPCare pcare=new BPJSCekRujukanKartuPCare(null,false);
                pcare.isCek();
                pcare.SetNoKartu(nokartu.trim());
                pcare.SetNoRujuk(nomor);
                tampilForm(pcare);
                break;
            case "Via Cek Rujukan Kartu RS di VClaim":
                BPJSCekRujukanKartuRS rujukrs=new BPJSCekRujukanKartuRS(null,false);
                rujukrs.isCek();
                rujukrs.SetNoKartu(nokartu.trim());
                rujukrs.SetNoRujuk(nomor);
                tampilForm(rujukrs);
                break;
        }
    }

    private void tampilForm(JDialog form) {
        form.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                runBackground(() ->tampil());
            }
        });
        form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        form.setLocationRelativeTo(internalFrame1);
        form.setVisible(true);
    }

    private void jam() {
        hari=new SimpleDateFormat("dd-MM-yyyy").format(new Date());
        timerJam = new Timer(60000,(ActionEvent e) -> {
            if((aktif==true)&&(ceksukses==false)){
                if(!hari.equals(new SimpleDateFormat("dd-MM-yyyy").format(new Date()))){
                    if(DTPCari2.getSelectedItem().toString().equals(hari)){
                        DTPCari2.setDate(new Date());
                    }
                    hari=new SimpleDateFormat("dd-MM-yyyy").format(new Date());
                }
                otomatis=true;
                api.catatlog=false;
                runBackground(() ->{
                    try {
                        tampil();
                    } finally {
                        otomatis=false;
                        api.catatlog=true;
                    }
                });
            }
        });
        timerJam.start();
    }

    private String getJawaban(JsonNode task) {
        for(JsonNode list:task.path("output")){
            if(list.path("valueCoding").path("code").asText().equals("accepted")){
                return "Diterima";
            }else if(list.path("valueCoding").path("code").asText().equals("rejected")){
                return "Ditolak";
            }
        }
        if(task.path("status").asText().equals("cancelled")){
            return "Dibatalkan";
        }
        sisamenit=0;
        try {
            sisamenit=15-((new Date().getTime()-formatsatusehat.parse(task.path("authoredOn").asText().replaceAll("\\.[0-9]+","")).getTime())/60000);
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
        if(sisamenit<=0){
            return "Tidak Dijawab";
        }
        return "Menunggu";
    }

    private String getNomorRujukan(JsonNode rujukan) {
        for(JsonNode list:rujukan.path("identifier")){
            if(list.path("system").asText().contains("referral-number-satusehat")){
                return list.path("value").asText();
            }
        }
        return "";
    }

    private String getNama(JsonNode referensi) {
        String id=referensi.path("reference").asText(),nama=referensi.path("display").asText();
        if(nama.equals("")&&(!id.equals(""))){
            if(daftarnama.containsKey(id)){
                nama=daftarnama.get(id);
            }else{
                JsonNode identitas=api.kirim("GET","/"+id,"");
                if(identitas!=null){
                    if(id.contains("Patient/")){
                        nama=identitas.path("name").path(0).path("text").asText();
                    }else{
                        nama=identitas.path("name").asText();
                    }
                }
                if(nama.equals("")){
                    nama=id.replaceAll("Patient/","").replaceAll("Organization/","");
                }else{
                    daftarnama.put(id,nama);
                }
            }
        }
        return nama;
    }

    public void isCek(){
        BtnTerima.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnTolak.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnRegist.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnPrint.setEnabled(akses.getsisrute_rujukan_masuk());
        MnHubungkan.setEnabled(akses.getsisrute_rujukan_masuk());
        MnLepas.setEnabled(akses.getsisrute_rujukan_masuk());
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
        WindowDetail.dispose();
        executor.shutdownNow();
        super.dispose();
    }
}
