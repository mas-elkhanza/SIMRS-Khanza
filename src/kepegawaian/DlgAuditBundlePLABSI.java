/*
 * Kontribusi dari Muanas RSAD Pelomonia Makasar
 */

package kepegawaian;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;


/**
 *
 * @author perpustakaan
 */
public final class DlgAuditBundlePLABSI extends javax.swing.JDialog {
    private Timer timerJam;
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0; 
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;  
    private double sebelum_melakukan_hand_hygiene=0,menggunakan_apd_lengkap=0,lokasi_pemasangan_sesuai=0,alat_yang_digunakan_steril=0,pembersihan_kulit=0,setelah_melakukan_hand_hygiene=0,perawatan_dressing_infus=0,spoit_yang_digunakan_disposible=0,memberi_tanggal_dan_jam_pemasangan_infus=0,set_infus_setiap_72jam=0,pembagi=0,
                   nasebelum_melakukan_hand_hygiene=0,namenggunakan_apd_lengkap=0,nalokasi_pemasangan_sesuai=0,naalat_yang_digunakan_steril=0,napembersihan_kulit=0,nasetelah_melakukan_hand_hygiene=0,naperawatan_dressing_infus=0,naspoit_yang_digunakan_disposible=0,namemberi_tanggal_dan_jam_pemasangan_infus=0,naset_infus_setiap_72jam=0,
                   ttlsebelum_melakukan_hand_hygiene=0,ttlmenggunakan_apd_lengkap=0,ttllokasi_pemasangan_sesuai=0,ttlalat_yang_digunakan_steril=0,ttlpembersihan_kulit=0,ttlsetelah_melakukan_hand_hygiene=0,ttlperawatan_dressing_infus=0,ttlspoit_yang_digunakan_disposible=0,ttlmemberi_tanggal_dan_jam_pemasangan_infus=0,ttlset_infus_setiap_72jam=0,ttlpenilaian=0;
    private DlgCariRuangAuditKepatuhan ruang;
    
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public DlgAuditBundlePLABSI(java.awt.Frame parent, boolean modal) {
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
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "Tanggal Audit","ID Ruang","Ruang/Unit","1.Melakukan Hand hygiene dan 5 moment(Sebelum)",
            "2.Menggunakan APD lengkap dan sarung tangan steril","3.Lokasi pemasangan sesuai","4.Alat yang digunakan steril","5.Pembersihan kulit area pemasangan dengan chlorhexidine 2% atau 4% atau alcohol 70%",
            "6.Melakukan Hand hygiene dan 5 moment","7.Perawatan dressing infus jika kotor atau basah","8.Spoit yang digunakan disposable","9. Memberi tanggal dan jam pemasangan infu","10.Set infus diganti setiap 72 jam","Ttl.Nilai(%)"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(120);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(150);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(150);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(150);
            }else if(i==12){
                column.setPreferredWidth(150);
            }else if(i==13){
                column.setPreferredWidth(150);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        KdRuang.setDocument(new batasInput((byte)5).getKata(KdRuang));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        
        ChkInput.setSelected(false);
        isForm();
        jam();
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
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        Tanggal = new widget.Tanggal();
        jLabel16 = new widget.Label();
        Jam = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        ChkKejadian = new widget.CekBox();
        jLabel14 = new widget.Label();
        MelakukanHandHygiene = new widget.ComboBox();
        jLabel17 = new widget.Label();
        Menggunakan_Apd = new widget.ComboBox();
        jLabel23 = new widget.Label();
        LokasiPemasangan = new widget.ComboBox();
        jLabel15 = new widget.Label();
        jLabel20 = new widget.Label();
        MelakukanHandHygieneSesudah = new widget.ComboBox();
        PembersihanKulit = new widget.ComboBox();
        jLabel22 = new widget.Label();
        AlatYangSteril = new widget.ComboBox();
        jLabel24 = new widget.Label();
        SpoitDisposable = new widget.ComboBox();
        jLabel25 = new widget.Label();
        PerawatanDressing = new widget.ComboBox();
        jLabel26 = new widget.Label();
        jLabel27 = new widget.Label();
        PemberianTanggal = new widget.ComboBox();
        SetInfus = new widget.ComboBox();
        jLabel29 = new widget.Label();
        jLabel30 = new widget.Label();
        jLabel18 = new widget.Label();
        KdRuang = new widget.TextBox();
        NmRuang = new widget.TextBox();
        btnPetugas = new widget.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Audit Bundle PLABSI ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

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
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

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
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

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
        panelGlass8.add(BtnPrint);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass8.add(LCount);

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
        panelGlass8.add(BtnKeluar);

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "10-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "10-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(130, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(310, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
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
        panelGlass9.add(BtnCari);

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
        panelGlass9.add(BtnAll);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 285));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        scrollInput.setName("scrollInput"); // NOI18N

        FormInput.setBackground(new java.awt.Color(250, 255, 245));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 225));
        FormInput.setLayout(null);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "10-02-2026" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.setOpaque(false);
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput.add(Tanggal);
        Tanggal.setBounds(64, 10, 90, 23);

        jLabel16.setText("Tanggal :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setVerifyInputWhenFocusTarget(false);
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 10, 60, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeyPressed(evt);
            }
        });
        FormInput.add(Jam);
        Jam.setBounds(160, 10, 62, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit"); // NOI18N
        Menit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitKeyPressed(evt);
            }
        });
        FormInput.add(Menit);
        Menit.setBounds(225, 10, 62, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik"); // NOI18N
        Detik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikKeyPressed(evt);
            }
        });
        FormInput.add(Detik);
        Detik.setBounds(290, 10, 62, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian"); // NOI18N
        FormInput.add(ChkKejadian);
        ChkKejadian.setBounds(355, 10, 23, 23);

        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel14.setText("1.  Melakukan Hand hygiene dan 5 moment");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(44, 60, 230, 23);

        MelakukanHandHygiene.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        MelakukanHandHygiene.setName("MelakukanHandHygiene"); // NOI18N
        MelakukanHandHygiene.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MelakukanHandHygieneKeyPressed(evt);
            }
        });
        FormInput.add(MelakukanHandHygiene);
        MelakukanHandHygiene.setBounds(280, 60, 78, 23);

        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17.setText("2.  Menggunakan APD lengkap dan sarung tangan steril");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(415, 60, 290, 23);

        Menggunakan_Apd.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        Menggunakan_Apd.setName("Menggunakan_Apd"); // NOI18N
        Menggunakan_Apd.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Menggunakan_ApdKeyPressed(evt);
            }
        });
        FormInput.add(Menggunakan_Apd);
        Menggunakan_Apd.setBounds(709, 60, 78, 23);

        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel23.setText("5.  Pembersihan kulit area pemasangan dengan chlorhexidine 2% atau 4% atau alcohol 70%");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(44, 120, 500, 20);

        LokasiPemasangan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        LokasiPemasangan.setName("LokasiPemasangan"); // NOI18N
        LokasiPemasangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LokasiPemasanganKeyPressed(evt);
            }
        });
        FormInput.add(LokasiPemasangan);
        LokasiPemasangan.setBounds(280, 90, 78, 23);

        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel15.setText("8.  Spoit yang digunakan disposable");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(44, 200, 240, 23);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setText("3.  Lokasi pemasangan sesuai");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(44, 90, 230, 23);

        MelakukanHandHygieneSesudah.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        MelakukanHandHygieneSesudah.setName("MelakukanHandHygieneSesudah"); // NOI18N
        MelakukanHandHygieneSesudah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MelakukanHandHygieneSesudahKeyPressed(evt);
            }
        });
        FormInput.add(MelakukanHandHygieneSesudah);
        MelakukanHandHygieneSesudah.setBounds(280, 170, 78, 23);

        PembersihanKulit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        PembersihanKulit.setName("PembersihanKulit"); // NOI18N
        PembersihanKulit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PembersihanKulitKeyPressed(evt);
            }
        });
        FormInput.add(PembersihanKulit);
        PembersihanKulit.setBounds(709, 120, 78, 23);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel22.setText("4.  Alat yang digunakan steril");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(415, 90, 290, 23);

        AlatYangSteril.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        AlatYangSteril.setName("AlatYangSteril"); // NOI18N
        AlatYangSteril.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlatYangSterilKeyPressed(evt);
            }
        });
        FormInput.add(AlatYangSteril);
        AlatYangSteril.setBounds(709, 90, 78, 23);

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setText("6.  Melakukan Hand hygiene dan 5 moment ");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(44, 170, 240, 23);

        SpoitDisposable.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        SpoitDisposable.setName("SpoitDisposable"); // NOI18N
        SpoitDisposable.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SpoitDisposableKeyPressed(evt);
            }
        });
        FormInput.add(SpoitDisposable);
        SpoitDisposable.setBounds(280, 200, 78, 23);

        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText("7.  Perawatan dressing infus jika kotor atau basah");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(415, 170, 290, 23);

        PerawatanDressing.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        PerawatanDressing.setName("PerawatanDressing"); // NOI18N
        PerawatanDressing.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PerawatanDressingKeyPressed(evt);
            }
        });
        FormInput.add(PerawatanDressing);
        PerawatanDressing.setBounds(709, 170, 78, 23);

        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel26.setText("9.  Memberi tanggal dan jam pemasangan infus ");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(415, 200, 290, 23);

        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel27.setText("10.  Set infus diganti setiap 72 jam");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(44, 230, 240, 23);

        PemberianTanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        PemberianTanggal.setName("PemberianTanggal"); // NOI18N
        PemberianTanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PemberianTanggalKeyPressed(evt);
            }
        });
        FormInput.add(PemberianTanggal);
        PemberianTanggal.setBounds(709, 200, 78, 23);

        SetInfus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ya", "Tidak", "NA" }));
        SetInfus.setName("SetInfus"); // NOI18N
        SetInfus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SetInfusKeyPressed(evt);
            }
        });
        FormInput.add(SetInfus);
        SetInfus.setBounds(280, 230, 78, 23);

        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel29.setText("Saat Pemasangan :");
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(14, 40, 140, 23);

        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel30.setText("Penggantian/Perawatan peralatan :");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(14, 150, 220, 23);

        jLabel18.setText("Ruang/Unit Diaudit :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(390, 10, 110, 23);

        KdRuang.setEditable(false);
        KdRuang.setHighlighter(null);
        KdRuang.setName("KdRuang"); // NOI18N
        KdRuang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdRuangKeyPressed(evt);
            }
        });
        FormInput.add(KdRuang);
        KdRuang.setBounds(504, 10, 80, 23);

        NmRuang.setEditable(false);
        NmRuang.setName("NmRuang"); // NOI18N
        FormInput.add(NmRuang);
        NmRuang.setBounds(587, 10, 200, 23);

        btnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPetugas.setMnemonic('2');
        btnPetugas.setToolTipText("ALt+2");
        btnPetugas.setName("btnPetugas"); // NOI18N
        btnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPetugasActionPerformed(evt);
            }
        });
        btnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(btnPetugas);
        btnPetugas.setBounds(790, 10, 28, 23);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
if(KdRuang.getText().trim().equals("")||NmRuang.getText().trim().equals("")){
            Valid.textKosong(btnPetugas,"Ruang/Unit");
        }else{
            if(Sequel.menyimpantf("audit_bundle_plabsi","?,?,?,?,?,?,?,?,?,?,?,?","Data",12,new String[]{
                Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),KdRuang.getText(),MelakukanHandHygiene.getSelectedItem().toString(),
                Menggunakan_Apd.getSelectedItem().toString(),LokasiPemasangan.getSelectedItem().toString(),AlatYangSteril.getSelectedItem().toString(),PembersihanKulit.getSelectedItem().toString(),
                MelakukanHandHygieneSesudah.getSelectedItem().toString(),PerawatanDressing.getSelectedItem().toString(),SpoitDisposable.getSelectedItem().toString(),PemberianTanggal.getSelectedItem().toString(),SetInfus.getSelectedItem().toString()
            })==true){
                runBackground(() ->tampil());
                emptTeks();
            }  
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,SetInfus,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        ChkInput.setSelected(true);
        isForm(); 
        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            if(Sequel.queryu2tf("delete from audit_bundle_plabsi where id_ruang=? and tanggal=?",2,new String[]{
                tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
                runBackground(() ->tampil());
                emptTeks();
            }else{
                JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
            }
        }            
            
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
         if(KdRuang.getText().trim().equals("")||NmRuang.getText().trim().equals("")){
            Valid.textKosong(btnPetugas,"Ruang/Unit");
        }else{   
            Sequel.mengedit("audit_bundle_plabsi","id_ruang=? and tanggal=?","tanggal=?,id_ruang=?,sebelum_melakukan_hand_hygiene=?,menggunakan_apd_lengkap=?,lokasi_pemasangan_sesuai=?,alat_yang_digunakan_steril=?,pembersihan_kulit=?,setelah_melakukan_hand_hygiene=?,perawatan_dressing_infus=?,spoit_yang_digunakan_disposible=?,memberi_tanggal_dan_jam_pemasangan_infus=?,set_infus_setiap_72jam=?",14,new String[]{
                Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),KdRuang.getText(),MelakukanHandHygiene.getSelectedItem().toString(),Menggunakan_Apd.getSelectedItem().toString(),LokasiPemasangan.getSelectedItem().toString(),
                AlatYangSteril.getSelectedItem().toString(),PembersihanKulit.getSelectedItem().toString(),MelakukanHandHygieneSesudah.getSelectedItem().toString(),PerawatanDressing.getSelectedItem().toString(),SpoitDisposable.getSelectedItem().toString(),PemberianTanggal.getSelectedItem().toString(),SetInfus.getSelectedItem().toString(),tbObat.getValueAt(tbObat.getSelectedRow(),1).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            });
            if(tabMode.getRowCount()!=0){runBackground(() ->tampil());}
            emptTeks();
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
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

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)","Laporan 5 (Jasper)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='14' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA AUDIT BUNDLE PLABSI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Audit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Ruang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Unit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1.Melakukan Hand hygiene dan 5 moment(Sebelum)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>2.Menggunakan APD lengkap dan sarung tangan steril</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>3.Lokasi pemasangan sesuai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>4.Alat yang digunakan steril</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5.Pembersihan kulit area pemasangan dengan chlorhexidine 2% atau 4% atau alcohol 70%</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>6.Melakukan Hand hygiene dan 5 moment</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>7.Perawatan dressing infus jika kotor atau basah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8.Spoit yang digunakan disposable</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>9. Memberi tanggal dan jam pemasangan infu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10.Set infus diganti setiap 72 jam</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Nilai(%)</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1540px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataAuditBundlePLABSI.html");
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
                                        append("<td valign='top' colspan='14' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA AUDIT BUNDLE PLABSI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Audit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Ruang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Unit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1.Melakukan Hand hygiene dan 5 moment(Sebelum)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>2.Menggunakan APD lengkap dan sarung tangan steril</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>3.Lokasi pemasangan sesuai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>4.Alat yang digunakan steril</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5.Pembersihan kulit area pemasangan dengan chlorhexidine 2% atau 4% atau alcohol 70%</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>6.Melakukan Hand hygiene dan 5 moment</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>7.Perawatan dressing infus jika kotor atau basah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8.Spoit yang digunakan disposable</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>9. Memberi tanggal dan jam pemasangan infu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10.Set infus diganti setiap 72 jam</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Nilai(%)</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1540px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataAuditBundlePLABSI.wps");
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
                                        append("<td valign='top' colspan='14' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA AUDIT BUNDLE PLABSI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Audit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Ruang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruang/Unit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1.Melakukan Hand hygiene dan 5 moment(Sebelum)</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>2.Menggunakan APD lengkap dan sarung tangan steril</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>3.Lokasi pemasangan sesuai</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>4.Alat yang digunakan steril</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5.Pembersihan kulit area pemasangan dengan chlorhexidine 2% atau 4% atau alcohol 70%</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>6.Melakukan Hand hygiene dan 5 moment</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>7.Perawatan dressing infus jika kotor atau basah</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8.Spoit yang digunakan disposable</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>9. Memberi tanggal dan jam pemasangan infu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10.Set infus diganti setiap 72 jam</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Nilai(%)</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1540px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataAuditBundlePLABSI.xls");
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
                            "\"Tanggal Audit\";\"ID Ruang\";\"Ruang/Unit\";\"1.Melakukan Hand hygiene dan 5 moment(Sebelum)\";\"2.Menggunakan APD lengkap dan sarung tangan steril\";\"3.Lokasi pemasangan sesuai\";\"4.Alat yang digunakan steril\";\"5.Pembersihan kulit area pemasangan dengan chlorhexidine 2% atau 4% atau alcohol 70%\";\"6.Melakukan Hand hygiene dan 5 moment\";\"7.Perawatan dressing infus jika kotor atau basah\";\"8.Spoit yang digunakan disposable\";\"9. Memberi tanggal dan jam pemasangan infu\";\"10.Set infus diganti setiap 72 jam\";\"Ttl.Nilai(%)\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\"\n");
                        }
                        f = new File("DataAuditBundlePLABSI.csv");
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
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            
                        if(TCari.getText().trim().equals("")){
                            Valid.MyReportqry("rptAuditBundlePLABSI.jasper","report","::[ Data Audit Bundle PLABSI ]::",
                                "select audit_bundle_plabsi.id_ruang,ruang_audit_kepatuhan.nama_ruang,audit_bundle_plabsi.tanggal,audit_bundle_plabsi.sebelum_melakukan_hand_hygiene,"+
                                "audit_bundle_plabsi.menggunakan_apd_lengkap,audit_bundle_plabsi.lokasi_pemasangan_sesuai,audit_bundle_plabsi.alat_yang_digunakan_steril,audit_bundle_plabsi.pembersihan_kulit,"+
                                "audit_bundle_plabsi.setelah_melakukan_hand_hygiene,audit_bundle_plabsi.perawatan_dressing_infus,audit_bundle_plabsi.spoit_yang_digunakan_disposible,audit_bundle_plabsi.memberi_tanggal_dan_jam_pemasangan_infus,audit_bundle_plabsi.set_infus_setiap_72jam from audit_bundle_plabsi "+
                                "inner join ruang_audit_kepatuhan on audit_bundle_plabsi.id_ruang=ruang_audit_kepatuhan.id_ruang where audit_bundle_plabsi.tanggal between "+
                                "'"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59' order by audit_bundle_plabsi.tanggal",param);
                        }else{
                            Valid.MyReportqry("rptAuditBundlePLABSI.jasper","report","::[ Data Audit Bundle PLABSI ]::",
                                "select audit_bundle_plabsi.id_ruang,ruang_audit_kepatuhan.nama_ruang,audit_bundle_plabsi.tanggal,audit_bundle_plabsi.sebelum_melakukan_hand_hygiene,"+
                                "audit_bundle_plabsi.menggunakan_apd_lengkap,audit_bundle_plabsi.lokasi_pemasangan_sesuai,audit_bundle_plabsi.alat_yang_digunakan_steril,audit_bundle_plabsi.pembersihan_kulit,"+
                                "audit_bundle_plabsi.setelah_melakukan_hand_hygiene,audit_bundle_plabsi.perawatan_dressing_infus,audit_bundle_plabsi.spoit_yang_digunakan_disposible,audit_bundle_plabsi.memberi_tanggal_dan_jam_pemasangan_infus,audit_bundle_plabsi.set_infus_setiap_72jam from audit_bundle_plabsi "+
                                "inner join ruang_audit_kepatuhan on audit_bundle_plabsi.id_ruang=ruang_audit_kepatuhan.id_ruang where audit_bundle_plabsi.tanggal between "+
                                "'"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59' "+
                                "and (audit_bundle_plabsi.id_ruang like '%"+TCari.getText().trim()+"%' or ruang_audit_kepatuhan.nama_ruang like '%"+TCari.getText().trim()+"%') order by audit_bundle_plabsi.tanggal",param);
                        }  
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
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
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
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            runBackground(() ->tampil());
        }else{
            //Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah(evt,TCari,Jam);
}//GEN-LAST:event_TanggalKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void JamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamKeyPressed
        Valid.pindah(evt,Tanggal,Menit);
    }//GEN-LAST:event_JamKeyPressed

    private void MenitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitKeyPressed
        Valid.pindah(evt,Jam,Detik);
    }//GEN-LAST:event_MenitKeyPressed

    private void DetikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikKeyPressed
        Valid.pindah(evt,Menit,btnPetugas);
    }//GEN-LAST:event_DetikKeyPressed

    private void MelakukanHandHygieneKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MelakukanHandHygieneKeyPressed
        Valid.pindah(evt,btnPetugas,Menggunakan_Apd);
    }//GEN-LAST:event_MelakukanHandHygieneKeyPressed

    private void Menggunakan_ApdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Menggunakan_ApdKeyPressed
        Valid.pindah(evt, MelakukanHandHygiene, LokasiPemasangan);
    }//GEN-LAST:event_Menggunakan_ApdKeyPressed

    private void LokasiPemasanganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LokasiPemasanganKeyPressed
        Valid.pindah(evt, Menggunakan_Apd,MelakukanHandHygieneSesudah);
    }//GEN-LAST:event_LokasiPemasanganKeyPressed

    private void MelakukanHandHygieneSesudahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MelakukanHandHygieneSesudahKeyPressed
        Valid.pindah(evt, LokasiPemasangan,PembersihanKulit);
    }//GEN-LAST:event_MelakukanHandHygieneSesudahKeyPressed

    private void PembersihanKulitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PembersihanKulitKeyPressed
        Valid.pindah(evt, MelakukanHandHygieneSesudah,BtnSimpan);
    }//GEN-LAST:event_PembersihanKulitKeyPressed

    private void AlatYangSterilKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlatYangSterilKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlatYangSterilKeyPressed

    private void SpoitDisposableKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SpoitDisposableKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_SpoitDisposableKeyPressed

    private void PerawatanDressingKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PerawatanDressingKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PerawatanDressingKeyPressed

    private void PemberianTanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PemberianTanggalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PemberianTanggalKeyPressed

    private void SetInfusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SetInfusKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_SetInfusKeyPressed

    private void KdRuangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdRuangKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Detik.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            MelakukanHandHygiene.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnPetugasActionPerformed(null);
        }
    }//GEN-LAST:event_KdRuangKeyPressed

    private void btnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPetugasActionPerformed
        if (ruang == null || !ruang.isDisplayable()) {
            ruang=new DlgCariRuangAuditKepatuhan(null,false);
            ruang.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            ruang.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(ruang.getTable().getSelectedRow()!= -1){
                        KdRuang.setText(ruang.getTable().getValueAt(ruang.getTable().getSelectedRow(),0).toString());
                        NmRuang.setText(ruang.getTable().getValueAt(ruang.getTable().getSelectedRow(),1).toString());
                    }
                    KdRuang.requestFocus();
                    ruang=null;
                }
            });

            ruang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            ruang.setLocationRelativeTo(internalFrame1);
        }
        if (ruang == null) return;
        if (!ruang.isVisible()) {
            ruang.emptTeks();
        }

        if (ruang.isVisible()) {
            ruang.toFront();
            return;
        }
        ruang.setVisible(true);
    }//GEN-LAST:event_btnPetugasActionPerformed

    private void btnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnPetugasKeyPressed
        //Valid.pindah(evt,Detik,BB);
    }//GEN-LAST:event_btnPetugasKeyPressed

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
            DlgAuditBundlePLABSI dialog = new DlgAuditBundlePLABSI(new javax.swing.JFrame(), true);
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
    private widget.ComboBox AlatYangSteril;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.CekBox ChkKejadian;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.ComboBox Detik;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox Jam;
    private widget.TextBox KdRuang;
    private widget.Label LCount;
    private widget.ComboBox LokasiPemasangan;
    private widget.ComboBox MelakukanHandHygiene;
    private widget.ComboBox MelakukanHandHygieneSesudah;
    private widget.ComboBox Menggunakan_Apd;
    private widget.ComboBox Menit;
    private widget.TextBox NmRuang;
    private javax.swing.JPanel PanelInput;
    private widget.ComboBox PemberianTanggal;
    private widget.ComboBox PembersihanKulit;
    private widget.ComboBox PerawatanDressing;
    private widget.ScrollPane Scroll;
    private widget.ComboBox SetInfus;
    private widget.ComboBox SpoitDisposable;
    private widget.TextBox TCari;
    private widget.Tanggal Tanggal;
    private widget.Button btnPetugas;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel29;
    private widget.Label jLabel30;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private javax.swing.JPanel jPanel3;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables
    
    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select audit_bundle_plabsi.id_ruang,ruang_audit_kepatuhan.nama_ruang,audit_bundle_plabsi.tanggal,audit_bundle_plabsi.sebelum_melakukan_hand_hygiene,"+
                    "audit_bundle_plabsi.menggunakan_apd_lengkap,audit_bundle_plabsi.lokasi_pemasangan_sesuai,audit_bundle_plabsi.alat_yang_digunakan_steril,audit_bundle_plabsi.pembersihan_kulit,"+
                    "audit_bundle_plabsi.setelah_melakukan_hand_hygiene,audit_bundle_plabsi.perawatan_dressing_infus,audit_bundle_plabsi.spoit_yang_digunakan_disposible,audit_bundle_plabsi.memberi_tanggal_dan_jam_pemasangan_infus,audit_bundle_plabsi.set_infus_setiap_72jam from audit_bundle_plabsi "+
                    "inner join ruang_audit_kepatuhan on audit_bundle_plabsi.id_ruang=ruang_audit_kepatuhan.id_ruang "+
                    "where audit_bundle_plabsi.tanggal between ? and ? order by audit_bundle_plabsi.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                   "select audit_bundle_plabsi.id_ruang,ruang_audit_kepatuhan.nama_ruang,audit_bundle_plabsi.tanggal,audit_bundle_plabsi.sebelum_melakukan_hand_hygiene,"+
                    "audit_bundle_plabsi.menggunakan_apd_lengkap,audit_bundle_plabsi.lokasi_pemasangan_sesuai,audit_bundle_plabsi.alat_yang_digunakan_steril,audit_bundle_plabsi.pembersihan_kulit,"+
                    "audit_bundle_plabsi.setelah_melakukan_hand_hygiene,audit_bundle_plabsi.perawatan_dressing_infus,audit_bundle_plabsi.spoit_yang_digunakan_disposible,audit_bundle_plabsi.memberi_tanggal_dan_jam_pemasangan_infus,audit_bundle_plabsi.set_infus_setiap_72jam from audit_bundle_plabsi "+
                    "inner join ruang_audit_kepatuhan on audit_bundle_plabsi.id_ruang=ruang_audit_kepatuhan.id_ruang "+
                    "where audit_bundle_plabsi.tanggal between ? and ? "+
                    "and (audit_bundle_plabsi.id_ruang like ? or ruang_audit_kepatuhan.nama_ruang like ?) order by audit_bundle_plabsi.tanggal");
            }

            try {
                if(TCari.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                }

                rs=ps.executeQuery();
                ttlsebelum_melakukan_hand_hygiene=0;ttlmenggunakan_apd_lengkap=0;ttllokasi_pemasangan_sesuai=0;ttlalat_yang_digunakan_steril=0;ttlpembersihan_kulit=0;ttlsetelah_melakukan_hand_hygiene=0;ttlperawatan_dressing_infus=0;ttlspoit_yang_digunakan_disposible=0;ttlmemberi_tanggal_dan_jam_pemasangan_infus=0;ttlset_infus_setiap_72jam=0;ttlpenilaian=0;
                nasebelum_melakukan_hand_hygiene=0;namenggunakan_apd_lengkap=0;nalokasi_pemasangan_sesuai=0;naalat_yang_digunakan_steril=0;napembersihan_kulit=0;nasetelah_melakukan_hand_hygiene=0;naperawatan_dressing_infus=0;naspoit_yang_digunakan_disposible=0;namemberi_tanggal_dan_jam_pemasangan_infus=0;naset_infus_setiap_72jam=0;
                i=1;
                while(rs.next()){
                    pembagi=0;sebelum_melakukan_hand_hygiene=0;menggunakan_apd_lengkap=0;lokasi_pemasangan_sesuai=0;alat_yang_digunakan_steril=0;pembersihan_kulit=0;setelah_melakukan_hand_hygiene=0;perawatan_dressing_infus=0;spoit_yang_digunakan_disposible=0;memberi_tanggal_dan_jam_pemasangan_infus=0;set_infus_setiap_72jam=0;

                    if(!rs.getString("sebelum_melakukan_hand_hygiene").equals("NA")){
                        sebelum_melakukan_hand_hygiene=Double.parseDouble(rs.getString("sebelum_melakukan_hand_hygiene").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlsebelum_melakukan_hand_hygiene=ttlsebelum_melakukan_hand_hygiene+sebelum_melakukan_hand_hygiene;
                        pembagi++;
                    }else{
                        nasebelum_melakukan_hand_hygiene++;
                    }

                    if(!rs.getString("menggunakan_apd_lengkap").equals("NA")){
                        menggunakan_apd_lengkap=Double.parseDouble(rs.getString("menggunakan_apd_lengkap").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlmenggunakan_apd_lengkap=ttlmenggunakan_apd_lengkap+menggunakan_apd_lengkap;
                        pembagi++;
                    }else{
                        namenggunakan_apd_lengkap++;
                    }

                    if(!rs.getString("lokasi_pemasangan_sesuai").equals("NA")){
                        lokasi_pemasangan_sesuai=Double.parseDouble(rs.getString("lokasi_pemasangan_sesuai").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttllokasi_pemasangan_sesuai=ttllokasi_pemasangan_sesuai+lokasi_pemasangan_sesuai;
                        pembagi++;
                    }else{
                        nalokasi_pemasangan_sesuai++;
                    }

                    if(!rs.getString("alat_yang_digunakan_steril").equals("NA")){
                        alat_yang_digunakan_steril=Double.parseDouble(rs.getString("alat_yang_digunakan_steril").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlalat_yang_digunakan_steril=ttlalat_yang_digunakan_steril+alat_yang_digunakan_steril;
                        pembagi++;
                    }else{
                        naalat_yang_digunakan_steril++;
                    }

                    if(!rs.getString("pembersihan_kulit").equals("NA")){
                        pembersihan_kulit=Double.parseDouble(rs.getString("pembersihan_kulit").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlpembersihan_kulit=ttlpembersihan_kulit+pembersihan_kulit;
                        pembagi++;
                    }else{
                        napembersihan_kulit++;
                    }

                    if(!rs.getString("setelah_melakukan_hand_hygiene").equals("NA")){
                        setelah_melakukan_hand_hygiene=Double.parseDouble(rs.getString("setelah_melakukan_hand_hygiene").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlsetelah_melakukan_hand_hygiene=ttlsetelah_melakukan_hand_hygiene+setelah_melakukan_hand_hygiene;
                        pembagi++;
                    }else{
                        nasetelah_melakukan_hand_hygiene++;
                    }

                    if(!rs.getString("perawatan_dressing_infus").equals("NA")){
                        perawatan_dressing_infus=Double.parseDouble(rs.getString("perawatan_dressing_infus").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlperawatan_dressing_infus=ttlperawatan_dressing_infus+perawatan_dressing_infus;
                        pembagi++;
                    }else{
                        naperawatan_dressing_infus++;
                    }

                    if(!rs.getString("spoit_yang_digunakan_disposible").equals("NA")){
                        spoit_yang_digunakan_disposible=Double.parseDouble(rs.getString("spoit_yang_digunakan_disposible").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlspoit_yang_digunakan_disposible=ttlspoit_yang_digunakan_disposible+spoit_yang_digunakan_disposible;
                        pembagi++;
                    }else{
                        naspoit_yang_digunakan_disposible++;
                    }

                    if(!rs.getString("memberi_tanggal_dan_jam_pemasangan_infus").equals("NA")){
                        memberi_tanggal_dan_jam_pemasangan_infus=Double.parseDouble(rs.getString("memberi_tanggal_dan_jam_pemasangan_infus").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlmemberi_tanggal_dan_jam_pemasangan_infus=ttlmemberi_tanggal_dan_jam_pemasangan_infus+memberi_tanggal_dan_jam_pemasangan_infus;
                        pembagi++;
                    }else{
                        namemberi_tanggal_dan_jam_pemasangan_infus++;
                    }

                    if(!rs.getString("set_infus_setiap_72jam").equals("NA")){
                        set_infus_setiap_72jam=Double.parseDouble(rs.getString("set_infus_setiap_72jam").replaceAll("Ya","1").replaceAll("Tidak","0"));
                        ttlset_infus_setiap_72jam=ttlset_infus_setiap_72jam+set_infus_setiap_72jam;
                        pembagi++;
                    }else{
                        naset_infus_setiap_72jam++;
                    }

                    ttlpenilaian=ttlpenilaian+(((sebelum_melakukan_hand_hygiene+menggunakan_apd_lengkap+lokasi_pemasangan_sesuai+alat_yang_digunakan_steril+pembersihan_kulit+setelah_melakukan_hand_hygiene+perawatan_dressing_infus+spoit_yang_digunakan_disposible+memberi_tanggal_dan_jam_pemasangan_infus+set_infus_setiap_72jam)/pembagi)*100);
                    tabMode.addRow(new Object[]{
                        rs.getString("tanggal"),rs.getString("id_ruang"),rs.getString("nama_ruang"),rs.getString("sebelum_melakukan_hand_hygiene"),rs.getString("menggunakan_apd_lengkap"),
                        rs.getString("lokasi_pemasangan_sesuai"),rs.getString("alat_yang_digunakan_steril"),rs.getString("pembersihan_kulit"),rs.getString("setelah_melakukan_hand_hygiene"),rs.getString("perawatan_dressing_infus"),rs.getString("spoit_yang_digunakan_disposible"),rs.getString("memberi_tanggal_dan_jam_pemasangan_infus"),rs.getString("set_infus_setiap_72jam"),
                        Math.round(((sebelum_melakukan_hand_hygiene+menggunakan_apd_lengkap+lokasi_pemasangan_sesuai+alat_yang_digunakan_steril+pembersihan_kulit+setelah_melakukan_hand_hygiene+perawatan_dressing_infus+spoit_yang_digunakan_disposible+memberi_tanggal_dan_jam_pemasangan_infus+set_infus_setiap_72jam)/pembagi)*100)+" %"
                    });
                    i++;
                }
                i=i-1;
                if(i>0){
                    tabMode.addRow(new Object[]{
                        "","NA",":",""+nasebelum_melakukan_hand_hygiene,""+namenggunakan_apd_lengkap,""+nalokasi_pemasangan_sesuai,""+naalat_yang_digunakan_steril,""+napembersihan_kulit,""+nasetelah_melakukan_hand_hygiene,""+naperawatan_dressing_infus,""+naspoit_yang_digunakan_disposible,""+namemberi_tanggal_dan_jam_pemasangan_infus,""+naset_infus_setiap_72jam,
                        ""+(nasebelum_melakukan_hand_hygiene+namenggunakan_apd_lengkap+nalokasi_pemasangan_sesuai+naalat_yang_digunakan_steril+napembersihan_kulit+nasetelah_melakukan_hand_hygiene+naperawatan_dressing_infus+naspoit_yang_digunakan_disposible+namemberi_tanggal_dan_jam_pemasangan_infus+naset_infus_setiap_72jam)
                    });
                    tabMode.addRow(new Object[]{
                        "","Ya",":",""+ttlsebelum_melakukan_hand_hygiene,""+ttlmenggunakan_apd_lengkap,""+ttllokasi_pemasangan_sesuai,""+ttlalat_yang_digunakan_steril,""+ttlpembersihan_kulit,""+ttlsetelah_melakukan_hand_hygiene,""+ttlperawatan_dressing_infus,""+ttlspoit_yang_digunakan_disposible,""+ttlmemberi_tanggal_dan_jam_pemasangan_infus,""+ttlset_infus_setiap_72jam,""+(ttlsebelum_melakukan_hand_hygiene+ttlmenggunakan_apd_lengkap+ttllokasi_pemasangan_sesuai+ttlalat_yang_digunakan_steril+ttlpembersihan_kulit+ttlsetelah_melakukan_hand_hygiene+ttlperawatan_dressing_infus+ttlspoit_yang_digunakan_disposible+ttlmemberi_tanggal_dan_jam_pemasangan_infus+ttlset_infus_setiap_72jam)
                    });
                    tabMode.addRow(new Object[]{
                        "","Tidak",":",""+(i-ttlsebelum_melakukan_hand_hygiene-nasebelum_melakukan_hand_hygiene),""+(i-ttlmenggunakan_apd_lengkap-namenggunakan_apd_lengkap),""+(i-ttllokasi_pemasangan_sesuai-nalokasi_pemasangan_sesuai),""+(i-ttlalat_yang_digunakan_steril-naalat_yang_digunakan_steril),""+(i-ttlpembersihan_kulit-napembersihan_kulit),""+(i-ttlsetelah_melakukan_hand_hygiene-nasetelah_melakukan_hand_hygiene),""+(i-ttlperawatan_dressing_infus-naperawatan_dressing_infus),""+(i-ttlspoit_yang_digunakan_disposible-naspoit_yang_digunakan_disposible),""+(i-ttlmemberi_tanggal_dan_jam_pemasangan_infus-namemberi_tanggal_dan_jam_pemasangan_infus),""+(i-ttlset_infus_setiap_72jam-naset_infus_setiap_72jam),""+((i-ttlsebelum_melakukan_hand_hygiene-nasebelum_melakukan_hand_hygiene)+
                        (i-ttlmenggunakan_apd_lengkap-namenggunakan_apd_lengkap)+(i-ttllokasi_pemasangan_sesuai-nalokasi_pemasangan_sesuai)+(i-ttlalat_yang_digunakan_steril-naalat_yang_digunakan_steril)+(i-ttlpembersihan_kulit-napembersihan_kulit)+(i-ttlsetelah_melakukan_hand_hygiene-nasetelah_melakukan_hand_hygiene)+(i-ttlperawatan_dressing_infus-naperawatan_dressing_infus)+(i-ttlspoit_yang_digunakan_disposible-naspoit_yang_digunakan_disposible)+(i-ttlmemberi_tanggal_dan_jam_pemasangan_infus-namemberi_tanggal_dan_jam_pemasangan_infus)+(i-ttlset_infus_setiap_72jam-naset_infus_setiap_72jam))
                    });
                    tabMode.addRow(new Object[]{
                        "","Rata-rata",":",Math.round((ttlsebelum_melakukan_hand_hygiene/(i-nasebelum_melakukan_hand_hygiene))*100)+" %",Math.round((ttlmenggunakan_apd_lengkap/(i-namenggunakan_apd_lengkap))*100)+" %",Math.round((ttllokasi_pemasangan_sesuai/(i-nalokasi_pemasangan_sesuai))*100)+" %",
                        Math.round((ttlalat_yang_digunakan_steril/(i-naalat_yang_digunakan_steril))*100)+" %",Math.round((ttlpembersihan_kulit/(i-napembersihan_kulit))*100)+" %",Math.round((ttlsetelah_melakukan_hand_hygiene/(i-nasetelah_melakukan_hand_hygiene))*100)+" %",Math.round((ttlperawatan_dressing_infus/(i-naperawatan_dressing_infus))*100)+" %",Math.round((ttlspoit_yang_digunakan_disposible/(i-naspoit_yang_digunakan_disposible))*100)+" %",Math.round((ttlmemberi_tanggal_dan_jam_pemasangan_infus/(i-namemberi_tanggal_dan_jam_pemasangan_infus))*100)+" %",Math.round((ttlset_infus_setiap_72jam/(i-naset_infus_setiap_72jam))*100)+" %",Math.round(ttlpenilaian/i)+" %"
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
        LCount.setText(""+i);
    }
    
    public void emptTeks() {
        KdRuang.setText("");
        NmRuang.setText("");
        Tanggal.setDate(new Date());
        MelakukanHandHygiene.setSelectedIndex(0);
        Menggunakan_Apd.setSelectedIndex(0);
        LokasiPemasangan.setSelectedIndex(0);
        AlatYangSteril.setSelectedIndex(0);
        PembersihanKulit.setSelectedIndex(0);
        MelakukanHandHygieneSesudah.setSelectedIndex(0);
        PerawatanDressing.setSelectedIndex(0);
        SpoitDisposable.setSelectedIndex(0);
        PemberianTanggal.setSelectedIndex(0);
        SetInfus.setSelectedIndex(0);
        MelakukanHandHygiene.requestFocus();
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            if(!tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().equals("")){
                KdRuang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
                NmRuang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
                MelakukanHandHygiene.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
                Menggunakan_Apd.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
                LokasiPemasangan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
                AlatYangSteril.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
                PembersihanKulit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
                MelakukanHandHygieneSesudah.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
                PerawatanDressing.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
                SpoitDisposable.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
                PemberianTanggal.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
                SetInfus.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
                Jam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().substring(11,13));
                Menit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().substring(14,16));
                Detik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString().substring(17,19));
                Valid.SetTgl(Tanggal,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            }
        }
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            if(this.getHeight()>420){
                PanelInput.setPreferredSize(new Dimension(WIDTH,285));
            }else{
                PanelInput.setPreferredSize(new Dimension(WIDTH,this.getHeight()-122));
            }
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getaudit_bundle_plabsi());
        BtnHapus.setEnabled(akses.getaudit_bundle_plabsi());
        BtnEdit.setEnabled(akses.getaudit_bundle_plabsi());
        BtnPrint.setEnabled(akses.getaudit_bundle_plabsi());       
    }

    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkKejadian.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkKejadian.isSelected()==false){
                    nilai_jam =Jam.getSelectedIndex();
                    nilai_menit =Menit.getSelectedIndex();
                    nilai_detik =Detik.getSelectedIndex();
                }

                // Jika nilai JAM lebih kecil dari 10 (hanya 1 digit)
                if (nilai_jam <= 9) {
                    // Tambahkan "0" didepannya
                    nol_jam = "0";
                }
                // Jika nilai MENIT lebih kecil dari 10 (hanya 1 digit)
                if (nilai_menit <= 9) {
                    // Tambahkan "0" didepannya
                    nol_menit = "0";
                }
                // Jika nilai DETIK lebih kecil dari 10 (hanya 1 digit)
                if (nilai_detik <= 9) {
                    // Tambahkan "0" didepannya
                    nol_detik = "0";
                }
                // Membuat String JAM, MENIT, DETIK
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                // Menampilkan pada Layar
                //tampil_jam.setText("  " + jam + " : " + menit + " : " + detik + "  ");
                Jam.setSelectedItem(jam);
                Menit.setSelectedItem(menit);
                Detik.setSelectedItem(detik);
            }
        };
        // Timer
        timerJam = new javax.swing.Timer(1000, taskPerformer);
        timerJam.start();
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
        if (timerJam != null) {
            timerJam.stop();
        }
        executor.shutdownNow();
        super.dispose();
    }
    
    @Override
    public void addNotify() {
        super.addNotify();
        if (timerJam != null && !timerJam.isRunning()) {
            timerJam.start();
        }
    }
}
