package pcraicra;

import fungsi.WarnaTable;
import fungsi.koneksiDB;
import fungsi.sekuel;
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
import java.util.Base64;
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
public final class PCRAICRARekapStatusProyek extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private sekuel Sequel=new sekuel();
    private PreparedStatement ps,ps2,ps3,ps4,ps5;
    private ResultSet rs,rs2,rs3,rs4,rs5;
    private int i=0;
    private int jml=0;
    private String[] kode,noproyek,namaproyek,mulaiproyek,kelasrisiko,perluicra;
    private int[][] jumlah;
    private String[][] tanggalterakhir,nomorterakhir,statusterakhir;
    private String kodedata="";
    private String[] nomorcek,tanggalcek,kodecek,hasilcek;
    private int k=0,l=0,jmlcek=0;
    private String statuscek="",cekulang="";
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form PCRAICRARekapStatusProyek
     * @param parent
     * @param modal */
    public PCRAICRARekapStatusProyek(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.PCRA","No.Proyek","Nama Proyek","Mulai Proyek","Kelas Risiko","Perlu ICRA","Jml.ICRA","Keputusan ICRA Terakhir","Jml.Mon.PCRA", 
                "Tgl.Mon.PCRA Terakhir","Keputusan Mon.PCRA Terakhir","Jml.Eval.PCRA","Tgl.Eval.PCRA Terakhir","Keputusan Eval.PCRA Terakhir","Jml.Mon.ICRA", 
                "Tgl.Mon.ICRA Terakhir","Kesimpulan Mon.ICRA Terakhir","Jml.Eval.ICRA","Tgl.Eval.ICRA Terakhir","Kesimpulan Eval.ICRA Terakhir"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 20; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(130);
            }else if(i==1){
                column.setPreferredWidth(123);
            }else if(i==2){
                column.setPreferredWidth(220);
            }else if(i==3){
                column.setPreferredWidth(108);
            }else if(i==4){
                column.setPreferredWidth(108);
            }else if(i==5){
                column.setPreferredWidth(93);
            }else if(i==6){
                column.setPreferredWidth(78);
            }else if(i==7){
                column.setPreferredWidth(228);
            }else if(i==8){
                column.setPreferredWidth(108);
            }else if(i==9){
                column.setPreferredWidth(175);
            }else if(i==10){
                column.setPreferredWidth(220);
            }else if(i==11){
                column.setPreferredWidth(115);
            }else if(i==12){
                column.setPreferredWidth(183);
            }else if(i==13){
                column.setPreferredWidth(228);
            }else if(i==14){
                column.setPreferredWidth(108);
            }else if(i==15){
                column.setPreferredWidth(175);
            }else if(i==16){
                column.setPreferredWidth(228);
            }else if(i==17){
                column.setPreferredWidth(115);
            }else if(i==18){
                column.setPreferredWidth(183);
            }else if(i==19){
                column.setPreferredWidth(235);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        ChkAccor.setSelected(false);
        isMenu();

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

        HTMLEditorKit kit2 = new HTMLEditorKit();
        LoadRiwayatPCRA.setEditable(false);
        LoadRiwayatPCRA.setEditorKit(kit2);
        StyleSheet styleSheet2 = kit2.getStyleSheet();
        styleSheet2.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}.isi a{text-decoration:none;color:#8b9b95;padding:0 0 0 0px;font-family: Tahoma;font-size: 8.5px;border: white;}"
        );
        Document doc2 = kit2.createDefaultDocument();
        LoadRiwayatPCRA.setDocument(doc2);
        LoadRiwayatICRA.setEditable(false);
        LoadRiwayatICRA.setEditorKit(kit2);
        Document doc3 = kit2.createDefaultDocument();
        LoadRiwayatICRA.setDocument(doc3);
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
        MnLaporanProyek = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        TabRiwayat = new widget.TabPane();
        ScrollRiwayatPCRA = new widget.ScrollPane();
        LoadRiwayatPCRA = new widget.editorpane();
        ScrollRiwayatICRA = new widget.ScrollPane();
        LoadRiwayatICRA = new widget.editorpane();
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
        LCount = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnLaporanProyek.setBackground(new java.awt.Color(255, 255, 254));
        MnLaporanProyek.setForeground(new java.awt.Color(50, 50, 50));
        MnLaporanProyek.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnLaporanProyek.setText("Cetak Laporan Proyek");
        MnLaporanProyek.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnLaporanProyek.setName("MnLaporanProyek"); // NOI18N
        MnLaporanProyek.setPreferredSize(new java.awt.Dimension(170, 26));
        MnLaporanProyek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnLaporanProyekActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnLaporanProyek);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Status Proyek PCRA/ICRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(44, 44));

        tbObat.setToolTipText("Silahkan klik untuk memilih data proyek yang mau ditampilkan riwayatnya");
        tbObat.setComponentPopupMenu(jPopupMenu1);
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

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(600, 43));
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

        TabRiwayat.setBackground(new java.awt.Color(254, 255, 254));
        TabRiwayat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRiwayat.setName("TabRiwayat"); // NOI18N

        ScrollRiwayatPCRA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollRiwayatPCRA.setName("ScrollRiwayatPCRA"); // NOI18N
        ScrollRiwayatPCRA.setOpaque(true);

        LoadRiwayatPCRA.setBorder(null);
        LoadRiwayatPCRA.setName("LoadRiwayatPCRA"); // NOI18N
        ScrollRiwayatPCRA.setViewportView(LoadRiwayatPCRA);

        TabRiwayat.addTab("Riwayat Pengkajian PCRA", ScrollRiwayatPCRA);

        ScrollRiwayatICRA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        ScrollRiwayatICRA.setName("ScrollRiwayatICRA"); // NOI18N
        ScrollRiwayatICRA.setOpaque(true);

        LoadRiwayatICRA.setBorder(null);
        LoadRiwayatICRA.setName("LoadRiwayatICRA"); // NOI18N
        ScrollRiwayatICRA.setViewportView(LoadRiwayatICRA);

        TabRiwayat.addTab("Riwayat Pengkajian ICRA", ScrollRiwayatICRA);

        PanelAccor.add(TabRiwayat, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(53, 23));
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
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                BtnKeluar.requestFocus();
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

                    String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                    if(pilihan==null){
                        pilihan="";
                    }
                    switch (pilihan) {
                        case "Laporan 1 (HTML)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                    append("<td valign='top' colspan='20' align='center'>").
                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                        append("<font size='2' face='Tahoma'>REKAP STATUS PROYEK PCRA/ICRA<br>PERIODE TANGGAL PENGKAJIAN ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                    append("</td>").
                                append("</tr>").
                                append("<tr class='isi'>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>No.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='123px'><b>No.Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Nama Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Mulai Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Kelas Risiko</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='93px'><b>Perlu ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Jml.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Keputusan Mon.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan Eval.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Kesimpulan Mon.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='235px'><b>Kesimpulan Eval.ICRA Terakhir</b></td>").
                                append("</tr>");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,0),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,1),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,2),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,3),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,4),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,5),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,6),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,7),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,8),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,9),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,10),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,11),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,12),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,13),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,14),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,15),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,16),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,17),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,18),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,19),"")).append("</td>").
                                    append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='3161px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("RekapStatusProyekPCRAICRA.html");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                            bw.close();
                            LoadHTML.setText("");
                            Desktop.getDesktop().browse(f.toURI());
                            break;

                        case "Laporan 2 (WPS)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                    append("<td valign='top' colspan='20' align='center'>").
                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                        append("<font size='2' face='Tahoma'>REKAP STATUS PROYEK PCRA/ICRA<br>PERIODE TANGGAL PENGKAJIAN ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                    append("</td>").
                                append("</tr>").
                                append("<tr class='isi'>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>No.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='123px'><b>No.Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Nama Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Mulai Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Kelas Risiko</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='93px'><b>Perlu ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Jml.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Keputusan Mon.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan Eval.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Kesimpulan Mon.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='235px'><b>Kesimpulan Eval.ICRA Terakhir</b></td>").
                                append("</tr>");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,0),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,1),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,2),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,3),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,4),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,5),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,6),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,7),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,8),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,9),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,10),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,11),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,12),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,13),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,14),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,15),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,16),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,17),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,18),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,19),"")).append("</td>").
                                    append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='3161px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("RekapStatusProyekPCRAICRA.wps");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                            bw.close();
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                            break;

                        case "Laporan 3 (Excel)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                    append("<td valign='top' colspan='20' align='center'>").
                                        append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                        append("<font size='2' face='Tahoma'>REKAP STATUS PROYEK PCRA/ICRA<br>PERIODE TANGGAL PENGKAJIAN ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                    append("</td>").
                                append("</tr>").
                                append("<tr class='isi'>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>No.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='123px'><b>No.Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Nama Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Mulai Proyek</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Kelas Risiko</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='93px'><b>Perlu ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Jml.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Keputusan Mon.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.PCRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan Eval.PCRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Kesimpulan Mon.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.ICRA</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.ICRA Terakhir</b></td>").
                                    append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='235px'><b>Kesimpulan Eval.ICRA Terakhir</b></td>").
                                append("</tr>");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,0),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,1),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,2),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,3),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,4),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,5),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,6),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,7),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,8),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,9),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,10),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,11),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,12),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,13),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,14),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,15),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,16),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,17),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,18),"")).append("</td>").
                                        append("<td valign='top'>").append(Objects.toString(tbObat.getValueAt(i,19),"")).append("</td>").
                                    append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='3161px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("RekapStatusProyekPCRAICRA.xls");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                            bw.close();
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 4 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("\"No.PCRA\";\"No.Proyek\";\"Nama Proyek\";\"Mulai Proyek\";\"Kelas Risiko\";\"Perlu ICRA\";\"Jml.ICRA\";\"Keputusan ICRA Terakhir\";\"Jml.Mon.PCRA\";\"Tgl.Mon.PCRA Terakhir\";\"Keputusan Mon.PCRA Terakhir\";\"Jml.Eval.PCRA\";\"Tgl.Eval.PCRA Terakhir\";\"Keputusan Eval.PCRA Terakhir\";\"Jml.Mon.ICRA\";\"Tgl.Mon.ICRA Terakhir\";\"Kesimpulan Mon.ICRA Terakhir\";\"Jml.Eval.ICRA\";\"Tgl.Eval.ICRA Terakhir\";\"Kesimpulan Eval.ICRA Terakhir\"\n");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("\"").append(Objects.toString(tbObat.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,14),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,15),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,16),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,17),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,18),"")).append("\";\"").append(Objects.toString(tbObat.getValueAt(i,19),"")).append("\"\n");
                            }
                            f = new File("RekapStatusProyekPCRAICRA.csv");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(htmlContent.toString());
                            bw.close();
                            htmlContent=null;
                            Valid.panggilUrl2(f.toString());
                            break;
                    }
                }catch(Exception e){
                    System.out.println("Notif : "+e);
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
            Valid.pindah(evt,BtnAll,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,Tgl1);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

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

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            Tgl2.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isMenu();
            panggilRiwayat();
        }else{
            ChkAccor.setVisible(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data proyek yang mau ditampilkan riwayatnya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void MnLaporanProyekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnLaporanProyekActionPerformed
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
            TCari.requestFocus();
        }else if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data proyek terlebih dahulu...!!!!");
            tbObat.requestFocus();
        }else{
            if(ChkAccor.isSelected()==false){
                ChkAccor.setSelected(true);
                isMenu();
            }
            panggilRiwayat();
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            try{
                File g = new File("file.css");
                BufferedWriter bg = new BufferedWriter(new FileWriter(g));
                bg.write(
                    ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;color:#323232;}"+
                    ".isi2 td{font: 8.5px tahoma;border:none;height:12px;color:#323232;}"+
                    "*{-webkit-print-color-adjust:exact !important;print-color-adjust:exact !important;color-adjust:exact !important;}"+
                    "@media print{*{-webkit-print-color-adjust:exact !important;print-color-adjust:exact !important;color-adjust:exact !important;}}"
                );
                bg.close();

                String riwayatpcra=LoadRiwayatPCRA.getText();
                String riwayaticra=LoadRiwayatICRA.getText();
                htmlContent = new StringBuilder();
                htmlContent.append("<html><head><link href=\"file.css\" rel=\"stylesheet\" type=\"text/css\" /></head><body>").
                    append("<table width='100%' align='center' border='0' class='tbl_form' cellspacing='0' cellpadding='0'>").
                        append("<tr>").
                            append("<td width='15%' border='0'>").
                                append("<img width='50' height='50' src='data:image/jpeg;base64,").append(Base64.getEncoder().encodeToString(Sequel.cariGambar("select setting.logo from setting").readAllBytes())).append("'/>").
                            append("</td>").
                            append("<td width='85%' border='0'>").
                                append("<center>").
                                    append("<font color='000000' size='3' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                    append("<font color='000000' size='1' face='Tahoma'>").
                                        append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br/>").
                                        append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).
                                        append("<br>LAPORAN AKHIR PROYEK PCRA/ICRA").
                                    append("</font>").
                                append("</center>").
                            append("</td>").
                        append("</tr>").
                    append("</table><br>").
                    append("<center><font color='000000' size='2' face='Tahoma'>A. PENGKAJIAN RISIKO PRA KONSTRUKSI (PCRA), MONITORING & EVALUASI</font></center><br>").
                    append(riwayatpcra.substring(riwayatpcra.indexOf("<body>")+6,riwayatpcra.lastIndexOf("</body>"))).
                    append("<br><center><font color='000000' size='2' face='Tahoma'>B. PENGKAJIAN RISIKO PENGENDALIAN INFEKSI (ICRA), MONITORING & EVALUASI</font></center><br>").
                    append(riwayaticra.substring(riwayaticra.indexOf("<body>")+6,riwayaticra.lastIndexOf("</body>"))).
                    append("</body></html>");

                File f = new File("LaporanProyekPCRAICRA.html");
                BufferedWriter bw = new BufferedWriter(new FileWriter(f));
                bw.write(htmlContent.toString());
                bw.close();
                htmlContent=null;
                Desktop.getDesktop().browse(f.toURI());
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_MnLaporanProyekActionPerformed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                isMenu();
                if(tbObat.getSelectedRow()!= -1){
                    panggilRiwayat();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbObat.getSelectedRow()!= -1){
                    panggilRiwayat();
                }
            }
        }
    }//GEN-LAST:event_tbObatKeyPressed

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
            PCRAICRARekapStatusProyek dialog = new PCRAICRARekapStatusProyek(new javax.swing.JFrame(), true);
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
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.editorpane LoadRiwayatICRA;
    private widget.editorpane LoadRiwayatPCRA;
    private widget.MenuItem MnLaporanProyek;
    private widget.PanelBiasa PanelAccor;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollRiwayatICRA;
    private widget.ScrollPane ScrollRiwayatPCRA;
    private widget.TextBox TCari;
    private widget.TabPane TabRiwayat;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.PopupMenu jPopupMenu1;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil(){
        try{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Valid.tabelKosong(tabMode);
            jml=0;
            ps=koneksi.prepareStatement(
                "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_kelas_risiko_pencegahan.nama_kelas,pcra_icra_pengkajian_risiko_prakonstruksi.dibutuhkan_icra from pcra_icra_pengkajian_risiko_prakonstruksi "+
                "inner join pcra_icra_kelas_risiko_pencegahan on pcra_icra_kelas_risiko_pencegahan.kode_kelas=pcra_icra_pengkajian_risiko_prakonstruksi.kode_kelas_risiko "+
                "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                (TCari.getText().trim().equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ?) ")+
                "order by pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian,pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra"
            );
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                if(rs.last()){
                    jml=rs.getRow();
                    kode=new String[jml];
                    noproyek=new String[jml];
                    namaproyek=new String[jml];
                    mulaiproyek=new String[jml];
                    kelasrisiko=new String[jml];
                    perluicra=new String[jml];
                    jumlah=new int[jml][5];
                    tanggalterakhir=new String[jml][5];
                    nomorterakhir=new String[jml][5];
                    statusterakhir=new String[jml][5];
                    rs.first();
                    i=0;
                    do{
                        kode[i]=rs.getString("no_pcra");
                        noproyek[i]=rs.getString("no_proyek");
                        namaproyek[i]=rs.getString("nama_proyek");
                        mulaiproyek[i]=rs.getString("mulai_proyek");
                        kelasrisiko[i]=rs.getString("nama_kelas");
                        perluicra[i]=rs.getString("dibutuhkan_icra");
                        i++;
                    }while(rs.next());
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
            if(jml>0){
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_infeksi.no_pcra,pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian,pcra_icra_pengkajian_risiko_infeksi.no_icra,pcra_icra_pengkajian_risiko_infeksi.keputusan "+
                    "from pcra_icra_pengkajian_risiko_infeksi "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ?) ")
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    if(!TCari.getText().trim().equals("")){
                        ps.setString(3,"%"+TCari.getText().trim()+"%");
                        ps.setString(4,"%"+TCari.getText().trim()+"%");
                        ps.setString(5,"%"+TCari.getText().trim()+"%");
                    }
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodedata=rs.getString("no_pcra");
                        for(i=0;i<jml;i++){
                            if(kode[i].equals(kodedata)){
                                jumlah[i][0]++;
                                if((tanggalterakhir[i][0]==null)||(rs.getString("tanggal_pengkajian").compareTo(tanggalterakhir[i][0])>0)||(rs.getString("tanggal_pengkajian").equals(tanggalterakhir[i][0])&&(rs.getString("no_icra").compareTo(nomorterakhir[i][0])>0))){
                                    tanggalterakhir[i][0]=rs.getString("tanggal_pengkajian");
                                    nomorterakhir[i][0]=rs.getString("no_icra");
                                    statusterakhir[i][0]=rs.getString("keputusan");
                                }
                                break;
                            }
                        }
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi.no_monitoring,pcra_icra_monitoring_konstruksi.keputusan "+
                    "from pcra_icra_monitoring_konstruksi "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ?) ")
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    if(!TCari.getText().trim().equals("")){
                        ps.setString(3,"%"+TCari.getText().trim()+"%");
                        ps.setString(4,"%"+TCari.getText().trim()+"%");
                        ps.setString(5,"%"+TCari.getText().trim()+"%");
                    }
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodedata=rs.getString("no_pcra");
                        for(i=0;i<jml;i++){
                            if(kode[i].equals(kodedata)){
                                jumlah[i][1]++;
                                if((tanggalterakhir[i][1]==null)||(rs.getString("tanggal_monitoring").compareTo(tanggalterakhir[i][1])>0)||(rs.getString("tanggal_monitoring").equals(tanggalterakhir[i][1])&&(rs.getString("no_monitoring").compareTo(nomorterakhir[i][1])>0))){
                                    tanggalterakhir[i][1]=rs.getString("tanggal_monitoring");
                                    nomorterakhir[i][1]=rs.getString("no_monitoring");
                                    statusterakhir[i][1]=rs.getString("keputusan");
                                }
                                break;
                            }
                        }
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_evaluasi_konstruksi.no_pcra,pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.no_evaluasi,pcra_icra_evaluasi_konstruksi.keputusan from pcra_icra_evaluasi_konstruksi "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_evaluasi_konstruksi.no_pcra "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ?) ")
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    if(!TCari.getText().trim().equals("")){
                        ps.setString(3,"%"+TCari.getText().trim()+"%");
                        ps.setString(4,"%"+TCari.getText().trim()+"%");
                        ps.setString(5,"%"+TCari.getText().trim()+"%");
                    }
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodedata=rs.getString("no_pcra");
                        for(i=0;i<jml;i++){
                            if(kode[i].equals(kodedata)){
                                jumlah[i][2]++;
                                if((tanggalterakhir[i][2]==null)||(rs.getString("tanggal_evaluasi").compareTo(tanggalterakhir[i][2])>0)||(rs.getString("tanggal_evaluasi").equals(tanggalterakhir[i][2])&&(rs.getString("no_evaluasi").compareTo(nomorterakhir[i][2])>0))){
                                    tanggalterakhir[i][2]=rs.getString("tanggal_evaluasi");
                                    nomorterakhir[i][2]=rs.getString("no_evaluasi");
                                    statusterakhir[i][2]=rs.getString("keputusan");
                                }
                                break;
                            }
                        }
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_infeksi.no_pcra,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.kesimpulan from pcra_icra_monitoring_infeksi "+
                    "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ?) ")
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    if(!TCari.getText().trim().equals("")){
                        ps.setString(3,"%"+TCari.getText().trim()+"%");
                        ps.setString(4,"%"+TCari.getText().trim()+"%");
                        ps.setString(5,"%"+TCari.getText().trim()+"%");
                    }
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodedata=rs.getString("no_pcra");
                        for(i=0;i<jml;i++){
                            if(kode[i].equals(kodedata)){
                                jumlah[i][3]++;
                                if((tanggalterakhir[i][3]==null)||(rs.getString("tanggal_monitoring").compareTo(tanggalterakhir[i][3])>0)||(rs.getString("tanggal_monitoring").equals(tanggalterakhir[i][3])&&(rs.getString("no_monitoring").compareTo(nomorterakhir[i][3])>0))){
                                    tanggalterakhir[i][3]=rs.getString("tanggal_monitoring");
                                    nomorterakhir[i][3]=rs.getString("no_monitoring");
                                    statusterakhir[i][3]=rs.getString("kesimpulan");
                                }
                                break;
                            }
                        }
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
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_infeksi.no_pcra,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.kesimpulan from pcra_icra_evaluasi_akhir "+
                    "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ?) ")
                );
                try {
                    ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59");
                    if(!TCari.getText().trim().equals("")){
                        ps.setString(3,"%"+TCari.getText().trim()+"%");
                        ps.setString(4,"%"+TCari.getText().trim()+"%");
                        ps.setString(5,"%"+TCari.getText().trim()+"%");
                    }
                    rs=ps.executeQuery();
                    while(rs.next()){
                        kodedata=rs.getString("no_pcra");
                        for(i=0;i<jml;i++){
                            if(kode[i].equals(kodedata)){
                                jumlah[i][4]++;
                                if((tanggalterakhir[i][4]==null)||(rs.getString("tanggal_evaluasi").compareTo(tanggalterakhir[i][4])>0)||(rs.getString("tanggal_evaluasi").equals(tanggalterakhir[i][4])&&(rs.getString("no_evaluasi").compareTo(nomorterakhir[i][4])>0))){
                                    tanggalterakhir[i][4]=rs.getString("tanggal_evaluasi");
                                    nomorterakhir[i][4]=rs.getString("no_evaluasi");
                                    statusterakhir[i][4]=rs.getString("kesimpulan");
                                }
                                break;
                            }
                        }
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
            }
            for(i=0;i<jml;i++){
                tabMode.addRow(new Object[]{
                    kode[i],noproyek[i],namaproyek[i],mulaiproyek[i],kelasrisiko[i],perluicra[i],
                    jumlah[i][0]+"",statusterakhir[i][0],jumlah[i][1]+"",tanggalterakhir[i][1],
                    statusterakhir[i][1],jumlah[i][2]+"",tanggalterakhir[i][2],statusterakhir[i][2],
                    jumlah[i][3]+"",tanggalterakhir[i][3],statusterakhir[i][3],jumlah[i][4]+"",
                    tanggalterakhir[i][4],statusterakhir[i][4]
                });
            }
            LCount.setText(""+tabMode.getRowCount());
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        kode=null;
        noproyek=null;
        namaproyek=null;
        mulaiproyek=null;
        kelasrisiko=null;
        perluicra=null;
        jumlah=null;
        tanggalterakhir=null;
        nomorterakhir=null;
        statusterakhir=null;
    }
    
    private void panggilRiwayat() {
        if(TabRiwayat.isVisible()==true){
            try{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                htmlContent = new StringBuilder();
                int urut=1;
                ps2=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_pekerjaan,pcra_icra_pengkajian_risiko_prakonstruksi.penangung_jawab_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,pcra_icra_jenis_aktivitas_proyek.nama_aktivitas,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.penyebab_risiko_lainnya,"+
                    "pcra_icra_kelas_risiko_pencegahan.nama_kelas,pcra_icra_pengkajian_risiko_prakonstruksi.dibutuhkan_icra,pcra_icra_pengkajian_risiko_prakonstruksi.rekomendasi_selama_pengerjaan,pcra_icra_pengkajian_risiko_prakonstruksi.rekomendasi_setelah_pengerjaan,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.hal_yang_perlu_dimonitor,pcra_icra_pengkajian_risiko_prakonstruksi.catatan_tim_ppi_k3_lainnya,pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian,pegawai_timk3.nama as nama_timk3,"+
                    "pegawai_pjproyek.nama as nama_pjproyek,pegawai_manajer.nama as nama_manajer,pegawai_direktur.nama as nama_direktur from pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "inner join pcra_icra_kelas_risiko_pencegahan on pcra_icra_kelas_risiko_pencegahan.kode_kelas=pcra_icra_pengkajian_risiko_prakonstruksi.kode_kelas_risiko "+
                    "inner join pcra_icra_jenis_aktivitas_proyek on pcra_icra_jenis_aktivitas_proyek.kode_aktivitas=pcra_icra_pengkajian_risiko_prakonstruksi.kode_aktivitas "+
                    "inner join pegawai as pegawai_timk3 on pegawai_timk3.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_timk3 "+
                    "inner join pegawai as pegawai_pjproyek on pegawai_pjproyek.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_pjproyek "+
                    "inner join pegawai as pegawai_manajer on pegawai_manajer.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_manajer "+
                    "inner join pegawai as pegawai_direktur on pegawai_direktur.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_direktur "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=?"
                );
                try {
                    ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs2=ps2.executeQuery();
                    while(rs2.next()){
                        htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>No.PCRA</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("no_pcra"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>No.Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("no_proyek"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Nama Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("nama_proyek"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Lokasi Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("lokasi_proyek"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Mulai Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("mulai_proyek"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Perkiraan Selesai</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("perkiraan_selesai"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Deskripsi Pekerjaan</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("deskripsi_pekerjaan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Penanggung Jawab Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("penangung_jawab_proyek"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Pelaksana Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("pelaksana_proyek"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Jenis Aktivitas Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("nama_aktivitas"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Deskripsi Lokasi Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("deskripsi_lokasi_proyek"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                    append("</tr>");
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_lokasi_kelompok_risiko_area.nama_area from pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area inner join pcra_icra_lokasi_kelompok_risiko_area "+
                            "on pcra_icra_lokasi_kelompok_risiko_area.kode_area=pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area.kode_area where pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area.no_pcra=?"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Kelompok Area Risiko Yang Terdampak</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>");
                                urut=1;
                                do{
                                    htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_area"),"")).append("<br>");
                                    urut++;
                                }while(rs3.next());
                                htmlContent.append("</td>").
                                        append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_identifkasi_risiko_infeksi.nama_risiko from pcra_icra_pengkajian_risiko_prakonstruksi_infeksi inner join pcra_icra_identifkasi_risiko_infeksi "+
                            "on pcra_icra_identifkasi_risiko_infeksi.kode_risiko=pcra_icra_pengkajian_risiko_prakonstruksi_infeksi.kode_risiko where pcra_icra_pengkajian_risiko_prakonstruksi_infeksi.no_pcra=?"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Risiko Infeksi</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>");
                                urut=1;
                                do{
                                    htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_risiko"),"")).append("<br>");
                                    urut++;
                                }while(rs3.next());
                                htmlContent.append("</td>").
                                        append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_identifkasi_risiko_kebakaran.nama_risiko from pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran inner join pcra_icra_identifkasi_risiko_kebakaran "+
                            "on pcra_icra_identifkasi_risiko_kebakaran.kode_risiko=pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran.kode_risiko where pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran.no_pcra=?"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Risiko Kebakaran</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>");
                                urut=1;
                                do{
                                    htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_risiko"),"")).append("<br>");
                                    urut++;
                                }while(rs3.next());
                                htmlContent.append("</td>").
                                        append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_identifkasi_risiko_keselamatan.nama_risiko from pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan inner join pcra_icra_identifkasi_risiko_keselamatan "+
                            "on pcra_icra_identifkasi_risiko_keselamatan.kode_risiko=pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan.kode_risiko where pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan.no_pcra=?"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Risiko Keselamatan</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>");
                                urut=1;
                                do{
                                    htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_risiko"),"")).append("<br>");
                                    urut++;
                                }while(rs3.next());
                                htmlContent.append("</td>").
                                        append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_identifkasi_risiko_utilitas.nama_risiko from pcra_icra_pengkajian_risiko_prakonstruksi_utilitas inner join pcra_icra_identifkasi_risiko_utilitas "+
                            "on pcra_icra_identifkasi_risiko_utilitas.kode_risiko=pcra_icra_pengkajian_risiko_prakonstruksi_utilitas.kode_risiko where pcra_icra_pengkajian_risiko_prakonstruksi_utilitas.no_pcra=?"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Risiko Utilitas</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>");
                                urut=1;
                                do{
                                    htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_risiko"),"")).append("<br>");
                                    urut++;
                                }while(rs3.next());
                                htmlContent.append("</td>").
                                        append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Penyebab Risiko Lainnya</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("penyebab_risiko_lainnya"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Kelas Risiko</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("nama_kelas"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Perlu ICRA</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("dibutuhkan_icra"),"")).append("</td>").
                                    append("</tr>");
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_tindakan_pengendalian.nama_pengendalian from pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian inner join pcra_icra_tindakan_pengendalian "+
                            "on pcra_icra_tindakan_pengendalian.kode_pengendalian=pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian.kode_pengendalian where pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian.no_pcra=?"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Tindakan Pengendalian</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>");
                                urut=1;
                                do{
                                    htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_pengendalian"),"")).append("<br>");
                                    urut++;
                                }while(rs3.next());
                                htmlContent.append("</td>").
                                        append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Rekomendasi Selama Pengerjaan</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("rekomendasi_selama_pengerjaan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Rekomendasi Setelah Pengerjaan</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("rekomendasi_setelah_pengerjaan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Hal Yang Perlu Dimonitor</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("hal_yang_perlu_dimonitor"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                    append("</tr>");
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_persyaratan_harus_dipenuhi.nama_persyaratan from pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan inner join pcra_icra_persyaratan_harus_dipenuhi "+
                            "on pcra_icra_persyaratan_harus_dipenuhi.kode_persyaratan=pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan.kode_persyaratan where pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan.no_pcra=?"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Persyaratan Yang Harus Dipenuhi</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>");
                                urut=1;
                                do{
                                    htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_persyaratan"),"")).append("<br>");
                                    urut++;
                                }while(rs3.next());
                                htmlContent.append("</td>").
                                        append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        htmlContent.append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Catatan Tim PPI/K3 Lainnya</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("catatan_tim_ppi_k3_lainnya"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Tim K3</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("nama_timk3"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>P.J. Proyek</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("nama_pjproyek"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Manajer</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("nama_manajer"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Direktur</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("nama_direktur"),"")).append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='top' width='20%'>Tanggal Pengkajian</td>").
                                        append("<td valign='top' width='1%' align='center'>:</td>").
                                        append("<td valign='top' width='79%'>").append(Objects.toString(rs2.getString("tanggal_pengkajian"),"")).append("</td>").
                                    append("</tr>");
                        // Monitoring PCRA
                        jmlcek=0;
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_monitoring_konstruksi_item.no_monitoring,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi_item.kode_item,pcra_icra_monitoring_konstruksi_item.hasil "+
                            "from pcra_icra_monitoring_konstruksi_item "+
                            "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                            "where pcra_icra_monitoring_konstruksi.no_pcra=? and pcra_icra_monitoring_konstruksi_item.hasil<>'Tidak Berlaku' order by pcra_icra_monitoring_konstruksi.tanggal_monitoring,"+
                            "pcra_icra_monitoring_konstruksi.no_monitoring"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.last()){
                                jmlcek=rs3.getRow();
                                nomorcek=new String[jmlcek];
                                tanggalcek=new String[jmlcek];
                                kodecek=new String[jmlcek];
                                hasilcek=new String[jmlcek];
                                rs3.first();
                                k=0;
                                do{
                                    nomorcek[k]=rs3.getString("no_monitoring");
                                    tanggalcek[k]=rs3.getString("tanggal_monitoring");
                                    kodecek[k]=rs3.getString("kode_item");
                                    hasilcek[k]=rs3.getString("hasil");
                                    k++;
                                }while(rs3.next());
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_monitoring_konstruksi.no_monitoring,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi.tahap_pekerjaan,pcra_icra_monitoring_konstruksi.keterangan_tahap,"+
                            "pcra_icra_monitoring_konstruksi.kesimpulan,pcra_icra_monitoring_konstruksi.keputusan,pcra_icra_monitoring_konstruksi.alasan,pcra_icra_monitoring_konstruksi.pengawas_kontraktor,pegawai.nama "+
                            "from pcra_icra_monitoring_konstruksi inner join pegawai on pegawai.nik=pcra_icra_monitoring_konstruksi.nik_petugas where pcra_icra_monitoring_konstruksi.no_pcra=? "+
                            "order by pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi.no_monitoring"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Monitoring PCRA</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>").
                                                append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
                                do{
                                    htmlContent.append("<tr>").
                                                    append("<td valign='top'>").
                                                        append("No.Monitoring : ").append(Objects.toString(rs3.getString("no_monitoring"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs3.getString("tanggal_monitoring"),"")).
                                                        append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>").
                                                            append("<tr>").
                                                                append("<td width='50%' border='0' valign='top'>Tahap Pekerjaan : ").append(Objects.toString(rs3.getString("tahap_pekerjaan"),"")).append("</td>").
                                                                append("<td width='50%'  border='0' valign='top'>Keterangan Tahap : ").append(Objects.toString(rs3.getString("keterangan_tahap"),"")).append("</td>").
                                                            append("</tr>");
                                    ps4=koneksi.prepareStatement(
                                        "select pcra_icra_monitoring_konstruksi_item.kode_item,pcra_icra_item_monitoring_konstruksi.nama_item,pcra_icra_monitoring_konstruksi_item.hasil,pcra_icra_monitoring_konstruksi_item.keterangan,"+
                                        "pcra_icra_monitoring_konstruksi_item.tindakan_koreksi,pcra_icra_monitoring_konstruksi_item.pic "+
                                        "from pcra_icra_monitoring_konstruksi_item inner join pcra_icra_item_monitoring_konstruksi on pcra_icra_item_monitoring_konstruksi.kode_item=pcra_icra_monitoring_konstruksi_item.kode_item "+
                                        "where pcra_icra_monitoring_konstruksi_item.no_monitoring=?"
                                    );
                                    try {
                                        ps4.setString(1,rs3.getString("no_monitoring"));
                                        rs4=ps4.executeQuery();
                                        if(rs4.next()){
                                            htmlContent.append("<tr>").
                                                            append("<td colspan='2' valign='top' border='0'>").
                                                                append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>").
                                                                    append("<tr>").
                                                                        append("<td width='28%' bgcolor='#FFFAF8' align='center'>Item Monitoring</td>").
                                                                        append("<td width='9%' bgcolor='#FFFAF8' align='center'>Hasil</td>").
                                                                        append("<td width='16%' bgcolor='#FFFAF8' align='center'>Keterangan</td>").
                                                                        append("<td width='16%' bgcolor='#FFFAF8' align='center'>Tindakan Koreksi</td>").
                                                                        append("<td width='11%' bgcolor='#FFFAF8' align='center'>PIC</td>").
                                                                        append("<td width='20%' bgcolor='#FFFAF8' align='center'>Status Tindak Lanjut</td>").
                                                                    append("</tr>");
                                            do{
                                                statuscek="";
                                                cekulang="";
                                                if(Objects.toString(rs4.getString("hasil"),"").equals("Tidak Sesuai")){
                                                    statuscek="Belum Dicek Ulang";
                                                    for(k=0;k<jmlcek;k++){
                                                        if(nomorcek[k].equals(rs3.getString("no_monitoring"))&&kodecek[k].equals(rs4.getString("kode_item"))){
                                                            for(l=k+1;l<jmlcek;l++){
                                                                if(kodecek[l].equals(kodecek[k])){
                                                                    if(hasilcek[l].equals("Sesuai")){
                                                                        statuscek="Selesai";
                                                                    }else{
                                                                        statuscek="Berulang";
                                                                    }
                                                                    cekulang=", dicek ulang "+nomorcek[l]+" ("+tanggalcek[l]+")";
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                }
                                                htmlContent.append("<tr>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("nama_item"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("hasil"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("keterangan"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("tindakan_koreksi"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("pic"),"")).append("</td>").
                                                                append("<td valign='top'>").append(statuscek).append(cekulang).append("</td>").
                                                            append("</tr>");
                                            }while(rs4.next());
                                            htmlContent.append("</table>").
                                                    append("</td>").
                                                append("</tr>");
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notif : "+e);
                                    } finally{
                                        if(rs4!=null){
                                            rs4.close();
                                        }
                                        if(ps4!=null){
                                            ps4.close();
                                        }
                                    }
                                    htmlContent.append("<tr>").
                                                    append("<td width='50%' border='0' valign='top'>Kesimpulan : ").append(Objects.toString(rs3.getString("kesimpulan"),"")).append("</td>").
                                                    append("<td width='50%' border='0' valign='top'>Keputusan : ").append(Objects.toString(rs3.getString("keputusan"),"")).append("</td>").
                                                append("</tr>").
                                                append("<tr>").
                                                    append("<td colspan='2' border='0' valign='top'>Keterangan/Instruksi/Alasan : ").append(Objects.toString(rs3.getString("alasan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                                append("</tr>").
                                                append("<tr>").
                                                    append("<td width='50%' border='0' valign='top'>Tim K3 : ").append(Objects.toString(rs3.getString("nama"),"")).append("</td>").
                                                    append("<td width='50%' border='0' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs3.getString("pengawas_kontraktor"),"")).append("</td>").
                                                append("</tr>").
                                            append("</table>").
                                        append("</td>").
                                    append("</tr>");
                                }while(rs3.next());
                                htmlContent.append("</table>").
                                        append("</td>").
                                    append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                        nomorcek=null;
                        tanggalcek=null;
                        kodecek=null;
                        hasilcek=null;
                        // Evaluasi PCRA
                        ps3=koneksi.prepareStatement(
                            "select pcra_icra_evaluasi_konstruksi.no_evaluasi,pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.keputusan,pcra_icra_evaluasi_konstruksi.catatan,"+
                            "pcra_icra_evaluasi_konstruksi.pengawas_kontraktor,"+
                            "pegawai_petugas.nama as nama_petugas,pegawai_k3rs.nama as nama_k3rs,pegawai_ppi.nama as nama_ppi from pcra_icra_evaluasi_konstruksi inner join pegawai as pegawai_petugas "+
                            "on pegawai_petugas.nik=pcra_icra_evaluasi_konstruksi.nik_petugas "+
                            "inner join pegawai as pegawai_k3rs on pegawai_k3rs.nik=pcra_icra_evaluasi_konstruksi.nik_k3rs inner join pegawai as pegawai_ppi on pegawai_ppi.nik=pcra_icra_evaluasi_konstruksi.nik_ppi "+
                            "where pcra_icra_evaluasi_konstruksi.no_pcra=? "+
                            "order by pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.no_evaluasi"
                        );
                        try {
                            ps3.setString(1,rs2.getString("no_pcra"));
                            rs3=ps3.executeQuery();
                            if(rs3.next()){
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top' width='20%'>Evaluasi PCRA</td>").
                                                append("<td valign='top' width='1%' align='center'>:</td>").
                                                append("<td valign='top' width='79%'>").
                                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
                                do{
                                    htmlContent.append("<tr>").
                                                    append("<td valign='top'>").
                                                        append("No.Evaluasi : ").append(Objects.toString(rs3.getString("no_evaluasi"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs3.getString("tanggal_evaluasi"),"")).
                                                        append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
                                    ps4=koneksi.prepareStatement(
                                        "select pcra_icra_item_evaluasi_konstruksi.nama_item,pcra_icra_evaluasi_konstruksi_item.hasil,pcra_icra_evaluasi_konstruksi_item.keterangan,pcra_icra_evaluasi_konstruksi_item.tindakan_koreksi,"+
                                        "pcra_icra_evaluasi_konstruksi_item.pic "+
                                        "from pcra_icra_evaluasi_konstruksi_item inner join pcra_icra_item_evaluasi_konstruksi on pcra_icra_item_evaluasi_konstruksi.kode_item=pcra_icra_evaluasi_konstruksi_item.kode_item "+
                                        "where pcra_icra_evaluasi_konstruksi_item.no_evaluasi=?"
                                    );
                                    try {
                                        ps4.setString(1,rs3.getString("no_evaluasi"));
                                        rs4=ps4.executeQuery();
                                        if(rs4.next()){
                                            htmlContent.append("<tr>").
                                                            append("<td colspan='2' valign='top' border='0'>").
                                                                append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>").
                                                                    append("<tr>").
                                                                        append("<td width='36%' bgcolor='#FFFAF8' align='center'>Item Evaluasi</td>").
                                                                        append("<td width='10%' bgcolor='#FFFAF8' align='center'>Hasil</td>").
                                                                        append("<td width='20%' bgcolor='#FFFAF8' align='center'>Keterangan</td>").
                                                                        append("<td width='20%' bgcolor='#FFFAF8' align='center'>Tindakan Koreksi</td>").
                                                                        append("<td width='14%' bgcolor='#FFFAF8' align='center'>PIC</td>").
                                                                    append("</tr>");
                                            do{
                                                htmlContent.append("<tr>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("nama_item"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("hasil"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("keterangan"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("tindakan_koreksi"),"")).append("</td>").
                                                                append("<td valign='top'>").append(Objects.toString(rs4.getString("pic"),"")).append("</td>").
                                                            append("</tr>");
                                            }while(rs4.next());
                                            htmlContent.append("</table>").
                                                    append("</td>").
                                                append("</tr>");
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notif : "+e);
                                    } finally{
                                        if(rs4!=null){
                                            rs4.close();
                                        }
                                        if(ps4!=null){
                                            ps4.close();
                                        }
                                    }
                                    htmlContent.append("<tr>").
                                                    append("<td width='50%' border='0' valign='top'>Keputusan Area : ").append(Objects.toString(rs3.getString("keputusan"),"")).append("</td>").
                                                    append("<td width='50%' border='0' valign='top'>Catatan/Tindak Lanjut : ").append(Objects.toString(rs3.getString("catatan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                                append("</tr>").
                                                append("<tr>").
                                                    append("<td width='50%' border='0' valign='top'>IPSRS : ").append(Objects.toString(rs3.getString("nama_petugas"),"")).append("</td>").
                                                    append("<td width='50%' border='0' valign='top'>K3RS : ").append(Objects.toString(rs3.getString("nama_k3rs"),"")).append("</td>").
                                                append("</tr>").
                                                append("<tr>").
                                                    append("<td width='50%' border='0' valign='top'>Tim PPI : ").append(Objects.toString(rs3.getString("nama_ppi"),"")).append("</td>").
                                                    append("<td width='50%' border='0' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs3.getString("pengawas_kontraktor"),"")).append("</td>").
                                                append("</tr>").
                                            append("</table>").
                                        append("</td>").
                                    append("</tr>");
                                }while(rs3.next());
                                htmlContent.append("</table>").
                                        append("</td>").
                                    append("</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : "+e);
                        } finally{
                            if(rs3!=null){
                                rs3.close();
                            }
                            if(ps3!=null){
                                ps3.close();
                            }
                        }
                    }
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

                LoadRiwayatPCRA.setText(
                    "<html>"+
                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                    htmlContent.toString()+
                    "</table>"+
                    "</html>"
                );
                LoadRiwayatPCRA.setCaretPosition(0);
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally{
                htmlContent=null;
                this.setCursor(Cursor.getDefaultCursor());
            }

            try{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                htmlContent = new StringBuilder();
                int urut=1;
                ps3=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_infeksi.no_icra,pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian,pcra_icra_pengkajian_risiko_infeksi.lokasi_sekitar,pcra_icra_pengkajian_risiko_infeksi.rute_pekerja,"+
                    "pcra_icra_pengkajian_risiko_infeksi.jam_mulai,"+
                    "pcra_icra_pengkajian_risiko_infeksi.jam_selesai,pcra_icra_pengkajian_risiko_infeksi.waktu_kerja,pcra_icra_pengkajian_risiko_infeksi.area_tetap_beroperasi,pcra_icra_pengkajian_risiko_infeksi.keterangan_operasi,pcra_icra_kelas_risiko_pencegahan.nama_kelas,"+
                    "pcra_icra_jenis_aktivitas_proyek.nama_aktivitas,pcra_icra_kelas_kewaspadaan.nama_kewaspadaan,pcra_icra_kelas_kewaspadaan.perlu_izin,pcra_icra_pengkajian_risiko_infeksi.alasan_kelas,pcra_icra_pengkajian_risiko_infeksi.keputusan,pcra_icra_pengkajian_risiko_infeksi.persyaratan,"+
                    "pegawai_pemohon.nama as nama_pemohon,pegawai_ipsrs.nama as nama_ipsrs,pegawai_k3rs.nama as nama_k3rs,pegawai_ppi.nama as nama_ppi,pegawai_manajemen.nama as nama_manajemen from pcra_icra_pengkajian_risiko_infeksi "+
                    "inner join pcra_icra_kelas_risiko_pencegahan on pcra_icra_kelas_risiko_pencegahan.kode_kelas=pcra_icra_pengkajian_risiko_infeksi.kode_kelas_risiko "+
                    "inner join pcra_icra_jenis_aktivitas_proyek on pcra_icra_jenis_aktivitas_proyek.kode_aktivitas=pcra_icra_pengkajian_risiko_infeksi.kode_aktivitas "+
                    "inner join pcra_icra_kelas_kewaspadaan on pcra_icra_kelas_kewaspadaan.kode_kewaspadaan=pcra_icra_pengkajian_risiko_infeksi.kode_kewaspadaan "+
                    "inner join pegawai as pegawai_pemohon on pegawai_pemohon.nik=pcra_icra_pengkajian_risiko_infeksi.nik_pemohon inner join pegawai as pegawai_ipsrs on pegawai_ipsrs.nik=pcra_icra_pengkajian_risiko_infeksi.nik_ipsrs "+
                    "inner join pegawai as pegawai_k3rs on pegawai_k3rs.nik=pcra_icra_pengkajian_risiko_infeksi.nik_k3rs inner join pegawai as pegawai_ppi on pegawai_ppi.nik=pcra_icra_pengkajian_risiko_infeksi.nik_ppi "+
                    "inner join pegawai as pegawai_manajemen on pegawai_manajemen.nik=pcra_icra_pengkajian_risiko_infeksi.nik_manajemen where pcra_icra_pengkajian_risiko_infeksi.no_pcra=? "+
                    "order by pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian,pcra_icra_pengkajian_risiko_infeksi.no_icra"
                );
                try {
                    ps3.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs3=ps3.executeQuery();
                    if(rs3.next()){
                        do{
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>No.ICRA</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("no_icra"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Tanggal Pengkajian</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("tanggal_pengkajian"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Ruang/Area Sekitar Lokasi</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("lokasi_sekitar"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Rute Dilalui</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("rute_pekerja"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Jam Dimulai</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("jam_mulai"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Sampai Jam</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("jam_selesai"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Waktu</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("waktu_kerja"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Area Tetap Beroperasi</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("area_tetap_beroperasi"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Keterangan</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("keterangan_operasi"),"")).append("</td>").
                                        append("</tr>");
                            // Kelompok pasien/area berisiko yang terdampak
                            ps4=koneksi.prepareStatement(
                                "select pcra_icra_lokasi_kelompok_risiko_area.nama_area,pcra_icra_pengkajian_risiko_infeksi_area.keterangan from pcra_icra_pengkajian_risiko_infeksi_area "+
                                "inner join pcra_icra_lokasi_kelompok_risiko_area on pcra_icra_lokasi_kelompok_risiko_area.kode_area=pcra_icra_pengkajian_risiko_infeksi_area.kode_area "+
                                "where pcra_icra_pengkajian_risiko_infeksi_area.no_icra=?"
                            );
                            try {
                                ps4.setString(1,rs3.getString("no_icra"));
                                rs4=ps4.executeQuery();
                                if(rs4.next()){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top' width='20%'>Kelompok Pasien/Area Berisiko Yang Terdampak</td>").
                                                    append("<td valign='top' width='1%' align='center'>:</td>").
                                                    append("<td valign='top' width='79%'>");
                                    urut=1;
                                    do{
                                        htmlContent.append(urut).append(". ").append(Objects.toString(rs4.getString("nama_area"),"")).append((rs4.getString("keterangan")==null||rs4.getString("keterangan").equals("")?"":" ("+rs4.getString("keterangan")+")")).append("<br>");
                                        urut++;
                                    }while(rs4.next());
                                    htmlContent.append("</td>").
                                            append("</tr>");
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rs4!=null){
                                    rs4.close();
                                }
                                if(ps4!=null){
                                    ps4.close();
                                }
                            }
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Jenis Aktivitas/Klasifikasi</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_aktivitas"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Kelas Risiko</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_kelas"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Kelas Kewaspadaan</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_kewaspadaan"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Perlu Izin</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("perlu_izin"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Alasan Penetapan</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("alasan_kelas"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                        append("</tr>");
                            // Rencana pengendalian
                            ps4=koneksi.prepareStatement(
                                "select pcra_icra_tindakan_pengendalian.nama_pengendalian,pcra_icra_pengkajian_risiko_infeksi_pengendalian.rencana,pcra_icra_pengkajian_risiko_infeksi_pengendalian.pic "+
                                "from pcra_icra_pengkajian_risiko_infeksi_pengendalian "+
                                "inner join pcra_icra_tindakan_pengendalian on pcra_icra_tindakan_pengendalian.kode_pengendalian=pcra_icra_pengkajian_risiko_infeksi_pengendalian.kode_pengendalian "+
                                "where pcra_icra_pengkajian_risiko_infeksi_pengendalian.no_icra=?"
                            );
                            try {
                                ps4.setString(1,rs3.getString("no_icra"));
                                rs4=ps4.executeQuery();
                                if(rs4.next()){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top' width='20%'>Rencana Pengendalian</td>").
                                                    append("<td valign='top' width='1%' align='center'>:</td>").
                                                    append("<td valign='top' width='79%'>");
                                    urut=1;
                                    do{
                                        htmlContent.append(urut).append(". ").append(Objects.toString(rs4.getString("nama_pengendalian"),"")).append((rs4.getString("rencana")==null||rs4.getString("rencana").equals("")?"":" - Rencana : "+rs4.getString("rencana"))).append((rs4.getString("pic")==null||rs4.getString("pic").equals("")?"":" - PIC : "+rs4.getString("pic"))).append("<br>");
                                        urut++;
                                    }while(rs4.next());
                                    htmlContent.append("</td>").
                                            append("</tr>");
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rs4!=null){
                                    rs4.close();
                                }
                                if(ps4!=null){
                                    ps4.close();
                                }
                            }
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Keputusan Pra-pekerjaan</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("keputusan"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Persyaratan Harus Dipenuhi</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("persyaratan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Pemohon/Unit</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_pemohon"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>IPSRS</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_ipsrs"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>K3RS</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_k3rs"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Tim PPI</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_ppi"),"")).append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='top' width='20%'>Manajemen</td>").
                                            append("<td valign='top' width='1%' align='center'>:</td>").
                                            append("<td valign='top' width='79%'>").append(Objects.toString(rs3.getString("nama_manajemen"),"")).append("</td>").
                                        append("</tr>");
                            // Monitoring ICRA
                            jmlcek=0;
                            ps4=koneksi.prepareStatement(
                                "select pcra_icra_monitoring_infeksi_item.no_monitoring,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_monitoring_infeksi_item.hasil "+
                                "from pcra_icra_monitoring_infeksi_item "+
                                "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                                "where pcra_icra_monitoring_infeksi.no_icra=? and pcra_icra_monitoring_infeksi_item.hasil<>'Tidak Berlaku' order by pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.no_monitoring"
                            );
                            try {
                                ps4.setString(1,rs3.getString("no_icra"));
                                rs4=ps4.executeQuery();
                                if(rs4.last()){
                                    jmlcek=rs4.getRow();
                                    nomorcek=new String[jmlcek];
                                    tanggalcek=new String[jmlcek];
                                    kodecek=new String[jmlcek];
                                    hasilcek=new String[jmlcek];
                                    rs4.first();
                                    k=0;
                                    do{
                                        nomorcek[k]=rs4.getString("no_monitoring");
                                        tanggalcek[k]=rs4.getString("tanggal_monitoring");
                                        kodecek[k]=rs4.getString("kode_item");
                                        hasilcek[k]=rs4.getString("hasil");
                                        k++;
                                    }while(rs4.next());
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rs4!=null){
                                    rs4.close();
                                }
                                if(ps4!=null){
                                    ps4.close();
                                }
                            }
                            ps4=koneksi.prepareStatement(
                                "select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.lokasi_pengukuran,pcra_icra_monitoring_infeksi.partikel,"+
                                "pcra_icra_monitoring_infeksi.tekanan_diferensial,pcra_icra_monitoring_infeksi.suhu,"+
                                "pcra_icra_monitoring_infeksi.kelembapan,pcra_icra_monitoring_infeksi.temuan,pcra_icra_monitoring_infeksi.tindak_lanjut,pcra_icra_monitoring_infeksi.kesimpulan,pcra_icra_monitoring_infeksi.pengawas_pelaksana,pegawai.nama "+
                                "from pcra_icra_monitoring_infeksi inner join pegawai on pegawai.nik=pcra_icra_monitoring_infeksi.nik_ppi where pcra_icra_monitoring_infeksi.no_icra=? "+
                                "order by pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.no_monitoring"
                            );
                            try {
                                ps4.setString(1,rs3.getString("no_icra"));
                                rs4=ps4.executeQuery();
                                if(rs4.next()){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top' width='20%'>Monitoring ICRA</td>").
                                                    append("<td valign='top' width='1%' align='center'>:</td>").
                                                    append("<td valign='top' width='79%'>").
                                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
                                    do{
                                        htmlContent.append("<tr>").
                                                        append("<td valign='top'>").
                                                            append("No.Monitoring : ").append(Objects.toString(rs4.getString("no_monitoring"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs4.getString("tanggal_monitoring"),"")).
                                                            append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
                                        ps5=koneksi.prepareStatement(
                                            "select pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_item_monitoring_infeksi.nama_item,pcra_icra_monitoring_infeksi_item.hasil,pcra_icra_monitoring_infeksi_item.keterangan,"+
                                            "pcra_icra_monitoring_infeksi_item.tindakan_koreksi,pcra_icra_monitoring_infeksi_item.pic from pcra_icra_monitoring_infeksi_item "+
                                            "inner join pcra_icra_item_monitoring_infeksi on pcra_icra_item_monitoring_infeksi.kode_item=pcra_icra_monitoring_infeksi_item.kode_item where pcra_icra_monitoring_infeksi_item.no_monitoring=?"
                                        );
                                        try {
                                            ps5.setString(1,rs4.getString("no_monitoring"));
                                            rs5=ps5.executeQuery();
                                            if(rs5.next()){
                                                htmlContent.append("<tr>").
                                                                append("<td colspan='2' valign='top' border='0'>").
                                                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>").
                                                                        append("<tr>").
                                                                            append("<td width='28%' bgcolor='#FFFAF8' align='center'>Item Monitoring</td>").
                                                                            append("<td width='9%' bgcolor='#FFFAF8' align='center'>Hasil</td>").
                                                                            append("<td width='16%' bgcolor='#FFFAF8' align='center'>Keterangan</td>").
                                                                            append("<td width='16%' bgcolor='#FFFAF8' align='center'>Tindakan Koreksi</td>").
                                                                            append("<td width='11%' bgcolor='#FFFAF8' align='center'>PIC</td>").
                                                                            append("<td width='20%' bgcolor='#FFFAF8' align='center'>Status Tindak Lanjut</td>").
                                                                        append("</tr>");
                                                do{
                                                    statuscek="";
                                                    cekulang="";
                                                    if(Objects.toString(rs5.getString("hasil"),"").equals("Tidak Sesuai")){
                                                        statuscek="Belum Dicek Ulang";
                                                        for(k=0;k<jmlcek;k++){
                                                            if(nomorcek[k].equals(rs4.getString("no_monitoring"))&&kodecek[k].equals(rs5.getString("kode_item"))){
                                                                for(l=k+1;l<jmlcek;l++){
                                                                    if(kodecek[l].equals(kodecek[k])){
                                                                        if(hasilcek[l].equals("Sesuai")){
                                                                            statuscek="Selesai";
                                                                        }else{
                                                                            statuscek="Berulang";
                                                                        }
                                                                        cekulang=", dicek ulang "+nomorcek[l]+" ("+tanggalcek[l]+")";
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    htmlContent.append("<tr>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("nama_item"),"")).append("</td>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("hasil"),"")).append("</td>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("keterangan"),"")).append("</td>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("tindakan_koreksi"),"")).append("</td>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("pic"),"")).append("</td>").
                                                                    append("<td valign='top'>").append(statuscek).append(cekulang).append("</td>").
                                                                append("</tr>");
                                                }while(rs5.next());
                                                htmlContent.append("</table>").
                                                        append("</td>").
                                                    append("</tr>");
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rs5!=null){
                                                rs5.close();
                                            }
                                            if(ps5!=null){
                                                ps5.close();
                                            }
                                        }
                                        htmlContent.append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>Lokasi Ukur : ").append(Objects.toString(rs4.getString("lokasi_pengukuran"),"")).append("</td>").
                                                        append("<td width='50%' border='0' valign='top'>Partikel PM2.5 : ").append(Objects.toString(rs4.getString("partikel"),"")).append(" ug/m3</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>T.Diferensial : ").append(Objects.toString(rs4.getString("tekanan_diferensial"),"")).append(" Pa</td>").
                                                        append("<td width='50%' border='0' valign='top'>Suhu : ").append(Objects.toString(rs4.getString("suhu"),"")).append(" C</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>Kelembapan : ").append(Objects.toString(rs4.getString("kelembapan"),"")).append(" %</td>").
                                                        append("<td width='50%' border='0' valign='top'>Temuan : ").append(Objects.toString(rs4.getString("temuan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>Tindak Lanjut : ").append(Objects.toString(rs4.getString("tindak_lanjut"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                                        append("<td width='50%' border='0' valign='top'>Kesimpulan : ").append(Objects.toString(rs4.getString("kesimpulan"),"")).append("</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>Tim PPI : ").append(Objects.toString(rs4.getString("nama"),"")).append("</td>").
                                                        append("<td width='50%' border='0' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs4.getString("pengawas_pelaksana"),"")).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                        append("</tr>");
                                    }while(rs4.next());
                                    htmlContent.append("</table>").
                                            append("</td>").
                                        append("</tr>");
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rs4!=null){
                                    rs4.close();
                                }
                                if(ps4!=null){
                                    ps4.close();
                                }
                            }
                            nomorcek=null;
                            tanggalcek=null;
                            kodecek=null;
                            hasilcek=null;
                            // Evaluasi ICRA
                            ps4=koneksi.prepareStatement(
                                "select pcra_icra_evaluasi_akhir.no_evaluasi,pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_evaluasi_akhir.jenis_sampel,pcra_icra_evaluasi_akhir.hasil_sampel,pcra_icra_evaluasi_akhir.temuan,"+
                                "pcra_icra_evaluasi_akhir.rekomendasi,pcra_icra_evaluasi_akhir.kesimpulan,pcra_icra_evaluasi_akhir.pengawas_pelaksana,pegawai_ppi.nama as nama_ppi,pegawai_ipsrs.nama as nama_ipsrs,pegawai_k3rs.nama as nama_k3rs "+
                                "from pcra_icra_evaluasi_akhir inner join pegawai as pegawai_ppi on pegawai_ppi.nik=pcra_icra_evaluasi_akhir.nik_ppi inner join pegawai as pegawai_ipsrs on pegawai_ipsrs.nik=pcra_icra_evaluasi_akhir.nik_ipsrs "+
                                "inner join pegawai as pegawai_k3rs on pegawai_k3rs.nik=pcra_icra_evaluasi_akhir.nik_k3rs where pcra_icra_evaluasi_akhir.no_icra=? "+
                                "order by pcra_icra_evaluasi_akhir.tanggal_evaluasi,pcra_icra_evaluasi_akhir.no_evaluasi"
                            );
                            try {
                                ps4.setString(1,rs3.getString("no_icra"));
                                rs4=ps4.executeQuery();
                                if(rs4.next()){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top' width='20%'>Evaluasi ICRA</td>").
                                                    append("<td valign='top' width='1%' align='center'>:</td>").
                                                    append("<td valign='top' width='79%'>").
                                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
                                    do{
                                        htmlContent.append("<tr>").
                                                        append("<td valign='top'>").
                                                            append("No.Evaluasi : ").append(Objects.toString(rs4.getString("no_evaluasi"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs4.getString("tanggal_evaluasi"),"")).
                                                            append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
                                        ps5=koneksi.prepareStatement(
                                            "select pcra_icra_item_evaluasi.nama_item,pcra_icra_evaluasi_akhir_item.hasil,pcra_icra_evaluasi_akhir_item.keterangan from "+
                                            "pcra_icra_evaluasi_akhir_item inner join pcra_icra_item_evaluasi on pcra_icra_item_evaluasi.kode_item=pcra_icra_evaluasi_akhir_item.kode_item where "+
                                            "pcra_icra_evaluasi_akhir_item.no_evaluasi=? order by pcra_icra_evaluasi_akhir_item.kode_item"
                                        );
                                        try {
                                            ps5.setString(1,rs4.getString("no_evaluasi"));
                                            rs5=ps5.executeQuery();
                                            if(rs5.next()){
                                                htmlContent.append("<tr>").
                                                                append("<td colspan='2' valign='top' border='0'>").
                                                                    append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>").
                                                                        append("<tr>").
                                                                            append("<td width='50%' bgcolor='#FFFAF8' align='center'>Item Evaluasi</td>").
                                                                            append("<td width='15%' bgcolor='#FFFAF8' align='center'>Hasil</td>").
                                                                            append("<td width='35%' bgcolor='#FFFAF8' align='center'>Keterangan</td>").
                                                                        append("</tr>");
                                                do{
                                                    htmlContent.append("<tr>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("nama_item"),"")).append("</td>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("hasil"),"")).append("</td>").
                                                                    append("<td valign='top'>").append(Objects.toString(rs5.getString("keterangan"),"")).append("</td>").
                                                                append("</tr>");
                                                }while(rs5.next());
                                                htmlContent.append("</table>").
                                                        append("</td>").
                                                    append("</tr>");
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notif : "+e);
                                        } finally{
                                            if(rs5!=null){
                                                rs5.close();
                                            }
                                            if(ps5!=null){
                                                ps5.close();
                                            }
                                        }
                                        htmlContent.append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>Jenis Sampel : ").append(Objects.toString(rs4.getString("jenis_sampel"),"")).append("</td>").
                                                        append("<td width='50%' border='0' valign='top'>Hasil : ").append(Objects.toString(rs4.getString("hasil_sampel"),"")).append("</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>Temuan : ").append(Objects.toString(rs4.getString("temuan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                                        append("<td width='50%' border='0' valign='top'>Rekomendasi : ").append(Objects.toString(rs4.getString("rekomendasi"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td colspan='2' border='0' valign='top'>Kesimpulan : ").append(Objects.toString(rs4.getString("kesimpulan"),"")).append("</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>Tim PPI : ").append(Objects.toString(rs4.getString("nama_ppi"),"")).append("</td>").
                                                        append("<td width='50%' border='0' valign='top'>K3RS : ").append(Objects.toString(rs4.getString("nama_k3rs"),"")).append("</td>").
                                                    append("</tr>").
                                                    append("<tr>").
                                                        append("<td width='50%' border='0' valign='top'>IPSRS : ").append(Objects.toString(rs4.getString("nama_ipsrs"),"")).append("</td>").
                                                        append("<td width='50%' border='0' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs4.getString("pengawas_pelaksana"),"")).append("</td>").
                                                    append("</tr>").
                                                append("</table>").
                                            append("</td>").
                                        append("</tr>");
                                    }while(rs4.next());
                                    htmlContent.append("</table>").
                                            append("</td>").
                                        append("</tr>");
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            } finally{
                                if(rs4!=null){
                                    rs4.close();
                                }
                                if(ps4!=null){
                                    ps4.close();
                                }
                            }
                        }while(rs3.next());
                    }
                } catch (Exception e) {
                    System.out.println("Notif : "+e);
                } finally{
                    if(rs3!=null){
                        rs3.close();
                    }
                    if(ps3!=null){
                        ps3.close();
                    }
                }
                LoadRiwayatICRA.setText(
                    "<html>"+
                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                    htmlContent.toString()+
                    "</table>"+
                    "</html>"
                );
                LoadRiwayatICRA.setCaretPosition(0);
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally{
                htmlContent=null;
                this.setCursor(Cursor.getDefaultCursor());
            }
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(this.getWidth()-170,HEIGHT));
            TabRiwayat.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            TabRiwayat.setVisible(false);
            LoadRiwayatPCRA.setText("");
            LoadRiwayatICRA.setText("");
            ChkAccor.setVisible(true);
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
