/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgBangsal.java
 *
 * Created on May 22, 2010, 9:58:42 PM
 */

package kepegawaian;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import fungsi.cachelogo;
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
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.event.WindowAdapter;
import javax.swing.WindowConstants;

/**
 *
 * @author dosen
 */
public final class DlgHarian extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,psketerlambatan;
    private ResultSet rs,rsketerlambatan;
    private String masuk="",pulang="",pilih="";
    private String[] id;
    private String[] tgl;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    
    int no=0,i=0,toleransi=0,terlambat1=0,terlambat2=0;
    private DlgBarcode bar;
    /** Creates new form DlgBangsal
     * @param parent
     * @param modal */
    public DlgHarian(java.awt.Frame parent, boolean modal) {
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
        Object[] row={"NIP","Nama","Shift","Jam Datang","Jam Pulang","Status","Keterlambatan","Durasi","Catatan"};
        tabMode=new DefaultTableModel(null,row){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbBangsal.setModel(tabMode);
        tbBangsal.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbBangsal.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 9; i++) {
            TableColumn column = tbBangsal.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(250);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(120);
            }else if(i==6){
                column.setPreferredWidth(90);
            }else if(i==7){
                column.setPreferredWidth(80);
            }else if(i==8){
                column.setPreferredWidth(250);
            }
        }
        tbBangsal.setDefaultRenderer(Object.class, new WarnaTable());

        Nik.setDocument(new batasInput((int)25).getKata(Nik));
        catatan.setDocument(new batasInput((int)100).getKata(catatan));
        
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
         
        Valid.loadCombo(Departemen,"nama","departemen");
        Departemen.addItem("Semua");
        Departemen.setSelectedItem("Semua");   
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
        DlgInput = new javax.swing.JDialog();
        internalFrame2 = new widget.InternalFrame();
        label2 = new widget.Label();
        BtnClose = new widget.Button();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        jamdatang = new widget.TextBox();
        jampulang = new widget.TextBox();
        label3 = new widget.Label();
        label23 = new widget.Label();
        Nm = new widget.TextBox();
        Cari = new widget.Button();
        Nik = new widget.TextBox();
        tglMasuk = new widget.Tanggal();
        Jam = new widget.ComboBox();
        label26 = new widget.Label();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        Jam2 = new widget.ComboBox();
        Menit2 = new widget.ComboBox();
        Detik2 = new widget.ComboBox();
        label28 = new widget.Label();
        label24 = new widget.Label();
        catatan = new widget.TextBox();
        label25 = new widget.Label();
        Shift = new widget.ComboBox();
        tglPulang = new widget.Tanggal();
        Idpresensi = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbBangsal = new widget.Table();
        jPanel1 = new javax.swing.JPanel();
        panelGlass7 = new widget.panelisi();
        label11 = new widget.Label();
        tglCari = new widget.Tanggal();
        label13 = new widget.Label();
        tglCari2 = new widget.Tanggal();
        label12 = new widget.Label();
        Departemen = new widget.ComboBox();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        panelGlass5 = new widget.panelisi();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnTambah = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();

        DlgInput.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        DlgInput.setName("DlgInput"); // NOI18N
        DlgInput.setUndecorated(true);
        DlgInput.setResizable(false);

        internalFrame2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(215, 225, 205)), "::[ Input Presensi Harian ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(null);

        label2.setText("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        label2.setName("label2"); // NOI18N
        internalFrame2.add(label2);
        label2.setBounds(-10, 114, 820, 14);

        BtnClose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/cross.png"))); // NOI18N
        BtnClose.setMnemonic('U');
        BtnClose.setText("Tutup");
        BtnClose.setToolTipText("Alt+U");
        BtnClose.setName("BtnClose"); // NOI18N
        BtnClose.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCloseActionPerformed(evt);
            }
        });
        BtnClose.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCloseKeyPressed(evt);
            }
        });
        internalFrame2.add(BtnClose);
        BtnClose.setBounds(630, 135, 100, 30);

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16i.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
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
        internalFrame2.add(BtnSimpan);
        BtnSimpan.setBounds(13, 135, 100, 30);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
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
        internalFrame2.add(BtnBatal);
        BtnBatal.setBounds(125, 135, 100, 30);

        jamdatang.setFont(new java.awt.Font("Comic Sans MS", 0, 11)); // NOI18N
        jamdatang.setName("jamdatang"); // NOI18N
        jamdatang.setPreferredSize(new java.awt.Dimension(207, 23));
        jamdatang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jamdatangKeyPressed(evt);
            }
        });
        internalFrame2.add(jamdatang);
        jamdatang.setBounds(390, 340, 207, 23);

        jampulang.setFont(new java.awt.Font("Comic Sans MS", 0, 11)); // NOI18N
        jampulang.setName("jampulang"); // NOI18N
        jampulang.setPreferredSize(new java.awt.Dimension(207, 23));
        internalFrame2.add(jampulang);
        jampulang.setBounds(220, 340, 207, 23);

        label3.setText("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        label3.setName("label3"); // NOI18N
        internalFrame2.add(label3);
        label3.setBounds(-10, 114, 820, 14);

        label23.setText("NIP :");
        label23.setName("label23"); // NOI18N
        label23.setPreferredSize(new java.awt.Dimension(65, 23));
        internalFrame2.add(label23);
        label23.setBounds(-7, 27, 69, 23);

        Nm.setEditable(false);
        Nm.setName("Nm"); // NOI18N
        Nm.setPreferredSize(new java.awt.Dimension(207, 23));
        Nm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NmKeyPressed(evt);
            }
        });
        internalFrame2.add(Nm);
        Nm.setBounds(178, 27, 348, 23);

        Cari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        Cari.setMnemonic('C');
        Cari.setToolTipText("Alt+C");
        Cari.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        Cari.setName("Cari"); // NOI18N
        Cari.setPreferredSize(new java.awt.Dimension(100, 30));
        Cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CariActionPerformed(evt);
            }
        });
        internalFrame2.add(Cari);
        Cari.setBounds(530, 27, 25, 23);

        Nik.setEditable(false);
        Nik.setName("Nik"); // NOI18N
        Nik.setPreferredSize(new java.awt.Dimension(207, 23));
        Nik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NikKeyPressed(evt);
            }
        });
        internalFrame2.add(Nik);
        Nik.setBounds(65, 27, 110, 23);

        tglMasuk.setDisplayFormat("dd-MM-yyyy");
        tglMasuk.setName("tglMasuk"); // NOI18N
        tglMasuk.setPreferredSize(new java.awt.Dimension(105, 23));
        internalFrame2.add(tglMasuk);
        tglMasuk.setBounds(65, 57, 90, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        internalFrame2.add(Jam);
        Jam.setBounds(159, 57, 62, 23);

        label26.setText("Masuk :");
        label26.setName("label26"); // NOI18N
        label26.setPreferredSize(new java.awt.Dimension(65, 23));
        internalFrame2.add(label26);
        label26.setBounds(-7, 57, 69, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "60" }));
        Menit.setName("Menit"); // NOI18N
        internalFrame2.add(Menit);
        Menit.setBounds(224, 57, 62, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "60" }));
        Detik.setName("Detik"); // NOI18N
        internalFrame2.add(Detik);
        Detik.setBounds(289, 57, 62, 23);

        Jam2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam2.setName("Jam2"); // NOI18N
        internalFrame2.add(Jam2);
        Jam2.setBounds(536, 57, 62, 23);

        Menit2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "60" }));
        Menit2.setName("Menit2"); // NOI18N
        internalFrame2.add(Menit2);
        Menit2.setBounds(601, 57, 62, 23);

        Detik2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "60" }));
        Detik2.setName("Detik2"); // NOI18N
        internalFrame2.add(Detik2);
        Detik2.setBounds(666, 57, 62, 23);

        label28.setText("Pulang :");
        label28.setName("label28"); // NOI18N
        label28.setPreferredSize(new java.awt.Dimension(65, 23));
        internalFrame2.add(label28);
        label28.setBounds(379, 57, 60, 23);

        label24.setText("Catatan :");
        label24.setName("label24"); // NOI18N
        label24.setPreferredSize(new java.awt.Dimension(65, 23));
        internalFrame2.add(label24);
        label24.setBounds(-7, 87, 69, 23);

        catatan.setName("catatan"); // NOI18N
        internalFrame2.add(catatan);
        catatan.setBounds(65, 87, 663, 23);

        label25.setText("Shift :");
        label25.setName("label25"); // NOI18N
        label25.setPreferredSize(new java.awt.Dimension(65, 23));
        internalFrame2.add(label25);
        label25.setBounds(563, 27, 40, 23);

        Shift.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Pagi", "Pagi2", "Pagi3", "Pagi4", "Pagi5", "Pagi6", "Pagi7", "Pagi8", "Pagi9", "Pagi10", "Siang", "Siang2", "Siang3", "Siang4", "Siang5", "Siang6", "Siang7", "Siang8", "Siang9", "Siang10", "Malam", "Malam2", "Malam3", "Malam4", "Malam5", "Malam6", "Malam7", "Malam8", "Malam9", "Malam10", "Midle Pagi1", "Midle Pagi2", "Midle Pagi3", "Midle Pagi4", "Midle Pagi5", "Midle Pagi6", "Midle Pagi7", "Midle Pagi8", "Midle Pagi9", "Midle Pagi10", "Midle Siang1", "Midle Siang2", "Midle Siang3", "Midle Siang4", "Midle Siang5", "Midle Siang6", "Midle Siang7", "Midle Siang8", "Midle Siang9", "Midle Siang10", "Midle Malam1", "Midle Malam2", "Midle Malam3", "Midle Malam4", "Midle Malam5", "Midle Malam6", "Midle Malam7", "Midle Malam8", "Midle Malam9", "Midle Malam10" }));
        Shift.setName("Shift"); // NOI18N
        Shift.setPreferredSize(new java.awt.Dimension(80, 23));
        internalFrame2.add(Shift);
        Shift.setBounds(606, 27, 122, 23);

        tglPulang.setDisplayFormat("dd-MM-yyyy");
        tglPulang.setName("tglPulang"); // NOI18N
        tglPulang.setPreferredSize(new java.awt.Dimension(105, 23));
        internalFrame2.add(tglPulang);
        tglPulang.setBounds(442, 57, 90, 23);

        DlgInput.getContentPane().add(internalFrame2, java.awt.BorderLayout.CENTER);

        Idpresensi.setFont(new java.awt.Font("Comic Sans MS", 0, 11)); // NOI18N
        Idpresensi.setName("Idpresensi"); // NOI18N
        Idpresensi.setPreferredSize(new java.awt.Dimension(207, 23));
        Idpresensi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                IdpresensiKeyPressed(evt);
            }
        });

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setIconImage(null);
        setIconImages(null);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Rekap Presensi Harian ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbBangsal.setAutoCreateRowSorter(false);
        tbBangsal.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbBangsal.setName("tbBangsal"); // NOI18N
        tbBangsal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbBangsalMouseClicked(evt);
            }
        });
        tbBangsal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbBangsalKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbBangsal);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel1.setName("jPanel1"); // NOI18N
        jPanel1.setOpaque(false);
        jPanel1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass7.setName("panelGlass7"); // NOI18N
        panelGlass7.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        label11.setText("Tanggal :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(55, 23));
        panelGlass7.add(label11);

        tglCari.setDisplayFormat("dd-MM-yyyy");
        tglCari.setName("tglCari"); // NOI18N
        tglCari.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass7.add(tglCari);

        label13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label13.setText("s.d.");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(25, 23));
        panelGlass7.add(label13);

        tglCari2.setDisplayFormat("dd-MM-yyyy");
        tglCari2.setName("tglCari2"); // NOI18N
        tglCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass7.add(tglCari2);

        label12.setText("Departemen :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(77, 23));
        panelGlass7.add(label12);

        Departemen.setName("Departemen"); // NOI18N
        Departemen.setPreferredSize(new java.awt.Dimension(130, 23));
        panelGlass7.add(Departemen);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(66, 23));
        jLabel6.setRequestFocusEnabled(false);
        panelGlass7.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(180, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass7.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('1');
        BtnCari.setToolTipText("Alt+1");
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
        panelGlass7.add(BtnCari);

        jPanel1.add(panelGlass7, java.awt.BorderLayout.PAGE_START);

        panelGlass5.setName("panelGlass5"); // NOI18N
        panelGlass5.setPreferredSize(new java.awt.Dimension(55, 55));
        panelGlass5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(57, 23));
        panelGlass5.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass5.add(LCount);

        BtnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/add-file-16x16.png"))); // NOI18N
        BtnTambah.setMnemonic('A');
        BtnTambah.setText("Tambah");
        BtnTambah.setToolTipText("Alt+A");
        BtnTambah.setName("BtnTambah"); // NOI18N
        BtnTambah.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahActionPerformed(evt);
            }
        });
        BtnTambah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnTambahKeyPressed(evt);
            }
        });
        panelGlass5.add(BtnTambah);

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
        panelGlass5.add(BtnHapus);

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
        panelGlass5.add(BtnEdit);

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
        panelGlass5.add(BtnAll);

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

        jPanel1.add(panelGlass5, java.awt.BorderLayout.CENTER);

        internalFrame1.add(jPanel1, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

    private void BtnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCloseActionPerformed
        emptTeks();
        DlgInput.dispose();
    }//GEN-LAST:event_BtnCloseActionPerformed

    private void BtnCloseKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCloseKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            DlgInput.dispose();
        }else{Valid.pindah(evt,BtnBatal,BtnClose);}
    }//GEN-LAST:event_BtnCloseKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(Nik.getText().trim().equals("")){
            Valid.textKosong(Nik,"ID");
        }else{
            Sequel.cariIsi("select jam_jaga.jam_masuk from jam_jaga inner join pegawai on pegawai.departemen=jam_jaga.dep_id "+
                " where jam_jaga.shift='"+Shift.getSelectedItem().toString()+"' and pegawai.id='"+Idpresensi.getText()+"'", jamdatang);
            Sequel.cariIsi("select jam_jaga.jam_pulang from jam_jaga inner join pegawai on pegawai.departemen=jam_jaga.dep_id "+
                " where jam_jaga.shift='"+Shift.getSelectedItem().toString()+"' and pegawai.id='"+Idpresensi.getText()+"'", jampulang);
            String jam="now()";
            if(!jamdatang.getText().equals("")){
                jam="'"+Valid.SetTgl(tglMasuk.getSelectedItem()+"")+" "+jamdatang.getText()+"'";
            }

            String jam2="now()";
            if(!jampulang.getText().equals("")){
                jam2="'"+Valid.SetTgl(tglPulang.getSelectedItem()+"")+" "+jampulang.getText()+"'";
            }

            masuk=Valid.SetTgl(tglMasuk.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem();
            pulang=Valid.SetTgl(tglPulang.getSelectedItem()+"")+" "+Jam2.getSelectedItem()+":"+Menit2.getSelectedItem()+":"+Detik2.getSelectedItem();

            if (Cari.isEnabled()==true) {
                //----------------simpan-------------------------------------------
                Sequel.menyimpan("rekap_presensi", "'" + Idpresensi.getText()+"',"+
                    "'"+Shift.getSelectedItem()+"',"+
                    "'"+masuk+"',"+
                    "'"+pulang+"',"+
                    "if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(toleransi*60)+",if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(terlambat1*60)+",if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(terlambat2*60)+",concat('Terlambat II',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' ')),concat('Terlambat I',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' '))),concat('Terlambat Toleransi',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' '))),concat('Tepat Waktu',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' '))),"+
                    "if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(toleransi*60)+",SEC_TO_TIME(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")),''),"+
                    "(SEC_TO_TIME(unix_timestamp('"+pulang+"') - unix_timestamp('"+masuk+"'))),"+
                    "'"+catatan.getText()+"',''", "ID/Presensi");
            } else if (Cari.isEnabled()==false) {
                Valid.editTable(tabMode, "rekap_presensi", "jam_datang='"+masuk+"' and id", Idpresensi,"jam_pulang='" +pulang
                    + "',durasi=(SEC_TO_TIME(unix_timestamp('"+pulang+ "') - unix_timestamp('"+masuk+"'))),"
                    +"keterangan='"+catatan.getText()+"',"
                    +"shift='"+Shift.getSelectedItem()+"',"
                    +"status=if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(toleransi*60)+",if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(terlambat1*60)+",if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(terlambat2*60)+",concat('Terlambat II',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' ')),concat('Terlambat I',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' '))),concat('Terlambat Toleransi',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' '))),concat('Tepat Waktu',if(TIME_TO_SEC('"+pulang+"')-TIME_TO_SEC("+jam2+")<0,' & PSW',' '))),"
                    +"keterlambatan=if(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")>"+(toleransi*60)+",SEC_TO_TIME(TIME_TO_SEC('"+masuk+"')-TIME_TO_SEC("+jam+")),'')");
                DlgInput.dispose();
            }
            runBackground(() ->tampil());
            emptTeks();
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnSimpanActionPerformed(null);
        }else{
            //  Valid.pindah(evt,Pas,BtnBatal);
        }
    }//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        if(tglMasuk.isEditable()==true){
            emptTeks();
        }else if(tglMasuk.isEditable()==false){
            emptTeks();
            DlgInput.dispose();
        }
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnClose);}
    }//GEN-LAST:event_BtnBatalKeyPressed

    private void jamdatangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jamdatangKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jamdatangKeyPressed

    private void IdpresensiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_IdpresensiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_IdpresensiKeyPressed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        Jam.requestFocus();
        Cari.setEnabled(true);
        Idpresensi.setText("");
        Nik.setText("");
        Nm.setText("");
        DlgInput.setSize(744,185);
        DlgInput.setLocationRelativeTo(internalFrame1);
        DlgInput.setVisible(true);

    }//GEN-LAST:event_BtnTambahActionPerformed

    private void BtnTambahKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnTambahKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnTambahActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnEdit);
        }
    }//GEN-LAST:event_BtnTambahKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(Nm.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Pilih dulu data yang akan Anda hapus dengan menklik data pada tabel...!!!");
            tbBangsal.requestFocus();
        }else{
            Valid.hapusTable(tabMode,Idpresensi,"rekap_presensi","jam_datang='"+tgl[no]+"' and  id");
            runBackground(() ->tampil());
            emptTeks();
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnTambah, BtnEdit);
        }
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(tbBangsal.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, Tabel kosong. Tidak ada data yang bisa Anda edit..!!!!");
            BtnTambah.requestFocus();
        }else if(Nm.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Pilih dulu data yang akan Anda edit dengan menklik data pada tabel...!!!");
            tbBangsal.requestFocus();
        }else if(! Nm.getText().trim().equals("")){
            Cari.setEnabled(false);
            Nm.requestFocus();
            DlgInput.setSize(744,185);
            DlgInput.setLocationRelativeTo(null);
            DlgInput.setVisible(true);
        }
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnTambah, BtnAll);
        }
    }//GEN-LAST:event_BtnEditKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(tbBangsal.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
        }else if(tbBangsal.getRowCount()!=0){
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
                                        append("<td valign='top' colspan='9' align='center'>").
                                            append("<font size='4' face='Tahoma'>").append(akses.getnamars()).append("</font><br>").
                                            append(akses.getalamatrs()).append(", ").append(akses.getkabupatenrs()).append(", ").append(akses.getpropinsirs()).append("<br>").
                                            append(akses.getkontakrs()).append(", E-mail : ").append(akses.getemailrs()).append("<br><br>").
                                            append("<font size='2' face='Tahoma'>DATA PRESENSI HARIAN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Shift</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Datang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Pulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterlambatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Durasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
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

                        f = new File("DataPresensiHarian.html");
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
                                            append("<font size='2' face='Tahoma'>DATA PRESENSI HARIAN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Shift</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Datang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Pulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterlambatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Durasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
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

                        f = new File("DataPresensiHarian.wps");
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
                                            append("<font size='2' face='Tahoma'>DATA PRESENSI HARIAN<br><br></font>").
                                        append("</td>").
                                    append("</tr>").
                                    append("<tr class='isi'>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>NIP</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Nama</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Shift</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Datang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Jam Pulang</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Status</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Keterlambatan</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Durasi</b></td>").
                                        append("<td valign='middle' bgcolor='#FFFAFA' align='center'><b>Catatan</b></td>").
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

                        f = new File("DataPresensiHarian.xls");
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
                            "\"NIP\";\"Nama\";\"Shift\";\"Jam Datang\";\"Jam Pulang\";\"Status\";\"Keterlambatan\";\"Durasi\";\"Catatan\"\n"
                        );
                        for(i=0;i<tabMode.getRowCount();i++){
                            htmlContent.append("\"").append(tbBangsal.getValueAt(i,0).toString()).append("\";\"").append(tbBangsal.getValueAt(i,1).toString()).append("\";\"").append(tbBangsal.getValueAt(i,2).toString()).append("\";\"").append(tbBangsal.getValueAt(i,3).toString()).append("\";\"").append(tbBangsal.getValueAt(i,4).toString()).append("\";\"").append(tbBangsal.getValueAt(i,5).toString()).append("\";\"").append(tbBangsal.getValueAt(i,6).toString()).append("\";\"").append(tbBangsal.getValueAt(i,7).toString()).append("\";\"").append(tbBangsal.getValueAt(i,8).toString()).append("\"\n");
                        }
                        f = new File("DataPresensiHarian.csv");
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
                            String say=" pegawai.stts_aktif<>'KELUAR' and rekap_presensi.jam_datang between '"+Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59' ";
                            try{
                                  param.put("keterlambatan",Sequel.cariIsi("select concat(round((sum(TIME_TO_SEC(`keterlambatan`))-mod(sum(TIME_TO_SEC(`keterlambatan`)),3600))/3600),':',round((mod(sum(TIME_TO_SEC(`keterlambatan`)),3600)-mod(mod(sum(TIME_TO_SEC(`keterlambatan`)),3600),60))/60),':',round(mod(mod(sum(TIME_TO_SEC(`keterlambatan`)),3600),60)))"+
                                        " from pegawai inner join rekap_presensi inner join departemen on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                        " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say)); 
                                  param.put("durasi",Sequel.cariIsi("select concat(round((sum(TIME_TO_SEC(`durasi`))-mod(sum(TIME_TO_SEC(`durasi`)),3600))/3600),':',round((mod(sum(TIME_TO_SEC(`durasi`)),3600)-mod(mod(sum(TIME_TO_SEC(`durasi`)),3600),60))/60),':',round(mod(mod(sum(TIME_TO_SEC(`durasi`)),3600),60)))"+
                                        " from pegawai inner join rekap_presensi inner join departemen on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                        " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.durasi like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                        "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say)); 
                                  pilih = (String)JOptionPane.showInputDialog(null,"Urutkan berdasakan","Laporan",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"NIP","Nama","Shift","Jam Datang","Jam Pulang","Status","Keterlambatan","Durasi","Catatan"},"NIP");
                                  switch (pilih) {
                                        case "NIP":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by pegawai.nik  ",param);            
                                             this.setCursor(Cursor.getDefaultCursor()); break;
                                        case "Nama":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by pegawai.nama  ",param);            
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                        case "Shift":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by rekap_presensi.shift  ",param);            
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                        case "Jam Datang":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by rekap_presensi.jam_datang  ",param); 
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                        case "Jam Pulang":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by rekap_presensi.jam_pulang  ",param); 
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                        case "Status":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by rekap_presensi.status  ",param); 
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                        case "Keterlambatan":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by rekap_presensi.keterlambatan ",param); 
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                        case "Durasi":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by rekap_presensi.durasi ",param); 
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                        case "Catatan":
                                              this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                                              Valid.MyReportqry("rptHarian.jasper","report","::[ Rekap Harian ]::",
                                                    "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                                                    "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                                                    "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                                                    "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id  where "+
                                                    " departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nik like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and pegawai.nama like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.shift like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.status like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.keterlambatan like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_datang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+
                                                    "or departemen.nama like '%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%' and rekap_presensi.jam_pulang like '%"+Valid.SetCari(TCari.getText().trim())+"%' and "+say+" order by rekap_presensi.keterangan ",param); 
                                              this.setCursor(Cursor.getDefaultCursor());
                                              break;
                                  }
                            }catch(Exception e){
                                  System.out.println(e);
                            }                   
                        break;
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
        }
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt,BtnEdit,BtnAll);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        runBackground(() ->tampil());
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            dispose();
        }else{Valid.pindah(evt,BtnAll,TCari);}
    }//GEN-LAST:event_BtnKeluarKeyPressed

    private void tbBangsalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbBangsalKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbBangsalKeyPressed

    private void tbBangsalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbBangsalMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbBangsalMouseClicked

    private void NmKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NmKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NmKeyPressed

    private void CariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CariActionPerformed
        if (bar == null || !bar.isDisplayable()) {
            bar=new DlgBarcode(null,false);
            bar.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            bar.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(bar.getTable().getSelectedRow()!= -1){
                        Idpresensi.setText(bar.getTable().getValueAt(bar.getTable().getSelectedRow(),0).toString());
                        Nik.setText(bar.getTable().getValueAt(bar.getTable().getSelectedRow(),1).toString());
                        Nm.setText(bar.getTable().getValueAt(bar.getTable().getSelectedRow(),2).toString());
                    }
                    catatan.requestFocus();
                    bar=null;
                }
            });

            bar.getTable().addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {}
                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        bar.dispose();
                    }
                }
                @Override
                public void keyReleased(KeyEvent e) {}
            });
            bar.setSize(internalFrame1.getWidth()-20, internalFrame1.getHeight()-20);
            bar.setLocationRelativeTo(internalFrame1);
        }
        if (bar == null) return;
        if (!bar.isVisible()) {
            bar.emptTeks();
            bar.isCek();
        }

        if (bar.isVisible()) {
            bar.toFront();
            return;
        }
        bar.setVisible(true);
    }//GEN-LAST:event_CariActionPerformed

    private void NikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NikKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NikKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        try {
            psketerlambatan=koneksi.prepareStatement("select * from set_keterlambatan");
            try {
                rsketerlambatan=psketerlambatan.executeQuery();
                if(rsketerlambatan.next()){
                    toleransi=rsketerlambatan.getInt(1);
                    terlambat1=rsketerlambatan.getInt(2);
                    terlambat2=rsketerlambatan.getInt(3);
                }else{
                    toleransi=0;
                    terlambat1=0;
                    terlambat2=0;
                }
            } catch (Exception e) {
                System.out.println("Notif Bangsal : "+e);
            } finally{
                if(rsketerlambatan!=null){
                    rsketerlambatan.close();
                }
                if(psketerlambatan!=null){
                    psketerlambatan.close();
                }
            }   
        } catch (Exception e) {
            System.out.println(e);
        }
        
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
            DlgHarian dialog = new DlgHarian(new javax.swing.JFrame(), true);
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
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnClose;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnTambah;
    private widget.Button Cari;
    private widget.ComboBox Departemen;
    private widget.ComboBox Detik;
    private widget.ComboBox Detik2;
    private javax.swing.JDialog DlgInput;
    private widget.TextBox Idpresensi;
    private widget.ComboBox Jam;
    private widget.ComboBox Jam2;
    private widget.Label LCount;
    private widget.ComboBox Menit;
    private widget.ComboBox Menit2;
    private widget.TextBox Nik;
    private widget.TextBox Nm;
    private widget.ScrollPane Scroll;
    private widget.ComboBox Shift;
    private widget.TextBox TCari;
    private widget.TextBox catatan;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private javax.swing.JPanel jPanel1;
    private widget.TextBox jamdatang;
    private widget.TextBox jampulang;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label13;
    private widget.Label label2;
    private widget.Label label23;
    private widget.Label label24;
    private widget.Label label25;
    private widget.Label label26;
    private widget.Label label28;
    private widget.Label label3;
    private widget.panelisi panelGlass5;
    private widget.panelisi panelGlass7;
    private widget.Table tbBangsal;
    private widget.Tanggal tglCari;
    private widget.Tanggal tglCari2;
    private widget.Tanggal tglMasuk;
    private widget.Tanggal tglPulang;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{    
            ps=koneksi.prepareStatement(
                "select  pegawai.id, pegawai.nik, pegawai.nama, rekap_presensi.shift, rekap_presensi.jam_datang, "+
                "rekap_presensi.jam_pulang, rekap_presensi.status, rekap_presensi.keterlambatan, rekap_presensi.durasi, "+
                "rekap_presensi.keterangan from pegawai inner join rekap_presensi inner join departemen "+
                "on pegawai.departemen=departemen.dep_id and pegawai.id=rekap_presensi.id where "+
                " pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and pegawai.nik like ? and rekap_presensi.jam_datang between ? and ?  "+
                "or  pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and pegawai.nama like ? and  rekap_presensi.jam_datang between ? and ?  "+                   
                "or  pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and rekap_presensi.shift like ? and  rekap_presensi.jam_datang between ? and ?  "+
                "or  pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and rekap_presensi.status like ? and  rekap_presensi.jam_datang between ? and ?  "+
                "or  pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and rekap_presensi.keterlambatan like ? and  rekap_presensi.jam_datang between ? and ?  "+
                "or  pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and rekap_presensi.jam_datang like ? and  rekap_presensi.jam_datang between ? and ? "+
                "or  pegawai.stts_aktif<>'KELUAR' and departemen.nama like ? and rekap_presensi.jam_pulang like ? and  rekap_presensi.jam_datang between ? and ?  order by pegawai.nama ");
            try {
                ps.setString(1,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(2,"%"+TCari.getText().trim()+"%");
                ps.setString(3,Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(4,Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59");
                ps.setString(5,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(6,"%"+TCari.getText().trim()+"%");
                ps.setString(7,Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(8,Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59");
                ps.setString(9,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(10,"%"+TCari.getText().trim()+"%");
                ps.setString(11,Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(12,Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59");
                ps.setString(13,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(14,"%"+TCari.getText().trim()+"%");
                ps.setString(15,Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(16,Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59");
                ps.setString(17,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(18,"%"+TCari.getText().trim()+"%");
                ps.setString(19,Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(20,Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59");
                ps.setString(21,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(22,"%"+TCari.getText().trim()+"%");
                ps.setString(23,Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(24,Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59");
                ps.setString(25,"%"+Departemen.getSelectedItem().toString().replaceAll("Semua","")+"%");
                ps.setString(26,"%"+TCari.getText().trim()+"%");
                ps.setString(27,Valid.SetTgl(tglCari.getSelectedItem()+"")+" 00:00:00");
                ps.setString(28,Valid.SetTgl(tglCari2.getSelectedItem()+"")+" 23:59:59");
                rs=ps.executeQuery();
                rs.last();

                id=new String[rs.getRow()];
                tgl=new String[rs.getRow()];

                rs.beforeFirst();

                i=0;

                while(rs.next()){
                    String[] data={rs.getString(2),
                                   rs.getString(3),
                                   rs.getString(4),
                                   rs.getString(5),
                                   rs.getString(6),
                                   rs.getString(7),
                                   rs.getString(8),
                                   rs.getString(9),
                                   rs.getString(10)};
                    tabMode.addRow(data);
                    id[i]=rs.getString(1);
                    tgl[i]=rs.getString(5);
                    i++;
                }
                LCount.setText(""+tabMode.getRowCount());
            } catch (Exception e) {
                System.out.println("Notif Bangsal : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }
    }

    public void emptTeks() {
        Jam.setSelectedItem("00");
        Jam2.setSelectedItem("00");
        Menit.setSelectedItem("00");
        Menit2.setSelectedItem("00");
        Detik.setSelectedItem("00");
        Detik2.setSelectedItem("00");
        catatan.setText("");
    }
    
    
    private void getData() {
        int row=tbBangsal.getSelectedRow();
        if(row!= -1){
            no=row;
            Idpresensi.setText(id[no]);
            Nik.setText(tbBangsal.getValueAt(row,0).toString());
            Nm.setText(tbBangsal.getValueAt(row,1).toString());
            Shift.setSelectedItem(tbBangsal.getValueAt(row,2).toString());
            if(!tbBangsal.getValueAt(row,3).toString().equals("")){
                Jam.setSelectedItem(tbBangsal.getValueAt(row,3).toString().substring(11,13));
                Menit.setSelectedItem(tbBangsal.getValueAt(row,3).toString().substring(14,16));
                Detik.setSelectedItem(tbBangsal.getValueAt(row,3).toString().substring(17,19));
            }else if(tbBangsal.getValueAt(row,3).toString().equals("")){
                Jam.setSelectedItem("00");
                Menit.setSelectedItem("00");
                Detik.setSelectedItem("00");
            }            
                        
            if(!tbBangsal.getValueAt(row,4).toString().equals("")){
                Jam2.setSelectedItem(tbBangsal.getValueAt(row,4).toString().substring(11,13));
                Menit2.setSelectedItem(tbBangsal.getValueAt(row,4).toString().substring(14,16));
                Detik2.setSelectedItem(tbBangsal.getValueAt(row,4).toString().substring(17,19));
            }else if(tbBangsal.getValueAt(row,4).toString().equals("")){
                Jam2.setSelectedItem("00");
                Menit2.setSelectedItem("00");
                Detik2.setSelectedItem("00");
            }
            catatan.setText(tbBangsal.getValueAt(row,8).toString());
            
            try {
                tglMasuk.setDate(new SimpleDateFormat("yyyy-MM-dd").parse(
                                tbBangsal.getValueAt(row,3).toString().substring(0,4)+"-"+
                                tbBangsal.getValueAt(row,3).toString().substring(5,7)+"-"+
                                tbBangsal.getValueAt(row,3).toString().substring(8,10)));
            } catch (ParseException ex) {
                Logger.getLogger(DlgHarian.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            try {
                tglPulang.setDate(new SimpleDateFormat("yyyy-MM-dd").parse(
                                tbBangsal.getValueAt(row,4).toString().substring(0,4)+"-"+
                                tbBangsal.getValueAt(row,4).toString().substring(5,7)+"-"+
                                tbBangsal.getValueAt(row,4).toString().substring(8,10)));
            } catch (ParseException ex) {
                Logger.getLogger(DlgHarian.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }        
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpresensi_harian());
        BtnHapus.setEnabled(akses.getpresensi_harian());
        BtnEdit.setEnabled(akses.getpresensi_harian());
        BtnPrint.setEnabled(akses.getpresensi_harian());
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
