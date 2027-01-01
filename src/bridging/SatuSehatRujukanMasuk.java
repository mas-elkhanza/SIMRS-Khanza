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
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private ApiSatuSehatRujukan api=new ApiSatuSehatRujukan();
    private String json="",idorganisasi="",alarm="",hari="";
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
        runBackground(() ->tampil());
        jam();
    }//GEN-LAST:event_formWindowOpened

    private void BtnTerimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTerimaActionPerformed
        jawab(true);
    }//GEN-LAST:event_BtnTerimaActionPerformed

    private void BtnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTolakActionPerformed
        jawab(false);
    }//GEN-LAST:event_BtnTolakActionPerformed

    private void BtnRegistActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else if(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().equals("Sudah Teregistrasi")){
            JOptionPane.showMessageDialog(null,"Pasien sudah teregistrasi dengan No.Rawat "+tbObat.getValueAt(tbObat.getSelectedRow(),8).toString()+"...!!");
        }else{
            int baris=tbObat.getSelectedRow(),reply=JOptionPane.YES_OPTION;
            String jawaban=tbObat.getValueAt(baris,4).toString();
            //tabel tidak diperbarui otomatis selama petugas memilih cara registrasi
            aktif=false;
            if((!jawaban.equals(""))&&(!jawaban.equals("Diterima"))){
                reply=JOptionPane.showConfirmDialog(rootPane,"Jawaban rujukan ini masih "+jawaban+", belum Diterima. Tetap didaftarkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            }
            if(reply==JOptionPane.YES_OPTION){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                try {
                    registrasi(baris);
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                }
                this.setCursor(Cursor.getDefaultCursor());
            }
            aktif=true;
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
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void MnDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnDetailActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else{
            int baris=tbObat.getSelectedRow();
            TabRawat.setSelectedIndex(1);
            runBackground(() ->tampilDetail(baris));
        }
    }//GEN-LAST:event_MnDetailActionPerformed

    private void MnHubungkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnHubungkanActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else{
            int baris=tbObat.getSelectedRow();
            aktif=false;
            String norawat=JOptionPane.showInputDialog(rootPane,"Pasien sudah terdaftar tidak melalui tombol Regist.\nMasukkan No.Rawat pasien :");
            aktif=true;
            if((norawat!=null)&&(!norawat.trim().equals(""))){
                runBackground(() ->hubungkan(baris,norawat.trim()));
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
                    runBackground(() ->tampil());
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
        String awal=Valid.SetTgl(DTPCari1.getSelectedItem()+""),akhir=Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59",kemarin="",dipilih="",tanggal="",jawaban="",jenis="",nama="",keterangan="",sisawaktu="",norawat="",isi="";
        int r=0,menunggu=0;
        boolean ada=false;
        //Satu Sehat memakai jam UTC, data diambil mulai sehari sebelumnya lalu tanggalnya dicek lagi
        kemarin=Sequel.cariIsi("select date_sub(?,interval 1 day)",awal);

        //permintaan rujukan IGD dan rawat inap yang harus dijawab
        root=api.get("/Task?owner="+idorganisasi+"&code=referral-approval-request&_include=Task:based-on&_lastUpdated=ge"+kemarin+"&_count=100");
        if(root==null){
            if(otomatis==false){
                JOptionPane.showMessageDialog(null,"Permintaan rujukan gagal diambil. "+api.getPesan()+"..!!");
            }
            return;
        }
        if(tbObat.getSelectedRow()!= -1){
            dipilih=tbObat.getValueAt(tbObat.getSelectedRow(),11).toString()+tbObat.getValueAt(tbObat.getSelectedRow(),12).toString();
        }
        Valid.tabelKosong(tabMode);
        while(root!=null){
            for(JsonNode list:root.path("entry")){
                response=list.path("resource");
                if(response.path("resourceType").asText().equals("Task")){
                    tanggal=getTanggal(response.path("authoredOn").asText());
                    jawaban=getJawaban(response);
                    sisawaktu="";
                    if(jawaban.equals("Menunggu")){
                        menunggu++;
                        sisawaktu=""+(15-Sequel.cariInteger("select timestampdiff(minute,?,now())",tanggal));
                    }
                    if((tanggal.compareTo(awal)>=0)&&(tanggal.compareTo(akhir)<=0)){
                        //rencana rujukannya ikut terkirim di data yang sama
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
                            getID(response.path("for")),"",response.path("id").asText(),getID(response.path("basedOn").path(0)),getID(response.path("encounter")),getID(response.path("requester"))
                        });
                        //yang menunggu jawaban ditaruh paling atas
                        if(jawaban.equals("Menunggu")){
                            tabMode.moveRow(tabMode.getRowCount()-1,tabMode.getRowCount()-1,0);
                        }
                    }
                }
            }
            root=getHalamanBerikutnya();
        }
        //alarm berbunyi selama masih ada rujukan yang belum dijawab
        if((menunggu>0)&&(!alarm.equals("no"))){
            new BackgroundMusic("./suara/alarm.mp3").start();
        }

        //rujukan yang sudah final
        root=api.get("/ServiceRequest?performer=Organization/"+idorganisasi+"&category=http://snomed.info/sct%7C3457005&_lastUpdated=ge"+kemarin+"&_count=100");
        if((root==null)&&(otomatis==false)){
            JOptionPane.showMessageDialog(null,"Data rujukan gagal diambil. "+api.getPesan()+"..!!");
        }
        while(root!=null){
            for(JsonNode list:root.path("entry")){
                response=list.path("resource");
                if(response.path("resourceType").asText().equals("ServiceRequest")){
                    //rujukan IGD dan rawat inap sudah tampil dari permintaannya, cukup dilengkapi nomornya
                    ada=false;
                    for(r=0;r<tabMode.getRowCount();r++){
                        if(tabMode.getValueAt(r,4).toString().equals("Diterima")&&tabMode.getValueAt(r,14).toString().equals(getID(response.path("encounter")))){
                            tabMode.setValueAt(getNomorRujukan(response),r,7);
                            tabMode.setValueAt(response.path("id").asText(),r,11);
                            ada=true;
                        }
                    }
                    if(ada==false){
                        tambahRujukan(response,awal,akhir);
                    }
                }
            }
            root=getHalamanBerikutnya();
        }

        //data yang tidak sesuai pilihan jenis, jawaban dan kata kunci dikeluarkan
        for(r=tabMode.getRowCount()-1;r>=0;r--){
            isi=tabMode.getValueAt(r,1)+" "+tabMode.getValueAt(r,2)+" "+tabMode.getValueAt(r,7)+" "+tabMode.getValueAt(r,9)+" "+tabMode.getValueAt(r,10);
            if((!tabMode.getValueAt(r,3).toString().contains(CmbJenis.getSelectedItem().toString().replaceAll("Semua","")))||
               (!tabMode.getValueAt(r,4).toString().contains(CmbJawaban.getSelectedItem().toString().replaceAll("Semua","")))||
               (!isi.toLowerCase().contains(TCari.getText().trim().toLowerCase()))){
                tabMode.removeRow(r);
            }
        }

        //pasien datang membawa surat, nomornya dicari langsung di Satu Sehat walaupun di luar tanggal
        if(TCari.getText().trim().length()>7){
            for(String sistem:new String[]{"referral-number-satusehat","referral-number-pcare","referral-number"}){
                if(tabMode.getRowCount()==0){
                    root=api.get("/ServiceRequest?identifier=http://sys-ids.kemkes.go.id/"+sistem+"%7C"+TCari.getText().trim().replaceAll("[^A-Za-z0-9/.-]",""));
                    if(root!=null){
                        for(JsonNode list:root.path("entry")){
                            if(getID(list.path("resource").path("performer").path(0)).equals(idorganisasi)){
                                tambahRujukan(list.path("resource"),"","9999");
                            }
                        }
                    }
                }
            }
        }

        //mencari No.Rawat pasien yang sudah didaftarkan
        for(r=0;r<tabMode.getRowCount();r++){
            norawat=Sequel.cariIsi("select satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.id_servicerequest<>'' and satu_sehat_rujukan_masuk.id_servicerequest=?",tabMode.getValueAt(r,11).toString());
            if(norawat.equals("")){
                //pasien yang baru didaftarkan melalui tombol Regist, nomor rujukannya ada di rujuk masuk
                for(int kolom:new int[]{7,12,11}){
                    if(norawat.equals("")&&(!tabMode.getValueAt(r,kolom).toString().equals(""))){
                        norawat=Sequel.cariIsi("select rujuk_masuk.no_rawat from rujuk_masuk inner join reg_periksa on reg_periksa.no_rawat=rujuk_masuk.no_rawat where reg_periksa.tgl_registrasi>='"+awal+"' and rujuk_masuk.no_rujuk=?",tabMode.getValueAt(r,kolom).toString());
                        if((!norawat.equals(""))&&(pasienSama(norawat,tabMode.getValueAt(r,10).toString())==false)){
                            norawat="";
                        }
                    }
                }
                if((!norawat.equals(""))&&(!tabMode.getValueAt(r,11).toString().equals(""))){
                    simpan(r,norawat);
                }
            }
            if(!norawat.equals("")){
                tabMode.setValueAt("Sudah Teregistrasi",r,6);
                tabMode.setValueAt(norawat,r,8);
            }
            //rujukan yang tadi dipilih petugas dipilih lagi
            if((!dipilih.equals(""))&&(tabMode.getValueAt(r,11).toString()+tabMode.getValueAt(r,12).toString()).contains(dipilih)){
                tbObat.setRowSelectionInterval(r,r);
            }
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    private void tambahRujukan(JsonNode rujukan,String awal,String akhir) {
        String tanggal=getTanggal(rujukan.path("authoredOn").asText()),jenis="",kode=rujukan.path("code").path("coding").path(0).path("code").asText();
        if(rujukan.path("category").toString().contains("SR000007")){
            jenis="Rujuk Balik";
        }else if(kode.equals("737481003")){
            jenis="Ranap";
        }else if(kode.equals("385868005")){
            jenis="IGD";
        }else if(kode.equals("737492002")){
            jenis="Ralan";
        }
        if(tanggal.equals("")){
            tanggal=getTanggal(rujukan.path("occurrenceDateTime").asText());
        }
        if((tanggal.compareTo(awal)>=0)&&(tanggal.compareTo(akhir)<=0)){
            tabMode.addRow(new Object[]{
                tanggal,getNama(rujukan.path("subject")),getNama(rujukan.path("requester")),jenis,"","","Belum Teregistrasi",getNomorRujukan(rujukan),"",rujukan.path("code").path("text").asText(),
                getID(rujukan.path("subject")),rujukan.path("id").asText(),"",getID(rujukan.path("basedOn").path(0)),getID(rujukan.path("encounter")),getID(rujukan.path("requester"))
            });
        }
    }

    //Satu Sehat membagi data per 100 baris, alamat halaman berikutnya ada di link next
    private JsonNode getHalamanBerikutnya() {
        for(JsonNode list:root.path("link")){
            if(list.path("relation").asText().equals("next")){
                return api.get(list.path("url").asText().replaceAll("^.*/(Task|ServiceRequest)\\?","/$1?"));
            }
        }
        return null;
    }

    private boolean pasienSama(String norawat,String idpasien) {
        String ktp=Sequel.cariIsi("select ifnull(pasien.no_ktp,'') from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where reg_periksa.no_rawat=?",norawat);
        return (!ktp.equals(""))&&(!idpasien.equals(""))&&api.tampilIDPasien(ktp).equals(idpasien);
    }

    //ID rujukan yang terhubung dikirim sebagai basedOn pada Encounter pasien
    private boolean simpan(int baris,String norawat) {
        return Sequel.menyimpantf("satu_sehat_rujukan_masuk","?,?,?,?,?,?,?,now(),?",8,new String[]{
            norawat,tbObat.getValueAt(baris,11).toString(),tbObat.getValueAt(baris,7).toString(),tbObat.getValueAt(baris,12).toString(),tbObat.getValueAt(baris,13).toString(),
            tbObat.getValueAt(baris,15).toString(),BridgingLogAPI.teks(tbObat.getValueAt(baris,2).toString(),150),akses.getkode()
        },"no_rawat=?","id_servicerequest=?,no_rujukan_satusehat=?,id_task=?,id_careplan=?,id_faskes_perujuk=?,nm_faskes_perujuk=?,tanggal=now(),nip=?",8,new String[]{
            tbObat.getValueAt(baris,11).toString(),tbObat.getValueAt(baris,7).toString(),tbObat.getValueAt(baris,12).toString(),tbObat.getValueAt(baris,13).toString(),
            tbObat.getValueAt(baris,15).toString(),BridgingLogAPI.teks(tbObat.getValueAt(baris,2).toString(),150),akses.getkode(),norawat
        });
    }

    private void jawab(boolean terima) {
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan...!!!!");
            TabRawat.setSelectedIndex(0);
        }else if(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Rujukan rawat jalan dan rujuk balik tidak perlu dijawab, silahkan langsung klik Regist..!!");
        }else if(!tbObat.getValueAt(tbObat.getSelectedRow(),4).toString().equals("Menunggu")){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini sudah "+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+"..!!");
        }else{
            int baris=tbObat.getSelectedRow();
            aktif=false;
            String catatan=JOptionPane.showInputDialog(rootPane,"Rujukan pasien "+tbObat.getValueAt(baris,1).toString()+" dari "+tbObat.getValueAt(baris,2).toString()+" akan "+(terima==true?"DITERIMA.\nCatatan untuk faskes perujuk (boleh kosong) :":"DITOLAK.\nAlasan penolakan :"));
            aktif=true;
            if(catatan!=null){
                if((terima==false)&&catatan.trim().equals("")){
                    JOptionPane.showMessageDialog(null,"Maaf, alasan penolakan harus diisi..!!");
                }else{
                    runBackground(() ->kirimJawaban(baris,terima,BridgingLogAPI.teks(catatan.trim(),250)));
                }
            }
        }
    }

    private void kirimJawaban(int baris,boolean terima,String catatan) {
        String alamattask="/Task/"+tbObat.getValueAt(baris,12).toString(),output="",note="",keterangan="";
        //status dibaca ulang karena bisa sudah dibatalkan faskes perujuk atau lewat 15 menit
        root=api.get(alamattask);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Rujukan gagal dibaca. "+api.getPesan()+"..!!");
            return;
        }
        if(!getJawaban(root).equals("Menunggu")){
            tbObat.setValueAt(getJawaban(root),baris,4);
            tbObat.setValueAt("",baris,5);
            JOptionPane.showMessageDialog(null,"Maaf, status rujukan ini "+getJawaban(root)+". Batas waktu jawaban 15 menit..!!");
            return;
        }

        //isi yang sudah ada di Satu Sehat ikut dikirim lagi supaya tidak hilang
        for(JsonNode list:root.path("output")){
            output=output+list.toString()+",";
        }
        for(JsonNode list:root.path("note")){
            note=note+list.toString()+",";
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
                        output +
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
        if(api.patch(alamattask,json)==null){
            JOptionPane.showMessageDialog(null,"Jawaban gagal dikirim. "+api.getPesan()+"..!!");
            return;
        }
        if(!catatan.equals("")){
            json="[" +
                    "{" +
                        "\"op\": \"add\"," +
                        "\"path\": \"/note\"," +
                        "\"value\": [" +
                            note +
                            "{" +
                                "\"authorReference\": {" +
                                    "\"reference\": \"Organization/"+idorganisasi+"\"" +
                                "}," +
                                "\"text\": \""+Valid.teksJson(catatan)+"\"" +
                            "}" +
                        "]" +
                    "}" +
                 "]";
            if(api.patch(alamattask,json)==null){
                keterangan="\nCatatan tidak diterima Satu Sehat, silahkan sampaikan langsung ke faskes perujuk";
            }
        }
        tbObat.setValueAt((terima==true?"Diterima":"Ditolak"),baris,4);
        tbObat.setValueAt("",baris,5);
        JOptionPane.showMessageDialog(null,"Jawaban berhasil dikirim, rujukan "+(terima==true?"Diterima. Setelah pasien datang silahkan klik Regist untuk mendaftarkan":"Ditolak")+"..!!"+keterangan);
    }

    private void tampilDetail(int baris) {
        String diagnosa="";
        StringBuilder detail = new StringBuilder();
        cariRujukan(baris);
        detail.append(getBaris("Tanggal",tbObat.getValueAt(baris,0).toString()));
        detail.append(getBaris("Pasien",tbObat.getValueAt(baris,1).toString()+" ("+tbObat.getValueAt(baris,10).toString()+")"));
        detail.append(getBaris("Faskes Perujuk",tbObat.getValueAt(baris,2).toString()));
        detail.append(getBaris("Jawaban",tbObat.getValueAt(baris,4).toString()));
        detail.append(getBaris("No.Rujukan Nasional",tbObat.getValueAt(baris,7).toString()));

        if(!tbObat.getValueAt(baris,13).toString().equals("")){
            root=api.get("/CarePlan/"+tbObat.getValueAt(baris,13).toString());
            if(root!=null){
                detail.append(getBaris("Rencana Rujukan",root.path("title").asText()+". "+root.path("description").asText()));
                detail.append(getBaris("Dokter Perujuk",root.path("author").path("display").asText()));
                for(JsonNode list:root.path("activity")){
                    detail.append(getBaris("Layanan",list.path("detail").path("code").path("coding").path(0).path("display").asText()));
                }
            }
        }

        if(!tbObat.getValueAt(baris,12).toString().equals("")){
            root=api.get("/Task/"+tbObat.getValueAt(baris,12).toString());
            if(root!=null){
                diagnosa=root.path("reasonReference").path("reference").asText();
                detail.append(getBaris("Terakhir Diperbarui",getTanggal(root.path("meta").path("lastUpdated").asText())));
                for(JsonNode list:root.path("note")){
                    detail.append(getBaris("Catatan",list.path("text").asText()));
                }
            }
        }

        if(!tbObat.getValueAt(baris,11).toString().equals("")){
            root=api.get("/ServiceRequest/"+tbObat.getValueAt(baris,11).toString());
            if(root!=null){
                if(diagnosa.equals("")){
                    diagnosa=root.path("reasonReference").path(0).path("reference").asText();
                }
                for(JsonNode list:root.path("locationCode")){
                    detail.append(getBaris("Transportasi/Lokasi",list.path("coding").path(0).path("display").asText()+" "+list.path("text").asText()));
                }
                detail.append(getBaris("Instruksi Pasien",root.path("patientInstruction").asText()));
            }
        }

        if(diagnosa.startsWith("Condition/")){
            root=api.get("/"+diagnosa);
            if(root!=null){
                detail.append(getBaris("Diagnosa",root.path("code").path("coding").path(0).path("code").asText()+" "+root.path("code").path("coding").path(0).path("display").asText()));
            }
        }
        DetailHTML.setText("<html><table width='100%' border='0' cellpadding='2px' cellspacing='0'>"+detail.toString()+"</table></html>");
        DetailHTML.setCaretPosition(0);
        detail=null;
    }

    private String getBaris(String judul,String isi) {
        return "<tr class='isi2'>"+
                    "<td valign='top' width='20%'>"+judul+"</td>"+
                    "<td valign='top' width='1%'>:</td>"+
                    "<td valign='top' width='79%'>"+isi.replaceAll("&","&amp;").replaceAll("<","&lt;")+"</td>"+
               "</tr>";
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
        cariRujukan(baris);
        if(pasienSama(norawat,tbObat.getValueAt(baris,10).toString())==false){
            JOptionPane.showMessageDialog(null,"Maaf, No.Rawat tidak ditemukan, No.KTP pasien kosong atau pasiennya berbeda dengan yang dirujuk..!!");
        }else if(tbObat.getValueAt(baris,11).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, faskes perujuk belum mengirim rujukan finalnya ke Satu Sehat. Silahkan ulangi setelah rujukan terkirim..!!");
        }else if(simpan(baris,norawat)==true){
            tbObat.setValueAt("Sudah Teregistrasi",baris,6);
            tbObat.setValueAt(norawat,baris,8);
            JOptionPane.showMessageDialog(null,"Rujukan berhasil dihubungkan dengan No.Rawat "+norawat+". Silahkan kirim atau update Encounter pasien tersebut..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, rujukan gagal dihubungkan..!!");
        }
    }

    private void registrasi(int baris) {
        String nik="",nama="",kontak="",alamat="",lahir="",jk="L",norujuk="",faskes="",norm="",nokartu="",pilihan="";
        //identitas pasien dari Satu Sehat, NIK bisa disamarkan oleh Satu Sehat
        root=api.get("/Patient/"+tbObat.getValueAt(baris,10).toString());
        if(root!=null){
            for(JsonNode list:root.path("identifier")){
                if(list.path("system").asText().endsWith("/nik")&&list.path("value").asText().matches("[0-9]{16}")){
                    nik=list.path("value").asText();
                }
            }
            for(JsonNode list:root.path("telecom")){
                if(list.path("system").asText().equals("phone")){
                    kontak=list.path("value").asText();
                }
            }
            nama=root.path("name").path(0).path("text").asText().toUpperCase();
            alamat=root.path("address").path(0).path("line").path(0).asText();
            lahir=root.path("birthDate").asText();
            if(root.path("gender").asText().equals("female")){
                jk="P";
            }
        }
        if(nik.equals("")){
            nik=JOptionPane.showInputDialog(rootPane,"Satu Sehat tidak menampilkan NIK pasien "+tbObat.getValueAt(baris,1).toString()+".\nMasukkan NIK dari KTP/surat rujukan pasien :");
            if(nik==null){
                return;
            }
            nik=nik.trim();
            if(!api.tampilIDPasien(nik).equals(tbObat.getValueAt(baris,10).toString())){
                JOptionPane.showMessageDialog(null,"Maaf, NIK tersebut tidak ditemukan di Satu Sehat atau bukan pasien yang dirujuk..!!");
                return;
            }
        }

        //nomor nasional belum tentu sudah terbit, sementara memakai ID Task atau ID Service Request
        norujuk=tbObat.getValueAt(baris,7).toString();
        if(norujuk.equals("")){
            norujuk=tbObat.getValueAt(baris,12).toString();
        }
        if(norujuk.equals("")){
            norujuk=tbObat.getValueAt(baris,11).toString();
        }
        faskes=BridgingLogAPI.teks(tbObat.getValueAt(baris,2).toString().replaceAll("'",""),60);
        norm=Sequel.cariIsi("select pasien.no_rkm_medis from pasien where pasien.no_ktp=?",nik);
        nokartu=Sequel.cariIsi("select pasien.no_peserta from pasien where pasien.no_peserta is not null and pasien.no_ktp=?",nik);
        pilihan=(String)JOptionPane.showInputDialog(null,"Pasien "+(norm.equals("")?"Baru":"Lama, No.RM "+norm)+". Silahkan pilih cara registrasi..!!","Pilihan Registrasi",JOptionPane.QUESTION_MESSAGE,null,new Object[]{
            "Via Registrasi","Via IGD","Via Cek No.Kartu VClaim","Via Cek NIK VClaim","Via Cek Rujukan Kartu PCare di VClaim","Via Cek Rujukan Kartu RS di VClaim"
        },(tbObat.getValueAt(baris,12).toString().equals("")?"Via Registrasi":"Via IGD"));
        if(pilihan==null){
            return;
        }
        if(pilihan.contains("Kartu")&&(nokartu.equals("")||nokartu.equals("-"))){
            nokartu=JOptionPane.showInputDialog(rootPane,"Masukkan No.Kartu JKN pasien :");
            if((nokartu==null)||nokartu.trim().equals("")){
                return;
            }
        }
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
                kartu.SetNoKartu(nokartu.trim());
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
                pcare.SetNoKartu(nokartu.trim());
                pcare.SetNoRujuk(norujuk);
                tampilForm(pcare);
                break;
            case "Via Cek Rujukan Kartu RS di VClaim":
                BPJSCekRujukanKartuRS rujukrs=new BPJSCekRujukanKartuRS(null,false);
                rujukrs.isCek();
                rujukrs.SetNoKartu(nokartu.trim());
                rujukrs.SetNoRujuk(norujuk);
                tampilForm(rujukrs);
                break;
        }
    }

    //status registrasi diperbarui begitu form pendaftaran ditutup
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

    //data diperbarui otomatis tiap menit
    private void jam() {
        hari=new SimpleDateFormat("dd-MM-yyyy").format(new Date());
        timerJam = new Timer(60000,(ActionEvent e) -> {
            if((aktif==true)&&(ceksukses==false)){
                //form yang dibiarkan terbuka sampai ganti hari ikut menampilkan rujukan hari berikutnya
                if(!hari.equals(new SimpleDateFormat("dd-MM-yyyy").format(new Date()))){
                    if(DTPCari2.getSelectedItem().toString().equals(hari)){
                        DTPCari2.setDate(new Date());
                    }
                    hari=new SimpleDateFormat("dd-MM-yyyy").format(new Date());
                }
                otomatis=true;
                api.setCatat(false);
                runBackground(() ->{
                    try {
                        tampil();
                    } finally {
                        otomatis=false;
                        api.setCatat(true);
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
        //rujukan IGD dan rawat inap yang lewat 15 menit sudah tidak bisa dijawab
        if(Sequel.cariInteger("select timestampdiff(minute,?,now())",getTanggal(task.path("authoredOn").asText()))>=15){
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

    //nama pasien dan faskes tidak selalu ikut terkirim, yang sudah pernah diambil disimpan supaya tidak diminta berulang
    private String getNama(JsonNode referensi) {
        String id=referensi.path("reference").asText(),nama=referensi.path("display").asText();
        if(nama.equals("")&&(daftarnama.get(id)!=null)){
            nama=daftarnama.get(id);
        }
        if(nama.equals("")&&(!id.equals(""))){
            nama=getID(referensi);
            JsonNode identitas=api.get("/"+id);
            if(identitas!=null){
                nama=identitas.path("name").asText()+identitas.path("name").path(0).path("text").asText();
            }
            daftarnama.put(id,nama);
        }
        return nama;
    }

    private String getID(JsonNode referensi) {
        return referensi.path("reference").asText().replaceAll("^.*/","");
    }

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
