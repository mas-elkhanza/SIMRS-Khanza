/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
 */

package inventory;

import fungsi.WarnaTable;
import fungsi.batasInput;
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
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

/**
 *
 * @author perpustakaan
 */
public final class DlgKegiatanFarmasi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabMode2,tabMode3,tabMode4,tabMode5,tabMode6;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0,jmlitempengadaan=0,jmlitemtersedia=0,ttlralan=0,ttligd=0,ttlranap=0;
    private String kondisistok="",aktifkanbatch="no";
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgKegiatanFarmasi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(885,674);
        tabMode=new DefaultTableModel(null,new String[]{
              "No.","Golongan Obat","Jumlah Item Obat","Jumlah Item Obat Yang Tersedia di RS"
            }){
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
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(300);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new String[]{
              "No.","Jenis Obat","Jumlah Item Obat","Jumlah Item Obat Yang Tersedia di RS"
            }){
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
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(300);
            }
        }
        tbBangsal2.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode3=new DefaultTableModel(null,new String[]{
              "No.","Kategori Obat","Jumlah Item Obat","Jumlah Item Obat Yang Tersedia di RS"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal3.setModel(tabMode3);
        //tbBangsal3.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal3.getBackground()));
        tbBangsal3.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal3.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbBangsal3.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(300);
            }
        }
        tbBangsal3.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode4=new DefaultTableModel(null,new String[]{
              "No.","Golongan Obat","Rawat Jalan","IGD","Rawat Inap"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal4.setModel(tabMode4);
        tbBangsal4.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal4.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbBangsal4.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else{
                column.setPreferredWidth(100);
            }
        }
        tbBangsal4.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode5=new DefaultTableModel(null,new String[]{
              "No.","Jenis Obat","Rawat Jalan","IGD","Rawat Inap"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal5.setModel(tabMode5);
        tbBangsal5.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal5.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbBangsal5.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else{
                column.setPreferredWidth(100);
            }
        }
        tbBangsal5.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode6=new DefaultTableModel(null,new String[]{
              "No.","Kategori Obat","Rawat Jalan","IGD","Rawat Inap"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal6.setModel(tabMode6);
        tbBangsal6.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal6.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbBangsal6.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(35);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else{
                column.setPreferredWidth(100);
            }
        }
        tbBangsal6.setDefaultRenderer(Object.class, new WarnaTable());

        TKd.setDocument(new batasInput((byte)20).getKata(TKd));
        
        try {
            aktifkanbatch = koneksiDB.AKTIFKANBATCHOBAT();
        } catch (Exception e) {
            aktifkanbatch = "no";
        }
        
        if(aktifkanbatch.equals("yes")){
            kondisistok="gudangbarang.no_batch<>'' and gudangbarang.no_faktur<>''";
        }else{
            kondisistok="gudangbarang.no_batch='' and gudangbarang.no_faktur=''";
        }
        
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
        TKd = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new widget.TabPane();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        Scroll2 = new widget.ScrollPane();
        tbBangsal2 = new widget.Table();
        Scroll3 = new widget.ScrollPane();
        tbBangsal3 = new widget.Table();
        Scroll4 = new widget.ScrollPane();
        tbBangsal4 = new widget.Table();
        Scroll5 = new widget.ScrollPane();
        tbBangsal5 = new widget.Table();
        Scroll6 = new widget.ScrollPane();
        tbBangsal6 = new widget.Table();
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

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Kegiatan Farmasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(255, 255, 253));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        Scroll.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setName("tbBangsal"); // NOI18N
        Scroll.setViewportView(tbBangsal);

        TabRawat.addTab("Penerimaan Obat Per Golongan", Scroll);

        Scroll2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbBangsal2.setName("tbBangsal2"); // NOI18N
        Scroll2.setViewportView(tbBangsal2);

        TabRawat.addTab("Penerimaan Obat Per Jenis", Scroll2);

        Scroll3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);

        tbBangsal3.setName("tbBangsal3"); // NOI18N
        Scroll3.setViewportView(tbBangsal3);

        TabRawat.addTab("Penerimaan Obat Per Kategori", Scroll3);

        Scroll4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setOpaque(true);

        tbBangsal4.setName("tbBangsal4"); // NOI18N
        Scroll4.setViewportView(tbBangsal4);

        TabRawat.addTab("Beri Obat Per Golongan", Scroll4);

        Scroll5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);

        tbBangsal5.setName("tbBangsal5"); // NOI18N
        Scroll5.setViewportView(tbBangsal5);

        TabRawat.addTab("Beri Obat Per Jenis", Scroll5);

        Scroll6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll6.setName("Scroll6"); // NOI18N
        Scroll6.setOpaque(true);

        tbBangsal6.setName("tbBangsal6"); // NOI18N
        Scroll6.setViewportView(tbBangsal6);

        TabRawat.addTab("Beri Obat Per Kategori", Scroll6);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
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
        jLabel7.setPreferredSize(new java.awt.Dimension(15, 23));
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
                Map<String, Object> param = new HashMap<>();         
                param.put("namars",akses.getnamars());
                param.put("alamatrs",akses.getalamatrs());
                param.put("kotars",akses.getkabupatenrs());
                param.put("propinsirs",akses.getpropinsirs());
                param.put("kontakrs",akses.getkontakrs());
                param.put("emailrs",akses.getemailrs());   
                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                param.put("periode",Tgl1.getSelectedItem()+" s.d. "+Tgl2.getSelectedItem()); 
                param.put("tanggal",Tgl2.getDate());   

                if(TabRawat.getSelectedIndex()==0){
                    if(tabMode.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (Jasper)","Laporan 2 (HTML)","Laporan 3 (WPS)","Laporan 4 (Excel)","Laporan 5 (CSV)"},"Laporan 1 (Jasper)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    if(!tbBangsal.getValueAt(i,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(i,3).toString())).append("\"").
                                                    append("},");
                                    }
                                }
                                Valid.MyReportjson("rptKegiatanFarmasi1.jasper","report","::[ Laporan Kegiatan Farmasi ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                            case "Laporan 2 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER GOLONGAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Golongan Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi1.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 3 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER GOLONGAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Golongan Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi1.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER GOLONGAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Golongan Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi1.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"No.\"").append(";").append("\"Golongan Obat\"").append(";").append("\"Jumlah Item Obat\"").append(";").append("\"Jumlah Item Obat Yang Tersedia di RS\"").append("\n");
                                for (i = 0; i < tabMode.getRowCount(); i++) {
                                    htmlContent.append("\"").append(tabMode.getValueAt(i,0).toString()).append("\";\"").append(tabMode.getValueAt(i,1).toString()).append("\";\"").append(tabMode.getValueAt(i,2).toString()).append("\";\"").append(tabMode.getValueAt(i,3).toString()).append("\"\n");
                                }
                                f = new File("DataKegiatanFarmasi1.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==1){
                    if(tabMode2.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (Jasper)","Laporan 2 (HTML)","Laporan 3 (WPS)","Laporan 4 (Excel)","Laporan 5 (CSV)"},"Laporan 1 (Jasper)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                for (i = 0; i < tabMode2.getRowCount(); i++) {
                                    if(!tbBangsal2.getValueAt(i,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode2.getValueAt(i,3).toString())).append("\"").
                                                    append("},");
                                    }
                                }
                                Valid.MyReportjson("rptKegiatanFarmasi2.jasper","report","::[ Laporan Kegiatan Farmasi ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                            case "Laporan 2 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER JENIS<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Jenis Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode2.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi2.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 3 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER JENIS<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Jenis Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode2.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi2.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER JENIS<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Jenis Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode2.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode2.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi2.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"No.\"").append(";").append("\"Jenis Obat\"").append(";").append("\"Jumlah Item Obat\"").append(";").append("\"Jumlah Item Obat Yang Tersedia di RS\"").append("\n");
                                for (i = 0; i < tabMode2.getRowCount(); i++) {
                                    htmlContent.append("\"").append(tabMode2.getValueAt(i,0).toString()).append("\";\"").append(tabMode2.getValueAt(i,1).toString()).append("\";\"").append(tabMode2.getValueAt(i,2).toString()).append("\";\"").append(tabMode2.getValueAt(i,3).toString()).append("\"\n");
                                }
                                f = new File("DataKegiatanFarmasi2.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==2){
                    if(tabMode3.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (Jasper)","Laporan 2 (HTML)","Laporan 3 (WPS)","Laporan 4 (Excel)","Laporan 5 (CSV)"},"Laporan 1 (Jasper)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
                                    if(!tbBangsal3.getValueAt(i,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode3.getValueAt(i,3).toString())).append("\"").
                                                    append("},");
                                    }
                                }
                                Valid.MyReportjson("rptKegiatanFarmasi3.jasper","report","::[ Laporan Kegiatan Farmasi ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                            case "Laporan 2 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER KATEGORI<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kategori Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi3.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 3 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER KATEGORI<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kategori Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi3.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='4' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>PENERIMAAN OBAT PER KATEGORI<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kategori Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Jumlah Item Obat Yang Tersedia di RS</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode3.getValueAt(i,3).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='590px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi3.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"No.\"").append(";").append("\"Kategori Obat\"").append(";").append("\"Jumlah Item Obat\"").append(";").append("\"Jumlah Item Obat Yang Tersedia di RS\"").append("\n");
                                for (i = 0; i < tabMode3.getRowCount(); i++) {
                                    htmlContent.append("\"").append(tabMode3.getValueAt(i,0).toString()).append("\";\"").append(tabMode3.getValueAt(i,1).toString()).append("\";\"").append(tabMode3.getValueAt(i,2).toString()).append("\";\"").append(tabMode3.getValueAt(i,3).toString()).append("\"\n");
                                }
                                f = new File("DataKegiatanFarmasi3.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==3){
                    if(tabMode4.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (Jasper)","Laporan 2 (HTML)","Laporan 3 (WPS)","Laporan 4 (Excel)","Laporan 5 (CSV)"},"Laporan 1 (Jasper)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                for (i = 0; i < tabMode4.getRowCount(); i++) {
                                    if(!tbBangsal4.getValueAt(i,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode4.getValueAt(i,4).toString())).append("\"").
                                                    append("},");
                                    }
                                }
                                Valid.MyReportjson("rptKegiatanFarmasi4.jasper","report","::[ Laporan Kegiatan Farmasi ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                            case "Laporan 2 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER GOLONGAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Golongan Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode4.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi4.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 3 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER GOLONGAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Golongan Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode4.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi4.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER GOLONGAN<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Golongan Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode4.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode4.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi4.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"No.\"").append(";").append("\"Golongan Obat\"").append(";").append("\"Rawat Jalan\"").append(";").append("\"IGD\"").append(";").append("\"Rawat Inap\"").append("\n");
                                for (i = 0; i < tabMode4.getRowCount(); i++) {
                                    htmlContent.append("\"").append(tabMode4.getValueAt(i,0).toString()).append("\";\"").append(tabMode4.getValueAt(i,1).toString()).append("\";\"").append(tabMode4.getValueAt(i,2).toString()).append("\";\"").append(tabMode4.getValueAt(i,3).toString()).append("\";\"").append(tabMode4.getValueAt(i,4).toString()).append("\"\n");
                                }
                                f = new File("DataKegiatanFarmasi4.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==4){
                    if(tabMode5.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (Jasper)","Laporan 2 (HTML)","Laporan 3 (WPS)","Laporan 4 (Excel)","Laporan 5 (CSV)"},"Laporan 1 (Jasper)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                for (i = 0; i < tabMode5.getRowCount(); i++) {
                                    if(!tbBangsal5.getValueAt(i,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode5.getValueAt(i,4).toString())).append("\"").
                                                    append("},");
                                    }
                                }
                                Valid.MyReportjson("rptKegiatanFarmasi5.jasper","report","::[ Laporan Kegiatan Farmasi ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                            case "Laporan 2 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER JENIS<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Jenis Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode5.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi5.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 3 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER JENIS<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Jenis Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode5.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi5.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER JENIS<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Jenis Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode5.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode5.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi5.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"No.\"").append(";").append("\"Jenis Obat\"").append(";").append("\"Rawat Jalan\"").append(";").append("\"IGD\"").append(";").append("\"Rawat Inap\"").append("\n");
                                for (i = 0; i < tabMode5.getRowCount(); i++) {
                                    htmlContent.append("\"").append(tabMode5.getValueAt(i,0).toString()).append("\";\"").append(tabMode5.getValueAt(i,1).toString()).append("\";\"").append(tabMode5.getValueAt(i,2).toString()).append("\";\"").append(tabMode5.getValueAt(i,3).toString()).append("\";\"").append(tabMode5.getValueAt(i,4).toString()).append("\"\n");
                                }
                                f = new File("DataKegiatanFarmasi5.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }else if(TabRawat.getSelectedIndex()==5){
                    if(tabMode6.getRowCount()==0){
                        JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                    }else{
                        String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (Jasper)","Laporan 2 (HTML)","Laporan 3 (WPS)","Laporan 4 (Excel)","Laporan 5 (CSV)"},"Laporan 1 (Jasper)");
                        if(pilihan==null){
                            pilihan="";
                        }
                        switch (pilihan) {
                            case "Laporan 1 (Jasper)":
                                StringBuilder iyemcetak = new StringBuilder();
                                for (i = 0; i < tabMode6.getRowCount(); i++) {
                                    if(!tbBangsal6.getValueAt(i,0).toString().contains(">>")){
                                        iyemcetak.append("{").
                                                        append("\"temp1\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,0).toString())).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,1).toString())).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,2).toString())).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,3).toString())).append("\",").
                                                        append("\"temp5\":\"").append(Valid.teksJson(tabMode6.getValueAt(i,4).toString())).append("\"").
                                                    append("},");
                                    }
                                }
                                Valid.MyReportjson("rptKegiatanFarmasi6.jasper","report","::[ Laporan Kegiatan Farmasi ]::",iyemcetak,param);
                                iyemcetak=null;
                                break;
                            case "Laporan 2 (HTML)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER KATEGORI<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kategori Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode6.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi6.html");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Desktop.getDesktop().browse(f.toURI());
                                break;
                            case "Laporan 3 (WPS)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER KATEGORI<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kategori Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode6.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi6.wps");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 4 (Excel)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("<tr class='isi2'>").
                                                append("<td valign='top' colspan='5' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>LAPORAN KEGIATAN FARMASI<br>BERI OBAT PER KATEGORI<br>PERIODE ").append(Tgl1.getSelectedItem()).append(" S.D. ").append(Tgl2.getSelectedItem()).append("<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='40px'><b>No.</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Kategori Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Jalan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>IGD</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Rawat Inap</b></td>").
                                            append("</tr>");
                                for (i = 0; i < tabMode6.getRowCount(); i++) {
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tabMode6.getValueAt(i,4).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='740px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("DataKegiatanFarmasi6.xls");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                            "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                                );
                                bw.close();
                                LoadHTML.setText("");
                                Valid.panggilUrl2(f.toString());
                                break;
                            case "Laporan 5 (CSV)":
                                htmlContent = new StringBuilder();
                                htmlContent.append("\"No.\"").append(";").append("\"Kategori Obat\"").append(";").append("\"Rawat Jalan\"").append(";").append("\"IGD\"").append(";").append("\"Rawat Inap\"").append("\n");
                                for (i = 0; i < tabMode6.getRowCount(); i++) {
                                    htmlContent.append("\"").append(tabMode6.getValueAt(i,0).toString()).append("\";\"").append(tabMode6.getValueAt(i,1).toString()).append("\";\"").append(tabMode6.getValueAt(i,2).toString()).append("\";\"").append(tabMode6.getValueAt(i,3).toString()).append("\";\"").append(tabMode6.getValueAt(i,4).toString()).append("\"\n");
                                }
                                f = new File("DataKegiatanFarmasi6.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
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

private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampilSesuaiTab();
}//GEN-LAST:event_BtnCariActionPerformed

private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TKd, BtnPrint);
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
        tampilSesuaiTab();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        tampilSesuaiTab();
    }//GEN-LAST:event_TabRawatMouseClicked

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampilSesuaiTab();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampilSesuaiTab();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampilSesuaiTab();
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
            DlgKegiatanFarmasi dialog = new DlgKegiatanFarmasi(new javax.swing.JFrame(), true);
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
    private widget.editorpane LoadHTML;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane Scroll5;
    private widget.ScrollPane Scroll6;
    private widget.TextBox TCari;
    private widget.TextBox TKd;
    private widget.TabPane TabRawat;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label label11;
    private widget.Label label18;
    private widget.panelisi panelGlass5;
    private widget.Table tbBangsal;
    private widget.Table tbBangsal2;
    private widget.Table tbBangsal3;
    private widget.Table tbBangsal4;
    private widget.Table tbBangsal5;
    private widget.Table tbBangsal6;
    // End of variables declaration//GEN-END:variables

    public void tampil(){
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode);   
            ps=koneksi.prepareStatement(
                "select golongan_barang.nama,ifnull(pesan.jumlah,0) as pengadaan,ifnull(stok.jumlah,0) as tersedia from golongan_barang left join (select databarang.kode_golongan as kode,count(distinct detailpesan.kode_brng) as jumlah "+
                "from pemesanan inner join detailpesan on pemesanan.no_faktur=detailpesan.no_faktur inner join databarang on databarang.kode_brng=detailpesan.kode_brng where pemesanan.tgl_pesan between ? and ? group by databarang.kode_golongan) "+
                "as pesan on pesan.kode=golongan_barang.kode left join (select databarang.kode_golongan as kode,count(distinct gudangbarang.kode_brng) as jumlah from gudangbarang inner join databarang on gudangbarang.kode_brng=databarang.kode_brng "+
                "where "+kondisistok+" and gudangbarang.stok>0 group by databarang.kode_golongan) as stok on stok.kode=golongan_barang.kode where golongan_barang.nama like ? order by golongan_barang.nama "
            );
            try {                
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;jmlitempengadaan=0;jmlitemtersedia=0;
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        i+"",rs.getString("nama"),rs.getInt("pengadaan")+"",rs.getInt("tersedia")+""
                    });
                    jmlitempengadaan=jmlitempengadaan+rs.getInt("pengadaan");
                    jmlitemtersedia=jmlitemtersedia+rs.getInt("tersedia");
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
            tabMode.addRow(new Object[]{
                "","Total : ",jmlitempengadaan+"",jmlitemtersedia+""
            });
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil2(){
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode2);   
            ps=koneksi.prepareStatement(
                "select jenis.nama,ifnull(pesan.jumlah,0) as pengadaan,ifnull(stok.jumlah,0) as tersedia from jenis left join (select databarang.kdjns as kode,count(distinct detailpesan.kode_brng) as jumlah from pemesanan "+
                "inner join detailpesan on pemesanan.no_faktur=detailpesan.no_faktur inner join databarang on databarang.kode_brng=detailpesan.kode_brng where pemesanan.tgl_pesan between ? and ? group by databarang.kdjns) as pesan "+
                "on pesan.kode=jenis.kdjns left join (select databarang.kdjns as kode,count(distinct gudangbarang.kode_brng) as jumlah from gudangbarang inner join databarang on gudangbarang.kode_brng=databarang.kode_brng "+
                "where "+kondisistok+" and gudangbarang.stok>0 group by databarang.kdjns) as stok on stok.kode=jenis.kdjns where jenis.nama like ? order by jenis.nama"
            );
            try {                
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;jmlitempengadaan=0;jmlitemtersedia=0;
                while(rs.next()){
                    tabMode2.addRow(new Object[]{
                        i+"",rs.getString("nama"),rs.getInt("pengadaan")+"",rs.getInt("tersedia")+""
                    });
                    jmlitempengadaan=jmlitempengadaan+rs.getInt("pengadaan");
                    jmlitemtersedia=jmlitemtersedia+rs.getInt("tersedia");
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
            tabMode2.addRow(new Object[]{
                "","Total : ",jmlitempengadaan+"",jmlitemtersedia+""
            });
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil3(){
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode3);   
            ps=koneksi.prepareStatement(
                "select kategori_barang.nama,ifnull(pesan.jumlah,0) as pengadaan,ifnull(stok.jumlah,0) as tersedia from kategori_barang left join (select databarang.kode_kategori as kode,count(distinct detailpesan.kode_brng) as jumlah from pemesanan "+
                "inner join detailpesan on pemesanan.no_faktur=detailpesan.no_faktur inner join databarang on databarang.kode_brng=detailpesan.kode_brng where pemesanan.tgl_pesan between ? and ? group by databarang.kode_kategori) as pesan on pesan.kode=kategori_barang.kode "+
                "left join (select databarang.kode_kategori as kode,count(distinct gudangbarang.kode_brng) as jumlah from gudangbarang inner join databarang on gudangbarang.kode_brng=databarang.kode_brng where "+kondisistok+" and gudangbarang.stok>0 group by databarang.kode_kategori) as stok "+
                "on stok.kode=kategori_barang.kode where kategori_barang.nama like ? order by kategori_barang.nama "
            );
            try {                
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;jmlitempengadaan=0;jmlitemtersedia=0;
                while(rs.next()){
                    tabMode3.addRow(new Object[]{
                        i+"",rs.getString("nama"),rs.getInt("pengadaan")+"",rs.getInt("tersedia")+""
                    });
                    jmlitempengadaan=jmlitempengadaan+rs.getInt("pengadaan");
                    jmlitemtersedia=jmlitemtersedia+rs.getInt("tersedia");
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
            tabMode3.addRow(new Object[]{
                "","Total : ",jmlitempengadaan+"",jmlitemtersedia+""
            });
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil4(){
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode4);   
            ps=koneksi.prepareStatement(
                "select golongan_barang.nama,ifnull(beri.ralan,0) as ralan,ifnull(beri.igd,0) as igd,ifnull(beri.ranap,0) as ranap from golongan_barang left join (select databarang.kode_golongan as kode,"+
                "count(distinct case when detail_pemberian_obat.status='Ralan' and reg_periksa.kd_poli<>'IGDK' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as ralan,"+
                "count(distinct case when detail_pemberian_obat.status='Ralan' and reg_periksa.kd_poli='IGDK' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as igd,"+
                "count(distinct case when detail_pemberian_obat.status='Ranap' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as ranap "+
                "from detail_pemberian_obat inner join databarang on detail_pemberian_obat.kode_brng=databarang.kode_brng inner join reg_periksa on detail_pemberian_obat.no_rawat=reg_periksa.no_rawat where detail_pemberian_obat.tgl_perawatan between ? and ? "+
                "group by databarang.kode_golongan) as beri on beri.kode=golongan_barang.kode where golongan_barang.nama like ? order by golongan_barang.nama "
            );
            try {                
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;ttlralan=0;ttligd=0;ttlranap=0;
                while(rs.next()){
                    tabMode4.addRow(new Object[]{
                        i+"",rs.getString("nama"),rs.getInt("ralan")+"",rs.getInt("igd")+"",rs.getInt("ranap")+""
                    });
                    ttlralan=ttlralan+rs.getInt("ralan");
                    ttligd=ttligd+rs.getInt("igd");
                    ttlranap=ttlranap+rs.getInt("ranap");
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
            tabMode4.addRow(new Object[]{
                "","Total : ",ttlralan+"",ttligd+"",ttlranap+""
            });
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil5(){
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode5);   
            ps=koneksi.prepareStatement(
                "select jenis.nama,ifnull(beri.ralan,0) as ralan,ifnull(beri.igd,0) as igd,ifnull(beri.ranap,0) as ranap from jenis left join (select databarang.kdjns as kode,"+
                "count(distinct case when detail_pemberian_obat.status='Ralan' and reg_periksa.kd_poli<>'IGDK' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as ralan,"+
                "count(distinct case when detail_pemberian_obat.status='Ralan' and reg_periksa.kd_poli='IGDK' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as igd,"+
                "count(distinct case when detail_pemberian_obat.status='Ranap' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as ranap "+
                "from detail_pemberian_obat inner join databarang on detail_pemberian_obat.kode_brng=databarang.kode_brng inner join reg_periksa on detail_pemberian_obat.no_rawat=reg_periksa.no_rawat where detail_pemberian_obat.tgl_perawatan between ? and ? group by databarang.kdjns) as beri "+
                "on beri.kode=jenis.kdjns where jenis.nama like ? order by jenis.nama "
            );
            try {                
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;ttlralan=0;ttligd=0;ttlranap=0;
                while(rs.next()){
                    tabMode5.addRow(new Object[]{
                        i+"",rs.getString("nama"),rs.getInt("ralan")+"",rs.getInt("igd")+"",rs.getInt("ranap")+""
                    });
                    ttlralan=ttlralan+rs.getInt("ralan");
                    ttligd=ttligd+rs.getInt("igd");
                    ttlranap=ttlranap+rs.getInt("ranap");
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
            tabMode5.addRow(new Object[]{
                "","Total : ",ttlralan+"",ttligd+"",ttlranap+""
            });
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void tampil6(){
        try{   
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
            Valid.tabelKosong(tabMode6);   
            ps=koneksi.prepareStatement(
                "select kategori_barang.nama,ifnull(beri.ralan,0) as ralan,ifnull(beri.igd,0) as igd,ifnull(beri.ranap,0) as ranap from kategori_barang left join (select databarang.kode_kategori as kode,"+
                "count(distinct case when detail_pemberian_obat.status='Ralan' and reg_periksa.kd_poli<>'IGDK' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as ralan,"+
                "count(distinct case when detail_pemberian_obat.status='Ralan' and reg_periksa.kd_poli='IGDK' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as igd,"+
                "count(distinct case when detail_pemberian_obat.status='Ranap' then concat_ws('|',detail_pemberian_obat.no_rawat,detail_pemberian_obat.tgl_perawatan,detail_pemberian_obat.jam,detail_pemberian_obat.kode_brng) end) as ranap "+
                "from detail_pemberian_obat inner join databarang on detail_pemberian_obat.kode_brng=databarang.kode_brng inner join reg_periksa on detail_pemberian_obat.no_rawat=reg_periksa.no_rawat where detail_pemberian_obat.tgl_perawatan between ? and ? group by databarang.kode_kategori) as beri "+
                "on beri.kode=kategori_barang.kode where kategori_barang.nama like ? order by kategori_barang.nama"
            );
            try {                
                ps.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                ps.setString(3,"%"+TCari.getText().trim()+"%");
                rs=ps.executeQuery();
                i=1;ttlralan=0;ttligd=0;ttlranap=0;
                while(rs.next()){
                    tabMode6.addRow(new Object[]{
                        i+"",rs.getString("nama"),rs.getInt("ralan")+"",rs.getInt("igd")+"",rs.getInt("ranap")+""
                    });
                    ttlralan=ttlralan+rs.getInt("ralan");
                    ttligd=ttligd+rs.getInt("igd");
                    ttlranap=ttlranap+rs.getInt("ranap");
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
            tabMode6.addRow(new Object[]{
                "","Total : ",ttlralan+"",ttligd+"",ttlranap+""
            });
            this.setCursor(Cursor.getDefaultCursor());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    private void tampilSesuaiTab(){
        switch (TabRawat.getSelectedIndex()) {
            case 0:
                runBackground(() ->tampil());
                break;
            case 1:
                runBackground(() ->tampil2());
                break;
            case 2:
                runBackground(() ->tampil3());
                break;
            case 3:
                runBackground(() ->tampil4());
                break;
            case 4:
                runBackground(() ->tampil5());
                break;
            case 5:
                runBackground(() ->tampil6());
                break;
            default:
                break;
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
