/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgAdmin.java
 *
 * Created on 21 Jun 10, 20:53:44
 */

package keuangan;

import fungsi.WarnaTable;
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
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author perpustakaan
 */
public class DlgRekapPerShift extends javax.swing.JDialog {
    private final DefaultTableModel tabModeRalan,tabModeRanap,tabModePemasukan,tabModePengeluaran,tabModeDeposit;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement psjamshift,pspasienralan,psbilling,pspasienranap,pspemasukan,pspengeluaran,psdeposit;
    private ResultSet rs,rspasien,rsbilling;
    private String tanggal2="";
    private int i;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private double all=0,Laborat=0,Radiologi=0,Obat=0,Ralan_Dokter=0,Ralan_Dokter_Paramedis=0,Ralan_Paramedis=0,Tambahan=0,Potongan=0,Registrasi=0,Service=0,
                    ttlLaborat=0,ttlRadiologi=0,ttlObat=0,ttlRalan_Dokter=0,ttlRalan_Paramedis=0,ttlTambahan=0,ttlPotongan=0,ttlRegistrasi=0,ttlOperasi=0,
                    ttlRanap_Dokter=0,ttlRanap_Paramedis=0,ttlKamar=0,ttlHarian=0,ttlRetur_Obat=0,ttlResep_Pulang=0,ttlService=0,
                    Retur_Obat=0,Resep_Pulang=0,Harian=0,Kamar=0,Operasi=0,Ranap_Dokter=0,Ranap_Dokter_Paramedis=0,Ranap_Paramedis=0;
    /** Creates new form DlgAdmin
     * @param parent
     * @param modal */
    public DlgRekapPerShift(java.awt.Frame parent, boolean modal) {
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
        this.setLocation(10,10);
        setSize(457,249);
        tabModeRalan=new DefaultTableModel(null,new Object[]{
            "Tanggal","No.Nota","Nama Pasien","Jenis Bayar","Perujuk","Registrasi","Obat+Emb+Tsl",
            "Paket Tindakan","Operasi","Laborat","Radiologi","Tambahan","Potongan","Total","Dokter"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbRalan.setModel(tabModeRalan);
        tbRalan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRalan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbRalan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(170);
            }else if(i==3){
                column.setPreferredWidth(85);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else{
                column.setPreferredWidth(85);
            }
        }

        tbRalan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeRanap=new DefaultTableModel(null,new Object[]{
            "Tanggal","No.Nota","Nama Pasien","Jenis Bayar","Perujuk","Registrasi","Tindakan","Obt+Emb+Tsl",
            "Retur Obat","Resep Pulang","Laborat","Radiologi","Potongan","Tambahan","Kamar+Service","Operasi","Harian","Total"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbRanap.setModel(tabModeRanap);        
        tbRanap.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbRanap.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 18; i++) {
            TableColumn column = tbRanap.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(170);
            }else if(i==3){
                column.setPreferredWidth(85);
            }else if(i==4){
                column.setPreferredWidth(90);
            }else if(i==17){
                column.setPreferredWidth(100);
            }else{
                column.setPreferredWidth(75);
            }
        }
        tbRanap.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModePemasukan=new DefaultTableModel(null,new Object[]{
            "Tanggal","Kategori","Pemasukan","Keterangan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbPemasukan.setModel(tabModePemasukan);
        tbPemasukan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPemasukan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbPemasukan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(230);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(190);
            }
        }

        tbPemasukan.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeDeposit=new DefaultTableModel(null,new Object[]{
                "Tanggal","No.Deposit","No.Rawat","No.RM","Pasien","Besar Deposit"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbDeposit.setModel(tabModeDeposit);
        tbDeposit.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDeposit.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 6; i++) {
            TableColumn column = tbDeposit.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(105);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(160);
            }else if(i==5){
                column.setPreferredWidth(100);
            }
        }

        tbDeposit.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModePengeluaran=new DefaultTableModel(null,new Object[]{
            "Tanggal","Kategori","Pengeluaran","Keterangan"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbPengeluaran.setModel(tabModePengeluaran);
        tbPengeluaran.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPengeluaran.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbPengeluaran.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(140);
            }else if(i==1){
                column.setPreferredWidth(230);
            }else if(i==2){
                column.setPreferredWidth(100);
            }else if(i==3){
                column.setPreferredWidth(190);
            }
        }

        tbPengeluaran.setDefaultRenderer(Object.class, new WarnaTable());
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
        panelGlass5 = new widget.panelisi();
        label12 = new widget.Label();
        Tgl1 = new widget.Tanggal();
        jLabel9 = new widget.Label();
        CmbStatus = new widget.ComboBox();
        BtnCari1 = new widget.Button();
        label19 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbRalan = new widget.Table();
        internalFrame3 = new widget.InternalFrame();
        Scroll2 = new widget.ScrollPane();
        tbRanap = new widget.Table();
        internalFrame4 = new widget.InternalFrame();
        Scroll3 = new widget.ScrollPane();
        tbPemasukan = new widget.Table();
        internalFrame6 = new widget.InternalFrame();
        Scroll5 = new widget.ScrollPane();
        tbDeposit = new widget.Table();
        internalFrame5 = new widget.InternalFrame();
        Scroll4 = new widget.ScrollPane();
        tbPengeluaran = new widget.Table();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Uang Pershift ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label12.setText("Tgl.Rekap :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass5.add(label12);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass5.add(Tgl1);

        jLabel9.setText("Shift :");
        jLabel9.setName("jLabel9"); // NOI18N
        jLabel9.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(jLabel9);

        CmbStatus.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "Pagi", "Siang", "Sore", "Malam" }));
        CmbStatus.setName("CmbStatus"); // NOI18N
        CmbStatus.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass5.add(CmbStatus);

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

        label19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass5.add(label19);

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

        TabRawat.setBackground(new java.awt.Color(255, 255, 255));
        TabRawat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 246, 236)));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbRalan.setToolTipText("");
        tbRalan.setName("tbRalan"); // NOI18N
        Scroll.setViewportView(tbRalan);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pendapatan Ralan", internalFrame2);

        internalFrame3.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll2.setName("Scroll2"); // NOI18N
        Scroll2.setOpaque(true);

        tbRanap.setAutoCreateRowSorter(false);
        tbRanap.setToolTipText("");
        tbRanap.setName("tbRanap"); // NOI18N
        Scroll2.setViewportView(tbRanap);

        internalFrame3.add(Scroll2, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pendapatan Ranap", internalFrame3);

        internalFrame4.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame4.setBorder(null);
        internalFrame4.setName("internalFrame4"); // NOI18N
        internalFrame4.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setOpaque(true);

        tbPemasukan.setAutoCreateRowSorter(false);
        tbPemasukan.setToolTipText("");
        tbPemasukan.setName("tbPemasukan"); // NOI18N
        tbPemasukan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPemasukanMouseClicked(evt);
            }
        });
        tbPemasukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbPemasukanKeyPressed(evt);
            }
        });
        Scroll3.setViewportView(tbPemasukan);

        internalFrame4.add(Scroll3, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pemasukan Lain-Lain", internalFrame4);

        internalFrame6.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame6.setBorder(null);
        internalFrame6.setName("internalFrame6"); // NOI18N
        internalFrame6.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);

        tbDeposit.setAutoCreateRowSorter(false);
        tbDeposit.setToolTipText("");
        tbDeposit.setName("tbDeposit"); // NOI18N
        tbDeposit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDepositMouseClicked(evt);
            }
        });
        tbDeposit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbDepositKeyPressed(evt);
            }
        });
        Scroll5.setViewportView(tbDeposit);

        internalFrame6.add(Scroll5, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Deposit", internalFrame6);

        internalFrame5.setBackground(new java.awt.Color(235, 255, 235));
        internalFrame5.setBorder(null);
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setOpaque(true);

        tbPengeluaran.setAutoCreateRowSorter(false);
        tbPengeluaran.setToolTipText("");
        tbPengeluaran.setName("tbPengeluaran"); // NOI18N
        tbPengeluaran.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPengeluaranMouseClicked(evt);
            }
        });
        tbPengeluaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbPengeluaranKeyPressed(evt);
            }
        });
        Scroll4.setViewportView(tbPengeluaran);

        internalFrame5.add(Scroll4, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Rekap Pengeluaran Harian", internalFrame5);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();        
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
       if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,Tgl1);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        switch (TabRawat.getSelectedIndex()) {
            case 0:
                runBackground(() ->tampilralan());
                break;
            case 1:
                runBackground(() ->tampilranap());
                break;
            case 2:
                runBackground(() ->tampilpemasukan());
                break;
            case 3:
                runBackground(() ->tampildeposit());
                break;
            case 4:
                runBackground(() ->tampilpengeluaran());
                break;
            default:
                break;
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnCari1,BtnKeluar);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        switch (TabRawat.getSelectedIndex()) {
            case 0:
                if(tabModeRalan.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                }else if(tabModeRalan.getRowCount()!=0){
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
                                                    append("<font size='2' face='Tahoma'>REKAP PENDAPATAN RALAN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obat+Emb+Tsl</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket Tindakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeRalan.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,14).toString()).append("</td>").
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

                                f = new File("RekapPendapatanRalan.html");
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
                                                    append("<font size='2' face='Tahoma'>REKAP PENDAPATAN RALAN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obat+Emb+Tsl</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket Tindakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeRalan.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,14).toString()).append("</td>").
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

                                f = new File("RekapPendapatanRalan.wps");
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
                                                    append("<font size='2' face='Tahoma'>REKAP PENDAPATAN RALAN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obat+Emb+Tsl</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Paket Tindakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeRalan.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRalan.getValueAt(i,14).toString()).append("</td>").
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

                                f = new File("RekapPendapatanRalan.xls");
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
                                    "\"Tanggal\";\"No.Nota\";\"Nama Pasien\";\"Jenis Bayar\";\"Perujuk\";\"Registrasi\";\"Obat+Emb+Tsl\";\"Paket Tindakan\";\"Operasi\";\"Laborat\";\"Radiologi\";\"Tambahan\";\"Potongan\";\"Total\";\"Dokter\"\n"
                                );
                                for(i=0;i<tabModeRalan.getRowCount();i++){
                                    htmlContent.append("\"").append(tbRalan.getValueAt(i,0).toString()).append("\";\"").append(tbRalan.getValueAt(i,1).toString()).append("\";\"").append(tbRalan.getValueAt(i,2).toString()).append("\";\"").append(tbRalan.getValueAt(i,3).toString()).append("\";\"").append(tbRalan.getValueAt(i,4).toString()).append("\";\"").append(tbRalan.getValueAt(i,5).toString()).append("\";\"").append(tbRalan.getValueAt(i,6).toString()).append("\";\"").append(tbRalan.getValueAt(i,7).toString()).append("\";\"").append(tbRalan.getValueAt(i,8).toString()).append("\";\"").append(tbRalan.getValueAt(i,9).toString()).append("\";\"").append(tbRalan.getValueAt(i,10).toString()).append("\";\"").append(tbRalan.getValueAt(i,11).toString()).append("\";\"").append(tbRalan.getValueAt(i,12).toString()).append("\";\"").append(tbRalan.getValueAt(i,13).toString()).append("\";\"").append(tbRalan.getValueAt(i,14).toString()).append("\"\n");
                                }
                                f = new File("RekapPendapatanRalan.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;

                            case "Laporan 5 (Jasper)":
                                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

                                StringBuilder iyemcetak = new StringBuilder();
                                for(int r=0;r<tabModeRalan.getRowCount();r++){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,3).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,4).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,5).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,6).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,7).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,8).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,9).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,10).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,11).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,12).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabModeRalan.getValueAt(r,13).toString().replaceAll("'","`"))).append("\"").
                                                append("},");
                                }

                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                Valid.MyReportjson("rptRekapPendapatanRalan.jasper","report","::[ Rekap Pendapatan Ralan ]::",iyemcetak,param);
                                iyemcetak=null;
                                this.setCursor(Cursor.getDefaultCursor());

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }   break;
            case 1:
                if(tabModeRanap.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                }else if(tabModeRanap.getRowCount()!=0){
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
                                                append("<td valign='top' colspan='18' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP PENDAPATAN RANAP<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tindakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obt+Emb+Tsl</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Retur Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Resep Pulang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar+Service</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harian</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeRanap.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,17).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1980px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("RekapPendapatanRanap.html");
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
                                                append("<td valign='top' colspan='18' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP PENDAPATAN RANAP<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tindakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obt+Emb+Tsl</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Retur Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Resep Pulang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar+Service</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harian</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeRanap.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,17).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1980px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("RekapPendapatanRanap.wps");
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
                                                append("<td valign='top' colspan='18' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP PENDAPATAN RANAP<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Nota</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Bayar</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perujuk</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Registrasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tindakan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Obt+Emb+Tsl</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Retur Obat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Resep Pulang</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laborat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Radiologi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Potongan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tambahan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar+Service</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harian</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeRanap.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,5).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,6).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,7).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,8).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,9).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,10).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,11).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,12).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,13).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,14).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,15).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,16).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbRanap.getValueAt(i,17).toString()).append("</td>").
                                                append("</tr>");
                                }
                                LoadHTML.setText(
                                    "<html>"+
                                      "<table width='1980px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent.toString()+
                                      "</table>"+
                                    "</html>"
                                );
                                htmlContent=null;

                                f = new File("RekapPendapatanRanap.xls");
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
                                    "\"Tanggal\";\"No.Nota\";\"Nama Pasien\";\"Jenis Bayar\";\"Perujuk\";\"Registrasi\";\"Tindakan\";\"Obt+Emb+Tsl\";\"Retur Obat\";\"Resep Pulang\";\"Laborat\";\"Radiologi\";\"Potongan\";\"Tambahan\";\"Kamar+Service\";\"Operasi\";\"Harian\";\"Total\"\n"
                                );
                                for(i=0;i<tabModeRanap.getRowCount();i++){
                                    htmlContent.append("\"").append(tbRanap.getValueAt(i,0).toString()).append("\";\"").append(tbRanap.getValueAt(i,1).toString()).append("\";\"").append(tbRanap.getValueAt(i,2).toString()).append("\";\"").append(tbRanap.getValueAt(i,3).toString()).append("\";\"").append(tbRanap.getValueAt(i,4).toString()).append("\";\"").append(tbRanap.getValueAt(i,5).toString()).append("\";\"").append(tbRanap.getValueAt(i,6).toString()).append("\";\"").append(tbRanap.getValueAt(i,7).toString()).append("\";\"").append(tbRanap.getValueAt(i,8).toString()).append("\";\"").append(tbRanap.getValueAt(i,9).toString()).append("\";\"").append(tbRanap.getValueAt(i,10).toString()).append("\";\"").append(tbRanap.getValueAt(i,11).toString()).append("\";\"").append(tbRanap.getValueAt(i,12).toString()).append("\";\"").append(tbRanap.getValueAt(i,13).toString()).append("\";\"").append(tbRanap.getValueAt(i,14).toString()).append("\";\"").append(tbRanap.getValueAt(i,15).toString()).append("\";\"").append(tbRanap.getValueAt(i,16).toString()).append("\";\"").append(tbRanap.getValueAt(i,17).toString()).append("\"\n");
                                }
                                f = new File("RekapPendapatanRanap.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;

                            case "Laporan 5 (Jasper)":
                                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

                                StringBuilder iyemcetak = new StringBuilder();
                                for(int r=0;r<tabModeRanap.getRowCount();r++){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,3).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,4).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,5).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp7\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,6).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp8\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,7).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp9\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,8).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp10\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,9).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp11\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,10).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp12\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,11).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp13\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,12).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp14\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,13).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp15\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,14).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp16\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,15).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp17\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,16).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp18\":\"").append(Valid.teksJson(tabModeRanap.getValueAt(r,17).toString().replaceAll("'","`"))).append("\"").
                                                append("},");
                                }

                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                Valid.MyReportjson("rptRekapPendapatanRanap.jasper","report","::[ Rekap Pendapatan Ranap ]::",iyemcetak,param);
                                iyemcetak=null;
                                this.setCursor(Cursor.getDefaultCursor());

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }   break;
            case 2:
                if(tabModePemasukan.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                }else if(tabModePemasukan.getRowCount()!=0){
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
                                                    append("<font size='2' face='Tahoma'>REKAP PEMASUKAN LAIN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemasukan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModePemasukan.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,3).toString()).append("</td>").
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

                                f = new File("RekapPemasukanLain.html");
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
                                                    append("<font size='2' face='Tahoma'>REKAP PEMASUKAN LAIN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemasukan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModePemasukan.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,3).toString()).append("</td>").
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

                                f = new File("RekapPemasukanLain.wps");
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
                                                    append("<font size='2' face='Tahoma'>REKAP PEMASUKAN LAIN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pemasukan</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModePemasukan.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPemasukan.getValueAt(i,3).toString()).append("</td>").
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

                                f = new File("RekapPemasukanLain.xls");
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
                                    "\"Tanggal\";\"Kategori\";\"Pemasukan\";\"Keterangan\"\n"
                                );
                                for(i=0;i<tabModePemasukan.getRowCount();i++){
                                    htmlContent.append("\"").append(tbPemasukan.getValueAt(i,0).toString()).append("\";\"").append(tbPemasukan.getValueAt(i,1).toString()).append("\";\"").append(tbPemasukan.getValueAt(i,2).toString()).append("\";\"").append(tbPemasukan.getValueAt(i,3).toString()).append("\"\n");
                                }
                                f = new File("RekapPemasukanLain.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;

                            case "Laporan 5 (Jasper)":
                                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

                                StringBuilder iyemcetak = new StringBuilder();
                                for(int r=0;r<tabModePemasukan.getRowCount();r++){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabModePemasukan.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabModePemasukan.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabModePemasukan.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabModePemasukan.getValueAt(r,3).toString().replaceAll("'","`"))).append("\"").
                                                append("},");
                                }

                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                Valid.MyReportjson("rptRekapPemasukanLain.jasper","report","::[ Rekap Pemasukan Lain ]::",iyemcetak,param);
                                iyemcetak=null;
                                this.setCursor(Cursor.getDefaultCursor());

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }   break;
            case 3:
                if(tabModeDeposit.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                }else if(tabModeDeposit.getRowCount()!=0){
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
                                                append("<td valign='top' colspan='6' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP DEPOSIT<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Deposit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Besar Deposit</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeDeposit.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,5).toString()).append("</td>").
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

                                f = new File("RekapDeposit.html");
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
                                                append("<td valign='top' colspan='6' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP DEPOSIT<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Deposit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Besar Deposit</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeDeposit.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,5).toString()).append("</td>").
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

                                f = new File("RekapDeposit.wps");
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
                                                append("<td valign='top' colspan='6' align='center'>").
                                                    append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                                    append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                                    append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                                    append("<font size='2' face='Tahoma'>REKAP DEPOSIT<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Deposit</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Besar Deposit</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModeDeposit.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,3).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,4).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbDeposit.getValueAt(i,5).toString()).append("</td>").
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

                                f = new File("RekapDeposit.xls");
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
                                    "\"Tanggal\";\"No.Deposit\";\"No.Rawat\";\"No.RM\";\"Pasien\";\"Besar Deposit\"\n"
                                );
                                for(i=0;i<tabModeDeposit.getRowCount();i++){
                                    htmlContent.append("\"").append(tbDeposit.getValueAt(i,0).toString()).append("\";\"").append(tbDeposit.getValueAt(i,1).toString()).append("\";\"").append(tbDeposit.getValueAt(i,2).toString()).append("\";\"").append(tbDeposit.getValueAt(i,3).toString()).append("\";\"").append(tbDeposit.getValueAt(i,4).toString()).append("\";\"").append(tbDeposit.getValueAt(i,5).toString()).append("\"\n");
                                }
                                f = new File("RekapDeposit.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;

                            case "Laporan 5 (Jasper)":
                                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

                                StringBuilder iyemcetak = new StringBuilder();
                                for(int r=0;r<tabModeDeposit.getRowCount();r++){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabModeDeposit.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabModeDeposit.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabModeDeposit.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabModeDeposit.getValueAt(r,3).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp5\":\"").append(Valid.teksJson(tabModeDeposit.getValueAt(r,4).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp6\":\"").append(Valid.teksJson(tabModeDeposit.getValueAt(r,5).toString().replaceAll("'","`"))).append("\"").
                                                append("},");
                                }

                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                Valid.MyReportjson("rptRekapDeposit.jasper","report","::[ Rekap Deposit ]::",iyemcetak,param);
                                iyemcetak=null;
                                this.setCursor(Cursor.getDefaultCursor());

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }   break;
            case 4:
                if(tabModePengeluaran.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
                }else if(tabModePengeluaran.getRowCount()!=0){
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
                                                    append("<font size='2' face='Tahoma'>REKAP PENGELUARAN HARIAN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pengeluaran</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModePengeluaran.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,3).toString()).append("</td>").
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

                                f = new File("RekapPengeluaranHarian.html");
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
                                                    append("<font size='2' face='Tahoma'>REKAP PENGELUARAN HARIAN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pengeluaran</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModePengeluaran.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,3).toString()).append("</td>").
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

                                f = new File("RekapPengeluaranHarian.wps");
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
                                                    append("<font size='2' face='Tahoma'>REKAP PENGELUARAN HARIAN<br><br></font>").
                                                append("</td>").
                                            append("</tr>").
                                            append("<tr class='isi'>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kategori</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pengeluaran</b></td>").
                                                append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan</b></td>").
                                            append("</tr>");
                                for(i=0;i<tabModePengeluaran.getRowCount();i++){
                                    htmlContent.append("<tr class='isi'>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,0).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,1).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,2).toString()).append("</td>").
                                                    append("<td valign='top'>").append(tbPengeluaran.getValueAt(i,3).toString()).append("</td>").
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

                                f = new File("RekapPengeluaranHarian.xls");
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
                                    "\"Tanggal\";\"Kategori\";\"Pengeluaran\";\"Keterangan\"\n"
                                );
                                for(i=0;i<tabModePengeluaran.getRowCount();i++){
                                    htmlContent.append("\"").append(tbPengeluaran.getValueAt(i,0).toString()).append("\";\"").append(tbPengeluaran.getValueAt(i,1).toString()).append("\";\"").append(tbPengeluaran.getValueAt(i,2).toString()).append("\";\"").append(tbPengeluaran.getValueAt(i,3).toString()).append("\"\n");
                                }
                                f = new File("RekapPengeluaranHarian.csv");
                                bw = new BufferedWriter(new FileWriter(f));
                                bw.write(htmlContent.toString());
                                bw.close();
                                htmlContent=null;
                                Valid.panggilUrl2(f.toString());
                                break;

                            case "Laporan 5 (Jasper)":
                                this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

                                StringBuilder iyemcetak = new StringBuilder();
                                for(int r=0;r<tabModePengeluaran.getRowCount();r++){
                                    iyemcetak.append("{").
                                                    append("\"temp1\":\"").append(Valid.teksJson(tabModePengeluaran.getValueAt(r,0).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp2\":\"").append(Valid.teksJson(tabModePengeluaran.getValueAt(r,1).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp3\":\"").append(Valid.teksJson(tabModePengeluaran.getValueAt(r,2).toString().replaceAll("'","`"))).append("\",").
                                                    append("\"temp4\":\"").append(Valid.teksJson(tabModePengeluaran.getValueAt(r,3).toString().replaceAll("'","`"))).append("\"").
                                                append("},");
                                }

                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                                Valid.MyReportjson("rptRekapPengeluaranHarian.jasper","report","::[ Rekap Pengeluaran Harian ]::",iyemcetak,param);
                                iyemcetak=null;
                                this.setCursor(Cursor.getDefaultCursor());

                                break;
                        }
                    }catch(Exception e){
                        System.out.println("Notifikasi : "+e);
                    }
                }   break;
            default:
                break;
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        TabRawatMouseClicked(null);
    }//GEN-LAST:event_BtnCari1ActionPerformed

    private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            TabRawatMouseClicked(null);
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            Valid.pindah(evt, Tgl1, BtnPrint);
        }
    }//GEN-LAST:event_BtnCari1KeyPressed

    private void tbPemasukanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPemasukanMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPemasukanMouseClicked

    private void tbPemasukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPemasukanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPemasukanKeyPressed

    private void tbPengeluaranMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPengeluaranMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPengeluaranMouseClicked

    private void tbPengeluaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPengeluaranKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbPengeluaranKeyPressed

    private void tbDepositMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDepositMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tbDepositMouseClicked

    private void tbDepositKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbDepositKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbDepositKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgRekapPerShift dialog = new DlgRekapPerShift(new javax.swing.JFrame(), true);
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
    private widget.ComboBox CmbStatus;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll2;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane Scroll5;
    private widget.TabPane TabRawat;
    private widget.Tanggal Tgl1;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.InternalFrame internalFrame4;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame6;
    private widget.Label jLabel9;
    private widget.Label label12;
    private widget.Label label19;
    private widget.panelisi panelGlass5;
    private widget.Table tbDeposit;
    private widget.Table tbPemasukan;
    private widget.Table tbPengeluaran;
    private widget.Table tbRalan;
    private widget.Table tbRanap;
    // End of variables declaration//GEN-END:variables

    private void tampilralan() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModeRalan);
        try{      
            psjamshift=koneksi.prepareStatement("select * from closing_kasir where shift like ? ");
            try {
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModeRalan.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"","","","","","","","","","","","",""
                    });
                    pspasienralan= koneksi.prepareStatement("select reg_periksa.no_rawat,nota_jalan.no_nota,pasien.nm_pasien,nota_jalan.tanggal,nota_jalan.jam,dokter.nm_dokter,penjab.png_jawab "+
                        "from reg_periksa inner join pasien inner join penjab inner join dokter inner join nota_jalan "+
                        "on reg_periksa.no_rkm_medis=pasien.no_rkm_medis and reg_periksa.kd_pj=penjab.kd_pj and "+
                        "reg_periksa.kd_dokter=dokter.kd_dokter and reg_periksa.no_rawat=nota_jalan.no_rawat where reg_periksa.status_lanjut='Ralan' and "+
                        "reg_periksa.no_rawat not in (select piutang_pasien.no_rawat from piutang_pasien where piutang_pasien.no_rawat=reg_periksa.no_rawat) and "+
                        "concat(nota_jalan.tanggal,' ',nota_jalan.jam) between ? and ? order by nota_jalan.no_nota");
                    try {
                        pspasienralan.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspasienralan.setString(2,tanggal2);
                        }else{
                            pspasienralan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        rspasien=pspasienralan.executeQuery();
                        all=0;ttlLaborat=0;ttlRadiologi=0;ttlObat=0;ttlRalan_Dokter=0;ttlOperasi=0;
                        ttlRalan_Paramedis=0;ttlTambahan=0;ttlPotongan=0;ttlRegistrasi=0;                
                        i=1;
                        while(rspasien.next()){
                            Operasi=0;Laborat=0;Radiologi=0;Obat=0;Ralan_Dokter=0;Ralan_Dokter_Paramedis=0;Ralan_Paramedis=0;Tambahan=0;Potongan=0;Registrasi=0;
                            psbilling=koneksi.prepareStatement("select billing.nm_perawatan,billing.totalbiaya,billing.status from billing where billing.no_rawat=? ");
                            try {
                                psbilling.setString(1,rspasien.getString("no_rawat"));
                                rsbilling=psbilling.executeQuery(); 
                                while(rsbilling.next()){
                                    switch (rsbilling.getString("status")) {
                                        case "Laborat":
                                            ttlLaborat=ttlLaborat+rsbilling.getDouble("totalbiaya");
                                            Laborat=Laborat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Radiologi":
                                            ttlRadiologi=ttlRadiologi+rsbilling.getDouble("totalbiaya");
                                            Radiologi=Radiologi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Operasi":
                                            ttlOperasi=ttlOperasi+rsbilling.getDouble("totalbiaya");
                                            Operasi=Operasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Obat":
                                            ttlObat=ttlObat+rsbilling.getDouble("totalbiaya");
                                            Obat=Obat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Dokter":
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter=Ralan_Dokter+rsbilling.getDouble("totalbiaya");
                                            break;     
                                        case "Ralan Dokter Paramedis":
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter_Paramedis=Ralan_Dokter_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;    
                                        case "Ralan Paramedis":
                                            ttlRalan_Paramedis=ttlRalan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            Ralan_Paramedis=Ralan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Tambahan":
                                            ttlTambahan=ttlTambahan+rsbilling.getDouble("totalbiaya");
                                            Tambahan=Tambahan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Potongan":
                                            ttlPotongan=ttlPotongan+rsbilling.getDouble("totalbiaya");
                                            Potongan=Potongan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Registrasi":
                                            ttlRegistrasi=ttlRegistrasi+rsbilling.getDouble("totalbiaya");
                                            Registrasi=Registrasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                    }                        
                                }
                                all=all+Operasi+Laborat+Radiologi+Obat+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Registrasi;
                                tabModeRalan.addRow(new Object[]{
                                    i+". "+rspasien.getString("tanggal")+" "+rspasien.getString("jam"),rspasien.getString("no_nota"),
                                    rspasien.getString("nm_pasien"),rspasien.getString("png_jawab"),Sequel.cariIsi("select perujuk from rujuk_masuk where no_rawat=?",rspasien.getString("no_rawat")),
                                    Valid.SetAngka(Registrasi),Valid.SetAngka(Obat),Valid.SetAngka(Ralan_Dokter+Ralan_Paramedis+Ralan_Dokter_Paramedis),
                                    Valid.SetAngka(Operasi),Valid.SetAngka(Laborat),Valid.SetAngka(Radiologi),Valid.SetAngka(Tambahan),Valid.SetAngka(Potongan),
                                    Valid.SetAngka(Operasi+Laborat+Radiologi+Obat+Ralan_Dokter+Ralan_Paramedis+Ralan_Dokter_Paramedis+Tambahan+Potongan+Registrasi),
                                    rspasien.getString("nm_dokter")                        
                                });
                                i++;
                            } catch (Exception e) {
                                System.out.println("Notifikasi : "+e);
                            } finally{
                                if(rsbilling!=null){
                                    rsbilling.close();
                                }
                                if(psbilling!=null){
                                    psbilling.close();
                                }
                            } 
                        }
                        tabModeRalan.addRow(new Object[] {
                            "   >> Total",":","","","",
                            Valid.SetAngka(ttlRegistrasi),
                            Valid.SetAngka(ttlObat),
                            Valid.SetAngka(ttlRalan_Dokter+ttlRalan_Paramedis),
                            Valid.SetAngka(ttlOperasi),
                            Valid.SetAngka(ttlLaborat),
                            Valid.SetAngka(ttlRadiologi),
                            Valid.SetAngka(ttlTambahan),
                            Valid.SetAngka(ttlPotongan),
                            Valid.SetAngka(ttlOperasi+ttlLaborat+ttlRadiologi+ttlObat+ttlRalan_Dokter+ttlRalan_Paramedis+
                                    ttlTambahan+ttlPotongan+ttlRegistrasi),""
                        });
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rspasien!=null){
                            rspasien.close();
                        }
                        if(pspasienralan!=null){
                            pspasienralan.close();
                        }
                    } 
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            }  
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());
    }
    
    private void tampilranap() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModeRanap);
        try{
            psjamshift=koneksi.prepareStatement("select * from closing_kasir where shift like ? ");
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModeRanap.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"","","","","","","","","","","","","","","",""
                    });
                    pspasienranap=koneksi.prepareStatement("select reg_periksa.no_rawat,nota_inap.no_nota,pasien.nm_pasien,nota_inap.tanggal,nota_inap.jam,penjab.png_jawab "+
                        "from reg_periksa inner join pasien inner join penjab inner join nota_inap "+
                        "on reg_periksa.no_rkm_medis=pasien.no_rkm_medis and reg_periksa.kd_pj=penjab.kd_pj and "+
                        "reg_periksa.no_rawat=nota_inap.no_rawat where reg_periksa.status_lanjut='Ranap' and "+
                        "reg_periksa.no_rawat not in (select piutang_pasien.no_rawat from piutang_pasien where piutang_pasien.no_rawat=reg_periksa.no_rawat) and "+
                        "concat(nota_inap.tanggal,' ',nota_inap.jam) between ? and ? order by nota_inap.no_nota");
                    try{
                        pspasienranap.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspasienranap.setString(2,tanggal2);
                        }else{
                            pspasienranap.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rspasien=pspasienranap.executeQuery();
                        all=0;ttlLaborat=0;ttlRadiologi=0;ttlOperasi=0;ttlObat=0;
                        ttlRanap_Dokter=0;ttlRanap_Paramedis=0;ttlRalan_Dokter=0;
                        ttlRalan_Paramedis=0;ttlTambahan=0;ttlPotongan=0;ttlKamar=0;ttlService=0;
                        ttlRegistrasi=0;ttlHarian=0;ttlRetur_Obat=0;ttlResep_Pulang=0;
                        i=1;
                        while(rspasien.next()){
                            Ralan_Dokter=0;Laborat=0;Radiologi=0;Obat=0;Ralan_Paramedis=0;Tambahan=0;
                            Potongan=0;Registrasi=0;Retur_Obat=0;Resep_Pulang=0;Harian=0;Kamar=0;Service=0;
                            Ralan_Dokter_Paramedis=0;Operasi=0;Ranap_Dokter=0;Ranap_Dokter_Paramedis=0;
                            Ranap_Paramedis=0;
                            psbilling=koneksi.prepareStatement("select billing.nm_perawatan,billing.totalbiaya,billing.status from billing where billing.no_rawat=? ");
                            try{
                                psbilling.setString(1,rspasien.getString("no_rawat"));
                                rsbilling=psbilling.executeQuery(); 
                                while(rsbilling.next()){
                                    switch (rsbilling.getString("status")) {
                                        case "Laborat":                    
                                            ttlLaborat=ttlLaborat+rsbilling.getDouble("totalbiaya");
                                            Laborat=Laborat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Radiologi":                    
                                            ttlRadiologi=ttlRadiologi+rsbilling.getDouble("totalbiaya");
                                            Radiologi=Radiologi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Operasi":                    
                                            ttlOperasi=ttlOperasi+rsbilling.getDouble("totalbiaya");
                                            Operasi=Operasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Obat":                    
                                            ttlObat=ttlObat+rsbilling.getDouble("totalbiaya");
                                            Obat=Obat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ranap Dokter":
                                            ttlRanap_Dokter=ttlRanap_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ranap_Dokter=Ranap_Dokter+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ranap Dokter Paramedis":                    
                                            ttlRanap_Dokter=ttlRanap_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ranap_Dokter_Paramedis=Ranap_Dokter_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ranap Paramedis":                    
                                            ttlRanap_Paramedis=ttlRanap_Paramedis+rsbilling.getDouble("totalbiaya");
                                            Ranap_Paramedis=Ranap_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Dokter":                    
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter=Ralan_Dokter+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Dokter Paramedis":                    
                                            ttlRalan_Dokter=ttlRalan_Dokter+rsbilling.getDouble("totalbiaya");
                                            Ralan_Dokter_Paramedis=Ralan_Dokter_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Ralan Paramedis":
                                            ttlRalan_Paramedis=ttlRalan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            Ralan_Paramedis=Ralan_Paramedis+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Tambahan":                    
                                            ttlTambahan=ttlTambahan+rsbilling.getDouble("totalbiaya");
                                            Tambahan=Tambahan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Potongan":                    
                                            ttlPotongan=ttlPotongan+rsbilling.getDouble("totalbiaya");
                                            Potongan=Potongan+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Kamar":                    
                                            ttlKamar=ttlKamar+rsbilling.getDouble("totalbiaya");
                                            Kamar=Kamar+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Registrasi":                    
                                            ttlRegistrasi=ttlRegistrasi+rsbilling.getDouble("totalbiaya");
                                            Registrasi=Registrasi+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Harian":                    
                                            ttlHarian=ttlHarian+rsbilling.getDouble("totalbiaya");
                                            Harian=Harian+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Retur Obat":                    
                                            ttlRetur_Obat=ttlRetur_Obat+rsbilling.getDouble("totalbiaya");
                                            Retur_Obat=Retur_Obat+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Resep Pulang":                    
                                            ttlResep_Pulang=ttlResep_Pulang+rsbilling.getDouble("totalbiaya");
                                            Resep_Pulang=Resep_Pulang+rsbilling.getDouble("totalbiaya");
                                            break;
                                        case "Service":                    
                                            ttlService=ttlService+rsbilling.getDouble("totalbiaya");
                                            Service=Service+rsbilling.getDouble("totalbiaya");
                                            break;
                                    }                        
                                }
                                tabModeRanap.addRow(new Object[]{
                                    i+". "+rspasien.getString("tanggal")+" "+rspasien.getString("jam"),rspasien.getString("no_nota"),
                                    rspasien.getString("nm_pasien"),rspasien.getString("png_jawab"),
                                    Sequel.cariIsi("select perujuk from rujuk_masuk where no_rawat=?",rspasien.getString("no_rawat")),Valid.SetAngka(Registrasi),
                                    Valid.SetAngka(Ranap_Dokter+Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis),
                                    Valid.SetAngka(Obat),Valid.SetAngka(Retur_Obat),Valid.SetAngka(Resep_Pulang),Valid.SetAngka(Laborat),Valid.SetAngka(Radiologi),Valid.SetAngka(Potongan),
                                    Valid.SetAngka(Tambahan),Valid.SetAngka(Kamar+Service),Valid.SetAngka(Operasi),Valid.SetAngka(Harian),Valid.SetAngka(Laborat+Radiologi+Operasi+Obat+Ranap_Dokter+
                                            Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Kamar+Registrasi+Harian+Retur_Obat+Resep_Pulang+Service)
                                });
                                all=all+Laborat+Radiologi+Operasi+Obat+Ranap_Dokter+Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Kamar+Registrasi+Harian+Retur_Obat+Resep_Pulang+Service;
                                i++;
                            } catch (Exception e) {
                                System.out.println("Notifikasi : "+e);
                            } finally{
                                if(rsbilling!=null){
                                    rsbilling.close();
                                }
                                if(psbilling!=null){
                                    psbilling.close();
                                }
                            } 
                        }
                        tabModeRanap.addRow(new Object[]{
                            "   >> Total ",":","","","",Valid.SetAngka(ttlRegistrasi),Valid.SetAngka(ttlRanap_Dokter+ttlRanap_Paramedis+ttlRalan_Dokter+ttlRalan_Paramedis),
                            Valid.SetAngka(ttlObat),Valid.SetAngka(ttlRetur_Obat),Valid.SetAngka(ttlResep_Pulang),Valid.SetAngka(ttlLaborat),Valid.SetAngka(ttlRadiologi),Valid.SetAngka(ttlPotongan),
                            Valid.SetAngka(ttlTambahan),Valid.SetAngka(ttlKamar+ttlService),Valid.SetAngka(ttlOperasi),Valid.SetAngka(ttlHarian),Valid.SetAngka(all)
                        });
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rspasien!=null){
                            rspasien.close();
                        }
                        if(pspasienranap!=null){
                            pspasienranap.close();
                        }
                    }  
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());        
    }
    
    private void tampilpemasukan() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModePemasukan);
        try{
            psjamshift=koneksi.prepareStatement("select * from closing_kasir where shift like ? ");
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModePemasukan.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"",""
                    });
                    pspemasukan=koneksi.prepareStatement("select pemasukan_lain.tanggal, pemasukan_lain.keterangan, pemasukan_lain.besar, kategori_pemasukan_lain.nama_kategori "+
                        "from pemasukan_lain inner join kategori_pemasukan_lain on pemasukan_lain.kode_kategori=kategori_pemasukan_lain.kode_kategori "+
                        "where pemasukan_lain.tanggal between ? and ? order by pemasukan_lain.tanggal");
                    try{
                        pspemasukan.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspemasukan.setString(2,tanggal2);
                        }else{
                            pspemasukan.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rsbilling=pspemasukan.executeQuery();
                        i=1;
                        all=0;
                        while(rsbilling.next()){
                            all=all+rsbilling.getDouble("besar");
                            tabModePemasukan.addRow(new Object[]{
                                i+". "+rsbilling.getString("tanggal"),rsbilling.getString("nama_kategori"),
                                Valid.SetAngka(rsbilling.getDouble("besar")),rsbilling.getString("keterangan")
                            });
                            i++;
                        }
                        tabModePemasukan.addRow(new Object[]{
                            "   >> Total ",":",Valid.SetAngka(all),""
                        }); 
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rsbilling!=null){
                            rsbilling.close();
                        }
                        if(pspemasukan!=null){
                            pspemasukan.close();
                        }
                    }  
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());        
    }  
    
    private void tampildeposit() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModeDeposit);
        try{
            psjamshift=koneksi.prepareStatement("select * from closing_kasir where shift like ? ");
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModeDeposit.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"","","",""
                    });
                    psdeposit=koneksi.prepareStatement(
                        "select deposit.no_deposit,deposit.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,deposit.tgl_deposit,deposit.besar_deposit "+
                        "from deposit inner join reg_periksa on deposit.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                        "where deposit.tgl_deposit between ? and ? order by deposit.tgl_deposit");
                    try{
                        psdeposit.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            psdeposit.setString(2,tanggal2);
                        }else{
                            psdeposit.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rsbilling=psdeposit.executeQuery();
                        i=1;
                        all=0;
                        while(rsbilling.next()){
                            all=all+rsbilling.getDouble("besar_deposit");
                            tabModeDeposit.addRow(new Object[]{
                                i+". "+rsbilling.getString("tgl_deposit"),rsbilling.getString("no_deposit"),rsbilling.getString("no_rawat"),
                                rsbilling.getString("no_rkm_medis"),rsbilling.getString("nm_pasien"),Valid.SetAngka(rsbilling.getDouble("besar_deposit"))
                            });
                            i++;
                        }
                        tabModeDeposit.addRow(new Object[]{
                            "   >> Total ",":","","","",Valid.SetAngka(all)
                        }); 
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rsbilling!=null){
                            rsbilling.close();
                        }
                        if(psdeposit!=null){
                            psdeposit.close();
                        }
                    }  
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());        
    }  
    
    private void tampilpengeluaran() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabModePengeluaran);
        try{
            psjamshift=koneksi.prepareStatement("select * from closing_kasir where shift like ? ");
            try{
                psjamshift.setString(1,"%"+CmbStatus.getSelectedItem().toString().replaceAll("Semua","")+"%");
                rs=psjamshift.executeQuery();
                while(rs.next()){
                    tabModePengeluaran.addRow(new Object[]{
                        "Shift : "+rs.getString("shift"),rs.getString("jam_masuk")+" - "+rs.getString("jam_pulang"),"",""
                    });
                    pspengeluaran=koneksi.prepareStatement("select pengeluaran_harian.tanggal, pengeluaran_harian.keterangan, pengeluaran_harian.biaya,  "+
                        "kategori_pengeluaran_harian.nama_kategori from pengeluaran_harian inner join kategori_pengeluaran_harian "+
                        "on pengeluaran_harian.kode_kategori=kategori_pengeluaran_harian.kode_kategori "+
                        "where pengeluaran_harian.tanggal between ? and ? order by pengeluaran_harian.tanggal");
                    try{
                        pspengeluaran.setString(1,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_masuk"));
                        if(rs.getString("shift").equals("Malam")){
                            tanggal2=Sequel.cariIsi("select DATE_ADD('"+Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang")+"',INTERVAL 1 DAY)");
                            pspengeluaran.setString(2,tanggal2);
                        }else{
                            pspengeluaran.setString(2,Valid.SetTgl(Tgl1.getSelectedItem()+"")+" "+rs.getString("jam_pulang"));
                        }
                        
                        rsbilling=pspengeluaran.executeQuery();
                        i=1;
                        all=0;
                        while(rsbilling.next()){
                            all=all+rsbilling.getDouble("biaya");
                            tabModePengeluaran.addRow(new Object[]{
                                i+". "+rsbilling.getString("tanggal"),rsbilling.getString("nama_kategori"),
                                Valid.SetAngka(rsbilling.getDouble("biaya")),rsbilling.getString("keterangan")
                            });
                            i++;
                        }
                        tabModePengeluaran.addRow(new Object[]{
                            "   >> Total ",":",Valid.SetAngka(all),""
                        });
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rsbilling!=null){
                            rsbilling.close();
                        }
                        if(pspengeluaran!=null){
                            pspengeluaran.close();
                        }
                    } 
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(psjamshift!=null){
                    psjamshift.close();
                }
            } 
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        this.setCursor(Cursor.getDefaultCursor());        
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
