/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
 */

package laporan;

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
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;
import simrskhanza.DlgCariPoli;
import simrskhanza.DlgKabupaten;
import simrskhanza.DlgKecamatan;
import simrskhanza.DlgKelurahan;
import simrskhanza.DlgCariCaraBayar;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.SwingUtilities;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

/**
 *
 * @author perpustakaan
 */
public final class DlgKunjunganRadRalan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private int i=0,laki=0,per=0,jmldiagnosa=0,jmlnolab=0;   
    private String umurlk="",umurpr="",kddiangnosa="",diagnosa="",no_lab="",tindakan="";
    private DlgCariDokter dokter;
    private DlgCariCaraBayar penjab;
    private DlgKabupaten kabupaten;
    private DlgKecamatan kecamatan;
    private DlgKelurahan kelurahan;
    private DlgCariPoli poli;
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgKunjunganRadRalan(java.awt.Frame parent, boolean modal) {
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
        setSize(885,674);

        Object[] rowRwJlDr={
            "No.","Tanggal & Jam","No.Radiologi","No.RM","Nama Pasien","L","P",
            "Alamat","Kode","Diagnosa","Pemeriksaan","Dokter Perujuk/Pengirim","Asal Poli"
        };
        tabMode=new DefaultTableModel(null,rowRwJlDr){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal.setModel(tabMode);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 13; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(115);
            }else if(i==2){
                column.setPreferredWidth(90);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(170);
            }else if(i==5){
                column.setPreferredWidth(40);
            }else if(i==6){
                column.setPreferredWidth(40);
            }else if(i==7){
                column.setPreferredWidth(170);
            }else if(i==8){
                column.setPreferredWidth(50);
            }else if(i==9){
                column.setPreferredWidth(170);
            }else if(i==10){
                column.setPreferredWidth(180);
            }else if(i==11){
                column.setPreferredWidth(180);
            }else if(i==12){
                column.setPreferredWidth(130);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((int)90).getKata(TCari));
        ChkInput.setSelected(false);
        isForm();
        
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
        TKd = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        FormInput = new widget.panelisi();
        label17 = new widget.Label();
        kdpoli = new widget.TextBox();
        nmpoli = new widget.TextBox();
        label19 = new widget.Label();
        kdpenjab = new widget.TextBox();
        nmpenjab = new widget.TextBox();
        label20 = new widget.Label();
        kddokter = new widget.TextBox();
        nmdokter = new widget.TextBox();
        label21 = new widget.Label();
        nmkabupaten = new widget.TextBox();
        label22 = new widget.Label();
        nmkecamatan = new widget.TextBox();
        nmkelurahan = new widget.TextBox();
        label23 = new widget.Label();
        BtnSeek4 = new widget.Button();
        BtnSeek3 = new widget.Button();
        BtnSeek5 = new widget.Button();
        BtnSeek6 = new widget.Button();
        BtnSeek7 = new widget.Button();
        BtnSeek2 = new widget.Button();
        BtnSeek8 = new widget.Button();
        BtnSeek9 = new widget.Button();
        BtnSeek10 = new widget.Button();
        BtnSeek11 = new widget.Button();
        BtnSeek12 = new widget.Button();
        BtnSeek13 = new widget.Button();

        TKd.setForeground(new java.awt.Color(255, 255, 255));
        TKd.setName("TKd"); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Kunjungan Radiologi Rawat Jalan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setName("tbBangsal"); // NOI18N
        tbBangsal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbBangsalMouseClicked(evt);
            }
        });
        tbBangsal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbBangsalKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbBangsal);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass5.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(25, 23));
        panelGlass5.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass5.add(Tgl2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass5.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(155, 23));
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

        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(30, 23));
        panelGlass5.add(jLabel7);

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
        panelGlass5.add(BtnPrint);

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
        panelGlass5.add(BtnKeluar);

        internalFrame1.add(panelGlass5, java.awt.BorderLayout.PAGE_END);

        PanelInput.setBackground(new java.awt.Color(255, 255, 255));
        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('M');
        ChkInput.setText(".: Filter Data");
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

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 104));
        FormInput.setLayout(null);

        label17.setText("Unit/Poli :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(35, 23));
        FormInput.add(label17);
        label17.setBounds(0, 10, 75, 23);

        kdpoli.setEditable(false);
        kdpoli.setName("kdpoli"); // NOI18N
        kdpoli.setPreferredSize(new java.awt.Dimension(75, 23));
        kdpoli.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdpoliKeyPressed(evt);
            }
        });
        FormInput.add(kdpoli);
        kdpoli.setBounds(78, 10, 85, 23);

        nmpoli.setEditable(false);
        nmpoli.setName("nmpoli"); // NOI18N
        nmpoli.setPreferredSize(new java.awt.Dimension(215, 23));
        FormInput.add(nmpoli);
        nmpoli.setBounds(165, 10, 228, 23);

        label19.setText("Cara Bayar :");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(100, 23));
        FormInput.add(label19);
        label19.setBounds(0, 70, 75, 23);

        kdpenjab.setEditable(false);
        kdpenjab.setName("kdpenjab"); // NOI18N
        kdpenjab.setPreferredSize(new java.awt.Dimension(75, 23));
        kdpenjab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdpenjabKeyPressed(evt);
            }
        });
        FormInput.add(kdpenjab);
        kdpenjab.setBounds(78, 70, 85, 23);

        nmpenjab.setEditable(false);
        nmpenjab.setName("nmpenjab"); // NOI18N
        nmpenjab.setPreferredSize(new java.awt.Dimension(215, 23));
        FormInput.add(nmpenjab);
        nmpenjab.setBounds(165, 70, 228, 23);

        label20.setText("Perujuk :");
        label20.setName("label20"); // NOI18N
        label20.setPreferredSize(new java.awt.Dimension(35, 23));
        FormInput.add(label20);
        label20.setBounds(0, 40, 75, 23);

        kddokter.setEditable(false);
        kddokter.setName("kddokter"); // NOI18N
        kddokter.setPreferredSize(new java.awt.Dimension(75, 23));
        kddokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kddokterKeyPressed(evt);
            }
        });
        FormInput.add(kddokter);
        kddokter.setBounds(78, 40, 85, 23);

        nmdokter.setEditable(false);
        nmdokter.setName("nmdokter"); // NOI18N
        nmdokter.setPreferredSize(new java.awt.Dimension(215, 23));
        FormInput.add(nmdokter);
        nmdokter.setBounds(165, 40, 228, 23);

        label21.setText("Kab/Kota :");
        label21.setName("label21"); // NOI18N
        label21.setPreferredSize(new java.awt.Dimension(100, 23));
        FormInput.add(label21);
        label21.setBounds(429, 10, 87, 23);

        nmkabupaten.setEditable(false);
        nmkabupaten.setName("nmkabupaten"); // NOI18N
        nmkabupaten.setPreferredSize(new java.awt.Dimension(215, 23));
        FormInput.add(nmkabupaten);
        nmkabupaten.setBounds(519, 10, 260, 23);

        label22.setText("Kecamatan :");
        label22.setName("label22"); // NOI18N
        label22.setPreferredSize(new java.awt.Dimension(100, 23));
        FormInput.add(label22);
        label22.setBounds(429, 40, 87, 23);

        nmkecamatan.setEditable(false);
        nmkecamatan.setName("nmkecamatan"); // NOI18N
        nmkecamatan.setPreferredSize(new java.awt.Dimension(215, 23));
        FormInput.add(nmkecamatan);
        nmkecamatan.setBounds(519, 40, 260, 23);

        nmkelurahan.setEditable(false);
        nmkelurahan.setName("nmkelurahan"); // NOI18N
        nmkelurahan.setPreferredSize(new java.awt.Dimension(215, 23));
        FormInput.add(nmkelurahan);
        nmkelurahan.setBounds(519, 70, 260, 23);

        label23.setText("Kelurahan :");
        label23.setName("label23"); // NOI18N
        label23.setPreferredSize(new java.awt.Dimension(100, 23));
        FormInput.add(label23);
        label23.setBounds(429, 70, 87, 23);

        BtnSeek4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek4.setMnemonic('3');
        BtnSeek4.setToolTipText("Alt+3");
        BtnSeek4.setName("BtnSeek4"); // NOI18N
        BtnSeek4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek4ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek4);
        BtnSeek4.setBounds(396, 40, 28, 23);

        BtnSeek3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek3.setMnemonic('3');
        BtnSeek3.setToolTipText("Alt+3");
        BtnSeek3.setName("BtnSeek3"); // NOI18N
        BtnSeek3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek3ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek3);
        BtnSeek3.setBounds(396, 70, 28, 23);

        BtnSeek5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek5.setMnemonic('3');
        BtnSeek5.setToolTipText("Alt+3");
        BtnSeek5.setName("BtnSeek5"); // NOI18N
        BtnSeek5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek5ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek5);
        BtnSeek5.setBounds(782, 10, 28, 23);

        BtnSeek6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek6.setMnemonic('3');
        BtnSeek6.setToolTipText("Alt+3");
        BtnSeek6.setName("BtnSeek6"); // NOI18N
        BtnSeek6.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek6ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek6);
        BtnSeek6.setBounds(782, 40, 28, 23);

        BtnSeek7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek7.setMnemonic('3');
        BtnSeek7.setToolTipText("Alt+3");
        BtnSeek7.setName("BtnSeek7"); // NOI18N
        BtnSeek7.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek7ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek7);
        BtnSeek7.setBounds(782, 70, 28, 23);

        BtnSeek2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek2.setMnemonic('3');
        BtnSeek2.setToolTipText("Alt+3");
        BtnSeek2.setName("BtnSeek2"); // NOI18N
        BtnSeek2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek2ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek2);
        BtnSeek2.setBounds(396, 10, 28, 23);

        BtnSeek8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek8.setMnemonic('3');
        BtnSeek8.setToolTipText("Alt+3");
        BtnSeek8.setName("BtnSeek8"); // NOI18N
        BtnSeek8.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek8ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek8);
        BtnSeek8.setBounds(396, 40, 28, 23);

        BtnSeek9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek9.setMnemonic('3');
        BtnSeek9.setToolTipText("Alt+3");
        BtnSeek9.setName("BtnSeek9"); // NOI18N
        BtnSeek9.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek9ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek9);
        BtnSeek9.setBounds(396, 70, 28, 23);

        BtnSeek10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek10.setMnemonic('3');
        BtnSeek10.setToolTipText("Alt+3");
        BtnSeek10.setName("BtnSeek10"); // NOI18N
        BtnSeek10.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek10ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek10);
        BtnSeek10.setBounds(782, 10, 28, 23);

        BtnSeek11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek11.setMnemonic('3');
        BtnSeek11.setToolTipText("Alt+3");
        BtnSeek11.setName("BtnSeek11"); // NOI18N
        BtnSeek11.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek11ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek11);
        BtnSeek11.setBounds(782, 40, 28, 23);

        BtnSeek12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek12.setMnemonic('3');
        BtnSeek12.setToolTipText("Alt+3");
        BtnSeek12.setName("BtnSeek12"); // NOI18N
        BtnSeek12.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek12ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek12);
        BtnSeek12.setBounds(782, 70, 28, 23);

        BtnSeek13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSeek13.setMnemonic('3');
        BtnSeek13.setToolTipText("Alt+3");
        BtnSeek13.setName("BtnSeek13"); // NOI18N
        BtnSeek13.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnSeek13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSeek13ActionPerformed(evt);
            }
        });
        FormInput.add(BtnSeek13);
        BtnSeek13.setBounds(396, 10, 28, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(ceksukses==false){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                //TCari.requestFocus();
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
                                            append("<td valign='top' colspan='13' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN KUNJUNGAN RADIOLOGI RAWAT JALAN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal & Jam</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Radiologi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>L</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>P</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alamat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosa</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk/Pengirim</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Asal Poli</b></td>").
                                        append("</tr>");
                            for(i=0;i<tabMode.getRowCount();i++){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,7).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,8).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,12).toString()).append("</td>").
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

                            f = new File("LaporanKunjunganRadiologiRawatJalan.html");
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
                                                append("<font size='2' face='Tahoma'>LAPORAN KUNJUNGAN RADIOLOGI RAWAT JALAN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal & Jam</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Radiologi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>L</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>P</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alamat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosa</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk/Pengirim</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Asal Poli</b></td>").
                                        append("</tr>");
                            for(i=0;i<tabMode.getRowCount();i++){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,7).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,8).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,12).toString()).append("</td>").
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

                            f = new File("LaporanKunjunganRadiologiRawatJalan.wps");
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
                                                append("<font size='2' face='Tahoma'>LAPORAN KUNJUNGAN RADIOLOGI RAWAT JALAN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal & Jam</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Radiologi</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>L</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>P</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alamat</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosa</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Perujuk/Pengirim</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Asal Poli</b></td>").
                                        append("</tr>");
                            for(i=0;i<tabMode.getRowCount();i++){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,4).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,5).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,6).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,7).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,8).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,9).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                                append("<td valign='top'>").append(tbBangsal.getValueAt(i,12).toString()).append("</td>").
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

                            f = new File("LaporanKunjunganRadiologiRawatJalan.xls");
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
                                "\"No.\";\"Tanggal & Jam\";\"No.Radiologi\";\"No.RM\";\"Nama Pasien\";\"L\";\"P\";\"Alamat\";\"Kode\";\"Diagnosa\";\"Pemeriksaan\";\"Dokter Perujuk/Pengirim\";\"Asal Poli\"\n"
                            );
                            for(i=0;i<tabMode.getRowCount();i++){
                                htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal.getValueAt(i,8).toString()).append("\";\"").append(tbBangsal.getValueAt(i,9).toString()).append("\";\"").append(tbBangsal.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal.getValueAt(i,11).toString()).append("\";\"").append(tbBangsal.getValueAt(i,12).toString()).append("\"\n");
                            }
                            f = new File("LaporanKunjunganRadiologiRawatJalan.csv");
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
                            param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem());
                            if(nmdokter.getText().equals("")){
                                param.put("perujuk","Semua Perujuk/Pengirim");
                            }else{
                                param.put("perujuk",nmdokter.getText());
                            }
                            if(nmpoli.getText().equals("")){
                                param.put("unit","Semua Unit/Poli");
                            }else{
                                param.put("unit",nmpoli.getText());
                            }
                            if(nmpenjab.getText().equals("")){
                                param.put("carabayar","Semua Cara Bayar");
                            }else{
                                param.put("carabayar",nmpenjab.getText());
                            }
                            if(nmkabupaten.getText().equals("")){
                                param.put("kab","Semua Kabupaten");
                            }else{
                                param.put("kab",nmkabupaten.getText());
                            }
                            if(nmkecamatan.getText().equals("")){
                                param.put("kec","Semua Kecamatan");
                            }else{
                                param.put("kec",nmkecamatan.getText());
                            }
                            if(nmkelurahan.getText().equals("")){
                                param.put("kel","Semua Kelurahan");
                            }else{
                                param.put("kel",nmkelurahan.getText());
                            }

                            param.put("tanggal",Tgl2.getDate());
                            StringBuilder iyemcetak = new StringBuilder();
                            for(int r=0;r<tabMode.getRowCount();r++){
                                try {
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(r,0).toString())).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(r,1).toString())).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(r,2).toString())).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(r,3).toString())).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode.getValueAt(r,4).toString())).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabMode.getValueAt(r,5).toString())).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabMode.getValueAt(r,6).toString())).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabMode.getValueAt(r,7).toString())).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabMode.getValueAt(r,8).toString())).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabMode.getValueAt(r,9).toString())).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabMode.getValueAt(r,10).toString())).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabMode.getValueAt(r,11).toString())).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode.getValueAt(r,12).toString())).append("\"").
                                                append("},");
                                } catch (Exception e) {
                                }
                            }

                            Valid.MyReportjson("rptKunjunganRadRalan.jasper","report","::[ Laporan Kunjungan Radiologi Rawat Jalan ]::",iyemcetak,param);
                            iyemcetak=null;

                            break;
                    }
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }
            }
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
        }
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            //Valid.pindah(evt, BtnHapus, BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnKeluar,TKd);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void tbBangsalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbBangsalMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbBangsalMouseClicked

    private void tbBangsalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbBangsalKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbBangsalKeyPressed

private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
       runBackground(() ->tampil());
}//GEN-LAST:event_BtnCariActionPerformed

private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            runBackground(() ->tampil());
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            Valid.pindah(evt, TKd, BtnPrint);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
           TCari.setText("");
           kdpoli.setText("");
           nmpoli.setText("");
           kddokter.setText("");
           nmdokter.setText("");
           kdpenjab.setText("");
           nmpenjab.setText("");
           nmkabupaten.setText("");
           nmkecamatan.setText("");
           nmkelurahan.setText("");
           runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void kdpoliKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdpoliKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select poliklinik.nm_poli from poliklinik where poliklinik.kd_poli=?", nmpoli,kdpoli.getText());
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnAll.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Tgl2.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnSeek2ActionPerformed(null);
        }
    }//GEN-LAST:event_kdpoliKeyPressed

    private void kdpenjabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdpenjabKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnAll.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Tgl2.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnSeek2ActionPerformed(null);
        }
    }//GEN-LAST:event_kdpenjabKeyPressed

    private void kddokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kddokterKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_kddokterKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void BtnSeek4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek4ActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        kddokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                        nmdokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    }
                    kddokter.requestFocus();
                    dokter=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    dokter.emptTeks();
                }
            });

            dokter.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        dokter.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        if (!dokter.isVisible()) {
            dokter.isCek();
        }

        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnSeek4ActionPerformed

    private void BtnSeek3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek3ActionPerformed
        if (penjab == null || !penjab.isDisplayable()) {
            penjab=new DlgCariCaraBayar(null,false);
            penjab.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penjab.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penjab.getTable().getSelectedRow()!= -1){
                        kdpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),1).toString());
                        nmpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),2).toString());
                    }
                    kdpenjab.requestFocus();
                    penjab=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    penjab.emptTeks();
                }
            });

            penjab.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penjab.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            penjab.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penjab.setLocationRelativeTo(internalFrame1);
        }
        if (penjab == null) return;
        if (!penjab.isVisible()) {
            penjab.isCek();
        }

        if (penjab.isVisible()) {
            penjab.toFront();
            return;
        }
        penjab.setVisible(true);
    }//GEN-LAST:event_BtnSeek3ActionPerformed

    private void BtnSeek5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek5ActionPerformed
        if (kabupaten == null || !kabupaten.isDisplayable()) {
            kabupaten=new DlgKabupaten(null,false);
            kabupaten.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            kabupaten.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(kabupaten.getTable().getSelectedRow()!= -1){
                        nmkabupaten.setText(kabupaten.getTable().getValueAt(kabupaten.getTable().getSelectedRow(),0).toString());
                    }
                    nmkabupaten.requestFocus();
                    kabupaten=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    kabupaten.emptTeks();
                }
            });

            kabupaten.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        kabupaten.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            kabupaten.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kabupaten.setLocationRelativeTo(internalFrame1);
        }
        if (kabupaten == null) return;

        if (kabupaten.isVisible()) {
            kabupaten.toFront();
            return;
        }
        kabupaten.setVisible(true);
    }//GEN-LAST:event_BtnSeek5ActionPerformed

    private void BtnSeek6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek6ActionPerformed
        if(nmkabupaten.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih Kabupaten terlebih dahulu..!!");
        }else{
            if (kecamatan == null || !kecamatan.isDisplayable()) {
                kecamatan=new DlgKecamatan(null,false);
                kecamatan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                kecamatan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        if(kecamatan.getTable().getSelectedRow()!= -1){
                            nmkecamatan.setText(kecamatan.getTable().getValueAt(kecamatan.getTable().getSelectedRow(),0).toString());
                        }
                        nmkecamatan.requestFocus();
                        kecamatan=null;
                    }
                    @Override
                    public void windowActivated(WindowEvent e) {
                        kecamatan.emptTeks();
                    }
                });

                kecamatan.getTable().addKeyListener(new KeyListener() {
                    @Override
                    public void keyTyped(KeyEvent e) {}
                    @Override
                    public void keyPressed(KeyEvent e) {
                        if(e.getKeyCode()==KeyEvent.VK_SPACE){
                            kecamatan.dispose();
                        }
                    }
                    @Override
                    public void keyReleased(KeyEvent e) {}
                });
                kecamatan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                kecamatan.setLocationRelativeTo(internalFrame1);
            }
            if (kecamatan == null) return;

            if (kecamatan.isVisible()) {
                kecamatan.toFront();
                return;
            }
            kecamatan.setVisible(true);
        }
    }//GEN-LAST:event_BtnSeek6ActionPerformed

    private void BtnSeek7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek7ActionPerformed
        if(nmkecamatan.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih Kecamatan terlebih dahulu..!!");
        }else{
            if (kelurahan == null || !kelurahan.isDisplayable()) {
                kelurahan=new DlgKelurahan(null,false);
                kelurahan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                kelurahan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        if(kelurahan.getTable().getSelectedRow()!= -1){
                            nmkelurahan.setText(kelurahan.getTable().getValueAt(kelurahan.getTable().getSelectedRow(),0).toString());
                        }
                        nmkelurahan.requestFocus();
                        kelurahan=null;
                    }
                    @Override
                    public void windowActivated(WindowEvent e) {
                        kelurahan.emptTeks();
                    }
                });

                kelurahan.getTable().addKeyListener(new KeyListener() {
                    @Override
                    public void keyTyped(KeyEvent e) {}
                    @Override
                    public void keyPressed(KeyEvent e) {
                        if(e.getKeyCode()==KeyEvent.VK_SPACE){
                            kelurahan.dispose();
                        }
                    }
                    @Override
                    public void keyReleased(KeyEvent e) {}
                });
                kelurahan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                kelurahan.setLocationRelativeTo(internalFrame1);
            }
            if (kelurahan == null) return;

            if (kelurahan.isVisible()) {
                kelurahan.toFront();
                return;
            }
            kelurahan.setVisible(true);
        }
    }//GEN-LAST:event_BtnSeek7ActionPerformed

    private void BtnSeek2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek2ActionPerformed
        if (poli == null || !poli.isDisplayable()) {
            poli=new DlgCariPoli(null,false);
            poli.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            poli.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(poli.getTable().getSelectedRow()!= -1){
                        kdpoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),0).toString());
                        nmpoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),1).toString());
                    }
                    kdpoli.requestFocus();
                    poli=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    poli.emptTeks();
                }
            });

            poli.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            poli.setLocationRelativeTo(internalFrame1);
        }
        if (poli == null) return;
        if (!poli.isVisible()) {
            poli.isCek();
        }

        if (poli.isVisible()) {
            poli.toFront();
            return;
        }
        poli.setVisible(true);
    }//GEN-LAST:event_BtnSeek2ActionPerformed

    private void BtnSeek8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek8ActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        kddokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                        nmdokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    }
                    kddokter.requestFocus();
                    dokter=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    dokter.emptTeks();
                }
            });

            dokter.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        dokter.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        if (!dokter.isVisible()) {
            dokter.isCek();
        }

        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnSeek8ActionPerformed

    private void BtnSeek9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek9ActionPerformed
        if (penjab == null || !penjab.isDisplayable()) {
            penjab=new DlgCariCaraBayar(null,false);
            penjab.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penjab.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penjab.getTable().getSelectedRow()!= -1){
                        kdpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),1).toString());
                        nmpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),2).toString());
                    }
                    kdpenjab.requestFocus();
                    penjab=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    penjab.emptTeks();
                }
            });

            penjab.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penjab.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            penjab.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penjab.setLocationRelativeTo(internalFrame1);
        }
        if (penjab == null) return;
        if (!penjab.isVisible()) {
            penjab.isCek();
        }

        if (penjab.isVisible()) {
            penjab.toFront();
            return;
        }
        penjab.setVisible(true);
    }//GEN-LAST:event_BtnSeek9ActionPerformed

    private void BtnSeek10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek10ActionPerformed
        if (kabupaten == null || !kabupaten.isDisplayable()) {
            kabupaten=new DlgKabupaten(null,false);
            kabupaten.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            kabupaten.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(kabupaten.getTable().getSelectedRow()!= -1){
                        nmkabupaten.setText(kabupaten.getTable().getValueAt(kabupaten.getTable().getSelectedRow(),0).toString());
                    }
                    nmkabupaten.requestFocus();
                    kabupaten=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    kabupaten.emptTeks();
                }
            });

            kabupaten.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        kabupaten.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            kabupaten.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kabupaten.setLocationRelativeTo(internalFrame1);
        }
        if (kabupaten == null) return;

        if (kabupaten.isVisible()) {
            kabupaten.toFront();
            return;
        }
        kabupaten.setVisible(true);
    }//GEN-LAST:event_BtnSeek10ActionPerformed

    private void BtnSeek11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek11ActionPerformed
        if(nmkabupaten.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih Kabupaten terlebih dahulu..!!");
        }else{
            if (kecamatan == null || !kecamatan.isDisplayable()) {
                kecamatan=new DlgKecamatan(null,false);
                kecamatan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                kecamatan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        if(kecamatan.getTable().getSelectedRow()!= -1){
                            nmkecamatan.setText(kecamatan.getTable().getValueAt(kecamatan.getTable().getSelectedRow(),0).toString());
                        }
                        nmkecamatan.requestFocus();
                        kecamatan=null;
                    }
                    @Override
                    public void windowActivated(WindowEvent e) {
                        kecamatan.emptTeks();
                    }
                });

                kecamatan.getTable().addKeyListener(new KeyListener() {
                    @Override
                    public void keyTyped(KeyEvent e) {}
                    @Override
                    public void keyPressed(KeyEvent e) {
                        if(e.getKeyCode()==KeyEvent.VK_SPACE){
                            kecamatan.dispose();
                        }
                    }
                    @Override
                    public void keyReleased(KeyEvent e) {}
                });
                kecamatan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                kecamatan.setLocationRelativeTo(internalFrame1);
            }
            if (kecamatan == null) return;

            if (kecamatan.isVisible()) {
                kecamatan.toFront();
                return;
            }
            kecamatan.setVisible(true);
        }
    }//GEN-LAST:event_BtnSeek11ActionPerformed

    private void BtnSeek12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek12ActionPerformed
        if(nmkecamatan.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih Kecamatan terlebih dahulu..!!");
        }else{
            if (kelurahan == null || !kelurahan.isDisplayable()) {
                kelurahan=new DlgKelurahan(null,false);
                kelurahan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                kelurahan.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        if(kelurahan.getTable().getSelectedRow()!= -1){
                            nmkelurahan.setText(kelurahan.getTable().getValueAt(kelurahan.getTable().getSelectedRow(),0).toString());
                        }
                        nmkelurahan.requestFocus();
                        kelurahan=null;
                    }
                    @Override
                    public void windowActivated(WindowEvent e) {
                        kelurahan.emptTeks();
                    }
                });

                kelurahan.getTable().addKeyListener(new KeyListener() {
                    @Override
                    public void keyTyped(KeyEvent e) {}
                    @Override
                    public void keyPressed(KeyEvent e) {
                        if(e.getKeyCode()==KeyEvent.VK_SPACE){
                            kelurahan.dispose();
                        }
                    }
                    @Override
                    public void keyReleased(KeyEvent e) {}
                });
                kelurahan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                kelurahan.setLocationRelativeTo(internalFrame1);
            }
            if (kelurahan == null) return;

            if (kelurahan.isVisible()) {
                kelurahan.toFront();
                return;
            }
            kelurahan.setVisible(true);
        }
    }//GEN-LAST:event_BtnSeek12ActionPerformed

    private void BtnSeek13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek13ActionPerformed
        if (poli == null || !poli.isDisplayable()) {
            poli=new DlgCariPoli(null,false);
            poli.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            poli.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(poli.getTable().getSelectedRow()!= -1){
                        kdpoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),0).toString());
                        nmpoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),1).toString());
                    }
                    kdpoli.requestFocus();
                    poli=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    poli.emptTeks();
                }
            });

            poli.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            poli.setLocationRelativeTo(internalFrame1);
        }
        if (poli == null) return;
        if (!poli.isVisible()) {
            poli.isCek();
        }

        if (poli.isVisible()) {
            poli.toFront();
            return;
        }
        poli.setVisible(true);
    }//GEN-LAST:event_BtnSeek13ActionPerformed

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
            DlgKunjunganRadRalan dialog = new DlgKunjunganRadRalan(new javax.swing.JFrame(), true);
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
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSeek10;
    private widget.Button BtnSeek11;
    private widget.Button BtnSeek12;
    private widget.Button BtnSeek13;
    private widget.Button BtnSeek2;
    private widget.Button BtnSeek3;
    private widget.Button BtnSeek4;
    private widget.Button BtnSeek5;
    private widget.Button BtnSeek6;
    private widget.Button BtnSeek7;
    private widget.Button BtnSeek8;
    private widget.Button BtnSeek9;
    private widget.CekBox ChkInput;
    private widget.panelisi FormInput;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TKd;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.TextBox kddokter;
    private widget.TextBox kdpenjab;
    private widget.TextBox kdpoli;
    private widget.Label label11;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label19;
    private widget.Label label20;
    private widget.Label label21;
    private widget.Label label22;
    private widget.Label label23;
    private widget.TextBox nmdokter;
    private widget.TextBox nmkabupaten;
    private widget.TextBox nmkecamatan;
    private widget.TextBox nmkelurahan;
    private widget.TextBox nmpenjab;
    private widget.TextBox nmpoli;
    private widget.panelisi panelGlass5;
    private widget.Table tbBangsal;
    // End of variables declaration//GEN-END:variables

    private void tampil(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode);   
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,periksa_radiologi.tgl_periksa,periksa_radiologi.jam,periksa_radiologi.dokter_perujuk, " +
                    "dokter.nm_dokter,reg_periksa.no_rkm_medis,pasien.nm_pasien,poliklinik.nm_poli,"+
                    "concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab)as almt_pj,"+
                    "pasien.jk,concat(reg_periksa.umurdaftar,reg_periksa.sttsumur) as umur " +
                    "from periksa_radiologi inner join reg_periksa inner join dokter inner join pasien inner join poliklinik inner join penjab " +
                    "inner join kabupaten inner join kecamatan inner join kelurahan "+
                    "on periksa_radiologi.dokter_perujuk=dokter.kd_dokter and periksa_radiologi.no_rawat=reg_periksa.no_rawat " +
                    "and reg_periksa.no_rkm_medis=pasien.no_rkm_medis and reg_periksa.kd_pj=penjab.kd_pj " +
                    "and reg_periksa.kd_poli=poliklinik.kd_poli and pasien.kd_kab=kabupaten.kd_kab and pasien.kd_kec=kecamatan.kd_kec and pasien.kd_kel=kelurahan.kd_kel " +
                    "where periksa_radiologi.status='Ralan' and periksa_radiologi.tgl_periksa between ? and ? and poliklinik.nm_poli like ? and dokter.nm_dokter like ? and penjab.png_jawab like ? and kabupaten.nm_kab like ? and kecamatan.nm_kec like ? and kelurahan.nm_kel like ? and poliklinik.nm_poli like ? or " +
                    "periksa_radiologi.status='Ralan' and periksa_radiologi.tgl_periksa between ? and ? and poliklinik.nm_poli like ? and dokter.nm_dokter like ? and penjab.png_jawab like ? and kabupaten.nm_kab like ? and kecamatan.nm_kec like ? and kelurahan.nm_kel like ? and dokter.nm_dokter like ? or " +
                    "periksa_radiologi.status='Ralan' and periksa_radiologi.tgl_periksa between ? and ? and poliklinik.nm_poli like ? and dokter.nm_dokter like ? and penjab.png_jawab like ? and kabupaten.nm_kab like ? and kecamatan.nm_kec like ? and kelurahan.nm_kel like ? and reg_periksa.no_rkm_medis like ? or " +
                    "periksa_radiologi.status='Ralan' and periksa_radiologi.tgl_periksa between ? and ? and poliklinik.nm_poli like ? and dokter.nm_dokter like ? and penjab.png_jawab like ? and kabupaten.nm_kab like ? and kecamatan.nm_kec like ? and kelurahan.nm_kel like ? and pasien.nm_pasien like ? or " +
                    "periksa_radiologi.status='Ralan' and periksa_radiologi.tgl_periksa between ? and ? and poliklinik.nm_poli like ? and dokter.nm_dokter like ? and penjab.png_jawab like ? and kabupaten.nm_kab like ? and kecamatan.nm_kec like ? and kelurahan.nm_kel like ? and pasien.alamat like ? "+
                    "group by reg_periksa.no_rawat,periksa_radiologi.tgl_periksa,periksa_radiologi.jam order by periksa_radiologi.tgl_periksa,reg_periksa.jam_reg");
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+nmpoli.getText().trim()+"%");
                ps.setString(4,"%"+nmdokter.getText().trim()+"%");
                ps.setString(5,"%"+nmpenjab.getText().trim()+"%");
                ps.setString(6,"%"+nmkabupaten.getText().trim()+"%");
                ps.setString(7,"%"+nmkecamatan.getText().trim()+"%");
                ps.setString(8,"%"+nmkelurahan.getText().trim()+"%");
                ps.setString(9,"%"+TCari.getText().trim()+"%");
                ps.setString(10,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(11,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(12,"%"+nmpoli.getText().trim()+"%");
                ps.setString(13,"%"+nmdokter.getText().trim()+"%");
                ps.setString(14,"%"+nmpenjab.getText().trim()+"%");
                ps.setString(15,"%"+nmkabupaten.getText().trim()+"%");
                ps.setString(16,"%"+nmkecamatan.getText().trim()+"%");
                ps.setString(17,"%"+nmkelurahan.getText().trim()+"%");
                ps.setString(18,"%"+TCari.getText().trim()+"%");
                ps.setString(19,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(20,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(21,"%"+nmpoli.getText().trim()+"%");
                ps.setString(22,"%"+nmdokter.getText().trim()+"%");
                ps.setString(23,"%"+nmpenjab.getText().trim()+"%");
                ps.setString(24,"%"+nmkabupaten.getText().trim()+"%");
                ps.setString(25,"%"+nmkecamatan.getText().trim()+"%");
                ps.setString(26,"%"+nmkelurahan.getText().trim()+"%");
                ps.setString(27,"%"+TCari.getText().trim()+"%");
                ps.setString(28,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(29,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(30,"%"+nmpoli.getText().trim()+"%");
                ps.setString(31,"%"+nmdokter.getText().trim()+"%");
                ps.setString(32,"%"+nmpenjab.getText().trim()+"%");
                ps.setString(33,"%"+nmkabupaten.getText().trim()+"%");
                ps.setString(34,"%"+nmkecamatan.getText().trim()+"%");
                ps.setString(35,"%"+nmkelurahan.getText().trim()+"%");
                ps.setString(36,"%"+TCari.getText().trim()+"%");
                ps.setString(37,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(38,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(39,"%"+nmpoli.getText().trim()+"%");
                ps.setString(40,"%"+nmdokter.getText().trim()+"%");
                ps.setString(41,"%"+nmpenjab.getText().trim()+"%");
                ps.setString(42,"%"+nmkabupaten.getText().trim()+"%");
                ps.setString(43,"%"+nmkecamatan.getText().trim()+"%");
                ps.setString(44,"%"+nmkelurahan.getText().trim()+"%");
                ps.setString(45,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;   
                laki=0;per=0;jmldiagnosa=0;jmlnolab=0;
                while(rs.next()){
                    umurlk="";
                    umurpr="";
                    switch (rs.getString("jk")) {
                        case "L":
                            umurlk=rs.getString("umur");
                            laki++;
                            break;
                        case "P":
                            umurpr=rs.getString("umur");
                            per++;
                            break;
                    }
                    diagnosa="";
                    kddiangnosa="";
                    ps2=koneksi.prepareStatement("select penyakit.kd_penyakit,penyakit.nm_penyakit from penyakit inner join diagnosa_pasien " +
                        "on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit " +
                        "where diagnosa_pasien.no_rawat=? order by prioritas asc limit 1");
                    try {
                        ps2.setString(1,rs.getString("no_rawat"));
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            kddiangnosa=rs2.getString(1);
                            diagnosa=rs2.getString(2);
                        }
                    } catch (Exception e) {
                        System.out.println("Notif :"+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }   
                    if(!kddiangnosa.equals("")){
                        jmldiagnosa++;
                    }
                    no_lab=Sequel.cariIsi(
                        "select permintaan_radiologi.noorder from permintaan_radiologi where permintaan_radiologi.no_rawat='"+rs.getString("no_rawat")+"' "+
                        "and permintaan_radiologi.tgl_hasil='"+rs.getString("tgl_periksa")+"' and permintaan_radiologi.jam_hasil='"+rs.getString("jam")+"' "
                    );
                    if(!no_lab.equals("")){
                        jmlnolab++;
                    }
                    
                    tindakan="";
                    ps2=koneksi.prepareStatement(
                        "select trim(jns_perawatan_radiologi.nm_perawatan) from jns_perawatan_radiologi inner join periksa_radiologi "+
                        "on periksa_radiologi.kd_jenis_prw=jns_perawatan_radiologi.kd_jenis_prw where "+
                        "periksa_radiologi.status='Ralan' and periksa_radiologi.no_rawat=? and periksa_radiologi.tgl_periksa=? and periksa_radiologi.jam=? ");
                    try {
                        ps2.setString(1,rs.getString("no_rawat"));
                        ps2.setString(2,rs.getString("tgl_periksa"));
                        ps2.setString(3,rs.getString("jam"));
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            tindakan=rs2.getString(1)+","+tindakan;
                        }                        
                    } catch (Exception e) {
                        System.out.println("Notif :"+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }    
                    
                    if(tindakan.endsWith(",")){
                        tindakan = tindakan.substring(0,tindakan.length() - 1);
                    }
                    
                    tabMode.addRow(new Object[]{
                        i,rs.getString("tgl_periksa")+" "+rs.getString("jam"),no_lab,rs.getString("no_rkm_medis"),
                        rs.getString("nm_pasien"),umurlk,umurpr,rs.getString("almt_pj"),kddiangnosa,diagnosa,
                        tindakan,rs.getString("nm_dokter"),rs.getString("nm_poli")
                    });                
                    i++;
                }
                if(i>1){
                    tabMode.addRow(new Object[]{
                        ">>","Total : ",jmlnolab,(i-1),"",laki,per,"",jmldiagnosa,"","","",""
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
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }

    private void getData() {
        int row=tbBangsal.getSelectedRow();
        if(row!= -1){
            TKd.setText(tabMode.getValueAt(row,0).toString());
        }
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,126));
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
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
