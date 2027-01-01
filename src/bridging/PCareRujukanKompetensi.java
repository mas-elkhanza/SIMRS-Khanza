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
import org.apache.commons.codec.binary.Base64;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

/**
 *
 * @author perpustakaan
 */
public final class PCareRujukanKompetensi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeKriteria,tabModeFaskes;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private ApiBPJSSisrute api=new ApiBPJSSisrute(koneksiDB.SECRETKEYAPIPCARE(),koneksiDB.CONSIDAPIPCARE());
    private SatuSehatCekNIK cekViaSatuSehat=new SatuSehatCekNIK();
    private String URL="",requestJson="",link="",utc="",idkriteria="",idfaskes="",pencarianfaskes="",alamattujuan="",stratatujuan="",nokunjungan="",nokunjunganlama="",rujukanlama="",otorisasi="",statusdiagnosa1="",statusdiagnosa2="",statusdiagnosa3="";
    private HttpHeaders headers;
    private HttpEntity requestEntity;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode nameNode;
    private JsonNode response;
    private JsonNode jejaringwilayah;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private PCareCekReferensiKesadaran kesadaran;
    private PCareCekReferensiPrognosa prognosa;
    private PCareCekReferensiAlergi alergimakanan,alergiudara,alergiobat;
    private PCareCekReferensiDokter dokter;
    private PCareCekReferensiPenyakit penyakit1,penyakit2,penyakit3;
    private PCareCekReferensiTACC tacc;
    private PCareCekReferensiSubspesialis subspesialis;
    private PCareCekReferensiSarana sarana;
    private PCareCekReferensiKelompokLayananSisrute kelompok;
    private PCareCekReferensiProsedurSisrute prosedur;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public PCareRujukanKompetensi(java.awt.Frame parent, boolean modal) {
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
            "No.Rawat","No.Kunjungan","No.Rujukan Nasional","No.RM","Nama Pasien","No.Kartu",
            "Tgl.Rujukan","Est.Rujuk","Kode PPK","Nama PPK Rujukan","Kode Diagnosa","Nama Diagnosa",
            "Kode Subspesialis","Nama Subspesialis","Kelompok Layanan","Tenaga Medis","Keterangan Rujukan","ID Service Request"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 18; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(125);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(160);
            }else if(i==5){
                column.setPreferredWidth(90);
            }else if(i==6){
                column.setPreferredWidth(65);
            }else if(i==7){
                column.setPreferredWidth(65);
            }else if(i==8){
                column.setPreferredWidth(65);
            }else if(i==9){
                column.setPreferredWidth(180);
            }else if(i==10){
                column.setPreferredWidth(81);
            }else if(i==11){
                column.setPreferredWidth(180);
            }else if(i==12){
                column.setPreferredWidth(95);
            }else if(i==13){
                column.setPreferredWidth(140);
            }else if(i==14){
                column.setPreferredWidth(160);
            }else if(i==15){
                column.setPreferredWidth(160);
            }else if(i==16){
                column.setPreferredWidth(180);
            }else if(i==17){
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
        Keluhan.setDocument(new batasInput((int)400).getKata(Keluhan));
        Sistole.setDocument(new batasInput((byte)3).getOnlyAngka(Sistole));
        Diastole.setDocument(new batasInput((byte)3).getOnlyAngka(Diastole));
        TinggiBadan.setDocument(new batasInput((byte)5).getOnlyAngka(TinggiBadan));
        LingkarPerut.setDocument(new batasInput((byte)5).getOnlyAngka(LingkarPerut));
        BeratBadan.setDocument(new batasInput((byte)5).getOnlyAngka(BeratBadan));
        Respiratory.setDocument(new batasInput((byte)3).getOnlyAngka(Respiratory));
        Heartrate.setDocument(new batasInput((byte)3).getOnlyAngka(Heartrate));
        TSuhu.setDocument(new batasInput((byte)5).getFilter(TSuhu));
        TerapiObat.setDocument(new batasInput((int)2000).getKata(TerapiObat));
        TerapiNonObat.setDocument(new batasInput((int)2000).getKata(TerapiNonObat));
        BMHP.setDocument(new batasInput((int)2000).getKata(BMHP));
        AlasanTACC.setDocument(new batasInput((int)400).getKata(AlasanTACC));
        Keterangan.setDocument(new batasInput((int)500).getKata(Keterangan));
        Instruksi.setDocument(new batasInput((int)500).getKata(Instruksi));

        try {
            otorisasi=koneksiDB.USERPCARE()+":"+koneksiDB.PASSPCARE()+":095";
            link=koneksiDB.URLAPIPCARERUJUKANSISRUTE();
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
        NoKartu = new widget.TextBox();
        jLabel3 = new widget.Label();
        TglDaftar = new widget.TextBox();
        jLabel4 = new widget.Label();
        KdPoliTujuan = new widget.TextBox();
        NmPoliTujuan = new widget.TextBox();
        jLabel5 = new widget.Label();
        Keluhan = new widget.TextBox();
        jLabel6 = new widget.Label();
        Sistole = new widget.TextBox();
        jLabel7 = new widget.Label();
        Diastole = new widget.TextBox();
        jLabel8 = new widget.Label();
        BeratBadan = new widget.TextBox();
        jLabel9 = new widget.Label();
        TinggiBadan = new widget.TextBox();
        jLabel10 = new widget.Label();
        LingkarPerut = new widget.TextBox();
        jLabel11 = new widget.Label();
        Respiratory = new widget.TextBox();
        jLabel12 = new widget.Label();
        Heartrate = new widget.TextBox();
        jLabel13 = new widget.Label();
        TSuhu = new widget.TextBox();
        jLabel14 = new widget.Label();
        KdSadar = new widget.TextBox();
        NmSadar = new widget.TextBox();
        BtnKesadaran = new widget.Button();
        jLabel15 = new widget.Label();
        KdPrognosa = new widget.TextBox();
        NmPrognosa = new widget.TextBox();
        BtnPrognosa = new widget.Button();
        jLabel16 = new widget.Label();
        KdAlergiMakanan = new widget.TextBox();
        NmAlergiMakanan = new widget.TextBox();
        BtnAlergiMakanan = new widget.Button();
        jLabel17 = new widget.Label();
        KdAlergiUdara = new widget.TextBox();
        NmAlergiUdara = new widget.TextBox();
        BtnAlergiUdara = new widget.Button();
        jLabel18 = new widget.Label();
        KdAlergiObat = new widget.TextBox();
        NmAlergiObat = new widget.TextBox();
        BtnAlergiObat = new widget.Button();
        jLabel19 = new widget.Label();
        TanggalPulang = new widget.Tanggal();
        jLabel20 = new widget.Label();
        KdTenagaMedis = new widget.TextBox();
        NmTenagaMedis = new widget.TextBox();
        BtnTenagaMedis = new widget.Button();
        jLabel21 = new widget.Label();
        IDDokter = new widget.TextBox();
        jLabel22 = new widget.Label();
        IDEncounter = new widget.TextBox();
        jLabel23 = new widget.Label();
        IDPasien = new widget.TextBox();
        jLabel24 = new widget.Label();
        KdDiagnosa1 = new widget.TextBox();
        NmDiagnosa1 = new widget.TextBox();
        BtnDiagnosa1 = new widget.Button();
        jLabel25 = new widget.Label();
        KdDiagnosa2 = new widget.TextBox();
        NmDiagnosa2 = new widget.TextBox();
        BtnDiagnosa2 = new widget.Button();
        jLabel26 = new widget.Label();
        KdDiagnosa3 = new widget.TextBox();
        NmDiagnosa3 = new widget.TextBox();
        BtnDiagnosa3 = new widget.Button();
        jLabel27 = new widget.Label();
        TerapiObat = new widget.TextBox();
        jLabel28 = new widget.Label();
        TerapiNonObat = new widget.TextBox();
        jLabel29 = new widget.Label();
        BMHP = new widget.TextBox();
        jLabel30 = new widget.Label();
        KdTACC = new widget.TextBox();
        NmTACC = new widget.TextBox();
        BtnTACC = new widget.Button();
        jLabel31 = new widget.Label();
        AlasanTACC = new widget.TextBox();
        jLabel32 = new widget.Label();
        KdSubSpesialis = new widget.TextBox();
        NmSubSpesialis = new widget.TextBox();
        BtnSubSpesialis = new widget.Button();
        jLabel33 = new widget.Label();
        KdSarana = new widget.TextBox();
        NmSarana = new widget.TextBox();
        BtnSarana = new widget.Button();
        jLabel34 = new widget.Label();
        KdKelompok = new widget.TextBox();
        NmKelompok = new widget.TextBox();
        BtnKelompok = new widget.Button();
        jLabel35 = new widget.Label();
        TanggalEstRujuk = new widget.Tanggal();
        jLabel36 = new widget.Label();
        ScrollKriteria = new widget.ScrollPane();
        tbKriteria = new widget.Table();
        BtnKriteria = new widget.Button();
        BtnProsedur = new widget.Button();
        jLabel37 = new widget.Label();
        Propinsi = new widget.ComboBox();
        jLabel38 = new widget.Label();
        Kabupaten = new widget.ComboBox();
        jLabel39 = new widget.Label();
        ScrollFaskes = new widget.ScrollPane();
        tbFaskes = new widget.Table();
        BtnFaskes = new widget.Button();
        jLabel40 = new widget.Label();
        KdPpkRujukan = new widget.TextBox();
        NmPpkRujukan = new widget.TextBox();
        jLabel41 = new widget.Label();
        KdPpkSatuSehat = new widget.TextBox();
        jLabel42 = new widget.Label();
        Keterangan = new widget.TextBox();
        jLabel43 = new widget.Label();
        Instruksi = new widget.TextBox();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel44 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel45 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel46 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel47 = new widget.Label();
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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rujukan Berbasis Kompetensi PCare ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        FormInput.setPreferredSize(new java.awt.Dimension(750, 1008));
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

        jLabel2.setText("No.Kartu :");
        jLabel2.setName("jLabel2"); // NOI18N
        FormInput.add(jLabel2);
        jLabel2.setBounds(0, 40, 110, 23);

        NoKartu.setEditable(false);
        NoKartu.setBackground(new java.awt.Color(245, 250, 240));
        NoKartu.setHighlighter(null);
        NoKartu.setName("NoKartu"); // NOI18N
        FormInput.add(NoKartu);
        NoKartu.setBounds(114, 40, 130, 23);

        jLabel3.setText("Tgl.Daftar :");
        jLabel3.setName("jLabel3"); // NOI18N
        FormInput.add(jLabel3);
        jLabel3.setBounds(248, 40, 80, 23);

        TglDaftar.setEditable(false);
        TglDaftar.setBackground(new java.awt.Color(245, 250, 240));
        TglDaftar.setHighlighter(null);
        TglDaftar.setName("TglDaftar"); // NOI18N
        FormInput.add(TglDaftar);
        TglDaftar.setBounds(332, 40, 80, 23);

        jLabel4.setText("Poli :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(416, 40, 50, 23);

        KdPoliTujuan.setEditable(false);
        KdPoliTujuan.setBackground(new java.awt.Color(245, 250, 240));
        KdPoliTujuan.setHighlighter(null);
        KdPoliTujuan.setName("KdPoliTujuan"); // NOI18N
        FormInput.add(KdPoliTujuan);
        KdPoliTujuan.setBounds(470, 40, 50, 23);

        NmPoliTujuan.setEditable(false);
        NmPoliTujuan.setBackground(new java.awt.Color(245, 250, 240));
        NmPoliTujuan.setHighlighter(null);
        NmPoliTujuan.setName("NmPoliTujuan"); // NOI18N
        FormInput.add(NmPoliTujuan);
        NmPoliTujuan.setBounds(522, 40, 222, 23);

        jLabel5.setText("Keluhan :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 70, 110, 23);

        Keluhan.setName("Keluhan"); // NOI18N
        Keluhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluhanKeyPressed(evt);
            }
        });
        FormInput.add(Keluhan);
        Keluhan.setBounds(114, 70, 630, 23);

        jLabel6.setText("Sistole :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput.add(jLabel6);
        jLabel6.setBounds(0, 100, 110, 23);

        Sistole.setName("Sistole"); // NOI18N
        Sistole.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SistoleKeyPressed(evt);
            }
        });
        FormInput.add(Sistole);
        Sistole.setBounds(114, 100, 50, 23);

        jLabel7.setText("Diastole :");
        jLabel7.setName("jLabel7"); // NOI18N
        FormInput.add(jLabel7);
        jLabel7.setBounds(170, 100, 70, 23);

        Diastole.setName("Diastole"); // NOI18N
        Diastole.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiastoleKeyPressed(evt);
            }
        });
        FormInput.add(Diastole);
        Diastole.setBounds(244, 100, 50, 23);

        jLabel8.setText("Berat(Kg) :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(300, 100, 80, 23);

        BeratBadan.setName("BeratBadan"); // NOI18N
        BeratBadan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BeratBadanKeyPressed(evt);
            }
        });
        FormInput.add(BeratBadan);
        BeratBadan.setBounds(384, 100, 50, 23);

        jLabel9.setText("Tinggi(Cm) :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(440, 100, 80, 23);

        TinggiBadan.setName("TinggiBadan"); // NOI18N
        TinggiBadan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TinggiBadanKeyPressed(evt);
            }
        });
        FormInput.add(TinggiBadan);
        TinggiBadan.setBounds(524, 100, 50, 23);

        jLabel10.setText("Lingkar Perut :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 130, 110, 23);

        LingkarPerut.setName("LingkarPerut"); // NOI18N
        LingkarPerut.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                LingkarPerutKeyPressed(evt);
            }
        });
        FormInput.add(LingkarPerut);
        LingkarPerut.setBounds(114, 130, 50, 23);

        jLabel11.setText("RR :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(170, 130, 70, 23);

        Respiratory.setName("Respiratory"); // NOI18N
        Respiratory.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RespiratoryKeyPressed(evt);
            }
        });
        FormInput.add(Respiratory);
        Respiratory.setBounds(244, 130, 50, 23);

        jLabel12.setText("HR :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(300, 130, 80, 23);

        Heartrate.setName("Heartrate"); // NOI18N
        Heartrate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HeartrateKeyPressed(evt);
            }
        });
        FormInput.add(Heartrate);
        Heartrate.setBounds(384, 130, 50, 23);

        jLabel13.setText("Suhu(C) :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(440, 130, 80, 23);

        TSuhu.setName("TSuhu"); // NOI18N
        TSuhu.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TSuhuKeyPressed(evt);
            }
        });
        FormInput.add(TSuhu);
        TSuhu.setBounds(524, 130, 50, 23);

        jLabel14.setText("Kesadaran :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(0, 160, 110, 23);

        KdSadar.setEditable(false);
        KdSadar.setBackground(new java.awt.Color(245, 250, 240));
        KdSadar.setHighlighter(null);
        KdSadar.setName("KdSadar"); // NOI18N
        FormInput.add(KdSadar);
        KdSadar.setBounds(114, 160, 50, 23);

        NmSadar.setEditable(false);
        NmSadar.setBackground(new java.awt.Color(245, 250, 240));
        NmSadar.setHighlighter(null);
        NmSadar.setName("NmSadar"); // NOI18N
        FormInput.add(NmSadar);
        NmSadar.setBounds(166, 160, 180, 23);

        BtnKesadaran.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnKesadaran.setName("BtnKesadaran"); // NOI18N
        BtnKesadaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKesadaranActionPerformed(evt);
            }
        });
        BtnKesadaran.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKesadaranKeyPressed(evt);
            }
        });
        FormInput.add(BtnKesadaran);
        BtnKesadaran.setBounds(348, 160, 28, 23);

        jLabel15.setText("Prognosa :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(380, 160, 80, 23);

        KdPrognosa.setEditable(false);
        KdPrognosa.setBackground(new java.awt.Color(245, 250, 240));
        KdPrognosa.setHighlighter(null);
        KdPrognosa.setName("KdPrognosa"); // NOI18N
        FormInput.add(KdPrognosa);
        KdPrognosa.setBounds(464, 160, 50, 23);

        NmPrognosa.setEditable(false);
        NmPrognosa.setBackground(new java.awt.Color(245, 250, 240));
        NmPrognosa.setHighlighter(null);
        NmPrognosa.setName("NmPrognosa"); // NOI18N
        FormInput.add(NmPrognosa);
        NmPrognosa.setBounds(516, 160, 198, 23);

        BtnPrognosa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPrognosa.setName("BtnPrognosa"); // NOI18N
        BtnPrognosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrognosaActionPerformed(evt);
            }
        });
        BtnPrognosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrognosaKeyPressed(evt);
            }
        });
        FormInput.add(BtnPrognosa);
        BtnPrognosa.setBounds(716, 160, 28, 23);

        jLabel16.setText("Alergi Makanan :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 190, 110, 23);

        KdAlergiMakanan.setEditable(false);
        KdAlergiMakanan.setBackground(new java.awt.Color(245, 250, 240));
        KdAlergiMakanan.setHighlighter(null);
        KdAlergiMakanan.setName("KdAlergiMakanan"); // NOI18N
        FormInput.add(KdAlergiMakanan);
        KdAlergiMakanan.setBounds(114, 190, 50, 23);

        NmAlergiMakanan.setEditable(false);
        NmAlergiMakanan.setBackground(new java.awt.Color(245, 250, 240));
        NmAlergiMakanan.setHighlighter(null);
        NmAlergiMakanan.setName("NmAlergiMakanan"); // NOI18N
        FormInput.add(NmAlergiMakanan);
        NmAlergiMakanan.setBounds(166, 190, 180, 23);

        BtnAlergiMakanan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAlergiMakanan.setName("BtnAlergiMakanan"); // NOI18N
        BtnAlergiMakanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAlergiMakananActionPerformed(evt);
            }
        });
        BtnAlergiMakanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAlergiMakananKeyPressed(evt);
            }
        });
        FormInput.add(BtnAlergiMakanan);
        BtnAlergiMakanan.setBounds(348, 190, 28, 23);

        jLabel17.setText("Alergi Udara :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(380, 190, 80, 23);

        KdAlergiUdara.setEditable(false);
        KdAlergiUdara.setBackground(new java.awt.Color(245, 250, 240));
        KdAlergiUdara.setHighlighter(null);
        KdAlergiUdara.setName("KdAlergiUdara"); // NOI18N
        FormInput.add(KdAlergiUdara);
        KdAlergiUdara.setBounds(464, 190, 50, 23);

        NmAlergiUdara.setEditable(false);
        NmAlergiUdara.setBackground(new java.awt.Color(245, 250, 240));
        NmAlergiUdara.setHighlighter(null);
        NmAlergiUdara.setName("NmAlergiUdara"); // NOI18N
        FormInput.add(NmAlergiUdara);
        NmAlergiUdara.setBounds(516, 190, 198, 23);

        BtnAlergiUdara.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAlergiUdara.setName("BtnAlergiUdara"); // NOI18N
        BtnAlergiUdara.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAlergiUdaraActionPerformed(evt);
            }
        });
        BtnAlergiUdara.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAlergiUdaraKeyPressed(evt);
            }
        });
        FormInput.add(BtnAlergiUdara);
        BtnAlergiUdara.setBounds(716, 190, 28, 23);

        jLabel18.setText("Alergi Obat :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(0, 220, 110, 23);

        KdAlergiObat.setEditable(false);
        KdAlergiObat.setBackground(new java.awt.Color(245, 250, 240));
        KdAlergiObat.setHighlighter(null);
        KdAlergiObat.setName("KdAlergiObat"); // NOI18N
        FormInput.add(KdAlergiObat);
        KdAlergiObat.setBounds(114, 220, 50, 23);

        NmAlergiObat.setEditable(false);
        NmAlergiObat.setBackground(new java.awt.Color(245, 250, 240));
        NmAlergiObat.setHighlighter(null);
        NmAlergiObat.setName("NmAlergiObat"); // NOI18N
        FormInput.add(NmAlergiObat);
        NmAlergiObat.setBounds(166, 220, 180, 23);

        BtnAlergiObat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnAlergiObat.setName("BtnAlergiObat"); // NOI18N
        BtnAlergiObat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAlergiObatActionPerformed(evt);
            }
        });
        BtnAlergiObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAlergiObatKeyPressed(evt);
            }
        });
        FormInput.add(BtnAlergiObat);
        BtnAlergiObat.setBounds(348, 220, 28, 23);

        jLabel19.setText("Tgl.Pulang :");
        jLabel19.setName("jLabel19"); // NOI18N
        FormInput.add(jLabel19);
        jLabel19.setBounds(380, 220, 80, 23);

        TanggalPulang.setForeground(new java.awt.Color(50, 70, 50));
        TanggalPulang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        TanggalPulang.setDisplayFormat("dd-MM-yyyy");
        TanggalPulang.setName("TanggalPulang"); // NOI18N
        TanggalPulang.setOpaque(false);
        TanggalPulang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalPulangKeyPressed(evt);
            }
        });
        FormInput.add(TanggalPulang);
        TanggalPulang.setBounds(464, 220, 90, 23);

        jLabel20.setText("Tenaga Medis :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(0, 250, 110, 23);

        KdTenagaMedis.setEditable(false);
        KdTenagaMedis.setBackground(new java.awt.Color(245, 250, 240));
        KdTenagaMedis.setHighlighter(null);
        KdTenagaMedis.setName("KdTenagaMedis"); // NOI18N
        FormInput.add(KdTenagaMedis);
        KdTenagaMedis.setBounds(114, 250, 70, 23);

        NmTenagaMedis.setEditable(false);
        NmTenagaMedis.setBackground(new java.awt.Color(245, 250, 240));
        NmTenagaMedis.setHighlighter(null);
        NmTenagaMedis.setName("NmTenagaMedis"); // NOI18N
        FormInput.add(NmTenagaMedis);
        NmTenagaMedis.setBounds(186, 250, 250, 23);

        BtnTenagaMedis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnTenagaMedis.setName("BtnTenagaMedis"); // NOI18N
        BtnTenagaMedis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTenagaMedisActionPerformed(evt);
            }
        });
        BtnTenagaMedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTenagaMedisKeyPressed(evt);
            }
        });
        FormInput.add(BtnTenagaMedis);
        BtnTenagaMedis.setBounds(438, 250, 28, 23);

        jLabel21.setText("ID Dokter :");
        jLabel21.setName("jLabel21"); // NOI18N
        FormInput.add(jLabel21);
        jLabel21.setBounds(472, 250, 80, 23);

        IDDokter.setEditable(false);
        IDDokter.setBackground(new java.awt.Color(245, 250, 240));
        IDDokter.setHighlighter(null);
        IDDokter.setName("IDDokter"); // NOI18N
        FormInput.add(IDDokter);
        IDDokter.setBounds(556, 250, 188, 23);

        jLabel22.setText("ID Encounter :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(0, 280, 110, 23);

        IDEncounter.setEditable(false);
        IDEncounter.setBackground(new java.awt.Color(245, 250, 240));
        IDEncounter.setHighlighter(null);
        IDEncounter.setName("IDEncounter"); // NOI18N
        FormInput.add(IDEncounter);
        IDEncounter.setBounds(114, 280, 352, 23);

        jLabel23.setText("ID Pasien :");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(472, 280, 80, 23);

        IDPasien.setEditable(false);
        IDPasien.setBackground(new java.awt.Color(245, 250, 240));
        IDPasien.setHighlighter(null);
        IDPasien.setName("IDPasien"); // NOI18N
        FormInput.add(IDPasien);
        IDPasien.setBounds(556, 280, 188, 23);

        jLabel24.setText("Diagnosa 1 :");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(0, 310, 110, 23);

        KdDiagnosa1.setEditable(false);
        KdDiagnosa1.setBackground(new java.awt.Color(245, 250, 240));
        KdDiagnosa1.setHighlighter(null);
        KdDiagnosa1.setName("KdDiagnosa1"); // NOI18N
        FormInput.add(KdDiagnosa1);
        KdDiagnosa1.setBounds(114, 310, 80, 23);

        NmDiagnosa1.setEditable(false);
        NmDiagnosa1.setBackground(new java.awt.Color(245, 250, 240));
        NmDiagnosa1.setHighlighter(null);
        NmDiagnosa1.setName("NmDiagnosa1"); // NOI18N
        FormInput.add(NmDiagnosa1);
        NmDiagnosa1.setBounds(196, 310, 518, 23);

        BtnDiagnosa1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDiagnosa1.setName("BtnDiagnosa1"); // NOI18N
        BtnDiagnosa1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDiagnosa1ActionPerformed(evt);
            }
        });
        BtnDiagnosa1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDiagnosa1KeyPressed(evt);
            }
        });
        FormInput.add(BtnDiagnosa1);
        BtnDiagnosa1.setBounds(716, 310, 28, 23);

        jLabel25.setText("Diagnosa 2 :");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(0, 340, 110, 23);

        KdDiagnosa2.setEditable(false);
        KdDiagnosa2.setBackground(new java.awt.Color(245, 250, 240));
        KdDiagnosa2.setHighlighter(null);
        KdDiagnosa2.setName("KdDiagnosa2"); // NOI18N
        FormInput.add(KdDiagnosa2);
        KdDiagnosa2.setBounds(114, 340, 80, 23);

        NmDiagnosa2.setEditable(false);
        NmDiagnosa2.setBackground(new java.awt.Color(245, 250, 240));
        NmDiagnosa2.setHighlighter(null);
        NmDiagnosa2.setName("NmDiagnosa2"); // NOI18N
        FormInput.add(NmDiagnosa2);
        NmDiagnosa2.setBounds(196, 340, 518, 23);

        BtnDiagnosa2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDiagnosa2.setName("BtnDiagnosa2"); // NOI18N
        BtnDiagnosa2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDiagnosa2ActionPerformed(evt);
            }
        });
        BtnDiagnosa2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDiagnosa2KeyPressed(evt);
            }
        });
        FormInput.add(BtnDiagnosa2);
        BtnDiagnosa2.setBounds(716, 340, 28, 23);

        jLabel26.setText("Diagnosa 3 :");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(0, 370, 110, 23);

        KdDiagnosa3.setEditable(false);
        KdDiagnosa3.setBackground(new java.awt.Color(245, 250, 240));
        KdDiagnosa3.setHighlighter(null);
        KdDiagnosa3.setName("KdDiagnosa3"); // NOI18N
        FormInput.add(KdDiagnosa3);
        KdDiagnosa3.setBounds(114, 370, 80, 23);

        NmDiagnosa3.setEditable(false);
        NmDiagnosa3.setBackground(new java.awt.Color(245, 250, 240));
        NmDiagnosa3.setHighlighter(null);
        NmDiagnosa3.setName("NmDiagnosa3"); // NOI18N
        FormInput.add(NmDiagnosa3);
        NmDiagnosa3.setBounds(196, 370, 518, 23);

        BtnDiagnosa3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDiagnosa3.setName("BtnDiagnosa3"); // NOI18N
        BtnDiagnosa3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDiagnosa3ActionPerformed(evt);
            }
        });
        BtnDiagnosa3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDiagnosa3KeyPressed(evt);
            }
        });
        FormInput.add(BtnDiagnosa3);
        BtnDiagnosa3.setBounds(716, 370, 28, 23);

        jLabel27.setText("Terapi Obat :");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(0, 400, 110, 23);

        TerapiObat.setName("TerapiObat"); // NOI18N
        TerapiObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TerapiObatKeyPressed(evt);
            }
        });
        FormInput.add(TerapiObat);
        TerapiObat.setBounds(114, 400, 630, 23);

        jLabel28.setText("Terapi Non Obat :");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(0, 430, 110, 23);

        TerapiNonObat.setName("TerapiNonObat"); // NOI18N
        TerapiNonObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TerapiNonObatKeyPressed(evt);
            }
        });
        FormInput.add(TerapiNonObat);
        TerapiNonObat.setBounds(114, 430, 630, 23);

        jLabel29.setText("BMHP :");
        jLabel29.setName("jLabel29"); // NOI18N
        FormInput.add(jLabel29);
        jLabel29.setBounds(0, 460, 110, 23);

        BMHP.setName("BMHP"); // NOI18N
        BMHP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BMHPKeyPressed(evt);
            }
        });
        FormInput.add(BMHP);
        BMHP.setBounds(114, 460, 630, 23);

        jLabel30.setText("TACC :");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(0, 490, 110, 23);

        KdTACC.setEditable(false);
        KdTACC.setBackground(new java.awt.Color(245, 250, 240));
        KdTACC.setHighlighter(null);
        KdTACC.setName("KdTACC"); // NOI18N
        FormInput.add(KdTACC);
        KdTACC.setBounds(114, 490, 50, 23);

        NmTACC.setEditable(false);
        NmTACC.setBackground(new java.awt.Color(245, 250, 240));
        NmTACC.setHighlighter(null);
        NmTACC.setName("NmTACC"); // NOI18N
        FormInput.add(NmTACC);
        NmTACC.setBounds(166, 490, 180, 23);

        BtnTACC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnTACC.setName("BtnTACC"); // NOI18N
        BtnTACC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTACCActionPerformed(evt);
            }
        });
        BtnTACC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTACCKeyPressed(evt);
            }
        });
        FormInput.add(BtnTACC);
        BtnTACC.setBounds(348, 490, 28, 23);

        jLabel31.setText("Alasan TACC :");
        jLabel31.setName("jLabel31"); // NOI18N
        FormInput.add(jLabel31);
        jLabel31.setBounds(380, 490, 80, 23);

        AlasanTACC.setName("AlasanTACC"); // NOI18N
        AlasanTACC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlasanTACCKeyPressed(evt);
            }
        });
        FormInput.add(AlasanTACC);
        AlasanTACC.setBounds(464, 490, 280, 23);

        jLabel32.setText("Subspesialis :");
        jLabel32.setName("jLabel32"); // NOI18N
        FormInput.add(jLabel32);
        jLabel32.setBounds(0, 520, 110, 23);

        KdSubSpesialis.setEditable(false);
        KdSubSpesialis.setBackground(new java.awt.Color(245, 250, 240));
        KdSubSpesialis.setHighlighter(null);
        KdSubSpesialis.setName("KdSubSpesialis"); // NOI18N
        FormInput.add(KdSubSpesialis);
        KdSubSpesialis.setBounds(114, 520, 50, 23);

        NmSubSpesialis.setEditable(false);
        NmSubSpesialis.setBackground(new java.awt.Color(245, 250, 240));
        NmSubSpesialis.setHighlighter(null);
        NmSubSpesialis.setName("NmSubSpesialis"); // NOI18N
        FormInput.add(NmSubSpesialis);
        NmSubSpesialis.setBounds(166, 520, 180, 23);

        BtnSubSpesialis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSubSpesialis.setName("BtnSubSpesialis"); // NOI18N
        BtnSubSpesialis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSubSpesialisActionPerformed(evt);
            }
        });
        BtnSubSpesialis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSubSpesialisKeyPressed(evt);
            }
        });
        FormInput.add(BtnSubSpesialis);
        BtnSubSpesialis.setBounds(348, 520, 28, 23);

        jLabel33.setText("Sarana :");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(380, 520, 80, 23);

        KdSarana.setEditable(false);
        KdSarana.setBackground(new java.awt.Color(245, 250, 240));
        KdSarana.setHighlighter(null);
        KdSarana.setName("KdSarana"); // NOI18N
        FormInput.add(KdSarana);
        KdSarana.setBounds(464, 520, 50, 23);

        NmSarana.setEditable(false);
        NmSarana.setBackground(new java.awt.Color(245, 250, 240));
        NmSarana.setHighlighter(null);
        NmSarana.setName("NmSarana"); // NOI18N
        FormInput.add(NmSarana);
        NmSarana.setBounds(516, 520, 198, 23);

        BtnSarana.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnSarana.setName("BtnSarana"); // NOI18N
        BtnSarana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSaranaActionPerformed(evt);
            }
        });
        BtnSarana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSaranaKeyPressed(evt);
            }
        });
        FormInput.add(BtnSarana);
        BtnSarana.setBounds(716, 520, 28, 23);

        jLabel34.setText("Kelompok Layanan :");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(0, 550, 110, 23);

        KdKelompok.setEditable(false);
        KdKelompok.setBackground(new java.awt.Color(245, 250, 240));
        KdKelompok.setHighlighter(null);
        KdKelompok.setName("KdKelompok"); // NOI18N
        FormInput.add(KdKelompok);
        KdKelompok.setBounds(114, 550, 50, 23);

        NmKelompok.setEditable(false);
        NmKelompok.setBackground(new java.awt.Color(245, 250, 240));
        NmKelompok.setHighlighter(null);
        NmKelompok.setName("NmKelompok"); // NOI18N
        FormInput.add(NmKelompok);
        NmKelompok.setBounds(166, 550, 180, 23);

        BtnKelompok.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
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
        BtnKelompok.setBounds(348, 550, 28, 23);

        jLabel35.setText("Est.Rujuk :");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(380, 550, 80, 23);

        TanggalEstRujuk.setForeground(new java.awt.Color(50, 70, 50));
        TanggalEstRujuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        TanggalEstRujuk.setDisplayFormat("dd-MM-yyyy");
        TanggalEstRujuk.setName("TanggalEstRujuk"); // NOI18N
        TanggalEstRujuk.setOpaque(false);
        TanggalEstRujuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalEstRujukKeyPressed(evt);
            }
        });
        FormInput.add(TanggalEstRujuk);
        TanggalEstRujuk.setBounds(464, 550, 90, 23);

        jLabel36.setText("Kriteria Rujukan :");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(0, 580, 110, 23);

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
        ScrollKriteria.setBounds(114, 580, 600, 95);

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
        BtnKriteria.setBounds(716, 580, 28, 23);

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
        BtnProsedur.setBounds(716, 606, 28, 23);

        jLabel37.setText("Provinsi Tujuan :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(0, 680, 110, 23);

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
        Propinsi.setBounds(114, 680, 242, 23);

        jLabel38.setText("Kabupaten/Kota :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(360, 680, 98, 23);

        Kabupaten.setName("Kabupaten"); // NOI18N
        Kabupaten.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KabupatenKeyPressed(evt);
            }
        });
        FormInput.add(Kabupaten);
        Kabupaten.setBounds(462, 680, 252, 23);

        jLabel39.setText("PPK Tersedia :");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(0, 710, 110, 23);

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
        ScrollFaskes.setBounds(114, 710, 600, 200);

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
        BtnFaskes.setBounds(716, 710, 28, 23);

        jLabel40.setText("PPK Rujukan :");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(0, 915, 110, 23);

        KdPpkRujukan.setEditable(false);
        KdPpkRujukan.setBackground(new java.awt.Color(245, 250, 240));
        KdPpkRujukan.setHighlighter(null);
        KdPpkRujukan.setName("KdPpkRujukan"); // NOI18N
        FormInput.add(KdPpkRujukan);
        KdPpkRujukan.setBounds(114, 915, 80, 23);

        NmPpkRujukan.setEditable(false);
        NmPpkRujukan.setBackground(new java.awt.Color(245, 250, 240));
        NmPpkRujukan.setHighlighter(null);
        NmPpkRujukan.setName("NmPpkRujukan"); // NOI18N
        FormInput.add(NmPpkRujukan);
        NmPpkRujukan.setBounds(196, 915, 300, 23);

        jLabel41.setText("Kode Satu Sehat :");
        jLabel41.setName("jLabel41"); // NOI18N
        FormInput.add(jLabel41);
        jLabel41.setBounds(500, 915, 100, 23);

        KdPpkSatuSehat.setEditable(false);
        KdPpkSatuSehat.setBackground(new java.awt.Color(245, 250, 240));
        KdPpkSatuSehat.setHighlighter(null);
        KdPpkSatuSehat.setName("KdPpkSatuSehat"); // NOI18N
        FormInput.add(KdPpkSatuSehat);
        KdPpkSatuSehat.setBounds(604, 915, 140, 23);

        jLabel42.setText("Keterangan :");
        jLabel42.setName("jLabel42"); // NOI18N
        FormInput.add(jLabel42);
        jLabel42.setBounds(0, 945, 110, 23);

        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        FormInput.add(Keterangan);
        Keterangan.setBounds(114, 945, 630, 23);

        jLabel43.setText("Instruksi Pasien :");
        jLabel43.setName("jLabel43"); // NOI18N
        FormInput.add(jLabel43);
        jLabel43.setBounds(0, 975, 110, 23);

        Instruksi.setName("Instruksi"); // NOI18N
        Instruksi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                InstruksiKeyPressed(evt);
            }
        });
        FormInput.add(Instruksi);
        Instruksi.setBounds(114, 975, 630, 23);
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

        jLabel44.setText("Tgl.Rujukan :");
        jLabel44.setName("jLabel44"); // NOI18N
        jLabel44.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(jLabel44);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel45.setText("s.d.");
        jLabel45.setName("jLabel45"); // NOI18N
        jLabel45.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel45);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "31-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel46.setText("Key Word :");
        jLabel46.setName("jLabel46"); // NOI18N
        jLabel46.setPreferredSize(new java.awt.Dimension(62, 23));
        panelGlass9.add(jLabel46);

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

        jLabel47.setText("Record :");
        jLabel47.setName("jLabel47"); // NOI18N
        jLabel47.setPreferredSize(new java.awt.Dimension(47, 23));
        panelGlass9.add(jLabel47);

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
        if(!nokunjunganlama.equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, kunjungan "+nokunjunganlama+" sudah terkirim ke PCare. Silahkan klik Ganti untuk mengubah...!!!!");
        }else if((cekData()==true)&&(cekKunjungan(TNoRw.getText())==true)){
            int reply = JOptionPane.showConfirmDialog(rootPane,"Eeiiiiiits, udah bener belum data rujukan yang mau dikirim..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                try {
                    this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    headers = new HttpHeaders();
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add("X-Cons-ID",koneksiDB.CONSIDAPIPCARE());
                    utc=String.valueOf(api.GetUTCdatetimeAsString());
                    headers.add("X-Timestamp",utc);
                    headers.add("X-Signature",api.getHmac(utc));
                    headers.add("X-Authorization","Basic "+Base64.encodeBase64String(otorisasi.getBytes()));
                    headers.add("user_key",koneksiDB.USERKEYAPIPCARE());
                    URL = link+"/Sisrute/postKunjungan";
                    requestJson ="{" +
                                    "\"noKunjungan\": null," +
                                    "\"noKartu\": \""+NoKartu.getText()+"\"," +
                                    "\"tglDaftar\": \""+TglDaftar.getText()+"\"," +
                                    "\"kdPoli\": \""+KdPoliTujuan.getText()+"\"," +
                                    "\"keluhan\": \""+Valid.teksJson(Keluhan.getText())+"\"," +
                                    "\"kdSadar\": \""+KdSadar.getText()+"\"," +
                                    "\"sistole\": "+Sistole.getText()+"," +
                                    "\"diastole\": "+Diastole.getText()+"," +
                                    "\"beratBadan\": "+BeratBadan.getText()+"," +
                                    "\"tinggiBadan\": "+TinggiBadan.getText()+"," +
                                    "\"respRate\": "+Respiratory.getText()+"," +
                                    "\"heartRate\": "+Heartrate.getText()+"," +
                                    "\"lingkarPerut\": "+LingkarPerut.getText()+"," +
                                    "\"kdStatusPulang\": \"4\"," +
                                    "\"tglPulang\": \""+TanggalPulang.getSelectedItem()+"\"," +
                                    "\"kdDokter\": \""+KdTenagaMedis.getText()+"\"," +
                                    "\"kdDiag1\": \""+KdDiagnosa1.getText()+"\"," +
                                    "\"kdDiag2\": "+(KdDiagnosa2.getText().equals("")?"null":"\""+KdDiagnosa2.getText()+"\"")+"," +
                                    "\"kdDiag3\": "+(KdDiagnosa3.getText().equals("")?"null":"\""+KdDiagnosa3.getText()+"\"")+"," +
                                    "\"kdPoliRujukInternal\": null," +
                                    "\"rujukLanjut\": {" +
                                        "\"tglEstRujuk\": \""+TanggalEstRujuk.getSelectedItem()+"\"," +
                                        "\"kdppk\": \""+KdPpkRujukan.getText()+"\"," +
                                        "\"subSpesialis\": {" +
                                            "\"kdSubSpesialis1\": \""+KdSubSpesialis.getText()+"\"," +
                                            "\"kdSarana\": "+(KdSarana.getText().equals("")?"null":"\""+KdSarana.getText()+"\"") +
                                        "}," +
                                        "\"khusus\": null" +
                                    "}," +
                                    "\"kdTacc\": \""+(KdTACC.getText().equals("")?"-1":KdTACC.getText())+"\"," +
                                    "\"alasanTacc\": \""+(KdTACC.getText().equals("")||KdTACC.getText().equals("-1")?"":Valid.teksJson(AlasanTACC.getText()))+"\"," +
                                    "\"anamnesa\": \""+Valid.teksJson(Keluhan.getText())+"\"," +
                                    "\"alergiMakan\": \""+KdAlergiMakanan.getText()+"\"," +
                                    "\"alergiUdara\": \""+KdAlergiUdara.getText()+"\"," +
                                    "\"alergiObat\": \""+KdAlergiObat.getText()+"\"," +
                                    "\"kdPrognosa\": \""+KdPrognosa.getText()+"\"," +
                                    "\"terapiObat\": \""+(TerapiObat.getText().trim().equals("")?"Tidak Ada":Valid.teksJson(TerapiObat.getText()))+"\"," +
                                    "\"terapiNonObat\": \""+(TerapiNonObat.getText().trim().equals("")?"Tidak Ada":Valid.teksJson(TerapiNonObat.getText()))+"\"," +
                                    "\"bmhp\": \""+(BMHP.getText().trim().equals("")?"Tidak Ada":Valid.teksJson(BMHP.getText()))+"\"," +
                                    "\"suhu\": \""+TSuhu.getText()+"\"," +
                                    "\"satuSehatRujukan\": {" +
                                        "\"kodeFaskesSatuSehat\": \""+koneksiDB.IDSATUSEHAT()+"\"," +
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
                                        (KdKelompok.getText().equals("")?"":",\"IdKelompokLayanan\": "+KdKelompok.getText()) +
                                    "}" +
                                 "}";
                    System.out.println("URL : "+URL);
                    System.out.println("JSON : "+requestJson);
                    requestEntity = new HttpEntity(requestJson,headers);
                    root = api.kirim(HttpMethod.POST,URL,requestEntity,utc);
                    nameNode = root.path("metaData");
                    System.out.println("code : "+nameNode.path("code").asText());
                    System.out.println("message : "+nameNode.path("message").asText());
                    if(nameNode.path("code").asText().equals("200")||(nameNode.path("code").asText().equals("201")&&(root.path("response").isTextual()||root.path("response").isObject()))){
                        response = root.path("response");
                        if(response.isTextual()){
                            response = mapper.readTree(api.Decrypt(response.asText(),utc));
                        }
                        nokunjungan=response.path("noKunjungan").asText().replaceAll("null","");
                        if(simpan()==true){
                            simpandiagnosa();
                            JOptionPane.showMessageDialog(null,"Rujukan berhasil dikirim.\nNo.Kunjungan PCare : "+nokunjungan+"\nNo.Rujukan Nasional : "+response.path("noRujukanSatuSehat").asText().replaceAll("null","-"));
                            tampilResume(TNoRw.getText());
                            emptTeks();
                        }else{
                            JOptionPane.showMessageDialog(null,"Rujukan sudah terkirim ke PCare dengan No.Kunjungan "+nokunjungan+", tetapi gagal tersimpan di SIMRS.\nSilahkan catat No.Kunjungan tersebut dan hubungi administrator, jangan dikirim ulang...!!!!");
                            emptFaskes();
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,nameNode.path("message").asText());
                    }
                }catch (Exception ex) {
                    System.out.println("Notifikasi Bridging : "+ex);
                    if(ex.toString().contains("UnknownHostException")){
                        JOptionPane.showMessageDialog(null,"Koneksi ke server PCare terputus...!");
                    }else{
                        JOptionPane.showMessageDialog(null,"Respon dari server PCare tidak bisa dibaca. Silahkan cek dulu di PCare sebelum mengirim ulang...!");
                    }
                }
                this.setCursor(Cursor.getDefaultCursor());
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
            JOptionPane.showMessageDialog(null,"Maaf, proses ke server PCare masih berjalan. Silahkan tunggu sampai selesai..!!");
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
        if(nokunjunganlama.equals("")){
            JOptionPane.showMessageDialog(null,"Silahkan pilih dulu data yang mau diganti di Data Rujukan..!!");
            TabRawat.setSelectedIndex(1);
            runBackground(() ->tampil());
        }else if(!rujukanlama.equals(KdTenagaMedis.getText()+"|"+KdPpkRujukan.getText()+"|"+Keterangan.getText()+"|"+Instruksi.getText()+"|"+getPencarian())){
            JOptionPane.showMessageDialog(null,"Maaf, dokter, diagnosa 1, kelompok layanan, subspesialis, sarana, tanggal rujuk, kriteria, wilayah, PPK rujukan, keterangan dan instruksi\ntidak bisa diganti karena sudah terkirim ke Satu Sehat. Silahkan hapus lalu kirim ulang rujukannya..!!");
        }else if(cekData()==true){
            int reply = JOptionPane.showConfirmDialog(rootPane,"Kunjungan "+nokunjunganlama+" akan diubah di server PCare. Data yang mau diganti sudah benar..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (reply == JOptionPane.YES_OPTION) {
                ganti();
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
                                        append("<td valign='top' colspan='18' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA RUJUKAN BERBASIS KOMPETENSI PCARE<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Kunjungan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Kartu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Est.Rujuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode PPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Subspesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Subspesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelompok Layanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tenaga Medis</b></td>").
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

                        f = new File("DataRujukanBerbasisKompetensiPCare.html");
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
                                            append("<font size='2' face='Tahoma'>DATA RUJUKAN BERBASIS KOMPETENSI PCARE<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Kunjungan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Kartu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Est.Rujuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode PPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Subspesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Subspesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelompok Layanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tenaga Medis</b></td>").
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

                        f = new File("DataRujukanBerbasisKompetensiPCare.wps");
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
                                            append("<font size='2' face='Tahoma'>DATA RUJUKAN BERBASIS KOMPETENSI PCARE<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Kunjungan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan Nasional</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Kartu</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Est.Rujuk</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode PPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Subspesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Subspesialis</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelompok Layanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tenaga Medis</b></td>").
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

                        f = new File("DataRujukanBerbasisKompetensiPCare.xls");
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
                            "\"No.Rawat\";\"No.Kunjungan\";\"No.Rujukan Nasional\";\"No.RM\";\"Nama Pasien\";\"No.Kartu\";\"Tgl.Rujukan\";\"Est.Rujuk\";\"Kode PPK\";\"Nama PPK Rujukan\";\"Kode Diagnosa\";\"Nama Diagnosa\";\"Kode Subspesialis\";\"Nama Subspesialis\";\"Kelompok Layanan\";\"Tenaga Medis\";\"Keterangan Rujukan\";\"ID Service Request\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbObat.getValueAt(i,0).toString()).append("\";\"").append(tbObat.getValueAt(i,1).toString()).append("\";\"").append(tbObat.getValueAt(i,2).toString()).append("\";\"").append(tbObat.getValueAt(i,3).toString()).append("\";\"").append(tbObat.getValueAt(i,4).toString()).append("\";\"").append(tbObat.getValueAt(i,5).toString()).append("\";\"").append(tbObat.getValueAt(i,6).toString()).append("\";\"").append(tbObat.getValueAt(i,7).toString()).append("\";\"").append(tbObat.getValueAt(i,8).toString()).append("\";\"").append(tbObat.getValueAt(i,9).toString()).append("\";\"").append(tbObat.getValueAt(i,10).toString()).append("\";\"").append(tbObat.getValueAt(i,11).toString()).append("\";\"").append(tbObat.getValueAt(i,12).toString()).append("\";\"").append(tbObat.getValueAt(i,13).toString()).append("\";\"").append(tbObat.getValueAt(i,14).toString()).append("\";\"").append(tbObat.getValueAt(i,15).toString()).append("\";\"").append(tbObat.getValueAt(i,16).toString()).append("\";\"").append(tbObat.getValueAt(i,17).toString()).append("\"\n");
                        }
                        f = new File("DataRujukanBerbasisKompetensiPCare.csv");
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
                        Valid.MyReport("rptPCareDaftarRujukanKompetensi.jasper","report","::[ Data Rujukan Berbasis Kompetensi PCare ]::",param);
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
            param.put("emailrs",akses.getemailrs());
            param.put("divreg",koneksiDB.DIVREGPCARE());
            param.put("kacab",koneksiDB.KACABPCARE());
            param.put("userpcare",koneksiDB.USERPCARE());
            param.put("lahir",Sequel.cariIsi2("select pasien.tgl_lahir from pasien where pasien.no_rkm_medis='"+tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()+"'"));
            param.put("jk",Sequel.cariIsi("select pasien.jk from pasien where pasien.no_rkm_medis=?",tbObat.getValueAt(tbObat.getSelectedRow(),3).toString()));
            param.put("umur",Sequel.cariIsi("select concat(reg_periksa.umurdaftar,' ',reg_periksa.sttsumur) from reg_periksa where reg_periksa.no_rawat=?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()).replaceAll("Th","Tahun").replaceAll("Bl","Bulan").replaceAll("Hr","Hari"));
            param.put("tanggal",Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()));
            param.put("logo",cachelogo.getLogoBPJS());
            param.put("no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            Valid.MyReport("rptRujukanPCare.jasper","report","::[ Cetak Rujukan PCare ]::",param);
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnSuratRujukanActionPerformed

    private void MnResumeKlinisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnResumeKlinisActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke server PCare masih berjalan. Silahkan tunggu sampai selesai..!!");
        }else if(tbObat.getSelectedRow()!= -1){
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            tampilResume(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            this.setCursor(Cursor.getDefaultCursor());
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data rujukan yang mau dicetak...!!!!");
        }
    }//GEN-LAST:event_MnResumeKlinisActionPerformed

    private void BtnKesadaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKesadaranActionPerformed
        if (kesadaran == null || !kesadaran.isDisplayable()) {
            kesadaran=new PCareCekReferensiKesadaran(null,false);
            kesadaran.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            kesadaran.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(kesadaran.getTable().getSelectedRow()!= -1){
                        KdSadar.setText(kesadaran.getTable().getValueAt(kesadaran.getTable().getSelectedRow(),1).toString());
                        NmSadar.setText(kesadaran.getTable().getValueAt(kesadaran.getTable().getSelectedRow(),2).toString());
                    }
                    BtnKesadaran.requestFocus();
                    kesadaran=null;
                }
            });

            kesadaran.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        kesadaran.dispose();
                    }
                }
            });
            kesadaran.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kesadaran.setLocationRelativeTo(internalFrame1);
        }
        if (kesadaran == null) return;
        if (kesadaran.isVisible()) {
            kesadaran.toFront();
            return;
        }
        kesadaran.setVisible(true);
    }//GEN-LAST:event_BtnKesadaranActionPerformed

    private void BtnPrognosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrognosaActionPerformed
        if (prognosa == null || !prognosa.isDisplayable()) {
            prognosa=new PCareCekReferensiPrognosa(null,false);
            prognosa.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            prognosa.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(prognosa.getTable().getSelectedRow()!= -1){
                        KdPrognosa.setText(prognosa.getTable().getValueAt(prognosa.getTable().getSelectedRow(),1).toString());
                        NmPrognosa.setText(prognosa.getTable().getValueAt(prognosa.getTable().getSelectedRow(),2).toString());
                    }
                    BtnPrognosa.requestFocus();
                    prognosa=null;
                }
            });

            prognosa.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        prognosa.dispose();
                    }
                }
            });
            prognosa.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            prognosa.setLocationRelativeTo(internalFrame1);
        }
        if (prognosa == null) return;
        if (prognosa.isVisible()) {
            prognosa.toFront();
            return;
        }
        prognosa.setVisible(true);
    }//GEN-LAST:event_BtnPrognosaActionPerformed

    private void BtnAlergiMakananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAlergiMakananActionPerformed
        if (alergimakanan == null || !alergimakanan.isDisplayable()) {
            alergimakanan=new PCareCekReferensiAlergi(null,false);
            alergimakanan.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            alergimakanan.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(alergimakanan.getTable().getSelectedRow()!= -1){
                        KdAlergiMakanan.setText(alergimakanan.getTable().getValueAt(alergimakanan.getTable().getSelectedRow(),1).toString());
                        NmAlergiMakanan.setText(alergimakanan.getTable().getValueAt(alergimakanan.getTable().getSelectedRow(),2).toString());
                    }
                    BtnAlergiMakanan.requestFocus();
                    alergimakanan=null;
                }
            });

            alergimakanan.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        alergimakanan.dispose();
                    }
                }
            });
            alergimakanan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            alergimakanan.setLocationRelativeTo(internalFrame1);
        }
        if (alergimakanan == null) return;
        if (alergimakanan.isVisible()) {
            alergimakanan.toFront();
            return;
        }
        alergimakanan.Jenis.setSelectedIndex(0);
        alergimakanan.setVisible(true);
    }//GEN-LAST:event_BtnAlergiMakananActionPerformed

    private void BtnAlergiUdaraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAlergiUdaraActionPerformed
        if (alergiudara == null || !alergiudara.isDisplayable()) {
            alergiudara=new PCareCekReferensiAlergi(null,false);
            alergiudara.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            alergiudara.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(alergiudara.getTable().getSelectedRow()!= -1){
                        KdAlergiUdara.setText(alergiudara.getTable().getValueAt(alergiudara.getTable().getSelectedRow(),1).toString());
                        NmAlergiUdara.setText(alergiudara.getTable().getValueAt(alergiudara.getTable().getSelectedRow(),2).toString());
                    }
                    BtnAlergiUdara.requestFocus();
                    alergiudara=null;
                }
            });

            alergiudara.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        alergiudara.dispose();
                    }
                }
            });
            alergiudara.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            alergiudara.setLocationRelativeTo(internalFrame1);
        }
        if (alergiudara == null) return;
        if (alergiudara.isVisible()) {
            alergiudara.toFront();
            return;
        }
        alergiudara.Jenis.setSelectedIndex(1);
        alergiudara.setVisible(true);
    }//GEN-LAST:event_BtnAlergiUdaraActionPerformed

    private void BtnAlergiObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAlergiObatActionPerformed
        if (alergiobat == null || !alergiobat.isDisplayable()) {
            alergiobat=new PCareCekReferensiAlergi(null,false);
            alergiobat.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            alergiobat.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(alergiobat.getTable().getSelectedRow()!= -1){
                        KdAlergiObat.setText(alergiobat.getTable().getValueAt(alergiobat.getTable().getSelectedRow(),1).toString());
                        NmAlergiObat.setText(alergiobat.getTable().getValueAt(alergiobat.getTable().getSelectedRow(),2).toString());
                    }
                    BtnAlergiObat.requestFocus();
                    alergiobat=null;
                }
            });

            alergiobat.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        alergiobat.dispose();
                    }
                }
            });
            alergiobat.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            alergiobat.setLocationRelativeTo(internalFrame1);
        }
        if (alergiobat == null) return;
        if (alergiobat.isVisible()) {
            alergiobat.toFront();
            return;
        }
        alergiobat.Jenis.setSelectedIndex(2);
        alergiobat.setVisible(true);
    }//GEN-LAST:event_BtnAlergiObatActionPerformed

    private void BtnTenagaMedisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTenagaMedisActionPerformed
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke Satu Sehat masih berjalan. Silahkan tunggu sampai selesai..!!");
            return;
        }
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new PCareCekReferensiDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){
                        KdTenagaMedis.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                        NmTenagaMedis.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),2).toString());
                        IDDokter.setText("");
                        String nikdokter=Sequel.cariIsi("select pegawai.no_ktp from pegawai inner join maping_dokter_pcare on maping_dokter_pcare.kd_dokter=pegawai.nik where pegawai.no_ktp<>'' and maping_dokter_pcare.kd_dokter_pcare=?",KdTenagaMedis.getText());
                        if(!nikdokter.equals("")){
                            IDDokter.setText(cekViaSatuSehat.tampilIDParktisi(nikdokter));
                        }
                    }
                    BtnTenagaMedis.requestFocus();
                    dokter=null;
                }
            });

            dokter.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        dokter.dispose();
                    }
                }
            });
            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }
        if (dokter == null) return;
        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnTenagaMedisActionPerformed

    private void BtnDiagnosa1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDiagnosa1ActionPerformed
        if (penyakit1 == null || !penyakit1.isDisplayable()) {
            penyakit1=new PCareCekReferensiPenyakit(null,false);
            penyakit1.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penyakit1.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penyakit1.getTable().getSelectedRow()!= -1){
                        KdDiagnosa1.setText(penyakit1.getTable().getValueAt(penyakit1.getTable().getSelectedRow(),1).toString());
                        NmDiagnosa1.setText(penyakit1.getTable().getValueAt(penyakit1.getTable().getSelectedRow(),2).toString());
                        statusdiagnosa1=penyakit1.getTable().getValueAt(penyakit1.getTable().getSelectedRow(),3).toString();
                        emptDiagnosa();
                    }
                    BtnDiagnosa1.requestFocus();
                    penyakit1=null;
                }
            });

            penyakit1.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penyakit1.dispose();
                    }
                }
            });
            penyakit1.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penyakit1.setLocationRelativeTo(internalFrame1);
        }
        if (penyakit1 == null) return;
        if (penyakit1.isVisible()) {
            penyakit1.toFront();
            return;
        }
        penyakit1.setVisible(true);
    }//GEN-LAST:event_BtnDiagnosa1ActionPerformed

    private void BtnDiagnosa2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDiagnosa2ActionPerformed
        if (penyakit2 == null || !penyakit2.isDisplayable()) {
            penyakit2=new PCareCekReferensiPenyakit(null,false);
            penyakit2.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penyakit2.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penyakit2.getTable().getSelectedRow()!= -1){
                        KdDiagnosa2.setText(penyakit2.getTable().getValueAt(penyakit2.getTable().getSelectedRow(),1).toString());
                        NmDiagnosa2.setText(penyakit2.getTable().getValueAt(penyakit2.getTable().getSelectedRow(),2).toString());
                        statusdiagnosa2=penyakit2.getTable().getValueAt(penyakit2.getTable().getSelectedRow(),3).toString();
                    }
                    BtnDiagnosa2.requestFocus();
                    penyakit2=null;
                }
            });

            penyakit2.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penyakit2.dispose();
                    }
                }
            });
            penyakit2.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penyakit2.setLocationRelativeTo(internalFrame1);
        }
        if (penyakit2 == null) return;
        if (penyakit2.isVisible()) {
            penyakit2.toFront();
            return;
        }
        penyakit2.setVisible(true);
    }//GEN-LAST:event_BtnDiagnosa2ActionPerformed

    private void BtnDiagnosa3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDiagnosa3ActionPerformed
        if (penyakit3 == null || !penyakit3.isDisplayable()) {
            penyakit3=new PCareCekReferensiPenyakit(null,false);
            penyakit3.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penyakit3.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penyakit3.getTable().getSelectedRow()!= -1){
                        KdDiagnosa3.setText(penyakit3.getTable().getValueAt(penyakit3.getTable().getSelectedRow(),1).toString());
                        NmDiagnosa3.setText(penyakit3.getTable().getValueAt(penyakit3.getTable().getSelectedRow(),2).toString());
                        statusdiagnosa3=penyakit3.getTable().getValueAt(penyakit3.getTable().getSelectedRow(),3).toString();
                    }
                    BtnDiagnosa3.requestFocus();
                    penyakit3=null;
                }
            });

            penyakit3.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penyakit3.dispose();
                    }
                }
            });
            penyakit3.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penyakit3.setLocationRelativeTo(internalFrame1);
        }
        if (penyakit3 == null) return;
        if (penyakit3.isVisible()) {
            penyakit3.toFront();
            return;
        }
        penyakit3.setVisible(true);
    }//GEN-LAST:event_BtnDiagnosa3ActionPerformed

    private void BtnTACCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTACCActionPerformed
        if (tacc == null || !tacc.isDisplayable()) {
            tacc=new PCareCekReferensiTACC(null,false);
            tacc.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            tacc.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(tacc.getTable().getSelectedRow()!= -1){
                        KdTACC.setText(tacc.getTable().getValueAt(tacc.getTable().getSelectedRow(),0).toString());
                        NmTACC.setText(tacc.getTable().getValueAt(tacc.getTable().getSelectedRow(),1).toString());
                        AlasanTACC.setText(tacc.getTable().getValueAt(tacc.getTable().getSelectedRow(),2).toString());
                    }
                    BtnTACC.requestFocus();
                    tacc=null;
                }
            });

            tacc.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        tacc.dispose();
                    }
                }
            });
            tacc.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            tacc.setLocationRelativeTo(internalFrame1);
        }
        if (tacc == null) return;
        if (tacc.isVisible()) {
            tacc.toFront();
            return;
        }
        tacc.setVisible(true);
    }//GEN-LAST:event_BtnTACCActionPerformed

    private void BtnSubSpesialisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSubSpesialisActionPerformed
        if (subspesialis == null || !subspesialis.isDisplayable()) {
            subspesialis=new PCareCekReferensiSubspesialis(null,false);
            subspesialis.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            subspesialis.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(subspesialis.getTable().getSelectedRow()!= -1){
                        KdSubSpesialis.setText(subspesialis.getTable().getValueAt(subspesialis.getTable().getSelectedRow(),1).toString());
                        NmSubSpesialis.setText(subspesialis.getTable().getValueAt(subspesialis.getTable().getSelectedRow(),2).toString());
                        emptFaskes();
                    }
                    BtnSubSpesialis.requestFocus();
                    subspesialis=null;
                }
            });

            subspesialis.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        subspesialis.dispose();
                    }
                }
            });
            subspesialis.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            subspesialis.setLocationRelativeTo(internalFrame1);
        }
        if (subspesialis == null) return;
        if (subspesialis.isVisible()) {
            subspesialis.toFront();
            return;
        }
        subspesialis.setVisible(true);
    }//GEN-LAST:event_BtnSubSpesialisActionPerformed

    private void BtnSaranaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSaranaActionPerformed
        if (sarana == null || !sarana.isDisplayable()) {
            sarana=new PCareCekReferensiSarana(null,false);
            sarana.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            sarana.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(sarana.getTable().getSelectedRow()!= -1){
                        KdSarana.setText(sarana.getTable().getValueAt(sarana.getTable().getSelectedRow(),1).toString());
                        NmSarana.setText(sarana.getTable().getValueAt(sarana.getTable().getSelectedRow(),2).toString());
                        emptFaskes();
                    }
                    BtnSarana.requestFocus();
                    sarana=null;
                }
            });

            sarana.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        sarana.dispose();
                    }
                }
            });
            sarana.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            sarana.setLocationRelativeTo(internalFrame1);
        }
        if (sarana == null) return;
        if (sarana.isVisible()) {
            sarana.toFront();
            return;
        }
        sarana.setVisible(true);
    }//GEN-LAST:event_BtnSaranaActionPerformed

    private void BtnKelompokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKelompokActionPerformed
        if(KdDiagnosa1.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa1,"Diagnosa 1");
            return;
        }
        if (kelompok == null || !kelompok.isDisplayable()) {
            kelompok=new PCareCekReferensiKelompokLayananSisrute(null,false);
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
        kelompok.setDiagnosa(KdDiagnosa1.getText());
        kelompok.setVisible(true);
    }//GEN-LAST:event_BtnKelompokActionPerformed

    private void BtnKriteriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKriteriaActionPerformed
        if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(KdDiagnosa1.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa1,"Diagnosa 1");
        }else{
            runBackground(() ->tampilKriteria());
        }
    }//GEN-LAST:event_BtnKriteriaActionPerformed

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
            prosedur=new PCareCekReferensiProsedurSisrute(null,false);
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

    private void PropinsiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_PropinsiItemStateChanged
        if(evt.getStateChange()==java.awt.event.ItemEvent.SELECTED){
            tampilKabupaten();
        }
    }//GEN-LAST:event_PropinsiItemStateChanged

    private void BtnFaskesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFaskesActionPerformed
        if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(KdDiagnosa1.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa1,"Diagnosa 1");
        }else if(KdSubSpesialis.getText().trim().equals("")){
            Valid.textKosong(BtnSubSpesialis,"Subspesialis");
        }else if(cekKriteria()==true){
            runBackground(() ->tampilFaskes());
        }
    }//GEN-LAST:event_BtnFaskesActionPerformed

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

    private void KeluhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluhanKeyPressed
        Valid.pindah(evt,TCari,Sistole);
    }//GEN-LAST:event_KeluhanKeyPressed

    private void SistoleKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SistoleKeyPressed
        Valid.pindah(evt,Keluhan,Diastole);
    }//GEN-LAST:event_SistoleKeyPressed

    private void DiastoleKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiastoleKeyPressed
        Valid.pindah(evt,Sistole,BeratBadan);
    }//GEN-LAST:event_DiastoleKeyPressed

    private void BeratBadanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BeratBadanKeyPressed
        Valid.pindah(evt,Diastole,TinggiBadan);
    }//GEN-LAST:event_BeratBadanKeyPressed

    private void TinggiBadanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TinggiBadanKeyPressed
        Valid.pindah(evt,BeratBadan,LingkarPerut);
    }//GEN-LAST:event_TinggiBadanKeyPressed

    private void LingkarPerutKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_LingkarPerutKeyPressed
        Valid.pindah(evt,TinggiBadan,Respiratory);
    }//GEN-LAST:event_LingkarPerutKeyPressed

    private void RespiratoryKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RespiratoryKeyPressed
        Valid.pindah(evt,LingkarPerut,Heartrate);
    }//GEN-LAST:event_RespiratoryKeyPressed

    private void HeartrateKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HeartrateKeyPressed
        Valid.pindah(evt,Respiratory,TSuhu);
    }//GEN-LAST:event_HeartrateKeyPressed

    private void TSuhuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TSuhuKeyPressed
        Valid.pindah(evt,Heartrate,BtnKesadaran);
    }//GEN-LAST:event_TSuhuKeyPressed

    private void BtnKesadaranKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKesadaranKeyPressed
        Valid.pindah(evt,TSuhu,BtnPrognosa);
    }//GEN-LAST:event_BtnKesadaranKeyPressed

    private void BtnPrognosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrognosaKeyPressed
        Valid.pindah(evt,BtnKesadaran,BtnAlergiMakanan);
    }//GEN-LAST:event_BtnPrognosaKeyPressed

    private void BtnAlergiMakananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAlergiMakananKeyPressed
        Valid.pindah(evt,BtnPrognosa,BtnAlergiUdara);
    }//GEN-LAST:event_BtnAlergiMakananKeyPressed

    private void BtnAlergiUdaraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAlergiUdaraKeyPressed
        Valid.pindah(evt,BtnAlergiMakanan,BtnAlergiObat);
    }//GEN-LAST:event_BtnAlergiUdaraKeyPressed

    private void BtnAlergiObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAlergiObatKeyPressed
        Valid.pindah(evt,BtnAlergiUdara,TanggalPulang);
    }//GEN-LAST:event_BtnAlergiObatKeyPressed

    private void TanggalPulangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalPulangKeyPressed
        Valid.pindah(evt,BtnAlergiObat,BtnTenagaMedis);
    }//GEN-LAST:event_TanggalPulangKeyPressed

    private void BtnTenagaMedisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTenagaMedisKeyPressed
        Valid.pindah(evt,TanggalPulang,BtnDiagnosa1);
    }//GEN-LAST:event_BtnTenagaMedisKeyPressed

    private void BtnDiagnosa1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDiagnosa1KeyPressed
        Valid.pindah(evt,BtnTenagaMedis,BtnDiagnosa2);
    }//GEN-LAST:event_BtnDiagnosa1KeyPressed

    private void BtnDiagnosa2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDiagnosa2KeyPressed
        Valid.pindah(evt,BtnDiagnosa1,BtnDiagnosa3);
    }//GEN-LAST:event_BtnDiagnosa2KeyPressed

    private void BtnDiagnosa3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDiagnosa3KeyPressed
        Valid.pindah(evt,BtnDiagnosa2,TerapiObat);
    }//GEN-LAST:event_BtnDiagnosa3KeyPressed

    private void TerapiObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TerapiObatKeyPressed
        Valid.pindah(evt,BtnDiagnosa3,TerapiNonObat);
    }//GEN-LAST:event_TerapiObatKeyPressed

    private void TerapiNonObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TerapiNonObatKeyPressed
        Valid.pindah(evt,TerapiObat,BMHP);
    }//GEN-LAST:event_TerapiNonObatKeyPressed

    private void BMHPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BMHPKeyPressed
        Valid.pindah(evt,TerapiNonObat,BtnTACC);
    }//GEN-LAST:event_BMHPKeyPressed

    private void BtnTACCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTACCKeyPressed
        Valid.pindah(evt,BMHP,AlasanTACC);
    }//GEN-LAST:event_BtnTACCKeyPressed

    private void AlasanTACCKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlasanTACCKeyPressed
        Valid.pindah(evt,BtnTACC,BtnSubSpesialis);
    }//GEN-LAST:event_AlasanTACCKeyPressed

    private void BtnSubSpesialisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSubSpesialisKeyPressed
        Valid.pindah(evt,AlasanTACC,BtnSarana);
    }//GEN-LAST:event_BtnSubSpesialisKeyPressed

    private void BtnSaranaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSaranaKeyPressed
        Valid.pindah(evt,BtnSubSpesialis,BtnKelompok);
    }//GEN-LAST:event_BtnSaranaKeyPressed

    private void BtnKelompokKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKelompokKeyPressed
        Valid.pindah(evt,BtnSarana,TanggalEstRujuk);
    }//GEN-LAST:event_BtnKelompokKeyPressed

    private void TanggalEstRujukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalEstRujukKeyPressed
        Valid.pindah(evt,BtnKelompok,BtnKriteria);
    }//GEN-LAST:event_TanggalEstRujukKeyPressed

    private void BtnKriteriaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKriteriaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKriteriaActionPerformed(null);
        }else{
            Valid.pindah(evt,TanggalEstRujuk,BtnProsedur);
        }
    }//GEN-LAST:event_BtnKriteriaKeyPressed

    private void BtnProsedurKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnProsedurKeyPressed
        Valid.pindah(evt,BtnKriteria,Propinsi);
    }//GEN-LAST:event_BtnProsedurKeyPressed

    private void PropinsiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PropinsiKeyPressed
        Valid.pindah(evt,BtnProsedur,Kabupaten);
    }//GEN-LAST:event_PropinsiKeyPressed

    private void KabupatenKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KabupatenKeyPressed
        Valid.pindah(evt,Propinsi,BtnFaskes);
    }//GEN-LAST:event_KabupatenKeyPressed

    private void BtnFaskesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnFaskesKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnFaskesActionPerformed(null);
        }else{
            Valid.pindah(evt,Kabupaten,Keterangan);
        }
    }//GEN-LAST:event_BtnFaskesKeyPressed

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        Valid.pindah(evt,BtnFaskes,Instruksi);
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
            PCareRujukanKompetensi dialog = new PCareRujukanKompetensi(new javax.swing.JFrame(), true);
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
    private widget.TextBox AlasanTACC;
    private widget.TextBox BMHP;
    private widget.TextBox BeratBadan;
    private widget.Button BtnAlergiMakanan;
    private widget.Button BtnAlergiObat;
    private widget.Button BtnAlergiUdara;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDiagnosa1;
    private widget.Button BtnDiagnosa2;
    private widget.Button BtnDiagnosa3;
    private widget.Button BtnEdit;
    private widget.Button BtnFaskes;
    private widget.Button BtnHapus;
    private widget.Button BtnKelompok;
    private widget.Button BtnKeluar;
    private widget.Button BtnKesadaran;
    private widget.Button BtnKriteria;
    private widget.Button BtnPrint;
    private widget.Button BtnPrognosa;
    private widget.Button BtnProsedur;
    private widget.Button BtnSarana;
    private widget.Button BtnSimpan;
    private widget.Button BtnSubSpesialis;
    private widget.Button BtnTACC;
    private widget.Button BtnTenagaMedis;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox Diastole;
    private widget.PanelBiasa FormInput;
    private widget.TextBox Heartrate;
    private widget.TextBox IDDokter;
    private widget.TextBox IDEncounter;
    private widget.TextBox IDPasien;
    private widget.TextBox Instruksi;
    private widget.ComboBox Kabupaten;
    private widget.TextBox KdAlergiMakanan;
    private widget.TextBox KdAlergiObat;
    private widget.TextBox KdAlergiUdara;
    private widget.TextBox KdDiagnosa1;
    private widget.TextBox KdDiagnosa2;
    private widget.TextBox KdDiagnosa3;
    private widget.TextBox KdKelompok;
    private widget.TextBox KdPoliTujuan;
    private widget.TextBox KdPpkRujukan;
    private widget.TextBox KdPpkSatuSehat;
    private widget.TextBox KdPrognosa;
    private widget.TextBox KdSadar;
    private widget.TextBox KdSarana;
    private widget.TextBox KdSubSpesialis;
    private widget.TextBox KdTACC;
    private widget.TextBox KdTenagaMedis;
    private widget.TextBox Keluhan;
    private widget.TextBox Keterangan;
    private widget.Label LCount;
    private widget.TextBox LingkarPerut;
    private widget.editorpane LoadHTML;
    private widget.MenuItem MnResumeKlinis;
    private widget.MenuItem MnSuratRujukan;
    private widget.TextBox NmAlergiMakanan;
    private widget.TextBox NmAlergiObat;
    private widget.TextBox NmAlergiUdara;
    private widget.TextBox NmDiagnosa1;
    private widget.TextBox NmDiagnosa2;
    private widget.TextBox NmDiagnosa3;
    private widget.TextBox NmKelompok;
    private widget.TextBox NmPoliTujuan;
    private widget.TextBox NmPpkRujukan;
    private widget.TextBox NmPrognosa;
    private widget.TextBox NmSadar;
    private widget.TextBox NmSarana;
    private widget.TextBox NmSubSpesialis;
    private widget.TextBox NmTACC;
    private widget.TextBox NmTenagaMedis;
    private widget.TextBox NoKartu;
    private widget.ComboBox Propinsi;
    private widget.TextBox Respiratory;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane ScrollFaskes;
    private widget.ScrollPane ScrollKriteria;
    private widget.TextBox Sistole;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.TextBox TSuhu;
    private widget.TabPane TabRawat;
    private widget.Tanggal TanggalEstRujuk;
    private widget.Tanggal TanggalPulang;
    private widget.TextBox TerapiNonObat;
    private widget.TextBox TerapiObat;
    private widget.TextBox TglDaftar;
    private widget.TextBox TinggiBadan;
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
    private widget.Label jLabel28;
    private widget.Label jLabel29;
    private widget.Label jLabel2;
    private widget.Label jLabel30;
    private widget.Label jLabel31;
    private widget.Label jLabel32;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel3;
    private widget.Label jLabel40;
    private widget.Label jLabel41;
    private widget.Label jLabel42;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel47;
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
                    "select pcare_rujuk_subspesialis.no_rawat,pcare_rujuk_subspesialis.noKunjungan,pcare_rujuk_kompetensi.no_rujukan_satusehat,pcare_rujuk_subspesialis.no_rkm_medis,pcare_rujuk_subspesialis.nm_pasien,pcare_rujuk_subspesialis.noKartu,"+
                    "pcare_rujuk_subspesialis.tglPulang,pcare_rujuk_subspesialis.tglEstRujuk,pcare_rujuk_subspesialis.kdPPK,pcare_rujuk_subspesialis.nmPPK,pcare_rujuk_subspesialis.kdDiag1,pcare_rujuk_subspesialis.nmDiag1,"+
                    "pcare_rujuk_subspesialis.kdSubSpesialis,pcare_rujuk_subspesialis.nmSubSpesialis,pcare_rujuk_kompetensi.nm_kelompok_layanan,pcare_rujuk_subspesialis.nmDokter,"+
                    "pcare_rujuk_kompetensi.keterangan,pcare_rujuk_kompetensi.id_servicerequest from pcare_rujuk_kompetensi inner join pcare_rujuk_subspesialis "+
                    "on pcare_rujuk_subspesialis.no_rawat=pcare_rujuk_kompetensi.no_rawat where pcare_rujuk_subspesialis.tglPulang between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (pcare_rujuk_subspesialis.no_rawat like ? or pcare_rujuk_subspesialis.noKunjungan like ? or pcare_rujuk_kompetensi.no_rujukan_satusehat like ? or "+
                    "pcare_rujuk_subspesialis.no_rkm_medis like ? or pcare_rujuk_subspesialis.nm_pasien like ? or pcare_rujuk_subspesialis.noKartu like ? or pcare_rujuk_subspesialis.nmPPK like ? or "+
                    "pcare_rujuk_subspesialis.kdDiag1 like ? or pcare_rujuk_subspesialis.nmDiag1 like ? or pcare_rujuk_subspesialis.nmSubSpesialis like ?) ")+
                    "order by pcare_rujuk_subspesialis.tglPulang,pcare_rujuk_subspesialis.no_rawat");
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
                        rs.getString("no_rawat"),rs.getString("noKunjungan"),rs.getString("no_rujukan_satusehat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("noKartu"),
                        rs.getString("tglPulang"),rs.getString("tglEstRujuk"),rs.getString("kdPPK"),rs.getString("nmPPK"),rs.getString("kdDiag1"),rs.getString("nmDiag1"),
                        rs.getString("kdSubSpesialis"),rs.getString("nmSubSpesialis"),rs.getString("nm_kelompok_layanan"),rs.getString("nmDokter"),rs.getString("keterangan"),rs.getString("id_servicerequest")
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
            String diagnosa=KdDiagnosa1.getText();
            headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIPCARE());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
            headers.add("X-Timestamp",utc);
            headers.add("X-Signature",api.getHmac(utc));
            headers.add("X-Authorization","Basic "+Base64.encodeBase64String(otorisasi.getBytes()));
            headers.add("user_key",koneksiDB.USERKEYAPIPCARE());
            URL = link+"/Sisrute/GetKriteriaRujukan";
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
                if(!diagnosa.equals(KdDiagnosa1.getText())){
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
                JOptionPane.showMessageDialog(null,"Koneksi ke server PCare terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"Kriteria rujukan gagal diambil dari server PCare...!");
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
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIPCARE());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
            headers.add("X-Timestamp",utc);
            headers.add("X-Signature",api.getHmac(utc));
            headers.add("X-Authorization","Basic "+Base64.encodeBase64String(otorisasi.getBytes()));
            headers.add("user_key",koneksiDB.USERKEYAPIPCARE());
            URL = link+"/Sisrute/GetFaskesRujukan";
            requestJson ="{" +
                            "\"kodeFaskesSatuSehat\": \""+koneksiDB.IDSATUSEHAT()+"\"," +
                            "\"kodeSubSpesialis\": \""+KdSubSpesialis.getText()+"\"," +
                            "\"kodeSarana\": \""+KdSarana.getText()+"\"," +
                            "\"kodeDiagnosa\": \""+KdDiagnosa1.getText()+"\"," +
                            (KdKelompok.getText().equals("")?"":"\"IdKelompokLayanan\": "+KdKelompok.getText()+",") +
                            "\"estimasiRujuk\": \""+TanggalEstRujuk.getSelectedItem()+"\"," +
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
                JOptionPane.showMessageDialog(null,"Koneksi ke server PCare terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"PPK Rujukan gagal diambil dari server PCare...!");
            }
        }
    }

    private boolean cekData() {
        if(ceksukses==true){
            JOptionPane.showMessageDialog(null,"Maaf, proses ke server PCare masih berjalan. Silahkan tunggu sampai selesai..!!");
            return false;
        }
        if(TNoRw.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(NoKartu.getText().trim().equals("")){
            Valid.textKosong(NoKartu,"No.Kartu");
        }else if(NmPoliTujuan.getText().trim().equals("")){
            Valid.textKosong(NmPoliTujuan,"Poli");
        }else if(Keluhan.getText().trim().equals("")){
            Valid.textKosong(Keluhan,"Keluhan");
        }else if(Sistole.getText().trim().equals("")||Sistole.getText().trim().equals("0")||Sistole.getText().trim().equals("-")){
            Valid.textKosong(Sistole,"Sistole");
        }else if(Diastole.getText().trim().equals("")||Diastole.getText().trim().equals("0")||Diastole.getText().trim().equals("-")){
            Valid.textKosong(Diastole,"Diastole");
        }else if(BeratBadan.getText().trim().equals("")||BeratBadan.getText().trim().equals("0")||BeratBadan.getText().trim().equals("-")){
            Valid.textKosong(BeratBadan,"Berat Badan");
        }else if(TinggiBadan.getText().trim().equals("")||TinggiBadan.getText().trim().equals("0")||TinggiBadan.getText().trim().equals("-")){
            Valid.textKosong(TinggiBadan,"Tinggi Badan");
        }else if(LingkarPerut.getText().trim().equals("")||LingkarPerut.getText().trim().equals("0")||LingkarPerut.getText().trim().equals("-")){
            Valid.textKosong(LingkarPerut,"Lingkar Perut");
        }else if(Respiratory.getText().trim().equals("")||Respiratory.getText().trim().equals("0")||Respiratory.getText().trim().equals("-")){
            Valid.textKosong(Respiratory,"Respiratory Rate");
        }else if(Heartrate.getText().trim().equals("")||Heartrate.getText().trim().equals("0")||Heartrate.getText().trim().equals("-")){
            Valid.textKosong(Heartrate,"Heart Rate");
        }else if(TSuhu.getText().trim().equals("")||TSuhu.getText().trim().equals("0")||TSuhu.getText().trim().equals("-")){
            Valid.textKosong(TSuhu,"Suhu");
        }else if(KdSadar.getText().trim().equals("")){
            Valid.textKosong(BtnKesadaran,"Kesadaran");
        }else if(KdPrognosa.getText().trim().equals("")){
            Valid.textKosong(BtnPrognosa,"Prognosa");
        }else if(KdAlergiMakanan.getText().trim().equals("")){
            Valid.textKosong(BtnAlergiMakanan,"Alergi Makanan");
        }else if(KdAlergiUdara.getText().trim().equals("")){
            Valid.textKosong(BtnAlergiUdara,"Alergi Udara");
        }else if(KdAlergiObat.getText().trim().equals("")){
            Valid.textKosong(BtnAlergiObat,"Alergi Obat");
        }else if(KdTenagaMedis.getText().trim().equals("")){
            Valid.textKosong(BtnTenagaMedis,"Tenaga Medis");
        }else if(IDDokter.getText().trim().equals("")){
            Valid.textKosong(IDDokter,"ID Dokter Satu Sehat");
        }else if(IDEncounter.getText().trim().equals("")){
            Valid.textKosong(IDEncounter,"ID Encounter Satu Sehat");
        }else if(IDPasien.getText().trim().equals("")){
            Valid.textKosong(IDPasien,"ID Pasien Satu Sehat");
        }else if(KdDiagnosa1.getText().trim().equals("")){
            Valid.textKosong(BtnDiagnosa1,"Diagnosa 1");
        }else if((statusdiagnosa1.equals("true")||statusdiagnosa2.equals("true")||statusdiagnosa3.equals("true"))&&(KdTACC.getText().trim().equals("")||KdTACC.getText().trim().equals("-1"))){
            JOptionPane.showMessageDialog(null,"Diagnosa non spesialistik harus ada alasan TACC");
            BtnTACC.requestFocus();
        }else if(KdSubSpesialis.getText().trim().equals("")||NmSubSpesialis.getText().trim().equals("")){
            Valid.textKosong(BtnSubSpesialis,"Subspesialis");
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
        return IDEncounter.getText()+"|"+KdDiagnosa1.getText()+"|"+KdKelompok.getText()+"|"+KdSubSpesialis.getText()+"|"+KdSarana.getText()+"|"+TanggalEstRujuk.getSelectedItem()+"|"+getKriteria()+"|"+Propinsi.getSelectedItem()+"|"+Kabupaten.getSelectedItem();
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

    private boolean simpan() {
        boolean hasil=false;
        if(!nokunjungan.equals("")){
            hasil=Sequel.menyimpantf2("pcare_rujuk_subspesialis","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",50,new String[]{
                TNoRw.getText(),nokunjungan,Valid.SetTgl(TglDaftar.getText()),TNoRM.getText(),TPasien.getText(),
                NoKartu.getText(),KdPoliTujuan.getText(),NmPoliTujuan.getText(),BridgingLogAPI.teks(Keluhan.getText(),400),KdSadar.getText(),
                NmSadar.getText(),Sistole.getText(),Diastole.getText(),BeratBadan.getText(),TinggiBadan.getText(),
                Respiratory.getText(),Heartrate.getText(),LingkarPerut.getText(),BridgingLogAPI.teks(TerapiObat.getText(),2000),"4",
                "Rujuk Lanjut",Valid.SetTgl(TanggalPulang.getSelectedItem()+""),KdTenagaMedis.getText(),BridgingLogAPI.teks(NmTenagaMedis.getText(),50),KdDiagnosa1.getText(),
                BridgingLogAPI.teks(NmDiagnosa1.getText(),400),KdDiagnosa2.getText(),BridgingLogAPI.teks(NmDiagnosa2.getText(),400),KdDiagnosa3.getText(),BridgingLogAPI.teks(NmDiagnosa3.getText(),400),
                Valid.SetTgl(TanggalEstRujuk.getSelectedItem()+""),KdPpkRujukan.getText(),BridgingLogAPI.teks(NmPpkRujukan.getText(),100),KdSubSpesialis.getText(),BridgingLogAPI.teks(NmSubSpesialis.getText(),50),
                KdSarana.getText(),BridgingLogAPI.teks(NmSarana.getText(),50),KdTACC.getText(),NmTACC.getText(),BridgingLogAPI.teks(AlasanTACC.getText(),400),
                KdAlergiMakanan.getText(),NmAlergiMakanan.getText(),KdAlergiUdara.getText(),NmAlergiUdara.getText(),KdAlergiObat.getText(),
                NmAlergiObat.getText(),KdPrognosa.getText(),NmPrognosa.getText(),BridgingLogAPI.teks(TerapiNonObat.getText(),2000),BridgingLogAPI.teks(BMHP.getText(),2000)
            });
        }
        if(hasil==true){
            hasil=Sequel.menyimpantf2("pcare_rujuk_kompetensi","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Rujukan Kompetensi",20,new String[]{
                TNoRw.getText(),response.path("noRujukanSatuSehat").asText().replaceAll("null",""),response.path("serviceRequestId").asText().replaceAll("null",""),idkriteria,idfaskes,
                KdKelompok.getText(),NmKelompok.getText(),koneksiDB.IDSATUSEHAT(),KdPpkSatuSehat.getText(),IDPasien.getText(),IDDokter.getText(),IDEncounter.getText(),
                BridgingLogAPI.teks(Instruksi.getText(),500),BridgingLogAPI.teks(Keterangan.getText(),500),getKode(Propinsi),getNama(Propinsi),getKode(Kabupaten),getNama(Kabupaten),BridgingLogAPI.teks(alamattujuan,250),BridgingLogAPI.teks(stratatujuan,20)
            });
        }
        if(hasil==true){
            for(i=0;i<tbKriteria.getRowCount();i++){
                String dipilih=tbKriteria.getValueAt(i,0).toString(),linkid=tbKriteria.getValueAt(i,1).toString(),pertanyaan=tbKriteria.getValueAt(i,2).toString(),tipe=tbKriteria.getValueAt(i,3).toString(),prosedur=tbKriteria.getValueAt(i,4).toString();
                if(dipilih.equals("false")){
                    prosedur="";
                }
                if(Sequel.menyimpantf2("pcare_rujuk_kompetensi_kriteria","?,?,?,?,?,?","Kriteria Rujukan",6,new String[]{
                        TNoRw.getText(),linkid,BridgingLogAPI.teks(pertanyaan,200),tipe,
                        dipilih,prosedur.trim()
                    })==false){
                    hasil=false;
                }
            }
        }
        return hasil;
    }

    private void simpandiagnosa() {
        Sequel.menyimpan3("penyakit","?,?,?,?,?,?,'1','Y','0','0'","Penyakit",6,new String[]{KdDiagnosa1.getText(),NmDiagnosa1.getText(),NmDiagnosa1.getText(),"-","-","Tidak Menular"});
        if(Sequel.cariInteger(
                "select count(diagnosa_pasien.kd_penyakit) from diagnosa_pasien "+
                "inner join reg_periksa inner join pasien on "+
                "diagnosa_pasien.no_rawat=reg_periksa.no_rawat and "+
                "reg_periksa.no_rkm_medis=pasien.no_rkm_medis where "+
                "pasien.no_rkm_medis='"+TNoRM.getText()+"' and diagnosa_pasien.kd_penyakit='"+KdDiagnosa1.getText()+"'")>0){
            Sequel.menyimpan2("diagnosa_pasien","?,?,?,?,?","Penyakit",5,new String[]{TNoRw.getText(),KdDiagnosa1.getText(),"Ralan","1","Lama"});
        }else{
            Sequel.menyimpan2("diagnosa_pasien","?,?,?,?,?","Penyakit",5,new String[]{TNoRw.getText(),KdDiagnosa1.getText(),"Ralan","1","Baru"});
        }

        if(!NmDiagnosa2.getText().equals("")){
            Sequel.menyimpan3("penyakit","?,?,?,?,?,?,'1','Y','0','0'","Penyakit",6,new String[]{KdDiagnosa2.getText(),NmDiagnosa2.getText(),NmDiagnosa2.getText(),"-","-","Tidak Menular"});
            if(Sequel.cariInteger(
                    "select count(diagnosa_pasien.kd_penyakit) from diagnosa_pasien "+
                    "inner join reg_periksa inner join pasien on "+
                    "diagnosa_pasien.no_rawat=reg_periksa.no_rawat and "+
                    "reg_periksa.no_rkm_medis=pasien.no_rkm_medis where "+
                    "pasien.no_rkm_medis='"+TNoRM.getText()+"' and diagnosa_pasien.kd_penyakit='"+KdDiagnosa2.getText()+"'")>0){
                Sequel.menyimpan2("diagnosa_pasien","?,?,?,?,?","Penyakit",5,new String[]{TNoRw.getText(),KdDiagnosa2.getText(),"Ralan","2","Lama"});
            }else{
                Sequel.menyimpan2("diagnosa_pasien","?,?,?,?,?","Penyakit",5,new String[]{TNoRw.getText(),KdDiagnosa2.getText(),"Ralan","2","Baru"});
            }
        }

        if(!NmDiagnosa3.getText().equals("")){
            Sequel.menyimpan3("penyakit","?,?,?,?,?,?,'1','Y','0','0'","Penyakit",6,new String[]{KdDiagnosa3.getText(),NmDiagnosa3.getText(),NmDiagnosa3.getText(),"-","-","Tidak Menular"});
            if(Sequel.cariInteger(
                    "select count(diagnosa_pasien.kd_penyakit) from diagnosa_pasien "+
                    "inner join reg_periksa inner join pasien on "+
                    "diagnosa_pasien.no_rawat=reg_periksa.no_rawat and "+
                    "reg_periksa.no_rkm_medis=pasien.no_rkm_medis where "+
                    "pasien.no_rkm_medis='"+TNoRM.getText()+"' and diagnosa_pasien.kd_penyakit='"+KdDiagnosa3.getText()+"'")>0){
                Sequel.menyimpan2("diagnosa_pasien","?,?,?,?,?","Penyakit",5,new String[]{TNoRw.getText(),KdDiagnosa3.getText(),"Ralan","3","Lama"});
            }else{
                Sequel.menyimpan2("diagnosa_pasien","?,?,?,?,?","Penyakit",5,new String[]{TNoRw.getText(),KdDiagnosa3.getText(),"Ralan","3","Baru"});
            }
        }
    }

    private void hapus() {
        try {
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            requestJson="";
            ps=koneksi.prepareStatement(
                    "select pcare_rujuk_kompetensi.kd_faskes_perujuk,pcare_rujuk_kompetensi.kd_faskes_tujuan,pcare_rujuk_kompetensi.id_pasien,pcare_rujuk_kompetensi.id_dokter,pcare_rujuk_kompetensi.id_encounter,"+
                    "pcare_rujuk_kompetensi.instruksi_pasien,pcare_rujuk_kompetensi.keterangan from pcare_rujuk_kompetensi where pcare_rujuk_kompetensi.no_rawat=?");
            try {
                ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                rs=ps.executeQuery();
                if(rs.next()){
                    requestJson ="{" +
                                    "\"noKunjungan\": \""+tbObat.getValueAt(tbObat.getSelectedRow(),1).toString()+"\"," +
                                    "\"satuSehatRujukan\": {" +
                                        "\"kodeFaskesSatuSehat\": \""+rs.getString("kd_faskes_perujuk")+"\"," +
                                        "\"idPasienSatuSehat\": \""+rs.getString("id_pasien")+"\"," +
                                        "\"kdppkSatuSehatTujuanRujukan\": \""+rs.getString("kd_faskes_tujuan")+"\"," +
                                        "\"kdDokterSatuSehat\": \""+rs.getString("id_dokter")+"\"," +
                                        "\"encounter\": {" +
                                            "\"reference\": \""+rs.getString("id_encounter")+"\"" +
                                        "}," +
                                        "\"patientInstruction\": \""+Valid.teksJson(rs.getString("instruksi_pasien"))+"\"," +
                                        "\"keteranganRujukan\": \""+Valid.teksJson(rs.getString("keterangan"))+"\"" +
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

            if(!requestJson.equals("")){
                headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add("X-Cons-ID",koneksiDB.CONSIDAPIPCARE());
                utc=String.valueOf(api.GetUTCdatetimeAsString());
                headers.add("X-Timestamp",utc);
                headers.add("X-Signature",api.getHmac(utc));
                headers.add("X-Authorization","Basic "+Base64.encodeBase64String(otorisasi.getBytes()));
                headers.add("user_key",koneksiDB.USERKEYAPIPCARE());
                URL = link+"/Sisrute/deleteKunjungan";
                System.out.println("URL : "+URL);
                System.out.println("JSON : "+requestJson);
                requestEntity = new HttpEntity(requestJson,headers);
                root = api.kirim(HttpMethod.DELETE,URL,requestEntity,utc);
                nameNode = root.path("metaData");
                System.out.println("code : "+nameNode.path("code").asText());
                System.out.println("message : "+nameNode.path("message").asText());
                if(nameNode.path("code").asText().equals("200")){
                    Sequel.meghapus("pcare_rujuk_subspesialis","no_rawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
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
                JOptionPane.showMessageDialog(null,"Koneksi ke server PCare terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"Rujukan gagal dihapus di server PCare...!");
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }

    private void tampilResume(String norawat) {
        String alasan="";
        try {
            ps=koneksi.prepareStatement(
                    "select concat(pcare_rujuk_kompetensi_kriteria.kriteria,if(pcare_rujuk_kompetensi_kriteria.kode_prosedur='','',concat(' : ',pcare_rujuk_kompetensi_kriteria.kode_prosedur,' ',ifnull(icd9.deskripsi_panjang,'')))) as kriteria from pcare_rujuk_kompetensi_kriteria "+
                    "left join icd9 on icd9.kode=pcare_rujuk_kompetensi_kriteria.kode_prosedur where pcare_rujuk_kompetensi_kriteria.no_rawat=? and pcare_rujuk_kompetensi_kriteria.dipilih='true'");
            try {
                ps.setString(1,norawat);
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
                    "select pcare_rujuk_subspesialis.noKunjungan as no_sep,pcare_rujuk_subspesialis.no_rawat,date_format(pcare_rujuk_subspesialis.tglPulang,'%d-%m-%Y') as tanggal,pcare_rujuk_subspesialis.kdPPK as kodetujuan,"+
                    "pcare_rujuk_subspesialis.nmPPK as namatujuan,'Ralan' as status,pcare_rujuk_subspesialis.kdDiag1 as kodediagnosa,pcare_rujuk_subspesialis.nmDiag1 as namadiagnosa,"+
                    "pcare_rujuk_kompetensi.no_rujukan_satusehat,pcare_rujuk_kompetensi.alamat_tujuan,reg_periksa.kd_dokter "+
                    "from pcare_rujuk_kompetensi inner join pcare_rujuk_subspesialis on pcare_rujuk_subspesialis.no_rawat=pcare_rujuk_kompetensi.no_rawat "+
                    "inner join reg_periksa on reg_periksa.no_rawat=pcare_rujuk_kompetensi.no_rawat where pcare_rujuk_kompetensi.no_rawat=?");
            try {
                ps.setString(1,norawat);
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
        nokunjunganlama="";
        statusdiagnosa1="";
        statusdiagnosa2="";
        statusdiagnosa3="";
        try {
            ps=koneksi.prepareStatement(
                    "select pcare_rujuk_subspesialis.no_rawat,pcare_rujuk_subspesialis.noKunjungan,pcare_rujuk_subspesialis.tglDaftar,pcare_rujuk_subspesialis.no_rkm_medis,pcare_rujuk_subspesialis.nm_pasien,pcare_rujuk_subspesialis.noKartu,pcare_rujuk_subspesialis.kdPoli,"+
                    "pcare_rujuk_subspesialis.nmPoli,pcare_rujuk_subspesialis.keluhan,pcare_rujuk_subspesialis.kdSadar,pcare_rujuk_subspesialis.nmSadar,pcare_rujuk_subspesialis.sistole,pcare_rujuk_subspesialis.diastole,pcare_rujuk_subspesialis.beratBadan,"+
                    "pcare_rujuk_subspesialis.tinggiBadan,pcare_rujuk_subspesialis.respRate,pcare_rujuk_subspesialis.heartRate,pcare_rujuk_subspesialis.lingkarPerut,pcare_rujuk_subspesialis.terapi,pcare_rujuk_subspesialis.tglPulang,pcare_rujuk_subspesialis.kdDokter,"+
                    "pcare_rujuk_subspesialis.nmDokter,pcare_rujuk_subspesialis.kdDiag1,pcare_rujuk_subspesialis.nmDiag1,pcare_rujuk_subspesialis.kdDiag2,pcare_rujuk_subspesialis.nmDiag2,pcare_rujuk_subspesialis.kdDiag3,pcare_rujuk_subspesialis.nmDiag3,"+
                    "pcare_rujuk_subspesialis.tglEstRujuk,pcare_rujuk_subspesialis.kdPPK,pcare_rujuk_subspesialis.nmPPK,pcare_rujuk_subspesialis.kdSubSpesialis,pcare_rujuk_subspesialis.nmSubSpesialis,pcare_rujuk_subspesialis.kdSarana,pcare_rujuk_subspesialis.nmSarana,"+
                    "pcare_rujuk_subspesialis.kdTACC,pcare_rujuk_subspesialis.nmTACC,pcare_rujuk_subspesialis.alasanTACC,pcare_rujuk_subspesialis.KdAlergiMakanan,pcare_rujuk_subspesialis.NmAlergiMakanan,pcare_rujuk_subspesialis.KdAlergiUdara,pcare_rujuk_subspesialis.NmAlergiUdara,"+
                    "pcare_rujuk_subspesialis.KdAlergiObat,pcare_rujuk_subspesialis.NmAlergiObat,pcare_rujuk_subspesialis.KdPrognosa,pcare_rujuk_subspesialis.NmPrognosa,pcare_rujuk_subspesialis.terapi_non_obat,pcare_rujuk_subspesialis.bmhp,pcare_rujuk_kompetensi.id_kriteria,"+
                    "pcare_rujuk_kompetensi.id_faskes,pcare_rujuk_kompetensi.kd_kelompok_layanan,pcare_rujuk_kompetensi.nm_kelompok_layanan,pcare_rujuk_kompetensi.kd_faskes_tujuan,pcare_rujuk_kompetensi.id_pasien,pcare_rujuk_kompetensi.id_dokter,pcare_rujuk_kompetensi.id_encounter,"+
                    "pcare_rujuk_kompetensi.instruksi_pasien,pcare_rujuk_kompetensi.keterangan,pcare_rujuk_kompetensi.kd_prop,pcare_rujuk_kompetensi.nm_prop,pcare_rujuk_kompetensi.kd_kab,pcare_rujuk_kompetensi.nm_kab,pcare_rujuk_kompetensi.alamat_tujuan,"+
                    "pcare_rujuk_kompetensi.strata_tujuan "+
                    "from pcare_rujuk_kompetensi inner join pcare_rujuk_subspesialis on pcare_rujuk_subspesialis.no_rawat=pcare_rujuk_kompetensi.no_rawat where pcare_rujuk_kompetensi.no_rawat=?");
            try {
                ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                rs=ps.executeQuery();
                if(rs.next()){
                    nokunjunganlama=rs.getString("noKunjungan");
                    TNoRw.setText(rs.getString("no_rawat"));
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    NoKartu.setText(rs.getString("noKartu"));
                    KdPoliTujuan.setText(rs.getString("kdPoli"));
                    NmPoliTujuan.setText(rs.getString("nmPoli"));
                    Keluhan.setText(rs.getString("keluhan"));
                    KdSadar.setText(rs.getString("kdSadar"));
                    NmSadar.setText(rs.getString("nmSadar"));
                    Sistole.setText(rs.getString("sistole"));
                    Diastole.setText(rs.getString("diastole"));
                    BeratBadan.setText(rs.getString("beratBadan"));
                    TinggiBadan.setText(rs.getString("tinggiBadan"));
                    Respiratory.setText(rs.getString("respRate"));
                    Heartrate.setText(rs.getString("heartRate"));
                    LingkarPerut.setText(rs.getString("lingkarPerut"));
                    TerapiObat.setText(rs.getString("terapi"));
                    KdTenagaMedis.setText(rs.getString("kdDokter"));
                    NmTenagaMedis.setText(rs.getString("nmDokter"));
                    KdDiagnosa1.setText(rs.getString("kdDiag1"));
                    NmDiagnosa1.setText(rs.getString("nmDiag1"));
                    KdDiagnosa2.setText(rs.getString("kdDiag2"));
                    NmDiagnosa2.setText(rs.getString("nmDiag2"));
                    KdDiagnosa3.setText(rs.getString("kdDiag3"));
                    NmDiagnosa3.setText(rs.getString("nmDiag3"));
                    KdSubSpesialis.setText(rs.getString("kdSubSpesialis"));
                    NmSubSpesialis.setText(rs.getString("nmSubSpesialis"));
                    KdSarana.setText(rs.getString("kdSarana"));
                    NmSarana.setText(rs.getString("nmSarana"));
                    KdTACC.setText(rs.getString("kdTACC"));
                    NmTACC.setText(rs.getString("nmTACC"));
                    AlasanTACC.setText(rs.getString("alasanTACC"));
                    KdAlergiMakanan.setText(rs.getString("KdAlergiMakanan"));
                    NmAlergiMakanan.setText(rs.getString("NmAlergiMakanan"));
                    KdAlergiUdara.setText(rs.getString("KdAlergiUdara"));
                    NmAlergiUdara.setText(rs.getString("NmAlergiUdara"));
                    KdAlergiObat.setText(rs.getString("KdAlergiObat"));
                    NmAlergiObat.setText(rs.getString("NmAlergiObat"));
                    KdPrognosa.setText(rs.getString("KdPrognosa"));
                    NmPrognosa.setText(rs.getString("NmPrognosa"));
                    TerapiNonObat.setText(rs.getString("terapi_non_obat"));
                    BMHP.setText(rs.getString("bmhp"));
                    KdKelompok.setText(rs.getString("kd_kelompok_layanan"));
                    NmKelompok.setText(rs.getString("nm_kelompok_layanan"));
                    IDPasien.setText(rs.getString("id_pasien"));
                    IDDokter.setText(rs.getString("id_dokter"));
                    IDEncounter.setText(rs.getString("id_encounter"));
                    Instruksi.setText(rs.getString("instruksi_pasien"));
                    Keterangan.setText(rs.getString("keterangan"));
                    TglDaftar.setText(Valid.SetTgl3(rs.getString("tglDaftar")));
                    Valid.SetTgl(TanggalPulang,rs.getString("tglPulang"));
                    Valid.SetTgl(TanggalEstRujuk,rs.getString("tglEstRujuk"));
                    idkriteria=rs.getString("id_kriteria");
                    idfaskes=rs.getString("id_faskes");
                    Propinsi.addItem(rs.getString("kd_prop")+" - "+rs.getString("nm_prop"));
                    Kabupaten.removeAllItems();
                    Kabupaten.addItem(rs.getString("kd_kab")+" - "+rs.getString("nm_kab"));
                    KdPpkRujukan.setText(rs.getString("kdPPK"));
                    NmPpkRujukan.setText(rs.getString("nmPPK"));
                    KdPpkSatuSehat.setText(rs.getString("kd_faskes_tujuan"));
                    alamattujuan=rs.getString("alamat_tujuan");
                    stratatujuan=rs.getString("strata_tujuan");
                    tabModeFaskes.addRow(new Object[]{
                        rs.getString("kdPPK"),rs.getString("nmPPK"),stratatujuan,"","","","","","","",alamattujuan,"",rs.getString("kd_faskes_tujuan"),""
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
                    "select pcare_rujuk_kompetensi_kriteria.link_id,pcare_rujuk_kompetensi_kriteria.kriteria,pcare_rujuk_kompetensi_kriteria.tipe,pcare_rujuk_kompetensi_kriteria.dipilih,"+
                    "pcare_rujuk_kompetensi_kriteria.kode_prosedur from pcare_rujuk_kompetensi_kriteria where pcare_rujuk_kompetensi_kriteria.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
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
        TSuhu.setText(Sequel.cariIsi("select pemeriksaan_ralan.suhu_tubuh from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat=? order by pemeriksaan_ralan.tgl_perawatan desc,pemeriksaan_ralan.jam_rawat desc limit 1",TNoRw.getText()));
        pencarianfaskes=getPencarian();
        rujukanlama=KdTenagaMedis.getText()+"|"+KdPpkRujukan.getText()+"|"+Keterangan.getText()+"|"+Instruksi.getText()+"|"+getPencarian();
    }

    private void ganti() {
        try {
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_PLAIN);
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIPCARE());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
            headers.add("X-Timestamp",utc);
            headers.add("X-Signature",api.getHmac(utc));
            headers.add("X-Authorization","Basic "+Base64.encodeBase64String(otorisasi.getBytes()));
            headers.add("user_key",koneksiDB.USERKEYAPIPCARE());
            URL = koneksiDB.URLAPIPCARE()+"/kunjungan/V1";
            requestJson ="{" +
                            "\"noKunjungan\": \""+nokunjunganlama+"\"," +
                            "\"noKartu\": \""+NoKartu.getText()+"\"," +
                            "\"keluhan\": \""+Valid.teksJson(Keluhan.getText())+"\"," +
                            "\"kdSadar\": \""+KdSadar.getText()+"\"," +
                            "\"sistole\": "+Sistole.getText()+"," +
                            "\"diastole\": "+Diastole.getText()+"," +
                            "\"beratBadan\": "+BeratBadan.getText()+"," +
                            "\"tinggiBadan\": "+TinggiBadan.getText()+"," +
                            "\"respRate\": "+Respiratory.getText()+"," +
                            "\"heartRate\": "+Heartrate.getText()+"," +
                            "\"lingkarPerut\": "+LingkarPerut.getText()+"," +
                            "\"kdStatusPulang\": \"4\"," +
                            "\"tglPulang\": \""+TanggalPulang.getSelectedItem()+"\"," +
                            "\"kdDokter\": \""+KdTenagaMedis.getText()+"\"," +
                            "\"kdDiag1\": \""+KdDiagnosa1.getText()+"\"," +
                            "\"kdDiag2\": "+(KdDiagnosa2.getText().equals("")?"null":"\""+KdDiagnosa2.getText()+"\"")+"," +
                            "\"kdDiag3\": "+(KdDiagnosa3.getText().equals("")?"null":"\""+KdDiagnosa3.getText()+"\"")+"," +
                            "\"kdPoliRujukInternal\": null," +
                            "\"rujukLanjut\": {" +
                                "\"tglEstRujuk\": \""+TanggalEstRujuk.getSelectedItem()+"\"," +
                                "\"kdppk\": \""+KdPpkRujukan.getText()+"\"," +
                                "\"subSpesialis\": {" +
                                    "\"kdSubSpesialis1\": \""+KdSubSpesialis.getText()+"\"," +
                                    "\"kdSarana\": "+(KdSarana.getText().equals("")?"null":"\""+KdSarana.getText()+"\"") +
                                "}," +
                                "\"khusus\": null" +
                            "}," +
                            "\"kdTacc\": "+(KdTACC.getText().equals("")?"-1":KdTACC.getText())+"," +
                            "\"alasanTacc\": "+(KdTACC.getText().equals("")||KdTACC.getText().equals("-1")?"null":"\""+Valid.teksJson(AlasanTACC.getText())+"\"")+"," +
                            "\"anamnesa\": \""+Valid.teksJson(Keluhan.getText())+"\"," +
                            "\"alergiMakan\": \""+KdAlergiMakanan.getText()+"\"," +
                            "\"alergiUdara\": \""+KdAlergiUdara.getText()+"\"," +
                            "\"alergiObat\": \""+KdAlergiObat.getText()+"\"," +
                            "\"kdPrognosa\": \""+KdPrognosa.getText()+"\"," +
                            "\"terapiObat\": \""+(TerapiObat.getText().trim().equals("")?"Tidak Ada":Valid.teksJson(TerapiObat.getText()))+"\"," +
                            "\"terapiNonObat\": \""+(TerapiNonObat.getText().trim().equals("")?"Tidak Ada":Valid.teksJson(TerapiNonObat.getText()))+"\"," +
                            "\"bmhp\": \""+(BMHP.getText().trim().equals("")?"Tidak Ada":Valid.teksJson(BMHP.getText()))+"\"," +
                            "\"suhu\": \""+TSuhu.getText()+"\"" +
                         "}";
            System.out.println("URL : "+URL);
            System.out.println("JSON : "+requestJson);
            requestEntity = new HttpEntity(requestJson,headers);
            root = api.kirim(HttpMethod.PUT,URL,requestEntity,utc);
            nameNode = root.path("metaData");
            System.out.println("code : "+nameNode.path("code").asText());
            System.out.println("message : "+nameNode.path("message").asText());
            if(nameNode.path("code").asText().equals("200")){
                if(Sequel.mengedittf("pcare_rujuk_subspesialis","no_rawat=?","keluhan=?,kdSadar=?,nmSadar=?,sistole=?,diastole=?,beratBadan=?,tinggiBadan=?,respRate=?,heartRate=?,lingkarPerut=?,terapi=?,tglPulang=?,kdDiag2=?,nmDiag2=?,kdDiag3=?,nmDiag3=?,"+
                        "kdTACC=?,nmTACC=?,alasanTACC=?,KdAlergiMakanan=?,NmAlergiMakanan=?,KdAlergiUdara=?,NmAlergiUdara=?,KdAlergiObat=?,NmAlergiObat=?,KdPrognosa=?,NmPrognosa=?,terapi_non_obat=?,bmhp=?",30,new String[]{
                        BridgingLogAPI.teks(Keluhan.getText(),400),KdSadar.getText(),NmSadar.getText(),Sistole.getText(),Diastole.getText(),BeratBadan.getText(),TinggiBadan.getText(),Respiratory.getText(),
                        Heartrate.getText(),LingkarPerut.getText(),BridgingLogAPI.teks(TerapiObat.getText(),2000),Valid.SetTgl(TanggalPulang.getSelectedItem()+""),KdDiagnosa2.getText(),
                        BridgingLogAPI.teks(NmDiagnosa2.getText(),400),KdDiagnosa3.getText(),BridgingLogAPI.teks(NmDiagnosa3.getText(),400),KdTACC.getText(),NmTACC.getText(),BridgingLogAPI.teks(AlasanTACC.getText(),400),
                        KdAlergiMakanan.getText(),NmAlergiMakanan.getText(),KdAlergiUdara.getText(),NmAlergiUdara.getText(),KdAlergiObat.getText(),NmAlergiObat.getText(),KdPrognosa.getText(),NmPrognosa.getText(),
                        BridgingLogAPI.teks(TerapiNonObat.getText(),2000),BridgingLogAPI.teks(BMHP.getText(),2000),TNoRw.getText()
                    })==true){
                    Sequel.mengedit("rujukan_resume_klinis","no_rawat=? and jenis='Rujukan'","tanggal=?",2,new String[]{Valid.SetTgl(TanggalPulang.getSelectedItem()+""),TNoRw.getText()});
                    JOptionPane.showMessageDialog(null,"Kunjungan "+nokunjunganlama+" berhasil diganti..!!");
                    emptTeks();
                    TabRawat.setSelectedIndex(1);
                    runBackground(() ->tampil());
                }else{
                    JOptionPane.showMessageDialog(null,"Kunjungan "+nokunjunganlama+" sudah berubah di server PCare, tetapi gagal diganti di SIMRS.\nSilahkan klik Ganti sekali lagi...!!!!");
                }
            }else{
                JOptionPane.showMessageDialog(null,nameNode.path("message").asText());
            }
        }catch (Exception ex) {
            System.out.println("Notifikasi Bridging : "+ex);
            if(ex.toString().contains("UnknownHostException")){
                JOptionPane.showMessageDialog(null,"Koneksi ke server PCare terputus...!");
            }else{
                JOptionPane.showMessageDialog(null,"Respon dari server PCare tidak bisa dibaca. Silahkan cek dulu di PCare sebelum mengirim ulang...!");
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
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
        nokunjunganlama="";
        rujukanlama="";
        TanggalEstRujuk.setDate(new Date());
        KdSubSpesialis.setText("");
        NmSubSpesialis.setText("");
        KdSarana.setText("");
        NmSarana.setText("");
        KdTACC.setText("");
        NmTACC.setText("");
        AlasanTACC.setText("");
        Keterangan.setText("");
        Instruksi.setText("");
        emptDiagnosa();
        Keluhan.requestFocus();
    }

    private boolean cekKunjungan(String norawat) {
        if(Sequel.cariInteger("select count(pcare_pendaftaran.no_rawat) from pcare_pendaftaran where pcare_pendaftaran.status='Terkirim' and pcare_pendaftaran.no_rawat=?",norawat)==0){
            JOptionPane.showMessageDialog(null,"Maaf, pendaftaran pasien belum terkirim ke PCare...!!!!");
            return false;
        }else if((Sequel.cariInteger("select count(pcare_kunjungan_umum.no_rawat) from pcare_kunjungan_umum where pcare_kunjungan_umum.no_rawat=?",norawat)>0)||
            (Sequel.cariInteger("select count(pcare_rujuk_internal.no_rawat) from pcare_rujuk_internal where pcare_rujuk_internal.no_rawat=?",norawat)>0)||
            (Sequel.cariInteger("select count(pcare_rujuk_khusus.no_rawat) from pcare_rujuk_khusus where pcare_rujuk_khusus.no_rawat=?",norawat)>0)||
            (Sequel.cariInteger("select count(pcare_rujuk_subspesialis.no_rawat) from pcare_rujuk_subspesialis where pcare_rujuk_subspesialis.no_rawat=?",norawat)>0)){
            JOptionPane.showMessageDialog(null,"Maaf, kunjungan pasien sudah pernah dikirim ke PCare...!!!!");
            return false;
        }
        return true;
    }

    public void setPasien(String norawat,String norm,String pasien,String nokartu,String tgldaftar,String kdpoli,String nmpoli) {
        TabRawat.setSelectedIndex(0);
        emptTeks();
        TNoRw.setText(norawat);
        TNoRM.setText(norm);
        TPasien.setText(pasien);
        NoKartu.setText(nokartu);
        TglDaftar.setText(tgldaftar);
        KdPoliTujuan.setText(kdpoli);
        NmPoliTujuan.setText(nmpoli);
        IDEncounter.setText(Sequel.cariIsi("select satu_sehat_encounter.id_encounter from satu_sehat_encounter where satu_sehat_encounter.no_rawat=?",norawat));
        IDPasien.setText("");
        IDDokter.setText("");
        TCari.setText(norawat);
    }

    public void setPemeriksaan(String keluhan,String sistole,String diastole,String berat,String tinggi,String lingkarperut,String respirasi,String nadi,String suhu,String kdsadar,String nmsadar,
            String kdprognosa,String nmprognosa,String kdalergimakanan,String nmalergimakanan,String kdalergiudara,String nmalergiudara,String kdalergiobat,String nmalergiobat) {
        Keluhan.setText(keluhan);
        Sistole.setText(sistole);
        Diastole.setText(diastole);
        BeratBadan.setText(berat);
        TinggiBadan.setText(tinggi);
        LingkarPerut.setText(lingkarperut);
        Respiratory.setText(respirasi);
        Heartrate.setText(nadi);
        TSuhu.setText(suhu);
        KdSadar.setText(kdsadar);
        NmSadar.setText(nmsadar);
        KdPrognosa.setText(kdprognosa);
        NmPrognosa.setText(nmprognosa);
        KdAlergiMakanan.setText(kdalergimakanan);
        NmAlergiMakanan.setText(nmalergimakanan);
        KdAlergiUdara.setText(kdalergiudara);
        NmAlergiUdara.setText(nmalergiudara);
        KdAlergiObat.setText(kdalergiobat);
        NmAlergiObat.setText(nmalergiobat);
    }

    public void setDiagnosa(String kddokter,String nmdokter,String kddiagnosa1,String nmdiagnosa1,String kddiagnosa2,String nmdiagnosa2,String kddiagnosa3,String nmdiagnosa3,
            String terapiobat,String terapinonobat,String bmhp,Date tanggalpulang) {
        KdTenagaMedis.setText(kddokter);
        NmTenagaMedis.setText(nmdokter);
        KdDiagnosa1.setText(kddiagnosa1);
        NmDiagnosa1.setText(nmdiagnosa1);
        KdDiagnosa2.setText(kddiagnosa2);
        NmDiagnosa2.setText(nmdiagnosa2);
        KdDiagnosa3.setText(kddiagnosa3);
        NmDiagnosa3.setText(nmdiagnosa3);
        TerapiObat.setText(terapiobat);
        TerapiNonObat.setText(terapinonobat);
        BMHP.setText(bmhp);
        TanggalPulang.setDate(tanggalpulang);
        statusdiagnosa1="";
        statusdiagnosa2="";
        statusdiagnosa3="";
        String nikpasien=Sequel.cariIsi("select pasien.no_ktp from pasien where pasien.no_ktp<>'' and pasien.no_rkm_medis=?",TNoRM.getText());
        String nikdokter=Sequel.cariIsi("select pegawai.no_ktp from pegawai inner join maping_dokter_pcare on maping_dokter_pcare.kd_dokter=pegawai.nik where pegawai.no_ktp<>'' and maping_dokter_pcare.kd_dokter_pcare=?",KdTenagaMedis.getText());
        runBackground(() ->{
            if(!nikpasien.equals("")){
                IDPasien.setText(cekViaSatuSehat.tampilIDPasien(nikpasien));
            }
            if(!nikdokter.equals("")){
                IDDokter.setText(cekViaSatuSehat.tampilIDParktisi(nikdokter));
            }
        });
        if(cekKunjungan(TNoRw.getText())==true){
            if(IDEncounter.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, Encounter Satu Sehat pasien ini belum terkirim. Silahkan kirim dulu melalui menu Kirim Encounter Satu Sehat...!!!!");
            }
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getbridging_pcare_daftar());
        BtnHapus.setEnabled(akses.getbridging_pcare_daftar());
        BtnEdit.setEnabled(akses.getbridging_pcare_daftar());
        BtnPrint.setEnabled(akses.getbridging_pcare_daftar());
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
