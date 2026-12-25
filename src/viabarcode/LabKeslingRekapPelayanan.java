package viabarcode;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

public class LabKeslingRekapPelayanan extends javax.swing.JDialog {
    private final DefaultTableModel tabModeRekapPelayanan;
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private double jasa_sarana,paket_bhp,jasa_pj_lab,jasa_pj_pengujian,jasa_verifikator,jasa_petugas,kso,jasa_menejemen,total;
    private String tanggalpencarian="";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private LabKeslingCariParameterPengujian parameterpengujian;
    private LabKeslingPelanggan pelanggan;
    private LabKeslingCariMasterSampelBakuMutu sampel;

    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public LabKeslingRekapPelayanan(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabModeRekapPelayanan=new DefaultTableModel(null,new Object[]{
                "Waktu Diterima","No.Permintaan","No.Pelanggan","Nama Pelanggan","Alamat Pelanggan","Kegiatan Usaha","Personal Dihubungi","Kontak Pelanggan",
                "NIP","Sampel Diterima Oleh","Waktu Sampling","Lokasi Sampling","Deskripsi Sampel","Jenis Sampel","Jml.Sampel","Sampling Dilakukan Oleh",
                "Volume Sampel","Wadah Sampel","Kondisi Wadah Sampel","Kode Sampel","Nama Sampel","Baku Mutu","Tanggal Penugasan","Nomor Penugasan",
                "Catatan Penugasan","NIP PJ Pengujian","Nama PJ Pengujian","NIP Analis","Nama Analis","Mulai Pengujian","Selesai Pengujian","Tanggal Verifikasi",
                "No.Verifikasi","Catatan Verifikasi","NIP PJ Verifikasi","Nama PJ Verifikasi","Tanggal Validasi","No.Validasi","Catatan Validasi",
                "NIP PJ Validasi","Nama PJ Validasi","Kode","Nama Parameter","Metode Pengujian","Satuan","Kategori","Nilai Normal","Hasil Pemeriksaan",
                "Keterangan","Jasa Sarana","Paket BHP","Jasa P.J. Lab/Validasi","Jasa P.J. Pengujian","Jasa P.J.Verifikasi","Jasa Petugas/Analis","K.S.O",
                "Jasa Manajemen","Total"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
             Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Double.class, 
                java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, 
                java.lang.Double.class, java.lang.Double.class, java.lang.Double.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbRekapPelayanan.setModel(tabModeRekapPelayanan);

        tbRekapPelayanan.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbRekapPelayanan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 58; i++) {
            TableColumn column = tbRekapPelayanan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(118);
            }else if(i==1){
                column.setPreferredWidth(120);
            }else if(i==2){
                column.setPreferredWidth(76);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(150);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(90);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(118);
            }else if(i==11){
                column.setPreferredWidth(160);
            }else if(i==12){
                column.setPreferredWidth(160);
            }else if(i==13){
                column.setPreferredWidth(120);
            }else if(i==14){
                column.setPreferredWidth(64);
            }else if(i==15){
                column.setPreferredWidth(129);
            }else if(i==16){
                column.setPreferredWidth(84);
            }else if(i==17){
                column.setPreferredWidth(110);
            }else if(i==18){
                column.setPreferredWidth(130);
            }else if(i==19){
                column.setPreferredWidth(70);
            }else if(i==20){
                column.setPreferredWidth(130);
            }else if(i==21){
                column.setPreferredWidth(200);
            }else if(i==22){
                column.setPreferredWidth(118);
            }else if(i==23){
                column.setPreferredWidth(120);
            }else if(i==24){
                column.setPreferredWidth(150);
            }else if(i==25){
                column.setPreferredWidth(90);
            }else if(i==26){
                column.setPreferredWidth(150);
            }else if(i==27){
                column.setPreferredWidth(90);
            }else if(i==28){
                column.setPreferredWidth(150);
            }else if(i==29){
                column.setPreferredWidth(118);
            }else if(i==30){
                column.setPreferredWidth(118);
            }else if(i==31){
                column.setPreferredWidth(118);
            }else if(i==32){
                column.setPreferredWidth(120);
            }else if(i==33){
                column.setPreferredWidth(150);
            }else if(i==34){
                column.setPreferredWidth(90);
            }else if(i==35){
                column.setPreferredWidth(150);
            }else if(i==36){
                column.setPreferredWidth(118);
            }else if(i==37){
                column.setPreferredWidth(120);
            }else if(i==38){
                column.setPreferredWidth(150);
            }else if(i==39){
                column.setPreferredWidth(90);
            }else if(i==40){
                column.setPreferredWidth(150);
            }else if(i==41){
                column.setPreferredWidth(50);
            }else if(i==42){
                column.setPreferredWidth(150);
            }else if(i==43){
                column.setPreferredWidth(100);
            }else if(i==44){
                column.setPreferredWidth(50);
            }else if(i==45){
                column.setPreferredWidth(100);
            }else if(i==46){
                column.setPreferredWidth(95);
            }else if(i==47){
                column.setPreferredWidth(97);
            }else if(i==48){
                column.setPreferredWidth(140);
            }else if(i==49){
                column.setPreferredWidth(80);
            }else if(i==50){
                column.setPreferredWidth(80);
            }else if(i==51){
                column.setPreferredWidth(113);
            }else if(i==52){
                column.setPreferredWidth(102);
            }else if(i==53){
                column.setPreferredWidth(96);
            }else if(i==54){
                column.setPreferredWidth(106);
            }else if(i==55){
                column.setPreferredWidth(80);
            }else if(i==56){
                column.setPreferredWidth(89);
            }else if(i==57){
                column.setPreferredWidth(120);
            }
        }
        tbRekapPelayanan.setDefaultRenderer(Object.class, new WarnaTable());
        
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));          
        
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

        KodeSampel = new widget.TextBox();
        KodePelanggan = new widget.TextBox();
        KodeParameter = new widget.TextBox();
        LoadHTML = new widget.editorpane();
        internalFrame1 = new widget.InternalFrame();
        jPanel1 = new javax.swing.JPanel();
        panelisi1 = new widget.panelisi();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        label9 = new widget.Label();
        LTotal = new widget.Label();
        BtnAll = new widget.Button();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi4 = new widget.panelisi();
        label11 = new widget.Label();
        WaktuPencarian = new widget.ComboBox();
        Tanggal1 = new widget.Tanggal();
        label12 = new widget.Label();
        Tanggal2 = new widget.Tanggal();
        jLabel19 = new widget.Label();
        KategoriParameter = new widget.ComboBox();
        panelisi3 = new widget.panelisi();
        label17 = new widget.Label();
        NamaPelanggan = new widget.TextBox();
        btnPelanggan = new widget.Button();
        label7 = new widget.Label();
        NamaSampel = new widget.TextBox();
        btnSampel = new widget.Button();
        label13 = new widget.Label();
        NamaParameter = new widget.TextBox();
        btnParameter = new widget.Button();
        scrollPane3 = new widget.ScrollPane();
        tbRekapPelayanan = new widget.Table();

        KodeSampel.setName("KodeSampel"); // NOI18N
        KodeSampel.setPreferredSize(new java.awt.Dimension(207, 23));

        KodePelanggan.setName("KodePelanggan"); // NOI18N
        KodePelanggan.setPreferredSize(new java.awt.Dimension(80, 23));

        KodeParameter.setName("KodeParameter"); // NOI18N
        KodeParameter.setPreferredSize(new java.awt.Dimension(80, 23));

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Pelayanan Laboratorium Kesehatan Lingkungan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(816, 100));
        jPanel1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(205, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('5');
        BtnCari.setToolTipText("Alt+5");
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
        panelisi1.add(BtnCari);

        label9.setText("Record :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(75, 23));
        panelisi1.add(label9);

        LTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotal.setText("0");
        LTotal.setName("LTotal"); // NOI18N
        LTotal.setPreferredSize(new java.awt.Dimension(100, 23));
        panelisi1.add(LTotal);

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
        panelisi1.add(BtnAll);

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
        panelisi1.add(BtnPrint);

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
        panelisi1.add(BtnKeluar);

        jPanel1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal Pencarian :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(104, 23));
        panelisi4.add(label11);

        WaktuPencarian.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Waktu Sampel Diterima", "Waktu Sampel Diambil", "Waktu Penugasan Pengujian", "Waktu Mulai Pengujian", "Waktu Selesai Pengujian", "Waktu Verifikasi Hasil Pengujian", "Waktu Validasi Hasil Pengujian" }));
        WaktuPencarian.setName("WaktuPencarian"); // NOI18N
        WaktuPencarian.setPreferredSize(new java.awt.Dimension(215, 23));
        panelisi4.add(WaktuPencarian);

        Tanggal1.setDisplayFormat("dd-MM-yyyy");
        Tanggal1.setName("Tanggal1"); // NOI18N
        Tanggal1.setPreferredSize(new java.awt.Dimension(90, 23));
        Tanggal1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal1KeyPressed(evt);
            }
        });
        panelisi4.add(Tanggal1);

        label12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label12.setText("s.d.");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(26, 23));
        panelisi4.add(label12);

        Tanggal2.setDisplayFormat("dd-MM-yyyy");
        Tanggal2.setName("Tanggal2"); // NOI18N
        Tanggal2.setPreferredSize(new java.awt.Dimension(90, 23));
        Tanggal2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal2KeyPressed(evt);
            }
        });
        panelisi4.add(Tanggal2);

        jLabel19.setText("Kategori Parameter :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(130, 23));
        panelisi4.add(jLabel19);

        KategoriParameter.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Fisika", "Kimia", "Mikrobiologi" }));
        KategoriParameter.setName("KategoriParameter"); // NOI18N
        KategoriParameter.setPreferredSize(new java.awt.Dimension(117, 23));
        panelisi4.add(KategoriParameter);

        jPanel1.add(panelisi4, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel1, java.awt.BorderLayout.PAGE_END);

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label17.setText("Pelanggan :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi3.add(label17);

        NamaPelanggan.setEditable(false);
        NamaPelanggan.setName("NamaPelanggan"); // NOI18N
        NamaPelanggan.setPreferredSize(new java.awt.Dimension(190, 23));
        panelisi3.add(NamaPelanggan);

        btnPelanggan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPelanggan.setMnemonic('4');
        btnPelanggan.setToolTipText("Alt+4");
        btnPelanggan.setName("btnPelanggan"); // NOI18N
        btnPelanggan.setPreferredSize(new java.awt.Dimension(28, 23));
        btnPelanggan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPelangganActionPerformed(evt);
            }
        });
        panelisi3.add(btnPelanggan);

        label7.setText("Sampel :");
        label7.setName("label7"); // NOI18N
        label7.setPreferredSize(new java.awt.Dimension(54, 23));
        panelisi3.add(label7);

        NamaSampel.setEditable(false);
        NamaSampel.setName("NamaSampel"); // NOI18N
        NamaSampel.setPreferredSize(new java.awt.Dimension(150, 23));
        panelisi3.add(NamaSampel);

        btnSampel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnSampel.setMnemonic('1');
        btnSampel.setToolTipText("Alt+1");
        btnSampel.setName("btnSampel"); // NOI18N
        btnSampel.setPreferredSize(new java.awt.Dimension(28, 23));
        btnSampel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSampelActionPerformed(evt);
            }
        });
        panelisi3.add(btnSampel);

        label13.setText("Parameter :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(69, 23));
        panelisi3.add(label13);

        NamaParameter.setEditable(false);
        NamaParameter.setName("NamaParameter"); // NOI18N
        NamaParameter.setPreferredSize(new java.awt.Dimension(150, 23));
        panelisi3.add(NamaParameter);

        btnParameter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnParameter.setMnemonic('2');
        btnParameter.setToolTipText("Alt+2");
        btnParameter.setName("btnParameter"); // NOI18N
        btnParameter.setPreferredSize(new java.awt.Dimension(28, 23));
        btnParameter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnParameterActionPerformed(evt);
            }
        });
        panelisi3.add(btnParameter);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        scrollPane3.setName("scrollPane3"); // NOI18N
        scrollPane3.setOpaque(true);

        tbRekapPelayanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbRekapPelayanan.setToolTipText("Silahkan klik untuk memilih data yang mau dihapus");
        tbRekapPelayanan.setName("tbRekapPelayanan"); // NOI18N
        scrollPane3.setViewportView(tbRekapPelayanan);

        internalFrame1.add(scrollPane3, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();  
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){            
            dispose();              
        }else{Valid.pindah(evt,BtnPrint,KodePelanggan);}
}//GEN-LAST:event_BtnKeluarKeyPressed
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void btnParameterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnParameterActionPerformed
        if (parameterpengujian == null || !parameterpengujian.isDisplayable()) {
            parameterpengujian=new LabKeslingCariParameterPengujian(null,false);
            parameterpengujian.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            parameterpengujian.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(parameterpengujian.getTable().getSelectedRow()!= -1){
                        KodeParameter.setText(parameterpengujian.getTable().getValueAt(parameterpengujian.getTable().getSelectedRow(),0).toString());
                        NamaParameter.setText(parameterpengujian.getTable().getValueAt(parameterpengujian.getTable().getSelectedRow(),1).toString());
                    }
                    btnParameter.requestFocus();
                    parameterpengujian=null;
                }
            });

            parameterpengujian.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            parameterpengujian.setLocationRelativeTo(internalFrame1);
        }
        if (parameterpengujian == null) return;
        if (!parameterpengujian.isVisible()) {
            parameterpengujian.emptTeks();
            parameterpengujian.isCek();
        }

        if (parameterpengujian.isVisible()) {
            parameterpengujian.toFront();
            return;
        }
        parameterpengujian.setVisible(true);
    }//GEN-LAST:event_btnParameterActionPerformed

    private void Tanggal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal1KeyPressed
        //Valid.pindah(evt,NoPermintaan,TCari);
    }//GEN-LAST:event_Tanggal1KeyPressed

    private void btnPelangganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPelangganActionPerformed
        if (pelanggan == null || !pelanggan.isDisplayable()) {
            pelanggan=new LabKeslingPelanggan(null,false);
            pelanggan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pelanggan.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pelanggan.getTable().getSelectedRow()!= -1){
                        KodePelanggan.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),0).toString());
                        NamaPelanggan.setText(pelanggan.getTable().getValueAt(pelanggan.getTable().getSelectedRow(),1).toString());
                    }
                    btnPelanggan.requestFocus();
                    pelanggan=null;
                }
            });

            pelanggan.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        pelanggan.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            pelanggan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            pelanggan.setLocationRelativeTo(internalFrame1);
        }
        if (pelanggan == null) return;
        if (!pelanggan.isVisible()) {
            pelanggan.isCek();
        }

        if (pelanggan.isVisible()) {
            pelanggan.toFront();
            return;
        }
        pelanggan.setVisible(true);
    }//GEN-LAST:event_btnPelangganActionPerformed

    private void Tanggal2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tanggal2KeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampil());
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            Tanggal1.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        KodeSampel.setText("");
        NamaSampel.setText("");
        KodePelanggan.setText("");
        NamaPelanggan.setText("");
        KodeParameter.setText("");
        NamaParameter.setText("");
        KategoriParameter.setSelectedIndex(0);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabModeRekapPelayanan.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            TCari.requestFocus();
        }else if(tabModeRekapPelayanan.getRowCount()!=0){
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
                StringBuilder htmlContent;

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Waktu Diterima</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alamat Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kegiatan Usaha</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Personal Dihubungi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kontak Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel Diterima Oleh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Waktu Sampling</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Sampling</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deskripsi Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml.Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampling Dilakukan Oleh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Volume Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Wadah Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kondisi Wadah Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Baku Mutu</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nomor Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mulai Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Selesai Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Parameter</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Metode Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai Normal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Sarana</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket BHP</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J. Lab/Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J. Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J.Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Petugas/Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>K.S.O</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Manajemen</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                        append("</tr>");
                            for (int i = 0; i < tabModeRekapPelayanan.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,7).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,8).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,12).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,13).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,14).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,15).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,16).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,17).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,18).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,19).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,20).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,21).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,22).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,23).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,24).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,25).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,26).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,27).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,28).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,29).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,30).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,31).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,32).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,33).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,34).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,35).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,36).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,37).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,38).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,39).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,40).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,41).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,42).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,43).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,44).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,45).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,46).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,47).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,48).toString()).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,49).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,50).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,51).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,52).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,53).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,54).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,55).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,56).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,57).toString()))).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='5000px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("DataRekapPelayananLabkesling.html");            
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                        "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                        "<table width='5000px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                            "<tr class='isi2'>"+
                                                "<td valign='top' align='center'>"+
                                                    "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                    akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                    akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                                    "<font size='2' face='Tahoma'>DATA REKAP PELAYANAN LAB KESEHATAN LINGKUNGAN<br><br></font>"+        
                                                "</td>"+
                                           "</tr>"+
                                        "</table>")
                            );
                            bw.close();                         
                            LoadHTML.setText("");
                            Desktop.getDesktop().browse(f.toURI());
                        break;
                    case "Laporan 2 (WPS)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Waktu Diterima</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alamat Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kegiatan Usaha</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Personal Dihubungi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kontak Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel Diterima Oleh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Waktu Sampling</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Sampling</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deskripsi Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml.Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampling Dilakukan Oleh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Volume Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Wadah Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kondisi Wadah Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Baku Mutu</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nomor Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mulai Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Selesai Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Parameter</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Metode Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai Normal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Sarana</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket BHP</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J. Lab/Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J. Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J.Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Petugas/Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>K.S.O</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Manajemen</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                        append("</tr>");
                            for (int i = 0; i < tabModeRekapPelayanan.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,7).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,8).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,12).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,13).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,14).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,15).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,16).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,17).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,18).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,19).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,20).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,21).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,22).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,23).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,24).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,25).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,26).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,27).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,28).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,29).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,30).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,31).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,32).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,33).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,34).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,35).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,36).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,37).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,38).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,39).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,40).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,41).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,42).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,43).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,44).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,45).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,46).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,47).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,48).toString()).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,49).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,50).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,51).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,52).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,53).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,54).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,55).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,56).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,57).toString()))).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='5000px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("DataRekapPelayananLabkesling.wps");            
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                        "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                        "<table width='5000px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                            "<tr class='isi2'>"+
                                                "<td valign='top' align='center'>"+
                                                    "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                    akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                    akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                                    "<font size='2' face='Tahoma'>DATA REKAP PELAYANAN LAB KESEHATAN LINGKUNGAN<br><br></font>"+        
                                                "</td>"+
                                           "</tr>"+
                                        "</table>")
                            );
                            bw.close();                         
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 3 (Excel)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Waktu Diterima</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Permintaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alamat Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kegiatan Usaha</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Personal Dihubungi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kontak Pelanggan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampel Diterima Oleh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Waktu Sampling</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Sampling</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deskripsi Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml.Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sampling Dilakukan Oleh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Volume Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Wadah Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kondisi Wadah Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Sampel</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Baku Mutu</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nomor Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Penugasan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mulai Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Selesai Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP PJ Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PJ Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Parameter</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Metode Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai Normal</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hasil Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Sarana</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket BHP</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J. Lab/Validasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J. Pengujian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa P.J.Verifikasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Petugas/Analis</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>K.S.O</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jasa Manajemen</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                        append("</tr>");
                            for (int i = 0; i < tabModeRekapPelayanan.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,7).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,8).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,12).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,13).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,14).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,15).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,16).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,17).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,18).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,19).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,20).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,21).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,22).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,23).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,24).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,25).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,26).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,27).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,28).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,29).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,30).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,31).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,32).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,33).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,34).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,35).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,36).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,37).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,38).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,39).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,40).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,41).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,42).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,43).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,44).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,45).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,46).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,47).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbRekapPelayanan.getValueAt(i,48).toString()).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,49).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,50).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,51).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,52).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,53).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,54).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,55).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,56).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,57).toString()))).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='5000px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("DataRekapPelayananLabkesling.xls");
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                        "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                        "<table width='5000px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                            "<tr class='isi2'>"+
                                                "<td valign='top' align='center'>"+
                                                    "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                    akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                    akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                                    "<font size='2' face='Tahoma'>DATA REKAP PELAYANAN LAB KESEHATAN LINGKUNGAN<br><br></font>"+        
                                                "</td>"+
                                           "</tr>"+
                                        "</table>")
                            );
                            bw.close();                         
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 4 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append(                             
                                "\"Waktu Diterima\";\"No.Permintaan\";\"No.Pelanggan\";\"Nama Pelanggan\";\"Alamat Pelanggan\";\"Kegiatan Usaha\";\"Personal Dihubungi\";\"Kontak Pelanggan\";\"NIP\";\"Sampel Diterima Oleh\";\"Waktu Sampling\";\"Lokasi Sampling\";\"Deskripsi Sampel\";\"Jenis Sampel\";\"Jml.Sampel\";\"Sampling Dilakukan Oleh\";\"Volume Sampel\";\"Wadah Sampel\";\"Kondisi Wadah Sampel\";\"Kode Sampel\";\"Nama Sampel\";\"Baku Mutu\";\"Tanggal Penugasan\";\"Nomor Penugasan\";\"Catatan Penugasan\";\"NIP PJ Pengujian\";\"Nama PJ Pengujian\";\"NIP Analis\";\"Nama Analis\";\"Mulai Pengujian\";\"Selesai Pengujian\";\"Tanggal Verifikasi\";\"No.Verifikasi\";\"Catatan Verifikasi\";\"NIP PJ Verifikasi\";\"Nama PJ Verifikasi\";\"Tanggal Validasi\";\"No.Validasi\";\"Catatan Validasi\";\"NIP PJ Validasi\";\"Nama PJ Validasi\";\"Kode\";\"Nama Parameter\";\"Metode Pengujian\";\"Satuan\";\"Kategori\";\"Nilai Normal\";\"Hasil Pemeriksaan\";\"Keterangan\";\"Jasa Sarana\";\"Paket BHP\";\"Jasa P.J. Lab/Validasi\";\"Jasa P.J. Pengujian\";\"Jasa P.J.Verifikasi\";\"Jasa Petugas/Analis\";\"K.S.O\";\"Jasa Manajemen\";\"Total\"\n"
                            ); 
                            for (int i = 0; i < tabModeRekapPelayanan.getRowCount(); i++) {
                                htmlContent.append("\"").append(tbRekapPelayanan.getValueAt(i,0).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,1).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,2).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,3).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,4).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,5).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,6).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,7).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,8).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,9).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,10).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,11).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,12).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,13).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,14).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,15).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,16).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,17).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,18).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,19).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,20).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,21).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,22).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,23).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,24).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,25).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,26).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,27).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,28).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,29).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,30).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,31).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,32).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,33).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,34).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,35).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,36).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,37).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,38).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,39).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,40).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,41).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,42).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,43).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,44).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,45).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,46).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,47).toString()).append("\";\"").append(tbRekapPelayanan.getValueAt(i,48).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,49).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,50).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,51).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,52).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,53).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,54).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,55).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,56).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbRekapPelayanan.getValueAt(i,57).toString()))).append("\"\n");
                            }
                            f = new File("DataRekapPelayananLabkesling.csv");            
                            bw = new BufferedWriter(new FileWriter(f));            
                            bw.write(htmlContent.toString());
                            bw.close();                         
                            htmlContent=null;
                            Valid.panggilUrl2(f.toString());
                        break; 
                }   
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void btnSampelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSampelActionPerformed
        if (sampel == null || !sampel.isDisplayable()) {
            sampel=new LabKeslingCariMasterSampelBakuMutu(null,false);
            sampel.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            sampel.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(sampel.getTable().getSelectedRow()!= -1){
                        KodeSampel.setText(sampel.getTable().getValueAt(sampel.getTable().getSelectedRow(),0).toString());
                        NamaSampel.setText(sampel.getTable().getValueAt(sampel.getTable().getSelectedRow(),1).toString());
                    }
                    btnSampel.requestFocus();
                    sampel=null;
                }
            });

            sampel.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        sampel.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            sampel.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            sampel.setLocationRelativeTo(internalFrame1);
        }
        if (sampel == null) return;
        if (!sampel.isVisible()) {
            sampel.isCek();
        }

        if (sampel.isVisible()) {
            sampel.toFront();
            return;
        }
        sampel.setVisible(true);
    }//GEN-LAST:event_btnSampelActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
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
            LabKeslingRekapPelayanan dialog = new LabKeslingRekapPelayanan(new javax.swing.JFrame(), true);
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
    private widget.ComboBox KategoriParameter;
    private widget.TextBox KodeParameter;
    private widget.TextBox KodePelanggan;
    private widget.TextBox KodeSampel;
    private widget.Label LTotal;
    private widget.editorpane LoadHTML;
    private widget.TextBox NamaParameter;
    private widget.TextBox NamaPelanggan;
    private widget.TextBox NamaSampel;
    private widget.TextBox TCari;
    private widget.Tanggal Tanggal1;
    private widget.Tanggal Tanggal2;
    private widget.ComboBox WaktuPencarian;
    private widget.Button btnParameter;
    private widget.Button btnPelanggan;
    private widget.Button btnSampel;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel19;
    private javax.swing.JPanel jPanel1;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label17;
    private widget.Label label7;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private widget.panelisi panelisi4;
    private widget.ScrollPane scrollPane3;
    private widget.Table tbRekapPelayanan;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabModeRekapPelayanan);
        try{  
            tanggalpencarian="labkesling_permintaan_pengujian_sampel.waktu_diterima between ? and ? ";
            switch (WaktuPencarian.getSelectedIndex()) {
                case 0:
                    tanggalpencarian="labkesling_permintaan_pengujian_sampel.waktu_diterima between ? and ? ";
                    break;
                case 1:
                    tanggalpencarian="labkesling_permintaan_pengujian_sampel.waktu_sampling between ? and ? ";
                    break;
                case 2:
                    tanggalpencarian="labkesling_penugasan_pengujian_sampel.tanggal between ? and ? ";
                    break;
                case 3:
                    tanggalpencarian="labkesling_verifikasi_pengujian_sampel.mulai_pengujian between ? and ? ";
                    break;
                case 4:
                    tanggalpencarian="labkesling_verifikasi_pengujian_sampel.selesai_pengujian between ? and ? ";
                    break;
                case 5:
                    tanggalpencarian="labkesling_verifikasi_pengujian_sampel.tanggal between ? and ? ";
                    break;
                case 6:
                    tanggalpencarian="labkesling_validasi_pengujian_sampel.tanggal between ? and ? ";
                    break;
                default:
                    break;
            }
            
            ps=koneksi.prepareStatement(
                "select labkesling_permintaan_pengujian_sampel.no_permintaan,labkesling_permintaan_pengujian_sampel.kode_pelanggan,labkesling_pelanggan.nama_pelanggan,labkesling_pelanggan.alamat,labkesling_pelanggan.no_telp,"+
                "labkesling_pelanggan.kegiatan_usaha,labkesling_pelanggan.personal_dihubungi,labkesling_permintaan_pengujian_sampel.nip,petugas.nama,labkesling_permintaan_pengujian_sampel.waktu_sampling,"+
                "labkesling_permintaan_pengujian_sampel.waktu_diterima,labkesling_permintaan_pengujian_sampel.lokasi_sampling,labkesling_permintaan_pengujian_sampel.deskripsi_sampel,labkesling_permintaan_pengujian_sampel.jenis_sampel,"+
                "labkesling_permintaan_pengujian_sampel.jumlah_sampel,labkesling_permintaan_pengujian_sampel.sampling_dilakukan_oleh,labkesling_permintaan_pengujian_sampel.volume_sampel,labkesling_permintaan_pengujian_sampel.wadah_sampel,"+
                "labkesling_permintaan_pengujian_sampel.kondisi_wadah_sampel,labkesling_permintaan_pengujian_sampel.kode_sampel,labkesling_master_sampel.nama_sampel,labkesling_master_sampel.baku_mutu,"+
                "labkesling_penugasan_pengujian_sampel.tanggal as tanggalpenugasan,labkesling_penugasan_pengujian_sampel.no_penugasan,labkesling_penugasan_pengujian_sampel.catatan as catatanpenugasan,"+
                "labkesling_verifikasi_pengujian_sampel.tanggal as tanggalverifikasi,labkesling_verifikasi_pengujian_sampel.no_verifikasi,labkesling_verifikasi_pengujian_sampel.catatan as catatanverifikasi,"+
                "labkesling_verifikasi_pengujian_sampel.mulai_pengujian,labkesling_verifikasi_pengujian_sampel.selesai_pengujian,labkesling_validasi_pengujian_sampel.no_validasi,labkesling_validasi_pengujian_sampel.nip_pj as nippjvalidasi,"+
                "pjvalidasi.nama as pjvalidasi,labkesling_validasi_pengujian_sampel.nip_verifikator,pjverifikator.nama as pjverifikator,labkesling_validasi_pengujian_sampel.tanggal as tanggalvalidasi,"+
                "labkesling_validasi_pengujian_sampel.catatan as catatanvalidasi,labkesling_detail_validasi_pengujian_sampel.nip_pjpengujian,pjpengujian.nama as pjpengujian,labkesling_detail_validasi_pengujian_sampel.nip_analis,"+
                "analis.nama as analis,labkesling_detail_validasi_pengujian_sampel.kode_parameter,labkesling_detail_validasi_pengujian_sampel.nilai_normal,labkesling_detail_validasi_pengujian_sampel.hasil_pengujian,"+
                "labkesling_detail_validasi_pengujian_sampel.keterangan,labkesling_detail_validasi_pengujian_sampel.jasa_sarana,labkesling_detail_validasi_pengujian_sampel.paket_bhp,labkesling_detail_validasi_pengujian_sampel.jasa_pj_lab,"+
                "labkesling_detail_validasi_pengujian_sampel.jasa_pj_pengujian,labkesling_detail_validasi_pengujian_sampel.jasa_verifikator,labkesling_detail_validasi_pengujian_sampel.jasa_petugas,"+
                "labkesling_detail_validasi_pengujian_sampel.kso,labkesling_detail_validasi_pengujian_sampel.jasa_menejemen,labkesling_detail_validasi_pengujian_sampel.total,labkesling_parameter_pengujian.nama_parameter,"+
                "labkesling_parameter_pengujian.metode_pengujian,labkesling_parameter_pengujian.satuan,labkesling_parameter_pengujian.kategori "+
                "from labkesling_permintaan_pengujian_sampel inner join labkesling_pelanggan on labkesling_permintaan_pengujian_sampel.kode_pelanggan=labkesling_pelanggan.kode_pelanggan "+
                "inner join petugas on labkesling_permintaan_pengujian_sampel.nip=petugas.nip "+
                "inner join labkesling_master_sampel on labkesling_permintaan_pengujian_sampel.kode_sampel=labkesling_master_sampel.kode_sampel "+
                "inner join labkesling_penugasan_pengujian_sampel on labkesling_permintaan_pengujian_sampel.no_permintaan=labkesling_penugasan_pengujian_sampel.no_permintaan "+
                "inner join labkesling_verifikasi_pengujian_sampel on labkesling_permintaan_pengujian_sampel.no_permintaan=labkesling_verifikasi_pengujian_sampel.no_permintaan "+
                "inner join labkesling_validasi_pengujian_sampel on labkesling_permintaan_pengujian_sampel.no_permintaan=labkesling_validasi_pengujian_sampel.no_permintaan "+
                "inner join petugas as pjverifikator on labkesling_validasi_pengujian_sampel.nip_verifikator=pjverifikator.nip "+
                "inner join petugas as pjvalidasi on labkesling_validasi_pengujian_sampel.nip_pj=pjvalidasi.nip "+
                "inner join labkesling_detail_validasi_pengujian_sampel on labkesling_detail_validasi_pengujian_sampel.no_validasi=labkesling_validasi_pengujian_sampel.no_validasi "+
                "inner join petugas as pjpengujian on labkesling_detail_validasi_pengujian_sampel.nip_pjpengujian=pjpengujian.nip "+
                "inner join petugas as analis on labkesling_detail_validasi_pengujian_sampel.nip_analis=analis.nip "+
                "inner join labkesling_parameter_pengujian on labkesling_detail_validasi_pengujian_sampel.kode_parameter=labkesling_parameter_pengujian.kode_parameter "+
                "where "+tanggalpencarian+(NamaPelanggan.getText().trim().equals("")?"":" and labkesling_permintaan_pengujian_sampel.kode_pelanggan='"+KodePelanggan.getText()+"' ")+
                (NamaSampel.getText().trim().equals("")?"":" and labkesling_permintaan_pengujian_sampel.kode_sampel='"+KodeSampel.getText()+"' ")+
                (NamaParameter.getText().trim().equals("")?"":" and labkesling_parameter_pengujian.kode_parameter='"+KodeParameter.getText()+"' ")+ 
                (KategoriParameter.getSelectedItem().toString().equals("Semua")?"":" and labkesling_parameter_pengujian.kategori='"+KategoriParameter.getSelectedItem().toString()+"' ")+    
                (TCari.getText().trim().equals("")?"":"and (labkesling_permintaan_pengujian_sampel.no_permintaan like ? or labkesling_pelanggan.kegiatan_usaha like ? or "+
                "petugas.nama like ? or labkesling_permintaan_pengujian_sampel.jenis_sampel like ? or labkesling_permintaan_pengujian_sampel.sampling_dilakukan_oleh like ? or "+
                "labkesling_penugasan_pengujian_sampel.no_penugasan like ? or labkesling_verifikasi_pengujian_sampel.no_verifikasi like ? or labkesling_validasi_pengujian_sampel.no_validasi like ? or "+
                "pjvalidasi.nama like ? or pjverifikator.nama like ? or analis.nama like ? or pjpengujian.nama like ?)")+
                "group by labkesling_validasi_pengujian_sampel.no_validasi,labkesling_detail_validasi_pengujian_sampel.kode_parameter"
            );
                
            try {
                ps.setString(1,Valid.SetTgl(Tanggal1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(Tanggal2.getSelectedItem()+"")+" 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                    ps.setString(8,"%"+TCari.getText()+"%");
                    ps.setString(9,"%"+TCari.getText()+"%");
                    ps.setString(10,"%"+TCari.getText()+"%");
                    ps.setString(11,"%"+TCari.getText()+"%");
                    ps.setString(12,"%"+TCari.getText()+"%");
                    ps.setString(13,"%"+TCari.getText()+"%");
                    ps.setString(14,"%"+TCari.getText()+"%");
                }
                    
                rs=ps.executeQuery();
                jasa_sarana=0;paket_bhp=0;jasa_pj_lab=0;jasa_pj_pengujian=0;jasa_verifikator=0;jasa_petugas=0;kso=0;jasa_menejemen=0;total=0;
                while(rs.next()){
                    tabModeRekapPelayanan.addRow(new Object[]{
                        rs.getString("waktu_diterima"),rs.getString("no_permintaan"),rs.getString("kode_pelanggan"),rs.getString("nama_pelanggan"),rs.getString("alamat"),rs.getString("kegiatan_usaha"),
                        rs.getString("personal_dihubungi"),rs.getString("no_telp"),rs.getString("nip"),rs.getString("nama"),rs.getString("waktu_sampling"),rs.getString("lokasi_sampling"),rs.getString("deskripsi_sampel"),
                        rs.getString("jenis_sampel"),rs.getString("jumlah_sampel"),rs.getString("sampling_dilakukan_oleh"),rs.getString("volume_sampel"),rs.getString("wadah_sampel"),rs.getString("kondisi_wadah_sampel"),
                        rs.getString("kode_sampel"),rs.getString("nama_sampel"),rs.getString("baku_mutu"),rs.getString("tanggalpenugasan"),rs.getString("no_penugasan"),rs.getString("catatanpenugasan"),
                        rs.getString("nip_pjpengujian"),rs.getString("pjpengujian"),rs.getString("nip_analis"),rs.getString("analis"),rs.getString("mulai_pengujian"),rs.getString("selesai_pengujian"),
                        rs.getString("tanggalverifikasi"),rs.getString("no_verifikasi"),rs.getString("catatanverifikasi"),rs.getString("nip_verifikator"),rs.getString("pjverifikator"),rs.getString("tanggalvalidasi"),
                        rs.getString("no_validasi"),rs.getString("catatanvalidasi"),rs.getString("nippjvalidasi"),rs.getString("pjvalidasi"),rs.getString("kode_parameter"),rs.getString("nama_parameter"),
                        rs.getString("metode_pengujian"),rs.getString("satuan"),rs.getString("kategori"),rs.getString("nilai_normal"),rs.getString("hasil_pengujian"),rs.getString("keterangan"),
                        rs.getDouble("jasa_sarana"),rs.getDouble("paket_bhp"),rs.getDouble("jasa_pj_lab"),rs.getDouble("jasa_pj_pengujian"),rs.getDouble("jasa_verifikator"),rs.getDouble("jasa_petugas"),
                        rs.getDouble("kso"),rs.getDouble("jasa_menejemen"),rs.getDouble("total")
                    }); 
                    jasa_sarana=jasa_sarana+rs.getDouble("jasa_sarana");
                    paket_bhp=paket_bhp+rs.getDouble("paket_bhp");
                    jasa_pj_lab=jasa_pj_lab+rs.getDouble("jasa_pj_lab");
                    jasa_pj_pengujian=jasa_pj_pengujian+rs.getDouble("jasa_pj_pengujian");
                    jasa_verifikator=jasa_verifikator+rs.getDouble("jasa_verifikator");
                    jasa_petugas=jasa_petugas+rs.getDouble("jasa_petugas");
                    kso=kso+rs.getDouble("kso");
                    jasa_menejemen=jasa_menejemen+rs.getDouble("jasa_menejemen");
                    total=total+rs.getDouble("total");
                }        
                LTotal.setText(tabModeRekapPelayanan.getRowCount()+"");
                if(tabModeRekapPelayanan.getRowCount()>0){
                    tabModeRekapPelayanan.addRow(new Object[]{
                        ">> Total :","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","","",jasa_sarana,paket_bhp,jasa_pj_lab,jasa_pj_pengujian,jasa_verifikator,jasa_petugas,kso,jasa_menejemen,total
                    }); 
                }
            } catch (Exception e) {
                System.out.println("Note : "+e);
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
    
    
    public void isCek(){
        TCari.requestFocus();
        BtnPrint.setEnabled(akses.getrekap_pelayanan_lab_kesehatan_lingkungan());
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
