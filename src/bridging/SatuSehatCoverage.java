/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package bridging;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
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
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.HttpClientErrorException;
import simrskhanza.DlgCariPasien;

/**
 *
 * @author dosen
 */
public final class SatuSehatCoverage extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private SatuSehatMapingPenjab penjab;
    private DlgCariPasien pasien;
    private ApiSatuSehat api=new ApiSatuSehat();
    private SatuSehatCekNIK cekViaSatuSehat=new SatuSehatCekNIK();
    private ObjectMapper mapper=new ObjectMapper();
    private HttpHeaders headers;
    private HttpEntity requestEntity;
    private JsonNode root;
    private String link="",json="",idpasien="";

    /** Creates new form SatuSehatCoverage
     * @param parent
     * @param modal */
    public SatuSehatCoverage(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.RM","Nama Pasien","No.KTP","Kode Bayar","Jenis/Cara Bayar","ID Organisasi","ID Coverage","No.Peserta","Status"}){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbCoverage.setModel(tabMode);

        tbCoverage.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbCoverage.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = tbCoverage.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(70);
            }else if(i==1){
                column.setPreferredWidth(190);
            }else if(i==2){
                column.setPreferredWidth(110);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(100);
            }else if(i==6){
                column.setPreferredWidth(240);
            }else if(i==7){
                column.setPreferredWidth(105);
            }else if(i==8){
                column.setPreferredWidth(90);
            }
        }
        tbCoverage.setDefaultRenderer(Object.class, new WarnaTable());

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));

        ChkInput.setSelected(false);
        isForm();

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

        try {
            link=koneksiDB.URLFHIRSATUSEHAT();
        } catch (Exception e) {
            System.out.println("Notif : "+e);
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
        tbCoverage = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        FormInput = new widget.PanelBiasa();
        jLabel5 = new widget.Label();
        NoRM = new widget.TextBox();
        NmPasien = new widget.TextBox();
        BtnPasien = new widget.Button();
        jLabel9 = new widget.Label();
        NoKTP = new widget.TextBox();
        jLabel10 = new widget.Label();
        IdPasien = new widget.TextBox();
        jLabel11 = new widget.Label();
        KdPj = new widget.TextBox();
        NmPj = new widget.TextBox();
        BtnPenjab = new widget.Button();
        jLabel12 = new widget.Label();
        IdOrg = new widget.TextBox();
        BtnCek = new widget.Button();
        jLabel13 = new widget.Label();
        IdCoverage = new widget.TextBox();
        jLabel14 = new widget.Label();
        NoPeserta = new widget.TextBox();
        jLabel15 = new widget.Label();
        Status = new widget.TextBox();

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

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Coverage/Kepesertaan Pasien Satu Sehat ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbCoverage.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbCoverage.setName("tbCoverage"); // NOI18N
        tbCoverage.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbCoverageMouseClicked(evt);
            }
        });
        tbCoverage.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbCoverageKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbCoverage);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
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

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(450, 23));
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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(75, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(LCount);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(660, 125));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 104));
        FormInput.setLayout(null);

        jLabel5.setText("Pasien :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 10, 79, 23);

        NoRM.setEditable(false);
        NoRM.setHighlighter(null);
        NoRM.setName("NoRM"); // NOI18N
        FormInput.add(NoRM);
        NoRM.setBounds(83, 10, 70, 23);

        NmPasien.setEditable(false);
        NmPasien.setHighlighter(null);
        NmPasien.setName("NmPasien"); // NOI18N
        FormInput.add(NmPasien);
        NmPasien.setBounds(155, 10, 175, 23);

        BtnPasien.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPasien.setMnemonic('1');
        BtnPasien.setToolTipText("Alt+1");
        BtnPasien.setName("BtnPasien"); // NOI18N
        BtnPasien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPasienActionPerformed(evt);
            }
        });
        BtnPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPasienKeyPressed(evt);
            }
        });
        FormInput.add(BtnPasien);
        BtnPasien.setBounds(332, 10, 28, 23);

        jLabel9.setText("No.KTP :");
        jLabel9.setName("jLabel9"); // NOI18N
        FormInput.add(jLabel9);
        jLabel9.setBounds(360, 10, 90, 23);

        NoKTP.setEditable(false);
        NoKTP.setHighlighter(null);
        NoKTP.setName("NoKTP"); // NOI18N
        FormInput.add(NoKTP);
        NoKTP.setBounds(454, 10, 112, 23);

        jLabel10.setText("ID Pasien :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(566, 10, 62, 23);

        IdPasien.setEditable(false);
        IdPasien.setHighlighter(null);
        IdPasien.setName("IdPasien"); // NOI18N
        FormInput.add(IdPasien);
        IdPasien.setBounds(632, 10, 98, 23);

        jLabel11.setText("Jenis Bayar :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(0, 40, 79, 23);

        KdPj.setEditable(false);
        KdPj.setHighlighter(null);
        KdPj.setName("KdPj"); // NOI18N
        FormInput.add(KdPj);
        KdPj.setBounds(83, 40, 70, 23);

        NmPj.setEditable(false);
        NmPj.setHighlighter(null);
        NmPj.setName("NmPj"); // NOI18N
        FormInput.add(NmPj);
        NmPj.setBounds(155, 40, 175, 23);

        BtnPenjab.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPenjab.setMnemonic('2');
        BtnPenjab.setToolTipText("Alt+2");
        BtnPenjab.setName("BtnPenjab"); // NOI18N
        BtnPenjab.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPenjabActionPerformed(evt);
            }
        });
        BtnPenjab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPenjabKeyPressed(evt);
            }
        });
        FormInput.add(BtnPenjab);
        BtnPenjab.setBounds(332, 40, 28, 23);

        jLabel12.setText("ID Organisasi :");
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(360, 40, 90, 23);

        IdOrg.setEditable(false);
        IdOrg.setHighlighter(null);
        IdOrg.setName("IdOrg"); // NOI18N
        FormInput.add(IdOrg);
        IdOrg.setBounds(454, 40, 276, 23);

        BtnCek.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/refresh.png"))); // NOI18N
        BtnCek.setMnemonic('C');
        BtnCek.setToolTipText("Cek Coverage Alt+C");
        BtnCek.setName("BtnCek"); // NOI18N
        BtnCek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCekActionPerformed(evt);
            }
        });
        BtnCek.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCekKeyPressed(evt);
            }
        });
        FormInput.add(BtnCek);
        BtnCek.setBounds(332, 70, 28, 23);

        jLabel13.setText("ID Coverage :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(0, 70, 79, 23);

        IdCoverage.setEditable(false);
        IdCoverage.setHighlighter(null);
        IdCoverage.setName("IdCoverage"); // NOI18N
        FormInput.add(IdCoverage);
        IdCoverage.setBounds(83, 70, 247, 23);

        jLabel14.setText("No.Peserta :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(360, 70, 90, 23);

        NoPeserta.setEditable(false);
        NoPeserta.setHighlighter(null);
        NoPeserta.setName("NoPeserta"); // NOI18N
        FormInput.add(NoPeserta);
        NoPeserta.setBounds(454, 70, 112, 23);

        jLabel15.setText("Status :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(566, 70, 62, 23);

        Status.setEditable(false);
        Status.setHighlighter(null);
        Status.setName("Status"); // NOI18N
        FormInput.add(Status);
        Status.setBounds(632, 70, 98, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPasienActionPerformed
        if (pasien == null || !pasien.isDisplayable()) {
            pasien=new DlgCariPasien(null,false);
            pasien.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pasien.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pasien.getTable().getSelectedRow()!= -1){
                        NoRM.setText(pasien.getTable().getValueAt(pasien.getTable().getSelectedRow(),0).toString());
                        NmPasien.setText(pasien.getTable().getValueAt(pasien.getTable().getSelectedRow(),1).toString());
                        NoKTP.setText((String) pasien.getTable().getValueAt(pasien.getTable().getSelectedRow(),2));
                        IdPasien.setText("");
                        IdCoverage.setText("");
                        NoPeserta.setText("");
                        Status.setText("");
                    }
                    BtnPenjab.requestFocus();
                    pasien=null;
                }
            });

            pasien.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        pasien.dispose();
                    }
                }
            });
            pasien.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            pasien.setLocationRelativeTo(internalFrame1);
        }

        if (!pasien.isVisible()) {
            pasien.emptTeks();
            pasien.isCek();
        }

        if (pasien.isVisible()) {
            pasien.toFront();
        }else{
            pasien.setVisible(true);
        }
    }//GEN-LAST:event_BtnPasienActionPerformed

    private void BtnPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPasienKeyPressed
        Valid.pindah(evt,TCari,BtnPenjab);
    }//GEN-LAST:event_BtnPasienKeyPressed

    private void BtnPenjabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPenjabActionPerformed
        if (penjab == null || !penjab.isDisplayable()) {
            penjab=new SatuSehatMapingPenjab(null,false);
            penjab.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penjab.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penjab.getTable().getSelectedRow()!= -1){
                        KdPj.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),0).toString());
                        NmPj.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),1).toString());
                        IdOrg.setText(penjab.getTable().getValueAt(penjab.getTable().getSelectedRow(),2).toString());
                        IdPasien.setText("");
                        IdCoverage.setText("");
                        NoPeserta.setText("");
                        Status.setText("");
                    }
                    BtnCek.requestFocus();
                    penjab=null;
                }
            });

            penjab.getTable().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penjab.dispose();
                    }
                }
            });
            penjab.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            penjab.setLocationRelativeTo(internalFrame1);
        }

        if (!penjab.isVisible()) {
            penjab.isCek();
        }

        if (penjab.isVisible()) {
            penjab.toFront();
        }else{
            penjab.setVisible(true);
        }
    }//GEN-LAST:event_BtnPenjabActionPerformed

    private void BtnPenjabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPenjabKeyPressed
        Valid.pindah(evt,BtnPasien,BtnCek);
    }//GEN-LAST:event_BtnPenjabKeyPressed

    private void BtnCekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCekActionPerformed
        if(NoRM.getText().trim().equals("")||NmPasien.getText().trim().equals("")){
            Valid.textKosong(BtnPasien,"Pasien");
        }else if(KdPj.getText().trim().equals("")||NmPj.getText().trim().equals("")){
            Valid.textKosong(BtnPenjab,"Jenis Bayar");
        }else if(NoKTP.getText().trim().equals("")||NoKTP.getText().trim().equals("-")){
            JOptionPane.showMessageDialog(null,"Maaf, No.KTP pasien masih kosong. Silahkan lengkapi dulu di data pasien...!!!");
            BtnPasien.requestFocus();
        }else if(IdOrg.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Jenis Bayar "+NmPj.getText()+" belum ada di Mapping Jenis Bayar Satu Sehat...!!!");
            BtnPenjab.requestFocus();
        }else{
            runBackground(() ->cekCoverage(NoRM.getText(),NoKTP.getText().trim(),KdPj.getText(),IdOrg.getText().trim()));
        }
    }//GEN-LAST:event_BtnCekActionPerformed

    private void BtnCekKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCekKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCekActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnPenjab,BtnSimpan);
        }
    }//GEN-LAST:event_BtnCekKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(NoRM.getText().trim().equals("")||NmPasien.getText().trim().equals("")){
            Valid.textKosong(BtnPasien,"Pasien");
        }else if(KdPj.getText().trim().equals("")||NmPj.getText().trim().equals("")){
            Valid.textKosong(BtnPenjab,"Jenis Bayar");
        }else if(IdCoverage.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, ID Coverage masih kosong. Silahkan klik Cek Coverage dulu...!!!");
            BtnCek.requestFocus();
        }else{
            if(Sequel.menyimpantf("satu_sehat_coverage","?,?,?,?,?","Pasien & Jenis Bayar",5,new String[]{
                    NoRM.getText(),KdPj.getText(),IdCoverage.getText(),NoPeserta.getText(),Status.getText()
                })==true){
                tabMode.addRow(new Object[]{
                    NoRM.getText(),NmPasien.getText(),NoKTP.getText(),KdPj.getText(),NmPj.getText(),IdOrg.getText(),IdCoverage.getText(),NoPeserta.getText(),Status.getText()
                });
                emptTeks();
                LCount.setText(""+tabMode.getRowCount());
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{Valid.pindah(evt,BtnCek, BtnBatal);}
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbCoverage.getSelectedRow()>-1){
            if(Sequel.meghapustf("satu_sehat_coverage","no_rkm_medis","kd_pj",tbCoverage.getValueAt(tbCoverage.getSelectedRow(),0).toString(),tbCoverage.getValueAt(tbCoverage.getSelectedRow(),3).toString())==true){
                tabMode.removeRow(tbCoverage.getSelectedRow());
                emptTeks();
                LCount.setText(""+tabMode.getRowCount());
            }
        }else{
            JOptionPane.showMessageDialog(null,"Maaf, Gagal menghapus. Pilih dulu data yang mau dihapus.\nKlik data pada table untuk memilih...!!!!");
            tbCoverage.requestFocus();
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(NoRM.getText().trim().equals("")||NmPasien.getText().trim().equals("")){
            Valid.textKosong(BtnPasien,"Pasien");
        }else if(KdPj.getText().trim().equals("")||NmPj.getText().trim().equals("")){
            Valid.textKosong(BtnPenjab,"Jenis Bayar");
        }else if(IdCoverage.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, ID Coverage masih kosong. Silahkan klik Cek Coverage dulu...!!!");
            BtnCek.requestFocus();
        }else{
            if(tbCoverage.getSelectedRow()>-1){
                if(Sequel.mengedittf("satu_sehat_coverage","no_rkm_medis=? and kd_pj=?","no_rkm_medis=?,kd_pj=?,id_coverage=?,no_peserta=?,status=?",7,new String[]{
                        NoRM.getText(),KdPj.getText(),IdCoverage.getText(),NoPeserta.getText(),Status.getText(),
                        tbCoverage.getValueAt(tbCoverage.getSelectedRow(),0).toString(),tbCoverage.getValueAt(tbCoverage.getSelectedRow(),3).toString()
                    })==true){
                    tabMode.setValueAt(NoRM.getText(),tbCoverage.getSelectedRow(),0);
                    tabMode.setValueAt(NmPasien.getText(),tbCoverage.getSelectedRow(),1);
                    tabMode.setValueAt(NoKTP.getText(),tbCoverage.getSelectedRow(),2);
                    tabMode.setValueAt(KdPj.getText(),tbCoverage.getSelectedRow(),3);
                    tabMode.setValueAt(NmPj.getText(),tbCoverage.getSelectedRow(),4);
                    tabMode.setValueAt(IdOrg.getText(),tbCoverage.getSelectedRow(),5);
                    tabMode.setValueAt(IdCoverage.getText(),tbCoverage.getSelectedRow(),6);
                    tabMode.setValueAt(NoPeserta.getText(),tbCoverage.getSelectedRow(),7);
                    tabMode.setValueAt(Status.getText(),tbCoverage.getSelectedRow(),8);
                    emptTeks();
                }
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu data yang mau diganti dengan menklik data pada table...!!!");
                tbCoverage.requestFocus();
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnAll,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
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

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append("<tr class='isi2'>").
                                        append("<td valign='top' colspan='9' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA COVERAGE/KEPESERTAAN PASIEN SATU SEHAT KEMENKES<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.KTP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis/Cara Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Organisasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Coverage</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Peserta</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,8).toString()).append("</td>").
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

                        f = new File("DataCoverageSatuSehatKemenkes.html");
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
                                        append("<td valign='top' colspan='9' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA COVERAGE/KEPESERTAAN PASIEN SATU SEHAT KEMENKES<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.KTP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis/Cara Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Organisasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Coverage</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Peserta</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,8).toString()).append("</td>").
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

                        f = new File("DataCoverageSatuSehatKemenkes.wps");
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
                                        append("<td valign='top' colspan='9' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA COVERAGE/KEPESERTAAN PASIEN SATU SEHAT KEMENKES<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.KTP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kode Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis/Cara Bayar</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Organisasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>ID Coverage</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Peserta</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,7).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbCoverage.getValueAt(i,8).toString()).append("</td>").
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

                        f = new File("DataCoverageSatuSehatKemenkes.xls");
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
                            "\"No.RM\";\"Nama Pasien\";\"No.KTP\";\"Kode Bayar\";\"Jenis/Cara Bayar\";\"ID Organisasi\";\"ID Coverage\";\"No.Peserta\";\"Status\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbCoverage.getValueAt(i,0).toString()).append("\";\"").append(tbCoverage.getValueAt(i,1).toString()).append("\";\"").append(tbCoverage.getValueAt(i,2).toString()).append("\";\"").append(tbCoverage.getValueAt(i,3).toString()).append("\";\"").append(tbCoverage.getValueAt(i,4).toString()).append("\";\"").append(tbCoverage.getValueAt(i,5).toString()).append("\";\"").append(tbCoverage.getValueAt(i,6).toString()).append("\";\"").append(tbCoverage.getValueAt(i,7).toString()).append("\";\"").append(tbCoverage.getValueAt(i,8).toString()).append("\"\n");
                        }
                        f = new File("DataCoverageSatuSehatKemenkes.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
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
            Valid.pindah(evt, BtnEdit, BtnAll);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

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
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            runBackground(() ->tampil());
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbCoverageMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbCoverageMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbCoverageMouseClicked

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

    private void tbCoverageKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbCoverageKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbCoverageKeyReleased

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SatuSehatCoverage dialog = new SatuSehatCoverage(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCek;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPasien;
    private widget.Button BtnPenjab;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.PanelBiasa FormInput;
    private widget.TextBox IdCoverage;
    private widget.TextBox IdOrg;
    private widget.TextBox IdPasien;
    private widget.TextBox KdPj;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox NmPasien;
    private widget.TextBox NmPj;
    private widget.TextBox NoKTP;
    private widget.TextBox NoPeserta;
    private widget.TextBox NoRM;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.TextBox Status;
    private widget.TextBox TCari;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel9;
    private javax.swing.JPanel jPanel3;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.Table tbCoverage;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                   "select satu_sehat_coverage.no_rkm_medis,pasien.nm_pasien,pasien.no_ktp,satu_sehat_coverage.kd_pj,penjab.png_jawab,satu_sehat_mapping_penjab.id_organization,"+
                   "satu_sehat_coverage.id_coverage,satu_sehat_coverage.no_peserta,satu_sehat_coverage.status from satu_sehat_coverage "+
                   "inner join pasien on satu_sehat_coverage.no_rkm_medis=pasien.no_rkm_medis inner join penjab on satu_sehat_coverage.kd_pj=penjab.kd_pj "+
                   "inner join satu_sehat_mapping_penjab on satu_sehat_coverage.kd_pj=satu_sehat_mapping_penjab.kd_pj "+(TCari.getText().trim().equals("")?"":
                   "where satu_sehat_coverage.no_rkm_medis like ? or pasien.nm_pasien like ? or pasien.no_ktp like ? or penjab.png_jawab like ? or "+
                   "satu_sehat_coverage.id_coverage like ? or satu_sehat_coverage.no_peserta like ? or satu_sehat_coverage.status like ? ")+"order by pasien.nm_pasien"
            );
            try {
                if(!TCari.getText().trim().equals("")){
                    ps.setString(1,"%"+TCari.getText().trim()+"%");
                    ps.setString(2,"%"+TCari.getText().trim()+"%");
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText().trim()+"%");
                    ps.setString(6,"%"+TCari.getText().trim()+"%");
                    ps.setString(7,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getString("no_ktp"),rs.getString("kd_pj"),rs.getString("png_jawab"),
                        rs.getString("id_organization"),rs.getString("id_coverage"),rs.getString("no_peserta"),rs.getString("status")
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

    private void cekCoverage(String norm,String noktp,String kodepj,String idorganization) {
        IdPasien.setText("");
        IdCoverage.setText("");
        NoPeserta.setText("");
        Status.setText("");
        try{
            idpasien=cekViaSatuSehat.tampilIDPasien(noktp);
            if(idpasien.equals("")){
                JOptionPane.showMessageDialog(null,"Maaf, ID Pasien tidak ditemukan di server Satu Sehat. Silahkan cek No.KTP pasien...!!!");
            }else{
                headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add("Authorization", "Bearer "+api.TokenSatuSehat());
                requestEntity = new HttpEntity(headers);
                System.out.println("URL : "+link+"/Coverage?patient="+idpasien+"&identifier=https://sys-ids.kemkes.go.id/insurance-subscriber/"+idorganization+"|");
                json=api.getRest().exchange(link+"/Coverage?patient="+idpasien+"&identifier=https://sys-ids.kemkes.go.id/insurance-subscriber/"+idorganization+"|", HttpMethod.GET, requestEntity, String.class).getBody();
                System.out.println("JSON : "+json);
                root = mapper.readTree(json);
                if(NoRM.getText().equals(norm)&&KdPj.getText().equals(kodepj)){
                    IdPasien.setText(idpasien);
                    for(JsonNode list:root.path("entry")){
                        if(list.path("resource").path("resourceType").asText().equals("Coverage")){
                            IdCoverage.setText(list.path("resource").path("id").asText());
                            NoPeserta.setText(list.path("resource").path("subscriberId").asText());
                            if(NoPeserta.getText().equals("")){
                                NoPeserta.setText(list.path("resource").path("identifier").path(0).path("value").asText());
                            }
                            Status.setText(list.path("resource").path("status").asText());
                            if(Status.getText().equals("active")){
                                break;
                            }
                        }
                    }
                    if(IdCoverage.getText().equals("")){
                        JOptionPane.showMessageDialog(null,"Maaf, Coverage "+NmPj.getText()+" untuk pasien ini belum ada di server Satu Sehat...!!!");
                    }
                }
            }
        }catch(HttpClientErrorException e){
            System.out.println("Notifikasi : "+e.getResponseBodyAsString());
            JOptionPane.showMessageDialog(null,"Maaf, permintaan Coverage ditolak server Satu Sehat : "+e.getStatusCode());
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
            JOptionPane.showMessageDialog(null,"Maaf, gagal mengambil Coverage dari server Satu Sehat...!!!");
        }
        json="";
        root=null;
    }

    private void emptTeks() {
        NoRM.setText("");
        NmPasien.setText("");
        NoKTP.setText("");
        KdPj.setText("");
        NmPj.setText("");
        IdOrg.setText("");
        IdPasien.setText("");
        IdCoverage.setText("");
        NoPeserta.setText("");
        Status.setText("");
        ChkInput.setSelected(true);
        isForm();
        BtnPasien.requestFocus();
    }

    private void getData() {
        if(tbCoverage.getSelectedRow()!= -1){
            IdPasien.setText("");
            NoRM.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),0).toString());
            NmPasien.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),1).toString());
            NoKTP.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),2).toString());
            KdPj.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),3).toString());
            NmPj.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),4).toString());
            IdOrg.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),5).toString());
            IdCoverage.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),6).toString());
            NoPeserta.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),7).toString());
            Status.setText(tbCoverage.getValueAt(tbCoverage.getSelectedRow(),8).toString());
        }
    }

    public void setPasien(String norm,String kodepj) {
        emptTeks();
        NoRM.setText(norm);
        KdPj.setText(kodepj);
        runBackground(() ->tampilPasien());
    }

    private void tampilPasien() {
        try{
            ps=koneksi.prepareStatement("select pasien.nm_pasien,pasien.no_ktp from pasien where pasien.no_rkm_medis=?");
            try {
                ps.setString(1,NoRM.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    NmPasien.setText(rs.getString("nm_pasien"));
                    NoKTP.setText(rs.getString("no_ktp"));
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
                "select penjab.png_jawab,ifnull(satu_sehat_mapping_penjab.id_organization,'') as id_organization from penjab "+
                "left join satu_sehat_mapping_penjab on penjab.kd_pj=satu_sehat_mapping_penjab.kd_pj where penjab.kd_pj=?"
            );
            try {
                ps.setString(1,KdPj.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    NmPj.setText(rs.getString("png_jawab"));
                    IdOrg.setText(rs.getString("id_organization"));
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

        TCari.setText(NoRM.getText());
        tampil();
        for(i=0;i<tabMode.getRowCount();i++){
            if(tabMode.getValueAt(i,0).toString().equals(NoRM.getText())&&tabMode.getValueAt(i,3).toString().equals(KdPj.getText())){
                tbCoverage.setRowSelectionInterval(i,i);
                getData();
                break;
            }
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getsatu_sehat_coverage());
        BtnHapus.setEnabled(akses.getsatu_sehat_coverage());
        BtnCek.setEnabled(akses.getsatu_sehat_coverage());
        BtnEdit.setEnabled(akses.getsatu_sehat_coverage());
        BtnPrint.setEnabled(akses.getsatu_sehat_coverage());
    }

    private void isForm() {
        if (ChkInput.isSelected() == true) {
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH, 125));
            FormInput.setVisible(true);
            ChkInput.setVisible(true);
        } else if (ChkInput.isSelected() == false) {
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH, 20));
            FormInput.setVisible(false);
            ChkInput.setVisible(true);
        }
    }

    public JTable getTable(){
        return tbCoverage;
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
