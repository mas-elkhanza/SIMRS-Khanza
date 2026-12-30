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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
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

/**
 *
 * @author perpustakaan
 */
public final class DlgRekapLabPerTahun extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private int i=0,bulan=0;
    private int[] data;
    private Object[] baris;
    private final Map<String,int[]> rekap=new LinkedHashMap<>();
    private final Map<String,int[]> rekapdetail=new HashMap<>();
    private final Map<String,String> nama=new HashMap<>();
    private final Map<String,String> namadetail=new HashMap<>();
    private final Map<String,ArrayList<String>> template=new HashMap<>();
    private String tahun="";
    private boolean berhasil=true;
    private final ObjectMapper mapper = new ObjectMapper();
    private JsonNode root,response;
    private FileReader myObj;
    private FileWriter fileWriter;
    private StringBuilder iyembuilder;
    private File file;

    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgRekapLabPerTahun(java.awt.Frame parent, boolean modal) {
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
                "No.","Jenis Pemeriksaan","Jan","Feb","Mar","Apr",
                "Mei","Jun","Jul","Agu","Sep","Okt","Nov","Des","Total"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal.setModel(tabMode);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(300);
            }else{
                column.setPreferredWidth(40);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((int)200).getKata(TCari));
        Valid.LoadTahun(ThnCari);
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
        tbBangsal = new widget.Table();
        panelGlass5 = new widget.panelisi();
        label11 = new widget.Label();
        ThnCari = new widget.ComboBox();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Pemeriksaan Laboratorium Per Tahun ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setName("tbBangsal"); // NOI18N
        Scroll.setViewportView(tbBangsal);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tahun :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(45, 23));
        panelGlass5.add(label11);

        ThnCari.setName("ThnCari"); // NOI18N
        ThnCari.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass5.add(ThnCari);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass5.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(250, 23));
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
                                            append("<td valign='top' colspan='15' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN REKAP LABORATORIUM PER TAHUN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Feb</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Apr</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mei</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jun</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jul</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Agu</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sep</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Okt</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nov</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Des</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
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
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1650px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("LaporanRekapLaboratoriumPerTahun.html");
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
                                            append("<td valign='top' colspan='15' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN REKAP LABORATORIUM PER TAHUN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Feb</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Apr</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mei</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jun</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jul</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Agu</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sep</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Okt</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nov</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Des</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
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
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1650px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("LaporanRekapLaboratoriumPerTahun.wps");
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
                                            append("<td valign='top' colspan='15' align='center'>").
                                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                append("<font size='2' face='Tahoma'>LAPORAN REKAP LABORATORIUM PER TAHUN<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pemeriksaan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Feb</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mar</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Apr</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Mei</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jun</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jul</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Agu</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Sep</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Okt</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nov</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Des</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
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
                                            append("</tr>");
                            }
                            LoadHTML.setText(
                                "<html>"+
                                  "<table width='1650px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent.toString()+
                                  "</table>"+
                                "</html>"
                            );
                            htmlContent=null;

                            f = new File("LaporanRekapLaboratoriumPerTahun.xls");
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
                                "\"No.\";\"Jenis Pemeriksaan\";\"Jan\";\"Feb\";\"Mar\";\"Apr\";\"Mei\";\"Jun\";\"Jul\";\"Agu\";\"Sep\";\"Okt\";\"Nov\";\"Des\";\"Total\"\n"
                            );
                            for(i=0;i<tabMode.getRowCount();i++){
                                htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal.getValueAt(i,8).toString()).append("\";\"").append(tbBangsal.getValueAt(i,9).toString()).append("\";\"").append(tbBangsal.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal.getValueAt(i,11).toString()).append("\";\"").append(tbBangsal.getValueAt(i,12).toString()).append("\";\"").append(tbBangsal.getValueAt(i,13).toString()).append("\";\"").append(tbBangsal.getValueAt(i,14).toString()).append("\"\n");
                            }
                            f = new File("LaporanRekapLaboratoriumPerTahun.csv");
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
                            StringBuilder iyemcetak = new StringBuilder();
                            for(int r=0;r<tabMode.getRowCount();r++){
                                if(!tbBangsal.getValueAt(r,0).toString().contains(">>")){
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
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode.getValueAt(r,12).toString())).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode.getValueAt(r,13).toString())).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode.getValueAt(r,14).toString())).append("\"").
                                                append("},");
                                }
                            }

                            Valid.MyReportjson("rptRekapLabPerTahun.jasper","report","::[ Laporan Rekap Laboratorium Per Tahun ]::",iyemcetak,param);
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
        }else{Valid.pindah(evt,BtnKeluar,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
       runBackground(() ->tampil());
}//GEN-LAST:event_BtnCariActionPerformed

private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            runBackground(() ->tampil());
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            Valid.pindah(evt, TCari, BtnPrint);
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
           runBackground(() ->{
               tahun=ThnCari.getSelectedItem().toString();
               unduhData();
               tampil();
           });
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            
        }
    }//GEN-LAST:event_BtnAllKeyPressed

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
            DlgRekapLabPerTahun dialog = new DlgRekapLabPerTahun(new javax.swing.JFrame(), true);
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
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.ComboBox ThnCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label label11;
    private widget.panelisi panelGlass5;
    private widget.Table tbBangsal;
    // End of variables declaration//GEN-END:variables

    private void unduhData(){
        try{
            berhasil=true;
            file=new File("./cache/rekaplabpertahun"+tahun+".iyem");
            file.createNewFile();
            fileWriter = new FileWriter(file);
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select jns_perawatan_lab.kd_jenis_prw,jns_perawatan_lab.nm_perawatan from jns_perawatan_lab where jns_perawatan_lab.status='1' order by jns_perawatan_lab.nm_perawatan"
            );
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"Kode\":\"").append(String.valueOf(rs.getString("kd_jenis_prw")).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Nama\":\"").append(String.valueOf(rs.getString("nm_perawatan")).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
                berhasil=false;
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
            fileWriter.write("{\"master\":["+iyembuilder+"]");
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select template_laboratorium.kd_jenis_prw,template_laboratorium.id_template,template_laboratorium.Pemeriksaan from template_laboratorium order by template_laboratorium.kd_jenis_prw,template_laboratorium.urut"
            );
            try {
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"Kode\":\"").append(String.valueOf(rs.getString("kd_jenis_prw")).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"IdTemplate\":\"").append(rs.getString("id_template")).append("\",\"Pemeriksaan\":\"").append(String.valueOf(rs.getString("Pemeriksaan")).replace("\\","\\\\").replace("\"","\\\"")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
                berhasil=false;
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
            fileWriter.write(",\"template\":["+iyembuilder+"]");
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select periksa_lab.kd_jenis_prw,month(periksa_lab.tgl_periksa) as bulan,count(periksa_lab.kd_jenis_prw) as jumlah from periksa_lab where periksa_lab.tgl_periksa between ? and ? "+
                "group by periksa_lab.kd_jenis_prw,month(periksa_lab.tgl_periksa)"
            );
            try {
                ps.setString(1,tahun+"-01-01");
                ps.setString(2,tahun+"-12-31");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"Kode\":\"").append(String.valueOf(rs.getString("kd_jenis_prw")).replace("\\","\\\\").replace("\"","\\\"")).append("\",\"Bulan\":\"").append(rs.getString("bulan")).append("\",\"Jumlah\":\"").append(rs.getString("jumlah")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
                berhasil=false;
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
            fileWriter.write(",\"periksa\":["+iyembuilder+"]");
            iyembuilder = new StringBuilder();
            ps=koneksi.prepareStatement(
                "select detail_periksa_lab.id_template,month(detail_periksa_lab.tgl_periksa) as bulan,count(detail_periksa_lab.id_template) as jumlah from detail_periksa_lab "+
                "where detail_periksa_lab.tgl_periksa between ? and ? group by detail_periksa_lab.id_template,month(detail_periksa_lab.tgl_periksa)"
            );
            try {
                ps.setString(1,tahun+"-01-01");
                ps.setString(2,tahun+"-12-31");
                rs=ps.executeQuery();
                while(rs.next()){
                    iyembuilder.append("{\"IdTemplate\":\"").append(rs.getString("id_template")).append("\",\"Bulan\":\"").append(rs.getString("bulan")).append("\",\"Jumlah\":\"").append(rs.getString("jumlah")).append("\"},");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
                berhasil=false;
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
            fileWriter.write(",\"detail\":["+iyembuilder+"]}");
            fileWriter.flush();
            iyembuilder=null;
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
            berhasil=false;
        }finally{
            if (fileWriter != null) try { fileWriter.close(); } catch (Exception e) {}
            if(berhasil==false){
                file.delete();
            }
        }
    }

    private void tampil(){
        try{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            berhasil=true;
            tahun=ThnCari.getSelectedItem().toString();
            if((new File("./cache/rekaplabpertahun"+tahun+".iyem").exists()==false)||(Valid.minutesOld("./cache/rekaplabpertahun"+tahun+".iyem")>60)){
                unduhData();
            }

            Valid.tabelKosong(tabMode);
            rekap.clear();
            nama.clear();
            template.clear();
            rekapdetail.clear();
            namadetail.clear();
            myObj = new FileReader("./cache/rekaplabpertahun"+tahun+".iyem");
            root = mapper.readTree(myObj);
            myObj.close();
            response = root.path("master");
            if(response.isArray()){
                for(JsonNode list:response){
                    if(TCari.getText().trim().equals("")||list.path("Nama").asText().toLowerCase().contains(TCari.getText().trim().toLowerCase())){
                        rekap.put(list.path("Kode").asText().toLowerCase(),new int[13]);
                        nama.put(list.path("Kode").asText().toLowerCase(),list.path("Kode").asText()+" "+list.path("Nama").asText());
                        template.put(list.path("Kode").asText().toLowerCase(),new ArrayList<>());
                    }
                }
            }else{
                berhasil=false;
            }
            response = root.path("template");
            if(response.isArray()){
                for(JsonNode list:response){
                    if(template.get(list.path("Kode").asText().toLowerCase())!=null){
                        template.get(list.path("Kode").asText().toLowerCase()).add(list.path("IdTemplate").asText());
                        rekapdetail.put(list.path("IdTemplate").asText(),new int[13]);
                        namadetail.put(list.path("IdTemplate").asText(),list.path("Pemeriksaan").asText());
                    }
                }
            }else{
                berhasil=false;
            }
            response = root.path("periksa");
            if(response.isArray()){
                for(JsonNode list:response){
                    data=rekap.get(list.path("Kode").asText().toLowerCase());
                    if(data!=null){
                        data[list.path("Bulan").asInt()]=data[list.path("Bulan").asInt()]+list.path("Jumlah").asInt();
                        data[0]=data[0]+list.path("Jumlah").asInt();
                    }
                }
            }else{
                berhasil=false;
            }
            response = root.path("detail");
            if(response.isArray()){
                for(JsonNode list:response){
                    data=rekapdetail.get(list.path("IdTemplate").asText());
                    if(data!=null){
                        data[list.path("Bulan").asInt()]=list.path("Jumlah").asInt();
                        data[0]=data[0]+list.path("Jumlah").asInt();
                    }
                }
            }else{
                berhasil=false;
            }

            i=1;
            for(String kode:rekap.keySet()){
                tampilBaris(i+"",nama.get(kode),rekap.get(kode));
                for(String id:template.get(kode)){
                    tampilBaris("","    "+namadetail.get(id),rekapdetail.get(id));
                }
                i++;
            }
        }catch(Exception e){
            System.out.println("Notif : "+e);
            berhasil=false;
        }finally{
            if (myObj != null) try { myObj.close(); } catch (Exception e) {}
            if(berhasil==false){
                new File("./cache/rekaplabpertahun"+tahun+".iyem").delete();
            }
            response = null;
            root = null;
            this.setCursor(Cursor.getDefaultCursor());
        }
    }

    private void tampilBaris(String nomor,String nama,int[] data){
        baris=new Object[15];
        baris[0]=nomor;
        baris[1]=nama;
        for(bulan=1;bulan<=12;bulan++){
            baris[bulan+1]=data[bulan]+"";
        }
        baris[14]=data[0]+"";
        tabMode.addRow(baris);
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
