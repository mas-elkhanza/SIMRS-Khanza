/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgResepObat.java
 *
 * Created on 31 Mei 10, 11:27:40
 */

package inventory;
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
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.net.URI;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Base64;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;


/**
 *
 * @author perpustakaan
 */
public final class InventoryCariResepLuar extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabmodeUbahRacikan,tabmodeUbahRacikan2;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String json="";
    private ObjectMapper mapper= new ObjectMapper();
    private JsonNode root;
    private PreparedStatement ps,ps2,psracikan;
    private ResultSet rs,rs2,rsracikan;
    private String rincianobat="",finger="";
    private int i=0,pilihan=0;
    private DateFormat format=new SimpleDateFormat("yyyy-MM-dd");
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private DlgCariAturanPakai aturanpakai;

    /** Creates new form DlgResepObat 
     *@param parent
     *@param modal*/
    public InventoryCariResepLuar(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        WindowURLSertisign.setSize(570,100);
        WindowPhrase.setSize(320,100);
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

        Object[] row={"No.Resep","Tgl.Resep","Pasien","Dokter Peresep"};
        tabMode=new DefaultTableModel(null,row){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbResep.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbResep.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbResep.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbResep.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(110);
            }else if(i==2){
                column.setPreferredWidth(350);
            }else if(i==3){
                column.setPreferredWidth(200);
            }
        }
        tbResep.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabmodeUbahRacikan=new DefaultTableModel(null,new Object[]{
                "Kode Barang","Nama Barang","Jumlah","Aturan Pakai"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==2)||(colIndex==3)) {
                    a=true;
                }
                return a;
             }
         };
        tbTambahan.setModel(tabmodeUbahRacikan);
        tbTambahan.putClientProperty("terminateEditOnFocusLost",Boolean.TRUE);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbTambahan.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbTambahan.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 4; i++) {
            TableColumn column = tbTambahan.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(90);
            }else if(i==1){
                column.setPreferredWidth(200);
            }else if(i==2){
                column.setPreferredWidth(50);
            }else if(i==3){
                column.setPreferredWidth(200);
            }
        }
        tbTambahan.setDefaultRenderer(Object.class, new WarnaTable());

        tabmodeUbahRacikan2=new DefaultTableModel(null,new Object[]{
                "No.Racik","Nama Racik","Aturan Pakai"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if ((colIndex==1)||(colIndex==2)) {
                    a=true;
                }
                return a;
             }
         };
        tbTambahan1.setModel(tabmodeUbahRacikan2);
        tbTambahan1.putClientProperty("terminateEditOnFocusLost",Boolean.TRUE);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbTambahan1.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbTambahan1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 3; i++) {
            TableColumn column = tbTambahan1.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(60);
            }else if(i==1){
                column.setPreferredWidth(250);
            }else if(i==2){
                column.setPreferredWidth(200);
            }
        }
        tbTambahan1.setDefaultRenderer(Object.class, new WarnaTable());
        
        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
        Valid.SetTgl2(DTPCari1,format.format(new Date())+" 00:00:00");
        Valid.SetTgl2(DTPCari2,format.format(new Date())+" 23:59:59"); 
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
        Popup2 = new widget.PopupMenu();
        ppUbahAturanPakai = new widget.MenuItem();
        ppUbahAturanPakai1 = new widget.MenuItem();
        WindowInput3 = new javax.swing.JDialog();
        internalFrame4 = new widget.InternalFrame();
        scrollPane1 = new widget.ScrollPane();
        tbTambahan = new widget.Table();
        panelisi1 = new widget.panelisi();
        label15 = new widget.Label();
        NoResepUbah3 = new widget.TextBox();
        BtnSimpanInput3 = new widget.Button();
        BtnKeluarInput3 = new widget.Button();
        WindowInput4 = new javax.swing.JDialog();
        internalFrame5 = new widget.InternalFrame();
        scrollPane2 = new widget.ScrollPane();
        tbTambahan1 = new widget.Table();
        panelisi2 = new widget.panelisi();
        label16 = new widget.Label();
        NoResepUbah4 = new widget.TextBox();
        BtnSimpanInput4 = new widget.Button();
        BtnKeluarInput4 = new widget.Button();
        WindowURLSertisign = new javax.swing.JDialog();
        internalFrame9 = new widget.InternalFrame();
        jLabel43 = new widget.Label();
        panelisi6 = new widget.panelisi();
        BtnCloseUrl = new widget.Button();
        BtnBukaURL = new widget.Button();
        jLabel44 = new widget.Label();
        URLSertisign = new widget.TextBox();
        BtnDownloadFile = new widget.Button();
        BtnDownloadBukaFile = new widget.Button();
        WindowPhrase = new javax.swing.JDialog();
        internalFrame8 = new widget.InternalFrame();
        jLabel45 = new widget.Label();
        panelisi5 = new widget.panelisi();
        BtnClosePhrase = new widget.Button();
        BtnSimpanTandaTangan = new widget.Button();
        jLabel46 = new widget.Label();
        Phrase = new widget.PasswordBox();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbResep = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnResep = new widget.Button();
        BtnHapus = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();

        Popup2.setName("Popup2"); // NOI18N

        ppUbahAturanPakai.setBackground(new java.awt.Color(255, 255, 254));
        ppUbahAturanPakai.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppUbahAturanPakai.setForeground(new java.awt.Color(50, 50, 50));
        ppUbahAturanPakai.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppUbahAturanPakai.setText("Ubah Aturan Pakai Obat Umum");
        ppUbahAturanPakai.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppUbahAturanPakai.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppUbahAturanPakai.setName("ppUbahAturanPakai"); // NOI18N
        ppUbahAturanPakai.setPreferredSize(new java.awt.Dimension(225, 25));
        ppUbahAturanPakai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppUbahAturanPakaiActionPerformed(evt);
            }
        });
        Popup2.add(ppUbahAturanPakai);

        ppUbahAturanPakai1.setBackground(new java.awt.Color(255, 255, 254));
        ppUbahAturanPakai1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        ppUbahAturanPakai1.setForeground(new java.awt.Color(50, 50, 50));
        ppUbahAturanPakai1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        ppUbahAturanPakai1.setText("Ubah Aturan Pakai Obat Racikan");
        ppUbahAturanPakai1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ppUbahAturanPakai1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ppUbahAturanPakai1.setName("ppUbahAturanPakai1"); // NOI18N
        ppUbahAturanPakai1.setPreferredSize(new java.awt.Dimension(225, 25));
        ppUbahAturanPakai1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ppUbahAturanPakai1ActionPerformed(evt);
            }
        });
        Popup2.add(ppUbahAturanPakai1);

        WindowInput3.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowInput3.setName("WindowInput3"); // NOI18N
        WindowInput3.setUndecorated(true);
        WindowInput3.setResizable(false);

        internalFrame4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Ubah Aturan Pakai Obat Umum ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame4.setName("internalFrame4"); // NOI18N
        internalFrame4.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane1.setName("scrollPane1"); // NOI18N
        scrollPane1.setOpaque(true);

        tbTambahan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbTambahan.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbTambahan.setName("tbTambahan"); // NOI18N
        tbTambahan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbTambahanKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(tbTambahan);

        internalFrame4.add(scrollPane1, java.awt.BorderLayout.CENTER);

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label15.setText("No.Resep :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi1.add(label15);

        NoResepUbah3.setEditable(false);
        NoResepUbah3.setName("NoResepUbah3"); // NOI18N
        NoResepUbah3.setPreferredSize(new java.awt.Dimension(170, 23));
        NoResepUbah3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoResepUbah3KeyPressed(evt);
            }
        });
        panelisi1.add(NoResepUbah3);

        BtnSimpanInput3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanInput3.setMnemonic('S');
        BtnSimpanInput3.setText("Simpan");
        BtnSimpanInput3.setToolTipText("Alt+S");
        BtnSimpanInput3.setName("BtnSimpanInput3"); // NOI18N
        BtnSimpanInput3.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpanInput3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanInput3ActionPerformed(evt);
            }
        });
        panelisi1.add(BtnSimpanInput3);

        BtnKeluarInput3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluarInput3.setMnemonic('K');
        BtnKeluarInput3.setText("Keluar");
        BtnKeluarInput3.setToolTipText("Alt+K");
        BtnKeluarInput3.setName("BtnKeluarInput3"); // NOI18N
        BtnKeluarInput3.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluarInput3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarInput3ActionPerformed(evt);
            }
        });
        panelisi1.add(BtnKeluarInput3);

        internalFrame4.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        WindowInput3.getContentPane().add(internalFrame4, java.awt.BorderLayout.CENTER);

        WindowInput4.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowInput4.setName("WindowInput4"); // NOI18N
        WindowInput4.setUndecorated(true);
        WindowInput4.setResizable(false);

        internalFrame5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Ubah Aturan Pakai Obat Racik ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame5.setName("internalFrame5"); // NOI18N
        internalFrame5.setLayout(new java.awt.BorderLayout(1, 1));

        scrollPane2.setName("scrollPane2"); // NOI18N
        scrollPane2.setOpaque(true);

        tbTambahan1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbTambahan1.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbTambahan1.setName("tbTambahan1"); // NOI18N
        tbTambahan1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbTambahan1KeyPressed(evt);
            }
        });
        scrollPane2.setViewportView(tbTambahan1);

        internalFrame5.add(scrollPane2, java.awt.BorderLayout.CENTER);

        panelisi2.setName("panelisi2"); // NOI18N
        panelisi2.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label16.setText("No.Resep :");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi2.add(label16);

        NoResepUbah4.setEditable(false);
        NoResepUbah4.setName("NoResepUbah4"); // NOI18N
        NoResepUbah4.setPreferredSize(new java.awt.Dimension(170, 23));
        NoResepUbah4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoResepUbah4KeyPressed(evt);
            }
        });
        panelisi2.add(NoResepUbah4);

        BtnSimpanInput4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanInput4.setMnemonic('S');
        BtnSimpanInput4.setText("Simpan");
        BtnSimpanInput4.setToolTipText("Alt+S");
        BtnSimpanInput4.setName("BtnSimpanInput4"); // NOI18N
        BtnSimpanInput4.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpanInput4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanInput4ActionPerformed(evt);
            }
        });
        panelisi2.add(BtnSimpanInput4);

        BtnKeluarInput4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluarInput4.setMnemonic('K');
        BtnKeluarInput4.setText("Keluar");
        BtnKeluarInput4.setToolTipText("Alt+K");
        BtnKeluarInput4.setName("BtnKeluarInput4"); // NOI18N
        BtnKeluarInput4.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluarInput4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarInput4ActionPerformed(evt);
            }
        });
        panelisi2.add(BtnKeluarInput4);

        internalFrame5.add(panelisi2, java.awt.BorderLayout.PAGE_END);

        WindowInput4.getContentPane().add(internalFrame5, java.awt.BorderLayout.CENTER);

        WindowURLSertisign.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowURLSertisign.setModal(true);
        WindowURLSertisign.setName("WindowURLSertisign"); // NOI18N
        WindowURLSertisign.setUndecorated(true);
        WindowURLSertisign.setResizable(false);

        internalFrame9.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ URL File Hasil Tanda Tangan Sertisign ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame9.setName("internalFrame9"); // NOI18N
        internalFrame9.setLayout(new java.awt.BorderLayout());

        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel43.setText("%");
        jLabel43.setName("jLabel43"); // NOI18N
        internalFrame9.add(jLabel43, java.awt.BorderLayout.CENTER);

        panelisi6.setName("panelisi6"); // NOI18N
        panelisi6.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi6.setLayout(null);

        BtnCloseUrl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnCloseUrl.setMnemonic('T');
        BtnCloseUrl.setText("Tutup");
        BtnCloseUrl.setToolTipText("Alt+T");
        BtnCloseUrl.setName("BtnCloseUrl"); // NOI18N
        BtnCloseUrl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseUrlActionPerformed(evt);
            }
        });
        panelisi6.add(BtnCloseUrl);
        BtnCloseUrl.setBounds(450, 40, 100, 30);

        BtnBukaURL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnBukaURL.setMnemonic('B');
        BtnBukaURL.setText("Buka URL");
        BtnBukaURL.setToolTipText("Alt+B");
        BtnBukaURL.setName("BtnBukaURL"); // NOI18N
        BtnBukaURL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBukaURLActionPerformed(evt);
            }
        });
        panelisi6.add(BtnBukaURL);
        BtnBukaURL.setBounds(10, 40, 105, 30);

        jLabel44.setText("URL :");
        jLabel44.setName("jLabel44"); // NOI18N
        panelisi6.add(jLabel44);
        jLabel44.setBounds(0, 10, 40, 23);

        URLSertisign.setEditable(false);
        URLSertisign.setHighlighter(null);
        URLSertisign.setName("URLSertisign"); // NOI18N
        panelisi6.add(URLSertisign);
        URLSertisign.setBounds(44, 10, 505, 23);

        BtnDownloadFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnDownloadFile.setMnemonic('D');
        BtnDownloadFile.setText("Download File");
        BtnDownloadFile.setToolTipText("Alt+D");
        BtnDownloadFile.setName("BtnDownloadFile"); // NOI18N
        BtnDownloadFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDownloadFileActionPerformed(evt);
            }
        });
        panelisi6.add(BtnDownloadFile);
        BtnDownloadFile.setBounds(125, 40, 130, 30);

        BtnDownloadBukaFile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/preview-16x16.png"))); // NOI18N
        BtnDownloadBukaFile.setMnemonic('F');
        BtnDownloadBukaFile.setText("Download & Buka File");
        BtnDownloadBukaFile.setToolTipText("Alt+F");
        BtnDownloadBukaFile.setName("BtnDownloadBukaFile"); // NOI18N
        BtnDownloadBukaFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDownloadBukaFileActionPerformed(evt);
            }
        });
        panelisi6.add(BtnDownloadBukaFile);
        BtnDownloadBukaFile.setBounds(265, 40, 175, 30);

        internalFrame9.add(panelisi6, java.awt.BorderLayout.CENTER);

        WindowURLSertisign.getContentPane().add(internalFrame9, java.awt.BorderLayout.CENTER);

        WindowPhrase.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        WindowPhrase.setModal(true);
        WindowPhrase.setName("WindowPhrase"); // NOI18N
        WindowPhrase.setUndecorated(true);
        WindowPhrase.setResizable(false);

        internalFrame8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ E-Sign / Tanda Tangan Elektronik ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame8.setName("internalFrame8"); // NOI18N
        internalFrame8.setLayout(new java.awt.BorderLayout());

        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel45.setText("%");
        jLabel45.setName("jLabel45"); // NOI18N
        internalFrame8.add(jLabel45, java.awt.BorderLayout.CENTER);

        panelisi5.setName("panelisi5"); // NOI18N
        panelisi5.setPreferredSize(new java.awt.Dimension(100, 44));
        panelisi5.setLayout(null);

        BtnClosePhrase.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnClosePhrase.setMnemonic('U');
        BtnClosePhrase.setText("Batal");
        BtnClosePhrase.setToolTipText("Alt+U");
        BtnClosePhrase.setName("BtnClosePhrase"); // NOI18N
        BtnClosePhrase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnClosePhraseActionPerformed(evt);
            }
        });
        panelisi5.add(BtnClosePhrase);
        BtnClosePhrase.setBounds(200, 40, 100, 30);

        BtnSimpanTandaTangan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpanTandaTangan.setMnemonic('S');
        BtnSimpanTandaTangan.setText("Simpan");
        BtnSimpanTandaTangan.setToolTipText("Alt+S");
        BtnSimpanTandaTangan.setName("BtnSimpanTandaTangan"); // NOI18N
        BtnSimpanTandaTangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanTandaTanganActionPerformed(evt);
            }
        });
        panelisi5.add(BtnSimpanTandaTangan);
        BtnSimpanTandaTangan.setBounds(10, 40, 100, 30);

        jLabel46.setText("Masukkan Passphrase :");
        jLabel46.setName("jLabel46"); // NOI18N
        panelisi5.add(jLabel46);
        jLabel46.setBounds(0, 10, 130, 23);

        Phrase.setForeground(new java.awt.Color(0, 0, 0));
        Phrase.setName("Phrase"); // NOI18N
        Phrase.setOpaque(true);
        panelisi5.add(Phrase);
        Phrase.setBounds(134, 10, 160, 23);

        internalFrame8.add(panelisi5, java.awt.BorderLayout.CENTER);

        WindowPhrase.getContentPane().add(internalFrame8, java.awt.BorderLayout.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Resep Yang Ditebus Keluar Oleh Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbResep.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbResep.setComponentPopupMenu(Popup2);
        tbResep.setName("tbResep"); // NOI18N
        Scroll.setViewportView(tbResep);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnResep.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/item (copy).png"))); // NOI18N
        BtnResep.setMnemonic('R');
        BtnResep.setText("Resep");
        BtnResep.setToolTipText("Alt+R");
        BtnResep.setName("BtnResep"); // NOI18N
        BtnResep.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnResep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnResepActionPerformed(evt);
            }
        });
        panelGlass8.add(BtnResep);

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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(85, 30));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(100, 30));
        panelGlass8.add(LCount);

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

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(53, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-02-2026 07:47:26" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(132, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-02-2026 07:47:26" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(132, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(230, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('4');
        BtnCari.setToolTipText("Alt+4");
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

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tabMode.getRowCount()==0){
             JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
             TCari.requestFocus();
        }else if(tbResep.getSelectedRow()>-1){
            if(!tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().equals("")){
                Sequel.meghapus("resep_luar","no_resep",tbResep.getValueAt(tbResep.getSelectedRow(),0).toString());
                runBackground(() ->tampil());
            }else{
                JOptionPane.showMessageDialog(null,"Maaf, Gagal menghapus resep. Pilih dulu data yang mau dihapus. Klik data Nomor Resep untuk memilih...!!!!");
            }   
        }
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnResep,BtnPrint);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }else{Valid.pindah(evt,BtnPrint,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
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
                                        append("<td valign='top' colspan='4' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT YANG DITEBUS KELUAR OLEH PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,3).toString()).append("</td>").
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

                        f = new File("DaftarResepObatYangDitebusKeluarOlehPasien.html");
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
                                            append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT YANG DITEBUS KELUAR OLEH PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,3).toString()).append("</td>").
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

                        f = new File("DaftarResepObatYangDitebusKeluarOlehPasien.wps");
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
                                            append("<font size='2' face='Tahoma'>DAFTAR RESEP OBAT YANG DITEBUS KELUAR OLEH PASIEN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>No.Resep</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Tgl.Resep</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Pasien</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Dokter Peresep</b></td>").
                                    append("</tr>");
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("<tr class='isi'>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,0).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,1).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,2).toString()).append("</td>").
                                            append("<td valign='top'>").append(tbResep.getValueAt(i,3).toString()).append("</td>").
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

                        f = new File("DaftarResepObatYangDitebusKeluarOlehPasien.xls");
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
                            "\"No.Resep\";\"Tgl.Resep\";\"Pasien\";\"Dokter Peresep\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbResep.getValueAt(i,0).toString()).append("\";\"").append(tbResep.getValueAt(i,1).toString()).append("\";\"").append(tbResep.getValueAt(i,2).toString()).append("\";\"").append(tbResep.getValueAt(i,3).toString()).append("\"\n");
                        }
                        f = new File("DaftarResepObatYangDitebusKeluarOlehPasien.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 5 (Jasper)":
                        if(ceksukses==false){
                            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));        
                            StringBuilder iyemcetak = new StringBuilder();

                            for(int i=0;i<tabMode.getRowCount();i++){  
                                iyemcetak.append("{").
                                                append("\"temp1\":\"").append(Valid.teksJson(tabMode.getValueAt(i,0).toString())).append("\",").
                                                append("\"temp2\":\"").append(Valid.teksJson(tabMode.getValueAt(i,1).toString())).append("\",").
                                                append("\"temp3\":\"").append(Valid.teksJson(tabMode.getValueAt(i,2).toString())).append("\",").
                                                append("\"temp4\":\"").append(Valid.teksJson(tabMode.getValueAt(i,3).toString())).append("\"").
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
                            Valid.MyReportjson("rptResepLuar.jasper","report","::[ Daftar Resep Obat Yang Ditebus Keluar Oleh Pasien ]::",iyemcetak,param);
                            iyemcetak=null;
                            this.setCursor(Cursor.getDefaultCursor());
                        }else{
                            JOptionPane.showMessageDialog(null,"Masih proses menampilkan data, harap tunggu terlebih dahulu...!");
                        }
                        break;
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
        }        
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnKeluar);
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
            Valid.pindah(evt, BtnCari, TCari);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void NoResepUbah3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoResepUbah3KeyPressed
        Valid.pindah(evt, BtnKeluarInput3, BtnSimpanInput3);
    }//GEN-LAST:event_NoResepUbah3KeyPressed

    private void BtnSimpanInput3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanInput3ActionPerformed
        if(NoResepUbah3.getText().trim().equals("")||(tbTambahan.getRowCount()<=0)){
            Valid.textKosong(NoResepUbah3,"Data");
        }else{
            Sequel.queryu2("delete from resep_luar_obat where no_resep=?",1,new String[]{NoResepUbah3.getText()});
            for(i=0;i<tbTambahan.getRowCount();i++){
                Sequel.menyimpan("resep_luar_obat","?,?,?,?",4,new String[]{
                    NoResepUbah3.getText(),tbTambahan.getValueAt(i,0).toString(),tbTambahan.getValueAt(i,2).toString(),tbTambahan.getValueAt(i,3).toString()
                });
            }
            
            runBackground(() ->tampil());
            WindowInput3.dispose();
        }
    }//GEN-LAST:event_BtnSimpanInput3ActionPerformed

    private void BtnKeluarInput3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarInput3ActionPerformed
        WindowInput3.dispose();
    }//GEN-LAST:event_BtnKeluarInput3ActionPerformed

    private void tbTambahanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbTambahanKeyPressed
        if(tbTambahan.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_RIGHT){
                i=tbTambahan.getSelectedColumn();
                if(i==3){
                    pilihan=1;
                    if (aturanpakai == null || !aturanpakai.isDisplayable()) {
                        aturanpakai=new DlgCariAturanPakai(null,false);
                        aturanpakai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        aturanpakai.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                if(aturanpakai.getTable().getSelectedRow()!= -1){
                                    if(pilihan==1){
                                        tbTambahan.setValueAt(aturanpakai.getTable().getValueAt(aturanpakai.getTable().getSelectedRow(),0).toString(),tbTambahan.getSelectedRow(),3);
                                        tbTambahan.requestFocus();
                                    }else if(pilihan==2){
                                        tbTambahan1.setValueAt(aturanpakai.getTable().getValueAt(aturanpakai.getTable().getSelectedRow(),0).toString(),tbTambahan1.getSelectedRow(),2);
                                        tbTambahan1.requestFocus();
                                    }
                                }
                                aturanpakai=null;
                            }
                        });

                        aturanpakai.setSize(internalFrame4.getWidth()-20,internalFrame4.getHeight()-20);
                        aturanpakai.setLocationRelativeTo(internalFrame4);
                    }
                    if (aturanpakai == null) return;

                    if (aturanpakai.isVisible()) {
                        aturanpakai.toFront();
                        return;
                    }
                    aturanpakai.setVisible(true);
                }
            }
        }            
    }//GEN-LAST:event_tbTambahanKeyPressed

    private void tbTambahan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbTambahan1KeyPressed
        if(tbTambahan1.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_RIGHT){
                i=tbTambahan1.getSelectedColumn();
                if(i==2){
                    pilihan=2;
                    if (aturanpakai == null || !aturanpakai.isDisplayable()) {
                        aturanpakai=new DlgCariAturanPakai(null,false);
                        aturanpakai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                        aturanpakai.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                if(aturanpakai.getTable().getSelectedRow()!= -1){
                                    if(pilihan==1){
                                        tbTambahan.setValueAt(aturanpakai.getTable().getValueAt(aturanpakai.getTable().getSelectedRow(),0).toString(),tbTambahan.getSelectedRow(),3);
                                        tbTambahan.requestFocus();
                                    }else if(pilihan==2){
                                        tbTambahan1.setValueAt(aturanpakai.getTable().getValueAt(aturanpakai.getTable().getSelectedRow(),0).toString(),tbTambahan1.getSelectedRow(),2);
                                        tbTambahan1.requestFocus();
                                    }
                                }
                                aturanpakai=null;
                            }
                        });

                        aturanpakai.setSize(internalFrame5.getWidth()-20,internalFrame5.getHeight()-20);
                        aturanpakai.setLocationRelativeTo(internalFrame5);
                    }
                    if (aturanpakai == null) return;

                    if (aturanpakai.isVisible()) {
                        aturanpakai.toFront();
                        return;
                    }
                    aturanpakai.setVisible(true);
                }
            }
        } 
    }//GEN-LAST:event_tbTambahan1KeyPressed

    private void NoResepUbah4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoResepUbah4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoResepUbah4KeyPressed

    private void BtnSimpanInput4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanInput4ActionPerformed
       if(NoResepUbah4.getText().trim().equals("")||(tbTambahan1.getRowCount()<=0)){
            Valid.textKosong(NoResepUbah4,"Data");
        }else{
            for(i=0;i<tbTambahan1.getRowCount();i++){
                Sequel.queryu2("update resep_luar_racikan set aturan_pakai=?,nama_racik=? where no_resep=? and no_racik=?",4,new String[]{
                    tbTambahan1.getValueAt(i,2).toString(),tbTambahan1.getValueAt(i,1).toString(),NoResepUbah4.getText(),tbTambahan1.getValueAt(i,0).toString()
                });
            }
            
            runBackground(() ->tampil());
            WindowInput4.dispose();
        }
    }//GEN-LAST:event_BtnSimpanInput4ActionPerformed

    private void BtnKeluarInput4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarInput4ActionPerformed
        WindowInput4.dispose();
    }//GEN-LAST:event_BtnKeluarInput4ActionPerformed

    private void ppUbahAturanPakaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppUbahAturanPakaiActionPerformed
        if(tabMode.getRowCount()==0){
             JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
             TCari.requestFocus();
        }else if(tbResep.getSelectedRow()>-1){
            if(!tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().equals("")){
                NoResepUbah3.setText(tbResep.getValueAt(tbResep.getSelectedRow(),0).toString());
                runBackground(() ->tampilresep());
                WindowInput3.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                WindowInput3.setLocationRelativeTo(internalFrame1);
                WindowInput3.setVisible(true);
            }
        }
    }//GEN-LAST:event_ppUbahAturanPakaiActionPerformed

    private void ppUbahAturanPakai1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ppUbahAturanPakai1ActionPerformed
        if(tabMode.getRowCount()==0){
             JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
             TCari.requestFocus();
        }else if(tbResep.getSelectedRow()>-1){
            if(!tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().equals("")){
                NoResepUbah4.setText(tbResep.getValueAt(tbResep.getSelectedRow(),0).toString());
                runBackground(() ->tampilresep2());
                WindowInput4.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                WindowInput4.setLocationRelativeTo(internalFrame1);
                WindowInput4.setVisible(true);
            }
        }
    }//GEN-LAST:event_ppUbahAturanPakai1ActionPerformed

    private void BtnResepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnResepActionPerformed
        String pilihan =(String)JOptionPane.showInputDialog(null,"Silahkan pilih cetakan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan","Laporan PDF E-Sign","Laporan PDF Sertisign"},"Laporan");
        if(pilihan==null){
            pilihan="";
        }
        if(pilihan.equals("Laporan")){
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                TCari.requestFocus();
            }else if(tbResep.getSelectedRow()>-1){
                if(!tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().equals("")){
                    try{
                        ps=koneksi.prepareStatement("select resep_luar.no_resep,resep_luar.tgl_perawatan,resep_luar.jam,reg_periksa.kd_pj,"+
                                " resep_luar.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_luar.kd_dokter,dokter.nm_dokter "+
                                " from resep_luar inner join reg_periksa on resep_luar.no_rawat=reg_periksa.no_rawat "+
                                " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                " inner join dokter on resep_luar.kd_dokter=dokter.kd_dokter where resep_luar.no_resep=? ");
                        try{
                            ps.setString(1,tbResep.getValueAt(tbResep.getSelectedRow(),0).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                i=0;
                                StringBuilder iyemcetak = new StringBuilder();
                                ps2=koneksi.prepareStatement(
                                    "select databarang.kode_brng,databarang.nama_brng,resep_luar_obat.jml,kodesatuan.satuan,"+
                                    "resep_luar_obat.aturan_pakai from resep_luar_obat inner join databarang on resep_luar_obat.kode_brng=databarang.kode_brng "+
                                    "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_obat.no_resep=? order by databarang.kode_brng");
                                try {
                                    ps2.setString(1,rs.getString("no_resep"));
                                    rs2=ps2.executeQuery();
                                    while(rs2.next()){
                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nama_brng"))).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rs2.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rs2.getString("jml"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rs2.getString("satuan"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notifikasi : "+e);
                                } finally{
                                    if(rs2!=null){
                                        rs2.close();
                                    }
                                    if(ps2!=null){
                                        ps2.close();
                                    }
                                }

                                psracikan=koneksi.prepareStatement(
                                        "select resep_luar_racikan.no_racik,resep_luar_racikan.nama_racik,"+
                                        "resep_luar_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                        "resep_luar_racikan.jml_dr,resep_luar_racikan.aturan_pakai,"+
                                        "resep_luar_racikan.keterangan from resep_luar_racikan inner join metode_racik "+
                                        "on resep_luar_racikan.kd_racik=metode_racik.kd_racik where "+
                                        "resep_luar_racikan.no_resep=? order by resep_luar_racikan.no_racik");
                                try {
                                    psracikan.setString(1,rs.getString("no_resep"));
                                    rsracikan=psracikan.executeQuery();
                                    while(rsracikan.next()){
                                        rincianobat="";
                                        ps2=koneksi.prepareStatement(
                                            "select databarang.kode_brng,databarang.nama_brng,resep_luar_racikan_detail.jml,kodesatuan.satuan from "+
                                            "resep_luar_racikan_detail inner join databarang on resep_luar_racikan_detail.kode_brng=databarang.kode_brng "+
                                            "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_racikan_detail.no_resep=? and "+
                                            "resep_luar_racikan_detail.no_racik=? order by databarang.kode_brng");
                                        try{
                                            ps2.setString(1,rs.getString("no_resep"));
                                            ps2.setString(2,rsracikan.getString("no_racik"));
                                            rs2=ps2.executeQuery();
                                            while(rs2.next()){
                                                rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+" "+rs2.getString("satuan")+","+rincianobat;
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi Detail Racikan : "+e);
                                        } finally{
                                            if(rs2!=null){
                                                rs2.close();
                                            }
                                            if(ps2!=null){
                                                ps2.close();
                                            }
                                        }

                                        rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                        iyemcetak.append("{").
                                                        append("\"no\":\"").append(i).append("\",").
                                                        append("\"temp1\":\"").append(Valid.teksJson(rsracikan.getString("no_racik")+". "+rsracikan.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                        append("\"temp2\":\"").append(Valid.teksJson(rsracikan.getString("aturan_pakai"))).append("\",").
                                                        append("\"temp3\":\"").append(Valid.teksJson(rsracikan.getString("jml_dr"))).append("\",").
                                                        append("\"temp4\":\"").append(Valid.teksJson(rsracikan.getString("metode"))).append("\"").
                                                    append("},");
                                        i++;
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif Racikan : "+e);
                                } finally{
                                    if(rsracikan!=null){
                                        rsracikan.close();
                                    }
                                    if(psracikan!=null){
                                        psracikan.close();
                                    }
                                }
                                Map<String, Object> param = new HashMap<>();
                                param.put("namars",akses.getnamars());
                                param.put("alamatrs",akses.getalamatrs());
                                param.put("kotars",akses.getkabupatenrs());
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("emailrs",akses.getemailrs());
                                param.put("kontakrs",akses.getkontakrs());
                                param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",rs.getString("kd_pj")));
                                param.put("propinsirs",akses.getpropinsirs());
                                param.put("tanggal",Valid.SetTgl(rs.getString("tgl_perawatan")+""));
                                param.put("norawat",rs.getString("no_rawat"));
                                param.put("pasien",rs.getString("nm_pasien"));
                                param.put("norm",rs.getString("no_rkm_medis"));
                                param.put("peresep",rs.getString("nm_dokter"));
                                param.put("noresep",rs.getString("no_resep"));
                                finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",rs.getString("kd_dokter"));
                                param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nm_dokter")+"\nID "+(finger.equals("")?rs.getString("kd_dokter"):finger)+"\n"+Valid.SetTgl(rs.getString("tgl_perawatan")+""));
                                param.put("jam",rs.getString("jam"));
                                param.put("logo",Sequel.cariGambar("select setting.logo from setting"));

                                Valid.MyReportjson("rptLembarResepLuar.jasper","report","::[ Lembar Resep Obat Yang Ditebus Keluar Oleh Pasien ]::",iyemcetak,param);
                                iyemcetak=null;
                                this.setCursor(Cursor.getDefaultCursor());
                            }
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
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
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Gagal mencetak resep. Pilih dulu data yang mau dicetak. Klik data Nomor Resep untuk memilih...!!!!");
                }
            }
        }else if(pilihan.equals("Laporan PDF E-Sign")){
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                TCari.requestFocus();
            }else if(tbResep.getSelectedRow()>-1){
                if(!tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().equals("")){
                    boolean bisatandatangan=false;
                    try{
                        ps=koneksi.prepareStatement("select resep_luar.no_resep,resep_luar.tgl_perawatan,resep_luar.jam,reg_periksa.kd_pj,"+
                                " resep_luar.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_luar.kd_dokter,dokter.nm_dokter "+
                                " from resep_luar inner join reg_periksa on resep_luar.no_rawat=reg_periksa.no_rawat "+
                                " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                " inner join dokter on resep_luar.kd_dokter=dokter.kd_dokter where resep_luar.no_resep=? ");
                        try{
                            ps.setString(1,tbResep.getValueAt(tbResep.getSelectedRow(),0).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                if(akses.getkode().equals(rs.getString("kd_dokter"))){
                                    bisatandatangan=true;
                                }
                            }
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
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
                    if(bisatandatangan){
                        WindowPhrase.setAlwaysOnTop(true);
                        WindowPhrase.setLocationRelativeTo(internalFrame1);
                        WindowPhrase.setVisible(true);
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Gagal mencetak resep. Pilih dulu data yang mau dicetak. Klik data Nomor Resep untuk memilih...!!!!");
                }
            }
        }else if(pilihan.equals("Laporan PDF Sertisign")){
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                TCari.requestFocus();
            }else if(tbResep.getSelectedRow()>-1){
                if(!tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().equals("")){
                    try{
                        ps=koneksi.prepareStatement("select resep_luar.no_resep,resep_luar.tgl_perawatan,resep_luar.jam,reg_periksa.kd_pj,"+
                                " resep_luar.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_luar.kd_dokter,dokter.nm_dokter "+
                                " from resep_luar inner join reg_periksa on resep_luar.no_rawat=reg_periksa.no_rawat "+
                                " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                " inner join dokter on resep_luar.kd_dokter=dokter.kd_dokter where resep_luar.no_resep=? ");
                        try{
                            ps.setString(1,tbResep.getValueAt(tbResep.getSelectedRow(),0).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                if(akses.getkode().equals(rs.getString("kd_dokter"))){
                                    i=0;
                                    StringBuilder iyemcetak = new StringBuilder();
                                    ps2=koneksi.prepareStatement(
                                        "select databarang.kode_brng,databarang.nama_brng,resep_luar_obat.jml,kodesatuan.satuan,"+
                                        "resep_luar_obat.aturan_pakai from resep_luar_obat inner join databarang on resep_luar_obat.kode_brng=databarang.kode_brng "+
                                        "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_obat.no_resep=? order by databarang.kode_brng");
                                    try {
                                        ps2.setString(1,rs.getString("no_resep"));
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            iyemcetak.append("{").
                                                            append("\"no\":\"").append(i).append("\",").
                                                            append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nama_brng"))).append("\",").
                                                            append("\"temp2\":\"").append(Valid.teksJson(rs2.getString("aturan_pakai"))).append("\",").
                                                            append("\"temp3\":\"").append(Valid.teksJson(rs2.getString("jml"))).append("\",").
                                                            append("\"temp4\":\"").append(Valid.teksJson(rs2.getString("satuan"))).append("\"").
                                                        append("},");
                                            i++;
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi : "+e);
                                    } finally{
                                        if(rs2!=null){
                                            rs2.close();
                                        }
                                        if(ps2!=null){
                                            ps2.close();
                                        }
                                    }

                                    psracikan=koneksi.prepareStatement(
                                            "select resep_luar_racikan.no_racik,resep_luar_racikan.nama_racik,"+
                                            "resep_luar_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                            "resep_luar_racikan.jml_dr,resep_luar_racikan.aturan_pakai,"+
                                            "resep_luar_racikan.keterangan from resep_luar_racikan inner join metode_racik "+
                                            "on resep_luar_racikan.kd_racik=metode_racik.kd_racik where "+
                                            "resep_luar_racikan.no_resep=? order by resep_luar_racikan.no_racik");
                                    try {
                                        psracikan.setString(1,rs.getString("no_resep"));
                                        rsracikan=psracikan.executeQuery();
                                        while(rsracikan.next()){
                                            rincianobat="";
                                            ps2=koneksi.prepareStatement(
                                                "select databarang.kode_brng,databarang.nama_brng,resep_luar_racikan_detail.jml,kodesatuan.satuan from "+
                                                "resep_luar_racikan_detail inner join databarang on resep_luar_racikan_detail.kode_brng=databarang.kode_brng "+
                                                "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_racikan_detail.no_resep=? and "+
                                                "resep_luar_racikan_detail.no_racik=? order by databarang.kode_brng");
                                            try{
                                                ps2.setString(1,rs.getString("no_resep"));
                                                ps2.setString(2,rsracikan.getString("no_racik"));
                                                rs2=ps2.executeQuery();
                                                while(rs2.next()){
                                                    rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+" "+rs2.getString("satuan")+","+rincianobat;
                                                }
                                            } catch (Exception e) {
                                                System.out.println("Notifikasi Detail Racikan : "+e);
                                            } finally{
                                                if(rs2!=null){
                                                    rs2.close();
                                                }
                                                if(ps2!=null){
                                                    ps2.close();
                                                }
                                            }

                                            rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                            iyemcetak.append("{").
                                                            append("\"no\":\"").append(i).append("\",").
                                                            append("\"temp1\":\"").append(Valid.teksJson(rsracikan.getString("no_racik")+". "+rsracikan.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                            append("\"temp2\":\"").append(Valid.teksJson(rsracikan.getString("aturan_pakai"))).append("\",").
                                                            append("\"temp3\":\"").append(Valid.teksJson(rsracikan.getString("jml_dr"))).append("\",").
                                                            append("\"temp4\":\"").append(Valid.teksJson(rsracikan.getString("metode"))).append("\"").
                                                        append("},");
                                            i++;
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notif Racikan : "+e);
                                    } finally{
                                        if(rsracikan!=null){
                                            rsracikan.close();
                                        }
                                        if(psracikan!=null){
                                            psracikan.close();
                                        }
                                    }
                                    Map<String, Object> param = new HashMap<>();
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("emailrs",akses.getemailrs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",rs.getString("kd_pj")));
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("tanggal",Valid.SetTgl(rs.getString("tgl_perawatan")+""));
                                    param.put("norawat",rs.getString("no_rawat"));
                                    param.put("pasien",rs.getString("nm_pasien"));
                                    param.put("norm",rs.getString("no_rkm_medis"));
                                    param.put("peresep",rs.getString("nm_dokter"));
                                    param.put("noresep",rs.getString("no_resep"));
                                    param.put("finger","#1A");
                                    param.put("jam",rs.getString("jam"));
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));

                                    if(Valid.MyReportjsonPDF2("rptLembarResepLuarTTE.jasper","report","::[ Lembar Resep Obat Yang Ditebus Keluar Oleh Pasien ]::",iyemcetak,param)){
                                        File f = new File("./report/rptLembarResepLuarTTE.pdf");
                                        try {
                                            HttpPost post = new HttpPost(koneksiDB.URLAPISERTISIGN());
                                            post.addHeader("apikey",koneksiDB.APIKEYSERTISIGN());
                                            post.addHeader("Accept","application/json");
                                            MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create()
                                                .addBinaryBody("document", f, ContentType.APPLICATION_PDF, f.getName())
                                                .addTextBody("signer",Sequel.cariIsi("select dokter.email from dokter where dokter.kd_dokter=?", akses.getkode()))
                                                .addTextBody("keyword","#1A")
                                                .addTextBody("qrValue","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+rs.getString("nm_dokter")+"\nID "+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\n"+Valid.SetTgl(rs.getString("tgl_perawatan")+""))
                                                .addTextBody("w", "40")
                                                .addTextBody("h", "40");
                                            HttpEntity entity = entityBuilder.build();
                                            post.setEntity(entity);
                                            System.out.println("URL Kirim File : "+koneksiDB.URLAPISERTISIGN());
                                            try (CloseableHttpClient httpClient = HttpClients.createDefault(); CloseableHttpResponse response = httpClient.execute(post)) {
                                                if (response.getCode() == 200) {
                                                    json=EntityUtils.toString(response.getEntity());
                                                    System.out.println("Respon Kirim File : " + json);
                                                    root = mapper.readTree(json);
                                                    System.out.println("Id File : " +root.path("data").path("transaction_id").asText());
                                                    System.out.println("URL Callback File : "+koneksiDB.URLDOKUMENSERTISIGN()+"/"+root.path("data").path("transaction_id").asText()+".pdf");
                                                    URLSertisign.setText(koneksiDB.URLDOKUMENSERTISIGN()+"/"+root.path("data").path("transaction_id").asText()+".pdf");
                                                    WindowURLSertisign.setAlwaysOnTop(true);
                                                    WindowURLSertisign.setLocationRelativeTo(internalFrame1);
                                                    WindowURLSertisign.setVisible(true);
                                                } else {
                                                    json=EntityUtils.toString(response.getEntity());
                                                    System.out.println("Notifikasi : " + json);
                                                    JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal, kode : "+response.getCode()+"\n"+json);
                                                }
                                            } catch (Exception a) {
                                                System.out.println("Notifikasi : " + a);
                                                JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal : "+a);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi : " + e);
                                            JOptionPane.showMessageDialog(null,"Pengiriman ke Sertisign gagal : "+e);
                                        }
                                    }
                                    iyemcetak=null;
                                    this.setCursor(Cursor.getDefaultCursor());
                                }else{
                                    JOptionPane.showMessageDialog(null,"Hanya bisa ditandatangani oleh dokter yang bersangkutan..!!");
                                }
                            }
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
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
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Gagal mencetak resep. Pilih dulu data yang mau dicetak. Klik data Nomor Resep untuk memilih...!!!!");
                }
            }
        }
    }//GEN-LAST:event_BtnResepActionPerformed

    private void BtnCloseUrlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseUrlActionPerformed
        URLSertisign.setText("");
        WindowURLSertisign.dispose();
    }//GEN-LAST:event_BtnCloseUrlActionPerformed

    private void BtnBukaURLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBukaURLActionPerformed
        try {
            Desktop.getDesktop().browse(new URI(URLSertisign.getText()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnBukaURLActionPerformed

    private void BtnDownloadFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("InventoryCariResepLuar"+tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "InventoryCariResepLuar"+tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadFileActionPerformed

    private void BtnDownloadBukaFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDownloadBukaFileActionPerformed
        try {
            URL url = new URL(URLSertisign.getText());
            try (ReadableByteChannel readableByteChannel = Channels.newChannel(url.openStream()); FileOutputStream fileOutputStream = new FileOutputStream("InventoryCariResepLuar"+tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf")) {
                fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            }
            System.out.println("Download Selesai : " + "InventoryCariResepLuar"+tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf");
            Desktop.getDesktop().browse(new File("InventoryCariResepLuar"+tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rootPane,"File belum tersedia, silahkan tunggu & ulangi beberapa saat lagi..!!");
            System.out.println("Notifikasi : " + e);
        }
    }//GEN-LAST:event_BtnDownloadBukaFileActionPerformed

    private void BtnClosePhraseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnClosePhraseActionPerformed
        Phrase.setText("");
        WindowPhrase.dispose();
    }//GEN-LAST:event_BtnClosePhraseActionPerformed

    private void BtnSimpanTandaTanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanTandaTanganActionPerformed
        if(Phrase.getText().equals("")){
            Valid.textKosong(Phrase,"Phrase");
        }else{
            if(tabMode.getRowCount()==0){
                JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");
                TCari.requestFocus();
            }else if(tbResep.getSelectedRow()>-1){
                if(!tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().equals("")){
                    try{
                        ps=koneksi.prepareStatement("select resep_luar.no_resep,resep_luar.tgl_perawatan,resep_luar.jam,reg_periksa.kd_pj,"+
                                " resep_luar.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_luar.kd_dokter,dokter.nm_dokter "+
                                " from resep_luar inner join reg_periksa on resep_luar.no_rawat=reg_periksa.no_rawat "+
                                " inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                                " inner join dokter on resep_luar.kd_dokter=dokter.kd_dokter where resep_luar.no_resep=? ");
                        try{
                            ps.setString(1,tbResep.getValueAt(tbResep.getSelectedRow(),0).toString());
                            rs=ps.executeQuery();
                            if(rs.next()){
                                if(akses.getkode().equals(rs.getString("kd_dokter"))){
                                    i=0;
                                    StringBuilder iyemcetak = new StringBuilder();
                                    ps2=koneksi.prepareStatement(
                                        "select databarang.kode_brng,databarang.nama_brng,resep_luar_obat.jml,kodesatuan.satuan,"+
                                        "resep_luar_obat.aturan_pakai from resep_luar_obat inner join databarang on resep_luar_obat.kode_brng=databarang.kode_brng "+
                                        "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_obat.no_resep=? order by databarang.kode_brng");
                                    try {
                                        ps2.setString(1,rs.getString("no_resep"));
                                        rs2=ps2.executeQuery();
                                        while(rs2.next()){
                                            iyemcetak.append("{").
                                                            append("\"no\":\"").append(i).append("\",").
                                                            append("\"temp1\":\"").append(Valid.teksJson(rs2.getString("nama_brng"))).append("\",").
                                                            append("\"temp2\":\"").append(Valid.teksJson(rs2.getString("aturan_pakai"))).append("\",").
                                                            append("\"temp3\":\"").append(Valid.teksJson(rs2.getString("jml"))).append("\",").
                                                            append("\"temp4\":\"").append(Valid.teksJson(rs2.getString("satuan"))).append("\"").
                                                        append("},");
                                            i++;
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notifikasi : "+e);
                                    } finally{
                                        if(rs2!=null){
                                            rs2.close();
                                        }
                                        if(ps2!=null){
                                            ps2.close();
                                        }
                                    }

                                    psracikan=koneksi.prepareStatement(
                                            "select resep_luar_racikan.no_racik,resep_luar_racikan.nama_racik,"+
                                            "resep_luar_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                                            "resep_luar_racikan.jml_dr,resep_luar_racikan.aturan_pakai,"+
                                            "resep_luar_racikan.keterangan from resep_luar_racikan inner join metode_racik "+
                                            "on resep_luar_racikan.kd_racik=metode_racik.kd_racik where "+
                                            "resep_luar_racikan.no_resep=? order by resep_luar_racikan.no_racik");
                                    try {
                                        psracikan.setString(1,rs.getString("no_resep"));
                                        rsracikan=psracikan.executeQuery();
                                        while(rsracikan.next()){
                                            rincianobat="";
                                            ps2=koneksi.prepareStatement(
                                                "select databarang.kode_brng,databarang.nama_brng,resep_luar_racikan_detail.jml,kodesatuan.satuan from "+
                                                "resep_luar_racikan_detail inner join databarang on resep_luar_racikan_detail.kode_brng=databarang.kode_brng "+
                                                "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_racikan_detail.no_resep=? and "+
                                                "resep_luar_racikan_detail.no_racik=? order by databarang.kode_brng");
                                            try{
                                                ps2.setString(1,rs.getString("no_resep"));
                                                ps2.setString(2,rsracikan.getString("no_racik"));
                                                rs2=ps2.executeQuery();
                                                while(rs2.next()){
                                                    rincianobat=rs2.getString("nama_brng")+" "+rs2.getString("jml")+" "+rs2.getString("satuan")+","+rincianobat;
                                                }
                                            } catch (Exception e) {
                                                System.out.println("Notifikasi Detail Racikan : "+e);
                                            } finally{
                                                if(rs2!=null){
                                                    rs2.close();
                                                }
                                                if(ps2!=null){
                                                    ps2.close();
                                                }
                                            }

                                            rincianobat = rincianobat.substring(0,rincianobat.length() - 1);

                                            iyemcetak.append("{").
                                                            append("\"no\":\"").append(i).append("\",").
                                                            append("\"temp1\":\"").append(Valid.teksJson(rsracikan.getString("no_racik")+". "+rsracikan.getString("nama_racik")+" ("+rincianobat+")")).append("\",").
                                                            append("\"temp2\":\"").append(Valid.teksJson(rsracikan.getString("aturan_pakai"))).append("\",").
                                                            append("\"temp3\":\"").append(Valid.teksJson(rsracikan.getString("jml_dr"))).append("\",").
                                                            append("\"temp4\":\"").append(Valid.teksJson(rsracikan.getString("metode"))).append("\"").
                                                        append("},");
                                            i++;
                                        }
                                    } catch (Exception e) {
                                        System.out.println("Notif Racikan : "+e);
                                    } finally{
                                        if(rsracikan!=null){
                                            rsracikan.close();
                                        }
                                        if(psracikan!=null){
                                            psracikan.close();
                                        }
                                    }
                                    Map<String, Object> param = new HashMap<>();
                                    param.put("namars",akses.getnamars());
                                    param.put("alamatrs",akses.getalamatrs());
                                    param.put("kotars",akses.getkabupatenrs());
                                    param.put("propinsirs",akses.getpropinsirs());
                                    param.put("emailrs",akses.getemailrs());
                                    param.put("kontakrs",akses.getkontakrs());
                                    param.put("penanggung",Sequel.cariIsi("select penjab.png_jawab from penjab where penjab.kd_pj=?",rs.getString("kd_pj")));
                                    param.put("tanggal",Valid.SetTgl(rs.getString("tgl_perawatan")+""));
                                    param.put("norawat",rs.getString("no_rawat"));
                                    param.put("pasien",rs.getString("nm_pasien"));
                                    param.put("norm",rs.getString("no_rkm_medis"));
                                    param.put("peresep",rs.getString("nm_dokter"));
                                    param.put("noresep",rs.getString("no_resep"));
                                    param.put("finger","#");
                                    param.put("jam",rs.getString("jam"));
                                    param.put("logo",Sequel.cariGambar("select setting.logo from setting"));

                                    if(Valid.MyReportjsonPDF2("rptLembarResepLuarTTE.jasper","report","::[ Lembar Resep Obat Yang Ditebus Keluar Oleh Pasien ]::",iyemcetak,param)){
                                        File f = new File("./report/rptLembarResepLuarTTE.pdf");
                                        try {
                                            HttpPost post = new HttpPost(koneksiDB.URLAKSESFILEESIGN());
                                            post.setHeader("Content-Type", "application/json");
                                            post.addHeader("username", koneksiDB.USERNAMEAPIESIGN());
                                            post.addHeader("password", koneksiDB.PASSAPIESIGN());
                                            post.addHeader("url", koneksiDB.URLAPIESIGN());

                                            byte[] fileContent = Files.readAllBytes(f.toPath());

                                            json="{" +
                                                     "\"file\":\""+Base64.getEncoder().encodeToString(fileContent)+"\"," +
                                                     "\"nik\":\""+Sequel.cariIsi("select pegawai.no_ktp from pegawai where pegawai.nik=?", akses.getkode())+"\"," +
                                                     "\"passphrase\":"+mapper.writeValueAsString(Phrase.getText())+"," +
                                                     "\"tampilan\":\"visible\"," +
                                                     "\"image\":\"false\"," +
                                                     "\"linkQR\":"+mapper.writeValueAsString("Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+" dan ditandatangani secara elektronik oleh "+rs.getString("nm_dokter")+" ID "+rs.getString("kd_dokter")+" Tanggal "+Valid.SetTgl(rs.getString("tgl_perawatan")+""))+"," +
                                                     "\"width\":\"55\"," +
                                                     "\"height\":\"55\"," +
                                                     "\"tag_koordinat\":\"#\"" +
                                                  "}";

                                            System.out.println("URL Akses file :"+koneksiDB.URLAKSESFILEESIGN());
                                            post.setEntity(new StringEntity(json));
                                            try (CloseableHttpClient httpClient = HttpClients.createDefault(); CloseableHttpResponse response = httpClient.execute(post)) {
                                                System.out.println("Response Status : " + response.getCode());
                                                json=EntityUtils.toString(response.getEntity());
                                                root = mapper.readTree(json);
                                                if (response.getCode() == 200) {
                                                    try (FileOutputStream fos = new FileOutputStream(new File("InventoryCariResepLuar"+tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf"))) {
                                                        byte[] fileBytes = Base64.getDecoder().decode(root.path("response").asText());
                                                        fos.write(fileBytes);
                                                        WindowPhrase.dispose();
                                                        JOptionPane.showMessageDialog(null,"Proses tanda tangan berhasil...");
                                                        Desktop.getDesktop().browse(new File("InventoryCariResepLuar"+tbResep.getValueAt(tbResep.getSelectedRow(),0).toString().trim().replaceAll("/","")+".pdf").toURI());
                                                    } catch (Exception e) {
                                                        WindowPhrase.dispose();
                                                        JOptionPane.showMessageDialog(null,"Gagal mengkonversi base64 ke file...");
                                                        System.out.println("Notif : " +e);
                                                    }
                                                } else {
                                                    WindowPhrase.dispose();
                                                    JOptionPane.showMessageDialog(null,"Code : "+root.path("metadata").path("code").asText()+" Pesan : "+root.path("metadata").path("message").asText());
                                                }
                                            } catch (IOException a) {
                                                System.out.println("Notifikasi : " + a);
                                                WindowPhrase.dispose();
                                                JOptionPane.showMessageDialog(null,""+a);
                                            }
                                        } catch (Exception e) {
                                            System.out.println("Notifikasi : " + e);
                                            WindowPhrase.dispose();
                                            JOptionPane.showMessageDialog(null,""+e);
                                        }
                                    }
                                    iyemcetak=null;
                                    this.setCursor(Cursor.getDefaultCursor());
                                }
                            }
                        } catch(Exception ex){
                            System.out.println("Notifikasi : "+ex);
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
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, Gagal mencetak resep. Pilih dulu data yang mau dicetak. Klik data Nomor Resep untuk memilih...!!!!");
                }
            }
            Phrase.setText("");
            json="";
            root=null;
        }
    }//GEN-LAST:event_BtnSimpanTandaTanganActionPerformed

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
            InventoryCariResepLuar dialog = new InventoryCariResepLuar(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBukaURL;
    private widget.Button BtnCari;
    private widget.Button BtnClosePhrase;
    private widget.Button BtnCloseUrl;
    private widget.Button BtnDownloadBukaFile;
    private widget.Button BtnDownloadFile;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnKeluarInput3;
    private widget.Button BtnKeluarInput4;
    private widget.Button BtnPrint;
    private widget.Button BtnResep;
    private widget.Button BtnSimpanInput3;
    private widget.Button BtnSimpanInput4;
    private widget.Button BtnSimpanTandaTangan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.Label LCount;
    private widget.TextBox NoResepUbah3;
    private widget.TextBox NoResepUbah4;
    private widget.PasswordBox Phrase;
    private widget.PopupMenu Popup2;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox URLSertisign;
    private javax.swing.JDialog WindowInput3;
    private javax.swing.JDialog WindowInput4;
    private javax.swing.JDialog WindowPhrase;
    private javax.swing.JDialog WindowURLSertisign;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame4;
    private widget.InternalFrame internalFrame5;
    private widget.InternalFrame internalFrame8;
    private widget.InternalFrame internalFrame9;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private javax.swing.JPanel jPanel3;
    private widget.Label label15;
    private widget.Label label16;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi2;
    private widget.panelisi panelisi5;
    private widget.panelisi panelisi6;
    private widget.MenuItem ppUbahAturanPakai;
    private widget.MenuItem ppUbahAturanPakai1;
    private widget.ScrollPane scrollPane1;
    private widget.ScrollPane scrollPane2;
    private widget.Table tbResep;
    private widget.Table tbTambahan;
    private widget.Table tbTambahan1;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{  
            ps=koneksi.prepareStatement(
                    "select resep_luar.no_resep,resep_luar.tgl_perawatan,resep_luar.jam,resep_luar.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,resep_luar.kd_dokter,dokter.nm_dokter "+
                    "from resep_luar inner join reg_periksa on resep_luar.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on resep_luar.kd_dokter=dokter.kd_dokter where "+
                    "concat(resep_luar.tgl_perawatan,' ',resep_luar.jam) between ? and ? "+
                    (TCari.getText().trim().equals("")?"":"and (resep_luar.no_resep like ? or resep_luar.no_rawat like ? or "+
                    "pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or dokter.nm_dokter like ?) ")+
                    "order by resep_luar.tgl_perawatan,resep_luar.jam");
            try{
                ps.setString(1,Valid.SetTglJam(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTglJam(DTPCari2.getSelectedItem()+""));
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                    ps.setString(5,"%"+TCari.getText().trim()+"%");
                    ps.setString(6,"%"+TCari.getText().trim()+"%");
                    ps.setString(7,"%"+TCari.getText().trim()+"%");
                }
                    
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_resep"),rs.getString("tgl_perawatan")+" "+rs.getString("jam"),
                        rs.getString("no_rawat")+" "+rs.getString("no_rkm_medis")+" "+rs.getString("nm_pasien"),
                        rs.getString("nm_dokter")
                    });
                    tabMode.addRow(new Object[]{"","Jumlah","Nama Obat","Aturan Pakai"});                
                    ps2=koneksi.prepareStatement(
                        "select databarang.kode_brng,databarang.nama_brng,resep_luar_obat.jml,kodesatuan.satuan,"+
                        "resep_luar_obat.aturan_pakai from resep_luar_obat inner join databarang on resep_luar_obat.kode_brng=databarang.kode_brng "+
                        "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_obat.no_resep=? order by databarang.kode_brng");
                    try {
                        ps2.setString(1,rs.getString("no_resep"));
                        rs2=ps2.executeQuery();
                        while(rs2.next()){
                            tabMode.addRow(new Object[]{
                                "",rs2.getString("jml")+" "+rs2.getString("satuan"),rs2.getString("nama_brng"),rs2.getString("aturan_pakai")
                            });
                        }
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    
                    psracikan=koneksi.prepareStatement(
                            "select resep_luar_racikan.no_racik,resep_luar_racikan.nama_racik,"+
                            "resep_luar_racikan.kd_racik,metode_racik.nm_racik as metode,"+
                            "resep_luar_racikan.jml_dr,resep_luar_racikan.aturan_pakai,"+
                            "resep_luar_racikan.keterangan from resep_luar_racikan inner join metode_racik "+
                            "on resep_luar_racikan.kd_racik=metode_racik.kd_racik where "+
                            "resep_luar_racikan.no_resep=? ");
                    try {
                        psracikan.setString(1,rs.getString("no_resep"));
                        rsracikan=psracikan.executeQuery();
                        while(rsracikan.next()){
                            tabMode.addRow(new Object[]{
                                "",rsracikan.getString("jml_dr")+" "+rsracikan.getString("metode"),rsracikan.getString("no_racik")+". "+rsracikan.getString("nama_racik")+", Keterangan : "+rsracikan.getString("keterangan"),rsracikan.getString("aturan_pakai")
                            });
                            
                            ps2=koneksi.prepareStatement(
                                "select databarang.kode_brng,databarang.nama_brng,resep_luar_racikan_detail.jml,kodesatuan.satuan from "+
                                "resep_luar_racikan_detail inner join databarang on resep_luar_racikan_detail.kode_brng=databarang.kode_brng "+
                                "inner join kodesatuan on databarang.kode_sat=kodesatuan.kode_sat where resep_luar_racikan_detail.no_resep=? and "+
                                "resep_luar_racikan_detail.no_racik=? order by databarang.kode_brng");
                            try{ 
                                ps2.setString(1,rs.getString("no_resep"));
                                ps2.setString(2,rsracikan.getString("no_racik"));
                                rs2=ps2.executeQuery();
                                while(rs2.next()){
                                    tabMode.addRow(new Object[]{
                                        "","   "+rs2.getString("jml")+" "+rs2.getString("satuan"),"   "+rs2.getString("nama_brng"),""
                                    });
                                }                                
                            } catch (Exception e) {
                                System.out.println("Notifikasi Detail Racikan : "+e);
                            } finally{
                                if(rs2!=null){
                                    rs2.close();
                                }
                                if(ps2!=null){
                                    ps2.close();
                                }
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Notif Racikan : "+e);
                    } finally{
                        if(rsracikan!=null){
                            rsracikan.close();
                        }
                        if(psracikan!=null){
                            psracikan.close();
                        }
                    }
                }   
                rs.last();
                LCount.setText(""+rs.getRow());
            } catch(Exception ex){
                System.out.println("Notifikasi : "+ex);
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
    }
    
    private void tampilresep() {
        Valid.tabelKosong(tabmodeUbahRacikan);
        try {
            try {
                ps2=koneksi.prepareStatement(
                        "select resep_luar_obat.kode_brng,databarang.nama_brng,resep_luar_obat.jml,resep_luar_obat.aturan_pakai from resep_luar_obat "+
                        "inner join databarang on resep_luar_obat.kode_brng=databarang.kode_brng where resep_luar_obat.no_resep=?");
                ps2.setString(1,NoResepUbah3.getText());
                rs2=ps2.executeQuery();
                while(rs2.next()){
                    tabmodeUbahRacikan.addRow(new Object[]{
                        rs2.getString("kode_brng"),rs2.getString("nama_brng"),rs2.getString("jml"),rs2.getString("aturan_pakai")
                    });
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        } 
    }
    
    private void tampilresep2() {
        Valid.tabelKosong(tabmodeUbahRacikan2);
        try {
            try {
                ps2=koneksi.prepareStatement(
                        "select resep_luar_racikan.no_racik,resep_luar_racikan.nama_racik,resep_luar_racikan.aturan_pakai from resep_luar_racikan where resep_luar_racikan.no_resep=?");
                ps2.setString(1,NoResepUbah4.getText());
                rs2=ps2.executeQuery();
                while(rs2.next()){
                    tabmodeUbahRacikan2.addRow(new Object[]{
                        rs2.getString("no_racik"),rs2.getString("nama_racik"),rs2.getString("aturan_pakai")
                    });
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }

    public void setNoRm(String norwt,Date tgl1) {
        TCari.setText(norwt);
        Valid.SetTgl2(DTPCari1,format.format(tgl1)+" 00:00:00");
        Valid.SetTgl2(DTPCari2,format.format(tgl1)+" 23:59:59");
        runBackground(() ->tampil());
    }
    
    public void isCek(){
        BtnHapus.setEnabled(akses.getresep_luar());
        BtnPrint.setEnabled(akses.getresep_luar());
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
