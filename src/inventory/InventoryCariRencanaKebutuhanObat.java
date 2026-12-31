package inventory;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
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
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariPegawai;

public class InventoryCariRencanaKebutuhanObat extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private double total=0,subtotal=0,nilaiav=0,nilaiae=0,nilaiann=0,nilaibv=0,nilaibe=0,nilaibnn=0,nilaicv=0,nilaice=0,nilaicnn=0;
    private int no=0,i=0,index=0,tahun=0,itemav=0,itemae=0,itemann=0,itembv=0,itembe=0,itembnn=0,itemcv=0,itemce=0,itemcnn=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariPegawai pegawai;
    private File file;
    private FileWriter fileWriter;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode response;
    private FileReader myObj;
    private JsonNode realisasirko,pengajuanrko;
    private int tahunrealisasi=0,tahundiajukan=0;
    private InventoryPengajuanBarangMedis pengajuan;
    private InventorySuratPemesanan suratpemesanan;

    /** Creates new form InventoryCariRencanaKebutuhanObat
     * @param parent
     * @param modal */
    public InventoryCariRencanaKebutuhanObat(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        tabMode=new DefaultTableModel(null,new Object[]{
                "Tanggal","No.Rencana / Barang","Tahun / Rencana","Keterangan / H.Beli","Yang Membuat / Total","ABC","VEN"
            }){
                @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDokter.setModel(tabMode);

        tbDokter.setPreferredScrollableViewportSize(new Dimension(800,800));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 7; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(70);
            }else if(i==1){
                column.setPreferredWidth(350);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setPreferredWidth(140);
            }else if(i==4){
                column.setPreferredWidth(200);
            }else if(i==5){
                column.setPreferredWidth(35);
            }else if(i==6){
                column.setPreferredWidth(35);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());

        NoRencana.setDocument(new batasInput((byte)20).getKata(NoRencana));
        TahunRencana.setDocument(new batasInput((byte)4).getOnlyAngka(TahunRencana));
        KdPeg.setDocument(new batasInput((byte)20).getKata(KdPeg));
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

        LoadHTML = new widget.editorpane();
        jPopupMenu1 = new widget.PopupMenu();
        ppMatriks = new widget.MenuItem();
        ppFormatRKO = new widget.MenuItem();
        ppMonitoring = new widget.MenuItem();
        ppPengajuan = new widget.MenuItem();
        ppPesan = new widget.MenuItem();
        ppHapus = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi1 = new widget.panelisi();
        label11 = new widget.Label();
        Tanggal1 = new widget.Tanggal();
        label12 = new widget.Label();
        Tanggal2 = new widget.Tanggal();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        label9 = new widget.Label();
        LTotal = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi3 = new widget.panelisi();
        label15 = new widget.Label();
        NoRencana = new widget.TextBox();
        label14 = new widget.Label();
        TahunRencana = new widget.TextBox();
        label13 = new widget.Label();
        KdPeg = new widget.TextBox();
        NmPeg = new widget.TextBox();
        btnPetugas = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        ppMatriks.setBackground(new java.awt.Color(255, 255, 254));
        ppMatriks.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppMatriks.setForeground(new java.awt.Color(50, 50, 50));
        ppMatriks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppMatriks.setText("Matriks ABC-VEN");
        ppMatriks.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppMatriks.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppMatriks.setName("ppMatriks"); // NOI18N
        ppMatriks.setPreferredSize(new java.awt.Dimension(200, 25));
        ppMatriks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppMatriksActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppMatriks);

        ppFormatRKO.setBackground(new java.awt.Color(255, 255, 254));
        ppFormatRKO.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppFormatRKO.setForeground(new java.awt.Color(50, 50, 50));
        ppFormatRKO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppFormatRKO.setText("Format RKO Kemenkes");
        ppFormatRKO.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppFormatRKO.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppFormatRKO.setName("ppFormatRKO"); // NOI18N
        ppFormatRKO.setPreferredSize(new java.awt.Dimension(200, 25));
        ppFormatRKO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppFormatRKOActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppFormatRKO);

        ppMonitoring.setBackground(new java.awt.Color(255, 255, 254));
        ppMonitoring.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppMonitoring.setForeground(new java.awt.Color(50, 50, 50));
        ppMonitoring.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppMonitoring.setText("Monitoring Realisasi RKO");
        ppMonitoring.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppMonitoring.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppMonitoring.setName("ppMonitoring"); // NOI18N
        ppMonitoring.setPreferredSize(new java.awt.Dimension(200, 25));
        ppMonitoring.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppMonitoringActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppMonitoring);

        ppPengajuan.setBackground(new java.awt.Color(255, 255, 254));
        ppPengajuan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppPengajuan.setForeground(new java.awt.Color(50, 50, 50));
        ppPengajuan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppPengajuan.setText("Buat Pengajuan Barang Medis");
        ppPengajuan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppPengajuan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppPengajuan.setName("ppPengajuan"); // NOI18N
        ppPengajuan.setPreferredSize(new java.awt.Dimension(200, 25));
        ppPengajuan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppPengajuanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppPengajuan);

        ppPesan.setBackground(new java.awt.Color(255, 255, 254));
        ppPesan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppPesan.setForeground(new java.awt.Color(50, 50, 50));
        ppPesan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppPesan.setText("Buat Surat Pemesanan Medis");
        ppPesan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppPesan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppPesan.setName("ppPesan"); // NOI18N
        ppPesan.setPreferredSize(new java.awt.Dimension(200, 25));
        ppPesan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppPesanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppPesan);

        ppHapus.setBackground(new java.awt.Color(255, 255, 254));
        ppHapus.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppHapus.setForeground(new java.awt.Color(50, 50, 50));
        ppHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppHapus.setText("Hapus Rencana Kebutuhan");
        ppHapus.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppHapus.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppHapus.setName("ppHapus"); // NOI18N
        ppHapus.setPreferredSize(new java.awt.Dimension(200, 25));
        ppHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppHapusActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppHapus);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Rencana Kebutuhan Obat/Alkes/BHP Medis ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setComponentPopupMenu(jPopupMenu1);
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
        tbDokter.setToolTipText("<html>Klik kanan pada baris nomor rencana untuk menghapus rencana atau menampilkan Matriks ABC-VEN.<br>Kolom ABC dan VEN pada baris barang menunjukkan kelas barang saat rencana disimpan.</html>");
        tbDokter.setComponentPopupMenu(jPopupMenu1);
        tbDokter.setName("tbDokter"); // NOI18N
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 43));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(55, 23));
        panelisi1.add(label11);

        Tanggal1.setDisplayFormat("dd-MM-yyyy");
        Tanggal1.setName("Tanggal1"); // NOI18N
        Tanggal1.setPreferredSize(new java.awt.Dimension(90, 23));
        Tanggal1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal1KeyPressed(evt);
            }
        });
        panelisi1.add(Tanggal1);

        label12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label12.setText("s.d.");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(27, 23));
        panelisi1.add(label12);

        Tanggal2.setDisplayFormat("dd-MM-yyyy");
        Tanggal2.setName("Tanggal2"); // NOI18N
        Tanggal2.setPreferredSize(new java.awt.Dimension(90, 23));
        Tanggal2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tanggal2KeyPressed(evt);
            }
        });
        panelisi1.add(Tanggal2);

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(155, 23));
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

        label9.setText("Total :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(40, 23));
        panelisi1.add(label9);

        LTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LTotal.setText("0");
        LTotal.setName("LTotal"); // NOI18N
        LTotal.setPreferredSize(new java.awt.Dimension(110, 23));
        panelisi1.add(LTotal);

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
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 43));
        panelisi3.setLayout(null);

        label15.setText("No.Rencana :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(60, 23));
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
        NoRencana.setBounds(84, 10, 150, 23);

        label14.setText("Tahun :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label14);
        label14.setBounds(232, 10, 80, 23);

        TahunRencana.setName("TahunRencana"); // NOI18N
        TahunRencana.setPreferredSize(new java.awt.Dimension(60, 23));
        TahunRencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TahunRencanaKeyPressed(evt);
            }
        });
        panelisi3.add(TahunRencana);
        TahunRencana.setBounds(316, 10, 60, 23);

        label13.setText("Pegawai :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label13);
        label13.setBounds(360, 10, 106, 23);

        KdPeg.setName("KdPeg"); // NOI18N
        KdPeg.setPreferredSize(new java.awt.Dimension(80, 23));
        KdPeg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdPegKeyPressed(evt);
            }
        });
        panelisi3.add(KdPeg);
        KdPeg.setBounds(470, 10, 80, 23);

        NmPeg.setEditable(false);
        NmPeg.setName("NmPeg"); // NOI18N
        NmPeg.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(NmPeg);
        NmPeg.setBounds(553, 10, 201, 23);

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
        btnPetugas.setBounds(757, 10, 28, 23);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ppMatriksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppMatriksActionPerformed
        if(tbDokter.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu...!!!!");
        }else if(tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih baris nomor rencana terlebih dahulu...!!!!");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try{
                String norencana=tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString();
                itemav=0;itemae=0;itemann=0;itembv=0;itembe=0;itembnn=0;itemcv=0;itemce=0;itemcnn=0;
                nilaiav=0;nilaiae=0;nilaiann=0;nilaibv=0;nilaibe=0;nilaibnn=0;nilaicv=0;nilaice=0;nilaicnn=0;
                myObj = new FileReader("./cache/carirencanakebutuhanobat.iyem");
                root = mapper.readTree(myObj);
                response = root.path("carirencanakebutuhanobat");
                if(response.isArray()){
                    for(JsonNode list:response){
                        if(list.path("NoRencana").asText().equals(norencana)){
                            switch (list.path("ABC").asText()+list.path("VEN").asText()) {
                                case "AV":
                                    itemav++;
                                    nilaiav=nilaiav+list.path("Total").asDouble();
                                    break;
                                case "AE":
                                    itemae++;
                                    nilaiae=nilaiae+list.path("Total").asDouble();
                                    break;
                                case "AN":
                                    itemann++;
                                    nilaiann=nilaiann+list.path("Total").asDouble();
                                    break;
                                case "BV":
                                    itembv++;
                                    nilaibv=nilaibv+list.path("Total").asDouble();
                                    break;
                                case "BE":
                                    itembe++;
                                    nilaibe=nilaibe+list.path("Total").asDouble();
                                    break;
                                case "BN":
                                    itembnn++;
                                    nilaibnn=nilaibnn+list.path("Total").asDouble();
                                    break;
                                case "CV":
                                    itemcv++;
                                    nilaicv=nilaicv+list.path("Total").asDouble();
                                    break;
                                case "CE":
                                    itemce++;
                                    nilaice=nilaice+list.path("Total").asDouble();
                                    break;
                                case "CN":
                                    itemcnn++;
                                    nilaicnn=nilaicnn+list.path("Total").asDouble();
                                    break;
                            }
                        }
                    }
                }
                myObj.close();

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

                StringBuilder htmlContent = new StringBuilder();
                htmlContent.append("<tr class='isi2'>").
                                append("<td valign='top' colspan='5' align='center'>").
                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                    append("<font size='2' face='Tahoma'>MATRIKS ABC-VEN RENCANA KEBUTUHAN OBAT/ALKES/BHP MEDIS<br></font>").
                                    append("No.Rencana : ").append(tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString()).append(", Tahun : ").append(tbDokter.getValueAt(tbDokter.getSelectedRow(),2).toString()).append("<br><br>").
                                append("</td>").
                            append("</tr>").
                            append("<tr class='isi'>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelas ABC / VEN</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>V (Vital)</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>E (Esensial)</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>N (Non Esensial)</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                            append("</tr>").
                            append("<tr class='isi'>").
                                append("<td valign='middle' align='center'><b>A</b></td>").
                                        append("<td valign='middle' align='center'>").append(itemav).append(" item<br>").append(Valid.SetAngka(nilaiav)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemae).append(" item<br>").append(Valid.SetAngka(nilaiae)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemann).append(" item<br>").append(Valid.SetAngka(nilaiann)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemav+itemae+itemann).append(" item<br>").append(Valid.SetAngka(nilaiav+nilaiae+nilaiann)).append("</td>").
                            append("</tr>").
                            append("<tr class='isi'>").
                                append("<td valign='middle' align='center'><b>B</b></td>").
                                        append("<td valign='middle' align='center'>").append(itembv).append(" item<br>").append(Valid.SetAngka(nilaibv)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itembe).append(" item<br>").append(Valid.SetAngka(nilaibe)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itembnn).append(" item<br>").append(Valid.SetAngka(nilaibnn)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itembv+itembe+itembnn).append(" item<br>").append(Valid.SetAngka(nilaibv+nilaibe+nilaibnn)).append("</td>").
                            append("</tr>").
                            append("<tr class='isi'>").
                                append("<td valign='middle' align='center'><b>C</b></td>").
                                        append("<td valign='middle' align='center'>").append(itemcv).append(" item<br>").append(Valid.SetAngka(nilaicv)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemce).append(" item<br>").append(Valid.SetAngka(nilaice)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemcnn).append(" item<br>").append(Valid.SetAngka(nilaicnn)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemcv+itemce+itemcnn).append(" item<br>").append(Valid.SetAngka(nilaicv+nilaice+nilaicnn)).append("</td>").
                            append("</tr>").
                            append("<tr class='isi'>").
                                append("<td valign='middle' align='center'><b>Total</b></td>").
                                        append("<td valign='middle' align='center'>").append(itemav+itembv+itemcv).append(" item<br>").append(Valid.SetAngka(nilaiav+nilaibv+nilaicv)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemae+itembe+itemce).append(" item<br>").append(Valid.SetAngka(nilaiae+nilaibe+nilaice)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemann+itembnn+itemcnn).append(" item<br>").append(Valid.SetAngka(nilaiann+nilaibnn+nilaicnn)).append("</td>").
                                        append("<td valign='middle' align='center'>").append(itemav+itemae+itemann+itembv+itembe+itembnn+itemcv+itemce+itemcnn).append(" item<br>").append(Valid.SetAngka(nilaiav+nilaiae+nilaiann+nilaibv+nilaibe+nilaibnn+nilaicv+nilaice+nilaicnn)).append("</td>").
                            append("</tr>").
                            append("<tr class='isi2'>").
                                append("<td valign='top' colspan='5'><br>").
                                    append("Kelas ABC : A = akumulasi 70% pertama nilai pakai, B = 71% - 90%, C = 91% - 100%.<br>").
                                    append("VEN : V = Vital (menyelamatkan jiwa), E = Esensial, N = Non Esensial.<br>").
                                    append("PUT (Juknis RKO Kemenkes) : Prioritas = AV, BV, CV harus diadakan, Utama = AE, BE, CE prioritas kedua, Tambahan = AN, BN, CN dialokasikan setelah Prioritas dan Utama terpenuhi.<br>").
                                    append("Bila anggaran tidak mencukupi (Pedoman RKO Rumah Sakit), pengurangan dimulai dari CN, BN, AN, lalu CE, BE, AE.").
                                append("</td>").
                            append("</tr>");
                
                LoadHTML.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>"
                );
                htmlContent=null;

                File f = new File("MatriksABCVENRencanaKebutuhanObat.html");
                BufferedWriter bw = new BufferedWriter(new FileWriter(f));
                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                );
                bw.close();
                LoadHTML.setText("");
                Desktop.getDesktop().browse(f.toURI());
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                response = null;
                root = null;
            }
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_ppMatriksActionPerformed

    private void ppFormatRKOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppFormatRKOActionPerformed
        if(tbDokter.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu...!!!!");
        }else if(tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih baris nomor rencana terlebih dahulu...!!!!");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try{
                String norencana=tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString();
                tahun=Integer.parseInt(tbDokter.getValueAt(tbDokter.getSelectedRow(),2).toString());
                StringBuilder htmlContent = new StringBuilder();
                htmlContent.append("<tr class='isi2'>").
                                append("<td valign='top' colspan='18' align='center'>").
                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                    append("<font size='2' face='Tahoma'>RENCANA KEBUTUHAN OBAT TAHUN ").append(tahun).append("<br></font>").
                                    append("No.Rencana : ").append(tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString()).append("<br><br>").
                                append("</td>").
                            append("</tr>").
                            append("<tr class='isi'>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Obat</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>A<br>Sisa Stok per 31 Desember ").append(tahun-2).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>B<br>Prediksi Pengadaan ").append(tahun-1).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>C<br>Pemakaian Rata-rata per Bulan Selama ").append(tahun-2).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>D<br>Kategori A/B/C</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>E<br>Kategori V/E/N</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>F<br>Kategori Obat Sesuai VEN-ABC</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>G<br>Kategori PUT</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>H<br>Persentase Buffer Stock</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>I<br>Prediksi Sisa Stok 31 Des ").append(tahun-1).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>J<br>Jumlah Kebutuhan ").append(tahun).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>K<br>Rencana Kebutuhan ").append(tahun).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>L<br>Rencana Pengadaan ").append(tahun).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>M<br>Rencana Pengadaan ").append(tahun-1).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>N<br>Realisasi Pengadaan ").append(tahun-2).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>O<br>Keterangan</b></td>").
                            append("</tr>");
                myObj = new FileReader("./cache/carirencanakebutuhanobat.iyem");
                root = mapper.readTree(myObj);
                response = root.path("carirencanakebutuhanobat");
                if(response.isArray()){
                    no=1;
                    for(JsonNode list:response){
                        if(list.path("NoRencana").asText().equals(norencana)){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' align='center'>").append(no).append("</td>").
                                            append("<td valign='top'>").append(list.path("NamaBarang").asText()).append("</td>").
                                            append("<td valign='top'>").append(list.path("Satuan").asText()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("SisaStok").asDouble()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("PrediksiPengadaan").asDouble()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("PemakaianRata").asDouble()).append("</td>").
                                            append("<td valign='top' align='center'>").append(list.path("ABC").asText()).append("</td>").
                                            append("<td valign='top' align='center'>").append(list.path("VEN").asText()).append("</td>").
                                            append("<td valign='top' align='center'>").append(list.path("ABC").asText()).append(list.path("VEN").asText()).append("</td>").
                                            append("<td valign='top' align='center'>").append(list.path("VEN").asText().equals("V")?"P":(list.path("VEN").asText().equals("E")?"U":"T")).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("PersenBuffer").asDouble()).append("%</td>").
                                            append("<td valign='top' align='right'>").append(list.path("PrediksiSisa").asDouble()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("JumlahKebutuhan").asDouble()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("RencanaKebutuhan").asDouble()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("RencanaPengadaan").asDouble()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("RencanaPengadaanLalu").asDouble()).append("</td>").
                                            append("<td valign='top' align='right'>").append(list.path("RealisasiPengadaan").asDouble()).append("</td>").
                                            append("<td valign='top'>").append(list.path("Keterangan").asText()).append("</td>").
                                        append("</tr>");
                            no++;
                        }
                    }
                }
                myObj.close();

                File g = new File("file2.css");
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                    ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"
                );
                bg.close();

                LoadHTML.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>"
                );
                htmlContent=null;

                File f = new File("FormatRencanaKebutuhanObat.xls");
                BufferedWriter bw = new BufferedWriter(new FileWriter(f));
                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                );
                bw.close();
                LoadHTML.setText("");
                Valid.panggilUrl2(f.toString());
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                response = null;
                root = null;
            }
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_ppFormatRKOActionPerformed

    private void ppMonitoringActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppMonitoringActionPerformed
        if(tbDokter.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu...!!!!");
        }else if(tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih baris nomor rencana terlebih dahulu...!!!!");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try{
                String norencana=tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString();
                tahun=Integer.parseInt(tbDokter.getValueAt(tbDokter.getSelectedRow(),2).toString());
                double rencana,realisasi,persen,nilairencana=0,nilairealisasi=0;
                JsonNode tw;
                int itemmemenuhi=0,itemkurang=0,itemlebih=0,itemp=0,itempmemenuhi=0,itemu=0,itemumemenuhi=0,itemt=0,itemtmemenuhi=0;
                String put,penilaian;
                StringBuilder htmlContent = new StringBuilder();
                tahunrealisasi=0;
                realisasi(tahun);
                myObj = new FileReader("./cache/carirencanakebutuhanobat.iyem");
                root = mapper.readTree(myObj);
                response = root.path("carirencanakebutuhanobat");
                if(response.isArray()){
                    no=1;
                    for(String ven:new String[]{"V","E","N"}){
                        for(JsonNode list:response){
                            if(list.path("NoRencana").asText().equals(norencana)&&list.path("VEN").asText().equals(ven)){
                                rencana=list.path("RencanaPengadaan").asDouble();
                                tw=realisasirko.path(list.path("KodeBarang").asText());
                                realisasi=tw.path("TW1").asDouble()+tw.path("TW2").asDouble()+tw.path("TW3").asDouble()+tw.path("TW4").asDouble();
                                persen=Math.round((realisasi/rencana)*10000)/100.0;
                                nilairencana=nilairencana+(rencana*list.path("HBeli").asDouble());
                                nilairealisasi=nilairealisasi+(realisasi*list.path("HBeli").asDouble());
                                if(persen<50){
                                    penilaian="Tidak Memenuhi (&lt; 50%)";
                                    itemkurang++;
                                }else if(persen>150){
                                    penilaian="Tidak Memenuhi (&gt; 150%)";
                                    itemlebih++;
                                }else{
                                    penilaian="Memenuhi";
                                    itemmemenuhi++;
                                }
                                switch (list.path("VEN").asText()) {
                                    case "V":
                                        put="P";
                                        itemp++;
                                        if(penilaian.equals("Memenuhi")){
                                            itempmemenuhi++;
                                        }
                                        break;
                                    case "E":
                                        put="U";
                                        itemu++;
                                        if(penilaian.equals("Memenuhi")){
                                            itemumemenuhi++;
                                        }
                                        break;
                                    default:
                                        put="T";
                                        itemt++;
                                        if(penilaian.equals("Memenuhi")){
                                            itemtmemenuhi++;
                                        }
                                        break;
                                }
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' align='center'>").append(no).append("</td>").
                                                append("<td valign='top'>").append(list.path("NamaBarang").asText()).append("</td>").
                                                append("<td valign='top'>").append(list.path("Satuan").asText()).append("</td>").
                                                append("<td valign='top' align='center'>").append(list.path("ABC").asText()).append(list.path("VEN").asText()).append("</td>").
                                                append("<td valign='top' align='center'>").append(put).append("</td>").
                                                append("<td valign='top' align='right'>").append(rencana).append("</td>").
                                                append("<td valign='top' align='right'>").append(tw.path("TW1").asDouble()).append("</td>").
                                                append("<td valign='top' align='right'>").append(tw.path("TW2").asDouble()).append("</td>").
                                                append("<td valign='top' align='right'>").append(tw.path("TW3").asDouble()).append("</td>").
                                                append("<td valign='top' align='right'>").append(tw.path("TW4").asDouble()).append("</td>").
                                                append("<td valign='top' align='right'>").append(realisasi).append("</td>").
                                                append("<td valign='top' align='right'>").append(persen).append(" %</td>").
                                                append("<td valign='top'>").append(penilaian).append("</td>").
                                            append("</tr>");
                                no++;
                            }
                        }
                    }
                }
                myObj.close();
                
                htmlContent.insert(0,new StringBuilder().
                            append("<tr class='isi2'>").
                                append("<td valign='top' colspan='13' align='center'>").
                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                    append("<font size='2' face='Tahoma'>MONITORING REALISASI PENGADAAN TERHADAP RKO TAHUN ").append(tahun).append("<br></font>").
                                    append("No.Rencana : ").append(tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString()).
                                    append(", Realisasi s.d. ").append(tahun==LocalDate.now().getYear()?Valid.SetTgl3(LocalDate.now().toString()):"31-12-"+tahun).append("<br><br>").
                                append("</td>").
                            append("</tr>").
                            append("<tr class='isi'>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Obat</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Satuan</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ABC-VEN</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>PUT</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rencana Pengadaan ").append(tahun).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Realisasi TW I<br>(Jan-Mar)</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Realisasi TW II<br>(Apr-Jun)</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Realisasi TW III<br>(Jul-Sep)</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Realisasi TW IV<br>(Okt-Des)</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah Realisasi ").append(tahun).append("</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>% Realisasi</b></td>").
                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Penilaian</b></td>").
                            append("</tr>")).
                            append("<tr class='isi2'>").
                                append("<td valign='top' colspan='13'><br>").
                                    append("Jumlah item : ").append(no-1).append(", Memenuhi : ").append(itemmemenuhi).append(", Tidak Memenuhi &lt; 50% : ").append(itemkurang).append(", Tidak Memenuhi &gt; 150% : ").append(itemlebih).append("<br>").
                                    append("Prioritas (V) memenuhi : ").append(itempmemenuhi).append(" dari ").append(itemp).append(" item, Utama (E) memenuhi : ").append(itemumemenuhi).append(" dari ").append(itemu).append(" item, Tambahan (N) memenuhi : ").append(itemtmemenuhi).append(" dari ").append(itemt).append(" item<br>").
                                    append("Nilai Rencana Pengadaan : ").append(Valid.SetAngka(nilairencana)).append(", Nilai Realisasi (H.Beli rencana) : ").append(Valid.SetAngka(nilairealisasi)).append(", Persentase Nilai : ").append(nilairencana>0?Math.round((nilairealisasi/nilairencana)*10000)/100.0:0).append(" %<br><br>").
                                    append("Realisasi Pengadaan terhadap RKO (Juknis RKO Kemenkes 2024) = Jumlah Realisasi Pengadaan tahun T / Jumlah Rencana Pengadaan tahun T x 100%. ").
                                    append("Realisasi diambil dari Penerimaan dan Pengadaan barang medis. 50% - 150% = Memenuhi, &lt; 50% atau &gt; 150% = Tidak Memenuhi, RKO perlu ditinjau. ").
                                    append("Analisis dilakukan setiap triwulan (April, Juli, Oktober) dan akhir Desember.").
                                append("</td>").
                            append("</tr>");
                
                File g = new File("file2.css");
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                    ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                    ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"
                );
                bg.close();
                
                LoadHTML.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>"
                );
                htmlContent=null;

                File f = new File("MonitoringRealisasiRKO.html");
                BufferedWriter bw = new BufferedWriter(new FileWriter(f));
                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                );
                bw.close();
                LoadHTML.setText("");
                Desktop.getDesktop().browse(f.toURI());
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
                JOptionPane.showMessageDialog(null,"Maaf, gagal menampilkan monitoring realisasi. Silahkan coba lagi...!!!!");
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                response = null;
                root = null;
                realisasirko=null;
            }
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_ppMonitoringActionPerformed

    private void ppPengajuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppPengajuanActionPerformed
        if(tbDokter.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu...!!!!");
        }else if(tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih baris nomor rencana terlebih dahulu...!!!!");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            if (pengajuan == null || !pengajuan.isDisplayable()) {
                pengajuan=new InventoryPengajuanBarangMedis(null,false);
                pengajuan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                pengajuan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        pengajuan=null;
                        tahundiajukan=0;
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
                tahun=Integer.parseInt(tbDokter.getValueAt(tbDokter.getSelectedRow(),2).toString());
                pengajuan.isCek();
                Valid.tabelKosong(pengajuan.tabMode());
                boolean berhasil=false;
                try {
                    double sisarencana,isibarang,jumlahpengajuan;
                    JsonNode tw,diproses;
                    String norencana=tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString();
                    realisasi(tahun);
                    diajukan(tahun);
                    myObj = new FileReader("./cache/carirencanakebutuhanobat.iyem");
                    root = mapper.readTree(myObj);
                    response = root.path("carirencanakebutuhanobat");
                    if(response.isArray()){
                        for(String ven:new String[]{"V","E","N"}){
                            for(JsonNode list:response){
                                if(list.path("NoRencana").asText().equals(norencana)&&list.path("VEN").asText().equals(ven)){
                                    tw=realisasirko.path(list.path("KodeBarang").asText());
                                    diproses=pengajuanrko.path(list.path("KodeBarang").asText());
                                    sisarencana=list.path("RencanaPengadaan").asDouble()-Math.max(tw.path("TW1").asDouble()+tw.path("TW2").asDouble()+tw.path("TW3").asDouble()+tw.path("TW4").asDouble(),
                                            Math.max(diproses.path("Jumlah").asDouble(),diproses.path("Pesan").asDouble()));
                                    if(sisarencana>0){
                                        isibarang=list.path("Isi").asDouble();
                                        if(isibarang>0){
                                            jumlahpengajuan=Math.ceil(sisarencana/isibarang);
                                        }else{
                                            jumlahpengajuan=Math.ceil(sisarencana);
                                            isibarang=1;
                                        }
                                        pengajuan.tabMode().addRow(new Object[]{
                                            ""+(long)jumlahpengajuan,list.path("KodeSatBesar").asText(),list.path("KodeBarang").asText(),list.path("NamaBarang").asText(),list.path("KodeSat").asText(),
                                            list.path("Jenis").asText(),list.path("Kategori").asText(),list.path("Golongan").asText(),list.path("HBeliBesar").asDouble(),jumlahpengajuan*list.path("HBeliBesar").asDouble(),
                                            jumlahpengajuan*isibarang,isibarang,1.0
                                        });
                                    }
                                }
                            }
                        }
                    }
                    myObj.close();
                    berhasil=true;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                } finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    response = null;
                    root = null;
                    realisasirko=null;
                    pengajuanrko=null;
                }
                this.setCursor(Cursor.getDefaultCursor());
                if(berhasil==false){
                    pengajuan.dispose();
                    pengajuan=null;
                    JOptionPane.showMessageDialog(null,"Maaf, gagal mengambil data realisasi dan pengajuan. Silahkan coba lagi...!!!!");
                }else if(pengajuan.tabMode().getRowCount()==0){
                    pengajuan.dispose();
                    pengajuan=null;
                    JOptionPane.showMessageDialog(null,"Rencana pengadaan pada RKO ini sudah diajukan, dipesan atau terealisasi semua...!!!!");
                }else{
                    pengajuan.panggilgetData();
                    pengajuan.setVisible(true);
                }
            }
        }
    }//GEN-LAST:event_ppPengajuanActionPerformed

    private void ppPesanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppPesanActionPerformed
        if(tbDokter.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu...!!!!");
        }else if(tbDokter.getValueAt(tbDokter.getSelectedRow(),0).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih baris nomor rencana terlebih dahulu...!!!!");
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }else{
            if (suratpemesanan == null || !suratpemesanan.isDisplayable()) {
                suratpemesanan=new InventorySuratPemesanan(null,false);
                suratpemesanan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                suratpemesanan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        suratpemesanan=null;
                        tahundiajukan=0;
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
                tahun=Integer.parseInt(tbDokter.getValueAt(tbDokter.getSelectedRow(),2).toString());
                suratpemesanan.isCek();
                Valid.tabelKosong(suratpemesanan.tabMode());
                boolean berhasil=false;
                try {
                    double sisarencana,isibarang,jumlahpesan;
                    JsonNode tw,diproses;
                    String norencana=tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString();
                    realisasi(tahun);
                    diajukan(tahun);
                    myObj = new FileReader("./cache/carirencanakebutuhanobat.iyem");
                    root = mapper.readTree(myObj);
                    response = root.path("carirencanakebutuhanobat");
                    if(response.isArray()){
                        for(String ven:new String[]{"V","E","N"}){
                            for(JsonNode list:response){
                                if(list.path("NoRencana").asText().equals(norencana)&&list.path("VEN").asText().equals(ven)){
                                    tw=realisasirko.path(list.path("KodeBarang").asText());
                                    diproses=pengajuanrko.path(list.path("KodeBarang").asText());
                                    sisarencana=list.path("RencanaPengadaan").asDouble()-Math.max(tw.path("TW1").asDouble()+tw.path("TW2").asDouble()+tw.path("TW3").asDouble()+tw.path("TW4").asDouble(),
                                            Math.max(diproses.path("Jumlah").asDouble(),diproses.path("Pesan").asDouble()));
                                    if(sisarencana>0){
                                        isibarang=list.path("Isi").asDouble();
                                        if(isibarang>0){
                                            jumlahpesan=Math.ceil(sisarencana/isibarang);
                                        }else{
                                            jumlahpesan=Math.ceil(sisarencana);
                                            isibarang=1;
                                        }
                                        suratpemesanan.tabMode().addRow(new Object[]{
                                            jumlahpesan,list.path("KodeSatBesar").asText(),list.path("KodeBarang").asText(),list.path("NamaBarang").asText(),list.path("KodeSat").asText(),
                                            list.path("HBeliBesar").asDouble(),jumlahpesan*list.path("HBeliBesar").asDouble(),0,0,jumlahpesan*list.path("HBeliBesar").asDouble(),
                                            jumlahpesan*isibarang,isibarang,1
                                        });
                                    }
                                }
                            }
                        }
                    }
                    myObj.close();
                    berhasil=true;
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                } finally {
                    if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                    response = null;
                    root = null;
                    realisasirko=null;
                    pengajuanrko=null;
                }
                this.setCursor(Cursor.getDefaultCursor());
                if(berhasil==false){
                    suratpemesanan.dispose();
                    suratpemesanan=null;
                    JOptionPane.showMessageDialog(null,"Maaf, gagal mengambil data realisasi dan pengajuan. Silahkan coba lagi...!!!!");
                }else if(suratpemesanan.tabMode().getRowCount()==0){
                    suratpemesanan.dispose();
                    suratpemesanan=null;
                    JOptionPane.showMessageDialog(null,"Rencana pengadaan pada RKO ini sudah diajukan, dipesan atau terealisasi semua...!!!!");
                }else{
                    suratpemesanan.panggilgetData();
                    suratpemesanan.setVisible(true);
                }
            }
        }
    }//GEN-LAST:event_ppPesanActionPerformed

    private void ppHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppHapusActionPerformed
        if(tbDokter.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu...!!!!");
        }else if(Sequel.cariInteger("select count(rencana_kebutuhan_obat.no_rencana) from rencana_kebutuhan_obat where rencana_kebutuhan_obat.no_rencana=?",tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString().trim())==0){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih baris nomor rencana terlebih dahulu...!!!!");
        }else{
            int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, yakin mau menghapus rencana "+tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString()+"..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                Sequel.queryu("delete from rencana_kebutuhan_obat where rencana_kebutuhan_obat.no_rencana=?",tbDokter.getValueAt(tbDokter.getSelectedRow(),1).toString().trim());
                runBackground(() ->tampil());
            }
        }
    }//GEN-LAST:event_ppHapusActionPerformed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Tanggal2.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDokter.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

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

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        NoRencana.setText("");
        TahunRencana.setText("");
        KdPeg.setText("");
        NmPeg.setText("");
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            TCari.requestFocus();
        }else if(tabMode.getRowCount()!=0){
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
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='7' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA RENCANA KEBUTUHAN OBAT/ALKES/BHP MEDIS<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rencana / Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tahun / Rencana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan / H.Beli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Yang Membuat / Total</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ABC</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>VEN</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top' colspan='4' align='right'><b>Total :</b></td>").
                                        append("<td valign='top'><b>").append(LTotal.getText()).append("</b></td>").
                                        append("<td valign='top' colspan='2'></td>").
                                    append("</tr>");
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataRencanaKebutuhanObatAlkesBHPMedis.html");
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
                                        append("<td valign='top' colspan='7' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA RENCANA KEBUTUHAN OBAT/ALKES/BHP MEDIS<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rencana / Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tahun / Rencana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan / H.Beli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Yang Membuat / Total</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ABC</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>VEN</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top' colspan='4' align='right'><b>Total :</b></td>").
                                        append("<td valign='top'><b>").append(LTotal.getText()).append("</b></td>").
                                        append("<td valign='top' colspan='2'></td>").
                                    append("</tr>");
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataRencanaKebutuhanObatAlkesBHPMedis.wps");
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
                                        append("<td valign='top' colspan='7' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA RENCANA KEBUTUHAN OBAT/ALKES/BHP MEDIS<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rencana / Barang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tahun / Rencana</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan / H.Beli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Yang Membuat / Total</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ABC</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>VEN</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                        append("</tr>");
                        }
                        htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top' colspan='4' align='right'><b>Total :</b></td>").
                                        append("<td valign='top'><b>").append(LTotal.getText()).append("</b></td>").
                                        append("<td valign='top' colspan='2'></td>").
                                    append("</tr>");
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataRencanaKebutuhanObatAlkesBHPMedis.xls");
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
                            "\"Tanggal\";\"No.Rencana / Barang\";\"Tahun / Rencana\";\"Keterangan / H.Beli\";\"Yang Membuat / Total\";\"ABC\";\"VEN\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbDokter.getValueAt(i,0).toString()).append("\";\"").append(tbDokter.getValueAt(i,1).toString()).append("\";\"").append(tbDokter.getValueAt(i,2).toString()).append("\";\"").append(tbDokter.getValueAt(i,3).toString()).append("\";\"").append(tbDokter.getValueAt(i,4).toString()).append("\";\"").append(tbDokter.getValueAt(i,5).toString()).append("\";\"").append(tbDokter.getValueAt(i,6).toString()).append("\"\n");
                        }
                        htmlContent.append("\"\";\"\";\"\";\"Total :\";\"").append(LTotal.getText()).append("\";\"\";\"\"\n");
                        f = new File("DataRencanaKebutuhanObatAlkesBHPMedis.csv");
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
            Valid.pindah(evt,BtnAll,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{
            Valid.pindah(evt,BtnPrint,NoRencana);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void NoRencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoRencanaKeyPressed
        Valid.pindah(evt,BtnKeluar,TahunRencana);
    }//GEN-LAST:event_NoRencanaKeyPressed

    private void Tanggal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal1KeyPressed
        Valid.pindah2(evt,KdPeg,Tanggal2);
    }//GEN-LAST:event_Tanggal1KeyPressed

    private void Tanggal2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tanggal2KeyPressed
        Valid.pindah2(evt,Tanggal1,TCari);
    }//GEN-LAST:event_Tanggal2KeyPressed

    private void TahunRencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TahunRencanaKeyPressed
        Valid.pindah(evt,NoRencana,KdPeg);
    }//GEN-LAST:event_TahunRencanaKeyPressed

    private void KdPegKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdPegKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            NmPeg.setText(Sequel.CariPegawai(KdPeg.getText()));
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            TahunRencana.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Tanggal1.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnPetugasActionPerformed(null);
        }
    }//GEN-LAST:event_KdPegKeyPressed

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KdPeg.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NmPeg.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                    }
                    KdPeg.requestFocus();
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
            InventoryCariRencanaKebutuhanObat dialog = new InventoryCariRencanaKebutuhanObat(new javax.swing.JFrame(), true);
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
    private widget.TextBox KdPeg;
    private widget.Label LTotal;
    private widget.editorpane LoadHTML;
    private widget.TextBox NmPeg;
    private widget.TextBox NoRencana;
    private widget.TextBox TCari;
    private widget.TextBox TahunRencana;
    private widget.Tanggal Tanggal1;
    private widget.Tanggal Tanggal2;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.PopupMenu jPopupMenu1;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private widget.MenuItem ppFormatRKO;
    private widget.MenuItem ppHapus;
    private widget.MenuItem ppMatriks;
    private widget.MenuItem ppMonitoring;
    private widget.MenuItem ppPengajuan;
    private widget.MenuItem ppPesan;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        tahunrealisasi=0;
        tahundiajukan=0;
        try{
            ps=koneksi.prepareStatement(
                "select rencana_kebutuhan_obat.tanggal,rencana_kebutuhan_obat.no_rencana,rencana_kebutuhan_obat.tahun_rencana,"+
                "rencana_kebutuhan_obat.keterangan,rencana_kebutuhan_obat.nip,pegawai.nama from rencana_kebutuhan_obat "+
                "inner join pegawai on rencana_kebutuhan_obat.nip=pegawai.nik where rencana_kebutuhan_obat.tanggal between ? and ? "+
                (NoRencana.getText().trim().equals("")?"":"and rencana_kebutuhan_obat.no_rencana like ? ")+
                (TahunRencana.getText().trim().equals("")?"":"and rencana_kebutuhan_obat.tahun_rencana=? ")+
                (KdPeg.getText().trim().equals("")?"":"and rencana_kebutuhan_obat.nip=? ")+
                (TCari.getText().trim().equals("")?"":"and (rencana_kebutuhan_obat.no_rencana like ? or rencana_kebutuhan_obat.keterangan like ? or pegawai.nama like ?) ")+
                "order by rencana_kebutuhan_obat.tanggal,rencana_kebutuhan_obat.no_rencana");
            try {
                ps.setString(1,Valid.SetTgl(Tanggal1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tanggal2.getSelectedItem()+""));
                index=3;
                if(!NoRencana.getText().trim().equals("")){
                    ps.setString(index,"%"+NoRencana.getText().trim()+"%");
                    index++;
                }
                if(!TahunRencana.getText().trim().equals("")){
                    ps.setString(index,TahunRencana.getText().trim());
                    index++;
                }
                if(!KdPeg.getText().trim().equals("")){
                    ps.setString(index,KdPeg.getText().trim());
                    index++;
                }
                if(!TCari.getText().trim().equals("")){
                    ps.setString(index,"%"+TCari.getText().trim()+"%");
                    ps.setString(index+1,"%"+TCari.getText().trim()+"%");
                    ps.setString(index+2,"%"+TCari.getText().trim()+"%");
                }
                file=new File("./cache/carirencanakebutuhanobat.iyem");
                file.createNewFile();
                fileWriter = new FileWriter(file);
                StringBuilder iyembuilder = new StringBuilder();
                rs=ps.executeQuery();
                total=0;
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("tanggal"),rs.getString("no_rencana"),rs.getString("tahun_rencana"),rs.getString("keterangan"),rs.getString("nip")+" "+rs.getString("nama"),"",""
                    });
                    ps2=koneksi.prepareStatement(
                        "select detail_rencana_kebutuhan_obat.*,databarang.nama_brng,kodesatuan.satuan,databarang.kode_satbesar,databarang.isi,"+
                        "if(databarang.isi>0,databarang.h_beli*databarang.isi,databarang.h_beli) as hbelibesar,jenis.nama as jenis,kategori_barang.nama as kategori,golongan_barang.nama as golongan "+
                        "from detail_rencana_kebutuhan_obat inner join databarang on detail_rencana_kebutuhan_obat.kode_brng=databarang.kode_brng "+
                        "inner join kodesatuan on detail_rencana_kebutuhan_obat.kode_sat=kodesatuan.kode_sat "+
                        "inner join jenis on databarang.kdjns=jenis.kdjns "+
                        "inner join kategori_barang on databarang.kode_kategori=kategori_barang.kode "+
                        "inner join golongan_barang on databarang.kode_golongan=golongan_barang.kode "+
                        "where detail_rencana_kebutuhan_obat.no_rencana=? order by detail_rencana_kebutuhan_obat.kelas_abc,detail_rencana_kebutuhan_obat.total desc"
                    );
                    try {
                        ps2.setString(1,rs.getString("no_rencana"));
                        rs2=ps2.executeQuery();
                        no=1;
                        subtotal=0;
                        while(rs2.next()){
                            tabMode.addRow(new Object[]{
                                "",no+". "+rs2.getString("kode_brng")+" "+rs2.getString("nama_brng")+" ("+rs2.getString("satuan")+")",rs2.getString("rencana_pengadaan"),
                                Valid.SetAngka(rs2.getDouble("h_beli")),Valid.SetAngka(rs2.getDouble("total")),rs2.getString("kelas_abc"),rs2.getString("kategori_ven")
                            });
                            iyembuilder.append("{").
                                            append("\"NoRencana\":\"").append(rs.getString("no_rencana")).append("\",").
                                            append("\"KodeBarang\":\"").append(String.valueOf(rs2.getString("kode_brng")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                            append("\"NamaBarang\":\"").append(rs2.getString("nama_brng").replaceAll("\"","")).append("\",").
                                            append("\"Satuan\":\"").append(String.valueOf(rs2.getString("satuan")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                            append("\"KodeSat\":\"").append(String.valueOf(rs2.getString("kode_sat")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                            append("\"KodeSatBesar\":\"").append(String.valueOf(rs2.getString("kode_satbesar")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                            append("\"Isi\":\"").append(rs2.getDouble("isi")).append("\",").
                                            append("\"HBeliBesar\":\"").append(rs2.getDouble("hbelibesar")).append("\",").
                                            append("\"Jenis\":\"").append(String.valueOf(rs2.getString("jenis")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                            append("\"Kategori\":\"").append(String.valueOf(rs2.getString("kategori")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                            append("\"Golongan\":\"").append(String.valueOf(rs2.getString("golongan")).replace("\\","\\\\").replace("\"","\\\"")).append("\",").
                                            append("\"SisaStok\":\"").append(rs2.getDouble("sisa_stok")).append("\",").
                                            append("\"PrediksiPengadaan\":\"").append(rs2.getDouble("prediksi_pengadaan")).append("\",").
                                            append("\"PemakaianRata\":\"").append(rs2.getDouble("pemakaian_rata")).append("\",").
                                            append("\"ABC\":\"").append(rs2.getString("kelas_abc")).append("\",").
                                            append("\"VEN\":\"").append(rs2.getString("kategori_ven")).append("\",").
                                            append("\"PersenBuffer\":\"").append(rs2.getDouble("persen_buffer")).append("\",").
                                            append("\"PrediksiSisa\":\"").append(rs2.getDouble("prediksi_sisa_stok")).append("\",").
                                            append("\"JumlahKebutuhan\":\"").append(rs2.getDouble("jumlah_kebutuhan")).append("\",").
                                            append("\"RencanaKebutuhan\":\"").append(rs2.getDouble("rencana_kebutuhan")).append("\",").
                                            append("\"RencanaPengadaan\":\"").append(rs2.getDouble("rencana_pengadaan")).append("\",").
                                            append("\"RencanaPengadaanLalu\":\"").append(rs2.getDouble("rencana_pengadaan_lalu")).append("\",").
                                            append("\"RealisasiPengadaan\":\"").append(rs2.getDouble("realisasi_pengadaan")).append("\",").
                                            append("\"HBeli\":\"").append(rs2.getDouble("h_beli")).append("\",").
                                            append("\"Total\":\"").append(rs2.getDouble("total")).append("\",").
                                            append("\"Keterangan\":\"").append(String.valueOf(rs2.getString("keterangan")).replace("\\","\\\\").replace("\"","\\\"")).append("\"").
                                        append("},");
                            subtotal=subtotal+rs2.getDouble("total");
                            no++;
                        }
                        tabMode.addRow(new Object[]{"","Subtotal :","","",Valid.SetAngka(subtotal),"",""});
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    total=total+subtotal;
                }
                LTotal.setText(Valid.SetAngka(total));
                if (iyembuilder.length() > 0) {
                    iyembuilder.setLength(iyembuilder.length() - 1);
                }
                fileWriter.write("{\"carirencanakebutuhanobat\":["+iyembuilder+"]}");
                fileWriter.flush();
                fileWriter.close();
                iyembuilder=null;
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
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }
    
    private void realisasi(int tahun) throws Exception{
        realisasirko=null;
        file=new File("./cache/realisasirencanakebutuhanobat.iyem");
        if((tahun==tahunrealisasi)&&file.exists()){
            realisasirko=mapper.readTree(file).path("realisasirencanakebutuhanobat");
            return;
        }
        tahunrealisasi=0;
        StringBuilder iyembuilder = new StringBuilder();
        ps2=koneksi.prepareStatement(
            "select riwayat_barang_medis.kode_brng,"+
            "sum(case when month(riwayat_barang_medis.tanggal)<=3 then riwayat_barang_medis.masuk-riwayat_barang_medis.keluar else 0 end) as tw1,"+
            "sum(case when month(riwayat_barang_medis.tanggal) between 4 and 6 then riwayat_barang_medis.masuk-riwayat_barang_medis.keluar else 0 end) as tw2,"+
            "sum(case when month(riwayat_barang_medis.tanggal) between 7 and 9 then riwayat_barang_medis.masuk-riwayat_barang_medis.keluar else 0 end) as tw3,"+
            "sum(case when month(riwayat_barang_medis.tanggal)>=10 then riwayat_barang_medis.masuk-riwayat_barang_medis.keluar else 0 end) as tw4 "+
            "from riwayat_barang_medis force index(tanggal) where riwayat_barang_medis.tanggal between ? and ? and riwayat_barang_medis.posisi in ('Penerimaan','Pengadaan') "+
            "group by riwayat_barang_medis.kode_brng"
        );
        try {
            ps2.setString(1,tahun+"-01-01");
            ps2.setString(2,tahun+"-12-31");
            rs2=ps2.executeQuery();
            while(rs2.next()){
                iyembuilder.append("\"").append(String.valueOf(rs2.getString("kode_brng")).replace("\\","\\\\").replace("\"","\\\"")).append("\":{").
                                append("\"TW1\":\"").append(rs2.getDouble("tw1")).append("\",").
                                append("\"TW2\":\"").append(rs2.getDouble("tw2")).append("\",").
                                append("\"TW3\":\"").append(rs2.getDouble("tw3")).append("\",").
                                append("\"TW4\":\"").append(rs2.getDouble("tw4")).append("\"").
                            append("},");
            }
        } finally{
            if(rs2!=null){
                rs2.close();
            }
            if(ps2!=null){
                ps2.close();
            }
        }
        if (iyembuilder.length() > 0) {
            iyembuilder.setLength(iyembuilder.length() - 1);
        }
        file=new File("./cache/realisasirencanakebutuhanobat.iyem");
        file.createNewFile();
        fileWriter = new FileWriter(file);
        try {
            fileWriter.write("{\"realisasirencanakebutuhanobat\":{"+iyembuilder+"}}");
            fileWriter.flush();
        } finally {
            fileWriter.close();
        }
        iyembuilder=null;
        realisasirko=mapper.readTree(file).path("realisasirencanakebutuhanobat");
        tahunrealisasi=tahun;
    }

    private void diajukan(int tahun) throws Exception{
        pengajuanrko=null;
        file=new File("./cache/pengajuanrencanakebutuhanobat.iyem");
        if((tahun==tahundiajukan)&&file.exists()){
            pengajuanrko=mapper.readTree(file).path("pengajuanrencanakebutuhanobat");
            return;
        }
        tahundiajukan=0;
        StringBuilder iyembuilder = new StringBuilder();
        ps2=koneksi.prepareStatement(
            "select diproses.kode_brng,sum(diproses.jumlah) as jumlah,sum(diproses.pesan) as pesan from ( "+
            "  select detail_pengajuan_barang_medis.kode_brng,detail_pengajuan_barang_medis.jumlah2 as jumlah,0 as pesan from detail_pengajuan_barang_medis "+
            "  inner join pengajuan_barang_medis on detail_pengajuan_barang_medis.no_pengajuan=pengajuan_barang_medis.no_pengajuan "+
            "  where pengajuan_barang_medis.tanggal between ? and ? and pengajuan_barang_medis.status<>'Ditolak' "+
            "  union all "+
            "  select detail_surat_pemesanan_medis.kode_brng,0 as jumlah,detail_surat_pemesanan_medis.jumlah2 as pesan from detail_surat_pemesanan_medis "+
            "  inner join surat_pemesanan_medis on detail_surat_pemesanan_medis.no_pemesanan=surat_pemesanan_medis.no_pemesanan "+
            "  where surat_pemesanan_medis.tanggal between ? and ? "+
            ") as diproses group by diproses.kode_brng"
        );
        try {
            ps2.setString(1,tahun+"-01-01");
            ps2.setString(2,tahun+"-12-31");
            ps2.setString(3,tahun+"-01-01");
            ps2.setString(4,tahun+"-12-31");
            rs2=ps2.executeQuery();
            while(rs2.next()){
                iyembuilder.append("\"").append(String.valueOf(rs2.getString("kode_brng")).replace("\\","\\\\").replace("\"","\\\"")).append("\":{").
                                append("\"Jumlah\":\"").append(rs2.getDouble("jumlah")).append("\",").
                                append("\"Pesan\":\"").append(rs2.getDouble("pesan")).append("\"").
                            append("},");
            }
        } finally{
            if(rs2!=null){
                rs2.close();
            }
            if(ps2!=null){
                ps2.close();
            }
        }
        if (iyembuilder.length() > 0) {
            iyembuilder.setLength(iyembuilder.length() - 1);
        }
        file=new File("./cache/pengajuanrencanakebutuhanobat.iyem");
        file.createNewFile();
        fileWriter = new FileWriter(file);
        try {
            fileWriter.write("{\"pengajuanrencanakebutuhanobat\":{"+iyembuilder+"}}");
            fileWriter.flush();
        } finally {
            fileWriter.close();
        }
        iyembuilder=null;
        pengajuanrko=mapper.readTree(file).path("pengajuanrencanakebutuhanobat");
        tahundiajukan=tahun;
    }

    public void isCek(){
        TCari.requestFocus();
        BtnPrint.setEnabled(akses.getrencana_kebutuhan_obat());
        ppHapus.setEnabled(akses.getrencana_kebutuhan_obat());
        ppMatriks.setEnabled(akses.getrencana_kebutuhan_obat());
        ppFormatRKO.setEnabled(akses.getrencana_kebutuhan_obat());
        ppMonitoring.setEnabled(akses.getrencana_kebutuhan_obat());
        ppPengajuan.setEnabled(akses.getpengajuan_barang_medis());
        ppPesan.setEnabled(akses.getsurat_pemesanan_medis());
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
