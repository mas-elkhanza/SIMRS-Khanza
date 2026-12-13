package kepegawaian;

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
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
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

/**
 *
 * @author perpustakaan
 */
public final class DlgRekapKepatuhanKebersihanTangan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2,tabMode3,tabMode4;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,triwulan=0;
    private String namaperiode="",periodeawal="",periodeakhir="";
    private YearMonth bulanawal;
    private final DateTimeFormatter formatbulan=DateTimeFormatter.ofPattern("MMMM yyyy",Locale.forLanguageTag("id"));
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form DlgRekapKepatuhanKebersihanTangan
     * @param parent
     * @param modal */
    public DlgRekapKepatuhanKebersihanTangan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabMode=new DefaultTableModel(null,new Object[]{
                "Periode","Petugas Diaudit","Jml.Audit","Peluang","Dilakukan","% Kepatuhan","Momen 1","Momen 2","Momen 3","Momen 4","Momen 5","NA"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRekap.setModel(tabMode);
        tbRekap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRekap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 12; i++) {
            TableColumn column = tbRekap.getColumnModel().getColumn(i);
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
        tbRekap.setDefaultRenderer(Object.class, new WarnaTable());

        tabMode2=new DefaultTableModel(null,new Object[]{
                "Jabatan","Petugas","Peluang","Dilakukan","%","M1","M2","M3","M4","M5"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianJabatan.setModel(tabMode2);
        tbRincianJabatan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianJabatan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tbRincianDepartemen.setModel(tabMode2);
        tbRincianDepartemen.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianDepartemen.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tbRincianPetugas.setModel(tabMode2);
        tbRincianPetugas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianPetugas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tbRincianDepartemen.getColumnModel().getColumn(0).setHeaderValue("Departemen");
        tbRincianPetugas.getColumnModel().getColumn(0).setHeaderValue("Petugas");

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
            tbRincianDepartemen.getColumnModel().getColumn(i).setPreferredWidth(column.getPreferredWidth());
            tbRincianPetugas.getColumnModel().getColumn(i).setPreferredWidth(column.getPreferredWidth());
        }
        tbRincianJabatan.setDefaultRenderer(Object.class, new WarnaTable());
        tbRincianDepartemen.setDefaultRenderer(Object.class, new WarnaTable());
        tbRincianPetugas.setDefaultRenderer(Object.class, new WarnaTable());

        tabMode3=new DefaultTableModel(null,new Object[]{
                "Periode","Ruang Diaudit","Jml.Audit","Item Dinilai","Sesuai","% Pemenuhan","Wastafel","Sabun","Tisu","Antiseptik","Bebas Alat","Bersih","Tempat Sampah","Handrub","Poster"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbFasilitas.setModel(tabMode3);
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

        tabMode4=new DefaultTableModel(null,new Object[]{
                "Ruang","Audit","Dinilai","Sesuai","%","Item Tidak Sesuai"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincianFasilitas.setModel(tabMode4);
        tbRincianFasilitas.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincianFasilitas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbRincianFasilitas.getColumnModel().getColumn(i);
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
        tbRincianFasilitas.setDefaultRenderer(Object.class, new WarnaTable());

        Valid.LoadTahun(ThnCari);

        ChkAccor.setSelected(false);
        ChkAccor2.setSelected(false);
        isMenu();
        isMenu2();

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
        tbRekap = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        TabRincian = new widget.TabPane();
        ScrollJabatan = new widget.ScrollPane();
        tbRincianJabatan = new widget.Table();
        ScrollDepartemen = new widget.ScrollPane();
        tbRincianDepartemen = new widget.Table();
        ScrollPetugas = new widget.ScrollPane();
        tbRincianPetugas = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        Scroll3 = new widget.ScrollPane();
        tbFasilitas = new widget.Table();
        PanelAccor2 = new widget.PanelBiasa();
        ChkAccor2 = new widget.CekBox();
        Scroll4 = new widget.ScrollPane();
        tbRincianFasilitas = new widget.Table();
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

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(44, 44));

        tbRekap.setName("tbRekap"); // NOI18N
        tbRekap.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbRekapMouseClicked(evt);
            }
        });
        tbRekap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbRekapKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbRekap);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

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

        PanelAccor.add(TabRincian, java.awt.BorderLayout.CENTER);

        internalFrame2.add(PanelAccor, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Kepatuhan Petugas (5 Momen)", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);
        Scroll3.setPreferredSize(new java.awt.Dimension(44, 44));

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
        Scroll3.setViewportView(tbFasilitas);

        internalFrame3.add(Scroll3, java.awt.BorderLayout.CENTER);

        PanelAccor2.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor2.setName("PanelAccor2"); // NOI18N
        PanelAccor2.setPreferredSize(new java.awt.Dimension(560, 43));
        PanelAccor2.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccor2.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccor2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor2.setSelected(true);
        ChkAccor2.setFocusable(false);
        ChkAccor2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor2.setName("ChkAccor2"); // NOI18N
        ChkAccor2.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor2.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor2.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor2.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccor2ActionPerformed(evt);
            }
        });
        PanelAccor2.add(ChkAccor2, java.awt.BorderLayout.WEST);

        Scroll4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Per Ruang :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        Scroll4.setName("Scroll4"); // NOI18N

        tbRincianFasilitas.setName("tbRincianFasilitas"); // NOI18N
        Scroll4.setViewportView(tbRincianFasilitas);

        PanelAccor2.add(Scroll4, java.awt.BorderLayout.CENTER);

        internalFrame3.add(PanelAccor2, java.awt.BorderLayout.EAST);

        TabRawat.addTab("Fasilitas Kebersihan Tangan", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(45, 23));
        panelGlass5.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(80, 23));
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
            if(((TabRawat.getSelectedIndex()==0)&&(tabMode.getRowCount()==0))||((TabRawat.getSelectedIndex()==1)&&(tabMode3.getRowCount()==0))){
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
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,11),"")).append("</td>").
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
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,11),"")).append("</td>").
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
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("</td>").
                                            append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,11),"")).append("</td>").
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
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("\"").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,11),"")).append("\"\n");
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
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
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
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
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
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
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
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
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
        }else{Valid.pindah(evt,BtnPrint,ThnCari);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            runBackground(() ->tampil());
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampilFasilitas());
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
        BtnCariActionPerformed(null);
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void CmbPeriodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbPeriodeKeyPressed
        Valid.pindah(evt,ThnCari,TCari);
    }//GEN-LAST:event_CmbPeriodeKeyPressed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbRekap.getSelectedRow()!= -1){
            isMenu();
            tampilRincian();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void tbRekapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbRekapMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                isMenu();
                if(tbRekap.getSelectedRow()!= -1){
                    tampilRincian();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbRekapMouseClicked

    private void tbRekapKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbRekapKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbRekap.getSelectedRow()!= -1){
                    tampilRincian();
                }
            }
        }
    }//GEN-LAST:event_tbRekapKeyReleased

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

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        BtnCariActionPerformed(null);
    }//GEN-LAST:event_TabRawatMouseClicked

    private void TabRincianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRincianMouseClicked
        if(tbRekap.getSelectedRow()!= -1){
            tampilRincian();
        }
    }//GEN-LAST:event_TabRincianMouseClicked

    private void ChkAccor2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccor2ActionPerformed
        if(tbFasilitas.getSelectedRow()!= -1){
            isMenu2();
            tampilRincianFasilitas();
        }else{
            ChkAccor2.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rinciannya...!!!!");
        }
    }//GEN-LAST:event_ChkAccor2ActionPerformed

    private void tbFasilitasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbFasilitasMouseClicked
        if(tabMode3.getRowCount()!=0){
            try {
                isMenu2();
                if(tbFasilitas.getSelectedRow()!= -1){
                    tampilRincianFasilitas();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbFasilitasMouseClicked

    private void tbFasilitasKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbFasilitasKeyReleased
        if(tabMode3.getRowCount()!=0){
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
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.CekBox ChkAccor;
    private widget.CekBox ChkAccor2;
    private widget.ComboBox CmbPeriode;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.PanelBiasa PanelAccor;
    private widget.PanelBiasa PanelAccor2;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane ScrollDepartemen;
    private widget.ScrollPane ScrollJabatan;
    private widget.ScrollPane ScrollPetugas;
    private widget.TextBox TCari;
    private widget.TabPane TabRawat;
    private widget.TabPane TabRincian;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbFasilitas;
    private widget.Table tbRekap;
    private widget.Table tbRincianDepartemen;
    private widget.Table tbRincianFasilitas;
    private widget.Table tbRincianJabatan;
    private widget.Table tbRincianPetugas;
    // End of variables declaration//GEN-END:variables

    private void tampil(){
        Valid.tabelKosong(tabMode);
        Valid.tabelKosong(tabMode2);
        try{
            ps=koneksi.prepareStatement(
                "select rekap.periode,rekap.petugas,rekap.audit,"+
                "(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5) as peluang,(rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5) as dilakukan,"+
                "ifnull(round((rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5)*100/(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5),1),'-') as persen,"+
                "ifnull(round(rekap.ya1*100/rekap.dinilai1,1),'-') as momen1,"+
                "ifnull(round(rekap.ya2*100/rekap.dinilai2,1),'-') as momen2,"+
                "ifnull(round(rekap.ya3*100/rekap.dinilai3,1),'-') as momen3,"+
                "ifnull(round(rekap.ya4*100/rekap.dinilai4,1),'-') as momen4,"+
                "ifnull(round(rekap.ya5*100/rekap.dinilai5,1),'-') as momen5,"+
                "rekap.na from ("+
                "select "+(CmbPeriode.getSelectedItem().toString().equals("Bulanan")?"date_format(audit_cuci_tangan_medis.tanggal,'%Y-%m')":
                "concat(year(audit_cuci_tangan_medis.tanggal),'-',elt(quarter(audit_cuci_tangan_medis.tanggal),'I','II','III','IV'))")+" as periode,"+
                "count(distinct audit_cuci_tangan_medis.nik) as petugas,count(audit_cuci_tangan_medis.nik) as audit,"+
                "sum(if(audit_cuci_tangan_medis.sebelum_menyentuh_pasien='Ya',1,0)) as ya1,sum(if(audit_cuci_tangan_medis.sebelum_menyentuh_pasien<>'NA',1,0)) as dinilai1,"+
                "sum(if(audit_cuci_tangan_medis.sebelum_tehnik_aseptik='Ya',1,0)) as ya2,sum(if(audit_cuci_tangan_medis.sebelum_tehnik_aseptik<>'NA',1,0)) as dinilai2,"+
                "sum(if(audit_cuci_tangan_medis.setelah_terpapar_cairan_tubuh_pasien='Ya',1,0)) as ya3,sum(if(audit_cuci_tangan_medis.setelah_terpapar_cairan_tubuh_pasien<>'NA',1,0)) as dinilai3,"+
                "sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_pasien='Ya',1,0)) as ya4,sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_pasien<>'NA',1,0)) as dinilai4,"+
                "sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_lingkungan_pasien='Ya',1,0)) as ya5,sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_lingkungan_pasien<>'NA',1,0)) as dinilai5,"+
                "sum(if(audit_cuci_tangan_medis.sebelum_menyentuh_pasien='NA',1,0)+if(audit_cuci_tangan_medis.sebelum_tehnik_aseptik='NA',1,0)+if(audit_cuci_tangan_medis.setelah_terpapar_cairan_tubuh_pasien='NA',1,0)+"+
                "if(audit_cuci_tangan_medis.setelah_kontak_dengan_pasien='NA',1,0)+if(audit_cuci_tangan_medis.setelah_kontak_dengan_lingkungan_pasien='NA',1,0)) as na "+
                "from audit_cuci_tangan_medis inner join pegawai on pegawai.nik=audit_cuci_tangan_medis.nik inner join departemen on departemen.dep_id=pegawai.departemen "+
                "where audit_cuci_tangan_medis.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (audit_cuci_tangan_medis.nik like ? or pegawai.nama like ? or pegawai.jbtn like ? or departemen.nama like ?) ")+
                "group by periode with rollup) as rekap order by rekap.periode is null,rekap.periode"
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
                while(rs.next()){
                    if(rs.getString("periode")==null){
                        namaperiode="Total :";
                    }else if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        namaperiode=YearMonth.parse(rs.getString("periode")).format(formatbulan);
                    }else{
                        namaperiode="Triwulan "+rs.getString("periode").substring(5)+" "+rs.getString("periode").substring(0,4);
                    }
                    tabMode.addRow(new Object[]{
                        namaperiode,rs.getString("petugas"),rs.getString("audit"),rs.getString("peluang"),rs.getString("dilakukan"),rs.getString("persen"),
                        rs.getString("momen1"),rs.getString("momen2"),rs.getString("momen3"),rs.getString("momen4"),rs.getString("momen5"),rs.getString("na")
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
        LCount.setText(""+(tabMode.getRowCount()>0?tabMode.getRowCount()-1:0));
    }

    private void tampilRincian(){
        Valid.tabelKosong(tabMode2);
        if((ceksukses==false)&&(TabRincian.isVisible()==true)){
            namaperiode=tbRekap.getValueAt(tbRekap.getSelectedRow(),0).toString();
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
                ps=koneksi.prepareStatement(
                    "select rekap.kelompok,rekap.petugas,"+
                    "(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5) as peluang,(rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5) as dilakukan,"+
                    "ifnull(round((rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5)*100/(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5),1),'-') as persen,"+
                    "ifnull(round(rekap.ya1*100/rekap.dinilai1,1),'-') as momen1,"+
                    "ifnull(round(rekap.ya2*100/rekap.dinilai2,1),'-') as momen2,"+
                    "ifnull(round(rekap.ya3*100/rekap.dinilai3,1),'-') as momen3,"+
                    "ifnull(round(rekap.ya4*100/rekap.dinilai4,1),'-') as momen4,"+
                    "ifnull(round(rekap.ya5*100/rekap.dinilai5,1),'-') as momen5 from ("+
                    "select "+(TabRincian.getSelectedIndex()==0?"pegawai.jbtn":(TabRincian.getSelectedIndex()==1?"departemen.nama":"concat(pegawai.nik,' ',pegawai.nama)"))+" as kelompok,count(distinct audit_cuci_tangan_medis.nik) as petugas,"+
                    "sum(if(audit_cuci_tangan_medis.sebelum_menyentuh_pasien='Ya',1,0)) as ya1,sum(if(audit_cuci_tangan_medis.sebelum_menyentuh_pasien<>'NA',1,0)) as dinilai1,"+
                    "sum(if(audit_cuci_tangan_medis.sebelum_tehnik_aseptik='Ya',1,0)) as ya2,sum(if(audit_cuci_tangan_medis.sebelum_tehnik_aseptik<>'NA',1,0)) as dinilai2,"+
                    "sum(if(audit_cuci_tangan_medis.setelah_terpapar_cairan_tubuh_pasien='Ya',1,0)) as ya3,sum(if(audit_cuci_tangan_medis.setelah_terpapar_cairan_tubuh_pasien<>'NA',1,0)) as dinilai3,"+
                    "sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_pasien='Ya',1,0)) as ya4,sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_pasien<>'NA',1,0)) as dinilai4,"+
                    "sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_lingkungan_pasien='Ya',1,0)) as ya5,sum(if(audit_cuci_tangan_medis.setelah_kontak_dengan_lingkungan_pasien<>'NA',1,0)) as dinilai5 "+
                    "from audit_cuci_tangan_medis inner join pegawai on pegawai.nik=audit_cuci_tangan_medis.nik inner join departemen on departemen.dep_id=pegawai.departemen "+
                    "where audit_cuci_tangan_medis.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (audit_cuci_tangan_medis.nik like ? or pegawai.nama like ? or pegawai.jbtn like ? or departemen.nama like ?) ")+
                    "group by kelompok) as rekap order by rekap.kelompok"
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
                        tabMode2.addRow(new Object[]{
                            rs.getString("kelompok"),rs.getString("petugas"),rs.getString("peluang"),rs.getString("dilakukan"),rs.getString("persen"),
                            rs.getString("momen1"),rs.getString("momen2"),rs.getString("momen3"),rs.getString("momen4"),rs.getString("momen5")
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
                if(tabMode2.getRowCount()>0){
                    i=tbRekap.getSelectedRow();
                    tabMode2.addRow(new Object[]{
                        "Total :",tbRekap.getValueAt(i,1),tbRekap.getValueAt(i,3),tbRekap.getValueAt(i,4),tbRekap.getValueAt(i,5),
                        tbRekap.getValueAt(i,6),tbRekap.getValueAt(i,7),tbRekap.getValueAt(i,8),tbRekap.getValueAt(i,9),tbRekap.getValueAt(i,10)
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
        }
    }

    private void tampilFasilitas(){
        Valid.tabelKosong(tabMode3);
        Valid.tabelKosong(tabMode4);
        try{
            ps=koneksi.prepareStatement(
                "select rekap.periode,rekap.ruang,rekap.audit,"+
                "(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5+rekap.dinilai6+rekap.dinilai7+rekap.dinilai8+rekap.dinilai9) as dinilai,"+
                "(rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5+rekap.ya6+rekap.ya7+rekap.ya8+rekap.ya9) as sesuai,"+
                "ifnull(round((rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5+rekap.ya6+rekap.ya7+rekap.ya8+rekap.ya9)*100/"+
                "(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5+rekap.dinilai6+rekap.dinilai7+rekap.dinilai8+rekap.dinilai9),1),'-') as persen,"+
                "ifnull(round(rekap.ya1*100/rekap.dinilai1,1),'-') as item1,"+
                "ifnull(round(rekap.ya2*100/rekap.dinilai2,1),'-') as item2,"+
                "ifnull(round(rekap.ya3*100/rekap.dinilai3,1),'-') as item3,"+
                "ifnull(round(rekap.ya4*100/rekap.dinilai4,1),'-') as item4,"+
                "ifnull(round(rekap.ya5*100/rekap.dinilai5,1),'-') as item5,"+
                "ifnull(round(rekap.ya6*100/rekap.dinilai6,1),'-') as item6,"+
                "ifnull(round(rekap.ya7*100/rekap.dinilai7,1),'-') as item7,"+
                "ifnull(round(rekap.ya8*100/rekap.dinilai8,1),'-') as item8,"+
                "ifnull(round(rekap.ya9*100/rekap.dinilai9,1),'-') as item9 from ("+
                "select "+(CmbPeriode.getSelectedItem().toString().equals("Bulanan")?"date_format(audit_fasilitas_kebersihan_tangan.tanggal,'%Y-%m')":
                "concat(year(audit_fasilitas_kebersihan_tangan.tanggal),'-',elt(quarter(audit_fasilitas_kebersihan_tangan.tanggal),'I','II','III','IV'))")+" as periode,"+
                "count(distinct audit_fasilitas_kebersihan_tangan.id_ruang) as ruang,count(audit_fasilitas_kebersihan_tangan.id_ruang) as audit,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit1='Ya',1,0)) as ya1,sum(if(audit_fasilitas_kebersihan_tangan.audit1<>'NA',1,0)) as dinilai1,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit2='Ya',1,0)) as ya2,sum(if(audit_fasilitas_kebersihan_tangan.audit2<>'NA',1,0)) as dinilai2,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit3='Ya',1,0)) as ya3,sum(if(audit_fasilitas_kebersihan_tangan.audit3<>'NA',1,0)) as dinilai3,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit4='Ya',1,0)) as ya4,sum(if(audit_fasilitas_kebersihan_tangan.audit4<>'NA',1,0)) as dinilai4,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit5='Ya',1,0)) as ya5,sum(if(audit_fasilitas_kebersihan_tangan.audit5<>'NA',1,0)) as dinilai5,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit6='Ya',1,0)) as ya6,sum(if(audit_fasilitas_kebersihan_tangan.audit6<>'NA',1,0)) as dinilai6,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit7='Ya',1,0)) as ya7,sum(if(audit_fasilitas_kebersihan_tangan.audit7<>'NA',1,0)) as dinilai7,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit8='Ya',1,0)) as ya8,sum(if(audit_fasilitas_kebersihan_tangan.audit8<>'NA',1,0)) as dinilai8,"+
                "sum(if(audit_fasilitas_kebersihan_tangan.audit9='Ya',1,0)) as ya9,sum(if(audit_fasilitas_kebersihan_tangan.audit9<>'NA',1,0)) as dinilai9 "+
                "from audit_fasilitas_kebersihan_tangan inner join ruang_audit_kepatuhan on ruang_audit_kepatuhan.id_ruang=audit_fasilitas_kebersihan_tangan.id_ruang "+
                "where audit_fasilitas_kebersihan_tangan.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (audit_fasilitas_kebersihan_tangan.id_ruang like ? or ruang_audit_kepatuhan.nama_ruang like ?) ")+
                "group by periode with rollup) as rekap order by rekap.periode is null,rekap.periode"
            );
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    if(rs.getString("periode")==null){
                        namaperiode="Total :";
                    }else if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        namaperiode=YearMonth.parse(rs.getString("periode")).format(formatbulan);
                    }else{
                        namaperiode="Triwulan "+rs.getString("periode").substring(5)+" "+rs.getString("periode").substring(0,4);
                    }
                    tabMode3.addRow(new Object[]{
                        namaperiode,rs.getString("ruang"),rs.getString("audit"),rs.getString("dinilai"),rs.getString("sesuai"),rs.getString("persen"),
                        rs.getString("item1"),rs.getString("item2"),rs.getString("item3"),rs.getString("item4"),rs.getString("item5"),
                        rs.getString("item6"),rs.getString("item7"),rs.getString("item8"),rs.getString("item9")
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
        LCount.setText(""+(tabMode3.getRowCount()>0?tabMode3.getRowCount()-1:0));
    }

    private void tampilRincianFasilitas(){
        Valid.tabelKosong(tabMode4);
        if((ceksukses==false)&&(Scroll4.isVisible()==true)){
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
                ps=koneksi.prepareStatement(
                    "select rekap.nama_ruang,rekap.audit,(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5+rekap.dinilai6+rekap.dinilai7+rekap.dinilai8+rekap.dinilai9) as dinilai,"+
                    "(rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5+rekap.ya6+rekap.ya7+rekap.ya8+rekap.ya9) as sesuai,"+
                    "ifnull(round((rekap.ya1+rekap.ya2+rekap.ya3+rekap.ya4+rekap.ya5+rekap.ya6+rekap.ya7+rekap.ya8+rekap.ya9)*100/"+
                    "(rekap.dinilai1+rekap.dinilai2+rekap.dinilai3+rekap.dinilai4+rekap.dinilai5+rekap.dinilai6+rekap.dinilai7+rekap.dinilai8+rekap.dinilai9),1),'-') as persen,"+
                    "concat_ws(', ',if(rekap.ya1<rekap.dinilai1,'Wastafel',null),if(rekap.ya2<rekap.dinilai2,'Sabun',null),if(rekap.ya3<rekap.dinilai3,'Tisu',null),"+
                    "if(rekap.ya4<rekap.dinilai4,'Antiseptik',null),if(rekap.ya5<rekap.dinilai5,'Bebas Alat',null),if(rekap.ya6<rekap.dinilai6,'Bersih',null),"+
                    "if(rekap.ya7<rekap.dinilai7,'Tempat Sampah',null),if(rekap.ya8<rekap.dinilai8,'Handrub',null),if(rekap.ya9<rekap.dinilai9,'Poster',null)) as itemtidaksesuai from ("+
                    "select ruang_audit_kepatuhan.nama_ruang,count(audit_fasilitas_kebersihan_tangan.id_ruang) as audit,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit1='Ya',1,0)) as ya1,sum(if(audit_fasilitas_kebersihan_tangan.audit1<>'NA',1,0)) as dinilai1,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit2='Ya',1,0)) as ya2,sum(if(audit_fasilitas_kebersihan_tangan.audit2<>'NA',1,0)) as dinilai2,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit3='Ya',1,0)) as ya3,sum(if(audit_fasilitas_kebersihan_tangan.audit3<>'NA',1,0)) as dinilai3,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit4='Ya',1,0)) as ya4,sum(if(audit_fasilitas_kebersihan_tangan.audit4<>'NA',1,0)) as dinilai4,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit5='Ya',1,0)) as ya5,sum(if(audit_fasilitas_kebersihan_tangan.audit5<>'NA',1,0)) as dinilai5,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit6='Ya',1,0)) as ya6,sum(if(audit_fasilitas_kebersihan_tangan.audit6<>'NA',1,0)) as dinilai6,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit7='Ya',1,0)) as ya7,sum(if(audit_fasilitas_kebersihan_tangan.audit7<>'NA',1,0)) as dinilai7,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit8='Ya',1,0)) as ya8,sum(if(audit_fasilitas_kebersihan_tangan.audit8<>'NA',1,0)) as dinilai8,"+
                    "sum(if(audit_fasilitas_kebersihan_tangan.audit9='Ya',1,0)) as ya9,sum(if(audit_fasilitas_kebersihan_tangan.audit9<>'NA',1,0)) as dinilai9 "+
                    "from audit_fasilitas_kebersihan_tangan inner join ruang_audit_kepatuhan on ruang_audit_kepatuhan.id_ruang=audit_fasilitas_kebersihan_tangan.id_ruang "+
                    "where audit_fasilitas_kebersihan_tangan.tanggal between ? and ? "+(TCari.getText().trim().equals("")?"":"and (audit_fasilitas_kebersihan_tangan.id_ruang like ? or ruang_audit_kepatuhan.nama_ruang like ?) ")+
                    "group by audit_fasilitas_kebersihan_tangan.id_ruang,ruang_audit_kepatuhan.nama_ruang) as rekap order by rekap.nama_ruang"
                );
                try {
                    ps.setString(1,periodeawal);
                    ps.setString(2,periodeakhir);
                    if(!TCari.getText().trim().equals("")){
                        ps.setString(3,"%"+TCari.getText().trim()+"%");
                        ps.setString(4,"%"+TCari.getText().trim()+"%");
                    }
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabMode4.addRow(new Object[]{
                            rs.getString("nama_ruang"),rs.getString("audit"),rs.getString("dinilai"),rs.getString("sesuai"),rs.getString("persen"),rs.getString("itemtidaksesuai")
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
                if(tabMode4.getRowCount()>0){
                    i=tbFasilitas.getSelectedRow();
                    tabMode4.addRow(new Object[]{
                        "Total :",tbFasilitas.getValueAt(i,2),tbFasilitas.getValueAt(i,3),tbFasilitas.getValueAt(i,4),tbFasilitas.getValueAt(i,5),""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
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
            Valid.tabelKosong(tabMode2);
            ChkAccor.setVisible(true);
        }
    }

    private void isMenu2(){
        if(ChkAccor2.isSelected()==true){
            ChkAccor2.setVisible(false);
            PanelAccor2.setPreferredSize(new Dimension(560,HEIGHT));
            Scroll4.setVisible(true);
            ChkAccor2.setVisible(true);
        }else if(ChkAccor2.isSelected()==false){
            ChkAccor2.setVisible(false);
            PanelAccor2.setPreferredSize(new Dimension(15,HEIGHT));
            Scroll4.setVisible(false);
            Valid.tabelKosong(tabMode4);
            ChkAccor2.setVisible(true);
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
