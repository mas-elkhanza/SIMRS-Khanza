

package keuangan;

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
import java.util.Date;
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
import simrskhanza.DlgCariCaraBayar;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

/**
 *
 * @author perpustakaan
 */
public final class DlgLhtPiutang extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private String status="";
    private int i=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private double sisapiutang=0,cicilan=0,diskon=0,tidakterbayar=0,totalpiutang=0,totalcicilan=0,totaluangmuka=0,totaldiskon=0,totaltidakterbayar=0;
    private DlgCariCaraBayar penjab;

    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgLhtPiutang(java.awt.Frame parent, boolean modal) {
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

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.Rawat/No.tagihan","Tgl.Piutang","Pasien","Status","Total Piutang","Uang Muka",
                "Cicilan","Diskon Bayar","Tidak Terbayar","Sisa Piutang","Jatuh Tempo","Cara Bayar"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class,
                java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class,
                java.lang.Double.class, java.lang.Double.class, java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbBangsal.setModel(tabMode);
        tbBangsal.putClientProperty("terminateEditOnFocusLost",Boolean.TRUE);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 12; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(120);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(90);
            }else if(i==7){
                column.setPreferredWidth(90);
            }else if(i==8){
                column.setPreferredWidth(90);
            }else if(i==9){
                column.setPreferredWidth(90);
            }else if(i==10){
                column.setPreferredWidth(80);
            }else if(i==11){
                column.setPreferredWidth(130);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());

        TKd.setDocument(new batasInput((byte)20).getKata(TKd));
        MnDetailCicilan.setEnabled(akses.getbayar_piutang());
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
        jPopupMenu1 = new widget.PopupMenu();
        MnDetailPiutang = new widget.MenuItem();
        MnDetailCicilan = new widget.MenuItem();
        kdpenjab = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label17 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        label10 = new widget.Label();
        LCount2 = new widget.Label();
        jLabel10 = new javax.swing.JLabel();
        LCount = new javax.swing.JLabel();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi4 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        label20 = new widget.Label();
        StatusLunas = new widget.ComboBox();
        label19 = new widget.Label();
        nmpenjab = new widget.TextBox();
        BtnSeek2 = new widget.Button();

        TKd.setForeground(new java.awt.Color(255, 255, 255));
        TKd.setName("TKd"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnDetailPiutang.setBackground(new java.awt.Color(255, 255, 254));
        MnDetailPiutang.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnDetailPiutang.setForeground(java.awt.Color.darkGray);
        MnDetailPiutang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnDetailPiutang.setText("Detail Piutang");
        MnDetailPiutang.setName("MnDetailPiutang"); // NOI18N
        MnDetailPiutang.setPreferredSize(new java.awt.Dimension(160, 28));
        MnDetailPiutang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnDetailPiutangActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnDetailPiutang);

        MnDetailCicilan.setBackground(new java.awt.Color(255, 255, 254));
        MnDetailCicilan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnDetailCicilan.setForeground(java.awt.Color.darkGray);
        MnDetailCicilan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnDetailCicilan.setText("Detail Cicilan");
        MnDetailCicilan.setName("MnDetailCicilan"); // NOI18N
        MnDetailCicilan.setPreferredSize(new java.awt.Dimension(160, 28));
        MnDetailCicilan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnDetailCicilanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnDetailCicilan);

        kdpenjab.setName("kdpenjab"); // NOI18N
        kdpenjab.setPreferredSize(new java.awt.Dimension(80, 23));
        kdpenjab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdpenjabKeyPressed(evt);
            }
        });

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Tagihan Piutang Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setComponentPopupMenu(jPopupMenu1);
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setComponentPopupMenu(jPopupMenu1);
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

        label17.setText("Key Word :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(63, 23));
        panelGlass5.add(label17);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(200, 23));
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

        label10.setText("Record :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(label10);

        LCount2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount2.setText("0");
        LCount2.setName("LCount2"); // NOI18N
        LCount2.setPreferredSize(new java.awt.Dimension(40, 23));
        panelGlass5.add(LCount2);

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(50, 50, 50));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("Belum Dibayar :");
        jLabel10.setName("jLabel10"); // NOI18N
        jLabel10.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass5.add(jLabel10);

        LCount.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        LCount.setForeground(new java.awt.Color(50, 50, 50));
        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(110, 23));
        panelGlass5.add(LCount);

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

        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tgl.Piutang :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi4.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi4.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(25, 23));
        panelisi4.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi4.add(Tgl2);

        label20.setText("Status :");
        label20.setName("label20"); // NOI18N
        label20.setPreferredSize(new java.awt.Dimension(55, 23));
        panelisi4.add(label20);

        StatusLunas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Sudah Lunas", "Belum Lunas" }));
        StatusLunas.setName("StatusLunas"); // NOI18N
        StatusLunas.setPreferredSize(new java.awt.Dimension(119, 23));
        panelisi4.add(StatusLunas);

        label19.setText("Cara Bayar :");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi4.add(label19);

        nmpenjab.setEditable(false);
        nmpenjab.setName("nmpenjab"); // NOI18N
        nmpenjab.setPreferredSize(new java.awt.Dimension(243, 23));
        panelisi4.add(nmpenjab);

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
        BtnSeek2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSeek2KeyPressed(evt);
            }
        });
        panelisi4.add(BtnSeek2);

        internalFrame1.add(panelisi4, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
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
                                        append("<td valign='top' colspan='12' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>REKAP PIUTANG MASUK<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat/No.tagihan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Uang Muka</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cicilan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diskon Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tidak Terbayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sisa Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jatuh Tempo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cara Bayar</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,4).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,5).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,6).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,7).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,8).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,9).toString()))).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RekapPiutangMasuk.html");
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
                                        append("<td valign='top' colspan='12' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>REKAP PIUTANG MASUK<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat/No.tagihan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Uang Muka</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cicilan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diskon Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tidak Terbayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sisa Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jatuh Tempo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cara Bayar</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,4).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,5).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,6).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,7).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,8).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,9).toString()))).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RekapPiutangMasuk.wps");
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
                                        append("<td valign='top' colspan='12' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>REKAP PIUTANG MASUK<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat/No.tagihan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Uang Muka</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cicilan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diskon Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tidak Terbayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sisa Piutang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jatuh Tempo</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Cara Bayar</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,4).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,5).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,6).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,7).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,8).toString()))).append("</td>").
                                            append("<td valign='top'>").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,9).toString()))).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,10).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,11).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='1320px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("RekapPiutangMasuk.xls");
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
                            "\"No.Rawat/No.tagihan\";\"Tgl.Piutang\";\"Pasien\";\"Status\";\"Total Piutang\";\"Uang Muka\";\"Cicilan\";\"Diskon Bayar\";\"Tidak Terbayar\";\"Sisa Piutang\";\"Jatuh Tempo\";\"Cara Bayar\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,4).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,5).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,6).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,7).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,8).toString()))).append("\";\"").append(Valid.SetAngka(Valid.SetAngka(tbBangsal.getValueAt(i,9).toString()))).append("\";\"").append(tbBangsal.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal.getValueAt(i,11).toString()).append("\"\n");
                        }
                        f = new File("RekapPiutangMasuk.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":

                        StringBuilder iyemcetak = new StringBuilder();
                        int row=tabMode.getRowCount();
                        for(i=0;i<row;i++){
                                iyemcetak.append("{").
                                                append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(i,0).toString())).append("\",").
                                                append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(i,1).toString())).append("\",").
                                                append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(i,2).toString())).append("\",").
                                                append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(i,3).toString())).append("\",").
                                                append("\"temp5\":\"").append(Valid.teksJson(Valid.SetAngka(Double.parseDouble(tabMode.getValueAt(i,4).toString())))).append("\",").
                                                append("\"temp6\":\"").append(Valid.teksJson(Valid.SetAngka(Double.parseDouble(tabMode.getValueAt(i,5).toString())))).append("\",").
                                                append("\"temp7\":\"").append(Valid.teksJson(Valid.SetAngka(Double.parseDouble(tabMode.getValueAt(i,6).toString())))).append("\",").
                                                append("\"temp8\":\"").append(Valid.teksJson(Valid.SetAngka(Double.parseDouble(tabMode.getValueAt(i,7).toString())))).append("\",").
                                                append("\"temp9\":\"").append(Valid.teksJson(Valid.SetAngka(Double.parseDouble(tabMode.getValueAt(i,8).toString())))).append("\",").
                                                append("\"temp10\":\"").append(Valid.teksJson(Valid.SetAngka(Double.parseDouble(tabMode.getValueAt(i,9).toString())))).append("\",").
                                                append("\"temp11\":\"").append(Valid.teksJson(tabMode.getValueAt(i,10).toString())).append("\"").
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
                        Valid.MyReportjson("rptRPiutangMasuk.jasper","report","::[ Rekap Piutang Masuk ]::",iyemcetak,param);
                        iyemcetak=null;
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
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnAll,TKd);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        kdpenjab.setText("");
        nmpenjab.setText("");
        StatusLunas.setSelectedIndex(0);
        runBackground(() ->tampil());

}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbBangsalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbBangsalMouseClicked
        if(tabMode.getRowCount()!=0){
            if(tbBangsal.getSelectedRow()!= -1){
                if(evt.getClickCount()==2){
                    int kolom=tbBangsal.getSelectedColumn();
                    if(kolom==1){
                        if(akses.getbayar_piutang()==true){
                            if(!tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString().equals("TOTAL")){
                                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                DlgBayarPiutang bayarpiutang=new DlgBayarPiutang(null,false);
                                bayarpiutang.emptTeks();
                                String norm=Sequel.cariIsi("select piutang_pasien.no_rkm_medis from piutang_pasien where piutang_pasien.no_rawat='"+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString() +"'");
                                String nama=Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis='"+norm+"'"); 
                                bayarpiutang.setData(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString(),norm,nama);                   
                                bayarpiutang.tampil2();  
                                bayarpiutang.setSize(this.getWidth()-20,this.getHeight()-20);
                                bayarpiutang.setLocationRelativeTo(this);
                                bayarpiutang.setVisible(true);
                                this.setCursor(Cursor.getDefaultCursor());
                            }
                        }   
                    }else if(kolom==0){
                        MnDetailPiutangActionPerformed(null);
                    }
                }
            }
        }
}//GEN-LAST:event_tbBangsalMouseClicked

    private void tbBangsalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbBangsalKeyPressed
        if(tabMode.getRowCount()!=0){
            if(tbBangsal.getSelectedRow()!= -1){
                if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                    int kolom=tbBangsal.getSelectedColumn();
                    if(kolom==1){
                        if(akses.getbayar_piutang()==true){
                            if(!tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString().equals("TOTAL")){
                                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                DlgBayarPiutang bayarpiutang=new DlgBayarPiutang(null,false);
                                bayarpiutang.emptTeks();
                                String norm=Sequel.cariIsi("select piutang_pasien.no_rkm_medis from piutang_pasien where piutang_pasien.no_rawat='"+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString()+"'");
                                String nama=Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis='"+norm+"'");
                                bayarpiutang.setData(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString(),norm,nama);
                                bayarpiutang.tampil2();  
                                bayarpiutang.setSize(this.getWidth()-20,this.getHeight()-20);
                                bayarpiutang.setLocationRelativeTo(this);
                                bayarpiutang.setVisible(true);
                                this.setCursor(Cursor.getDefaultCursor());
                            }
                        }                        
                    }else if(kolom==0){
                        MnDetailPiutangActionPerformed(null);
                    }               
                }
            }
        }
}//GEN-LAST:event_tbBangsalKeyPressed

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
            runBackground(() ->tampil());
        }else{
            Valid.pindah(evt, TKd, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

private void MnDetailPiutangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnDetailPiutangActionPerformed
    if(tabMode.getRowCount()==0){
        JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
        TCari.requestFocus();
    }else{
         if(tbBangsal.getSelectedRow()!= -1){
            if(!tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString().equals("TOTAL")){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                status=Sequel.cariIsi("select reg_periksa.status_lanjut from reg_periksa where reg_periksa.no_rawat=?",tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString());   
                if(status.equals("Ralan")){
                    DlgBilingRalan billing=new DlgBilingRalan(null,false);
                    billing.TNoRw.setText(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString());
                    billing.isCek();
                    billing.isRawat();
                    if(Sequel.cariInteger("select count(piutang_pasien.no_rawat) from piutang_pasien where piutang_pasien.no_rawat=?",billing.TNoRw.getText())>0){
                        billing.setPiutang();
                    }
                    billing.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    billing.setLocationRelativeTo(internalFrame1);
                    billing.setVisible(true); 
                }else if(status.equals("Ranap")){
                    DlgBilingRanap billing=new DlgBilingRanap(null,false);
                    billing.TNoRw.setText(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString());            
                    billing.isCek();
                    billing.isRawat();
                    billing.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    billing.setLocationRelativeTo(internalFrame1);
                    billing.setVisible(true); 
                }
                this.setCursor(Cursor.getDefaultCursor());
            }
         }else{
             JOptionPane.showMessageDialog(null,"Silahkan pilih data terlebih dahulu...!!");
         }                   
    } 
}//GEN-LAST:event_MnDetailPiutangActionPerformed

private void MnDetailCicilanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnDetailCicilanActionPerformed
   if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, table masih kosong...!!!!");
            TCari.requestFocus();
        }else{
            if(tbBangsal.getSelectedRow()!= -1){
                if(!tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString().equals("TOTAL")){
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    DlgBayarPiutang bayarpiutang=new DlgBayarPiutang(null,true);
                    bayarpiutang.emptTeks();
                    String norm=Sequel.cariIsi("select piutang_pasien.no_rkm_medis from piutang_pasien where piutang_pasien.no_rawat='"+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString()+"'");
                    String nama=Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis='"+norm+"'"); 
                    bayarpiutang.setData(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString(),norm,nama);                   
                    bayarpiutang.tampil2(); 
                    bayarpiutang.isCek();
                    bayarpiutang.setSize(this.getWidth()-20,this.getHeight()-20);
                    bayarpiutang.setLocationRelativeTo(this);
                    bayarpiutang.setAlwaysOnTop(false);
                    bayarpiutang.setVisible(true);
                    this.setCursor(Cursor.getDefaultCursor());   
                }
            }                 
        } 
}//GEN-LAST:event_MnDetailCicilanActionPerformed

    private void kdpenjabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdpenjabKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?", nmpenjab,kdpenjab.getText());
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnAll.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Tgl2.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnSeek2ActionPerformed(null);
        }
    }//GEN-LAST:event_kdpenjabKeyPressed

    private void BtnSeek2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek2ActionPerformed
        if (penjab == null || !penjab.isDisplayable()) {
            penjab=new DlgCariCaraBayar(null,false);
            penjab.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penjab.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penjab.getTable().getSelectedRow()!= -1){
                        kdpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),1).toString());
                        nmpenjab.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),2).toString());
                        runBackground(() ->tampil());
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
    }//GEN-LAST:event_BtnSeek2ActionPerformed

    private void BtnSeek2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSeek2KeyPressed
        //Valid.pindah(evt,DTPCari2,TCari);
    }//GEN-LAST:event_BtnSeek2KeyPressed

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
            DlgLhtPiutang dialog = new DlgLhtPiutang(new javax.swing.JFrame(), true);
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
    private widget.Button BtnSeek2;
    private javax.swing.JLabel LCount;
    private widget.Label LCount2;
    private widget.MenuItem MnDetailCicilan;
    private widget.MenuItem MnDetailPiutang;
    private widget.ScrollPane Scroll;
    private widget.ComboBox StatusLunas;
    private widget.TextBox TCari;
    private widget.TextBox TKd;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private javax.swing.JLabel jLabel10;
    private widget.PopupMenu jPopupMenu1;
    private widget.TextBox kdpenjab;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label19;
    private widget.Label label20;
    private widget.TextBox nmpenjab;
    private widget.panelisi panelGlass5;
    private widget.panelisi panelisi4;
    private widget.Table tbBangsal;
    // End of variables declaration//GEN-END:variables

    private void tampil(){
        Valid.tabelKosong(tabMode);
        try{
            sisapiutang=0;
            status="";
            if(StatusLunas.getSelectedIndex()==1){
                status=" and piutang_pasien.status='Lunas' ";
            }else if(StatusLunas.getSelectedIndex()==2){
                status=" and piutang_pasien.status='Belum Lunas' ";
            }
            ps=koneksi.prepareStatement(
                   "select piutang_pasien.no_rawat, piutang_pasien.tgl_piutang, concat(piutang_pasien.no_rkm_medis,' ',pasien.nm_pasien), "+
                   "piutang_pasien.status,piutang_pasien.totalpiutang, piutang_pasien.uangmuka, piutang_pasien.sisapiutang, piutang_pasien.tgltempo,penjab.png_jawab "+
                   "from piutang_pasien inner join pasien on piutang_pasien.no_rkm_medis=pasien.no_rkm_medis inner join reg_periksa on piutang_pasien.no_rawat=reg_periksa.no_rawat "+
                   "inner join penjab on reg_periksa.kd_pj=penjab.kd_pj where concat(reg_periksa.kd_pj,penjab.png_jawab) like ? and piutang_pasien.tgl_piutang between ? and ? "+status+
                   (TCari.getText().trim().equals("")?"":" and (piutang_pasien.no_rawat like ? or piutang_pasien.no_rkm_medis like ? or pasien.nm_pasien like ?)")+
                   "order by piutang_pasien.tgl_piutang"
            );
            try {
                ps.setString(1,"%"+kdpenjab.getText()+nmpenjab.getText()+"%");
                ps.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                if(!TCari.getText().trim().equals("")){
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                }
                    
                rs=ps.executeQuery();
                totalpiutang=0;totalcicilan=0;totaluangmuka=0;totaldiskon=0;totaltidakterbayar=0;
                while(rs.next()){
                    cicilan=Sequel.cariIsiAngka("SELECT ifnull(SUM(bayar_piutang.besar_cicilan),0) FROM bayar_piutang where bayar_piutang.no_rawat=?",rs.getString(1));
                    diskon=Sequel.cariIsiAngka("SELECT ifnull(SUM(bayar_piutang.diskon_piutang),0) FROM bayar_piutang where bayar_piutang.no_rawat=?",rs.getString(1));
                    tidakterbayar=Sequel.cariIsiAngka("SELECT ifnull(SUM(bayar_piutang.tidak_terbayar),0) FROM bayar_piutang where bayar_piutang.no_rawat=?",rs.getString(1));
                    tabMode.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getDouble(5),rs.getDouble(6),
                        cicilan,diskon,tidakterbayar,(rs.getDouble(7)-cicilan-diskon-tidakterbayar),rs.getString(8),rs.getString(9)
                    });
                    sisapiutang=sisapiutang+rs.getDouble(7)-cicilan-diskon-tidakterbayar;
                    totalpiutang=totalpiutang+rs.getDouble("totalpiutang");
                    totalcicilan=totalcicilan+cicilan;
                    totaluangmuka=totaluangmuka+rs.getDouble("uangmuka");
                    totaldiskon=totaldiskon+diskon;
                    totaltidakterbayar=totaltidakterbayar+tidakterbayar;
                }
            } catch (Exception e) {
                System.out.println(e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            
            LCount2.setText(""+tabMode.getRowCount());
            if(tabMode.getRowCount()>0){
                tabMode.addRow(new Object[]{
                    "TOTAL",":","","",totalpiutang,totaluangmuka,totalcicilan,totaldiskon,totaltidakterbayar,sisapiutang,"",""
                });
            }
            LCount.setText(Valid.SetAngka(sisapiutang));
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil2(){
        runBackground(() ->tampil());
    }

    public void setNoRm(String norm, Date tgl){
        TCari.setText(norm);
        Tgl1.setDate(tgl);
    }
    

    public void isCek(){
        TCari.requestFocus();
        MnDetailCicilan.setEnabled(akses.getbayar_piutang());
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
