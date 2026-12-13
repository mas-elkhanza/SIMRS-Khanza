package pcraicra;

import fungsi.WarnaTable;
import fungsi.koneksiDB;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

/**
 *
 * @author perpustakaan
 */
public final class PCRAICRAAnalisisTemuanKonstruksi extends javax.swing.JDialog {
    private final DefaultTableModel tabModeItemMonitoring,tabModeRincianMonitoring,tabModeItemEvaluasi,tabModeRincianEvaluasi,tabModePerKelas,tabModePerTahap;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private int i=0,totalproyek=0,totalmonitoring=0,totalsesuai=0,totalperluperbaikan=0,totaltidakaman=0,totalhentikansementara=0,totalitemtidaksesuai=0,totallayak=0,totallayakdengancatatan=0,totalbelumlayak=0;
    private int j=0,jumlahitem=0,jumlahkelas=0,jumlahtahap=0,jumlahnomorproyek=0,barisditampilkan=0;
    private String[] kodeitem,namaitem,kodekelas,namakelas,tahappekerjaan,nomorproyek;
    private int[] jumlahsesuai,jumlahtidaksesuai,jumlahtidakberlaku,jumlahproyektidaksesuai;
    private int[] jumlahproyekdimonitor,jumlahmonitoring,jumlahkesimpulansesuai,jumlahkesimpulanperluperbaikan,jumlahkesimpulantidakaman,jumlahhentikansementara,jumlahitemtidaksesuai,jumlahlayakdigunakan,jumlahlayakdengancatatan,jumlahbelumlayak;
    private boolean[][] proyeksudahdihitung;
    private String kodeitemdicari="",nomorproyekdicari="";
    private String[] nomorproyekriwayat,nomorriwayat,tanggalriwayat,hasilriwayat;
    private int k=0,jumlahriwayat=0;
    private String statustindaklanjut="",monitoringulang="";
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form PCRAICRAAnalisisTemuanKonstruksi
     * @param parent
     * @param modal */
    public PCRAICRAAnalisisTemuanKonstruksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeItemMonitoring=new DefaultTableModel(null,new Object[]{
                "Kode","Nama Item Monitoring","Dinilai","Sesuai","Tidak Sesuai","Tidak Berlaku","% Tidak Sesuai","Jml.Proyek"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbItemMonitoring.setModel(tabModeItemMonitoring);
        tbItemMonitoring.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItemMonitoring.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbItemMonitoring.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(50);
            }else if(i==1){
                column.setPreferredWidth(360);
            }else if(i==2){
                column.setPreferredWidth(41);
            }else if(i==3){
                column.setPreferredWidth(41);
            }else if(i==4){
                column.setPreferredWidth(71);
            }else if(i==5){
                column.setPreferredWidth(76);
            }else if(i==6){
                column.setPreferredWidth(86);
            }else if(i==7){
                column.setPreferredWidth(65);
            }
        }
        tbItemMonitoring.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRincianMonitoring=new DefaultTableModel(null,new Object[]{
                "No.Monitoring","Tanggal","No.PCRA","Nama Proyek","Keterangan","Tindakan Koreksi","PIC","Status TL","Dicek Ulang"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianMonitoring.setModel(tabModeRincianMonitoring);
        tbRincianMonitoring.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianMonitoring.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = tbRincianMonitoring.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(115);
            }else if(i==2){
                column.setPreferredWidth(105);
            }else if(i==3){
                column.setPreferredWidth(220);
            }else if(i==4){
                column.setPreferredWidth(200);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(120);
            }else if(i==7){
                column.setPreferredWidth(110);
            }else if(i==8){
                column.setPreferredWidth(230);
            }
        }
        tbRincianMonitoring.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeItemEvaluasi=new DefaultTableModel(null,new Object[]{
                "Kode","Nama Item Evaluasi","Dinilai","Sesuai","Tidak Sesuai","Tidak Berlaku","% Tidak Sesuai","Jml.Proyek"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbItemEvaluasi.setModel(tabModeItemEvaluasi);
        tbItemEvaluasi.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItemEvaluasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbItemEvaluasi.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(50);
            }else if(i==1){
                column.setPreferredWidth(360);
            }else if(i==2){
                column.setPreferredWidth(41);
            }else if(i==3){
                column.setPreferredWidth(41);
            }else if(i==4){
                column.setPreferredWidth(71);
            }else if(i==5){
                column.setPreferredWidth(76);
            }else if(i==6){
                column.setPreferredWidth(86);
            }else if(i==7){
                column.setPreferredWidth(65);
            }
        }
        tbItemEvaluasi.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRincianEvaluasi=new DefaultTableModel(null,new Object[]{
                "No.Evaluasi","Tanggal","No.PCRA","Nama Proyek","Keterangan","Tindakan Koreksi","PIC"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianEvaluasi.setModel(tabModeRincianEvaluasi);
        tbRincianEvaluasi.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianEvaluasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 7; i++) {
            TableColumn column = tbRincianEvaluasi.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(115);
            }else if(i==2){
                column.setPreferredWidth(105);
            }else if(i==3){
                column.setPreferredWidth(220);
            }else if(i==4){
                column.setPreferredWidth(200);
            }else if(i==5){
                column.setPreferredWidth(200);
            }else if(i==6){
                column.setPreferredWidth(120);
            }
        }
        tbRincianEvaluasi.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePerKelas=new DefaultTableModel(null,new Object[]{
                "Kelas Risiko","Jml.Proyek","Jml.Monitoring","Mon.Sesuai","Mon.Perlu Perbaikan","Mon.Tidak Aman","Hentikan Sementara","Item Tidak Sesuai","Eval.Layak Digunakan","Layak Dengan Catatan","Belum Layak Digunakan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPerKelas.setModel(tabModePerKelas);
        tbPerKelas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPerKelas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbPerKelas.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(61);
            }else if(i==2){
                column.setPreferredWidth(81);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(107);
            }else if(i==5){
                column.setPreferredWidth(89);
            }else if(i==6){
                column.setPreferredWidth(106);
            }else if(i==7){
                column.setPreferredWidth(95);
            }else if(i==8){
                column.setPreferredWidth(113);
            }else if(i==9){
                column.setPreferredWidth(117);
            }else if(i==10){
                column.setPreferredWidth(123);
            }
        }
        tbPerKelas.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePerTahap=new DefaultTableModel(null,new Object[]{
                "Tahap Pekerjaan","Jml.Proyek","Jml.Monitoring","Mon.Sesuai","Mon.Perlu Perbaikan","Mon.Tidak Aman","Hentikan Sementara","Item Tidak Sesuai"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPerTahap.setModel(tabModePerTahap);
        tbPerTahap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPerTahap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbPerTahap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(180);
            }else if(i==1){
                column.setPreferredWidth(60);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(63);
            }else if(i==4){
                column.setPreferredWidth(107);
            }else if(i==5){
                column.setPreferredWidth(89);
            }else if(i==6){
                column.setPreferredWidth(107);
            }else if(i==7){
                column.setPreferredWidth(96);
            }
        }
        tbPerTahap.setDefaultRenderer(Object.class, new WarnaTable());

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
        Scroll = new widget.ScrollPane();
        tbItemMonitoring = new widget.Table();
        Scroll2 = new widget.ScrollPane();
        tbRincianMonitoring = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        Scroll3 = new widget.ScrollPane();
        tbItemEvaluasi = new widget.Table();
        Scroll4 = new widget.ScrollPane();
        tbRincianEvaluasi = new widget.Table();
        Scroll5 = new widget.ScrollPane();
        tbPerKelas = new widget.Table();
        Scroll6 = new widget.ScrollPane();
        tbPerTahap = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnPrint = new widget.Button();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Analisis Temuan PCRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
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

        tbItemMonitoring.setName("tbItemMonitoring"); // NOI18N
        tbItemMonitoring.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbItemMonitoringMouseClicked(evt);
            }
        });
        tbItemMonitoring.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbItemMonitoringKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbItemMonitoring);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        Scroll2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Rincian Item Tidak Sesuai ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setPreferredSize(new java.awt.Dimension(480, 44));

        tbRincianMonitoring.setName("tbRincianMonitoring"); // NOI18N
        Scroll2.setViewportView(tbRincianMonitoring);

        internalFrame2.add(Scroll2, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Item Monitoring", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);

        tbItemEvaluasi.setName("tbItemEvaluasi"); // NOI18N
        tbItemEvaluasi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbItemEvaluasiMouseClicked(evt);
            }
        });
        tbItemEvaluasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbItemEvaluasiKeyPressed(evt);
            }
        });
        Scroll3.setViewportView(tbItemEvaluasi);

        internalFrame3.add(Scroll3, java.awt.BorderLayout.CENTER);

        Scroll4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Rincian Item Tidak Sesuai ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setPreferredSize(new java.awt.Dimension(480, 44));

        tbRincianEvaluasi.setName("tbRincianEvaluasi"); // NOI18N
        Scroll4.setViewportView(tbRincianEvaluasi);

        internalFrame3.add(Scroll4, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Item Evaluasi Akhir", internalFrame3);

        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);

        tbPerKelas.setName("tbPerKelas"); // NOI18N
        Scroll5.setViewportView(tbPerKelas);

        TabRawat.addTab("Per Kelas Risiko", Scroll5);

        Scroll6.setName("Scroll6"); // NOI18N
        Scroll6.setOpaque(true);

        tbPerTahap.setName("tbPerTahap"); // NOI18N
        Scroll6.setViewportView(tbPerTahap);

        TabRawat.addTab("Per Tahap Pekerjaan", Scroll6);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(53, 23));
        panelGlass5.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass5.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(25, 23));
        panelGlass5.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass5.add(Tgl2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass5.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(170, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass5.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('2');
        BtnCari.setToolTipText("Alt+2");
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
        panelGlass5.add(BtnCari);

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
        panelGlass5.add(BtnAll);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(LCount);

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
        panelGlass5.add(BtnPrint);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(28, 23));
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
        panelGlass5.add(BtnKeluar);

        internalFrame1.add(panelGlass5, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(ceksukses==false){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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

                if(TabRawat.getSelectedIndex()==0){
                    if(tabModeItemMonitoring.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>ITEM MONITORING<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Kode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='330px'><b>Nama Item Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tidak Berlaku</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>% Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeItemMonitoring.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='845px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA1.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>ITEM MONITORING<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Kode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='330px'><b>Nama Item Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tidak Berlaku</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>% Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeItemMonitoring.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='845px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA1.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>ITEM MONITORING<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Kode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='330px'><b>Nama Item Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tidak Berlaku</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>% Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeItemMonitoring.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemMonitoring.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='845px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA1.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Kode\";\"Nama Item Monitoring\";\"Dinilai\";\"Sesuai\";\"Tidak Sesuai\";\"Tidak Berlaku\";\"% Tidak Sesuai\";\"Jml.Proyek\"\n");
                                for (i = 0; i < tabModeItemMonitoring.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,7),"")).append("\"\n");
                                }
                                f = new File("AnalisisTemuanPCRA1.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==1){
                    if(tabModeItemEvaluasi.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>ITEM EVALUASI AKHIR<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Kode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='330px'><b>Nama Item Evaluasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tidak Berlaku</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>% Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeItemEvaluasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='845px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA2.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>ITEM EVALUASI AKHIR<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Kode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='330px'><b>Nama Item Evaluasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tidak Berlaku</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>% Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeItemEvaluasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='845px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA2.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>ITEM EVALUASI AKHIR<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Kode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='330px'><b>Nama Item Evaluasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='85px'><b>Tidak Berlaku</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>% Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeItemEvaluasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbItemEvaluasi.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='845px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA2.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Kode\";\"Nama Item Evaluasi\";\"Dinilai\";\"Sesuai\";\"Tidak Sesuai\";\"Tidak Berlaku\";\"% Tidak Sesuai\";\"Jml.Proyek\"\n");
                                for (i = 0; i < tabModeItemEvaluasi.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,7),"")).append("\"\n");
                                }
                                f = new File("AnalisisTemuanPCRA2.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==2){
                    if(tabModePerKelas.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='11' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>PER KELAS RISIKO<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kelas Risiko</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Mon.Tidak Aman</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Hentikan Sementara</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Eval.Layak Digunakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Layak Dengan Catatan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='145px'><b>Belum Layak Digunakan</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePerKelas.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,10),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1270px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA3.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='11' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>PER KELAS RISIKO<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kelas Risiko</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Mon.Tidak Aman</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Hentikan Sementara</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Eval.Layak Digunakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Layak Dengan Catatan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='145px'><b>Belum Layak Digunakan</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePerKelas.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,10),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1270px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA3.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='11' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>PER KELAS RISIKO<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kelas Risiko</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Mon.Tidak Aman</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Hentikan Sementara</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Eval.Layak Digunakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Layak Dengan Catatan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='145px'><b>Belum Layak Digunakan</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePerKelas.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerKelas.getValueAt(i,10),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1270px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA3.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Kelas Risiko\";\"Jml.Proyek\";\"Jml.Monitoring\";\"Mon.Sesuai\";\"Mon.Perlu Perbaikan\";\"Mon.Tidak Aman\";\"Hentikan Sementara\";\"Item Tidak Sesuai\";\"Eval.Layak Digunakan\";\"Layak Dengan Catatan\";\"Belum Layak Digunakan\"\n");
                                for (i = 0; i < tabModePerKelas.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbPerKelas.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,10),"")).append("\"\n");
                                }
                                f = new File("AnalisisTemuanPCRA3.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==3){
                    if(tabModePerTahap.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>PER TAHAP PEKERJAAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='180px'><b>Tahap Pekerjaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Mon.Tidak Aman</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Hentikan Sementara</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePerTahap.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='895px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA4.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>PER TAHAP PEKERJAAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='180px'><b>Tahap Pekerjaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Mon.Tidak Aman</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Hentikan Sementara</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePerTahap.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='895px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA4.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='8' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN PCRA<br>PER TAHAP PEKERJAAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='180px'><b>Tahap Pekerjaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.Proyek</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Mon.Tidak Aman</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Hentikan Sementara</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModePerTahap.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top'>").append(Objects.toString(tbPerTahap.getValueAt(i,7),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='895px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanPCRA4.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Tahap Pekerjaan\";\"Jml.Proyek\";\"Jml.Monitoring\";\"Mon.Sesuai\";\"Mon.Perlu Perbaikan\";\"Mon.Tidak Aman\";\"Hentikan Sementara\";\"Item Tidak Sesuai\"\n");
                                for (i = 0; i < tabModePerTahap.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbPerTahap.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbPerTahap.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbPerTahap.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbPerTahap.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbPerTahap.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbPerTahap.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbPerTahap.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbPerTahap.getValueAt(i,7),"")).append("\"\n");
                                }
                                f = new File("AnalisisTemuanPCRA4.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }
            }catch(Exception e){
                System.out.println("Notif : "+e);
            }
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,Tgl1);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampilSesuaiTab();
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnAll);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            Tgl2.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampilSesuaiTab();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void tbItemMonitoringMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbItemMonitoringMouseClicked
        if(tabModeItemMonitoring.getRowCount()!=0){
            if(tbItemMonitoring.getSelectedRow()!= -1){
                tampilRincianMonitoring();
            }
        }
    }//GEN-LAST:event_tbItemMonitoringMouseClicked

    private void tbItemMonitoringKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbItemMonitoringKeyPressed
        if(tabModeItemMonitoring.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbItemMonitoring.getSelectedRow()!= -1){
                    tampilRincianMonitoring();
                }
            }
        }
    }//GEN-LAST:event_tbItemMonitoringKeyPressed

    private void tbItemEvaluasiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbItemEvaluasiMouseClicked
        if(tabModeItemEvaluasi.getRowCount()!=0){
            if(tbItemEvaluasi.getSelectedRow()!= -1){
                tampilRincianEvaluasi();
            }
        }
    }//GEN-LAST:event_tbItemEvaluasiMouseClicked

    private void tbItemEvaluasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbItemEvaluasiKeyPressed
        if(tabModeItemEvaluasi.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbItemEvaluasi.getSelectedRow()!= -1){
                    tampilRincianEvaluasi();
                }
            }
        }
    }//GEN-LAST:event_tbItemEvaluasiKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        tampilSesuaiTab();
    }//GEN-LAST:event_TabRawatMouseClicked

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampilSesuaiTab();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampilSesuaiTab();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampilSesuaiTab();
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
            PCRAICRAAnalisisTemuanKonstruksi dialog = new PCRAICRAAnalisisTemuanKonstruksi(new javax.swing.JFrame(), true);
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
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane Scroll5;
    private widget.ScrollPane Scroll6;
    private widget.TextBox TCari;
    private widget.TabPane TabRawat;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.Table tbItemEvaluasi;
    private widget.Table tbItemMonitoring;
    private widget.Table tbPerKelas;
    private widget.Table tbPerTahap;
    private widget.Table tbRincianEvaluasi;
    private widget.Table tbRincianMonitoring;
    // End of variables declaration//GEN-END:variables

    private void tampilItemMonitoring(){
        Valid.tabelKosong(tabModeItemMonitoring);
        Valid.tabelKosong(tabModeRincianMonitoring);
        try{
            jumlahitem=0;
            ps=koneksi.prepareStatement(
                "select pcra_icra_item_monitoring_konstruksi.kode_item,pcra_icra_item_monitoring_konstruksi.nama_item from pcra_icra_item_monitoring_konstruksi "+
                (TCari.getText().trim().equals("")?"":"where pcra_icra_item_monitoring_konstruksi.kode_item like ? or pcra_icra_item_monitoring_konstruksi.nama_item like ? ")+
                "order by pcra_icra_item_monitoring_konstruksi.kode_item"
            );
            try {
                if(!TCari.getText().trim().equals("")){
                    ps.setString(1,"%"+TCari.getText().trim()+"%");
                    ps.setString(2,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                if(rs.last()){
                    jumlahitem=rs.getRow();
                    kodeitem=new String[jumlahitem];
                    namaitem=new String[jumlahitem];
                    jumlahsesuai=new int[jumlahitem];
                    jumlahtidaksesuai=new int[jumlahitem];
                    jumlahtidakberlaku=new int[jumlahitem];
                    jumlahproyektidaksesuai=new int[jumlahitem];
                    rs.first();
                    i=0;
                    do{
                        kodeitem[i]=rs.getString("kode_item");
                        namaitem[i]=rs.getString("nama_item");
                        i++;
                    }while(rs.next());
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
            if(jumlahitem>0){
                jumlahnomorproyek=0;
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra from pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra in (select pcra_icra_monitoring_konstruksi.no_pcra from pcra_icra_monitoring_konstruksi where pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?)"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    if(rs.last()){
                        jumlahnomorproyek=rs.getRow();
                        nomorproyek=new String[jumlahnomorproyek];
                        rs.first();
                        j=0;
                        do{
                            nomorproyek[j]=rs.getString("no_pcra");
                            j++;
                        }while(rs.next());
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
                proyeksudahdihitung=new boolean[jumlahitem][jumlahnomorproyek];
                ps=koneksi.prepareStatement(
                    "select pcra_icra_monitoring_konstruksi_item.kode_item from pcra_icra_monitoring_konstruksi_item "+
                    "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                    "where pcra_icra_monitoring_konstruksi_item.hasil='Sesuai' and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodeitemdicari=rs.getString("kode_item");
                        for(i=0;i<jumlahitem;i++){
                            if(kodeitem[i].equals(kodeitemdicari)){
                                jumlahsesuai[i]++;
                                break;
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_monitoring_konstruksi_item.kode_item,pcra_icra_monitoring_konstruksi.no_pcra from pcra_icra_monitoring_konstruksi_item "+
                    "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                    "where pcra_icra_monitoring_konstruksi_item.hasil='Tidak Sesuai' and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodeitemdicari=rs.getString("kode_item");
                        for(i=0;i<jumlahitem;i++){
                            if(kodeitem[i].equals(kodeitemdicari)){
                                jumlahtidaksesuai[i]++;
                                nomorproyekdicari=rs.getString("no_pcra");
                                for(j=0;j<jumlahnomorproyek;j++){
                                    if(nomorproyek[j].equals(nomorproyekdicari)){
                                        if(proyeksudahdihitung[i][j]==false){
                                            proyeksudahdihitung[i][j]=true;
                                            jumlahproyektidaksesuai[i]++;
                                        }
                                        break;
                                    }
                                }
                                break;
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_monitoring_konstruksi_item.kode_item from pcra_icra_monitoring_konstruksi_item "+
                    "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                    "where pcra_icra_monitoring_konstruksi_item.hasil='Tidak Berlaku' and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodeitemdicari=rs.getString("kode_item");
                        for(i=0;i<jumlahitem;i++){
                            if(kodeitem[i].equals(kodeitemdicari)){
                                jumlahtidakberlaku[i]++;
                                break;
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
                for(i=0;i<jumlahitem;i++){
                    if((jumlahsesuai[i]+jumlahtidaksesuai[i]+jumlahtidakberlaku[i])>0){
                        for(j=0;j<tabModeItemMonitoring.getRowCount();j++){
                            if(Integer.parseInt(tabModeItemMonitoring.getValueAt(j,4).toString())<jumlahtidaksesuai[i]){
                                break;
                            }
                        }
                        tabModeItemMonitoring.insertRow(j,new Object[]{
                            kodeitem[i],namaitem[i],(jumlahsesuai[i]+jumlahtidaksesuai[i])+"",jumlahsesuai[i]+"",jumlahtidaksesuai[i]+"",jumlahtidakberlaku[i]+"",
                            ((jumlahsesuai[i]+jumlahtidaksesuai[i])==0?"0.0":(Math.round(jumlahtidaksesuai[i]*1000.0/(jumlahsesuai[i]+jumlahtidaksesuai[i]))/10.0)+""),jumlahproyektidaksesuai[i]+""
                        });
                    }
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        kodeitem=null;
        namaitem=null;
        jumlahsesuai=null;
        jumlahtidaksesuai=null;
        jumlahtidakberlaku=null;
        jumlahproyektidaksesuai=null;
        nomorproyek=null;
        proyeksudahdihitung=null;
        LCount.setText(""+tabModeItemMonitoring.getRowCount());
    }

    private void tampilRincianMonitoring(){
        Valid.tabelKosong(tabModeRincianMonitoring);
        jumlahriwayat=0;
        try{
            ps2=koneksi.prepareStatement(
                "select pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi.no_monitoring,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi_item.hasil "+
                "from pcra_icra_monitoring_konstruksi_item "+
                "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                "where pcra_icra_monitoring_konstruksi_item.kode_item=? and pcra_icra_monitoring_konstruksi_item.hasil<>'Tidak Berlaku' and pcra_icra_monitoring_konstruksi.tanggal_monitoring>=? "+
                "and pcra_icra_monitoring_konstruksi.no_pcra in "+
                "(select pcra_icra_monitoring_konstruksi.no_pcra from pcra_icra_monitoring_konstruksi_item inner join pcra_icra_monitoring_konstruksi "+
                "on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                "where pcra_icra_monitoring_konstruksi_item.kode_item=? and pcra_icra_monitoring_konstruksi_item.hasil='Tidak Sesuai' and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?) "+
                "order by pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi.no_monitoring"
            );
            try {
                ps2.setString(1,tbItemMonitoring.getValueAt(tbItemMonitoring.getSelectedRow(),0).toString());
                ps2.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                ps2.setString(3,tbItemMonitoring.getValueAt(tbItemMonitoring.getSelectedRow(),0).toString());
                ps2.setString(4,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                ps2.setString(5,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                rs2=ps2.executeQuery();
                if(rs2.last()){
                    jumlahriwayat=rs2.getRow();
                    nomorproyekriwayat=new String[jumlahriwayat];
                    nomorriwayat=new String[jumlahriwayat];
                    tanggalriwayat=new String[jumlahriwayat];
                    hasilriwayat=new String[jumlahriwayat];
                    rs2.first();
                    k=0;
                    do{
                        nomorproyekriwayat[k]=rs2.getString("no_pcra");
                        nomorriwayat[k]=rs2.getString("no_monitoring");
                        tanggalriwayat[k]=rs2.getString("tanggal_monitoring");
                        hasilriwayat[k]=rs2.getString("hasil");
                        k++;
                    }while(rs2.next());
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs2!=null){
                    rs2.close();
                }
                if(ps2!=null){
                    ps2.close();
                }
            }

            ps2=koneksi.prepareStatement(
                "select pcra_icra_monitoring_konstruksi.no_monitoring,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                "pcra_icra_monitoring_konstruksi_item.keterangan,pcra_icra_monitoring_konstruksi_item.tindakan_koreksi,pcra_icra_monitoring_konstruksi_item.pic "+
                "from pcra_icra_monitoring_konstruksi_item inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra "+
                "where pcra_icra_monitoring_konstruksi_item.kode_item=? and pcra_icra_monitoring_konstruksi_item.hasil='Tidak Sesuai' and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ? "+
                "order by pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi.no_monitoring"
            );
            try {
                ps2.setString(1,tbItemMonitoring.getValueAt(tbItemMonitoring.getSelectedRow(),0).toString());
                ps2.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                ps2.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                rs2=ps2.executeQuery();
                while(rs2.next()){
                    statustindaklanjut="Belum Dicek Ulang";
                    monitoringulang="";
                    for(k=0;k<jumlahriwayat;k++){
                        if(nomorriwayat[k].equals(rs2.getString("no_monitoring"))){
                            if(((k+1)<jumlahriwayat)&&nomorproyekriwayat[k+1].equals(nomorproyekriwayat[k])){
                                if(hasilriwayat[k+1].equals("Sesuai")){
                                    statustindaklanjut="Selesai";
                                }else{
                                    statustindaklanjut="Berulang";
                                }
                                monitoringulang=nomorriwayat[k+1]+" ("+tanggalriwayat[k+1]+")";
                            }
                            break;
                        }
                    }
                    tabModeRincianMonitoring.addRow(new Object[]{
                        rs2.getString("no_monitoring"),rs2.getString("tanggal_monitoring"),rs2.getString("no_pcra"),rs2.getString("nama_proyek"),rs2.getString("keterangan"),rs2.getString("tindakan_koreksi"),rs2.getString("pic"),
                        statustindaklanjut,monitoringulang
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs2!=null){
                    rs2.close();
                }
                if(ps2!=null){
                    ps2.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        nomorproyekriwayat=null;
        nomorriwayat=null;
        tanggalriwayat=null;
        hasilriwayat=null;
    }

    private void tampilItemEvaluasi(){
        Valid.tabelKosong(tabModeItemEvaluasi);
        Valid.tabelKosong(tabModeRincianEvaluasi);
        try{
            jumlahitem=0;
            ps=koneksi.prepareStatement(
                "select pcra_icra_item_evaluasi_konstruksi.kode_item,pcra_icra_item_evaluasi_konstruksi.nama_item from pcra_icra_item_evaluasi_konstruksi "+
                (TCari.getText().trim().equals("")?"":"where pcra_icra_item_evaluasi_konstruksi.kode_item like ? or pcra_icra_item_evaluasi_konstruksi.nama_item like ? ")+
                "order by pcra_icra_item_evaluasi_konstruksi.kode_item"
            );
            try {
                if(!TCari.getText().trim().equals("")){
                    ps.setString(1,"%"+TCari.getText().trim()+"%");
                    ps.setString(2,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                if(rs.last()){
                    jumlahitem=rs.getRow();
                    kodeitem=new String[jumlahitem];
                    namaitem=new String[jumlahitem];
                    jumlahsesuai=new int[jumlahitem];
                    jumlahtidaksesuai=new int[jumlahitem];
                    jumlahtidakberlaku=new int[jumlahitem];
                    jumlahproyektidaksesuai=new int[jumlahitem];
                    rs.first();
                    i=0;
                    do{
                        kodeitem[i]=rs.getString("kode_item");
                        namaitem[i]=rs.getString("nama_item");
                        i++;
                    }while(rs.next());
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
            if(jumlahitem>0){
                jumlahnomorproyek=0;
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra from pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra in (select pcra_icra_evaluasi_konstruksi.no_pcra from pcra_icra_evaluasi_konstruksi where pcra_icra_evaluasi_konstruksi.tanggal_evaluasi between ? and ?)"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    if(rs.last()){
                        jumlahnomorproyek=rs.getRow();
                        nomorproyek=new String[jumlahnomorproyek];
                        rs.first();
                        j=0;
                        do{
                            nomorproyek[j]=rs.getString("no_pcra");
                            j++;
                        }while(rs.next());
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
                proyeksudahdihitung=new boolean[jumlahitem][jumlahnomorproyek];
                ps=koneksi.prepareStatement(
                    "select pcra_icra_evaluasi_konstruksi_item.kode_item from pcra_icra_evaluasi_konstruksi_item "+
                    "inner join pcra_icra_evaluasi_konstruksi on pcra_icra_evaluasi_konstruksi.no_evaluasi=pcra_icra_evaluasi_konstruksi_item.no_evaluasi "+
                    "where pcra_icra_evaluasi_konstruksi_item.hasil='Sesuai' and pcra_icra_evaluasi_konstruksi.tanggal_evaluasi between ? and ?"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodeitemdicari=rs.getString("kode_item");
                        for(i=0;i<jumlahitem;i++){
                            if(kodeitem[i].equals(kodeitemdicari)){
                                jumlahsesuai[i]++;
                                break;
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_evaluasi_konstruksi_item.kode_item,pcra_icra_evaluasi_konstruksi.no_pcra from pcra_icra_evaluasi_konstruksi_item "+
                    "inner join pcra_icra_evaluasi_konstruksi on pcra_icra_evaluasi_konstruksi.no_evaluasi=pcra_icra_evaluasi_konstruksi_item.no_evaluasi "+
                    "where pcra_icra_evaluasi_konstruksi_item.hasil='Tidak Sesuai' and pcra_icra_evaluasi_konstruksi.tanggal_evaluasi between ? and ?"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodeitemdicari=rs.getString("kode_item");
                        for(i=0;i<jumlahitem;i++){
                            if(kodeitem[i].equals(kodeitemdicari)){
                                jumlahtidaksesuai[i]++;
                                nomorproyekdicari=rs.getString("no_pcra");
                                for(j=0;j<jumlahnomorproyek;j++){
                                    if(nomorproyek[j].equals(nomorproyekdicari)){
                                        if(proyeksudahdihitung[i][j]==false){
                                            proyeksudahdihitung[i][j]=true;
                                            jumlahproyektidaksesuai[i]++;
                                        }
                                        break;
                                    }
                                }
                                break;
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_evaluasi_konstruksi_item.kode_item from pcra_icra_evaluasi_konstruksi_item "+
                    "inner join pcra_icra_evaluasi_konstruksi on pcra_icra_evaluasi_konstruksi.no_evaluasi=pcra_icra_evaluasi_konstruksi_item.no_evaluasi "+
                    "where pcra_icra_evaluasi_konstruksi_item.hasil='Tidak Berlaku' and pcra_icra_evaluasi_konstruksi.tanggal_evaluasi between ? and ?"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodeitemdicari=rs.getString("kode_item");
                        for(i=0;i<jumlahitem;i++){
                            if(kodeitem[i].equals(kodeitemdicari)){
                                jumlahtidakberlaku[i]++;
                                break;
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
                for(i=0;i<jumlahitem;i++){
                    if((jumlahsesuai[i]+jumlahtidaksesuai[i]+jumlahtidakberlaku[i])>0){
                        for(j=0;j<tabModeItemEvaluasi.getRowCount();j++){
                            if(Integer.parseInt(tabModeItemEvaluasi.getValueAt(j,4).toString())<jumlahtidaksesuai[i]){
                                break;
                            }
                        }
                        tabModeItemEvaluasi.insertRow(j,new Object[]{
                            kodeitem[i],namaitem[i],(jumlahsesuai[i]+jumlahtidaksesuai[i])+"",jumlahsesuai[i]+"",jumlahtidaksesuai[i]+"",jumlahtidakberlaku[i]+"",
                            ((jumlahsesuai[i]+jumlahtidaksesuai[i])==0?"0.0":(Math.round(jumlahtidaksesuai[i]*1000.0/(jumlahsesuai[i]+jumlahtidaksesuai[i]))/10.0)+""),jumlahproyektidaksesuai[i]+""
                        });
                    }
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        kodeitem=null;
        namaitem=null;
        jumlahsesuai=null;
        jumlahtidaksesuai=null;
        jumlahtidakberlaku=null;
        jumlahproyektidaksesuai=null;
        nomorproyek=null;
        proyeksudahdihitung=null;
        LCount.setText(""+tabModeItemEvaluasi.getRowCount());
    }

    private void tampilRincianEvaluasi(){
        Valid.tabelKosong(tabModeRincianEvaluasi);
        try{
            ps2=koneksi.prepareStatement(
                "select pcra_icra_evaluasi_konstruksi.no_evaluasi,pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                "pcra_icra_evaluasi_konstruksi_item.keterangan,pcra_icra_evaluasi_konstruksi_item.tindakan_koreksi,pcra_icra_evaluasi_konstruksi_item.pic "+
                "from pcra_icra_evaluasi_konstruksi_item inner join pcra_icra_evaluasi_konstruksi on pcra_icra_evaluasi_konstruksi.no_evaluasi=pcra_icra_evaluasi_konstruksi_item.no_evaluasi "+
                "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_evaluasi_konstruksi.no_pcra "+
                "where pcra_icra_evaluasi_konstruksi_item.kode_item=? and pcra_icra_evaluasi_konstruksi_item.hasil='Tidak Sesuai' and pcra_icra_evaluasi_konstruksi.tanggal_evaluasi between ? and ? "+
                "order by pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.no_evaluasi"
            );
            try {
                ps2.setString(1,tbItemEvaluasi.getValueAt(tbItemEvaluasi.getSelectedRow(),0).toString());
                ps2.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                ps2.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                rs2=ps2.executeQuery();
                while(rs2.next()){
                    tabModeRincianEvaluasi.addRow(new Object[]{
                        rs2.getString("no_evaluasi"),rs2.getString("tanggal_evaluasi"),rs2.getString("no_pcra"),rs2.getString("nama_proyek"),rs2.getString("keterangan"),rs2.getString("tindakan_koreksi"),rs2.getString("pic")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs2!=null){
                    rs2.close();
                }
                if(ps2!=null){
                    ps2.close();
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }

    private void tampilPerKelas(){
        Valid.tabelKosong(tabModePerKelas);
        try{
            jumlahkelas=0;
            ps=koneksi.prepareStatement(
                "select pcra_icra_kelas_risiko_pencegahan.kode_kelas,pcra_icra_kelas_risiko_pencegahan.nama_kelas from pcra_icra_kelas_risiko_pencegahan "+
                (TCari.getText().trim().equals("")?"":"where pcra_icra_kelas_risiko_pencegahan.nama_kelas like ? ")+
                "order by pcra_icra_kelas_risiko_pencegahan.kode_kelas"
            );
            try {
                if(!TCari.getText().trim().equals("")){
                    ps.setString(1,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                if(rs.last()){
                    jumlahkelas=rs.getRow();
                    kodekelas=new String[jumlahkelas];
                    namakelas=new String[jumlahkelas];
                    jumlahproyekdimonitor=new int[jumlahkelas];
                    jumlahmonitoring=new int[jumlahkelas];
                    jumlahkesimpulansesuai=new int[jumlahkelas];
                    jumlahkesimpulanperluperbaikan=new int[jumlahkelas];
                    jumlahkesimpulantidakaman=new int[jumlahkelas];
                    jumlahhentikansementara=new int[jumlahkelas];
                    jumlahitemtidaksesuai=new int[jumlahkelas];
                    jumlahlayakdigunakan=new int[jumlahkelas];
                    jumlahlayakdengancatatan=new int[jumlahkelas];
                    jumlahbelumlayak=new int[jumlahkelas];
                    rs.first();
                    i=0;
                    do{
                        kodekelas[i]=rs.getString("kode_kelas");
                        namakelas[i]=rs.getString("nama_kelas");
                        i++;
                    }while(rs.next());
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
            if(jumlahkelas>0){
                jumlahnomorproyek=0;
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra from pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra in (select pcra_icra_monitoring_konstruksi.no_pcra from pcra_icra_monitoring_konstruksi where pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?)"
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    rs=ps.executeQuery();
                    if(rs.last()){
                        jumlahnomorproyek=rs.getRow();
                        nomorproyek=new String[jumlahnomorproyek];
                        rs.first();
                        j=0;
                        do{
                            nomorproyek[j]=rs.getString("no_pcra");
                            j++;
                        }while(rs.next());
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
                proyeksudahdihitung=new boolean[jumlahkelas][jumlahnomorproyek];
                for(i=0;i<jumlahkelas;i++){
                    ps=koneksi.prepareStatement(
                        "select pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi.kesimpulan,pcra_icra_monitoring_konstruksi.keputusan from pcra_icra_monitoring_konstruksi "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra "+
                        "where pcra_icra_pengkajian_risiko_prakonstruksi.kode_kelas_risiko=? and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?"
                    );
                    try {
                        ps.setString(1,kodekelas[i]);
                        ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                        rs=ps.executeQuery();
                        while(rs.next()){
                            nomorproyekdicari=rs.getString("no_pcra");
                            for(j=0;j<jumlahnomorproyek;j++){
                                if(nomorproyek[j].equals(nomorproyekdicari)){
                                    if(proyeksudahdihitung[i][j]==false){
                                        proyeksudahdihitung[i][j]=true;
                                        jumlahproyekdimonitor[i]++;
                                    }
                                    break;
                                }
                            }
                            jumlahmonitoring[i]++;
                            if(rs.getString("kesimpulan").equals("Sesuai")){
                                jumlahkesimpulansesuai[i]++;
                            }else if(rs.getString("kesimpulan").equals("Perlu Perbaikan")){
                                jumlahkesimpulanperluperbaikan[i]++;
                            }else if(rs.getString("kesimpulan").equals("Tidak Aman")){
                                jumlahkesimpulantidakaman[i]++;
                            }
                            if(rs.getString("keputusan").equals("Hentikan Sementara")){
                                jumlahhentikansementara[i]++;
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
                        "select pcra_icra_monitoring_konstruksi_item.kode_item from pcra_icra_monitoring_konstruksi_item "+
                        "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra "+
                        "where pcra_icra_monitoring_konstruksi_item.hasil='Tidak Sesuai' and pcra_icra_pengkajian_risiko_prakonstruksi.kode_kelas_risiko=? and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?"
                    );
                    try {
                        ps.setString(1,kodekelas[i]);
                        ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                        rs=ps.executeQuery();
                        while(rs.next()){
                            jumlahitemtidaksesuai[i]++;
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
                        "select pcra_icra_evaluasi_konstruksi.keputusan from pcra_icra_evaluasi_konstruksi "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_evaluasi_konstruksi.no_pcra "+
                        "where pcra_icra_pengkajian_risiko_prakonstruksi.kode_kelas_risiko=? and pcra_icra_evaluasi_konstruksi.tanggal_evaluasi between ? and ?"
                    );
                    try {
                        ps.setString(1,kodekelas[i]);
                        ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                        rs=ps.executeQuery();
                        while(rs.next()){
                            if(rs.getString("keputusan").equals("Layak Digunakan")){
                                jumlahlayakdigunakan[i]++;
                            }else if(rs.getString("keputusan").equals("Layak Dengan Catatan")){
                                jumlahlayakdengancatatan[i]++;
                            }else if(rs.getString("keputusan").equals("Belum Layak Digunakan")){
                                jumlahbelumlayak[i]++;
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
                }
            }
            totalproyek=0;
            totalmonitoring=0;
            totalsesuai=0;
            totalperluperbaikan=0;
            totaltidakaman=0;
            totalhentikansementara=0;
            totalitemtidaksesuai=0;
            totallayak=0;
            totallayakdengancatatan=0;
            totalbelumlayak=0;
            for(i=0;i<jumlahkelas;i++){
                tabModePerKelas.addRow(new Object[]{
                    namakelas[i],jumlahproyekdimonitor[i]+"",jumlahmonitoring[i]+"",jumlahkesimpulansesuai[i]+"",jumlahkesimpulanperluperbaikan[i]+"",jumlahkesimpulantidakaman[i]+"",jumlahhentikansementara[i]+"",jumlahitemtidaksesuai[i]+"",jumlahlayakdigunakan[i]+"",jumlahlayakdengancatatan[i]+"",jumlahbelumlayak[i]+""
                });
                totalproyek=totalproyek+jumlahproyekdimonitor[i];
                totalmonitoring=totalmonitoring+jumlahmonitoring[i];
                totalsesuai=totalsesuai+jumlahkesimpulansesuai[i];
                totalperluperbaikan=totalperluperbaikan+jumlahkesimpulanperluperbaikan[i];
                totaltidakaman=totaltidakaman+jumlahkesimpulantidakaman[i];
                totalhentikansementara=totalhentikansementara+jumlahhentikansementara[i];
                totalitemtidaksesuai=totalitemtidaksesuai+jumlahitemtidaksesuai[i];
                totallayak=totallayak+jumlahlayakdigunakan[i];
                totallayakdengancatatan=totallayakdengancatatan+jumlahlayakdengancatatan[i];
                totalbelumlayak=totalbelumlayak+jumlahbelumlayak[i];
            }
            tabModePerKelas.addRow(new Object[]{
                "Total :",totalproyek+"",totalmonitoring+"",totalsesuai+"",totalperluperbaikan+"",totaltidakaman+"",totalhentikansementara+"",totalitemtidaksesuai+"",totallayak+"",totallayakdengancatatan+"",totalbelumlayak+""
            });
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        kodekelas=null;
        namakelas=null;
        jumlahproyekdimonitor=null;
        jumlahmonitoring=null;
        jumlahkesimpulansesuai=null;
        jumlahkesimpulanperluperbaikan=null;
        jumlahkesimpulantidakaman=null;
        jumlahhentikansementara=null;
        jumlahitemtidaksesuai=null;
        jumlahlayakdigunakan=null;
        jumlahlayakdengancatatan=null;
        jumlahbelumlayak=null;
        nomorproyek=null;
        proyeksudahdihitung=null;
        LCount.setText(""+jumlahkelas);
    }

    private void tampilPerTahap(){
        Valid.tabelKosong(tabModePerTahap);
        try{
            tahappekerjaan=new String[]{"Persiapan / Mobilisasi","Pembongkaran / Bobok","Struktur / Pondasi","Instalasi MEP","Finishing","Pembersihan akhir","Lain-lain"};
            jumlahtahap=tahappekerjaan.length;
            jumlahproyekdimonitor=new int[jumlahtahap];
            jumlahmonitoring=new int[jumlahtahap];
            jumlahkesimpulansesuai=new int[jumlahtahap];
            jumlahkesimpulanperluperbaikan=new int[jumlahtahap];
            jumlahkesimpulantidakaman=new int[jumlahtahap];
            jumlahhentikansementara=new int[jumlahtahap];
            jumlahitemtidaksesuai=new int[jumlahtahap];
            jumlahnomorproyek=0;
            ps=koneksi.prepareStatement(
                "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra from pcra_icra_pengkajian_risiko_prakonstruksi "+
                "where pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra in (select pcra_icra_monitoring_konstruksi.no_pcra from pcra_icra_monitoring_konstruksi where pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?)"
            );
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                rs=ps.executeQuery();
                if(rs.last()){
                    jumlahnomorproyek=rs.getRow();
                    nomorproyek=new String[jumlahnomorproyek];
                    rs.first();
                    j=0;
                    do{
                        nomorproyek[j]=rs.getString("no_pcra");
                        j++;
                    }while(rs.next());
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
            proyeksudahdihitung=new boolean[jumlahtahap][jumlahnomorproyek];
            for(i=0;i<jumlahtahap;i++){
                if(TCari.getText().trim().equals("")||tahappekerjaan[i].toLowerCase().contains(TCari.getText().trim().toLowerCase())){
                    ps=koneksi.prepareStatement(
                        "select pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi.kesimpulan,pcra_icra_monitoring_konstruksi.keputusan from pcra_icra_monitoring_konstruksi "+
                        "where pcra_icra_monitoring_konstruksi.tahap_pekerjaan=? and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?"
                    );
                    try {
                        ps.setString(1,tahappekerjaan[i]);
                        ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                        rs=ps.executeQuery();
                        while(rs.next()){
                            nomorproyekdicari=rs.getString("no_pcra");
                            for(j=0;j<jumlahnomorproyek;j++){
                                if(nomorproyek[j].equals(nomorproyekdicari)){
                                    if(proyeksudahdihitung[i][j]==false){
                                        proyeksudahdihitung[i][j]=true;
                                        jumlahproyekdimonitor[i]++;
                                    }
                                    break;
                                }
                            }
                            jumlahmonitoring[i]++;
                            if(rs.getString("kesimpulan").equals("Sesuai")){
                                jumlahkesimpulansesuai[i]++;
                            }else if(rs.getString("kesimpulan").equals("Perlu Perbaikan")){
                                jumlahkesimpulanperluperbaikan[i]++;
                            }else if(rs.getString("kesimpulan").equals("Tidak Aman")){
                                jumlahkesimpulantidakaman[i]++;
                            }
                            if(rs.getString("keputusan").equals("Hentikan Sementara")){
                                jumlahhentikansementara[i]++;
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
                        "select pcra_icra_monitoring_konstruksi_item.kode_item from pcra_icra_monitoring_konstruksi_item "+
                        "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                        "where pcra_icra_monitoring_konstruksi_item.hasil='Tidak Sesuai' and pcra_icra_monitoring_konstruksi.tahap_pekerjaan=? and pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?"
                    );
                    try {
                        ps.setString(1,tahappekerjaan[i]);
                        ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                        rs=ps.executeQuery();
                        while(rs.next()){
                            jumlahitemtidaksesuai[i]++;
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
            }
            totalproyek=0;
            totalmonitoring=0;
            totalsesuai=0;
            totalperluperbaikan=0;
            totaltidakaman=0;
            totalhentikansementara=0;
            totalitemtidaksesuai=0;
            barisditampilkan=0;
            for(i=0;i<jumlahtahap;i++){
                if(jumlahmonitoring[i]>0){
                    tabModePerTahap.addRow(new Object[]{
                        tahappekerjaan[i],jumlahproyekdimonitor[i]+"",jumlahmonitoring[i]+"",jumlahkesimpulansesuai[i]+"",jumlahkesimpulanperluperbaikan[i]+"",jumlahkesimpulantidakaman[i]+"",jumlahhentikansementara[i]+"",jumlahitemtidaksesuai[i]+""
                    });
                    totalproyek=totalproyek+jumlahproyekdimonitor[i];
                    totalmonitoring=totalmonitoring+jumlahmonitoring[i];
                    totalsesuai=totalsesuai+jumlahkesimpulansesuai[i];
                    totalperluperbaikan=totalperluperbaikan+jumlahkesimpulanperluperbaikan[i];
                    totaltidakaman=totaltidakaman+jumlahkesimpulantidakaman[i];
                    totalhentikansementara=totalhentikansementara+jumlahhentikansementara[i];
                    totalitemtidaksesuai=totalitemtidaksesuai+jumlahitemtidaksesuai[i];
                    barisditampilkan++;
                }
            }
            tabModePerTahap.addRow(new Object[]{
                "Total :",totalproyek+"",totalmonitoring+"",totalsesuai+"",totalperluperbaikan+"",totaltidakaman+"",totalhentikansementara+"",totalitemtidaksesuai+""
            });
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        tahappekerjaan=null;
        jumlahproyekdimonitor=null;
        jumlahmonitoring=null;
        jumlahkesimpulansesuai=null;
        jumlahkesimpulanperluperbaikan=null;
        jumlahkesimpulantidakaman=null;
        jumlahhentikansementara=null;
        jumlahitemtidaksesuai=null;
        nomorproyek=null;
        proyeksudahdihitung=null;
        LCount.setText(""+barisditampilkan);
    }

    private void tampilSesuaiTab(){
        switch (TabRawat.getSelectedIndex()) {
            case 0:
                runBackground(() ->tampilItemMonitoring());
                break;
            case 1:
                runBackground(() ->tampilItemEvaluasi());
                break;
            case 2:
                runBackground(() ->tampilPerKelas());
                break;
            case 3:
                runBackground(() ->tampilPerTahap());
                break;
            default:
                break;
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
