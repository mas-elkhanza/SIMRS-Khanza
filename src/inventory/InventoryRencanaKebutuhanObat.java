package inventory;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable2;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ItemEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileReader;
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
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariPegawai;

public class InventoryRencanaKebutuhanObat extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private int jml=0,i=0,index=0,tahundata=0;
    private double total=0,y=0,leadtimedata=0,sisastok=0,prediksipengadaan=0,pemakaiansetahun=0,persenbuffer=0,prediksisisa=0,
            jumlahkebutuhan=0,rencanakebutuhan=0,rencanapengadaan=0,totalnilaipemakaian=0,kumulatifnilaipemakaian=0,persenkumulatifsebelum=0;
    private String aktifkanbatch="no",tanggalrencana="",kelasabc="",kategoriven="",keyword="";
    private volatile boolean kriteriaberubah=false;
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode response;
    private FileReader myObj;
    private WarnaTable2 warna=new WarnaTable2();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariPegawai pegawai;
    private InventoryCariRencanaKebutuhanObat carirencana;

    /** Creates new form InventoryRencanaKebutuhanObat
     * @param parent
     * @param modal */
    public InventoryRencanaKebutuhanObat(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{
                "Rencana Pengadaan","Kode Barang","Nama Barang","Satuan","Jenis","Sisa Stok Akhir Thn Lalu","Prediksi Pengadaan Thn Ini","Pakai/Bln Thn Lalu",
                "ABC","VEN","ABC-VEN","PUT","Buffer (%)","Prediksi Sisa Akhir Thn Ini","Jml Kebutuhan","Renc.Kebutuhan","Rencana Pengadaan Thn Ini",
                "Realisasi Pengadaan Thn Lalu","% Rencana Pengadaan","Penilaian","H.Beli","Total","Keterangan","Pemakaian Setahun"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){
                  boolean a = false;
                  if ((colIndex==0)||(colIndex==6)||(colIndex==9)||(colIndex==22)) {
                      a=true;
                  }
                  return a;
              }

              Class[] types = new Class[] {
                  java.lang.String.class,java.lang.String.class,java.lang.String.class,java.lang.String.class,java.lang.String.class,
                  java.lang.Double.class,java.lang.Double.class,java.lang.Double.class,java.lang.String.class,java.lang.String.class,
                  java.lang.String.class,java.lang.String.class,java.lang.Double.class,java.lang.Double.class,java.lang.Double.class,
                  java.lang.Double.class,java.lang.Double.class,java.lang.Double.class,java.lang.String.class,java.lang.String.class,
                  java.lang.Double.class,java.lang.Double.class,java.lang.String.class,java.lang.Double.class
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

        for (i = 0; i < 24; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(135);
            }else if(i==1){
                column.setPreferredWidth(85);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(50);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else if(i==5){
                column.setPreferredWidth(110);
            }else if(i==6){
                column.setPreferredWidth(130);
            }else if(i==7){
                column.setPreferredWidth(90);
            }else if(i==8){
                column.setPreferredWidth(35);
            }else if(i==9){
                column.setPreferredWidth(35);
                column.setCellEditor(new javax.swing.DefaultCellEditor(new javax.swing.JComboBox(new String[]{"V","E","N"})));
            }else if(i==10){
                column.setPreferredWidth(55);
            }else if(i==11){
                column.setPreferredWidth(35);
            }else if(i==12){
                column.setPreferredWidth(65);
            }else if(i==13){
                column.setPreferredWidth(130);
            }else if(i==14){
                column.setPreferredWidth(110);
            }else if(i==15){
                column.setPreferredWidth(115);
            }else if(i==16){
                column.setPreferredWidth(135);
            }else if(i==17){
                column.setPreferredWidth(135);
            }else if(i==18){
                column.setPreferredWidth(120);
            }else if(i==19){
                column.setPreferredWidth(100);
            }else if(i==20){
                column.setPreferredWidth(80);
            }else if(i==21){
                column.setPreferredWidth(100);
            }else if(i==22){
                column.setPreferredWidth(200);
            }else{
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        warna.kolom=0;
        tbDokter.setDefaultRenderer(Object.class,warna);

        NoRencana.setDocument(new batasInput((byte)20).getKata(NoRencana));
        kdptg.setDocument(new batasInput((byte)20).getKata(kdptg));
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        Keterangan.setDocument(new batasInput((int)150).getKata(Keterangan));
        LeadTime.setDocument(new batasInput((byte)2).getOnlyAngka(LeadTime));
        LeadTime.setText("1");

        try {
            aktifkanbatch = koneksiDB.AKTIFKANBATCHOBAT();
        } catch (Exception e) {
            System.out.println("E : "+e);
            aktifkanbatch = "no";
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

        Popup = new widget.PopupMenu();
        ppSaran = new widget.MenuItem();
        ppBersihkan = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi1 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari1 = new widget.Button();
        BtnAll = new widget.Button();
        label17 = new widget.Label();
        LTotal = new widget.Label();
        BtnCari = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi3 = new widget.panelisi();
        label15 = new widget.Label();
        NoRencana = new widget.TextBox();
        label11 = new widget.Label();
        Tanggal = new widget.Tanggal();
        label13 = new widget.Label();
        kdptg = new widget.TextBox();
        nmptg = new widget.TextBox();
        btnPetugas = new widget.Button();
        label16 = new widget.Label();
        Keterangan = new widget.TextBox();
        label14 = new widget.Label();
        Departemen = new widget.TextBox();
        label18 = new widget.Label();
        TahunRencana = new widget.TextBox();
        label22 = new widget.Label();
        LeadTime = new widget.TextBox();
        label23 = new widget.Label();
        label24 = new widget.Label();
        CmbTampil = new widget.ComboBox();

        Popup.setName("Popup"); // NOI18N

        ppSaran.setBackground(new java.awt.Color(255, 255, 254));
        ppSaran.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppSaran.setForeground(new java.awt.Color(50, 50, 50));
        ppSaran.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppSaran.setText("Isi Rencana Pengadaan Sesuai Renc.Kebutuhan");
        ppSaran.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppSaran.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppSaran.setName("ppSaran"); // NOI18N
        ppSaran.setPreferredSize(new java.awt.Dimension(280, 25));
        ppSaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppSaranActionPerformed(evt);
            }
        });
        Popup.add(ppSaran);

        ppBersihkan.setBackground(new java.awt.Color(255, 255, 254));
        ppBersihkan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppBersihkan.setForeground(new java.awt.Color(50, 50, 50));
        ppBersihkan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppBersihkan.setText("Kosongkan Semua Rencana Pengadaan");
        ppBersihkan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppBersihkan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppBersihkan.setName("ppBersihkan"); // NOI18N
        ppBersihkan.setPreferredSize(new java.awt.Dimension(280, 25));
        ppBersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppBersihkanActionPerformed(evt);
            }
        });
        Popup.add(ppBersihkan);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rencana Kebutuhan Obat/Alkes/BHP Medis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setToolTipText("<html><b>Panduan Hitung Rencana Kebutuhan Obat (Juknis RKO Kemenkes)</b><br>Semua jumlah dalam satuan terkecil. Tahun lalu = tahun Tanggal - 1, tahun ini = tahun Tanggal, tahun rencana = tahun Tanggal + 1<br>Sisa Stok 31-12 tahun lalu = stok saat ini - (stok akhir - stok awal) riwayat barang sejak 1 Januari tahun ini, termasuk stok opname<br>Prediksi Pengadaan tahun ini = realisasi Penerimaan + Pengadaan 1 Januari s.d. Tanggal, bisa diubah<br>Pakai/Bln = pemakaian tahun lalu (Januari - Desember) / 12<br>ABC = 70% / 20% / 10% nilai pakai tahun lalu, VEN = Vital / Esensial / Non Esensial, PUT : V = Prioritas, E = Utama, N = Tambahan<br>Buffer (%) : AV, BV, CV 30, AE 25, BE dan AN 20, CE dan BN 15, CN 10<br>Prediksi Sisa 31-12 tahun ini = Sisa Stok + Prediksi Pengadaan - (12 x Pakai/Bln)<br>Jml Kebutuhan = (12 x Pakai/Bln) + (Buffer x 12 x Pakai/Bln) + (Lead Time x Pakai/Bln)<br>Renc.Kebutuhan = Jml Kebutuhan - Prediksi Sisa<br>% Rencana Pengadaan = Rencana Pengadaan / Renc.Kebutuhan x 100%, Penilaian Sesuai jika selisihnya tidak lebih dari 5% (V), 10% (E), 20% (N)</html>");
        scrollPane1.setComponentPopupMenu(Popup);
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
        tbDokter.setToolTipText("<html><b>Panduan Hitung Rencana Kebutuhan Obat (Juknis RKO Kemenkes)</b><br>Semua jumlah dalam satuan terkecil. Tahun lalu = tahun Tanggal - 1, tahun ini = tahun Tanggal, tahun rencana = tahun Tanggal + 1<br>Sisa Stok 31-12 tahun lalu = stok saat ini - (stok akhir - stok awal) riwayat barang sejak 1 Januari tahun ini, termasuk stok opname<br>Prediksi Pengadaan tahun ini = realisasi Penerimaan + Pengadaan 1 Januari s.d. Tanggal, bisa diubah<br>Pakai/Bln = pemakaian tahun lalu (Januari - Desember) / 12<br>ABC = 70% / 20% / 10% nilai pakai tahun lalu, VEN = Vital / Esensial / Non Esensial, PUT : V = Prioritas, E = Utama, N = Tambahan<br>Buffer (%) : AV, BV, CV 30, AE 25, BE dan AN 20, CE dan BN 15, CN 10<br>Prediksi Sisa 31-12 tahun ini = Sisa Stok + Prediksi Pengadaan - (12 x Pakai/Bln)<br>Jml Kebutuhan = (12 x Pakai/Bln) + (Buffer x 12 x Pakai/Bln) + (Lead Time x Pakai/Bln)<br>Renc.Kebutuhan = Jml Kebutuhan - Prediksi Sisa<br>% Rencana Pengadaan = Rencana Pengadaan / Renc.Kebutuhan x 100%, Penilaian Sesuai jika selisihnya tidak lebih dari 5% (V), 10% (E), 20% (N)</html>");
        tbDokter.setComponentPopupMenu(Popup);
        tbDokter.setName("tbDokter"); // NOI18N
        tbDokter.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                tbDokterPropertyChange(evt);
            }
        });
        tbDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbDokterKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelisi1.add(BtnSimpan);

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(183, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari1.setMnemonic('1');
        BtnCari1.setToolTipText("Alt+1");
        BtnCari1.setName("BtnCari1"); // NOI18N
        BtnCari1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari1ActionPerformed(evt);
            }
        });
        BtnCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari1KeyPressed(evt);
            }
        });
        panelisi1.add(BtnCari1);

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
        panelisi1.add(BtnAll);

        label17.setText("Total :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(50, 26));
        panelisi1.add(label17);

        LTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotal.setText("0");
        LTotal.setName("LTotal"); // NOI18N
        LTotal.setPreferredSize(new java.awt.Dimension(100, 26));
        panelisi1.add(LTotal);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnCari.setMnemonic('C');
        BtnCari.setText("Cari");
        BtnCari.setToolTipText("Alt+C");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(100, 30));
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

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 103));
        panelisi3.setLayout(null);

        label15.setText("No.Rencana :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi3.add(label15);
        label15.setBounds(0, 10, 80, 23);

        NoRencana.setName("NoRencana"); // NOI18N
        NoRencana.setPreferredSize(new java.awt.Dimension(207, 23));
        NoRencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoRencanaKeyPressed(evt);
            }
        });
        panelisi3.add(NoRencana);
        NoRencana.setBounds(84, 10, 120, 23);

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi3.add(label11);
        label11.setBounds(209, 10, 55, 23);

        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                TanggalItemStateChanged(evt);
            }
        });
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        panelisi3.add(Tanggal);
        Tanggal.setBounds(268, 10, 90, 23);

        label13.setText("Pegawai :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label13);
        label13.setBounds(415, 10, 75, 23);

        kdptg.setName("kdptg"); // NOI18N
        kdptg.setPreferredSize(new java.awt.Dimension(80, 23));
        kdptg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdptgKeyPressed(evt);
            }
        });
        panelisi3.add(kdptg);
        kdptg.setBounds(493, 10, 76, 23);

        nmptg.setEditable(false);
        nmptg.setName("nmptg"); // NOI18N
        nmptg.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(nmptg);
        nmptg.setBounds(571, 10, 190, 23);

        btnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPetugas.setMnemonic('2');
        btnPetugas.setToolTipText("Alt+2");
        btnPetugas.setName("btnPetugas"); // NOI18N
        btnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        btnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPetugasActionPerformed(evt);
            }
        });
        panelisi3.add(btnPetugas);
        btnPetugas.setBounds(764, 10, 28, 23);

        label16.setText("Keterangan :");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi3.add(label16);
        label16.setBounds(0, 40, 80, 23);

        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.setPreferredSize(new java.awt.Dimension(275, 23));
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        panelisi3.add(Keterangan);
        Keterangan.setBounds(84, 40, 274, 23);

        label14.setText("Departemen :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label14);
        label14.setBounds(415, 40, 75, 23);

        Departemen.setEditable(false);
        Departemen.setName("Departemen"); // NOI18N
        Departemen.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(Departemen);
        Departemen.setBounds(493, 40, 299, 23);

        label18.setText("Tahun :");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi3.add(label18);
        label18.setBounds(0, 70, 80, 23);

        TahunRencana.setEditable(false);
        TahunRencana.setToolTipText("<html><b>Tahun</b><br>Tahun anggaran yang direncanakan, otomatis tahun berikutnya dari Tanggal.</html>");
        TahunRencana.setName("TahunRencana"); // NOI18N
        TahunRencana.setPreferredSize(new java.awt.Dimension(45, 23));
        TahunRencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TahunRencanaKeyPressed(evt);
            }
        });
        panelisi3.add(TahunRencana);
        TahunRencana.setBounds(84, 70, 45, 23);

        label22.setText("Lead Time :");
        label22.setName("label22"); // NOI18N
        label22.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label22);
        label22.setBounds(154, 70, 70, 23);

        LeadTime.setToolTipText("<html><b>Lead Time</b><br>Lama waktu tunggu sejak obat dipesan sampai diterima, dalam bulan.<br>Stok Lead Time = Lead Time x Pemakaian Rata-rata per Bulan, ditambahkan ke Jumlah Kebutuhan.</html>");
        LeadTime.setName("LeadTime"); // NOI18N
        LeadTime.setPreferredSize(new java.awt.Dimension(40, 23));
        LeadTime.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LeadTimeKeyPressed(evt);
            }
        });
        panelisi3.add(LeadTime);
        LeadTime.setBounds(228, 70, 40, 23);

        label23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label23.setText("Bulan");
        label23.setName("label23"); // NOI18N
        label23.setPreferredSize(new java.awt.Dimension(32, 23));
        panelisi3.add(label23);
        label23.setBounds(271, 70, 35, 23);

        label24.setText("Tampilkan :");
        label24.setName("label24"); // NOI18N
        label24.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label24);
        label24.setBounds(415, 70, 75, 23);

        CmbTampil.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Barang Dipakai", "Semua Barang" }));
        CmbTampil.setToolTipText("<html><b>Tampilkan</b><br>Barang Dipakai : hanya barang yang ada pemakaiannya pada tahun lalu.<br>Semua Barang : seluruh barang aktif, termasuk yang tidak dipakai tahun lalu.</html>");
        CmbTampil.setName("CmbTampil"); // NOI18N
        CmbTampil.setPreferredSize(new java.awt.Dimension(133, 23));
        CmbTampil.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbTampilKeyPressed(evt);
            }
        });
        panelisi3.add(CmbTampil);
        CmbTampil.setBounds(493, 70, 115, 23);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ppSaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppSaranActionPerformed
        if(kriteriaberubah==true){
            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
            BtnAll.requestFocus();
        }else{
            jml=tabMode.getRowCount();
            total=0;
            for(i=0;i<jml;i++){
                rencanakebutuhan=Double.parseDouble(tabMode.getValueAt(i,15).toString());
                tabMode.setValueAt(rencanakebutuhan>0?String.valueOf((long)Math.ceil(rencanakebutuhan)):"",i,0);
                hitungPengadaan(i);
                total=total+Double.parseDouble(tabMode.getValueAt(i,21).toString());
            }
            LTotal.setText(Valid.SetAngka(total));
        }
    }//GEN-LAST:event_ppSaranActionPerformed

    private void ppBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppBersihkanActionPerformed
        jml=tabMode.getRowCount();
        for(i=0;i<jml;i++){
            tabMode.setValueAt("",i,0);
            hitungPengadaan(i);
        }
        total=0;
        LTotal.setText("0");
    }//GEN-LAST:event_ppBersihkanActionPerformed

    private void tbDokterPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_tbDokterPropertyChange
        if(evt.getPropertyName().equals("tableCellEditor")){
            if(evt.getNewValue()!=null){
                if(kriteriaberubah==true){
                    SwingUtilities.invokeLater(() -> {
                        if(tbDokter.isEditing()){
                            tbDokter.getCellEditor().cancelCellEditing();
                            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
                            BtnAll.requestFocus();
                        }
                    });
                }
            }else if(tbDokter.getEditingRow()!= -1){
                getData(tbDokter.getEditingRow());
            }
        }
    }//GEN-LAST:event_tbDokterPropertyChange

    private void tbDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDokterKeyPressed
        if(tbDokter.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_DELETE){
                if((tbDokter.getSelectedRow()!= -1)&&(kriteriaberubah==false)){
                    tabMode.setValueAt("",tbDokter.getSelectedRow(),0);
                    getData(tbDokter.getSelectedRow());
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SHIFT){
                TCari.setText("");
                TCari.requestFocus();
            }
        }
    }//GEN-LAST:event_tbDokterKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        jml=0;
        for(i=0;i<tbDokter.getRowCount();i++){
            if(Valid.SetAngka(tbDokter.getValueAt(i,0).toString())>0){
                jml++;
            }
        }
        if(NoRencana.getText().trim().equals("")){
            Valid.textKosong(NoRencana,"No.Rencana");
        }else if(Keterangan.getText().trim().equals("")){
            Valid.textKosong(Keterangan,"Keterangan");
        }else if(nmptg.getText().trim().equals("")){
            Valid.textKosong(kdptg,"Petugas");
        }else if(TahunRencana.getText().trim().length()!=4){
            Valid.textKosong(TahunRencana,"Tahun");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else if(kriteriaberubah==true){
            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
            BtnAll.requestFocus();
        }else if(jml<=0){
            JOptionPane.showMessageDialog(null,"Maaf, tidak ada barang dengan Rencana Pengadaan lebih dari 0...!!!!");
            tbDokter.requestFocus();
        }else{
            int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data yang mau disimpan..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                if(Sequel.menyimpantf2("rencana_kebutuhan_obat","?,?,?,?,?,?","No.Rencana",6,new String[]{
                        NoRencana.getText(),tanggalrencana,""+(tahundata+1),kdptg.getText(),""+leadtimedata,Keterangan.getText()
                    })==true){
                    jml=tbDokter.getRowCount();
                    for(i=0;i<jml;i++){
                        if(Valid.SetAngka(tbDokter.getValueAt(i,0).toString())>0){
                            Sequel.menyimpan2("detail_rencana_kebutuhan_obat","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Detail Rencana Kebutuhan Obat",18,new String[]{
                                NoRencana.getText(),tbDokter.getValueAt(i,1).toString(),tbDokter.getValueAt(i,3).toString(),tbDokter.getValueAt(i,5).toString(),
                                tbDokter.getValueAt(i,6).toString(),tbDokter.getValueAt(i,7).toString(),tbDokter.getValueAt(i,8).toString(),tbDokter.getValueAt(i,9).toString(),
                                tbDokter.getValueAt(i,12).toString(),tbDokter.getValueAt(i,13).toString(),tbDokter.getValueAt(i,14).toString(),tbDokter.getValueAt(i,15).toString(),
                                ""+Valid.SetAngka(tbDokter.getValueAt(i,0).toString()),tbDokter.getValueAt(i,16).toString(),tbDokter.getValueAt(i,17).toString(),
                                tbDokter.getValueAt(i,20).toString(),tbDokter.getValueAt(i,21).toString(),tbDokter.getValueAt(i,22).toString()
                            });
                            Sequel.menyimpan2("ven_barang_medis","?,?",2,new String[]{
                                tbDokter.getValueAt(i,1).toString(),tbDokter.getValueAt(i,9).toString()
                            },"kode_brng=?","kategori_ven=?",2,new String[]{
                                tbDokter.getValueAt(i,9).toString(),tbDokter.getValueAt(i,1).toString()
                            });
                        }
                    }
                    ppBersihkanActionPerformed(null);
                    autoNomor();
                }
            }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,CmbTampil,TCari);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCari1ActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari1.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnSimpan.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDokter.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        if(kriteriaberubah==true){
            JOptionPane.showMessageDialog(null,"Kriteria pencarian berubah, silahkan klik tombol cermin terlebih dahulu untuk memperbarui data...!");
            BtnAll.requestFocus();
        }else{
            runBackground(() ->tampil2());
        }
    }//GEN-LAST:event_BtnCari1ActionPerformed

    private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCari1ActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnAll);
        }
    }//GEN-LAST:event_BtnCari1KeyPressed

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
            Valid.pindah(evt,BtnCari1,BtnCari);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if (carirencana == null || !carirencana.isDisplayable()) {
            carirencana=new InventoryCariRencanaKebutuhanObat(null,false);
            carirencana.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            carirencana.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    BtnCari.requestFocus();
                    carirencana=null;
                }
            });
            carirencana.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            carirencana.setLocationRelativeTo(internalFrame1);
        }

        if (!carirencana.isVisible()) {
            carirencana.isCek();
        }

        if (carirencana.isVisible()) {
            carirencana.toFront();
        }else{
            carirencana.setVisible(true);
        }
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAll,BtnKeluar);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{
            Valid.pindah(evt,BtnCari,NoRencana);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void NoRencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoRencanaKeyPressed
        Valid.pindah(evt,BtnKeluar,Tanggal);
    }//GEN-LAST:event_NoRencanaKeyPressed

    private void TanggalItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_TanggalItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            if(Tanggal.getSelectedItem()!=null){
                autoNomor();
                TahunRencana.setText(""+(Integer.parseInt(Tanggal.getSelectedItem().toString().substring(6,10))+1));
                if(this.isVisible()==true){
                    kriteriaberubah=true;
                }
            }
        }
    }//GEN-LAST:event_TanggalItemStateChanged

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah2(evt,NoRencana,Keterangan);
    }//GEN-LAST:event_TanggalKeyPressed

    private void kdptgKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdptgKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Keterangan.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            TahunRencana.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnPetugasActionPerformed(null);
        }
    }//GEN-LAST:event_kdptgKeyPressed

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        kdptg.setText(pegawai.tbKamar.getValueAt(pegawai.tbKamar.getSelectedRow(),0).toString());
                        nmptg.setText(pegawai.tbKamar.getValueAt(pegawai.tbKamar.getSelectedRow(),1).toString());
                        Departemen.setText(pegawai.tbKamar.getValueAt(pegawai.tbKamar.getSelectedRow(),5).toString());
                    }
                    kdptg.requestFocus();
                    pegawai=null;
                }
            });

            pegawai.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        pegawai.dispose();
                    }
                }
            });

            pegawai.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            pegawai.setLocationRelativeTo(internalFrame1);
        }

        if (!pegawai.isVisible()) {
            pegawai.emptTeks();
        }

        if (pegawai.isVisible()) {
            pegawai.toFront();
        }else{
            pegawai.setVisible(true);
        }
    }//GEN-LAST:event_btnPetugasActionPerformed

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        Valid.pindah(evt,Tanggal,TahunRencana);
    }//GEN-LAST:event_KeteranganKeyPressed

    private void TahunRencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TahunRencanaKeyPressed
        Valid.pindah(evt,Keterangan,LeadTime);
    }//GEN-LAST:event_TahunRencanaKeyPressed

    private void LeadTimeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LeadTimeKeyPressed
        Valid.pindah(evt,TahunRencana,CmbTampil);
    }//GEN-LAST:event_LeadTimeKeyPressed

    private void CmbTampilKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbTampilKeyPressed
        Valid.pindah(evt,LeadTime,BtnSimpan);
    }//GEN-LAST:event_CmbTampilKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->tampil());
        
        CmbTampil.addItemListener(e -> {
            if(e.getStateChange()==ItemEvent.SELECTED){
                kriteriaberubah=true;
            }
        });
        
        LeadTime.getDocument().addDocumentListener(new DocumentListener(){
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
        });
        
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

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            InventoryRencanaKebutuhanObat dialog = new InventoryRencanaKebutuhanObat(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari1;
    private widget.Button BtnKeluar;
    private widget.Button BtnSimpan;
    private widget.ComboBox CmbTampil;
    private widget.TextBox Departemen;
    private widget.TextBox Keterangan;
    private widget.Label LTotal;
    private widget.TextBox LeadTime;
    private widget.TextBox NoRencana;
    private widget.PopupMenu Popup;
    private widget.TextBox TCari;
    private widget.TextBox TahunRencana;
    private widget.Tanggal Tanggal;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.TextBox kdptg;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label22;
    private widget.Label label23;
    private widget.Label label24;
    private widget.TextBox nmptg;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private widget.MenuItem ppBersihkan;
    private widget.MenuItem ppSaran;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        try {
            Valid.tabelKosong(tabMode);
            total=0;
            LTotal.setText("0");
            tanggalrencana=Valid.SetTgl(Tanggal.getSelectedItem()+"");
            tahundata=Integer.parseInt(tanggalrencana.substring(0,4));
            leadtimedata=Valid.SetAngka(LeadTime.getText());
            judulKolom();
            
            String filterBatch;
            if (aktifkanbatch.equals("yes")) {
                filterBatch = "gudangbarang.no_batch<>'' and gudangbarang.no_faktur<>''";
            } else {
                filterBatch = "gudangbarang.no_batch='' and gudangbarang.no_faktur=''";
            }
            
            file=new File("./cache/rencanakebutuhanobat.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select databarang.kode_brng,databarang.nama_brng,databarang.kode_sat,jenis.nama,databarang.h_beli,"+
                "IFNULL(stok.stoksaatini,0)-IFNULL(tahunini.mutasi,0) as sisastok,IFNULL(tahunlalu.pemakaian,0) as pemakaian,"+
                "IFNULL(tahunlalu.pengadaan,0) as realisasipengadaan,IFNULL(tahunini.pengadaan,0) as pengadaan,"+
                "IFNULL(rencana.rencana_pengadaan,0) as rencanapengadaan,IFNULL(ven_barang_medis.kategori_ven,'E') as kategori_ven "+
                "from databarang inner join jenis on databarang.kdjns=jenis.kdjns "+
                "left join ( "+
                "  select gudangbarang.kode_brng,sum(gudangbarang.stok) as stoksaatini from gudangbarang inner join bangsal on gudangbarang.kd_bangsal=bangsal.kd_bangsal "+
                "  where bangsal.status='1' and "+filterBatch+" group by gudangbarang.kode_brng "+
                ") as stok on databarang.kode_brng=stok.kode_brng "+
                (CmbTampil.getSelectedIndex()==0?"inner join ( ":"left join ( ")+
                "  select riwayat_barang_medis.kode_brng,"+
                "  sum(case when riwayat_barang_medis.posisi in ('Pemberian Obat','Penjualan','Piutang','Resep Pulang','Stok Keluar','Pengambilan Medis','Stok Pasien Ranap','Retur Pasien','Retur Jual','Retur Piutang') "+
                "  then riwayat_barang_medis.keluar-riwayat_barang_medis.masuk else 0 end) as pemakaian,"+
                "  sum(case when riwayat_barang_medis.posisi in ('Penerimaan','Pengadaan') then riwayat_barang_medis.masuk-riwayat_barang_medis.keluar else 0 end) as pengadaan "+
                "  from riwayat_barang_medis force index(tanggal) where riwayat_barang_medis.tanggal between ? and ? group by riwayat_barang_medis.kode_brng "+
                ") as tahunlalu on databarang.kode_brng=tahunlalu.kode_brng "+
                "left join ( "+
                "  select riwayat_barang_medis.kode_brng,"+
                "  sum(case when riwayat_barang_medis.posisi in ('Penerimaan','Pengadaan') and riwayat_barang_medis.tanggal<=? then riwayat_barang_medis.masuk-riwayat_barang_medis.keluar else 0 end) as pengadaan,"+
                "  sum(case when bangsal.status='1' then riwayat_barang_medis.stok_akhir-riwayat_barang_medis.stok_awal else 0 end) as mutasi "+
                "  from riwayat_barang_medis force index(tanggal) inner join bangsal on riwayat_barang_medis.kd_bangsal=bangsal.kd_bangsal "+
                "  where riwayat_barang_medis.tanggal>=? group by riwayat_barang_medis.kode_brng "+
                ") as tahunini on databarang.kode_brng=tahunini.kode_brng "+
                "left join ( "+
                "  select detail_rencana_kebutuhan_obat.kode_brng,detail_rencana_kebutuhan_obat.rencana_pengadaan from detail_rencana_kebutuhan_obat "+
                "  where detail_rencana_kebutuhan_obat.no_rencana=(select max(rencana_kebutuhan_obat.no_rencana) from rencana_kebutuhan_obat where rencana_kebutuhan_obat.tahun_rencana=?) "+
                ") as rencana on databarang.kode_brng=rencana.kode_brng "+
                "left join ven_barang_medis on databarang.kode_brng=ven_barang_medis.kode_brng "+
                "where databarang.status='1' "+(CmbTampil.getSelectedIndex()==0?"and tahunlalu.pemakaian>0 ":"")+
                "order by (IFNULL(tahunlalu.pemakaian,0)*databarang.h_beli) desc,databarang.nama_brng"
            );
            try {
                ps.setString(1,(tahundata-1)+"-01-01");
                ps.setString(2,(tahundata-1)+"-12-31");
                ps.setString(3,tanggalrencana);
                ps.setString(4,tahundata+"-01-01");
                ps.setInt(5,tahundata);
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{").
                                    append("\"KodeBarang\":\"").append(String.valueOf(rs.getString("kode_brng")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"NamaBarang\":\"").append(rs.getString("nama_brng").replaceAll("\"","")).append("\",").
                                    append("\"Satuan\":\"").append(String.valueOf(rs.getString("kode_sat")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"Jenis\":\"").append(String.valueOf(rs.getString("nama")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                    append("\"SisaStok\":\"").append(rs.getDouble("sisastok")).append("\",").
                                    append("\"Pengadaan\":\"").append(rs.getDouble("pengadaan")).append("\",").
                                    append("\"Pemakaian\":\"").append(rs.getDouble("pemakaian")).append("\",").
                                    append("\"RencanaPengadaan\":\"").append(rs.getDouble("rencanapengadaan")).append("\",").
                                    append("\"RealisasiPengadaan\":\"").append(rs.getDouble("realisasipengadaan")).append("\",").
                                    append("\"HargaBeli\":\"").append(rs.getDouble("h_beli")).append("\",").
                                    append("\"VEN\":\"").append(rs.getString("kategori_ven")).append("\"").
                                append("},");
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
            fileWriter.write("{\"rencanakebutuhanobat\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        } finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }
    
    private void tampil2() {
        try{
            String[] rencanapengadaanbarang,kodebarang,namabarang,satuan,jenis,abc,ven,keterangan;
            double[] sisastokbarang,prediksipengadaanbarang,pakaiperbulan,rencanapengadaanlalu,realisasipengadaan,hargabeli,pemakaiansetahunbarang;
            jml=0;
            for(i=0;i<tbDokter.getRowCount();i++){
                if(Valid.SetAngka(tbDokter.getValueAt(i,0).toString())>0){
                    jml++;
                }
            }
            
            rencanapengadaanbarang=new String[jml];
            kodebarang=new String[jml];
            namabarang=new String[jml];
            satuan=new String[jml];
            jenis=new String[jml];
            sisastokbarang=new double[jml];
            prediksipengadaanbarang=new double[jml];
            pakaiperbulan=new double[jml];
            abc=new String[jml];
            ven=new String[jml];
            rencanapengadaanlalu=new double[jml];
            realisasipengadaan=new double[jml];
            hargabeli=new double[jml];
            keterangan=new String[jml];
            pemakaiansetahunbarang=new double[jml];
            index=0;
            for(i=0;i<tbDokter.getRowCount();i++){
                if(Valid.SetAngka(tbDokter.getValueAt(i,0).toString())>0){
                    rencanapengadaanbarang[index]=tbDokter.getValueAt(i,0).toString();
                    kodebarang[index]=tbDokter.getValueAt(i,1).toString();
                    namabarang[index]=tbDokter.getValueAt(i,2).toString();
                    satuan[index]=tbDokter.getValueAt(i,3).toString();
                    jenis[index]=tbDokter.getValueAt(i,4).toString();
                    sisastokbarang[index]=Double.parseDouble(tbDokter.getValueAt(i,5).toString());
                    prediksipengadaanbarang[index]=Double.parseDouble(tbDokter.getValueAt(i,6).toString());
                    pakaiperbulan[index]=Double.parseDouble(tbDokter.getValueAt(i,7).toString());
                    abc[index]=tbDokter.getValueAt(i,8).toString();
                    ven[index]=tbDokter.getValueAt(i,9).toString();
                    rencanapengadaanlalu[index]=Double.parseDouble(tbDokter.getValueAt(i,16).toString());
                    realisasipengadaan[index]=Double.parseDouble(tbDokter.getValueAt(i,17).toString());
                    hargabeli[index]=Double.parseDouble(tbDokter.getValueAt(i,20).toString());
                    keterangan[index]=tbDokter.getValueAt(i,22).toString();
                    pemakaiansetahunbarang[index]=Double.parseDouble(tbDokter.getValueAt(i,23).toString());
                    index++;
                }
            }
            
            Valid.tabelKosong(tabMode);
            total=0;
            for(i=0;i<jml;i++){
                tabMode.addRow(new Object[]{
                    rencanapengadaanbarang[i],kodebarang[i],namabarang[i],satuan[i],jenis[i],sisastokbarang[i],prediksipengadaanbarang[i],pakaiperbulan[i],abc[i],ven[i],
                    "","",0.0,0.0,0.0,0.0,rencanapengadaanlalu[i],realisasipengadaan[i],"","",hargabeli[i],0.0,keterangan[i],pemakaiansetahunbarang[i]
                });
                hitungBaris(i);
                total=total+Double.parseDouble(tabMode.getValueAt(i,21).toString());
            }
            
            rencanapengadaanbarang=null;
            kodebarang=null;
            namabarang=null;
            satuan=null;
            jenis=null;
            sisastokbarang=null;
            prediksipengadaanbarang=null;
            pakaiperbulan=null;
            abc=null;
            ven=null;
            rencanapengadaanlalu=null;
            realisasipengadaan=null;
            hargabeli=null;
            keterangan=null;
            pemakaiansetahunbarang=null;
            
            keyword=TCari.getText().trim().toLowerCase();
            
            myObj = new FileReader("./cache/rencanakebutuhanobat.iyem");
            root = mapper.readTree(myObj);
            response = root.path("rencanakebutuhanobat");
            if(response.isArray()){
                totalnilaipemakaian=0;
                for(JsonNode list:response){
                    pemakaiansetahun=list.path("Pemakaian").asDouble();
                    if(pemakaiansetahun>0){
                        totalnilaipemakaian=totalnilaipemakaian+(pemakaiansetahun*list.path("HargaBeli").asDouble());
                    }
                }
                
                kumulatifnilaipemakaian=0;
                for(JsonNode list:response){
                    pemakaiansetahun=list.path("Pemakaian").asDouble();
                    if(pemakaiansetahun<0){
                        pemakaiansetahun=0;
                    }
                    kelasabc="C";
                    if(totalnilaipemakaian>0){
                        persenkumulatifsebelum=(kumulatifnilaipemakaian/totalnilaipemakaian)*100;
                        kumulatifnilaipemakaian=kumulatifnilaipemakaian+(pemakaiansetahun*list.path("HargaBeli").asDouble());
                        if(persenkumulatifsebelum<70){
                            kelasabc="A";
                        }else if(persenkumulatifsebelum<90){
                            kelasabc="B";
                        }
                    }
                    
                    if(keyword.equals("")||list.path("KodeBarang").asText().toLowerCase().contains(keyword)||list.path("NamaBarang").asText().toLowerCase().contains(keyword)||
                            list.path("Jenis").asText().toLowerCase().contains(keyword)){
                        
                        sisastok=list.path("SisaStok").asDouble();
                        if(sisastok<0){
                            sisastok=0;
                        }
                        tabMode.addRow(new Object[]{
                            "",list.path("KodeBarang").asText(),list.path("NamaBarang").asText(),list.path("Satuan").asText(),list.path("Jenis").asText(),
                            sisastok,list.path("Pengadaan").asDouble(),Math.round((pemakaiansetahun/12)*100)/100.0,kelasabc,list.path("VEN").asText(),
                            "","",0.0,0.0,0.0,0.0,list.path("RencanaPengadaan").asDouble(),list.path("RealisasiPengadaan").asDouble(),"","",
                            list.path("HargaBeli").asDouble(),0.0,"",pemakaiansetahun
                        });
                        hitungBaris(tabMode.getRowCount()-1);
                    }
                }
            }
            myObj.close();
            LTotal.setText(Valid.SetAngka(total));
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            response = null;
            root = null;
        }
    }
    
    private void hitungBaris(int baris){
        sisastok=Double.parseDouble(tabMode.getValueAt(baris,5).toString());
        prediksipengadaan=Double.parseDouble(tabMode.getValueAt(baris,6).toString());
        pemakaiansetahun=Double.parseDouble(tabMode.getValueAt(baris,23).toString());
        kelasabc=tabMode.getValueAt(baris,8).toString();
        kategoriven=tabMode.getValueAt(baris,9).toString();
        
        persenbuffer=persenBuffer(kelasabc+kategoriven);
        prediksisisa=sisastok+prediksipengadaan-pemakaiansetahun;
        jumlahkebutuhan=Math.ceil(pemakaiansetahun+((persenbuffer/100)*pemakaiansetahun)+(leadtimedata*(pemakaiansetahun/12)));
        
        tabMode.setValueAt(kelasabc+kategoriven,baris,10);
        tabMode.setValueAt(kategoriven.equals("V")?"P":(kategoriven.equals("E")?"U":"T"),baris,11);
        tabMode.setValueAt(persenbuffer,baris,12);
        tabMode.setValueAt(prediksisisa,baris,13);
        tabMode.setValueAt(jumlahkebutuhan,baris,14);
        tabMode.setValueAt(jumlahkebutuhan-prediksisisa,baris,15);
        hitungPengadaan(baris);
    }
    
    private void hitungPengadaan(int baris){
        rencanakebutuhan=Double.parseDouble(tabMode.getValueAt(baris,15).toString());
        rencanapengadaan=Valid.SetAngka(tabMode.getValueAt(baris,0).toString());
        kategoriven=tabMode.getValueAt(baris,9).toString();
        if((rencanapengadaan<=0)||(rencanakebutuhan<=0)){
            tabMode.setValueAt("",baris,18);
            tabMode.setValueAt("",baris,19);
        }else{
            y=Math.round((rencanapengadaan/rencanakebutuhan)*10000)/100.0;
            tabMode.setValueAt(y+" %",baris,18);
            tabMode.setValueAt(Math.abs(y-100)<=(kategoriven.equals("V")?5:(kategoriven.equals("E")?10:20))?"Sesuai":"Perlu Justifikasi",baris,19);
        }
        tabMode.setValueAt(rencanapengadaan*Double.parseDouble(tabMode.getValueAt(baris,20).toString()),baris,21);
    }
    
    private double persenBuffer(String abcven){
        switch (abcven) {
            case "AV":
            case "BV":
            case "CV":
                return 30;
            case "AE":
                return 25;
            case "BE":
            case "AN":
                return 20;
            case "CE":
            case "BN":
                return 15;
            default:
                return 10;
        }
    }
    
    private void judulKolom(){
        tbDokter.getColumnModel().getColumn(0).setHeaderValue("Rencana Pengadaan "+(tahundata+1));
        tbDokter.getColumnModel().getColumn(5).setHeaderValue("Sisa Stok 31-12-"+(tahundata-1));
        tbDokter.getColumnModel().getColumn(6).setHeaderValue("Prediksi Pengadaan "+tahundata);
        tbDokter.getColumnModel().getColumn(7).setHeaderValue("Pakai/Bln "+(tahundata-1));
        tbDokter.getColumnModel().getColumn(13).setHeaderValue("Prediksi Sisa 31-12-"+tahundata);
        tbDokter.getColumnModel().getColumn(14).setHeaderValue("Jml Kebutuhan "+(tahundata+1));
        tbDokter.getColumnModel().getColumn(15).setHeaderValue("Renc.Kebutuhan "+(tahundata+1));
        tbDokter.getColumnModel().getColumn(16).setHeaderValue("Rencana Pengadaan "+tahundata);
        tbDokter.getColumnModel().getColumn(17).setHeaderValue("Realisasi Pengadaan "+(tahundata-1));
        tbDokter.getTableHeader().repaint();
    }
    
    private void getData(int baris){
        if(!tabMode.getValueAt(baris,0).toString().equals("")){
            try {
                Double.parseDouble(tabMode.getValueAt(baris,0).toString());
            } catch (Exception e) {
                tabMode.setValueAt("",baris,0);
            }
        }
        total=total-Double.parseDouble(tabMode.getValueAt(baris,21).toString());
        hitungBaris(baris);
        total=total+Double.parseDouble(tabMode.getValueAt(baris,21).toString());
        LTotal.setText(Valid.SetAngka(total));
    }
    
    private void LoadData(){
        tampil();
        tampil2();
    }

    public void isCek(){
        autoNomor();
        TahunRencana.setText(""+(Integer.parseInt(Tanggal.getSelectedItem().toString().substring(6,10))+1));
        if(akses.getjml2()>=1){
            kdptg.setEditable(false);
            btnPetugas.setEnabled(false);
            kdptg.setText(akses.getkode());
            BtnSimpan.setEnabled(akses.getrencana_kebutuhan_obat());
            nmptg.setText(Sequel.CariPegawai(kdptg.getText()));
            Departemen.setText(Sequel.CariDepartemenPegawai(kdptg.getText()));
        }
    }

    private void autoNomor() {
        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(rencana_kebutuhan_obat.no_rencana,3),signed)),0) from rencana_kebutuhan_obat where rencana_kebutuhan_obat.tanggal='"+Valid.SetTgl(Tanggal.getSelectedItem()+"")+"' ",
                "RKO"+Tanggal.getSelectedItem().toString().substring(6,10)+Tanggal.getSelectedItem().toString().substring(3,5)+Tanggal.getSelectedItem().toString().substring(0,2),3,NoRencana);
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
