/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgPenyakit.java
 *
 * Created on May 23, 2010, 12:57:16 AM
 */

package inventory;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import fungsi.cachelogo;
import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

/**
 *
 * @author dosen
 */
public final class DlgPindahGudang extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi(); 
    private Connection koneksi=koneksiDB.condb(); 
    private riwayatobat Trackobat=new riwayatobat();
    private PreparedStatement ps;
    private ResultSet rs;
    private String sql="";
    private DecimalFormat df2 = new DecimalFormat("###,###,###,###,###,###,###");
    private double nilaitotal=0;
    private String aktifkanbatch="no",DEPOAKTIFOBAT="";
    private boolean sukses=false;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariJenis jenis;
    private DlgCariKategori kategori;
    private DlgCariGolongan golongan;
    /** Creates new form DlgPenyakit
     * @param parent
     * @param modal */
    public DlgPindahGudang(java.awt.Frame parent, boolean modal) {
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
        this.setLocation(10,2);
        setSize(628,674);

        Object[] row={"Dari","","Ke","","Barang","","Jml","Harga","Total","Tgl.Mutasi","Keterangan","No.Batch","No.Faktur"};
        tabMode=new DefaultTableModel(null,row){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
             Class[] types = new Class[] {
                 java.lang.String.class,java.lang.String.class,java.lang.String.class,java.lang.String.class,
                 java.lang.String.class,java.lang.String.class,java.lang.Double.class,java.lang.Double.class,
                 java.lang.Double.class,java.lang.String.class,java.lang.String.class,java.lang.String.class,
                 java.lang.String.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbKamar.setModel(tabMode);
        //tbPenyakit.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbPenyakit.getBackground()));
        tbKamar.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKamar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 13; i++) {
            TableColumn column = tbKamar.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(40);
            }else if(i==1){
                column.setPreferredWidth(115);
            }else if(i==2){
                column.setPreferredWidth(40);
            }else if(i==3){
                column.setPreferredWidth(115);
            }else if(i==4){
                column.setPreferredWidth(85);
            }else if(i==5){
                column.setPreferredWidth(170);
            }else if(i==6){
                column.setPreferredWidth(35);
            }else if(i==7){
                column.setPreferredWidth(75);
            }else if(i==8){
                column.setPreferredWidth(85);
            }else if(i==9){
                column.setPreferredWidth(120);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(70);
            }else if(i==12){
                column.setPreferredWidth(100);
            }
        }
        tbKamar.setDefaultRenderer(Object.class, new WarnaTable());
        
        kddari.setDocument(new batasInput((byte)10).getKata(kddari));
        kdke.setDocument(new batasInput((byte)10).getKata(kddari));
        jumlah.setDocument(new batasInput((byte)10).getKata(jumlah));
        Keterangan.setDocument(new batasInput((byte)60).getKata(Keterangan));        
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));    
        
        try {
            aktifkanbatch = koneksiDB.AKTIFKANBATCHOBAT();
            DEPOAKTIFOBAT = koneksiDB.DEPOAKTIFOBAT();
        } catch (Exception e) {
            System.out.println("E : "+e);
            aktifkanbatch = "no";
            DEPOAKTIFOBAT = "";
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
        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N
        panelisi4 = new widget.panelisi();
        label32 = new widget.Label();
        Tanggal = new widget.Tanggal();
        label17 = new widget.Label();
        kddari = new widget.TextBox();
        nmdari = new widget.TextBox();
        btnDari = new widget.Button();
        jumlah = new widget.TextBox();
        label37 = new widget.Label();
        Keterangan = new widget.TextBox();
        label18 = new widget.Label();
        kdke = new widget.TextBox();
        nmke = new widget.TextBox();
        btnKe = new widget.Button();
        label39 = new widget.Label();
        label19 = new widget.Label();
        kdbarang = new widget.TextBox();
        nmbarang = new widget.TextBox();
        harga = new widget.TextBox();
        total = new widget.TextBox();
        nobatch = new widget.TextBox();
        nofaktur = new widget.TextBox();
        kdjenis = new widget.TextBox();
        kdkategori = new widget.TextBox();
        kdgolongan = new widget.TextBox();
        Popup1 = new widget.PopupMenu();
        MnKodeBarangDesc = new widget.MenuItem();
        MnKodeBarangAsc = new widget.MenuItem();
        MnNamaBarangDesc = new widget.MenuItem();
        MnNamaBarangAsc = new widget.MenuItem();
        MnKategoriAsc = new widget.MenuItem();
        MnKategoriDesc = new widget.MenuItem();
        MnJenisDesc = new widget.MenuItem();
        MnJenisAsc = new widget.MenuItem();
        MnGolonganDesc = new widget.MenuItem();
        MnGolonganAsc = new widget.MenuItem();
        MnKodeLokasiAsalDesc = new widget.MenuItem();
        MnKodeLokasiAsalAsc = new widget.MenuItem();
        MnNamaLokasiAsalDesc = new widget.MenuItem();
        MnNamaLokasiAsalAsc = new widget.MenuItem();
        MnKodeLokasiTujuanDesc = new widget.MenuItem();
        MnKodeLokasiTujuanAsc = new widget.MenuItem();
        MnNamaLokasiTujuanDesc = new widget.MenuItem();
        MnNamaLokasiTujuanlAsc = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbKamar = new widget.Table();
        jPanel1 = new javax.swing.JPanel();
        panelisi3 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        label9 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        panelisi1 = new widget.panelisi();
        BtnHapus = new widget.Button();
        label10 = new widget.Label();
        LCount = new widget.Label();
        label13 = new widget.Label();
        LTotalMutasi = new widget.Label();
        BtnCetak = new widget.Button();
        BtnKeluar = new widget.Button();
        panelBiasa1 = new widget.PanelBiasa();
        label20 = new widget.Label();
        nmjns = new widget.TextBox();
        BtnJenis = new widget.Button();
        label22 = new widget.Label();
        nmkategori = new widget.TextBox();
        BtnKategori = new widget.Button();
        label23 = new widget.Label();
        nmgolongan = new widget.TextBox();
        BtnGolongan = new widget.Button();

        panelisi4.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 133));
        panelisi4.setLayout(null);

        label32.setText("Tanggal :");
        label32.setName("label32"); // NOI18N
        label32.setPreferredSize(new java.awt.Dimension(35, 23));
        panelisi4.add(label32);
        label32.setBounds(458, 10, 70, 23);

        Tanggal.setEditable(false);
        Tanggal.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        panelisi4.add(Tanggal);
        Tanggal.setBounds(532, 10, 180, 23);

        label17.setText("Dari :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi4.add(label17);
        label17.setBounds(0, 10, 55, 23);

        kddari.setName("kddari"); // NOI18N
        kddari.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi4.add(kddari);
        kddari.setBounds(59, 10, 90, 23);

        nmdari.setEditable(false);
        nmdari.setName("nmdari"); // NOI18N
        nmdari.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi4.add(nmdari);
        nmdari.setBounds(151, 10, 257, 23);

        btnDari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnDari.setMnemonic('1');
        btnDari.setToolTipText("Alt+1");
        btnDari.setName("btnDari"); // NOI18N
        btnDari.setPreferredSize(new java.awt.Dimension(28, 23));
        panelisi4.add(btnDari);
        btnDari.setBounds(410, 10, 28, 23);

        jumlah.setHighlighter(null);
        jumlah.setName("jumlah"); // NOI18N
        panelisi4.add(jumlah);
        jumlah.setBounds(530, 70, 100, 23);

        label37.setText("Jumlah :");
        label37.setName("label37"); // NOI18N
        label37.setPreferredSize(new java.awt.Dimension(35, 23));
        panelisi4.add(label37);
        label37.setBounds(458, 70, 70, 23);

        Keterangan.setHighlighter(null);
        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        panelisi4.add(Keterangan);
        Keterangan.setBounds(532, 40, 190, 23);

        label18.setText("Ke :");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi4.add(label18);
        label18.setBounds(0, 40, 55, 23);

        kdke.setName("kdke"); // NOI18N
        kdke.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi4.add(kdke);
        kdke.setBounds(59, 40, 90, 23);

        nmke.setEditable(false);
        nmke.setName("nmke"); // NOI18N
        nmke.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi4.add(nmke);
        nmke.setBounds(151, 40, 257, 23);

        btnKe.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnKe.setMnemonic('1');
        btnKe.setToolTipText("Alt+1");
        btnKe.setName("btnKe"); // NOI18N
        btnKe.setPreferredSize(new java.awt.Dimension(28, 23));
        panelisi4.add(btnKe);
        btnKe.setBounds(410, 40, 28, 23);

        label39.setText("Keterangan :");
        label39.setName("label39"); // NOI18N
        label39.setPreferredSize(new java.awt.Dimension(35, 23));
        panelisi4.add(label39);
        label39.setBounds(458, 40, 70, 23);

        label19.setText("Barang :");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi4.add(label19);
        label19.setBounds(0, 70, 55, 23);

        kdbarang.setName("kdbarang"); // NOI18N
        kdbarang.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi4.add(kdbarang);
        kdbarang.setBounds(59, 70, 90, 23);

        nmbarang.setEditable(false);
        nmbarang.setName("nmbarang"); // NOI18N
        nmbarang.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi4.add(nmbarang);
        nmbarang.setBounds(151, 70, 257, 23);

        harga.setHighlighter(null);
        harga.setName("harga"); // NOI18N
        panelisi4.add(harga);
        harga.setBounds(590, 100, 100, 23);

        total.setHighlighter(null);
        total.setName("total"); // NOI18N
        panelisi4.add(total);
        total.setBounds(440, 100, 100, 23);

        nobatch.setName("nobatch"); // NOI18N
        nobatch.setPreferredSize(new java.awt.Dimension(80, 23));
        nobatch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nobatchKeyPressed(evt);
            }
        });
        panelisi4.add(nobatch);
        nobatch.setBounds(59, 40, 90, 23);

        nofaktur.setName("nofaktur"); // NOI18N
        nofaktur.setPreferredSize(new java.awt.Dimension(80, 23));
        nofaktur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nofakturKeyPressed(evt);
            }
        });
        panelisi4.add(nofaktur);
        nofaktur.setBounds(59, 40, 90, 23);

        kdjenis.setEditable(false);
        kdjenis.setName("kdjenis"); // NOI18N
        kdjenis.setPreferredSize(new java.awt.Dimension(75, 23));
        kdjenis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdjenisKeyPressed(evt);
            }
        });

        kdkategori.setEditable(false);
        kdkategori.setName("kdkategori"); // NOI18N
        kdkategori.setPreferredSize(new java.awt.Dimension(75, 23));
        kdkategori.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdkategoriKeyPressed(evt);
            }
        });

        kdgolongan.setEditable(false);
        kdgolongan.setName("kdgolongan"); // NOI18N
        kdgolongan.setPreferredSize(new java.awt.Dimension(75, 23));
        kdgolongan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdgolonganKeyPressed(evt);
            }
        });

        Popup1.setName("Popup1"); // NOI18N

        MnKodeBarangDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnKodeBarangDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKodeBarangDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnKodeBarangDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKodeBarangDesc.setText("Urutkan Berdasar Kode Barang Descending");
        MnKodeBarangDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKodeBarangDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKodeBarangDesc.setName("MnKodeBarangDesc"); // NOI18N
        MnKodeBarangDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKodeBarangDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKodeBarangDescActionPerformed(evt);
            }
        });
        Popup1.add(MnKodeBarangDesc);

        MnKodeBarangAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnKodeBarangAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKodeBarangAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnKodeBarangAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKodeBarangAsc.setText("Urutkan Berdasar Kode Barang Ascending");
        MnKodeBarangAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKodeBarangAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKodeBarangAsc.setName("MnKodeBarangAsc"); // NOI18N
        MnKodeBarangAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKodeBarangAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKodeBarangAscActionPerformed(evt);
            }
        });
        Popup1.add(MnKodeBarangAsc);

        MnNamaBarangDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnNamaBarangDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnNamaBarangDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnNamaBarangDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnNamaBarangDesc.setText("Urutkan Berdasar Nama Barang Descending");
        MnNamaBarangDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnNamaBarangDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnNamaBarangDesc.setName("MnNamaBarangDesc"); // NOI18N
        MnNamaBarangDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnNamaBarangDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnNamaBarangDescActionPerformed(evt);
            }
        });
        Popup1.add(MnNamaBarangDesc);

        MnNamaBarangAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnNamaBarangAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnNamaBarangAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnNamaBarangAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnNamaBarangAsc.setText("Urutkan Berdasar Nama Barang Ascending");
        MnNamaBarangAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnNamaBarangAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnNamaBarangAsc.setName("MnNamaBarangAsc"); // NOI18N
        MnNamaBarangAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnNamaBarangAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnNamaBarangAscActionPerformed(evt);
            }
        });
        Popup1.add(MnNamaBarangAsc);

        MnKategoriAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnKategoriAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKategoriAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnKategoriAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKategoriAsc.setText("Urutkan Berdasar Kategori Ascending");
        MnKategoriAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKategoriAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKategoriAsc.setName("MnKategoriAsc"); // NOI18N
        MnKategoriAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKategoriAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKategoriAscActionPerformed(evt);
            }
        });
        Popup1.add(MnKategoriAsc);

        MnKategoriDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnKategoriDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKategoriDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnKategoriDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKategoriDesc.setText("Urutkan Berdasar Kategori Descending");
        MnKategoriDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKategoriDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKategoriDesc.setName("MnKategoriDesc"); // NOI18N
        MnKategoriDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKategoriDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKategoriDescActionPerformed(evt);
            }
        });
        Popup1.add(MnKategoriDesc);

        MnJenisDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnJenisDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnJenisDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnJenisDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnJenisDesc.setText("Urutkan Berdasar Jenis Descending");
        MnJenisDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnJenisDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnJenisDesc.setName("MnJenisDesc"); // NOI18N
        MnJenisDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnJenisDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnJenisDescActionPerformed(evt);
            }
        });
        Popup1.add(MnJenisDesc);

        MnJenisAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnJenisAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnJenisAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnJenisAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnJenisAsc.setText("Urutkan Berdasar Jenis Ascending");
        MnJenisAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnJenisAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnJenisAsc.setName("MnJenisAsc"); // NOI18N
        MnJenisAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnJenisAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnJenisAscActionPerformed(evt);
            }
        });
        Popup1.add(MnJenisAsc);

        MnGolonganDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnGolonganDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnGolonganDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnGolonganDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnGolonganDesc.setText("Urutkan Berdasar Golongan Descending");
        MnGolonganDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnGolonganDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnGolonganDesc.setName("MnGolonganDesc"); // NOI18N
        MnGolonganDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnGolonganDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnGolonganDescActionPerformed(evt);
            }
        });
        Popup1.add(MnGolonganDesc);

        MnGolonganAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnGolonganAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnGolonganAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnGolonganAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnGolonganAsc.setText("Urutkan Berdasar Golongan Ascending");
        MnGolonganAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnGolonganAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnGolonganAsc.setName("MnGolonganAsc"); // NOI18N
        MnGolonganAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnGolonganAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnGolonganAscActionPerformed(evt);
            }
        });
        Popup1.add(MnGolonganAsc);

        MnKodeLokasiAsalDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnKodeLokasiAsalDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKodeLokasiAsalDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnKodeLokasiAsalDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKodeLokasiAsalDesc.setText("Urutkan Berdasar Kode Lokasi Asal Descending");
        MnKodeLokasiAsalDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKodeLokasiAsalDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKodeLokasiAsalDesc.setName("MnKodeLokasiAsalDesc"); // NOI18N
        MnKodeLokasiAsalDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKodeLokasiAsalDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKodeLokasiAsalDescActionPerformed(evt);
            }
        });
        Popup1.add(MnKodeLokasiAsalDesc);

        MnKodeLokasiAsalAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnKodeLokasiAsalAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKodeLokasiAsalAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnKodeLokasiAsalAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKodeLokasiAsalAsc.setText("Urutkan Berdasar Kode Lokasi Asal Ascending");
        MnKodeLokasiAsalAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKodeLokasiAsalAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKodeLokasiAsalAsc.setName("MnKodeLokasiAsalAsc"); // NOI18N
        MnKodeLokasiAsalAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKodeLokasiAsalAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKodeLokasiAsalAscActionPerformed(evt);
            }
        });
        Popup1.add(MnKodeLokasiAsalAsc);

        MnNamaLokasiAsalDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnNamaLokasiAsalDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnNamaLokasiAsalDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnNamaLokasiAsalDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnNamaLokasiAsalDesc.setText("Urutkan Berdasar Nama Lokasi Asal Descending");
        MnNamaLokasiAsalDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnNamaLokasiAsalDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnNamaLokasiAsalDesc.setName("MnNamaLokasiAsalDesc"); // NOI18N
        MnNamaLokasiAsalDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnNamaLokasiAsalDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnNamaLokasiAsalDescActionPerformed(evt);
            }
        });
        Popup1.add(MnNamaLokasiAsalDesc);

        MnNamaLokasiAsalAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnNamaLokasiAsalAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnNamaLokasiAsalAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnNamaLokasiAsalAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnNamaLokasiAsalAsc.setText("Urutkan Berdasar Nama Lokasi Asal Ascending");
        MnNamaLokasiAsalAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnNamaLokasiAsalAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnNamaLokasiAsalAsc.setName("MnNamaLokasiAsalAsc"); // NOI18N
        MnNamaLokasiAsalAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnNamaLokasiAsalAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnNamaLokasiAsalAscActionPerformed(evt);
            }
        });
        Popup1.add(MnNamaLokasiAsalAsc);

        MnKodeLokasiTujuanDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnKodeLokasiTujuanDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKodeLokasiTujuanDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnKodeLokasiTujuanDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKodeLokasiTujuanDesc.setText("Urutkan Berdasar Kode Lokasi Tujuan Descending");
        MnKodeLokasiTujuanDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKodeLokasiTujuanDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKodeLokasiTujuanDesc.setName("MnKodeLokasiTujuanDesc"); // NOI18N
        MnKodeLokasiTujuanDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKodeLokasiTujuanDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKodeLokasiTujuanDescActionPerformed(evt);
            }
        });
        Popup1.add(MnKodeLokasiTujuanDesc);

        MnKodeLokasiTujuanAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnKodeLokasiTujuanAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnKodeLokasiTujuanAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnKodeLokasiTujuanAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnKodeLokasiTujuanAsc.setText("Urutkan Berdasar Kode Lokasi Tujuan Ascending");
        MnKodeLokasiTujuanAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnKodeLokasiTujuanAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnKodeLokasiTujuanAsc.setName("MnKodeLokasiTujuanAsc"); // NOI18N
        MnKodeLokasiTujuanAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnKodeLokasiTujuanAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnKodeLokasiTujuanAscActionPerformed(evt);
            }
        });
        Popup1.add(MnKodeLokasiTujuanAsc);

        MnNamaLokasiTujuanDesc.setBackground(new java.awt.Color(255, 255, 254));
        MnNamaLokasiTujuanDesc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnNamaLokasiTujuanDesc.setForeground(new java.awt.Color(50, 50, 50));
        MnNamaLokasiTujuanDesc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnNamaLokasiTujuanDesc.setText("Urutkan Berdasar Nama Lokasi Tujuan Descending");
        MnNamaLokasiTujuanDesc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnNamaLokasiTujuanDesc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnNamaLokasiTujuanDesc.setName("MnNamaLokasiTujuanDesc"); // NOI18N
        MnNamaLokasiTujuanDesc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnNamaLokasiTujuanDesc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnNamaLokasiTujuanDescActionPerformed(evt);
            }
        });
        Popup1.add(MnNamaLokasiTujuanDesc);

        MnNamaLokasiTujuanlAsc.setBackground(new java.awt.Color(255, 255, 254));
        MnNamaLokasiTujuanlAsc.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnNamaLokasiTujuanlAsc.setForeground(new java.awt.Color(50, 50, 50));
        MnNamaLokasiTujuanlAsc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnNamaLokasiTujuanlAsc.setText("Urutkan Berdasar Nama Lokasi Tujuan Ascending");
        MnNamaLokasiTujuanlAsc.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnNamaLokasiTujuanlAsc.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnNamaLokasiTujuanlAsc.setName("MnNamaLokasiTujuanlAsc"); // NOI18N
        MnNamaLokasiTujuanlAsc.setPreferredSize(new java.awt.Dimension(310, 26));
        MnNamaLokasiTujuanlAsc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnNamaLokasiTujuanlAscActionPerformed(evt);
            }
        });
        Popup1.add(MnNamaLokasiTujuanlAsc);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Mutasi Antar Gudang Obat, Alkes & BHP Medis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setComponentPopupMenu(Popup1);
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbKamar.setComponentPopupMenu(Popup1);
        tbKamar.setName("tbKamar"); // NOI18N
        tbKamar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbKamarMouseClicked(evt);
            }
        });
        tbKamar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbKamarKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbKamar);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(816, 100));
        jPanel1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        jLabel19.setText("Tanggal Mutasi :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi3.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "07-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(105, 23));
        panelisi3.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelisi3.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "07-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(105, 23));
        panelisi3.add(DTPCari2);

        label9.setText("Key Word :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(100, 23));
        panelisi3.add(label9);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(350, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi3.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('2');
        BtnCari.setToolTipText("Alt+2");
        BtnCari.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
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
        panelisi3.add(BtnCari);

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
        panelisi3.add(BtnAll);

        jPanel1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelisi1.add(BtnHapus);

        label10.setText("Record :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(100, 30));
        panelisi1.add(label10);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(100, 30));
        panelisi1.add(LCount);

        label13.setText("Nilai Mutasi Barang :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(125, 30));
        panelisi1.add(label13);

        LTotalMutasi.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotalMutasi.setText("0");
        LTotalMutasi.setName("LTotalMutasi"); // NOI18N
        LTotalMutasi.setPreferredSize(new java.awt.Dimension(205, 30));
        panelisi1.add(LTotalMutasi);

        BtnCetak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnCetak.setMnemonic('C');
        BtnCetak.setText("Cetak");
        BtnCetak.setToolTipText("Alt+C");
        BtnCetak.setName("BtnCetak"); // NOI18N
        BtnCetak.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCetakActionPerformed(evt);
            }
        });
        BtnCetak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCetakKeyPressed(evt);
            }
        });
        panelisi1.add(BtnCetak);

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

        jPanel1.add(panelisi1, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel1, java.awt.BorderLayout.PAGE_END);

        panelBiasa1.setName("panelBiasa1"); // NOI18N
        panelBiasa1.setPreferredSize(new java.awt.Dimension(1023, 47));
        panelBiasa1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 3, 10));

        label20.setText("Jenis :");
        label20.setName("label20"); // NOI18N
        label20.setPreferredSize(new java.awt.Dimension(40, 23));
        panelBiasa1.add(label20);

        nmjns.setEditable(false);
        nmjns.setName("nmjns"); // NOI18N
        nmjns.setPreferredSize(new java.awt.Dimension(192, 23));
        panelBiasa1.add(nmjns);

        BtnJenis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnJenis.setMnemonic('2');
        BtnJenis.setToolTipText("Alt+2");
        BtnJenis.setName("BtnJenis"); // NOI18N
        BtnJenis.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnJenis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnJenisActionPerformed(evt);
            }
        });
        panelBiasa1.add(BtnJenis);

        label22.setText("Kategori :");
        label22.setName("label22"); // NOI18N
        label22.setPreferredSize(new java.awt.Dimension(65, 23));
        panelBiasa1.add(label22);

        nmkategori.setEditable(false);
        nmkategori.setName("nmkategori"); // NOI18N
        nmkategori.setPreferredSize(new java.awt.Dimension(192, 23));
        panelBiasa1.add(nmkategori);

        BtnKategori.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnKategori.setMnemonic('2');
        BtnKategori.setToolTipText("Alt+2");
        BtnKategori.setName("BtnKategori"); // NOI18N
        BtnKategori.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKategoriActionPerformed(evt);
            }
        });
        panelBiasa1.add(BtnKategori);

        label23.setText("Golongan :");
        label23.setName("label23"); // NOI18N
        label23.setPreferredSize(new java.awt.Dimension(65, 23));
        panelBiasa1.add(label23);

        nmgolongan.setEditable(false);
        nmgolongan.setName("nmgolongan"); // NOI18N
        nmgolongan.setPreferredSize(new java.awt.Dimension(192, 23));
        panelBiasa1.add(nmgolongan);

        BtnGolongan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnGolongan.setMnemonic('2');
        BtnGolongan.setToolTipText("Alt+2");
        BtnGolongan.setName("BtnGolongan"); // NOI18N
        BtnGolongan.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnGolongan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGolonganActionPerformed(evt);
            }
        });
        panelBiasa1.add(BtnGolongan);

        internalFrame1.add(panelBiasa1, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(!akses.getkode().equals("Admin Utama")){
            if(!DEPOAKTIFOBAT.equals("")){
                if(!DEPOAKTIFOBAT.equals(kddari.getText())){
                    JOptionPane.showMessageDialog(null,"Anda tidak punya hak akses untuk menghapus mutasi dari depo ini...!");
                }else{
                    hapus();
                }
            }else{
                hapus();
            }
        }else{
            hapus();
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnKeluar, BtnAll);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnAll,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbKamar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil(" order by mutasibarang.tanggal"));
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void tbKamarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbKamarMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbKamarMouseClicked

    private void tbKamarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbKamarKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbKamarKeyPressed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnCari, TCari);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        kdgolongan.setText("");
        kdjenis.setText("");
        kdkategori.setText("");
        nmgolongan.setText("");
        nmjns.setText("");
        nmkategori.setText("");
        runBackground(() ->tampil(" order by mutasibarang.tanggal"));
    }//GEN-LAST:event_BtnAllActionPerformed

private void BtnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCetakActionPerformed
       this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            BtnKeluar.requestFocus();
        }else {   
            if(ceksukses==false){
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

                    String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                    if(pilihan==null){
                        pilihan="";
                    }
                    switch (pilihan) {
                        case "Laporan 1 (HTML)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                            append("<td valign='top' colspan='13' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>TRANSAKSI MUTASI OBAT/ALKES/BHP<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dari</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ke</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Barang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harga</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Mutasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Batch</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Faktur</b></td>").
                                        append("</tr>");
                            for (int i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,7).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,8).toString()))).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,12).toString()).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1430px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("TransaksiMutasiObatAlkesBHP.html");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                        "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                            );
                            bw.close();
                            LoadHTML.setText("");
                            Desktop.getDesktop().browse(f.toURI());
                            break;
                        case "Laporan 2 (WPS)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                            append("<td valign='top' colspan='13' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>TRANSAKSI MUTASI OBAT/ALKES/BHP<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dari</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ke</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Barang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harga</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Mutasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Batch</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Faktur</b></td>").
                                        append("</tr>");
                            for (int i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,7).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,8).toString()))).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,12).toString()).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1430px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("TransaksiMutasiObatAlkesBHP.wps");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                        "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                            );
                            bw.close();
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 3 (Excel)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                            append("<td valign='top' colspan='13' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>TRANSAKSI MUTASI OBAT/ALKES/BHP<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dari</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ke</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Barang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jml</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harga</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Mutasi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Batch</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Faktur</b></td>").
                                        append("</tr>");
                            for (int i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,7).toString()))).append("</td>").
                                                append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,8).toString()))).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbKamar.getValueAt(i,12).toString()).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1430px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("TransaksiMutasiObatAlkesBHP.xls");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                        "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                            );
                            bw.close();
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 4 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append(
                                "\"Dari\";\"\";\"Ke\";\"\";\"Barang\";\"\";\"Jml\";\"Harga\";\"Total\";\"Tgl.Mutasi\";\"Keterangan\";\"No.Batch\";\"No.Faktur\"\n"
                            );
                            for (int i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("\"").append(tbKamar.getValueAt(i,0).toString()).append("\";\"").append(tbKamar.getValueAt(i,1).toString()).append("\";\"").append(tbKamar.getValueAt(i,2).toString()).append("\";\"").append(tbKamar.getValueAt(i,3).toString()).append("\";\"").append(tbKamar.getValueAt(i,4).toString()).append("\";\"").append(tbKamar.getValueAt(i,5).toString()).append("\";\"").append(tbKamar.getValueAt(i,6).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,7).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbKamar.getValueAt(i,8).toString()))).append("\";\"").append(tbKamar.getValueAt(i,9).toString()).append("\";\"").append(tbKamar.getValueAt(i,10).toString()).append("\";\"").append(tbKamar.getValueAt(i,11).toString()).append("\";\"").append(tbKamar.getValueAt(i,12).toString()).append("\"\n");
                            }
                            f = new File("TransaksiMutasiObatAlkesBHP.csv");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(htmlContent.toString());
                            bw.close();
                            htmlContent=null;
                            Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 5 (Jasper)":
                            Map<String, Object> param = new HashMap<>();    
                            param.put("namars",akses.getnamars());
                            param.put("alamatrs",akses.getalamatrs());
                            param.put("kotars",akses.getkabupatenrs());
                            param.put("propinsirs",akses.getpropinsirs());
                            param.put("kontakrs",akses.getkontakrs());
                            param.put("emailrs",akses.getemailrs());   
                            param.put("logo",cachelogo.getLogo());      
                            if(TCari.getText().trim().equals("")&&nmjns.getText().trim().equals("")&&nmkategori.getText().trim().equals("")&&nmgolongan.getText().trim().equals("")){
                                sql="select mutasibarang.kd_bangsaldari,bangsaldari.nm_bangsal as dari,"+
                                    "mutasibarang.kd_bangsalke,bangsalke.nm_bangsal as ke, "+
                                    "mutasibarang.kode_brng,databarang.nama_brng,mutasibarang.jml,mutasibarang.harga,(mutasibarang.jml*mutasibarang.harga)  as total,"+
                                    "mutasibarang.tanggal,mutasibarang.keterangan,mutasibarang.no_batch,mutasibarang.no_faktur "+
                                    "from mutasibarang inner join databarang on mutasibarang.kode_brng=databarang.kode_brng "+
                                    "inner join bangsal as bangsaldari on mutasibarang.kd_bangsaldari=bangsaldari.kd_bangsal "+
                                    "inner join bangsal as bangsalke on mutasibarang.kd_bangsalke=bangsalke.kd_bangsal "+
                                    "inner join jenis on databarang.kdjns=jenis.kdjns "+
                                    "inner join kategori_barang on databarang.kode_kategori=kategori_barang.kode "+
                                    "inner join golongan_barang on databarang.kode_golongan=golongan_barang.kode where "+
                                    " mutasibarang.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59' order by mutasibarang.tanggal";
                            }else{
                                sql="select mutasibarang.kd_bangsaldari,bangsaldari.nm_bangsal as dari,"+
                                    "mutasibarang.kd_bangsalke,bangsalke.nm_bangsal as ke, "+
                                    "mutasibarang.kode_brng,databarang.nama_brng,mutasibarang.jml,mutasibarang.harga,(mutasibarang.jml*mutasibarang.harga)  as total,"+
                                    "mutasibarang.tanggal,mutasibarang.keterangan,mutasibarang.no_batch,mutasibarang.no_faktur "+
                                    "from mutasibarang inner join databarang on mutasibarang.kode_brng=databarang.kode_brng "+
                                    "inner join bangsal as bangsaldari on mutasibarang.kd_bangsaldari=bangsaldari.kd_bangsal "+
                                    "inner join bangsal as bangsalke on mutasibarang.kd_bangsalke=bangsalke.kd_bangsal "+
                                    "inner join jenis on databarang.kdjns=jenis.kdjns "+
                                    "inner join kategori_barang on databarang.kode_kategori=kategori_barang.kode "+
                                    "inner join golongan_barang on databarang.kode_golongan=golongan_barang.kode where "+
                                    "mutasibarang.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59' "+
                                    (nmjns.getText().trim().equals("")?"":"and concat(databarang.kdjns,jenis.nama) like '%"+Valid.SetCari(kdjenis.getText()+nmjns.getText().trim())+"%' ")+
                                    (nmkategori.getText().trim().equals("")?"":"and concat(databarang.kode_kategori,kategori_barang.nama) like '%"+Valid.SetCari(kdkategori.getText()+nmkategori.getText().trim())+"%' ")+
                                    (nmgolongan.getText().trim().equals("")?"":"and concat(databarang.kode_golongan,golongan_barang.nama) like '%"+Valid.SetCari(kdgolongan.getText()+nmgolongan.getText().trim())+"%' ")+
                                    (TCari.getText().trim().equals("")?"":"and (mutasibarang.kd_bangsaldari like '%"+Valid.SetCari(TCari.getText().trim())+"%' or bangsaldari.nm_bangsal like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+
                                    "mutasibarang.kd_bangsalke like '%"+Valid.SetCari(TCari.getText().trim())+"%' or bangsalke.nm_bangsal like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+ 
                                    "mutasibarang.kode_brng like '%"+Valid.SetCari(TCari.getText().trim())+"%' or databarang.nama_brng like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+ 
                                    "mutasibarang.no_batch like '%"+Valid.SetCari(TCari.getText().trim())+"%' or mutasibarang.no_faktur like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+ 
                                    "mutasibarang.tanggal like '%"+Valid.SetCari(TCari.getText().trim())+"%' or mutasibarang.keterangan like '%"+Valid.SetCari(TCari.getText().trim())+"%') ");
                            }

                            Valid.MyReportqry("rptMutasiObat.jasper","report","::[ Transaksi Mutasi Obat/Alkes/BHP ]::", sql,param);
                            break;
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }
            }else{
                JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnCetakActionPerformed

private void BtnCetakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCetakKeyPressed
// TODO add your handling code here:
}//GEN-LAST:event_BtnCetakKeyPressed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        BtnHapus.setEnabled(akses.getmutasi_barang());       
    }//GEN-LAST:event_formWindowActivated

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        Valid.pindah(evt,Tanggal,jumlah);
    }//GEN-LAST:event_KeteranganKeyPressed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah(evt,Keterangan,TCari);
    }//GEN-LAST:event_TanggalKeyPressed

    private void BtnJenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnJenisActionPerformed
        if (jenis == null || !jenis.isDisplayable()) {
            jenis=new DlgCariJenis(null, false);
            jenis.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            jenis.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if (jenis.getTable().getSelectedRow() != -1) {
                        kdjenis.setText(jenis.getTable().getValueAt(jenis.getTable().getSelectedRow(), 0).toString());
                        nmjns.setText(jenis.getTable().getValueAt(jenis.getTable().getSelectedRow(), 1).toString());
                    }
                    TCari.requestFocus();
                    jenis=null;
                }
            });

            jenis.setSize(internalFrame1.getWidth() -20, internalFrame1.getHeight() -20);
            jenis.setLocationRelativeTo(internalFrame1);
        }
        if (jenis == null) return;
        if (!jenis.isVisible()) {
            jenis.isCek();
        }

        if (jenis.isVisible()) {
            jenis.toFront();
            return;
        }
        jenis.setVisible(true);
    }//GEN-LAST:event_BtnJenisActionPerformed

    private void BtnKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKategoriActionPerformed
        if (kategori == null || !kategori.isDisplayable()) {
            kategori=new DlgCariKategori(null, false);
            kategori.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            kategori.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if (kategori.getTable().getSelectedRow() != -1) {
                        kdkategori.setText(kategori.getTable().getValueAt(kategori.getTable().getSelectedRow(), 0).toString());
                        nmkategori.setText(kategori.getTable().getValueAt(kategori.getTable().getSelectedRow(), 1).toString());
                    }
                    TCari.requestFocus();
                    kategori=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    kategori.emptTeks();
                }
            });

            kategori.setSize(internalFrame1.getWidth() -20, internalFrame1.getHeight() -20);
            kategori.setLocationRelativeTo(internalFrame1);
        }
        if (kategori == null) return;
        if (!kategori.isVisible()) {
            kategori.isCek();
        }

        if (kategori.isVisible()) {
            kategori.toFront();
            return;
        }
        kategori.setVisible(true);
    }//GEN-LAST:event_BtnKategoriActionPerformed

    private void BtnGolonganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGolonganActionPerformed
        if (golongan == null || !golongan.isDisplayable()) {
            golongan=new DlgCariGolongan(null, false);
            golongan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            golongan.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if (golongan.getTable().getSelectedRow() != -1) {
                        kdgolongan.setText(golongan.getTable().getValueAt(golongan.getTable().getSelectedRow(), 0).toString());
                        nmgolongan.setText(golongan.getTable().getValueAt(golongan.getTable().getSelectedRow(), 1).toString());
                    }

                    TCari.requestFocus();
                    golongan=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    golongan.emptTeks();
                }
            });

            golongan.setSize(internalFrame1.getWidth() -20, internalFrame1.getHeight() -20);
            golongan.setLocationRelativeTo(internalFrame1);
        }
        if (golongan == null) return;
        if (!golongan.isVisible()) {
            golongan.isCek();
        }

        if (golongan.isVisible()) {
            golongan.toFront();
            return;
        }
        golongan.setVisible(true);
    }//GEN-LAST:event_BtnGolonganActionPerformed

    private void kdjenisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdjenisKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdjenisKeyPressed

    private void kdkategoriKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdkategoriKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdkategoriKeyPressed

    private void kdgolonganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdgolonganKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kdgolonganKeyPressed

    private void nobatchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nobatchKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nobatchKeyPressed

    private void nofakturKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nofakturKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nofakturKeyPressed

    private void MnKodeBarangDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKodeBarangDescActionPerformed
        runBackground(() ->tampil(" order by mutasibarang.kode_brng desc"));
    }//GEN-LAST:event_MnKodeBarangDescActionPerformed

    private void MnKodeBarangAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKodeBarangAscActionPerformed
        runBackground(() ->tampil(" order by mutasibarang.kode_brng asc"));
    }//GEN-LAST:event_MnKodeBarangAscActionPerformed

    private void MnNamaBarangDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnNamaBarangDescActionPerformed
        runBackground(() ->tampil(" order by databarang.nama_brng desc"));
    }//GEN-LAST:event_MnNamaBarangDescActionPerformed

    private void MnNamaBarangAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnNamaBarangAscActionPerformed
        runBackground(() ->tampil(" order by databarang.nama_brng asc"));
    }//GEN-LAST:event_MnNamaBarangAscActionPerformed

    private void MnKategoriAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKategoriAscActionPerformed
        runBackground(() ->tampil(" order by kategori_barang.nama asc"));
    }//GEN-LAST:event_MnKategoriAscActionPerformed

    private void MnKategoriDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKategoriDescActionPerformed
        runBackground(() ->tampil(" order by kategori_barang.nama desc"));
    }//GEN-LAST:event_MnKategoriDescActionPerformed

    private void MnJenisDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnJenisDescActionPerformed
        runBackground(() ->tampil(" order by jenis.nama desc"));
    }//GEN-LAST:event_MnJenisDescActionPerformed

    private void MnJenisAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnJenisAscActionPerformed
        runBackground(() ->tampil(" order by jenis.nama asc"));
    }//GEN-LAST:event_MnJenisAscActionPerformed

    private void MnGolonganDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnGolonganDescActionPerformed
        runBackground(() ->tampil(" order by golongan_barang.nama desc"));
    }//GEN-LAST:event_MnGolonganDescActionPerformed

    private void MnGolonganAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnGolonganAscActionPerformed
        runBackground(() ->tampil(" order by golongan_barang.nama asc"));
    }//GEN-LAST:event_MnGolonganAscActionPerformed

    private void MnKodeLokasiAsalDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKodeLokasiAsalDescActionPerformed
        runBackground(() ->tampil(" order by mutasibarang.kd_bangsaldari desc"));
    }//GEN-LAST:event_MnKodeLokasiAsalDescActionPerformed

    private void MnKodeLokasiAsalAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKodeLokasiAsalAscActionPerformed
        runBackground(() ->tampil(" order by mutasibarang.kd_bangsaldari asc"));
    }//GEN-LAST:event_MnKodeLokasiAsalAscActionPerformed

    private void MnNamaLokasiAsalAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnNamaLokasiAsalAscActionPerformed
        runBackground(() ->tampil(" order by bangsaldari.nm_bangsal asc"));
    }//GEN-LAST:event_MnNamaLokasiAsalAscActionPerformed

    private void MnNamaLokasiAsalDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnNamaLokasiAsalDescActionPerformed
        runBackground(() ->tampil(" order by bangsaldari.nm_bangsal desc"));
    }//GEN-LAST:event_MnNamaLokasiAsalDescActionPerformed

    private void MnKodeLokasiTujuanDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKodeLokasiTujuanDescActionPerformed
        runBackground(() ->tampil(" order by mutasibarang.kd_bangsalke desc"));
    }//GEN-LAST:event_MnKodeLokasiTujuanDescActionPerformed

    private void MnKodeLokasiTujuanAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnKodeLokasiTujuanAscActionPerformed
        runBackground(() ->tampil(" order by mutasibarang.kd_bangsalke asc"));
    }//GEN-LAST:event_MnKodeLokasiTujuanAscActionPerformed

    private void MnNamaLokasiTujuanDescActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnNamaLokasiTujuanDescActionPerformed
        runBackground(() ->tampil(" order by bangsalke.nm_bangsal desc"));
    }//GEN-LAST:event_MnNamaLokasiTujuanDescActionPerformed

    private void MnNamaLokasiTujuanlAscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnNamaLokasiTujuanlAscActionPerformed
        runBackground(() ->tampil(" order by bangsalke.nm_bangsal asc"));
    }//GEN-LAST:event_MnNamaLokasiTujuanlAscActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil(""));
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil(""));
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil(""));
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
            DlgPindahGudang dialog = new DlgPindahGudang(new javax.swing.JFrame(), true);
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
    private widget.editorpane LoadHTML;
    private widget.Button BtnAll;
    private widget.Button BtnCari;
    private widget.Button BtnCetak;
    private widget.Button BtnGolongan;
    private widget.Button BtnHapus;
    private widget.Button BtnJenis;
    private widget.Button BtnKategori;
    private widget.Button BtnKeluar;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox Keterangan;
    private widget.Label LCount;
    private widget.Label LTotalMutasi;
    private widget.MenuItem MnGolonganAsc;
    private widget.MenuItem MnGolonganDesc;
    private widget.MenuItem MnJenisAsc;
    private widget.MenuItem MnJenisDesc;
    private widget.MenuItem MnKategoriAsc;
    private widget.MenuItem MnKategoriDesc;
    private widget.MenuItem MnKodeBarangAsc;
    private widget.MenuItem MnKodeBarangDesc;
    private widget.MenuItem MnKodeLokasiAsalAsc;
    private widget.MenuItem MnKodeLokasiAsalDesc;
    private widget.MenuItem MnKodeLokasiTujuanAsc;
    private widget.MenuItem MnKodeLokasiTujuanDesc;
    private widget.MenuItem MnNamaBarangAsc;
    private widget.MenuItem MnNamaBarangDesc;
    private widget.MenuItem MnNamaLokasiAsalAsc;
    private widget.MenuItem MnNamaLokasiAsalDesc;
    private widget.MenuItem MnNamaLokasiTujuanDesc;
    private widget.MenuItem MnNamaLokasiTujuanlAsc;
    private widget.PopupMenu Popup1;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.Tanggal Tanggal;
    private widget.Button btnDari;
    private widget.Button btnKe;
    private widget.TextBox harga;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private javax.swing.JPanel jPanel1;
    private widget.TextBox jumlah;
    private widget.TextBox kdbarang;
    private widget.TextBox kddari;
    private widget.TextBox kdgolongan;
    private widget.TextBox kdjenis;
    private widget.TextBox kdkategori;
    private widget.TextBox kdke;
    private widget.Label label10;
    private widget.Label label13;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label19;
    private widget.Label label20;
    private widget.Label label22;
    private widget.Label label23;
    private widget.Label label32;
    private widget.Label label37;
    private widget.Label label39;
    private widget.Label label9;
    private widget.TextBox nmbarang;
    private widget.TextBox nmdari;
    private widget.TextBox nmgolongan;
    private widget.TextBox nmjns;
    private widget.TextBox nmkategori;
    private widget.TextBox nmke;
    private widget.TextBox nobatch;
    private widget.TextBox nofaktur;
    private widget.PanelBiasa panelBiasa1;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private widget.panelisi panelisi4;
    private widget.Table tbKamar;
    private widget.TextBox total;
    // End of variables declaration//GEN-END:variables

    private void tampil(String order) {
        Valid.tabelKosong(tabMode);
        try{
            nilaitotal=0;
            if(TCari.getText().trim().equals("")&&nmjns.getText().trim().equals("")&&nmkategori.getText().trim().equals("")&&nmgolongan.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select mutasibarang.kd_bangsaldari,bangsaldari.nm_bangsal as dari,"+
                    "mutasibarang.kd_bangsalke,bangsalke.nm_bangsal as ke, "+
                    "mutasibarang.kode_brng,databarang.nama_brng,mutasibarang.jml,mutasibarang.harga,(mutasibarang.jml*mutasibarang.harga)  as total,"+
                    "mutasibarang.tanggal,mutasibarang.keterangan,mutasibarang.no_batch,mutasibarang.no_faktur "+
                    "from mutasibarang inner join databarang on mutasibarang.kode_brng=databarang.kode_brng "+
                    "inner join bangsal as bangsaldari on mutasibarang.kd_bangsaldari=bangsaldari.kd_bangsal "+
                    "inner join bangsal as bangsalke on mutasibarang.kd_bangsalke=bangsalke.kd_bangsal "+
                    "inner join jenis on databarang.kdjns=jenis.kdjns "+
                    "inner join kategori_barang on databarang.kode_kategori=kategori_barang.kode "+
                    "inner join golongan_barang on databarang.kode_golongan=golongan_barang.kode where "+
                    "mutasibarang.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59'  "+order);
            }else{
                ps=koneksi.prepareStatement(
                    "select mutasibarang.kd_bangsaldari,bangsaldari.nm_bangsal as dari,"+
                    "mutasibarang.kd_bangsalke,bangsalke.nm_bangsal as ke, "+
                    "mutasibarang.kode_brng,databarang.nama_brng,mutasibarang.jml,mutasibarang.harga,(mutasibarang.jml*mutasibarang.harga)  as total,"+
                    "mutasibarang.tanggal,mutasibarang.keterangan,mutasibarang.no_batch,mutasibarang.no_faktur "+
                    "from mutasibarang inner join databarang on mutasibarang.kode_brng=databarang.kode_brng "+
                    "inner join bangsal as bangsaldari on mutasibarang.kd_bangsaldari=bangsaldari.kd_bangsal "+
                    "inner join bangsal as bangsalke on mutasibarang.kd_bangsalke=bangsalke.kd_bangsal "+
                    "inner join jenis on databarang.kdjns=jenis.kdjns "+
                    "inner join kategori_barang on databarang.kode_kategori=kategori_barang.kode "+
                    "inner join golongan_barang on databarang.kode_golongan=golongan_barang.kode where "+
                    "mutasibarang.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59' "+
                    (nmjns.getText().trim().equals("")?"":"and concat(databarang.kdjns,jenis.nama) like '%"+Valid.SetCari(kdjenis.getText()+nmjns.getText().trim())+"%' ")+
                    (nmkategori.getText().trim().equals("")?"":"and concat(databarang.kode_kategori,kategori_barang.nama) like '%"+Valid.SetCari(kdkategori.getText()+nmkategori.getText().trim())+"%' ")+
                    (nmgolongan.getText().trim().equals("")?"":"and concat(databarang.kode_golongan,golongan_barang.nama) like '%"+Valid.SetCari(kdgolongan.getText()+nmgolongan.getText().trim())+"%' ")+
                    (TCari.getText().trim().equals("")?"":"and (mutasibarang.kd_bangsaldari like '%"+Valid.SetCari(TCari.getText().trim())+"%' or bangsaldari.nm_bangsal like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+
                    "mutasibarang.kd_bangsalke like '%"+Valid.SetCari(TCari.getText().trim())+"%' or bangsalke.nm_bangsal like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+ 
                    "mutasibarang.kode_brng like '%"+Valid.SetCari(TCari.getText().trim())+"%' or databarang.nama_brng like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+ 
                    "mutasibarang.no_batch like '%"+Valid.SetCari(TCari.getText().trim())+"%' or mutasibarang.no_faktur like '%"+Valid.SetCari(TCari.getText().trim())+"%' or "+ 
                    "mutasibarang.tanggal like '%"+Valid.SetCari(TCari.getText().trim())+"%' or mutasibarang.keterangan like '%"+Valid.SetCari(TCari.getText().trim())+"%') ")+order);
            }
                
            try {
                rs=ps.executeQuery();
                while(rs.next()){    
                    nilaitotal=nilaitotal+rs.getDouble(9);
                    tabMode.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),
                        rs.getString(5),rs.getString(6),rs.getDouble(7),rs.getDouble(8),
                        rs.getDouble(9),rs.getString(10),rs.getString(11),rs.getString(12),
                        rs.getString(13)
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
        LCount.setText(""+tabMode.getRowCount());
        LTotalMutasi.setText(df2.format(nilaitotal));
    }
    
    public void tampil2(String order) {
        runBackground(() ->tampil(order));
    }

    private void getData() {
        int row=tbKamar.getSelectedRow();
        if(row!= -1){
            kddari.setText(tabMode.getValueAt(row,0).toString());
            nmdari.setText(tabMode.getValueAt(row,1).toString());
            kdke.setText(tabMode.getValueAt(row,2).toString());
            nmke.setText(tabMode.getValueAt(row,3).toString());
            kdbarang.setText(tabMode.getValueAt(row,4).toString());
            nmbarang.setText(tabMode.getValueAt(row,5).toString());
            jumlah.setText(tabMode.getValueAt(row,6).toString());
            harga.setText(tabMode.getValueAt(row,7).toString());
            total.setText(tabMode.getValueAt(row,8).toString());
            Keterangan.setText(tabMode.getValueAt(row,10).toString());
            nobatch.setText(tabMode.getValueAt(row,11).toString());
            nofaktur.setText(tabMode.getValueAt(row,12).toString());
            Valid.SetTgl2(Tanggal,tabMode.getValueAt(row,9).toString());
        }
    }

    private void hapus() {
        if(tbKamar.getSelectedRow()!= -1){
            Sequel.AutoComitFalse();
            sukses=true;
            if(Sequel.queryu2tf("delete from mutasibarang where kd_bangsaldari=? and kd_bangsalke=? and tanggal=? and kode_brng=? and no_batch=? and no_faktur=?",6,new String[]{
                    kddari.getText(),kdke.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Tanggal.getSelectedItem().toString().substring(11,19),kdbarang.getText(),nobatch.getText(),nofaktur.getText()
                })==true){
                if(aktifkanbatch.equals("yes")){
                    Trackobat.catatRiwayat(kdbarang.getText(),Valid.SetAngka(jumlah.getText()),0,"Mutasi",akses.getkode(),kddari.getText(),"Hapus",nobatch.getText(),nofaktur.getText(),Keterangan.getText()+", dari "+nmdari.getText()+" ke "+nmke.getText());
                    Sequel.menyimpan("gudangbarang","'"+kdbarang.getText()+"','"+kddari.getText()+"','"+jumlah.getText()+"','"+nobatch.getText()+"','"+nofaktur.getText()+"'", 
                                     "stok=stok+"+jumlah.getText()+"","kode_brng='"+kdbarang.getText()+"' and kd_bangsal='"+kddari.getText()+"' and no_batch='"+nobatch.getText()+"' and no_faktur='"+nofaktur.getText()+"'");
                    Trackobat.catatRiwayat(kdbarang.getText(),0,Valid.SetAngka(jumlah.getText()),"Mutasi",akses.getkode(),kdke.getText(),"Hapus",nobatch.getText(),nofaktur.getText(),Keterangan.getText()+", dari "+nmdari.getText()+" ke "+nmke.getText());
                    Sequel.menyimpan("gudangbarang","'"+kdbarang.getText()+"','"+kdke.getText()+"','-"+jumlah.getText()+"','"+nobatch.getText()+"','"+nofaktur.getText()+"'", 
                                     "stok=stok-"+jumlah.getText()+"","kode_brng='"+kdbarang.getText()+"' and kd_bangsal='"+kdke.getText()+"' and no_batch='"+nobatch.getText()+"' and no_faktur='"+nofaktur.getText()+"'");
                }else{
                    Trackobat.catatRiwayat(kdbarang.getText(),Valid.SetAngka(jumlah.getText()),0,"Mutasi",akses.getkode(),kddari.getText(),"Hapus","","",Keterangan.getText()+", dari "+nmdari.getText()+" ke "+nmke.getText());
                    Sequel.menyimpan("gudangbarang","'"+kdbarang.getText()+"','"+kddari.getText()+"','"+jumlah.getText()+"','',''", 
                                     "stok=stok+"+jumlah.getText()+"","kode_brng='"+kdbarang.getText()+"' and kd_bangsal='"+kddari.getText()+"' and no_batch='' and no_faktur=''");
                    Trackobat.catatRiwayat(kdbarang.getText(),0,Valid.SetAngka(jumlah.getText()),"Mutasi",akses.getkode(),kdke.getText(),"Hapus","","",Keterangan.getText()+", dari "+nmdari.getText()+" ke "+nmke.getText());
                    Sequel.menyimpan("gudangbarang","'"+kdbarang.getText()+"','"+kdke.getText()+"','-"+jumlah.getText()+"','',''", 
                                     "stok=stok-"+jumlah.getText()+"","kode_brng='"+kdbarang.getText()+"' and kd_bangsal='"+kdke.getText()+"' and no_batch='' and no_faktur=''");
                }
            }else{
                sukses=false;
            }

            if(sukses==true){
                Sequel.Commit();
            }else{
                JOptionPane.showMessageDialog(null,"Terjadi kesalahan saat pemrosesan data, transaksi dibatalkan.\nPeriksa kembali data sebelum melanjutkan menyimpan..!!");
                Sequel.RollBack();
            } 
            Sequel.AutoComitTrue();
            if(sukses==true){
                LTotalMutasi.setText(""+Valid.SetAngka(nilaitotal-Double.parseDouble(tbKamar.getValueAt(tbKamar.getSelectedRow(),8).toString())));
                tabMode.removeRow(tbKamar.getSelectedRow());
                LCount.setText(""+tabMode.getRowCount());
            } 
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan pilih data untuk menghapus..!!");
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
