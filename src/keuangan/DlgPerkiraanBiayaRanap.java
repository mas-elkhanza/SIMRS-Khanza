/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgLhtBiaya.java
 *
 * Created on 12 Jul 10, 16:21:34
 */

package keuangan;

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
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.concurrent.Worker;
import static javafx.concurrent.Worker.State.FAILED;
import javafx.scene.web.PopupFeatures;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import simrskhanza.DlgCariBangsal;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

/**
 *
 * @author perpustakaan
 */
public final class DlgPerkiraanBiayaRanap extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeDiagnosa,tabModeNilaiRS,tabModeNilaiINACBG;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2,pspenyakit;
    private ResultSet rs,rs2;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private double all=0,Laborat=0,Radiologi=0,Operasi=0,Obat=0,Ranap_Dokter=0,Ranap_Paramedis=0,Ranap_Dokter_Paramedis=0,Ralan_Dokter=0,
             Ralan_Paramedis=0,Ralan_Dokter_Paramedis=0,Tambahan=0,Potongan=0,Kamar=0,Registrasi=0,Harian=0,Retur_Obat=0,Resep_Pulang=0,
             Deposit=0,Jumlah,ttlLaborat=0,ttlRadiologi=0,ttlOperasi=0,ttlObat=0,ttlRanap_Dokter=0,ttlRanap_Paramedis=0,ttlRalan_Dokter=0,
             ttlRalan_Paramedis=0,ttlTambahan=0,ttlPotongan=0,ttlKamar=0,ttlRegistrasi=0,ttlHarian=0,ttlRetur_Obat=0,ttlResep_Pulang=0,
             ttlDeposit,perkiraantarif;
    private String namakamar,diag,pros;
    private int i=0;
    private WebEngine engine;
    private DlgCariBangsal bangsal;
    
    /** Creates new form DlgLhtBiaya
     * @param parent
     * @param modal */
    public DlgPerkiraanBiayaRanap(java.awt.Frame parent, boolean modal) {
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
                "No.Rawat","No.RM","Nama Pasien","Kamar/Bangsal","Perujuk","Registrasi","Tindakan","Obt+Emb+Tsl","Retur Obat",
                "Resep Pulang","Laborat","Radiologi","Potongan","Tambahan","Kamar","Operasi","Harian","Total","Deposit","Kekurangan",
                "Diagnosa Awal","ICD 10","Perkiraan Tarif","Limit"
            }){
                @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbBangsal.setModel(tabMode);
        //tbBangsal.setDefaultRenderer(Object.class, new WarnaTable(jPanel2.getBackground(),tbBangsal.getBackground()));
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 24; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(170);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(130);
            }else if(i==17){
                column.setPreferredWidth(100);
            }else if(i==18){
                column.setPreferredWidth(100);
            }else if(i==20){
                column.setPreferredWidth(100);
            }else if(i==21){
                column.setPreferredWidth(45);
            }else if(i==22){
                column.setPreferredWidth(85);
            }else if(i==23){
                column.setPreferredWidth(65);
            }else{
                column.setPreferredWidth(75);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeDiagnosa=new DefaultTableModel(null,new Object[]{
            "Kode","Nama Penyakit","Ciri-ciri Penyakit","Keterangan","Ktg.Penyakit","Ciri-ciri Umum"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDiagnosa.setModel(tabModeDiagnosa);
        //tbPenyakit.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbPenyakit.getBackground()));
        tbDiagnosa.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDiagnosa.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (i= 0; i < 6; i++) {
            TableColumn column = tbDiagnosa.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(40);
            }else if(i==1){
                column.setPreferredWidth(280);
            }else if(i==2){
                column.setPreferredWidth(250);
            }else if(i==3){
                column.setPreferredWidth(75);
            }else if(i==4){
                column.setPreferredWidth(75);
            }else if(i==5){
                column.setPreferredWidth(200);
            }
        }
        tbDiagnosa.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeNilaiRS=new DefaultTableModel(null,new Object[]{
                "Keterangan","Lama Inap","Biaya","Diagnosa Penyerta","Prosedur"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
             Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Double.class,java.lang.Object.class,java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbNilaiRS.setModel(tabModeNilaiRS);
        tbNilaiRS.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbNilaiRS.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbNilaiRS.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(260);
            }else if(i==1){
                column.setPreferredWidth(60);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(190);
            }else if(i==4){
                column.setPreferredWidth(190);
            }
        }
        tbNilaiRS.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabModeNilaiINACBG=new DefaultTableModel(null,new Object[]{
                "Keterangan","Lama Inap","Biaya","Diagnosa Penyerta","Prosedur"
            }){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
             Class[] types = new Class[] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Double.class,java.lang.Object.class,java.lang.Object.class
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbNilaiINACBG.setModel(tabModeNilaiINACBG);
        tbNilaiINACBG.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbNilaiINACBG.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbNilaiINACBG.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(260);
            }else if(i==1){
                column.setPreferredWidth(60);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(190);
            }else if(i==4){
                column.setPreferredWidth(190);
            }
        }
        tbNilaiINACBG.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        Diagnosa.setDocument(new batasInput((int)100).getKata(Diagnosa));
        NilaiPerkiraanManual.setDocument(new batasInput((int)12).getOnlyAngka(NilaiPerkiraanManual));
        ChkCari.setSelected(false);
        isForm();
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
        jPopupMenu1 = new widget.PopupMenu();
        MnJadikanPerkiraan = new widget.MenuItem();
        jPopupMenu2 = new widget.PopupMenu();
        MnJadikanPerkiraan1 = new widget.MenuItem();
        jPopupMenu3 = new widget.PopupMenu();
        MnJadikanPerkiraan2 = new widget.MenuItem();
        MnPerkiraanBiayaManual = new widget.MenuItem();
        WindowInput = new javax.swing.JDialog();
        internalFrame2 = new widget.InternalFrame();
        NilaiPerkiraanManual = new widget.TextBox();
        jLabel8 = new widget.Label();
        BtnCloseIn = new widget.Button();
        BtnSimpan2 = new widget.Button();
        BtnBatal1 = new widget.Button();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        FormCari = new javax.swing.JPanel();
        panelCari = new widget.panelisi();
        Scroll3 = new widget.ScrollPane();
        tbNilaiRS = new widget.Table();
        Scroll4 = new widget.ScrollPane();
        tbNilaiINACBG = new widget.Table();
        ChkCari = new widget.CekBox();
        panelGlass5 = new widget.panelisi();
        label17 = new widget.Label();
        NmBangsal = new widget.TextBox();
        BtnSeek2 = new widget.Button();
        label9 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari1 = new widget.Button();
        BtnAll = new widget.Button();
        label10 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        panelDiagnosa = new widget.PanelBiasa();
        jLabel13 = new widget.Label();
        Diagnosa = new widget.TextBox();
        BtnCariPenyakit = new widget.Button();
        Scroll1 = new widget.ScrollPane();
        tbDiagnosa = new widget.Table();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnJadikanPerkiraan.setBackground(new java.awt.Color(255, 255, 254));
        MnJadikanPerkiraan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnJadikanPerkiraan.setForeground(java.awt.Color.darkGray);
        MnJadikanPerkiraan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnJadikanPerkiraan.setText("Jadikan Perkiraan Biaya Pasien");
        MnJadikanPerkiraan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnJadikanPerkiraan.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnJadikanPerkiraan.setName("MnJadikanPerkiraan"); // NOI18N
        MnJadikanPerkiraan.setPreferredSize(new java.awt.Dimension(250, 28));
        MnJadikanPerkiraan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnJadikanPerkiraanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnJadikanPerkiraan);

        jPopupMenu2.setName("jPopupMenu2"); // NOI18N

        MnJadikanPerkiraan1.setBackground(new java.awt.Color(255, 255, 254));
        MnJadikanPerkiraan1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnJadikanPerkiraan1.setForeground(java.awt.Color.darkGray);
        MnJadikanPerkiraan1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnJadikanPerkiraan1.setText("Jadikan Perkiraan Biaya Pasien");
        MnJadikanPerkiraan1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnJadikanPerkiraan1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnJadikanPerkiraan1.setName("MnJadikanPerkiraan1"); // NOI18N
        MnJadikanPerkiraan1.setPreferredSize(new java.awt.Dimension(250, 28));
        MnJadikanPerkiraan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnJadikanPerkiraan1ActionPerformed(evt);
            }
        });
        jPopupMenu2.add(MnJadikanPerkiraan1);

        jPopupMenu3.setName("jPopupMenu3"); // NOI18N

        MnJadikanPerkiraan2.setBackground(new java.awt.Color(255, 255, 254));
        MnJadikanPerkiraan2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnJadikanPerkiraan2.setForeground(java.awt.Color.darkGray);
        MnJadikanPerkiraan2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnJadikanPerkiraan2.setText("Ambil Perkiraan Simulasi Inacbg");
        MnJadikanPerkiraan2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnJadikanPerkiraan2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnJadikanPerkiraan2.setName("MnJadikanPerkiraan2"); // NOI18N
        MnJadikanPerkiraan2.setPreferredSize(new java.awt.Dimension(250, 28));
        MnJadikanPerkiraan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnJadikanPerkiraan2ActionPerformed(evt);
            }
        });
        jPopupMenu3.add(MnJadikanPerkiraan2);

        MnPerkiraanBiayaManual.setBackground(new java.awt.Color(255, 255, 254));
        MnPerkiraanBiayaManual.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPerkiraanBiayaManual.setForeground(java.awt.Color.darkGray);
        MnPerkiraanBiayaManual.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPerkiraanBiayaManual.setText("Input Manual Perkiraan Biaya");
        MnPerkiraanBiayaManual.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MnPerkiraanBiayaManual.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        MnPerkiraanBiayaManual.setName("MnPerkiraanBiayaManual"); // NOI18N
        MnPerkiraanBiayaManual.setPreferredSize(new java.awt.Dimension(250, 28));
        MnPerkiraanBiayaManual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPerkiraanBiayaManualActionPerformed(evt);
            }
        });
        jPopupMenu3.add(MnPerkiraanBiayaManual);

        WindowInput.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowInput.setName("WindowInput"); // NOI18N
        WindowInput.setUndecorated(true);
        WindowInput.setResizable(false);

        internalFrame2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Input Nilai Perkiraan Biaya ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(null);

        NilaiPerkiraanManual.setName("NilaiPerkiraanManual"); // NOI18N
        NilaiPerkiraanManual.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NilaiPerkiraanManualKeyPressed(evt);
            }
        });
        internalFrame2.add(NilaiPerkiraanManual);
        NilaiPerkiraanManual.setBounds(100, 30, 140, 23);

        jLabel8.setText("Perkiraan Biaya :");
        jLabel8.setName("jLabel8"); // NOI18N
        internalFrame2.add(jLabel8);
        jLabel8.setBounds(0, 30, 97, 23);

        BtnCloseIn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseIn.setMnemonic('3');
        BtnCloseIn.setText("Tutup");
        BtnCloseIn.setToolTipText("Alt+3");
        BtnCloseIn.setName("BtnCloseIn"); // NOI18N
        BtnCloseIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseInActionPerformed(evt);
            }
        });
        BtnCloseIn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCloseInKeyPressed(evt);
            }
        });
        internalFrame2.add(BtnCloseIn);
        BtnCloseIn.setBounds(465, 30, 100, 30);

        BtnSimpan2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan2.setMnemonic('1');
        BtnSimpan2.setText("Simpan");
        BtnSimpan2.setToolTipText("Alt+1");
        BtnSimpan2.setName("BtnSimpan2"); // NOI18N
        BtnSimpan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpan2ActionPerformed(evt);
            }
        });
        BtnSimpan2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpan2KeyPressed(evt);
            }
        });
        internalFrame2.add(BtnSimpan2);
        BtnSimpan2.setBounds(255, 30, 100, 30);

        BtnBatal1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnBatal1.setMnemonic('2');
        BtnBatal1.setText("Hapus");
        BtnBatal1.setToolTipText("Alt+2");
        BtnBatal1.setName("BtnBatal1"); // NOI18N
        BtnBatal1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatal1ActionPerformed(evt);
            }
        });
        BtnBatal1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatal1KeyPressed(evt);
            }
        });
        internalFrame2.add(BtnBatal1);
        BtnBatal1.setBounds(360, 30, 100, 30);

        WindowInput.getContentPane().add(internalFrame2, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Perkiraan Biaya Ranap ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setName("tbBangsal"); // NOI18N
        tbBangsal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbBangsalMouseClicked(evt);
            }
        });
        Scroll.setViewportView(tbBangsal);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        FormCari.setName("FormCari"); // NOI18N
        FormCari.setOpaque(false);
        FormCari.setPreferredSize(new java.awt.Dimension(100, 412));
        FormCari.setLayout(new java.awt.BorderLayout(1, 1));

        panelCari.setBorder(null);
        panelCari.setName("panelCari"); // NOI18N
        panelCari.setPreferredSize(new java.awt.Dimension(44, 44));
        panelCari.setLayout(new java.awt.GridLayout(2, 0, 0, 1));

        Scroll3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)), "Berdasar Data Tarif Rumah Sakit 2 Tahun Terakhir", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11))); // NOI18N
        Scroll3.setName("Scroll3"); // NOI18N
        Scroll3.setPreferredSize(new java.awt.Dimension(452, 100));

        tbNilaiRS.setComponentPopupMenu(jPopupMenu1);
        tbNilaiRS.setName("tbNilaiRS"); // NOI18N
        Scroll3.setViewportView(tbNilaiRS);

        panelCari.add(Scroll3);

        Scroll4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)), "Berdasar Data Nilai Balik INACBG 2 Tahun Terakhir", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11))); // NOI18N
        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setPreferredSize(new java.awt.Dimension(452, 100));

        tbNilaiINACBG.setComponentPopupMenu(jPopupMenu2);
        tbNilaiINACBG.setName("tbNilaiINACBG"); // NOI18N
        Scroll4.setViewportView(tbNilaiINACBG);

        panelCari.add(Scroll4);

        FormCari.add(panelCari, java.awt.BorderLayout.CENTER);

        ChkCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkCari.setMnemonic('I');
        ChkCari.setText(".: Simulasi Biaya Berdasarkan Diagnosa");
        ChkCari.setToolTipText("Alt+I");
        ChkCari.setBorderPainted(true);
        ChkCari.setBorderPaintedFlat(true);
        ChkCari.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkCari.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkCari.setIconTextGap(2);
        ChkCari.setName("ChkCari"); // NOI18N
        ChkCari.setPreferredSize(new java.awt.Dimension(632, 22));
        ChkCari.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkCari.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkCari.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkCariActionPerformed(evt);
            }
        });
        FormCari.add(ChkCari, java.awt.BorderLayout.PAGE_START);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label17.setText("Kamar/Bangsal :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(85, 23));
        panelGlass5.add(label17);

        NmBangsal.setEditable(false);
        NmBangsal.setName("NmBangsal"); // NOI18N
        NmBangsal.setPreferredSize(new java.awt.Dimension(200, 23));
        panelGlass5.add(NmBangsal);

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
        panelGlass5.add(BtnSeek2);

        label9.setText("Key Word :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(68, 23));
        panelGlass5.add(label9);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(190, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass5.add(TCari);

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

        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(28, 23));
        panelGlass5.add(label10);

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

        FormCari.add(panelGlass5, java.awt.BorderLayout.PAGE_END);

        panelDiagnosa.setBorder(null);
        panelDiagnosa.setName("panelDiagnosa"); // NOI18N
        panelDiagnosa.setPreferredSize(new java.awt.Dimension(500, 217));
        panelDiagnosa.setLayout(null);

        jLabel13.setText("Diagnosa :");
        jLabel13.setName("jLabel13"); // NOI18N
        panelDiagnosa.add(jLabel13);
        jLabel13.setBounds(0, 10, 60, 23);

        Diagnosa.setHighlighter(null);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        panelDiagnosa.add(Diagnosa);
        Diagnosa.setBounds(63, 10, 384, 23);

        BtnCariPenyakit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariPenyakit.setMnemonic('1');
        BtnCariPenyakit.setToolTipText("Alt+1");
        BtnCariPenyakit.setName("BtnCariPenyakit"); // NOI18N
        BtnCariPenyakit.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCariPenyakit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariPenyakitActionPerformed(evt);
            }
        });
        panelDiagnosa.add(BtnCariPenyakit);
        BtnCariPenyakit.setBounds(450, 10, 28, 23);

        Scroll1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)));
        Scroll1.setName("Scroll1"); // NOI18N
        Scroll1.setOpaque(true);
        Scroll1.setPreferredSize(new java.awt.Dimension(452, 100));

        tbDiagnosa.setComponentPopupMenu(jPopupMenu3);
        tbDiagnosa.setName("tbDiagnosa"); // NOI18N
        tbDiagnosa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDiagnosaMouseClicked(evt);
            }
        });
        Scroll1.setViewportView(tbDiagnosa);

        panelDiagnosa.add(Scroll1);
        Scroll1.setBounds(2, 36, 497, 295);

        FormCari.add(panelDiagnosa, java.awt.BorderLayout.WEST);

        internalFrame1.add(FormCari, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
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
                                        append("<td valign='top' colspan='24' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>PERKIRAAN BIAYA RAWAT INAP<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar/Bangsal</b></td>").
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
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deposit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kekurangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosa Awal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ICD 10</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perkiraan Tarif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Limit</b></td>").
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
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,23).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2640px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("PerkiraanBiayaRawatInap.html");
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
                                        append("<td valign='top' colspan='24' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>PERKIRAAN BIAYA RAWAT INAP<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar/Bangsal</b></td>").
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
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deposit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kekurangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosa Awal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ICD 10</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perkiraan Tarif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Limit</b></td>").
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
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,23).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2640px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("PerkiraanBiayaRawatInap.wps");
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
                                        append("<td valign='top' colspan='24' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>PERKIRAAN BIAYA RAWAT INAP<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar/Bangsal</b></td>").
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
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kamar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Operasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Harian</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Total</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Deposit</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kekurangan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosa Awal</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ICD 10</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Perkiraan Tarif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Limit</b></td>").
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
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,20).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,21).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,22).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbBangsal.getValueAt(i,23).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2640px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("PerkiraanBiayaRawatInap.xls");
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
                            "\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Kamar/Bangsal\";\"Perujuk\";\"Registrasi\";\"Tindakan\";\"Obt+Emb+Tsl\";\"Retur Obat\";\"Resep Pulang\";\"Laborat\";\"Radiologi\";\"Potongan\";\"Tambahan\";\"Kamar\";\"Operasi\";\"Harian\";\"Total\";\"Deposit\";\"Kekurangan\";\"Diagnosa Awal\";\"ICD 10\";\"Perkiraan Tarif\";\"Limit\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal.getValueAt(i,8).toString()).append("\";\"").append(tbBangsal.getValueAt(i,9).toString()).append("\";\"").append(tbBangsal.getValueAt(i,10).toString()).append("\";\"").append(tbBangsal.getValueAt(i,11).toString()).append("\";\"").append(tbBangsal.getValueAt(i,12).toString()).append("\";\"").append(tbBangsal.getValueAt(i,13).toString()).append("\";\"").append(tbBangsal.getValueAt(i,14).toString()).append("\";\"").append(tbBangsal.getValueAt(i,15).toString()).append("\";\"").append(tbBangsal.getValueAt(i,16).toString()).append("\";\"").append(tbBangsal.getValueAt(i,17).toString()).append("\";\"").append(tbBangsal.getValueAt(i,18).toString()).append("\";\"").append(tbBangsal.getValueAt(i,19).toString()).append("\";\"").append(tbBangsal.getValueAt(i,20).toString()).append("\";\"").append(tbBangsal.getValueAt(i,21).toString()).append("\";\"").append(tbBangsal.getValueAt(i,22).toString()).append("\";\"").append(tbBangsal.getValueAt(i,23).toString()).append("\"\n");
                        }
                        f = new File("PerkiraanBiayaRawatInap.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":

                        StringBuilder iyemcetak = new StringBuilder();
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

                        Map<String, Object> param = new HashMap<>();
                        param.put("namars",akses.getnamars());
                        param.put("alamatrs",akses.getalamatrs());
                        param.put("kotars",akses.getkabupatenrs());
                        param.put("propinsirs",akses.getpropinsirs());
                        param.put("kontakrs",akses.getkontakrs());
                        param.put("emailrs",akses.getemailrs());
                        param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
                        Valid.MyReportjson("rptPerkiraanBiayaRanap.jasper","report","::[ Perkiraan Biaya Rawat Inap ]::",iyemcetak,param);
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

private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnCari1ActionPerformed

private void BtnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            runBackground(() ->tampil());
        }else{
            Valid.pindah(evt, TCari, BtnPrint);
        }
}//GEN-LAST:event_BtnCari1KeyPressed

    private void BtnSeek2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeek2ActionPerformed
        if (bangsal == null || !bangsal.isDisplayable()) {
            bangsal=new DlgCariBangsal(null,false);
            bangsal.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            bangsal.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(bangsal.getTable().getSelectedRow()!= -1){
                        NmBangsal.setText(bangsal.getTable().getValueAt(bangsal.getTable().getSelectedRow(),1).toString());
                    }
                    TCari.requestFocus();
                    bangsal=null;
                }
                @Override
                public void windowActivated(WindowEvent e) {
                    bangsal.emptTeks();
                }
            });

            bangsal.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        bangsal.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            bangsal.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            bangsal.setLocationRelativeTo(internalFrame1);
        }
        if (bangsal == null) return;
        if (!bangsal.isVisible()) {
            bangsal.isCek();
        }

        if (bangsal.isVisible()) {
            bangsal.toFront();
            return;
        }
        bangsal.setVisible(true);
    }//GEN-LAST:event_BtnSeek2ActionPerformed

    private void BtnSeek2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSeek2KeyPressed
        //Valid.pindah(evt,DTPCari2,TCari);
    }//GEN-LAST:event_BtnSeek2KeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        NmBangsal.setText("");
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnPrint);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampil());
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari1.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnSeek2.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void ChkCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkCariActionPerformed
        isForm();
    }//GEN-LAST:event_ChkCariActionPerformed

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Valid.tabelKosong(tabModeNilaiRS);
            Valid.tabelKosong(tabModeNilaiINACBG);
            runBackground(() ->tampildiagnosa());   
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDiagnosa.requestFocus();
        }
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void BtnCariPenyakitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariPenyakitActionPerformed
        Valid.tabelKosong(tabModeNilaiRS);
        Valid.tabelKosong(tabModeNilaiINACBG);
        runBackground(() ->tampildiagnosa());
    }//GEN-LAST:event_BtnCariPenyakitActionPerformed

    private void tbDiagnosaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDiagnosaMouseClicked
        if(tbDiagnosa.getSelectedRow()!= -1){
            try {
                Valid.tabelKosong(tabModeNilaiRS);
                ps=koneksi.prepareStatement(
                        "select diagnosa_pasien.no_rawat,sum(billing.totalbiaya) as biaya from diagnosa_pasien inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                        "inner join billing on diagnosa_pasien.no_rawat=billing.no_rawat "+
                        "where reg_periksa.tgl_registrasi between date_sub(CURRENT_DATE(),INTERVAL 2 YEAR) and CURRENT_DATE() and reg_periksa.status_lanjut='Ranap' "+
                        "and diagnosa_pasien.prioritas='1' and diagnosa_pasien.status='Ranap' and diagnosa_pasien.kd_penyakit=? group by diagnosa_pasien.no_rawat order by sum(billing.totalbiaya) desc limit 1");
                try {
                    ps.setString(1,tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        diag="";
                        ps2=koneksi.prepareStatement("select diagnosa_pasien.kd_penyakit from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas>'1'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                diag=rs2.getString("kd_penyakit")+", "+diag;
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
                        
                        pros="";
                        ps2=koneksi.prepareStatement("select prosedur_pasien.kode from prosedur_pasien where prosedur_pasien.no_rawat=? and prosedur_pasien.status='Ranap'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                pros=rs2.getString("kode")+", "+pros;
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
                        
                        tabModeNilaiRS.addRow(new Object[]{
                            "Tarif rawat inap tertinggi diagnosa "+tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString(),Sequel.cariIsi("select sum(lama) from kamar_inap where no_rawat=?",rs.getString("no_rawat")),rs.getDouble("biaya"),diag,pros
                        });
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
                
                ps=koneksi.prepareStatement(
                        "select diagnosa_pasien.no_rawat,sum(billing.totalbiaya) as biaya from diagnosa_pasien inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                        "inner join billing on diagnosa_pasien.no_rawat=billing.no_rawat "+
                        "where reg_periksa.tgl_registrasi between date_sub(CURRENT_DATE(),INTERVAL 2 YEAR) and CURRENT_DATE() and reg_periksa.status_lanjut='Ranap' "+
                        "and diagnosa_pasien.prioritas='1' and diagnosa_pasien.status='Ranap' and diagnosa_pasien.kd_penyakit=? group by diagnosa_pasien.no_rawat order by sum(billing.totalbiaya) asc limit 1");
                try {
                    ps.setString(1,tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        diag="";
                        ps2=koneksi.prepareStatement("select diagnosa_pasien.kd_penyakit from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas>'1'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                diag=rs2.getString("kd_penyakit")+", "+diag;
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
                        
                        pros="";
                        ps2=koneksi.prepareStatement("select prosedur_pasien.kode from prosedur_pasien where prosedur_pasien.no_rawat=? and prosedur_pasien.status='Ranap'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                pros=rs2.getString("kode")+", "+pros;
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
                        
                        tabModeNilaiRS.addRow(new Object[]{
                            "Tarif rawat inap terendah diagnosa "+tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString(),Sequel.cariIsi("select sum(lama) from kamar_inap where no_rawat=?",rs.getString("no_rawat")),rs.getDouble("biaya"),diag,pros
                        });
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
                
                Valid.tabelKosong(tabModeNilaiINACBG);
                ps=koneksi.prepareStatement(
                        "select diagnosa_pasien.no_rawat,inacbg_grouping_stage1.tarif as biaya from diagnosa_pasien inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                        "inner join bridging_sep on reg_periksa.no_rawat=bridging_sep.no_rawat inner join inacbg_grouping_stage1 on inacbg_grouping_stage1.no_sep=bridging_sep.no_sep "+
                        "where reg_periksa.tgl_registrasi between date_sub(CURRENT_DATE(),INTERVAL 2 YEAR) and CURRENT_DATE() and reg_periksa.status_lanjut='Ranap' "+
                        "and diagnosa_pasien.prioritas='1' and diagnosa_pasien.status='Ranap' and diagnosa_pasien.kd_penyakit=? group by diagnosa_pasien.no_rawat order by inacbg_grouping_stage1.tarif desc limit 1");
                try {
                    ps.setString(1,tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        diag="";
                        ps2=koneksi.prepareStatement("select diagnosa_pasien.kd_penyakit from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas>'1'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                diag=rs2.getString("kd_penyakit")+", "+diag;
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
                        
                        pros="";
                        ps2=koneksi.prepareStatement("select prosedur_pasien.kode from prosedur_pasien where prosedur_pasien.no_rawat=? and prosedur_pasien.status='Ranap'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                pros=rs2.getString("kode")+", "+pros;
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
                        
                        tabModeNilaiINACBG.addRow(new Object[]{
                            "Tarif rawat inap tertinggi diagnosa "+tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString(),Sequel.cariIsi("select sum(lama) from kamar_inap where no_rawat=?",rs.getString("no_rawat")),rs.getDouble("biaya"),diag,pros
                        });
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
                
                ps=koneksi.prepareStatement(
                        "select diagnosa_pasien.no_rawat,inacbg_grouping_stage1.tarif as biaya from diagnosa_pasien inner join reg_periksa on diagnosa_pasien.no_rawat=reg_periksa.no_rawat "+
                        "inner join bridging_sep on reg_periksa.no_rawat=bridging_sep.no_rawat inner join inacbg_grouping_stage1 on inacbg_grouping_stage1.no_sep=bridging_sep.no_sep "+
                        "where reg_periksa.tgl_registrasi between date_sub(CURRENT_DATE(),INTERVAL 2 YEAR) and CURRENT_DATE() and reg_periksa.status_lanjut='Ranap' "+
                        "and diagnosa_pasien.prioritas='1' and diagnosa_pasien.status='Ranap' and diagnosa_pasien.kd_penyakit=? group by diagnosa_pasien.no_rawat order by inacbg_grouping_stage1.tarif asc limit 1");
                try {
                    ps.setString(1,tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        diag="";
                        ps2=koneksi.prepareStatement("select diagnosa_pasien.kd_penyakit from diagnosa_pasien where diagnosa_pasien.no_rawat=? and diagnosa_pasien.status='Ranap' and diagnosa_pasien.prioritas>'1'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                diag=rs2.getString("kd_penyakit")+", "+diag;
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
                        
                        pros="";
                        ps2=koneksi.prepareStatement("select prosedur_pasien.kode from prosedur_pasien where prosedur_pasien.no_rawat=? and prosedur_pasien.status='Ranap'");
                        try {
                            ps2.setString(1,rs.getString("no_rawat"));
                            rs2=ps2.executeQuery();
                            while(rs2.next()){
                                pros=rs2.getString("kode")+", "+pros;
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
                        
                        tabModeNilaiINACBG.addRow(new Object[]{
                            "Tarif rawat inap terendah diagnosa "+tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString(),Sequel.cariIsi("select sum(lama) from kamar_inap where no_rawat=?",rs.getString("no_rawat")),rs.getDouble("biaya"),diag,pros
                        });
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
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }
        }
    }//GEN-LAST:event_tbDiagnosaMouseClicked

    private void MnJadikanPerkiraanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnJadikanPerkiraanActionPerformed
        if(tbBangsal.getSelectedRow()!= -1){
            if(tbDiagnosa.getSelectedRow()!= -1){
                if(tbNilaiRS.getSelectedRow()!= -1){
                    Sequel.meghapus("perkiraan_biaya_ranap","no_rawat",tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString());
                    if(Sequel.menyimpantf2("perkiraan_biaya_ranap","?,?,?","data",3,new String[]{tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString(),tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString(),tbNilaiRS.getValueAt(tbNilaiRS.getSelectedRow(),2).toString()})==true){
                        runBackground(() ->tampil());
                    }else{
                        JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu perkiraan biaya pasien yang mau dimasukkan perkiraannya ...!!");
                }
            }else{
                JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu diagnosa pasien yang mau dimasukkan perkiraannya ...!!");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
        }
    }//GEN-LAST:event_MnJadikanPerkiraanActionPerformed

    private void MnJadikanPerkiraan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnJadikanPerkiraan1ActionPerformed
        if(tbBangsal.getSelectedRow()!= -1){
            if(tbDiagnosa.getSelectedRow()!= -1){
                if(tbNilaiINACBG.getSelectedRow()!= -1){
                    Sequel.meghapus("perkiraan_biaya_ranap","no_rawat",tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString());
                    if(Sequel.menyimpantf2("perkiraan_biaya_ranap","?,?,?","data",3,new String[]{tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString(),tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString(),tbNilaiINACBG.getValueAt(tbNilaiINACBG.getSelectedRow(),2).toString()})==true){
                        runBackground(() ->tampil());
                    }else{
                        JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu perkiraan biaya pasien yang mau dimasukkan perkiraannya ...!!");
                }
            }else{
                JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu diagnosa pasien yang mau dimasukkan perkiraannya ...!!");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
        }
    }//GEN-LAST:event_MnJadikanPerkiraan1ActionPerformed

    private void MnJadikanPerkiraan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnJadikanPerkiraan2ActionPerformed
        if(tbBangsal.getSelectedRow()!= -1){
            if(tbDiagnosa.getSelectedRow()!= -1){
                runBackground(() ->loadURL("http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/"+"inacbg/pages/perkiraantarif.php?usere="+koneksiDB.USERHYBRIDWEB()+"&passwordte="+koneksiDB.PASHYBRIDWEB()+"&norawat="+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString()+"&penyakit="+tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString()));
            }else{
                JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu diagnosa pasien yang mau dimasukkan perkiraannya ...!!");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
        }
    }//GEN-LAST:event_MnJadikanPerkiraan2ActionPerformed

    private void tbBangsalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbBangsalMouseClicked
        if(tbBangsal.getSelectedRow()!= -1){
            Diagnosa.setText(tbBangsal.getValueAt(tbBangsal.getSelectedRow(),20).toString());
        }
    }//GEN-LAST:event_tbBangsalMouseClicked

    private void NilaiPerkiraanManualKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NilaiPerkiraanManualKeyPressed
        Valid.pindah(evt,BtnCloseIn,BtnSimpan2);
    }//GEN-LAST:event_NilaiPerkiraanManualKeyPressed

    private void BtnCloseInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseInActionPerformed
        WindowInput.dispose();
    }//GEN-LAST:event_BtnCloseInActionPerformed

    private void BtnCloseInKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCloseInKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            WindowInput.dispose();
        }else{Valid.pindah(evt, BtnBatal1, NilaiPerkiraanManual);}
    }//GEN-LAST:event_BtnCloseInKeyPressed

    private void BtnSimpan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpan2ActionPerformed
        if(tbBangsal.getSelectedRow()!= -1){
            if(tbDiagnosa.getSelectedRow()!= -1){
                Sequel.menyimpan("perkiraan_biaya_ranap","'"+tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString()+"','"+tbDiagnosa.getValueAt(tbDiagnosa.getSelectedRow(),0).toString()+"','"+NilaiPerkiraanManual.getText()+"'","No.Rawat");
                WindowInput.dispose();
                runBackground(() ->tampil());
            }else{
                JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu diagnosa pasien yang mau dimasukkan perkiraannya ...!!");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
        }
    }//GEN-LAST:event_BtnSimpan2ActionPerformed

    private void BtnSimpan2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpan2KeyPressed
        Valid.pindah(evt,NilaiPerkiraanManual,BtnBatal1);
    }//GEN-LAST:event_BtnSimpan2KeyPressed

    private void BtnBatal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatal1ActionPerformed
        if(tbBangsal.getSelectedRow()!= -1){
            Sequel.queryu("delete from perkiraan_biaya_ranap where perkiraan_biaya_ranap.no_rawat=? ",tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString());
            WindowInput.dispose();
            runBackground(() ->tampil());
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
        }
    }//GEN-LAST:event_BtnBatal1ActionPerformed

    private void BtnBatal1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatal1KeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnBatal1ActionPerformed(null);
        }else{Valid.pindah(evt, BtnSimpan2, BtnCloseIn);}
    }//GEN-LAST:event_BtnBatal1KeyPressed

    private void MnPerkiraanBiayaManualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPerkiraanBiayaManualActionPerformed
        if(tbBangsal.getSelectedRow()!= -1){
            if(tbDiagnosa.getSelectedRow()!= -1){
                NilaiPerkiraanManual.setText(Sequel.cariIsi("select perkiraan_biaya_ranap.tarif from perkiraan_biaya_ranap where perkiraan_biaya_ranap.no_rawat=?",tbBangsal.getValueAt(tbBangsal.getSelectedRow(),0).toString()));  
                WindowInput.setSize(590,80);
                WindowInput.setLocationRelativeTo(internalFrame1);
                WindowInput.setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu diagnosa pasien yang mau dimasukkan perkiraannya ...!!");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan Anda pilih dulu pasien yang mau dimasukkan perkiraannya ...!!");
        }
    }//GEN-LAST:event_MnPerkiraanBiayaManualActionPerformed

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
            DlgPerkiraanBiayaRanap dialog = new DlgPerkiraanBiayaRanap(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBatal1;
    private widget.Button BtnCari1;
    private widget.Button BtnCariPenyakit;
    private widget.Button BtnCloseIn;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSeek2;
    private widget.Button BtnSimpan2;
    private widget.CekBox ChkCari;
    public widget.TextBox Diagnosa;
    private javax.swing.JPanel FormCari;
    private widget.MenuItem MnJadikanPerkiraan;
    private widget.MenuItem MnJadikanPerkiraan1;
    private widget.MenuItem MnJadikanPerkiraan2;
    private widget.MenuItem MnPerkiraanBiayaManual;
    private widget.TextBox NilaiPerkiraanManual;
    private widget.TextBox NmBangsal;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll1;
    private widget.ScrollPane Scroll3;
    private widget.ScrollPane Scroll4;
    private widget.TextBox TCari;
    private javax.swing.JDialog WindowInput;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.Label jLabel13;
    private widget.Label jLabel8;
    private widget.PopupMenu jPopupMenu1;
    private widget.PopupMenu jPopupMenu2;
    private widget.PopupMenu jPopupMenu3;
    private widget.Label label10;
    private widget.Label label17;
    private widget.Label label9;
    private widget.panelisi panelCari;
    public widget.PanelBiasa panelDiagnosa;
    private widget.panelisi panelGlass5;
    private widget.Table tbBangsal;
    public widget.Table tbDiagnosa;
    public widget.Table tbNilaiINACBG;
    public widget.Table tbNilaiRS;
    // End of variables declaration//GEN-END:variables

    private void tampil(){
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)); 
        Valid.tabelKosong(tabMode);
        try{      
            ps= koneksi.prepareStatement(
                "select kamar_inap.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,bangsal.nm_bangsal,kamar.kd_kamar,reg_periksa.biaya_reg,kamar_inap.diagnosa_awal "+
                "from kamar_inap inner join reg_periksa on kamar_inap.no_rawat=reg_periksa.no_rawat inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                "inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                "where kamar_inap.stts_pulang='-' "+(NmBangsal.getText().trim().equals("")?"":"and bangsal.nm_bangsal=? ")+
                (TCari.getText().trim().equals("")?"":"and (kamar_inap.no_rawat like ? or reg_periksa.no_rkm_medis like ? or "+
                "pasien.nm_pasien like ? or kamar.kd_kamar like ?) ")+"order by bangsal.nm_bangsal"
            );
            try {
                i=1;
                if(!NmBangsal.getText().trim().equals("")){
                    ps.setString(i,NmBangsal.getText());
                    i++;
                }
                
                if(!TCari.getText().trim().equals("")){
                    ps.setString(i,"%"+TCari.getText()+"%");
                    i++;
                    ps.setString(i,"%"+TCari.getText()+"%");
                    i++;
                    ps.setString(i,"%"+TCari.getText()+"%");
                    i++;
                    ps.setString(i,"%"+TCari.getText()+"%");
                }
                    
                rs=ps.executeQuery();
                all=0;ttlLaborat=0;ttlRadiologi=0;ttlOperasi=0;ttlObat=0;
                ttlRanap_Dokter=0;ttlRanap_Paramedis=0;ttlRalan_Dokter=0;
                ttlRalan_Paramedis=0;ttlTambahan=0;ttlPotongan=0;ttlKamar=0;
                ttlRegistrasi=0;ttlHarian=0;ttlRetur_Obat=0;ttlResep_Pulang=0;
                ttlDeposit=0;
                while(rs.next()){
                    Registrasi=0;
                    Registrasi=rs.getDouble("biaya_reg");
                    ttlRegistrasi=ttlRegistrasi+Registrasi;
                    
                    Laborat=0;
                    Laborat=Sequel.cariIsiAngka("select sum(periksa_lab.biaya) from periksa_lab where periksa_lab.no_rawat=?",rs.getString("no_rawat"))+Sequel.cariIsiAngka("select sum(detail_periksa_lab.biaya_item) from detail_periksa_lab where detail_periksa_lab.no_rawat=?",rs.getString("no_rawat"));
                    ttlLaborat=ttlLaborat+Laborat;
                    
                    Radiologi=0;
                    Radiologi=Sequel.cariIsiAngka("select sum(periksa_radiologi.biaya) from periksa_radiologi where periksa_radiologi.no_rawat=?",rs.getString("no_rawat"));
                    ttlRadiologi=ttlRadiologi+Radiologi;
                    
                    Operasi=0;
                    Operasi=Sequel.cariIsiAngka("select sum(operasi.biayaoperator1+operasi.biayaoperator2+operasi.biayaoperator3+operasi.biayaasisten_operator1+operasi.biayaasisten_operator2+operasi.biayaasisten_operator3+operasi.biayainstrumen+operasi.biayadokter_anak+operasi.biayaperawaat_resusitas+operasi.biayadokter_anestesi+operasi.biayaasisten_anestesi+operasi.biayaasisten_anestesi2+operasi.biayabidan+operasi.biayabidan2+operasi.biayabidan3+operasi.biayaperawat_luar+operasi.biayaalat+operasi.biayasewaok+operasi.akomodasi+operasi.bagian_rs+operasi.biaya_omloop+operasi.biaya_omloop2+operasi.biaya_omloop3+operasi.biaya_omloop4+operasi.biaya_omloop5+operasi.biayasarpras+operasi.biaya_dokter_pjanak+operasi.biaya_dokter_umum) from operasi where operasi.no_rawat=?",rs.getString("no_rawat"));
                    ttlOperasi=ttlOperasi+Operasi;
                    
                    Obat=0;
                    Obat=Sequel.cariIsiAngka("select sum(detail_pemberian_obat.total) from detail_pemberian_obat where detail_pemberian_obat.no_rawat=?",rs.getString("no_rawat"))+Sequel.cariIsiAngka("select sum(tagihan_obat_langsung.besar_tagihan) from tagihan_obat_langsung where tagihan_obat_langsung.no_rawat=?",rs.getString("no_rawat"))+Sequel.cariIsiAngka("select sum(beri_obat_operasi.hargasatuan*beri_obat_operasi.jumlah) from beri_obat_operasi where beri_obat_operasi.no_rawat=?",rs.getString("no_rawat"));
                    ttlObat=ttlObat+Obat;
                    
                    Ranap_Dokter=0;
                    Ranap_Dokter=Sequel.cariIsiAngka("select sum(rawat_inap_dr.biaya_rawat) from rawat_inap_dr where rawat_inap_dr.no_rawat=?",rs.getString("no_rawat"));
                    ttlRanap_Dokter=ttlRanap_Dokter+Ranap_Dokter;
                    
                    Ranap_Dokter_Paramedis=0;
                    Ranap_Dokter_Paramedis=Sequel.cariIsiAngka("select sum(rawat_inap_drpr.biaya_rawat) from rawat_inap_drpr where rawat_inap_drpr.no_rawat=?",rs.getString("no_rawat"));
                    ttlRanap_Dokter=ttlRanap_Dokter+Ranap_Dokter_Paramedis;
                    
                    Ranap_Paramedis=0;
                    Ranap_Paramedis=Sequel.cariIsiAngka("select sum(rawat_inap_pr.biaya_rawat) from rawat_inap_pr where rawat_inap_pr.no_rawat=?",rs.getString("no_rawat"));
                    ttlRanap_Paramedis=ttlRanap_Paramedis+Ranap_Paramedis;
                    
                    Ralan_Dokter=0;
                    Ralan_Dokter=Sequel.cariIsiAngka("select sum(rawat_jl_dr.biaya_rawat) from rawat_jl_dr where rawat_jl_dr.no_rawat=?",rs.getString("no_rawat"));
                    ttlRalan_Dokter=ttlRalan_Dokter+Ralan_Dokter;
                    
                    Ralan_Dokter_Paramedis=0;
                    Ralan_Dokter_Paramedis=Sequel.cariIsiAngka("select sum(rawat_jl_drpr.biaya_rawat) from rawat_jl_drpr where rawat_jl_drpr.no_rawat=?",rs.getString("no_rawat"));
                    ttlRalan_Dokter=ttlRalan_Dokter+Ralan_Dokter_Paramedis;
                    
                    Ralan_Paramedis=0;
                    Ralan_Paramedis=Sequel.cariIsiAngka("select sum(rawat_jl_pr.biaya_rawat) from rawat_jl_pr where rawat_jl_pr.no_rawat=?",rs.getString("no_rawat"));
                    ttlRalan_Paramedis=ttlRalan_Paramedis+Ralan_Paramedis;
                    
                    Tambahan=0;
                    Tambahan=Sequel.cariIsiAngka("select sum(tambahan_biaya.besar_biaya) from tambahan_biaya where tambahan_biaya.no_rawat=?",rs.getString("no_rawat"));
                    ttlTambahan=ttlTambahan+Tambahan;
                    
                    Potongan=0;
                    Potongan=Sequel.cariIsiAngka("select sum(pengurangan_biaya.besar_pengurangan) from pengurangan_biaya where pengurangan_biaya.no_rawat=?",rs.getString("no_rawat"));
                    ttlPotongan=ttlPotongan+Potongan;
                    
                    Kamar=0;
                    Kamar=Sequel.cariIsiAngka("select sum(kamar_inap.ttl_biaya) from kamar_inap where kamar_inap.no_rawat=?",rs.getString("no_rawat"))+Sequel.cariIsiAngka("select sum(biaya_sekali.besar_biaya) from biaya_sekali inner join kamar_inap on kamar_inap.kd_kamar=biaya_sekali.kd_kamar where kamar_inap.no_rawat=?",rs.getString("no_rawat"));
                    ttlKamar=ttlKamar+Kamar;
                    
                    Harian=0;
                    Harian=Sequel.cariIsiAngka("select sum(biaya_harian.jml*biaya_harian.besar_biaya*kamar_inap.lama) from kamar_inap inner join biaya_harian on kamar_inap.kd_kamar=biaya_harian.kd_kamar where kamar_inap.no_rawat=?",rs.getString("no_rawat"));
                    ttlHarian=ttlHarian+Harian;
                    
                    Retur_Obat=0;
                    Retur_Obat=(-1)*Sequel.cariIsiAngka("select sum(detreturjual.subtotal) from detreturjual where detreturjual.no_retur_jual like ? ","%"+rs.getString("no_rawat")+"%");
                    ttlRetur_Obat=ttlRetur_Obat+Retur_Obat;
                    
                    Resep_Pulang=0;
                    Resep_Pulang=Sequel.cariIsiAngka("select sum(resep_pulang.total) from resep_pulang where resep_pulang.no_rawat=? ",rs.getString("no_rawat"));
                    ttlResep_Pulang=ttlResep_Pulang+Resep_Pulang;
                    
                    Deposit=0;
                    Deposit=Sequel.cariIsiAngka("select sum(deposit.besar_deposit) from deposit where deposit.no_rawat=? ",rs.getString("no_rawat"));
                    ttlDeposit=ttlDeposit+Deposit;
                    
                    ps2=koneksi.prepareStatement(
                        "select ranap_gabung.no_rawat2 from ranap_gabung where ranap_gabung.no_rawat=?");   
                    try {
                        ps2.setString(1,rs.getString("no_rawat"));
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            Laborat=Laborat+Sequel.cariIsiAngka("select sum(periksa_lab.biaya) from periksa_lab where periksa_lab.no_rawat=?",rs2.getString("no_rawat2"))+Sequel.cariIsiAngka("select sum(detail_periksa_lab.biaya_item) from detail_periksa_lab where detail_periksa_lab.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlLaborat=ttlLaborat+Laborat;

                            Radiologi=Radiologi+Sequel.cariIsiAngka("select sum(periksa_radiologi.biaya) from periksa_radiologi where periksa_radiologi.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlRadiologi=ttlRadiologi+Radiologi;

                            Operasi=Operasi+Sequel.cariIsiAngka("select sum(operasi.biayaoperator1+operasi.biayaoperator2+operasi.biayaoperator3+operasi.biayaasisten_operator1+operasi.biayaasisten_operator2+operasi.biayaasisten_operator3+operasi.biayainstrumen+operasi.biayadokter_anak+operasi.biayaperawaat_resusitas+operasi.biayadokter_anestesi+operasi.biayaasisten_anestesi+operasi.biayaasisten_anestesi2+operasi.biayabidan+operasi.biayabidan2+operasi.biayabidan3+operasi.biayaperawat_luar+operasi.biayaalat+operasi.biayasewaok+operasi.akomodasi+operasi.bagian_rs+operasi.biaya_omloop+operasi.biaya_omloop2+operasi.biaya_omloop3+operasi.biaya_omloop4+operasi.biaya_omloop5+operasi.biayasarpras+operasi.biaya_dokter_pjanak+operasi.biaya_dokter_umum) from operasi where operasi.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlOperasi=ttlOperasi+Operasi;

                            Obat=Obat+Sequel.cariIsiAngka("select sum(detail_pemberian_obat.total) from detail_pemberian_obat where detail_pemberian_obat.no_rawat=?",rs2.getString("no_rawat2"))+Sequel.cariIsiAngka("select sum(tagihan_obat_langsung.besar_tagihan) from tagihan_obat_langsung where tagihan_obat_langsung.no_rawat=?",rs2.getString("no_rawat2"))+Sequel.cariIsiAngka("select sum(beri_obat_operasi.hargasatuan*beri_obat_operasi.jumlah) from beri_obat_operasi where beri_obat_operasi.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlObat=ttlObat+Obat;

                            Ranap_Dokter=Ranap_Dokter+Sequel.cariIsiAngka("select sum(rawat_inap_dr.biaya_rawat) from rawat_inap_dr where rawat_inap_dr.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlRanap_Dokter=ttlRanap_Dokter+Ranap_Dokter;

                            Ranap_Dokter_Paramedis=Ranap_Dokter_Paramedis+Sequel.cariIsiAngka("select sum(rawat_inap_drpr.biaya_rawat) from rawat_inap_drpr where rawat_inap_drpr.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlRanap_Dokter=ttlRanap_Dokter+Ranap_Dokter_Paramedis;

                            Ranap_Paramedis=Ranap_Paramedis+Sequel.cariIsiAngka("select sum(rawat_inap_pr.biaya_rawat) from rawat_inap_pr where rawat_inap_pr.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlRanap_Paramedis=ttlRanap_Paramedis+Ranap_Paramedis;

                            Ralan_Dokter=Ralan_Dokter+Sequel.cariIsiAngka("select sum(rawat_jl_dr.biaya_rawat) from rawat_jl_dr where rawat_jl_dr.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlRalan_Dokter=ttlRalan_Dokter+Ralan_Dokter;

                            Ralan_Dokter_Paramedis=Ralan_Dokter_Paramedis+Sequel.cariIsiAngka("select sum(rawat_jl_drpr.biaya_rawat) from rawat_jl_drpr where rawat_jl_drpr.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlRalan_Dokter=ttlRalan_Dokter+Ralan_Dokter_Paramedis;

                            Ralan_Paramedis=Ralan_Paramedis+Sequel.cariIsiAngka("select sum(rawat_jl_pr.biaya_rawat) from rawat_jl_pr where rawat_jl_pr.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlRalan_Paramedis=ttlRalan_Paramedis+Ralan_Paramedis;

                            Tambahan=Tambahan+Sequel.cariIsiAngka("select sum(tambahan_biaya.besar_biaya) from tambahan_biaya where tambahan_biaya.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlTambahan=ttlTambahan+Tambahan;

                            Potongan=Potongan+Sequel.cariIsiAngka("select sum(pengurangan_biaya.besar_pengurangan) from pengurangan_biaya where pengurangan_biaya.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlPotongan=ttlPotongan+Potongan;

                            Kamar=Kamar+Sequel.cariIsiAngka("select sum(kamar_inap.ttl_biaya) from kamar_inap where kamar_inap.no_rawat=?",rs2.getString("no_rawat2"))+Sequel.cariIsiAngka("select sum(biaya_sekali.besar_biaya) from biaya_sekali inner join kamar_inap on kamar_inap.kd_kamar=biaya_sekali.kd_kamar where kamar_inap.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlKamar=ttlKamar+Kamar;

                            Harian=Harian+Sequel.cariIsiAngka("select sum(biaya_harian.jml*biaya_harian.besar_biaya*kamar_inap.lama) from kamar_inap inner join biaya_harian on kamar_inap.kd_kamar=biaya_harian.kd_kamar where kamar_inap.no_rawat=?",rs2.getString("no_rawat2"));
                            ttlHarian=ttlHarian+Harian;

                            Retur_Obat=Retur_Obat+(-1)*Sequel.cariIsiAngka("select sum(detreturjual.subtotal) from detreturjual where detreturjual.no_retur_jual like ? ","%"+rs2.getString("no_rawat2")+"%");
                            ttlRetur_Obat=ttlRetur_Obat+Retur_Obat;

                            Resep_Pulang=Resep_Pulang+Sequel.cariIsiAngka("select sum(resep_pulang.total) from resep_pulang where resep_pulang.no_rawat=? ",rs2.getString("no_rawat2"));
                            ttlResep_Pulang=ttlResep_Pulang+Resep_Pulang;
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
                    
                    Jumlah=Laborat+Radiologi+Operasi+Obat+Ranap_Dokter+Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Kamar+Registrasi+Harian+Retur_Obat+Resep_Pulang;
                    
                    diag="";
                    perkiraantarif=0;
                    pros="Aman";
                    ps2=koneksi.prepareStatement(
                        "select perkiraan_biaya_ranap.kd_penyakit,perkiraan_biaya_ranap.tarif from perkiraan_biaya_ranap where perkiraan_biaya_ranap.no_rawat=?");  
                    try{
                        ps2.setString(1,rs.getString("no_rawat"));
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            diag=rs2.getString("kd_penyakit");
                            perkiraantarif=rs2.getDouble("tarif");
                            if(perkiraantarif<=Jumlah){
                                pros="Tidak Aman";  
                            }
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
                    
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("kd_kamar")+" "+rs.getString("nm_bangsal"),
                        Sequel.cariIsi("select rujuk_masuk.perujuk from rujuk_masuk where rujuk_masuk.no_rawat=?",rs.getString("no_rawat")),Valid.SetAngka(Registrasi),
                        Valid.SetAngka(Ranap_Dokter+Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis),
                        Valid.SetAngka(Obat),Valid.SetAngka(Retur_Obat),Valid.SetAngka(Resep_Pulang),Valid.SetAngka(Laborat),Valid.SetAngka(Radiologi),Valid.SetAngka(Potongan),
                        Valid.SetAngka(Tambahan),Valid.SetAngka(Kamar),Valid.SetAngka(Operasi),Valid.SetAngka(Harian),Valid.SetAngka(Jumlah),
                        Valid.SetAngka(Deposit),Valid.SetAngka(Deposit-Jumlah),rs.getString("diagnosa_awal"),diag,Valid.SetAngka(perkiraantarif),pros
                    });
                    all=all+Laborat+Radiologi+Operasi+Obat+Ranap_Dokter+Ranap_Dokter_Paramedis+Ranap_Paramedis+Ralan_Dokter+Ralan_Dokter_Paramedis+Ralan_Paramedis+Tambahan+Potongan+Kamar+Registrasi+Harian+Retur_Obat+Resep_Pulang;
                }
                tabMode.addRow(new Object[]{
                    ">> Total ",":","","","",Valid.SetAngka(ttlRegistrasi),Valid.SetAngka(ttlRanap_Dokter+ttlRanap_Paramedis+ttlRalan_Dokter+ttlRalan_Paramedis),
                    Valid.SetAngka(ttlObat),Valid.SetAngka(ttlRetur_Obat),Valid.SetAngka(ttlResep_Pulang),Valid.SetAngka(ttlLaborat),Valid.SetAngka(ttlRadiologi),Valid.SetAngka(ttlPotongan),
                    Valid.SetAngka(ttlTambahan),Valid.SetAngka(ttlKamar),Valid.SetAngka(ttlOperasi),Valid.SetAngka(ttlHarian),Valid.SetAngka(all),Valid.SetAngka(ttlDeposit),
                    Valid.SetAngka(ttlDeposit-all),"","","",""
                });
            } catch (Exception e) {
                System.out.println("Notif 1 : "+e);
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
        this.setCursor(Cursor.getDefaultCursor());
    }
    
    public void isCek(){
        try {
            namakamar=koneksiDB.KAMARAKTIFRANAP();
        } catch (Exception ex) {
            namakamar="";
        }
        
        if(!namakamar.equals("")){
            if(akses.getkode().equals("Admin Utama")){
                NmBangsal.setText("");
                BtnSeek2.setEnabled(true);
                NmBangsal.setEditable(true);
            }else{
                NmBangsal.setText(namakamar);
                BtnSeek2.setEnabled(false);
                NmBangsal.setEditable(false);
            }                
        }else{
            BtnSeek2.setEnabled(true);
            NmBangsal.setEditable(true);
        }
    }


    private void isForm(){
        if(ChkCari.isSelected()==true){
            ChkCari.setVisible(false);
            FormCari.setPreferredSize(new Dimension(WIDTH,412));
            panelDiagnosa.setVisible(true);
            panelCari.setVisible(true);      
            ChkCari.setVisible(true);
        }else if(ChkCari.isSelected()==false){           
            ChkCari.setVisible(false);            
            FormCari.setPreferredSize(new Dimension(WIDTH,78));
            panelCari.setVisible(false);   
            panelDiagnosa.setVisible(false);
            ChkCari.setVisible(true);
        }
    }
    
    private void tampildiagnosa() {
        try{
            Valid.tabelKosong(tabModeDiagnosa);
            pspenyakit=koneksi.prepareStatement(
                    "select penyakit.kd_penyakit,penyakit.nm_penyakit,penyakit.ciri_ciri,penyakit.keterangan,kategori_penyakit.nm_kategori,kategori_penyakit.ciri_umum "+
                    "from kategori_penyakit inner join penyakit on penyakit.kd_ktg=kategori_penyakit.kd_ktg "+(Diagnosa.getText().trim().equals("")?"":"where penyakit.kd_penyakit like ? or "+
                    "penyakit.nm_penyakit like ? or penyakit.ciri_ciri like ? or penyakit.keterangan like ? or kategori_penyakit.nm_kategori like ? or kategori_penyakit.ciri_umum like ?")+
                    "order by penyakit.kd_penyakit  LIMIT 1000");
            try {
                if(!Diagnosa.getText().trim().equals("")){
                    pspenyakit.setString(1,"%"+Diagnosa.getText().trim()+"%");
                    pspenyakit.setString(2,"%"+Diagnosa.getText().trim()+"%");
                    pspenyakit.setString(3,"%"+Diagnosa.getText().trim()+"%");
                    pspenyakit.setString(4,"%"+Diagnosa.getText().trim()+"%");
                    pspenyakit.setString(5,"%"+Diagnosa.getText().trim()+"%");
                    pspenyakit.setString(6,"%"+Diagnosa.getText().trim()+"%"); 
                }
                     
                rs=pspenyakit.executeQuery();
                while(rs.next()){
                    tabModeDiagnosa.addRow(new Object[]{
                        rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6)
                    });
                } 
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(pspenyakit!=null){
                    pspenyakit.close();
                }
            }           
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
    }
    
    public void loadURL(String urlasli) {
        String url=koneksiDB.ENKRIPSIURLHYBRIDWEB(urlasli);
        try {
            createScene();
        } catch (Exception e) {
        }
        
        Platform.runLater(() -> {
            try {
                engine.load(url);
            }catch (Exception exception) {
                engine.load(url);
            }
        });   
    } 
    
    private void createScene() {        
        Platform.runLater(new Runnable() {

            public void run() {
                WebView view = new WebView();
                
                engine = view.getEngine();
                engine.setJavaScriptEnabled(true);
                
                engine.setCreatePopupHandler(new Callback<PopupFeatures, WebEngine>() {
                    @Override
                    public WebEngine call(PopupFeatures p) {
                        Stage stage = new Stage(StageStyle.TRANSPARENT);
                        return view.getEngine();
                    }
                });
                
                engine.getLoadWorker().exceptionProperty().addListener((ObservableValue<? extends Throwable> o, Throwable old, final Throwable value) -> {
                    if (engine.getLoadWorker().getState() == FAILED) {
                        SwingUtilities.invokeLater(() -> {
                            JOptionPane.showMessageDialog(
                                    null,
                                    (value != null) ?
                                            engine.getLocation() + "\n" + value.getMessage() :
                                            engine.getLocation() + "\nUnexpected Catatan.",
                                    "Loading Catatan...",
                                    JOptionPane.ERROR_MESSAGE);
                        });
                    }
                });
                
                engine.getLoadWorker().stateProperty().addListener(new ChangeListener<Worker.State>() {
                    @Override
                    public void changed(ObservableValue ov, Worker.State oldState, Worker.State newState) {
                        if (newState == Worker.State.SUCCEEDED) {
                            System.out.println(engine.getLocation());
                            try {
                                if(engine.getLocation().contains("Tampil")){
                                    runBackground(() ->tampil());
                                }
                            } catch (Exception ex) {
                                System.out.println("Notifikasi : "+ex);
                            }
                        }
                    }
                });
            }
        });
    }
    
    public void tampil2(){
        runBackground(() ->tampil());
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
