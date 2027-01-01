/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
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
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

/**
 *
 * @author perpustakaan
 */
public final class BPJSRujukanKompetensi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeKriteria,tabModeFaskes;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private ApiBPJSSisrute api=new ApiBPJSSisrute();
    private SatuSehatCekNIK cekViaSatuSehat=new SatuSehatCekNIK();
    private String URL="",requestJson="",user="",link="",utc="",idkriteria="",idfaskes="",pencarianfaskes="",alamattujuan="",stratatujuan="",norujukan="",norujukanlama="";
    private HttpHeaders headers;
    private HttpEntity requestEntity;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode nameNode;
    private JsonNode response;
    private JsonNode jejaringwilayah;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariDokter dokter;
    private BPJSCekReferensiPenyakit penyakit;
    private BPJSCekReferensiKelompokLayananSisrute kelompok;
    private BPJSCekReferensiSpesialistikSisrute spesialis;
    private BPJSCekReferensiProsedurSisrute prosedur;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public BPJSRujukanKompetensi(java.awt.Frame parent, boolean modal) {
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
            "No.SEP","No.Rawat","No.RM","Nama Pasien","Tgl.Rujukan","R.Kunjungan","No.Rujukan",
            "No.Rujukan Nasional","Kode PPK","Nama PPK Rujukan","Jenis Pelayanan","Tipe Rujukan","Kode Diagnosa","Nama Diagnosa",
            "Kode Spesialis","Nama Spesialis","Kelompok Layanan","Catatan","Keterangan Rujukan","ID Service Request"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 20; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(125);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(65);
            }else if(i==3){
                column.setPreferredWidth(160);
            }else if(i==4){
                column.setPreferredWidth(66);
            }else if(i==5){
                column.setPreferredWidth(71);
            }else if(i==6){
                column.setPreferredWidth(125);
            }else if(i==7){
                column.setPreferredWidth(160);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(180);
            }else if(i==10){
                column.setPreferredWidth(95);
            }else if(i==11){
                column.setPreferredWidth(90);
            }else if(i==12){
                column.setPreferredWidth(81);
            }else if(i==13){
                column.setPreferredWidth(180);
            }else if(i==14){
                column.setPreferredWidth(78);
            }else if(i==15){
                column.setPreferredWidth(140);
            }else if(i==16){
                column.setPreferredWidth(160);
            }else if(i==17){
                column.setPreferredWidth(180);
            }else if(i==18){
                column.setPreferredWidth(180);
            }else if(i==19){
                column.setPreferredWidth(220);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeKriteria=new DefaultTableModel(null,new Object[]{"P","Link ID","Kriteria Rujukan","Tipe","Prosedur ICD-9-CM"}){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){
                return (colIndex==0)||((colIndex==4)&&(!getValueAt(rowIndex,3).toString().equals("boolean")));
            }
            Class[] types = new Class[] {
                java.lang.Boolean.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class
            };
            @Override
            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        };
        tbKriteria.setModel(tabModeKriteria);
        tbKriteria.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKriteria.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 5; i++) {
            TableColumn column = tbKriteria.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(75);
            }else if(i==2){
                column.setPreferredWidth(320);
            }else if(i==3){
                column.setPreferredWidth(50);
            }else if(i==4){
                column.setPreferredWidth(102);
            }
        }
        tbKriteria.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeFaskes=new DefaultTableModel(null,new Object[]{
            "Kode PPK","Nama PPK","Strata","Kelas","Kantor Cabang","Jarak","Jadwal","Jml.Rujuk",
            "Kapasitas","Persentase","Alamat","No.Telp","Kode Satu Sehat","RBK"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbFaskes.setModel(tabModeFaskes);
        tbFaskes.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbFaskes.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbFaskes.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(65);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(40);
            }else if(i==4){
                column.setPreferredWidth(110);
            }else if(i==5){
                column.setPreferredWidth(50);
            }else if(i==6){
                column.setPreferredWidth(130);
            }else if(i==7){
                column.setPreferredWidth(56);
            }else if(i==8){
                column.setPreferredWidth(55);
            }else if(i==9){
                column.setPreferredWidth(62);
            }else if(i==10){
                column.setPreferredWidth(250);
            }else if(i==11){
                column.setPreferredWidth(100);
            }else if(i==12){
                column.setPreferredWidth(90);
            }else if(i==13){
                column.setPreferredWidth(35);
            }
        }
        tbFaskes.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        Catatan.setDocument(new batasInput((int)200).getKata(Catatan));
        Keterangan.setDocument(new batasInput((int)500).getKata(Keterangan));
        Instruksi.setDocument(new batasInput((int)500).getKata(Instruksi));

        try {
            link=koneksiDB.URLAPIBPJSRUJUKANSISRUTE();
        } catch (Exception e) {
            System.out.println("E : "+e);
        }

        try {
            user=akses.getkode().replace(" ","").substring(0,9);
        } catch (Exception e) {
            user=akses.getkode();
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
        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N
        jPopupMenu1 = new widget.PopupMenu();
        MnSuratRujukan = new widget.MenuItem();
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
        NoSEP = new widget.TextBox();
        jLabel3 = new widget.Label();
        NoKartu = new widget.TextBox();
        jLabel4 = new widget.Label();
        JenisPelayanan = new widget.ComboBox();
        jLabel5 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel6 = new widget.Label();
        IDDokter = new widget.TextBox();
        jLabel7 = new widget.Label();
        IDEncounter = new widget.TextBox();
        jLabel8 = new widget.Label();
        IDPasien = new widget.TextBox();
        jLabel9 = new widget.Label();
        TanggalRujukan = new widget.Tanggal();
        jLabel10 = new widget.Label();
        TanggalKunjungan = new widget.Tanggal();
        jLabel11 = new widget.Label();
        TipeRujukan = new widget.ComboBox();
        jLabel12 = new widget.Label();
        KdPenyakit = new widget.TextBox();
        NmPenyakit = new widget.TextBox();
        BtnDiagnosa = new widget.Button();
        jLabel13 = new widget.Label();
        KdKelompok = new widget.TextBox();
        NmKelompok = new widget.TextBox();
        BtnKelompok = new widget.Button();
        jLabel14 = new widget.Label();
        KdSpesialis = new widget.TextBox();
        NmSpesialis = new widget.TextBox();
        BtnSpesialis = new widget.Button();
        jLabel15 = new widget.Label();
        ScrollKriteria = new widget.ScrollPane();
        tbKriteria = new widget.Table();
        BtnKriteria = new widget.Button();
        BtnProsedur = new widget.Button();
        jLabel16 = new widget.Label();
        Propinsi = new widget.ComboBox();
        jLabel17 = new widget.Label();
        Kabupaten = new widget.ComboBox();
        jLabel18 = new widget.Label();
        ScrollFaskes = new widget.ScrollPane();
        tbFaskes = new widget.Table();
        BtnFaskes = new widget.Button();
        jLabel19 = new widget.Label();
        KdPpkRujukan = new widget.TextBox();
        NmPpkRujukan = new widget.TextBox();
        jLabel20 = new widget.Label();
        KdPpkSatuSehat = new widget.TextBox();
        jLabel21 = new widget.Label();
        Catatan = new widget.TextBox();
        jLabel22 = new widget.Label();
        Keterangan = new widget.TextBox();
        jLabel23 = new widget.Label();
        Instruksi = new widget.TextBox();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel24 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel25 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel26 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel27 = new widget.Label();
        LCount = new widget.Label();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnSuratRujukan.setBackground(new java.awt.Color(255, 255, 254));
        MnSuratRujukan.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSuratRujukan.setForeground(new java.awt.Color(50, 50, 50));
        MnSuratRujukan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnSuratRujukan.setText("Surat Rujukan");
        MnSuratRujukan.setName("MnSuratRujukan"); // NOI18N
        MnSuratRujukan.setPreferredSize(new java.awt.Dimension(250, 28));
        MnSuratRujukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratRujukanActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnSuratRujukan);

        MnResumeKlinis.setBackground(new java.awt.Color(255, 255, 254));
        MnResumeKlinis.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnResumeKlinis.setForeground(new java.awt.Color(50, 50, 50));
        MnResumeKlinis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnResumeKlinis.setText("Surat Pengantar & Resume Klinis");
        MnResumeKlinis.setName("MnResumeKlinis"); // NOI18N
        MnResumeKlinis.setPreferredSize(new java.awt.Dimension(250, 28));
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rujukan Keluar Berbasis Kompetensi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 648));
        FormInput.setLayout(null);

        jLabel1.setText("No.Rawat :");
        jLabel1.setName("jLabel1"); // NOI18N
        FormInput.add(jLabel1);
        jLabel1.setBounds(0, 10, 110, 23);

        TNoRw.setEditable(false);
        TNoRw.setBackground(new java.awt.Color(245, 250, 240));
        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        FormInput.add(TNoRw);
        TNoRw.setBounds(114, 10, 131, 23);

        TNoRM.setEditable(false);
        TNoRM.setBackground(new java.awt.Color(245, 250, 240));
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(247, 10, 90, 23);

        TPasien.setEditable(false);
        TPasien.setBackground(new java.awt.Color(245, 250, 240));
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(339, 10, 405, 23);

        jLabel2.setText("No.SEP :");
        jLabel2.setName("jLabel2"); // NOI18N
        FormInput.add(jLabel2);
        jLabel2.setBounds(0, 40, 110, 23);

        NoSEP.setEditable(false);
        NoSEP.setBackground(new java.awt.Color(245, 250, 240));
        NoSEP.setHighlighter(null);
        NoSEP.setName("NoSEP"); // NOI18N
        FormInput.add(NoSEP);
        NoSEP.setBounds(114, 40, 150, 23);

        jLabel3.setText("No.Kartu :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(270, 40, 60, 23);

        NoKartu.setEditable(false);
        NoKartu.setBackground(new java.awt.Color(245, 250, 240));
        NoKartu.setHighlighter(null);
        NoKartu.setName("NoKartu"); // NOI18N
        FormInput.add(NoKartu);
        NoKartu.setBounds(334, 40, 130, 23);

        jLabel4.setText("Jenis Pelayanan :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(472, 40, 106, 23);

        JenisPelayanan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "1. Rawat Inap", "2. Rawat Jalan" }));
        JenisPelayanan.setName("JenisPelayanan"); // NOI18N
        JenisPelayanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisPelayananKeyPressed(evt);
            }
        });
        FormInput.add(JenisPelayanan);
        JenisPelayanan.setBounds(582, 40, 162, 23);

        jLabel5.setText("Dokter Perujuk :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 70, 110, 23);

        KdDokter.setEditable(false);
        KdDokter.setBackground(new java.awt.Color(245, 250, 240));
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(114, 70, 100, 23);

        NmDokter.setEditable(false);
        NmDokter.setBackground(new java.awt.Color(245, 250, 240));
        NmDokter.setHighlighter(null);
        NmDokter.setName("NmDokter"); // NOI18N
        FormInput.add(NmDokter);
        NmDokter.setBounds(216, 70, 220, 23);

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
        BtnDokter.setBounds(438, 70, 28, 23);

        jLabel6.setText("ID Dokter :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput.add(jLabel6);
        jLabel6.setBounds(472, 70, 80, 23);

        IDDokter.setEditable(false);
        IDDokter.setBackground(new java.awt.Color(245, 250, 240));
        IDDokter.setHighlighter(null);
        IDDokter.setName("IDDokter"); // NOI18N
        FormInput.add(IDDokter);
        IDDokter.setBounds(556, 70, 188, 23);

        jLabel7.setText("ID Encounter :");
        jLabel7.setName("jLabel7"); // NOI18N
        FormInput.add(jLabel7);
        jLabel7.setBounds(0, 100, 110, 23);

        IDEncounter.setEditable(false);
        IDEncounter.setBackground(new java.awt.Color(245, 250, 240));
        IDEncounter.setHighlighter(null);
        IDEncounter.setName("IDEncounter"); // NOI18N
        FormInput.add(IDEncounter);
        IDEncounter.setBounds(114, 100, 352, 23);

        jLabel8.setText("ID Pasien :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(472, 100, 80, 23);

        IDPasien.setEditable(false);
        IDPasien.setBackground(new java.awt.Color(245, 250, 240));
        IDPasien.setHighlighter(null);
        IDPasien.setName("IDPasien"); // NOI18N
        FormInput.add(IDPasien);
        IDPasien.setBounds(556, 100, 188, 23);

        jLabel9.setText("Tgl.Rujukan :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(0, 130, 110, 23);

        TanggalRujukan.setForeground(new java.awt.Color(50, 70, 50));
        TanggalRujukan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        TanggalRujukan.setDisplayFormat("dd-MM-yyyy");
        TanggalRujukan.setName("TanggalRujukan"); // NOI18N
        TanggalRujukan.setOpaque(false);
        TanggalRujukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalRujukanKeyPressed(evt);
            }
        });
        FormInput.add(TanggalRujukan);
        TanggalRujukan.setBounds(114, 130, 90, 23);

        jLabel10.setText("Rencana Kunjungan :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(210, 130, 120, 23);

        TanggalKunjungan.setForeground(new java.awt.Color(50, 70, 50));
        TanggalKunjungan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        TanggalKunjungan.setDisplayFormat("dd-MM-yyyy");
        TanggalKunjungan.setName("TanggalKunjungan"); // NOI18N
        TanggalKunjungan.setOpaque(false);
        TanggalKunjungan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKunjunganKeyPressed(evt);
            }
        });
        FormInput.add(TanggalKunjungan);
        TanggalKunjungan.setBounds(334, 130, 90, 23);

        jLabel11.setText("Tipe Rujukan :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(472, 130, 106, 23);

        TipeRujukan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "0. Penuh", "1. Partial", "2. Rujuk Balik" }));
        TipeRujukan.setName("TipeRujukan"); // NOI18N
        TipeRujukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TipeRujukanKeyPressed(evt);
            }
        });
        FormInput.add(TipeRujukan);
        TipeRujukan.setBounds(582, 130, 162, 23);

        jLabel12.setText("Diagnosa Rujukan :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(0, 160, 110, 23);

        KdPenyakit.setEditable(false);
        KdPenyakit.setBackground(new java.awt.Color(245, 250, 240));
        KdPenyakit.setHighlighter(null);
        KdPenyakit.setName("KdPenyakit"); // NOI18N
        FormInput.add(KdPenyakit);
        KdPenyakit.setBounds(114, 160, 80, 23);

        NmPenyakit.setEditable(false);
        NmPenyakit.setBackground(new java.awt.Color(245, 250, 240));
        NmPenyakit.setHighlighter(null);
        NmPenyakit.setName("NmPenyakit"); // NOI18N
        FormInput.add(NmPenyakit);
        NmPenyakit.setBounds(196, 160, 518, 23);

        BtnDiagnosa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDiagnosa.setMnemonic('2');
        BtnDiagnosa.setToolTipText("Alt+2");
        BtnDiagnosa.setName("BtnDiagnosa"); // NOI18N
        BtnDiagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDiagnosaActionPerformed(evt);
            }
        });
        BtnDiagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(BtnDiagnosa);
        BtnDiagnosa.setBounds(716, 160, 28, 23);

        jLabel13.setText("Kelompok Layanan :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(0, 190, 110, 23);

        KdKelompok.setEditable(false);
        KdKelompok.setBackground(new java.awt.Color(245, 250, 240));
        KdKelompok.setHighlighter(null);
        KdKelompok.setName("KdKelompok"); // NOI18N
        FormInput.add(KdKelompok);
        KdKelompok.setBounds(114, 190, 50, 23);

        NmKelompok.setEditable(false);
        NmKelompok.setBackground(new java.awt.Color(245, 250, 240));
        NmKelompok.setHighlighter(null);
        NmKelompok.setName("NmKelompok"); // NOI18N
        FormInput.add(NmKelompok);
        NmKelompok.setBounds(166, 190, 190, 23);

        BtnKelompok.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnKelompok.setMnemonic('4');
        BtnKelompok.setToolTipText("Alt+4");
        BtnKelompok.setName("BtnKelompok"); // NOI18N
        BtnKelompok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKelompokActionPerformed(evt);
            }
        });
        BtnKelompok.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKelompokKeyPressed(evt);
            }
        });
        FormInput.add(BtnKelompok);
        BtnKelompok.setBounds(358, 190, 28, 23);

        jLabel14.setText("Spesialis Tujuan :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(390, 190, 100, 23);

        KdSpesialis.setEditable(false);
        KdSpesialis.setBackground(new java.awt.Color(245, 250, 240));
        KdSpesialis.setHighlighter(null);
        KdSpesialis.setName("KdSpesialis"); // NOI18N
        FormInput.add(KdSpesialis);
        KdSpesialis.setBounds(494, 190, 50, 23);

        NmSpesialis.setEditable(false);
        NmSpesialis.setBackground(new java.awt.Color(245, 250, 240));
        NmSpesialis.setHighlighter(null);
        NmSpesialis.setName("NmSpesialis"); // NOI18N
        FormInput.add(NmSpesialis);
        NmSpesialis.setBounds(546, 190, 168, 23);

        BtnSpesialis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSpesialis.setMnemonic('5');
        BtnSpesialis.setToolTipText("Alt+5");
        BtnSpesialis.setName("BtnSpesialis"); // NOI18N
        BtnSpesialis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSpesialisActionPerformed(evt);
            }
        });
        BtnSpesialis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSpesialisKeyPressed(evt);
            }
        });
        FormInput.add(BtnSpesialis);
        BtnSpesialis.setBounds(716, 190, 28, 23);

        jLabel15.setText("Kriteria Rujukan :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(0, 220, 110, 23);

        ScrollKriteria.setName("ScrollKriteria"); // NOI18N
        ScrollKriteria.setOpaque(true);

        tbKriteria.setToolTipText("Silahkan centang salah satu kriteria sebagai alasan rujukan");
        tbKriteria.setName("tbKriteria"); // NOI18N
        tbKriteria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbKriteriaMouseClicked(evt);
            }
        });
        ScrollKriteria.setViewportView(tbKriteria);
        FormInput.add(ScrollKriteria);
        ScrollKriteria.setBounds(114, 220, 600, 95);

        BtnKriteria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnKriteria.setMnemonic('6');
        BtnKriteria.setToolTipText("Alt+6 : Ambil Kriteria Rujukan");
        BtnKriteria.setName("BtnKriteria"); // NOI18N
        BtnKriteria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKriteriaActionPerformed(evt);
            }
        });
        BtnKriteria.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKriteriaKeyPressed(evt);
            }
        });
        FormInput.add(BtnKriteria);
        BtnKriteria.setBounds(716, 220, 28, 23);

        BtnProsedur.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnProsedur.setMnemonic('7');
        BtnProsedur.setToolTipText("Alt+7 : Pilih Prosedur");
        BtnProsedur.setName("BtnProsedur"); // NOI18N
        BtnProsedur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnProsedurActionPerformed(evt);
            }
        });
        BtnProsedur.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnProsedurKeyPressed(evt);
            }
        });
        FormInput.add(BtnProsedur);
        BtnProsedur.setBounds(716, 246, 28, 23);

        jLabel16.setText("Provinsi Tujuan :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 320, 110, 23);

        Propinsi.setName("Propinsi"); // NOI18N
        Propinsi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                PropinsiItemStateChanged(evt);
            }
        });
        Propinsi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PropinsiKeyPressed(evt);
            }
        });
        FormInput.add(Propinsi);
        Propinsi.setBounds(114, 320, 242, 23);

        jLabel17.setText("Kabupaten/Kota :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(360, 320, 98, 23);

        Kabupaten.setName("Kabupaten"); // NOI18N
        Kabupaten.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KabupatenKeyPressed(evt);
            }
        });
        FormInput.add(Kabupaten);
        Kabupaten.setBounds(462, 320, 252, 23);

        jLabel18.setText("PPK Tersedia :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(0, 350, 110, 23);

        ScrollFaskes.setName("ScrollFaskes"); // NOI18N
        ScrollFaskes.setOpaque(true);

        tbFaskes.setToolTipText("Silahkan klik untuk memilih PPK Rujukan");
        tbFaskes.setName("tbFaskes"); // NOI18N
        tbFaskes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbFaskesMouseClicked(evt);
            }
        });
        tbFaskes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbFaskesKeyReleased(evt);
            }
        });
        ScrollFaskes.setViewportView(tbFaskes);
        FormInput.add(ScrollFaskes);
        ScrollFaskes.setBounds(114, 350, 600, 170);

        BtnFaskes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnFaskes.setMnemonic('8');
        BtnFaskes.setToolTipText("Alt+8 : Cari PPK Rujukan");
        BtnFaskes.setName("BtnFaskes"); // NOI18N
        BtnFaskes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFaskesActionPerformed(evt);
            }
        });
        BtnFaskes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnFaskesKeyPressed(evt);
            }
        });
        FormInput.add(BtnFaskes);
        BtnFaskes.setBounds(716, 350, 28, 23);

        jLabel19.setText("PPK Rujukan :");
        jLabel19.setName("jLabel19"); // NOI18N
        FormInput.add(jLabel19);
        jLabel19.setBounds(0, 525, 110, 23);

        KdPpkRujukan.setEditable(false);
        KdPpkRujukan.setBackground(new java.awt.Color(245, 250, 240));
        KdPpkRujukan.setHighlighter(null);
        KdPpkRujukan.setName("KdPpkRujukan"); // NOI18N
        FormInput.add(KdPpkRujukan);
        KdPpkRujukan.setBounds(114, 525, 80, 23);

        NmPpkRujukan.setEditable(false);
        NmPpkRujukan.setBackground(new java.awt.Color(245, 250, 240));
        NmPpkRujukan.setHighlighter(null);
        NmPpkRujukan.setName("NmPpkRujukan"); // NOI18N
        FormInput.add(NmPpkRujukan);
        NmPpkRujukan.setBounds(196, 525, 300, 23);

        jLabel20.setText("Kode Satu Sehat :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(500, 525, 100, 23);

        KdPpkSatuSehat.setEditable(false);
        KdPpkSatuSehat.setBackground(new java.awt.Color(245, 250, 240));
        KdPpkSatuSehat.setHighlighter(null);
        KdPpkSatuSehat.setName("KdPpkSatuSehat"); // NOI18N
        FormInput.add(KdPpkSatuSehat);
        KdPpkSatuSehat.setBounds(604, 525, 140, 23);

        jLabel21.setText("Catatan :");
        jLabel21.setName("jLabel21"); // NOI18N
        FormInput.add(jLabel21);
        jLabel21.setBounds(0, 555, 110, 23);

        Catatan.setName("Catatan"); // NOI18N
        Catatan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CatatanKeyPressed(evt);
            }
        });
        FormInput.add(Catatan);
        Catatan.setBounds(114, 555, 630, 23);

        jLabel22.setText("Keterangan :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(0, 585, 110, 23);

        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        FormInput.add(Keterangan);
        Keterangan.setBounds(114, 585, 630, 23);

        jLabel23.setText("Instruksi Pasien :");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(0, 615, 110, 23);

        Instruksi.setName("Instruksi"); // NOI18N
        Instruksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InstruksiKeyPressed(evt);
            }
        });
        FormInput.add(Instruksi);
        Instruksi.setBounds(114, 615, 630, 23);
        scrollInput.setViewportView(FormInput);
        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);
        TabRawat.addTab("Input Rujukan", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diganti, dihapus ataupun dicetak");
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

        jLabel24.setText("Tgl.Rujukan :");
        jLabel24.setName("jLabel24"); // NOI18N
        jLabel24.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel24);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel25.setText("s.d.");
        jLabel25.setName("jLabel25"); // NOI18N
        jLabel25.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel25);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel26.setText("Key Word :");
        jLabel26.setName("jLabel26"); // NOI18N
        jLabel26.setPreferredSize(new java.awt.Dimension(62, 23));
        panelGlass9.add(jLabel26);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(205, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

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

        jLabel27.setText("Record :");
        jLabel27.setName("jLabel27"); // NOI18N
        jLabel27.setPreferredSize(new java.awt.Dimension(47, 23));
        panelGlass9.add(jLabel27);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(LCount);
        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);
        TabRawat.addTab("Data Rujukan", internalFrame3);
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

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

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
        if(!norujukanlama.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, rujukan "+norujukanlama+" sudah terkirim ke BPJS. Silahkan klik Ganti untuk mengubah atau klik Baru untuk membuat rujukan baru...!!!!");
        }else if(cekData()==true){
            int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data rujukan yang mau dikirim..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                kirim();
            }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,Instruksi,BtnBatal);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        TabRawat.setSelectedIndex(0);
        emptTeks();
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnBatalActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnSimpan,BtnHapus);
        }
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(TabRawat.getSelectedIndex()==0){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus di Data Rujukan..!!");
            TabRawat.setSelectedIndex(1);
            runBackground(() ->tampil());
        }else if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke server BPJS masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()!= -1){
            int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data yang mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                hapus();
            }
        }else{
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau dihapus..!!");
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnBatal,BtnEdit);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(norujukanlama.equals("")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau diganti di Data Rujukan..!!");
            TabRawat.setSelectedIndex(1);
            runBackground(() ->tampil());
        }else if(cekData()==true){
            int reply = JOptionPane.showConfirmDialog(rootPane,"Rujukan "+norujukanlama+" akan diubah di server BPJS. Data yang mau diganti sudah benar..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                kirim();
            }
        }
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnHapus,BtnPrint);
        }
    }//GEN-LAST:event_BtnEditKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            getData();
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                getData();
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                getData();
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            TCari.requestFocus();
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
                                            append("<font size='2' face='Tahoma'>DATA RUJUKAN KELUAR BERBASIS KOMPETENSI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>R.Kunjungan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode PPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pelayanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Spesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Spesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelompok Layanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Service Request</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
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
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataRujukanBerbasisKompetensi.html");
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
                                            append("<font size='2' face='Tahoma'>DATA RUJUKAN KELUAR BERBASIS KOMPETENSI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>R.Kunjungan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode PPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pelayanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Spesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Spesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelompok Layanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Service Request</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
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
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataRujukanBerbasisKompetensi.wps");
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
                                            append("<font size='2' face='Tahoma'>DATA RUJUKAN KELUAR BERBASIS KOMPETENSI<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>R.Kunjungan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode PPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pelayanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tipe Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Spesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Spesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelompok Layanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterangan Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Service Request</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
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
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,15).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbObat.getValueAt(i,19).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataRujukanBerbasisKompetensi.xls");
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
                            "\"No.SEP\";\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Tgl.Rujukan\";\"R.Kunjungan\";\"No.Rujukan\";\"No.Rujukan Nasional\";\"Kode PPK\";\"Nama PPK Rujukan\";\"Jenis Pelayanan\";\"Tipe Rujukan\";\"Kode Diagnosa\";\"Nama Diagnosa\";\"Kode Spesialis\";\"Nama Spesialis\";\"Kelompok Layanan\";\"Catatan\";\"Keterangan Rujukan\";\"ID Service Request\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\";\"").append(tbObat.getValueAt(i,14).toString()).append("\";\"").append(tbObat.getValueAt(i,15).toString()).append("\";\"").append(tbObat.getValueAt(i,16).toString()).append("\";\"").append(tbObat.getValueAt(i,17).toString()).append("\";\"").append(tbObat.getValueAt(i,18).toString()).append("\";\"").append(tbObat.getValueAt(i,19).toString()).append("\"\n");
                        }
                        f = new File("DataRujukanBerbasisKompetensi.csv");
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
                            param.put("logo",cachelogo.getLogo());
                            param.put("tanggal1",Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                            param.put("tanggal2",Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                            param.put("parameter","%"+TCari.getText().trim()+"%");
                        Valid.MyReport("rptBridgingDaftarRujukanKompetensi.jasper","report","::[ Data Rujukan Keluar Berbasis Kompetensi ]::",param);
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
            Valid.pindah(evt,BtnEdit,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        TabRawat.setSelectedIndex(1);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnPrint,BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{
            Valid.pindah(evt,BtnAll,TCari);
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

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
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt,TCari,BtnAll);
        }
    }//GEN-LAST:event_BtnCariKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==1){
            runBackground(() ->tampil());
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void MnSuratRujukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratRujukanActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("norujuk",tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            param.put("logo",cachelogo.getLogoBPJS());
            Valid.MyReport("rptBridgingRujukanBPJS.jasper",param,"::[ Surat Rujukan Keluar Berbasis Kompetensi ]::");
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnSuratRujukanActionPerformed

    private void MnResumeKlinisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnResumeKlinisActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke server BPJS masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()!= -1){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            tampilResume(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnResumeKlinisActionPerformed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
            return;
        }
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                        NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                        IDDokter.setText("");
                        String nikdokter=Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.no_ktp<>'' and pegawai.nik=?",KdDokter.getText());
                        if(!nikdokter.equals("")){
                            IDDokter.setText(cekViaSatuSehat.tampilIDParktisi(nikdokter));
                        }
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

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        Valid.pindah(evt,JenisPelayanan,TanggalRujukan);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void BtnDiagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDiagnosaActionPerformed
        if (penyakit == null || !penyakit.isDisplayable()) {
            penyakit=new BPJSCekReferensiPenyakit(null,false);
            penyakit.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penyakit.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penyakit.getTable().getSelectedRow()!= -1){
                        KdPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),1).toString());
                        NmPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),2).toString());
                        emptDiagnosa();
                    }
                    BtnDiagnosa.requestFocus();
                    penyakit=null;
                }
            });

            penyakit.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penyakit.dispose();
                    }
                }
            });
            penyakit.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penyakit.setLocationRelativeTo(internalFrame1);
        }
        if (penyakit == null) return;
        if (penyakit.isVisible()) {
            penyakit.toFront();
            return;
        }
        penyakit.setVisible(true);
    }//GEN-LAST:event_BtnDiagnosaActionPerformed

    private void BtnDiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDiagnosaKeyPressed
        Valid.pindah(evt,TipeRujukan,BtnKelompok);
    }//GEN-LAST:event_BtnDiagnosaKeyPressed

    private void BtnKelompokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKelompokActionPerformed
        if(KdPenyakit.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa,"Diagnosa Rujukan");
            return;
        }
        if (kelompok == null || !kelompok.isDisplayable()) {
            kelompok=new BPJSCekReferensiKelompokLayananSisrute(null,false);
            kelompok.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            kelompok.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(kelompok.getTable().getSelectedRow()!= -1){
                        KdKelompok.setText(kelompok.getTable().getValueAt(kelompok.getTable().getSelectedRow(),1).toString());
                        NmKelompok.setText(kelompok.getTable().getValueAt(kelompok.getTable().getSelectedRow(),2).toString());
                        emptFaskes();
                    }
                    BtnKelompok.requestFocus();
                    kelompok=null;
                }
            });

            kelompok.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        kelompok.dispose();
                    }
                }
            });
            kelompok.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kelompok.setLocationRelativeTo(internalFrame1);
        }
        if (kelompok == null) return;
        if (kelompok.isVisible()) {
            kelompok.toFront();
            return;
        }
        kelompok.setDiagnosa(KdPenyakit.getText());
        kelompok.setVisible(true);
    }//GEN-LAST:event_BtnKelompokActionPerformed

    private void BtnKelompokKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKelompokKeyPressed
        Valid.pindah(evt,BtnDiagnosa,BtnSpesialis);
    }//GEN-LAST:event_BtnKelompokKeyPressed

    private void BtnSpesialisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSpesialisActionPerformed
        if (spesialis == null || !spesialis.isDisplayable()) {
            spesialis=new BPJSCekReferensiSpesialistikSisrute(null,false);
            spesialis.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            spesialis.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(spesialis.getTable().getSelectedRow()!= -1){
                        KdSpesialis.setText(spesialis.getTable().getValueAt(spesialis.getTable().getSelectedRow(),1).toString());
                        NmSpesialis.setText(spesialis.getTable().getValueAt(spesialis.getTable().getSelectedRow(),2).toString());
                        emptFaskes();
                    }
                    BtnSpesialis.requestFocus();
                    spesialis=null;
                }
            });

            spesialis.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        spesialis.dispose();
                    }
                }
            });
            spesialis.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            spesialis.setLocationRelativeTo(internalFrame1);
        }
        if (spesialis == null) return;
        if (spesialis.isVisible()) {
            spesialis.toFront();
            return;
        }
        spesialis.setVisible(true);
    }//GEN-LAST:event_BtnSpesialisActionPerformed

    private void BtnSpesialisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSpesialisKeyPressed
        Valid.pindah(evt,BtnKelompok,BtnKriteria);
    }//GEN-LAST:event_BtnSpesialisKeyPressed

    private void BtnKriteriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKriteriaActionPerformed
        if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(KdPenyakit.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa,"Diagnosa Rujukan");
        }else{
            runBackground(() ->tampilKriteria());
        }
    }//GEN-LAST:event_BtnKriteriaActionPerformed

    private void BtnKriteriaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKriteriaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKriteriaActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnSpesialis,BtnProsedur);
        }
    }//GEN-LAST:event_BtnKriteriaKeyPressed

    private void tbKriteriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbKriteriaMouseClicked
        if((tbKriteria.getSelectedRow()!= -1)&&(tbKriteria.getSelectedColumn()==0)){
            for(i=0;i<tbKriteria.getRowCount();i++){
                if(i!=tbKriteria.getSelectedRow()){
                    tbKriteria.setValueAt(false,i,0);
                }
            }
        }
    }//GEN-LAST:event_tbKriteriaMouseClicked

    private void BtnProsedurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProsedurActionPerformed
        if(KdKelompok.getText().trim().equals("")){
            Valid.textKosong(BtnKelompok,"Kelompok Layanan");
            return;
        }
        if((tbKriteria.getSelectedRow()== -1)||tbKriteria.getValueAt(tbKriteria.getSelectedRow(),3).toString().equals("boolean")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu kriteria tindakan medis yang mau diisi prosedurnya..!!");
            tbKriteria.requestFocus();
            return;
        }
        if (prosedur == null || !prosedur.isDisplayable()) {
            prosedur=new BPJSCekReferensiProsedurSisrute(null,false);
            prosedur.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            prosedur.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if((prosedur.getTable().getSelectedRow()!= -1)&&(tbKriteria.getSelectedRow()!= -1)){
                        for(i=0;i<tbKriteria.getRowCount();i++){
                            tbKriteria.setValueAt(i==tbKriteria.getSelectedRow(),i,0);
                        }
                        tbKriteria.setValueAt(prosedur.getTable().getValueAt(prosedur.getTable().getSelectedRow(),1).toString(),tbKriteria.getSelectedRow(),4);
                    }
                    BtnProsedur.requestFocus();
                    prosedur=null;
                }
            });

            prosedur.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        prosedur.dispose();
                    }
                }
            });
            prosedur.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            prosedur.setLocationRelativeTo(internalFrame1);
        }
        if (prosedur == null) return;
        if (prosedur.isVisible()) {
            prosedur.toFront();
            return;
        }
        prosedur.setKelompokLayanan(KdKelompok.getText());
        prosedur.setVisible(true);
    }//GEN-LAST:event_BtnProsedurActionPerformed

    private void BtnProsedurKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnProsedurKeyPressed
        Valid.pindah(evt,BtnKriteria,Propinsi);
    }//GEN-LAST:event_BtnProsedurKeyPressed

    private void PropinsiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_PropinsiItemStateChanged
        if(evt.getStateChange()==java.awt.event.ItemEvent.SELECTED){
            tampilKabupaten();
        }
    }//GEN-LAST:event_PropinsiItemStateChanged

    private void PropinsiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PropinsiKeyPressed
        Valid.pindah(evt,BtnProsedur,Kabupaten);
    }//GEN-LAST:event_PropinsiKeyPressed

    private void KabupatenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KabupatenKeyPressed
        Valid.pindah(evt,Propinsi,BtnFaskes);
    }//GEN-LAST:event_KabupatenKeyPressed

    private void BtnFaskesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFaskesActionPerformed
        if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(KdPenyakit.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa,"Diagnosa Rujukan");
        }else if(KdSpesialis.getText().trim().equals("")){
            Valid.textKosong(BtnSpesialis,"Spesialis/Sub Spesialis Tujuan");
        }else if(cekKriteria()==true){
            runBackground(() ->tampilFaskes());
        }
    }//GEN-LAST:event_BtnFaskesActionPerformed

    private void BtnFaskesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnFaskesKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnFaskesActionPerformed(null);
        }else{
            Valid.pindah(evt,Kabupaten,Catatan);
        }
    }//GEN-LAST:event_BtnFaskesKeyPressed

    private void tbFaskesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbFaskesMouseClicked
        if(tabModeFaskes.getRowCount()!=0){
            try {
                getFaskes();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbFaskesMouseClicked

    private void tbFaskesKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbFaskesKeyReleased
        if(tabModeFaskes.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getFaskes();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbFaskesKeyReleased

    private void JenisPelayananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JenisPelayananKeyPressed
        Valid.pindah(evt,TCari,BtnDokter);
    }//GEN-LAST:event_JenisPelayananKeyPressed

    private void TanggalRujukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalRujukanKeyPressed
        Valid.pindah(evt,BtnDokter,TanggalKunjungan);
    }//GEN-LAST:event_TanggalRujukanKeyPressed

    private void TanggalKunjunganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKunjunganKeyPressed
        Valid.pindah(evt,TanggalRujukan,TipeRujukan);
    }//GEN-LAST:event_TanggalKunjunganKeyPressed

    private void TipeRujukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TipeRujukanKeyPressed
        Valid.pindah(evt,TanggalKunjungan,BtnDiagnosa);
    }//GEN-LAST:event_TipeRujukanKeyPressed

    private void CatatanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CatatanKeyPressed
        Valid.pindah(evt,BtnFaskes,Keterangan);
    }//GEN-LAST:event_CatatanKeyPressed

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        Valid.pindah(evt,Catatan,Instruksi);
    }//GEN-LAST:event_KeteranganKeyPressed

    private void InstruksiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_InstruksiKeyPressed
        Valid.pindah(evt,Keterangan,BtnSimpan);
    }//GEN-LAST:event_InstruksiKeyPressed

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
            BPJSRujukanKompetensi dialog = new BPJSRujukanKompetensi(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDiagnosa;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnFaskes;
    private widget.Button BtnHapus;
    private widget.Button BtnKelompok;
    private widget.Button BtnKeluar;
    private widget.Button BtnKriteria;
    private widget.Button BtnPrint;
    private widget.Button BtnProsedur;
    private widget.Button BtnSimpan;
    private widget.Button BtnSpesialis;
    private widget.TextBox Catatan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.TextBox IDDokter;
    private widget.TextBox IDEncounter;
    private widget.TextBox IDPasien;
    private widget.TextBox Instruksi;
    private widget.ComboBox JenisPelayanan;
    private widget.ComboBox Kabupaten;
    private widget.TextBox KdDokter;
    private widget.TextBox KdKelompok;
    private widget.TextBox KdPenyakit;
    private widget.TextBox KdPpkRujukan;
    private widget.TextBox KdPpkSatuSehat;
    private widget.TextBox KdSpesialis;
    private widget.TextBox Keterangan;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnResumeKlinis;
    private widget.MenuItem MnSuratRujukan;
    private widget.TextBox NmDokter;
    private widget.TextBox NmKelompok;
    private widget.TextBox NmPenyakit;
    private widget.TextBox NmPpkRujukan;
    private widget.TextBox NmSpesialis;
    private widget.TextBox NoKartu;
    private widget.TextBox NoSEP;
    private widget.ComboBox Propinsi;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollFaskes;
    private widget.ScrollPane ScrollKriteria;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TabPane TabRawat;
    private widget.Tanggal TanggalKunjungan;
    private widget.Tanggal TanggalRujukan;
    private widget.ComboBox TipeRujukan;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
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
    private widget.Label jLabel1;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel2;
    private widget.Label jLabel3;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private widget.Label jLabel9;
    private widget.PopupMenu jPopupMenu1;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.Table tbFaskes;
    private widget.Table tbKriteria;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                    "select bridging_rujukan_bpjs.no_sep,bridging_sep.no_rawat,bridging_sep.nomr,bridging_sep.nama_pasien,bridging_rujukan_bpjs.tglRujukan,bridging_rujukan_bpjs.tglRencanaKunjungan,"+
                    "bridging_rujukan_bpjs.no_rujukan,bridging_rujukan_kompetensi.no_rujukan_satusehat,bridging_rujukan_bpjs.ppkDirujuk,bridging_rujukan_bpjs.nm_ppkDirujuk,"+
                    "if(bridging_rujukan_bpjs.jnsPelayanan='1','1. Rawat Inap','2. Rawat Jalan') as jnsPelayanan,bridging_rujukan_bpjs.tipeRujukan,bridging_rujukan_bpjs.diagRujukan,"+
                    "bridging_rujukan_bpjs.nama_diagRujukan,bridging_rujukan_bpjs.poliRujukan,bridging_rujukan_bpjs.nama_poliRujukan,bridging_rujukan_kompetensi.nm_kelompok_layanan,"+
                    "bridging_rujukan_bpjs.catatan,bridging_rujukan_kompetensi.keterangan,bridging_rujukan_kompetensi.id_servicerequest "+
                    "from bridging_rujukan_kompetensi inner join bridging_rujukan_bpjs on bridging_rujukan_bpjs.no_rujukan=bridging_rujukan_kompetensi.no_rujukan "+
                    "inner join bridging_sep on bridging_sep.no_sep=bridging_rujukan_bpjs.no_sep where bridging_rujukan_bpjs.tglRujukan between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (bridging_rujukan_bpjs.no_sep like ? or bridging_sep.no_rawat like ? or bridging_sep.nomr like ? or bridging_sep.nama_pasien like ? or "+
                    "bridging_rujukan_bpjs.no_rujukan like ? or bridging_rujukan_kompetensi.no_rujukan_satusehat like ? or bridging_rujukan_bpjs.nm_ppkDirujuk like ? or "+
                    "bridging_rujukan_bpjs.diagRujukan like ? or bridging_rujukan_bpjs.nama_diagRujukan like ? or bridging_rujukan_bpjs.nama_poliRujukan like ?) ")+
                    "order by bridging_rujukan_bpjs.tglRujukan,bridging_rujukan_bpjs.no_rujukan");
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
                    ps.setString(11,"%"+TCari.getText().trim()+"%");
                    ps.setString(12,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_sep"),rs.getString("no_rawat"),rs.getString("nomr"),rs.getString("nama_pasien"),rs.getString("tglRujukan"),rs.getString("tglRencanaKunjungan"),
                        rs.getString("no_rujukan"),rs.getString("no_rujukan_satusehat"),rs.getString("ppkDirujuk"),rs.getString("nm_ppkDirujuk"),rs.getString("jnsPelayanan"),
                        rs.getString("tipeRujukan"),rs.getString("diagRujukan"),rs.getString("nama_diagRujukan"),rs.getString("poliRujukan"),rs.getString("nama_poliRujukan"),
                        rs.getString("nm_kelompok_layanan"),rs.getString("catatan"),rs.getString("keterangan"),rs.getString("id_servicerequest")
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

    private void tampilKriteria() {
        try {
            String diagnosa=KdPenyakit.getText();
            headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIBPJSRUJUKANSISRUTE());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
            headers.add("X-Timestamp",utc);
            headers.add("X-Signature",api.getHmac(utc));
            headers.add("user_key",koneksiDB.USERKEYAPIBPJSRUJUKANSISRUTE());
            URL = link+"/Rujukan/GetKriteriaRujukan";
            requestJson ="{" +
                            "\"kodeFaskesSatuSehat\": \""+koneksiDB.IDSATUSEHAT()+"\"," +
                            "\"kodeDiagnosa\": \""+diagnosa+"\"," +
                            "\"encounter\": {" +
                                "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                            "}" +
                         "}";
            System.out.println("URL : "+URL);
            System.out.println("JSON : "+requestJson);
            requestEntity = new HttpEntity(requestJson,headers);
            root = api.kirim(HttpMethod.POST,URL,requestEntity,utc);
            nameNode = root.path("metaData");
            if(nameNode.path("code").asText().equals("200")){
                response = root.path("response");
                if(response.isTextual()){
                    response = mapper.readTree(api.Decrypt(response.asText(),utc));
                }
                if(!diagnosa.equals(KdPenyakit.getText())){
                    return;
                }
                emptFaskes();
                Valid.tabelKosong(tabModeKriteria);
                idkriteria=response.path("idKriteriaRujukan").asText().replaceAll("null","");
                for(JsonNode list:response.path("kriteriaRujukan")){
                    tabModeKriteria.addRow(new Object[]{
                        false,list.path("linkId").asText(),list.path("text").asText(),list.path("type").asText(),""
                    });
                }
                jejaringwilayah=response.path("JejaringWilayah");
                Propinsi.removeAllItems();
                for(JsonNode wilayah:jejaringwilayah){
                    for(JsonNode list:wilayah.path("item")){
                        if(list.path("linkId").asText().equals("1.1")){
                            for(JsonNode pilihan:list.path("answerOption")){
                                Propinsi.addItem(pilihan.path("valueCoding").path("code").asText()+" - "+pilihan.path("valueCoding").path("display").asText());
                            }
                        }
                    }
                }
                for(int r=0;r<Propinsi.getItemCount();r++){
                    if(Propinsi.getItemAt(r).toString().startsWith(koneksiDB.PROPINSISATUSEHAT()+" - ")){
                        Propinsi.setSelectedIndex(r);
                    }
                }
                tampilKabupaten();
            }else {
                JOptionPane.showMessageDialog(null,nameNode.path("message").asText());
            }
        } catch (Exception ex) {
            System.out.println("Notifikasi : "+ex);
            if(ex.toString().contains("UnknownHostException")){
                JOptionPane.showMessageDialog(null,"Koneksi ke server BPJS terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"Kriteria rujukan gagal diambil dari server BPJS...!");
            }
        }
    }

    private void tampilKabupaten() {
        Kabupaten.removeAllItems();
        Kabupaten.addItem(" ");
        if((jejaringwilayah!=null)&&(!getKode(Propinsi).equals(""))){
            for(JsonNode wilayah:jejaringwilayah){
                for(JsonNode list:wilayah.path("item")){
                    if(list.path("linkId").asText().equals("1.2")){
                        for(JsonNode pilihan:list.path("answerOption")){
                            if(pilihan.path("valueCoding").path("code").asText().startsWith(getKode(Propinsi))){
                                Kabupaten.addItem(pilihan.path("valueCoding").path("code").asText()+" - "+pilihan.path("valueCoding").path("display").asText());
                                if(pilihan.path("valueCoding").path("code").asText().equals(koneksiDB.KABUPATENSATUSEHAT())){
                                    Kabupaten.setSelectedIndex(Kabupaten.getItemCount()-1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void tampilFaskes() {
        try {
            headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIBPJSRUJUKANSISRUTE());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
            headers.add("X-Timestamp",utc);
            headers.add("X-Signature",api.getHmac(utc));
            headers.add("user_key",koneksiDB.USERKEYAPIBPJSRUJUKANSISRUTE());
            URL = link+"/Rujukan/GetFaskesRujukan";
            requestJson ="{" +
                            "\"kodeFaskesSatuSehat\": \""+koneksiDB.IDSATUSEHAT()+"\"," +
                            "\"kodeDiagnosa\": \""+KdPenyakit.getText()+"\"," +
                            (KdKelompok.getText().equals("")?"":"\"IdKelompokLayanan\": "+KdKelompok.getText()+",") +
                            "\"kodeSpesialis\": \""+KdSpesialis.getText()+"\"," +
                            "\"tglRencanaKunjungan\": \""+Valid.SetTgl(TanggalKunjungan.getSelectedItem()+"")+"\"," +
                            "\"kriteriaRujukan\": {" +
                                "\"item\": ["+getKriteria()+"]" +
                            "}," +
                            "\"codeJejaringWilayah\": {" +
                                "\"kodePropinsi\": \""+getKode(Propinsi)+"\"," +
                                "\"namaPropinsi\": \""+Valid.teksJson(getNama(Propinsi))+"\"," +
                                "\"kodeKabupaten\": \""+getKode(Kabupaten)+"\"," +
                                "\"namaKabupaten\": \""+Valid.teksJson(getNama(Kabupaten))+"\"" +
                            "}," +
                            "\"encounter\": {" +
                                "\"reference\": \"Encounter/"+IDEncounter.getText()+"\"" +
                            "}" +
                         "}";
            System.out.println("URL : "+URL);
            System.out.println("JSON : "+requestJson);
            emptFaskes();
            pencarianfaskes=getPencarian();
            requestEntity = new HttpEntity(requestJson,headers);
            root = api.kirim(HttpMethod.POST,URL,requestEntity,utc);
            nameNode = root.path("metaData");
            if(nameNode.path("code").asText().equals("200")){
                response = root.path("response");
                if(response.isTextual()){
                    response = mapper.readTree(api.Decrypt(response.asText(),utc));
                }
                idfaskes=response.path("idFaskesRujukan").asText().replaceAll("null","");
                for(JsonNode list:response.path("list")){
                    tabModeFaskes.addRow(new Object[]{
                        list.path("kdppk").asText().replaceAll("null",""),list.path("nmppk").asText(),list.path("strataSatuSehat").asText().replaceAll("null",""),list.path("kelas").asText().replaceAll("null",""),
                        list.path("nmkc").asText().replaceAll("null",""),list.path("distance").asText().replaceAll("null",""),list.path("jadwal").asText().replaceAll("null",""),
                        list.path("jmlRujuk").asText().replaceAll("null",""),list.path("kapasitas").asText().replaceAll("null",""),list.path("persentase").asText().replaceAll("null",""),
                        list.path("alamatPpk").asText().replaceAll("null",""),list.path("telpPpk").asText().replaceAll("null",""),
                        list.path("kodeFaskesSatuSehat").asText().replaceAll("Organization/","").replaceAll("null",""),(list.path("isRbkp").asBoolean()==true?"Ya":"Tidak")
                    });
                }
                if(tabModeFaskes.getRowCount()==0){
                    JOptionPane.showMessageDialog(null,"Tidak ada PPK Rujukan yang sesuai dengan kriteria..!!");
                }
            }else {
                JOptionPane.showMessageDialog(null,nameNode.path("message").asText());
            }
        } catch (Exception ex) {
            System.out.println("Notifikasi : "+ex);
            if(ex.toString().contains("UnknownHostException")){
                JOptionPane.showMessageDialog(null,"Koneksi ke server BPJS terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"PPK Rujukan gagal diambil dari server BPJS...!");
            }
        }
    }

    private boolean cekData() {
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke server BPJS masih berjalan. Silahkan tunggu sampai selesai..!!");
            return false;
        }
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(NoSEP.getText().trim().equals("")){
            Valid.textKosong(NoSEP,"No.SEP");
        }else if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(IDPasien.getText().trim().equals("")){
            Valid.textKosong(IDPasien,"ID Pasien Satu Sehat");
        }else if(KdDokter.getText().trim().equals("")||NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter Perujuk");
        }else if(IDDokter.getText().trim().equals("")){
            Valid.textKosong(IDDokter,"ID Dokter Satu Sehat");
        }else if(KdPenyakit.getText().trim().equals("")||NmPenyakit.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa,"Diagnosa Rujukan");
        }else if(KdSpesialis.getText().trim().equals("")||NmSpesialis.getText().trim().equals("")){
            Valid.textKosong(BtnSpesialis,"Spesialis/Sub Spesialis Tujuan");
        }else if(cekKriteria()==false){
            BtnKriteria.requestFocus();
        }else if(KdPpkRujukan.getText().trim().equals("")||NmPpkRujukan.getText().trim().equals("")){
            Valid.textKosong(BtnFaskes,"PPK Rujukan");
        }else if(KdPpkSatuSehat.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, PPK Rujukan belum memiliki kode Satu Sehat. Silahkan pilih PPK Rujukan yang lain...!!!!");
            tbFaskes.requestFocus();
        }else if(idkriteria.equals("")||idfaskes.equals("")||(!pencarianfaskes.equals(getPencarian()))){
            JOptionPane.showMessageDialog(null,"Maaf, isian rujukan berubah setelah PPK Rujukan dicari. Silahkan cari kembali PPK Rujukan...!!!!");
            BtnFaskes.requestFocus();
        }else if(Catatan.getText().trim().equals("")){
            Valid.textKosong(Catatan,"Catatan");
        }else if(Keterangan.getText().trim().equals("")){
            Valid.textKosong(Keterangan,"Keterangan Rujukan");
        }else if(Instruksi.getText().trim().equals("")){
            Valid.textKosong(Instruksi,"Instruksi Pasien");
        }else{
            return true;
        }
        return false;
    }

    private boolean cekKriteria() {
        if(tbKriteria.isEditing()){
            tbKriteria.getCellEditor().stopCellEditing();
        }
        if(tbKriteria.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Silahkan ambil dulu kriteria rujukan sesuai diagnosa..!!");
            return false;
        }
        int pilih=0;
        for(i=0;i<tbKriteria.getRowCount();i++){
            String dipilih=tbKriteria.getValueAt(i,0).toString(),pertanyaan=tbKriteria.getValueAt(i,2).toString(),tipe=tbKriteria.getValueAt(i,3).toString(),prosedur=tbKriteria.getValueAt(i,4).toString();
            if(dipilih.equals("true")){
                pilih++;
                if((!tipe.equals("boolean"))&&prosedur.trim().equals("")){
                    JOptionPane.showMessageDialog(null,"Silahkan isi dulu kode prosedur pada kriteria "+pertanyaan+"..!!");
                    return false;
                }
            }
        }
        if(pilih!=1){
            JOptionPane.showMessageDialog(null,"Silahkan pilih salah satu saja kriteria sebagai alasan rujukan..!!");
            return false;
        }
        return true;
    }

    private String getKriteria() {
        StringBuilder kriteria = new StringBuilder();
        for(int r=0;r<tbKriteria.getRowCount();r++){
            String dipilih=tbKriteria.getValueAt(r,0).toString(),linkid=tbKriteria.getValueAt(r,1).toString(),pertanyaan=tbKriteria.getValueAt(r,2).toString(),tipe=tbKriteria.getValueAt(r,3).toString(),prosedur=tbKriteria.getValueAt(r,4).toString();
            String jawaban="\"valueString\": \"\"";
            if(tipe.equals("boolean")){
                jawaban="\"valueBoolean\": "+dipilih;
            }else if(dipilih.equals("true")){
                jawaban="\"valueString\": \""+Valid.teksJson(prosedur.trim())+"\"";
            }
            if(r>0){
                kriteria.append(",");
            }
            kriteria.append("{").
                        append("\"linkId\": \"").append(Valid.teksJson(linkid)).append("\",").
                        append("\"text\": \"").append(Valid.teksJson(pertanyaan)).append("\",").
                        append("\"answer\": [").
                            append("{").
                                append(jawaban).
                            append("}").
                        append("]").
                    append("}");
        }
        String hasil=kriteria.toString();
        kriteria=null;
        return hasil;
    }

    private String getPencarian() {
        return IDEncounter.getText()+"|"+KdPenyakit.getText()+"|"+KdKelompok.getText()+"|"+KdSpesialis.getText()+"|"+TanggalKunjungan.getSelectedItem()+"|"+getKriteria()+"|"+Propinsi.getSelectedItem()+"|"+Kabupaten.getSelectedItem();
    }

    private String getKode(widget.ComboBox pilihan) {
        if((pilihan.getSelectedItem()==null)||(!pilihan.getSelectedItem().toString().contains(" - "))){
            return "";
        }
        return pilihan.getSelectedItem().toString().substring(0,pilihan.getSelectedItem().toString().indexOf(" - "));
    }

    private String getNama(widget.ComboBox pilihan) {
        if((pilihan.getSelectedItem()==null)||(!pilihan.getSelectedItem().toString().contains(" - "))){
            return "";
        }
        return pilihan.getSelectedItem().toString().substring(pilihan.getSelectedItem().toString().indexOf(" - ")+3);
    }

    private void getFaskes() {
        if(tbFaskes.getSelectedRow()!= -1){
            KdPpkRujukan.setText(tbFaskes.getValueAt(tbFaskes.getSelectedRow(),0).toString());
            NmPpkRujukan.setText(tbFaskes.getValueAt(tbFaskes.getSelectedRow(),1).toString());
            KdPpkSatuSehat.setText(tbFaskes.getValueAt(tbFaskes.getSelectedRow(),12).toString());
            alamattujuan=tbFaskes.getValueAt(tbFaskes.getSelectedRow(),10).toString();
            stratatujuan=tbFaskes.getValueAt(tbFaskes.getSelectedRow(),2).toString();
        }
    }

    private void kirim() {
        try {
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIBPJSRUJUKANSISRUTE());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
            headers.add("X-Timestamp",utc);
            headers.add("X-Signature",api.getHmac(utc));
            headers.add("user_key",koneksiDB.USERKEYAPIBPJSRUJUKANSISRUTE());
            URL = link+(norujukanlama.equals("")?"/Rujukan/Insert":"/Rujukan/Update");
            requestJson ="{" +
                            "\"request\": {" +
                                "\"t_rujukan\": {" +
                                    (norujukanlama.equals("")?"":"\"noRujukan\": \""+norujukanlama+"\",") +
                                    "\"noSep\": \""+NoSEP.getText()+"\"," +
                                    "\"tglRujukan\": \""+Valid.SetTgl(TanggalRujukan.getSelectedItem()+"")+"\"," +
                                    "\"tglRencanaKunjungan\": \""+Valid.SetTgl(TanggalKunjungan.getSelectedItem()+"")+"\"," +
                                    "\"ppkDirujuk\": \""+KdPpkRujukan.getText()+"\"," +
                                    "\"jnsPelayanan\": \""+JenisPelayanan.getSelectedItem().toString().substring(0,1)+"\"," +
                                    "\"catatan\": \""+Valid.teksJson(Catatan.getText())+"\"," +
                                    "\"diagRujukan\": \""+KdPenyakit.getText()+"\"," +
                                    "\"tipeRujukan\": \""+TipeRujukan.getSelectedItem().toString().substring(0,1)+"\"," +
                                    "\"poliRujukan\": \""+KdSpesialis.getText()+"\"," +
                                    "\"user\": \""+user+"\"," +
                                    "\"satuSehatRujukan\": {" +
                                        "\"kodeFaskesSatuSehat\": \""+koneksiDB.IDSATUSEHAT()+"\"," +
                                        (norujukanlama.equals("")?"":"\"kodeFaskesPerujukBPJS\": \""+akses.getkodeppkbpjs()+"\",\"kodeFaskesRujukanBPJS\": \""+KdPpkRujukan.getText()+"\",") +
                                        "\"idPasienSatuSehat\": \""+IDPasien.getText()+"\"," +
                                        "\"kdppkSatuSehatTujuanRujukan\": \""+KdPpkSatuSehat.getText()+"\"," +
                                        "\"kdDokterSatuSehat\": \""+IDDokter.getText()+"\"," +
                                        "\"encounter\": {" +
                                            "\"reference\": \""+IDEncounter.getText()+"\"" +
                                        "}," +
                                        "\"patientInstruction\": \""+Valid.teksJson(Instruksi.getText())+"\"," +
                                        "\"kriteriaRujukan\": {" +
                                            "\"item\": ["+getKriteria()+"]" +
                                        "}," +
                                        "\"keteranganRujukan\": \""+Valid.teksJson(Keterangan.getText())+"\"," +
                                        "\"codeJejaringWilayah\": {" +
                                            "\"kodePropinsi\": \""+getKode(Propinsi)+"\"," +
                                            "\"namaPropinsi\": \""+Valid.teksJson(getNama(Propinsi))+"\"," +
                                            "\"kodeKabupaten\": \""+getKode(Kabupaten)+"\"," +
                                            "\"namaKabupaten\": \""+Valid.teksJson(getNama(Kabupaten))+"\"" +
                                        "}," +
                                        "\"idKriteriaRujukan\": \""+idkriteria+"\"," +
                                        "\"idFaskesRujukan\": \""+idfaskes+"\"" +
                                        ((!norujukanlama.equals(""))||KdKelompok.getText().equals("")?"":",\"IdKelompokLayanan\": "+KdKelompok.getText()) +
                                    "}" +
                                "}" +
                            "}" +
                         "}";
            System.out.println("URL : "+URL);
            System.out.println("JSON : "+requestJson);
            requestEntity = new HttpEntity(requestJson,headers);
            root = api.kirim((norujukanlama.equals("")?HttpMethod.POST:HttpMethod.PUT),URL,requestEntity,utc);
            nameNode = root.path("metaData");
            System.out.println("code : "+nameNode.path("code").asText());
            System.out.println("message : "+nameNode.path("message").asText());
            if(nameNode.path("code").asText().equals("200")){
                if(norujukanlama.equals("")){
                    response = root.path("response");
                    if(response.isTextual()){
                        response = mapper.readTree(api.Decrypt(response.asText(),utc));
                    }
                    response = response.path("rujukan");
                    norujukan=response.path("noRujukan").asText().replaceAll("null","");
                    if(simpan()==true){
                        JOptionPane.showMessageDialog(null,"Rujukan berhasil dikirim.\nNo.Rujukan BPJS : "+norujukan+"\nNo.Rujukan Nasional : "+response.path("noRujukanSatuSehat").asText().replaceAll("null","-"));
                        tampilResume(norujukan);
                        emptTeks();
                    }else{
                        JOptionPane.showMessageDialog(null,"Rujukan sudah terkirim ke BPJS dengan No.Rujukan "+norujukan+", tetapi gagal tersimpan di SIMRS.\nSilahkan catat No.Rujukan tersebut dan hubungi administrator, jangan dikirim ulang...!!!!");
                        emptFaskes();
                    }
                }else if(ganti()==true){
                    JOptionPane.showMessageDialog(null,"Rujukan "+norujukanlama+" berhasil diganti.\nSilahkan cetak ulang surat rujukannya, sesuaikan juga isi resume klinisnya bila diagnosa atau kriteria berubah..!!");
                    emptTeks();
                    TabRawat.setSelectedIndex(1);
                    runBackground(() ->tampil());
                }else{
                    JOptionPane.showMessageDialog(null,"Rujukan "+norujukanlama+" sudah berubah di server BPJS, tetapi gagal diganti di SIMRS.\nSilahkan klik Ganti sekali lagi...!!!!");
                }
            }else{
                JOptionPane.showMessageDialog(null,nameNode.path("message").asText());
            }
        }catch (Exception ex) {
            System.out.println("Notifikasi Bridging : "+ex);
            if(ex.toString().contains("UnknownHostException")){
                JOptionPane.showMessageDialog(null,"Koneksi ke server BPJS terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"Respon dari server BPJS tidak bisa dibaca. Silahkan cek dulu di VClaim sebelum mengirim ulang...!");
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }

    private boolean ganti() {
        String nomorlama=Sequel.cariIsi("select bridging_rujukan_kompetensi.no_rujukan_satusehat from bridging_rujukan_kompetensi where bridging_rujukan_kompetensi.no_rujukan=?",norujukanlama),nomorbaru="",idservicerequest="";
        try {
            response = root.path("response");
            if(response.isTextual()){
                response = mapper.readTree(api.Decrypt(response.asText(),utc));
            }
            if(response.path("rujukan").isObject()){
                response = response.path("rujukan");
            }
            nomorbaru=response.path("noRujukanSatuSehat").asText().replaceAll("null","");
            idservicerequest=response.path("serviceRequestId").asText().replaceAll("null","");
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
        if(nomorbaru.equals("")){
            nomorbaru=nomorlama;
        }
        if(idservicerequest.equals("")){
            idservicerequest=Sequel.cariIsi("select bridging_rujukan_kompetensi.id_servicerequest from bridging_rujukan_kompetensi where bridging_rujukan_kompetensi.no_rujukan=?",norujukanlama);
        }
        boolean hasil=Sequel.mengedittf("bridging_rujukan_bpjs","no_rujukan=?","tglRujukan=?,tglRencanaKunjungan=?,ppkDirujuk=?,nm_ppkDirujuk=?,jnsPelayanan=?,catatan=?,diagRujukan=?,nama_diagRujukan=?,tipeRujukan=?,poliRujukan=?,nama_poliRujukan=?,user=?",13,new String[]{
            Valid.SetTgl(TanggalRujukan.getSelectedItem()+""),Valid.SetTgl(TanggalKunjungan.getSelectedItem()+""),KdPpkRujukan.getText(),BridgingLogAPI.teks(NmPpkRujukan.getText(),100),
            JenisPelayanan.getSelectedItem().toString().substring(0,1),BridgingLogAPI.teks(Catatan.getText(),200),KdPenyakit.getText(),NmPenyakit.getText(),TipeRujukan.getSelectedItem().toString(),
            KdSpesialis.getText(),BridgingLogAPI.teks(NmSpesialis.getText(),50),user,norujukanlama
        });
        if(hasil==true){
            Sequel.mengedittf("rujuk","no_rujuk=?","rujuk_ke=?,tgl_rujuk=?,keterangan_diagnosa=?,kd_dokter=?,keterangan=?",6,new String[]{
                BridgingLogAPI.teks(NmPpkRujukan.getText(),150),Valid.SetTgl(TanggalRujukan.getSelectedItem()+""),NmPenyakit.getText(),KdDokter.getText(),BridgingLogAPI.teks(Catatan.getText(),200),norujukanlama
            });
            hasil=Sequel.mengedittf("bridging_rujukan_kompetensi","no_rujukan=?","no_rujukan_satusehat=?,id_servicerequest=?,id_kriteria=?,id_faskes=?,kd_kelompok_layanan=?,nm_kelompok_layanan=?,kd_faskes_perujuk=?,kd_faskes_tujuan=?,id_pasien=?,kd_dokter=?,"+
                "id_dokter=?,id_encounter=?,instruksi_pasien=?,keterangan=?,kd_prop=?,nm_prop=?,kd_kab=?,nm_kab=?,alamat_tujuan=?,strata_tujuan=?",21,new String[]{
                nomorbaru,idservicerequest,idkriteria,idfaskes,KdKelompok.getText(),NmKelompok.getText(),koneksiDB.IDSATUSEHAT(),KdPpkSatuSehat.getText(),IDPasien.getText(),KdDokter.getText(),
                IDDokter.getText(),IDEncounter.getText(),BridgingLogAPI.teks(Instruksi.getText(),500),BridgingLogAPI.teks(Keterangan.getText(),500),getKode(Propinsi),getNama(Propinsi),getKode(Kabupaten),getNama(Kabupaten),
                BridgingLogAPI.teks(alamattujuan,250),BridgingLogAPI.teks(stratatujuan,20),norujukanlama
            });
        }
        if(hasil==true){
            Sequel.meghapus("bridging_rujukan_kompetensi_kriteria","no_rujukan",norujukanlama);
            hasil=simpanKriteria(norujukanlama);
            Sequel.mengedittf("rujukan_resume_klinis","no_rawat=? and jenis='Rujukan' and no_rujukan=?","no_rujukan=?,alamat_tujuan=?,tanggal=?,kd_faskes_tujuan=?,nm_faskes_tujuan=?",7,new String[]{
                nomorbaru,BridgingLogAPI.teks(alamattujuan,250),Valid.SetTgl(TanggalRujukan.getSelectedItem()+""),KdPpkRujukan.getText(),BridgingLogAPI.teks(NmPpkRujukan.getText(),200),TNoRw.getText(),nomorlama
            });
        }
        return hasil;
    }

    private boolean simpanKriteria(String nomor) {
        boolean hasil=true;
        for(i=0;i<tbKriteria.getRowCount();i++){
            String dipilih=tbKriteria.getValueAt(i,0).toString(),linkid=tbKriteria.getValueAt(i,1).toString(),pertanyaan=tbKriteria.getValueAt(i,2).toString(),tipe=tbKriteria.getValueAt(i,3).toString(),prosedur=tbKriteria.getValueAt(i,4).toString();
            if(dipilih.equals("false")){
                prosedur="";
            }
            if(Sequel.menyimpantf2("bridging_rujukan_kompetensi_kriteria","?,?,?,?,?,?","Kriteria Rujukan",6,new String[]{
                    nomor,linkid,BridgingLogAPI.teks(pertanyaan,200),tipe,
                    dipilih,prosedur.trim()
                })==false){
                hasil=false;
            }
        }
        return hasil;
    }

    private boolean simpan() {
        boolean hasil=false;
        if(!norujukan.equals("")){
            hasil=Sequel.menyimpantf2("bridging_rujukan_bpjs","?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rujukan",14,new String[]{
                NoSEP.getText(),Valid.SetTgl(TanggalRujukan.getSelectedItem()+""),Valid.SetTgl(TanggalKunjungan.getSelectedItem()+""),KdPpkRujukan.getText(),
                BridgingLogAPI.teks(NmPpkRujukan.getText(),100),JenisPelayanan.getSelectedItem().toString().substring(0,1),
                BridgingLogAPI.teks(Catatan.getText(),200),KdPenyakit.getText(),NmPenyakit.getText(),TipeRujukan.getSelectedItem().toString(),
                KdSpesialis.getText(),BridgingLogAPI.teks(NmSpesialis.getText(),50),norujukan,user
            });
        }
        if(hasil==true){
            Sequel.menyimpan2("rujuk","?,?,?,?,?,?,?,?,?,?",10,new String[]{
                norujukan,TNoRw.getText(),BridgingLogAPI.teks(NmPpkRujukan.getText(),150),Valid.SetTgl(TanggalRujukan.getSelectedItem()+""),NmPenyakit.getText(),KdDokter.getText(),"-","-",BridgingLogAPI.teks(Catatan.getText(),200),
                Sequel.cariIsi("select current_time()")
            });
            hasil=Sequel.menyimpantf2("bridging_rujukan_kompetensi","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Rujukan Kompetensi",21,new String[]{
                norujukan,response.path("noRujukanSatuSehat").asText().replaceAll("null",""),response.path("serviceRequestId").asText().replaceAll("null",""),idkriteria,idfaskes,
                KdKelompok.getText(),NmKelompok.getText(),koneksiDB.IDSATUSEHAT(),KdPpkSatuSehat.getText(),IDPasien.getText(),KdDokter.getText(),IDDokter.getText(),IDEncounter.getText(),
                BridgingLogAPI.teks(Instruksi.getText(),500),BridgingLogAPI.teks(Keterangan.getText(),500),getKode(Propinsi),getNama(Propinsi),getKode(Kabupaten),getNama(Kabupaten),BridgingLogAPI.teks(alamattujuan,250),BridgingLogAPI.teks(stratatujuan,20)
            });
        }
        if(hasil==true){
            hasil=simpanKriteria(norujukan);
        }
        return hasil;
    }

    private void hapus() {
        try {
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            norujukan=tbObat.getValueAt(tbObat.getSelectedRow(),6).toString();
            StringBuilder kriteria = new StringBuilder();
            ps=koneksi.prepareStatement(
                    "select bridging_rujukan_kompetensi_kriteria.link_id,bridging_rujukan_kompetensi_kriteria.kriteria,bridging_rujukan_kompetensi_kriteria.tipe,"+
                    "bridging_rujukan_kompetensi_kriteria.dipilih,bridging_rujukan_kompetensi_kriteria.kode_prosedur from bridging_rujukan_kompetensi_kriteria "+
                    "where bridging_rujukan_kompetensi_kriteria.no_rujukan=?");
            try {
                ps.setString(1,norujukan);
                rs=ps.executeQuery();
                while(rs.next()){
                    kriteria.append(kriteria.length()==0?"":",").append("{").
                                append("\"linkId\": \"").append(Valid.teksJson(rs.getString("link_id"))).append("\",").
                                append("\"text\": \"").append(Valid.teksJson(rs.getString("kriteria"))).append("\",").
                                append("\"answer\": [").
                                    append("{").
                                        append(rs.getString("tipe").equals("boolean")?
                                            "\"valueBoolean\": "+rs.getString("dipilih"):
                                            "\"valueString\": \""+Valid.teksJson(rs.getString("kode_prosedur"))+"\"").
                                    append("}").
                                append("]").
                            append("}");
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

            requestJson="";
            ps=koneksi.prepareStatement(
                    "select bridging_rujukan_kompetensi.kd_faskes_perujuk,bridging_rujukan_kompetensi.kd_faskes_tujuan,bridging_rujukan_kompetensi.id_pasien,bridging_rujukan_kompetensi.id_dokter,"+
                    "bridging_rujukan_kompetensi.id_encounter,bridging_rujukan_kompetensi.instruksi_pasien,bridging_rujukan_kompetensi.keterangan,bridging_rujukan_kompetensi.kd_prop,"+
                    "bridging_rujukan_kompetensi.nm_prop,bridging_rujukan_kompetensi.kd_kab,bridging_rujukan_kompetensi.nm_kab from bridging_rujukan_kompetensi "+
                    "where bridging_rujukan_kompetensi.no_rujukan=?");
            try {
                ps.setString(1,norujukan);
                rs=ps.executeQuery();
                if(rs.next()){
                    requestJson ="{" +
                                    "\"request\": {" +
                                        "\"t_rujukan\": {" +
                                            "\"noRujukan\": \""+norujukan+"\"," +
                                            "\"user\": \""+user+"\"," +
                                            "\"satuSehatRujukan\": {" +
                                                "\"kodeFaskesSatuSehat\": \""+rs.getString("kd_faskes_perujuk")+"\"," +
                                                "\"idPasienSatuSehat\": \""+rs.getString("id_pasien")+"\"," +
                                                "\"kdppkSatuSehatTujuanRujukan\": \""+rs.getString("kd_faskes_tujuan")+"\"," +
                                                "\"kdDokterSatuSehat\": \""+rs.getString("id_dokter")+"\"," +
                                                "\"encounter\": {" +
                                                    "\"reference\": \""+rs.getString("id_encounter")+"\"" +
                                                "}," +
                                                "\"patientInstruction\": \""+Valid.teksJson(rs.getString("instruksi_pasien"))+"\"," +
                                                "\"kriteriaRujukan\": {" +
                                                    "\"item\": ["+kriteria.toString()+"]" +
                                                "}," +
                                                "\"keteranganRujukan\": \""+Valid.teksJson(rs.getString("keterangan"))+"\"," +
                                                "\"codeJejaringWilayah\": {" +
                                                    "\"kodePropinsi\": \""+rs.getString("kd_prop")+"\"," +
                                                    "\"namaPropinsi\": \""+Valid.teksJson(rs.getString("nm_prop"))+"\"," +
                                                    "\"kodeKabupaten\": \""+rs.getString("kd_kab")+"\"," +
                                                    "\"namaKabupaten\": \""+Valid.teksJson(rs.getString("nm_kab"))+"\"" +
                                                "}" +
                                            "}" +
                                        "}" +
                                    "}" +
                                 "}";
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
            kriteria=null;

            if(!requestJson.equals("")){
                headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add("X-Cons-ID",koneksiDB.CONSIDAPIBPJSRUJUKANSISRUTE());
                utc=String.valueOf(api.GetUTCdatetimeAsString());
                headers.add("X-Timestamp",utc);
                headers.add("X-Signature",api.getHmac(utc));
                headers.add("user_key",koneksiDB.USERKEYAPIBPJSRUJUKANSISRUTE());
                URL = link+"/Rujukan/Delete";
                System.out.println("URL : "+URL);
                System.out.println("JSON : "+requestJson);
                requestEntity = new HttpEntity(requestJson,headers);
                root = api.kirim(HttpMethod.DELETE,URL,requestEntity,utc);
                nameNode = root.path("metaData");
                System.out.println("code : "+nameNode.path("code").asText());
                System.out.println("message : "+nameNode.path("message").asText());
                if(nameNode.path("code").asText().equals("200")){
                    Sequel.meghapus("bridging_rujukan_bpjs","no_rujukan",norujukan);
                    Sequel.meghapus("rujuk","no_rujuk",norujukan);
                    tabMode.removeRow(tbObat.getSelectedRow());
                    LCount.setText(""+tabMode.getRowCount());
                    emptTeks();
                }else{
                    JOptionPane.showMessageDialog(null,nameNode.path("message").asText());
                }
            }
        }catch (Exception ex) {
            System.out.println("Notifikasi Bridging : "+ex);
            if(ex.toString().contains("UnknownHostException")){
                JOptionPane.showMessageDialog(null,"Koneksi ke server BPJS terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"Rujukan gagal dihapus di server BPJS...!");
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }

    private void tampilResume(String norujuk) {
        String alasan="";
        try {
            ps=koneksi.prepareStatement(
                    "select concat(bridging_rujukan_kompetensi_kriteria.kriteria,if(bridging_rujukan_kompetensi_kriteria.kode_prosedur='','',concat(' : ',bridging_rujukan_kompetensi_kriteria.kode_prosedur,' ',ifnull(icd9.deskripsi_panjang,'')))) as kriteria from bridging_rujukan_kompetensi_kriteria "+
                    "left join icd9 on icd9.kode=bridging_rujukan_kompetensi_kriteria.kode_prosedur where bridging_rujukan_kompetensi_kriteria.no_rujukan=? and bridging_rujukan_kompetensi_kriteria.dipilih='true'");
            try {
                ps.setString(1,norujuk);
                rs=ps.executeQuery();
                while(rs.next()){
                    alasan=alasan+rs.getString("kriteria").trim()+"\n";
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
                    "select bridging_rujukan_bpjs.no_sep,bridging_sep.no_rawat,date_format(bridging_rujukan_bpjs.tglRujukan,'%d-%m-%Y') as tanggal,bridging_rujukan_bpjs.ppkDirujuk as kodetujuan,"+
                    "bridging_rujukan_bpjs.nm_ppkDirujuk as namatujuan,if(bridging_rujukan_bpjs.jnsPelayanan='1','Ranap','Ralan') as status,bridging_rujukan_bpjs.diagRujukan as kodediagnosa,"+
                    "bridging_rujukan_bpjs.nama_diagRujukan as namadiagnosa,bridging_rujukan_kompetensi.no_rujukan_satusehat,bridging_rujukan_kompetensi.alamat_tujuan,bridging_rujukan_kompetensi.kd_dokter "+
                    "from bridging_rujukan_kompetensi inner join bridging_rujukan_bpjs on bridging_rujukan_bpjs.no_rujukan=bridging_rujukan_kompetensi.no_rujukan "+
                    "inner join bridging_sep on bridging_sep.no_sep=bridging_rujukan_bpjs.no_sep where bridging_rujukan_kompetensi.no_rujukan=?");
            try {
                ps.setString(1,norujuk);
                rs=ps.executeQuery();
                if(rs.next()){
                    BridgingResumeKlinisRujukan resume=new BridgingResumeKlinisRujukan(null,false);
                    resume.isCek();
                    resume.setNoRm("Rujukan",rs.getString("no_rawat"),rs.getString("status"),rs.getString("no_rujukan_satusehat"),rs.getString("no_sep"),rs.getString("tanggal"),akses.getkodeppkbpjs(),
                        rs.getString("kodetujuan"),rs.getString("namatujuan"),rs.getString("alamat_tujuan"),rs.getString("kd_dokter"),
                        (rs.getString("namadiagnosa").startsWith(rs.getString("kodediagnosa"))?"":rs.getString("kodediagnosa")+" - ")+rs.getString("namadiagnosa"),alasan);
                    resume.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                    resume.setLocationRelativeTo(internalFrame1);
                    resume.setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, data rujukan tidak ditemukan...!!!!");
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
    }

    private void getData() {
        if((tbObat.getSelectedRow()== -1)||(ceksukses==true)){
            return;
        }
        emptDiagnosa();
        jejaringwilayah=null;
        Propinsi.removeAllItems();
        Kabupaten.removeAllItems();
        norujukanlama="";
        try {
            ps=koneksi.prepareStatement(
                    "select bridging_rujukan_bpjs.no_rujukan,bridging_rujukan_bpjs.no_sep,bridging_sep.no_rawat,bridging_sep.nomr,bridging_sep.nama_pasien,bridging_sep.no_kartu,bridging_rujukan_bpjs.tglRujukan,"+
                    "bridging_rujukan_bpjs.tglRencanaKunjungan,bridging_rujukan_bpjs.ppkDirujuk,bridging_rujukan_bpjs.nm_ppkDirujuk,bridging_rujukan_bpjs.jnsPelayanan,bridging_rujukan_bpjs.catatan,"+
                    "bridging_rujukan_bpjs.diagRujukan,bridging_rujukan_bpjs.nama_diagRujukan,bridging_rujukan_bpjs.tipeRujukan,bridging_rujukan_bpjs.poliRujukan,bridging_rujukan_bpjs.nama_poliRujukan,"+
                    "bridging_rujukan_kompetensi.id_kriteria,bridging_rujukan_kompetensi.id_faskes,bridging_rujukan_kompetensi.kd_kelompok_layanan,bridging_rujukan_kompetensi.nm_kelompok_layanan,"+
                    "bridging_rujukan_kompetensi.kd_faskes_tujuan,bridging_rujukan_kompetensi.id_pasien,bridging_rujukan_kompetensi.kd_dokter,dokter.nm_dokter,bridging_rujukan_kompetensi.id_dokter,"+
                    "bridging_rujukan_kompetensi.id_encounter,bridging_rujukan_kompetensi.instruksi_pasien,bridging_rujukan_kompetensi.keterangan,bridging_rujukan_kompetensi.kd_prop,bridging_rujukan_kompetensi.nm_prop,"+
                    "bridging_rujukan_kompetensi.kd_kab,bridging_rujukan_kompetensi.nm_kab,bridging_rujukan_kompetensi.alamat_tujuan,bridging_rujukan_kompetensi.strata_tujuan from bridging_rujukan_kompetensi "+
                    "inner join bridging_rujukan_bpjs on bridging_rujukan_bpjs.no_rujukan=bridging_rujukan_kompetensi.no_rujukan inner join bridging_sep on bridging_sep.no_sep=bridging_rujukan_bpjs.no_sep "+
                    "inner join dokter on dokter.kd_dokter=bridging_rujukan_kompetensi.kd_dokter where bridging_rujukan_kompetensi.no_rujukan=?");
            try {
                ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
                rs=ps.executeQuery();
                if(rs.next()){
                    norujukanlama=rs.getString("no_rujukan");
                    NoSEP.setText(rs.getString("no_sep"));
                    TNoRw.setText(rs.getString("no_rawat"));
                    TNoRM.setText(rs.getString("nomr"));
                    TPasien.setText(rs.getString("nama_pasien"));
                    NoKartu.setText(rs.getString("no_kartu"));
                    Valid.SetTgl(TanggalRujukan,rs.getString("tglRujukan"));
                    Valid.SetTgl(TanggalKunjungan,rs.getString("tglRencanaKunjungan"));
                    JenisPelayanan.setSelectedIndex(rs.getString("jnsPelayanan").equals("1")?0:1);
                    TipeRujukan.setSelectedItem(rs.getString("tipeRujukan"));
                    KdPenyakit.setText(rs.getString("diagRujukan"));
                    NmPenyakit.setText(rs.getString("nama_diagRujukan"));
                    KdKelompok.setText(rs.getString("kd_kelompok_layanan"));
                    NmKelompok.setText(rs.getString("nm_kelompok_layanan"));
                    KdSpesialis.setText(rs.getString("poliRujukan"));
                    NmSpesialis.setText(rs.getString("nama_poliRujukan"));
                    KdDokter.setText(rs.getString("kd_dokter"));
                    NmDokter.setText(rs.getString("nm_dokter"));
                    IDDokter.setText(rs.getString("id_dokter"));
                    IDPasien.setText(rs.getString("id_pasien"));
                    IDEncounter.setText(rs.getString("id_encounter"));
                    Catatan.setText(rs.getString("catatan"));
                    Keterangan.setText(rs.getString("keterangan"));
                    Instruksi.setText(rs.getString("instruksi_pasien"));
                    idkriteria=rs.getString("id_kriteria");
                    idfaskes=rs.getString("id_faskes");
                    Propinsi.addItem(rs.getString("kd_prop")+" - "+rs.getString("nm_prop"));
                    Kabupaten.removeAllItems();
                    Kabupaten.addItem(rs.getString("kd_kab")+" - "+rs.getString("nm_kab"));
                    KdPpkRujukan.setText(rs.getString("ppkDirujuk"));
                    NmPpkRujukan.setText(rs.getString("nm_ppkDirujuk"));
                    KdPpkSatuSehat.setText(rs.getString("kd_faskes_tujuan"));
                    alamattujuan=rs.getString("alamat_tujuan");
                    stratatujuan=rs.getString("strata_tujuan");
                    tabModeFaskes.addRow(new Object[]{
                        rs.getString("ppkDirujuk"),rs.getString("nm_ppkDirujuk"),stratatujuan,"","","","","","","",alamattujuan,"",rs.getString("kd_faskes_tujuan"),""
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
                    "select bridging_rujukan_kompetensi_kriteria.link_id,bridging_rujukan_kompetensi_kriteria.kriteria,bridging_rujukan_kompetensi_kriteria.tipe,"+
                    "bridging_rujukan_kompetensi_kriteria.dipilih,bridging_rujukan_kompetensi_kriteria.kode_prosedur from bridging_rujukan_kompetensi_kriteria "+
                    "where bridging_rujukan_kompetensi_kriteria.no_rujukan=?");
            try {
                ps.setString(1,norujukanlama);
                rs=ps.executeQuery();
                while(rs.next()){
                    tabModeKriteria.addRow(new Object[]{
                        rs.getString("dipilih").equals("true"),rs.getString("link_id"),rs.getString("kriteria"),rs.getString("tipe"),rs.getString("kode_prosedur")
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
            System.out.println("Notifikasi : "+e);
        }
        pencarianfaskes=getPencarian();
    }

    private void emptDiagnosa() {
        KdKelompok.setText("");
        NmKelompok.setText("");
        idkriteria="";
        Valid.tabelKosong(tabModeKriteria);
        emptFaskes();
    }

    private void emptFaskes() {
        idfaskes="";
        pencarianfaskes="";
        KdPpkRujukan.setText("");
        NmPpkRujukan.setText("");
        KdPpkSatuSehat.setText("");
        Valid.tabelKosong(tabModeFaskes);
        alamattujuan="";
        stratatujuan="";
    }

    public void emptTeks() {
        norujukanlama="";
        TanggalRujukan.setDate(new Date());
        TanggalKunjungan.setDate(new Date());
        TipeRujukan.setSelectedIndex(0);
        KdSpesialis.setText("");
        NmSpesialis.setText("");
        Catatan.setText("");
        Keterangan.setText("");
        Instruksi.setText("");
        emptDiagnosa();
        BtnDiagnosa.requestFocus();
    }

    public void setNoRm(String norwt,String jenispelayanan) {
        String nosep=Sequel.cariIsi("select bridging_sep.no_sep from bridging_sep where bridging_sep.jnspelayanan='"+jenispelayanan+"' and bridging_sep.no_rawat=? order by bridging_sep.tglsep desc limit 1",norwt);
        if(nosep.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, pasien belum memiliki SEP. Rujukan berbasis kompetensi melalui BPJS hanya untuk pasien yang sudah memiliki SEP...!!!!");
        }else{
            setNoSEP(nosep);
        }
    }

    public void setNoSEP(String nosep) {
        TabRawat.setSelectedIndex(0);
        emptTeks();
        NoSEP.setText("");
        TNoRw.setText("");
        TNoRM.setText("");
        TPasien.setText("");
        NoKartu.setText("");
        KdPenyakit.setText("");
        NmPenyakit.setText("");
        KdDokter.setText("");
        NmDokter.setText("");
        IDEncounter.setText("");
        IDPasien.setText("");
        IDDokter.setText("");
        try {
            ps=koneksi.prepareStatement(
                    "select bridging_sep.no_sep,bridging_sep.no_rawat,bridging_sep.nomr,bridging_sep.nama_pasien,bridging_sep.no_kartu,bridging_sep.jnspelayanan,bridging_sep.diagawal,"+
                    "bridging_sep.nmdiagnosaawal,reg_periksa.kd_dokter,dokter.nm_dokter,ifnull(satu_sehat_encounter.id_encounter,'') as id_encounter from bridging_sep "+
                    "inner join reg_periksa on reg_periksa.no_rawat=bridging_sep.no_rawat inner join dokter on dokter.kd_dokter=reg_periksa.kd_dokter "+
                    "left join satu_sehat_encounter on satu_sehat_encounter.no_rawat=bridging_sep.no_rawat where bridging_sep.no_sep=?");
            try {
                ps.setString(1,nosep);
                rs=ps.executeQuery();
                if(rs.next()){
                    NoSEP.setText(rs.getString("no_sep"));
                    TNoRw.setText(rs.getString("no_rawat"));
                    TNoRM.setText(rs.getString("nomr"));
                    TPasien.setText(rs.getString("nama_pasien"));
                    NoKartu.setText(rs.getString("no_kartu"));
                    JenisPelayanan.setSelectedIndex(rs.getString("jnspelayanan").equals("1")?0:1);
                    KdPenyakit.setText(rs.getString("diagawal"));
                    NmPenyakit.setText(rs.getString("nmdiagnosaawal"));
                    KdDokter.setText(rs.getString("kd_dokter"));
                    NmDokter.setText(rs.getString("nm_dokter"));
                    IDEncounter.setText(rs.getString("id_encounter"));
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

            if(JenisPelayanan.getSelectedIndex()==0){
                ps=koneksi.prepareStatement(
                        "select dpjp_ranap.kd_dokter,dokter.nm_dokter from dpjp_ranap inner join dokter on dokter.kd_dokter=dpjp_ranap.kd_dokter where dpjp_ranap.no_rawat=? limit 1");
                try {
                    ps.setString(1,TNoRw.getText());
                    rs=ps.executeQuery();
                    if(rs.next()){
                        KdDokter.setText(rs.getString("kd_dokter"));
                        NmDokter.setText(rs.getString("nm_dokter"));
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

            ps=koneksi.prepareStatement(
                    "select diagnosa_pasien.kd_penyakit,penyakit.nm_penyakit from diagnosa_pasien inner join penyakit on penyakit.kd_penyakit=diagnosa_pasien.kd_penyakit "+
                    "where diagnosa_pasien.no_rawat=? and diagnosa_pasien.status=? and diagnosa_pasien.prioritas='1'");
            try {
                ps.setString(1,TNoRw.getText());
                ps.setString(2,(JenisPelayanan.getSelectedIndex()==0?"Ranap":"Ralan"));
                rs=ps.executeQuery();
                if(rs.next()){
                    KdPenyakit.setText(rs.getString("kd_penyakit"));
                    NmPenyakit.setText(rs.getString("nm_penyakit"));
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

            String nikpasien=Sequel.cariIsi("select pasien.no_ktp from pasien where pasien.no_ktp<>'' and pasien.no_rkm_medis=?",TNoRM.getText());
            String nikdokter=Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.no_ktp<>'' and pegawai.nik=?",KdDokter.getText());
            runBackground(() ->{
                if(!nikpasien.equals("")){
                    IDPasien.setText(cekViaSatuSehat.tampilIDPasien(nikpasien));
                }
                if(!nikdokter.equals("")){
                    IDDokter.setText(cekViaSatuSehat.tampilIDParktisi(nikdokter));
                }
            });
            TCari.setText(TNoRw.getText());
            if(IDEncounter.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, Encounter Satu Sehat pasien ini belum terkirim. Silahkan kirim dulu melalui menu Kirim Encounter Satu Sehat...!!!!");
            }
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnHapus.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnEdit.setEnabled(akses.getsisrute_rujukan_keluar());
        BtnPrint.setEnabled(akses.getsisrute_rujukan_keluar());
    }

    public void tutupInput(){
        TabRawat.setSelectedIndex(1);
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
