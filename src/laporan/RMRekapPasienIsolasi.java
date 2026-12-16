package laporan;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.koneksiDB;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.BasicStroke;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.title.TextTitle;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 *
 * @author perpustakaan
 */
public final class RMRekapPasienIsolasi extends javax.swing.JDialog {
    private final DefaultTableModel tabModeIsolasi,tabModeKriteria,tabModeDiagnosa,tabModePasien;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,triwulan=0;
    private String namaperiode="",periodeawal="",periodeakhir="";
    private YearMonth bulanawal;
    private final DateTimeFormatter formatbulan=DateTimeFormatter.ofPattern("MMMM yyyy",Locale.forLanguageTag("id"));
    private StringBuilder htmlContent,iyembuilder;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private final ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private FileReader myObj;
    private FileWriter fileWriter;
    private File file;
    private JsonNode datamasuk,datakeluar,dataregistrasi,datapasien;
    private int indeksmasuk=0,indekskeluar=0,indeksregistrasi=0,mulaiepisode=-1,nomorpasien=0,periode=0,jenis=0,kelompok=0,jumlahepisode=0,jumlahdiagnosa=0,jumlahkelompok=0,
                awal=0,akhir=0,tengah=0,banding=0;
    private int[] dikaji,masuk,tetap,keluar,jumlahlama,jumlahkesiapan,apd,cucitangan,tekanannegatif,pintuotomatis,tandadikaji,tandamasuk,tandatetap,tandakeluar,
                registrasimasuk,registrasikeluar,pasienregistrasi,awalepisode,akhirepisode,jumlahkriteria,tandakriteria,jumlahpasiendiagnosa,masukdiagnosa,tetapdiagnosa,
                tandapasiendiagnosa,tandamasukdiagnosa,tandatetapdiagnosa;
    private int[][] jenisisolasi,tandajenis;
    private long[] lamadetik;
    private boolean[] cocokregistrasi;
    private String cari="",tahun="",nomor="";
    private String[] daftardiagnosa;
    private Integer[] urutan;

    /** Creates new form RMRekapPasienIsolasi
     * @param parent
     * @param modal */
    public RMRekapPasienIsolasi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeIsolasi=new DefaultTableModel(null,new Object[]{
                "Periode","Pasien Dikaji","Masuk Isolasi","Tetap Ruang Biasa","Standar","Kontak","Droplet","Airborne","Kontak+Droplet","Airborne+Kontak","Protective","Keluar Isolasi","Rata-rata Lama (Hari)","% APD","% Cuci Tangan","% Tekanan Negatif","% Pintu Otomatis"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIsolasi.setModel(tabModeIsolasi);
        tbIsolasi.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIsolasi.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbIsolasi.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(105);
            }else if(i==4){
                column.setPreferredWidth(55);
            }else if(i==5){
                column.setPreferredWidth(55);
            }else if(i==6){
                column.setPreferredWidth(55);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(96);
            }else if(i==9){
                column.setPreferredWidth(102);
            }else if(i==10){
                column.setPreferredWidth(72);
            }else if(i==11){
                column.setPreferredWidth(80);
            }else if(i==12){
                column.setPreferredWidth(120);
            }else if(i==13){
                column.setPreferredWidth(50);
            }else if(i==14){
                column.setPreferredWidth(85);
            }else if(i==15){
                column.setPreferredWidth(100);
            }else if(i==16){
                column.setPreferredWidth(95);
            }
        }
        tbIsolasi.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeKriteria=new DefaultTableModel(null,new Object[]{
                "Kelompok","Kriteria","Jml.Pasien","% Dari Dikaji"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianKriteria.setModel(tabModeKriteria);
        tbRincianKriteria.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianKriteria.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbRincianKriteria.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(210);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(85);
            }
        }
        tbRincianKriteria.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDiagnosa=new DefaultTableModel(null,new Object[]{
                "Diagnosa Isolasi","Jml.Pasien","Masuk Isolasi","Tetap Ruang Biasa"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianDiagnosa.setModel(tabModeDiagnosa);
        tbRincianDiagnosa.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianDiagnosa.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbRincianDiagnosa.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(250);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(105);
            }
        }
        tbRincianDiagnosa.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePasien=new DefaultTableModel(null,new Object[]{
                "No.Rawat","No.R.M.","Nama Pasien","Tgl.Masuk Isolasi","Jenis Isolasi","Diagnosa Isolasi","Tgl.Keluar Isolasi","Lama (Hari)"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianPasien.setModel(tabModePasien);
        tbRincianPasien.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianPasien.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 8; i++) {
            TableColumn column = tbRincianPasien.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(170);
            }else if(i==3){
                column.setPreferredWidth(120);
            }else if(i==4){
                column.setPreferredWidth(100);
            }else if(i==5){
                column.setPreferredWidth(180);
            }else if(i==6){
                column.setPreferredWidth(120);
            }else if(i==7){
                column.setPreferredWidth(70);
            }
        }
        tbRincianPasien.setDefaultRenderer(Object.class, new WarnaTable());

        Valid.LoadTahun(ThnCari);

        ChkAccor.setSelected(false);
        isMenu();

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
        ScrollIsolasi = new widget.ScrollPane();
        tbIsolasi = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        TabRincian = new widget.TabPane();
        ScrollKriteria = new widget.ScrollPane();
        tbRincianKriteria = new widget.Table();
        ScrollDiagnosa = new widget.ScrollPane();
        tbRincianDiagnosa = new widget.Table();
        ScrollPasien = new widget.ScrollPane();
        tbRincianPasien = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        ThnCari = new widget.ComboBox();
        jLabel8 = new widget.Label();
        CmbPeriode = new widget.ComboBox();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnGrafik = new widget.Button();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Pasien Isolasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollIsolasi.setName("ScrollIsolasi"); // NOI18N
        ScrollIsolasi.setOpaque(true);
        ScrollIsolasi.setPreferredSize(new java.awt.Dimension(44, 44));

        tbIsolasi.setName("tbIsolasi"); // NOI18N
        tbIsolasi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbIsolasiMouseClicked(evt);
            }
        });
        tbIsolasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbIsolasiKeyReleased(evt);
            }
        });
        ScrollIsolasi.setViewportView(tbIsolasi);

        internalFrame1.add(ScrollIsolasi, java.awt.BorderLayout.CENTER);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(590, 43));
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

        TabRincian.setBackground(new java.awt.Color(254, 255, 254));
        TabRincian.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Pasien Isolasi :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        TabRincian.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRincian.setName("TabRincian"); // NOI18N
        TabRincian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRincianMouseClicked(evt);
            }
        });

        ScrollKriteria.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollKriteria.setName("ScrollKriteria"); // NOI18N

        tbRincianKriteria.setName("tbRincianKriteria"); // NOI18N
        ScrollKriteria.setViewportView(tbRincianKriteria);

        TabRincian.addTab("Per Kriteria", ScrollKriteria);

        ScrollDiagnosa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollDiagnosa.setName("ScrollDiagnosa"); // NOI18N

        tbRincianDiagnosa.setName("tbRincianDiagnosa"); // NOI18N
        ScrollDiagnosa.setViewportView(tbRincianDiagnosa);

        TabRincian.addTab("Per Diagnosa", ScrollDiagnosa);

        ScrollPasien.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollPasien.setName("ScrollPasien"); // NOI18N

        tbRincianPasien.setName("tbRincianPasien"); // NOI18N
        ScrollPasien.setViewportView(tbRincianPasien);

        TabRincian.addTab("Daftar Pasien", ScrollPasien);

        PanelAccor.add(TabRincian, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(45, 23));
        panelGlass5.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass5.add(ThnCari);

        jLabel8.setText("Periode :");
        jLabel8.setName("jLabel8"); // NOI18N
        jLabel8.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(jLabel8);

        CmbPeriode.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Bulanan", "Triwulan" }));
        CmbPeriode.setName("CmbPeriode"); // NOI18N
        CmbPeriode.setPreferredSize(new java.awt.Dimension(90, 23));
        CmbPeriode.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbPeriodeKeyPressed(evt);
            }
        });
        panelGlass5.add(CmbPeriode);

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

        BtnGrafik.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Bar Chart (copy).png"))); // NOI18N
        BtnGrafik.setMnemonic('G');
        BtnGrafik.setToolTipText("Alt+G");
        BtnGrafik.setName("BtnGrafik"); // NOI18N
        BtnGrafik.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnGrafik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGrafikActionPerformed(evt);
            }
        });
        BtnGrafik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnGrafikKeyPressed(evt);
            }
        });
        panelGlass5.add(BtnGrafik);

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
            if(tabModeIsolasi.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else{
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
                    String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                    if(pilihan==null){
                        pilihan="";
                    }
                    if(TabRincian.isVisible()==true){
                        if(TabRincian.getSelectedIndex()==0){
                            if(tabModeKriteria.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='4' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>RINCIAN PER KRITERIA PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Kelompok</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='168px'><b>Kriteria</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Jml.Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>% Dari Dikaji</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='364px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiPerKriteria.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='4' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>RINCIAN PER KRITERIA PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Kelompok</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='168px'><b>Kriteria</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Jml.Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>% Dari Dikaji</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='364px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiPerKriteria.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='4' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>RINCIAN PER KRITERIA PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Kelompok</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='168px'><b>Kriteria</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Jml.Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>% Dari Dikaji</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='364px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiPerKriteria.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"Kelompok\";\"Kriteria\";\"Jml.Pasien\";\"% Dari Dikaji\"\n");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("\"\n");
                                        }
                                        f = new File("RekapPasienIsolasiPerKriteria.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }else if(TabRincian.getSelectedIndex()==1){
                            if(tabModeDiagnosa.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='4' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>RINCIAN PER DIAGNOSA PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Diagnosa Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Jml.Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Masuk Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='84px'><b>Tetap Ruang Biasa</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeDiagnosa.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,3),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='404px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiPerDiagnosa.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='4' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>RINCIAN PER DIAGNOSA PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Diagnosa Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Jml.Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Masuk Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='84px'><b>Tetap Ruang Biasa</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeDiagnosa.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,3),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='404px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiPerDiagnosa.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='4' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>RINCIAN PER DIAGNOSA PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Diagnosa Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Jml.Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Masuk Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='84px'><b>Tetap Ruang Biasa</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeDiagnosa.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,3),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='404px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiPerDiagnosa.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"Diagnosa Isolasi\";\"Jml.Pasien\";\"Masuk Isolasi\";\"Tetap Ruang Biasa\"\n");
                                        for (i = 0; i < tabModeDiagnosa.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianDiagnosa.getValueAt(i,3),"")).append("\"\n");
                                        }
                                        f = new File("RekapPasienIsolasiPerDiagnosa.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }else if(TabRincian.getSelectedIndex()==2){
                            if(tabModePasien.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='8' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>DAFTAR PASIEN ISOLASI<br>PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>No.Rawat</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>No.R.M.</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='136px'><b>Nama Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Tgl.Masuk Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Jenis Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='144px'><b>Diagnosa Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Tgl.Keluar Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Lama (Hari)</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModePasien.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPasien.getValueAt(i,7),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='752px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiDaftarPasien.html");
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
                                                            append("<font size='2' face='Tahoma'>DAFTAR PASIEN ISOLASI<br>PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>No.Rawat</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>No.R.M.</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='136px'><b>Nama Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Tgl.Masuk Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Jenis Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='144px'><b>Diagnosa Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Tgl.Keluar Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Lama (Hari)</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModePasien.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPasien.getValueAt(i,7),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='752px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiDaftarPasien.wps");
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
                                                            append("<font size='2' face='Tahoma'>DAFTAR PASIEN ISOLASI<br>PERIODE ").append(namaperiode.toUpperCase()).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>No.Rawat</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>No.R.M.</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='136px'><b>Nama Pasien</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Tgl.Masuk Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>Jenis Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='144px'><b>Diagnosa Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Tgl.Keluar Isolasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='56px'><b>Lama (Hari)</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModePasien.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPasien.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPasien.getValueAt(i,7),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='752px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapPasienIsolasiDaftarPasien.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"No.Rawat\";\"No.R.M.\";\"Nama Pasien\";\"Tgl.Masuk Isolasi\";\"Jenis Isolasi\";\"Diagnosa Isolasi\";\"Tgl.Keluar Isolasi\";\"Lama (Hari)\"\n");
                                        for (i = 0; i < tabModePasien.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianPasien.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianPasien.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianPasien.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianPasien.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRincianPasien.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRincianPasien.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbRincianPasien.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbRincianPasien.getValueAt(i,7),"")).append("\"\n");
                                        }
                                        f = new File("RekapPasienIsolasiDaftarPasien.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }
                    }else{
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>TAHUN ").append(tahun+" ("+CmbPeriode.getSelectedItem().toString().toUpperCase()+")").append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Pasien Dikaji</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Masuk Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='84px'><b>Tetap Ruang Biasa</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Standar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Droplet</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Airborne</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Kontak+Droplet</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Airborne+Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Protective</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Keluar Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Rata-rata Lama (Hari)</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>% APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>% Cuci Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Tekanan Negatif</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Pintu Otomatis</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIsolasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIsolasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1118px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapPasienIsolasi.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>TAHUN ").append(tahun+" ("+CmbPeriode.getSelectedItem().toString().toUpperCase()+")").append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Pasien Dikaji</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Masuk Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='84px'><b>Tetap Ruang Biasa</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Standar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Droplet</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Airborne</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Kontak+Droplet</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Airborne+Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Protective</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Keluar Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Rata-rata Lama (Hari)</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>% APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>% Cuci Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Tekanan Negatif</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Pintu Otomatis</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIsolasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIsolasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1118px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapPasienIsolasi.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='17' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP PASIEN ISOLASI<br>TAHUN ").append(tahun+" ("+CmbPeriode.getSelectedItem().toString().toUpperCase()+")").append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Pasien Dikaji</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Masuk Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='84px'><b>Tetap Ruang Biasa</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Standar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='44px'><b>Droplet</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='48px'><b>Airborne</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>Kontak+Droplet</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='81px'><b>Airborne+Kontak</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Protective</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='64px'><b>Keluar Isolasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='96px'><b>Rata-rata Lama (Hari)</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>% APD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='68px'><b>% Cuci Tangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='80px'><b>% Tekanan Negatif</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='76px'><b>% Pintu Otomatis</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeIsolasi.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbIsolasi.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,14),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,15),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbIsolasi.getValueAt(i,16),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1118px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapPasienIsolasi.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Pasien Dikaji\";\"Masuk Isolasi\";\"Tetap Ruang Biasa\";\"Standar\";\"Kontak\";\"Droplet\";\"Airborne\";\"Kontak+Droplet\";\"Airborne+Kontak\";\"Protective\";\"Keluar Isolasi\";\"Rata-rata Lama (Hari)\";\"% APD\";\"% Cuci Tangan\";\"% Tekanan Negatif\";\"% Pintu Otomatis\"\n");
                                for (i = 0; i < tabModeIsolasi.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbIsolasi.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbIsolasi.getValueAt(i,16),"")).append("\"\n");
                                }
                                f = new File("RekapPasienIsolasi.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }
                this.setCursor(Cursor.getDefaultCursor());
            }
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnGrafikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGrafikActionPerformed
        if(ceksukses==false){
            if(tabModeIsolasi.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa dibuat grafik...!!!!");
            }else{
                DefaultCategoryDataset dcd;
                JFreeChart freeChart;
                CategoryPlot areagrafik;
                NumberAxis sumbuhari;
                LineAndShapeRenderer rendergaris;
                BarRenderer renderbatang;
                ChartFrame cf;
                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih grafik..!","Pilihan Grafik",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Grafik Jenis Isolasi","Grafik Lama Isolasi"},"Grafik Jenis Isolasi");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Grafik Jenis Isolasi":
                        dcd=new DefaultCategoryDataset();
                        for(i=0;i<tabModeIsolasi.getRowCount()-1;i++){
                            dcd.setValue(Integer.parseInt(tbIsolasi.getValueAt(i,4).toString()),"Standar",tbIsolasi.getValueAt(i,0).toString());
                            dcd.setValue(Integer.parseInt(tbIsolasi.getValueAt(i,5).toString()),"Kontak",tbIsolasi.getValueAt(i,0).toString());
                            dcd.setValue(Integer.parseInt(tbIsolasi.getValueAt(i,6).toString()),"Droplet",tbIsolasi.getValueAt(i,0).toString());
                            dcd.setValue(Integer.parseInt(tbIsolasi.getValueAt(i,7).toString()),"Airborne",tbIsolasi.getValueAt(i,0).toString());
                            dcd.setValue(Integer.parseInt(tbIsolasi.getValueAt(i,8).toString()),"Kontak+Droplet",tbIsolasi.getValueAt(i,0).toString());
                            dcd.setValue(Integer.parseInt(tbIsolasi.getValueAt(i,9).toString()),"Airborne+Kontak",tbIsolasi.getValueAt(i,0).toString());
                            dcd.setValue(Integer.parseInt(tbIsolasi.getValueAt(i,10).toString()),"Protective",tbIsolasi.getValueAt(i,0).toString());
                        }
                        freeChart=ChartFactory.createStackedBarChart("Grafik Jenis Isolasi Pasien","Periode","Jumlah Pasien",dcd,PlotOrientation.VERTICAL,true,true,false);
                        freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+tahun));
                        if(!TCari.getText().trim().equals("")){
                            freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                        }
                        freeChart.addSubtitle(new TextTitle("Jumlah pasien yang diputuskan masuk ruang isolasi menurut jenis isolasi",new Font("Tahoma",Font.PLAIN,11)));
                        areagrafik=freeChart.getCategoryPlot();
                        areagrafik.setBackgroundPaint(Color.WHITE);
                        areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                        renderbatang=(BarRenderer)areagrafik.getRenderer();
                        renderbatang.setShadowVisible(false);
                        renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0")));
                        renderbatang.setBaseItemLabelsVisible(true);
                        cf=new ChartFrame("Grafik Pasien Isolasi",freeChart);
                        cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                        cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                        cf.setLocationRelativeTo(internalFrame1);
                        cf.setAlwaysOnTop(true);
                        cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                        cf.setVisible(true);
                        break;
                    case "Grafik Lama Isolasi":
                        dcd=new DefaultCategoryDataset();
                        for(i=0;i<tabModeIsolasi.getRowCount()-1;i++){
                            if(tbIsolasi.getValueAt(i,12).toString().equals("-")){
                                dcd.setValue(null,"Rata-rata Lama Isolasi",tbIsolasi.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbIsolasi.getValueAt(i,12).toString()),"Rata-rata Lama Isolasi",tbIsolasi.getValueAt(i,0).toString());
                            }
                        }
                        freeChart=ChartFactory.createLineChart("Grafik Rata-rata Lama Isolasi","Periode","Hari",dcd,PlotOrientation.VERTICAL,true,true,false);
                        freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+tahun));
                        if(!TCari.getText().trim().equals("")){
                            freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                        }
                        freeChart.addSubtitle(new TextTitle("Lama isolasi = dari checklist masuk isolasi sampai checklist keluar isolasi, dihitung pada periode pasien keluar isolasi",new Font("Tahoma",Font.PLAIN,11)));
                        areagrafik=freeChart.getCategoryPlot();
                        areagrafik.setBackgroundPaint(Color.WHITE);
                        areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                        sumbuhari=(NumberAxis)areagrafik.getRangeAxis();
                        sumbuhari.setAutoRangeIncludesZero(true);
                        rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                        rendergaris.setSeriesPaint(0,new Color(0,0,0));
                        rendergaris.setSeriesStroke(0,new BasicStroke(3.0f));
                        rendergaris.setBaseShapesVisible(true);
                        rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                        rendergaris.setBaseItemLabelsVisible(true);
                        cf=new ChartFrame("Grafik Pasien Isolasi",freeChart);
                        cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                        cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                        cf.setLocationRelativeTo(internalFrame1);
                        cf.setAlwaysOnTop(true);
                        cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                        cf.setVisible(true);
                        break;
                }
            }
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }
    }//GEN-LAST:event_BtnGrafikActionPerformed

    private void BtnGrafikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnGrafikKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnGrafikActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnPrint);
        }
    }//GEN-LAST:event_BtnGrafikKeyPressed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnGrafik,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,ThnCari);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if((new File("./cache/rekappasienisolasimasuk"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekappasienisolasimasuk"+ThnCari.getSelectedItem()+".iyem")>60)){
            JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
            BtnAll.requestFocus();
        }else{
            runBackground(() ->tampil());
        }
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
            CmbPeriode.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        runBackground(() ->{
            unduhData();
            tampil();
        });
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnGrafik);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void CmbPeriodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbPeriodeKeyPressed
        Valid.pindah(evt,ThnCari,TCari);
    }//GEN-LAST:event_CmbPeriodeKeyPressed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbIsolasi.getSelectedRow()!= -1){
            isMenu();
            tampilRincian();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void tbIsolasiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbIsolasiMouseClicked
        if(tabModeIsolasi.getRowCount()!=0){
            try {
                isMenu();
                if(tbIsolasi.getSelectedRow()!= -1){
                    tampilRincian();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbIsolasiMouseClicked

    private void tbIsolasiKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbIsolasiKeyReleased
        if(tabModeIsolasi.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbIsolasi.getSelectedRow()!= -1){
                    tampilRincian();
                }
            }
        }
    }//GEN-LAST:event_tbIsolasiKeyReleased

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
            });
        }
    }//GEN-LAST:event_formWindowOpened

    private void TabRincianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRincianMouseClicked
        if(tbIsolasi.getSelectedRow()!= -1){
            tampilRincian();
        }
    }//GEN-LAST:event_TabRincianMouseClicked

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMRekapPasienIsolasi dialog = new RMRekapPasienIsolasi(new javax.swing.JFrame(), true);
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
    private widget.Button BtnGrafik;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.CekBox ChkAccor;
    private widget.ComboBox CmbPeriode;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.PanelBiasa PanelAccor;
    private widget.ScrollPane ScrollDiagnosa;
    private widget.ScrollPane ScrollIsolasi;
    private widget.ScrollPane ScrollKriteria;
    private widget.ScrollPane ScrollPasien;
    private widget.TextBox TCari;
    private widget.TabPane TabRincian;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbIsolasi;
    private widget.Table tbRincianDiagnosa;
    private widget.Table tbRincianKriteria;
    private widget.Table tbRincianPasien;
    // End of variables declaration//GEN-END:variables

    private void unduhData(){
        try{
            file=new File("./cache/rekappasienisolasimasuk"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select checklist_kriteria_masuk_isolasi.no_rawat,checklist_kriteria_masuk_isolasi.tanggal,checklist_kriteria_masuk_isolasi.airborne_tb,checklist_kriteria_masuk_isolasi.airborne_campak,checklist_kriteria_masuk_isolasi.airborne_varisela,checklist_kriteria_masuk_isolasi.airborne_zoster_diseminata,checklist_kriteria_masuk_isolasi.airborne_lainnya,checklist_kriteria_masuk_isolasi.droplet_covid19,checklist_kriteria_masuk_isolasi.droplet_influenza,checklist_kriteria_masuk_isolasi.droplet_difteri,checklist_kriteria_masuk_isolasi.droplet_pertusis,checklist_kriteria_masuk_isolasi.droplet_meningitis,checklist_kriteria_masuk_isolasi.droplet_lainnya,checklist_kriteria_masuk_isolasi.kontak_mdro,checklist_kriteria_masuk_isolasi.kontak_clostridium,checklist_kriteria_masuk_isolasi.kontak_scabies,checklist_kriteria_masuk_isolasi.kontak_luka_drainase,checklist_kriteria_masuk_isolasi.kontak_diare_infeksi,checklist_kriteria_masuk_isolasi.kontak_lainnya,checklist_kriteria_masuk_isolasi.kontak_erat,checklist_kriteria_masuk_isolasi.riwayat_perjalanan_wabah,checklist_kriteria_masuk_isolasi.riwayat_mdro,checklist_kriteria_masuk_isolasi.hasil_lab_radiologi_positif,checklist_kriteria_masuk_isolasi.gejala_klinis_menular,checklist_kriteria_masuk_isolasi.pasien_imunokompromis,checklist_kriteria_masuk_isolasi.ketersediaan_apd,checklist_kriteria_masuk_isolasi.fasilitas_cuci_tangan,checklist_kriteria_masuk_isolasi.tekanan_negatif_berfungsi,checklist_kriteria_masuk_isolasi.pintu_otomatis_berfungsi,checklist_kriteria_masuk_isolasi.indikasi_isolasi,checklist_kriteria_masuk_isolasi.jenis_isolasi,checklist_kriteria_masuk_isolasi.diagnosa_isolasi from checklist_kriteria_masuk_isolasi where checklist_kriteria_masuk_isolasi.no_rawat in (select checklist_kriteria_masuk_isolasi.no_rawat from checklist_kriteria_masuk_isolasi where checklist_kriteria_masuk_isolasi.tanggal between ? and ?) or checklist_kriteria_masuk_isolasi.no_rawat in (select checklist_kriteria_keluar_isolasi.no_rawat from checklist_kriteria_keluar_isolasi where checklist_kriteria_keluar_isolasi.tanggal between ? and ?) order by binary checklist_kriteria_masuk_isolasi.no_rawat,checklist_kriteria_masuk_isolasi.tanggal");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                ps.setString(3,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(4,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoRawat\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"AirborneTb\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"AirborneCampak\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"AirborneVarisela\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"AirborneZosterDiseminata\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"AirborneLainnya\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DropletCovid19\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DropletInfluenza\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DropletDifteri\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DropletPertusis\":\"").append(String.valueOf(rs.getString(11)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DropletMeningitis\":\"").append(String.valueOf(rs.getString(12)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DropletLainnya\":\"").append(String.valueOf(rs.getString(13)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KontakMdro\":\"").append(String.valueOf(rs.getString(14)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KontakClostridium\":\"").append(String.valueOf(rs.getString(15)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KontakScabies\":\"").append(String.valueOf(rs.getString(16)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KontakLukaDrainase\":\"").append(String.valueOf(rs.getString(17)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KontakDiareInfeksi\":\"").append(String.valueOf(rs.getString(18)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KontakLainnya\":\"").append(String.valueOf(rs.getString(19)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KontakErat\":\"").append(String.valueOf(rs.getString(20)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"RiwayatPerjalananWabah\":\"").append(String.valueOf(rs.getString(21)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"RiwayatMdro\":\"").append(String.valueOf(rs.getString(22)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"HasilLabRadiologiPositif\":\"").append(String.valueOf(rs.getString(23)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"GejalaKlinisMenular\":\"").append(String.valueOf(rs.getString(24)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PasienImunokompromis\":\"").append(String.valueOf(rs.getString(25)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KetersediaanApd\":\"").append(String.valueOf(rs.getString(26)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"FasilitasCuciTangan\":\"").append(String.valueOf(rs.getString(27)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"TekananNegatifBerfungsi\":\"").append(String.valueOf(rs.getString(28)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PintuOtomatisBerfungsi\":\"").append(String.valueOf(rs.getString(29)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"IndikasiIsolasi\":\"").append(String.valueOf(rs.getString(30)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"JenisIsolasi\":\"").append(String.valueOf(rs.getString(31)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"DiagnosaIsolasi\":\"").append(String.valueOf(rs.getString(32)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekappasienisolasimasuk\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/rekappasienisolasikeluar"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select checklist_kriteria_keluar_isolasi.no_rawat,checklist_kriteria_keluar_isolasi.tanggal,checklist_kriteria_keluar_isolasi.keputusan from checklist_kriteria_keluar_isolasi where checklist_kriteria_keluar_isolasi.no_rawat in (select checklist_kriteria_masuk_isolasi.no_rawat from checklist_kriteria_masuk_isolasi where checklist_kriteria_masuk_isolasi.tanggal between ? and ?) or checklist_kriteria_keluar_isolasi.no_rawat in (select checklist_kriteria_keluar_isolasi.no_rawat from checklist_kriteria_keluar_isolasi where checklist_kriteria_keluar_isolasi.tanggal between ? and ?) order by binary checklist_kriteria_keluar_isolasi.no_rawat,checklist_kriteria_keluar_isolasi.tanggal");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                ps.setString(3,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(4,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoRawat\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Keputusan\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekappasienisolasikeluar\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/rekappasienisolasiregistrasi"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select reg_periksa.no_rawat,reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat in (select checklist_kriteria_masuk_isolasi.no_rawat from checklist_kriteria_masuk_isolasi where checklist_kriteria_masuk_isolasi.tanggal between ? and ?) or reg_periksa.no_rawat in (select checklist_kriteria_keluar_isolasi.no_rawat from checklist_kriteria_keluar_isolasi where checklist_kriteria_keluar_isolasi.tanggal between ? and ?) order by binary reg_periksa.no_rawat");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                ps.setString(3,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(4,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoRawat\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NoRM\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekappasienisolasiregistrasi\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/rekappasienisolasipasien"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pasien.no_rkm_medis,pasien.nm_pasien from pasien where pasien.no_rkm_medis in (select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat in (select checklist_kriteria_masuk_isolasi.no_rawat from checklist_kriteria_masuk_isolasi where checklist_kriteria_masuk_isolasi.tanggal between ? and ?) or reg_periksa.no_rawat in (select checklist_kriteria_keluar_isolasi.no_rawat from checklist_kriteria_keluar_isolasi where checklist_kriteria_keluar_isolasi.tanggal between ? and ?)) order by binary pasien.no_rkm_medis");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                ps.setString(3,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(4,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoRM\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaPasien\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"rekappasienisolasipasien\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void bacaData() throws Exception{
        cari=TCari.getText().trim().toLowerCase();
        myObj = new FileReader("./cache/rekappasienisolasimasuk"+tahun+".iyem");
        root = mapper.readTree(myObj);
        datamasuk = root.path("rekappasienisolasimasuk");
        myObj.close();
        
        myObj = new FileReader("./cache/rekappasienisolasikeluar"+tahun+".iyem");
        root = mapper.readTree(myObj);
        datakeluar = root.path("rekappasienisolasikeluar");
        myObj.close();
        
        myObj = new FileReader("./cache/rekappasienisolasiregistrasi"+tahun+".iyem");
        root = mapper.readTree(myObj);
        dataregistrasi = root.path("rekappasienisolasiregistrasi");
        myObj.close();
        
        myObj = new FileReader("./cache/rekappasienisolasipasien"+tahun+".iyem");
        root = mapper.readTree(myObj);
        datapasien = root.path("rekappasienisolasipasien");
        myObj.close();
        root = null;

        cocokregistrasi=new boolean[dataregistrasi.size()];
        pasienregistrasi=new int[dataregistrasi.size()];
        for(i=0;i<dataregistrasi.size();i++){
            pasienregistrasi[i]=-1;
            awal=0;
            akhir=datapasien.size()-1;
            while(awal<=akhir){
                tengah=(awal+akhir)/2;
                banding=datapasien.get(tengah).path("NoRM").asText().compareTo(dataregistrasi.get(i).path("NoRM").asText());
                if(banding<0){
                    awal=tengah+1;
                }else if(banding>0){
                    akhir=tengah-1;
                }else{
                    pasienregistrasi[i]=tengah;
                    break;
                }
            }
            if(pasienregistrasi[i]>=0){
                cocokregistrasi[i]=cari.equals("")||dataregistrasi.get(i).path("NoRawat").asText().toLowerCase().contains(cari)||dataregistrasi.get(i).path("NoRM").asText().toLowerCase().contains(cari)||
                        datapasien.get(pasienregistrasi[i]).path("NamaPasien").asText().toLowerCase().contains(cari);
            }
        }

        registrasimasuk=new int[datamasuk.size()];
        indeksregistrasi=0;
        for(i=0;i<datamasuk.size();i++){
            while((indeksregistrasi<dataregistrasi.size())&&(dataregistrasi.get(indeksregistrasi).path("NoRawat").asText().compareTo(datamasuk.get(i).path("NoRawat").asText())<0)){
                indeksregistrasi++;
            }
            if((indeksregistrasi<dataregistrasi.size())&&dataregistrasi.get(indeksregistrasi).path("NoRawat").asText().equals(datamasuk.get(i).path("NoRawat").asText())&&(cocokregistrasi[indeksregistrasi]==true)){
                registrasimasuk[i]=indeksregistrasi;
            }else{
                registrasimasuk[i]=-1;
            }
        }

        registrasikeluar=new int[datakeluar.size()];
        indeksregistrasi=0;
        for(i=0;i<datakeluar.size();i++){
            while((indeksregistrasi<dataregistrasi.size())&&(dataregistrasi.get(indeksregistrasi).path("NoRawat").asText().compareTo(datakeluar.get(i).path("NoRawat").asText())<0)){
                indeksregistrasi++;
            }
            if((indeksregistrasi<dataregistrasi.size())&&dataregistrasi.get(indeksregistrasi).path("NoRawat").asText().equals(datakeluar.get(i).path("NoRawat").asText())&&(cocokregistrasi[indeksregistrasi]==true)){
                registrasikeluar[i]=indeksregistrasi;
            }else{
                registrasikeluar[i]=-1;
            }
        }

        awalepisode=new int[datamasuk.size()];
        akhirepisode=new int[datamasuk.size()];
        jumlahepisode=0;
        mulaiepisode=-1;
        indeksmasuk=0;
        indekskeluar=0;
        nomor="";
        while((indeksmasuk<datamasuk.size())||(indekskeluar<datakeluar.size())){
            if(indekskeluar>=datakeluar.size()){
                banding=-1;
            }else if(indeksmasuk>=datamasuk.size()){
                banding=1;
            }else{
                banding=datamasuk.get(indeksmasuk).path("NoRawat").asText().compareTo(datakeluar.get(indekskeluar).path("NoRawat").asText());
                if(banding==0){
                    banding=datamasuk.get(indeksmasuk).path("Tanggal").asText().compareTo(datakeluar.get(indekskeluar).path("Tanggal").asText());
                }
            }
            if(banding<=0){
                if(!datamasuk.get(indeksmasuk).path("NoRawat").asText().equals(nomor)){
                    if(mulaiepisode>=0){
                        awalepisode[jumlahepisode]=mulaiepisode;
                        akhirepisode[jumlahepisode]=-1;
                        jumlahepisode++;
                    }
                    mulaiepisode=-1;
                    nomor=datamasuk.get(indeksmasuk).path("NoRawat").asText();
                }
                if((mulaiepisode<0)&&datamasuk.get(indeksmasuk).path("IndikasiIsolasi").asText().equals("Masuk Di Ruangan Isolasi")){
                    mulaiepisode=indeksmasuk;
                }
                indeksmasuk++;
            }else{
                if(!datakeluar.get(indekskeluar).path("NoRawat").asText().equals(nomor)){
                    if(mulaiepisode>=0){
                        awalepisode[jumlahepisode]=mulaiepisode;
                        akhirepisode[jumlahepisode]=-1;
                        jumlahepisode++;
                    }
                    mulaiepisode=-1;
                    nomor=datakeluar.get(indekskeluar).path("NoRawat").asText();
                }
                if((mulaiepisode>=0)&&datakeluar.get(indekskeluar).path("Keputusan").asText().equals("Keluar Isolasi")){
                    awalepisode[jumlahepisode]=mulaiepisode;
                    akhirepisode[jumlahepisode]=indekskeluar;
                    jumlahepisode++;
                    mulaiepisode=-1;
                }
                indekskeluar++;
            }
        }
        if(mulaiepisode>=0){
            awalepisode[jumlahepisode]=mulaiepisode;
            akhirepisode[jumlahepisode]=-1;
            jumlahepisode++;
        }
    }

    private void kosongkanData(){
        datamasuk=null;
        datakeluar=null;
        dataregistrasi=null;
        datapasien=null;
        cocokregistrasi=null;
        pasienregistrasi=null;
        registrasimasuk=null;
        registrasikeluar=null;
        awalepisode=null;
        akhirepisode=null;
        dikaji=null;
        masuk=null;
        tetap=null;
        keluar=null;
        jumlahlama=null;
        lamadetik=null;
        jumlahkesiapan=null;
        apd=null;
        cucitangan=null;
        tekanannegatif=null;
        pintuotomatis=null;
        jenisisolasi=null;
        tandadikaji=null;
        tandamasuk=null;
        tandatetap=null;
        tandakeluar=null;
        tandajenis=null;
        jumlahkriteria=null;
        tandakriteria=null;
        daftardiagnosa=null;
        jumlahpasiendiagnosa=null;
        masukdiagnosa=null;
        tetapdiagnosa=null;
        tandapasiendiagnosa=null;
        tandamasukdiagnosa=null;
        tandatetapdiagnosa=null;
        urutan=null;
    }

    private void tampil(){
        Valid.tabelKosong(tabModeIsolasi);
        Valid.tabelKosong(tabModeKriteria);
        Valid.tabelKosong(tabModeDiagnosa);
        Valid.tabelKosong(tabModePasien);
        tahun=ThnCari.getSelectedItem().toString();
        try{
            bacaData();
            dikaji=new int[13];
            masuk=new int[13];
            tetap=new int[13];
            keluar=new int[13];
            jumlahlama=new int[13];
            jumlahkesiapan=new int[13];
            apd=new int[13];
            cucitangan=new int[13];
            tekanannegatif=new int[13];
            pintuotomatis=new int[13];
            tandadikaji=new int[13];
            tandamasuk=new int[13];
            tandatetap=new int[13];
            tandakeluar=new int[13];
            lamadetik=new long[13];
            jenisisolasi=new int[13][8];
            tandajenis=new int[13][8];
            nomorpasien=0;
            nomor="";
            for(i=0;i<datamasuk.size();i++){
                if((registrasimasuk[i]>=0)&&datamasuk.get(i).path("Tanggal").asText().startsWith(tahun)){
                    if(!datamasuk.get(i).path("NoRawat").asText().equals(nomor)){
                        nomor=datamasuk.get(i).path("NoRawat").asText();
                        nomorpasien++;
                    }
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(datamasuk.get(i).path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(datamasuk.get(i).path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    if(tandadikaji[periode]!=nomorpasien){
                        dikaji[periode]++;
                        tandadikaji[periode]=nomorpasien;
                    }
                    if(tandadikaji[0]!=nomorpasien){
                        dikaji[0]++;
                        tandadikaji[0]=nomorpasien;
                    }
                    if(datamasuk.get(i).path("IndikasiIsolasi").asText().equals("Masuk Di Ruangan Isolasi")){
                        if(tandamasuk[periode]!=nomorpasien){
                            masuk[periode]++;
                            tandamasuk[periode]=nomorpasien;
                        }
                        if(tandamasuk[0]!=nomorpasien){
                            masuk[0]++;
                            tandamasuk[0]=nomorpasien;
                        }
                        if(datamasuk.get(i).path("JenisIsolasi").asText().equals("Standar")){
                            jenis=1;
                        }else if(datamasuk.get(i).path("JenisIsolasi").asText().equals("Kontak")){
                            jenis=2;
                        }else if(datamasuk.get(i).path("JenisIsolasi").asText().equals("Droplet")){
                            jenis=3;
                        }else if(datamasuk.get(i).path("JenisIsolasi").asText().equals("Airborne")){
                            jenis=4;
                        }else if(datamasuk.get(i).path("JenisIsolasi").asText().equals("Kontak+Droplet")){
                            jenis=5;
                        }else if(datamasuk.get(i).path("JenisIsolasi").asText().equals("Airborne+Kontak")){
                            jenis=6;
                        }else if(datamasuk.get(i).path("JenisIsolasi").asText().equals("Protective")){
                            jenis=7;
                        }else{
                            jenis=0;
                        }
                        if(jenis>0){
                            if(tandajenis[periode][jenis]!=nomorpasien){
                                jenisisolasi[periode][jenis]++;
                                tandajenis[periode][jenis]=nomorpasien;
                            }
                            if(tandajenis[0][jenis]!=nomorpasien){
                                jenisisolasi[0][jenis]++;
                                tandajenis[0][jenis]=nomorpasien;
                            }
                        }
                        jumlahkesiapan[periode]++;
                        jumlahkesiapan[0]++;
                        if(datamasuk.get(i).path("KetersediaanApd").asText().equals("Ya")){
                            apd[periode]++;
                            apd[0]++;
                        }
                        if(datamasuk.get(i).path("FasilitasCuciTangan").asText().equals("Ya")){
                            cucitangan[periode]++;
                            cucitangan[0]++;
                        }
                        if(datamasuk.get(i).path("TekananNegatifBerfungsi").asText().equals("Ya")){
                            tekanannegatif[periode]++;
                            tekanannegatif[0]++;
                        }
                        if(datamasuk.get(i).path("PintuOtomatisBerfungsi").asText().equals("Ya")){
                            pintuotomatis[periode]++;
                            pintuotomatis[0]++;
                        }
                    }else if(datamasuk.get(i).path("IndikasiIsolasi").asText().equals("Tetap Di Ruangan Biasa")){
                        if(tandatetap[periode]!=nomorpasien){
                            tetap[periode]++;
                            tandatetap[periode]=nomorpasien;
                        }
                        if(tandatetap[0]!=nomorpasien){
                            tetap[0]++;
                            tandatetap[0]=nomorpasien;
                        }
                    }
                }
            }
            nomorpasien=0;
            nomor="";
            for(i=0;i<datakeluar.size();i++){
                if((registrasikeluar[i]>=0)&&datakeluar.get(i).path("Tanggal").asText().startsWith(tahun)&&datakeluar.get(i).path("Keputusan").asText().equals("Keluar Isolasi")){
                    if(!datakeluar.get(i).path("NoRawat").asText().equals(nomor)){
                        nomor=datakeluar.get(i).path("NoRawat").asText();
                        nomorpasien++;
                    }
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(datakeluar.get(i).path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(datakeluar.get(i).path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    if(tandakeluar[periode]!=nomorpasien){
                        keluar[periode]++;
                        tandakeluar[periode]=nomorpasien;
                    }
                    if(tandakeluar[0]!=nomorpasien){
                        keluar[0]++;
                        tandakeluar[0]=nomorpasien;
                    }
                }
            }
            for(i=0;i<jumlahepisode;i++){
                if((akhirepisode[i]>=0)&&(registrasikeluar[akhirepisode[i]]>=0)&&datakeluar.get(akhirepisode[i]).path("Tanggal").asText().startsWith(tahun)){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(datakeluar.get(akhirepisode[i]).path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(datakeluar.get(akhirepisode[i]).path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    jumlahlama[periode]++;
                    jumlahlama[0]++;
                    lamadetik[periode]=lamadetik[periode]+Duration.between(LocalDateTime.parse(datamasuk.get(awalepisode[i]).path("Tanggal").asText().replace(" ","T")),LocalDateTime.parse(datakeluar.get(akhirepisode[i]).path("Tanggal").asText().replace(" ","T"))).getSeconds();
                    lamadetik[0]=lamadetik[0]+Duration.between(LocalDateTime.parse(datamasuk.get(awalepisode[i]).path("Tanggal").asText().replace(" ","T")),LocalDateTime.parse(datakeluar.get(akhirepisode[i]).path("Tanggal").asText().replace(" ","T"))).getSeconds();
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if((dikaji[i]>0)||(keluar[i]>0)){
                        tabModeIsolasi.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(tahun),i).format(formatbulan),""+dikaji[i],""+masuk[i],""+tetap[i],""+jenisisolasi[i][1],""+jenisisolasi[i][2],
                            ""+jenisisolasi[i][3],""+jenisisolasi[i][4],""+jenisisolasi[i][5],""+jenisisolasi[i][6],""+jenisisolasi[i][7],""+keluar[i],
                            (jumlahlama[i]==0?"-":""+(Math.round(lamadetik[i]/(jumlahlama[i]*8640.0))/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(apd[i]*1000.0/jumlahkesiapan[i])/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(cucitangan[i]*1000.0/jumlahkesiapan[i])/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(tekanannegatif[i]*1000.0/jumlahkesiapan[i])/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(pintuotomatis[i]*1000.0/jumlahkesiapan[i])/10.0))
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if((dikaji[i]>0)||(keluar[i]>0)){
                        tabModeIsolasi.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+tahun,""+dikaji[i],""+masuk[i],""+tetap[i],""+jenisisolasi[i][1],""+jenisisolasi[i][2],
                            ""+jenisisolasi[i][3],""+jenisisolasi[i][4],""+jenisisolasi[i][5],""+jenisisolasi[i][6],""+jenisisolasi[i][7],""+keluar[i],
                            (jumlahlama[i]==0?"-":""+(Math.round(lamadetik[i]/(jumlahlama[i]*8640.0))/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(apd[i]*1000.0/jumlahkesiapan[i])/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(cucitangan[i]*1000.0/jumlahkesiapan[i])/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(tekanannegatif[i]*1000.0/jumlahkesiapan[i])/10.0)),
                            (jumlahkesiapan[i]==0?"-":""+(Math.round(pintuotomatis[i]*1000.0/jumlahkesiapan[i])/10.0))
                        });
                    }
                }
            }
            if((dikaji[0]>0)||(keluar[0]>0)){
                tabModeIsolasi.addRow(new Object[]{
                    "Total :",""+dikaji[0],""+masuk[0],""+tetap[0],""+jenisisolasi[0][1],""+jenisisolasi[0][2],""+jenisisolasi[0][3],""+jenisisolasi[0][4],
                    ""+jenisisolasi[0][5],""+jenisisolasi[0][6],""+jenisisolasi[0][7],""+keluar[0],
                    (jumlahlama[0]==0?"-":""+(Math.round(lamadetik[0]/(jumlahlama[0]*8640.0))/10.0)),
                    (jumlahkesiapan[0]==0?"-":""+(Math.round(apd[0]*1000.0/jumlahkesiapan[0])/10.0)),
                    (jumlahkesiapan[0]==0?"-":""+(Math.round(cucitangan[0]*1000.0/jumlahkesiapan[0])/10.0)),
                    (jumlahkesiapan[0]==0?"-":""+(Math.round(tekanannegatif[0]*1000.0/jumlahkesiapan[0])/10.0)),
                    (jumlahkesiapan[0]==0?"-":""+(Math.round(pintuotomatis[0]*1000.0/jumlahkesiapan[0])/10.0))
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeIsolasi.getRowCount()>0?tabModeIsolasi.getRowCount()-1:0));
    }

    private void tampilRincian(){
        Valid.tabelKosong(tabModeKriteria);
        Valid.tabelKosong(tabModeDiagnosa);
        Valid.tabelKosong(tabModePasien);
        if((ceksukses==false)&&(TabRincian.isVisible()==true)){
            namaperiode=tbIsolasi.getValueAt(tbIsolasi.getSelectedRow(),0).toString();
            tahun=tbIsolasi.getValueAt(0,0).toString().substring(tbIsolasi.getValueAt(0,0).toString().lastIndexOf(" ")+1);
            if(namaperiode.equals("Total :")){
                periodeawal=tahun+"-01-01 00:00:00";
                periodeakhir=tahun+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            if(TabRincian.getSelectedIndex()==0){
                try{
                    bacaData();
                    jumlahkriteria=new int[23];
                    tandakriteria=new int[23];
                    dikaji=new int[1];
                    tandadikaji=new int[1];
                    nomorpasien=0;
                    nomor="";
                    for(i=0;i<datamasuk.size();i++){
                        if((registrasimasuk[i]>=0)&&(datamasuk.get(i).path("Tanggal").asText().compareTo(periodeawal)>=0)&&(datamasuk.get(i).path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            if(!datamasuk.get(i).path("NoRawat").asText().equals(nomor)){
                                nomor=datamasuk.get(i).path("NoRawat").asText();
                                nomorpasien++;
                            }
                            if(tandadikaji[0]!=nomorpasien){
                                dikaji[0]++;
                                tandadikaji[0]=nomorpasien;
                            }
                            if(datamasuk.get(i).path("AirborneTb").asText().equals("Ya")){
                                if(tandakriteria[0]!=nomorpasien){
                                    jumlahkriteria[0]++;
                                    tandakriteria[0]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("AirborneCampak").asText().equals("Ya")){
                                if(tandakriteria[1]!=nomorpasien){
                                    jumlahkriteria[1]++;
                                    tandakriteria[1]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("AirborneVarisela").asText().equals("Ya")){
                                if(tandakriteria[2]!=nomorpasien){
                                    jumlahkriteria[2]++;
                                    tandakriteria[2]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("AirborneZosterDiseminata").asText().equals("Ya")){
                                if(tandakriteria[3]!=nomorpasien){
                                    jumlahkriteria[3]++;
                                    tandakriteria[3]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("AirborneLainnya").asText().equals("Ya")){
                                if(tandakriteria[4]!=nomorpasien){
                                    jumlahkriteria[4]++;
                                    tandakriteria[4]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("DropletCovid19").asText().equals("Ya")){
                                if(tandakriteria[5]!=nomorpasien){
                                    jumlahkriteria[5]++;
                                    tandakriteria[5]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("DropletInfluenza").asText().equals("Ya")){
                                if(tandakriteria[6]!=nomorpasien){
                                    jumlahkriteria[6]++;
                                    tandakriteria[6]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("DropletDifteri").asText().equals("Ya")){
                                if(tandakriteria[7]!=nomorpasien){
                                    jumlahkriteria[7]++;
                                    tandakriteria[7]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("DropletPertusis").asText().equals("Ya")){
                                if(tandakriteria[8]!=nomorpasien){
                                    jumlahkriteria[8]++;
                                    tandakriteria[8]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("DropletMeningitis").asText().equals("Ya")){
                                if(tandakriteria[9]!=nomorpasien){
                                    jumlahkriteria[9]++;
                                    tandakriteria[9]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("DropletLainnya").asText().equals("Ya")){
                                if(tandakriteria[10]!=nomorpasien){
                                    jumlahkriteria[10]++;
                                    tandakriteria[10]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("KontakMdro").asText().equals("Ya")){
                                if(tandakriteria[11]!=nomorpasien){
                                    jumlahkriteria[11]++;
                                    tandakriteria[11]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("KontakClostridium").asText().equals("Ya")){
                                if(tandakriteria[12]!=nomorpasien){
                                    jumlahkriteria[12]++;
                                    tandakriteria[12]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("KontakScabies").asText().equals("Ya")){
                                if(tandakriteria[13]!=nomorpasien){
                                    jumlahkriteria[13]++;
                                    tandakriteria[13]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("KontakLukaDrainase").asText().equals("Ya")){
                                if(tandakriteria[14]!=nomorpasien){
                                    jumlahkriteria[14]++;
                                    tandakriteria[14]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("KontakDiareInfeksi").asText().equals("Ya")){
                                if(tandakriteria[15]!=nomorpasien){
                                    jumlahkriteria[15]++;
                                    tandakriteria[15]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("KontakLainnya").asText().equals("Ya")){
                                if(tandakriteria[16]!=nomorpasien){
                                    jumlahkriteria[16]++;
                                    tandakriteria[16]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("KontakErat").asText().equals("Ya")){
                                if(tandakriteria[17]!=nomorpasien){
                                    jumlahkriteria[17]++;
                                    tandakriteria[17]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("RiwayatPerjalananWabah").asText().equals("Ya")){
                                if(tandakriteria[18]!=nomorpasien){
                                    jumlahkriteria[18]++;
                                    tandakriteria[18]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("RiwayatMdro").asText().equals("Ya")){
                                if(tandakriteria[19]!=nomorpasien){
                                    jumlahkriteria[19]++;
                                    tandakriteria[19]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("HasilLabRadiologiPositif").asText().equals("Ya")){
                                if(tandakriteria[20]!=nomorpasien){
                                    jumlahkriteria[20]++;
                                    tandakriteria[20]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("GejalaKlinisMenular").asText().equals("Ya")){
                                if(tandakriteria[21]!=nomorpasien){
                                    jumlahkriteria[21]++;
                                    tandakriteria[21]=nomorpasien;
                                }
                            }
                            if(datamasuk.get(i).path("PasienImunokompromis").asText().equals("Ya")){
                                if(tandakriteria[22]!=nomorpasien){
                                    jumlahkriteria[22]++;
                                    tandakriteria[22]=nomorpasien;
                                }
                            }
                        }
                    }
                    if(jumlahkriteria[0]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Airborne","TB Paru Aktif/Suspek",""+jumlahkriteria[0],(Math.round(jumlahkriteria[0]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[1]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Airborne","Campak",""+jumlahkriteria[1],(Math.round(jumlahkriteria[1]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[2]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Airborne","Varisela",""+jumlahkriteria[2],(Math.round(jumlahkriteria[2]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[3]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Airborne","Herpes Zoster Diseminata",""+jumlahkriteria[3],(Math.round(jumlahkriteria[3]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[4]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Airborne","Airborne Lainnya",""+jumlahkriteria[4],(Math.round(jumlahkriteria[4]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[5]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Droplet","COVID-19",""+jumlahkriteria[5],(Math.round(jumlahkriteria[5]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[6]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Droplet","Influenza",""+jumlahkriteria[6],(Math.round(jumlahkriteria[6]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[7]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Droplet","Difteri",""+jumlahkriteria[7],(Math.round(jumlahkriteria[7]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[8]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Droplet","Pertusis",""+jumlahkriteria[8],(Math.round(jumlahkriteria[8]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[9]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Droplet","Meningitis",""+jumlahkriteria[9],(Math.round(jumlahkriteria[9]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[10]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Droplet","Droplet Lainnya",""+jumlahkriteria[10],(Math.round(jumlahkriteria[10]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[11]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Kontak","MDRO (MRSA/VRE/CRE/ESBL)",""+jumlahkriteria[11],(Math.round(jumlahkriteria[11]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[12]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Kontak","Clostridioides Difficile",""+jumlahkriteria[12],(Math.round(jumlahkriteria[12]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[13]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Kontak","Skabies",""+jumlahkriteria[13],(Math.round(jumlahkriteria[13]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[14]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Kontak","Luka Dengan Drainase",""+jumlahkriteria[14],(Math.round(jumlahkriteria[14]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[15]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Kontak","Diare Infeksius",""+jumlahkriteria[15],(Math.round(jumlahkriteria[15]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[16]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Kontak","Kontak Lainnya",""+jumlahkriteria[16],(Math.round(jumlahkriteria[16]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[17]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Faktor Risiko","Kontak Erat",""+jumlahkriteria[17],(Math.round(jumlahkriteria[17]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[18]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Faktor Risiko","Riwayat Daerah Wabah",""+jumlahkriteria[18],(Math.round(jumlahkriteria[18]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[19]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Faktor Risiko","Riwayat MDRO",""+jumlahkriteria[19],(Math.round(jumlahkriteria[19]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[20]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Faktor Risiko","Hasil Lab & Rontgen Positif",""+jumlahkriteria[20],(Math.round(jumlahkriteria[20]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[21]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Faktor Risiko","Gejala Klinis Infeksi Menular",""+jumlahkriteria[21],(Math.round(jumlahkriteria[21]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(jumlahkriteria[22]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Faktor Risiko","Imunokompromis Berat",""+jumlahkriteria[22],(Math.round(jumlahkriteria[22]*1000.0/dikaji[0])/10.0)+""
                        });
                    }
                    if(dikaji[0]>0){
                        tabModeKriteria.addRow(new Object[]{
                            "Total :","Pasien Dikaji",""+dikaji[0],""
                        });
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    root = null;
                    kosongkanData();
                }
            }else if(TabRincian.getSelectedIndex()==1){
                try{
                    bacaData();
                    daftardiagnosa=new String[datamasuk.size()];
                    jumlahdiagnosa=0;
                    for(i=0;i<datamasuk.size();i++){
                        if((registrasimasuk[i]>=0)&&(datamasuk.get(i).path("Tanggal").asText().compareTo(periodeawal)>=0)&&(datamasuk.get(i).path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            daftardiagnosa[jumlahdiagnosa]=datamasuk.get(i).path("DiagnosaIsolasi").asText();
                            jumlahdiagnosa++;
                        }
                    }
                    Arrays.sort(daftardiagnosa,0,jumlahdiagnosa,String.CASE_INSENSITIVE_ORDER);
                    jumlahkelompok=0;
                    for(i=0;i<jumlahdiagnosa;i++){
                        if((jumlahkelompok==0)||(daftardiagnosa[i].equalsIgnoreCase(daftardiagnosa[jumlahkelompok-1])==false)){
                            daftardiagnosa[jumlahkelompok]=daftardiagnosa[i];
                            jumlahkelompok++;
                        }
                    }
                    jumlahpasiendiagnosa=new int[jumlahkelompok];
                    masukdiagnosa=new int[jumlahkelompok];
                    tetapdiagnosa=new int[jumlahkelompok];
                    tandapasiendiagnosa=new int[jumlahkelompok];
                    tandamasukdiagnosa=new int[jumlahkelompok];
                    tandatetapdiagnosa=new int[jumlahkelompok];
                    nomorpasien=0;
                    nomor="";
                    for(i=0;i<datamasuk.size();i++){
                        if((registrasimasuk[i]>=0)&&(datamasuk.get(i).path("Tanggal").asText().compareTo(periodeawal)>=0)&&(datamasuk.get(i).path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            if(!datamasuk.get(i).path("NoRawat").asText().equals(nomor)){
                                nomor=datamasuk.get(i).path("NoRawat").asText();
                                nomorpasien++;
                            }
                            kelompok=Arrays.binarySearch(daftardiagnosa,0,jumlahkelompok,datamasuk.get(i).path("DiagnosaIsolasi").asText(),String.CASE_INSENSITIVE_ORDER);
                            if(tandapasiendiagnosa[kelompok]!=nomorpasien){
                                jumlahpasiendiagnosa[kelompok]++;
                                tandapasiendiagnosa[kelompok]=nomorpasien;
                            }
                            if(datamasuk.get(i).path("IndikasiIsolasi").asText().equals("Masuk Di Ruangan Isolasi")){
                                if(tandamasukdiagnosa[kelompok]!=nomorpasien){
                                    masukdiagnosa[kelompok]++;
                                    tandamasukdiagnosa[kelompok]=nomorpasien;
                                }
                            }else if(datamasuk.get(i).path("IndikasiIsolasi").asText().equals("Tetap Di Ruangan Biasa")){
                                if(tandatetapdiagnosa[kelompok]!=nomorpasien){
                                    tetapdiagnosa[kelompok]++;
                                    tandatetapdiagnosa[kelompok]=nomorpasien;
                                }
                            }
                        }
                    }
                    urutan=new Integer[jumlahkelompok];
                    for(i=0;i<jumlahkelompok;i++){
                        urutan[i]=i;
                    }
                    Arrays.sort(urutan,(diagnosa1,diagnosa2)->{
                        banding=jumlahpasiendiagnosa[diagnosa2]-jumlahpasiendiagnosa[diagnosa1];
                        if(banding==0){
                            banding=diagnosa1-diagnosa2;
                        }
                        return banding;
                    });
                    for(i=0;i<jumlahkelompok;i++){
                        tabModeDiagnosa.addRow(new Object[]{
                            daftardiagnosa[urutan[i]],""+jumlahpasiendiagnosa[urutan[i]],""+masukdiagnosa[urutan[i]],""+tetapdiagnosa[urutan[i]]
                        });
                    }
                    if(jumlahkelompok>0){
                        i=tbIsolasi.getSelectedRow();
                        tabModeDiagnosa.addRow(new Object[]{
                            "Total :",tbIsolasi.getValueAt(i,1),tbIsolasi.getValueAt(i,2),tbIsolasi.getValueAt(i,3)
                        });
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    root = null;
                    kosongkanData();
                }
            }else if(TabRincian.getSelectedIndex()==2){
                try{
                    bacaData();
                    urutan=new Integer[jumlahepisode];
                    jumlahkelompok=0;
                    for(i=0;i<jumlahepisode;i++){
                        if((registrasimasuk[awalepisode[i]]>=0)&&(datamasuk.get(awalepisode[i]).path("Tanggal").asText().compareTo(periodeawal)>=0)&&(datamasuk.get(awalepisode[i]).path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            urutan[jumlahkelompok]=i;
                            jumlahkelompok++;
                        }
                    }
                    Arrays.sort(urutan,0,jumlahkelompok,(episode1,episode2)->{
                        banding=datamasuk.get(awalepisode[episode1]).path("Tanggal").asText().compareTo(datamasuk.get(awalepisode[episode2]).path("Tanggal").asText());
                        if(banding==0){
                            banding=episode1-episode2;
                        }
                        return banding;
                    });
                    for(i=0;i<jumlahkelompok;i++){
                        if(akhirepisode[urutan[i]]>=0){
                            tabModePasien.addRow(new Object[]{
                                datamasuk.get(awalepisode[urutan[i]]).path("NoRawat").asText(),dataregistrasi.get(registrasimasuk[awalepisode[urutan[i]]]).path("NoRM").asText(),
                                datapasien.get(pasienregistrasi[registrasimasuk[awalepisode[urutan[i]]]]).path("NamaPasien").asText(),datamasuk.get(awalepisode[urutan[i]]).path("Tanggal").asText(),
                                datamasuk.get(awalepisode[urutan[i]]).path("JenisIsolasi").asText(),datamasuk.get(awalepisode[urutan[i]]).path("DiagnosaIsolasi").asText(),
                                datakeluar.get(akhirepisode[urutan[i]]).path("Tanggal").asText(),
                                ""+(Math.round(Duration.between(LocalDateTime.parse(datamasuk.get(awalepisode[urutan[i]]).path("Tanggal").asText().replace(" ","T")),LocalDateTime.parse(datakeluar.get(akhirepisode[urutan[i]]).path("Tanggal").asText().replace(" ","T"))).getSeconds()/8640.0)/10.0)
                            });
                        }else{
                            tabModePasien.addRow(new Object[]{
                                datamasuk.get(awalepisode[urutan[i]]).path("NoRawat").asText(),dataregistrasi.get(registrasimasuk[awalepisode[urutan[i]]]).path("NoRM").asText(),
                                datapasien.get(pasienregistrasi[registrasimasuk[awalepisode[urutan[i]]]]).path("NamaPasien").asText(),datamasuk.get(awalepisode[urutan[i]]).path("Tanggal").asText(),
                                datamasuk.get(awalepisode[urutan[i]]).path("JenisIsolasi").asText(),datamasuk.get(awalepisode[urutan[i]]).path("DiagnosaIsolasi").asText(),"-","-"
                            });
                        }
                    }
                    if(jumlahkelompok>0){
                        tabModePasien.addRow(new Object[]{
                            "Total :",jumlahkelompok+" pasien","","","","","",""
                        });
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    root = null;
                    kosongkanData();
                }
            }
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(590,HEIGHT));
            TabRincian.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            TabRincian.setVisible(false);
            Valid.tabelKosong(tabModeKriteria);
            Valid.tabelKosong(tabModeDiagnosa);
            Valid.tabelKosong(tabModePasien);
            ChkAccor.setVisible(true);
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
