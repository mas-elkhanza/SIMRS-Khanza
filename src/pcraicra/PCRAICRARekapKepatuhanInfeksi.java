package pcraicra;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;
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
public final class PCRAICRARekapKepatuhanInfeksi extends javax.swing.JDialog {
    private final DefaultTableModel tabModeKepatuhan,tabModeRincianItem;
    private Connection koneksi=koneksiDB.condb();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,triwulan=0,rinciansesuai=0,rinciantidaksesuai=0;
    private String namaperiode="",periodeawal="",periodeakhir="";
    private YearMonth bulanawal;
    private final DateTimeFormatter formatbulan=DateTimeFormatter.ofPattern("MMMM yyyy",Locale.forLanguageTag("id"));
    private StringBuilder htmlContent,iyembuilder;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private final ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private FileReader myObj;
    private FileWriter fileWriter;
    private File file;
    private JsonNode datamonitoring,dataitemmonitoring,dataproyek,datapengkajianinfeksi,dataitem;
    private int indeksmonitoring=0,indeksinduk=-1,indeksitem=-1,periode=0,jumlahurutan=0,awal=0,akhir=0,tengah=0,banding=0;
    private int[] jumlahproyek,jumlahmonitoring,jumlahpatuh,jumlahperluperbaikan,jumlahdihentikan,jumlahitemsesuai,jumlahitemtidaksesuai,periodemonitoring;
    private boolean[] cocokinduk;
    private boolean[][] sudahdihitungperiode;
    private String cari="";
    private Integer[] urutan;

    /** Creates new form PCRAICRARekapKepatuhanInfeksi
     * @param parent
     * @param modal */
    public PCRAICRARekapKepatuhanInfeksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);

        tabModeKepatuhan=new DefaultTableModel(null,new Object[]{
                "Periode","ICRA Dimonitor","Jml.Monitoring","Patuh","Perlu Perbaikan","Pekerjaan Dihentikan","% Patuh","Item Dinilai","Item Sesuai","Item Tidak Sesuai","% Kepatuhan Item"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRekap.setModel(tabModeKepatuhan);
        tbRekap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRekap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 11; i++) {
            TableColumn column = tbRekap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(130);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(105);
            }else if(i==3){
                column.setPreferredWidth(55);
            }else if(i==4){
                column.setPreferredWidth(111);
            }else if(i==5){
                column.setPreferredWidth(144);
            }else if(i==6){
                column.setPreferredWidth(59);
            }else if(i==7){
                column.setPreferredWidth(92);
            }else if(i==8){
                column.setPreferredWidth(85);
            }else if(i==9){
                column.setPreferredWidth(124);
            }else if(i==10){
                column.setPreferredWidth(118);
            }
        }
        tbRekap.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeRincianItem=new DefaultTableModel(null,new Object[]{
                "Kode","Nama Item Monitoring","Dinilai","Sesuai","Tidak Sesuai","% Kepatuhan"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRincian.setModel(tabModeRincianItem);
        tbRincian.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRincian.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbRincian.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(60);
            }else if(i==1){
                column.setPreferredWidth(380);
            }else if(i==2){
                column.setPreferredWidth(60);
            }else if(i==3){
                column.setPreferredWidth(60);
            }else if(i==4){
                column.setPreferredWidth(80);
            }else if(i==5){
                column.setPreferredWidth(80);
            }
        }
        tbRincian.setDefaultRenderer(Object.class, new WarnaTable());

        Valid.LoadTahun(ThnCari);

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
        tbRekap = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        Scroll2 = new widget.ScrollPane();
        tbRincian = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        ThnCari = new widget.ComboBox();
        jLabel8 = new widget.Label();
        CmbPeriode = new widget.ComboBox();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Kepatuhan Monitoring ICRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(44, 44));

        tbRekap.setName("tbRekap"); // NOI18N
        tbRekap.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbRekapMouseClicked(evt);
            }
        });
        tbRekap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbRekapKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbRekap);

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

        Scroll2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)), "Rincian Item Monitoring :", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        Scroll2.setName("Scroll2"); // NOI18N

        tbRincian.setName("tbRincian"); // NOI18N
        Scroll2.setViewportView(tbRincian);

        PanelAccor.add(Scroll2, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(45, 23));
        panelGlass5.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(80, 23));
        ThnCari.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                ThnCariItemStateChanged(evt);
            }
        });
        panelGlass5.add(ThnCari);

        jLabel8.setText("Periode :");
        jLabel8.setName("jLabel8"); // NOI18N
        jLabel8.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(jLabel8);

        CmbPeriode.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Bulanan", "Triwulan" }));
        CmbPeriode.setName("CmbPeriode"); // NOI18N
        CmbPeriode.setPreferredSize(new java.awt.Dimension(90, 23));
        CmbPeriode.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbPeriodeKeyPressed(evt);
            }
        });
        panelGlass5.add(CmbPeriode);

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
            if(tabModeKepatuhan.getRowCount()==0){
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
                                            append("<td valign='top' colspan='11' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>REKAP KEPATUHAN MONITORING ICRA<br>PERIODE MONITORING TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Periode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>ICRA Dimonitor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Jml.Monitoring</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Patuh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Perlu Perbaikan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='104px'><b>Pekerjaan Dihentikan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>% Patuh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Item Dinilai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Item Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Item Tidak Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='83px'><b>% Kepatuhan Item</b></td>").
                                        append("</tr>");
                            for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='836px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;
                            f = new File("RekapKepatuhanMonitoringICRA.html");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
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
                                                append("<font size='2' face='Tahoma'>REKAP KEPATUHAN MONITORING ICRA<br>PERIODE MONITORING TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Periode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>ICRA Dimonitor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Jml.Monitoring</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Patuh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Perlu Perbaikan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='104px'><b>Pekerjaan Dihentikan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>% Patuh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Item Dinilai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Item Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Item Tidak Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='83px'><b>% Kepatuhan Item</b></td>").
                                        append("</tr>");
                            for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='836px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;
                            f = new File("RekapKepatuhanMonitoringICRA.wps");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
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
                                                append("<font size='2' face='Tahoma'>REKAP KEPATUHAN MONITORING ICRA<br>PERIODE MONITORING TAHUN ").append(ThnCari.getSelectedItem()).append(" (").append(CmbPeriode.getSelectedItem().toString().toUpperCase()).append(")<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='120px'><b>Periode</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>ICRA Dimonitor</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='72px'><b>Jml.Monitoring</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>Patuh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='78px'><b>Perlu Perbaikan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='104px'><b>Pekerjaan Dihentikan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='50px'><b>% Patuh</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='62px'><b>Item Dinilai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='57px'><b>Item Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='88px'><b>Item Tidak Sesuai</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='83px'><b>% Kepatuhan Item</b></td>").
                                        append("</tr>");
                            for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                htmlContent.append("<tr class='isi'>").
                                                append("<td valign='top'>").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("</td>").
                                                append("<td valign='top' align='right'>").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("</td>").
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='836px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;
                            f = new File("RekapKepatuhanMonitoringICRA.xls");
                            bw = new BufferedWriter(new FileWriter(f));
                            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"));
                            bw.close();
                            LoadHTML.setText("");
                            Valid.panggilUrl2(f.toString());
                            break;
                        case "Laporan 4 (CSV)":
                            htmlContent = new StringBuilder();
                            htmlContent.append("\"Periode\";\"ICRA Dimonitor\";\"Jml.Monitoring\";\"Patuh\";\"Perlu Perbaikan\";\"Pekerjaan Dihentikan\";\"% Patuh\";\"Item Dinilai\";\"Item Sesuai\";\"Item Tidak Sesuai\";\"% Kepatuhan Item\"\n");
                            for (i = 0; i < tabModeKepatuhan.getRowCount(); i++) {
                                htmlContent.append("\"").append(Objects.toString(tbRekap.getValueAt(i,0),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,1),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,2),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,3),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,4),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,5),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,6),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,7),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,8),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,9),"")).append("\";\"").append(Objects.toString(tbRekap.getValueAt(i,10),"")).append("\"\n");
                            }
                            f = new File("RekapKepatuhanMonitoringICRA.csv");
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
        }else{Valid.pindah(evt,BtnPrint,ThnCari);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        if((new File("./cache/pcraicrarekapinfeksimonitoring"+ThnCari.getSelectedItem()+".iyem").exists()==false)||(Valid.minutesOld("./cache/pcraicrarekapinfeksimonitoring"+ThnCari.getSelectedItem()+".iyem")>60)){
            JOptionPane.showMessageDialog(null,"Silahkan tampilkan semua data dengan klik tombol cermin terlebih dahulu..!!");
            BtnAll.requestFocus();
        }else{
            runBackground(() ->tampil());
        }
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
            CmbPeriode.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        runBackground(() ->{
            unduhData();
            tampil();
        });
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void CmbPeriodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbPeriodeKeyPressed
        Valid.pindah(evt,ThnCari,TCari);
    }//GEN-LAST:event_CmbPeriodeKeyPressed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbRekap.getSelectedRow()!= -1){
            isMenu();
            tampilRincian();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data periode yang mau ditampilkan rincian itemnya...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void tbRekapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbRekapMouseClicked
        if(tabModeKepatuhan.getRowCount()!=0){
            try {
                isMenu();
                if(tbRekap.getSelectedRow()!= -1){
                    tampilRincian();
                }
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbRekapMouseClicked

    private void tbRekapKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbRekapKeyPressed
        if(tabModeKepatuhan.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                if(tbRekap.getSelectedRow()!= -1){
                    tampilRincian();
                }
            }
        }
    }//GEN-LAST:event_tbRekapKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        BtnCariActionPerformed(null);
                    }
                }
            });
        }
    }//GEN-LAST:event_formWindowOpened

    private void ThnCariItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_ThnCariItemStateChanged
        if((evt.getStateChange()==java.awt.event.ItemEvent.SELECTED)&&(this.isActive()==true)){
            if(new File("./cache/pcraicrarekapinfeksimonitoring"+ThnCari.getSelectedItem()+".iyem").exists()&&(Valid.minutesOld("./cache/pcraicrarekapinfeksimonitoring"+ThnCari.getSelectedItem()+".iyem")<=60)){
                runBackground(() ->tampil());
            }else{
                runBackground(() ->{
                    unduhData();
                    tampil();
                });
            }
        }
    }//GEN-LAST:event_ThnCariItemStateChanged

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            PCRAICRARekapKepatuhanInfeksi dialog = new PCRAICRARekapKepatuhanInfeksi(new javax.swing.JFrame(), true);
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
    private widget.ComboBox CmbPeriode;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.PanelBiasa PanelAccor;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.TextBox TCari;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbRekap;
    private widget.Table tbRincian;
    // End of variables declaration//GEN-END:variables

    private void unduhData(){
        try{
            file=new File("./cache/pcraicrarekapinfeksimonitoring"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pcra_icra_monitoring_infeksi.no_monitoring,pcra_icra_monitoring_infeksi.no_icra,pcra_icra_monitoring_infeksi.tanggal_monitoring,pcra_icra_monitoring_infeksi.kesimpulan from pcra_icra_monitoring_infeksi where pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ? order by binary pcra_icra_monitoring_infeksi.no_monitoring");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoMonitoring\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NoICRA\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Tanggal\":\"").append(String.valueOf(rs.getString(3)).substring(0,19)).append("\",\"Kesimpulan\":\"").append(String.valueOf(rs.getString(4)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"pcraicrarekapinfeksimonitoring\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/pcraicrarekapinfeksimonitoringitem"+ThnCari.getSelectedItem()+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pcra_icra_monitoring_infeksi_item.no_monitoring,pcra_icra_monitoring_infeksi_item.kode_item,pcra_icra_monitoring_infeksi_item.hasil from pcra_icra_monitoring_infeksi_item where pcra_icra_monitoring_infeksi_item.no_monitoring in (select pcra_icra_monitoring_infeksi.no_monitoring from pcra_icra_monitoring_infeksi where pcra_icra_monitoring_infeksi.tanggal_monitoring between ? and ?) order by binary pcra_icra_monitoring_infeksi_item.no_monitoring");
            try {
                ps.setString(1,ThnCari.getSelectedItem()+"-01-01 00:00:00");
                ps.setString(2,ThnCari.getSelectedItem()+"-12-31 23:59:59");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoMonitoring\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"KodeItem\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Hasil\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"pcraicrarekapinfeksimonitoringitem\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/pcraicrarekapinfeksipengkajianinfeksi.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pcra_icra_pengkajian_risiko_infeksi.no_icra,pcra_icra_pengkajian_risiko_infeksi.no_pcra from pcra_icra_pengkajian_risiko_infeksi order by binary pcra_icra_pengkajian_risiko_infeksi.no_icra");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoICRA\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NoPCRA\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"pcraicrarekapinfeksipengkajianinfeksi\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/pcraicrarekapinfeksiproyek.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek from pcra_icra_pengkajian_risiko_prakonstruksi order by binary pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"NoPCRA\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaProyek\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"PelaksanaProyek\":\"").append(String.valueOf(rs.getString(3)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"pcraicrarekapinfeksiproyek\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;

            file=new File("./cache/pcraicrarekapinfeksiitem.iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement("select pcra_icra_item_monitoring_infeksi.kode_item,pcra_icra_item_monitoring_infeksi.nama_item from pcra_icra_item_monitoring_infeksi order by binary pcra_icra_item_monitoring_infeksi.kode_item");
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"KodeItem\":\"").append(String.valueOf(rs.getString(1)).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"NamaItem\":\"").append(String.valueOf(rs.getString(2)).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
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
            fileWriter.write("{\"pcraicrarekapinfeksiitem\":["+iyembuilder+"]}");
            fileWriter.flush();
            fileWriter.close();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
        }
    }

    private void bacaData() throws Exception{
        cari=TCari.getText().trim().toLowerCase();
        myObj = new FileReader("./cache/pcraicrarekapinfeksimonitoring"+ThnCari.getSelectedItem()+".iyem");
        root = mapper.readTree(myObj);
        datamonitoring = root.path("pcraicrarekapinfeksimonitoring");
        myObj.close();
        
        myObj = new FileReader("./cache/pcraicrarekapinfeksimonitoringitem"+ThnCari.getSelectedItem()+".iyem");
        root = mapper.readTree(myObj);
        dataitemmonitoring = root.path("pcraicrarekapinfeksimonitoringitem");
        myObj.close();
        
        myObj = new FileReader("./cache/pcraicrarekapinfeksipengkajianinfeksi.iyem");
        root = mapper.readTree(myObj);
        datapengkajianinfeksi = root.path("pcraicrarekapinfeksipengkajianinfeksi");
        myObj.close();
        
        myObj = new FileReader("./cache/pcraicrarekapinfeksiproyek.iyem");
        root = mapper.readTree(myObj);
        dataproyek = root.path("pcraicrarekapinfeksiproyek");
        myObj.close();
        root = null;

        cocokinduk=new boolean[datapengkajianinfeksi.size()];
        for(i=0;i<datapengkajianinfeksi.size();i++){
            indeksinduk=-1;
            awal=0;
            akhir=dataproyek.size()-1;
            while(awal<=akhir){
                tengah=(awal+akhir)/2;
                banding=dataproyek.get(tengah).path("NoPCRA").asText().compareTo(datapengkajianinfeksi.get(i).path("NoPCRA").asText());
                if(banding<0){
                    awal=tengah+1;
                }else if(banding>0){
                    akhir=tengah-1;
                }else{
                    indeksinduk=tengah;
                    break;
                }
            }
            if(indeksinduk>=0){
                cocokinduk[i]=cari.equals("")||datapengkajianinfeksi.get(i).path("NoICRA").asText().toLowerCase().contains(cari)||datapengkajianinfeksi.get(i).path("NoPCRA").asText().toLowerCase().contains(cari)||
                        dataproyek.get(indeksinduk).path("NamaProyek").asText().toLowerCase().contains(cari)||dataproyek.get(indeksinduk).path("PelaksanaProyek").asText().toLowerCase().contains(cari);
            }
        }
    }

    private void kosongkanData(){
        datamonitoring=null;
        dataitemmonitoring=null;
        datapengkajianinfeksi=null;
        dataproyek=null;
        dataitem=null;
        cocokinduk=null;
        jumlahproyek=null;
        jumlahmonitoring=null;
        jumlahpatuh=null;
        jumlahperluperbaikan=null;
        jumlahdihentikan=null;
        jumlahitemsesuai=null;
        jumlahitemtidaksesuai=null;
        periodemonitoring=null;
        sudahdihitungperiode=null;
        urutan=null;
    }

    private void tampil(){
        Valid.tabelKosong(tabModeKepatuhan);
        Valid.tabelKosong(tabModeRincianItem);
        try{
            bacaData();
            jumlahproyek=new int[13];
            jumlahmonitoring=new int[13];
            jumlahpatuh=new int[13];
            jumlahperluperbaikan=new int[13];
            jumlahdihentikan=new int[13];
            jumlahitemsesuai=new int[13];
            jumlahitemtidaksesuai=new int[13];
            periodemonitoring=new int[datamonitoring.size()];
            sudahdihitungperiode=new boolean[datapengkajianinfeksi.size()][13];
            for(i=0;i<datamonitoring.size();i++){
                indeksinduk=-1;
                awal=0;
                akhir=datapengkajianinfeksi.size()-1;
                while(awal<=akhir){
                    tengah=(awal+akhir)/2;
                    banding=datapengkajianinfeksi.get(tengah).path("NoICRA").asText().compareTo(datamonitoring.get(i).path("NoICRA").asText());
                    if(banding<0){
                        awal=tengah+1;
                    }else if(banding>0){
                        akhir=tengah-1;
                    }else{
                        if(cocokinduk[tengah]==true){
                            indeksinduk=tengah;
                        }
                        break;
                    }
                }
                if(indeksinduk>=0){
                    if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                        periode=Integer.parseInt(datamonitoring.get(i).path("Tanggal").asText().substring(5,7));
                    }else{
                        periode=(Integer.parseInt(datamonitoring.get(i).path("Tanggal").asText().substring(5,7))+2)/3;
                    }
                    periodemonitoring[i]=periode;
                    jumlahmonitoring[periode]++;
                    jumlahmonitoring[0]++;
                    if(sudahdihitungperiode[indeksinduk][periode]==false){
                        jumlahproyek[periode]++;
                        sudahdihitungperiode[indeksinduk][periode]=true;
                    }
                    if(sudahdihitungperiode[indeksinduk][0]==false){
                        jumlahproyek[0]++;
                        sudahdihitungperiode[indeksinduk][0]=true;
                    }
                    if(datamonitoring.get(i).path("Kesimpulan").asText().equals("Patuh")){
                        jumlahpatuh[periode]++;
                        jumlahpatuh[0]++;
                    }else if(datamonitoring.get(i).path("Kesimpulan").asText().equals("Perlu Perbaikan")){
                        jumlahperluperbaikan[periode]++;
                        jumlahperluperbaikan[0]++;
                    }else if(datamonitoring.get(i).path("Kesimpulan").asText().equals("Pekerjaan Dihentikan")){
                        jumlahdihentikan[periode]++;
                        jumlahdihentikan[0]++;
                    }
                }
            }
            indeksmonitoring=0;
            for(JsonNode list:dataitemmonitoring){
                while((indeksmonitoring<datamonitoring.size())&&(datamonitoring.get(indeksmonitoring).path("NoMonitoring").asText().compareTo(list.path("NoMonitoring").asText())<0)){
                    indeksmonitoring++;
                }
                if((indeksmonitoring<datamonitoring.size())&&(periodemonitoring[indeksmonitoring]>0)&&datamonitoring.get(indeksmonitoring).path("NoMonitoring").asText().equals(list.path("NoMonitoring").asText())){
                    if(list.path("Hasil").asText().equals("Sesuai")){
                        jumlahitemsesuai[periodemonitoring[indeksmonitoring]]++;
                        jumlahitemsesuai[0]++;
                    }else if(list.path("Hasil").asText().equals("Tidak Sesuai")){
                        jumlahitemtidaksesuai[periodemonitoring[indeksmonitoring]]++;
                        jumlahitemtidaksesuai[0]++;
                    }
                }
            }
            if(CmbPeriode.getSelectedItem().toString().equals("Bulanan")){
                for(i=1;i<=12;i++){
                    if(jumlahmonitoring[i]>0){
                        tabModeKepatuhan.addRow(new Object[]{
                            YearMonth.of(Integer.parseInt(ThnCari.getSelectedItem().toString()),i).format(formatbulan),""+jumlahproyek[i],""+jumlahmonitoring[i],""+jumlahpatuh[i],
                            ""+jumlahperluperbaikan[i],""+jumlahdihentikan[i],(Math.round(jumlahpatuh[i]*1000.0/jumlahmonitoring[i])/10.0)+"",
                            (jumlahitemsesuai[i]+jumlahitemtidaksesuai[i])+"",""+jumlahitemsesuai[i],""+jumlahitemtidaksesuai[i],
                            ((jumlahitemsesuai[i]+jumlahitemtidaksesuai[i])==0?"0.0":(Math.round(jumlahitemsesuai[i]*1000.0/(jumlahitemsesuai[i]+jumlahitemtidaksesuai[i]))/10.0)+"")
                        });
                    }
                }
            }else{
                for(i=1;i<=4;i++){
                    if(jumlahmonitoring[i]>0){
                        tabModeKepatuhan.addRow(new Object[]{
                            "Triwulan "+(i==1?"I":(i==2?"II":(i==3?"III":"IV")))+" "+ThnCari.getSelectedItem(),""+jumlahproyek[i],""+jumlahmonitoring[i],""+jumlahpatuh[i],
                            ""+jumlahperluperbaikan[i],""+jumlahdihentikan[i],(Math.round(jumlahpatuh[i]*1000.0/jumlahmonitoring[i])/10.0)+"",
                            (jumlahitemsesuai[i]+jumlahitemtidaksesuai[i])+"",""+jumlahitemsesuai[i],""+jumlahitemtidaksesuai[i],
                            ((jumlahitemsesuai[i]+jumlahitemtidaksesuai[i])==0?"0.0":(Math.round(jumlahitemsesuai[i]*1000.0/(jumlahitemsesuai[i]+jumlahitemtidaksesuai[i]))/10.0)+"")
                        });
                    }
                }
            }
            if(jumlahmonitoring[0]>0){
                tabModeKepatuhan.addRow(new Object[]{
                    "Total :",""+jumlahproyek[0],""+jumlahmonitoring[0],""+jumlahpatuh[0],""+jumlahperluperbaikan[0],""+jumlahdihentikan[0],
                    (Math.round(jumlahpatuh[0]*1000.0/jumlahmonitoring[0])/10.0)+"",(jumlahitemsesuai[0]+jumlahitemtidaksesuai[0])+"",""+jumlahitemsesuai[0],
                    ""+jumlahitemtidaksesuai[0],
                    ((jumlahitemsesuai[0]+jumlahitemtidaksesuai[0])==0?"0.0":(Math.round(jumlahitemsesuai[0]*1000.0/(jumlahitemsesuai[0]+jumlahitemtidaksesuai[0]))/10.0)+"")
                });
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            root = null;
            kosongkanData();
        }
        LCount.setText(""+(tabModeKepatuhan.getRowCount()>0?tabModeKepatuhan.getRowCount()-1:0));
    }

    private void tampilRincian(){
        Valid.tabelKosong(tabModeRincianItem);
        if((ceksukses==false)&&(Scroll2.isVisible()==true)){
            namaperiode=tbRekap.getValueAt(tbRekap.getSelectedRow(),0).toString();
            if(namaperiode.equals("Total :")){
                periodeawal=ThnCari.getSelectedItem()+"-01-01 00:00:00";
                periodeakhir=ThnCari.getSelectedItem()+"-12-31 23:59:59";
            }else if(namaperiode.startsWith("Triwulan ")){
                triwulan=(namaperiode.startsWith("Triwulan IV")?4:(namaperiode.startsWith("Triwulan III")?3:(namaperiode.startsWith("Triwulan II")?2:1)));
                bulanawal=YearMonth.of(Integer.parseInt(namaperiode.substring(namaperiode.lastIndexOf(" ")+1)),(triwulan*3)-2);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.plusMonths(2).atEndOfMonth()+" 23:59:59";
            }else{
                bulanawal=YearMonth.parse(namaperiode,formatbulan);
                periodeawal=bulanawal.atDay(1)+" 00:00:00";
                periodeakhir=bulanawal.atEndOfMonth()+" 23:59:59";
            }
            try{
                bacaData();
                myObj = new FileReader("./cache/pcraicrarekapinfeksiitem.iyem");
                root = mapper.readTree(myObj);
                dataitem = root.path("pcraicrarekapinfeksiitem");
                myObj.close();
                root = null;
                jumlahitemsesuai=new int[dataitem.size()];
                jumlahitemtidaksesuai=new int[dataitem.size()];
                periodemonitoring=new int[datamonitoring.size()];
                for(i=0;i<datamonitoring.size();i++){
                    if((datamonitoring.get(i).path("Tanggal").asText().compareTo(periodeawal)>=0)&&(datamonitoring.get(i).path("Tanggal").asText().compareTo(periodeakhir)<=0)){
                        indeksinduk=-1;
                        awal=0;
                        akhir=datapengkajianinfeksi.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=datapengkajianinfeksi.get(tengah).path("NoICRA").asText().compareTo(datamonitoring.get(i).path("NoICRA").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                if(cocokinduk[tengah]==true){
                                    indeksinduk=tengah;
                                }
                                break;
                            }
                        }
                        if(indeksinduk>=0){
                            periodemonitoring[i]=1;
                        }
                    }
                }
                indeksmonitoring=0;
                for(JsonNode list:dataitemmonitoring){
                    while((indeksmonitoring<datamonitoring.size())&&(datamonitoring.get(indeksmonitoring).path("NoMonitoring").asText().compareTo(list.path("NoMonitoring").asText())<0)){
                        indeksmonitoring++;
                    }
                    if((indeksmonitoring<datamonitoring.size())&&(periodemonitoring[indeksmonitoring]>0)&&datamonitoring.get(indeksmonitoring).path("NoMonitoring").asText().equals(list.path("NoMonitoring").asText())){
                        indeksitem=-1;
                        awal=0;
                        akhir=dataitem.size()-1;
                        while(awal<=akhir){
                            tengah=(awal+akhir)/2;
                            banding=dataitem.get(tengah).path("KodeItem").asText().compareTo(list.path("KodeItem").asText());
                            if(banding<0){
                                awal=tengah+1;
                            }else if(banding>0){
                                akhir=tengah-1;
                            }else{
                                indeksitem=tengah;
                                break;
                            }
                        }
                        if(indeksitem>=0){
                            if(list.path("Hasil").asText().equals("Sesuai")){
                                jumlahitemsesuai[indeksitem]++;
                            }else if(list.path("Hasil").asText().equals("Tidak Sesuai")){
                                jumlahitemtidaksesuai[indeksitem]++;
                            }
                        }
                    }
                }
                urutan=new Integer[dataitem.size()];
                jumlahurutan=0;
                for(i=0;i<dataitem.size();i++){
                    if((jumlahitemsesuai[i]+jumlahitemtidaksesuai[i])>0){
                        urutan[jumlahurutan]=i;
                        jumlahurutan++;
                    }
                }
                Arrays.sort(urutan,0,jumlahurutan,(item1,item2)->{
                    banding=jumlahitemtidaksesuai[item2]-jumlahitemtidaksesuai[item1];
                    if(banding==0){
                        banding=item1-item2;
                    }
                    return banding;
                });
                rinciansesuai=0;
                rinciantidaksesuai=0;
                for(i=0;i<jumlahurutan;i++){
                    tabModeRincianItem.addRow(new Object[]{
                        dataitem.get(urutan[i]).path("KodeItem").asText(),dataitem.get(urutan[i]).path("NamaItem").asText(),(jumlahitemsesuai[urutan[i]]+jumlahitemtidaksesuai[urutan[i]])+"",
                        jumlahitemsesuai[urutan[i]]+"",jumlahitemtidaksesuai[urutan[i]]+"",(Math.round(jumlahitemsesuai[urutan[i]]*1000.0/(jumlahitemsesuai[urutan[i]]+jumlahitemtidaksesuai[urutan[i]]))/10.0)+""
                    });
                    rinciansesuai=rinciansesuai+jumlahitemsesuai[urutan[i]];
                    rinciantidaksesuai=rinciantidaksesuai+jumlahitemtidaksesuai[urutan[i]];
                }
                if(jumlahurutan>0){
                    tabModeRincianItem.addRow(new Object[]{
                        "Total :","",(rinciansesuai+rinciantidaksesuai)+"",rinciansesuai+"",rinciantidaksesuai+"",(Math.round(rinciansesuai*1000.0/(rinciansesuai+rinciantidaksesuai))/10.0)+""
                    });
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }finally {
                if (myObj != null) try { myObj.close(); } catch (Exception e) {}
                root = null;
                kosongkanData();
            }
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(this.getWidth()-170,HEIGHT));
            Scroll2.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            Scroll2.setVisible(false);
            Valid.tabelKosong(tabModeRincianItem);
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
