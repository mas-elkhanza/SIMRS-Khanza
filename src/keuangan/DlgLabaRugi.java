package keuangan;
import fungsi.WarnaTable;
import fungsi.koneksiDB;
import fungsi.validasi;
import fungsi.akses;
import fungsi.cachelogo;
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
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class DlgLabaRugi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2,tabMode3;
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private String[] kodeakun,namaakun,tipeakun,balanceakun,levelakun,indukakun;
    private double[] saldoperiode,saldotahun;
    private double pendapatan=0,biaya=0,labatahun=0,modal=0,aktiva=0,pasiva=0;
    private int jumlah;
    private Connection koneksi=koneksiDB.condb();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form DlgLabaRugi
     * @param parent
     * @param modal */
    public DlgLabaRugi(java.awt.Frame parent, boolean modal) {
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
        
        tabMode=new DefaultTableModel(null,new Object[]{"","","",""}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Table1.setModel(tabMode);

        Table1.setPreferredScrollableViewportSize(new Dimension(800,800));
        Table1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 4; i++) {
            TableColumn column = Table1.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(80);
            }else if(i==1){
                column.setPreferredWidth(650);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        Table1.setDefaultRenderer(Object.class, new WarnaTable());       
     
        tabMode2=new DefaultTableModel(null,new Object[]{"","","",""}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Table2.setModel(tabMode2);

        Table2.setPreferredScrollableViewportSize(new Dimension(800,800));
        Table2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 4; i++) {
            TableColumn column = Table2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(80);
            }else if(i==1){
                column.setPreferredWidth(650);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        Table2.setDefaultRenderer(Object.class, new WarnaTable());  
        
        tabMode3=new DefaultTableModel(null,new Object[]{"","","",""}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        Table3.setModel(tabMode3);

        Table3.setPreferredScrollableViewportSize(new Dimension(800,800));
        Table3.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 4; i++) {
            TableColumn column = Table3.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(80);
            }else if(i==1){
                column.setPreferredWidth(650);
            }else if(i==2){
                column.setPreferredWidth(140);
            }else if(i==3){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }
        }
        Table3.setDefaultRenderer(Object.class, new WarnaTable());  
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
        Popup = new widget.PopupMenu();
        RiwayatTransaksi = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        panelisi1 = new widget.panelisi();
        label11 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        BtnCari = new widget.Button();
        label12 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        Table1 = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        scrollPane2 = new widget.ScrollPane();
        Table2 = new widget.Table();
        internalFrame4 = new widget.InternalFrame();
        scrollPane3 = new widget.ScrollPane();
        Table3 = new widget.Table();


        Popup.setName("Popup"); // NOI18N

        RiwayatTransaksi.setBackground(new java.awt.Color(255, 255, 254));
        RiwayatTransaksi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        RiwayatTransaksi.setForeground(java.awt.Color.darkGray);
        RiwayatTransaksi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        RiwayatTransaksi.setText("Tampilkan Riwayat Transaksi");
        RiwayatTransaksi.setName("RiwayatTransaksi"); // NOI18N
        RiwayatTransaksi.setPreferredSize(new java.awt.Dimension(220, 25));
        RiwayatTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RiwayatTransaksiActionPerformed(evt);
            }
        });
        Popup.add(RiwayatTransaksi);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Neraca Laba Rugi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal Transaksi :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(105, 23));
        panelisi1.add(label11);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(100, 23));
        panelisi1.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(30, 23));
        panelisi1.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(100, 23));
        panelisi1.add(Tgl2);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('1');
        BtnCari.setToolTipText("Alt+1");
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
        panelisi1.add(BtnCari);

        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(85, 23));
        panelisi1.add(label12);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('P');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+P");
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
        panelisi1.add(BtnPrint);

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
        panelisi1.add(BtnKeluar);

        internalFrame1.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(255, 255, 253));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 246, 236)));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N

        internalFrame2.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        Table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        Table1.setComponentPopupMenu(Popup);
        Table1.setName("Table1"); // NOI18N
        scrollPane1.setViewportView(Table1);

        internalFrame2.add(scrollPane1, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Laba Rugi", internalFrame2);

        internalFrame3.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane2.setName("scrollPane2"); // NOI18N
        scrollPane2.setOpaque(true);

        Table2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        Table2.setComponentPopupMenu(Popup);
        Table2.setName("Table2"); // NOI18N
        scrollPane2.setViewportView(Table2);

        internalFrame3.add(scrollPane2, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Perubahan Modal", internalFrame3);

        internalFrame4.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame4.setBorder(null);
        internalFrame4.setName("internalFrame4"); // NOI18N
        internalFrame4.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane3.setName("scrollPane3"); // NOI18N
        scrollPane3.setOpaque(true);

        Table3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        Table3.setComponentPopupMenu(Popup);
        Table3.setName("Table3"); // NOI18N
        scrollPane3.setViewportView(Table3);

        internalFrame4.add(scrollPane3, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Neraca", internalFrame4);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            Tgl1.requestFocus();
        }else if(ceksukses){
            JOptionPane.showMessageDialog(null,"Maaf, data masih dimuat. Silahkan tunggu sampai selesai...!!!!");
        }else{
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
                                        append("<td valign='top' colspan='3' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>LAPORAN KEUANGAN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,2).toString()).append("</td>").
                                        append("</tr>");
                        }
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,2).toString()).append("</td>").
                                        append("</tr>");
                        }
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,2).toString()).append("</td>").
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

                        f = new File("LaporanKeuangan.html");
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
                                        append("<td valign='top' colspan='3' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>LAPORAN KEUANGAN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,2).toString()).append("</td>").
                                        append("</tr>");
                        }
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,2).toString()).append("</td>").
                                        append("</tr>");
                        }
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,2).toString()).append("</td>").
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

                        f = new File("LaporanKeuangan.wps");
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
                                        append("<td valign='top' colspan='3' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>LAPORAN KEUANGAN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b></b></td>").
                                    append("</tr>");
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode.getValueAt(i,2).toString()).append("</td>").
                                        append("</tr>");
                        }
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode2.getValueAt(i,2).toString()).append("</td>").
                                        append("</tr>");
                        }
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tabMode3.getValueAt(i,2).toString()).append("</td>").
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

                        f = new File("LaporanKeuangan.xls");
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
                            "\"\";\"\";\"\"\n"
                        );
                        for (int i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append("\"").append(tabMode.getValueAt(i,0).toString()).append("\";\"").append(tabMode.getValueAt(i,1).toString()).append("\";\"").append(tabMode.getValueAt(i,2).toString()).append("\"\n");
                        }
                        for (int i = 0; i < tabMode2.getRowCount(); i++) {
                            htmlContent.append("\"").append(tabMode2.getValueAt(i,0).toString()).append("\";\"").append(tabMode2.getValueAt(i,1).toString()).append("\";\"").append(tabMode2.getValueAt(i,2).toString()).append("\"\n");
                        }
                        for (int i = 0; i < tabMode3.getRowCount(); i++) {
                            htmlContent.append("\"").append(tabMode3.getValueAt(i,0).toString()).append("\";\"").append(tabMode3.getValueAt(i,1).toString()).append("\";\"").append(tabMode3.getValueAt(i,2).toString()).append("\"\n");
                        }
                        f = new File("LaporanKeuangan.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":

                        StringBuilder iyemcetak = new StringBuilder();
                        int row=tabMode.getRowCount();
                        for(int i=0;i<row;i++){
                            iyemcetak.append("{").
                                            append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(i,0).toString())).append("\",").
                                            append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(i,1).toString())).append("\",").
                                            append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(i,2).toString())).append("\"").
                                        append("},");
                        }
                        int row2=tabMode2.getRowCount();
                        for(int i=0;i<row2;i++){
                            iyemcetak.append("{").
                                            append("\"temp1\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,0).toString())).append("\",").
                                            append("\"temp2\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,1).toString())).append("\",").
                                            append("\"temp3\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,2).toString())).append("\"").
                                        append("},");
                        }
                        int row3=tabMode3.getRowCount();
                        for(int i=0;i<row3;i++){
                            iyemcetak.append("{").
                                            append("\"temp1\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,0).toString())).append("\",").
                                            append("\"temp2\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,1).toString())).append("\",").
                                            append("\"temp3\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,2).toString())).append("\"").
                                        append("},");
                        }

                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",cachelogo.getLogo());
                        Valid.MyReportjson("rptLabaRugi.jasper","report","::[ Laporan Keuangan ]::",iyemcetak,param);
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
            Valid.pindah(evt,Tgl2,BtnKeluar);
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
        runBackground(() ->prosesCari());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, Tgl2, BtnPrint);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->prosesCari());
    }//GEN-LAST:event_formWindowOpened

    private void RiwayatTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RiwayatTransaksiActionPerformed
        int lebar=internalFrame1.getWidth()-20;
        int tinggi=internalFrame1.getHeight()-20;
        JTable tabel=Table1;
        if(TabRawat.getSelectedIndex()==1){
            tabel=Table2;
        }else if(TabRawat.getSelectedIndex()==2){
            tabel=Table3;
        }
        if((tabel.getSelectedRow()>-1)&&(!tabel.getValueAt(tabel.getSelectedRow(),3).toString().equals(""))){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            KeuanganBubes form=new KeuanganBubes(null,false);
            form.isCek();
            form.setSize(lebar,tinggi);
            form.setLocationRelativeTo(internalFrame1);
            form.setRiwayatTransaksi(tabel.getValueAt(tabel.getSelectedRow(),3).toString());
            form.setVisible(true);
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, pilih dulu data yang mau ditampilkan riwayat transaksinya.\nKlik data pada table untuk memilih...!!!!");
        }
    }//GEN-LAST:event_RiwayatTransaksiActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgLabaRugi dialog = new DlgLabaRugi(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.PopupMenu Popup;
    private widget.MenuItem RiwayatTransaksi;
    private widget.TabPane TabRawat;
    private widget.Table Table1;
    private widget.Table Table2;
    private widget.Table Table3;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label18;
    private widget.panelisi panelisi1;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    // End of variables declaration//GEN-END:variables

    
    private void prosesCari(){
        pendapatan=0;biaya=0;labatahun=0;modal=0;aktiva=0;pasiva=0;jumlah=0;
        Valid.tabelKosong(tabMode);
        Valid.tabelKosong(tabMode2);
        Valid.tabelKosong(tabMode3);
        try {
            ps=koneksi.prepareStatement(
                "select rekening.kd_rek,rekening.nm_rek,rekening.tipe,rekening.balance,rekening.level,ifnull(subrekening.kd_rek,'') as induk,"+
                "ifnull(saldo.awalperiode,0) as awalperiode,ifnull(saldo.awaltahun,0) as awaltahun,ifnull(mutasi.periode,0) as periode,ifnull(mutasi.tahun,0) as tahun "+
                "from rekening left join subrekening on subrekening.kd_rek2=rekening.kd_rek "+
                "left join (select rekeningtahun.kd_rek,sum(if(concat(rekeningtahun.thn,'-01-01') between ? and ?,rekeningtahun.saldo_awal,0)) as awalperiode,"+
                "sum(if(rekeningtahun.thn=?,rekeningtahun.saldo_awal,0)) as awaltahun from rekeningtahun group by rekeningtahun.kd_rek) as saldo on saldo.kd_rek=rekening.kd_rek "+
                "left join (select detailjurnal.kd_rek,sum(if(jurnal.tgl_jurnal>=?,detailjurnal.debet-detailjurnal.kredit,0)) as periode,"+
                "sum(if(jurnal.tgl_jurnal>=?,detailjurnal.debet-detailjurnal.kredit,0)) as tahun from jurnal inner join detailjurnal on detailjurnal.no_jurnal=jurnal.no_jurnal "+
                "where jurnal.tgl_jurnal between least(?,?) and ? group by detailjurnal.kd_rek) as mutasi on mutasi.kd_rek=rekening.kd_rek order by rekening.kd_rek"
            );
            try {
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,Valid.SetTgl(Tgl2.getSelectedItem()+"").substring(0,4));
                ps.setString(4,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(5,Valid.SetTgl(Tgl2.getSelectedItem()+"").substring(0,4)+"-01-01");
                ps.setString(6,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(7,Valid.SetTgl(Tgl2.getSelectedItem()+"").substring(0,4)+"-01-01");
                ps.setString(8,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                rs=ps.executeQuery();
                rs.last();
                kodeakun=new String[rs.getRow()];
                namaakun=new String[kodeakun.length];
                tipeakun=new String[kodeakun.length];
                balanceakun=new String[kodeakun.length];
                levelakun=new String[kodeakun.length];
                indukakun=new String[kodeakun.length];
                saldoperiode=new double[kodeakun.length];
                saldotahun=new double[kodeakun.length];
                rs.beforeFirst();
                jumlah=0;
                while(rs.next()){
                    kodeakun[jumlah]=rs.getString("kd_rek");
                    namaakun[jumlah]=rs.getString("nm_rek");
                    tipeakun[jumlah]=rs.getString("tipe")+"";
                    balanceakun[jumlah]=rs.getString("balance")+"";
                    levelakun[jumlah]=rs.getString("level")+"";
                    indukakun[jumlah]=rs.getString("induk");
                    if(tipeakun[jumlah].equals("M")||balanceakun[jumlah].equals("K")){
                        saldoperiode[jumlah]=rs.getDouble("awalperiode")-rs.getDouble("periode");
                        saldotahun[jumlah]=rs.getDouble("awaltahun")-rs.getDouble("tahun");
                    }else{
                        saldoperiode[jumlah]=rs.getDouble("awalperiode")+rs.getDouble("periode");
                        saldotahun[jumlah]=rs.getDouble("awaltahun")+rs.getDouble("tahun");
                    }
                    if(tipeakun[jumlah].equals("R")){
                        if(balanceakun[jumlah].equals("K")){
                            labatahun=labatahun+saldotahun[jumlah];
                        }else{
                            labatahun=labatahun-saldotahun[jumlah];
                        }
                    }
                    jumlah++;
                }

                tabMode.addRow(new Object[]{"Pendapatan : ","","",""});
                tabMode.addRow(new Object[]{"","Nama Rekening","Saldo Akhir",""});
                pendapatan=tampilAkun(tabMode,"","0","R","K","");
                tabMode.addRow(new Object[]{"","Total Pendapatan ",Valid.SetAngka(pendapatan),""});
                tabMode.addRow(new Object[]{"","","",""});
                tabMode.addRow(new Object[]{"Biaya-Biaya :","","",""});
                tabMode.addRow(new Object[]{"","Nama Rekening","Saldo Akhir",""});
                biaya=tampilAkun(tabMode,"","0","R","D","");
                tabMode.addRow(new Object[]{"","Total Biaya-Biaya ",Valid.SetAngka(biaya),""});
                tabMode.addRow(new Object[]{"","","",""});
                tabMode.addRow(new Object[]{"","Laba Bersih : Total Pendapatan - Total Biaya-Biaya",Valid.SetAngka(pendapatan-biaya),""});
                tabMode.addRow(new Object[]{"","","",""});

                tabMode2.addRow(new Object[]{"Modal Awal :","","",""});
                tabMode2.addRow(new Object[]{"","Nama Rekening","Saldo Akhir",""});
                modal=tampilAkun(tabMode2,"","0","M","K","");
                tabMode2.addRow(new Object[]{"","Total Modal ",Valid.SetAngka(modal),""});
                tabMode2.addRow(new Object[]{"","","",""});
                tabMode2.addRow(new Object[]{"","Modal Akhir : Laba Bersih Sejak 1 Januari + Total Modal",Valid.SetAngka(modal+labatahun),""});
                tabMode2.addRow(new Object[]{"","","",""});

                tabMode3.addRow(new Object[]{"Aktiva :","","",""});
                tabMode3.addRow(new Object[]{"","Nama Rekening","Saldo Akhir",""});
                aktiva=tampilAkun(tabMode3,"","0","N","D","");
                tabMode3.addRow(new Object[]{"","Total Aktiva ",Valid.SetAngka(aktiva),""});
                tabMode3.addRow(new Object[]{"","","",""});
                tabMode3.addRow(new Object[]{"Pasiva :","","",""});
                tabMode3.addRow(new Object[]{"","Nama Rekening","Saldo Akhir",""});
                pasiva=tampilAkun(tabMode3,"","0","N","K","");
                tabMode3.addRow(new Object[]{"","Total Pasiva : Pasiva + Modal Akhir",Valid.SetAngka(pasiva+modal+labatahun),""});
                tabMode3.addRow(new Object[]{"","","",""});
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
                kodeakun=null;
                namaakun=null;
                tipeakun=null;
                balanceakun=null;
                levelakun=null;
                indukakun=null;
                saldoperiode=null;
                saldotahun=null;
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
    }

    private double tampilAkun(DefaultTableModel model,String induk,String level,String tipe,String balance,String spasi){
        double total=0,saldo;
        for(int x=0;x<jumlah;x++){
            if(levelakun[x].equals(level)&&tipeakun[x].equals(tipe)&&(tipe.equals("M")||balanceakun[x].equals(balance))&&(level.equals("0")||indukakun[x].equals(induk))){
                if(tipe.equals("R")){
                    saldo=saldoperiode[x];
                }else{
                    saldo=saldotahun[x];
                }
                model.addRow(new Object[]{"",spasi+kodeakun[x]+" "+namaakun[x],"  "+Valid.SetAngka(saldo),kodeakun[x]});
                total=total+saldo+tampilAkun(model,kodeakun[x],"1",tipe,balance,spasi+" ");
            }
        }
        return total;
    }
    
    public void isCek(){
        BtnPrint.setEnabled(akses.getkeuangan());
        RiwayatTransaksi.setEnabled(akses.getbuku_besar());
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
