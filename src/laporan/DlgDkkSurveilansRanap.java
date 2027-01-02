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
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

/**
 *
 * @author perpustakaan
 */
public final class DlgDkkSurveilansRanap extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2,ps3,ps4,ps5;
    private ResultSet rs,rs2,rs3;
    private File file;
    private FileWriter fileWriter;
    private FileReader myObj;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root,response;
    private StringBuilder iyembuilder;
    private String kode="";
    private int jmlkunjungan=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private int i=0,hr0s7=0,hr8s28=0,kr1th=0,th1s4=0,th5s9=0,th10s14=0,th15s19=0,th20s44=0,th45s54=0,th55s59=0,
                th60s69=0,th70plus=0,laki=0,per=0,jml=0,ttl=0,jmltotal,meninggal;
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgDkkSurveilansRanap(java.awt.Frame parent, boolean modal) {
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

        
        tabMode=new DefaultTableModel(null,new String[]{
            "No.","Kode ICD 10","Jenis Penyakit","0-7 Hr","8-28 Hr","< 1","1-4","5-9","10-14","15-19",
            "20-44","45-54","55-59","60-69","70+","Laki","Perp","Jumlah","Ttl.Kunjungan","Meninggal"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal.setModel(tabMode);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 20; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(30);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==18){
                column.setPreferredWidth(100);
            }else if(i==19){
                column.setPreferredWidth(100);
            }else{
                column.setPreferredWidth(45);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new String[]{
            "No.","Kode ICD 10","Jenis Penyakit","0-7 Hr","8-28 Hr","< 1","1-4","5-9","10-14","15-19",
            "20-44","45-54","55-59","60-69","70+","Laki","Perp","Jumlah","Ttl.Kunjungan","Meninggal"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal2.setModel(tabMode2);
        //tbBangsal2.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal2.getBackground()));
        tbBangsal2.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 20; i++) {
            TableColumn column = tbBangsal2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(30);
            }else if(i==1){
                column.setPreferredWidth(80);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==18){
                column.setPreferredWidth(100);
            }else if(i==19){
                column.setPreferredWidth(100);
            }else{
                column.setPreferredWidth(45);
            }
        }
        tbBangsal2.setDefaultRenderer(Object.class, new WarnaTable());

        TKd.setDocument(new batasInput((byte)20).getKata(TKd));        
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
        ppGrafikHidupMati = new widget.MenuItem();
        ppGrafikLakiPerempuan = new widget.MenuItem();
        ppGrafikGolonganUmur = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        BtnCari1 = new widget.Button();
        label12 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new widget.TabPane();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        Scroll1 = new widget.ScrollPane();
        tbBangsal2 = new widget.Table();

        TKd.setForeground(new java.awt.Color(255, 255, 255));
        TKd.setName("TKd"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        ppGrafikHidupMati.setBackground(new java.awt.Color(255, 255, 254));
        ppGrafikHidupMati.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppGrafikHidupMati.setForeground(java.awt.Color.darkGray);
        ppGrafikHidupMati.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppGrafikHidupMati.setText("Grafik Pie Perbandingan Pasien Hidup & Mati");
        ppGrafikHidupMati.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppGrafikHidupMati.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppGrafikHidupMati.setIconTextGap(5);
        ppGrafikHidupMati.setName("ppGrafikHidupMati"); // NOI18N
        ppGrafikHidupMati.setPreferredSize(new java.awt.Dimension(300, 28));
        ppGrafikHidupMati.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppGrafikHidupMatiActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppGrafikHidupMati);

        ppGrafikLakiPerempuan.setBackground(new java.awt.Color(255, 255, 254));
        ppGrafikLakiPerempuan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppGrafikLakiPerempuan.setForeground(java.awt.Color.darkGray);
        ppGrafikLakiPerempuan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppGrafikLakiPerempuan.setText("Grafik Pie Perbandingan Pasien Laki-Laki & Perempuan");
        ppGrafikLakiPerempuan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppGrafikLakiPerempuan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppGrafikLakiPerempuan.setIconTextGap(5);
        ppGrafikLakiPerempuan.setName("ppGrafikLakiPerempuan"); // NOI18N
        ppGrafikLakiPerempuan.setPreferredSize(new java.awt.Dimension(300, 28));
        ppGrafikLakiPerempuan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppGrafikLakiPerempuanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppGrafikLakiPerempuan);

        ppGrafikGolonganUmur.setBackground(new java.awt.Color(255, 255, 254));
        ppGrafikGolonganUmur.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppGrafikGolonganUmur.setForeground(java.awt.Color.darkGray);
        ppGrafikGolonganUmur.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppGrafikGolonganUmur.setText("Grafik Pie Perbandingan Pasien Berdasarkan Umur");
        ppGrafikGolonganUmur.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppGrafikGolonganUmur.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppGrafikGolonganUmur.setIconTextGap(5);
        ppGrafikGolonganUmur.setName("ppGrafikGolonganUmur"); // NOI18N
        ppGrafikGolonganUmur.setPreferredSize(new java.awt.Dimension(300, 28));
        ppGrafikGolonganUmur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppGrafikGolonganUmurActionPerformed(evt);
            }
        });
        jPopupMenu1.add(ppGrafikGolonganUmur);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Surveilans Rawat Inap Kasus Baru ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50,50,50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass5.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass5.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(30, 23));
        panelGlass5.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass5.add(Tgl2);

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari1.setMnemonic('2');
        BtnCari1.setToolTipText("Alt+2");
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
        panelGlass5.add(BtnCari1);

        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass5.add(label12);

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

        TabRawat.setBackground(new java.awt.Color(255, 255, 253));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 246, 236)));
        TabRawat.setForeground(new java.awt.Color(50,50,50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setComponentPopupMenu(jPopupMenu1);
        tbBangsal.setName("tbBangsal"); // NOI18N
        Scroll.setViewportView(tbBangsal);

        TabRawat.addTab("Berdasar Tanggal Masuk", Scroll);

        Scroll1.setName("Scroll1"); // NOI18N
        Scroll1.setOpaque(true);

        tbBangsal2.setComponentPopupMenu(jPopupMenu1);
        tbBangsal2.setName("tbBangsal2"); // NOI18N
        Scroll1.setViewportView(tbBangsal2);

        TabRawat.addTab("Berdasar Tanggal Keluar", Scroll1);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(ceksukses==false){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            if(TabRawat.getSelectedIndex()==0){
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
                                                append("<td valign='top' colspan='20' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>SURVEILANS RAWAT INAP KASUS BARU<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode ICD 10</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Penyakit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>0-7 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8-28 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>< 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1-4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5-9</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10-14</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>15-19</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>20-44</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>45-54</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>55-59</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>60-69</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>70+</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laki</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perp</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Kunjungan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Meninggal</b></td>").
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
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,19).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("SurveilansRawatInapKasusBaru.html");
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
                                                append("<td valign='top' colspan='20' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>SURVEILANS RAWAT INAP KASUS BARU<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode ICD 10</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Penyakit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>0-7 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8-28 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>< 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1-4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5-9</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10-14</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>15-19</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>20-44</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>45-54</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>55-59</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>60-69</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>70+</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laki</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perp</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Kunjungan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Meninggal</b></td>").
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
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,19).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("SurveilansRawatInapKasusBaru.wps");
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
                                                append("<td valign='top' colspan='20' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>SURVEILANS RAWAT INAP KASUS BARU<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode ICD 10</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Penyakit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>0-7 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8-28 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>< 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1-4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5-9</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10-14</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>15-19</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>20-44</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>45-54</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>55-59</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>60-69</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>70+</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laki</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perp</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Kunjungan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Meninggal</b></td>").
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
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,19).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("SurveilansRawatInapKasusBaru.xls");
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
                                    "\"No.\";\"Kode ICD 10\";\"Jenis Penyakit\";\"0-7 Hr\";\"8-28 Hr\";\"< 1\";\"1-4\";\"5-9\";\"10-14\";\"15-19\";\"20-44\";\"45-54\";\"55-59\";\"60-69\";\"70+\";\"Laki\";\"Perp\";\"Jumlah\";\"Ttl.Kunjungan\";\"Meninggal\"\n"
                                );
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal.getValueAt(i,8).toString()).append("\";\"").append(tbBangsal.getValueAt(i,9).toString()).append("\";\"").append(tbBangsal.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal.getValueAt(i,11).toString()).append("\";\"").append(tbBangsal.getValueAt(i,12).toString()).append("\";\"").append(tbBangsal.getValueAt(i,13).toString()).append("\";\"").append(tbBangsal.getValueAt(i,14).toString()).append("\";\"").append(tbBangsal.getValueAt(i,15).toString()).append("\";\"").append(tbBangsal.getValueAt(i,16).toString()).append("\";\"").append(tbBangsal.getValueAt(i,17).toString()).append("\";\"").append(tbBangsal.getValueAt(i,18).toString()).append("\";\"").append(tbBangsal.getValueAt(i,19).toString()).append("\"\n");
                                }
                                f = new File("SurveilansRawatInapKasusBaru.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;

                            case "Laporan 5 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                Map<String, Object> param = new HashMap<>();
                                param.put("tanggal",Tgl2.getDate());
                                param.put("jmltotal",jmltotal+"");

                                for(int r=0;r<tabMode.getRowCount();r++){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(r,3).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode.getValueAt(r,4).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabMode.getValueAt(r,5).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabMode.getValueAt(r,6).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabMode.getValueAt(r,7).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabMode.getValueAt(r,8).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabMode.getValueAt(r,9).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabMode.getValueAt(r,10).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabMode.getValueAt(r,11).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode.getValueAt(r,12).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode.getValueAt(r,13).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode.getValueAt(r,14).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabMode.getValueAt(r,15).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp17\":\"").append(Valid.teksJson(tabMode.getValueAt(r,16).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp18\":\"").append(Valid.teksJson(tabMode.getValueAt(r,17).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp19\":\"").append(Valid.teksJson(tabMode.getValueAt(r,18).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp20\":\"").append(Valid.teksJson(tabMode.getValueAt(r,19).toString().replaceAll("'","`"))).append("\"").
                                                append("},");
                                }

                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                Valid.MyReportjson("rptSurveilansRanap.jasper","report","::[ Surveilans PD3I ]::",iyemcetak,param);
                                iyemcetak=null;

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }
            }else if(TabRawat.getSelectedIndex()==1){
                if(tabMode2.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    //TCari.requestFocus();
                }else if(tabMode2.getRowCount()!=0){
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
                                                append("<td valign='top' colspan='20' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>SURVEILANS RAWAT INAP KASUS BARU<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode ICD 10</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Penyakit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>0-7 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8-28 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>< 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1-4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5-9</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10-14</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>15-19</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>20-44</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>45-54</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>55-59</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>60-69</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>70+</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laki</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perp</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Kunjungan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Meninggal</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,19).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("SurveilansRawatInapKasusBaru.html");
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
                                                append("<td valign='top' colspan='20' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>SURVEILANS RAWAT INAP KASUS BARU<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode ICD 10</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Penyakit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>0-7 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8-28 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>< 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1-4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5-9</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10-14</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>15-19</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>20-44</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>45-54</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>55-59</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>60-69</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>70+</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laki</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perp</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Kunjungan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Meninggal</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,19).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("SurveilansRawatInapKasusBaru.wps");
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
                                                append("<td valign='top' colspan='20' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>SURVEILANS RAWAT INAP KASUS BARU<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode ICD 10</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Penyakit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>0-7 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>8-28 Hr</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>< 1</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>1-4</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>5-9</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>10-14</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>15-19</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>20-44</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>45-54</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>55-59</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>60-69</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>70+</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laki</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perp</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ttl.Kunjungan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Meninggal</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,17).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,18).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,19).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='2200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("SurveilansRawatInapKasusBaru.xls");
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
                                    "\"No.\";\"Kode ICD 10\";\"Jenis Penyakit\";\"0-7 Hr\";\"8-28 Hr\";\"< 1\";\"1-4\";\"5-9\";\"10-14\";\"15-19\";\"20-44\";\"45-54\";\"55-59\";\"60-69\";\"70+\";\"Laki\";\"Perp\";\"Jumlah\";\"Ttl.Kunjungan\";\"Meninggal\"\n"
                                );
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("\"").append(tbBangsal2.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,8).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,9).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,11).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,12).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,13).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,14).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,15).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,16).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,17).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,18).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,19).toString()).append("\"\n");
                                }
                                f = new File("SurveilansRawatInapKasusBaru.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;

                            case "Laporan 5 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                Map<String, Object> param = new HashMap<>();
                                param.put("tanggal",Tgl2.getDate());
                                param.put("jmltotal",jmltotal+"");

                                for(int r=0;r<tabMode2.getRowCount();r++){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,3).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,4).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,5).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,6).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,7).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,8).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,9).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,10).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,11).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,12).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,13).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,14).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,15).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp17\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,16).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp18\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,17).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp19\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,18).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp20\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,19).toString().replaceAll("'","`"))).append("\"").
                                                append("},");
                                }

                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                Valid.MyReportjson("rptSurveilansRanap.jasper","report","::[ Surveilans PD3I ]::",iyemcetak,param);
                                iyemcetak=null;

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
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

private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            runBackground(() ->tampil());
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampil2());
        }
}//GEN-LAST:event_BtnCari1ActionPerformed

private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            if(TabRawat.getSelectedIndex()==0){
                runBackground(() ->tampil());
            }else if(TabRawat.getSelectedIndex()==1){
                runBackground(() ->tampil2());
            }
        }else{
            Valid.pindah(evt, TKd, BtnPrint);
        }
}//GEN-LAST:event_BtnCari1KeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->tampil());
    }//GEN-LAST:event_formWindowOpened

    private void ppGrafikHidupMatiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppGrafikHidupMatiActionPerformed
        if(tbBangsal.getSelectedRow()>-1){
            DefaultPieDataset dpd = new DefaultPieDataset();
            dpd.setValue("Hidup ("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),18).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),18).toString()));
            dpd.setValue("Meninggal ("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),19).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),19).toString()));
            JFreeChart freeChart = ChartFactory.createPieChart("Grafik Pie Perbandingan Pasien Hidup & Mati Periode "+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" S.D. "+Valid.SetTgl(Tgl2.getSelectedItem()+""),dpd,true,true, false); //String title,PieDatasheet datasheet,boolean legends,boolean tooltips,boolean url 
            ChartFrame cf = new ChartFrame("Grafik Pasien Hidup & Mati",freeChart);
            cf.setSize(internalFrame1.getWidth()-20, internalFrame1.getHeight()-20);
            cf.setLocationRelativeTo(internalFrame1);
            cf.setAlwaysOnTop(false);
            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
            cf.setVisible(true); 
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan pilih data penyakit terlebih dahulu");
        }      
    }//GEN-LAST:event_ppGrafikHidupMatiActionPerformed

    private void ppGrafikLakiPerempuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppGrafikLakiPerempuanActionPerformed
        if(tbBangsal.getSelectedRow()>-1){
            DefaultPieDataset dpd = new DefaultPieDataset();
            dpd.setValue("Laki-Laki "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),15).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),15).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),15).toString()));
            dpd.setValue("Perempuan "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),16).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),16).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),16).toString()));
            JFreeChart freeChart = ChartFactory.createPieChart("Grafik Pie Perbandingan Pasien Laki-Laki & Perempuan Periode "+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" S.D. "+Valid.SetTgl(Tgl2.getSelectedItem()+""),dpd,true,true, false); //String title,PieDatasheet datasheet,boolean legends,boolean tooltips,boolean url 
            ChartFrame cf = new ChartFrame("Grafik Pasien Laki-Laki & Perempuan",freeChart);
            cf.setSize(internalFrame1.getWidth()-20, internalFrame1.getHeight()-20);
            cf.setLocationRelativeTo(internalFrame1);
            cf.setAlwaysOnTop(false);
            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
            cf.setVisible(true); 
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan pilih data penyakit terlebih dahulu");
        }
    }//GEN-LAST:event_ppGrafikLakiPerempuanActionPerformed

    private void ppGrafikGolonganUmurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppGrafikGolonganUmurActionPerformed
        if(tbBangsal.getSelectedRow()>-1){
            DefaultPieDataset dpd = new DefaultPieDataset();
            dpd.setValue("0-7 Hr "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),3).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),3).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),3).toString()));
            dpd.setValue("8-28 Hr "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),4).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),4).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),4).toString()));
            dpd.setValue("< 1 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),5).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),5).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),5).toString()));
            dpd.setValue("1-4 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),6).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),6).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),6).toString()));
            dpd.setValue("5-9 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),7).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),7).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),7).toString()));
            dpd.setValue("10-14 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),8).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),8).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),8).toString()));
            dpd.setValue("15-19 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),9).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),9).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),9).toString()));
            dpd.setValue("20-44 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),10).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),10).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),10).toString()));
            dpd.setValue("45-54 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),11).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),11).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),11).toString()));
            dpd.setValue("55-59 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),12).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),12).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),12).toString()));
            dpd.setValue("60-69 "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),13).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),13).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),13).toString()));
            dpd.setValue("70+ "+Math.round(((Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),14).toString())/Double.parseDouble(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),17).toString()))*100))+"%("+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),14).toString()+")",Integer.parseInt(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),14).toString()));
            JFreeChart freeChart = ChartFactory.createPieChart("Grafik Pie Perbandingan Per Umur Periode "+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" S.D. "+Valid.SetTgl(Tgl2.getSelectedItem()+""),dpd,true,true, false); //String title,PieDatasheet datasheet,boolean legends,boolean tooltips,boolean url 
            ChartFrame cf = new ChartFrame("Grafik Per Umur",freeChart);
            cf.setSize(internalFrame1.getWidth()-20, internalFrame1.getHeight()-20);
            cf.setLocationRelativeTo(internalFrame1);
            cf.setAlwaysOnTop(false);
            cf.setIconImage(new ImageIcon(super.getClass().getResource("/picture/addressbook-edit24.png")).getImage());
            cf.setVisible(true); 
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan pilih data penyakit terlebih dahulu");
        }
    }//GEN-LAST:event_ppGrafikGolonganUmurActionPerformed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
            runBackground(() ->tampil());
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampil2());
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgDkkSurveilansRanap dialog = new DlgDkkSurveilansRanap(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari1;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll1;
    private widget.TextBox TKd;
    private widget.TabPane TabRawat;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.PopupMenu jPopupMenu1;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.MenuItem ppGrafikGolonganUmur;
    private widget.MenuItem ppGrafikHidupMati;
    private widget.MenuItem ppGrafikLakiPerempuan;
    private widget.Table tbBangsal;
    private widget.Table tbBangsal2;
    // End of variables declaration//GEN-END:variables

    private void tampil(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode); 
            ps=koneksi.prepareStatement("select diagnosa_pasien.kd_penyakit,SUBSTRING(penyakit.nm_penyakit,1,80) as nm_penyakit from diagnosa_pasien inner join penyakit "+
                    "inner join reg_periksa on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit and reg_periksa.no_rawat=diagnosa_pasien.no_rawat "+
                    "where diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas='1' and reg_periksa.tgl_registrasi between ? and ? and diagnosa_pasien.kd_penyakit<>'-' group by diagnosa_pasien.kd_penyakit ");
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                rs=ps.executeQuery();
                i=1;
                jmltotal=0;
                while(rs.next()){
                    hr0s7=0;hr8s28=0;kr1th=0;th1s4=0;th5s9=0;th10s14=0;th15s19=0;th20s44=0;th45s54=0;th55s59=0;th60s69=0;th70plus=0;laki=0;per=0;jml=0;ttl=0;meninggal=0;
                    
                    file=new File("./cache/dkksurveilansranap.iyem");
                    file.createNewFile();
                    fileWriter = new FileWriter(file);
                    iyembuilder = new StringBuilder();
                    ps5=koneksi.prepareStatement(
                            "select reg_periksa.no_rkm_medis,count(distinct diagnosa_pasien.no_rawat) as kunjungan from reg_periksa inner join diagnosa_pasien on reg_periksa.no_rawat=diagnosa_pasien.no_rawat where "+
                            "diagnosa_pasien.status='Ranap' and reg_periksa.tgl_registrasi between ? and ? and diagnosa_pasien.kd_penyakit=? group by reg_periksa.no_rkm_medis");
                    try {
                        ps5.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps5.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps5.setString(3,rs.getString("kd_penyakit"));
                        rs3=ps5.executeQuery();
                        while(rs3.next()){
                            iyembuilder.append("{\"NoRM\":\"").append(rs3.getString("no_rkm_medis")).append("\",\"Kunjungan\":\"").append(rs3.getString("kunjungan")).append("\"},");
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs3!=null){
                            rs3.close();
                        }
                        if(ps5!=null){
                            ps5.close();
                        }
                    }
                    if (iyembuilder.length() > 0) {
                        iyembuilder.setLength(iyembuilder.length() - 1);
                    }
                    fileWriter.write("{\"dkksurveilansranap\":["+iyembuilder+"]}");
                    fileWriter.flush();
                    fileWriter.close();
                    iyembuilder=null;
                    myObj = new FileReader("./cache/dkksurveilansranap.iyem");
                    root = mapper.readTree(myObj);
                    response = root.path("dkksurveilansranap");
                    myObj.close();
                    ps2=koneksi.prepareStatement("select concat(reg_periksa.umurdaftar,' ',reg_periksa.sttsumur) as umur,pasien.jk,pasien.no_rkm_medis,pasien_mati.no_rkm_medis is not null as mati from pasien inner join reg_periksa inner join diagnosa_pasien "+
                                "on pasien.no_rkm_medis=reg_periksa.no_rkm_medis and reg_periksa.no_rawat=diagnosa_pasien.no_rawat left join pasien_mati on pasien_mati.no_rkm_medis=pasien.no_rkm_medis where "+
                                "diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas='1' and reg_periksa.tgl_registrasi between ? and ? and diagnosa_pasien.kd_penyakit=? "+
                                "group by diagnosa_pasien.no_rawat");
                    try {            
                        ps2.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps2.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps2.setString(3,rs.getString("kd_penyakit"));
                        rs2=ps2.executeQuery();
                        while(rs2.next()){       
                            meninggal=meninggal+rs2.getInt("mati");
                            ttl=ttl+1;
                            jmltotal=jmltotal+1;
                            jmlkunjungan=0;
                            kode=rs2.getString("no_rkm_medis");
                            for(JsonNode list:response){
                                if(list.path("NoRM").asText().equals(kode)){
                                    jmlkunjungan=list.path("Kunjungan").asInt();
                                    break;
                                }
                            }
                            if(jmlkunjungan==1){
                                    switch (rs2.getString("jk")) {
                                        case "L":
                                            laki=laki+1;
                                            break;
                                        case "P":
                                            per=per+1;
                                            break;
                                    }
                                    if(rs2.getString("umur").contains("Hr")){
                                        if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Hr","").replaceAll("Hr","").replaceAll(" ",""))<=7){
                                            hr0s7=hr0s7+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Hr","").replaceAll("Hr","").replaceAll(" ",""))<=28){
                                            hr8s28=hr8s28+1;
                                        }
                                    }else if(rs2.getString("umur").contains("Bl")){
                                        kr1th=kr1th+1;
                                    }else if(rs2.getString("umur").contains("Th")){
                                        if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=4){
                                            th1s4=th1s4+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=9){
                                            th5s9=th5s9+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=14){
                                            th10s14=th10s14+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=19){
                                            th15s19=th15s19+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=44){
                                            th20s44=th20s44+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=54){
                                            th45s54=th45s54+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=59){
                                            th55s59=th55s59+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=69){
                                            th60s69=th60s69+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))>=70){
                                            th70plus=th70plus+1;
                                        }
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
                    jml=per+laki;
                    tabMode.addRow(new Object[]{
                       i,rs.getString("kd_penyakit"),rs.getString("nm_penyakit"),hr0s7,hr8s28,kr1th,th1s4,th5s9,th10s14,th15s19,th20s44,th45s54,th55s59,th60s69,th70plus,laki,per,jml,ttl,meninggal
                    });
                    i++;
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
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
            response = null;
            root = null;
        }
    }
    
    private void tampil2(){        
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode2); 
            ps3=koneksi.prepareStatement("select diagnosa_pasien.kd_penyakit,SUBSTRING(penyakit.nm_penyakit,1,80) as nm_penyakit from diagnosa_pasien inner join penyakit "+
                    "inner join reg_periksa inner join kamar_inap on diagnosa_pasien.kd_penyakit=penyakit.kd_penyakit and reg_periksa.no_rawat=diagnosa_pasien.no_rawat "+
                    "and kamar_inap.no_rawat=reg_periksa.no_rawat where diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas='1' and "+
                    "kamar_inap.tgl_keluar between ? and ? and diagnosa_pasien.kd_penyakit<>'-' group by diagnosa_pasien.kd_penyakit ");
            try {
                ps3.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps3.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                rs=ps3.executeQuery();
                i=1;
                jmltotal=0;
                while(rs.next()){
                    hr0s7=0;hr8s28=0;kr1th=0;th1s4=0;th5s9=0;th10s14=0;th15s19=0;th20s44=0;th45s54=0;th55s59=0;th60s69=0;th70plus=0;laki=0;per=0;jml=0;ttl=0;meninggal=0;
                    
                    file=new File("./cache/dkksurveilansranap.iyem");
                    file.createNewFile();
                    fileWriter = new FileWriter(file);
                    iyembuilder = new StringBuilder();
                    ps5=koneksi.prepareStatement(
                            "select reg_periksa.no_rkm_medis,count(distinct diagnosa_pasien.no_rawat) as kunjungan from reg_periksa inner join diagnosa_pasien inner join kamar_inap on reg_periksa.no_rawat=diagnosa_pasien.no_rawat and kamar_inap.no_rawat=reg_periksa.no_rawat where "+
                            "diagnosa_pasien.status='Ranap' and kamar_inap.tgl_keluar between ? and ? and diagnosa_pasien.kd_penyakit=? group by reg_periksa.no_rkm_medis");
                    try {
                        ps5.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps5.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps5.setString(3,rs.getString("kd_penyakit"));
                        rs3=ps5.executeQuery();
                        while(rs3.next()){
                            iyembuilder.append("{\"NoRM\":\"").append(rs3.getString("no_rkm_medis")).append("\",\"Kunjungan\":\"").append(rs3.getString("kunjungan")).append("\"},");
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs3!=null){
                            rs3.close();
                        }
                        if(ps5!=null){
                            ps5.close();
                        }
                    }
                    if (iyembuilder.length() > 0) {
                        iyembuilder.setLength(iyembuilder.length() - 1);
                    }
                    fileWriter.write("{\"dkksurveilansranap\":["+iyembuilder+"]}");
                    fileWriter.flush();
                    fileWriter.close();
                    iyembuilder=null;
                    myObj = new FileReader("./cache/dkksurveilansranap.iyem");
                    root = mapper.readTree(myObj);
                    response = root.path("dkksurveilansranap");
                    myObj.close();
                    ps4=koneksi.prepareStatement("select concat(reg_periksa.umurdaftar,' ',reg_periksa.sttsumur) as umur,pasien.jk,pasien.no_rkm_medis,pasien_mati.no_rkm_medis is not null as mati from pasien inner join reg_periksa inner join diagnosa_pasien "+
                                "inner join kamar_inap on pasien.no_rkm_medis=reg_periksa.no_rkm_medis and reg_periksa.no_rawat=diagnosa_pasien.no_rawat and kamar_inap.no_rawat=reg_periksa.no_rawat left join pasien_mati on pasien_mati.no_rkm_medis=pasien.no_rkm_medis where "+
                                "diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas='1' and kamar_inap.tgl_keluar between ? and ? and diagnosa_pasien.kd_penyakit=? "+
                                "group by diagnosa_pasien.no_rawat");
                    try {            
                        ps4.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps4.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps4.setString(3,rs.getString("kd_penyakit"));
                        rs2=ps4.executeQuery();
                        while(rs2.next()){       
                            meninggal=meninggal+rs2.getInt("mati");
                            ttl=ttl+1;
                            jmltotal=jmltotal+1;
                            jmlkunjungan=0;
                            kode=rs2.getString("no_rkm_medis");
                            for(JsonNode list:response){
                                if(list.path("NoRM").asText().equals(kode)){
                                    jmlkunjungan=list.path("Kunjungan").asInt();
                                    break;
                                }
                            }
                            if(jmlkunjungan==1){
                                    switch (rs2.getString("jk")) {
                                        case "L":
                                            laki=laki+1;
                                            break;
                                        case "P":
                                            per=per+1;
                                            break;
                                    }
                                    if(rs2.getString("umur").contains("Hr")){
                                        if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Hr","").replaceAll("Hr","").replaceAll(" ",""))<=7){
                                            hr0s7=hr0s7+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Hr","").replaceAll("Hr","").replaceAll(" ",""))<=28){
                                            hr8s28=hr8s28+1;
                                        }
                                    }else if(rs2.getString("umur").contains("Bl")){
                                        kr1th=kr1th+1;
                                    }else if(rs2.getString("umur").contains("Th")){
                                        if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=4){
                                            th1s4=th1s4+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=9){
                                            th5s9=th5s9+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=14){
                                            th10s14=th10s14+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=19){
                                            th15s19=th15s19+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=44){
                                            th20s44=th20s44+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=54){
                                            th45s54=th45s54+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=59){
                                            th55s59=th55s59+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))<=69){
                                            th60s69=th60s69+1;
                                        }else if(Valid.SetAngka(rs2.getString("umur").replaceAll(" Th","").replaceAll("Th","").replaceAll(" ",""))>=70){
                                            th70plus=th70plus+1;
                                        }
                                    }
                            }                                       
                        }
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps4!=null){
                            ps4.close();
                        }
                    }
                    jml=per+laki;
                    tabMode2.addRow(new Object[]{
                       i,rs.getString("kd_penyakit"),rs.getString("nm_penyakit"),hr0s7,hr8s28,kr1th,th1s4,th5s9,th10s14,th15s19,th20s44,th45s54,th55s59,th60s69,th70plus,laki,per,jml,ttl,meninggal
                    });
                    i++;
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps3!=null){
                    ps3.close();
                }
            }   
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }finally {
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
            response = null;
            root = null;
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
