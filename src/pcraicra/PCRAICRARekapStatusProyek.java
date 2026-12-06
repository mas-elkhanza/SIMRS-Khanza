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
    private PreparedStatement ps,ps2,ps3,ps4;
    private ResultSet rs,rs2,rs3,rs4;
    private int i=0;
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
                "No.PCRA", "No.Proyek", "Nama Proyek", "Mulai Proyek",
                "Kelas Risiko", "Perlu ICRA", "Jml.ICRA", "Keputusan ICRA Terakhir",
                "Jml.Mon.PCRA", "Tgl.Mon.PCRA Terakhir", "Keputusan Mon.PCRA Terakhir", "Jml.Eval.PCRA",
                "Tgl.Eval.PCRA Terakhir", "Keputusan Eval.PCRA Terakhir", "Jml.Mon.ICRA", "Tgl.Mon.ICRA Terakhir",
                "Kesimpulan Mon.ICRA Terakhir", "Jml.Eval.ICRA", "Tgl.Eval.ICRA Terakhir", "Kesimpulan Eval.ICRA Terakhir"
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
        LoadRiwayat.setEditable(false);
        LoadRiwayat.setEditorKit(kit2);
        StyleSheet styleSheet2 = kit2.getStyleSheet();
        styleSheet2.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}.isi a{text-decoration:none;color:#8b9b95;padding:0 0 0 0px;font-family: Tahoma;font-size: 8.5px;border: white;}"
        );
        Document doc2 = kit2.createDefaultDocument();
        LoadRiwayat.setDocument(doc2);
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
        tbObat = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        ScrollRiwayat = new widget.ScrollPane();
        LoadRiwayat = new widget.editorpane();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Status Proyek PCRA/ICRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(44, 44));

        tbObat.setToolTipText("Silahkan klik untuk memilih data proyek yang mau ditampilkan riwayatnya");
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
        PanelAccor.setBorder(null);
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

        ScrollRiwayat.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Riwayat Pengkajian PCRA/ICRA : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollRiwayat.setName("ScrollRiwayat"); // NOI18N
        ScrollRiwayat.setOpaque(true);

        LoadRiwayat.setBorder(null);
        LoadRiwayat.setName("LoadRiwayat"); // NOI18N
        ScrollRiwayat.setViewportView(LoadRiwayat);

        PanelAccor.add(ScrollRiwayat, java.awt.BorderLayout.CENTER);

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
                        htmlContent.append(
                            "<tr class='isi2'>"+
                                "<td valign='top' colspan='20' align='center'>"+
                                    "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                    akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                    akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                    "<font size='2' face='Tahoma'>REKAP STATUS PROYEK PCRA/ICRA<br>PERIODE MULAI PROYEK "+Tgl1.getSelectedItem()+" S.D. "+Tgl2.getSelectedItem()+"<br><br></font>"+
                                "</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>No.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='123px'><b>No.Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Nama Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Mulai Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Kelas Risiko</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='93px'><b>Perlu ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Jml.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Keputusan Mon.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan Eval.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Kesimpulan Mon.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='235px'><b>Kesimpulan Eval.ICRA Terakhir</b></td>"+
                            "</tr>"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append(
                                "<tr class='isi'>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,0),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,1),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,2),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,3),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,4),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,5),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,6),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,7),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,8),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,9),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,10),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,11),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,12),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,13),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,14),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,15),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,16),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,17),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,18),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,19),"")+"</td>"+
                                "</tr>");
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
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Desktop.getDesktop().browse(f.toURI());
                        break;

                        case "Laporan 2 (WPS)":
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "<tr class='isi2'>"+
                                "<td valign='top' colspan='20' align='center'>"+
                                    "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                    akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                    akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                    "<font size='2' face='Tahoma'>REKAP STATUS PROYEK PCRA/ICRA<br>PERIODE MULAI PROYEK "+Tgl1.getSelectedItem()+" S.D. "+Tgl2.getSelectedItem()+"<br><br></font>"+
                                "</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>No.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='123px'><b>No.Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Nama Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Mulai Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Kelas Risiko</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='93px'><b>Perlu ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Jml.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Keputusan Mon.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan Eval.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Kesimpulan Mon.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='235px'><b>Kesimpulan Eval.ICRA Terakhir</b></td>"+
                            "</tr>"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append(
                                "<tr class='isi'>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,0),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,1),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,2),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,3),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,4),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,5),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,6),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,7),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,8),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,9),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,10),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,11),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,12),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,13),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,14),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,15),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,16),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,17),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,18),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,19),"")+"</td>"+
                                "</tr>");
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
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Valid.panggilUrl2(f.toString());
                        break;

                        case "Laporan 3 (Excel)":
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "<tr class='isi2'>"+
                                "<td valign='top' colspan='20' align='center'>"+
                                    "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                    akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                    akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                    "<font size='2' face='Tahoma'>REKAP STATUS PROYEK PCRA/ICRA<br>PERIODE MULAI PROYEK "+Tgl1.getSelectedItem()+" S.D. "+Tgl2.getSelectedItem()+"<br><br></font>"+
                                "</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>No.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='123px'><b>No.Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Nama Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Mulai Proyek</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Kelas Risiko</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='93px'><b>Perlu ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Jml.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='220px'><b>Keputusan Mon.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.PCRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Keputusan Eval.PCRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='108px'><b>Jml.Mon.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='175px'><b>Tgl.Mon.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='228px'><b>Kesimpulan Mon.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='115px'><b>Jml.Eval.ICRA</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='183px'><b>Tgl.Eval.ICRA Terakhir</b></td>"+
                            "<td valign='middle' bgcolor='#FFFAFA' align='center' width='235px'><b>Kesimpulan Eval.ICRA Terakhir</b></td>"+
                            "</tr>"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append(
                                "<tr class='isi'>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,0),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,1),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,2),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,3),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,4),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,5),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,6),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,7),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,8),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,9),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,10),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,11),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,12),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,13),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,14),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,15),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,16),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,17),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,18),"")+"</td>"+
                                    "<td valign='top'>"+Objects.toString(tbObat.getValueAt(i,19),"")+"</td>"+
                                "</tr>");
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
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Valid.panggilUrl2(f.toString());
                        break;

                        case "Laporan 4 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("\"No.PCRA\""+";"+"\"No.Proyek\""+";"+"\"Nama Proyek\""+";"+"\"Mulai Proyek\""+";"+"\"Kelas Risiko\""+";"+"\"Perlu ICRA\""+";"+"\"Jml.ICRA\""+";"+"\"Keputusan ICRA Terakhir\""+";"+"\"Jml.Mon.PCRA\""+";"+"\"Tgl.Mon.PCRA Terakhir\""+";"+"\"Keputusan Mon.PCRA Terakhir\""+";"+"\"Jml.Eval.PCRA\""+";"+"\"Tgl.Eval.PCRA Terakhir\""+";"+"\"Keputusan Eval.PCRA Terakhir\""+";"+"\"Jml.Mon.ICRA\""+";"+"\"Tgl.Mon.ICRA Terakhir\""+";"+"\"Kesimpulan Mon.ICRA Terakhir\""+";"+"\"Jml.Eval.ICRA\""+";"+"\"Tgl.Eval.ICRA Terakhir\""+";"+"\"Kesimpulan Eval.ICRA Terakhir\""+"\n");
                            for (i = 0; i < tabMode.getRowCount(); i++) {
                                htmlContent.append(
                                    "\""+Objects.toString(tbObat.getValueAt(i,0),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,1),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,2),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,3),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,4),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,5),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,6),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,7),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,8),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,9),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,10),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,11),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,12),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,13),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,14),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,15),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,16),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,17),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,18),"")+"\";\""+Objects.toString(tbObat.getValueAt(i,19),"")+"\"\n"
                                );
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
            tampilRiwayat();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data proyek yang mau ditampilkan riwayatnya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                ChkAccor.setSelected(true);
                isMenu();
                tampilRiwayat();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    ChkAccor.setSelected(true);
                    isMenu();
                    tampilRiwayat();
                } catch (java.lang.NullPointerException e) {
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
    private widget.editorpane LoadRiwayat;
    private widget.PanelBiasa PanelAccor;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollRiwayat;
    private widget.TextBox TCari;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil(){
        try{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Valid.tabelKosong(tabMode);
            ps=koneksi.prepareStatement(
                "select pcra.no_pcra,pcra.no_proyek,ifnull(pcra.nama_proyek,'') as nama_proyek,pcra.mulai_proyek,ifnull(kelas.nama_kelas,'') as nama_kelas,ifnull(pcra.dibutuhkan_icra,'') as dibutuhkan_icra,"+
                "ifnull(icra.jumlah,0) as jml_icra,ifnull((select pcra_icra_pengkajian_risiko_infeksi.keputusan from pcra_icra_pengkajian_risiko_infeksi where pcra_icra_pengkajian_risiko_infeksi.no_pcra=pcra.no_pcra "+
                "order by pcra_icra_pengkajian_risiko_infeksi.tanggal_pengkajian desc,pcra_icra_pengkajian_risiko_infeksi.no_icra desc limit 1),'') as keputusan_icra,"+
                "ifnull(monkon.jumlah,0) as jml_monkon,ifnull(monkon.terakhir,'') as tgl_monkon,ifnull((select pcra_icra_monitoring_konstruksi.keputusan from pcra_icra_monitoring_konstruksi where pcra_icra_monitoring_konstruksi.no_pcra=pcra.no_pcra "+
                "order by pcra_icra_monitoring_konstruksi.tanggal_monitoring desc,pcra_icra_monitoring_konstruksi.no_monitoring desc limit 1),'') as keputusan_monkon,"+
                "ifnull(evakon.jumlah,0) as jml_evakon,ifnull(evakon.terakhir,'') as tgl_evakon,ifnull((select pcra_icra_evaluasi_konstruksi.keputusan from pcra_icra_evaluasi_konstruksi where pcra_icra_evaluasi_konstruksi.no_pcra=pcra.no_pcra "+
                "order by pcra_icra_evaluasi_konstruksi.tanggal_evaluasi desc,pcra_icra_evaluasi_konstruksi.no_evaluasi desc limit 1),'') as keputusan_evakon,"+
                "ifnull(moninf.jumlah,0) as jml_moninf,ifnull(moninf.terakhir,'') as tgl_moninf,ifnull((select pcra_icra_monitoring_infeksi.kesimpulan from pcra_icra_monitoring_infeksi inner join pcra_icra_pengkajian_risiko_infeksi "+
                "on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra where pcra_icra_pengkajian_risiko_infeksi.no_pcra=pcra.no_pcra order by pcra_icra_monitoring_infeksi.tanggal_monitoring desc,"+
                "pcra_icra_monitoring_infeksi.no_monitoring desc limit 1),'') as kesimpulan_moninf,ifnull(evaakhir.jumlah,0) as jml_evaakhir,ifnull(evaakhir.terakhir,'') as tgl_evaakhir,"+
                "ifnull((select pcra_icra_evaluasi_akhir.kesimpulan from pcra_icra_evaluasi_akhir inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra "+
                "where pcra_icra_pengkajian_risiko_infeksi.no_pcra=pcra.no_pcra order by pcra_icra_evaluasi_akhir.tanggal_evaluasi desc,pcra_icra_evaluasi_akhir.no_evaluasi desc limit 1),'') as kesimpulan_evaakhir "+
                "from pcra_icra_pengkajian_risiko_prakonstruksi as pcra left join pcra_icra_kelas_risiko_pencegahan as kelas on kelas.kode_kelas=pcra.kode_kelas_risiko "+
                "left join (select no_pcra,count(*) as jumlah from pcra_icra_pengkajian_risiko_infeksi group by no_pcra) as icra on icra.no_pcra=pcra.no_pcra "+
                "left join (select no_pcra,count(*) as jumlah,max(tanggal_monitoring) as terakhir from pcra_icra_monitoring_konstruksi group by no_pcra) as monkon on monkon.no_pcra=pcra.no_pcra "+
                "left join (select no_pcra,count(*) as jumlah,max(tanggal_evaluasi) as terakhir from pcra_icra_evaluasi_konstruksi group by no_pcra) as evakon on evakon.no_pcra=pcra.no_pcra "+
                "left join (select pcra_icra_pengkajian_risiko_infeksi.no_pcra,count(*) as jumlah,max(pcra_icra_monitoring_infeksi.tanggal_monitoring) as terakhir from pcra_icra_monitoring_infeksi "+
                "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_monitoring_infeksi.no_icra group by pcra_icra_pengkajian_risiko_infeksi.no_pcra) as moninf on moninf.no_pcra=pcra.no_pcra "+
                "left join (select pcra_icra_pengkajian_risiko_infeksi.no_pcra,count(*) as jumlah,max(pcra_icra_evaluasi_akhir.tanggal_evaluasi) as terakhir from pcra_icra_evaluasi_akhir "+
                "inner join pcra_icra_pengkajian_risiko_infeksi on pcra_icra_pengkajian_risiko_infeksi.no_icra=pcra_icra_evaluasi_akhir.no_icra group by pcra_icra_pengkajian_risiko_infeksi.no_pcra) as evaakhir on evaakhir.no_pcra=pcra.no_pcra "+
                "where pcra.tanggal_pengkajian between ? and ? and (pcra.no_pcra like ? or pcra.no_proyek like ? or pcra.nama_proyek like ?) order by pcra.tanggal_pengkajian,pcra.no_pcra"
            );
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                ps.setString(4,"%"+TCari.getText().trim()+"%");
                ps.setString(5,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_pcra"),rs.getString("no_proyek"),rs.getString("nama_proyek"),rs.getString("mulai_proyek"),rs.getString("nama_kelas"),rs.getString("dibutuhkan_icra"),
                        rs.getString("jml_icra"),rs.getString("keputusan_icra"),
                        rs.getString("jml_monkon"),rs.getString("tgl_monkon"),rs.getString("keputusan_monkon"),
                        rs.getString("jml_evakon"),rs.getString("tgl_evakon"),rs.getString("keputusan_evakon"),
                        rs.getString("jml_moninf"),rs.getString("tgl_moninf"),rs.getString("kesimpulan_moninf"),
                        rs.getString("jml_evaakhir"),rs.getString("tgl_evaakhir"),rs.getString("kesimpulan_evaakhir")
                    });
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
            LCount.setText(""+tabMode.getRowCount());
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(this.getWidth()-170,HEIGHT));
            ScrollRiwayat.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            ScrollRiwayat.setVisible(false);
            ChkAccor.setVisible(true);
        }
    }

    private void tampilRiwayat(){
        if(tbObat.getSelectedRow()!= -1){
            try{
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

                htmlContent = new StringBuilder();
                int urut=1;
                ps=koneksi.prepareStatement("select pcra.no_pcra,ifnull(pcra.no_proyek,'') as no_proyek,ifnull(pcra.nama_proyek,'') as nama_proyek,ifnull(pcra.lokasi_proyek,'') as lokasi_proyek,pcra.mulai_proyek,pcra.perkiraan_selesai,ifnull(pcra.deskripsi_pekerjaan,'') as deskripsi_pekerjaan,ifnull(pcra.penangung_jawab_proyek,'') as penangung_jawab_proyek,ifnull(pcra.pelaksana_proyek,'') as pelaksana_proyek,ifnull(akt.nama_aktivitas,'') as nama_aktivitas,ifnull(pcra.deskripsi_lokasi_proyek,'') as deskripsi_lokasi_proyek,ifnull(pcra.penyebab_risiko_lainnya,'') as penyebab_risiko_lainnya,ifnull(kelas.nama_kelas,'') as nama_kelas,ifnull(pcra.dibutuhkan_icra,'') as dibutuhkan_icra,ifnull(pcra.rekomendasi_selama_pengerjaan,'') as rekomendasi_selama_pengerjaan,ifnull(pcra.rekomendasi_setelah_pengerjaan,'') as rekomendasi_setelah_pengerjaan,ifnull(pcra.hal_yang_perlu_dimonitor,'') as hal_yang_perlu_dimonitor,ifnull(pcra.catatan_tim_ppi_k3_lainnya,'') as catatan_tim_ppi_k3_lainnya,ifnull((select pegawai.nama from pegawai where pegawai.nik=pcra.nik_timk3),'') as nama_timk3,ifnull((select pegawai.nama from pegawai where pegawai.nik=pcra.nik_pjproyek),'') as nama_pjproyek,ifnull((select pegawai.nama from pegawai where pegawai.nik=pcra.nik_manajer),'') as nama_manajer,ifnull((select pegawai.nama from pegawai where pegawai.nik=pcra.nik_direktur),'') as nama_direktur,ifnull(pcra.tanggal_pengkajian,'') as tanggal_pengkajian from pcra_icra_pengkajian_risiko_prakonstruksi as pcra left join pcra_icra_kelas_risiko_pencegahan as kelas on kelas.kode_kelas=pcra.kode_kelas_risiko left join pcra_icra_jenis_aktivitas_proyek as akt on akt.kode_aktivitas=pcra.kode_aktivitas where pcra.no_pcra=?");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>No.PCRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("no_pcra"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>No.Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("no_proyek"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Nama Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("nama_proyek"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Lokasi Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("lokasi_proyek"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Mulai Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("mulai_proyek"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Perkiraan Selesai</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("perkiraan_selesai"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Deskripsi Pekerjaan</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("deskripsi_pekerjaan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Penanggung Jawab Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("penangung_jawab_proyek"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Pelaksana Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("pelaksana_proyek"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Jenis Aktivitas Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("nama_aktivitas"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Deskripsi Lokasi Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("deskripsi_lokasi_proyek"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
ps2=koneksi.prepareStatement("select ifnull(m.nama_area,'') as nm from pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area as d left join pcra_icra_lokasi_kelompok_risiko_area as m on m.kode_area=d.kode_area where d.no_pcra=? order by d.kode_area");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Kelompok Area Risiko Yang Terdampak</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs2.getString("nm"),"")).append("<br>");
        urut++;
        }while(rs2.next());
htmlContent.append("</td></tr>");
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
ps2=koneksi.prepareStatement("select ifnull(m.nama_risiko,'') as nm from pcra_icra_pengkajian_risiko_prakonstruksi_infeksi as d left join pcra_icra_identifkasi_risiko_infeksi as m on m.kode_risiko=d.kode_risiko where d.no_pcra=? order by d.kode_risiko");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Risiko Infeksi</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs2.getString("nm"),"")).append("<br>");
        urut++;
        }while(rs2.next());
htmlContent.append("</td></tr>");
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
ps2=koneksi.prepareStatement("select ifnull(m.nama_risiko,'') as nm from pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran as d left join pcra_icra_identifkasi_risiko_kebakaran as m on m.kode_risiko=d.kode_risiko where d.no_pcra=? order by d.kode_risiko");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Risiko Kebakaran</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs2.getString("nm"),"")).append("<br>");
        urut++;
        }while(rs2.next());
htmlContent.append("</td></tr>");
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
ps2=koneksi.prepareStatement("select ifnull(m.nama_risiko,'') as nm from pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan as d left join pcra_icra_identifkasi_risiko_keselamatan as m on m.kode_risiko=d.kode_risiko where d.no_pcra=? order by d.kode_risiko");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Risiko Keselamatan</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs2.getString("nm"),"")).append("<br>");
        urut++;
        }while(rs2.next());
htmlContent.append("</td></tr>");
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
ps2=koneksi.prepareStatement("select ifnull(m.nama_risiko,'') as nm from pcra_icra_pengkajian_risiko_prakonstruksi_utilitas as d left join pcra_icra_identifkasi_risiko_utilitas as m on m.kode_risiko=d.kode_risiko where d.no_pcra=? order by d.kode_risiko");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Risiko Utilitas</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs2.getString("nm"),"")).append("<br>");
        urut++;
        }while(rs2.next());
htmlContent.append("</td></tr>");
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
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Penyebab Risiko Lainnya</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("penyebab_risiko_lainnya"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Kelas Risiko</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("nama_kelas"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Perlu ICRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("dibutuhkan_icra"),"")).append("</td></tr>");
ps2=koneksi.prepareStatement("select ifnull(m.nama_pengendalian,'') as nm from pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian as d left join pcra_icra_tindakan_pengendalian as m on m.kode_pengendalian=d.kode_pengendalian where d.no_pcra=? order by d.kode_pengendalian");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Tindakan Pengendalian</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs2.getString("nm"),"")).append("<br>");
        urut++;
        }while(rs2.next());
htmlContent.append("</td></tr>");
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
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Rekomendasi Selama Pengerjaan</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("rekomendasi_selama_pengerjaan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Rekomendasi Setelah Pengerjaan</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("rekomendasi_setelah_pengerjaan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Hal Yang Perlu Dimonitor</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("hal_yang_perlu_dimonitor"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
ps2=koneksi.prepareStatement("select ifnull(m.nama_persyaratan,'') as nm from pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan as d left join pcra_icra_persyaratan_harus_dipenuhi as m on m.kode_persyaratan=d.kode_persyaratan where d.no_pcra=? order by d.kode_persyaratan");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Persyaratan Yang Harus Dipenuhi</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs2.getString("nm"),"")).append("<br>");
        urut++;
        }while(rs2.next());
htmlContent.append("</td></tr>");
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
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Catatan Tim PPI/K3 Lainnya</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("catatan_tim_ppi_k3_lainnya"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Tim K3</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("nama_timk3"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>P.J. Proyek</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("nama_pjproyek"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Manajer</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("nama_manajer"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Direktur</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("nama_direktur"),"")).append("</td></tr>");
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Tanggal Pengkajian</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>").append(Objects.toString(rs.getString("tanggal_pengkajian"),"")).append("</td></tr>");
ps2=koneksi.prepareStatement("select m.no_monitoring,m.tanggal_monitoring,m.tahap_pekerjaan,ifnull(m.keterangan_tahap,'') as keterangan_tahap,m.kesimpulan,m.keputusan,ifnull(m.alasan,'') as alasan,ifnull((select pegawai.nama from pegawai where pegawai.nik=m.nik_petugas),'') as nama_petugas,m.pengawas_kontraktor from pcra_icra_monitoring_konstruksi as m where m.no_pcra=? order by m.tanggal_monitoring,m.no_monitoring");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Monitoring PCRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
        do{
htmlContent.append("<tr><td valign='top'>No.Monitoring : ").append(Objects.toString(rs2.getString("no_monitoring"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs2.getString("tanggal_monitoring"),"")).append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
htmlContent.append("<tr><td width='33%' valign='top'>Tahap Pekerjaan : ").append(Objects.toString(rs2.getString("tahap_pekerjaan"),"")).append("</td><td width='33%' valign='top'>Keterangan Tahap : ").append(Objects.toString(rs2.getString("keterangan_tahap"),"")).append("</td><td width='33%'></td></tr>");
ps3=koneksi.prepareStatement("select ifnull(i.nama_item,'') as nama_item,d.hasil,ifnull(d.keterangan,'') as keterangan,ifnull(d.tindakan_koreksi,'') as tindakan_koreksi,ifnull(d.pic,'') as pic from pcra_icra_monitoring_konstruksi_item as d left join pcra_icra_item_monitoring_konstruksi as i on i.kode_item=d.kode_item where d.no_monitoring=? order by d.kode_item");
try {
    ps3.setString(1,rs2.getString("no_monitoring"));
    rs3=ps3.executeQuery();
    if(rs3.next()){
htmlContent.append("<tr><td colspan='3' valign='top'><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'><tr><td width='36%' bgcolor='#FFFAFA' align='center'>Item Monitoring</td><td width='10%' bgcolor='#FFFAFA' align='center'>Hasil</td><td width='20%' bgcolor='#FFFAFA' align='center'>Keterangan</td><td width='20%' bgcolor='#FFFAFA' align='center'>Tindakan Koreksi</td><td width='14%' bgcolor='#FFFAFA' align='center'>PIC</td></tr>");
        do{
htmlContent.append("<tr><td valign='top'>").append(Objects.toString(rs3.getString("nama_item"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("hasil"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("keterangan"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("tindakan_koreksi"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("pic"),"")).append("</td></tr>");
        }while(rs3.next());
htmlContent.append("</table></td></tr>");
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
htmlContent.append("<tr><td width='33%' valign='top'>Kesimpulan : ").append(Objects.toString(rs2.getString("kesimpulan"),"")).append("</td><td width='33%' valign='top'>Keputusan : ").append(Objects.toString(rs2.getString("keputusan"),"")).append("</td><td width='33%' valign='top'>Keterangan/Instruksi/Alasan : ").append(Objects.toString(rs2.getString("alasan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Tim K3 : ").append(Objects.toString(rs2.getString("nama_petugas"),"")).append("</td><td width='33%' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs2.getString("pengawas_kontraktor"),"")).append("</td><td width='33%'></td></tr>");
htmlContent.append("</table></td></tr>");
        }while(rs2.next());
htmlContent.append("</table></td></tr>");
    }else{
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Monitoring PCRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>Belum ada data</td></tr>");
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
ps2=koneksi.prepareStatement("select e.no_evaluasi,e.tanggal_evaluasi,e.keputusan,e.catatan,ifnull((select pegawai.nama from pegawai where pegawai.nik=e.nik_petugas),'') as nama_petugas,ifnull((select pegawai.nama from pegawai where pegawai.nik=e.nik_k3rs),'') as nama_k3rs,ifnull((select pegawai.nama from pegawai where pegawai.nik=e.nik_ppi),'') as nama_ppi,e.pengawas_kontraktor from pcra_icra_evaluasi_konstruksi as e where e.no_pcra=? order by e.tanggal_evaluasi,e.no_evaluasi");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Evaluasi PCRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
        do{
htmlContent.append("<tr><td valign='top'>No.Evaluasi : ").append(Objects.toString(rs2.getString("no_evaluasi"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs2.getString("tanggal_evaluasi"),"")).append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
ps3=koneksi.prepareStatement("select ifnull(i.nama_item,'') as nama_item,d.hasil,ifnull(d.keterangan,'') as keterangan,ifnull(d.tindakan_koreksi,'') as tindakan_koreksi,ifnull(d.pic,'') as pic from pcra_icra_evaluasi_konstruksi_item as d left join pcra_icra_item_evaluasi_konstruksi as i on i.kode_item=d.kode_item where d.no_evaluasi=? order by d.kode_item");
try {
    ps3.setString(1,rs2.getString("no_evaluasi"));
    rs3=ps3.executeQuery();
    if(rs3.next()){
htmlContent.append("<tr><td colspan='3' valign='top'><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'><tr><td width='36%' bgcolor='#FFFAFA' align='center'>Item Evaluasi</td><td width='10%' bgcolor='#FFFAFA' align='center'>Hasil</td><td width='20%' bgcolor='#FFFAFA' align='center'>Keterangan</td><td width='20%' bgcolor='#FFFAFA' align='center'>Tindakan Koreksi</td><td width='14%' bgcolor='#FFFAFA' align='center'>PIC</td></tr>");
        do{
htmlContent.append("<tr><td valign='top'>").append(Objects.toString(rs3.getString("nama_item"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("hasil"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("keterangan"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("tindakan_koreksi"),"")).append("</td><td valign='top'>").append(Objects.toString(rs3.getString("pic"),"")).append("</td></tr>");
        }while(rs3.next());
htmlContent.append("</table></td></tr>");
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
htmlContent.append("<tr><td width='33%' valign='top'>Keputusan Area : ").append(Objects.toString(rs2.getString("keputusan"),"")).append("</td><td width='33%' valign='top'>Catatan/Tindak Lanjut : ").append(Objects.toString(rs2.getString("catatan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>IPSRS : ").append(Objects.toString(rs2.getString("nama_petugas"),"")).append("</td><td width='33%' valign='top'>K3RS : ").append(Objects.toString(rs2.getString("nama_k3rs"),"")).append("</td><td width='33%' valign='top'>Tim PPI : ").append(Objects.toString(rs2.getString("nama_ppi"),"")).append("</td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs2.getString("pengawas_kontraktor"),"")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
htmlContent.append("</table></td></tr>");
        }while(rs2.next());
htmlContent.append("</table></td></tr>");
    }else{
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Evaluasi PCRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>Belum ada data</td></tr>");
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
ps2=koneksi.prepareStatement("select i.no_icra,i.tanggal_pengkajian,ifnull(i.lokasi_sekitar,'') as lokasi_sekitar,ifnull(i.rute_pekerja,'') as rute_pekerja,i.jam_mulai,i.jam_selesai,ifnull(i.waktu_kerja,'') as waktu_kerja,ifnull(i.area_tetap_beroperasi,'') as area_tetap_beroperasi,ifnull(i.keterangan_operasi,'') as keterangan_operasi,ifnull(kelas.nama_kelas,'') as nama_kelas,ifnull(akt.nama_aktivitas,'') as nama_aktivitas,ifnull(kw.nama_kewaspadaan,'') as nama_kewaspadaan,ifnull(kw.perlu_izin,'') as perlu_izin,ifnull(i.alasan_kelas,'') as alasan_kelas,ifnull(i.keputusan,'') as keputusan,ifnull(i.persyaratan,'') as persyaratan,ifnull((select pegawai.nama from pegawai where pegawai.nik=i.nik_pemohon),'') as nama_pemohon,ifnull((select pegawai.nama from pegawai where pegawai.nik=i.nik_ipsrs),'') as nama_ipsrs,ifnull((select pegawai.nama from pegawai where pegawai.nik=i.nik_k3rs),'') as nama_k3rs,ifnull((select pegawai.nama from pegawai where pegawai.nik=i.nik_ppi),'') as nama_ppi,ifnull((select pegawai.nama from pegawai where pegawai.nik=i.nik_manajemen),'') as nama_manajemen from pcra_icra_pengkajian_risiko_infeksi as i left join pcra_icra_kelas_risiko_pencegahan as kelas on kelas.kode_kelas=i.kode_kelas_risiko left join pcra_icra_jenis_aktivitas_proyek as akt on akt.kode_aktivitas=i.kode_aktivitas left join pcra_icra_kelas_kewaspadaan as kw on kw.kode_kewaspadaan=i.kode_kewaspadaan where i.no_pcra=? order by i.tanggal_pengkajian,i.no_icra");
try {
    ps2.setString(1,rs.getString("no_pcra"));
    rs2=ps2.executeQuery();
    if(rs2.next()){
        do{
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Pengkajian ICRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
htmlContent.append("<tr><td valign='top'>No.ICRA : ").append(Objects.toString(rs2.getString("no_icra"),"")).append("<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>");
htmlContent.append("<tr><td width='33%' valign='top'>Tanggal Pengkajian : ").append(Objects.toString(rs2.getString("tanggal_pengkajian"),"")).append("</td><td width='33%' valign='top'>Ruang/Area Sekitar Lokasi : ").append(Objects.toString(rs2.getString("lokasi_sekitar"),"")).append("</td><td width='33%' valign='top'>Rute Dilalui : ").append(Objects.toString(rs2.getString("rute_pekerja"),"")).append("</td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Jam Dimulai : ").append(Objects.toString(rs2.getString("jam_mulai"),"")).append("</td><td width='33%' valign='top'>Sampai Jam : ").append(Objects.toString(rs2.getString("jam_selesai"),"")).append("</td><td width='33%' valign='top'>Waktu : ").append(Objects.toString(rs2.getString("waktu_kerja"),"")).append("</td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Area Tetap Beroperasi : ").append(Objects.toString(rs2.getString("area_tetap_beroperasi"),"")).append("</td><td width='33%' valign='top'>Keterangan : ").append(Objects.toString(rs2.getString("keterangan_operasi"),"")).append("</td><td width='33%'></td></tr>");
ps3=koneksi.prepareStatement("select ifnull(m.nama_area,'') as nama_area,ifnull(d.keterangan,'') as keterangan from pcra_icra_pengkajian_risiko_infeksi_area as d left join pcra_icra_lokasi_kelompok_risiko_area as m on m.kode_area=d.kode_area where d.no_icra=? order by d.kode_area");
try {
    ps3.setString(1,rs2.getString("no_icra"));
    rs3=ps3.executeQuery();
    if(rs3.next()){
htmlContent.append("<tr><td colspan='3' valign='top'>Kelompok Pasien/Area Berisiko Yang Terdampak :<br>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_area"),"")).append((rs3.getString("keterangan")==null||rs3.getString("keterangan").equals("")?"":" ("+rs3.getString("keterangan")+")")).append("<br>");
        urut++;
        }while(rs3.next());
htmlContent.append("</td></tr>");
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
htmlContent.append("<tr><td width='33%' valign='top'>Jenis Aktivitas/Klasifikasi : ").append(Objects.toString(rs2.getString("nama_aktivitas"),"")).append("</td><td width='33%' valign='top'>Kelas Risiko : ").append(Objects.toString(rs2.getString("nama_kelas"),"")).append("</td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Kelas Kewaspadaan : ").append(Objects.toString(rs2.getString("nama_kewaspadaan"),"")).append("</td><td width='33%' valign='top'>Perlu Izin : ").append(Objects.toString(rs2.getString("perlu_izin"),"")).append("</td><td width='33%' valign='top'>Alasan Penetapan : ").append(Objects.toString(rs2.getString("alasan_kelas"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td></tr>");
ps3=koneksi.prepareStatement("select ifnull(m.nama_pengendalian,'') as nama_pengendalian,ifnull(d.rencana,'') as rencana,ifnull(d.pic,'') as pic from pcra_icra_pengkajian_risiko_infeksi_pengendalian as d left join pcra_icra_tindakan_pengendalian as m on m.kode_pengendalian=d.kode_pengendalian where d.no_icra=? order by d.kode_pengendalian");
try {
    ps3.setString(1,rs2.getString("no_icra"));
    rs3=ps3.executeQuery();
    if(rs3.next()){
htmlContent.append("<tr><td colspan='3' valign='top'>Rencana Pengendalian :<br>");
        urut=1;
        do{
        htmlContent.append(urut).append(". ").append(Objects.toString(rs3.getString("nama_pengendalian"),"")).append((rs3.getString("rencana")==null||rs3.getString("rencana").equals("")?"":" - Rencana : "+rs3.getString("rencana"))).append((rs3.getString("pic")==null||rs3.getString("pic").equals("")?"":" - PIC : "+rs3.getString("pic"))).append("<br>");
        urut++;
        }while(rs3.next());
htmlContent.append("</td></tr>");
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
htmlContent.append("<tr><td width='33%' valign='top'>Keputusan Pra-pekerjaan : ").append(Objects.toString(rs2.getString("keputusan"),"")).append("</td><td width='33%' valign='top'>Persyaratan Harus Dipenuhi : ").append(Objects.toString(rs2.getString("persyaratan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Pemohon/Unit : ").append(Objects.toString(rs2.getString("nama_pemohon"),"")).append("</td><td width='33%' valign='top'>IPSRS : ").append(Objects.toString(rs2.getString("nama_ipsrs"),"")).append("</td><td width='33%' valign='top'>K3RS : ").append(Objects.toString(rs2.getString("nama_k3rs"),"")).append("</td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Tim PPI : ").append(Objects.toString(rs2.getString("nama_ppi"),"")).append("</td><td width='33%' valign='top'>Manajemen : ").append(Objects.toString(rs2.getString("nama_manajemen"),"")).append("</td><td width='33%'></td></tr>");
ps3=koneksi.prepareStatement("select m.no_monitoring,m.tanggal_monitoring,ifnull(m.lokasi_pengukuran,'') as lokasi_pengukuran,ifnull(m.partikel,'') as partikel,ifnull(m.tekanan_diferensial,'') as tekanan_diferensial,ifnull(m.suhu,'') as suhu,ifnull(m.kelembapan,'') as kelembapan,ifnull(m.temuan,'') as temuan,ifnull(m.tindak_lanjut,'') as tindak_lanjut,m.kesimpulan,ifnull(m.pengawas_pelaksana,'') as pengawas_pelaksana,ifnull((select pegawai.nama from pegawai where pegawai.nik=m.nik_ppi),'') as nama_ppi from pcra_icra_monitoring_infeksi as m where m.no_icra=? order by m.tanggal_monitoring,m.no_monitoring");
try {
    ps3.setString(1,rs2.getString("no_icra"));
    rs3=ps3.executeQuery();
    if(rs3.next()){
htmlContent.append("<tr><td colspan='3' valign='top'>Monitoring ICRA :</td></tr>");
        do{
htmlContent.append("<tr><td colspan='3' valign='top' bgcolor='#FFFAFA'>No.Monitoring : ").append(Objects.toString(rs3.getString("no_monitoring"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs3.getString("tanggal_monitoring"),"")).append("</td></tr>");
ps4=koneksi.prepareStatement("select ifnull(i.nama_item,'') as nama_item,d.hasil,ifnull(d.keterangan,'') as keterangan from pcra_icra_monitoring_infeksi_item as d left join pcra_icra_item_monitoring_infeksi as i on i.kode_item=d.kode_item where d.no_monitoring=? order by d.kode_item");
try {
    ps4.setString(1,rs3.getString("no_monitoring"));
    rs4=ps4.executeQuery();
    if(rs4.next()){
htmlContent.append("<tr><td colspan='3' valign='top'><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'><tr><td width='50%' bgcolor='#FFFAFA' align='center'>Item Monitoring</td><td width='15%' bgcolor='#FFFAFA' align='center'>Hasil</td><td width='35%' bgcolor='#FFFAFA' align='center'>Keterangan</td></tr>");
        do{
htmlContent.append("<tr><td valign='top'>").append(Objects.toString(rs4.getString("nama_item"),"")).append("</td><td valign='top'>").append(Objects.toString(rs4.getString("hasil"),"")).append("</td><td valign='top'>").append(Objects.toString(rs4.getString("keterangan"),"")).append("</td></tr>");
        }while(rs4.next());
htmlContent.append("</table></td></tr>");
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
htmlContent.append("<tr><td width='33%' valign='top'>Lokasi Ukur : ").append(Objects.toString(rs3.getString("lokasi_pengukuran"),"")).append("</td><td width='33%' valign='top'>Partikel PM2.5 : ").append(Objects.toString(rs3.getString("partikel"),"")).append(" ug/m3</td><td width='33%' valign='top'>T.Diferensial : ").append(Objects.toString(rs3.getString("tekanan_diferensial"),"")).append(" Pa</td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Suhu : ").append(Objects.toString(rs3.getString("suhu"),"")).append(" C</td><td width='33%' valign='top'>Kelembapan : ").append(Objects.toString(rs3.getString("kelembapan"),"")).append(" %</td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Temuan : ").append(Objects.toString(rs3.getString("temuan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Tindak Lanjut : ").append(Objects.toString(rs3.getString("tindak_lanjut"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Kesimpulan : ").append(Objects.toString(rs3.getString("kesimpulan"),"")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Tim PPI : ").append(Objects.toString(rs3.getString("nama_ppi"),"")).append("</td><td width='33%' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs3.getString("pengawas_pelaksana"),"")).append("</td><td width='33%'></td></tr>");
        }while(rs3.next());
    }else{
htmlContent.append("<tr><td colspan='3' valign='top'>Monitoring ICRA : Belum ada data</td></tr>");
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
ps3=koneksi.prepareStatement("select e.no_evaluasi,e.tanggal_evaluasi,ifnull(e.jenis_sampel,'') as jenis_sampel,ifnull(e.hasil_sampel,'') as hasil_sampel,ifnull(e.temuan,'') as temuan,ifnull(e.rekomendasi,'') as rekomendasi,e.kesimpulan,ifnull(e.pengawas_pelaksana,'') as pengawas_pelaksana,ifnull((select pegawai.nama from pegawai where pegawai.nik=e.nik_ppi),'') as nama_ppi,ifnull((select pegawai.nama from pegawai where pegawai.nik=e.nik_ipsrs),'') as nama_ipsrs,ifnull((select pegawai.nama from pegawai where pegawai.nik=e.nik_k3rs),'') as nama_k3rs from pcra_icra_evaluasi_akhir as e where e.no_icra=? order by e.tanggal_evaluasi,e.no_evaluasi");
try {
    ps3.setString(1,rs2.getString("no_icra"));
    rs3=ps3.executeQuery();
    if(rs3.next()){
htmlContent.append("<tr><td colspan='3' valign='top'>Evaluasi ICRA :</td></tr>");
        do{
htmlContent.append("<tr><td colspan='3' valign='top' bgcolor='#FFFAFA'>No.Evaluasi : ").append(Objects.toString(rs3.getString("no_evaluasi"),"")).append("&nbsp;&nbsp;&nbsp;&nbsp;Tanggal : ").append(Objects.toString(rs3.getString("tanggal_evaluasi"),"")).append("</td></tr>");
ps4=koneksi.prepareStatement("select ifnull(i.nama_item,'') as nama_item,d.hasil,ifnull(d.keterangan,'') as keterangan from pcra_icra_evaluasi_akhir_item as d left join pcra_icra_item_evaluasi as i on i.kode_item=d.kode_item where d.no_evaluasi=? order by d.kode_item");
try {
    ps4.setString(1,rs3.getString("no_evaluasi"));
    rs4=ps4.executeQuery();
    if(rs4.next()){
htmlContent.append("<tr><td colspan='3' valign='top'><table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'><tr><td width='50%' bgcolor='#FFFAFA' align='center'>Item Evaluasi</td><td width='15%' bgcolor='#FFFAFA' align='center'>Hasil</td><td width='35%' bgcolor='#FFFAFA' align='center'>Keterangan</td></tr>");
        do{
htmlContent.append("<tr><td valign='top'>").append(Objects.toString(rs4.getString("nama_item"),"")).append("</td><td valign='top'>").append(Objects.toString(rs4.getString("hasil"),"")).append("</td><td valign='top'>").append(Objects.toString(rs4.getString("keterangan"),"")).append("</td></tr>");
        }while(rs4.next());
htmlContent.append("</table></td></tr>");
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
htmlContent.append("<tr><td width='33%' valign='top'>Jenis Sampel : ").append(Objects.toString(rs3.getString("jenis_sampel"),"")).append("</td><td width='33%' valign='top'>Hasil : ").append(Objects.toString(rs3.getString("hasil_sampel"),"")).append("</td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Temuan : ").append(Objects.toString(rs3.getString("temuan"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Rekomendasi : ").append(Objects.toString(rs3.getString("rekomendasi"),"").replaceAll("(\r\n|\r|\n|\n\r)","<br>")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Kesimpulan : ").append(Objects.toString(rs3.getString("kesimpulan"),"")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Tim PPI : ").append(Objects.toString(rs3.getString("nama_ppi"),"")).append("</td><td width='33%' valign='top'>K3RS : ").append(Objects.toString(rs3.getString("nama_k3rs"),"")).append("</td><td width='33%' valign='top'>IPSRS : ").append(Objects.toString(rs3.getString("nama_ipsrs"),"")).append("</td></tr>");
htmlContent.append("<tr><td width='33%' valign='top'>Pengawas (Pelaksana/Kontraktor) : ").append(Objects.toString(rs3.getString("pengawas_pelaksana"),"")).append("</td><td width='33%'></td><td width='33%'></td></tr>");
        }while(rs3.next());
    }else{
htmlContent.append("<tr><td colspan='3' valign='top'>Evaluasi ICRA : Belum ada data</td></tr>");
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
htmlContent.append("</table></td></tr>");
htmlContent.append("</table></td></tr>");
        }while(rs2.next());
    }else{
htmlContent.append("<tr class='isi'><td valign='top' width='20%'>Pengkajian ICRA</td><td valign='top' width='1%' align='center'>:</td><td valign='top' width='79%'>Belum ada data</td></tr>");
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
                        htmlContent.append("<tr class='isi'><td colspan='3' align='right'>&nbsp;</td></tr>");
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

                LoadRiwayat.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>"
                );
                htmlContent=null;
                LoadRiwayat.setCaretPosition(0);
                this.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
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
