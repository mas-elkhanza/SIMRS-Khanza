package kepegawaian;

import fungsi.WarnaTable;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.ImageIcon;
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
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.sql.Date;
import java.text.DecimalFormat;
import org.jfree.chart.axis.AxisLocation;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.NumberTickUnit;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.title.TextTitle;

/**
 *
 * @author perpustakaan
 */
public final class SKPRekapKepatuhanPetugas extends javax.swing.JDialog {
    private final DefaultTableModel tabModeKepatuhan,tabModeKriteria,tabModeJabatan,tabModeDepartemen,tabModePetugas,tabModeBelum,tabModeINM;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private sekuel Sequel=new sekuel();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,triwulan=0;
    private String namaperiode="",periodeawal="",periodeakhir="";
    private YearMonth bulanawal;
    private final DateTimeFormatter formatbulan=DateTimeFormatter.ofPattern("MMMM yyyy",Locale.forLanguageTag("id"));
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private SKPCariPenilaianPegawai caripengkajian;

    /** Creates new form SKPRekapKepatuhanPetugas
     * @param parent
     * @param modal */
    public SKPRekapKepatuhanPetugas(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeKepatuhan=new DefaultTableModel(null,new Object[]{
                "Periode","Observasi","Petugas","SKP 1","% SKP 1","SKP 2","% SKP 2","SKP 3","% SKP 3","SKP 4","% SKP 4","SKP 5","% SKP 5","SKP 6","% SKP 6"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbKepatuhan.setModel(tabModeKepatuhan);
        tbKepatuhan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKepatuhan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbKepatuhan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(55);
            }else if(i==3){
                column.setPreferredWidth(60);
            }else if(i==4){
                column.setPreferredWidth(55);
            }else if(i==5){
                column.setPreferredWidth(60);
            }else if(i==6){
                column.setPreferredWidth(55);
            }else if(i==7){
                column.setPreferredWidth(60);
            }else if(i==8){
                column.setPreferredWidth(55);
            }else if(i==9){
                column.setPreferredWidth(60);
            }else if(i==10){
                column.setPreferredWidth(55);
            }else if(i==11){
                column.setPreferredWidth(60);
            }else if(i==12){
                column.setPreferredWidth(55);
            }else if(i==13){
                column.setPreferredWidth(60);
            }else if(i==14){
                column.setPreferredWidth(55);
            }
        }
        tbKepatuhan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeKriteria=new DefaultTableModel(null,new Object[]{
                "SKP","Kriteria","Dinilai","Ya","Tidak","%"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianKriteria.setModel(tabModeKriteria);
        tbRincianKriteria.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianKriteria.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbRincianKriteria.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(350);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(40);
            }else if(i==4){
                column.setPreferredWidth(40);
            }else if(i==5){
                column.setPreferredWidth(45);
            }
        }
        tbRincianKriteria.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeJabatan=new DefaultTableModel(null,new Object[]{
                "Jabatan","Observasi","SKP 1","% SKP 1","SKP 2","% SKP 2","SKP 3","% SKP 3","SKP 4","% SKP 4","SKP 5","% SKP 5","SKP 6","% SKP 6"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianJabatan.setModel(tabModeJabatan);
        tbRincianJabatan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianJabatan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbRincianJabatan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(60);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(55);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(55);
            }else if(i==6){
                column.setPreferredWidth(50);
            }else if(i==7){
                column.setPreferredWidth(55);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(50);
            }else if(i==11){
                column.setPreferredWidth(55);
            }else if(i==12){
                column.setPreferredWidth(50);
            }else if(i==13){
                column.setPreferredWidth(55);
            }
        }
        tbRincianJabatan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDepartemen=new DefaultTableModel(null,new Object[]{
                "Departemen","Observasi","SKP 1","% SKP 1","SKP 2","% SKP 2","SKP 3","% SKP 3","SKP 4","% SKP 4","SKP 5","% SKP 5","SKP 6","% SKP 6"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianDepartemen.setModel(tabModeDepartemen);
        tbRincianDepartemen.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianDepartemen.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbRincianDepartemen.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(60);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(55);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(55);
            }else if(i==6){
                column.setPreferredWidth(50);
            }else if(i==7){
                column.setPreferredWidth(55);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(50);
            }else if(i==11){
                column.setPreferredWidth(55);
            }else if(i==12){
                column.setPreferredWidth(50);
            }else if(i==13){
                column.setPreferredWidth(55);
            }
        }
        tbRincianDepartemen.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePetugas=new DefaultTableModel(null,new Object[]{
                "Petugas","Observasi","SKP 1","% SKP 1","SKP 2","% SKP 2","SKP 3","% SKP 3","SKP 4","% SKP 4","SKP 5","% SKP 5","SKP 6","% SKP 6"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianPetugas.setModel(tabModePetugas);
        tbRincianPetugas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianPetugas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbRincianPetugas.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(60);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(55);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(55);
            }else if(i==6){
                column.setPreferredWidth(50);
            }else if(i==7){
                column.setPreferredWidth(55);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(50);
            }else if(i==11){
                column.setPreferredWidth(55);
            }else if(i==12){
                column.setPreferredWidth(50);
            }else if(i==13){
                column.setPreferredWidth(55);
            }
        }
        tbRincianPetugas.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeBelum=new DefaultTableModel(null,new Object[]{
                "NIK","Nama","Jabatan","Departemen","Pengkajian Terakhir"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianBelum.setModel(tabModeBelum);
        tbRincianBelum.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianBelum.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbRincianBelum.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(170);
            }else if(i==2){
                column.setPreferredWidth(130);
            }else if(i==3){
                column.setPreferredWidth(130);
            }else if(i==4){
                column.setPreferredWidth(115);
            }
        }
        tbRincianBelum.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeINM=new DefaultTableModel(null,new Object[]{
                "Indikator Nasional Mutu","Pembilang","Penyebut","Capaian","Standar","Status"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianINM.setModel(tabModeINM);
        tbRincianINM.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianINM.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbRincianINM.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(260);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(120);
            }
        }
        tbRincianINM.setDefaultRenderer(Object.class, new WarnaTable());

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
        jPopupMenu1 = new widget.PopupMenu();
        MnRiwayatPengkajian = new widget.MenuItem();
        MnRaporKepatuhan = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        ScrollKepatuhan = new widget.ScrollPane();
        tbKepatuhan = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        TabRincian = new widget.TabPane();
        ScrollKriteria = new widget.ScrollPane();
        tbRincianKriteria = new widget.Table();
        ScrollJabatan = new widget.ScrollPane();
        tbRincianJabatan = new widget.Table();
        ScrollDepartemen = new widget.ScrollPane();
        tbRincianDepartemen = new widget.Table();
        ScrollPetugas = new widget.ScrollPane();
        tbRincianPetugas = new widget.Table();
        ScrollBelum = new widget.ScrollPane();
        tbRincianBelum = new widget.Table();
        ScrollINM = new widget.ScrollPane();
        tbRincianINM = new widget.Table();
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

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnRiwayatPengkajian.setBackground(new java.awt.Color(255, 255, 254));
        MnRiwayatPengkajian.setForeground(new java.awt.Color(50, 50, 50));
        MnRiwayatPengkajian.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRiwayatPengkajian.setText("Riwayat Pengkajian Petugas");
        MnRiwayatPengkajian.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRiwayatPengkajian.setName("MnRiwayatPengkajian"); // NOI18N
        MnRiwayatPengkajian.setPreferredSize(new java.awt.Dimension(200, 26));
        MnRiwayatPengkajian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRiwayatPengkajianActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnRiwayatPengkajian);

        MnRaporKepatuhan.setBackground(new java.awt.Color(255, 255, 254));
        MnRaporKepatuhan.setForeground(new java.awt.Color(50, 50, 50));
        MnRaporKepatuhan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnRaporKepatuhan.setText("Rapor Kepatuhan Petugas");
        MnRaporKepatuhan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnRaporKepatuhan.setName("MnRaporKepatuhan"); // NOI18N
        MnRaporKepatuhan.setPreferredSize(new java.awt.Dimension(200, 26));
        MnRaporKepatuhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnRaporKepatuhanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnRaporKepatuhan);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Kepatuhan Petugas Dalam Implementasi Sasaran Keselamatan Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollKepatuhan.setName("ScrollKepatuhan"); // NOI18N
        ScrollKepatuhan.setOpaque(true);
        ScrollKepatuhan.setPreferredSize(new java.awt.Dimension(44, 44));

        tbKepatuhan.setName("tbKepatuhan"); // NOI18N
        tbKepatuhan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbKepatuhanMouseClicked(evt);
            }
        });
        tbKepatuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbKepatuhanKeyReleased(evt);
            }
        });
        ScrollKepatuhan.setViewportView(tbKepatuhan);

        internalFrame1.add(ScrollKepatuhan, java.awt.BorderLayout.CENTER);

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
        TabRincian.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Kepatuhan :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        ScrollJabatan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollJabatan.setName("ScrollJabatan"); // NOI18N

        tbRincianJabatan.setName("tbRincianJabatan"); // NOI18N
        ScrollJabatan.setViewportView(tbRincianJabatan);

        TabRincian.addTab("Per Jabatan", ScrollJabatan);

        ScrollDepartemen.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollDepartemen.setName("ScrollDepartemen"); // NOI18N

        tbRincianDepartemen.setName("tbRincianDepartemen"); // NOI18N
        ScrollDepartemen.setViewportView(tbRincianDepartemen);

        TabRincian.addTab("Per Departemen", ScrollDepartemen);

        ScrollPetugas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollPetugas.setName("ScrollPetugas"); // NOI18N

        tbRincianPetugas.setToolTipText("Silahkan klik kanan untuk melihat riwayat pengkajian atau rapor kepatuhan petugas");
        tbRincianPetugas.setComponentPopupMenu(jPopupMenu1);
        tbRincianPetugas.setName("tbRincianPetugas"); // NOI18N
        ScrollPetugas.setViewportView(tbRincianPetugas);

        TabRincian.addTab("Per Petugas", ScrollPetugas);

        ScrollBelum.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollBelum.setName("ScrollBelum"); // NOI18N

        tbRincianBelum.setName("tbRincianBelum"); // NOI18N
        ScrollBelum.setViewportView(tbRincianBelum);

        TabRincian.addTab("Belum Dikaji", ScrollBelum);

        ScrollINM.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollINM.setName("ScrollINM"); // NOI18N

        tbRincianINM.setToolTipText("Pembilang : jumlah observasi yang patuh, Penyebut : jumlah observasi yang menilai sasaran tersebut (data Pengkajian SKP Petugas/Dokter)");
        tbRincianINM.setName("tbRincianINM"); // NOI18N
        ScrollINM.setViewportView(tbRincianINM);

        TabRincian.addTab("INM", ScrollINM);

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
            if(tabModeKepatuhan.getRowCount()==0){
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
                        String periodecetak;
                        if(namaperiode.equals("Total :")){
                            periodecetak="TAHUN "+ThnCari.getSelectedItem();
                        }else{
                            periodecetak=namaperiode.toUpperCase();
                        }
                        if(TabRincian.getSelectedIndex()==0){
                            if(tabModeKriteria.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER KRITERIA PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='35px'><b>SKP</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='400px'><b>Kriteria</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Dinilai</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Ya</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Tidak</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>%</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top' align='center'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,5),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='620px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerKriteria.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER KRITERIA PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='35px'><b>SKP</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='400px'><b>Kriteria</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Dinilai</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Ya</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Tidak</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>%</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top' align='center'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,5),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='620px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerKriteria.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER KRITERIA PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='35px'><b>SKP</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='400px'><b>Kriteria</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Dinilai</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Ya</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Tidak</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>%</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top' align='center'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianKriteria.getValueAt(i,5),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='620px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerKriteria.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"SKP\";\"Kriteria\";\"Dinilai\";\"Ya\";\"Tidak\";\"%\"\n");
                                        for (i = 0; i < tabModeKriteria.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRincianKriteria.getValueAt(i,5),"")).append("\"\n");
                                        }
                                        f = new File("RekapKepatuhanPetugasSKPPerKriteria.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }else if(TabRincian.getSelectedIndex()==1){
                            if(tabModeJabatan.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER JABATAN PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jabatan</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeJabatan.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerJabatan.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER JABATAN PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jabatan</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeJabatan.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerJabatan.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER JABATAN PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jabatan</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeJabatan.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianJabatan.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerJabatan.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"Jabatan\";\"Observasi\";\"SKP 1\";\"% SKP 1\";\"SKP 2\";\"% SKP 2\";\"SKP 3\";\"% SKP 3\";\"SKP 4\";\"% SKP 4\";\"SKP 5\";\"% SKP 5\";\"SKP 6\";\"% SKP 6\"\n");
                                        for (i = 0; i < tabModeJabatan.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbRincianJabatan.getValueAt(i,13),"")).append("\"\n");
                                        }
                                        f = new File("RekapKepatuhanPetugasSKPPerJabatan.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }else if(TabRincian.getSelectedIndex()==2){
                            if(tabModeDepartemen.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER DEPARTEMEN PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Departemen</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeDepartemen.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerDepartemen.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER DEPARTEMEN PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Departemen</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeDepartemen.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerDepartemen.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER DEPARTEMEN PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Departemen</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeDepartemen.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianDepartemen.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerDepartemen.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"Departemen\";\"Observasi\";\"SKP 1\";\"% SKP 1\";\"SKP 2\";\"% SKP 2\";\"SKP 3\";\"% SKP 3\";\"SKP 4\";\"% SKP 4\";\"SKP 5\";\"% SKP 5\";\"SKP 6\";\"% SKP 6\"\n");
                                        for (i = 0; i < tabModeDepartemen.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbRincianDepartemen.getValueAt(i,13),"")).append("\"\n");
                                        }
                                        f = new File("RekapKepatuhanPetugasSKPPerDepartemen.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }else if(TabRincian.getSelectedIndex()==3){
                            if(tabModePetugas.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER PETUGAS PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Petugas</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModePetugas.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerPetugas.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER PETUGAS PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Petugas</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModePetugas.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerPetugas.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='14' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PER PETUGAS PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Petugas</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModePetugas.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,5),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,6),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,7),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,8),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,9),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,10),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,11),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,12),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianPetugas.getValueAt(i,13),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='745px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPPerPetugas.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"Petugas\";\"Observasi\";\"SKP 1\";\"% SKP 1\";\"SKP 2\";\"% SKP 2\";\"SKP 3\";\"% SKP 3\";\"SKP 4\";\"% SKP 4\";\"SKP 5\";\"% SKP 5\";\"SKP 6\";\"% SKP 6\"\n");
                                        for (i = 0; i < tabModePetugas.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbRincianPetugas.getValueAt(i,13),"")).append("\"\n");
                                        }
                                        f = new File("RekapKepatuhanPetugasSKPPerPetugas.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }else if(TabRincian.getSelectedIndex()==4){
                            if(tabModeBelum.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='5' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PETUGAS BELUM DIKAJI PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIK</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='170px'><b>Nama</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Jabatan</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Departemen</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Pengkajian Terakhir</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeBelum.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,4),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='635px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPBelumDikaji.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='5' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PETUGAS BELUM DIKAJI PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIK</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='170px'><b>Nama</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Jabatan</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Departemen</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Pengkajian Terakhir</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeBelum.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,4),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='635px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPBelumDikaji.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='5' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>RINCIAN PETUGAS BELUM DIKAJI PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIK</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='170px'><b>Nama</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Jabatan</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Departemen</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Pengkajian Terakhir</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeBelum.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianBelum.getValueAt(i,4),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='635px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPBelumDikaji.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"NIK\";\"Nama\";\"Jabatan\";\"Departemen\";\"Pengkajian Terakhir\"\n");
                                        for (i = 0; i < tabModeBelum.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianBelum.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianBelum.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianBelum.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianBelum.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRincianBelum.getValueAt(i,4),"")).append("\"\n");
                                        }
                                        f = new File("RekapKepatuhanPetugasSKPBelumDikaji.csv");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(htmlContent.toString());
                                        bw.close();
                                        htmlContent=null;
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                }
                            }
                        }else if(TabRincian.getSelectedIndex()==5){
                            if(tabModeINM.getRowCount()==0){
                                JOptionPane.showMessageDialog(null,"Maaf, data rincian masih kosong. Silahkan pilih periode terlebih dahulu...!!!!");
                            }else{
                                switch (pilihan) {
                                    case "Laporan 1 (HTML)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>INDIKATOR NASIONAL MUTU PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='260px'><b>Indikator Nasional Mutu</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Pembilang</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Penyebut</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Capaian</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Standar</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Status</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeINM.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianINM.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianINM.getValueAt(i,5),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6'><br>Pembilang : jumlah observasi yang patuh (tidak ada kriteria sasaran tersebut yang dinilai Tidak), Penyebut : jumlah observasi yang menilai sasaran tersebut. Sumber data : Pengkajian SKP Petugas/Dokter</td>").
                                                    append("</tr>");
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='640px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPINM.html");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Desktop.getDesktop().browse(f.toURI());
                                        break;
                                    case "Laporan 2 (WPS)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>INDIKATOR NASIONAL MUTU PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='260px'><b>Indikator Nasional Mutu</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Pembilang</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Penyebut</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Capaian</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Standar</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Status</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeINM.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianINM.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianINM.getValueAt(i,5),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6'><br>Pembilang : jumlah observasi yang patuh (tidak ada kriteria sasaran tersebut yang dinilai Tidak), Penyebut : jumlah observasi yang menilai sasaran tersebut. Sumber data : Pengkajian SKP Petugas/Dokter</td>").
                                                    append("</tr>");
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='640px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPINM.wps");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 3 (Excel)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6' align='center'>").
                                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                            append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>INDIKATOR NASIONAL MUTU PERIODE ").append(periodecetak).append("<br><br></font>").
                                                        append("</td>").
                                                    append("</tr>").
                                                    append("<tr class='isi'>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='260px'><b>Indikator Nasional Mutu</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Pembilang</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Penyebut</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Capaian</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Standar</b></td>").
                                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Status</b></td>").
                                                    append("</tr>");
                                        for (i = 0; i < tabModeINM.getRowCount(); i++) {
                                            htmlContent.append("<tr class='isi'>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianINM.getValueAt(i,0),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,1),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,2),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,3),"")).append("</td>").
                                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRincianINM.getValueAt(i,4),"")).append("</td>").
                                                            append("<td valign='top'>").append(Objects.toString(tbRincianINM.getValueAt(i,5),"")).append("</td>").
                                                        append("</tr>");
                                        }
                                        htmlContent.append("<tr class='isi2'>").
                                                        append("<td valign='top' colspan='6'><br>Pembilang : jumlah observasi yang patuh (tidak ada kriteria sasaran tersebut yang dinilai Tidak), Penyebut : jumlah observasi yang menilai sasaran tersebut. Sumber data : Pengkajian SKP Petugas/Dokter</td>").
                                                    append("</tr>");
                                        LoadHTML.setText(
                                            "<html>"+
                                              "<table width='640px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                               htmlContent.toString()+
                                              "</table>"+
                                            "</html>"
                                        );
                                        htmlContent=null;
                                        f = new File("RekapKepatuhanPetugasSKPINM.xls");
                                        bw = new BufferedWriter(new FileWriter(f));
                                        bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                        bw.close();
                                        LoadHTML.setText("");
                                        Valid.panggilUrl2(f.toString());
                                        break;
                                    case "Laporan 4 (CSV)":
                                        htmlContent = new StringBuilder();
                                        htmlContent.append("\"Indikator Nasional Mutu\";\"Pembilang\";\"Penyebut\";\"Capaian\";\"Standar\";\"Status\"\n");
                                        for (i = 0; i < tabModeINM.getRowCount(); i++) {
                                            htmlContent.append("\"").append(Objects.toString(tbRincianINM.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRincianINM.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRincianINM.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRincianINM.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRincianINM.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRincianINM.getValueAt(i,5),"")).append("\"\n");
                                        }
                                        f = new File("RekapKepatuhanPetugasSKPINM.csv");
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
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>PERIODE PENGKAJIAN TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Petugas</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbKepatuhan.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='735px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanPetugasSKP.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>PERIODE PENGKAJIAN TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Petugas</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbKepatuhan.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='735px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanPetugasSKP.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='15' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN PETUGAS DALAM IMPLEMENTASI SASARAN KESELAMATAN PASIEN<br>PERIODE PENGKAJIAN TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Observasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Petugas</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>SKP 6</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>% SKP 6</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbKepatuhan.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbKepatuhan.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='735px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanPetugasSKP.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Observasi\";\"Petugas\";\"SKP 1\";\"% SKP 1\";\"SKP 2\";\"% SKP 2\";\"SKP 3\";\"% SKP 3\";\"SKP 4\";\"% SKP 4\";\"SKP 5\";\"% SKP 5\";\"SKP 6\";\"% SKP 6\"\n");
                                for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbKepatuhan.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,14),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanPetugasSKP.csv");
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
            if(tabModeKepatuhan.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa dibuat grafik...!!!!");
            }else{
                DefaultCategoryDataset dcd;
                JFreeChart freeChart;
                CategoryPlot areagrafik;
                NumberAxis sumbupersen;
                LineAndShapeRenderer rendergaris;
                BarRenderer renderbatang;
                ChartFrame cf;
                int totaltidak,kumulatiftidak,jumlahkriteria;
                String labelkriteria;
                String[] namasasaran={
                    "SKP 1 : Mengidentifikasi Pasien Dengan Benar","SKP 2 : Meningkatkan Komunikasi Efektif","SKP 3 : Keamanan Obat Yang Harus Diwaspadai",
                    "SKP 4 : Tepat Lokasi, Prosedur dan Pasien Operasi","SKP 5 : Mengurangi Risiko Infeksi","SKP 6 : Mengurangi Risiko Cedera Akibat Jatuh"
                };
                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih grafik..!","Pilihan Grafik",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Grafik Garis","Grafik Batang","Grafik Pareto Kriteria Tidak Patuh"},"Grafik Garis");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Grafik Garis":
                        dcd=new DefaultCategoryDataset();
                        for(i=0;i<tabModeKepatuhan.getRowCount()-1;i++){
                            if(tbKepatuhan.getValueAt(i,4).toString().equals("-")){
                                dcd.setValue(null,"SKP 1 : Mengidentifikasi Pasien Dengan Benar",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,4).toString()),"SKP 1 : Mengidentifikasi Pasien Dengan Benar",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,6).toString().equals("-")){
                                dcd.setValue(null,"SKP 2 : Meningkatkan Komunikasi Efektif",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,6).toString()),"SKP 2 : Meningkatkan Komunikasi Efektif",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,8).toString().equals("-")){
                                dcd.setValue(null,"SKP 3 : Keamanan Obat Yang Harus Diwaspadai",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,8).toString()),"SKP 3 : Keamanan Obat Yang Harus Diwaspadai",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,10).toString().equals("-")){
                                dcd.setValue(null,"SKP 4 : Tepat Lokasi, Prosedur dan Pasien Operasi",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,10).toString()),"SKP 4 : Tepat Lokasi, Prosedur dan Pasien Operasi",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,12).toString().equals("-")){
                                dcd.setValue(null,"SKP 5 : Mengurangi Risiko Infeksi",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,12).toString()),"SKP 5 : Mengurangi Risiko Infeksi",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,14).toString().equals("-")){
                                dcd.setValue(null,"SKP 6 : Mengurangi Risiko Cedera Akibat Jatuh",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,14).toString()),"SKP 6 : Mengurangi Risiko Cedera Akibat Jatuh",tbKepatuhan.getValueAt(i,0).toString());
                            }
                        }
                        freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Petugas Dalam Implementasi Sasaran Keselamatan Pasien","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                        freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                        if(!TCari.getText().trim().equals("")){
                            freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                        }
                        freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah observasi patuh (semua kriteria sasaran dinilai Ya) / jumlah observasi yang menilai sasaran tersebut x 100",new Font("Tahoma",Font.PLAIN,11)));
                        areagrafik=freeChart.getCategoryPlot();
                        areagrafik.setBackgroundPaint(Color.WHITE);
                        areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                        sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                        sumbupersen.setRange(0,110);
                        sumbupersen.setTickUnit(new NumberTickUnit(10));
                        rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                        rendergaris.setSeriesPaint(0,new Color(214,39,40));
                        rendergaris.setSeriesPaint(1,new Color(31,119,180));
                        rendergaris.setSeriesPaint(2,new Color(44,160,44));
                        rendergaris.setSeriesPaint(3,new Color(255,127,14));
                        rendergaris.setSeriesPaint(4,new Color(148,103,189));
                        rendergaris.setSeriesPaint(5,new Color(23,190,207));
                        rendergaris.setSeriesStroke(0,new BasicStroke(2.5f));
                        rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                        rendergaris.setSeriesStroke(2,new BasicStroke(2.5f));
                        rendergaris.setSeriesStroke(3,new BasicStroke(2.5f));
                        rendergaris.setSeriesStroke(4,new BasicStroke(2.5f));
                        rendergaris.setSeriesStroke(5,new BasicStroke(2.5f));
                        rendergaris.setBaseShapesVisible(true);
                        rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                        rendergaris.setBaseItemLabelsVisible(true);
                        cf=new ChartFrame("Grafik Kepatuhan Petugas Dalam Implementasi Sasaran Keselamatan Pasien",freeChart);
                        cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                        cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                        cf.setLocationRelativeTo(internalFrame1);
                        cf.setAlwaysOnTop(true);
                        cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                        cf.setVisible(true);
                        break;
                    case "Grafik Batang":
                        dcd=new DefaultCategoryDataset();
                        for(i=0;i<tabModeKepatuhan.getRowCount()-1;i++){
                            if(tbKepatuhan.getValueAt(i,4).toString().equals("-")){
                                dcd.setValue(null,"SKP 1 : Mengidentifikasi Pasien Dengan Benar",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,4).toString()),"SKP 1 : Mengidentifikasi Pasien Dengan Benar",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,6).toString().equals("-")){
                                dcd.setValue(null,"SKP 2 : Meningkatkan Komunikasi Efektif",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,6).toString()),"SKP 2 : Meningkatkan Komunikasi Efektif",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,8).toString().equals("-")){
                                dcd.setValue(null,"SKP 3 : Keamanan Obat Yang Harus Diwaspadai",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,8).toString()),"SKP 3 : Keamanan Obat Yang Harus Diwaspadai",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,10).toString().equals("-")){
                                dcd.setValue(null,"SKP 4 : Tepat Lokasi, Prosedur dan Pasien Operasi",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,10).toString()),"SKP 4 : Tepat Lokasi, Prosedur dan Pasien Operasi",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,12).toString().equals("-")){
                                dcd.setValue(null,"SKP 5 : Mengurangi Risiko Infeksi",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,12).toString()),"SKP 5 : Mengurangi Risiko Infeksi",tbKepatuhan.getValueAt(i,0).toString());
                            }
                            if(tbKepatuhan.getValueAt(i,14).toString().equals("-")){
                                dcd.setValue(null,"SKP 6 : Mengurangi Risiko Cedera Akibat Jatuh",tbKepatuhan.getValueAt(i,0).toString());
                            }else{
                                dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,14).toString()),"SKP 6 : Mengurangi Risiko Cedera Akibat Jatuh",tbKepatuhan.getValueAt(i,0).toString());
                            }
                        }
                        freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Petugas Dalam Implementasi Sasaran Keselamatan Pasien","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                        freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                        if(!TCari.getText().trim().equals("")){
                            freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                        }
                        freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah observasi patuh (semua kriteria sasaran dinilai Ya) / jumlah observasi yang menilai sasaran tersebut x 100",new Font("Tahoma",Font.PLAIN,11)));
                        areagrafik=freeChart.getCategoryPlot();
                        areagrafik.setBackgroundPaint(Color.WHITE);
                        areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                        sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                        sumbupersen.setRange(0,110);
                        sumbupersen.setTickUnit(new NumberTickUnit(10));
                        renderbatang=(BarRenderer)areagrafik.getRenderer();
                        renderbatang.setSeriesPaint(0,new Color(214,39,40));
                        renderbatang.setSeriesPaint(1,new Color(31,119,180));
                        renderbatang.setSeriesPaint(2,new Color(44,160,44));
                        renderbatang.setSeriesPaint(3,new Color(255,127,14));
                        renderbatang.setSeriesPaint(4,new Color(148,103,189));
                        renderbatang.setSeriesPaint(5,new Color(23,190,207));
                        renderbatang.setShadowVisible(false);
                        renderbatang.setItemMargin(0.05);
                        renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                        renderbatang.setBaseItemLabelsVisible(true);
                        cf=new ChartFrame("Grafik Kepatuhan Petugas Dalam Implementasi Sasaran Keselamatan Pasien",freeChart);
                        cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                        cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                        cf.setLocationRelativeTo(internalFrame1);
                        cf.setAlwaysOnTop(true);
                        cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                        cf.setVisible(true);
                        break;
                    case "Grafik Pareto Kriteria Tidak Patuh":
                        if((tabModeKriteria.getRowCount()==0)||(tbKepatuhan.getSelectedRow()==-1)){
                            JOptionPane.showMessageDialog(null,"Silahkan pilih periode lalu buka rincian Per Kriteria terlebih dahulu...!!!!");
                        }else{
                            totaltidak=0;
                            for(i=0;i<tabModeKriteria.getRowCount();i++){
                                totaltidak=totaltidak+Integer.parseInt(tbRincianKriteria.getValueAt(i,4).toString());
                            }
                            if(totaltidak==0){
                                JOptionPane.showMessageDialog(null,"Tidak ada kriteria yang dinilai Tidak pada periode ini...!!!!");
                            }else{
                                dcd=new DefaultCategoryDataset();
                                kumulatiftidak=0;
                                jumlahkriteria=0;
                                for(i=0;i<tabModeKriteria.getRowCount();i++){
                                    if(Integer.parseInt(tbRincianKriteria.getValueAt(i,4).toString())>0){
                                        jumlahkriteria++;
                                        kumulatiftidak=kumulatiftidak+Integer.parseInt(tbRincianKriteria.getValueAt(i,4).toString());
                                        labelkriteria=jumlahkriteria+". "+tbRincianKriteria.getValueAt(i,1)+" (kumulatif "+(Math.round(kumulatiftidak*1000.0/totaltidak)/10.0)+"%)";
                                        if(jumlahkriteria==1){
                                            dcd.setValue(null,namasasaran[0],labelkriteria);
                                            dcd.setValue(null,namasasaran[1],labelkriteria);
                                            dcd.setValue(null,namasasaran[2],labelkriteria);
                                            dcd.setValue(null,namasasaran[3],labelkriteria);
                                            dcd.setValue(null,namasasaran[4],labelkriteria);
                                            dcd.setValue(null,namasasaran[5],labelkriteria);
                                        }
                                        dcd.setValue(Integer.parseInt(tbRincianKriteria.getValueAt(i,4).toString()),namasasaran[Integer.parseInt(tbRincianKriteria.getValueAt(i,0).toString())-1],labelkriteria);
                                    }
                                }
                                freeChart=ChartFactory.createStackedBarChart("Pareto Kriteria Tidak Patuh Sasaran Keselamatan Pasien","Kriteria","Jumlah Dinilai Tidak",dcd,PlotOrientation.HORIZONTAL,true,true,false);
                                freeChart.addSubtitle(new TextTitle("Periode "+tbKepatuhan.getValueAt(tbKepatuhan.getSelectedRow(),0)));
                                if(!TCari.getText().trim().equals("")){
                                    freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                                }
                                freeChart.addSubtitle(new TextTitle("Diurutkan dari kriteria yang paling sering dinilai Tidak. Kumulatif = persentase dari seluruh temuan Tidak pada periode ini ("+totaltidak+" temuan)",new Font("Tahoma",Font.PLAIN,11)));
                                areagrafik=freeChart.getCategoryPlot();
                                areagrafik.setBackgroundPaint(Color.WHITE);
                                areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                                areagrafik.setRangeAxisLocation(AxisLocation.BOTTOM_OR_LEFT);
                                areagrafik.getDomainAxis().setMaximumCategoryLabelWidthRatio(0.6f);
                                sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                                sumbupersen.setStandardTickUnits(NumberAxis.createIntegerTickUnits());
                                renderbatang=(BarRenderer)areagrafik.getRenderer();
                                renderbatang.setSeriesPaint(0,new Color(214,39,40));
                                renderbatang.setSeriesPaint(1,new Color(31,119,180));
                                renderbatang.setSeriesPaint(2,new Color(44,160,44));
                                renderbatang.setSeriesPaint(3,new Color(255,127,14));
                                renderbatang.setSeriesPaint(4,new Color(148,103,189));
                                renderbatang.setSeriesPaint(5,new Color(23,190,207));
                                renderbatang.setShadowVisible(false);
                                renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0")));
                                renderbatang.setBaseItemLabelsVisible(true);
                                cf=new ChartFrame("Grafik Kepatuhan Petugas Dalam Implementasi Sasaran Keselamatan Pasien",freeChart,true);
                                cf.getChartPanel().setPreferredSize(new Dimension(internalFrame1.getWidth()-40,(jumlahkriteria*26)+220));
                                cf.getChartPanel().setMaximumDrawWidth(internalFrame1.getWidth());
                                cf.getChartPanel().setMaximumDrawHeight((jumlahkriteria*26)+220);
                                cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                                cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                                cf.setLocationRelativeTo(internalFrame1);
                                cf.setAlwaysOnTop(true);
                                cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                                cf.setVisible(true);
                            }
                        }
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
        runBackground(() ->tampil());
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
        BtnCariActionPerformed(null);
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
        if(tbKepatuhan.getSelectedRow()!= -1){
            isMenu();
            tampilRincian();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void tbKepatuhanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbKepatuhanMouseClicked
        if(tabModeKepatuhan.getRowCount()!=0){
            try {
                isMenu();
                if(tbKepatuhan.getSelectedRow()!= -1){
                    tampilRincian();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbKepatuhanMouseClicked

    private void tbKepatuhanKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbKepatuhanKeyReleased
        if(tabModeKepatuhan.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbKepatuhan.getSelectedRow()!= -1){
                    tampilRincian();
                }
            }
        }
    }//GEN-LAST:event_tbKepatuhanKeyReleased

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
        if(tbKepatuhan.getSelectedRow()!= -1){
            tampilRincian();
        }
    }//GEN-LAST:event_TabRincianMouseClicked

    private void MnRiwayatPengkajianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRiwayatPengkajianActionPerformed
        if(tbRincianPetugas.getSelectedRow()== -1||tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().equals("Total :")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih petugas terlebih dahulu..!!");
        }else{
            if (caripengkajian == null || !caripengkajian.isDisplayable()) {
                caripengkajian=new SKPCariPenilaianPegawai(null,false);
                caripengkajian.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                caripengkajian.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        caripengkajian=null;
                    }
                });

                caripengkajian.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                caripengkajian.setLocationRelativeTo(internalFrame1);
            }
            if (caripengkajian == null) return;
            if (!caripengkajian.isVisible()) {
                caripengkajian.isCek();
                caripengkajian.setDinilai(
                    tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().substring(0,tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().indexOf(" ")),
                    tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().substring(tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().indexOf(" ")+1),
                    Date.valueOf(periodeawal.substring(0,10)),Date.valueOf(periodeakhir.substring(0,10))
                );
            }

            if (caripengkajian.isVisible()) {
                caripengkajian.toFront();
                return;
            }
            caripengkajian.setVisible(true);
        }
    }//GEN-LAST:event_MnRiwayatPengkajianActionPerformed

    private void MnRaporKepatuhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnRaporKepatuhanActionPerformed
        if(tbRincianPetugas.getSelectedRow()== -1||tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().equals("Total :")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih petugas terlebih dahulu..!!");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            param.put("nik",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().substring(0,tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().indexOf(" ")));
            param.put("nama",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().substring(tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().indexOf(" ")+1));
            try {
                ps=koneksi.prepareStatement("select pegawai.jbtn,departemen.nama from pegawai inner join departemen on departemen.dep_id=pegawai.departemen where pegawai.nik=?");
                try {
                    ps.setString(1,tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().substring(0,tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().indexOf(" ")));
                    rs=ps.executeQuery();
                    if(rs.next()){
                        param.put("jabatan",rs.getString("jbtn"));
                        param.put("departemen",rs.getString("nama"));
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
            if(namaperiode.equals("Total :")){
                param.put("periode","Tahun "+ThnCari.getSelectedItem());
            }else{
                param.put("periode",namaperiode);
            }
            param.put("observasi",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),1).toString());
            param.put("skp1",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),2).toString());
            param.put("persen1",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),3).toString());
            param.put("skp2",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),4).toString());
            param.put("persen2",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),5).toString());
            param.put("skp3",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),6).toString());
            param.put("persen3",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),7).toString());
            param.put("skp4",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),8).toString());
            param.put("persen4",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),9).toString());
            param.put("skp5",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),10).toString());
            param.put("persen5",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),11).toString());
            param.put("skp6",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),12).toString());
            param.put("persen6",tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),13).toString());
            Valid.MyReportqry("rptSKPRaporKepatuhanPetugas.jasper","report","::[ Rapor Kepatuhan SKP Petugas/Dokter ]::",
                "select skp_kategori_penilaian.sasaran,skp_kriteria_penilaian.nama_kriteria,count(skp_detail_penilaian.skala_penilaian) as dinilai,"+
                "sum(if(skp_detail_penilaian.skala_penilaian='Tidak',1,0)) as tidak,"+
                "round(sum(if(skp_detail_penilaian.skala_penilaian='Tidak',1,0))*100/count(skp_detail_penilaian.skala_penilaian),1) as persen "+
                "from skp_penilaian inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                "where skp_penilaian.nik_dinilai='"+tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().substring(0,tbRincianPetugas.getValueAt(tbRincianPetugas.getSelectedRow(),0).toString().indexOf(" "))+"' and skp_penilaian.tanggal between '"+periodeawal+"' and '"+periodeakhir+"' "+
                "group by skp_kriteria_penilaian.kode_kriteria,skp_kategori_penilaian.sasaran,skp_kriteria_penilaian.nama_kriteria having tidak>0 "+
                "order by tidak desc,skp_kategori_penilaian.sasaran,skp_kriteria_penilaian.kode_kriteria",param);
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_MnRaporKepatuhanActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SKPRekapKepatuhanPetugas dialog = new SKPRekapKepatuhanPetugas(new javax.swing.JFrame(), true);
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
    private widget.MenuItem MnRaporKepatuhan;
    private widget.MenuItem MnRiwayatPengkajian;
    private widget.PanelBiasa PanelAccor;
    private widget.ScrollPane ScrollBelum;
    private widget.ScrollPane ScrollDepartemen;
    private widget.ScrollPane ScrollINM;
    private widget.ScrollPane ScrollJabatan;
    private widget.ScrollPane ScrollKepatuhan;
    private widget.ScrollPane ScrollKriteria;
    private widget.ScrollPane ScrollPetugas;
    private widget.TextBox TCari;
    private widget.TabPane TabRincian;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.PopupMenu jPopupMenu1;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbKepatuhan;
    private widget.Table tbRincianBelum;
    private widget.Table tbRincianDepartemen;
    private widget.Table tbRincianINM;
    private widget.Table tbRincianJabatan;
    private widget.Table tbRincianKriteria;
    private widget.Table tbRincianPetugas;
    // End of variables declaration//GEN-END:variables

    private void tampil(){
        Valid.tabelKosong(tabModeKepatuhan);
        Valid.tabelKosong(tabModeKriteria);
        Valid.tabelKosong(tabModeJabatan);
        Valid.tabelKosong(tabModeDepartemen);
        Valid.tabelKosong(tabModePetugas);
        Valid.tabelKosong(tabModeBelum);
        Valid.tabelKosong(tabModeINM);
        try{
            ps=koneksi.prepareStatement(
                "select rekap.periode,rekap.observasi,rekap.petugas,"+
                "concat(rekap.patuh1,'/',rekap.dinilai1) as skp1,ifnull(round(rekap.patuh1*100/rekap.dinilai1,1),'-') as persen1,"+
                "concat(rekap.patuh2,'/',rekap.dinilai2) as skp2,ifnull(round(rekap.patuh2*100/rekap.dinilai2,1),'-') as persen2,"+
                "concat(rekap.patuh3,'/',rekap.dinilai3) as skp3,ifnull(round(rekap.patuh3*100/rekap.dinilai3,1),'-') as persen3,"+
                "concat(rekap.patuh4,'/',rekap.dinilai4) as skp4,ifnull(round(rekap.patuh4*100/rekap.dinilai4,1),'-') as persen4,"+
                "concat(rekap.patuh5,'/',rekap.dinilai5) as skp5,ifnull(round(rekap.patuh5*100/rekap.dinilai5,1),'-') as persen5,"+
                "concat(rekap.patuh6,'/',rekap.dinilai6) as skp6,ifnull(round(rekap.patuh6*100/rekap.dinilai6,1),'-') as persen6 from ("+
                "select penilaian.periode,count(distinct penilaian.nomor_penilaian) as observasi,count(distinct penilaian.nik_dinilai) as petugas,"+
                "sum(if(penilaian.sasaran='1',1,0)) as dinilai1,sum(if(penilaian.sasaran='1' and penilaian.tidak=0,1,0)) as patuh1,"+
                "sum(if(penilaian.sasaran='2',1,0)) as dinilai2,sum(if(penilaian.sasaran='2' and penilaian.tidak=0,1,0)) as patuh2,"+
                "sum(if(penilaian.sasaran='3',1,0)) as dinilai3,sum(if(penilaian.sasaran='3' and penilaian.tidak=0,1,0)) as patuh3,"+
                "sum(if(penilaian.sasaran='4',1,0)) as dinilai4,sum(if(penilaian.sasaran='4' and penilaian.tidak=0,1,0)) as patuh4,"+
                "sum(if(penilaian.sasaran='5',1,0)) as dinilai5,sum(if(penilaian.sasaran='5' and penilaian.tidak=0,1,0)) as patuh5,"+
                "sum(if(penilaian.sasaran='6',1,0)) as dinilai6,sum(if(penilaian.sasaran='6' and penilaian.tidak=0,1,0)) as patuh6 from ("+
                "select "+(CmbPeriode.getSelectedItem().toString().equals("Bulanan")?"date_format(skp_penilaian.tanggal,'%Y-%m')":
                "concat(year(skp_penilaian.tanggal),'-',elt(quarter(skp_penilaian.tanggal),'I','II','III','IV'))")+" as periode,"+
                "skp_penilaian.nomor_penilaian,skp_penilaian.nik_dinilai,skp_kategori_penilaian.sasaran,"+
                "sum(if(skp_detail_penilaian.skala_penilaian='Tidak',1,0)) as tidak "+
                "from skp_penilaian inner join pegawai on pegawai.nik=skp_penilaian.nik_dinilai inner join departemen on departemen.dep_id=pegawai.departemen "+
                "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                "where skp_penilaian.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (skp_penilaian.nik_dinilai like ? or pegawai.nama like ? or pegawai.jbtn like ? or departemen.nama like ?) ")+
                "group by skp_penilaian.nomor_penilaian,periode,skp_penilaian.nik_dinilai,skp_kategori_penilaian.sasaran) as penilaian "+
                "group by penilaian.periode with rollup) as rekap order by rekap.periode is null,rekap.periode"
            );
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText().trim()+"%");
                    ps.setString(6,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                    while(rs.next()){
                        if(rs.getString("periode")==null){
                            namaperiode="Total :";
                        }else{
                            namaperiode=YearMonth.parse(rs.getString("periode")).format(formatbulan);
                        }
                        tabModeKepatuhan.addRow(new Object[]{
                            namaperiode,rs.getString("observasi"),rs.getString("petugas"),
                            rs.getString("skp1"),rs.getString("persen1"),
                            rs.getString("skp2"),rs.getString("persen2"),
                            rs.getString("skp3"),rs.getString("persen3"),
                            rs.getString("skp4"),rs.getString("persen4"),
                            rs.getString("skp5"),rs.getString("persen5"),
                            rs.getString("skp6"),rs.getString("persen6")
                        });
                    }
                }else{
                    while(rs.next()){
                        if(rs.getString("periode")==null){
                            namaperiode="Total :";
                        }else{
                            namaperiode="Triwulan "+rs.getString("periode").substring(5)+" "+rs.getString("periode").substring(0,4);
                        }
                        tabModeKepatuhan.addRow(new Object[]{
                            namaperiode,rs.getString("observasi"),rs.getString("petugas"),
                            rs.getString("skp1"),rs.getString("persen1"),
                            rs.getString("skp2"),rs.getString("persen2"),
                            rs.getString("skp3"),rs.getString("persen3"),
                            rs.getString("skp4"),rs.getString("persen4"),
                            rs.getString("skp5"),rs.getString("persen5"),
                            rs.getString("skp6"),rs.getString("persen6")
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
        LCount.setText(""+(tabModeKepatuhan.getRowCount()>0?tabModeKepatuhan.getRowCount()-1:0));
    }

    private void tampilRincian(){
        if((ceksukses==false)&&(TabRincian.isVisible()==true)){
            namaperiode=tbKepatuhan.getValueAt(tbKepatuhan.getSelectedRow(),0).toString();
            if(namaperiode.equals("Total :")){
                periodeawal=ThnCari.getSelectedItem()+"-01-01 00:00:00";
                periodeakhir=ThnCari.getSelectedItem()+"-12-31 23:59:59";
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
                Valid.tabelKosong(tabModeKriteria);
                try{
                    ps=koneksi.prepareStatement(
                        "select skp_kategori_penilaian.sasaran,skp_kriteria_penilaian.nama_kriteria,count(skp_detail_penilaian.skala_penilaian) as dinilai,"+
                        "sum(if(skp_detail_penilaian.skala_penilaian='Ya',1,0)) as ya,sum(if(skp_detail_penilaian.skala_penilaian='Tidak',1,0)) as tidak,"+
                        "ifnull(round(sum(if(skp_detail_penilaian.skala_penilaian='Ya',1,0))*100/count(skp_detail_penilaian.skala_penilaian),1),'-') as persen "+
                        "from skp_penilaian inner join pegawai on pegawai.nik=skp_penilaian.nik_dinilai inner join departemen on departemen.dep_id=pegawai.departemen "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                        "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                        "where skp_penilaian.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (skp_penilaian.nik_dinilai like ? or pegawai.nama like ? or pegawai.jbtn like ? or departemen.nama like ?) ")+
                        "group by skp_kriteria_penilaian.kode_kriteria,skp_kategori_penilaian.sasaran,skp_kriteria_penilaian.nama_kriteria "+
                        "order by tidak desc,skp_kategori_penilaian.sasaran,skp_kriteria_penilaian.kode_kriteria"
                    );
                    try {
                        ps.setString(1,periodeawal);
                        ps.setString(2,periodeakhir);
                        if(!TCari.getText().trim().equals("")){
                            ps.setString(3,"%"+TCari.getText().trim()+"%");
                            ps.setString(4,"%"+TCari.getText().trim()+"%");
                            ps.setString(5,"%"+TCari.getText().trim()+"%");
                            ps.setString(6,"%"+TCari.getText().trim()+"%");
                        }
                        rs=ps.executeQuery();
                        while(rs.next()){
                            tabModeKriteria.addRow(new Object[]{
                                rs.getString("sasaran"),rs.getString("nama_kriteria"),rs.getString("dinilai"),rs.getString("ya"),rs.getString("tidak"),rs.getString("persen")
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
            }else if(TabRincian.getSelectedIndex()==4){
                Valid.tabelKosong(tabModeBelum);
                try{
                    ps=koneksi.prepareStatement(
                        "select pegawai.nik,pegawai.nama,pegawai.jbtn,departemen.nama as departemen,ifnull((select max(skp_penilaian.tanggal) from skp_penilaian where skp_penilaian.nik_dinilai=pegawai.nik),'-') as terakhir "+
                        "from pegawai inner join departemen on departemen.dep_id=pegawai.departemen "+
                        "where pegawai.stts_aktif='AKTIF' and not exists(select skp_penilaian.nomor_penilaian from skp_penilaian where skp_penilaian.nik_dinilai=pegawai.nik and skp_penilaian.tanggal between ? and ?) "+
                        (TCari.getText().trim().equals("")?"":"and (pegawai.nik like ? or pegawai.nama like ? or pegawai.jbtn like ? or departemen.nama like ?) ")+
                        "order by departemen.nama,pegawai.jbtn,pegawai.nama"
                    );
                    try {
                        ps.setString(1,periodeawal);
                        ps.setString(2,periodeakhir);
                        if(!TCari.getText().trim().equals("")){
                            ps.setString(3,"%"+TCari.getText().trim()+"%");
                            ps.setString(4,"%"+TCari.getText().trim()+"%");
                            ps.setString(5,"%"+TCari.getText().trim()+"%");
                            ps.setString(6,"%"+TCari.getText().trim()+"%");
                        }
                        rs=ps.executeQuery();
                        while(rs.next()){
                            tabModeBelum.addRow(new Object[]{
                                rs.getString("nik"),rs.getString("nama"),rs.getString("jbtn"),rs.getString("departemen"),rs.getString("terakhir")
                            });
                        }
                        if(tabModeBelum.getRowCount()>0){
                            tabModeBelum.addRow(new Object[]{
                                "Total :",tabModeBelum.getRowCount()+" petugas","","",""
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
            }else if(TabRincian.getSelectedIndex()==5){
                Valid.tabelKosong(tabModeINM);
                i=tbKepatuhan.getSelectedRow();
                if(tbKepatuhan.getValueAt(i,4).toString().equals("-")){
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Identifikasi Pasien (SKP 1)",
                        tbKepatuhan.getValueAt(i,3).toString().substring(0,tbKepatuhan.getValueAt(i,3).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,3).toString().substring(tbKepatuhan.getValueAt(i,3).toString().indexOf("/")+1),
                        "-","100 %","Belum ada observasi"
                    });
                }else if(Double.parseDouble(tbKepatuhan.getValueAt(i,4).toString())>=100){
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Identifikasi Pasien (SKP 1)",
                        tbKepatuhan.getValueAt(i,3).toString().substring(0,tbKepatuhan.getValueAt(i,3).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,3).toString().substring(tbKepatuhan.getValueAt(i,3).toString().indexOf("/")+1),
                        tbKepatuhan.getValueAt(i,4).toString()+" %","100 %","Tercapai"
                    });
                }else{
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Identifikasi Pasien (SKP 1)",
                        tbKepatuhan.getValueAt(i,3).toString().substring(0,tbKepatuhan.getValueAt(i,3).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,3).toString().substring(tbKepatuhan.getValueAt(i,3).toString().indexOf("/")+1),
                        tbKepatuhan.getValueAt(i,4).toString()+" %","100 %","Di bawah standar"
                    });
                }
                if(tbKepatuhan.getValueAt(i,12).toString().equals("-")){
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Kebersihan Tangan (SKP 5)",
                        tbKepatuhan.getValueAt(i,11).toString().substring(0,tbKepatuhan.getValueAt(i,11).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,11).toString().substring(tbKepatuhan.getValueAt(i,11).toString().indexOf("/")+1),
                        "-",">= 85 %","Belum ada observasi"
                    });
                }else if(Double.parseDouble(tbKepatuhan.getValueAt(i,12).toString())>=85){
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Kebersihan Tangan (SKP 5)",
                        tbKepatuhan.getValueAt(i,11).toString().substring(0,tbKepatuhan.getValueAt(i,11).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,11).toString().substring(tbKepatuhan.getValueAt(i,11).toString().indexOf("/")+1),
                        tbKepatuhan.getValueAt(i,12).toString()+" %",">= 85 %","Tercapai"
                    });
                }else{
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Kebersihan Tangan (SKP 5)",
                        tbKepatuhan.getValueAt(i,11).toString().substring(0,tbKepatuhan.getValueAt(i,11).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,11).toString().substring(tbKepatuhan.getValueAt(i,11).toString().indexOf("/")+1),
                        tbKepatuhan.getValueAt(i,12).toString()+" %",">= 85 %","Di bawah standar"
                    });
                }
                if(tbKepatuhan.getValueAt(i,14).toString().equals("-")){
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Upaya Pencegahan Risiko Jatuh (SKP 6)",
                        tbKepatuhan.getValueAt(i,13).toString().substring(0,tbKepatuhan.getValueAt(i,13).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,13).toString().substring(tbKepatuhan.getValueAt(i,13).toString().indexOf("/")+1),
                        "-","100 %","Belum ada observasi"
                    });
                }else if(Double.parseDouble(tbKepatuhan.getValueAt(i,14).toString())>=100){
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Upaya Pencegahan Risiko Jatuh (SKP 6)",
                        tbKepatuhan.getValueAt(i,13).toString().substring(0,tbKepatuhan.getValueAt(i,13).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,13).toString().substring(tbKepatuhan.getValueAt(i,13).toString().indexOf("/")+1),
                        tbKepatuhan.getValueAt(i,14).toString()+" %","100 %","Tercapai"
                    });
                }else{
                    tabModeINM.addRow(new Object[]{
                        "Kepatuhan Upaya Pencegahan Risiko Jatuh (SKP 6)",
                        tbKepatuhan.getValueAt(i,13).toString().substring(0,tbKepatuhan.getValueAt(i,13).toString().indexOf("/")),
                        tbKepatuhan.getValueAt(i,13).toString().substring(tbKepatuhan.getValueAt(i,13).toString().indexOf("/")+1),
                        tbKepatuhan.getValueAt(i,14).toString()+" %","100 %","Di bawah standar"
                    });
                }
            }else{
                Valid.tabelKosong(tabModeJabatan);
                Valid.tabelKosong(tabModeDepartemen);
                Valid.tabelKosong(tabModePetugas);
                try{
                    ps=koneksi.prepareStatement(
                        "select rekap.kelompok,rekap.observasi,"+
                        "concat(rekap.patuh1,'/',rekap.dinilai1) as skp1,ifnull(round(rekap.patuh1*100/rekap.dinilai1,1),'-') as persen1,"+
                        "concat(rekap.patuh2,'/',rekap.dinilai2) as skp2,ifnull(round(rekap.patuh2*100/rekap.dinilai2,1),'-') as persen2,"+
                        "concat(rekap.patuh3,'/',rekap.dinilai3) as skp3,ifnull(round(rekap.patuh3*100/rekap.dinilai3,1),'-') as persen3,"+
                        "concat(rekap.patuh4,'/',rekap.dinilai4) as skp4,ifnull(round(rekap.patuh4*100/rekap.dinilai4,1),'-') as persen4,"+
                        "concat(rekap.patuh5,'/',rekap.dinilai5) as skp5,ifnull(round(rekap.patuh5*100/rekap.dinilai5,1),'-') as persen5,"+
                        "concat(rekap.patuh6,'/',rekap.dinilai6) as skp6,ifnull(round(rekap.patuh6*100/rekap.dinilai6,1),'-') as persen6 from ("+
                        "select penilaian.kelompok,count(distinct penilaian.nomor_penilaian) as observasi,"+
                        "sum(if(penilaian.sasaran='1',1,0)) as dinilai1,sum(if(penilaian.sasaran='1' and penilaian.tidak=0,1,0)) as patuh1,"+
                        "sum(if(penilaian.sasaran='2',1,0)) as dinilai2,sum(if(penilaian.sasaran='2' and penilaian.tidak=0,1,0)) as patuh2,"+
                        "sum(if(penilaian.sasaran='3',1,0)) as dinilai3,sum(if(penilaian.sasaran='3' and penilaian.tidak=0,1,0)) as patuh3,"+
                        "sum(if(penilaian.sasaran='4',1,0)) as dinilai4,sum(if(penilaian.sasaran='4' and penilaian.tidak=0,1,0)) as patuh4,"+
                        "sum(if(penilaian.sasaran='5',1,0)) as dinilai5,sum(if(penilaian.sasaran='5' and penilaian.tidak=0,1,0)) as patuh5,"+
                        "sum(if(penilaian.sasaran='6',1,0)) as dinilai6,sum(if(penilaian.sasaran='6' and penilaian.tidak=0,1,0)) as patuh6 from ("+
                        "select "+(TabRincian.getSelectedIndex()==1?"pegawai.jbtn":(TabRincian.getSelectedIndex()==2?"departemen.nama":"concat(pegawai.nik,' ',pegawai.nama)"))+" as kelompok,"+
                        "skp_penilaian.nomor_penilaian,skp_kategori_penilaian.sasaran,"+
                        "sum(if(skp_detail_penilaian.skala_penilaian='Tidak',1,0)) as tidak "+
                        "from skp_penilaian inner join pegawai on pegawai.nik=skp_penilaian.nik_dinilai inner join departemen on departemen.dep_id=pegawai.departemen "+
                        "inner join skp_detail_penilaian on skp_detail_penilaian.nomor_penilaian=skp_penilaian.nomor_penilaian "+
                        "inner join skp_kriteria_penilaian on skp_kriteria_penilaian.kode_kriteria=skp_detail_penilaian.kode_kriteria "+
                        "inner join skp_kategori_penilaian on skp_kategori_penilaian.kode_kategori=skp_kriteria_penilaian.kode_kategori "+
                        "where skp_penilaian.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (skp_penilaian.nik_dinilai like ? or pegawai.nama like ? or pegawai.jbtn like ? or departemen.nama like ?) ")+
                        "group by skp_penilaian.nomor_penilaian,kelompok,skp_kategori_penilaian.sasaran) as penilaian "+
                        "group by penilaian.kelompok) as rekap order by rekap.kelompok"
                    );
                    try {
                        ps.setString(1,periodeawal);
                        ps.setString(2,periodeakhir);
                        if(!TCari.getText().trim().equals("")){
                            ps.setString(3,"%"+TCari.getText().trim()+"%");
                            ps.setString(4,"%"+TCari.getText().trim()+"%");
                            ps.setString(5,"%"+TCari.getText().trim()+"%");
                            ps.setString(6,"%"+TCari.getText().trim()+"%");
                        }
                        rs=ps.executeQuery();
                        if(TabRincian.getSelectedIndex()==1){
                            while(rs.next()){
                                tabModeJabatan.addRow(new Object[]{
                                    rs.getString("kelompok"),rs.getString("observasi"),
                                    rs.getString("skp1"),rs.getString("persen1"),
                                    rs.getString("skp2"),rs.getString("persen2"),
                                    rs.getString("skp3"),rs.getString("persen3"),
                                    rs.getString("skp4"),rs.getString("persen4"),
                                    rs.getString("skp5"),rs.getString("persen5"),
                                    rs.getString("skp6"),rs.getString("persen6")
                                });
                            }
                            if(tabModeJabatan.getRowCount()>0){
                                i=tbKepatuhan.getSelectedRow();
                                tabModeJabatan.addRow(new Object[]{
                                    "Total :",tbKepatuhan.getValueAt(i,1),
                                    tbKepatuhan.getValueAt(i,3),tbKepatuhan.getValueAt(i,4),
                                    tbKepatuhan.getValueAt(i,5),tbKepatuhan.getValueAt(i,6),
                                    tbKepatuhan.getValueAt(i,7),tbKepatuhan.getValueAt(i,8),
                                    tbKepatuhan.getValueAt(i,9),tbKepatuhan.getValueAt(i,10),
                                    tbKepatuhan.getValueAt(i,11),tbKepatuhan.getValueAt(i,12),
                                    tbKepatuhan.getValueAt(i,13),tbKepatuhan.getValueAt(i,14)
                                });
                            }
                        }else if(TabRincian.getSelectedIndex()==2){
                            while(rs.next()){
                                tabModeDepartemen.addRow(new Object[]{
                                    rs.getString("kelompok"),rs.getString("observasi"),
                                    rs.getString("skp1"),rs.getString("persen1"),
                                    rs.getString("skp2"),rs.getString("persen2"),
                                    rs.getString("skp3"),rs.getString("persen3"),
                                    rs.getString("skp4"),rs.getString("persen4"),
                                    rs.getString("skp5"),rs.getString("persen5"),
                                    rs.getString("skp6"),rs.getString("persen6")
                                });
                            }
                            if(tabModeDepartemen.getRowCount()>0){
                                i=tbKepatuhan.getSelectedRow();
                                tabModeDepartemen.addRow(new Object[]{
                                    "Total :",tbKepatuhan.getValueAt(i,1),
                                    tbKepatuhan.getValueAt(i,3),tbKepatuhan.getValueAt(i,4),
                                    tbKepatuhan.getValueAt(i,5),tbKepatuhan.getValueAt(i,6),
                                    tbKepatuhan.getValueAt(i,7),tbKepatuhan.getValueAt(i,8),
                                    tbKepatuhan.getValueAt(i,9),tbKepatuhan.getValueAt(i,10),
                                    tbKepatuhan.getValueAt(i,11),tbKepatuhan.getValueAt(i,12),
                                    tbKepatuhan.getValueAt(i,13),tbKepatuhan.getValueAt(i,14)
                                });
                            }
                        }else{
                            while(rs.next()){
                                tabModePetugas.addRow(new Object[]{
                                    rs.getString("kelompok"),rs.getString("observasi"),
                                    rs.getString("skp1"),rs.getString("persen1"),
                                    rs.getString("skp2"),rs.getString("persen2"),
                                    rs.getString("skp3"),rs.getString("persen3"),
                                    rs.getString("skp4"),rs.getString("persen4"),
                                    rs.getString("skp5"),rs.getString("persen5"),
                                    rs.getString("skp6"),rs.getString("persen6")
                                });
                            }
                            if(tabModePetugas.getRowCount()>0){
                                i=tbKepatuhan.getSelectedRow();
                                tabModePetugas.addRow(new Object[]{
                                    "Total :",tbKepatuhan.getValueAt(i,1),
                                    tbKepatuhan.getValueAt(i,3),tbKepatuhan.getValueAt(i,4),
                                    tbKepatuhan.getValueAt(i,5),tbKepatuhan.getValueAt(i,6),
                                    tbKepatuhan.getValueAt(i,7),tbKepatuhan.getValueAt(i,8),
                                    tbKepatuhan.getValueAt(i,9),tbKepatuhan.getValueAt(i,10),
                                    tbKepatuhan.getValueAt(i,11),tbKepatuhan.getValueAt(i,12),
                                    tbKepatuhan.getValueAt(i,13),tbKepatuhan.getValueAt(i,14)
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
            Valid.tabelKosong(tabModeJabatan);
            Valid.tabelKosong(tabModeDepartemen);
            Valid.tabelKosong(tabModePetugas);
            Valid.tabelKosong(tabModeBelum);
            Valid.tabelKosong(tabModeINM);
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
