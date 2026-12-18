package pcraicra;

import fungsi.WarnaTable;
import fungsi.koneksiDB;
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
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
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
public final class PCRAICRARekapKinerjaKontraktor extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2,ps3,ps4,ps5;
    private ResultSet rs,rs2,rs3,rs4,rs5;
    private int i=0,haritelat=0,proyek=0,monitoringpcra=0,sesuai=0,tidakaman=0,monitoringicra=0,patuh=0,penghentian=0,itemtidaksesuai=0,berulang=0,belumdicekulang=0,
                layak=0,layakdengancatatan=0,belumlayak=0,terlambat=0,monitoringpcra2=0,sesuai2=0,monitoringicra2=0,patuh2=0,penghentian2=0,itemtidaksesuai2=0,
                berulang2=0,belumdicekulang2=0;
    private int totalproyek=0,totalmonitoringpcra=0,totalsesuai=0,totaltidakaman=0,totalmonitoringicra=0,totalpatuh=0,totalpenghentian=0,totalitemtidaksesuai=0,
                totalberulang=0,totalbelumdicekulang=0,totallayak=0,totallayakdengancatatan=0,totalbelumlayak=0,totalterlambat=0;
    private String nomorsebelum="",kodesebelum="",hasilsebelum="",evaluasi="",tanggallayak="",nomorsebelum2="",kodesebelum2="",hasilsebelum2="",evaluasi2="",tanggallayak2="",
                   kontraktorpilih="",tanggalawal="",tanggalakhir="",katakunci="",kontraktor="",hasil="",hasil2="",kesimpulan="",kesimpulan2="",nomorproyek2="";
    private LocalDate tanggalsekarang,tanggalselesai,tanggalpembanding,tanggalselesai2,tanggalpembanding2;
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form PCRAICRARekapKinerjaKontraktor
     * @param parent
     * @param modal */
    public PCRAICRARekapKinerjaKontraktor(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabMode=new DefaultTableModel(null,new Object[]{
                "Kontraktor","Proyek","Mon.PCRA","% Sesuai PCRA","Tidak Aman","Mon.ICRA","% Patuh ICRA","Penghentian",
                "Item Tdk Sesuai","Berulang","Belum Dicek Ulang","Eval.Layak","Layak Catatan","Belum Layak","Terlambat"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbKontraktor.setModel(tabMode);
        tbKontraktor.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKontraktor.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbKontraktor.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(220);
            }else if(i==1){
                column.setPreferredWidth(45);
            }else if(i==2){
                column.setPreferredWidth(62);
            }else if(i==3){
                column.setPreferredWidth(85);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(58);
            }else if(i==6){
                column.setPreferredWidth(80);
            }else if(i==7){
                column.setPreferredWidth(72);
            }else if(i==8){
                column.setPreferredWidth(87);
            }else if(i==9){
                column.setPreferredWidth(55);
            }else if(i==10){
                column.setPreferredWidth(100);
            }else if(i==11){
                column.setPreferredWidth(60);
            }else if(i==12){
                column.setPreferredWidth(80);
            }else if(i==13){
                column.setPreferredWidth(70);
            }else if(i==14){
                column.setPreferredWidth(60);
            }
        }
        tbKontraktor.setDefaultRenderer(Object.class, new WarnaTable());

        tabMode2=new DefaultTableModel(null,new Object[]{
                "No.PCRA","Nama Proyek","Mulai","Perkiraan Selesai","Mon.PCRA","% Sesuai PCRA","Mon.ICRA","% Patuh ICRA",
                "Penghentian","Item Tdk Sesuai","Berulang","Belum Dicek Ulang","Evaluasi Akhir Terakhir","Tgl.Layak"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincian.setModel(tabMode2);
        tbRincian.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincian.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbRincian.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(110);
            }else if(i==1){
                column.setPreferredWidth(220);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(95);
            }else if(i==4){
                column.setPreferredWidth(62);
            }else if(i==5){
                column.setPreferredWidth(85);
            }else if(i==6){
                column.setPreferredWidth(58);
            }else if(i==7){
                column.setPreferredWidth(80);
            }else if(i==8){
                column.setPreferredWidth(72);
            }else if(i==9){
                column.setPreferredWidth(87);
            }else if(i==10){
                column.setPreferredWidth(55);
            }else if(i==11){
                column.setPreferredWidth(100);
            }else if(i==12){
                column.setPreferredWidth(135);
            }else if(i==13){
                column.setPreferredWidth(170);
            }
        }
        tbRincian.setDefaultRenderer(Object.class, new WarnaTable());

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
        Scroll = new widget.ScrollPane();
        tbKontraktor = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        Scroll2 = new widget.ScrollPane();
        tbRincian = new widget.Table();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Kinerja Kontraktor PCRA/ICRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(44, 44));

        tbKontraktor.setName("tbKontraktor"); // NOI18N
        tbKontraktor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbKontraktorMouseClicked(evt);
            }
        });
        tbKontraktor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbKontraktorKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbKontraktor);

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

        Scroll2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Proyek :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        Scroll2.setName("Scroll2"); // NOI18N

        tbRincian.setName("tbRincian"); // NOI18N
        Scroll2.setViewportView(tbRincian);

        PanelAccor.add(Scroll2, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(55, 23));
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
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            }else{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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
                                            append("<td valign='top' colspan='15' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>REKAP KINERJA KONTRAKTOR PCRA/ICRA<br>PERIODE PENGKAJIAN ").append(Valid.SetTgl3(tanggalawal)).append(" S.D. ").append(Valid.SetTgl3(tanggalakhir)).append("<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='210px'><b>Kontraktor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Proyek</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Mon.PCRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>% Sesuai PCRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Tidak Aman</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Mon.ICRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>% Patuh ICRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Penghentian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Item Tdk Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Berulang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Belum Dicek Ulang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Eval.Layak</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Layak Catatan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Belum Layak</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Terlambat</b></td>").
                                        append("</tr>");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(Objects.toString(tbKontraktor.getValueAt(i,0),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,1),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,2),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,3),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,4),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,5),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,6),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,7),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,8),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,9),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,10),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,11),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,12),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,13),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,14),"")).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1015px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;
                            f = new File("RekapKinerjaKontraktorPCRAICRA.html");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                            bw.close();
                            LoadHTML.setText("");
                            Desktop.getDesktop().browse(f.toURI());
                            break;
                        case "Laporan 2 (WPS)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                            append("<td valign='top' colspan='15' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>REKAP KINERJA KONTRAKTOR PCRA/ICRA<br>PERIODE PENGKAJIAN ").append(Valid.SetTgl3(tanggalawal)).append(" S.D. ").append(Valid.SetTgl3(tanggalakhir)).append("<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='210px'><b>Kontraktor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Proyek</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Mon.PCRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>% Sesuai PCRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Tidak Aman</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Mon.ICRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>% Patuh ICRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Penghentian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Item Tdk Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Berulang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Belum Dicek Ulang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Eval.Layak</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Layak Catatan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Belum Layak</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Terlambat</b></td>").
                                        append("</tr>");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(Objects.toString(tbKontraktor.getValueAt(i,0),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,1),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,2),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,3),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,4),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,5),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,6),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,7),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,8),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,9),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,10),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,11),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,12),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,13),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,14),"")).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1015px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;
                            f = new File("RekapKinerjaKontraktorPCRAICRA.wps");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                            bw.close();
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 3 (Excel)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("<tr class='isi2'>").
                                            append("<td valign='top' colspan='15' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>REKAP KINERJA KONTRAKTOR PCRA/ICRA<br>PERIODE PENGKAJIAN ").append(Valid.SetTgl3(tanggalawal)).append(" S.D. ").append(Valid.SetTgl3(tanggalakhir)).append("<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='210px'><b>Kontraktor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='45px'><b>Proyek</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Mon.PCRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>% Sesuai PCRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Tidak Aman</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Mon.ICRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>% Patuh ICRA</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='65px'><b>Penghentian</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Item Tdk Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Berulang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Belum Dicek Ulang</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Eval.Layak</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='55px'><b>Layak Catatan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Belum Layak</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='60px'><b>Terlambat</b></td>").
                                        append("</tr>");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(Objects.toString(tbKontraktor.getValueAt(i,0),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,1),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,2),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,3),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,4),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,5),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,6),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,7),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,8),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,9),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,10),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,11),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,12),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,13),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbKontraktor.getValueAt(i,14),"")).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1015px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;
                            f = new File("RekapKinerjaKontraktorPCRAICRA.xls");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                            bw.close();
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 4 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("\"Kontraktor\";\"Proyek\";\"Mon.PCRA\";\"% Sesuai PCRA\";\"Tidak Aman\";\"Mon.ICRA\";\"% Patuh ICRA\";\"Penghentian\";\"Item Tdk Sesuai\";\"Berulang\";\"Belum Dicek Ulang\";\"Eval.Layak\";\"Layak Catatan\";\"Belum Layak\";\"Terlambat\"\n");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append("\"").append(Objects.toString(tbKontraktor.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,10),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,11),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,12),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,13),"")).append("\";\"").append(Objects.toString(tbKontraktor.getValueAt(i,14),"")).append("\"\n");
                            }
                            f = new File("RekapKinerjaKontraktorPCRAICRA.csv");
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
        if(tbKontraktor.getSelectedRow()!= -1){
            isMenu();
            tampilRincian();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data kontraktor yang mau ditampilkan rincian proyeknya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void tbKontraktorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbKontraktorMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                isMenu();
                if(tbKontraktor.getSelectedRow()!= -1){
                    tampilRincian();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbKontraktorMouseClicked

    private void tbKontraktorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbKontraktorKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbKontraktor.getSelectedRow()!= -1){
                    tampilRincian();
                }
            }
        }
    }//GEN-LAST:event_tbKontraktorKeyPressed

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
            PCRAICRARekapKinerjaKontraktor dialog = new PCRAICRARekapKinerjaKontraktor(new javax.swing.JFrame(), true);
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
    private widget.PanelBiasa PanelAccor;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.TextBox TCari;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.Table tbKontraktor;
    private widget.Table tbRincian;
    // End of variables declaration//GEN-END:variables

    private void tampil(){
        Valid.tabelKosong(tabMode);
        Valid.tabelKosong(tabMode2);
        totalproyek=0;
        totalmonitoringpcra=0;
        totalsesuai=0;
        totaltidakaman=0;
        totalmonitoringicra=0;
        totalpatuh=0;
        totalpenghentian=0;
        totalitemtidaksesuai=0;
        totalberulang=0;
        totalbelumdicekulang=0;
        totallayak=0;
        totallayakdengancatatan=0;
        totalbelumlayak=0;
        totalterlambat=0;
        tanggalsekarang=LocalDate.now();
        tanggalawal=Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00";
        tanggalakhir=Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59";
        katakunci=TCari.getText().trim();
        try{
            ps=koneksi.prepareStatement(
                "select pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek from pcra_icra_pengkajian_risiko_prakonstruksi where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+(katakunci.equals("")?"":
                "and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) ")+
                "group by pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek"
            );
            try {
                ps.setString(1,tanggalawal);
                ps.setString(2,tanggalakhir);
                if(!katakunci.equals("")){
                    ps.setString(3,"%"+katakunci+"%");
                    ps.setString(4,"%"+katakunci+"%");
                    ps.setString(5,"%"+katakunci+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    kontraktor=Objects.toString(rs.getString("pelaksana_proyek"),"");
                    proyek=0;
                    monitoringpcra=0;
                    sesuai=0;
                    tidakaman=0;
                    monitoringicra=0;
                    patuh=0;
                    penghentian=0;
                    itemtidaksesuai=0;
                    berulang=0;
                    belumdicekulang=0;
                    layak=0;
                    layakdengancatatan=0;
                    belumlayak=0;
                    terlambat=0;

                    ps2=koneksi.prepareStatement(
                        "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai from pcra_icra_pengkajian_risiko_prakonstruksi "+
                        "where pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek=? and pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                        (katakunci.equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or "+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) ")
                    );
                    try {
                        ps2.setString(1,kontraktor);
                        ps2.setString(2,tanggalawal);
                        ps2.setString(3,tanggalakhir);
                        if(!katakunci.equals("")){
                            ps2.setString(4,"%"+katakunci+"%");
                            ps2.setString(5,"%"+katakunci+"%");
                            ps2.setString(6,"%"+katakunci+"%");
                        }
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            proyek++;
                            evaluasi="";
                            tanggallayak="";
                            ps3=koneksi.prepareStatement(
                                "select pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.keputusan from pcra_icra_evaluasi_konstruksi "+
                                "where pcra_icra_evaluasi_konstruksi.no_pcra=? order by pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.no_evaluasi"
                            );
                            try {
                                ps3.setString(1,rs2.getString("no_pcra"));
                                rs3=ps3.executeQuery();
                                while(rs3.next()){
                                    evaluasi=rs3.getString("keputusan");
                                    if(tanggallayak.equals("")&&(evaluasi.equals("Layak Digunakan")||evaluasi.equals("Layak Dengan Catatan"))){
                                        tanggallayak=rs3.getString("tanggal_evaluasi").substring(0,10);
                                    }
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
                            if(evaluasi.equals("Layak Digunakan")){
                                layak++;
                            }else if(evaluasi.equals("Layak Dengan Catatan")){
                                layakdengancatatan++;
                            }else if(evaluasi.equals("Belum Layak Digunakan")){
                                belumlayak++;
                            }
                            try {
                                tanggalselesai=LocalDate.parse(rs2.getString("perkiraan_selesai"));
                                tanggalpembanding=(tanggallayak.equals("")?tanggalsekarang:LocalDate.parse(tanggallayak));
                                if(tanggalpembanding.isAfter(tanggalselesai)){
                                    terlambat++;
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    ps2=koneksi.prepareStatement(
                        "select pcra_icra_monitoring_konstruksi.kesimpulan,pcra_icra_monitoring_konstruksi.keputusan from pcra_icra_monitoring_konstruksi "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra "+
                        "where pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek=? and pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                        (katakunci.equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or "+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) ")
                    );
                    try {
                        ps2.setString(1,kontraktor);
                        ps2.setString(2,tanggalawal);
                        ps2.setString(3,tanggalakhir);
                        if(!katakunci.equals("")){
                            ps2.setString(4,"%"+katakunci+"%");
                            ps2.setString(5,"%"+katakunci+"%");
                            ps2.setString(6,"%"+katakunci+"%");
                        }
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            monitoringpcra++;
                            kesimpulan=rs2.getString("kesimpulan");
                            if(kesimpulan.equals("Sesuai")){
                                sesuai++;
                            }else if(kesimpulan.equals("Tidak Aman")){
                                tidakaman++;
                            }
                            if(rs2.getString("keputusan").equals("Hentikan Sementara")){
                                penghentian++;
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    ps2=koneksi.prepareStatement(
                        "select pcra_icra_monitoring_infeksi.kesimpulan from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra where pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek=? "+
                        "and pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+(katakunci.equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or "+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) ")
                    );
                    try {
                        ps2.setString(1,kontraktor);
                        ps2.setString(2,tanggalawal);
                        ps2.setString(3,tanggalakhir);
                        if(!katakunci.equals("")){
                            ps2.setString(4,"%"+katakunci+"%");
                            ps2.setString(5,"%"+katakunci+"%");
                            ps2.setString(6,"%"+katakunci+"%");
                        }
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            monitoringicra++;
                            kesimpulan=rs2.getString("kesimpulan");
                            if(kesimpulan.equals("Patuh")){
                                patuh++;
                            }else if(kesimpulan.equals("Pekerjaan Dihentikan")){
                                penghentian++;
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    ps2=koneksi.prepareStatement(
                        "select pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi_item.kode_item,pcra_icra_monitoring_konstruksi_item.hasil from pcra_icra_monitoring_konstruksi_item "+
                        "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra "+
                        "where pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek=? and pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                        (katakunci.equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or "+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) ")+"and pcra_icra_monitoring_konstruksi_item.hasil<>'Tidak Berlaku' "+
                        "order by pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi_item.kode_item,pcra_icra_monitoring_konstruksi.tanggal_monitoring,"+
                        "pcra_icra_monitoring_konstruksi.no_monitoring"
                    );
                    try {
                        ps2.setString(1,kontraktor);
                        ps2.setString(2,tanggalawal);
                        ps2.setString(3,tanggalakhir);
                        if(!katakunci.equals("")){
                            ps2.setString(4,"%"+katakunci+"%");
                            ps2.setString(5,"%"+katakunci+"%");
                            ps2.setString(6,"%"+katakunci+"%");
                        }
                        rs2=ps2.executeQuery();
                        nomorsebelum="";
                        kodesebelum="";
                        hasilsebelum="";
                        while(rs2.next()){
                            hasil=rs2.getString("hasil");
                            if(hasil.equals("Tidak Sesuai")){
                                itemtidaksesuai++;
                            }
                            if(rs2.getString("no_pcra").equals(nomorsebelum)&&rs2.getString("kode_item").equals(kodesebelum)){
                                if(hasilsebelum.equals("Tidak Sesuai")&&hasil.equals("Tidak Sesuai")){
                                    berulang++;
                                }
                            }else{
                                if(hasilsebelum.equals("Tidak Sesuai")){
                                    belumdicekulang++;
                                }
                                nomorsebelum=rs2.getString("no_pcra");
                                kodesebelum=rs2.getString("kode_item");
                            }
                            hasilsebelum=hasil;
                        }
                        if(hasilsebelum.equals("Tidak Sesuai")){
                            belumdicekulang++;
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    ps2=koneksi.prepareStatement(
                        "select pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_monitoring_infeksi_item.hasil from pcra_icra_monitoring_infeksi_item "+
                        "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                        "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                        "inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_pengkajian_risiko_infeksi.no_pcra "+
                        "where pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek=? and pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+
                        (katakunci.equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or "+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) ")+"and pcra_icra_monitoring_infeksi_item.hasil<>'Tidak Berlaku' "+
                        "order by pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_monitoring_infeksi.tanggal_monitoring,"+
                        "pcra_icra_monitoring_infeksi.no_monitoring"
                    );
                    try {
                        ps2.setString(1,kontraktor);
                        ps2.setString(2,tanggalawal);
                        ps2.setString(3,tanggalakhir);
                        if(!katakunci.equals("")){
                            ps2.setString(4,"%"+katakunci+"%");
                            ps2.setString(5,"%"+katakunci+"%");
                            ps2.setString(6,"%"+katakunci+"%");
                        }
                        rs2=ps2.executeQuery();
                        nomorsebelum="";
                        kodesebelum="";
                        hasilsebelum="";
                        while(rs2.next()){
                            hasil=rs2.getString("hasil");
                            if(hasil.equals("Tidak Sesuai")){
                                itemtidaksesuai++;
                            }
                            if(rs2.getString("no_icra").equals(nomorsebelum)&&rs2.getString("kode_item").equals(kodesebelum)){
                                if(hasilsebelum.equals("Tidak Sesuai")&&hasil.equals("Tidak Sesuai")){
                                    berulang++;
                                }
                            }else{
                                if(hasilsebelum.equals("Tidak Sesuai")){
                                    belumdicekulang++;
                                }
                                nomorsebelum=rs2.getString("no_icra");
                                kodesebelum=rs2.getString("kode_item");
                            }
                            hasilsebelum=hasil;
                        }
                        if(hasilsebelum.equals("Tidak Sesuai")){
                            belumdicekulang++;
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }

                    tabMode.addRow(new Object[]{
                        kontraktor.toUpperCase(),proyek+"",monitoringpcra+"",
                        (monitoringpcra==0?"0.0":(Math.round(sesuai*1000.0/monitoringpcra)/10.0)+""),tidakaman+"",monitoringicra+"",
                        (monitoringicra==0?"0.0":(Math.round(patuh*1000.0/monitoringicra)/10.0)+""),penghentian+"",itemtidaksesuai+"",berulang+"",belumdicekulang+"",
                        layak+"",layakdengancatatan+"",belumlayak+"",terlambat+""
                    });
                    totalproyek=totalproyek+proyek;
                    totalmonitoringpcra=totalmonitoringpcra+monitoringpcra;
                    totalsesuai=totalsesuai+sesuai;
                    totaltidakaman=totaltidakaman+tidakaman;
                    totalmonitoringicra=totalmonitoringicra+monitoringicra;
                    totalpatuh=totalpatuh+patuh;
                    totalpenghentian=totalpenghentian+penghentian;
                    totalitemtidaksesuai=totalitemtidaksesuai+itemtidaksesuai;
                    totalberulang=totalberulang+berulang;
                    totalbelumdicekulang=totalbelumdicekulang+belumdicekulang;
                    totallayak=totallayak+layak;
                    totallayakdengancatatan=totallayakdengancatatan+layakdengancatatan;
                    totalbelumlayak=totalbelumlayak+belumlayak;
                    totalterlambat=totalterlambat+terlambat;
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
            if(tabMode.getRowCount()>0){
                tabMode.addRow(new Object[]{
                    "Total :",totalproyek+"",totalmonitoringpcra+"",(totalmonitoringpcra==0?"0.0":(Math.round(totalsesuai*1000.0/totalmonitoringpcra)/10.0)+""),totaltidakaman+"",
                    totalmonitoringicra+"",(totalmonitoringicra==0?"0.0":(Math.round(totalpatuh*1000.0/totalmonitoringicra)/10.0)+""),totalpenghentian+"",totalitemtidaksesuai+"",
                    totalberulang+"",totalbelumdicekulang+"",totallayak+"",totallayakdengancatatan+"",totalbelumlayak+"",totalterlambat+""
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+(tabMode.getRowCount()>0?tabMode.getRowCount()-1:0));
    }

    private void tampilRincian(){
        Valid.tabelKosong(tabMode2);
        if((ceksukses==false)&&(Scroll2.isVisible()==true)){
            kontraktorpilih=tbKontraktor.getValueAt(tbKontraktor.getSelectedRow(),0).toString();
            if(!kontraktorpilih.equals("Total :")){
                tanggalsekarang=LocalDate.now();
                try{
                    ps4=koneksi.prepareStatement(
                        "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,"+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai from pcra_icra_pengkajian_risiko_prakonstruksi where pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek=? "+
                        "and pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? "+(katakunci.equals("")?"":"and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or "+
                        "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) ")+
                        "order by pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra"
                    );
                    try {
                        ps4.setString(1,kontraktorpilih);
                        ps4.setString(2,tanggalawal);
                        ps4.setString(3,tanggalakhir);
                        if(!katakunci.equals("")){
                            ps4.setString(4,"%"+katakunci+"%");
                            ps4.setString(5,"%"+katakunci+"%");
                            ps4.setString(6,"%"+katakunci+"%");
                        }
                        rs4=ps4.executeQuery();
                        while(rs4.next()){
                            nomorproyek2=rs4.getString("no_pcra");
                            monitoringpcra2=0;
                            sesuai2=0;
                            monitoringicra2=0;
                            patuh2=0;
                            penghentian2=0;
                            itemtidaksesuai2=0;
                            berulang2=0;
                            belumdicekulang2=0;
                            evaluasi2="";
                            tanggallayak2="";

                            ps5=koneksi.prepareStatement(
                                "select pcra_icra_monitoring_konstruksi.kesimpulan,pcra_icra_monitoring_konstruksi.keputusan from pcra_icra_monitoring_konstruksi where pcra_icra_monitoring_konstruksi.no_pcra=?"
                            );
                            try {
                                ps5.setString(1,nomorproyek2);
                                rs5=ps5.executeQuery();
                                while(rs5.next()){
                                    monitoringpcra2++;
                                    if(rs5.getString("kesimpulan").equals("Sesuai")){
                                        sesuai2++;
                                    }
                                    if(rs5.getString("keputusan").equals("Hentikan Sementara")){
                                        penghentian2++;
                                    }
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

                            ps5=koneksi.prepareStatement(
                                "select pcra_icra_monitoring_infeksi.kesimpulan from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra where pcra_icra_pengkajian_risiko_infeksi.no_pcra=?"
                            );
                            try {
                                ps5.setString(1,nomorproyek2);
                                rs5=ps5.executeQuery();
                                while(rs5.next()){
                                    monitoringicra2++;
                                    kesimpulan2=rs5.getString("kesimpulan");
                                    if(kesimpulan2.equals("Patuh")){
                                        patuh2++;
                                    }else if(kesimpulan2.equals("Pekerjaan Dihentikan")){
                                        penghentian2++;
                                    }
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

                            ps5=koneksi.prepareStatement(
                                "select pcra_icra_monitoring_konstruksi_item.kode_item,pcra_icra_monitoring_konstruksi_item.hasil from pcra_icra_monitoring_konstruksi_item "+
                                "inner join pcra_icra_monitoring_konstruksi on pcra_icra_monitoring_konstruksi.no_monitoring=pcra_icra_monitoring_konstruksi_item.no_monitoring "+
                                "where pcra_icra_monitoring_konstruksi.no_pcra=? and pcra_icra_monitoring_konstruksi_item.hasil<>'Tidak Berlaku' "+
                                "order by pcra_icra_monitoring_konstruksi_item.kode_item,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_monitoring_konstruksi.no_monitoring"
                            );
                            try {
                                ps5.setString(1,nomorproyek2);
                                rs5=ps5.executeQuery();
                                kodesebelum2="";
                                hasilsebelum2="";
                                while(rs5.next()){
                                    hasil2=rs5.getString("hasil");
                                    if(hasil2.equals("Tidak Sesuai")){
                                        itemtidaksesuai2++;
                                    }
                                    if(rs5.getString("kode_item").equals(kodesebelum2)){
                                        if(hasilsebelum2.equals("Tidak Sesuai")&&hasil2.equals("Tidak Sesuai")){
                                            berulang2++;
                                        }
                                    }else{
                                        if(hasilsebelum2.equals("Tidak Sesuai")){
                                            belumdicekulang2++;
                                        }
                                        kodesebelum2=rs5.getString("kode_item");
                                    }
                                    hasilsebelum2=hasil2;
                                }
                                if(hasilsebelum2.equals("Tidak Sesuai")){
                                    belumdicekulang2++;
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

                            ps5=koneksi.prepareStatement(
                                "select pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_monitoring_infeksi_item.hasil from pcra_icra_monitoring_infeksi_item "+
                                "inner join pcra_icra_monitoring_infeksi on pcra_icra_monitoring_infeksi.no_monitoring=pcra_icra_monitoring_infeksi_item.no_monitoring "+
                                "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra "+
                                "where pcra_icra_pengkajian_risiko_infeksi.no_pcra=? and pcra_icra_monitoring_infeksi_item.hasil<>'Tidak Berlaku' "+
                                "order by pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_monitoring_infeksi.tanggal_monitoring,"+
                                "pcra_icra_monitoring_infeksi.no_monitoring"
                            );
                            try {
                                ps5.setString(1,nomorproyek2);
                                rs5=ps5.executeQuery();
                                nomorsebelum2="";
                                kodesebelum2="";
                                hasilsebelum2="";
                                while(rs5.next()){
                                    hasil2=rs5.getString("hasil");
                                    if(hasil2.equals("Tidak Sesuai")){
                                        itemtidaksesuai2++;
                                    }
                                    if(rs5.getString("no_icra").equals(nomorsebelum2)&&rs5.getString("kode_item").equals(kodesebelum2)){
                                        if(hasilsebelum2.equals("Tidak Sesuai")&&hasil2.equals("Tidak Sesuai")){
                                            berulang2++;
                                        }
                                    }else{
                                        if(hasilsebelum2.equals("Tidak Sesuai")){
                                            belumdicekulang2++;
                                        }
                                        nomorsebelum2=rs5.getString("no_icra");
                                        kodesebelum2=rs5.getString("kode_item");
                                    }
                                    hasilsebelum2=hasil2;
                                }
                                if(hasilsebelum2.equals("Tidak Sesuai")){
                                    belumdicekulang2++;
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

                            ps5=koneksi.prepareStatement(
                                "select pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.keputusan from pcra_icra_evaluasi_konstruksi "+
                                "where pcra_icra_evaluasi_konstruksi.no_pcra=? order by pcra_icra_evaluasi_konstruksi.tanggal_evaluasi,pcra_icra_evaluasi_konstruksi.no_evaluasi"
                            );
                            try {
                                ps5.setString(1,nomorproyek2);
                                rs5=ps5.executeQuery();
                                while(rs5.next()){
                                    evaluasi2=rs5.getString("keputusan");
                                    if(tanggallayak2.equals("")&&(evaluasi2.equals("Layak Digunakan")||evaluasi2.equals("Layak Dengan Catatan"))){
                                        tanggallayak2=rs5.getString("tanggal_evaluasi").substring(0,10);
                                    }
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

                            haritelat=0;
                            try {
                                tanggalselesai2=LocalDate.parse(rs4.getString("perkiraan_selesai"));
                                tanggalpembanding2=(tanggallayak2.equals("")?tanggalsekarang:LocalDate.parse(tanggallayak2));
                                if(tanggalpembanding2.isAfter(tanggalselesai2)){
                                    haritelat=(int)ChronoUnit.DAYS.between(tanggalselesai2,tanggalpembanding2);
                                }
                            } catch (Exception e) {
                                System.out.println("Notif : "+e);
                            }

                            tabMode2.addRow(new Object[]{
                                nomorproyek2,rs4.getString("nama_proyek"),rs4.getString("mulai_proyek"),rs4.getString("perkiraan_selesai"),monitoringpcra2+"",(monitoringpcra2==0?"0.0":(Math.round(sesuai2*1000.0/monitoringpcra2)/10.0)+""),
                                monitoringicra2+"",(monitoringicra2==0?"0.0":(Math.round(patuh2*1000.0/monitoringicra2)/10.0)+""),penghentian2+"",itemtidaksesuai2+"",berulang2+"",belumdicekulang2+"",(evaluasi2.equals("")?"-":evaluasi2),
                                (tanggallayak2.equals("")?"-":tanggallayak2)+(haritelat==0?"":(tanggallayak2.equals("")?" (lewat ":" (terlambat ")+haritelat+" hari)")
                            });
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
                }catch(Exception e){
                    System.out.println("Notifikasi : "+e);
                }
            }
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(this.getWidth()-260,HEIGHT));
            Scroll2.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            Scroll2.setVisible(false);
            Valid.tabelKosong(tabMode2);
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
