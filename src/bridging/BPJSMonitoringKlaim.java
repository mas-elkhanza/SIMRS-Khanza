package bridging;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

public class BPJSMonitoringKlaim extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps,pssep;
    private ResultSet rs,rssep;
    private final Properties prop = new Properties();
    private ApiBPJS api=new ApiBPJS();
    private int i=0;
    private String URL="",link="",utc="";
    private HttpHeaders headers;
    private HttpEntity requestEntity;
    private ObjectMapper mapper = new ObjectMapper();
    private JsonNode root;
    private JsonNode nameNode;
    private JsonNode response;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private BPJSCekReferensiFaskes faskes;
    private BPJSCekReferensiPenyakit penyakit;
    private BPJSCekReferensiPoli poli;
   
    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public BPJSMonitoringKlaim(java.awt.Frame parent, boolean modal) {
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

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.SEP","No.Rawat","No.RM","Nama Pasien","Tanggal SEP","Tanggal Rujukan", 
                "No.Rujukan","Kode PPK Rujukan","Nama PPK Rujukan","Kode PPK Pelayanan", 
                "Nama PPK Pelayanan","Jenis Pelayanan","Catatan", "Kode Diagnosa", 
                "Nama Diagnosa", "Kode Poli", "Nama Poli", "Kelas Rawat", "Laka Lantas", 
                "Lokasi Laka Lantas", "User Input","Tgl.Lahir","Peserta",
                "J.Kel","No.Kartu","Tanggal Pulang","Asal Rujukan","Eksekutif",
                "COB","Penjamin","No.Telp","INACBG","Status","No.FPK","Pengajuan",
                "Disetujui","Tarif Gruper","Tarif RS","Topup","Untung/Rugi"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbDokter.setModel(tabMode);

        //tbDokter.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbDokter.getBackground()));
        tbDokter.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbDokter.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 40; i++) {
            TableColumn column = tbDokter.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(125);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(120);
            }else if(i==5){
                column.setPreferredWidth(120);
            }else if(i==6){
                column.setPreferredWidth(110);
            }else if(i==7){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==8){
                column.setPreferredWidth(180);
            }else if(i==9){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==10){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==11){
                column.setPreferredWidth(100);
            }else if(i==12){
                column.setPreferredWidth(180);
            }else if(i==13){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==14){
                column.setPreferredWidth(200);
            }else if(i==15){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==16){
                column.setPreferredWidth(180);
            }else if(i==17){
                column.setPreferredWidth(80);
            }else if(i==20){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==21){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==22){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==23){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==24){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==25){
                column.setPreferredWidth(120);
            }else{
                column.setPreferredWidth(150);
            }
        }
        tbDokter.setDefaultRenderer(Object.class, new WarnaTable());
        
        KdPpkRujukan.setDocument(new batasInput((byte)5).getKata(KdPpkRujukan));
        KdPenyakit.setDocument(new batasInput((byte)25).getKata(KdPenyakit));        
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));    
        
        try {
            try (FileInputStream fisx = new FileInputStream("setting/database.xml")) { prop.loadFromXML(fisx); } 
            link=prop.getProperty("URLAPIBPJS");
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
        internalFrame1 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbDokter = new widget.Table();
        panelisi3 = new widget.panelisi();
        label11 = new widget.Label();
        TglSEP1 = new widget.Tanggal();
        label16 = new widget.Label();
        label13 = new widget.Label();
        KdPpkRujukan = new widget.TextBox();
        KdPenyakit = new widget.TextBox();
        NmPpkRujukan = new widget.TextBox();
        NmPenyakit = new widget.TextBox();
        btnPPKRujukan = new widget.Button();
        btnPenyakit = new widget.Button();
        label12 = new widget.Label();
        TglSEP2 = new widget.Tanggal();
        label14 = new widget.Label();
        KdPoli = new widget.TextBox();
        NmPoli = new widget.TextBox();
        btnPoli = new widget.Button();
        jLabel13 = new widget.Label();
        JenisPelayanan = new widget.ComboBox();
        jLabel15 = new widget.Label();
        Kelas = new widget.ComboBox();
        jLabel14 = new widget.Label();
        Status = new widget.ComboBox();
        panelisi1 = new widget.panelisi();
        label10 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnAll = new widget.Button();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Verifikasi Klaim SEP BPJS ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        tbDokter.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbDokter.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbDokter.setName("tbDokter"); // NOI18N
        scrollPane1.setViewportView(tbDokter);

        internalFrame1.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 103));
        panelisi3.setLayout(null);

        label11.setText("Tgl.SEP :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label11);
        label11.setBounds(0, 10, 70, 23);

        TglSEP1.setDisplayFormat("dd-MM-yyyy");
        TglSEP1.setName("TglSEP1"); // NOI18N
        TglSEP1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglSEP1KeyPressed(evt);
            }
        });
        panelisi3.add(TglSEP1);
        TglSEP1.setBounds(73, 10, 110, 23);

        label16.setText("PPK Rujukan :");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi3.add(label16);
        label16.setBounds(351, 10, 99, 23);

        label13.setText("Diagnosa Awal :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label13);
        label13.setBounds(351, 40, 99, 23);

        KdPpkRujukan.setEditable(false);
        KdPpkRujukan.setName("KdPpkRujukan"); // NOI18N
        KdPpkRujukan.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi3.add(KdPpkRujukan);
        KdPpkRujukan.setBounds(453, 10, 75, 23);

        KdPenyakit.setEditable(false);
        KdPenyakit.setName("KdPenyakit"); // NOI18N
        KdPenyakit.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi3.add(KdPenyakit);
        KdPenyakit.setBounds(453, 40, 75, 23);

        NmPpkRujukan.setEditable(false);
        NmPpkRujukan.setName("NmPpkRujukan"); // NOI18N
        NmPpkRujukan.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(NmPpkRujukan);
        NmPpkRujukan.setBounds(530, 10, 200, 23);

        NmPenyakit.setEditable(false);
        NmPenyakit.setName("NmPenyakit"); // NOI18N
        NmPenyakit.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(NmPenyakit);
        NmPenyakit.setBounds(530, 40, 200, 23);

        btnPPKRujukan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPPKRujukan.setMnemonic('1');
        btnPPKRujukan.setToolTipText("Alt+1");
        btnPPKRujukan.setName("btnPPKRujukan"); // NOI18N
        btnPPKRujukan.setPreferredSize(new java.awt.Dimension(28, 23));
        btnPPKRujukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPPKRujukanActionPerformed(evt);
            }
        });
        panelisi3.add(btnPPKRujukan);
        btnPPKRujukan.setBounds(734, 10, 28, 23);

        btnPenyakit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPenyakit.setMnemonic('2');
        btnPenyakit.setToolTipText("Alt+2");
        btnPenyakit.setName("btnPenyakit"); // NOI18N
        btnPenyakit.setPreferredSize(new java.awt.Dimension(28, 23));
        btnPenyakit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPenyakitActionPerformed(evt);
            }
        });
        panelisi3.add(btnPenyakit);
        btnPenyakit.setBounds(734, 40, 28, 23);

        label12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label12.setText("s.d.");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label12);
        label12.setBounds(186, 10, 27, 23);

        TglSEP2.setDisplayFormat("dd-MM-yyyy");
        TglSEP2.setName("TglSEP2"); // NOI18N
        TglSEP2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglSEP2KeyPressed(evt);
            }
        });
        panelisi3.add(TglSEP2);
        TglSEP2.setBounds(215, 10, 110, 23);

        label14.setText("Poli Tujuan :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi3.add(label14);
        label14.setBounds(351, 70, 99, 23);

        KdPoli.setEditable(false);
        KdPoli.setName("KdPoli"); // NOI18N
        KdPoli.setPreferredSize(new java.awt.Dimension(80, 23));
        panelisi3.add(KdPoli);
        KdPoli.setBounds(453, 70, 75, 23);

        NmPoli.setEditable(false);
        NmPoli.setName("NmPoli"); // NOI18N
        NmPoli.setPreferredSize(new java.awt.Dimension(207, 23));
        panelisi3.add(NmPoli);
        NmPoli.setBounds(530, 70, 200, 23);

        btnPoli.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnPoli.setMnemonic('2');
        btnPoli.setToolTipText("Alt+2");
        btnPoli.setName("btnPoli"); // NOI18N
        btnPoli.setPreferredSize(new java.awt.Dimension(28, 23));
        btnPoli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPoliActionPerformed(evt);
            }
        });
        panelisi3.add(btnPoli);
        btnPoli.setBounds(734, 70, 28, 23);

        jLabel13.setText("Pelayanan :");
        jLabel13.setName("jLabel13"); // NOI18N
        panelisi3.add(jLabel13);
        jLabel13.setBounds(0, 40, 70, 23);

        JenisPelayanan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "1. Rawat Inap", "2. Rawat Jalan" }));
        JenisPelayanan.setName("JenisPelayanan"); // NOI18N
        JenisPelayanan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisPelayananKeyPressed(evt);
            }
        });
        panelisi3.add(JenisPelayanan);
        JenisPelayanan.setBounds(73, 40, 125, 23);

        jLabel15.setText("Kelas :");
        jLabel15.setName("jLabel15"); // NOI18N
        panelisi3.add(jLabel15);
        jLabel15.setBounds(202, 40, 40, 23);

        Kelas.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "1. Kelas 1", "2. Kelas 2", "3. kelas 3" }));
        Kelas.setName("Kelas"); // NOI18N
        Kelas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KelasKeyPressed(evt);
            }
        });
        panelisi3.add(Kelas);
        Kelas.setBounds(245, 40, 100, 23);

        jLabel14.setText("Status :");
        jLabel14.setName("jLabel14"); // NOI18N
        panelisi3.add(jLabel14);
        jLabel14.setBounds(0, 70, 70, 23);

        Status.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua", "1. Proses Verifikasi ", "2. Pending Verifikasi ", "3. Klaim" }));
        Status.setName("Status"); // NOI18N
        Status.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                StatusKeyPressed(evt);
            }
        });
        panelisi3.add(Status);
        Status.setBounds(73, 70, 272, 23);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_START);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label10.setText("Key Word :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(65, 23));
        panelisi1.add(label10);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(220, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('5');
        BtnCari.setToolTipText("Alt+5");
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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi1.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelisi1.add(LCount);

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
        panelisi1.add(BtnAll);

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

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
            dispose();  
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){            
            dispose();              
        }else{Valid.pindah(evt,BtnPrint,TglSEP1);}
}//GEN-LAST:event_BtnKeluarKeyPressed
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void btnPPKRujukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPPKRujukanActionPerformed
        if (faskes == null || !faskes.isDisplayable()) {
            faskes=new BPJSCekReferensiFaskes(null,false);
            faskes.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            faskes.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(faskes.getTable().getSelectedRow()!= -1){
                        KdPpkRujukan.setText(faskes.getTable().getValueAt(faskes.getTable().getSelectedRow(),1).toString());
                        NmPpkRujukan.setText(faskes.getTable().getValueAt(faskes.getTable().getSelectedRow(),2).toString());
                    }
                    KdPpkRujukan.requestFocus();
                    faskes=null;
                }
            });

            faskes.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        faskes.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            faskes.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            faskes.setLocationRelativeTo(internalFrame1);
        }
        if (faskes == null) return;

        if (faskes.isVisible()) {
            faskes.toFront();
            return;
        }
        faskes.setVisible(true);
    }//GEN-LAST:event_btnPPKRujukanActionPerformed

    private void btnPenyakitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPenyakitActionPerformed
        if (penyakit == null || !penyakit.isDisplayable()) {
            penyakit=new BPJSCekReferensiPenyakit(null,false);
            penyakit.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            penyakit.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(penyakit.getTable().getSelectedRow()!= -1){
                        KdPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),1).toString());
                        NmPenyakit.setText(penyakit.getTable().getValueAt(penyakit.getTable().getSelectedRow(),2).toString());
                    }
                    KdPenyakit.requestFocus();
                    penyakit=null;
                }
            });

            penyakit.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        penyakit.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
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
    }//GEN-LAST:event_btnPenyakitActionPerformed

    private void TglSEP1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglSEP1KeyPressed
        Valid.pindah(evt,TCari,KdPpkRujukan);
    }//GEN-LAST:event_TglSEP1KeyPressed

    private void TglSEP2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglSEP2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglSEP2KeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbDokter.requestFocus();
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
        KdPpkRujukan.setText("");
        NmPpkRujukan.setText("");
        KdPenyakit.setText("");
        NmPenyakit.setText("");
        KdPoli.setText("");
        NmPoli.setText("");
        JenisPelayanan.setSelectedIndex(0);
        Kelas.setSelectedIndex(0);
        Status.setSelectedIndex(0);
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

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
                                        append("<td valign='top' colspan='30' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>MONITORING KLAIM SEP<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pelayanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Poli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelas Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laka Lantas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Laka Lantas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Pulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Asal Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>COB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Penjamin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Telp</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>INACBG</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.FPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pengajuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Disetujui</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tarif Gruper</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tarif RS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Topup</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Untung/Rugi</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,39).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='4400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("MonitoringKlaimSEP.html");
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
                                        append("<td valign='top' colspan='30' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>MONITORING KLAIM SEP<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pelayanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Poli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelas Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laka Lantas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Laka Lantas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Pulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Asal Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>COB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Penjamin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Telp</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>INACBG</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.FPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pengajuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Disetujui</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tarif Gruper</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tarif RS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Topup</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Untung/Rugi</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,39).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='4400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("MonitoringKlaimSEP.wps");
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
                                        append("<td valign='top' colspan='30' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>MONITORING KLAIM SEP<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.RM</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal SEP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama PPK Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jenis Pelayanan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Diagnosa</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama Poli</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Kelas Rawat</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Laka Lantas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Lokasi Laka Lantas</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tanggal Pulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Asal Rujukan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Eksekutif</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>COB</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Penjamin</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Telp</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>INACBG</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.FPK</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pengajuan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Disetujui</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tarif Gruper</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tarif RS</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Topup</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Untung/Rugi</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,3).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,4).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,5).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,6).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,8).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,11).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,12).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,14).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,16).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,17).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,18).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,19).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,25).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,26).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,27).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,28).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,29).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,30).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,31).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,32).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,33).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,34).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,35).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,36).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,37).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,38).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbDokter.getValueAt(i,39).toString()).append("</td>").
                                        append("</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='4400px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("MonitoringKlaimSEP.xls");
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
                            "\"No.SEP\";\"No.Rawat\";\"No.RM\";\"Nama Pasien\";\"Tanggal SEP\";\"Tanggal Rujukan\";\"No.Rujukan\";\"Nama PPK Rujukan\";\"Jenis Pelayanan\";\"Catatan\";\"Nama Diagnosa\";\"Nama Poli\";\"Kelas Rawat\";\"Laka Lantas\";\"Lokasi Laka Lantas\";\"Tanggal Pulang\";\"Asal Rujukan\";\"Eksekutif\";\"COB\";\"Penjamin\";\"No.Telp\";\"INACBG\";\"Status\";\"No.FPK\";\"Pengajuan\";\"Disetujui\";\"Tarif Gruper\";\"Tarif RS\";\"Topup\";\"Untung/Rugi\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbDokter.getValueAt(i,0).toString()).append("\";\"").append(tbDokter.getValueAt(i,1).toString()).append("\";\"").append(tbDokter.getValueAt(i,2).toString()).append("\";\"").append(tbDokter.getValueAt(i,3).toString()).append("\";\"").append(tbDokter.getValueAt(i,4).toString()).append("\";\"").append(tbDokter.getValueAt(i,5).toString()).append("\";\"").append(tbDokter.getValueAt(i,6).toString()).append("\";\"").append(tbDokter.getValueAt(i,8).toString()).append("\";\"").append(tbDokter.getValueAt(i,11).toString()).append("\";\"").append(tbDokter.getValueAt(i,12).toString()).append("\";\"").append(tbDokter.getValueAt(i,14).toString()).append("\";\"").append(tbDokter.getValueAt(i,16).toString()).append("\";\"").append(tbDokter.getValueAt(i,17).toString()).append("\";\"").append(tbDokter.getValueAt(i,18).toString()).append("\";\"").append(tbDokter.getValueAt(i,19).toString()).append("\";\"").append(tbDokter.getValueAt(i,25).toString()).append("\";\"").append(tbDokter.getValueAt(i,26).toString()).append("\";\"").append(tbDokter.getValueAt(i,27).toString()).append("\";\"").append(tbDokter.getValueAt(i,28).toString()).append("\";\"").append(tbDokter.getValueAt(i,29).toString()).append("\";\"").append(tbDokter.getValueAt(i,30).toString()).append("\";\"").append(tbDokter.getValueAt(i,31).toString()).append("\";\"").append(tbDokter.getValueAt(i,32).toString()).append("\";\"").append(tbDokter.getValueAt(i,33).toString()).append("\";\"").append(tbDokter.getValueAt(i,34).toString()).append("\";\"").append(tbDokter.getValueAt(i,35).toString()).append("\";\"").append(tbDokter.getValueAt(i,36).toString()).append("\";\"").append(tbDokter.getValueAt(i,37).toString()).append("\";\"").append(tbDokter.getValueAt(i,38).toString()).append("\";\"").append(tbDokter.getValueAt(i,39).toString()).append("\"\n");
                        }
                        f = new File("MonitoringKlaimSEP.csv");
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
                                            append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(i,3).toString())).append("\",").
                                            append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(i,4).toString())).append("\",").
                                            append("\"temp5\":\"").append(Valid.teksJson(tabMode.getValueAt(i,11).toString())).append("\",").
                                            append("\"temp6\":\"").append(Valid.teksJson(tabMode.getValueAt(i,29).toString())).append("\",").
                                            append("\"temp7\":\"").append(Valid.teksJson(tabMode.getValueAt(i,37).toString())).append("\",").
                                            append("\"temp8\":\"").append(Valid.teksJson(tabMode.getValueAt(i,38).toString())).append("\",").
                                            append("\"temp9\":\"").append(Valid.teksJson(tabMode.getValueAt(i,39).toString())).append("\"").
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
                        Valid.MyReportjson("rptBridgingMonitoringSEP.jasper","report","::[ Monitoring Klaim SEP ]::",iyemcetak,param);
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
            Valid.pindah(evt,BtnAll,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void btnPoliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPoliActionPerformed
        if (poli == null || !poli.isDisplayable()) {
            poli=new BPJSCekReferensiPoli(null,false);
            poli.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            poli.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(poli.getTable().getSelectedRow()!= -1){
                        KdPoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),1).toString());
                        NmPoli.setText(poli.getTable().getValueAt(poli.getTable().getSelectedRow(),2).toString());
                    }
                    KdPoli.requestFocus();
                    poli=null;
                }
            });

            poli.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        poli.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            poli.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            poli.setLocationRelativeTo(internalFrame1);
        }
        if (poli == null) return;

        if (poli.isVisible()) {
            poli.toFront();
            return;
        }
        poli.setVisible(true);
    }//GEN-LAST:event_btnPoliActionPerformed

    private void JenisPelayananKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JenisPelayananKeyPressed
        Valid.pindah(evt,TglSEP2,Kelas);
    }//GEN-LAST:event_JenisPelayananKeyPressed

    private void KelasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KelasKeyPressed
        Valid.pindah(evt,JenisPelayanan,Status);
    }//GEN-LAST:event_KelasKeyPressed

    private void StatusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_StatusKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_StatusKeyPressed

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
            BPJSMonitoringKlaim dialog = new BPJSMonitoringKlaim(new javax.swing.JFrame(), true);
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
    private widget.ComboBox JenisPelayanan;
    private widget.TextBox KdPenyakit;
    private widget.TextBox KdPoli;
    private widget.TextBox KdPpkRujukan;
    private widget.ComboBox Kelas;
    private widget.Label LCount;
    private widget.TextBox NmPenyakit;
    private widget.TextBox NmPoli;
    private widget.TextBox NmPpkRujukan;
    private widget.ComboBox Status;
    private widget.TextBox TCari;
    private widget.Tanggal TglSEP1;
    private widget.Tanggal TglSEP2;
    private widget.Button btnPPKRujukan;
    private widget.Button btnPenyakit;
    private widget.Button btnPoli;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel7;
    private widget.Label label10;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label16;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi3;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbDokter;
    // End of variables declaration//GEN-END:variables

    public void tampil() {        
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                   "select DISTINCT bridging_sep.tglsep as tanggal from bridging_sep where "+
                   "bridging_sep.tglsep between ? and ? order by bridging_sep.tglsep");
            try {
                ps.setString(1,Valid.SetTgl(TglSEP1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(TglSEP2.getSelectedItem()+""));
                rs=ps.executeQuery();
                while(rs.next()){
                    if(JenisPelayanan.getSelectedItem().toString().equals("Semua")){
                        if(Status.getSelectedItem().toString().equals("Semua")){
                            Monitor(rs.getString("tanggal"),"1","1");
                            Monitor(rs.getString("tanggal"),"1","2");
                            Monitor(rs.getString("tanggal"),"1","3");
                            Monitor(rs.getString("tanggal"),"2","1");
                            Monitor(rs.getString("tanggal"),"2","2");
                            Monitor(rs.getString("tanggal"),"2","3");
                        }else{
                            Monitor(rs.getString("tanggal"),"1",Status.getSelectedItem().toString().substring(0,1));
                            Monitor(rs.getString("tanggal"),"2",Status.getSelectedItem().toString().substring(0,1));
                        }                            
                    }else{
                        if(Status.getSelectedItem().toString().equals("Semua")){
                            Monitor(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"1");
                            Monitor(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"2");
                            Monitor(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"3");
                            Monitor(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"1");
                            Monitor(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"2");
                            Monitor(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"3");
                        }else{
                            Monitor(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),Status.getSelectedItem().toString().substring(0,1));
                        } 
                    }
                }
            } catch (Exception e) {
                System.out.println("Notif Monitor : "+e);
            }finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }   
            
            ps=koneksi.prepareStatement(
                   "select DISTINCT bridging_sep_internal.tglsep as tanggal from bridging_sep_internal where "+
                   "bridging_sep_internal.tglsep between ? and ? order by bridging_sep_internal.tglsep");
            try {
                ps.setString(1,Valid.SetTgl(TglSEP1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(TglSEP2.getSelectedItem()+""));
                rs=ps.executeQuery();
                while(rs.next()){
                    if(JenisPelayanan.getSelectedItem().toString().equals("Semua")){
                        if(Status.getSelectedItem().toString().equals("Semua")){
                            MonitorInternal(rs.getString("tanggal"),"1","1");
                            MonitorInternal(rs.getString("tanggal"),"1","2");
                            MonitorInternal(rs.getString("tanggal"),"1","3");
                            MonitorInternal(rs.getString("tanggal"),"2","1");
                            MonitorInternal(rs.getString("tanggal"),"2","2");
                            MonitorInternal(rs.getString("tanggal"),"2","3");
                        }else{
                            MonitorInternal(rs.getString("tanggal"),"1",Status.getSelectedItem().toString().substring(0,1));
                            MonitorInternal(rs.getString("tanggal"),"2",Status.getSelectedItem().toString().substring(0,1));
                        }                            
                    }else{
                        if(Status.getSelectedItem().toString().equals("Semua")){
                            MonitorInternal(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"1");
                            MonitorInternal(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"2");
                            MonitorInternal(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"3");
                            MonitorInternal(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"1");
                            MonitorInternal(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"2");
                            MonitorInternal(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),"3");
                        }else{
                            MonitorInternal(rs.getString("tanggal"),JenisPelayanan.getSelectedItem().toString().substring(0,1),Status.getSelectedItem().toString().substring(0,1));
                        } 
                    }
                }
            } catch (Exception e) {
                System.out.println("Notif MonitorInternal : "+e);
            }finally{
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
        LCount.setText(tabMode.getRowCount()+"");
    }

    public void emptTeks() {
        TCari.requestFocus();        
    }
    
    public void isCek(){
        BtnPrint.setEnabled(akses.getbpjs_monitoring_klaim());
    }
    
    private void Monitor(String tanggal,String jenispelayanan,String status){
        try {
            URL = link+"/Monitoring/Klaim/Tanggal/"+tanggal+"/JnsPelayanan/"+jenispelayanan+"/Status/"+status;	
            System.out.println(URL);
            headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIBPJS());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
	    headers.add("X-Timestamp",utc);
	    headers.add("X-Signature",api.getHmac(utc));
            headers.add("user_key",koneksiDB.USERKEYAPIBPJS());
            requestEntity = new HttpEntity(headers);
            root = mapper.readTree(api.getRest().exchange(URL, HttpMethod.GET, requestEntity, String.class).getBody());
            nameNode = root.path("metaData");
            System.out.println("code : "+nameNode.path("code").asText());
            System.out.println("message : "+nameNode.path("message").asText());
            if(nameNode.path("code").asText().equals("200")){
                response = mapper.readTree(api.Decrypt(root.path("response").asText(),utc));
                //response = root.path("response");
                if(response.path("klaim").isArray()){
                    if(TCari.getText().trim().equals("")){
                        for(JsonNode list:response.path("klaim")){
                            pssep=koneksi.prepareStatement("select * from bridging_sep where bridging_sep.no_sep=?");
                            try {
                                pssep.setString(1,list.path("noSEP").asText());
                                rssep=pssep.executeQuery();
                                while(rssep.next()){
                                    tabMode.addRow(new Object[]{
                                        rssep.getString("no_sep"),rssep.getString("no_rawat"),rssep.getString("nomr"),rssep.getString("nama_pasien"),rssep.getString("tglsep"),rssep.getString("tglrujukan"),rssep.getString("no_rujukan"),
                                        rssep.getString("kdppkrujukan"),rssep.getString("nmppkrujukan"),rssep.getString("kdppkpelayanan"),rssep.getString("nmppkpelayanan"),rssep.getString("jnspelayanan"),rssep.getString("catatan"),
                                        rssep.getString("diagawal"),rssep.getString("nmdiagnosaawal"),rssep.getString("kdpolitujuan"),rssep.getString("nmpolitujuan"),rssep.getString("klsrawat"),rssep.getString("lakalantas").replaceAll("0","0. Bukan KLL").replaceAll("1","1. KLL Bukan KK").replaceAll("2","2. KLL dan KK").replaceAll("3","3. KK"),
                                        rssep.getString("nmkec")+", "+rssep.getString("nmkab")+" "+rssep.getString("nmprop"),rssep.getString("user"),rssep.getString("tanggal_lahir"),rssep.getString("peserta"),rssep.getString("jkel"),
                                        rssep.getString("no_kartu"),rssep.getString("tglpulang"),rssep.getString("asal_rujukan"),rssep.getString("eksekutif"),rssep.getString("cob"),rssep.getString("pembiayaan").replaceAll("1","1. Pribadi").replaceAll("2","2. Pemberi Kerja").replaceAll("3","3. Asuransi Lain"),rssep.getString("notelep"),
                                        list.path("Inacbg").path("kode").asText()+" "+list.path("Inacbg").path("nama").asText(),list.path("status").asText(),list.path("noFPK").asText(),Valid.SetAngka(list.path("biaya").path("byPengajuan").asDouble()),
                                        Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifGruper").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifRS").asDouble()),
                                        Valid.SetAngka(list.path("biaya").path("byTopup").asDouble()),Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()-list.path("biaya").path("byTopup").asDouble()-list.path("biaya").path("byTarifRS").asDouble())
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notif Detail : "+e);
                            } finally{
                                if(rssep!=null){
                                    rssep.close();
                                }
                                if(pssep!=null){
                                    pssep.close();
                                }
                            }
                        }        
                    }else{
                        for(JsonNode list:response.path("klaim")){
                            pssep=koneksi.prepareStatement("select * from bridging_sep where bridging_sep.no_sep=?");
                            try {
                                pssep.setString(1,list.path("noSEP").asText());
                                rssep=pssep.executeQuery();
                                while(rssep.next()){
                                    if(rssep.getString("no_sep").contains(TCari.getText().trim())||rssep.getString("no_rawat").contains(TCari.getText().trim())||
                                            rssep.getString("nomr").contains(TCari.getText().trim())||rssep.getString("nama_pasien").contains(TCari.getText().trim())||
                                                list.path("Inacbg").path("kode").asText().contains(TCari.getText().trim())||list.path("Inacbg").path("nama").asText().contains(TCari.getText().trim())){
                                        tabMode.addRow(new Object[]{
                                            rssep.getString("no_sep"),rssep.getString("no_rawat"),rssep.getString("nomr"),rssep.getString("nama_pasien"),rssep.getString("tglsep"),rssep.getString("tglrujukan"),rssep.getString("no_rujukan"),
                                            rssep.getString("kdppkrujukan"),rssep.getString("nmppkrujukan"),rssep.getString("kdppkpelayanan"),rssep.getString("nmppkpelayanan"),rssep.getString("jnspelayanan"),rssep.getString("catatan"),
                                            rssep.getString("diagawal"),rssep.getString("nmdiagnosaawal"),rssep.getString("kdpolitujuan"),rssep.getString("nmpolitujuan"),rssep.getString("klsrawat"),rssep.getString("lakalantas").replaceAll("0","0. Bukan KLL").replaceAll("1","1. KLL Bukan KK").replaceAll("2","2. KLL dan KK").replaceAll("3","3. KK"),
                                            rssep.getString("nmkec")+", "+rssep.getString("nmkab")+" "+rssep.getString("nmprop"),rssep.getString("user"),rssep.getString("tanggal_lahir"),rssep.getString("peserta"),rssep.getString("jkel"),
                                            rssep.getString("no_kartu"),rssep.getString("tglpulang"),rssep.getString("asal_rujukan"),rssep.getString("eksekutif"),rssep.getString("cob"),rssep.getString("pembiayaan").replaceAll("1","1. Pribadi").replaceAll("2","2. Pemberi Kerja").replaceAll("3","3. Asuransi Lain"),rssep.getString("notelep"),
                                            list.path("Inacbg").path("kode").asText()+" "+list.path("Inacbg").path("nama").asText(),list.path("status").asText(),list.path("noFPK").asText(),Valid.SetAngka(list.path("biaya").path("byPengajuan").asDouble()),
                                            Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifGruper").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifRS").asDouble()),
                                            Valid.SetAngka(list.path("biaya").path("byTopup").asDouble()),Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()-list.path("biaya").path("byTopup").asDouble()-list.path("biaya").path("byTarifRS").asDouble())
                                        });
                                    }   
                                }
                            } catch (Exception e) {
                                System.out.println("Notif Detail : "+e);
                            } finally{
                                if(rssep!=null){
                                    rssep.close();
                                }
                                if(pssep!=null){
                                    pssep.close();
                                }
                            }
                        }
                    }
                }
            }else {
                System.out.println(nameNode.path("message").asText());               
            }
        } catch (Exception ex) {
            System.out.println("Notifikasi Peserta : "+ex);
            if(ex.toString().contains("UnknownHostException")){
                JOptionPane.showMessageDialog(rootPane,"Koneksi ke server BPJS terputus...!");
                dispose();
            }
        }
    }
    
    private void MonitorInternal(String tanggal,String jenispelayanan,String status){
        try {
            URL = link+"/Monitoring/Klaim/Tanggal/"+tanggal+"/JnsPelayanan/"+jenispelayanan+"/Status/"+status;	
            System.out.println(URL);
            headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            headers.add("X-Cons-ID",koneksiDB.CONSIDAPIBPJS());
            utc=String.valueOf(api.GetUTCdatetimeAsString());
	    headers.add("X-Timestamp",utc);
	    headers.add("X-Signature",api.getHmac(utc));
            headers.add("user_key",koneksiDB.USERKEYAPIBPJS());
            requestEntity = new HttpEntity(headers);
            root = mapper.readTree(api.getRest().exchange(URL, HttpMethod.GET, requestEntity, String.class).getBody());
            nameNode = root.path("metaData");
            System.out.println("code : "+nameNode.path("code").asText());
            System.out.println("message : "+nameNode.path("message").asText());
            if(nameNode.path("code").asText().equals("200")){
                response = mapper.readTree(api.Decrypt(root.path("response").asText(),utc));
                //response = root.path("response");
                if(response.path("klaim").isArray()){
                    if(TCari.getText().trim().equals("")){
                        for(JsonNode list:response.path("klaim")){
                            pssep=koneksi.prepareStatement("select * from bridging_sep_internal where bridging_sep_internal.no_sep=?");
                            try {
                                pssep.setString(1,list.path("noSEP").asText());
                                rssep=pssep.executeQuery();
                                while(rssep.next()){
                                    tabMode.addRow(new Object[]{
                                        rssep.getString("no_sep"),rssep.getString("no_rawat"),rssep.getString("nomr"),rssep.getString("nama_pasien"),rssep.getString("tglsep"),rssep.getString("tglrujukan"),rssep.getString("no_rujukan"),
                                        rssep.getString("kdppkrujukan"),rssep.getString("nmppkrujukan"),rssep.getString("kdppkpelayanan"),rssep.getString("nmppkpelayanan"),rssep.getString("jnspelayanan"),rssep.getString("catatan"),
                                        rssep.getString("diagawal"),rssep.getString("nmdiagnosaawal"),rssep.getString("kdpolitujuan"),rssep.getString("nmpolitujuan"),rssep.getString("klsrawat"),rssep.getString("lakalantas").replaceAll("0","0. Bukan KLL").replaceAll("1","1. KLL Bukan KK").replaceAll("2","2. KLL dan KK").replaceAll("3","3. KK"),
                                        rssep.getString("nmkec")+", "+rssep.getString("nmkab")+" "+rssep.getString("nmprop"),rssep.getString("user"),rssep.getString("tanggal_lahir"),rssep.getString("peserta"),rssep.getString("jkel"),
                                        rssep.getString("no_kartu"),rssep.getString("tglpulang"),rssep.getString("asal_rujukan"),rssep.getString("eksekutif"),rssep.getString("cob"),rssep.getString("pembiayaan").replaceAll("1","1. Pribadi").replaceAll("2","2. Pemberi Kerja").replaceAll("3","3. Asuransi Lain"),rssep.getString("notelep"),
                                        list.path("Inacbg").path("kode").asText()+" "+list.path("Inacbg").path("nama").asText(),list.path("status").asText(),list.path("noFPK").asText(),Valid.SetAngka(list.path("biaya").path("byPengajuan").asDouble()),
                                        Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifGruper").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifRS").asDouble()),
                                        Valid.SetAngka(list.path("biaya").path("byTopup").asDouble()),Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()-list.path("biaya").path("byTopup").asDouble()-list.path("biaya").path("byTarifRS").asDouble())
                                    });
                                }
                            } catch (Exception e) {
                                System.out.println("Notif Detail : "+e);
                            } finally{
                                if(rssep!=null){
                                    rssep.close();
                                }
                                if(pssep!=null){
                                    pssep.close();
                                }
                            }
                        }
                    }else{
                        for(JsonNode list:response.path("klaim")){
                            pssep=koneksi.prepareStatement("select * from bridging_sep_internal where bridging_sep_internal.no_sep=?");
                            try {
                                pssep.setString(1,list.path("noSEP").asText());
                                rssep=pssep.executeQuery();
                                while(rssep.next()){
                                    if(rssep.getString("no_sep").contains(TCari.getText().trim())||rssep.getString("no_rawat").contains(TCari.getText().trim())||
                                            rssep.getString("nomr").contains(TCari.getText().trim())||rssep.getString("nama_pasien").contains(TCari.getText().trim())||
                                                list.path("Inacbg").path("kode").asText().contains(TCari.getText().trim())||list.path("Inacbg").path("nama").asText().contains(TCari.getText().trim())){
                                        tabMode.addRow(new Object[]{
                                            rssep.getString("no_sep"),rssep.getString("no_rawat"),rssep.getString("nomr"),rssep.getString("nama_pasien"),rssep.getString("tglsep"),rssep.getString("tglrujukan"),rssep.getString("no_rujukan"),
                                            rssep.getString("kdppkrujukan"),rssep.getString("nmppkrujukan"),rssep.getString("kdppkpelayanan"),rssep.getString("nmppkpelayanan"),rssep.getString("jnspelayanan"),rssep.getString("catatan"),
                                            rssep.getString("diagawal"),rssep.getString("nmdiagnosaawal"),rssep.getString("kdpolitujuan"),rssep.getString("nmpolitujuan"),rssep.getString("klsrawat"),rssep.getString("lakalantas").replaceAll("0","0. Bukan KLL").replaceAll("1","1. KLL Bukan KK").replaceAll("2","2. KLL dan KK").replaceAll("3","3. KK"),
                                            rssep.getString("nmkec")+", "+rssep.getString("nmkab")+" "+rssep.getString("nmprop"),rssep.getString("user"),rssep.getString("tanggal_lahir"),rssep.getString("peserta"),rssep.getString("jkel"),
                                            rssep.getString("no_kartu"),rssep.getString("tglpulang"),rssep.getString("asal_rujukan"),rssep.getString("eksekutif"),rssep.getString("cob"),rssep.getString("pembiayaan").replaceAll("1","1. Pribadi").replaceAll("2","2. Pemberi Kerja").replaceAll("3","3. Asuransi Lain"),rssep.getString("notelep"),
                                            list.path("Inacbg").path("kode").asText()+" "+list.path("Inacbg").path("nama").asText(),list.path("status").asText(),list.path("noFPK").asText(),Valid.SetAngka(list.path("biaya").path("byPengajuan").asDouble()),
                                            Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifGruper").asDouble()),Valid.SetAngka(list.path("biaya").path("byTarifRS").asDouble()),
                                            Valid.SetAngka(list.path("biaya").path("byTopup").asDouble()),Valid.SetAngka(list.path("biaya").path("bySetujui").asDouble()-list.path("biaya").path("byTopup").asDouble()-list.path("biaya").path("byTarifRS").asDouble())
                                        });
                                    }
                                }
                            } catch (Exception e) {
                                System.out.println("Notif Detail : "+e);
                            } finally{
                                if(rssep!=null){
                                    rssep.close();
                                }
                                if(pssep!=null){
                                    pssep.close();
                                }
                            }
                        }
                    }
                }
            }else {
                System.out.println(nameNode.path("message").asText());               
            }
        } catch (Exception ex) {
            System.out.println("Notifikasi Peserta : "+ex);
            if(ex.toString().contains("UnknownHostException")){
                JOptionPane.showMessageDialog(rootPane,"Koneksi ke server BPJS terputus...!");
                dispose();
            }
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
