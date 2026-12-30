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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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

/**
 *
 * @author perpustakaan
 */
public final class DlgRl34 extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private PreparedStatement ps,psrujukanrs,psrujukanbidan,psrujukanpuskesmas,
            psrujukansemua,psrujukanmati,psnonrujukmati,
            psnonrujuktotal,psdirujuk;
    private ResultSet rs,rsrujukanrs,rsrujukanbidan,rsrujukanpuskesmas,
            rsrujukansemua,rsrujukanmati,rsnonrujukmati,
            rsnonrujuktotal,rsdirujuk;
    private int i=0,rujukrs=0,rujukbidan=0,rujukpuskesmas=0,rujuksemua=0,
            rujukmati,nonrujukmati,nonrujuktotal,dirujuk;   
    
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgRl34(java.awt.Frame parent, boolean modal) {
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

        Object[] rowRwJlDr={"No.","Jenis Kegiatan","Rujukan RS","Rujukan Bidan","Rujukan Puskesmas",
                            "Rujukan Faskes Lain","Rujukan Jml Hidup","Rujukan Jml Mati","Rujukan Jml Total",
                            "Non Rjk Jml Hidup","Non Rjk Jml Mati","Non Rjk Jml Ttl","Dirujuk"};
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
                column.setPreferredWidth(25);
            }else if(i==1){
                column.setPreferredWidth(250);
            }else{
                column.setPreferredWidth(110);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ RL 3.4 Kegiatan Kebidanan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
                                                append("<font size='2' face='Tahoma'>FORMULIR RL 3.4<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Kegiatan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan RS</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Bidan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Puskesmas</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Faskes Lain</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Hidup</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Mati</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Total</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Hidup</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Mati</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Ttl</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dirujuk</b></td>").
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

                            f = new File("FormulirRL34.html");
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
                                                append("<font size='2' face='Tahoma'>FORMULIR RL 3.4<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Kegiatan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan RS</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Bidan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Puskesmas</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Faskes Lain</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Hidup</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Mati</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Total</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Hidup</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Mati</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Ttl</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dirujuk</b></td>").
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

                            f = new File("FormulirRL34.wps");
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
                                                append("<font size='2' face='Tahoma'>FORMULIR RL 3.4<br><br></font>").
                                            append("</td>").
                                        append("</tr>").
                                        append("<tr class='isi'>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Kegiatan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan RS</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Bidan</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Puskesmas</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Faskes Lain</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Hidup</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Mati</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rujukan Jml Total</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Hidup</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Mati</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Non Rjk Jml Ttl</b></td>").
                                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dirujuk</b></td>").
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

                            f = new File("FormulirRL34.xls");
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
                                "\"No.\";\"Jenis Kegiatan\";\"Rujukan RS\";\"Rujukan Bidan\";\"Rujukan Puskesmas\";\"Rujukan Faskes Lain\";\"Rujukan Jml Hidup\";\"Rujukan Jml Mati\";\"Rujukan Jml Total\";\"Non Rjk Jml Hidup\";\"Non Rjk Jml Mati\";\"Non Rjk Jml Ttl\";\"Dirujuk\"\n"
                            );
                            for(i=0;i<tabMode.getRowCount();i++){
                                htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal.getValueAt(i,8).toString()).append("\";\"").append(tbBangsal.getValueAt(i,9).toString()).append("\";\"").append(tbBangsal.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal.getValueAt(i,11).toString()).append("\";\"").append(tbBangsal.getValueAt(i,12).toString()).append("\"\n");
                            }
                            f = new File("FormulirRL34.csv");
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
                            param.put("tanggal",Tgl2.getDate());
                            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                            StringBuilder iyemcetak = new StringBuilder();
                            for(int r=0;r<tabMode.getRowCount();r++){
                                if(!tbBangsal.getValueAt(r,0).toString().contains(">>")){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(r,0).toString())).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(r,2).toString())).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(r,3).toString())).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabMode.getValueAt(r,4).toString())).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabMode.getValueAt(r,5).toString())).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabMode.getValueAt(r,6).toString())).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabMode.getValueAt(r,7).toString())).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabMode.getValueAt(r,8).toString())).append("\",").
                                                    append("\"temp10\":\"0\",").
                                                    append("\"temp11\":\"0\",").
                                                    append("\"temp12\":\"0\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabMode.getValueAt(r,9).toString())).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabMode.getValueAt(r,10).toString())).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabMode.getValueAt(r,11).toString())).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabMode.getValueAt(r,12).toString())).append("\"").
                                                append("},");
                                }
                            }

                            Valid.MyReportjson("rptRl34.jasper","report","::[ Formulir RL 3.4 ]::",iyemcetak,param);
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
            runBackground(() ->tampil());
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
           runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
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
            DlgRl34 dialog = new DlgRl34(new javax.swing.JFrame(), true);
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
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.Table tbBangsal;
    // End of variables declaration//GEN-END:variables

    private void tampil(){  
        try {
            Valid.tabelKosong(tabMode);   
            ps=koneksi.prepareStatement("select paket_operasi.kode_paket,paket_operasi.nm_perawatan from paket_operasi where paket_operasi.kategori='Kebidanan' "+(TCari.getText().trim().equals("")?"":"and paket_operasi.nm_perawatan like ? ")+" order by paket_operasi.nm_perawatan"); 
            try{
                if(!TCari.getText().trim().equals("")){
                    ps.setString(1,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                i=1;
                while(rs.next()){
                    psrujukanrs=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi inner join rujuk_masuk on rujuk_masuk.no_rawat=operasi.no_rawat where operasi.kode_paket=? "+
                        "and operasi.tgl_operasi between ? and ? and (rujuk_masuk.perujuk like '%rs%' or rujuk_masuk.perujuk like '%rumah sakit%') "
                    );
                    try{
                        psrujukanrs.setString(1,rs.getString("kode_paket"));
                        psrujukanrs.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psrujukanrs.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsrujukanrs=psrujukanrs.executeQuery();
                        rujukrs=0;
                        if(rsrujukanrs.next()){
                            rujukrs=rsrujukanrs.getInt(1);
                        }
                    } catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsrujukanrs!=null){
                            rsrujukanrs.close();
                        }
                        if(psrujukanrs!=null){
                            psrujukanrs.close();
                        }
                    }

                    psrujukanbidan=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi inner join rujuk_masuk on rujuk_masuk.no_rawat=operasi.no_rawat where operasi.kode_paket=? "+
                        "and operasi.tgl_operasi between ? and ? and (rujuk_masuk.perujuk like '%bidan%' or rujuk_masuk.perujuk like '%Amd.Keb%') "
                    );
                    try{
                        psrujukanbidan.setString(1,rs.getString("kode_paket"));
                        psrujukanbidan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psrujukanbidan.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsrujukanbidan=psrujukanbidan.executeQuery();
                        rujukbidan=0;
                        if(rsrujukanbidan.next()){
                            rujukbidan=rsrujukanbidan.getInt(1);
                        }
                    } catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsrujukanbidan!=null){
                            rsrujukanbidan.close();
                        }
                        if(psrujukanbidan!=null){
                            psrujukanbidan.close();
                        }
                    }   

                    psrujukanpuskesmas=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi inner join rujuk_masuk on rujuk_masuk.no_rawat=operasi.no_rawat where operasi.kode_paket=? and rujuk_masuk.perujuk like '%puskesmas%' and operasi.tgl_operasi between ? and ? "
                    );
                    try{
                        psrujukanpuskesmas.setString(1,rs.getString("kode_paket"));
                        psrujukanpuskesmas.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psrujukanpuskesmas.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsrujukanpuskesmas=psrujukanpuskesmas.executeQuery();
                        rujukpuskesmas=0;
                        if(rsrujukanpuskesmas.next()){
                            rujukpuskesmas=rsrujukanpuskesmas.getInt(1);
                        }
                    } catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsrujukanpuskesmas!=null){
                            rsrujukanpuskesmas.close();
                        }
                        if(psrujukanpuskesmas!=null){
                            psrujukanpuskesmas.close();
                        }
                    }   

                    psrujukansemua=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi inner join rujuk_masuk on rujuk_masuk.no_rawat=operasi.no_rawat where operasi.kode_paket=? and operasi.tgl_operasi between ? and ? "
                    );
                    try{
                        psrujukansemua.setString(1,rs.getString("kode_paket"));
                        psrujukansemua.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psrujukansemua.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsrujukansemua=psrujukansemua.executeQuery();
                        rujuksemua=0;
                        if(rsrujukansemua.next()){
                            rujuksemua=rsrujukansemua.getInt(1);
                        }
                    } catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsrujukansemua!=null){
                            rsrujukansemua.close();
                        }
                        if(psrujukansemua!=null){
                            psrujukansemua.close();
                        }
                    } 

                    psrujukanmati=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi inner join rujuk_masuk on rujuk_masuk.no_rawat=operasi.no_rawat inner join reg_periksa on rujuk_masuk.no_rawat=reg_periksa.no_rawat "+
                        "inner join pasien_mati on reg_periksa.no_rkm_medis=pasien_mati.no_rkm_medis where operasi.kode_paket=? and operasi.tgl_operasi between ? and ?"
                    );
                    try{
                        psrujukanmati.setString(1,rs.getString("kode_paket"));
                        psrujukanmati.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psrujukanmati.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsrujukanmati=psrujukanmati.executeQuery();
                        rujukmati=0;
                        if(rsrujukanmati.next()){
                            rujukmati=rsrujukanmati.getInt(1);
                        }
                    } catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsrujukanmati!=null){
                            rsrujukanmati.close();
                        }
                        if(psrujukanmati!=null){
                            psrujukanmati.close();
                        }
                    } 

                    psnonrujuktotal=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi where operasi.no_rawat not in(select rujuk_masuk.no_rawat from rujuk_masuk) and operasi.kode_paket=? and operasi.tgl_operasi between ? and ? "
                    );
                    try{
                        psnonrujuktotal.setString(1,rs.getString("kode_paket"));
                        psnonrujuktotal.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psnonrujuktotal.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsnonrujuktotal=psnonrujuktotal.executeQuery();
                        nonrujuktotal=0;
                        if(rsnonrujuktotal.next()){
                            nonrujuktotal=rsnonrujuktotal.getInt(1);
                        }
                    }catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsnonrujuktotal!=null){
                            rsnonrujuktotal.close();
                        }
                        if(psnonrujuktotal!=null){
                            psnonrujuktotal.close();
                        }
                    } 
                        
                    psnonrujukmati=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi inner join reg_periksa on operasi.no_rawat=reg_periksa.no_rawat "+
                        "inner join pasien_mati on reg_periksa.no_rkm_medis=pasien_mati.no_rkm_medis where operasi.no_rawat not in(select rujuk_masuk.no_rawat from rujuk_masuk) "+
                        "and operasi.kode_paket=? and operasi.tgl_operasi between ? and ? "
                    );
                    try{
                        psnonrujukmati.setString(1,rs.getString("kode_paket"));
                        psnonrujukmati.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psnonrujukmati.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsnonrujukmati=psnonrujukmati.executeQuery();
                        nonrujukmati=0;
                        if(rsnonrujukmati.next()){
                            nonrujukmati=rsnonrujukmati.getInt(1);
                        }
                    }catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsnonrujukmati!=null){
                            rsnonrujukmati.close();
                        }
                        if(psnonrujukmati!=null){
                            psnonrujukmati.close();
                        }
                    }   

                    psdirujuk=koneksi.prepareStatement(
                        "select count(operasi.kode_paket) from operasi inner join rujuk on rujuk.no_rawat=operasi.no_rawat where operasi.kode_paket=? and operasi.tgl_operasi between ? and ? "
                    );
                    
                    try{
                        psdirujuk.setString(1,rs.getString("kode_paket"));
                        psdirujuk.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" 00:00:00.0");
                        psdirujuk.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"")+" 23:59:59.0");
                        rsdirujuk=psdirujuk.executeQuery();
                        dirujuk=0;
                        if(rsdirujuk.next()){
                            dirujuk=rsdirujuk.getInt(1);
                        }
                    } catch (Exception e) {
                        System.out.println(e);
                    } finally{
                        if(rsdirujuk!=null){
                            rsdirujuk.close();
                        }
                        if(psdirujuk!=null){
                            psdirujuk.close();
                        }
                    } 

                    tabMode.addRow(new Object[]{
                        i,rs.getString("nm_perawatan"),rujukrs,rujukbidan,rujukpuskesmas,
                        (rujuksemua-rujukrs-rujukbidan-rujukpuskesmas),(rujuksemua-rujukmati),rujukmati,
                        rujuksemua,(nonrujuktotal-nonrujukmati),nonrujukmati,nonrujuktotal,dirujuk
                    });
                    i++;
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
        } catch (Exception e) {
            System.out.println(e);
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
