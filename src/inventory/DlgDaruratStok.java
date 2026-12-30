package inventory;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.event.DocumentListener;

public class DlgDaruratStok extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private double pemakaianperhari=0,titikpesan=0,targetstok=0,saranpesan=0,jumlahpesan=0,hargapesan=0,isipesan=0,
                   stokbarang=0,minimalbarang=0,isisatuan=0;
    private long jumlahharipemakaian=0;
    private double leadtimedata=0,bufferdata=0,pesanuntukdata=0;
    private int tampildata=0;
    private String periodedata="";
    private volatile boolean kriteriaberubah=false;
    private int i=0,jml=0,index=0;
    private String tanggalawal="",tanggalakhir="",keyword="";
    private String aktifkanbatch="no";
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode response;
    private FileReader myObj;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private InventorySuratPemesanan suratpemesanan;
    private InventoryPengajuanBarangMedis pengajuan;

    /** 
     * @param parent
     * @param modal */
    public DlgDaruratStok(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        tabMode=new DefaultTableModel(null,new Object[]{
                "P","Kode Barang","Nama Barang","Satuan","Jenis","Minimal","Saat Ini","Pakai/Hari",
                "Cukup(Hari)","Titik Pesan","Saran Pesan","Sat.Beli","Isi","Harga Beli","Kode Sat","Kategori","Golongan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){
                  boolean a = false;
                  if ((colIndex==0)||(colIndex==10)) {
                      a=true;
                  }
                  return a;
              }
              Class[] types = new Class[] {
                  java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class,
                  java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class,
                  java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class,
                  java.lang.Object.class, java.lang.Object.class
              };
              @Override
              public Class getColumnClass(int columnIndex) {
                  return types [columnIndex];
              }
        };
        tbDokter.setModel(tabMode);
        tbDokter.putClientProperty("terminateEditOnFocusLost",Boolean.TRUE);
        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(90);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else if(i==5){
                column.setPreferredWidth(55);
            }else if(i==6){
                column.setPreferredWidth(55);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(70);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(70);
            }else if(i==11){
                column.setPreferredWidth(55);
            }else{
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());         
        
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        LeadTime.setDocument(new batasInput((byte)3).getOnlyAngka(LeadTime));
        Buffer.setDocument(new batasInput((byte)3).getOnlyAngka(Buffer));
        PesanUntuk.setDocument(new batasInput((byte)3).getOnlyAngka(PesanUntuk));
        LeadTime.setText("7");
        Buffer.setText("3");
        PesanUntuk.setText("30");
        
        try {
            aktifkanbatch = koneksiDB.AKTIFKANBATCHOBAT();
        } catch (Exception e) {
            System.out.println("E : "+e);
            aktifkanbatch = "no";
        }
     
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
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi1 = new widget.panelisi();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        label19 = new widget.Label();
        LCount = new widget.Label();
        BtnPengajuan = new widget.Button();
        BtnPesan = new widget.Button();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi2 = new widget.panelisi();
        label11 = new widget.Label();
        CmbPeriode = new widget.ComboBox();
        label12 = new widget.Label();
        LeadTime = new widget.TextBox();
        label13 = new widget.Label();
        label14 = new widget.Label();
        Buffer = new widget.TextBox();
        label15 = new widget.Label();
        label16 = new widget.Label();
        PesanUntuk = new widget.TextBox();
        label17 = new widget.Label();
        label18 = new widget.Label();
        CmbTampil = new widget.ComboBox();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Darurat Stok Obat/BHP/Alkes ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setToolTipText("<html>\n  <b>Panduan Hitung Darurat Stok</b>\n  <br>Pakai/Hari = (jumlah keluar - jumlah masuk) pada periode Pemakaian / jumlah hari periode\n  <br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas, minimal sama dengan Stok Minimal\n  <br>Target Stok = Titik Pesan + (Pakai/Hari x Pesan Untuk)\n  <br>Saran Pesan = (Target Stok - Stok Saat Ini) / Isi, dibulatkan ke atas, dalam Sat.Beli\n  <br>Cukup(Hari) = Stok Saat Ini / Pakai/Hari, tampil - jika tidak ada pemakaian\n  <br><br>\n  <b>Contoh :</b> pemakaian 3 bulan (92 hari) 4.600 tablet, stok 900, minimal 500, 1 box = 100 tablet, Lead Time 7, Buffer 3, Pesan Untuk 30\n  <br>Pakai/Hari = 4.600 / 92 = 50, Titik Pesan = 50 x (7 + 3) = 500, Target Stok = 500 + (50 x 30) = 2.000\n  <br>Saran Pesan = (2.000 - 900) / 100 = 11 box, Cukup(Hari) = 900 / 50 = 18 hari\n  <br><br>\n  Centang barang yang mau dipesan lalu klik Pesan, Saran Pesan bisa diubah sebelum dipesan.\n</html>");
        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        tbDokter.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDokter.setToolTipText("<html>\n  <b>Panduan Hitung Darurat Stok</b>\n  <br>Pakai/Hari = (jumlah keluar - jumlah masuk) pada periode Pemakaian / jumlah hari periode\n  <br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas, minimal sama dengan Stok Minimal\n  <br>Target Stok = Titik Pesan + (Pakai/Hari x Pesan Untuk)\n  <br>Saran Pesan = (Target Stok - Stok Saat Ini) / Isi, dibulatkan ke atas, dalam Sat.Beli\n  <br>Cukup(Hari) = Stok Saat Ini / Pakai/Hari, tampil - jika tidak ada pemakaian\n  <br><br>\n  <b>Contoh :</b> pemakaian 3 bulan (92 hari) 4.600 tablet, stok 900, minimal 500, 1 box = 100 tablet, Lead Time 7, Buffer 3, Pesan Untuk 30\n  <br>Pakai/Hari = 4.600 / 92 = 50, Titik Pesan = 50 x (7 + 3) = 500, Target Stok = 500 + (50 x 30) = 2.000\n  <br>Saran Pesan = (2.000 - 900) / 100 = 11 box, Cukup(Hari) = 900 / 50 = 18 hari\n  <br><br>\n  Centang barang yang mau dipesan lalu klik Pesan, Saran Pesan bisa diubah sebelum dipesan.\n</html>");
        tbDokter.setName("tbDokter"); // NOI18N
        tbDokter.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                tbDokterPropertyChange(evt);
            }
        });
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(150, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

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
        panelisi1.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('A');
        BtnAll.setToolTipText("Alt+A");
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
        panelisi1.add(BtnAll);

        label19.setText("Record :");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(64, 23));
        panelisi1.add(label19);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelisi1.add(LCount);

        BtnPengajuan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/file-edit-16x16.png"))); // NOI18N
        BtnPengajuan.setMnemonic('J');
        BtnPengajuan.setText("Pengajuan");
        BtnPengajuan.setToolTipText("Alt+J");
        BtnPengajuan.setName("BtnPengajuan"); // NOI18N
        BtnPengajuan.setPreferredSize(new java.awt.Dimension(105, 30));
        BtnPengajuan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPengajuanActionPerformed(evt);
            }
        });
        BtnPengajuan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPengajuanKeyPressed(evt);
            }
        });
        panelisi1.add(BtnPengajuan);

        BtnPesan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Agenda-1-16x16.png"))); // NOI18N
        BtnPesan.setMnemonic('S');
        BtnPesan.setText("Pesan");
        BtnPesan.setToolTipText("Alt+S");
        BtnPesan.setName("BtnPesan"); // NOI18N
        BtnPesan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPesan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPesanActionPerformed(evt);
            }
        });
        BtnPesan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPesanKeyPressed(evt);
            }
        });
        panelisi1.add(BtnPesan);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('P');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+P");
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

        internalFrame1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        panelisi2.setName("panelisi2"); // NOI18N
        panelisi2.setPreferredSize(new java.awt.Dimension(100, 43));
        panelisi2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 10));

        label11.setText("Pemakaian :");
        label11.setToolTipText("<html><b>Pemakaian</b><br>Pakai/Hari = (jumlah keluar - jumlah masuk) / jumlah hari periode.<br>Data diambil dari riwayat obat/alkes/bhp pada periode yang dipilih sampai hari ini, hanya transaksi pemakaian :<br>Pemberian Obat, Penjualan, Piutang, Resep Pulang, Stok Keluar, Pengambilan Medis, Stok Pasien Ranap, Retur Pasien, Retur Jual dan Retur Piutang.<br>Retur dan transaksi yang dihapus tercatat sebagai masuk sehingga otomatis mengurangi pemakaian. Mutasi antar depo dan Opname tidak dihitung.<br>Jumlah hari dihitung dari tanggal awal sampai hari ini (3 bulan sekitar 92 hari). Jika hasilnya minus dianggap 0.<br>Pakai/Hari adalah rata-rata, jika barang sempat kosong rata-ratanya lebih rendah. Untuk barang musiman gunakan periode 12 bulan.</html>");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(68, 23));
        panelisi2.add(label11);

        CmbPeriode.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "1 Bulan", "3 Bulan", "6 Bulan", "12 Bulan" }));
        CmbPeriode.setSelectedIndex(1);
        CmbPeriode.setToolTipText("<html><b>Pemakaian</b><br>Pakai/Hari = (jumlah keluar - jumlah masuk) / jumlah hari periode.<br>Data diambil dari riwayat obat/alkes/bhp pada periode yang dipilih sampai hari ini, hanya transaksi pemakaian :<br>Pemberian Obat, Penjualan, Piutang, Resep Pulang, Stok Keluar, Pengambilan Medis, Stok Pasien Ranap, Retur Pasien, Retur Jual dan Retur Piutang.<br>Retur dan transaksi yang dihapus tercatat sebagai masuk sehingga otomatis mengurangi pemakaian. Mutasi antar depo dan Opname tidak dihitung.<br>Jumlah hari dihitung dari tanggal awal sampai hari ini (3 bulan sekitar 92 hari). Jika hasilnya minus dianggap 0.<br>Pakai/Hari adalah rata-rata, jika barang sempat kosong rata-ratanya lebih rendah. Untuk barang musiman gunakan periode 12 bulan.</html>");
        CmbPeriode.setName("CmbPeriode"); // NOI18N
        CmbPeriode.setPreferredSize(new java.awt.Dimension(80, 23));
        CmbPeriode.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbPeriodeKeyPressed(evt);
            }
        });
        panelisi2.add(CmbPeriode);

        label12.setText("Lead Time :");
        label12.setToolTipText("<html><b>Lead Time</b><br>Lama hari sejak barang dipesan sampai barang diterima.<br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas.<br>Jika hasilnya lebih kecil dari Stok Minimal di data barang, yang dipakai adalah Stok Minimal.</html>");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(77, 23));
        panelisi2.add(label12);

        LeadTime.setToolTipText("<html><b>Lead Time</b><br>Lama hari sejak barang dipesan sampai barang diterima.<br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas.<br>Jika hasilnya lebih kecil dari Stok Minimal di data barang, yang dipakai adalah Stok Minimal.</html>");
        LeadTime.setName("LeadTime"); // NOI18N
        LeadTime.setPreferredSize(new java.awt.Dimension(40, 23));
        LeadTime.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LeadTimeKeyPressed(evt);
            }
        });
        panelisi2.add(LeadTime);

        label13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label13.setText("Hari");
        label13.setToolTipText("<html><b>Lead Time</b><br>Lama hari sejak barang dipesan sampai barang diterima.<br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas.<br>Jika hasilnya lebih kecil dari Stok Minimal di data barang, yang dipakai adalah Stok Minimal.</html>");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(25, 23));
        panelisi2.add(label13);

        label14.setText("Buffer :");
        label14.setToolTipText("<html><b>Buffer</b><br>Cadangan hari untuk berjaga-jaga jika pengiriman terlambat atau pemakaian naik.<br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas.<br>Jika hasilnya lebih kecil dari Stok Minimal di data barang, yang dipakai adalah Stok Minimal.</html>");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(53, 23));
        panelisi2.add(label14);

        Buffer.setToolTipText("<html><b>Buffer</b><br>Cadangan hari untuk berjaga-jaga jika pengiriman terlambat atau pemakaian naik.<br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas.<br>Jika hasilnya lebih kecil dari Stok Minimal di data barang, yang dipakai adalah Stok Minimal.</html>");
        Buffer.setName("Buffer"); // NOI18N
        Buffer.setPreferredSize(new java.awt.Dimension(40, 23));
        Buffer.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BufferKeyPressed(evt);
            }
        });
        panelisi2.add(Buffer);

        label15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label15.setText("Hari");
        label15.setToolTipText("<html><b>Buffer</b><br>Cadangan hari untuk berjaga-jaga jika pengiriman terlambat atau pemakaian naik.<br>Titik Pesan = Pakai/Hari x (Lead Time + Buffer), dibulatkan ke atas.<br>Jika hasilnya lebih kecil dari Stok Minimal di data barang, yang dipakai adalah Stok Minimal.</html>");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(25, 23));
        panelisi2.add(label15);

        label16.setText("Pesan Untuk :");
        label16.setToolTipText("<html><b>Pesan Untuk</b><br>Jumlah hari kebutuhan yang ingin dicukupi dari satu kali pemesanan.<br>Target Stok = Titik Pesan + (Pakai/Hari x Pesan Untuk).<br>Saran Pesan = (Target Stok - Stok Saat Ini) / Isi, dibulatkan ke atas, hasilnya dalam Sat.Beli.<br>Isi adalah konversi satuan beli ke satuan kecil, misalnya 1 box = 100 tablet.<br>Jika Stok Saat Ini sudah >= Target Stok, Saran Pesan = 0.</html>");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(84, 23));
        panelisi2.add(label16);

        PesanUntuk.setToolTipText("<html><b>Pesan Untuk</b><br>Jumlah hari kebutuhan yang ingin dicukupi dari satu kali pemesanan.<br>Target Stok = Titik Pesan + (Pakai/Hari x Pesan Untuk).<br>Saran Pesan = (Target Stok - Stok Saat Ini) / Isi, dibulatkan ke atas, hasilnya dalam Sat.Beli.<br>Isi adalah konversi satuan beli ke satuan kecil, misalnya 1 box = 100 tablet.<br>Jika Stok Saat Ini sudah >= Target Stok, Saran Pesan = 0.</html>");
        PesanUntuk.setName("PesanUntuk"); // NOI18N
        PesanUntuk.setPreferredSize(new java.awt.Dimension(40, 23));
        PesanUntuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PesanUntukKeyPressed(evt);
            }
        });
        panelisi2.add(PesanUntuk);

        label17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label17.setText("Hari");
        label17.setToolTipText("<html><b>Pesan Untuk</b><br>Jumlah hari kebutuhan yang ingin dicukupi dari satu kali pemesanan.<br>Target Stok = Titik Pesan + (Pakai/Hari x Pesan Untuk).<br>Saran Pesan = (Target Stok - Stok Saat Ini) / Isi, dibulatkan ke atas, hasilnya dalam Sat.Beli.<br>Isi adalah konversi satuan beli ke satuan kecil, misalnya 1 box = 100 tablet.<br>Jika Stok Saat Ini sudah >= Target Stok, Saran Pesan = 0.</html>");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(25, 23));
        panelisi2.add(label17);

        label18.setText("Tampilkan :");
        label18.setToolTipText("<html><b>Tampilkan</b><br>Stok &lt;= Minimal : hanya barang yang stoknya &lt;= Stok Minimal di data barang.<br>Stok &lt;= Titik Pesan : barang yang stoknya sudah &lt;= Titik Pesan hasil hitungan.</html>");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(74, 23));
        panelisi2.add(label18);

        CmbTampil.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Stok <= Minimal", "Stok <= Titik Pesan" }));
        CmbTampil.setToolTipText("<html><b>Tampilkan</b><br>Stok &lt;= Minimal : hanya barang yang stoknya &lt;= Stok Minimal di data barang.<br>Stok &lt;= Titik Pesan : barang yang stoknya sudah &lt;= Titik Pesan hasil hitungan.</html>");
        CmbTampil.setName("CmbTampil"); // NOI18N
        CmbTampil.setPreferredSize(new java.awt.Dimension(135, 23));
        CmbTampil.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbTampilKeyPressed(evt);
            }
        });
        panelisi2.add(CmbTampil);

        internalFrame1.add(panelisi2, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            TCari.requestFocus();
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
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
                                        append("<td valign='top' colspan='11' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DARURAT STOK OBAT/BHP/ALKES<br></font>").
                                            append("Pemakaian rata-rata ").append(periodedata).append(" terakhir, Lead Time ").append(Math.round(leadtimedata)).append(" hari, Buffer ").append(Math.round(bufferdata)).append(" hari, Pesan Untuk ").append(Math.round(pesanuntukdata)).append(" hari<br><br>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Minimal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Saat Ini</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pakai/Hari</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cukup(Hari)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Titik Pesan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Saran Pesan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sat.Beli</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DaruratStokObatBHPAlkes.html");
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
                                        append("<td valign='top' colspan='11' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DARURAT STOK OBAT/BHP/ALKES<br></font>").
                                            append("Pemakaian rata-rata ").append(periodedata).append(" terakhir, Lead Time ").append(Math.round(leadtimedata)).append(" hari, Buffer ").append(Math.round(bufferdata)).append(" hari, Pesan Untuk ").append(Math.round(pesanuntukdata)).append(" hari<br><br>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Minimal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Saat Ini</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pakai/Hari</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cukup(Hari)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Titik Pesan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Saran Pesan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sat.Beli</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DaruratStokObatBHPAlkes.wps");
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
                                        append("<td valign='top' colspan='11' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DARURAT STOK OBAT/BHP/ALKES<br></font>").
                                            append("Pemakaian rata-rata ").append(periodedata).append(" terakhir, Lead Time ").append(Math.round(leadtimedata)).append(" hari, Buffer ").append(Math.round(bufferdata)).append(" hari, Pesan Untuk ").append(Math.round(pesanuntukdata)).append(" hari<br><br>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Minimal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Saat Ini</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pakai/Hari</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cukup(Hari)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Titik Pesan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Saran Pesan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sat.Beli</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DaruratStokObatBHPAlkes.xls");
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
                            "\"Kode Barang\";\"Nama Barang\";\"Satuan\";\"Jenis\";\"Minimal\";\"Saat Ini\";\"Pakai/Hari\";\"Cukup(Hari)\";\"Titik Pesan\";\"Saran Pesan\";\"Sat.Beli\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbDokter.getValueAt(i,1).toString()).append("\";\"").append(tbDokter.getValueAt(i,2).toString()).append("\";\"").append(tbDokter.getValueAt(i,3).toString()).append("\";\"").append(tbDokter.getValueAt(i,4).toString()).append("\";\"").append(tbDokter.getValueAt(i,5).toString()).append("\";\"").append(tbDokter.getValueAt(i,6).toString()).append("\";\"").append(tbDokter.getValueAt(i,7).toString()).append("\";\"").append(tbDokter.getValueAt(i,8).toString()).append("\";\"").append(tbDokter.getValueAt(i,9).toString()).append("\";\"").append(tbDokter.getValueAt(i,10).toString()).append("\";\"").append(tbDokter.getValueAt(i,11).toString()).append("\"\n");
                        }
                        f = new File("DaruratStokObatBHPAlkes.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":
                        htmlContent = new StringBuilder();
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("{").
                                            append("\"KodeBarang\":\"").append(Valid.teksJson(tabMode.getValueAt(i,1))).append("\",").
                                            append("\"NamaBarang\":\"").append(Valid.teksJson(tabMode.getValueAt(i,2))).append("\",").
                                            append("\"Satuan\":\"").append(Valid.teksJson(tabMode.getValueAt(i,3))).append("\",").
                                            append("\"Jenis\":\"").append(Valid.teksJson(tabMode.getValueAt(i,4))).append("\",").
                                            append("\"Minimal\":\"").append(Valid.teksJson(tabMode.getValueAt(i,5))).append("\",").
                                            append("\"SaatIni\":\"").append(Valid.teksJson(tabMode.getValueAt(i,6))).append("\"").
                                        append("},");
                        }

                        Map<String, Object> param = new HashMap<>(); 
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());   
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
                        Valid.MyReportjson("rptDaruratStok.jasper","report","::[ Darurat Stok Obat/BHP/Alkes ]::",htmlContent,param);
                        htmlContent=null;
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
            Valid.pindah(evt,BtnPengajuan,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,CmbPeriode);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            CmbTampil.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if(kriteriaberubah==true){
            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
            BtnAll.requestFocus();
        }else{
            runBackground(() ->tampil2());
        }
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
        runBackground(() ->{
            kriteriaberubah=false;
            LoadData();
        });
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnCari, BtnPesan);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->tampil());
        
        CmbPeriode.addItemListener(e -> {
            if(e.getStateChange()==java.awt.event.ItemEvent.SELECTED){
                kriteriaberubah=true;
            }
        });
        
        CmbTampil.addItemListener(e -> {
            if(e.getStateChange()==java.awt.event.ItemEvent.SELECTED){
                kriteriaberubah=true;
            }
        });
        
        DocumentListener ubahkriteria=new DocumentListener(){
            @Override
            public void insertUpdate(DocumentEvent e) {
                kriteriaberubah=true;
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                kriteriaberubah=true;
            }
            @Override
            public void changedUpdate(DocumentEvent e) {
                kriteriaberubah=true;
            }
        };
        
        LeadTime.getDocument().addDocumentListener(ubahkriteria);
        Buffer.getDocument().addDocumentListener(ubahkriteria);
        PesanUntuk.getDocument().addDocumentListener(ubahkriteria);
        
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        if(kriteriaberubah==true){
                            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
                            BtnAll.requestFocus();
                        }else{
                            runBackground(() ->tampil2());
                        }
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        if(kriteriaberubah==true){
                            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
                            BtnAll.requestFocus();
                        }else{
                            runBackground(() ->tampil2());
                        }
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        if(kriteriaberubah==true){
                            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
                            BtnAll.requestFocus();
                        }else{
                            runBackground(() ->tampil2());
                        }
                    }
                }
            });
        } 
    }//GEN-LAST:event_formWindowOpened

    private void BtnPesanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPesanActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda pilih...!!!!");
            TCari.requestFocus();
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            if (suratpemesanan == null || !suratpemesanan.isDisplayable()) {
                suratpemesanan=new InventorySuratPemesanan(null,false);
                suratpemesanan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                suratpemesanan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        BtnPesan.requestFocus();
                        suratpemesanan=null;
                    }
                });
                suratpemesanan.tampilkan=false;
                suratpemesanan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                suratpemesanan.setLocationRelativeTo(internalFrame1);
            }

            if (suratpemesanan.isVisible()) {
                suratpemesanan.toFront();
            }else{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                suratpemesanan.isCek();
                Valid.tabelKosong(suratpemesanan.tabMode());
                for(i=0;i<tbDokter.getRowCount();i++){
                    if(tbDokter.getValueAt(i,0).toString().equals("true")){
                        jumlahpesan=Valid.SetAngka(tbDokter.getValueAt(i,10).toString());
                        hargapesan=Double.parseDouble(tbDokter.getValueAt(i,13).toString());
                        isipesan=Double.parseDouble(tbDokter.getValueAt(i,12).toString());
                        suratpemesanan.tabMode().addRow(new Object[]{
                            jumlahpesan,tbDokter.getValueAt(i,11).toString(),tbDokter.getValueAt(i,1).toString(),
                            tbDokter.getValueAt(i,2).toString(),tbDokter.getValueAt(i,14).toString(),
                            hargapesan,(jumlahpesan*hargapesan),0,0,(jumlahpesan*hargapesan),(jumlahpesan*isipesan),isipesan,1
                        });
                    }
                }
                this.setCursor(Cursor.getDefaultCursor());
                if(suratpemesanan.tabMode().getRowCount()==0){
                    suratpemesanan.dispose();
                    suratpemesanan=null;
                    JOptionPane.showMessageDialog(null,"Silahkan centang barang yang mau dipesan terlebih dahulu...!!!!");
                    tbDokter.requestFocus();
                }else{
                    suratpemesanan.panggilgetData();
                    suratpemesanan.setVisible(true);
                }
            }
        }
    }//GEN-LAST:event_BtnPesanActionPerformed

    private void BtnPesanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPesanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPesanActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnAll, BtnPengajuan);
        }
    }//GEN-LAST:event_BtnPesanKeyPressed

    private void BtnPengajuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPengajuanActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda pilih...!!!!");
            TCari.requestFocus();
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            if (pengajuan == null || !pengajuan.isDisplayable()) {
                pengajuan=new InventoryPengajuanBarangMedis(null,false);
                pengajuan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                pengajuan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        BtnPengajuan.requestFocus();
                        pengajuan=null;
                    }
                });
                pengajuan.tampilkan=false;
                pengajuan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                pengajuan.setLocationRelativeTo(internalFrame1);
            }

            if (pengajuan.isVisible()) {
                pengajuan.toFront();
            }else{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                pengajuan.isCek();
                Valid.tabelKosong(pengajuan.tabMode());
                for(i=0;i<tbDokter.getRowCount();i++){
                    if(tbDokter.getValueAt(i,0).toString().equals("true")){
                        jumlahpesan=Valid.SetAngka(tbDokter.getValueAt(i,10).toString());
                        hargapesan=Double.parseDouble(tbDokter.getValueAt(i,13).toString());
                        isipesan=Double.parseDouble(tbDokter.getValueAt(i,12).toString());
                        if(isipesan<=0){
                            isipesan=1;
                        }
                        pengajuan.tabMode().addRow(new Object[]{
                            (jumlahpesan==Math.rint(jumlahpesan)?""+(long)jumlahpesan:""+jumlahpesan),tbDokter.getValueAt(i,11).toString(),tbDokter.getValueAt(i,1).toString(),
                            tbDokter.getValueAt(i,2).toString(),tbDokter.getValueAt(i,14).toString(),tbDokter.getValueAt(i,4).toString(),tbDokter.getValueAt(i,15).toString(),
                            tbDokter.getValueAt(i,16).toString(),hargapesan,(jumlahpesan*hargapesan),(jumlahpesan*isipesan),isipesan,1.0
                        });
                    }
                }
                this.setCursor(Cursor.getDefaultCursor());
                if(pengajuan.tabMode().getRowCount()==0){
                    pengajuan.dispose();
                    pengajuan=null;
                    JOptionPane.showMessageDialog(null,"Silahkan centang barang yang mau diajukan terlebih dahulu...!!!!");
                    tbDokter.requestFocus();
                }else{
                    pengajuan.panggilgetData();
                    pengajuan.setVisible(true);
                }
            }
        }
    }//GEN-LAST:event_BtnPengajuanActionPerformed

    private void BtnPengajuanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPengajuanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPengajuanActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPesan, BtnPrint);
        }
    }//GEN-LAST:event_BtnPengajuanKeyPressed

    private void tbDokterPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_tbDokterPropertyChange
        if((kriteriaberubah==true)&&evt.getPropertyName().equals("tableCellEditor")&&(evt.getNewValue()!=null)){
            SwingUtilities.invokeLater(() -> {
                if(tbDokter.isEditing()){
                    tbDokter.getCellEditor().cancelCellEditing();
                    JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
                    BtnAll.requestFocus();
                }
            });
        }
    }//GEN-LAST:event_tbDokterPropertyChange

    private void CmbPeriodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbPeriodeKeyPressed
        Valid.pindah(evt, BtnKeluar, LeadTime);
    }//GEN-LAST:event_CmbPeriodeKeyPressed

    private void LeadTimeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LeadTimeKeyPressed
        Valid.pindah(evt, CmbPeriode, Buffer);
    }//GEN-LAST:event_LeadTimeKeyPressed

    private void BufferKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BufferKeyPressed
        Valid.pindah(evt, LeadTime, PesanUntuk);
    }//GEN-LAST:event_BufferKeyPressed

    private void PesanUntukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PesanUntukKeyPressed
        Valid.pindah(evt, Buffer, CmbTampil);
    }//GEN-LAST:event_PesanUntukKeyPressed

    private void CmbTampilKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbTampilKeyPressed
        Valid.pindah(evt, PesanUntuk, TCari);
    }//GEN-LAST:event_CmbTampilKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgDaruratStok dialog = new DlgDaruratStok(new javax.swing.JFrame(), true);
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
    private widget.Button BtnPengajuan;
    private widget.Button BtnPesan;
    private widget.Button BtnPrint;
    private widget.TextBox Buffer;
    private widget.ComboBox CmbPeriode;
    private widget.ComboBox CmbTampil;
    private widget.Label LCount;
    private widget.TextBox LeadTime;
    private widget.editorpane LoadHTML;
    private widget.TextBox PesanUntuk;
    private widget.TextBox TCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label19;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi2;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        try {
            Valid.tabelKosong(tabMode);
            tanggalakhir=LocalDate.now().toString();
            tanggalawal=LocalDate.now().minusMonths(Integer.parseInt(CmbPeriode.getSelectedItem().toString().replaceAll(" Bulan",""))).toString();
            jumlahharipemakaian=ChronoUnit.DAYS.between(LocalDate.parse(tanggalawal),LocalDate.parse(tanggalakhir))+1;
            periodedata=CmbPeriode.getSelectedItem().toString();
            tampildata=CmbTampil.getSelectedIndex();
            leadtimedata=Valid.SetAngka(LeadTime.getText());
            bufferdata=Valid.SetAngka(Buffer.getText());
            pesanuntukdata=Valid.SetAngka(PesanUntuk.getText());
            
            String filterBatch;
            if (aktifkanbatch.equals("yes")) {
                filterBatch = "gudangbarang.no_batch<>'' and gudangbarang.no_faktur<>''";
            } else {
                filterBatch = "gudangbarang.no_batch='' and gudangbarang.no_faktur=''";
            }

            file=new File("./cache/daruratstok.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps = koneksi.prepareStatement(
                "select databarang.kode_brng,databarang.nama_brng,kodesatuan.satuan,databarang.stokminimal,jenis.nama,IFNULL(stok.stoksaatini,0) as stoksaatini,"+
                "databarang.kode_sat,databarang.kode_satbesar,databarang.isi,databarang.h_beli,IFNULL(pakai.pemakaian,0) as pemakaian,kategori_barang.nama as kategori,golongan_barang.nama as golongan "+
                "from databarang inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat inner join jenis on databarang.kdjns=jenis.kdjns "+
                "inner join kategori_barang on databarang.kode_kategori=kategori_barang.kode inner join golongan_barang on databarang.kode_golongan=golongan_barang.kode "+
                "left join ( "+
                "  select gudangbarang.kode_brng,sum(gudangbarang.stok) as stoksaatini from gudangbarang inner join bangsal on gudangbarang.kd_bangsal=bangsal.kd_bangsal "+
                "  where bangsal.status='1' and "+filterBatch+" group by gudangbarang.kode_brng "+
                ") as stok on databarang.kode_brng=stok.kode_brng "+
                "left join ( "+
                "  select riwayat_barang_medis.kode_brng,sum(riwayat_barang_medis.keluar)-sum(riwayat_barang_medis.masuk) as pemakaian from riwayat_barang_medis force index(tanggal) "+
                "  where riwayat_barang_medis.tanggal between ? and ? and riwayat_barang_medis.posisi "+
                "  in ('Pemberian Obat','Penjualan','Piutang','Resep Pulang','Stok Keluar','Pengambilan Medis','Stok Pasien Ranap','Retur Pasien','Retur Jual','Retur Piutang') "+
                "  group by riwayat_barang_medis.kode_brng "+
                ") as pakai on databarang.kode_brng=pakai.kode_brng "+
                "where databarang.status='1' and IFNULL(stok.stoksaatini,0)<="+(tampildata==0?"databarang.stokminimal ":"greatest(databarang.stokminimal,ceil(IFNULL(pakai.pemakaian,0)/?*?)) ")+
                "order by databarang.nama_brng"
            );
            try {
                ps.setString(1,tanggalawal);
                ps.setString(2,tanggalakhir);
                if(tampildata==1){
                    ps.setLong(3,jumlahharipemakaian);
                    ps.setDouble(4,leadtimedata+bufferdata);
                }
                rs = ps.executeQuery();
                while (rs.next()) {
                    iyembuilder.append("{").
                                    append("\"KodeBarang\":\"").append(String.valueOf(rs.getString("kode_brng")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"NamaBarang\":\"").append(rs.getString("nama_brng").replaceAll("\"","")).append("\",").
                                    append("\"Satuan\":\"").append(String.valueOf(rs.getString("satuan")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"Jenis\":\"").append(String.valueOf(rs.getString("nama")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"Minimal\":\"").append(rs.getDouble("stokminimal")).append("\",").
                                    append("\"SaatIni\":\"").append(rs.getDouble("stoksaatini")).append("\",").
                                    append("\"Pemakaian\":\"").append(rs.getDouble("pemakaian")).append("\",").
                                    append("\"SatBeli\":\"").append(String.valueOf(rs.getString("kode_satbesar")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"Isi\":\"").append(rs.getDouble("isi")).append("\",").
                                    append("\"HargaBeli\":\"").append(rs.getDouble("h_beli")).append("\",").
                                    append("\"KodeSat\":\"").append(String.valueOf(rs.getString("kode_sat")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"Kategori\":\"").append(String.valueOf(rs.getString("kategori")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"Golongan\":\"").append(String.valueOf(rs.getString("golongan")).replace("\\","\\\\").replace("\"","\\\"")).append("\"").
                                append("},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            } finally {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            }

            if (iyembuilder.length() > 0) {
                iyembuilder.setLength(iyembuilder.length() - 1);
            }
            fileWriter.write("{\"daruratstok\":["+iyembuilder+"]}");
            fileWriter.flush();

            fileWriter.close();
            iyembuilder=null;
        } catch (Exception e) {
            System.out.println("Notifikasi : " + e);
        } finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }
    

    private void tampil2() {
        try{
            String[] kodebarang,namabarang,satuan,jenis,cukuphari,satuanbeli,kodesatuan,kategori,golongan;
            double[] stokminimal,stoksaatini,pakaiperhari,titikpesanbarang,saranpesanbarang,isibarang,hargabeli;
            jml=0;
            for(i=0;i<tbDokter.getRowCount();i++){
                if(tbDokter.getValueAt(i,0).toString().equals("true")){
                    jml++;
                }
            }

            kodebarang=new String[jml];
            namabarang=new String[jml];
            satuan=new String[jml];
            jenis=new String[jml];
            stokminimal=new double[jml];
            stoksaatini=new double[jml];
            pakaiperhari=new double[jml];
            cukuphari=new String[jml];
            titikpesanbarang=new double[jml];
            saranpesanbarang=new double[jml];
            satuanbeli=new String[jml];
            isibarang=new double[jml];
            hargabeli=new double[jml];
            kodesatuan=new String[jml];
            kategori=new String[jml];
            golongan=new String[jml];
            index=0;
            for(i=0;i<tbDokter.getRowCount();i++){
                if(tbDokter.getValueAt(i,0).toString().equals("true")){
                    kodebarang[index]=tbDokter.getValueAt(i,1).toString();
                    namabarang[index]=tbDokter.getValueAt(i,2).toString();
                    satuan[index]=tbDokter.getValueAt(i,3).toString();
                    jenis[index]=tbDokter.getValueAt(i,4).toString();
                    stokminimal[index]=Double.parseDouble(tbDokter.getValueAt(i,5).toString());
                    stoksaatini[index]=Double.parseDouble(tbDokter.getValueAt(i,6).toString());
                    pakaiperhari[index]=Double.parseDouble(tbDokter.getValueAt(i,7).toString());
                    cukuphari[index]=tbDokter.getValueAt(i,8).toString();
                    titikpesanbarang[index]=Double.parseDouble(tbDokter.getValueAt(i,9).toString());
                    saranpesanbarang[index]=Valid.SetAngka(tbDokter.getValueAt(i,10).toString());
                    satuanbeli[index]=tbDokter.getValueAt(i,11).toString();
                    isibarang[index]=Double.parseDouble(tbDokter.getValueAt(i,12).toString());
                    hargabeli[index]=Double.parseDouble(tbDokter.getValueAt(i,13).toString());
                    kodesatuan[index]=tbDokter.getValueAt(i,14).toString();
                    kategori[index]=tbDokter.getValueAt(i,15).toString();
                    golongan[index]=tbDokter.getValueAt(i,16).toString();
                    index++;
                }
            }

            Valid.tabelKosong(tabMode);
            for(i=0;i<jml;i++){
                tabMode.addRow(new Object[]{
                    true,kodebarang[i],namabarang[i],satuan[i],jenis[i],stokminimal[i],stoksaatini[i],pakaiperhari[i],cukuphari[i],
                    titikpesanbarang[i],saranpesanbarang[i],satuanbeli[i],isibarang[i],hargabeli[i],kodesatuan[i],kategori[i],golongan[i]
                });
            }

            kodebarang=null;
            namabarang=null;
            satuan=null;
            jenis=null;
            stokminimal=null;
            stoksaatini=null;
            pakaiperhari=null;
            cukuphari=null;
            titikpesanbarang=null;
            saranpesanbarang=null;
            satuanbeli=null;
            isibarang=null;
            hargabeli=null;
            kodesatuan=null;
            kategori=null;
            golongan=null;
            
            keyword=TCari.getText().trim().toLowerCase();

            myObj = new FileReader("./cache/daruratstok.iyem");
            root = mapper.readTree(myObj);
            response = root.path("daruratstok");
            if(response.isArray()&&(jumlahharipemakaian>0)){
                for(JsonNode list:response){
                    if(keyword.equals("")||list.path("KodeBarang").asText().toLowerCase().contains(keyword)||list.path("NamaBarang").asText().toLowerCase().contains(keyword)||
                            list.path("Jenis").asText().toLowerCase().contains(keyword)){

                        stokbarang=list.path("SaatIni").asDouble();
                        minimalbarang=list.path("Minimal").asDouble();
                        isisatuan=list.path("Isi").asDouble();
                        pemakaianperhari=list.path("Pemakaian").asDouble()/jumlahharipemakaian;
                        if(pemakaianperhari<0){
                            pemakaianperhari=0;
                        }

                        titikpesan=Math.ceil(pemakaianperhari*(leadtimedata+bufferdata));
                        if(titikpesan<minimalbarang){
                            titikpesan=minimalbarang;
                        }

                        targetstok=titikpesan+(pemakaianperhari*pesanuntukdata);
                        saranpesan=0;
                        if(targetstok>stokbarang){
                            if(isisatuan>0){
                                saranpesan=Math.ceil((targetstok-stokbarang)/isisatuan);
                            }else{
                                saranpesan=Math.ceil(targetstok-stokbarang);
                            }
                        }

                        tabMode.addRow(new Object[]{
                            false,list.path("KodeBarang").asText(),list.path("NamaBarang").asText(),list.path("Satuan").asText(),list.path("Jenis").asText(),
                            minimalbarang,stokbarang,Math.round(pemakaianperhari*100)/100.0,pemakaianperhari>0?""+(Math.round((stokbarang/pemakaianperhari)*10)/10.0):"-",
                            titikpesan,saranpesan,list.path("SatBeli").asText(),isisatuan,(isisatuan>0?list.path("HargaBeli").asDouble()*isisatuan:list.path("HargaBeli").asDouble()),list.path("KodeSat").asText(),
                            list.path("Kategori").asText(),list.path("Golongan").asText()
                        });
                    }
                }
            }
            myObj.close();
            LCount.setText(""+tabMode.getRowCount());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            response = null;
            root = null;
        }
    }

    private void LoadData(){
        tampil();
        tampil2();
    }

    public void isCek(){
         BtnPrint.setEnabled(akses.getdarurat_stok());
         BtnPesan.setEnabled(akses.getsurat_pemesanan_medis());
         BtnPengajuan.setEnabled(akses.getpengajuan_barang_medis());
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
