/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

/**
 *
 * @author perpustakaan
 */
public final class SatuSehatRujukanMasuk extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private ApiSatuSehatRujukan api=new ApiSatuSehatRujukan();
    private String json="",idorganisasi="",link="";
    private JsonNode root;
    private final Map<String,String> namafaskes=new HashMap<>();
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public SatuSehatRujukanMasuk(java.awt.Frame parent, boolean modal) {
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
        DetailHTML.setEditable(false);
        DetailHTML.setEditorKit(kit);
        DetailHTML.setDocument(kit.createDefaultDocument());

        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "Tanggal","Nama Pasien","ID Pasien","Faskes Perujuk","Jenis","Keterangan","Jawaban",
            "No.Rujukan Nasional","No.Rawat","ID Service Request","ID Task","ID CarePlan","ID Encounter","ID Faskes Perujuk"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(120);
            }else if(i==1){
                column.setPreferredWidth(160);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(50);
            }else if(i==5){
                column.setPreferredWidth(250);
            }else if(i==6){
                column.setPreferredWidth(75);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(105);
            }else if(i==9){
                column.setPreferredWidth(220);
            }else if(i==10){
                column.setPreferredWidth(220);
            }else if(i==11){
                column.setPreferredWidth(220);
            }else if(i==12){
                column.setPreferredWidth(220);
            }else if(i==13){
                column.setPreferredWidth(96);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        NoRujukan.setDocument(new batasInput((byte)60).getKata(NoRujukan));
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));

        try {
            idorganisasi=koneksiDB.IDSATUSEHAT();
            link=koneksiDB.URLFHIRSATUSEHAT();
        } catch (Exception e) {
            System.out.println("E : "+e);
        }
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
        jPanel3 = new javax.swing.JPanel();
        ScrollDetail = new widget.ScrollPane();
        DetailHTML = new widget.editorpane();
        jPanel1 = new javax.swing.JPanel();
        panelGlass10 = new widget.panelisi();
        jLabel1 = new widget.Label();
        NoRujukan = new widget.TextBox();
        BtnCariNomor = new widget.Button();
        jLabel2 = new widget.Label();
        TNoRw = new widget.TextBox();
        BtnHubungkan = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel3 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel4 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel5 = new widget.Label();
        CmbJawaban = new widget.ComboBox();
        BtnCari = new widget.Button();
        jLabel6 = new widget.Label();
        LCount = new widget.Label();
        panelGlass8 = new widget.panelisi();
        BtnTerima = new widget.Button();
        BtnTolak = new widget.Button();
        BtnDetail = new widget.Button();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rujukan Masuk Satu Sehat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih rujukan masuk");
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        Scroll.setViewportView(tbObat);
        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 340));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        ScrollDetail.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "Detail Rujukan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        ScrollDetail.setName("ScrollDetail"); // NOI18N
        ScrollDetail.setOpaque(true);
        ScrollDetail.setPreferredSize(new java.awt.Dimension(44, 196));

        DetailHTML.setBorder(null);
        DetailHTML.setName("DetailHTML"); // NOI18N
        ScrollDetail.setViewportView(DetailHTML);
        jPanel3.add(ScrollDetail, java.awt.BorderLayout.CENTER);

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(44, 144));
        jPanel1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass10.setName("panelGlass10"); // NOI18N
        panelGlass10.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel1.setText("No.Rujukan :");
        jLabel1.setName("jLabel1"); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass10.add(jLabel1);

        NoRujukan.setName("NoRujukan"); // NOI18N
        NoRujukan.setPreferredSize(new java.awt.Dimension(200, 23));
        NoRujukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoRujukanKeyPressed(evt);
            }
        });
        panelGlass10.add(NoRujukan);

        BtnCariNomor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariNomor.setMnemonic('2');
        BtnCariNomor.setToolTipText("Alt+2 : Cari berdasarkan nomor rujukan");
        BtnCariNomor.setName("BtnCariNomor"); // NOI18N
        BtnCariNomor.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCariNomor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariNomorActionPerformed(evt);
            }
        });
        BtnCariNomor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariNomorKeyPressed(evt);
            }
        });
        panelGlass10.add(BtnCariNomor);

        jLabel2.setText("No.Rawat :");
        jLabel2.setName("jLabel2"); // NOI18N
        jLabel2.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass10.add(jLabel2);

        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.setPreferredSize(new java.awt.Dimension(140, 23));
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        panelGlass10.add(TNoRw);

        BtnHubungkan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnHubungkan.setMnemonic('4');
        BtnHubungkan.setText("Hubungkan");
        BtnHubungkan.setToolTipText("Alt+4 : Hubungkan rujukan dengan kunjungan pasien");
        BtnHubungkan.setName("BtnHubungkan"); // NOI18N
        BtnHubungkan.setPreferredSize(new java.awt.Dimension(115, 23));
        BtnHubungkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHubungkanActionPerformed(evt);
            }
        });
        BtnHubungkan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHubungkanKeyPressed(evt);
            }
        });
        panelGlass10.add(BtnHubungkan);
        jPanel1.add(panelGlass10, java.awt.BorderLayout.PAGE_START);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel3.setText("Tanggal :");
        jLabel3.setName("jLabel3"); // NOI18N
        jLabel3.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel3);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel4.setText("s.d.");
        jLabel4.setName("jLabel4"); // NOI18N
        jLabel4.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel4);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel5.setText("Jawaban :");
        jLabel5.setName("jLabel5"); // NOI18N
        jLabel5.setPreferredSize(new java.awt.Dimension(65, 23));
        panelGlass9.add(jLabel5);

        CmbJawaban.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Menunggu", "Diterima", "Ditolak", "Dibatalkan" }));
        CmbJawaban.setName("CmbJawaban"); // NOI18N
        CmbJawaban.setPreferredSize(new java.awt.Dimension(110, 23));
        panelGlass9.add(CmbJawaban);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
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
        panelGlass9.add(BtnCari);

        jLabel6.setText("Record :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel6);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(LCount);
        jPanel1.add(panelGlass9, java.awt.BorderLayout.CENTER);

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnTerima.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnTerima.setMnemonic('S');
        BtnTerima.setText("Terima");
        BtnTerima.setToolTipText("Alt+S");
        BtnTerima.setName("BtnTerima"); // NOI18N
        BtnTerima.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnTerima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTerimaActionPerformed(evt);
            }
        });
        BtnTerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTerimaKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnTerima);

        BtnTolak.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnTolak.setMnemonic('H');
        BtnTolak.setText("Tolak");
        BtnTolak.setToolTipText("Alt+H");
        BtnTolak.setName("BtnTolak"); // NOI18N
        BtnTolak.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnTolak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTolakActionPerformed(evt);
            }
        });
        BtnTolak.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTolakKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnTolak);

        BtnDetail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnDetail.setMnemonic('D');
        BtnDetail.setText("Detail");
        BtnDetail.setToolTipText("Alt+D");
        BtnDetail.setName("BtnDetail"); // NOI18N
        BtnDetail.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDetailActionPerformed(evt);
            }
        });
        BtnDetail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDetailKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnDetail);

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
        panelGlass8.add(BtnPrint);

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
        panelGlass8.add(BtnKeluar);
        jPanel1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);
        jPanel3.add(jPanel1, java.awt.BorderLayout.PAGE_END);
        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->tampil());
    }//GEN-LAST:event_formWindowOpened

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariNomorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariNomorActionPerformed
        if(NoRujukan.getText().trim().equals("")){
            Valid.textKosong(NoRujukan,"No.Rujukan");
        }else{
            runBackground(() ->cariNomor());
        }
    }//GEN-LAST:event_BtnCariNomorActionPerformed

    private void BtnTerimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTerimaActionPerformed
        jawab(true);
    }//GEN-LAST:event_BtnTerimaActionPerformed

    private void BtnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTolakActionPerformed
        jawab(false);
    }//GEN-LAST:event_BtnTolakActionPerformed

    private void BtnDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDetailActionPerformed
        if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu rujukan masuk yang mau dilihat..!!");
        }else{
            int baris=tbObat.getSelectedRow();
            runBackground(() ->tampilDetail(baris));
        }
    }//GEN-LAST:event_BtnDetailActionPerformed

    private void BtnHubungkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHubungkanActionPerformed
        if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu rujukan masuk yang mau dihubungkan..!!");
        }else if(TNoRw.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"No.Rawat");
        }else{
            int baris=tbObat.getSelectedRow();
            runBackground(() ->hubungkan(baris));
        }
    }//GEN-LAST:event_BtnHubungkanActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if((tbObat.getSelectedRow()!= -1)&&(evt.getClickCount()==2)){
            BtnDetailActionPerformed(null);
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try{
            htmlContent = new StringBuilder();
            htmlContent.append("<tr class='isi2'>").
                            append("<td valign='top' colspan='14' align='center'>").
                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                append("<font size='2' face='Tahoma'>DATA RUJUKAN MASUK SATU SEHAT<br><br></font>").
                            append("</td>").
                        append("</tr>").
                        append("<tr class='isi'>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Faskes Perujuk</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jawaban</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Service Request</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Task</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID CarePlan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Encounter</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Faskes Perujuk</b></td>").
                        append("</tr>");
            for (i = 0; i < tbObat.getRowCount(); i++) {
                htmlContent.append("<tr class='isi'>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,0).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,1).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,2).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,3).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,4).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,5).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,6).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,7).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,8).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,9).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,10).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,11).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,12).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,13).toString()).append("</td>").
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
                    f = new File("DataRujukanMasukSatuSehat.html");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Desktop.getDesktop().browse(f.toURI());
                    break;
                case "Laporan 2 (WPS)":
                    f = new File("DataRujukanMasukSatuSehat.wps");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUKAN MASUK SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 3 (Excel)":
                    f = new File("DataRujukanMasukSatuSehat.xls");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RUJUKAN MASUK SATU SEHAT<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 4 (CSV)":
                    f = new File("DataRujukanMasukSatuSehat.csv");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("\\s+"," ").replaceAll("\\s*</td>\\s*<td[^>]*>\\s*","\";\"").replaceAll("\\s*<tr[^>]*>\\s*<td[^>]*>\\s*","\"").replaceAll("\\s*</td>\\s*</tr>","\"\n").replaceAll("<br>"," ").replaceAll("<[^>]*>","").replaceAll("&nbsp;|&#160;"," ").replaceAll("&lt;","<").replaceAll("&gt;",">").replaceAll("&quot;","\"\"").replaceAll("&amp;","&").trim());
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void NoRujukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoRujukanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariNomorActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnKeluar,BtnCariNomor);
        }
    }//GEN-LAST:event_NoRujukanKeyPressed

    private void BtnCariNomorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariNomorKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariNomorActionPerformed(null);
        }else{
            Valid.pindah(evt,NoRujukan,TNoRw);
        }
    }//GEN-LAST:event_BtnCariNomorKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        Valid.pindah(evt,BtnCariNomor,BtnHubungkan);
    }//GEN-LAST:event_TNoRwKeyPressed

    private void BtnHubungkanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHubungkanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHubungkanActionPerformed(null);
        }else{
            Valid.pindah(evt,TNoRw,BtnCari);
        }
    }//GEN-LAST:event_BtnHubungkanKeyPressed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnHubungkan,BtnTerima);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void BtnTerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTerimaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTerimaActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari,BtnTolak);
        }
    }//GEN-LAST:event_BtnTerimaKeyPressed

    private void BtnTolakKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTolakKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnTolakActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnTerima,BtnDetail);
        }
    }//GEN-LAST:event_BtnTolakKeyPressed

    private void BtnDetailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDetailKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnDetailActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnTolak,BtnPrint);
        }
    }//GEN-LAST:event_BtnDetailKeyPressed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnDetail,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{
            Valid.pindah(evt,BtnPrint,NoRujukan);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SatuSehatRujukanMasuk dialog = new SatuSehatRujukanMasuk(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnCariNomor;
    private widget.Button BtnDetail;
    private widget.Button BtnHubungkan;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnTerima;
    private widget.Button BtnTolak;
    private widget.ComboBox CmbJawaban;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.editorpane DetailHTML;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox NoRujukan;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollDetail;
    private widget.TextBox TNoRw;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel1;
    private widget.Label jLabel2;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private widget.panelisi panelGlass10;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        DetailHTML.setText("");
        String awal=Valid.SetTgl(DTPCari1.getSelectedItem()+""),akhir=Valid.SetTgl(DTPCari2.getSelectedItem()+""),
               alamat="/Task?owner="+idorganisasi+"&code=referral-approval-request&_include=Task:based-on&_count=100";
        Map<String,JsonNode> rencana=new HashMap<>();
        //diurutkan dari rujukan terbaru
        Map<String,JsonNode> tugas=new TreeMap<>(Collections.reverseOrder());
        Map<String,String> terhubung=new HashMap<>();
        Set<String> halaman=new HashSet<>();
        while((!alamat.equals(""))&&halaman.add(alamat)&&(halaman.size()<=50)){
            root=api.get(alamat);
            if(root==null){
                LCount.setText("0");
                JOptionPane.showMessageDialog(null,"Rujukan masuk gagal diambil. "+api.getPesan()+"..!!");
                return;
            }
            for(JsonNode list:root.path("entry")){
                if(list.path("resource").path("resourceType").asText().equals("CarePlan")){
                    rencana.put(list.path("resource").path("id").asText(),list.path("resource"));
                }else if(list.path("resource").path("resourceType").asText().equals("Task")){
                    tugas.put(getTanggal(list.path("resource").path("authoredOn").asText())+list.path("resource").path("id").asText(),list.path("resource"));
                }
            }
            alamat="";
            for(JsonNode list:root.path("link")){
                if(list.path("relation").asText().equals("next")){
                    alamat=list.path("url").asText();
                    //halaman berikutnya hanya diambil dari alamat server yang sama
                    if(alamat.startsWith(link)){
                        alamat=alamat.substring(link.length());
                    }else if(alamat.contains("/Task?")){
                        alamat=alamat.substring(alamat.indexOf("/Task?"));
                    }else{
                        alamat="";
                    }
                }
            }
        }
        try {
            ps=koneksi.prepareStatement("select satu_sehat_rujukan_masuk.id_task,satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.tanggal>=?");
            try {
                ps.setString(1,awal+" 00:00:00");
                rs=ps.executeQuery();
                while(rs.next()){
                    terhubung.put(rs.getString("id_task"),rs.getString("no_rawat"));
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
        for(JsonNode task:tugas.values()){
            String tanggal=getTanggal(task.path("authoredOn").asText()),jawaban=getJawaban(task),idcareplan=getID(task.path("basedOn").path(0));
            if((!tanggal.equals(""))&&(tanggal.substring(0,10).compareTo(awal)>=0)&&(tanggal.substring(0,10).compareTo(akhir)<=0)&&(CmbJawaban.getSelectedIndex()==0||jawaban.equals(CmbJawaban.getSelectedItem().toString()))){
                JsonNode careplan=rencana.get(idcareplan);
                String nama=task.path("for").path("display").asText(),keterangan="",jenis="";
                if(careplan!=null){
                    if(nama.equals("")){
                        nama=careplan.path("subject").path("display").asText();
                    }
                    keterangan=careplan.path("description").asText();
                    jenis=careplan.path("category").toString().contains("736353004")?"Ranap":(careplan.path("category").toString().contains("TK000068")?"IGD":"");
                }
                tabMode.addRow(new Object[]{
                    tanggal,nama,getID(task.path("for")),getNamaFaskes(task.path("requester")),jenis,keterangan,jawaban,"",(terhubung.containsKey(task.path("id").asText())?terhubung.get(task.path("id").asText()):""),"",
                    task.path("id").asText(),idcareplan,getID(task.path("encounter")),getID(task.path("requester"))
                });
            }
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    //rujukan rawat jalan tidak melalui permintaan persetujuan, dicari langsung dari nomor rujukan
    private void cariNomor() {
        Valid.tabelKosong(tabMode);
        DetailHTML.setText("");
        try {
            for(String sistem:new String[]{"referral-number-satusehat","referral-number-pcare","referral-number"}){
                if(tabMode.getRowCount()==0){
                    root=api.get("/ServiceRequest?identifier="+URLEncoder.encode("http://sys-ids.kemkes.go.id/"+sistem+"|"+NoRujukan.getText().trim(),"UTF-8"));
                    if(root==null){
                        JOptionPane.showMessageDialog(null,"Nomor rujukan gagal dicari. "+api.getPesan()+"..!!");
                        return;
                    }
                    for(JsonNode list:root.path("entry")){
                        JsonNode rujukan=list.path("resource");
                        if(rujukan.path("resourceType").asText().equals("ServiceRequest")&&rujukan.path("category").toString().contains("3457005")&&getID(rujukan.path("performer").path(0)).equals(idorganisasi)){
                            tabMode.addRow(new Object[]{
                                getTanggal(rujukan.path("authoredOn").asText().equals("")?rujukan.path("occurrenceDateTime").asText():rujukan.path("authoredOn").asText()),rujukan.path("subject").path("display").asText(),
                                getID(rujukan.path("subject")),getNamaFaskes(rujukan.path("requester")),getJenis(rujukan),rujukan.path("code").path("text").asText(),"",getNomorRujukan(rujukan),
                                Sequel.cariIsi("select satu_sehat_rujukan_masuk.no_rawat from satu_sehat_rujukan_masuk where satu_sehat_rujukan_masuk.id_servicerequest=?",rujukan.path("id").asText()),rujukan.path("id").asText(),"",getID(rujukan.path("basedOn").path(0)),getID(rujukan.path("encounter")),getID(rujukan.path("requester"))
                            });
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Nomor rujukan tidak ditemukan atau tidak ditujukan ke faskes ini..!!");
        }
    }

    private void jawab(boolean terima) {
        if(tbObat.getSelectedRow()== -1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu rujukan masuk yang mau dijawab..!!");
        }else if(!tbObat.getValueAt(tbObat.getSelectedRow(),6).toString().equals("Menunggu")){
            JOptionPane.showMessageDialog(null,"Maaf, hanya rujukan yang masih menunggu yang bisa dijawab..!!");
        }else if(JOptionPane.showConfirmDialog(rootPane,"Rujukan pasien "+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+" dari "+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+" akan "+(terima==true?"DITERIMA":"DITOLAK")+". Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            int baris=tbObat.getSelectedRow();
            runBackground(() ->kirimJawaban(baris,terima));
        }
    }

    private void kirimJawaban(int baris,boolean terima) {
        String idtask=tbObat.getValueAt(baris,10).toString();
        //status dibaca ulang karena bisa sudah dibatalkan faskes perujuk
        root=api.get("/Task/"+idtask);
        if(root==null){
            JOptionPane.showMessageDialog(null,"Rujukan gagal dibaca. "+api.getPesan()+"..!!");
            return;
        }else if(!getID(root.path("owner")).equals(idorganisasi)){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini tidak ditujukan ke faskes ini..!!");
            return;
        }else if(!getJawaban(root).equals("Menunggu")){
            tbObat.setValueAt(getJawaban(root),baris,6);
            JOptionPane.showMessageDialog(null,"Maaf, rujukan ini sudah "+getJawaban(root)+"..!!");
            return;
        }
        StringBuilder output = new StringBuilder();
        for(JsonNode list:root.path("output")){
            output.append(list.toString()).append(",");
        }
        json="[" +
                "{" +
                    "\"op\": \"test\"," +
                    "\"path\": \"/status\"," +
                    "\"value\": \""+root.path("status").asText()+"\"" +
                "}," +
                "{" +
                    "\"op\": \"replace\"," +
                    "\"path\": \"/status\"," +
                    "\"value\": \"completed\"" +
                "}," +
                "{" +
                    "\"op\": \"add\"," +
                    "\"path\": \"/output\"," +
                    "\"value\": [" +
                        output.toString() +
                        "{" +
                            "\"type\": {" +
                                "\"coding\": [" +
                                    "{" +
                                        "\"system\": \"http://terminology.kemkes.go.id\"," +
                                        "\"code\": \"response-referral-task\"," +
                                        "\"display\": \"Response referral task\"" +
                                    "}" +
                                "]," +
                                "\"text\": \"Respon atas Task Rujukan\"" +
                            "}," +
                            "\"valueCoding\": {" +
                                "\"system\": \"http://hl7.org/fhir/task-status\"," +
                                "\"code\": \""+(terima==true?"accepted":"rejected")+"\"," +
                                "\"display\": \""+(terima==true?"Accepted":"Rejected")+"\"" +
                            "}" +
                        "}" +
                    "]" +
                "}" +
             "]";
        output=null;
        if(api.patch("/Task/"+idtask,json)==null){
            JOptionPane.showMessageDialog(null,"Jawaban gagal dikirim. "+api.getPesan()+"..!!");
            return;
        }
        root=api.get("/Task/"+idtask);
        if((root!=null)&&getJawaban(root).equals(terima==true?"Diterima":"Ditolak")){
            tbObat.setValueAt(getJawaban(root),baris,6);
            JOptionPane.showMessageDialog(null,"Jawaban berhasil dikirim, rujukan "+getJawaban(root)+"..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Jawaban sudah dikirim tetapi belum tercatat di Satu Sehat. Silahkan tampilkan ulang rujukan masuk..!!");
        }
    }

    private void tampilDetail(int baris) {
        StringBuilder detail = new StringBuilder();
        cariRujukan(baris);
        detail.append(getBaris("Tanggal",tbObat.getValueAt(baris,0).toString())).
               append(getBaris("Pasien",tbObat.getValueAt(baris,1).toString()+" ("+tbObat.getValueAt(baris,2).toString()+")")).
               append(getBaris("Faskes Perujuk",tbObat.getValueAt(baris,3).toString())).
               append(getBaris("Jawaban",tbObat.getValueAt(baris,6).toString())).
               append(getBaris("No.Rujukan Nasional",(tbObat.getValueAt(baris,7).toString().equals("")?"Belum ada, faskes perujuk belum mengirim rujukan":tbObat.getValueAt(baris,7).toString())));
        if(!tbObat.getValueAt(baris,11).toString().equals("")){
            root=api.get("/CarePlan/"+tbObat.getValueAt(baris,11).toString());
            if(root!=null){
                detail.append(getBaris("Rencana Rujukan",root.path("title").asText()+". "+root.path("description").asText())).
                       append(getBaris("Dokter Perujuk",root.path("author").path("display").asText()));
                for(JsonNode list:root.path("activity")){
                    detail.append(getBaris("Layanan",list.path("detail").path("code").path("coding").path(0).path("display").asText()));
                }
            }
        }
        if(!tbObat.getValueAt(baris,10).toString().equals("")){
            root=api.get("/Task/"+tbObat.getValueAt(baris,10).toString());
            if((root!=null)&&root.path("reasonReference").path("reference").asText().startsWith("Condition/")){
                root=api.get("/"+root.path("reasonReference").path("reference").asText());
                if(root!=null){
                    detail.append(getBaris("Diagnosa",root.path("code").path("coding").path(0).path("code").asText()+" "+root.path("code").path("coding").path(0).path("display").asText()));
                }
            }
        }
        if(!tbObat.getValueAt(baris,9).toString().equals("")){
            root=api.get("/ServiceRequest/"+tbObat.getValueAt(baris,9).toString());
            if(root!=null){
                for(JsonNode list:root.path("reasonReference")){
                    if(list.path("reference").asText().startsWith("Condition/")&&(!detail.toString().contains(">Diagnosa<"))){
                        JsonNode diagnosa=api.get("/"+list.path("reference").asText());
                        if(diagnosa!=null){
                            detail.append(getBaris("Diagnosa",diagnosa.path("code").path("coding").path(0).path("code").asText()+" "+diagnosa.path("code").path("coding").path(0).path("display").asText()));
                        }
                    }
                }
                for(JsonNode list:root.path("locationCode")){
                    detail.append(getBaris("Transportasi/Lokasi",(list.path("coding").path(0).path("display").asText()+" "+list.path("text").asText()).trim()));
                }
                detail.append(getBaris("Instruksi Pasien",root.path("patientInstruction").asText()));
            }
        }
        DetailHTML.setText("<html><table width='100%' border='0' cellpadding='2px' cellspacing='0'>"+detail.toString()+"</table></html>");
        DetailHTML.setCaretPosition(0);
        detail=null;
    }

    private String getBaris(String judul,String isi) {
        return "<tr class='isi2'><td valign='top' width='20%'>"+judul+"</td><td valign='top' width='1%'>:</td><td valign='top' width='79%'>"+isi.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")+"</td></tr>";
    }

    //rujukan final dicari dari pasien dan kunjungan faskes perujuk yang sama
    private void cariRujukan(int baris) {
        if(tbObat.getValueAt(baris,9).toString().equals("")&&(!tbObat.getValueAt(baris,2).toString().equals(""))&&(!tbObat.getValueAt(baris,12).toString().equals(""))){
            root=api.get("/ServiceRequest?subject="+tbObat.getValueAt(baris,2).toString()+"&encounter="+tbObat.getValueAt(baris,12).toString());
            if(root!=null){
                for(JsonNode list:root.path("entry")){
                    if(list.path("resource").path("category").toString().contains("3457005")&&getID(list.path("resource").path("performer").path(0)).equals(idorganisasi)){
                        tbObat.setValueAt(getNomorRujukan(list.path("resource")),baris,7);
                        tbObat.setValueAt(list.path("resource").path("id").asText(),baris,9);
                    }
                }
            }
        }
    }

    //ID rujukan yang terhubung dikirim sebagai basedOn pada Encounter pasien
    private void hubungkan(int baris) {
        String nik=Sequel.cariIsi("select pasien.no_ktp from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where reg_periksa.no_rawat=?",TNoRw.getText().trim());
        if((nik==null)||nik.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, No.Rawat tidak ditemukan atau No.KTP pasien masih kosong..!!");
            return;
        }
        String idpasien=api.tampilIDPasien(nik);
        if(idpasien.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, ID Satu Sehat pasien tidak ditemukan..!!");
            return;
        }else if(!idpasien.equals(tbObat.getValueAt(baris,2).toString())){
            JOptionPane.showMessageDialog(null,"Maaf, pasien pada No.Rawat tersebut berbeda dengan pasien yang dirujuk..!!");
            return;
        }
        cariRujukan(baris);
        if(tbObat.getValueAt(baris,9).toString().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, faskes perujuk belum mengirim rujukan finalnya ke Satu Sehat. Silahkan ulangi setelah rujukan terkirim..!!");
            return;
        }
        if(Sequel.menyimpantf("satu_sehat_rujukan_masuk","?,?,?,?,?,?,?,now(),?",8,new String[]{
                TNoRw.getText().trim(),tbObat.getValueAt(baris,9).toString(),tbObat.getValueAt(baris,7).toString(),tbObat.getValueAt(baris,10).toString(),tbObat.getValueAt(baris,11).toString(),
                tbObat.getValueAt(baris,13).toString(),Valid.MaxTeks(tbObat.getValueAt(baris,3).toString(),150),akses.getkode()
            },"no_rawat=?","id_servicerequest=?,no_rujukan_satusehat=?,id_task=?,id_careplan=?,id_faskes_perujuk=?,nm_faskes_perujuk=?,tanggal=now(),nip=?",8,new String[]{
                tbObat.getValueAt(baris,9).toString(),tbObat.getValueAt(baris,7).toString(),tbObat.getValueAt(baris,10).toString(),tbObat.getValueAt(baris,11).toString(),
                tbObat.getValueAt(baris,13).toString(),Valid.MaxTeks(tbObat.getValueAt(baris,3).toString(),150),akses.getkode(),TNoRw.getText().trim()
            })==true){
            tbObat.setValueAt(TNoRw.getText().trim(),baris,8);
            JOptionPane.showMessageDialog(null,"Rujukan berhasil dihubungkan dengan No.Rawat "+TNoRw.getText().trim()+". Silahkan kirim atau update Encounter pasien tersebut..!!");
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, rujukan gagal dihubungkan..!!");
        }
    }

    private String getJawaban(JsonNode task) {
        for(JsonNode list:task.path("output")){
            if(list.path("type").path("coding").path(0).path("code").asText().equals("response-referral-task")){
                if(list.path("valueCoding").path("code").asText().equals("accepted")){
                    return "Diterima";
                }else if(list.path("valueCoding").path("code").asText().equals("rejected")){
                    return "Ditolak";
                }
            }
        }
        return (task.path("status").asText().equals("cancelled")?"Dibatalkan":"Menunggu");
    }

    private String getJenis(JsonNode rujukan) {
        switch (rujukan.path("code").path("coding").path(0).path("code").asText()) {
            case "737481003":
                return "Ranap";
            case "385868005":
                return "IGD";
            case "737492002":
                return "Ralan";
            default:
                return "";
        }
    }

    private String getNomorRujukan(JsonNode rujukan) {
        for(JsonNode list:rujukan.path("identifier")){
            if(list.path("system").asText().contains("referral-number-satusehat")){
                return list.path("value").asText();
            }
        }
        return "";
    }

    private String getNamaFaskes(JsonNode faskes) {
        if(!faskes.path("display").asText().equals("")){
            return faskes.path("display").asText();
        }
        String id=getID(faskes);
        if((!id.equals(""))&&(!namafaskes.containsKey(id))){
            JsonNode organisasi=api.get("/Organization/"+id);
            namafaskes.put(id,(organisasi==null?id:organisasi.path("name").asText()));
        }
        return (id.equals("")?"":namafaskes.get(id));
    }

    private String getID(JsonNode referensi) {
        String id=referensi.path("reference").asText();
        return (id.contains("/")?id.substring(id.lastIndexOf("/")+1):"");
    }

    //waktu Satu Sehat memakai UTC
    private String getTanggal(String waktu) {
        try {
            return OffsetDateTime.parse(waktu).atZoneSameInstant(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (Exception e) {
            return "";
        }
    }

    public void isCek(){
        BtnTerima.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnTolak.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnDetail.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnHubungkan.setEnabled(akses.getsisrute_rujukan_masuk());
        BtnPrint.setEnabled(akses.getsisrute_rujukan_masuk());
    }

    public void setNoRm(String norawat) {
        TNoRw.setText(norawat);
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
