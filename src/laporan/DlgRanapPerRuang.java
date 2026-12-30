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
public final class DlgRanapPerRuang extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private int i=0,jmlpasien=0,ttljmlpasien=0,jmlhari=0,ttljmlhari=0;
    private DlgCariCaraBayar penjab;
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgRanapPerRuang(java.awt.Frame parent, boolean modal) {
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
        tabMode=new DefaultTableModel(null,new String[]{"No.","Ruangan","Jumlah Pasien","Hari Perawatan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal.setModel(tabMode);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(450);
            }else if(i==2){
                column.setPreferredWidth(90);
            }else if(i==3){
                column.setPreferredWidth(90);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new String[]{"No.","Ruangan","Jumlah Pasien","Hari Perawatan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal2.setModel(tabMode2);
        //tbBangsal2.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal2.getBackground()));
        tbBangsal2.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbBangsal2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(450);
            }else if(i==2){
                column.setPreferredWidth(90);
            }else if(i==3){
                column.setPreferredWidth(90);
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
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new widget.TabPane();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        Scroll2 = new widget.ScrollPane();
        tbBangsal2 = new widget.Table();
        panelGlass5 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelisi4 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        label17 = new widget.Label();
        kdpenjab = new widget.TextBox();
        nmpenjab = new widget.TextBox();
        BtnSeek2 = new widget.Button();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Laporan Rawat Inap Per Ruang ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(255, 255, 253));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 246, 236)));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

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

        TabRawat.addTab("Berdasar Tanggal Masuk", Scroll);

        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbBangsal2.setName("tbBangsal2"); // NOI18N
        tbBangsal2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbBangsal2MouseClicked(evt);
            }
        });
        tbBangsal2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbBangsal2KeyPressed(evt);
            }
        });
        Scroll2.setViewportView(tbBangsal2);

        TabRawat.addTab("Berdasar Tanggal Keluar", Scroll2);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass5.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(290, 23));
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

        panelisi4.setName("panelisi4"); // NOI18N
        panelisi4.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(55, 23));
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

        label17.setText("Cara Bayar :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(75, 23));
        panelisi4.add(label17);

        kdpenjab.setName("kdpenjab"); // NOI18N
        kdpenjab.setPreferredSize(new java.awt.Dimension(70, 23));
        kdpenjab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                kdpenjabKeyPressed(evt);
            }
        });
        panelisi4.add(kdpenjab);

        nmpenjab.setEditable(false);
        nmpenjab.setName("nmpenjab"); // NOI18N
        nmpenjab.setPreferredSize(new java.awt.Dimension(199, 23));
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
        if(ceksukses==false){
            if(TabRawat.getSelectedIndex()==0){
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
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN RAWAT INAP PER RUANG<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hari Perawatan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("LaporanRawatInapPerRuang.html");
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
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN RAWAT INAP PER RUANG<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hari Perawatan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("LaporanRawatInapPerRuang.wps");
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
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN RAWAT INAP PER RUANG<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hari Perawatan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("LaporanRawatInapPerRuang.xls");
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
                                    "\"No.\";\"Ruangan\";\"Jumlah Pasien\";\"Hari Perawatan\"\n"
                                );
                                for(i=0;i<tabMode.getRowCount();i++){
                                    htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\"\n");
                                }
                                f = new File("LaporanRawatInapPerRuang.csv");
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
                                if(nmpenjab.getText().equals("")){
                                    param.put("ruang","SEMUA CARA BAYAR");
                                }else{
                                    param.put("ruang",nmpenjab.getText().toUpperCase());
                                }
                                param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem());
                                param.put("tanggal",Tgl2.getDate());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                StringBuilder iyemcetak = new StringBuilder();
                                for(int r=0;r<tabMode.getRowCount();r++){
                                    if(!tbBangsal.getValueAt(r,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(r,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(r,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(r,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(r,3).toString())).append("\"").
                                                    append("},");
                                    }
                                }

                                Valid.MyReportjson("rptRanapPerRuang.jasper","report","::[ Laporan Rawat Inap Per Ruang ]::",iyemcetak,param);
                                iyemcetak=null;

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }
                this.setCursor(Cursor.getDefaultCursor());
            }else if(TabRawat.getSelectedIndex()==1){
                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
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
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN RAWAT INAP PER RUANG<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hari Perawatan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("LaporanRawatInapPerRuang.html");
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
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN RAWAT INAP PER RUANG<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hari Perawatan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("LaporanRawatInapPerRuang.wps");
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
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN RAWAT INAP PER RUANG<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Ruangan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jumlah Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Hari Perawatan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbBangsal2.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='100%' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("LaporanRawatInapPerRuang.xls");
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
                                    "\"No.\";\"Ruangan\";\"Jumlah Pasien\";\"Hari Perawatan\"\n"
                                );
                                for(i=0;i<tabMode2.getRowCount();i++){
                                    htmlContent.append("\"").append(tbBangsal2.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal2.getValueAt(i,3).toString()).append("\"\n");
                                }
                                f = new File("LaporanRawatInapPerRuang.csv");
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
                                if(nmpenjab.getText().equals("")){
                                    param.put("ruang","SEMUA CARA BAYAR");
                                }else{
                                    param.put("ruang",nmpenjab.getText().toUpperCase());
                                }
                                param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem());
                                param.put("tanggal",Tgl2.getDate());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                StringBuilder iyemcetak = new StringBuilder();
                                for(int r=0;r<tabMode2.getRowCount();r++){
                                    if(!tbBangsal.getValueAt(r,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode2.getValueAt(r,3).toString())).append("\"").
                                                    append("},");
                                    }
                                }

                                Valid.MyReportjson("rptRanapPerRuang.jasper","report","::[ Laporan Rawat Inap Per Ruang ]::",iyemcetak,param);
                                iyemcetak=null;

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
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
        if(TabRawat.getSelectedIndex()==0){
            runBackground(() ->tampil());
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampil2());
        }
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

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
           TCari.setText("");
           kdpenjab.setText("");
           nmpenjab.setText("");
           if(TabRawat.getSelectedIndex()==0){
               runBackground(() ->tampil());
           }else if(TabRawat.getSelectedIndex()==1){
               runBackground(() ->tampil2());
           }
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==0){
            runBackground(() ->tampil());
        }else if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampil2());
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void tbBangsal2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbBangsal2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbBangsal2MouseClicked

    private void tbBangsal2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbBangsal2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbBangsal2KeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void kdpenjabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_kdpenjabKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?", nmpenjab,kdpenjab.getText());
        }else if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?", nmpenjab,kdpenjab.getText());
            BtnAll.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?", nmpenjab,kdpenjab.getText());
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
                        if(TabRawat.getSelectedIndex()==0){
                            runBackground(() ->tampil());
                        }else if(TabRawat.getSelectedIndex()==1){
                            runBackground(() ->tampil2());
                        }
                    }                        
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        if(TabRawat.getSelectedIndex()==0){
                            runBackground(() ->tampil());
                        }else if(TabRawat.getSelectedIndex()==1){
                            runBackground(() ->tampil2());
                        }
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        if(TabRawat.getSelectedIndex()==0){
                            runBackground(() ->tampil());
                        }else if(TabRawat.getSelectedIndex()==1){
                            runBackground(() ->tampil2());
                        }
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
            DlgRanapPerRuang dialog = new DlgRanapPerRuang(new javax.swing.JFrame(), true);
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
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.TextBox TCari;
    private widget.TextBox TKd;
    private widget.TabPane TabRawat;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.TextBox kdpenjab;
    private widget.Label label11;
    private widget.Label label17;
    private widget.Label label18;
    private widget.TextBox nmpenjab;
    private widget.panelisi panelGlass5;
    private widget.panelisi panelisi4;
    private widget.Table tbBangsal;
    private widget.Table tbBangsal2;
    // End of variables declaration//GEN-END:variables

    private void tampil(){        
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement("select * from bangsal where bangsal.status='1' and bangsal.kd_bangsal like ? "+
                    "or bangsal.status='1' and bangsal.nm_bangsal like ? order by bangsal.kd_bangsal");
            try {
                ps.setString(1,"%"+TCari.getText().trim()+"%");
                ps.setString(2,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;
                ttljmlhari=0;
                ttljmlpasien=0;
                while(rs.next()){
                    jmlpasien=0;
                    ps2=koneksi.prepareStatement(
                        "select count(distinct reg_periksa.no_rawat) from reg_periksa inner join kamar_inap inner join kamar "+
                        "on reg_periksa.no_rawat=kamar_inap.no_rawat and kamar_inap.kd_kamar=kamar.kd_kamar  "+
                        "where reg_periksa.status_lanjut='Ranap' and reg_periksa.tgl_registrasi between ? and ? "+
                        "and kamar.kd_bangsal=? and reg_periksa.kd_pj like ?");
                    try {
                        ps2.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps2.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps2.setString(3,rs.getString(1));
                        ps2.setString(4,"%"+kdpenjab.getText().trim()+"%");
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            jmlpasien=rs2.getInt(1);
                            ttljmlpasien=ttljmlpasien+rs2.getInt(1);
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
                    
                    jmlhari=0;
                    ps2=koneksi.prepareStatement(
                        "select sum(kamar_inap.lama) from reg_periksa inner join kamar_inap inner join kamar "+
                        "on reg_periksa.no_rawat=kamar_inap.no_rawat and kamar_inap.kd_kamar=kamar.kd_kamar  "+
                        "where reg_periksa.status_lanjut='Ranap' and reg_periksa.tgl_registrasi between ? and ? "+
                        "and kamar.kd_bangsal=? and reg_periksa.kd_pj like ?");
                    try {
                        ps2.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps2.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps2.setString(3,rs.getString(1));
                        ps2.setString(4,"%"+kdpenjab.getText().trim()+"%");
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            jmlhari=rs2.getInt(1);
                            ttljmlhari=ttljmlhari+rs2.getInt(1);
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
                    if(jmlpasien>0){
                        tabMode.addRow(new Object[]{
                            i,rs.getString(2),jmlpasien,jmlhari
                        });
                        i++;
                    }                        
                }
                if(ttljmlhari>0){
                    tabMode.addRow(new Object[]{
                        "","Jumlah",ttljmlpasien,ttljmlhari
                    });
                    i++;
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
    }

    private void tampil2(){        
        Valid.tabelKosong(tabMode2);
        try{
            ps=koneksi.prepareStatement("select * from bangsal where bangsal.status='1' and bangsal.kd_bangsal like ? "+
                    "or bangsal.status='1' and bangsal.nm_bangsal like ? order by bangsal.kd_bangsal");
            try {
                ps.setString(1,"%"+TCari.getText().trim()+"%");
                ps.setString(2,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;
                ttljmlhari=0;
                ttljmlpasien=0;
                while(rs.next()){
                    jmlpasien=0;
                    ps2=koneksi.prepareStatement(
                        "select count(distinct reg_periksa.no_rawat) from reg_periksa inner join kamar_inap inner join kamar "+
                        "on reg_periksa.no_rawat=kamar_inap.no_rawat and kamar_inap.kd_kamar=kamar.kd_kamar  "+
                        "where kamar_inap.stts_pulang<>'Pindah Kamar' and kamar_inap.tgl_keluar between ? and ? "+
                        "and kamar.kd_bangsal=? and reg_periksa.kd_pj like ?");
                    try {
                        ps2.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps2.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps2.setString(3,rs.getString(1));
                        ps2.setString(4,"%"+kdpenjab.getText().trim()+"%");
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            jmlpasien=rs2.getInt(1);
                            ttljmlpasien=ttljmlpasien+rs2.getInt(1);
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
                    
                    jmlhari=0;
                    ps2=koneksi.prepareStatement(
                        "select sum(kamar_inap.lama) from reg_periksa inner join kamar_inap inner join kamar "+
                        "on reg_periksa.no_rawat=kamar_inap.no_rawat and kamar_inap.kd_kamar=kamar.kd_kamar  "+
                        "where kamar_inap.stts_pulang<>'Pindah Kamar' and kamar_inap.tgl_keluar between ? and ? "+
                        "and kamar.kd_bangsal=? and reg_periksa.kd_pj like ?");
                    try {
                        ps2.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                        ps2.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                        ps2.setString(3,rs.getString(1));
                        ps2.setString(4,"%"+kdpenjab.getText().trim()+"%");
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            jmlhari=rs2.getInt(1);
                            ttljmlhari=ttljmlhari+rs2.getInt(1);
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
                    if(jmlpasien>0){
                        tabMode2.addRow(new Object[]{
                            i,rs.getString(2),jmlpasien,jmlhari
                        });
                        i++;
                    }                        
                }
                if(ttljmlhari>0){
                    tabMode2.addRow(new Object[]{
                        "","Jumlah",ttljmlpasien,ttljmlhari
                    });
                    i++;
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
    }
    
    private void getData() {
        int row=tbBangsal.getSelectedRow();
        if(row!= -1){
            TKd.setText(tabMode.getValueAt(row,0).toString());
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
