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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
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
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel(),SequelJam=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private volatile int belumdijawab=0;
    private int jumlahtugas=0;
    private boolean saringtanggal=true,hasilnomor=false;
    private ApiSatuSehatRujukan api=new ApiSatuSehatRujukan();
    private String json="",idorganisasi="",link="",alarm="",hari="",batas="",nik="",nama="",kontak="",alamat="",lahir="",jk="";
    private JsonNode root;
    private final Map<String,String> namafaskes=new HashMap<>(),namapasien=new HashMap<>();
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
            "Tanggal","Nama Pasien","Faskes Perujuk","Jenis","Jawaban","Sisa Waktu(Menit)","Registrasi",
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
            link=koneksiDB.URLFHIRSATUSEHAT();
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
        MnDetail = new widget.MenuItem();
        MnHubungkan = new widget.MenuItem();
        MnLepas = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new widget.TabPane();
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
        internalFrame3 = new widget.InternalFrame();
        ScrollDetail = new widget.ScrollPane();
        DetailHTML = new widget.editorpane();
        panelGlass8 = new widget.panelisi();
        jLabel1 = new widget.Label();
        LCount = new widget.Label();
        BtnTerima = new widget.Button();
        BtnTolak = new widget.Button();
        BtnRegist = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnDetail.setBackground(new java.awt.Color(255, 255, 254));
        MnDetail.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnDetail.setForeground(new java.awt.Color(50, 50, 50));
        MnDetail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnDetail.setText("Lihat Detail Rujukan");
        MnDetail.setName("MnDetail"); // NOI18N
        MnDetail.setPreferredSize(new java.awt.Dimension(240, 28));
        MnDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnDetailActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnDetail);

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

        jLabel3.setText("Tanggal :");
        jLabel3.setName("jLabel3"); // NOI18N
        jLabel3.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(jLabel3);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel4.setText("s.d.");
        jLabel4.setName("jLabel4"); // NOI18N
        jLabel4.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel4);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel5.setText("Jenis :");
        jLabel5.setName("jLabel5"); // NOI18N
        jLabel5.setPreferredSize(new java.awt.Dimension(38, 23));
        panelGlass9.add(jLabel5);

        CmbJenis.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "IGD", "Ranap", "Ralan", "Rujuk Balik" }));
        CmbJenis.setName("CmbJenis"); // NOI18N
        CmbJenis.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(CmbJenis);

        jLabel6.setText("Jawaban :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass9.add(jLabel6);

        CmbJawaban.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Menunggu", "Diterima", "Ditolak", "Tidak Dijawab", "Dibatalkan" }));
        CmbJawaban.setName("CmbJawaban"); // NOI18N
        CmbJawaban.setPreferredSize(new java.awt.Dimension(110, 23));
        panelGlass9.add(CmbJawaban);

        jLabel7.setText("Key Word :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel7);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(180, 23));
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
        TabRawat.addTab("Data Rujukan Masuk", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollDetail.setName("ScrollDetail"); // NOI18N
        ScrollDetail.setOpaque(true);
        ScrollDetail.setPreferredSize(new java.awt.Dimension(452, 200));

        DetailHTML.setBorder(null);
        DetailHTML.setName("DetailHTML"); // NOI18N
        ScrollDetail.setViewportView(DetailHTML);
        internalFrame3.add(ScrollDetail, java.awt.BorderLayout.CENTER);
        TabRawat.addTab("Detail Rujukan", internalFrame3);
        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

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
        LCount.setPreferredSize(new java.awt.Dimension(60, 30));
        panelGlass8.add(LCount);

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
        runBackground(() ->{
            tampil();
            bunyikanAlarm();
        });
        jam();
    }//GEN-LAST:event_formWindowOpened

    private void BtnTerimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTerimaActionPerformed
        jawab(true);
    }//GEN-LAST:event_BtnTerimaActionPerformed

    private void BtnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTolakActionPerformed
        jawab(false);
    }//GEN-LAST:event_BtnTolakActionPerformed

    private void BtnRegistActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistActionPerformed
        if((ceksukses==true)&&(otomatis==false)){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else if(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().equals("Sudah Teregistrasi")){
            JOptionPane.showMessageDialog(null,"Pasien sudah teregistrasi dengan No.Rawat "+tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()+"...!!");
        }else{
            int baris=tbObat.getSelectedRow();
            aktif=false;
            if(tbObat.getValueAt(baris,4).toString().equals("")||tbObat.getValueAt(baris,4).toString().equals("Diterima")||
                (JOptionPane.showConfirmDialog(rootPane,"Jawaban rujukan ini masih "+tbObat.getValueAt(baris,4).toString()+", belum Diterima. Tetap didaftarkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)){
                jalankan(() ->{
                    ambilPasien(tbObat.getValueAt(baris,10).toString());
                    SwingUtilities.invokeLater(() -> registrasi(baris));
                });
            }else{
                aktif=true;
            }
        }
    }//GEN-LAST:event_BtnRegistActionPerformed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        CmbJenis.setSelectedIndex(0);
        CmbJawaban.setSelectedIndex(0);
        TabRawat.setSelectedIndex(0);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->cari());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void MnDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnDetailActionPerformed
        if((ceksukses==true)&&(otomatis==false)){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else{
            int baris=tbObat.getSelectedRow();
            aktif=false;
            TabRawat.setSelectedIndex(1);
            jalankan(() ->tampilDetail(baris));
        }
    }//GEN-LAST:event_MnDetailActionPerformed

    private void MnHubungkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnHubungkanActionPerformed
        if((ceksukses==true)&&(otomatis==false)){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else{
            int baris=tbObat.getSelectedRow();
            aktif=false;
            String norawat=JOptionPane.showInputDialog(rootPane,"Pasien sudah terdaftar tidak melalui tombol Regist.\nMasukkan No.Rawat pasien :");
            if((norawat!=null)&&(!norawat.trim().equals(""))){
                jalankan(() ->hubungkan(baris,norawat.trim()));
            }else{
                aktif=true;
            }
        }
    }//GEN-LAST:event_MnHubungkanActionPerformed

    private void MnLepasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnLepasActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else{
            aktif=false;
            String norawat=tbObat.getValueAt(tbObat.getSelectedRow(),8).toString();
            if(Sequel.cariInteger("select count(satu_sehat_rujukan_masuk.no_rawat) from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.no_rawat=?",norawat)==0){
                JOptionPane.showMessageDialog(null,"Maaf, rujukan ini belum terhubung dengan No.Rawat..!!");
            }else if(JOptionPane.showConfirmDialog(rootPane,"No.Rawat "+norawat+" akan dilepas dari rujukan ini. Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
                //nomor rujukan lain di rujuk masuk, misalnya dari SEP, tidak ikut dikosongkan
                Sequel.queryu2tf("update rujuk_masuk set no_rujuk='-' where no_rawat=? and no_rujuk in (select satu_sehat_rujukan_masuk.no_rujukan_satusehat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.no_rawat=? "+
                    "union select satu_sehat_rujukan_masuk.id_servicerequest from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.no_rawat=? union select satu_sehat_rujukan_masuk.id_task from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.no_rawat=?)",4,new String[]{
                    norawat,norawat,norawat,norawat
                });
                if(Sequel.meghapustf("satu_sehat_rujukan_masuk","no_rawat",norawat)==true){
                    runBackground(() ->cari());
                    JOptionPane.showMessageDialog(null,"No.Rawat berhasil dilepas dari rujukan. Bila Encounter pasien sudah terkirim, silahkan update Encounter tersebut..!!");
                }
            }
            aktif=true;
        }
    }//GEN-LAST:event_MnLepasActionPerformed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if((TabRawat.getSelectedIndex()==1)&&(tbObat.getSelectedRow()!= -1)){
            MnDetailActionPerformed(null);
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if((tabMode.getRowCount()!=0)&&(evt.getClickCount()==2)){
            MnDetailActionPerformed(null);
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if((tabMode.getRowCount()!=0)&&(evt.getKeyCode()==KeyEvent.VK_SPACE)){
            MnDetailActionPerformed(null);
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
        //tabel tidak boleh diperbarui otomatis selama dicetak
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
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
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
            Valid.pindah(evt,TCari,BtnTerima);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnTerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTerimaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTerimaActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnTolak);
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
    private widget.MenuItem MnDetail;
    private widget.MenuItem MnHubungkan;
    private widget.MenuItem MnLepas;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollDetail;
    private widget.TextBox TCari;
    private widget.TabPane TabRawat;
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
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        String awal=Valid.SetTgl(DTPCari1.getSelectedItem()+""),akhir=Valid.SetTgl(DTPCari2.getSelectedItem()+""),dipilih="",
               mulai="/Task?owner="+idorganisasi+"&code=referral-approval-request&_include=Task:based-on&_count=100",tanggalawal=new SimpleDateFormat("yyyy-MM-dd").format(new Date(DTPCari1.getDate().getTime()-86400000));
        Map<String,JsonNode> rencana=new HashMap<>(),tugas=new HashMap<>(),rujukan=new HashMap<>(),rujukanfinal=new HashMap<>();
        Map<String,String> terhubung=new HashMap<>(),terdaftar=new HashMap<>();
        ArrayList<Object[]> data=new ArrayList<>();
        String kunjungan="|";
        int menunggu=0,jumlah=0,urutan=0;
        //nama yang gagal diambil dicoba lagi saat petugas mencari
        if(otomatis==false){
            namapasien.clear();
            namafaskes.clear();
        }
        //permintaan IGD dan rawat inap diambil dari Task, pembaruan otomatis cukup mengambil yang berubah sejak tanggal pencarian
        if((otomatis==true)&&(saringtanggal==true)&&tanggalawal.equals(batas)){
            if(ambilData(mulai+"&_lastUpdated=ge"+tanggalawal,rencana,tugas,rujukan)==false){
                return;
            }else if(tugas.size()<jumlahtugas){
                //server tidak mendukung saringan tanggal pada Task, kembali mengambil semua
                saringtanggal=false;
            }
        }
        if((otomatis==false)||(saringtanggal==false)||(!tanggalawal.equals(batas))){
            tugas.clear();
            if((ambilData(mulai,rencana,tugas,rujukan)==false)&&(otomatis==true)){
                return;
            }
            for(JsonNode task:tugas.values()){
                if(getTanggal(task.path("authoredOn").asText()).compareTo(tanggalawal+" 23:59:59")>0){
                    jumlah++;
                }
            }
            jumlahtugas=jumlah;
            batas=tanggalawal;
        }
        //alarm menghitung semua permintaan yang belum dijawab, tidak terpengaruh saringan yang dipilih petugas
        String sekarang=SequelJam.cariIsi("select now()");
        for(JsonNode task:tugas.values()){
            if(getStatus(task,sekarang).equals("Menunggu")){
                menunggu++;
            }
        }
        belumdijawab=menunggu;
        //isi tabel tidak diubah saat petugas sedang mengisi jawaban, registrasi atau melihat hasil pencarian nomor
        if((otomatis==true)&&((aktif==false)||(hasilnomor==true))){
            return;
        }
        //rujukan rawat jalan, rujuk balik dan rujukan final IGD/rawat inap langsung berupa ServiceRequest
        ambilData("/ServiceRequest?performer=Organization/"+idorganisasi+"&category=http://snomed.info/sct%7C3457005&_lastUpdated=ge"+tanggalawal+"&_count=100",rencana,tugas,rujukan);
        //pasien yang didaftarkan melalui Regist tercatat di rujuk masuk dengan nomor rujukannya
        try {
            ps=koneksi.prepareStatement(
                    "select satu_sehat_rujukan_masuk.id_task,satu_sehat_rujukan_masuk.id_servicerequest,satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.tanggal>=?");
            try {
                ps.setString(1,awal+" 00:00:00");
                rs=ps.executeQuery();
                while(rs.next()){
                    terhubung.put(rs.getString("id_task"),rs.getString("no_rawat"));
                    terhubung.put(rs.getString("id_servicerequest"),rs.getString("no_rawat"));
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
                    "select rujuk_masuk.no_rujuk,rujuk_masuk.no_rawat from rujuk_masuk inner join reg_periksa on reg_periksa.no_rawat=rujuk_masuk.no_rawat where reg_periksa.tgl_registrasi>=? and rujuk_masuk.no_rujuk not in ('','-')");
            try {
                ps.setString(1,awal);
                rs=ps.executeQuery();
                while(rs.next()){
                    terdaftar.put(rs.getString("no_rujuk"),rs.getString("no_rawat"));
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
        for(JsonNode list:rujukan.values()){
            rujukanfinal.put(getID(list.path("encounter")),list);
        }
        for(JsonNode task:tugas.values()){
            String tanggal=getTanggal(task.path("authoredOn").asText()),jawaban=getStatus(task,sekarang),id=task.path("id").asText(),nomor="",idrujukan="",keterangan="",jenis="";
            JsonNode careplan=rencana.get(getID(task.path("basedOn").path(0)));
            if(careplan!=null){
                keterangan=careplan.path("description").asText();
                jenis=careplan.path("category").toString().contains("736353004")?"Ranap":(careplan.path("category").toString().contains("TK000068")?"IGD":"");
            }
            //rujukan final yang dikirim faskes perujuk setelah permintaannya diterima
            if(jawaban.equals("Diterima")&&rujukanfinal.containsKey(getID(task.path("encounter")))){
                nomor=getNomorRujukan(rujukanfinal.get(getID(task.path("encounter"))));
                idrujukan=rujukanfinal.get(getID(task.path("encounter"))).path("id").asText();
                kunjungan=kunjungan+getID(task.path("encounter"))+"|";
            }
            if(cekSaringan(tanggal,awal,akhir,jenis,jawaban)==true){
                data.add(new Object[]{
                    tanggal,getNamaPasien((careplan==null)||(!task.path("for").path("display").asText().equals(""))?task.path("for"):careplan.path("subject")),getNamaFaskes(task.path("requester")),jenis,jawaban,
                    (jawaban.equals("Menunggu")?String.valueOf(15-getMenit(tanggal,sekarang)):""),"Belum Teregistrasi",nomor,"",keterangan,getID(task.path("for")),idrujukan,id,getID(task.path("basedOn").path(0)),
                    getID(task.path("encounter")),getID(task.path("requester"))
                });
            }
        }
        for(JsonNode list:rujukan.values()){
            String tanggal=getTanggal(list.path("authoredOn").asText().equals("")?list.path("occurrenceDateTime").asText():list.path("authoredOn").asText());
            //rujukan final IGD dan rawat inap sudah tampil dari permintaannya
            if((!kunjungan.contains("|"+getID(list.path("encounter"))+"|"))&&(cekSaringan(tanggal,awal,akhir,getJenis(list),"")==true)){
                data.add(getRujukan(list,tanggal));
            }
        }
        for(Object[] baris:data){
            for(int kolom:new int[]{11,12}){
                if((!baris[kolom].equals(""))&&terhubung.containsKey(baris[kolom].toString())){
                    baris[8]=terhubung.get(baris[kolom].toString());
                }
            }
            for(int kolom:new int[]{7,11,12}){
                if(baris[8].equals("")&&(!baris[kolom].equals(""))&&terdaftar.containsKey(baris[kolom].toString())){
                    hubungkanRegistrasi(baris,terdaftar.get(baris[kolom].toString()));
                }
            }
            if(!baris[8].equals("")){
                baris[6]="Sudah Teregistrasi";
            }
        }
        //petugas bisa mulai mengisi jawaban saat data masih diambil
        if((otomatis==true)&&(aktif==false)){
            return;
        }
        //data yang sedang dipilih petugas tetap terpilih setelah diperbarui
        if(tbObat.getSelectedRow()!= -1){
            dipilih=(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString().equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),11).toString():tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
        }
        hasilnomor=false;
        Valid.tabelKosong(tabMode);
        for(Object[] baris:data){
            if((baris[1]+" "+baris[2]+" "+baris[6]+" "+baris[7]+" "+baris[8]+" "+baris[9]+" "+baris[10]).toLowerCase().contains(TCari.getText().trim().toLowerCase())){
                //diurutkan dari rujukan terbaru
                urutan=0;
                while((urutan<tabMode.getRowCount())&&((tabMode.getValueAt(urutan,0)+"|"+tabMode.getValueAt(urutan,12)+tabMode.getValueAt(urutan,11)).compareTo(baris[0]+"|"+baris[12]+baris[11])>=0)){
                    urutan++;
                }
                tabMode.insertRow(urutan,baris);
            }
        }
        for(int r=0;r<tbObat.getRowCount();r++){
            if((!dipilih.equals(""))&&(tbObat.getValueAt(r,11).toString().equals(dipilih)||tbObat.getValueAt(r,12).toString().equals(dipilih))){
                tbObat.setRowSelectionInterval(r,r);
            }
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    private boolean ambilData(String mulai,Map<String,JsonNode> rencana,Map<String,JsonNode> tugas,Map<String,JsonNode> rujukan) {
        String halaman=mulai,jenis=mulai.substring(0,mulai.indexOf("?")+1);
        int jumlahhalaman=0;
        //dibatasi supaya tidak berulang terus bila server memberikan halaman yang sama
        while((!halaman.equals(""))&&(jumlahhalaman<50)){
            jumlahhalaman++;
            root=api.get(halaman);
            if(root==null){
                if(otomatis==false){
                    JOptionPane.showMessageDialog(null,(jenis.equals("/Task?")?"Permintaan rujukan IGD dan rawat inap":"Rujukan rawat jalan")+" gagal diambil. "+api.getPesan()+"..!!");
                }
                return false;
            }
            for(JsonNode list:root.path("entry")){
                switch (list.path("resource").path("resourceType").asText()) {
                    case "CarePlan":
                        rencana.put(list.path("resource").path("id").asText(),list.path("resource"));
                        break;
                    case "Task":
                        tugas.put(list.path("resource").path("id").asText(),list.path("resource"));
                        break;
                    case "ServiceRequest":
                        rujukan.put(list.path("resource").path("id").asText(),list.path("resource"));
                        break;
                }
            }
            halaman="";
            for(JsonNode list:root.path("link")){
                if(list.path("relation").asText().equals("next")){
                    //halaman berikutnya hanya diambil dari alamat server yang sama
                    if(list.path("url").asText().startsWith(link)){
                        halaman=list.path("url").asText().substring(link.length());
                    }else if(list.path("url").asText().contains(jenis)){
                        halaman=list.path("url").asText().substring(list.path("url").asText().indexOf(jenis));
                    }
                }
            }
        }
        return true;
    }

    //pasien yang didaftarkan harus pasien yang dirujuk, di form pendaftaran petugas masih bisa mengganti pasiennya
    private void hubungkanRegistrasi(Object[] baris,String norawat) {
        if(pasienSama(norawat,baris[10].toString())==true){
            baris[8]=norawat;
            if(!baris[11].equals("")){
                simpan(norawat,baris[11].toString(),baris[7].toString(),baris[12].toString(),baris[13].toString(),baris[15].toString(),baris[2].toString());
            }
        }
    }

    private boolean pasienSama(String norawat,String idpasien) {
        String ktp=Sequel.cariIsi("select ifnull(pasien.no_ktp,'') from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where reg_periksa.no_rawat=?",norawat);
        return (!ktp.equals(""))&&(!idpasien.equals(""))&&api.tampilIDPasien(ktp).equals(idpasien);
    }

    private boolean cekSaringan(String tanggal,String awal,String akhir,String jenis,String jawaban) {
        return (!tanggal.equals(""))&&(tanggal.substring(0,10).compareTo(awal)>=0)&&(tanggal.substring(0,10).compareTo(akhir)<=0)&&
               ((CmbJenis.getSelectedIndex()==0)||jenis.equals(CmbJenis.getSelectedItem().toString()))&&
               ((CmbJawaban.getSelectedIndex()==0)||jawaban.equals(CmbJawaban.getSelectedItem().toString()));
    }

    private void cari() {
        tampil();
        //pasien datang membawa surat, nomornya dicari langsung di Satu Sehat walaupun di luar tanggal
        if((tabMode.getRowCount()==0)&&(TCari.getText().trim().length()>7)){
            cariNomor();
        }
    }

    private void cariNomor() {
        try {
            for(String sistem:new String[]{"referral-number-satusehat","referral-number-pcare","referral-number"}){
                if(tabMode.getRowCount()==0){
                    root=api.get("/ServiceRequest?identifier="+"http://sys-ids.kemkes.go.id/"+sistem+"%7C"+TCari.getText().trim().replaceAll("[^A-Za-z0-9/.-]",""));
                    if(root==null){
                        JOptionPane.showMessageDialog(null,"Nomor rujukan gagal dicari. "+api.getPesan()+"..!!");
                        return;
                    }
                    for(JsonNode list:root.path("entry")){
                        if(list.path("resource").path("resourceType").asText().equals("ServiceRequest")&&list.path("resource").path("category").toString().contains("3457005")&&getID(list.path("resource").path("performer").path(0)).equals(idorganisasi)){
                            Object[] baris=getRujukan(list.path("resource"),getTanggal(list.path("resource").path("authoredOn").asText().equals("")?list.path("resource").path("occurrenceDateTime").asText():list.path("resource").path("authoredOn").asText()));
                            baris[8]=Sequel.cariIsi("select satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.id_servicerequest=?",baris[11].toString());
                            if(baris[8].equals("")&&(!baris[7].equals(""))){
                                String norawat=Sequel.cariIsi("select rujuk_masuk.no_rawat from rujuk_masuk where rujuk_masuk.no_rujuk=?",baris[7].toString());
                                if(!norawat.equals("")){
                                    hubungkanRegistrasi(baris,norawat);
                                }
                            }
                            baris[6]=(baris[8].equals("")?"Belum Teregistrasi":"Sudah Teregistrasi");
                            tabMode.addRow(baris);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
        hasilnomor=(tabMode.getRowCount()>0);
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Nomor rujukan tidak ditemukan atau tidak ditujukan ke faskes ini..!!");
        }
    }

    private Object[] getRujukan(JsonNode list,String tanggal) {
        return new Object[]{
            tanggal,getNamaPasien(list.path("subject")),getNamaFaskes(list.path("requester")),getJenis(list),"","","Belum Teregistrasi",getNomorRujukan(list),"",list.path("code").path("text").asText(),
            getID(list.path("subject")),list.path("id").asText(),"",getID(list.path("basedOn").path(0)),getID(list.path("encounter")),getID(list.path("requester"))
        };
    }

    private void jawab(boolean terima) {
        if((ceksukses==true)&&(otomatis==false)){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else if(!tbObat.getValueAt(tbObat.getSelectedRow(),4).toString().equals("Menunggu")){
            JOptionPane.showMessageDialog(null,(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString().equals("")?"Rujukan rawat jalan dan rujuk balik tidak perlu dijawab, silahkan langsung klik Regist..!!":"Maaf, rujukan ini sudah "+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+"..!!"));
        }else{
            int baris=tbObat.getSelectedRow();
            aktif=false;
            String catatan=JOptionPane.showInputDialog(rootPane,"Rujukan pasien "+tbObat.getValueAt(baris,1).toString()+" dari "+tbObat.getValueAt(baris,2).toString()+" akan "+(terima==true?"DITERIMA.\nCatatan untuk faskes perujuk (boleh kosong) :":"DITOLAK.\nAlasan penolakan :"));
            if(catatan==null){
                aktif=true;
            }else if((terima==false)&&catatan.trim().equals("")){
                aktif=true;
                JOptionPane.showMessageDialog(null,"Maaf, alasan penolakan harus diisi..!!");
            }else{
                jalankan(() ->kirimJawaban(baris,terima,BridgingLogAPI.teks(catatan.trim(),250)));
            }
        }
    }

    //isian petugas tidak boleh hilang walaupun pembaruan otomatis sedang berjalan, prosesnya diantrekan
    private void jalankan(Runnable proses) {
        Runnable antrean=() -> {
            try {
                proses.run();
            } finally {
                aktif=true;
            }
        };
        if(ceksukses==true){
            executor.submit(antrean);
        }else{
            runBackground(antrean);
        }
    }

    private void kirimJawaban(int baris,boolean terima,String catatan) {
        String idtask=tbObat.getValueAt(baris,12).toString(),jawaban="";
        //status dibaca ulang karena bisa sudah dibatalkan faskes perujuk
        root=api.get("/Task/"+idtask);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Rujukan gagal dibaca. "+api.getPesan()+"..!!");
            return;
        }else if(!getID(root.path("owner")).equals(idorganisasi)){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini tidak ditujukan ke faskes ini..!!");
            return;
        }
        jawaban=getStatus(root,Sequel.cariIsi("select now()"));
        if(!jawaban.equals("Menunggu")){
            tbObat.setValueAt(jawaban,baris,4);
            tbObat.setValueAt("",baris,5);
            JOptionPane.showMessageDialog(null,(jawaban.equals("Tidak Dijawab")?"Maaf, batas waktu 15 menit sudah lewat. Pasien harus dirujuk ulang oleh faskes perujuk..!!":"Maaf, rujukan ini sudah "+jawaban+"..!!"));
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
        if(catatan.equals("")||(api.patch("/Task/"+idtask,json.substring(0,json.length()-1)+","+getCatatan(root,catatan)+"]")==null)){
            //catatan tidak ada di contoh Playbook, bila ditolak jawabannya tetap dikirim tanpa catatan
            if(((!catatan.equals(""))&&(api.isTerputus()==true))||(api.patch("/Task/"+idtask,json)==null)){
                JOptionPane.showMessageDialog(null,"Jawaban gagal dikirim. "+api.getPesan()+"..!!");
                return;
            }
            catatan=(catatan.equals("")?"":"\nCatatan tidak diterima Satu Sehat, silahkan sampaikan langsung ke faskes perujuk");
        }else{
            catatan="";
        }
        root=api.get("/Task/"+idtask);
        if((root!=null)&&getJawaban(root).equals(terima==true?"Diterima":"Ditolak")){
            tbObat.setValueAt(getJawaban(root),baris,4);
            tbObat.setValueAt("",baris,5);
            JOptionPane.showMessageDialog(null,"Jawaban berhasil dikirim, rujukan "+getJawaban(root)+"..!!"+catatan+(terima==true?"\nSetelah pasien datang silahkan klik Regist untuk mendaftarkan":""));
        }else{
            JOptionPane.showMessageDialog(null,"Jawaban sudah dikirim tetapi belum tercatat di Satu Sehat. Silahkan tampilkan ulang rujukan masuk..!!");
        }
    }

    private String getCatatan(JsonNode task,String catatan) {
        StringBuilder note = new StringBuilder();
        for(JsonNode list:task.path("note")){
            note.append(list.toString()).append(",");
        }
        String hasil="{" +
                    "\"op\": \"add\"," +
                    "\"path\": \"/note\"," +
                    "\"value\": [" +
                        note.toString() +
                        "{" +
                            "\"authorReference\": {" +
                                "\"reference\": \"Organization/"+idorganisasi+"\"" +
                            "}," +
                            "\"text\": \""+Valid.teksJson(catatan)+"\"" +
                        "}" +
                    "]" +
                "}";
        note=null;
        return hasil;
    }

    private void tampilDetail(int baris) {
        StringBuilder detail = new StringBuilder();
        cariRujukan(baris);
        detail.append(getBaris("Tanggal",tbObat.getValueAt(baris,0).toString())).
               append(getBaris("Pasien",tbObat.getValueAt(baris,1).toString()+" ("+tbObat.getValueAt(baris,10).toString()+")")).
               append(getBaris("Faskes Perujuk",tbObat.getValueAt(baris,2).toString())).
               append(getBaris("Jawaban",(tbObat.getValueAt(baris,4).toString().equals("")?"Tidak perlu dijawab":tbObat.getValueAt(baris,4).toString()))).
               append(getBaris("No.Rujukan Nasional",(tbObat.getValueAt(baris,7).toString().equals("")?"Belum ada, faskes perujuk belum mengirim rujukan":tbObat.getValueAt(baris,7).toString())));
        if(!tbObat.getValueAt(baris,13).toString().equals("")){
            root=api.get("/CarePlan/"+tbObat.getValueAt(baris,13).toString());
            if(root!=null){
                detail.append(getBaris("Rencana Rujukan",root.path("title").asText()+". "+root.path("description").asText())).
                       append(getBaris("Dokter Perujuk",root.path("author").path("display").asText()));
                for(JsonNode list:root.path("activity")){
                    detail.append(getBaris("Layanan",list.path("detail").path("code").path("coding").path(0).path("display").asText()));
                }
            }
        }
        if(!tbObat.getValueAt(baris,12).toString().equals("")){
            root=api.get("/Task/"+tbObat.getValueAt(baris,12).toString());
            if(root!=null){
                if(getJawaban(root).equals("Diterima")||getJawaban(root).equals("Ditolak")){
                    detail.append(getBaris("Waktu Jawaban",getTanggal(root.path("meta").path("lastUpdated").asText())));
                }
                for(JsonNode list:root.path("note")){
                    detail.append(getBaris("Catatan",list.path("text").asText()));
                }
            }
            if((root!=null)&&root.path("reasonReference").path("reference").asText().startsWith("Condition/")){
                root=api.get("/"+root.path("reasonReference").path("reference").asText());
                if(root!=null){
                    detail.append(getBaris("Diagnosa",root.path("code").path("coding").path(0).path("code").asText()+" "+root.path("code").path("coding").path(0).path("display").asText()));
                }
            }
        }
        if(!tbObat.getValueAt(baris,11).toString().equals("")){
            root=api.get("/ServiceRequest/"+tbObat.getValueAt(baris,11).toString());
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
        if(tbObat.getValueAt(baris,11).toString().equals("")&&(!tbObat.getValueAt(baris,10).toString().equals(""))&&(!tbObat.getValueAt(baris,14).toString().equals(""))){
            root=api.get("/ServiceRequest?subject="+tbObat.getValueAt(baris,10).toString()+"&encounter="+tbObat.getValueAt(baris,14).toString());
            if(root!=null){
                for(JsonNode list:root.path("entry")){
                    if(list.path("resource").path("category").toString().contains("3457005")&&getID(list.path("resource").path("performer").path(0)).equals(idorganisasi)){
                        tbObat.setValueAt(getNomorRujukan(list.path("resource")),baris,7);
                        tbObat.setValueAt(list.path("resource").path("id").asText(),baris,11);
                    }
                }
            }
        }
    }

    //untuk pasien yang sudah terdaftar tidak melalui tombol Regist
    private void hubungkan(int baris,String norawat) {
        if(pasienSama(norawat,tbObat.getValueAt(baris,10).toString())==false){
            JOptionPane.showMessageDialog(null,"Maaf, No.Rawat tidak ditemukan, No.KTP pasien kosong atau pasiennya berbeda dengan yang dirujuk..!!");
        }else{
            cariRujukan(baris);
            if(tbObat.getValueAt(baris,11).toString().equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, faskes perujuk belum mengirim rujukan finalnya ke Satu Sehat. Silahkan ulangi setelah rujukan terkirim..!!");
            }else if(simpan(norawat,tbObat.getValueAt(baris,11).toString(),tbObat.getValueAt(baris,7).toString(),tbObat.getValueAt(baris,12).toString(),tbObat.getValueAt(baris,13).toString(),tbObat.getValueAt(baris,15).toString(),tbObat.getValueAt(baris,2).toString())==true){
                tbObat.setValueAt(norawat,baris,8);
                tbObat.setValueAt("Sudah Teregistrasi",baris,6);
                JOptionPane.showMessageDialog(null,"Rujukan berhasil dihubungkan dengan No.Rawat "+norawat+". Silahkan kirim atau update Encounter pasien tersebut..!!");
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, rujukan gagal dihubungkan..!!");
            }
        }
    }

    //ID rujukan yang terhubung dikirim sebagai basedOn pada Encounter pasien
    private boolean simpan(String norawat,String idrujukan,String nomor,String idtask,String idcareplan,String idfaskes,String faskes) {
        return Sequel.menyimpantf("satu_sehat_rujukan_masuk","?,?,?,?,?,?,?,now(),?",8,new String[]{
            norawat,idrujukan,nomor,idtask,idcareplan,idfaskes,BridgingLogAPI.teks(faskes,150),akses.getkode()
        },"no_rawat=?","id_servicerequest=?,no_rujukan_satusehat=?,id_task=?,id_careplan=?,id_faskes_perujuk=?,nm_faskes_perujuk=?,tanggal=now(),nip=?",8,new String[]{
            idrujukan,nomor,idtask,idcareplan,idfaskes,BridgingLogAPI.teks(faskes,150),akses.getkode(),norawat
        });
    }

    //identitas pasien dari Satu Sehat, NIK bisa disamarkan oleh Satu Sehat
    private void ambilPasien(String idpasien) {
        nik="";
        nama="";
        kontak="";
        alamat="";
        lahir="";
        jk="";
        root=api.get("/Patient/"+idpasien);
        if(root!=null){
            for(JsonNode list:root.path("identifier")){
                if(list.path("system").asText().endsWith("/nik")&&list.path("value").asText().matches("[0-9]{16}")){
                    nik=list.path("value").asText();
                }
            }
            nama=root.path("name").path(0).path("text").asText().toUpperCase();
            for(JsonNode list:root.path("telecom")){
                if(list.path("system").asText().equals("phone")){
                    kontak=list.path("value").asText();
                }
            }
            alamat=root.path("address").path(0).path("line").path(0).asText();
            lahir=root.path("birthDate").asText();
            jk=(root.path("gender").asText().equals("female")?"P":"L");
        }
    }

    private void registrasi(int baris) {
        aktif=false;
        try {
            if(nik.equals("")){
                nik=JOptionPane.showInputDialog(rootPane,"Satu Sehat tidak menampilkan NIK pasien "+tbObat.getValueAt(baris,1).toString()+".\nMasukkan NIK dari KTP/surat rujukan pasien :");
                if((nik==null)||nik.trim().equals("")){
                    return;
                }
                nik=nik.trim();
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                String idpasien=api.tampilIDPasien(nik);
                this.setCursor(Cursor.getDefaultCursor());
                if(!idpasien.equals(tbObat.getValueAt(baris,10).toString())){
                    JOptionPane.showMessageDialog(null,(idpasien.equals("")?"Maaf, NIK tersebut tidak ditemukan di Satu Sehat..!!":"Maaf, NIK tersebut bukan pasien yang dirujuk..!!"));
                    return;
                }
            }
            String norujuk=(tbObat.getValueAt(baris,7).toString().equals("")?(tbObat.getValueAt(baris,12).toString().equals("")?tbObat.getValueAt(baris,11).toString():tbObat.getValueAt(baris,12).toString()):tbObat.getValueAt(baris,7).toString()),
                   faskes=BridgingLogAPI.teks(tbObat.getValueAt(baris,2).toString().replaceAll("'",""),60),norm=Sequel.cariIsi("select pasien.no_rkm_medis from pasien where pasien.no_ktp=?",nik),
                   nokartu=(norm.equals("")?"":Sequel.cariIsi("select ifnull(pasien.no_peserta,'') from pasien where pasien.no_rkm_medis=?",norm)),
                   pilihan=(String)JOptionPane.showInputDialog(null,"Pasien "+(norm.equals("")?"Baru":"Lama, No.RM "+norm)+". Silahkan pilih cara registrasi..!!","Pilihan Registrasi",JOptionPane.QUESTION_MESSAGE,null,new Object[]{
                        "Via Registrasi","Via IGD","Via Cek No.Kartu VClaim","Via Cek NIK VClaim","Via Cek Rujukan Kartu PCare di VClaim","Via Cek Rujukan Kartu RS di VClaim"},(tbObat.getValueAt(baris,3).toString().equals("Ralan")||tbObat.getValueAt(baris,3).toString().equals("Rujuk Balik")?"Via Registrasi":"Via IGD"));
            if(pilihan==null){
                return;
            }
            if(pilihan.contains("Kartu")&&nokartu.replaceAll("-","").trim().equals("")){
                nokartu=JOptionPane.showInputDialog(rootPane,"Masukkan No.Kartu JKN pasien :");
                if((nokartu==null)||nokartu.trim().equals("")){
                    return;
                }
                nokartu=nokartu.trim();
            }
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            switch (pilihan) {
                case "Via Registrasi":
                    DlgReg reg=new DlgReg(null,false);
                    reg.emptTeks();
                    reg.isCek();
                    tampilForm(reg);
                    if(norm.equals("")){
                        reg.setPasien(nama,kontak,alamat,"",lahir,jk,"",nik,norujuk,faskes);
                    }else{
                        reg.SetPasien(norm,norujuk,faskes);
                    }
                    break;
                case "Via IGD":
                    DlgIGD igd=new DlgIGD(null,false);
                    igd.emptTeks();
                    igd.isCek();
                    tampilForm(igd);
                    if(norm.equals("")){
                        igd.setPasien(nama,kontak,alamat,"",lahir,jk,"",nik,norujuk,faskes);
                    }else{
                        igd.SetPasien(norm,norujuk,faskes);
                    }
                    break;
                case "Via Cek No.Kartu VClaim":
                    BPJSCekKartu kartu=new BPJSCekKartu(null,false);
                    kartu.isCek();
                    kartu.SetNoKartu(nokartu);
                    kartu.SetNoRujuk(norujuk);
                    tampilForm(kartu);
                    break;
                case "Via Cek NIK VClaim":
                    BPJSCekNIK2 ktp=new BPJSCekNIK2(null,false);
                    ktp.isCek();
                    ktp.SetNoKTP(nik);
                    ktp.SetNoRujuk(norujuk);
                    tampilForm(ktp);
                    break;
                case "Via Cek Rujukan Kartu PCare di VClaim":
                    BPJSCekRujukanKartuPCare pcare=new BPJSCekRujukanKartuPCare(null,false);
                    pcare.isCek();
                    pcare.SetNoKartu(nokartu);
                    pcare.SetNoRujuk(norujuk);
                    tampilForm(pcare);
                    break;
                case "Via Cek Rujukan Kartu RS di VClaim":
                    BPJSCekRujukanKartuRS rujukrs=new BPJSCekRujukanKartuRS(null,false);
                    rujukrs.isCek();
                    rujukrs.SetNoKartu(nokartu);
                    rujukrs.SetNoRujuk(norujuk);
                    tampilForm(rujukrs);
                    break;
            }
            this.setCursor(Cursor.getDefaultCursor());
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
            this.setCursor(Cursor.getDefaultCursor());
        } finally {
            aktif=true;
        }
    }

    //status registrasi diperbarui begitu form pendaftaran ditutup
    private void tampilForm(JDialog form) {
        form.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                runBackground(() ->cari());
            }
        });
        form.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        form.setLocationRelativeTo(internalFrame1);
        form.setVisible(true);
    }

    //alarm berbunyi tiap menit selama masih ada rujukan yang belum dijawab
    private void jam() {
        hari=new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        timerJam = new Timer(60000,(ActionEvent e) -> {
            //form yang dibiarkan terbuka sampai ganti hari ikut menampilkan rujukan hari berikutnya
            if((!hari.equals(new SimpleDateFormat("yyyy-MM-dd").format(new Date())))&&(aktif==true)){
                if(Valid.SetTgl(DTPCari2.getSelectedItem()+"").equals(hari)){
                    DTPCari2.setDate(new Date());
                }
                hari=new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            }
            if(ceksukses==false){
                otomatis=true;
                runBackground(() ->{
                    try {
                        api.setCatat(false);
                        tampil();
                    } finally {
                        api.setCatat(true);
                        otomatis=false;
                    }
                    bunyikanAlarm();
                });
            }
        });
        timerJam.start();
    }

    private void bunyikanAlarm() {
        if((belumdijawab>0)&&(!alarm.equals("no"))){
            new BackgroundMusic("./suara/alarm.mp3").start();
        }
    }

    //batas jawaban rujukan IGD dan rawat inap 15 menit
    private String getStatus(JsonNode task,String sekarang) {
        String jawaban=getJawaban(task);
        return (jawaban.equals("Menunggu")&&(getMenit(getTanggal(task.path("authoredOn").asText()),sekarang)>=15)?"Tidak Dijawab":jawaban);
    }

    private long getMenit(String tanggal,String sekarang) {
        try {
            SimpleDateFormat formattanggal = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return (formattanggal.parse(sekarang).getTime()-formattanggal.parse(tanggal).getTime())/60000;
        } catch (Exception e) {
            return 0;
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
        if(rujukan.path("category").toString().contains("SR000007")){
            return "Rujuk Balik";
        }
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

    private String getNamaPasien(JsonNode pasien) {
        if(!pasien.path("display").asText().equals("")){
            return pasien.path("display").asText();
        }
        String id=getID(pasien);
        if((!id.equals(""))&&(!namapasien.containsKey(id))){
            JsonNode identitas=api.get("/Patient/"+id);
            namapasien.put(id,(identitas==null?id:identitas.path("name").path(0).path("text").asText()));
        }
        return (id.equals("")?"":namapasien.get(id));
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
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX").parse(waktu.replaceAll("\\.[0-9]+","")));
        } catch (Exception e) {
            return "";
        }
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
        executor.shutdownNow();
        super.dispose();
    }
}
