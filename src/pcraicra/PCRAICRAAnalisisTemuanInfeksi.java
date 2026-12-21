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
public final class PCRAICRAAnalisisTemuanInfeksi extends javax.swing.JDialog {
    private final DefaultTableModel tabModeItemMonitoring,tabModeRincianMonitoring,tabModeItemEvaluasi,tabModeRincianEvaluasi,tabModePerKelas;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private int i=0,totalicra=0,totalmonitoring=0,totalpatuh=0,totalperluperbaikan=0,totalpekerjaandihentikan=0,totalitemtidaksesuai=0,
                totallayakdibukakembali=0,totallayakdengancatatan=0,totalbelumlayak=0;
    private int j=0,jumlahitem=0,jumlahkelas=0,jumlahnomorproyek=0;
    private String[] kodeitem,namaitem,kodekelas,namakelas,nomorproyek;
    private int[] jumlahsesuai,jumlahtidaksesuai,jumlahtidakberlaku,jumlahproyektidaksesuai;
    private int[] jumlahicradimonitor,jumlahmonitoring,jumlahkesimpulanpatuh,jumlahkesimpulanperluperbaikan,jumlahkesimpulanpekerjaandihentikan,jumlahitemtidaksesuai,jumlahlayakdibukakembali,jumlahlayakdengancatatan,jumlahbelumlayak;
    private boolean[][] proyeksudahdihitung;
    private String kodeitemdicari="",nomorproyekdicari="";
    private String[] nomorproyekriwayat,nomorriwayat,tanggalriwayat,hasilriwayat;
    private int k=0,jumlahriwayat=0;
    private String statustindaklanjut="",monitoringulang="";
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form PCRAICRAAnalisisTemuanInfeksi
     * @param parent
     * @param modal */
    public PCRAICRAAnalisisTemuanInfeksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeItemMonitoring=new DefaultTableModel(null,new Object[]{
                "Kode","Nama Item Monitoring","Dinilai","Sesuai","Tidak Sesuai","Tidak Berlaku","% Tidak Sesuai","Jml.ICRA"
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
                "No.Monitoring","Tanggal","No.ICRA","Nama Proyek","Keterangan","Tindakan Koreksi","PIC","Status TL","Dicek Ulang"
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
                "Kode","Nama Item Evaluasi","Dinilai","Sesuai","Tidak Sesuai","Tidak Berlaku","% Tidak Sesuai","Jml.ICRA"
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
                "No.Evaluasi","Tanggal","No.ICRA","Nama Proyek","Keterangan","Rekomendasi"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianEvaluasi.setModel(tabModeRincianEvaluasi);
        tbRincianEvaluasi.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianEvaluasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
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
            }
        }
        tbRincianEvaluasi.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePerKelas=new DefaultTableModel(null,new Object[]{
                "Kelas Kewaspadaan","Jml.ICRA","Jml.Monitoring","Mon.Patuh","Mon.Perlu Perbaikan","Pekerjaan Dihentikan","Item Tidak Sesuai","Eval.Layak Dibuka Kembali","Layak Dengan Catatan","Belum Layak"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPerKelas.setModel(tabModePerKelas);
        tbPerKelas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPerKelas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbPerKelas.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(138);
            }else if(i==1){
                column.setPreferredWidth(55);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(60);
            }else if(i==4){
                column.setPreferredWidth(109);
            }else if(i==5){
                column.setPreferredWidth(113);
            }else if(i==6){
                column.setPreferredWidth(95);
            }else if(i==7){
                column.setPreferredWidth(138);
            }else if(i==8){
                column.setPreferredWidth(119);
            }else if(i==9){
                column.setPreferredWidth(71);
            }
        }
        tbPerKelas.setDefaultRenderer(Object.class, new WarnaTable());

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

        internalFrame1.setBackground(new java.awt.Color(254, 255, 254));
        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Analisis Temuan ICRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        TabRawat.addTab("Per Kelas Kewaspadaan", Scroll5);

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
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>ITEM MONITORING<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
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
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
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

                                f = new File("AnalisisTemuanICRA1.html");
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
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>ITEM MONITORING<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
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
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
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

                                f = new File("AnalisisTemuanICRA1.wps");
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
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>ITEM MONITORING<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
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
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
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

                                f = new File("AnalisisTemuanICRA1.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Kode\";\"Nama Item Monitoring\";\"Dinilai\";\"Sesuai\";\"Tidak Sesuai\";\"Tidak Berlaku\";\"% Tidak Sesuai\";\"Jml.ICRA\"\n");
                                for (i = 0; i < tabModeItemMonitoring.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbItemMonitoring.getValueAt(i,7),"")).append("\"\n");
                                }
                                f = new File("AnalisisTemuanICRA1.csv");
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
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>ITEM EVALUASI AKHIR<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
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
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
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

                                f = new File("AnalisisTemuanICRA2.html");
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
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>ITEM EVALUASI AKHIR<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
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
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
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

                                f = new File("AnalisisTemuanICRA2.wps");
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
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>ITEM EVALUASI AKHIR<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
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
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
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

                                f = new File("AnalisisTemuanICRA2.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Kode\";\"Nama Item Evaluasi\";\"Dinilai\";\"Sesuai\";\"Tidak Sesuai\";\"Tidak Berlaku\";\"% Tidak Sesuai\";\"Jml.ICRA\"\n");
                                for (i = 0; i < tabModeItemEvaluasi.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbItemEvaluasi.getValueAt(i,7),"")).append("\"\n");
                                }
                                f = new File("AnalisisTemuanICRA2.csv");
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
                                                append("<td valign='top' colspan='10' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>PER KELAS KEWASPADAAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kelas Kewaspadaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Patuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Pekerjaan Dihentikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Eval.Layak Dibuka Kembali</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Layak Dengan Catatan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Belum Layak</b></td>").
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
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1150px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanICRA3.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='10' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>PER KELAS KEWASPADAAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kelas Kewaspadaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Patuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Pekerjaan Dihentikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Eval.Layak Dibuka Kembali</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Layak Dengan Catatan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Belum Layak</b></td>").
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
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1150px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanICRA3.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='10' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>ANALISIS TEMUAN ICRA<br>PER KELAS KEWASPADAAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Kelas Kewaspadaan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='75px'><b>Jml.ICRA</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Jml.Monitoring</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Mon.Patuh</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Mon.Perlu Perbaikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Pekerjaan Dihentikan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Item Tidak Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='160px'><b>Eval.Layak Dibuka Kembali</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='135px'><b>Layak Dengan Catatan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>Belum Layak</b></td>").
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
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1150px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("AnalisisTemuanICRA3.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Kelas Kewaspadaan\";\"Jml.ICRA\";\"Jml.Monitoring\";\"Mon.Patuh\";\"Mon.Perlu Perbaikan\";\"Pekerjaan Dihentikan\";\"Item Tidak Sesuai\";\"Eval.Layak Dibuka Kembali\";\"Layak Dengan Catatan\";\"Belum Layak\"\n");
                                for (i = 0; i < tabModePerKelas.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbPerKelas.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbPerKelas.getValueAt(i,9),"")).append("\"\n");
                                }
                                f = new File("AnalisisTemuanICRA3.csv");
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
            PCRAICRAAnalisisTemuanInfeksi dialog = new PCRAICRAAnalisisTemuanInfeksi(new javax.swing.JFrame(), true);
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
    private widget.Table tbRincianEvaluasi;
    private widget.Table tbRincianMonitoring;
    // End of variables declaration//GEN-END:variables

    private void tampilItemMonitoring(){
        Valid.tabelKosong(tabModeItemMonitoring);
        Valid.tabelKosong(tabModeRincianMonitoring);
        try{
            jumlahitem=0;
            ps=koneksi.prepareStatement(
                "select pcra_icra_item_monitoring_infeksi.kode_item,pcra_icra_item_monitoring_infeksi.nama_item from pcra_icra_item_monitoring_infeksi "+
                (TCari.getText().trim().equals("")?"":"where pcra_icra_item_monitoring_infeksi.kode_item like ? or pcra_icra_item_monitoring_infeksi.nama_item like ? ")+
                "order by pcra_icra_item_monitoring_infeksi.kode_item"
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
                    "select pcra_icra_pengkajian_risiko_infeksi.no_icra from pcra_icra_pengkajian_risiko_infeksi "+
                    "where pcra_icra_pengkajian_risiko_infeksi.no_icra in (select pcra_icra_monitoring_infeksi.no_icra from pcra_icra_monitoring_infeksi where pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?)"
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
                            nomorproyek[j]=rs.getString("no_icra");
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
                    "select pcra_icra_monitoring_infeksi_item.kode_item from pcra_icra_monitoring_infeksi_item "+
                    "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                    "where pcra_icra_monitoring_infeksi_item.hasil='Sesuai' and pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?"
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
                    "select pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_monitoring_infeksi.no_icra from pcra_icra_monitoring_infeksi_item "+
                    "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                    "where pcra_icra_monitoring_infeksi_item.hasil='Tidak Sesuai' and pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?"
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
                                nomorproyekdicari=rs.getString("no_icra");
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
                    "select pcra_icra_monitoring_infeksi_item.kode_item from pcra_icra_monitoring_infeksi_item "+
                    "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                    "where pcra_icra_monitoring_infeksi_item.hasil='Tidak Berlaku' and pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?"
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
                "select pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi_item.hasil from pcra_icra_monitoring_infeksi_item "+
                "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                "where pcra_icra_monitoring_infeksi_item.kode_item=? and pcra_icra_monitoring_infeksi_item.hasil<>'Tidak Berlaku' and pcra_icra_monitoring_infeksi.tanggal_monitoring>=? and pcra_icra_monitoring_infeksi.no_icra in "+
                "(select pcra_icra_monitoring_infeksi.no_icra from pcra_icra_monitoring_infeksi_item inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                "where pcra_icra_monitoring_infeksi_item.kode_item=? and pcra_icra_monitoring_infeksi_item.hasil='Tidak Sesuai' and pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?) "+
                "order by pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.no_monitoring"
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
                        nomorproyekriwayat[k]=rs2.getString("no_icra");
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
                "select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.no_icra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                "pcra_icra_monitoring_infeksi_item.keterangan,pcra_icra_monitoring_infeksi_item.tindakan_koreksi,pcra_icra_monitoring_infeksi_item.pic "+
                "from pcra_icra_monitoring_infeksi_item inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                "where pcra_icra_monitoring_infeksi_item.kode_item=? and pcra_icra_monitoring_infeksi_item.hasil='Tidak Sesuai' and pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ? "+
                "order by pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.no_monitoring"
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
                        rs2.getString("no_monitoring"),rs2.getString("tanggal_monitoring"),rs2.getString("no_icra"),rs2.getString("nama_proyek"),rs2.getString("keterangan"),rs2.getString("tindakan_koreksi"),rs2.getString("pic"),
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
                "select pcra_icra_item_evaluasi.kode_item,pcra_icra_item_evaluasi.nama_item from pcra_icra_item_evaluasi "+
                (TCari.getText().trim().equals("")?"":"where pcra_icra_item_evaluasi.kode_item like ? or pcra_icra_item_evaluasi.nama_item like ? ")+
                "order by pcra_icra_item_evaluasi.kode_item"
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
                    "select pcra_icra_pengkajian_risiko_infeksi.no_icra from pcra_icra_pengkajian_risiko_infeksi "+
                    "where pcra_icra_pengkajian_risiko_infeksi.no_icra in (select pcra_icra_evaluasi_akhir.no_icra from pcra_icra_evaluasi_akhir where pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ?)"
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
                            nomorproyek[j]=rs.getString("no_icra");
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
                    "select pcra_icra_evaluasi_akhir_item.kode_item from pcra_icra_evaluasi_akhir_item "+
                    "inner join pcra_icra_evaluasi_akhir on pcra_icra_evaluasi_akhir.no_evaluasi=pcra_icra_evaluasi_akhir_item.no_evaluasi "+
                    "where pcra_icra_evaluasi_akhir_item.hasil='Sesuai' and pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ?"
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
                    "select pcra_icra_evaluasi_akhir_item.kode_item,pcra_icra_evaluasi_akhir.no_icra from pcra_icra_evaluasi_akhir_item "+
                    "inner join pcra_icra_evaluasi_akhir on pcra_icra_evaluasi_akhir.no_evaluasi=pcra_icra_evaluasi_akhir_item.no_evaluasi "+
                    "where pcra_icra_evaluasi_akhir_item.hasil='Tidak Sesuai' and pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ?"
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
                                nomorproyekdicari=rs.getString("no_icra");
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
                    "select pcra_icra_evaluasi_akhir_item.kode_item from pcra_icra_evaluasi_akhir_item "+
                    "inner join pcra_icra_evaluasi_akhir on pcra_icra_evaluasi_akhir.no_evaluasi=pcra_icra_evaluasi_akhir_item.no_evaluasi "+
                    "where pcra_icra_evaluasi_akhir_item.hasil='Tidak Berlaku' and pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ?"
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
                "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_evaluasi_akhir.no_icra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_evaluasi_akhir_item.keterangan,"+
                "pcra_icra_evaluasi_akhir.rekomendasi "+
                "from pcra_icra_evaluasi_akhir_item inner join pcra_icra_evaluasi_akhir on pcra_icra_evaluasi_akhir.no_evaluasi=pcra_icra_evaluasi_akhir_item.no_evaluasi "+
                "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra inner join pcra_icra_pengkajian_risiko_prakonstruksi "+
                "on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                "where pcra_icra_evaluasi_akhir_item.kode_item=? and pcra_icra_evaluasi_akhir_item.hasil='Tidak Sesuai' and pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ? "+
                "order by pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_evaluasi_akhir.no_evaluasi"
            );
            try {
                ps2.setString(1,tbItemEvaluasi.getValueAt(tbItemEvaluasi.getSelectedRow(),0).toString());
                ps2.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                ps2.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                rs2=ps2.executeQuery();
                while(rs2.next()){
                    tabModeRincianEvaluasi.addRow(new Object[]{
                        rs2.getString("no_evaluasi"),rs2.getString("tanggal_evaluasi"),rs2.getString("no_icra"),rs2.getString("nama_proyek"),rs2.getString("keterangan"),rs2.getString("rekomendasi")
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
                "select pcra_icra_kelas_kewaspadaan.kode_kewaspadaan,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan from pcra_icra_kelas_kewaspadaan "+
                (TCari.getText().trim().equals("")?"":"where pcra_icra_kelas_kewaspadaan.nama_kewaspadaan like ? ")+
                "order by pcra_icra_kelas_kewaspadaan.kode_kewaspadaan"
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
                    jumlahicradimonitor=new int[jumlahkelas];
                    jumlahmonitoring=new int[jumlahkelas];
                    jumlahkesimpulanpatuh=new int[jumlahkelas];
                    jumlahkesimpulanperluperbaikan=new int[jumlahkelas];
                    jumlahkesimpulanpekerjaandihentikan=new int[jumlahkelas];
                    jumlahitemtidaksesuai=new int[jumlahkelas];
                    jumlahlayakdibukakembali=new int[jumlahkelas];
                    jumlahlayakdengancatatan=new int[jumlahkelas];
                    jumlahbelumlayak=new int[jumlahkelas];
                    rs.first();
                    i=0;
                    do{
                        kodekelas[i]=rs.getString("kode_kewaspadaan");
                        namakelas[i]=rs.getString("nama_kewaspadaan");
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
                    "select pcra_icra_pengkajian_risiko_infeksi.no_icra from pcra_icra_pengkajian_risiko_infeksi "+
                    "where pcra_icra_pengkajian_risiko_infeksi.no_icra in (select pcra_icra_monitoring_infeksi.no_icra from pcra_icra_monitoring_infeksi where pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?)"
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
                            nomorproyek[j]=rs.getString("no_icra");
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
                        "select pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi.kesimpulan from pcra_icra_monitoring_infeksi "+
                        "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                        "where pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan=? and pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?"
                    );
                    try {
                        ps.setString(1,kodekelas[i]);
                        ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                        rs=ps.executeQuery();
                        while(rs.next()){
                            nomorproyekdicari=rs.getString("no_icra");
                            for(j=0;j<jumlahnomorproyek;j++){
                                if(nomorproyek[j].equals(nomorproyekdicari)){
                                    if(proyeksudahdihitung[i][j]==false){
                                        proyeksudahdihitung[i][j]=true;
                                        jumlahicradimonitor[i]++;
                                    }
                                    break;
                                }
                            }
                            jumlahmonitoring[i]++;
                            if(rs.getString("kesimpulan").equals("Patuh")){
                                jumlahkesimpulanpatuh[i]++;
                            }else if(rs.getString("kesimpulan").equals("Perlu Perbaikan")){
                                jumlahkesimpulanperluperbaikan[i]++;
                            }else if(rs.getString("kesimpulan").equals("Pekerjaan Dihentikan")){
                                jumlahkesimpulanpekerjaandihentikan[i]++;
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
                        "select pcra_icra_monitoring_infeksi_item.kode_item from pcra_icra_monitoring_infeksi_item "+
                        "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                        "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                        "where pcra_icra_monitoring_infeksi_item.hasil='Tidak Sesuai' and pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan=? and pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?"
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
                        "select pcra_icra_evaluasi_akhir.kesimpulan from pcra_icra_evaluasi_akhir "+
                        "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra "+
                        "where pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan=? and pcra_icra_evaluasi_akhir.tanggal_evaluasi between ? and ?"
                    );
                    try {
                        ps.setString(1,kodekelas[i]);
                        ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                        ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                        rs=ps.executeQuery();
                        while(rs.next()){
                            if(rs.getString("kesimpulan").equals("Layak Dibuka Kembali")){
                                jumlahlayakdibukakembali[i]++;
                            }else if(rs.getString("kesimpulan").equals("Layak Dengan Catatan")){
                                jumlahlayakdengancatatan[i]++;
                            }else if(rs.getString("kesimpulan").equals("Belum Layak")){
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
            totalicra=0;
            totalmonitoring=0;
            totalpatuh=0;
            totalperluperbaikan=0;
            totalpekerjaandihentikan=0;
            totalitemtidaksesuai=0;
            totallayakdibukakembali=0;
            totallayakdengancatatan=0;
            totalbelumlayak=0;
            for(i=0;i<jumlahkelas;i++){
                tabModePerKelas.addRow(new Object[]{
                    namakelas[i],jumlahicradimonitor[i]+"",jumlahmonitoring[i]+"",jumlahkesimpulanpatuh[i]+"",jumlahkesimpulanperluperbaikan[i]+"",jumlahkesimpulanpekerjaandihentikan[i]+"",jumlahitemtidaksesuai[i]+"",jumlahlayakdibukakembali[i]+"",jumlahlayakdengancatatan[i]+"",jumlahbelumlayak[i]+""
                });
                totalicra=totalicra+jumlahicradimonitor[i];
                totalmonitoring=totalmonitoring+jumlahmonitoring[i];
                totalpatuh=totalpatuh+jumlahkesimpulanpatuh[i];
                totalperluperbaikan=totalperluperbaikan+jumlahkesimpulanperluperbaikan[i];
                totalpekerjaandihentikan=totalpekerjaandihentikan+jumlahkesimpulanpekerjaandihentikan[i];
                totalitemtidaksesuai=totalitemtidaksesuai+jumlahitemtidaksesuai[i];
                totallayakdibukakembali=totallayakdibukakembali+jumlahlayakdibukakembali[i];
                totallayakdengancatatan=totallayakdengancatatan+jumlahlayakdengancatatan[i];
                totalbelumlayak=totalbelumlayak+jumlahbelumlayak[i];
            }
            tabModePerKelas.addRow(new Object[]{
                "Total :",totalicra+"",totalmonitoring+"",totalpatuh+"",totalperluperbaikan+"",totalpekerjaandihentikan+"",totalitemtidaksesuai+"",totallayakdibukakembali+"",totallayakdengancatatan+"",totalbelumlayak+""
            });
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        kodekelas=null;
        namakelas=null;
        jumlahicradimonitor=null;
        jumlahmonitoring=null;
        jumlahkesimpulanpatuh=null;
        jumlahkesimpulanperluperbaikan=null;
        jumlahkesimpulanpekerjaandihentikan=null;
        jumlahitemtidaksesuai=null;
        jumlahlayakdibukakembali=null;
        jumlahlayakdengancatatan=null;
        jumlahbelumlayak=null;
        nomorproyek=null;
        proyeksudahdihitung=null;
        LCount.setText(""+jumlahkelas);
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
