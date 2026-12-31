/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import fungsi.WarnaTable;
import fungsi.akses;
import fungsi.batasInput;
import fungsi.cachelogo;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;

/**
 *
 * @author perpustakaan
 */
public final class BridgingResumeKlinisRujukan extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private String kodeasal="",finger="",sql="";
    private StringBuilder htmlContent;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariDokter dokter;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public BridgingResumeKlinisRujukan(java.awt.Frame parent, boolean modal) {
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
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Jenis","Tanggal","Status","No.Rujukan (SSR)",
            "No.SEP","Kode Asal","Kode Tujuan","Faskes Tujuan","Alamat Tujuan","Kode Dokter","Dokter DPJP",
            "Keluhan Utama","Keadaan Umum","Kesadaran","GCS(E,V,M)","TD(mmHg)","Nadi(x/menit)","Suhu(C)",
            "RR(x/menit)","Kelainan","Alergi","Diagnosa","Kriteria Rujukan","Penunjang & Hasil","Terapi Diberikan",
            "Tindakan Medis","Rencana Lanjut"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return false;
            }
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 30; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(75);
            }else if(i==4){
                column.setPreferredWidth(65);
            }else if(i==5){
                column.setPreferredWidth(45);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(125);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(80);
            }else if(i==10){
                column.setPreferredWidth(180);
            }else if(i==11){
                column.setPreferredWidth(200);
            }else if(i==12){
                column.setPreferredWidth(90);
            }else if(i==13){
                column.setPreferredWidth(160);
            }else if(i==14){
                column.setPreferredWidth(200);
            }else if(i==15){
                column.setPreferredWidth(90);
            }else if(i==16){
                column.setPreferredWidth(90);
            }else if(i==17){
                column.setPreferredWidth(65);
            }else if(i==18){
                column.setPreferredWidth(63);
            }else if(i==19){
                column.setPreferredWidth(76);
            }else if(i==20){
                column.setPreferredWidth(48);
            }else if(i==21){
                column.setPreferredWidth(68);
            }else if(i==22){
                column.setPreferredWidth(200);
            }else if(i==23){
                column.setPreferredWidth(120);
            }else if(i==24){
                column.setPreferredWidth(200);
            }else if(i==25){
                column.setPreferredWidth(200);
            }else if(i==26){
                column.setPreferredWidth(250);
            }else if(i==27){
                column.setPreferredWidth(200);
            }else if(i==28){
                column.setPreferredWidth(200);
            }else if(i==29){
                column.setPreferredWidth(200);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        AlamatTujuan.setDocument(new batasInput((int)250).getKata(AlamatTujuan));
        Diagnosa.setDocument(new batasInput((int)500).getKata(Diagnosa));
        Keluhan.setDocument(new batasInput((int)2000).getKata(Keluhan));
        KeadaanUmum.setDocument(new batasInput((int)50).getKata(KeadaanUmum));
        Kesadaran.setDocument(new batasInput((int)50).getKata(Kesadaran));
        GCS.setDocument(new batasInput((int)10).getKata(GCS));
        TD.setDocument(new batasInput((int)8).getKata(TD));
        Nadi.setDocument(new batasInput((int)5).getKata(Nadi));
        Suhu.setDocument(new batasInput((int)5).getKata(Suhu));
        RR.setDocument(new batasInput((int)5).getKata(RR));
        Kelainan.setDocument(new batasInput((int)2000).getKata(Kelainan));
        Alergi.setDocument(new batasInput((int)100).getKata(Alergi));
        Alasan.setDocument(new batasInput((int)2000).getKata(Alasan));
        Penunjang.setDocument(new batasInput((int)10000).getKata(Penunjang));
        Terapi.setDocument(new batasInput((int)5000).getKata(Terapi));
        Tindakan.setDocument(new batasInput((int)5000).getKata(Tindakan));
        Rencana.setDocument(new batasInput((int)5000).getKata(Rencana));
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
        jPopupMenu1 = new widget.PopupMenu();
        MnSuratPengantar = new widget.MenuItem();
        MnResumeKlinis = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel1 = new widget.Label();
        TNoRw = new widget.TextBox();
        TNoRM = new widget.TextBox();
        TPasien = new widget.TextBox();
        jLabel2 = new widget.Label();
        Jenis = new widget.TextBox();
        jLabel3 = new widget.Label();
        Tanggal = new widget.TextBox();
        jLabel4 = new widget.Label();
        Status = new widget.TextBox();
        jLabel5 = new widget.Label();
        NoRujukan = new widget.TextBox();
        jLabel6 = new widget.Label();
        NoSEP = new widget.TextBox();
        jLabel7 = new widget.Label();
        KdTujuan = new widget.TextBox();
        NmTujuan = new widget.TextBox();
        jLabel8 = new widget.Label();
        AlamatTujuan = new widget.TextBox();
        jLabel9 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel10 = new widget.Label();
        Diagnosa = new widget.TextBox();
        jLabel11 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        Keluhan = new widget.TextArea();
        jLabel12 = new widget.Label();
        KeadaanUmum = new widget.TextBox();
        jLabel13 = new widget.Label();
        Kesadaran = new widget.TextBox();
        jLabel14 = new widget.Label();
        GCS = new widget.TextBox();
        jLabel15 = new widget.Label();
        TD = new widget.TextBox();
        jLabel16 = new widget.Label();
        Nadi = new widget.TextBox();
        jLabel17 = new widget.Label();
        Suhu = new widget.TextBox();
        jLabel18 = new widget.Label();
        RR = new widget.TextBox();
        jLabel19 = new widget.Label();
        scrollPane2 = new widget.ScrollPane();
        Kelainan = new widget.TextArea();
        jLabel20 = new widget.Label();
        Alergi = new widget.TextBox();
        jLabel21 = new widget.Label();
        scrollPane3 = new widget.ScrollPane();
        Alasan = new widget.TextArea();
        jLabel22 = new widget.Label();
        scrollPane4 = new widget.ScrollPane();
        Penunjang = new widget.TextArea();
        jLabel23 = new widget.Label();
        scrollPane5 = new widget.ScrollPane();
        Terapi = new widget.TextArea();
        jLabel24 = new widget.Label();
        scrollPane6 = new widget.ScrollPane();
        Tindakan = new widget.TextArea();
        jLabel25 = new widget.Label();
        scrollPane7 = new widget.ScrollPane();
        Rencana = new widget.TextArea();
        jLabelInfo = new widget.Label();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel26 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel27 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel28 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel29 = new widget.Label();
        LCount = new widget.Label();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnAmbil = new widget.Button();
        BtnSurat = new widget.Button();
        BtnResume = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnSuratPengantar.setBackground(new java.awt.Color(255, 255, 254));
        MnSuratPengantar.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSuratPengantar.setForeground(new java.awt.Color(50, 50, 50));
        MnSuratPengantar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnSuratPengantar.setText("Surat Pengantar");
        MnSuratPengantar.setName("MnSuratPengantar"); // NOI18N
        MnSuratPengantar.setPreferredSize(new java.awt.Dimension(170, 28));
        MnSuratPengantar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratPengantarActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnSuratPengantar);

        MnResumeKlinis.setBackground(new java.awt.Color(255, 255, 254));
        MnResumeKlinis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnResumeKlinis.setForeground(new java.awt.Color(50, 50, 50));
        MnResumeKlinis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnResumeKlinis.setText("Resume Klinis");
        MnResumeKlinis.setName("MnResumeKlinis"); // NOI18N
        MnResumeKlinis.setPreferredSize(new java.awt.Dimension(170, 28));
        MnResumeKlinis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnResumeKlinisActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnResumeKlinis);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Surat Pengantar & Resume Klinis Pasien Rujukan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.setPreferredSize(new java.awt.Dimension(457, 480));
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setPreferredSize(new java.awt.Dimension(102, 480));
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBorder(null);
        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(750, 959));
        FormInput.setLayout(null);

        jLabel1.setText("No.Rawat :");
        jLabel1.setName("jLabel1"); // NOI18N
        FormInput.add(jLabel1);
        jLabel1.setBounds(0, 10, 120, 23);

        TNoRw.setEditable(false);
        TNoRw.setBackground(new java.awt.Color(245, 250, 240));
        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        FormInput.add(TNoRw);
        TNoRw.setBounds(124, 10, 125, 23);

        TNoRM.setEditable(false);
        TNoRM.setBackground(new java.awt.Color(245, 250, 240));
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(251, 10, 90, 23);

        TPasien.setEditable(false);
        TPasien.setBackground(new java.awt.Color(245, 250, 240));
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(343, 10, 391, 23);

        jLabel2.setText("Jenis Surat :");
        jLabel2.setName("jLabel2"); // NOI18N
        FormInput.add(jLabel2);
        jLabel2.setBounds(0, 40, 120, 23);

        Jenis.setEditable(false);
        Jenis.setBackground(new java.awt.Color(245, 250, 240));
        Jenis.setHighlighter(null);
        Jenis.setName("Jenis"); // NOI18N
        FormInput.add(Jenis);
        Jenis.setBounds(124, 40, 125, 23);

        jLabel3.setText("Tanggal :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(254, 40, 80, 23);

        Tanggal.setEditable(false);
        Tanggal.setBackground(new java.awt.Color(245, 250, 240));
        Tanggal.setHighlighter(null);
        Tanggal.setName("Tanggal"); // NOI18N
        FormInput.add(Tanggal);
        Tanggal.setBounds(338, 40, 90, 23);

        jLabel4.setText("Status :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(434, 40, 70, 23);

        Status.setEditable(false);
        Status.setBackground(new java.awt.Color(245, 250, 240));
        Status.setHighlighter(null);
        Status.setName("Status"); // NOI18N
        FormInput.add(Status);
        Status.setBounds(508, 40, 226, 23);

        jLabel5.setText("No.Rujukan (SSR) :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 70, 120, 23);

        NoRujukan.setEditable(false);
        NoRujukan.setBackground(new java.awt.Color(245, 250, 240));
        NoRujukan.setHighlighter(null);
        NoRujukan.setName("NoRujukan"); // NOI18N
        FormInput.add(NoRujukan);
        NoRujukan.setBounds(124, 70, 250, 23);

        jLabel6.setText("No.SEP :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput.add(jLabel6);
        jLabel6.setBounds(380, 70, 70, 23);

        NoSEP.setEditable(false);
        NoSEP.setBackground(new java.awt.Color(245, 250, 240));
        NoSEP.setHighlighter(null);
        NoSEP.setName("NoSEP"); // NOI18N
        FormInput.add(NoSEP);
        NoSEP.setBounds(454, 70, 280, 23);

        jLabel7.setText("Faskes Tujuan :");
        jLabel7.setName("jLabel7"); // NOI18N
        FormInput.add(jLabel7);
        jLabel7.setBounds(0, 100, 120, 23);

        KdTujuan.setEditable(false);
        KdTujuan.setBackground(new java.awt.Color(245, 250, 240));
        KdTujuan.setHighlighter(null);
        KdTujuan.setName("KdTujuan"); // NOI18N
        FormInput.add(KdTujuan);
        KdTujuan.setBounds(124, 100, 125, 23);

        NmTujuan.setEditable(false);
        NmTujuan.setBackground(new java.awt.Color(245, 250, 240));
        NmTujuan.setHighlighter(null);
        NmTujuan.setName("NmTujuan"); // NOI18N
        FormInput.add(NmTujuan);
        NmTujuan.setBounds(251, 100, 483, 23);

        jLabel8.setText("Alamat Tujuan :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(0, 130, 120, 23);

        AlamatTujuan.setName("AlamatTujuan"); // NOI18N
        AlamatTujuan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlamatTujuanKeyPressed(evt);
            }
        });
        FormInput.add(AlamatTujuan);
        AlamatTujuan.setBounds(124, 130, 610, 23);

        jLabel9.setText("Dokter DPJP :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 160, 120, 23);

        KdDokter.setEditable(false);
        KdDokter.setBackground(new java.awt.Color(245, 250, 240));
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(124, 160, 125, 23);

        NmDokter.setEditable(false);
        NmDokter.setBackground(new java.awt.Color(245, 250, 240));
        NmDokter.setHighlighter(null);
        NmDokter.setName("NmDokter"); // NOI18N
        FormInput.add(NmDokter);
        NmDokter.setBounds(251, 160, 453, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('1');
        BtnDokter.setToolTipText("Alt+1");
        BtnDokter.setName("BtnDokter"); // NOI18N
        BtnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokterActionPerformed(evt);
            }
        });
        BtnDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDokterKeyPressed(evt);
            }
        });
        FormInput.add(BtnDokter);
        BtnDokter.setBounds(706, 160, 28, 23);

        jLabel10.setText("Diagnosa :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 190, 120, 23);

        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(Diagnosa);
        Diagnosa.setBounds(124, 190, 610, 23);

        jLabel11.setText("Keluhan Utama :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 220, 120, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        Keluhan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Keluhan.setColumns(20);
        Keluhan.setRows(5);
        Keluhan.setName("Keluhan"); // NOI18N
        Keluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(Keluhan);
        FormInput.add(scrollPane1);
        scrollPane1.setBounds(124, 220, 610, 53);

        jLabel12.setText("Keadaan Umum :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 278, 120, 23);

        KeadaanUmum.setName("KeadaanUmum"); // NOI18N
        KeadaanUmum.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeadaanUmumKeyPressed(evt);
            }
        });
        FormInput.add(KeadaanUmum);
        KeadaanUmum.setBounds(124, 278, 180, 23);

        jLabel13.setText("Kesadaran :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(310, 278, 75, 23);

        Kesadaran.setName("Kesadaran"); // NOI18N
        Kesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesadaranKeyPressed(evt);
            }
        });
        FormInput.add(Kesadaran);
        Kesadaran.setBounds(389, 278, 130, 23);

        jLabel14.setText("GCS(E,V,M) :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(525, 278, 80, 23);

        GCS.setName("GCS"); // NOI18N
        GCS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                GCSKeyPressed(evt);
            }
        });
        FormInput.add(GCS);
        GCS.setBounds(609, 278, 125, 23);

        jLabel15.setText("TD(mmHg) :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 308, 120, 23);

        TD.setName("TD"); // NOI18N
        TD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDKeyPressed(evt);
            }
        });
        FormInput.add(TD);
        TD.setBounds(124, 308, 70, 23);

        jLabel16.setText("Nadi(x/menit) :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(200, 308, 90, 23);

        Nadi.setName("Nadi"); // NOI18N
        Nadi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NadiKeyPressed(evt);
            }
        });
        FormInput.add(Nadi);
        Nadi.setBounds(294, 308, 60, 23);

        jLabel17.setText("Suhu(C) :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(360, 308, 65, 23);

        Suhu.setName("Suhu"); // NOI18N
        Suhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SuhuKeyPressed(evt);
            }
        });
        FormInput.add(Suhu);
        Suhu.setBounds(429, 308, 60, 23);

        jLabel18.setText("RR(x/menit) :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(495, 308, 85, 23);

        RR.setName("RR"); // NOI18N
        RR.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RRKeyPressed(evt);
            }
        });
        FormInput.add(RR);
        RR.setBounds(584, 308, 60, 23);

        jLabel19.setText("Kelainan :");
        jLabel19.setName("jLabel19"); // NOI18N
        FormInput.add(jLabel19);
        jLabel19.setBounds(0, 338, 120, 23);

        scrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane2.setName("scrollPane2"); // NOI18N

        Kelainan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Kelainan.setColumns(20);
        Kelainan.setRows(5);
        Kelainan.setName("Kelainan"); // NOI18N
        Kelainan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelainanKeyPressed(evt);
            }
        });
        scrollPane2.setViewportView(Kelainan);
        FormInput.add(scrollPane2);
        scrollPane2.setBounds(124, 338, 610, 53);

        jLabel20.setText("Alergi :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(0, 396, 120, 23);

        Alergi.setName("Alergi"); // NOI18N
        Alergi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlergiKeyPressed(evt);
            }
        });
        FormInput.add(Alergi);
        Alergi.setBounds(124, 396, 610, 23);

        jLabel21.setText("Kriteria Rujukan :");
        jLabel21.setName("jLabel21"); // NOI18N
        FormInput.add(jLabel21);
        jLabel21.setBounds(0, 426, 120, 23);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        Alasan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Alasan.setColumns(20);
        Alasan.setRows(5);
        Alasan.setName("Alasan"); // NOI18N
        Alasan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlasanKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(Alasan);
        FormInput.add(scrollPane3);
        scrollPane3.setBounds(124, 426, 610, 63);

        jLabel22.setText("Penunjang & Hasil :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(0, 494, 120, 23);

        scrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane4.setName("scrollPane4"); // NOI18N

        Penunjang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Penunjang.setColumns(20);
        Penunjang.setRows(5);
        Penunjang.setName("Penunjang"); // NOI18N
        Penunjang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenunjangKeyPressed(evt);
            }
        });
        scrollPane4.setViewportView(Penunjang);
        FormInput.add(scrollPane4);
        scrollPane4.setBounds(124, 494, 610, 113);

        jLabel23.setText("Terapi Diberikan :");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(0, 612, 120, 23);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane5.setName("scrollPane5"); // NOI18N

        Terapi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Terapi.setColumns(20);
        Terapi.setRows(5);
        Terapi.setName("Terapi"); // NOI18N
        Terapi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TerapiKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(Terapi);
        FormInput.add(scrollPane5);
        scrollPane5.setBounds(124, 612, 610, 113);

        jLabel24.setText("Tindakan Medis :");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(0, 730, 120, 23);

        scrollPane6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane6.setName("scrollPane6"); // NOI18N

        Tindakan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Tindakan.setColumns(20);
        Tindakan.setRows(5);
        Tindakan.setName("Tindakan"); // NOI18N
        Tindakan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TindakanKeyPressed(evt);
            }
        });
        scrollPane6.setViewportView(Tindakan);
        FormInput.add(scrollPane6);
        scrollPane6.setBounds(124, 730, 610, 93);

        jLabel25.setText("Rencana Lanjut :");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(0, 828, 120, 23);

        scrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane7.setName("scrollPane7"); // NOI18N

        Rencana.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Rencana.setColumns(20);
        Rencana.setRows(5);
        Rencana.setName("Rencana"); // NOI18N
        Rencana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RencanaKeyPressed(evt);
            }
        });
        scrollPane7.setViewportView(Rencana);
        FormInput.add(scrollPane7);
        scrollPane7.setBounds(124, 828, 610, 93);

        jLabelInfo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelInfo.setText("* Kriteria, penunjang, terapi, tindakan dan rencana ditulis satu butir per baris, penomoran dibuat otomatis saat dicetak");
        jLabelInfo.setName("jLabelInfo"); // NOI18N
        FormInput.add(jLabelInfo);
        jLabelInfo.setBounds(124, 926, 610, 23);
        scrollInput.setViewportView(FormInput);
        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);
        TabRawat.addTab("Input Resume Klinis", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit, dihapus ataupun dicetak");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbObatKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbObat);
        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel26.setText("Tanggal :");
        jLabel26.setName("jLabel26"); // NOI18N
        jLabel26.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel26);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel27.setText("s.d.");
        jLabel27.setName("jLabel27"); // NOI18N
        jLabel27.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel27);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel28.setText("Key Word :");
        jLabel28.setName("jLabel28"); // NOI18N
        jLabel28.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel28);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(205, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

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
        panelGlass9.add(BtnCari);

        jLabel29.setText("Record :");
        jLabel29.setName("jLabel29"); // NOI18N
        jLabel29.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel29);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(LCount);
        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);
        TabRawat.addTab("Data Resume Klinis", internalFrame3);
        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnAmbil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/refresh.png"))); // NOI18N
        BtnAmbil.setMnemonic('R');
        BtnAmbil.setText("Ambil Data RM");
        BtnAmbil.setToolTipText("Alt+R");
        BtnAmbil.setName("BtnAmbil"); // NOI18N
        BtnAmbil.setPreferredSize(new java.awt.Dimension(140, 30));
        BtnAmbil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAmbilActionPerformed(evt);
            }
        });
        BtnAmbil.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAmbilKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnAmbil);

        BtnSurat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnSurat.setMnemonic('P');
        BtnSurat.setText("Surat Pengantar");
        BtnSurat.setToolTipText("Alt+P");
        BtnSurat.setName("BtnSurat"); // NOI18N
        BtnSurat.setPreferredSize(new java.awt.Dimension(145, 30));
        BtnSurat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSuratActionPerformed(evt);
            }
        });
        BtnSurat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSuratKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSurat);

        BtnResume.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnResume.setMnemonic('L');
        BtnResume.setText("Resume Klinis");
        BtnResume.setToolTipText("Alt+L");
        BtnResume.setName("BtnResume"); // NOI18N
        BtnResume.setPreferredSize(new java.awt.Dimension(135, 30));
        BtnResume.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnResumeActionPerformed(evt);
            }
        });
        BtnResume.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnResumeKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnResume);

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

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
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
        panelGlass8.add(BtnAll);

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
        internalFrame1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(simpan()==true){
            JOptionPane.showMessageDialog(null,"Data resume klinis rujukan berhasil disimpan..!!");
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        TabRawat.setSelectedIndex(0);
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus di Data Resume Klinis..!!");
            TabRawat.setSelectedIndex(1);
            runBackground(() ->tampilData());
        }else if(tbObat.getSelectedRow()!= -1){
            int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data yang mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                if(Sequel.queryu2tf("delete from rujukan_resume_klinis where rujukan_resume_klinis.no_rawat=? and rujukan_resume_klinis.jenis=? and rujukan_resume_klinis.no_rujukan=?",3,new String[]{
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),3).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()
                })==true){
                    tabMode.removeRow(tbObat.getSelectedRow());
                    LCount.setText(""+tabMode.getRowCount());
                    emptTeks();
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, data resume klinis rujukan gagal dihapus..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus..!!");
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        TabRawat.setSelectedIndex(1);
        runBackground(() ->tampilData());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampilData());
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            getData();
            if((evt.getClickCount()==2)&&(tbObat.getSelectedRow()!= -1)){
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                getData();
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void MnSuratPengantarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratPengantarActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            getData();
            BtnSuratActionPerformed(null);
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data resume klinis yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnSuratPengantarActionPerformed

    private void MnResumeKlinisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnResumeKlinisActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            getData();
            BtnResumeActionPerformed(null);
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data resume klinis yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnResumeKlinisActionPerformed

    private void BtnAmbilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAmbilActionPerformed
        if(TNoRw.getText().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(JOptionPane.showConfirmDialog(rootPane,"Isian yang sudah diubah akan diganti data rekam medis terbaru. Lanjutkan..??","Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            ambilDataRM();
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_BtnAmbilActionPerformed

    private void BtnSuratActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSuratActionPerformed
        if(simpan()==true){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Valid.MyReport("rptSuratPengantarRujukan.jasper","report","::[ Surat Pengantar "+Jenis.getText()+" ]::",getParameter());
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_BtnSuratActionPerformed

    private void BtnResumeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnResumeActionPerformed
        if(simpan()==true){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Valid.MyReport("rptResumeKlinisRujukan.jasper","report","::[ Resume Klinis Pasien "+Jenis.getText()+" ]::",getParameter());
            this.setCursor(Cursor.getDefaultCursor());
        }
    }//GEN-LAST:event_BtnResumeActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                        NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    }
                    BtnDokter.requestFocus();
                    dokter=null;
                }
            });
            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        dokter.isCek();
        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try{
            htmlContent = new StringBuilder();
            htmlContent.append("<tr class='isi2'>").
                            append("<td valign='top' colspan='30' align='center'>").
                                append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                append("<font size='2' face='Tahoma'>DATA RESUME KLINIS PASIEN RUJUKAN<br><br></font>").
                            append("</td>").
                        append("</tr>").
                        append("<tr class='isi'>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan (SSR)</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.SEP</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Asal</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Tujuan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Faskes Tujuan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alamat Tujuan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Dokter</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter DPJP</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keluhan Utama</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keadaan Umum</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kesadaran</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>GCS(E,V,M)</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>TD(mmHg)</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nadi(x/menit)</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Suhu(C)</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>RR(x/menit)</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelainan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Alergi</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Diagnosa</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kriteria Rujukan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Penunjang &amp; Hasil</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Terapi Diberikan</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tindakan Medis</b></td>").
                            append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Rencana Lanjut</b></td>").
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
                                append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,20).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,21).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,22).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,23).toString()).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,24).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,25).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,26).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,27).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,28).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                                append("<td valign='top'>").append(tbObat.getValueAt(i,29).toString().replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll("\\n","<br>")).append("</td>").
                            append("</tr>");
            }
            LoadHTML.setText(
                "<html>"+
                  "<table width='4200px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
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
                    f = new File("DataResumeKlinisRujukan.html");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Desktop.getDesktop().browse(f.toURI());
                    break;
                case "Laporan 2 (WPS)":
                    f = new File("DataResumeKlinisRujukan.wps");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RESUME KLINIS PASIEN RUJUKAN<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 3 (Excel)":
                    f = new File("DataResumeKlinisRujukan.xls");
                    bw = new BufferedWriter(new FileWriter(f));
                    bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                    "<tr class='isi2'>"+
                                        "<td valign='top' align='center'>"+
                                            "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                            akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                            akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                            "<font size='2' face='Tahoma'>DATA RESUME KLINIS PASIEN RUJUKAN<br><br></font>"+
                                        "</td>"+
                                   "</tr>"+
                                "</table>")
                    );
                    bw.close();
                    LoadHTML.setText("");
                    Valid.panggilUrl2(f.toString());
                    break;
                case "Laporan 4 (CSV)":
                    f = new File("DataResumeKlinisRujukan.csv");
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

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampilData());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnPrint);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampilData());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampilData());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampilData());
                    }
                }
            });
        }
    }//GEN-LAST:event_formWindowOpened

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        Valid.pindah(evt,AlamatTujuan,Diagnosa);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void AlamatTujuanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlamatTujuanKeyPressed
        Valid.pindah(evt,TNoRw,BtnDokter);
    }//GEN-LAST:event_AlamatTujuanKeyPressed

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        Valid.pindah(evt,BtnDokter,Keluhan);
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void KeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanKeyPressed
        Valid.pindah2(evt,Diagnosa,KeadaanUmum);
    }//GEN-LAST:event_KeluhanKeyPressed

    private void KeadaanUmumKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeadaanUmumKeyPressed
        Valid.pindah(evt,Keluhan,Kesadaran);
    }//GEN-LAST:event_KeadaanUmumKeyPressed

    private void KesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesadaranKeyPressed
        Valid.pindah(evt,KeadaanUmum,GCS);
    }//GEN-LAST:event_KesadaranKeyPressed

    private void GCSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_GCSKeyPressed
        Valid.pindah(evt,Kesadaran,TD);
    }//GEN-LAST:event_GCSKeyPressed

    private void TDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDKeyPressed
        Valid.pindah(evt,GCS,Nadi);
    }//GEN-LAST:event_TDKeyPressed

    private void NadiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NadiKeyPressed
        Valid.pindah(evt,TD,Suhu);
    }//GEN-LAST:event_NadiKeyPressed

    private void SuhuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SuhuKeyPressed
        Valid.pindah(evt,Nadi,RR);
    }//GEN-LAST:event_SuhuKeyPressed

    private void RRKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RRKeyPressed
        Valid.pindah(evt,Suhu,Kelainan);
    }//GEN-LAST:event_RRKeyPressed

    private void KelainanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelainanKeyPressed
        Valid.pindah2(evt,RR,Alergi);
    }//GEN-LAST:event_KelainanKeyPressed

    private void AlergiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlergiKeyPressed
        Valid.pindah(evt,Kelainan,Alasan);
    }//GEN-LAST:event_AlergiKeyPressed

    private void AlasanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlasanKeyPressed
        Valid.pindah2(evt,Alergi,Penunjang);
    }//GEN-LAST:event_AlasanKeyPressed

    private void PenunjangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenunjangKeyPressed
        Valid.pindah2(evt,Alasan,Terapi);
    }//GEN-LAST:event_PenunjangKeyPressed

    private void TerapiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TerapiKeyPressed
        Valid.pindah2(evt,Penunjang,Tindakan);
    }//GEN-LAST:event_TerapiKeyPressed

    private void TindakanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TindakanKeyPressed
        Valid.pindah2(evt,Terapi,Rencana);
    }//GEN-LAST:event_TindakanKeyPressed

    private void RencanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RencanaKeyPressed
        Valid.pindah2(evt,Tindakan,BtnSimpan);
    }//GEN-LAST:event_RencanaKeyPressed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,Rencana,BtnBatal);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnBatalActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnSimpan,BtnHapus);
        }
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnBatal,BtnAmbil);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnAmbilKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAmbilKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAmbilActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnHapus,BtnSurat);
        }
    }//GEN-LAST:event_BtnAmbilKeyPressed

    private void BtnSuratKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSuratKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSuratActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnAmbil,BtnResume);
        }
    }//GEN-LAST:event_BtnSuratKeyPressed

    private void BtnResumeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnResumeKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnResumeActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnSurat,BtnPrint);
        }
    }//GEN-LAST:event_BtnResumeKeyPressed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnResume,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnPrint,BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{
            Valid.pindah(evt,BtnAll,TCari);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            BridgingResumeKlinisRujukan dialog = new BridgingResumeKlinisRujukan(new javax.swing.JFrame(), true);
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
    private widget.TextBox AlamatTujuan;
    private widget.TextArea Alasan;
    private widget.TextBox Alergi;
    private widget.Button BtnAll;
    private widget.Button BtnAmbil;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDokter;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnResume;
    private widget.Button BtnSimpan;
    private widget.Button BtnSurat;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox Diagnosa;
    private widget.PanelBiasa FormInput;
    private widget.TextBox GCS;
    private widget.TextBox Jenis;
    private widget.TextBox KdDokter;
    private widget.TextBox KdTujuan;
    private widget.TextBox KeadaanUmum;
    private widget.TextArea Kelainan;
    private widget.TextArea Keluhan;
    private widget.TextBox Kesadaran;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnResumeKlinis;
    private widget.MenuItem MnSuratPengantar;
    private widget.TextBox Nadi;
    private widget.TextBox NmDokter;
    private widget.TextBox NmTujuan;
    private widget.TextBox NoRujukan;
    private widget.TextBox NoSEP;
    private widget.TextArea Penunjang;
    private widget.TextBox RR;
    private widget.TextArea Rencana;
    private widget.ScrollPane Scroll;
    private widget.TextBox Status;
    private widget.TextBox Suhu;
    private widget.TextBox TCari;
    private widget.TextBox TD;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabRawat;
    private widget.TextBox Tanggal;
    private widget.TextArea Terapi;
    private widget.TextArea Tindakan;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel2;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel29;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private widget.Label jLabelInfo;
    private widget.PopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane4;
    private widget.ScrollPane scrollPane5;
    private widget.ScrollPane scrollPane6;
    private widget.ScrollPane scrollPane7;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    //kode asal dan kode tujuan memakai jenis kode yang sama, kode BPJS untuk rujukan BPJS/PCare dan kode Kemenkes untuk rujukan Satu Sehat
    public void setNoRm(String jenis,String norawat,String status,String norujukan,String nosep,String tanggal,String kodefaskesasal,String kodetujuan,String namatujuan,String alamattujuan,String kodedokter,String diagnosa,String alasan) {
        TabRawat.setSelectedIndex(0);
        kodeasal=kodefaskesasal;
        Jenis.setText(jenis);
        TNoRw.setText(norawat);
        TNoRM.setText("");
        TPasien.setText("");
        Status.setText(status);
        NoRujukan.setText(norujukan);
        NoSEP.setText(nosep);
        Tanggal.setText(tanggal);
        KdTujuan.setText(kodetujuan);
        NmTujuan.setText(namatujuan);
        AlamatTujuan.setText(alamattujuan);
        KdDokter.setText(kodedokter);
        NmDokter.setText(Sequel.cariIsi("select dokter.nm_dokter from dokter where dokter.kd_dokter=?",kodedokter));
        Diagnosa.setText(diagnosa);
        Alasan.setText(alasan);
        Rencana.setText("");
        Rencana.setEditable(jenis.equals("Rujuk Balik"));
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien from reg_periksa inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,norawat);
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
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
            System.out.println("Notifikasi : "+e);
        }
        //resume yang dibuat sebelum nomor rujukan terbit dilanjutkan memakai nomor yang baru terbit
        if((!norujukan.equals(""))&&(Sequel.cariInteger("select count(rujukan_resume_klinis.no_rawat) from rujukan_resume_klinis where rujukan_resume_klinis.no_rujukan='' and rujukan_resume_klinis.jenis='"+jenis+"' and rujukan_resume_klinis.no_rawat=?",norawat)>0)){
            Sequel.mengedittf("rujukan_resume_klinis","no_rawat=? and jenis=? and no_rujukan=''","no_rujukan=?",3,new String[]{norujukan,norawat,jenis});
        }
        if(tampil()==false){
            ambilDataRM();
        }
        Valid.SetTgl(DTPCari1,Valid.SetTgl(tanggal));
        TCari.setText(norawat);
    }

    private void tampilData() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                    "select rujukan_resume_klinis.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,rujukan_resume_klinis.jenis,rujukan_resume_klinis.tanggal,rujukan_resume_klinis.status,rujukan_resume_klinis.no_rujukan,"+
                    "rujukan_resume_klinis.no_sep,rujukan_resume_klinis.kd_faskes_asal,rujukan_resume_klinis.kd_faskes_tujuan,rujukan_resume_klinis.nm_faskes_tujuan,rujukan_resume_klinis.alamat_tujuan,"+
                    "rujukan_resume_klinis.kd_dokter,dokter.nm_dokter,rujukan_resume_klinis.keluhan_utama,rujukan_resume_klinis.keadaan_umum,rujukan_resume_klinis.kesadaran,rujukan_resume_klinis.gcs,"+
                    "rujukan_resume_klinis.td,rujukan_resume_klinis.nadi,rujukan_resume_klinis.suhu,rujukan_resume_klinis.rr,rujukan_resume_klinis.kelainan,rujukan_resume_klinis.alergi,rujukan_resume_klinis.diagnosa,"+
                    "rujukan_resume_klinis.alasan,rujukan_resume_klinis.penunjang,rujukan_resume_klinis.terapi,rujukan_resume_klinis.tindakan,rujukan_resume_klinis.rencana from rujukan_resume_klinis "+
                    "inner join reg_periksa on reg_periksa.no_rawat=rujukan_resume_klinis.no_rawat inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                    "inner join dokter on dokter.kd_dokter=rujukan_resume_klinis.kd_dokter where rujukan_resume_klinis.tanggal between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (rujukan_resume_klinis.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? or rujukan_resume_klinis.no_rujukan like ? or "+
                    "rujukan_resume_klinis.no_sep like ? or rujukan_resume_klinis.nm_faskes_tujuan like ? or rujukan_resume_klinis.diagnosa like ? or dokter.nm_dokter like ?) ")+
                    "order by rujukan_resume_klinis.tanggal,rujukan_resume_klinis.no_rawat");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText().trim()+"%");
                    ps.setString(6,"%"+TCari.getText().trim()+"%");
                    ps.setString(7,"%"+TCari.getText().trim()+"%");
                    ps.setString(8,"%"+TCari.getText().trim()+"%");
                    ps.setString(9,"%"+TCari.getText().trim()+"%");
                    ps.setString(10,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("jenis"),rs.getString("tanggal"),rs.getString("status"),rs.getString("no_rujukan"),
                        rs.getString("no_sep"),rs.getString("kd_faskes_asal"),rs.getString("kd_faskes_tujuan"),rs.getString("nm_faskes_tujuan"),rs.getString("alamat_tujuan"),rs.getString("kd_dokter"),
                        rs.getString("nm_dokter"),rs.getString("keluhan_utama"),rs.getString("keadaan_umum"),rs.getString("kesadaran"),rs.getString("gcs"),rs.getString("td"),rs.getString("nadi"),
                        rs.getString("suhu"),rs.getString("rr"),rs.getString("kelainan"),rs.getString("alergi"),rs.getString("diagnosa"),rs.getString("alasan"),rs.getString("penunjang"),
                        rs.getString("terapi"),rs.getString("tindakan"),rs.getString("rencana")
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
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            Jenis.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Tanggal.setText(Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()));
            Status.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            NoRujukan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            NoSEP.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            kodeasal=tbObat.getValueAt(tbObat.getSelectedRow(),8).toString();
            KdTujuan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            NmTujuan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            AlamatTujuan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            Keluhan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            KeadaanUmum.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            Kesadaran.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            GCS.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            TD.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            Nadi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            Suhu.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            RR.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            Kelainan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            Alergi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            Alasan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            Penunjang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            Terapi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            Tindakan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            Rencana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            Rencana.setEditable(Jenis.getText().equals("Rujuk Balik"));
        }
    }

    public void emptTeks() {
        Keluhan.setText("");
        KeadaanUmum.setText("");
        Kesadaran.setText("");
        GCS.setText("");
        TD.setText("");
        Nadi.setText("");
        Suhu.setText("");
        RR.setText("");
        Kelainan.setText("");
        Alergi.setText("");
        Diagnosa.setText("");
        Alasan.setText("");
        Penunjang.setText("");
        Terapi.setText("");
        Tindakan.setText("");
        Rencana.setText("");
        Keluhan.requestFocus();
    }

    private boolean tampil() {
        boolean ada=false;
        try {
            ps=koneksi.prepareStatement(
                    "select rujukan_resume_klinis.kd_dokter,dokter.nm_dokter,rujukan_resume_klinis.alamat_tujuan,rujukan_resume_klinis.keluhan_utama,rujukan_resume_klinis.keadaan_umum,rujukan_resume_klinis.kesadaran,rujukan_resume_klinis.gcs,rujukan_resume_klinis.td,"+
                    "rujukan_resume_klinis.nadi,rujukan_resume_klinis.suhu,rujukan_resume_klinis.rr,rujukan_resume_klinis.kelainan,rujukan_resume_klinis.alergi,rujukan_resume_klinis.diagnosa,"+
                    "rujukan_resume_klinis.alasan,rujukan_resume_klinis.penunjang,rujukan_resume_klinis.terapi,rujukan_resume_klinis.tindakan,rujukan_resume_klinis.rencana "+
                    "from rujukan_resume_klinis inner join dokter on dokter.kd_dokter=rujukan_resume_klinis.kd_dokter "+
                    "where rujukan_resume_klinis.no_rawat=? and rujukan_resume_klinis.jenis=? and rujukan_resume_klinis.no_rujukan=?");
            try {
                ps.setString(1,TNoRw.getText());
                ps.setString(2,Jenis.getText());
                ps.setString(3,NoRujukan.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    ada=true;
                    KdDokter.setText(rs.getString("kd_dokter"));
                    NmDokter.setText(rs.getString("nm_dokter"));
                    AlamatTujuan.setText(rs.getString("alamat_tujuan"));
                    Keluhan.setText(rs.getString("keluhan_utama"));
                    KeadaanUmum.setText(rs.getString("keadaan_umum"));
                    Kesadaran.setText(rs.getString("kesadaran"));
                    GCS.setText(rs.getString("gcs"));
                    TD.setText(rs.getString("td"));
                    Nadi.setText(rs.getString("nadi"));
                    Suhu.setText(rs.getString("suhu"));
                    RR.setText(rs.getString("rr"));
                    Kelainan.setText(rs.getString("kelainan"));
                    Alergi.setText(rs.getString("alergi"));
                    Diagnosa.setText(rs.getString("diagnosa"));
                    Alasan.setText(rs.getString("alasan"));
                    Penunjang.setText(rs.getString("penunjang"));
                    Terapi.setText(rs.getString("terapi"));
                    Tindakan.setText(rs.getString("tindakan"));
                    Rencana.setText(rs.getString("rencana"));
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
            System.out.println("Notifikasi : "+e);
        }
        return ada;
    }

    private void ambilDataRM() {
        Keluhan.setText("");
        Kesadaran.setText("");
        GCS.setText("");
        TD.setText("");
        Nadi.setText("");
        Suhu.setText("");
        RR.setText("");
        Kelainan.setText("");
        Alergi.setText("");
        try {
            //pemeriksaan terakhir, pasien rawat inap yang belum diperiksa di ruangan memakai pemeriksaan rawat jalan/IGD
            sql="";
            for(String tabel:(Status.getText().equals("Ranap")?new String[]{"pemeriksaan_ranap","pemeriksaan_ralan"}:new String[]{"pemeriksaan_ralan"})){
                if(sql.equals("")){
                    ps=koneksi.prepareStatement(
                            "select "+tabel+".suhu_tubuh,"+tabel+".tensi,"+tabel+".nadi,"+tabel+".respirasi,"+tabel+".gcs,"+tabel+".kesadaran,"+tabel+".keluhan,"+tabel+".pemeriksaan,"+tabel+".alergi "+
                            "from "+tabel+" where "+tabel+".no_rawat=? order by "+tabel+".tgl_perawatan desc,"+tabel+".jam_rawat desc limit 1");
                    try {
                        ps.setString(1,TNoRw.getText());
                        rs=ps.executeQuery();
                        if(rs.next()){
                            sql=tabel;
                            Keluhan.setText(rs.getString("keluhan"));
                            Kesadaran.setText(rs.getString("kesadaran"));
                            GCS.setText(rs.getString("gcs"));
                            TD.setText(rs.getString("tensi"));
                            Nadi.setText(rs.getString("nadi"));
                            Suhu.setText(rs.getString("suhu_tubuh"));
                            RR.setText(rs.getString("respirasi"));
                            Kelainan.setText(rs.getString("pemeriksaan"));
                            Alergi.setText(rs.getString("alergi"));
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
                }
            }

            KeadaanUmum.setText("");
            for(String tabel:(Status.getText().equals("Ranap")?new String[]{"penilaian_medis_ranap","penilaian_medis_igd","penilaian_medis_ralan"}:new String[]{"penilaian_medis_igd","penilaian_medis_ralan"})){
                if(KeadaanUmum.getText().equals("")){
                    KeadaanUmum.setText(Sequel.cariIsi("select "+tabel+".keadaan from "+tabel+" where "+tabel+".no_rawat=?",TNoRw.getText()));
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }

        //hasil lab digabung per pemeriksaan
        StringBuilder penunjang = new StringBuilder();
        try {
            ps=koneksi.prepareStatement(
                    "select detail_periksa_lab.tgl_periksa,detail_periksa_lab.jam,detail_periksa_lab.kd_jenis_prw,jns_perawatan_lab.nm_perawatan,template_laboratorium.Pemeriksaan,detail_periksa_lab.nilai,template_laboratorium.satuan "+
                    "from detail_periksa_lab inner join template_laboratorium on template_laboratorium.id_template=detail_periksa_lab.id_template "+
                    "inner join jns_perawatan_lab on jns_perawatan_lab.kd_jenis_prw=detail_periksa_lab.kd_jenis_prw where detail_periksa_lab.no_rawat=? and detail_periksa_lab.nilai<>'' "+
                    "order by detail_periksa_lab.tgl_periksa,detail_periksa_lab.jam,detail_periksa_lab.kd_jenis_prw,template_laboratorium.urut");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                sql="";
                while(rs.next()){
                    if(!sql.equals(rs.getString("tgl_periksa")+rs.getString("jam")+rs.getString("kd_jenis_prw"))){
                        penunjang.append(sql.equals("")?"":"\n").append(rs.getString("nm_perawatan")).append(" : ");
                        sql=rs.getString("tgl_periksa")+rs.getString("jam")+rs.getString("kd_jenis_prw");
                    }else{
                        penunjang.append(", ");
                    }
                    penunjang.append((rs.getString("Pemeriksaan").trim()+" "+rs.getString("nilai").trim()+" "+rs.getString("satuan").trim()).trim().replaceAll("\\s*[\r\n]+\\s*"," "));
                }
                if(!sql.equals("")){
                    penunjang.append("\n");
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
            System.out.println("Notifikasi : "+e);
        }
        Penunjang.setText(penunjang.toString()+
                getBaris("select concat('Radiologi : ',hasil_radiologi.hasil) from hasil_radiologi where hasil_radiologi.no_rawat=? order by hasil_radiologi.tgl_periksa,hasil_radiologi.jam"));
        penunjang=null;
        Terapi.setText(getBaris(
                "select concat(databarang.nama_brng,' ',sum(detail_pemberian_obat.jml),' ',databarang.kode_sat) from detail_pemberian_obat inner join databarang on databarang.kode_brng=detail_pemberian_obat.kode_brng "+
                "where detail_pemberian_obat.no_rawat=? group by databarang.nama_brng,databarang.kode_sat order by databarang.nama_brng"));
        sql=getBaris("select concat(prosedur_pasien.kode,' ',icd9.deskripsi_panjang) from prosedur_pasien inner join icd9 on icd9.kode=prosedur_pasien.kode where prosedur_pasien.no_rawat=? order by prosedur_pasien.status,prosedur_pasien.prioritas")+
            getBaris("select distinct paket_operasi.nm_perawatan from operasi inner join paket_operasi on paket_operasi.kode_paket=operasi.kode_paket where operasi.no_rawat=? order by paket_operasi.nm_perawatan");
        //prosedur ICD-9-CM belum diisi, memakai tindakan yang sudah diinput
        if(sql.equals("")){
            for(String tabel:new String[]{"rawat_jl_dr","rawat_jl_drpr","rawat_jl_pr"}){
                sql=sql+getBaris("select distinct jns_perawatan.nm_perawatan from "+tabel+" inner join jns_perawatan on jns_perawatan.kd_jenis_prw="+tabel+".kd_jenis_prw where "+tabel+".no_rawat=? order by jns_perawatan.nm_perawatan");
            }
            for(String tabel:new String[]{"rawat_inap_dr","rawat_inap_drpr","rawat_inap_pr"}){
                sql=sql+getBaris("select distinct jns_perawatan_inap.nm_perawatan from "+tabel+" inner join jns_perawatan_inap on jns_perawatan_inap.kd_jenis_prw="+tabel+".kd_jenis_prw where "+tabel+".no_rawat=? order by jns_perawatan_inap.nm_perawatan");
            }
        }
        Tindakan.setText(sql);
    }

    //satu data satu baris, baris baru di dalam data dijadikan spasi
    private String getBaris(String query) {
        StringBuilder baris = new StringBuilder();
        try {
            ps=koneksi.prepareStatement(query);
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                while(rs.next()){
                    if(rs.getString(1)!=null){
                        baris.append(rs.getString(1).trim().replaceAll("\\s*[\r\n]+\\s*"," ")).append("\n");
                    }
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
            System.out.println("Notifikasi : "+e);
        }
        String hasil=baris.toString();
        baris=null;
        return hasil;
    }

    private boolean simpan() {
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(KdDokter.getText().trim().equals("")||NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter DPJP");
        }else if(Diagnosa.getText().trim().equals("")){
            Valid.textKosong(Diagnosa,"Diagnosa");
        }else if(Keluhan.getText().trim().equals("")){
            Valid.textKosong(Keluhan,"Keluhan Utama");
        }else if(KeadaanUmum.getText().trim().equals("")){
            Valid.textKosong(KeadaanUmum,"Keadaan Umum");
        }else if(Alasan.getText().trim().equals("")){
            Valid.textKosong(Alasan,"Kriteria Rujukan");
        }else if(Jenis.getText().equals("Rujuk Balik")&&Rencana.getText().trim().equals("")){
            Valid.textKosong(Rencana,"Rencana Tindak Lanjut");
        }else{
            boolean hasil=Sequel.menyimpantf("rujukan_resume_klinis","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?",27,new String[]{
                TNoRw.getText(),Jenis.getText(),NoRujukan.getText(),KdDokter.getText(),AlamatTujuan.getText(),
                Valid.SetTgl(Tanggal.getText()),Status.getText(),NoSEP.getText(),kodeasal,KdTujuan.getText(),NmTujuan.getText(),
                Keluhan.getText(),KeadaanUmum.getText(),Kesadaran.getText(),GCS.getText(),TD.getText(),Nadi.getText(),
                Suhu.getText(),RR.getText(),Kelainan.getText(),Alergi.getText(),Diagnosa.getText(),Alasan.getText(),
                Penunjang.getText(),Terapi.getText(),Tindakan.getText(),Rencana.getText()
            },"no_rawat=? and jenis=? and no_rujukan=?","kd_dokter=?,alamat_tujuan=?,tanggal=?,status=?,no_sep=?,kd_faskes_asal=?,kd_faskes_tujuan=?,nm_faskes_tujuan=?,keluhan_utama=?,keadaan_umum=?,kesadaran=?,gcs=?,td=?,nadi=?,suhu=?,rr=?,kelainan=?,alergi=?,diagnosa=?,alasan=?,penunjang=?,terapi=?,tindakan=?,rencana=?",27,new String[]{
                KdDokter.getText(),AlamatTujuan.getText(),
                Valid.SetTgl(Tanggal.getText()),Status.getText(),NoSEP.getText(),kodeasal,KdTujuan.getText(),NmTujuan.getText(),
                Keluhan.getText(),KeadaanUmum.getText(),Kesadaran.getText(),GCS.getText(),TD.getText(),Nadi.getText(),
                Suhu.getText(),RR.getText(),Kelainan.getText(),Alergi.getText(),Diagnosa.getText(),Alasan.getText(),
                Penunjang.getText(),Terapi.getText(),Tindakan.getText(),Rencana.getText(),
                TNoRw.getText(),Jenis.getText(),NoRujukan.getText()
            });
            if(hasil==false){
                JOptionPane.showMessageDialog(null,"Maaf, data resume klinis rujukan gagal disimpan..!!");
            }
            return hasil;
        }
        return false;
    }

    private Map<String, Object> getParameter() {
        Map<String, Object> param = new HashMap<>();
        param.put("namars",akses.getnamars());
        param.put("alamatrs",akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs());
        param.put("kotars",akses.getkabupatenrs());
        param.put("logo",cachelogo.getLogo());
        param.put("kodeasal",kodeasal);
        param.put("norawat",TNoRw.getText());
        param.put("jenis",Jenis.getText());
        param.put("norujukan",NoRujukan.getText());
        param.put("nosep",NoSEP.getText());
        param.put("tanggal",Tanggal.getText());
        param.put("kodetujuan",KdTujuan.getText());
        param.put("namatujuan",NmTujuan.getText());
        param.put("alasan",getUrutan(Alasan.getText(),true));
        param.put("penunjang",getUrutan(Penunjang.getText(),false));
        param.put("terapi",getUrutan(Terapi.getText(),false));
        param.put("tindakan",getUrutan(Tindakan.getText(),false));
        param.put("rencana",getUrutan(Rencana.getText(),false));
        finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",KdDokter.getText());
        param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+NmDokter.getText()+"\nID "+(finger.equals("")?KdDokter.getText():finger)+"\n"+Tanggal.getText());
        return param;
    }

    //kriteria memakai angka 1,2,3 dan lainnya memakai huruf a,b,c sesuai format surat rujukan
    private String getUrutan(String isi,boolean angka) {
        StringBuilder urutan = new StringBuilder();
        int nomor=0;
        for(String baris:isi.split("\n")){
            if(!baris.trim().equals("")){
                urutan.append(nomor==0?"":"\n").append(angka?String.valueOf(nomor+1)+". ":(nomor<26?String.valueOf((char)('a'+nomor))+". ":"- ")).append(baris.trim());
                nomor++;
            }
        }
        String hasil=urutan.toString();
        urutan=null;
        return hasil;
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnHapus.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnPrint.setEnabled(akses.getsisrute_rujukan_keluar());
        MnSuratPengantar.setEnabled(akses.getsisrute_rujukan_keluar());
        MnResumeKlinis.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnSurat.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnResume.setEnabled(akses.getsisrute_rujukan_keluar());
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
