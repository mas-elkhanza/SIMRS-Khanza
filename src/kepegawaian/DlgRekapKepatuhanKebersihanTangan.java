package kepegawaian;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;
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
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.text.DecimalFormat;
import javax.swing.ImageIcon;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.NumberTickUnit;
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
public final class DlgRekapKepatuhanKebersihanTangan extends javax.swing.JDialog {
    private final DefaultTableModel tabModeKepatuhan,tabModeJabatan,tabModeDepartemen,tabModePetugas,tabModeFasilitas,tabModeRuang;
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
    private JsonNode dataaudit,datapegawai,datadepartemen,dataruang;
    private int j=0,jumlahjabatan=0,jumlahkelompok=0,indekspegawai=-1,indeksruang=-1,periode=0,kelompok=0,awal=0,akhir=0,tengah=0,banding=0;
    private int[] jumlah,audit,na,departemenpegawai,jabatanpegawai;
    private int[][] ya,dinilai;
    private boolean[] cocokpegawai,cocokruang,sudahdihitung;
    private boolean[][] sudahdihitungperiode;
    private String cari="",itemtidak="";
    private String[] daftarjabatan;
    private Integer[] urutan;

    /** Creates new form DlgRekapKepatuhanKebersihanTangan
     * @param parent
     * @param modal */
    public DlgRekapKepatuhanKebersihanTangan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeKepatuhan=new DefaultTableModel(null,new Object[]{
                "Periode","Petugas Diaudit","Jml.Audit","Peluang","Dilakukan","% Kepatuhan","Momen 1","Momen 2","Momen 3","Momen 4","Momen 5","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbKepatuhan.setModel(tabModeKepatuhan);
        tbKepatuhan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKepatuhan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 12; i++) {
            TableColumn column = tbKepatuhan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(90);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(55);
            }else if(i==4){
                column.setPreferredWidth(60);
            }else if(i==5){
                column.setPreferredWidth(75);
            }else if(i==6){
                column.setPreferredWidth(55);
            }else if(i==7){
                column.setPreferredWidth(55);
            }else if(i==8){
                column.setPreferredWidth(55);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(55);
            }else if(i==11){
                column.setPreferredWidth(40);
            }
        }
        tbKepatuhan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeJabatan=new DefaultTableModel(null,new Object[]{
                "Jabatan","Petugas","Peluang","Dilakukan","%","M1","M2","M3","M4","M5"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianJabatan.setModel(tabModeJabatan);
        tbRincianJabatan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianJabatan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbRincianJabatan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(50);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(58);
            }else if(i==4){
                column.setPreferredWidth(40);
            }else if(i==5){
                column.setPreferredWidth(40);
            }else if(i==6){
                column.setPreferredWidth(40);
            }else if(i==7){
                column.setPreferredWidth(40);
            }else if(i==8){
                column.setPreferredWidth(40);
            }else if(i==9){
                column.setPreferredWidth(40);
            }
        }
        tbRincianJabatan.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeDepartemen=new DefaultTableModel(null,new Object[]{
                "Departemen","Petugas","Peluang","Dilakukan","%","M1","M2","M3","M4","M5"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianDepartemen.setModel(tabModeDepartemen);
        tbRincianDepartemen.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianDepartemen.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbRincianDepartemen.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(50);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(58);
            }else if(i==4){
                column.setPreferredWidth(40);
            }else if(i==5){
                column.setPreferredWidth(40);
            }else if(i==6){
                column.setPreferredWidth(40);
            }else if(i==7){
                column.setPreferredWidth(40);
            }else if(i==8){
                column.setPreferredWidth(40);
            }else if(i==9){
                column.setPreferredWidth(40);
            }
        }
        tbRincianDepartemen.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePetugas=new DefaultTableModel(null,new Object[]{
                "Petugas","Petugas","Peluang","Dilakukan","%","M1","M2","M3","M4","M5"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianPetugas.setModel(tabModePetugas);
        tbRincianPetugas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianPetugas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 10; i++) {
            TableColumn column = tbRincianPetugas.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(150);
            }else if(i==1){
                column.setPreferredWidth(50);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(58);
            }else if(i==4){
                column.setPreferredWidth(40);
            }else if(i==5){
                column.setPreferredWidth(40);
            }else if(i==6){
                column.setPreferredWidth(40);
            }else if(i==7){
                column.setPreferredWidth(40);
            }else if(i==8){
                column.setPreferredWidth(40);
            }else if(i==9){
                column.setPreferredWidth(40);
            }
        }
        tbRincianPetugas.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeFasilitas=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Sesuai","% Pemenuhan","Wastafel","Sabun","Tisu","Antiseptik","Bebas Alat","Bersih","Tempat Sampah","Handrub","Poster"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbFasilitas.setModel(tabModeFasilitas);
        tbFasilitas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbFasilitas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbFasilitas.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(55);
            }else if(i==7){
                column.setPreferredWidth(45);
            }else if(i==8){
                column.setPreferredWidth(40);
            }else if(i==9){
                column.setPreferredWidth(60);
            }else if(i==10){
                column.setPreferredWidth(62);
            }else if(i==11){
                column.setPreferredWidth(45);
            }else if(i==12){
                column.setPreferredWidth(85);
            }else if(i==13){
                column.setPreferredWidth(52);
            }else if(i==14){
                column.setPreferredWidth(45);
            }
        }
        tbFasilitas.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRuang=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Sesuai","%","Item Tidak Sesuai"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianRuang.setModel(tabModeRuang);
        tbRincianRuang.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianRuang.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbRincianRuang.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(45);
            }else if(i==4){
                column.setPreferredWidth(40);
            }else if(i==5){
                column.setPreferredWidth(200);
            }
        }
        tbRincianRuang.setDefaultRenderer(Object.class, new WarnaTable());

        Valid.LoadTahun(ThnCari);

        ChkAccorKepatuhan.setSelected(false);
        ChkAccorFasilitas.setSelected(false);
        isMenuKepatuhan();
        isMenuFasilitas();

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
        internalFrameKepatuhan = new widget.InternalFrame();
        ScrollKepatuhan = new widget.ScrollPane();
        tbKepatuhan = new widget.Table();
        PanelAccorKepatuhan = new widget.PanelBiasa();
        ChkAccorKepatuhan = new widget.CekBox();
        TabRincian = new widget.TabPane();
        ScrollJabatan = new widget.ScrollPane();
        tbRincianJabatan = new widget.Table();
        ScrollDepartemen = new widget.ScrollPane();
        tbRincianDepartemen = new widget.Table();
        ScrollPetugas = new widget.ScrollPane();
        tbRincianPetugas = new widget.Table();
        internalFrameFasilitas = new widget.InternalFrame();
        ScrollFasilitas = new widget.ScrollPane();
        tbFasilitas = new widget.Table();
        PanelAccorFasilitas = new widget.PanelBiasa();
        ChkAccorFasilitas = new widget.CekBox();
        ScrollRuang = new widget.ScrollPane();
        tbRincianRuang = new widget.Table();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Kepatuhan Kebersihan Tangan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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

        internalFrameKepatuhan.setBorder(null);
        internalFrameKepatuhan.setName("internalFrameKepatuhan"); // NOI18N
        internalFrameKepatuhan.setLayout(new java.awt.BorderLayout(1, 1));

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

        internalFrameKepatuhan.add(ScrollKepatuhan, java.awt.BorderLayout.CENTER);

        PanelAccorKepatuhan.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorKepatuhan.setName("PanelAccorKepatuhan"); // NOI18N
        PanelAccorKepatuhan.setPreferredSize(new java.awt.Dimension(590, 43));
        PanelAccorKepatuhan.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorKepatuhan.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorKepatuhan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorKepatuhan.setSelected(true);
        ChkAccorKepatuhan.setFocusable(false);
        ChkAccorKepatuhan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorKepatuhan.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorKepatuhan.setName("ChkAccorKepatuhan"); // NOI18N
        ChkAccorKepatuhan.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorKepatuhan.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorKepatuhan.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorKepatuhan.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorKepatuhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorKepatuhanActionPerformed(evt);
            }
        });
        PanelAccorKepatuhan.add(ChkAccorKepatuhan, java.awt.BorderLayout.WEST);

        TabRincian.setBackground(new java.awt.Color(254, 255, 254));
        TabRincian.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Kepatuhan :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        TabRincian.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRincian.setName("TabRincian"); // NOI18N
        TabRincian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRincianMouseClicked(evt);
            }
        });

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

        tbRincianPetugas.setName("tbRincianPetugas"); // NOI18N
        ScrollPetugas.setViewportView(tbRincianPetugas);

        TabRincian.addTab("Per Petugas", ScrollPetugas);

        PanelAccorKepatuhan.add(TabRincian, java.awt.BorderLayout.CENTER);

        internalFrameKepatuhan.add(PanelAccorKepatuhan, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Kepatuhan Petugas (5 Momen)", internalFrameKepatuhan);

        internalFrameFasilitas.setBorder(null);
        internalFrameFasilitas.setName("internalFrameFasilitas"); // NOI18N
        internalFrameFasilitas.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollFasilitas.setName("ScrollFasilitas"); // NOI18N
        ScrollFasilitas.setOpaque(true);
        ScrollFasilitas.setPreferredSize(new java.awt.Dimension(44, 44));

        tbFasilitas.setName("tbFasilitas"); // NOI18N
        tbFasilitas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbFasilitasMouseClicked(evt);
            }
        });
        tbFasilitas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbFasilitasKeyReleased(evt);
            }
        });
        ScrollFasilitas.setViewportView(tbFasilitas);

        internalFrameFasilitas.add(ScrollFasilitas, java.awt.BorderLayout.CENTER);

        PanelAccorFasilitas.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccorFasilitas.setName("PanelAccorFasilitas"); // NOI18N
        PanelAccorFasilitas.setPreferredSize(new java.awt.Dimension(560, 43));
        PanelAccorFasilitas.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccorFasilitas.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccorFasilitas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorFasilitas.setSelected(true);
        ChkAccorFasilitas.setFocusable(false);
        ChkAccorFasilitas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccorFasilitas.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccorFasilitas.setName("ChkAccorFasilitas"); // NOI18N
        ChkAccorFasilitas.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccorFasilitas.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccorFasilitas.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorFasilitas.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccorFasilitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorFasilitasActionPerformed(evt);
            }
        });
        PanelAccorFasilitas.add(ChkAccorFasilitas, java.awt.BorderLayout.WEST);

        ScrollRuang.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRuang.setName("ScrollRuang"); // NOI18N

        tbRincianRuang.setName("tbRincianRuang"); // NOI18N
        ScrollRuang.setViewportView(tbRincianRuang);

        PanelAccorFasilitas.add(ScrollRuang, java.awt.BorderLayout.CENTER);

        internalFrameFasilitas.add(PanelAccorFasilitas, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Fasilitas Kebersihan Tangan", internalFrameFasilitas);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(45, 23));
        panelGlass5.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(70, 23));
        ThnCari.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                ThnCariItemStateChanged(evt);
            }
        });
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
            if(((TabRawat.getSelectedIndex()==0)&&(tabModeKepatuhan.getRowCount()==0))||((TabRawat.getSelectedIndex()==1)&&(tabModeFasilitas.getRowCount()==0))){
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
                    if(TabRawat.getSelectedIndex()==0){
                        switch (pilihan) {
                            case "Laporan 1 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='12' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN KEBERSIHAN TANGAN PETUGAS (5 MOMEN)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Peluang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Dilakukan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>NA</b></td>").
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
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='675px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanKebersihanTangan.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 2 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='12' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN KEBERSIHAN TANGAN PETUGAS (5 MOMEN)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Peluang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Dilakukan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>NA</b></td>").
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
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='675px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanKebersihanTangan.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 3 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='12' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP KEPATUHAN KEBERSIHAN TANGAN PETUGAS (5 MOMEN)<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Petugas Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Peluang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Dilakukan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>% Kepatuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 2</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 3</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Momen 5</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>NA</b></td>").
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
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='675px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapKepatuhanKebersihanTangan.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Petugas Diaudit\";\"Jml.Audit\";\"Peluang\";\"Dilakukan\";\"% Kepatuhan\";\"Momen 1\";\"Momen 2\";\"Momen 3\";\"Momen 4\";\"Momen 5\";\"NA\"\n");
                                for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbKepatuhan.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbKepatuhan.getValueAt(i,11),"")).append("\"\n");
                                }
                                f = new File("RekapKepatuhanKebersihanTangan.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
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
                                                    append("<font size='2' face='Tahoma'>REKAP FASILITAS KEBERSIHAN TANGAN<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>% Pemenuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Wastafel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Sabun</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='35px'><b>Tisu</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Antiseptik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Bebas Alat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Tempat Sampah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Handrub</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Poster</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeFasilitas.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbFasilitas.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='759px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapFasilitasKebersihanTangan.html");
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
                                                    append("<font size='2' face='Tahoma'>REKAP FASILITAS KEBERSIHAN TANGAN<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>% Pemenuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Wastafel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Sabun</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='35px'><b>Tisu</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Antiseptik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Bebas Alat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Tempat Sampah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Handrub</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Poster</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeFasilitas.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbFasilitas.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='759px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapFasilitasKebersihanTangan.wps");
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
                                                    append("<font size='2' face='Tahoma'>REKAP FASILITAS KEBERSIHAN TANGAN<br>PERIODE AUDIT TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>Periode</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Ruang Diaudit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Jml.Audit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Item Dinilai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Sesuai</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>% Pemenuhan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Wastafel</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Sabun</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='35px'><b>Tisu</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Antiseptik</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='52px'><b>Bebas Alat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Bersih</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Tempat Sampah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Handrub</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>Poster</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabModeFasilitas.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(Objects.toString(tbFasilitas.getValueAt(i,0),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,1),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,2),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,3),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,4),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,5),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,6),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,7),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,8),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,9),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,10),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,11),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,12),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,13),"")).append("</td>").
                                                    append("<td valign='top' align='right'>").append(Objects.toString(tbFasilitas.getValueAt(i,14),"")).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='759px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;
                                f = new File("RekapFasilitasKebersihanTangan.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"Periode\";\"Ruang Diaudit\";\"Jml.Audit\";\"Item Dinilai\";\"Sesuai\";\"% Pemenuhan\";\"Wastafel\";\"Sabun\";\"Tisu\";\"Antiseptik\";\"Bebas Alat\";\"Bersih\";\"Tempat Sampah\";\"Handrub\";\"Poster\"\n");
                                for (i = 0; i < tabModeFasilitas.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbFasilitas.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbFasilitas.getValueAt(i,14),"")).append("\"\n");
                                }
                                f = new File("RekapFasilitasKebersihanTangan.csv");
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
            if(((TabRawat.getSelectedIndex()==0)&&(tabModeKepatuhan.getRowCount()==0))||((TabRawat.getSelectedIndex()==1)&&(tabModeFasilitas.getRowCount()==0))){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa dibuat grafik...!!!!");
            }else{
                DefaultCategoryDataset dcd;
                JFreeChart freeChart;
                CategoryPlot areagrafik;
                NumberAxis sumbupersen;
                LineAndShapeRenderer rendergaris;
                BarRenderer renderbatang;
                ChartFrame cf;
                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih grafik..!","Pilihan Grafik",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Grafik Garis","Grafik Batang"},"Grafik Garis");
                if(pilihan==null){
                    pilihan="";
                }
                if(TabRawat.getSelectedIndex()==0){
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeKepatuhan.getRowCount()-1;i++){
                                if(tbKepatuhan.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"Kepatuhan Keseluruhan",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,5).toString()),"Kepatuhan Keseluruhan",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,6).toString().equals("-")){
                                    dcd.setValue(null,"Momen 1 : Sebelum Menyentuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,6).toString()),"Momen 1 : Sebelum Menyentuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"Momen 2 : Sebelum Tehnik Aseptik",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,7).toString()),"Momen 2 : Sebelum Tehnik Aseptik",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,8).toString().equals("-")){
                                    dcd.setValue(null,"Momen 3 : Setelah Terpapar Cairan Tubuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,8).toString()),"Momen 3 : Setelah Terpapar Cairan Tubuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,9).toString().equals("-")){
                                    dcd.setValue(null,"Momen 4 : Setelah Kontak Dengan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,9).toString()),"Momen 4 : Setelah Kontak Dengan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,10).toString().equals("-")){
                                    dcd.setValue(null,"Momen 5 : Setelah Kontak Dengan Lingkungan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,10).toString()),"Momen 5 : Setelah Kontak Dengan Lingkungan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Kepatuhan Kebersihan Tangan Petugas (5 Momen)","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah peluang yang dilakukan kebersihan tangan / jumlah peluang yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesPaint(2,new Color(31,119,180));
                            rendergaris.setSeriesPaint(3,new Color(44,160,44));
                            rendergaris.setSeriesPaint(4,new Color(255,127,14));
                            rendergaris.setSeriesPaint(5,new Color(148,103,189));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(2,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(3,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(4,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(5,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Kebersihan Tangan",freeChart);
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
                                if(tbKepatuhan.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"Kepatuhan Keseluruhan",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,5).toString()),"Kepatuhan Keseluruhan",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,6).toString().equals("-")){
                                    dcd.setValue(null,"Momen 1 : Sebelum Menyentuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,6).toString()),"Momen 1 : Sebelum Menyentuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"Momen 2 : Sebelum Tehnik Aseptik",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,7).toString()),"Momen 2 : Sebelum Tehnik Aseptik",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,8).toString().equals("-")){
                                    dcd.setValue(null,"Momen 3 : Setelah Terpapar Cairan Tubuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,8).toString()),"Momen 3 : Setelah Terpapar Cairan Tubuh Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,9).toString().equals("-")){
                                    dcd.setValue(null,"Momen 4 : Setelah Kontak Dengan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,9).toString()),"Momen 4 : Setelah Kontak Dengan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                                if(tbKepatuhan.getValueAt(i,10).toString().equals("-")){
                                    dcd.setValue(null,"Momen 5 : Setelah Kontak Dengan Lingkungan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbKepatuhan.getValueAt(i,10).toString()),"Momen 5 : Setelah Kontak Dengan Lingkungan Pasien",tbKepatuhan.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Kepatuhan Kebersihan Tangan Petugas (5 Momen)","Periode","% Kepatuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Kepatuhan = jumlah peluang yang dilakukan kebersihan tangan / jumlah peluang yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setSeriesPaint(2,new Color(31,119,180));
                            renderbatang.setSeriesPaint(3,new Color(44,160,44));
                            renderbatang.setSeriesPaint(4,new Color(255,127,14));
                            renderbatang.setSeriesPaint(5,new Color(148,103,189));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Kebersihan Tangan",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
                }else{
                    switch (pilihan) {
                        case "Grafik Garis":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeFasilitas.getRowCount()-1;i++){
                                if(tbFasilitas.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"Pemenuhan Keseluruhan",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,5).toString()),"Pemenuhan Keseluruhan",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,6).toString().equals("-")){
                                    dcd.setValue(null,"1. Tersedia Wastafel Dan Berfungsi Dengan Baik",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,6).toString()),"1. Tersedia Wastafel Dan Berfungsi Dengan Baik",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"2. Tersedia Sabun Cair Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,7).toString()),"2. Tersedia Sabun Cair Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,8).toString().equals("-")){
                                    dcd.setValue(null,"3. Tersedia Tisu Kertas Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,8).toString()),"3. Tersedia Tisu Kertas Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,9).toString().equals("-")){
                                    dcd.setValue(null,"4. Tersedia Cairan Antiseptik Untuk Cuci Tangan Di Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,9).toString()),"4. Tersedia Cairan Antiseptik Untuk Cuci Tangan Di Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,10).toString().equals("-")){
                                    dcd.setValue(null,"5. Wastafel Bebas Dari Peralatan Yang Tidak Tepat",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,10).toString()),"5. Wastafel Bebas Dari Peralatan Yang Tidak Tepat",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,11).toString().equals("-")){
                                    dcd.setValue(null,"6. Fasilitas Tempat Cuci Tangan Bersih",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,11).toString()),"6. Fasilitas Tempat Cuci Tangan Bersih",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,12).toString().equals("-")){
                                    dcd.setValue(null,"7. Ada Tempat Sampah Di Bawah Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,12).toString()),"7. Ada Tempat Sampah Di Bawah Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,13).toString().equals("-")){
                                    dcd.setValue(null,"8. Tersedia Handrub Di Setiap Ruangan",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,13).toString()),"8. Tersedia Handrub Di Setiap Ruangan",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,14).toString().equals("-")){
                                    dcd.setValue(null,"9. Tersedia Poster Kebersihan Tangan",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,14).toString()),"9. Tersedia Poster Kebersihan Tangan",tbFasilitas.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createLineChart("Grafik Pemenuhan Fasilitas Kebersihan Tangan","Periode","% Pemenuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Pemenuhan = jumlah item sesuai / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            rendergaris=(LineAndShapeRenderer)areagrafik.getRenderer();
                            rendergaris.setSeriesPaint(0,new Color(0,0,0));
                            rendergaris.setSeriesPaint(1,new Color(214,39,40));
                            rendergaris.setSeriesPaint(2,new Color(31,119,180));
                            rendergaris.setSeriesPaint(3,new Color(44,160,44));
                            rendergaris.setSeriesPaint(4,new Color(255,127,14));
                            rendergaris.setSeriesPaint(5,new Color(148,103,189));
                            rendergaris.setSeriesPaint(6,new Color(23,190,207));
                            rendergaris.setSeriesPaint(7,new Color(140,86,75));
                            rendergaris.setSeriesPaint(8,new Color(227,119,194));
                            rendergaris.setSeriesPaint(9,new Color(188,189,34));
                            rendergaris.setSeriesStroke(0,new BasicStroke(3.5f));
                            rendergaris.setSeriesStroke(1,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(2,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(3,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(4,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(5,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(6,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(7,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(8,new BasicStroke(2.5f));
                            rendergaris.setSeriesStroke(9,new BasicStroke(2.5f));
                            rendergaris.setBaseShapesVisible(true);
                            rendergaris.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            rendergaris.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Kebersihan Tangan",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                        case "Grafik Batang":
                            dcd=new DefaultCategoryDataset();
                            for(i=0;i<tabModeFasilitas.getRowCount()-1;i++){
                                if(tbFasilitas.getValueAt(i,5).toString().equals("-")){
                                    dcd.setValue(null,"Pemenuhan Keseluruhan",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,5).toString()),"Pemenuhan Keseluruhan",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,6).toString().equals("-")){
                                    dcd.setValue(null,"1. Tersedia Wastafel Dan Berfungsi Dengan Baik",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,6).toString()),"1. Tersedia Wastafel Dan Berfungsi Dengan Baik",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,7).toString().equals("-")){
                                    dcd.setValue(null,"2. Tersedia Sabun Cair Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,7).toString()),"2. Tersedia Sabun Cair Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,8).toString().equals("-")){
                                    dcd.setValue(null,"3. Tersedia Tisu Kertas Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,8).toString()),"3. Tersedia Tisu Kertas Di Setiap Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,9).toString().equals("-")){
                                    dcd.setValue(null,"4. Tersedia Cairan Antiseptik Untuk Cuci Tangan Di Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,9).toString()),"4. Tersedia Cairan Antiseptik Untuk Cuci Tangan Di Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,10).toString().equals("-")){
                                    dcd.setValue(null,"5. Wastafel Bebas Dari Peralatan Yang Tidak Tepat",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,10).toString()),"5. Wastafel Bebas Dari Peralatan Yang Tidak Tepat",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,11).toString().equals("-")){
                                    dcd.setValue(null,"6. Fasilitas Tempat Cuci Tangan Bersih",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,11).toString()),"6. Fasilitas Tempat Cuci Tangan Bersih",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,12).toString().equals("-")){
                                    dcd.setValue(null,"7. Ada Tempat Sampah Di Bawah Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,12).toString()),"7. Ada Tempat Sampah Di Bawah Wastafel",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,13).toString().equals("-")){
                                    dcd.setValue(null,"8. Tersedia Handrub Di Setiap Ruangan",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,13).toString()),"8. Tersedia Handrub Di Setiap Ruangan",tbFasilitas.getValueAt(i,0).toString());
                                }
                                if(tbFasilitas.getValueAt(i,14).toString().equals("-")){
                                    dcd.setValue(null,"9. Tersedia Poster Kebersihan Tangan",tbFasilitas.getValueAt(i,0).toString());
                                }else{
                                    dcd.setValue(Double.parseDouble(tbFasilitas.getValueAt(i,14).toString()),"9. Tersedia Poster Kebersihan Tangan",tbFasilitas.getValueAt(i,0).toString());
                                }
                            }
                            freeChart=ChartFactory.createBarChart("Grafik Pemenuhan Fasilitas Kebersihan Tangan","Periode","% Pemenuhan",dcd,PlotOrientation.VERTICAL,true,true,false);
                            freeChart.addSubtitle(new TextTitle("Periode "+CmbPeriode.getSelectedItem()+" Tahun "+ThnCari.getSelectedItem()));
                            if(!TCari.getText().trim().equals("")){
                                freeChart.addSubtitle(new TextTitle("Key Word : "+TCari.getText().trim()));
                            }
                            freeChart.addSubtitle(new TextTitle("% Pemenuhan = jumlah item sesuai / jumlah item yang dinilai (NA tidak dihitung) x 100",new Font("Tahoma",Font.PLAIN,11)));
                            areagrafik=freeChart.getCategoryPlot();
                            areagrafik.setBackgroundPaint(Color.WHITE);
                            areagrafik.setRangeGridlinePaint(Color.LIGHT_GRAY);
                            sumbupersen=(NumberAxis)areagrafik.getRangeAxis();
                            sumbupersen.setRange(0,110);
                            sumbupersen.setTickUnit(new NumberTickUnit(10));
                            renderbatang=(BarRenderer)areagrafik.getRenderer();
                            renderbatang.setSeriesPaint(0,new Color(0,0,0));
                            renderbatang.setSeriesPaint(1,new Color(214,39,40));
                            renderbatang.setSeriesPaint(2,new Color(31,119,180));
                            renderbatang.setSeriesPaint(3,new Color(44,160,44));
                            renderbatang.setSeriesPaint(4,new Color(255,127,14));
                            renderbatang.setSeriesPaint(5,new Color(148,103,189));
                            renderbatang.setSeriesPaint(6,new Color(23,190,207));
                            renderbatang.setSeriesPaint(7,new Color(140,86,75));
                            renderbatang.setSeriesPaint(8,new Color(227,119,194));
                            renderbatang.setSeriesPaint(9,new Color(188,189,34));
                            renderbatang.setShadowVisible(false);
                            renderbatang.setItemMargin(0.05);
                            renderbatang.setBaseItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}",new DecimalFormat("0.#")));
                            renderbatang.setBaseItemLabelsVisible(true);
                            cf=new ChartFrame("Grafik Kepatuhan Kebersihan Tangan",freeChart);
                            cf.setSize(internalFrame1.getWidth(),internalFrame1.getHeight());
                            cf.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
                            cf.setLocationRelativeTo(internalFrame1);
                            cf.setAlwaysOnTop(true);
                            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
                            cf.setVisible(true);
                            break;
                    }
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
        if(TabRawat.getSelectedIndex()==0){
            if((new File("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilKepatuhan());
            }
        }else if(TabRawat.getSelectedIndex()==1){
            if((new File("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem")>60)){
                JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
                BtnAll.requestFocus();
            }else{
                runBackground(() ->tampilFasilitas());
            }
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
        if(TabRawat.getSelectedIndex()==0){
            runBackground(() ->{
                unduhPegawai();
                unduhKepatuhan();
                tampilKepatuhan();
            });
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->{
                unduhRuang();
                unduhFasilitas();
                tampilFasilitas();
            });
        }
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

    private void ChkAccorKepatuhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorKepatuhanActionPerformed
        if(tbKepatuhan.getSelectedRow()!= -1){
            isMenuKepatuhan();
            tampilRincianKepatuhan();
        }else{
            ChkAccorKepatuhan.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorKepatuhanActionPerformed

    private void tbKepatuhanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbKepatuhanMouseClicked
        if(tabModeKepatuhan.getRowCount()!=0){
            try {
                isMenuKepatuhan();
                if(tbKepatuhan.getSelectedRow()!= -1){
                    tampilRincianKepatuhan();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbKepatuhanMouseClicked

    private void tbKepatuhanKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbKepatuhanKeyReleased
        if(tabModeKepatuhan.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbKepatuhan.getSelectedRow()!= -1){
                    tampilRincianKepatuhan();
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

    private void ThnCariItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_ThnCariItemStateChanged
        if((evt.getStateChange()==java.awt.event.ItemEvent.SELECTED)&&(this.isActive()==true)){
            if(TabRawat.getSelectedIndex()==0){
                if(new File("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem")<=60)){
                    runBackground(() ->tampilKepatuhan());
                }else{
                    runBackground(() ->{
                        unduhPegawai();
                        unduhKepatuhan();
                        tampilKepatuhan();
                    });
                }
            }else if(TabRawat.getSelectedIndex()==1){
                if(new File("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem")<=60)){
                    runBackground(() ->tampilFasilitas());
                }else{
                    runBackground(() ->{
                        unduhRuang();
                        unduhFasilitas();
                        tampilFasilitas();
                    });
                }
            }
        }
    }//GEN-LAST:event_ThnCariItemStateChanged

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
            if(new File("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilKepatuhan());
            }else{
                runBackground(() ->{
                    unduhPegawai();
                    unduhKepatuhan();
                    tampilKepatuhan();
                });
            }
        }else if(TabRawat.getSelectedIndex()==1){
            if(new File("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampilFasilitas());
            }else{
                runBackground(() ->{
                    unduhRuang();
                    unduhFasilitas();
                    tampilFasilitas();
                });
            }
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void TabRincianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRincianMouseClicked
        if(tbKepatuhan.getSelectedRow()!= -1){
            tampilRincianKepatuhan();
        }
    }//GEN-LAST:event_TabRincianMouseClicked

    private void ChkAccorFasilitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorFasilitasActionPerformed
        if(tbFasilitas.getSelectedRow()!= -1){
            isMenuFasilitas();
            tampilRincianFasilitas();
        }else{
            ChkAccorFasilitas.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorFasilitasActionPerformed

    private void tbFasilitasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbFasilitasMouseClicked
        if(tabModeFasilitas.getRowCount()!=0){
            try {
                isMenuFasilitas();
                if(tbFasilitas.getSelectedRow()!= -1){
                    tampilRincianFasilitas();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbFasilitasMouseClicked

    private void tbFasilitasKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbFasilitasKeyReleased
        if(tabModeFasilitas.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbFasilitas.getSelectedRow()!= -1){
                    tampilRincianFasilitas();
                }
            }
        }
    }//GEN-LAST:event_tbFasilitasKeyReleased

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRekapKepatuhanKebersihanTangan dialog = new DlgRekapKepatuhanKebersihanTangan(new javax.swing.JFrame(), true);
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
    private widget.CekBox ChkAccorFasilitas;
    private widget.CekBox ChkAccorKepatuhan;
    private widget.ComboBox CmbPeriode;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.PanelBiasa PanelAccorFasilitas;
    private widget.PanelBiasa PanelAccorKepatuhan;
    private widget.ScrollPane ScrollDepartemen;
    private widget.ScrollPane ScrollFasilitas;
    private widget.ScrollPane ScrollJabatan;
    private widget.ScrollPane ScrollKepatuhan;
    private widget.ScrollPane ScrollPetugas;
    private widget.ScrollPane ScrollRuang;
    private widget.TextBox TCari;
    private widget.TabPane TabRawat;
    private widget.TabPane TabRincian;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrameFasilitas;
    private widget.InternalFrame internalFrameKepatuhan;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbFasilitas;
    private widget.Table tbKepatuhan;
    private widget.Table tbRincianDepartemen;
    private widget.Table tbRincianJabatan;
    private widget.Table tbRincianPetugas;
    private widget.Table tbRincianRuang;
    // End of variables declaration//GEN-END:variables

    private void unduhPegawai(){
        try{
            file=new File("./cache/rekapkebersihantanganpegawai.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pegawai.nik,pegawai.nama,pegawai.jbtn,pegawai.departemen from pegawai order by binary pegawai.nik");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NIK\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Nama\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Jabatan\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Departemen\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapkebersihantanganpegawai\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/rekapkebersihantangandepartemen.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select departemen.dep_id,departemen.nama from departemen order by departemen.nama");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"KodeDepartemen\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaDepartemen\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapkebersihantangandepartemen\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhRuang(){
        try{
            file=new File("./cache/rekapkebersihantanganruang.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select ruang_audit_kepatuhan.id_ruang,ruang_audit_kepatuhan.nama_ruang from ruang_audit_kepatuhan order by binary ruang_audit_kepatuhan.id_ruang");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaRuang\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapkebersihantanganruang\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhKepatuhan(){
        try{
            file=new File("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_cuci_tangan_medis.nik,audit_cuci_tangan_medis.tanggal,audit_cuci_tangan_medis.sebelum_menyentuh_pasien,audit_cuci_tangan_medis.sebelum_tehnik_aseptik,audit_cuci_tangan_medis.setelah_terpapar_cairan_tubuh_pasien,audit_cuci_tangan_medis.setelah_kontak_dengan_pasien,audit_cuci_tangan_medis.setelah_kontak_dengan_lingkungan_pasien from audit_cuci_tangan_medis where audit_cuci_tangan_medis.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NIK\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"SebelumMenyentuhPasien\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SebelumTehnikAseptik\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SetelahTerpaparCairanTubuhPasien\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SetelahKontakDenganPasien\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"SetelahKontakDenganLingkunganPasien\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapkebersihantanganmedis\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void unduhFasilitas(){
        try{
            file=new File("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select audit_fasilitas_kebersihan_tangan.id_ruang,audit_fasilitas_kebersihan_tangan.tanggal,audit_fasilitas_kebersihan_tangan.audit1,audit_fasilitas_kebersihan_tangan.audit2,audit_fasilitas_kebersihan_tangan.audit3,audit_fasilitas_kebersihan_tangan.audit4,audit_fasilitas_kebersihan_tangan.audit5,audit_fasilitas_kebersihan_tangan.audit6,audit_fasilitas_kebersihan_tangan.audit7,audit_fasilitas_kebersihan_tangan.audit8,audit_fasilitas_kebersihan_tangan.audit9 from audit_fasilitas_kebersihan_tangan where audit_fasilitas_kebersihan_tangan.tanggal between ? and ?");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdRuang\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(2)).substring(0,19)).append("\",\"Audit1\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit2\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit3\":\"").append(String.valueOf(rs.getString(5)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit4\":\"").append(String.valueOf(rs.getString(6)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit5\":\"").append(String.valueOf(rs.getString(7)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit6\":\"").append(String.valueOf(rs.getString(8)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit7\":\"").append(String.valueOf(rs.getString(9)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit8\":\"").append(String.valueOf(rs.getString(10)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Audit9\":\"").append(String.valueOf(rs.getString(11)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"rekapkebersihantanganfasilitas\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void bacaPegawai() throws Exception{
        cari=TCari.getText().trim().toLowerCase();
        myObj = new FileReader("./cache/rekapkebersihantanganpegawai.iyem");
        root = mapper.readTree(myObj);
        datapegawai = root.path("rekapkebersihantanganpegawai");
        myObj.close();
        
        myObj = new FileReader("./cache/rekapkebersihantangandepartemen.iyem");
        root = mapper.readTree(myObj);
        datadepartemen = root.path("rekapkebersihantangandepartemen");
        myObj.close();
        root = null;

        departemenpegawai=new int[datapegawai.size()];
        cocokpegawai=new boolean[datapegawai.size()];
        for(i=0;i<datapegawai.size();i++){
            departemenpegawai[i]=-1;
            for(j=0;j<datadepartemen.size();j++){
                if(datadepartemen.get(j).path("KodeDepartemen").asText().equals(datapegawai.get(i).path("Departemen").asText())){
                    departemenpegawai[i]=j;
                    break;
                }
            }
            if(departemenpegawai[i]>=0){
                cocokpegawai[i]=cari.equals("")||datapegawai.get(i).path("NIK").asText().toLowerCase().contains(cari)||datapegawai.get(i).path("Nama").asText().toLowerCase().contains(cari)||
                        datapegawai.get(i).path("Jabatan").asText().toLowerCase().contains(cari)||datadepartemen.get(departemenpegawai[i]).path("NamaDepartemen").asText().toLowerCase().contains(cari);
            }
        }
    }

    private void bacaRuang() throws Exception{
        cari=TCari.getText().trim().toLowerCase();
        myObj = new FileReader("./cache/rekapkebersihantanganruang.iyem");
        root = mapper.readTree(myObj);
        dataruang = root.path("rekapkebersihantanganruang");
        myObj.close();
        root = null;

        cocokruang=new boolean[dataruang.size()];
        for(i=0;i<dataruang.size();i++){
            cocokruang[i]=cari.equals("")||dataruang.get(i).path("IdRuang").asText().toLowerCase().contains(cari)||dataruang.get(i).path("NamaRuang").asText().toLowerCase().contains(cari);
        }
    }

    private void kosongkanData(){
        dataaudit=null;
        datapegawai=null;
        datadepartemen=null;
        dataruang=null;
        departemenpegawai=null;
        jabatanpegawai=null;
        cocokpegawai=null;
        cocokruang=null;
        daftarjabatan=null;
        jumlah=null;
        audit=null;
        na=null;
        ya=null;
        dinilai=null;
        sudahdihitung=null;
        sudahdihitungperiode=null;
        urutan=null;
    }

    private void tampilKepatuhan(){
        Valid.tabelKosong(tabModeKepatuhan);
        Valid.tabelKosong(tabModeJabatan);
        Valid.tabelKosong(tabModeDepartemen);
        Valid.tabelKosong(tabModePetugas);
        try{
            bacaPegawai();
            myObj = new FileReader("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapkebersihantanganmedis");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            na=new int[13];
            ya=new int[13][6];
            dinilai=new int[13][6];
            sudahdihitungperiode=new boolean[datapegawai.size()][13];
            for(JsonNode list:dataaudit){
                indekspegawai=-1;
                awal=0;
                akhir=datapegawai.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokpegawai[tengah]==true){
                            indekspegawai=tengah;
                        }
                        break;
                    }
                }
                if(indekspegawai>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indekspegawai][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indekspegawai][periode]=true;
                    }
                    if(sudahdihitungperiode[indekspegawai][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indekspegawai][0]=true;
                    }
                    if(list.path("SebelumMenyentuhPasien").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                    }else if(list.path("SebelumMenyentuhPasien").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                    }else if(list.path("SebelumMenyentuhPasien").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SebelumTehnikAseptik").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                    }else if(list.path("SebelumTehnikAseptik").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                    }else if(list.path("SebelumTehnikAseptik").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                    }else if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                    }else if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SetelahKontakDenganPasien").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                    }else if(list.path("SetelahKontakDenganPasien").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                    }else if(list.path("SetelahKontakDenganPasien").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                    if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                    }else if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                    }else if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("NA")){
                        na[periode]++;
                        na[0]++;
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeKepatuhan.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),(dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),
                            (dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),(dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),
                            (dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),(dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeKepatuhan.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),(dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),
                            (dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),(dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),
                            (dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),(dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),
                            ""+na[i]
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeKepatuhan.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),""+na[0]
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeKepatuhan.getRowCount()>0?tabModeKepatuhan.getRowCount()-1:0));
    }

    private void tampilRincianKepatuhan(){
        Valid.tabelKosong(tabModeJabatan);
        Valid.tabelKosong(tabModeDepartemen);
        Valid.tabelKosong(tabModePetugas);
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
                try{
                    bacaPegawai();
                    myObj = new FileReader("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapkebersihantanganmedis");
                    myObj.close();
                    root = null;
                    daftarjabatan=new String[datapegawai.size()];
                    for(i=0;i<datapegawai.size();i++){
                        daftarjabatan[i]=datapegawai.get(i).path("Jabatan").asText();
                    }
                    Arrays.sort(daftarjabatan,String.CASE_INSENSITIVE_ORDER);
                    jumlahjabatan=0;
                    for(i=0;i<daftarjabatan.length;i++){
                        if((jumlahjabatan==0)||(daftarjabatan[i].equalsIgnoreCase(daftarjabatan[jumlahjabatan-1])==false)){
                            daftarjabatan[jumlahjabatan]=daftarjabatan[i];
                            jumlahjabatan++;
                        }
                    }
                    jabatanpegawai=new int[datapegawai.size()];
                    for(i=0;i<datapegawai.size();i++){
                        jabatanpegawai[i]=Arrays.binarySearch(daftarjabatan,0,jumlahjabatan,datapegawai.get(i).path("Jabatan").asText(),String.CASE_INSENSITIVE_ORDER);
                    }
                    jumlah=new int[jumlahjabatan];
                    audit=new int[jumlahjabatan];
                    ya=new int[jumlahjabatan][6];
                    dinilai=new int[jumlahjabatan][6];
                    sudahdihitung=new boolean[datapegawai.size()];
                    for(JsonNode list:dataaudit){
                        if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            indekspegawai=-1;
                            awal=0;
                            akhir=datapegawai.size()-1;
                            while(awal<=akhir){
                                tengah=(awal+akhir)/2;
                                banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                                if(banding<0){
                                    awal=tengah+1;
                                }else if(banding>0){
                                    akhir=tengah-1;
                                }else{
                                    if(cocokpegawai[tengah]==true){
                                        indekspegawai=tengah;
                                    }
                                    break;
                                }
                            }
                            if(indekspegawai>=0){
                                kelompok=jabatanpegawai[indekspegawai];
                                if(sudahdihitung[indekspegawai]==false){
                                    jumlah[kelompok]++;
                                    sudahdihitung[indekspegawai]=true;
                                }
                                if(list.path("SebelumMenyentuhPasien").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SebelumMenyentuhPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SebelumTehnikAseptik").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SebelumTehnikAseptik").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahKontakDenganPasien").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahKontakDenganPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                }
                            }
                        }
                    }
                    for(i=0;i<jumlahjabatan;i++){
                        if(jumlah[i]>0){
                            tabModeJabatan.addRow(new Object[]{
                                daftarjabatan[i],""+jumlah[i],""+dinilai[i][0],""+ya[i][0],(dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),
                                (dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),(dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),
                                (dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),(dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),
                                (dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0))
                            });
                        }
                    }
                    if(tabModeJabatan.getRowCount()>0){
                        i=tbKepatuhan.getSelectedRow();
                        tabModeJabatan.addRow(new Object[]{
                            "Total :",tbKepatuhan.getValueAt(i,1),tbKepatuhan.getValueAt(i,3),tbKepatuhan.getValueAt(i,4),tbKepatuhan.getValueAt(i,5),tbKepatuhan.getValueAt(i,6),tbKepatuhan.getValueAt(i,7),tbKepatuhan.getValueAt(i,8),tbKepatuhan.getValueAt(i,9),tbKepatuhan.getValueAt(i,10)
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
                    bacaPegawai();
                    myObj = new FileReader("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapkebersihantanganmedis");
                    myObj.close();
                    root = null;
                    jumlah=new int[datadepartemen.size()];
                    audit=new int[datadepartemen.size()];
                    ya=new int[datadepartemen.size()][6];
                    dinilai=new int[datadepartemen.size()][6];
                    sudahdihitung=new boolean[datapegawai.size()];
                    for(JsonNode list:dataaudit){
                        if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            indekspegawai=-1;
                            awal=0;
                            akhir=datapegawai.size()-1;
                            while(awal<=akhir){
                                tengah=(awal+akhir)/2;
                                banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                                if(banding<0){
                                    awal=tengah+1;
                                }else if(banding>0){
                                    akhir=tengah-1;
                                }else{
                                    if(cocokpegawai[tengah]==true){
                                        indekspegawai=tengah;
                                    }
                                    break;
                                }
                            }
                            if(indekspegawai>=0){
                                kelompok=departemenpegawai[indekspegawai];
                                if(sudahdihitung[indekspegawai]==false){
                                    jumlah[kelompok]++;
                                    sudahdihitung[indekspegawai]=true;
                                }
                                if(list.path("SebelumMenyentuhPasien").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SebelumMenyentuhPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SebelumTehnikAseptik").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SebelumTehnikAseptik").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahKontakDenganPasien").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahKontakDenganPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                }
                            }
                        }
                    }
                    for(i=0;i<datadepartemen.size();i++){
                        if(jumlah[i]>0){
                            tabModeDepartemen.addRow(new Object[]{
                                datadepartemen.get(i).path("NamaDepartemen").asText(),""+jumlah[i],""+dinilai[i][0],""+ya[i][0],
                                (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),(dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),
                                (dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),(dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),
                                (dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),(dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0))
                            });
                        }
                    }
                    if(tabModeDepartemen.getRowCount()>0){
                        i=tbKepatuhan.getSelectedRow();
                        tabModeDepartemen.addRow(new Object[]{
                            "Total :",tbKepatuhan.getValueAt(i,1),tbKepatuhan.getValueAt(i,3),tbKepatuhan.getValueAt(i,4),tbKepatuhan.getValueAt(i,5),tbKepatuhan.getValueAt(i,6),tbKepatuhan.getValueAt(i,7),tbKepatuhan.getValueAt(i,8),tbKepatuhan.getValueAt(i,9),tbKepatuhan.getValueAt(i,10)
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
                    bacaPegawai();
                    myObj = new FileReader("./cache/rekapkebersihantanganmedis"+ThnCari.getSelectedItem()+".iyem");
                    root = mapper.readTree(myObj);
                    dataaudit = root.path("rekapkebersihantanganmedis");
                    myObj.close();
                    root = null;
                    jumlah=new int[datapegawai.size()];
                    audit=new int[datapegawai.size()];
                    ya=new int[datapegawai.size()][6];
                    dinilai=new int[datapegawai.size()][6];
                    sudahdihitung=new boolean[datapegawai.size()];
                    for(JsonNode list:dataaudit){
                        if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                            indekspegawai=-1;
                            awal=0;
                            akhir=datapegawai.size()-1;
                            while(awal<=akhir){
                                tengah=(awal+akhir)/2;
                                banding=datapegawai.get(tengah).path("NIK").asText().compareTo(list.path("NIK").asText());
                                if(banding<0){
                                    awal=tengah+1;
                                }else if(banding>0){
                                    akhir=tengah-1;
                                }else{
                                    if(cocokpegawai[tengah]==true){
                                        indekspegawai=tengah;
                                    }
                                    break;
                                }
                            }
                            if(indekspegawai>=0){
                                kelompok=indekspegawai;
                                if(sudahdihitung[indekspegawai]==false){
                                    jumlah[kelompok]++;
                                    sudahdihitung[indekspegawai]=true;
                                }
                                if(list.path("SebelumMenyentuhPasien").asText().equals("Ya")){
                                    ya[kelompok][1]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SebelumMenyentuhPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][1]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SebelumTehnikAseptik").asText().equals("Ya")){
                                    ya[kelompok][2]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SebelumTehnikAseptik").asText().equals("Tidak")){
                                    dinilai[kelompok][2]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Ya")){
                                    ya[kelompok][3]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahTerpaparCairanTubuhPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][3]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahKontakDenganPasien").asText().equals("Ya")){
                                    ya[kelompok][4]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahKontakDenganPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][4]++;
                                    dinilai[kelompok][0]++;
                                }
                                if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Ya")){
                                    ya[kelompok][5]++;
                                    ya[kelompok][0]++;
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                }else if(list.path("SetelahKontakDenganLingkunganPasien").asText().equals("Tidak")){
                                    dinilai[kelompok][5]++;
                                    dinilai[kelompok][0]++;
                                }
                            }
                        }
                    }
                    urutan=new Integer[datapegawai.size()];
                    jumlahkelompok=0;
                    for(i=0;i<datapegawai.size();i++){
                        if(jumlah[i]>0){
                            urutan[jumlahkelompok]=i;
                            jumlahkelompok++;
                        }
                    }
                    Arrays.sort(urutan,0,jumlahkelompok,(pegawai1,pegawai2)->{
                        banding=(datapegawai.get(pegawai1).path("NIK").asText()+" "+datapegawai.get(pegawai1).path("Nama").asText()).compareToIgnoreCase(datapegawai.get(pegawai2).path("NIK").asText()+" "+datapegawai.get(pegawai2).path("Nama").asText());
                        if(banding==0){
                            banding=pegawai1-pegawai2;
                        }
                        return banding;
                    });
                    for(i=0;i<jumlahkelompok;i++){
                        tabModePetugas.addRow(new Object[]{
                            datapegawai.get(urutan[i]).path("NIK").asText()+" "+datapegawai.get(urutan[i]).path("Nama").asText(),""+jumlah[urutan[i]],""+dinilai[urutan[i]][0],
                            ""+ya[urutan[i]][0],(dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),
                            (dinilai[urutan[i]][1]==0?"-":""+(Math.round(ya[urutan[i]][1]*1000.0/dinilai[urutan[i]][1])/10.0)),
                            (dinilai[urutan[i]][2]==0?"-":""+(Math.round(ya[urutan[i]][2]*1000.0/dinilai[urutan[i]][2])/10.0)),
                            (dinilai[urutan[i]][3]==0?"-":""+(Math.round(ya[urutan[i]][3]*1000.0/dinilai[urutan[i]][3])/10.0)),
                            (dinilai[urutan[i]][4]==0?"-":""+(Math.round(ya[urutan[i]][4]*1000.0/dinilai[urutan[i]][4])/10.0)),
                            (dinilai[urutan[i]][5]==0?"-":""+(Math.round(ya[urutan[i]][5]*1000.0/dinilai[urutan[i]][5])/10.0))
                        });
                    }
                    if(tabModePetugas.getRowCount()>0){
                        i=tbKepatuhan.getSelectedRow();
                        tabModePetugas.addRow(new Object[]{
                            "Total :",tbKepatuhan.getValueAt(i,1),tbKepatuhan.getValueAt(i,3),tbKepatuhan.getValueAt(i,4),tbKepatuhan.getValueAt(i,5),tbKepatuhan.getValueAt(i,6),tbKepatuhan.getValueAt(i,7),tbKepatuhan.getValueAt(i,8),tbKepatuhan.getValueAt(i,9),tbKepatuhan.getValueAt(i,10)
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

    private void tampilFasilitas(){
        Valid.tabelKosong(tabModeFasilitas);
        Valid.tabelKosong(tabModeRuang);
        try{
            bacaRuang();
            myObj = new FileReader("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem");
            root = mapper.readTree(myObj);
            dataaudit = root.path("rekapkebersihantanganfasilitas");
            myObj.close();
            root = null;
            jumlah=new int[13];
            audit=new int[13];
            ya=new int[13][10];
            dinilai=new int[13][10];
            sudahdihitungperiode=new boolean[dataruang.size()][13];
            for(JsonNode list:dataaudit){
                indeksruang=-1;
                awal=0;
                akhir=dataruang.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokruang[tengah]==true){
                            indeksruang=tengah;
                        }
                        break;
                    }
                }
                if(indeksruang>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(list.path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(list.path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    audit[periode]++;
                    audit[0]++;
                    if(sudahdihitungperiode[indeksruang][periode]==false){
                        jumlah[periode]++;
                        sudahdihitungperiode[indeksruang][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksruang][0]==false){
                        jumlah[0]++;
                        sudahdihitungperiode[indeksruang][0]=true;
                    }
                    if(list.path("Audit1").asText().equals("Ya")){
                        ya[periode][1]++;
                        ya[periode][0]++;
                        ya[0][1]++;
                        ya[0][0]++;
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit1").asText().equals("Tidak")){
                        dinilai[periode][1]++;
                        dinilai[periode][0]++;
                        dinilai[0][1]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit2").asText().equals("Ya")){
                        ya[periode][2]++;
                        ya[periode][0]++;
                        ya[0][2]++;
                        ya[0][0]++;
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit2").asText().equals("Tidak")){
                        dinilai[periode][2]++;
                        dinilai[periode][0]++;
                        dinilai[0][2]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit3").asText().equals("Ya")){
                        ya[periode][3]++;
                        ya[periode][0]++;
                        ya[0][3]++;
                        ya[0][0]++;
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit3").asText().equals("Tidak")){
                        dinilai[periode][3]++;
                        dinilai[periode][0]++;
                        dinilai[0][3]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit4").asText().equals("Ya")){
                        ya[periode][4]++;
                        ya[periode][0]++;
                        ya[0][4]++;
                        ya[0][0]++;
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit4").asText().equals("Tidak")){
                        dinilai[periode][4]++;
                        dinilai[periode][0]++;
                        dinilai[0][4]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit5").asText().equals("Ya")){
                        ya[periode][5]++;
                        ya[periode][0]++;
                        ya[0][5]++;
                        ya[0][0]++;
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit5").asText().equals("Tidak")){
                        dinilai[periode][5]++;
                        dinilai[periode][0]++;
                        dinilai[0][5]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit6").asText().equals("Ya")){
                        ya[periode][6]++;
                        ya[periode][0]++;
                        ya[0][6]++;
                        ya[0][0]++;
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit6").asText().equals("Tidak")){
                        dinilai[periode][6]++;
                        dinilai[periode][0]++;
                        dinilai[0][6]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit7").asText().equals("Ya")){
                        ya[periode][7]++;
                        ya[periode][0]++;
                        ya[0][7]++;
                        ya[0][0]++;
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit7").asText().equals("Tidak")){
                        dinilai[periode][7]++;
                        dinilai[periode][0]++;
                        dinilai[0][7]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit8").asText().equals("Ya")){
                        ya[periode][8]++;
                        ya[periode][0]++;
                        ya[0][8]++;
                        ya[0][0]++;
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit8").asText().equals("Tidak")){
                        dinilai[periode][8]++;
                        dinilai[periode][0]++;
                        dinilai[0][8]++;
                        dinilai[0][0]++;
                    }
                    if(list.path("Audit9").asText().equals("Ya")){
                        ya[periode][9]++;
                        ya[periode][0]++;
                        ya[0][9]++;
                        ya[0][0]++;
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                    }else if(list.path("Audit9").asText().equals("Tidak")){
                        dinilai[periode][9]++;
                        dinilai[periode][0]++;
                        dinilai[0][9]++;
                        dinilai[0][0]++;
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(audit[i]>0){
                        tabModeFasilitas.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),(dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),
                            (dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),(dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),
                            (dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),(dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),
                            (dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),(dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),
                            (dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),(dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0))
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(audit[i]>0){
                        tabModeFasilitas.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlah[i],""+audit[i],""+dinilai[i][0],""+ya[i][0],
                            (dinilai[i][0]==0?"-":""+(Math.round(ya[i][0]*1000.0/dinilai[i][0])/10.0)),(dinilai[i][1]==0?"-":""+(Math.round(ya[i][1]*1000.0/dinilai[i][1])/10.0)),
                            (dinilai[i][2]==0?"-":""+(Math.round(ya[i][2]*1000.0/dinilai[i][2])/10.0)),(dinilai[i][3]==0?"-":""+(Math.round(ya[i][3]*1000.0/dinilai[i][3])/10.0)),
                            (dinilai[i][4]==0?"-":""+(Math.round(ya[i][4]*1000.0/dinilai[i][4])/10.0)),(dinilai[i][5]==0?"-":""+(Math.round(ya[i][5]*1000.0/dinilai[i][5])/10.0)),
                            (dinilai[i][6]==0?"-":""+(Math.round(ya[i][6]*1000.0/dinilai[i][6])/10.0)),(dinilai[i][7]==0?"-":""+(Math.round(ya[i][7]*1000.0/dinilai[i][7])/10.0)),
                            (dinilai[i][8]==0?"-":""+(Math.round(ya[i][8]*1000.0/dinilai[i][8])/10.0)),(dinilai[i][9]==0?"-":""+(Math.round(ya[i][9]*1000.0/dinilai[i][9])/10.0))
                        });
                    }
                }
            }
            if(audit[0]>0){
                tabModeFasilitas.addRow(new Object[]{
                    "Total :",""+jumlah[0],""+audit[0],""+dinilai[0][0],""+ya[0][0],(dinilai[0][0]==0?"-":""+(Math.round(ya[0][0]*1000.0/dinilai[0][0])/10.0)),
                    (dinilai[0][1]==0?"-":""+(Math.round(ya[0][1]*1000.0/dinilai[0][1])/10.0)),(dinilai[0][2]==0?"-":""+(Math.round(ya[0][2]*1000.0/dinilai[0][2])/10.0)),
                    (dinilai[0][3]==0?"-":""+(Math.round(ya[0][3]*1000.0/dinilai[0][3])/10.0)),(dinilai[0][4]==0?"-":""+(Math.round(ya[0][4]*1000.0/dinilai[0][4])/10.0)),
                    (dinilai[0][5]==0?"-":""+(Math.round(ya[0][5]*1000.0/dinilai[0][5])/10.0)),(dinilai[0][6]==0?"-":""+(Math.round(ya[0][6]*1000.0/dinilai[0][6])/10.0)),
                    (dinilai[0][7]==0?"-":""+(Math.round(ya[0][7]*1000.0/dinilai[0][7])/10.0)),(dinilai[0][8]==0?"-":""+(Math.round(ya[0][8]*1000.0/dinilai[0][8])/10.0)),
                    (dinilai[0][9]==0?"-":""+(Math.round(ya[0][9]*1000.0/dinilai[0][9])/10.0))
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeFasilitas.getRowCount()>0?tabModeFasilitas.getRowCount()-1:0));
    }

    private void tampilRincianFasilitas(){
        Valid.tabelKosong(tabModeRuang);
        if((ceksukses==false)&&(ScrollRuang.isVisible()==true)){
            namaperiode=tbFasilitas.getValueAt(tbFasilitas.getSelectedRow(),0).toString();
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
            try{
                bacaRuang();
                myObj = new FileReader("./cache/rekapkebersihantanganfasilitas"+ThnCari.getSelectedItem()+".iyem");
                root = mapper.readTree(myObj);
                dataaudit = root.path("rekapkebersihantanganfasilitas");
                myObj.close();
                root = null;
                audit=new int[dataruang.size()];
                ya=new int[dataruang.size()][10];
                dinilai=new int[dataruang.size()][10];
                for(JsonNode list:dataaudit){
                    if((list.path("Tanggal").asText().compareTo(periodeawal)>=0)&&(list.path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksruang=-1;
                        awal=0;
                        akhir=dataruang.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataruang.get(tengah).path("IdRuang").asText().compareTo(list.path("IdRuang").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokruang[tengah]==true){
                                    indeksruang=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksruang>=0){
                            audit[indeksruang]++;
                            if(list.path("Audit1").asText().equals("Ya")){
                                ya[indeksruang][1]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit1").asText().equals("Tidak")){
                                dinilai[indeksruang][1]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit2").asText().equals("Ya")){
                                ya[indeksruang][2]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit2").asText().equals("Tidak")){
                                dinilai[indeksruang][2]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit3").asText().equals("Ya")){
                                ya[indeksruang][3]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit3").asText().equals("Tidak")){
                                dinilai[indeksruang][3]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit4").asText().equals("Ya")){
                                ya[indeksruang][4]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit4").asText().equals("Tidak")){
                                dinilai[indeksruang][4]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit5").asText().equals("Ya")){
                                ya[indeksruang][5]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit5").asText().equals("Tidak")){
                                dinilai[indeksruang][5]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit6").asText().equals("Ya")){
                                ya[indeksruang][6]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit6").asText().equals("Tidak")){
                                dinilai[indeksruang][6]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit7").asText().equals("Ya")){
                                ya[indeksruang][7]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit7").asText().equals("Tidak")){
                                dinilai[indeksruang][7]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit8").asText().equals("Ya")){
                                ya[indeksruang][8]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit8").asText().equals("Tidak")){
                                dinilai[indeksruang][8]++;
                                dinilai[indeksruang][0]++;
                            }
                            if(list.path("Audit9").asText().equals("Ya")){
                                ya[indeksruang][9]++;
                                ya[indeksruang][0]++;
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                            }else if(list.path("Audit9").asText().equals("Tidak")){
                                dinilai[indeksruang][9]++;
                                dinilai[indeksruang][0]++;
                            }
                        }
                    }
                }
                urutan=new Integer[dataruang.size()];
                jumlahkelompok=0;
                for(i=0;i<dataruang.size();i++){
                    if(audit[i]>0){
                        urutan[jumlahkelompok]=i;
                        jumlahkelompok++;
                    }
                }
                Arrays.sort(urutan,0,jumlahkelompok,(ruang1,ruang2)->{
                    banding=dataruang.get(ruang1).path("NamaRuang").asText().compareToIgnoreCase(dataruang.get(ruang2).path("NamaRuang").asText());
                    if(banding==0){
                        banding=ruang1-ruang2;
                    }
                    return banding;
                });
                for(i=0;i<jumlahkelompok;i++){
                    itemtidak="";
                    if(ya[urutan[i]][1]<dinilai[urutan[i]][1]){
                        itemtidak=itemtidak+", Wastafel";
                    }
                    if(ya[urutan[i]][2]<dinilai[urutan[i]][2]){
                        itemtidak=itemtidak+", Sabun";
                    }
                    if(ya[urutan[i]][3]<dinilai[urutan[i]][3]){
                        itemtidak=itemtidak+", Tisu";
                    }
                    if(ya[urutan[i]][4]<dinilai[urutan[i]][4]){
                        itemtidak=itemtidak+", Antiseptik";
                    }
                    if(ya[urutan[i]][5]<dinilai[urutan[i]][5]){
                        itemtidak=itemtidak+", Bebas Alat";
                    }
                    if(ya[urutan[i]][6]<dinilai[urutan[i]][6]){
                        itemtidak=itemtidak+", Bersih";
                    }
                    if(ya[urutan[i]][7]<dinilai[urutan[i]][7]){
                        itemtidak=itemtidak+", Tempat Sampah";
                    }
                    if(ya[urutan[i]][8]<dinilai[urutan[i]][8]){
                        itemtidak=itemtidak+", Handrub";
                    }
                    if(ya[urutan[i]][9]<dinilai[urutan[i]][9]){
                        itemtidak=itemtidak+", Poster";
                    }
                    if(itemtidak.length()>0){
                        itemtidak=itemtidak.substring(2);
                    }
                    tabModeRuang.addRow(new Object[]{
                        dataruang.get(urutan[i]).path("NamaRuang").asText(),""+audit[urutan[i]],""+dinilai[urutan[i]][0],""+ya[urutan[i]][0],
                        (dinilai[urutan[i]][0]==0?"-":""+(Math.round(ya[urutan[i]][0]*1000.0/dinilai[urutan[i]][0])/10.0)),itemtidak
                    });
                }
                if(tabModeRuang.getRowCount()>0){
                    i=tbFasilitas.getSelectedRow();
                    tabModeRuang.addRow(new Object[]{
                        "Total :",tbFasilitas.getValueAt(i,2),tbFasilitas.getValueAt(i,3),tbFasilitas.getValueAt(i,4),tbFasilitas.getValueAt(i,5),""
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

    private void isMenuKepatuhan(){
        if(ChkAccorKepatuhan.isSelected()==true){
            ChkAccorKepatuhan.setVisible(false);
            PanelAccorKepatuhan.setPreferredSize(new Dimension(590,HEIGHT));
            TabRincian.setVisible(true);
            ChkAccorKepatuhan.setVisible(true);
        }else if(ChkAccorKepatuhan.isSelected()==false){
            ChkAccorKepatuhan.setVisible(false);
            PanelAccorKepatuhan.setPreferredSize(new Dimension(15,HEIGHT));
            TabRincian.setVisible(false);
            Valid.tabelKosong(tabModeJabatan);
            Valid.tabelKosong(tabModeDepartemen);
            Valid.tabelKosong(tabModePetugas);
            ChkAccorKepatuhan.setVisible(true);
        }
    }

    private void isMenuFasilitas(){
        if(ChkAccorFasilitas.isSelected()==true){
            ChkAccorFasilitas.setVisible(false);
            PanelAccorFasilitas.setPreferredSize(new Dimension(560,HEIGHT));
            ScrollRuang.setVisible(true);
            ChkAccorFasilitas.setVisible(true);
        }else if(ChkAccorFasilitas.isSelected()==false){
            ChkAccorFasilitas.setVisible(false);
            PanelAccorFasilitas.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRuang.setVisible(false);
            Valid.tabelKosong(tabModeRuang);
            ChkAccorFasilitas.setVisible(true);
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
