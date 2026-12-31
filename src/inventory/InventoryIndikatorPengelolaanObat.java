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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.event.DocumentListener;

public class InventoryIndikatorPengelolaanObat extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private volatile boolean kriteriaberubah=false;
    private int i=0,jumlahitem=0,jumlahstokmati=0,jumlahkurang=0,bulanpakai=0;
    private double stokawal=0,stokakhir=0,pakai=0,pakai3=0,rusak=0,hargabeli=0,ratapakai=0,tersedia=0,nilaidistribusi=0,reratapersediaan=0,
                   totaldistribusi=0,totalpersediaan=0,totalstokakhir=0,totalrusak=0,itor=0,persenstokmati=0,persenrusak=0,waktutunggu=0,bulan=0;
    private String aktifkanbatch="no",keyword="",bulanpantau="",periodeawal="",periodeakhir="",keterangan="";
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode response;
    private FileReader myObj;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /**
     * @param parent
     * @param modal */
    public InventoryIndikatorPengelolaanObat(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{
                "Kode Barang","Nama Barang","Satuan","Jenis","Stok Awal","Stok Akhir","Pakai 12 Bln","Bln Pakai",
                "Rata2/Bln","Tersedia(Bln)","Keterangan","ED/Rusak","Harga Beli","Nilai Distribusi","Rerata Persediaan",
                "ITOR","Nilai ED/Rusak"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDokter.setModel(tabMode);
        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 17; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(90);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(65);
            }else if(i==6){
                column.setPreferredWidth(75);
            }else if(i==7){
                column.setPreferredWidth(55);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(75);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(60);
            }else if(i==12){
                column.setPreferredWidth(80);
            }else if(i==13){
                column.setPreferredWidth(100);
            }else if(i==14){
                column.setPreferredWidth(100);
            }else if(i==15){
                column.setPreferredWidth(50);
            }else if(i==16){
                column.setPreferredWidth(90);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        WaktuTunggu.setDocument(new batasInput((byte)3).getOnlyAngka(WaktuTunggu));
        WaktuTunggu.setText("7");
        Valid.LoadTahun(ThnCari);
        BlnCari.setSelectedItem(String.format("%02d",LocalDate.now().getMonthValue()));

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
                ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"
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
        label11 = new widget.Label();
        ThnCari = new widget.ComboBox();
        BlnCari = new widget.ComboBox();
        label12 = new widget.Label();
        WaktuTunggu = new widget.TextBox();
        label13 = new widget.Label();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        label19 = new widget.Label();
        LCount = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi3 = new widget.panelisi();
        LRekap = new widget.Label();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Indikator Pengelolaan Obat/BHP/Alkes ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setToolTipText("<html><b>Penjelasan Kolom Indikator Pengelolaan Obat</b><br><b>Stok Awal</b> : stok di gudang/depo aktif pada awal periode (12 bulan sebelum Bulan Pantau).<br><b>Stok Akhir</b> : stok pada awal Bulan Pantau, dipakai sebagai stok riil saat pemantauan.<br><b>Pakai 12 Bln</b> : (jumlah keluar - jumlah masuk) transaksi pelayanan selama periode, yaitu Pemberian Obat, Penjualan, Piutang, Resep Pulang, Pengambilan Medis, Stok Pasien Ranap, Retur Pasien, Retur Jual, Retur Piutang dan Stok Keluar selain kadaluarsa/rusak.<br>Retur dan transaksi yang dihapus tercatat sebagai masuk sehingga mengurangi pemakaian. Mutasi antar depo dan Opname tidak dihitung. Jika totalnya minus dianggap 0.<br><b>Bln Pakai</b> : jumlah bulan yang ada pemakaian, bulan tanpa pemakaian tidak dihitung (Juknis RKO Kemenkes 2024).<br><b>Rata2/Bln</b> : Pakai 12 Bln / Bln Pakai.<br><b>Tersedia(Bln)</b> : Stok Akhir / Rata2/Bln, tampil - jika tidak ada pemakaian.<br><b>Keterangan</b> : Stok Mati = masih ada stok tetapi 3 bulan terakhir tidak ada pemakaian. Kurang Dari Waktu Tunggu = Tersedia(Bln) lebih kecil dari Waktu Tunggu / 30, proses penambahan stok perlu direviu.<br><b>ED/Rusak</b> : jumlah Stok Keluar yang keterangannya mengandung kata kadaluarsa, kadaluwarsa, kedaluarsa, kedaluwarsa, expire atau rusak.<br><b>Harga Beli</b> : harga beli satuan kecil di data barang.<br><b>Nilai Distribusi</b> : Pakai 12 Bln x Harga Beli.<br><b>Rerata Persediaan</b> : ((Stok Awal + Stok Akhir) / 2) x Harga Beli.<br><b>ITOR</b> : Nilai Distribusi / Rerata Persediaan, standar 8-12 kali/tahun, tampil - jika tidak ada persediaan.<br><b>Nilai ED/Rusak</b> : ED/Rusak x Harga Beli.<br><br><b>Contoh :</b> Stok Awal 1.200, Stok Akhir 800, pemakaian 10.000 tablet dalam 10 bulan (2 bulan tidak ada pemakaian), Harga Beli 500, Waktu Tunggu 7 hari<br>Rata2/Bln = 10.000 / 10 = 1.000, Tersedia(Bln) = 800 / 1.000 = 0,8 bulan, lebih dari 7 / 30 = 0,23 bulan sehingga tidak perlu direviu<br>Nilai Distribusi = 10.000 x 500 = 5.000.000, Rerata Persediaan = ((1.200 + 800) / 2) x 500 = 500.000, ITOR = 5.000.000 / 500.000 = 10 kali</html>");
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
        tbDokter.setName("tbDokter"); // NOI18N
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 43));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        label11.setText("Periode :");
        label11.setToolTipText("<html><b>Bulan Pantau</b><br>Pemakaian dihitung dari 12 bulan sebelum Bulan Pantau.<br>Contoh Bulan Pantau Juli 2027, periode pemakaian Juli 2026 s.d. Juni 2027, Stok Akhir adalah stok pada awal Juli 2027.</html>");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(52, 23));
        panelisi1.add(label11);

        ThnCari.setToolTipText("<html><b>Bulan Pantau</b><br>Pemakaian dihitung dari 12 bulan sebelum Bulan Pantau.<br>Contoh Bulan Pantau Juli 2027, periode pemakaian Juli 2026 s.d. Juni 2027, Stok Akhir adalah stok pada awal Juli 2027.</html>");
        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(75, 23));
        ThnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ThnCariKeyPressed(evt);
            }
        });
        panelisi1.add(ThnCari);

        BlnCari.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" }));
        BlnCari.setToolTipText("<html><b>Bulan Pantau</b><br>Pemakaian dihitung dari 12 bulan sebelum Bulan Pantau.<br>Contoh Bulan Pantau Juli 2027, periode pemakaian Juli 2026 s.d. Juni 2027, Stok Akhir adalah stok pada awal Juli 2027.</html>");
        BlnCari.setName("BlnCari"); // NOI18N
        BlnCari.setPreferredSize(new java.awt.Dimension(55, 23));
        BlnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BlnCariKeyPressed(evt);
            }
        });
        panelisi1.add(BlnCari);

        label12.setText("Waktu Tunggu :");
        label12.setToolTipText("<html><b>Waktu Tunggu</b><br>Lama hari sejak barang dipesan sampai barang diterima.<br>Jika Tersedia(Bln) lebih kecil dari Waktu Tunggu, proses penambahan stok perlu direviu (Juknis RKO Kemenkes 2024).</html>");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi1.add(label12);

        WaktuTunggu.setToolTipText("<html><b>Waktu Tunggu</b><br>Lama hari sejak barang dipesan sampai barang diterima.<br>Jika Tersedia(Bln) lebih kecil dari Waktu Tunggu, proses penambahan stok perlu direviu (Juknis RKO Kemenkes 2024).</html>");
        WaktuTunggu.setName("WaktuTunggu"); // NOI18N
        WaktuTunggu.setPreferredSize(new java.awt.Dimension(40, 23));
        WaktuTunggu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                WaktuTungguKeyPressed(evt);
            }
        });
        panelisi1.add(WaktuTunggu);

        label13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label13.setText("Hari");
        label13.setToolTipText("<html><b>Waktu Tunggu</b><br>Lama hari sejak barang dipesan sampai barang diterima.<br>Jika Tersedia(Bln) lebih kecil dari Waktu Tunggu, proses penambahan stok perlu direviu (Juknis RKO Kemenkes 2024).</html>");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(25, 23));
        panelisi1.add(label13);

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

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('P');
        BtnPrint.setToolTipText("Alt+P");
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
        panelisi1.add(BtnPrint);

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
        panelisi1.add(BtnKeluar);

        internalFrame1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 31));
        panelisi3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 4));

        LRekap.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LRekap.setText("Item : 0, ITOR : 0 kali, Stok Mati : 0 %, Nilai ED/Rusak : 0 %, Tersedia < Waktu Tunggu : 0 item");
        LRekap.setToolTipText("<html><b>Rekap Indikator</b> dari semua barang pada periode, tidak terpengaruh Key Word.<br>ITOR = total Nilai Distribusi / total Rerata Persediaan, standar 8-12 kali/tahun.<br>Stok Mati = jumlah barang stok mati / jumlah barang x 100%, standar 0%.<br>Nilai ED/Rusak = total Nilai ED/Rusak / total nilai Stok Akhir x 100%, standar 0%.</html>");
        LRekap.setName("LRekap"); // NOI18N
        LRekap.setPreferredSize(new java.awt.Dimension(700, 23));
        panelisi3.add(LRekap);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            TCari.requestFocus();
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try{
                File g = new File("file2.css");
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                    ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"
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
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='17' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>INDIKATOR PENGELOLAAN OBAT/BHP/ALKES<br></font>").
                                            append("Bulan Pantau ").append(bulanpantau).append(", Periode Pemakaian ").append(periodeawal).append(" s.d. ").append(periodeakhir).append(", Waktu Tunggu ").append(Math.round(Valid.SetAngka(WaktuTunggu.getText()))).append(" hari<br><br>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Stok Awal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Stok Akhir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pakai 12 Bln</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Bln Pakai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rata2/Bln</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tersedia(Bln)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ED/Rusak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harga Beli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai Distribusi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rerata Persediaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ITOR</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai ED/Rusak</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,12).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,13).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,14).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,16).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='17'><br>").
                                            append(LRekap.getText().replace("<","&lt;")).append("<br><br>").
                                            append("Tersedia(Bln) = Stok Akhir / rata-rata pemakaian per bulan dari 12 bulan terakhir, bulan tanpa pemakaian tidak dihitung. Jika lebih kecil dari Waktu Tunggu, proses penambahan stok perlu direviu (Juknis RKO Kemenkes 2024). ").
                                            append("ITOR = Nilai Distribusi / Rerata Persediaan, standar 8-12 kali/tahun. Stok Mati = ada stok tetapi tidak ada pemakaian 3 bulan terakhir, standar 0%. ").
                                            append("Nilai ED/Rusak = Stok Keluar dengan keterangan kadaluarsa/rusak dibanding nilai Stok Akhir, standar 0% (Pudjaningsih 1996, Depkes 2010).").
                                        append("</td>").
                                    append("</tr>");
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;
                        f = new File("IndikatorPengelolaanObat.html");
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
                                        append("<td valign='top' colspan='17' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>INDIKATOR PENGELOLAAN OBAT/BHP/ALKES<br></font>").
                                            append("Bulan Pantau ").append(bulanpantau).append(", Periode Pemakaian ").append(periodeawal).append(" s.d. ").append(periodeakhir).append(", Waktu Tunggu ").append(Math.round(Valid.SetAngka(WaktuTunggu.getText()))).append(" hari<br><br>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Stok Awal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Stok Akhir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pakai 12 Bln</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Bln Pakai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rata2/Bln</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tersedia(Bln)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ED/Rusak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harga Beli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai Distribusi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rerata Persediaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ITOR</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai ED/Rusak</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,12).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,13).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,14).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,16).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='17'><br>").
                                            append(LRekap.getText().replace("<","&lt;")).append("<br><br>").
                                            append("Tersedia(Bln) = Stok Akhir / rata-rata pemakaian per bulan dari 12 bulan terakhir, bulan tanpa pemakaian tidak dihitung. Jika lebih kecil dari Waktu Tunggu, proses penambahan stok perlu direviu (Juknis RKO Kemenkes 2024). ").
                                            append("ITOR = Nilai Distribusi / Rerata Persediaan, standar 8-12 kali/tahun. Stok Mati = ada stok tetapi tidak ada pemakaian 3 bulan terakhir, standar 0%. ").
                                            append("Nilai ED/Rusak = Stok Keluar dengan keterangan kadaluarsa/rusak dibanding nilai Stok Akhir, standar 0% (Pudjaningsih 1996, Depkes 2010).").
                                        append("</td>").
                                    append("</tr>");
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;
                        f = new File("IndikatorPengelolaanObat.wps");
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
                                        append("<td valign='top' colspan='17' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>INDIKATOR PENGELOLAAN OBAT/BHP/ALKES<br></font>").
                                            append("Bulan Pantau ").append(bulanpantau).append(", Periode Pemakaian ").append(periodeawal).append(" s.d. ").append(periodeakhir).append(", Waktu Tunggu ").append(Math.round(Valid.SetAngka(WaktuTunggu.getText()))).append(" hari<br><br>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Stok Awal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Stok Akhir</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pakai 12 Bln</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Bln Pakai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rata2/Bln</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tersedia(Bln)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ED/Rusak</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harga Beli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai Distribusi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rerata Persediaan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ITOR</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nilai ED/Rusak</b></td>").
                                    append("</tr>");
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,12).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,13).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,14).toString()))).append("</td>").
                                            append("<td valign='top' align='right'>").append(tbDokter.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top' align='right'>").append(Valid.SetAngka(Double.parseDouble(tbDokter.getValueAt(i,16).toString()))).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='17'><br>").
                                            append(LRekap.getText().replace("<","&lt;")).append("<br><br>").
                                            append("Tersedia(Bln) = Stok Akhir / rata-rata pemakaian per bulan dari 12 bulan terakhir, bulan tanpa pemakaian tidak dihitung. Jika lebih kecil dari Waktu Tunggu, proses penambahan stok perlu direviu (Juknis RKO Kemenkes 2024). ").
                                            append("ITOR = Nilai Distribusi / Rerata Persediaan, standar 8-12 kali/tahun. Stok Mati = ada stok tetapi tidak ada pemakaian 3 bulan terakhir, standar 0%. ").
                                            append("Nilai ED/Rusak = Stok Keluar dengan keterangan kadaluarsa/rusak dibanding nilai Stok Akhir, standar 0% (Pudjaningsih 1996, Depkes 2010).").
                                        append("</td>").
                                    append("</tr>");
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;
                        f = new File("IndikatorPengelolaanObat.xls");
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
                            "\"Kode Barang\";\"Nama Barang\";\"Satuan\";\"Jenis\";\"Stok Awal\";\"Stok Akhir\";\"Pakai 12 Bln\";\"Bln Pakai\";\"Rata2/Bln\";\"Tersedia(Bln)\";\"Keterangan\";\"ED/Rusak\";\"Harga Beli\";\"Nilai Distribusi\";\"Rerata Persediaan\";\"ITOR\";\"Nilai ED/Rusak\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tbDokter.getValueAt(i,0).toString()).append("\";\"").append(tbDokter.getValueAt(i,1).toString()).append("\";\"").append(tbDokter.getValueAt(i,2).toString()).append("\";\"").
                                        append(tbDokter.getValueAt(i,3).toString()).append("\";\"").append(tbDokter.getValueAt(i,4).toString()).append("\";\"").append(tbDokter.getValueAt(i,5).toString()).append("\";\"").
                                        append(tbDokter.getValueAt(i,6).toString()).append("\";\"").append(tbDokter.getValueAt(i,7).toString()).append("\";\"").append(tbDokter.getValueAt(i,8).toString()).append("\";\"").
                                        append(tbDokter.getValueAt(i,9).toString()).append("\";\"").append(tbDokter.getValueAt(i,10).toString()).append("\";\"").append(tbDokter.getValueAt(i,11).toString()).append("\";\"").
                                        append(tbDokter.getValueAt(i,12).toString()).append("\";\"").append(tbDokter.getValueAt(i,13).toString()).append("\";\"").append(tbDokter.getValueAt(i,14).toString()).append("\";\"").
                                        append(tbDokter.getValueAt(i,15).toString()).append("\";\"").append(tbDokter.getValueAt(i,16).toString()).append("\"\n");
                        }
                        htmlContent.append("\"").append(LRekap.getText()).append("\"\n");
                        f = new File("IndikatorPengelolaanObat.csv");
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
            this.setCursor(Cursor.getDefaultCursor());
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

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            WaktuTunggu.requestFocus();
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
            Valid.pindah(evt, BtnCari, BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        ThnCari.addItemListener(e -> {
            if(e.getStateChange()==java.awt.event.ItemEvent.SELECTED){
                kriteriaberubah=true;
            }
        });

        BlnCari.addItemListener(e -> {
            if(e.getStateChange()==java.awt.event.ItemEvent.SELECTED){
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

    private void ThnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ThnCariKeyPressed
        Valid.pindah(evt, BtnKeluar, BlnCari);
    }//GEN-LAST:event_ThnCariKeyPressed

    private void BlnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BlnCariKeyPressed
        Valid.pindah(evt, ThnCari, WaktuTunggu);
    }//GEN-LAST:event_BlnCariKeyPressed

    private void WaktuTungguKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_WaktuTungguKeyPressed
        Valid.pindah(evt, BlnCari, TCari);
    }//GEN-LAST:event_WaktuTungguKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            InventoryIndikatorPengelolaanObat dialog = new InventoryIndikatorPengelolaanObat(new javax.swing.JFrame(), true);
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
    private widget.ComboBox BlnCari;
    private widget.Button BtnAll;
    private widget.Button BtnCari;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Label LCount;
    private widget.Label LRekap;
    private widget.editorpane LoadHTML;
    private widget.TextBox TCari;
    private widget.ComboBox ThnCari;
    private widget.TextBox WaktuTunggu;
    private widget.InternalFrame internalFrame1;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label19;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        try {
            Valid.tabelKosong(tabMode);
            LocalDate awalbulanpantau=LocalDate.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),Integer.parseInt(BlnCari.getSelectedItem().toString()),1);
            LocalDate awalperiode=awalbulanpantau.minusMonths(12);
            bulanpantau=BlnCari.getSelectedItem().toString()+"-"+ThnCari.getSelectedItem().toString();
            periodeawal=Valid.SetTgl3(awalperiode.toString());
            periodeakhir=Valid.SetTgl3(awalbulanpantau.minusDays(1).toString());

            String filterbatchgudang,filterbatchriwayat;
            if (aktifkanbatch.equals("yes")) {
                filterbatchgudang = "gudangbarang.no_batch<>'' and gudangbarang.no_faktur<>''";
                filterbatchriwayat = "riwayat_barang_medis.no_batch<>'' and riwayat_barang_medis.no_faktur<>''";
            } else {
                filterbatchgudang = "gudangbarang.no_batch='' and gudangbarang.no_faktur=''";
                filterbatchriwayat = "riwayat_barang_medis.no_batch='' and riwayat_barang_medis.no_faktur=''";
            }

            file=new File("./cache/indikatorpengelolaanobat.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            StringBuilder iyembuilder = new StringBuilder();
            ps = koneksi.prepareStatement(
                "select databarang.kode_brng,databarang.nama_brng,kodesatuan.satuan,jenis.nama,databarang.h_beli,IFNULL(stok.stoksaatini,0) as stoksaatini,"+
                "IFNULL(riwayat.ubahawal,0) as ubahawal,IFNULL(riwayat.ubahakhir,0) as ubahakhir,IFNULL(riwayat.rusak,0) as rusak,"+
                "IFNULL(riwayat.pakai0,0) as pakai0,IFNULL(riwayat.pakai1,0) as pakai1,IFNULL(riwayat.pakai2,0) as pakai2,IFNULL(riwayat.pakai3,0) as pakai3,"+
                "IFNULL(riwayat.pakai4,0) as pakai4,IFNULL(riwayat.pakai5,0) as pakai5,IFNULL(riwayat.pakai6,0) as pakai6,IFNULL(riwayat.pakai7,0) as pakai7,"+
                "IFNULL(riwayat.pakai8,0) as pakai8,IFNULL(riwayat.pakai9,0) as pakai9,IFNULL(riwayat.pakai10,0) as pakai10,IFNULL(riwayat.pakai11,0) as pakai11 "+
                "from databarang inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat inner join jenis on databarang.kdjns=jenis.kdjns "+
                "left join ( "+
                "  select gudangbarang.kode_brng,sum(gudangbarang.stok) as stoksaatini from gudangbarang inner join bangsal on gudangbarang.kd_bangsal=bangsal.kd_bangsal "+
                "  where bangsal.status='1' and "+filterbatchgudang+" group by gudangbarang.kode_brng "+
                ") as stok on databarang.kode_brng=stok.kode_brng "+
                "left join ( "+
                "  select bulan.kode_brng,"+
                "  sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai0,sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai1,"+
                "  sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai2,sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai3,"+
                "  sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai4,sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai5,"+
                "  sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai6,sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai7,"+
                "  sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai8,sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai9,"+
                "  sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai10,sum(case when bulan.bulan=? then bulan.pakai else 0 end) as pakai11,"+
                "  sum(bulan.ubah) as ubahawal,sum(case when bulan.bulan>=? then bulan.ubah else 0 end) as ubahakhir,sum(case when bulan.bulan<? then bulan.rusak else 0 end) as rusak from ( "+
                "    select riwayat_barang_medis.kode_brng,date_format(riwayat_barang_medis.tanggal,'%Y%m') as bulan,"+
                "    sum(case when riwayat_barang_medis.posisi in ('Pemberian Obat','Penjualan','Piutang','Resep Pulang','Pengambilan Medis','Stok Pasien Ranap','Retur Pasien','Retur Jual','Retur Piutang') then riwayat_barang_medis.keluar-riwayat_barang_medis.masuk else 0 end) as pakai,0 as rusak,"+
                "    sum(case when bangsal.status='1' and "+filterbatchriwayat+" then riwayat_barang_medis.stok_akhir-riwayat_barang_medis.stok_awal else 0 end) as ubah "+
                "    from riwayat_barang_medis force index(tanggal) left join bangsal on riwayat_barang_medis.kd_bangsal=bangsal.kd_bangsal "+
                "    where riwayat_barang_medis.tanggal>=? group by riwayat_barang_medis.kode_brng,bulan "+
                "    union all "+
                "    select detail_pengeluaran_obat_bhp.kode_brng,date_format(pengeluaran_obat_bhp.tanggal,'%Y%m') as bulan,"+
                "    sum(case when (pengeluaran_obat_bhp.keterangan like '%kadaluarsa%' or pengeluaran_obat_bhp.keterangan like '%kadaluwarsa%' or pengeluaran_obat_bhp.keterangan like '%kedaluarsa%' or pengeluaran_obat_bhp.keterangan like '%kedaluwarsa%' or pengeluaran_obat_bhp.keterangan like '%expire%' or pengeluaran_obat_bhp.keterangan like '%rusak%') then 0 else detail_pengeluaran_obat_bhp.jumlah end) as pakai,"+
                "    sum(case when (pengeluaran_obat_bhp.keterangan like '%kadaluarsa%' or pengeluaran_obat_bhp.keterangan like '%kadaluwarsa%' or pengeluaran_obat_bhp.keterangan like '%kedaluarsa%' or pengeluaran_obat_bhp.keterangan like '%kedaluwarsa%' or pengeluaran_obat_bhp.keterangan like '%expire%' or pengeluaran_obat_bhp.keterangan like '%rusak%') then detail_pengeluaran_obat_bhp.jumlah else 0 end) as rusak,0 as ubah "+
                "    from pengeluaran_obat_bhp inner join detail_pengeluaran_obat_bhp on pengeluaran_obat_bhp.no_keluar=detail_pengeluaran_obat_bhp.no_keluar "+
                "    where pengeluaran_obat_bhp.tanggal>=? group by detail_pengeluaran_obat_bhp.kode_brng,bulan "+
                "  ) as bulan group by bulan.kode_brng "+
                ") as riwayat on databarang.kode_brng=riwayat.kode_brng "+
                "where databarang.status='1' order by databarang.nama_brng"
            );
            try {
                for(i=0;i<12;i++){
                    ps.setString(i+1,awalperiode.plusMonths(i).toString().substring(0,7).replace("-",""));
                }
                ps.setString(13,awalbulanpantau.toString().substring(0,7).replace("-",""));
                ps.setString(14,awalbulanpantau.toString().substring(0,7).replace("-",""));
                ps.setString(15,awalperiode.toString());
                ps.setString(16,awalperiode.toString());
                rs = ps.executeQuery();
                while (rs.next()) {
                    stokawal=rs.getDouble("stoksaatini")-rs.getDouble("ubahawal");
                    if(stokawal<0){
                        stokawal=0;
                    }
                    stokakhir=rs.getDouble("stoksaatini")-rs.getDouble("ubahakhir");
                    if(stokakhir<0){
                        stokakhir=0;
                    }
                    rusak=rs.getDouble("rusak");
                    pakai=0;
                    pakai3=0;
                    bulanpakai=0;
                    for(i=0;i<12;i++){
                        bulan=rs.getDouble("pakai"+i);
                        pakai=pakai+bulan;
                        if(bulan>0){
                            bulanpakai++;
                        }
                        if(i>8){
                            pakai3=pakai3+bulan;
                        }
                    }
                    if(pakai<=0){
                        pakai=0;
                        bulanpakai=0;
                    }
                    if((stokawal>0)||(stokakhir>0)||(pakai>0)||(rusak>0)){
                        iyembuilder.append("{").
                                        append("\"KodeBarang\":\"").append(String.valueOf(rs.getString("kode_brng")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                        append("\"NamaBarang\":\"").append(rs.getString("nama_brng").replaceAll("\"","")).append("\",").
                                        append("\"Satuan\":\"").append(String.valueOf(rs.getString("satuan")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                        append("\"Jenis\":\"").append(String.valueOf(rs.getString("nama")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                        append("\"HargaBeli\":\"").append(rs.getDouble("h_beli")).append("\",").
                                        append("\"StokAwal\":\"").append(stokawal).append("\",").
                                        append("\"StokAkhir\":\"").append(stokakhir).append("\",").
                                        append("\"Pakai\":\"").append(pakai).append("\",").
                                        append("\"BulanPakai\":\"").append(bulanpakai).append("\",").
                                        append("\"Pakai3\":\"").append(pakai3).append("\",").
                                        append("\"Rusak\":\"").append(rusak).append("\"").
                                    append("},");
                    }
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
            fileWriter.write("{\"indikatorpengelolaanobat\":["+iyembuilder+"]}");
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
            Valid.tabelKosong(tabMode);
            keyword=TCari.getText().trim().toLowerCase();
            waktutunggu=Valid.SetAngka(WaktuTunggu.getText())/30;
            jumlahitem=0;
            jumlahstokmati=0;
            jumlahkurang=0;
            totaldistribusi=0;
            totalpersediaan=0;
            totalstokakhir=0;
            totalrusak=0;

            myObj = new FileReader("./cache/indikatorpengelolaanobat.iyem");
            root = mapper.readTree(myObj);
            response = root.path("indikatorpengelolaanobat");
            if(response.isArray()){
                for(JsonNode list:response){
                    hargabeli=list.path("HargaBeli").asDouble();
                    stokawal=list.path("StokAwal").asDouble();
                    stokakhir=list.path("StokAkhir").asDouble();
                    pakai=list.path("Pakai").asDouble();
                    bulanpakai=list.path("BulanPakai").asInt();
                    pakai3=list.path("Pakai3").asDouble();
                    rusak=list.path("Rusak").asDouble();
                    ratapakai=0;
                    tersedia=0;
                    if(bulanpakai>0){
                        ratapakai=pakai/bulanpakai;
                        tersedia=stokakhir/ratapakai;
                    }
                    nilaidistribusi=pakai*hargabeli;
                    reratapersediaan=((stokawal+stokakhir)/2)*hargabeli;
                    keterangan="";
                    if((stokakhir>0)&&(pakai3<=0)){
                        keterangan="Stok Mati";
                        jumlahstokmati++;
                    }else if((bulanpakai>0)&&(tersedia<waktutunggu)){
                        keterangan="Kurang Dari Waktu Tunggu";
                        jumlahkurang++;
                    }
                    jumlahitem++;
                    totaldistribusi=totaldistribusi+nilaidistribusi;
                    totalpersediaan=totalpersediaan+reratapersediaan;
                    totalstokakhir=totalstokakhir+(stokakhir*hargabeli);
                    totalrusak=totalrusak+(rusak*hargabeli);

                    if(keyword.equals("")||list.path("KodeBarang").asText().toLowerCase().contains(keyword)||list.path("NamaBarang").asText().toLowerCase().contains(keyword)||
                            list.path("Jenis").asText().toLowerCase().contains(keyword)||keterangan.toLowerCase().contains(keyword)){
                        tabMode.addRow(new Object[]{
                            list.path("KodeBarang").asText(),list.path("NamaBarang").asText(),list.path("Satuan").asText(),list.path("Jenis").asText(),
                            stokawal,stokakhir,pakai,bulanpakai,Math.round(ratapakai*100)/100.0,bulanpakai>0?""+(Math.round(tersedia*10)/10.0):"-",
                            keterangan,rusak,hargabeli,Math.round(nilaidistribusi),Math.round(reratapersediaan),
                            reratapersediaan>0?""+(Math.round((nilaidistribusi/reratapersediaan)*100)/100.0):"-",Math.round(rusak*hargabeli)
                        });
                    }
                }
            }
            myObj.close();

            itor=totalpersediaan>0?Math.round((totaldistribusi/totalpersediaan)*100)/100.0:0;
            persenstokmati=jumlahitem>0?Math.round(((double)jumlahstokmati/jumlahitem)*10000)/100.0:0;
            persenrusak=totalstokakhir>0?Math.round((totalrusak/totalstokakhir)*10000)/100.0:0;
            LCount.setText(""+tabMode.getRowCount());
            LRekap.setText("Item : "+jumlahitem+", ITOR : "+itor+" kali, Stok Mati : "+persenstokmati+" %, Nilai ED/Rusak : "+persenrusak+" %, Tersedia < Waktu Tunggu : "+jumlahkurang+" item");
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
         BtnPrint.setEnabled(akses.getindikator_pengelolaan_obat());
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
