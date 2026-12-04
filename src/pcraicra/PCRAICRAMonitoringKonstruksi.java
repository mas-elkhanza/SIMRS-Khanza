package pcraicra;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
import kepegawaian.DlgCariPegawai;

/**
 *
 * @author perpustakaan
 */
public final class PCRAICRAMonitoringKonstruksi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode,tabModeItem,tabModeItemData;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private int i=0,jml=0,index=0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private StringBuilder htmlContent;
    private String finger="";
    private ObjectMapper mapper = new ObjectMapper();
    private PCRAICRACariPCRA caripcra;
    private boolean listenerAktif=false;
    private PCRAICRAItemMonitoringKonstruksi itemmonitoring;
    private DlgCariPegawai pegawai;

    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public PCRAICRAMonitoringKonstruksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        tabMode=new DefaultTableModel(null,new Object[]{
                "No.Monitoring","No.PCRA","Nama Proyek","Lokasi Proyek","Kontraktor","Tgl.Monitoring","Tahap Pekerjaan","No.Izin Kerja","Kondisi Khusus",
                "Kesimpulan","Keputusan","Keterangan/Instruksi/Alasan","Pengawas Kontraktor","NIP Petugas","Petugas MFK/IPSRS"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 15; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(95);
            }else if(i==2){
                column.setPreferredWidth(200);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(125);
            }else if(i==6){
                column.setPreferredWidth(130);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(110);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(250);
            }else if(i==12){
                column.setPreferredWidth(130);
            }else if(i==13){
                column.setPreferredWidth(90);
            }else if(i==14){
                column.setPreferredWidth(140);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeItemData=new DefaultTableModel(null,new Object[]{"Kode","Item Monitoring","Hasil","Temuan/Keterangan","Tindakan Koreksi","PIC"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbItemData.setModel(tabModeItemData);
        tbItemData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItemData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (i = 0; i < 6; i++) {
            TableColumn column = tbItemData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(320);
            }else if(i==2){
                column.setPreferredWidth(80);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(200);
            }else if(i==5){
                column.setPreferredWidth(110);
            }
        }
        tbItemData.setDefaultRenderer(Object.class, new WarnaTable());

        ChkAccor.setSelected(false);
        isMenu();

        tabModeItem=new DefaultTableModel(null,new Object[]{"P","Kode","Item Monitoring","Hasil","Temuan/Keterangan","Tindakan Koreksi","PIC"}){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }else if(getValueAt(rowIndex,0).toString().equals("true")){
                    if(colIndex==3){
                        a=true;
                    }else if(colIndex==4){
                        a=!getValueAt(rowIndex,3).toString().equals("Sesuai");
                    }else if(colIndex==5||colIndex==6){
                        a=getValueAt(rowIndex,3).toString().equals("Tidak Sesuai");
                    }
                }
                return a;
             }
             @Override public void setValueAt(Object aValue,int rowIndex,int colIndex){
                super.setValueAt(aValue,rowIndex,colIndex);
                if(colIndex==0&&aValue.toString().equals("false")){
                    super.setValueAt("Sesuai",rowIndex,3);
                    super.setValueAt("",rowIndex,4);
                    super.setValueAt("",rowIndex,5);
                    super.setValueAt("",rowIndex,6);
                }else if(colIndex==3){
                    if(aValue.toString().equals("Sesuai")){
                        super.setValueAt("",rowIndex,4);
                        super.setValueAt("",rowIndex,5);
                        super.setValueAt("",rowIndex,6);
                    }else if(aValue.toString().equals("Tidak Berlaku")){
                        super.setValueAt("",rowIndex,5);
                        super.setValueAt("",rowIndex,6);
                    }
                }
             }
             Class<?>[] types = new Class<?>[] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
             };
             @Override
             public Class<?> getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };

        tbItem.setModel(tabModeItem);
        tbItem.putClientProperty("terminateEditOnFocusLost",Boolean.TRUE);
        tbItem.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbItem.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 7; i++) {
            TableColumn column = tbItem.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==2){
                column.setPreferredWidth(290);
            }else if(i==3){
                column.setPreferredWidth(90);
                column.setCellEditor(new javax.swing.DefaultCellEditor(new javax.swing.JComboBox<>(new String[]{"Sesuai","Tidak Sesuai","Tidak Berlaku"})));
            }else if(i==4){
                column.setPreferredWidth(170);
            }else if(i==5){
                column.setPreferredWidth(170);
            }else if(i==6){
                column.setPreferredWidth(100);
            }
        }
        tbItem.setDefaultRenderer(Object.class, new WarnaTable(){
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if(!isSelected&&column>2&&!table.isCellEditable(row,column)){
                    component.setBackground(new Color(238,240,243));
                }
                return component;
            }
        });

        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        TCariItem.setDocument(new batasInput((int)100).getKata(TCariItem));
        NoMonitoring.setDocument(new batasInput((int)20).getKata(NoMonitoring));
        NoIzinKerja.setDocument(new batasInput((int)30).getKata(NoIzinKerja));
        KondisiKhusus.setDocument(new batasInput((int)100).getKata(KondisiKhusus));
        Alasan.setDocument(new batasInput((int)250).getKata(Alasan));
        PengawasKontraktor.setDocument(new batasInput((int)50).getKata(PengawasKontraktor));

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
        MnFormulir = new widget.MenuItem();
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new widget.TabPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        icSep1 = new javax.swing.JSeparator();
        icLabel1 = new widget.Label();
        icLabel2 = new widget.Label();
        NoMonitoring = new widget.TextBox();
        icLabel3 = new widget.Label();
        TanggalMonitoring = new widget.Tanggal();
        icLabel4 = new widget.Label();
        NoPCRA = new widget.TextBox();
        BtnPCRA = new widget.Button();
        icLabel5 = new widget.Label();
        NamaProyek = new widget.TextBox();
        icLabel6 = new widget.Label();
        LokasiProyek = new widget.TextBox();
        icLabel7 = new widget.Label();
        Pelaksana = new widget.TextBox();
        icLabel8 = new widget.Label();
        TahapPekerjaan = new widget.ComboBox();
        icLabel9 = new widget.Label();
        NoIzinKerja = new widget.TextBox();
        icLabel10 = new widget.Label();
        KondisiKhusus = new widget.TextBox();
        icSep2 = new javax.swing.JSeparator();
        icLabel11 = new widget.Label();
        ScrollItem = new widget.ScrollPane();
        tbItem = new widget.Table();
        icLabelCariItem = new widget.Label();
        TCariItem = new widget.TextBox();
        BtnCariItem = new widget.Button();
        BtnAllItem = new widget.Button();
        BtnTambahItem = new widget.Button();
        icSep3 = new javax.swing.JSeparator();
        icLabel12 = new widget.Label();
        icLabel13 = new widget.Label();
        Kesimpulan = new widget.ComboBox();
        icLabel14 = new widget.Label();
        Keputusan = new widget.ComboBox();
        icLabel15 = new widget.Label();
        Alasan = new widget.TextBox();
        icSep4 = new javax.swing.JSeparator();
        icLabel16 = new widget.Label();
        icLabel17 = new widget.Label();
        KodePetugas = new widget.TextBox();
        NamaPetugas = new widget.TextBox();
        BtnPetugas = new widget.Button();
        icLabel18 = new widget.Label();
        PengawasKontraktor = new widget.TextBox();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormMenu = new widget.PanelBiasa();
        jLabelMonitoringData = new widget.Label();
        TNoMonitoringData = new widget.TextBox();
        TNamaProyekData = new widget.TextBox();
        scrollRelasiData = new widget.ScrollPane();
        FormRelasiData = new widget.PanelBiasa();
        scrollItemData = new widget.ScrollPane();
        tbItemData = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnFormulir.setBackground(new java.awt.Color(255, 255, 254));
        MnFormulir.setForeground(new java.awt.Color(50, 50, 50));
        MnFormulir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnFormulir.setText("Formulir Monitoring Risiko Proyek Konstruksi");
        MnFormulir.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnFormulir.setName("MnFormulir"); // NOI18N
        MnFormulir.setPreferredSize(new java.awt.Dimension(190, 26));
        MnFormulir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnFormulirActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnFormulir);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Monitoring Risiko Proyek Konstruksi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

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

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        TabRawat.setName("TabRawat"); // NOI18N

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(895, 710));
        FormInput.setLayout(null);

        icSep1.setBackground(new java.awt.Color(239, 244, 234));
        icSep1.setForeground(new java.awt.Color(239, 244, 234));
        icSep1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep1.setName("icSep1"); // NOI18N
        FormInput.add(icSep1);
        icSep1.setBounds(0, 8, 895, 1);

        icLabel1.setText("I. IDENTITAS PEKERJAAN");
        icLabel1.setName("icLabel1"); // NOI18N
        FormInput.add(icLabel1);
        icLabel1.setBounds(15, 8, 500, 23);

        icLabel2.setText("No.Monitoring :");
        icLabel2.setName("icLabel2"); // NOI18N
        FormInput.add(icLabel2);
        icLabel2.setBounds(15, 34, 100, 23);

        NoMonitoring.setHighlighter(null);
        NoMonitoring.setName("NoMonitoring"); // NOI18N
        NoMonitoring.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoMonitoringKeyPressed(evt);
            }
        });
        FormInput.add(NoMonitoring);
        NoMonitoring.setBounds(118, 34, 120, 23);

        icLabel3.setText("Tanggal :");
        icLabel3.setName("icLabel3"); // NOI18N
        FormInput.add(icLabel3);
        icLabel3.setBounds(250, 34, 55, 23);

        TanggalMonitoring.setForeground(new java.awt.Color(50, 70, 50));
        TanggalMonitoring.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "04-12-2026 13:40:00" }));
        TanggalMonitoring.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TanggalMonitoring.setName("TanggalMonitoring"); // NOI18N
        TanggalMonitoring.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalMonitoringKeyPressed(evt);
            }
        });
        FormInput.add(TanggalMonitoring);
        TanggalMonitoring.setBounds(308, 34, 140, 23);

        icLabel4.setText("No.PCRA :");
        icLabel4.setName("icLabel4"); // NOI18N
        FormInput.add(icLabel4);
        icLabel4.setBounds(470, 34, 62, 23);

        NoPCRA.setEditable(false);
        NoPCRA.setHighlighter(null);
        NoPCRA.setName("NoPCRA"); // NOI18N
        NoPCRA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoPCRAKeyPressed(evt);
            }
        });
        FormInput.add(NoPCRA);
        NoPCRA.setBounds(536, 34, 120, 23);

        BtnPCRA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPCRA.setMnemonic('2');
        BtnPCRA.setToolTipText("Alt+2");
        BtnPCRA.setName("BtnPCRA"); // NOI18N
        BtnPCRA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPCRAActionPerformed(evt);
            }
        });
        BtnPCRA.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPCRAKeyPressed(evt);
            }
        });
        FormInput.add(BtnPCRA);
        BtnPCRA.setBounds(659, 34, 28, 23);

        icLabel5.setText("Nama Pekerjaan :");
        icLabel5.setName("icLabel5"); // NOI18N
        FormInput.add(icLabel5);
        icLabel5.setBounds(15, 64, 100, 23);

        NamaProyek.setEditable(false);
        NamaProyek.setHighlighter(null);
        NamaProyek.setName("NamaProyek"); // NOI18N
        FormInput.add(NamaProyek);
        NamaProyek.setBounds(118, 64, 330, 23);

        icLabel6.setText("Lokasi :");
        icLabel6.setName("icLabel6"); // NOI18N
        FormInput.add(icLabel6);
        icLabel6.setBounds(470, 64, 62, 23);

        LokasiProyek.setEditable(false);
        LokasiProyek.setHighlighter(null);
        LokasiProyek.setName("LokasiProyek"); // NOI18N
        FormInput.add(LokasiProyek);
        LokasiProyek.setBounds(536, 64, 339, 23);

        icLabel7.setText("Kontraktor :");
        icLabel7.setName("icLabel7"); // NOI18N
        FormInput.add(icLabel7);
        icLabel7.setBounds(15, 94, 100, 23);

        Pelaksana.setEditable(false);
        Pelaksana.setHighlighter(null);
        Pelaksana.setName("Pelaksana"); // NOI18N
        FormInput.add(Pelaksana);
        Pelaksana.setBounds(118, 94, 330, 23);

        icLabel8.setText("Tahap :");
        icLabel8.setName("icLabel8"); // NOI18N
        FormInput.add(icLabel8);
        icLabel8.setBounds(470, 94, 62, 23);

        TahapPekerjaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Persiapan / mobilisasi", "Pembongkaran / bobok", "Struktur / pondasi", "Instalasi MEP", "Finishing", "Pembersihan akhir" }));
        TahapPekerjaan.setName("TahapPekerjaan"); // NOI18N
        TahapPekerjaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TahapPekerjaanKeyPressed(evt);
            }
        });
        FormInput.add(TahapPekerjaan);
        TahapPekerjaan.setBounds(536, 94, 220, 23);

        icLabel9.setText("No.Izin Kerja :");
        icLabel9.setName("icLabel9"); // NOI18N
        FormInput.add(icLabel9);
        icLabel9.setBounds(15, 124, 100, 23);

        NoIzinKerja.setHighlighter(null);
        NoIzinKerja.setName("NoIzinKerja"); // NOI18N
        NoIzinKerja.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoIzinKerjaKeyPressed(evt);
            }
        });
        FormInput.add(NoIzinKerja);
        NoIzinKerja.setBounds(118, 124, 200, 23);

        icLabel10.setText("Kondisi Khusus :");
        icLabel10.setName("icLabel10"); // NOI18N
        FormInput.add(icLabel10);
        icLabel10.setBounds(330, 124, 100, 23);

        KondisiKhusus.setHighlighter(null);
        KondisiKhusus.setName("KondisiKhusus"); // NOI18N
        KondisiKhusus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KondisiKhususKeyPressed(evt);
            }
        });
        FormInput.add(KondisiKhusus);
        KondisiKhusus.setBounds(432, 124, 443, 23);

        icSep2.setBackground(new java.awt.Color(239, 244, 234));
        icSep2.setForeground(new java.awt.Color(239, 244, 234));
        icSep2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep2.setName("icSep2"); // NOI18N
        FormInput.add(icSep2);
        icSep2.setBounds(0, 160, 895, 1);

        icLabel11.setText("II. CHECKLIST MONITORING LAPANGAN");
        icLabel11.setName("icLabel11"); // NOI18N
        FormInput.add(icLabel11);
        icLabel11.setBounds(15, 160, 500, 23);

        ScrollItem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 253)));
        ScrollItem.setName("ScrollItem"); // NOI18N
        ScrollItem.setOpaque(true);

        tbItem.setName("tbItem"); // NOI18N
        ScrollItem.setViewportView(tbItem);

        FormInput.add(ScrollItem);
        ScrollItem.setBounds(15, 186, 860, 290);

        icLabelCariItem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        icLabelCariItem.setText("Key Word");
        icLabelCariItem.setName("icLabelCariItem"); // NOI18N
        FormInput.add(icLabelCariItem);
        icLabelCariItem.setBounds(15, 482, 62, 23);

        TCariItem.setHighlighter(null);
        TCariItem.setName("TCariItem"); // NOI18N
        TCariItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariItemKeyPressed(evt);
            }
        });
        FormInput.add(TCariItem);
        TCariItem.setBounds(80, 482, 672, 23);

        BtnCariItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCariItem.setMnemonic('1');
        BtnCariItem.setToolTipText("Alt+1");
        BtnCariItem.setName("BtnCariItem"); // NOI18N
        BtnCariItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariItemActionPerformed(evt);
            }
        });
        BtnCariItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariItemKeyPressed(evt);
            }
        });
        FormInput.add(BtnCariItem);
        BtnCariItem.setBounds(756, 482, 28, 23);

        BtnAllItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAllItem.setMnemonic('2');
        BtnAllItem.setToolTipText("Alt+2");
        BtnAllItem.setName("BtnAllItem"); // NOI18N
        BtnAllItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllItemActionPerformed(evt);
            }
        });
        BtnAllItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllItemKeyPressed(evt);
            }
        });
        FormInput.add(BtnAllItem);
        BtnAllItem.setBounds(788, 482, 28, 23);

        BtnTambahItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/plus_16.png"))); // NOI18N
        BtnTambahItem.setMnemonic('3');
        BtnTambahItem.setToolTipText("Alt+3");
        BtnTambahItem.setName("BtnTambahItem"); // NOI18N
        BtnTambahItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTambahItemActionPerformed(evt);
            }
        });
        FormInput.add(BtnTambahItem);
        BtnTambahItem.setBounds(820, 482, 28, 23);

        icSep3.setBackground(new java.awt.Color(239, 244, 234));
        icSep3.setForeground(new java.awt.Color(239, 244, 234));
        icSep3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep3.setName("icSep3"); // NOI18N
        FormInput.add(icSep3);
        icSep3.setBounds(0, 518, 895, 1);

        icLabel12.setText("III. KESIMPULAN DAN KEPUTUSAN");
        icLabel12.setName("icLabel12"); // NOI18N
        FormInput.add(icLabel12);
        icLabel12.setBounds(15, 518, 500, 23);

        icLabel13.setText("Kesimpulan :");
        icLabel13.setName("icLabel13"); // NOI18N
        FormInput.add(icLabel13);
        icLabel13.setBounds(15, 544, 100, 23);

        Kesimpulan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Sesuai", "Perlu Perbaikan", "Tidak Aman" }));
        Kesimpulan.setName("Kesimpulan"); // NOI18N
        Kesimpulan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KesimpulanKeyPressed(evt);
            }
        });
        FormInput.add(Kesimpulan);
        Kesimpulan.setBounds(118, 544, 170, 23);

        icLabel14.setText("Keputusan :");
        icLabel14.setName("icLabel14"); // NOI18N
        FormInput.add(icLabel14);
        icLabel14.setBounds(305, 544, 70, 23);

        Keputusan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Lanjut", "Lanjut dengan Perbaikan", "Hentikan Sementara" }));
        Keputusan.setName("Keputusan"); // NOI18N
        Keputusan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeputusanKeyPressed(evt);
            }
        });
        FormInput.add(Keputusan);
        Keputusan.setBounds(378, 544, 210, 23);

        icLabel15.setText("Keterangan / Instruksi / Alasan :");
        icLabel15.setName("icLabel15"); // NOI18N
        FormInput.add(icLabel15);
        icLabel15.setBounds(15, 574, 190, 23);

        Alasan.setHighlighter(null);
        Alasan.setName("Alasan"); // NOI18N
        Alasan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AlasanKeyPressed(evt);
            }
        });
        FormInput.add(Alasan);
        Alasan.setBounds(208, 574, 667, 23);

        icSep4.setBackground(new java.awt.Color(239, 244, 234));
        icSep4.setForeground(new java.awt.Color(239, 244, 234));
        icSep4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        icSep4.setName("icSep4"); // NOI18N
        FormInput.add(icSep4);
        icSep4.setBounds(0, 610, 895, 1);

        icLabel16.setText("IV. PETUGAS");
        icLabel16.setName("icLabel16"); // NOI18N
        FormInput.add(icLabel16);
        icLabel16.setBounds(15, 610, 500, 23);

        icLabel17.setText("Petugas MFK/IPSRS :");
        icLabel17.setName("icLabel17"); // NOI18N
        FormInput.add(icLabel17);
        icLabel17.setBounds(15, 636, 130, 23);

        KodePetugas.setHighlighter(null);
        KodePetugas.setName("KodePetugas"); // NOI18N
        KodePetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodePetugasKeyPressed(evt);
            }
        });
        FormInput.add(KodePetugas);
        KodePetugas.setBounds(148, 636, 110, 23);

        NamaPetugas.setEditable(false);
        NamaPetugas.setHighlighter(null);
        NamaPetugas.setName("NamaPetugas"); // NOI18N
        FormInput.add(NamaPetugas);
        NamaPetugas.setBounds(261, 636, 250, 23);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('2');
        BtnPetugas.setToolTipText("Alt+2");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        BtnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugas);
        BtnPetugas.setBounds(514, 636, 28, 23);

        icLabel18.setText("Pengawas Kontraktor :");
        icLabel18.setName("icLabel18"); // NOI18N
        FormInput.add(icLabel18);
        icLabel18.setBounds(15, 666, 130, 23);

        PengawasKontraktor.setHighlighter(null);
        PengawasKontraktor.setName("PengawasKontraktor"); // NOI18N
        PengawasKontraktor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PengawasKontraktorKeyPressed(evt);
            }
        });
        FormInput.add(PengawasKontraktor);
        PengawasKontraktor.setBounds(148, 666, 363, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Monitoring", internalFrame2);

        internalFrame3.setBackground(new java.awt.Color(255, 255, 255));
        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(470, 43));
        PanelAccor.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccor.setBackground(new java.awt.Color(255, 250, 250));
        ChkAccor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setSelected(true);
        ChkAccor.setFocusable(false);
        ChkAccor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor.setName("ChkAccor"); // NOI18N
        ChkAccor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorActionPerformed(evt);
            }
        });
        PanelAccor.add(ChkAccor, java.awt.BorderLayout.WEST);

        FormMenu.setBackground(new java.awt.Color(255, 255, 255));
        FormMenu.setBorder(null);
        FormMenu.setName("FormMenu"); // NOI18N
        FormMenu.setPreferredSize(new java.awt.Dimension(115, 43));
        FormMenu.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        jLabelMonitoringData.setText("No.Monitoring :");
        jLabelMonitoringData.setName("jLabelMonitoringData"); // NOI18N
        jLabelMonitoringData.setPreferredSize(new java.awt.Dimension(92, 23));
        FormMenu.add(jLabelMonitoringData);

        TNoMonitoringData.setEditable(false);
        TNoMonitoringData.setHighlighter(null);
        TNoMonitoringData.setName("TNoMonitoringData"); // NOI18N
        TNoMonitoringData.setPreferredSize(new java.awt.Dimension(112, 23));
        FormMenu.add(TNoMonitoringData);

        TNamaProyekData.setEditable(false);
        TNamaProyekData.setBackground(new java.awt.Color(245, 250, 240));
        TNamaProyekData.setHighlighter(null);
        TNamaProyekData.setName("TNamaProyekData"); // NOI18N
        TNamaProyekData.setPreferredSize(new java.awt.Dimension(220, 23));
        FormMenu.add(TNamaProyekData);

        PanelAccor.add(FormMenu, java.awt.BorderLayout.NORTH);

        scrollRelasiData.setBorder(null);
        scrollRelasiData.setName("scrollRelasiData"); // NOI18N
        scrollRelasiData.setOpaque(true);

        FormRelasiData.setBackground(new java.awt.Color(255, 255, 255));
        FormRelasiData.setBorder(null);
        FormRelasiData.setName("FormRelasiData"); // NOI18N
        FormRelasiData.setPreferredSize(new java.awt.Dimension(440, 420));
        FormRelasiData.setLayout(new java.awt.GridLayout(1, 1, 1, 1));

        scrollItemData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Hasil Checklist Monitoring : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollItemData.setName("scrollItemData"); // NOI18N
        scrollItemData.setOpaque(true);

        tbItemData.setName("tbItemData"); // NOI18N
        scrollItemData.setViewportView(tbItemData);

        FormRelasiData.add(scrollItemData);

        scrollRelasiData.setViewportView(FormRelasiData);

        PanelAccor.add(scrollRelasiData, java.awt.BorderLayout.CENTER);

        internalFrame3.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Monitoring :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-12-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "03-12-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(195, 23));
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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(LCount);

        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Data Monitoring", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        jml=0;
        index=-1;
        for (i = 0; i < tbItem.getRowCount(); i++) {
            if(tbItem.getValueAt(i,0).toString().equals("true")){
                jml++;
                if(index==-1&&!tbItem.getValueAt(i,3).toString().equals("Sesuai")&&tbItem.getValueAt(i,4).toString().trim().equals("")){
                    index=i;
                }
            }
        }
        if(jml==0){
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu item monitoring..!!");
        }else if(NoMonitoring.getText().trim().equals("")){
            Valid.textKosong(NoMonitoring,"No.Monitoring");
        }else if(NoPCRA.getText().trim().equals("")){
            Valid.textKosong(BtnPCRA,"No.PCRA");
        }else if(KodePetugas.getText().trim().equals("")||NamaPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnPetugas,"Petugas MFK/IPSRS");
        }else if(PengawasKontraktor.getText().trim().equals("")){
            Valid.textKosong(PengawasKontraktor,"Pengawas Kontraktor");
        }else if(index>-1){
            JOptionPane.showMessageDialog(null,"Silahkan isi temuan/keterangan pada item "+tbItem.getValueAt(index,1).toString()+"..!!");
        }else{
            if(Sequel.menyimpantf("pcra_icra_monitoring_konstruksi","?,?,?,?,?,?,?,?,?,?,?","Data",11,new String[]{
                    NoMonitoring.getText(),NoPCRA.getText(),Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),
                    TahapPekerjaan.getSelectedItem().toString(),NoIzinKerja.getText(),KondisiKhusus.getText(),Kesimpulan.getSelectedItem().toString(),Keputusan.getSelectedItem().toString(),
                    Alasan.getText(),KodePetugas.getText(),PengawasKontraktor.getText()
                })==true){
                    for (i = 0; i < tbItem.getRowCount(); i++) {
                        if(tbItem.getValueAt(i,0).toString().equals("true")){
                            Sequel.menyimpantf2("pcra_icra_monitoring_konstruksi_item","?,?,?,?,?,?",6,new String[]{
                                NoMonitoring.getText(),tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString(),
                                tbItem.getValueAt(i,5).toString(),tbItem.getValueAt(i,6).toString()
                            });
                        }
                    }
                    tabMode.addRow(new Object[]{
                        NoMonitoring.getText(),NoPCRA.getText(),NamaProyek.getText(),LokasiProyek.getText(),Pelaksana.getText(),Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),
                        TahapPekerjaan.getSelectedItem().toString(),NoIzinKerja.getText(),KondisiKhusus.getText(),Kesimpulan.getSelectedItem().toString(),Keputusan.getSelectedItem().toString(),Alasan.getText(),
                        PengawasKontraktor.getText(),KodePetugas.getText(),NamaPetugas.getText()
                    });
                    LCount.setText(""+tabMode.getRowCount());
                    emptTeks();
                }
        }
    }//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,PengawasKontraktor,BtnBatal);
        }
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
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),Sequel.ambiltanggalsekarang())==true){
                        hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh Petugas MFK/IPSRS yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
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
        jml=0;
        index=-1;
        for (i = 0; i < tbItem.getRowCount(); i++) {
            if(tbItem.getValueAt(i,0).toString().equals("true")){
                jml++;
                if(index==-1&&!tbItem.getValueAt(i,3).toString().equals("Sesuai")&&tbItem.getValueAt(i,4).toString().trim().equals("")){
                    index=i;
                }
            }
        }
        if(jml==0){
            JOptionPane.showMessageDialog(null,"Silahkan centang minimal satu item monitoring..!!");
        }else if(NoMonitoring.getText().trim().equals("")){
            Valid.textKosong(NoMonitoring,"No.Monitoring");
        }else if(NoPCRA.getText().trim().equals("")){
            Valid.textKosong(BtnPCRA,"No.PCRA");
        }else if(KodePetugas.getText().trim().equals("")||NamaPetugas.getText().trim().equals("")){
            Valid.textKosong(BtnPetugas,"Petugas MFK/IPSRS");
        }else if(PengawasKontraktor.getText().trim().equals("")){
            Valid.textKosong(PengawasKontraktor,"Pengawas Kontraktor");
        }else if(index>-1){
            JOptionPane.showMessageDialog(null,"Silahkan isi temuan/keterangan pada item "+tbItem.getValueAt(index,1).toString()+"..!!");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(akses.getkode().equals(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),Sequel.ambiltanggalsekarang())==true){
                            ganti();
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh Petugas MFK/IPSRS yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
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
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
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

                String pilihan =(String) JOptionPane.showInputDialog(null,"Silahkan pilih laporan..!","Pilihan Cetak",JOptionPane.QUESTION_MESSAGE,null,new Object[]{"Laporan 1 (HTML)","Laporan 2 (WPS)","Laporan 3 (Excel)","Laporan 4 (CSV)"},"Laporan 1 (HTML)");
                if(pilihan==null){
                    pilihan="";
                }
                switch (pilihan) {
                    case "Laporan 1 (HTML)":
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Monitoring</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.PCRA</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Kontraktor</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Monitoring</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Tahap Pekerjaan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Izin Kerja</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Kondisi Khusus</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Kesimpulan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Keterangan/Instruksi/Alasan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Pengawas Kontraktor</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Petugas</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Petugas MFK/IPSRS</b></td>"+
                            "</tr>"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append(
                                "<tr class='isi'>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,0).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,1).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,2).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,3).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,4).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,5).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,6).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,7).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,8).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,9).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,10).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,11).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,12).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,13).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,14).toString()+"</td>"+
                                "</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2080px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAMonitoringKonstruksi.html");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                    "<table width='2080px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                        "<tr class='isi2'>"+
                                            "<td valign='top' align='center'>"+
                                                "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                                "<font size='2' face='Tahoma'>DATA MONITORING RISIKO PROYEK KONSTRUKSI<br><br></font>"+
                                            "</td>"+
                                       "</tr>"+
                                    "</table>")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Desktop.getDesktop().browse(f.toURI());
                        break;
                    case "Laporan 2 (WPS)":
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Monitoring</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.PCRA</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Kontraktor</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Monitoring</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Tahap Pekerjaan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Izin Kerja</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Kondisi Khusus</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Kesimpulan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Keterangan/Instruksi/Alasan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Pengawas Kontraktor</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Petugas</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Petugas MFK/IPSRS</b></td>"+
                            "</tr>"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append(
                                "<tr class='isi'>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,0).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,1).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,2).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,3).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,4).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,5).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,6).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,7).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,8).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,9).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,10).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,11).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,12).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,13).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,14).toString()+"</td>"+
                                "</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2080px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAMonitoringKonstruksi.wps");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                    "<table width='2080px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                        "<tr class='isi2'>"+
                                            "<td valign='top' align='center'>"+
                                                "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                                "<font size='2' face='Tahoma'>DATA MONITORING RISIKO PROYEK KONSTRUKSI<br><br></font>"+
                                            "</td>"+
                                       "</tr>"+
                                    "</table>")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 3 (Excel)":
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Monitoring</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='95px'><b>No.PCRA</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='200px'><b>Nama Proyek</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Lokasi Proyek</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Kontraktor</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='125px'><b>Tgl.Monitoring</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Tahap Pekerjaan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='100px'><b>No.Izin Kerja</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Kondisi Khusus</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='110px'><b>Kesimpulan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='150px'><b>Keputusan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='250px'><b>Keterangan/Instruksi/Alasan</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='130px'><b>Pengawas Kontraktor</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='90px'><b>NIP Petugas</b></td>"+
                                "<td valign='middle' bgcolor='#FFFAFA' align='center' width='140px'><b>Petugas MFK/IPSRS</b></td>"+
                            "</tr>"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append(
                                "<tr class='isi'>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,0).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,1).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,2).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,3).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,4).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,5).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,6).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,7).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,8).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,9).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,10).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,11).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,12).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,13).toString()+"</td>"+
                                    "<td valign='top'>"+tbObat.getValueAt(i,14).toString()+"</td>"+
                                "</tr>");
                        }
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='2080px' border='0' align='center' cellpadding='1px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>"
                        );
                        htmlContent=null;

                        f = new File("DataPCRAICRAMonitoringKonstruksi.xls");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(LoadHTML.getText().replaceAll("<head>","<head>"+
                                    "<link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                                    "<table width='2080px' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                        "<tr class='isi2'>"+
                                            "<td valign='top' align='center'>"+
                                                "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                                                akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                                                akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                                                "<font size='2' face='Tahoma'>DATA MONITORING RISIKO PROYEK KONSTRUKSI<br><br></font>"+
                                            "</td>"+
                                       "</tr>"+
                                    "</table>")
                        );
                        bw.close();
                        LoadHTML.setText("");
                        Valid.panggilUrl2(f.toString());
                        break;
                    case "Laporan 4 (CSV)":
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "\"No.Monitoring\";\"No.PCRA\";\"Nama Proyek\";\"Lokasi Proyek\";\"Kontraktor\";\"Tgl.Monitoring\";\"Tahap Pekerjaan\";\"No.Izin Kerja\";\"Kondisi Khusus\";\"Kesimpulan\";\"Keputusan\";\"Keterangan/Instruksi/Alasan\";\"Pengawas Kontraktor\";\"NIP Petugas\";\"Petugas MFK/IPSRS\"\n"
                        );
                        for (i = 0; i < tabMode.getRowCount(); i++) {
                            htmlContent.append(
                                "\""+tbObat.getValueAt(i,0).toString()+"\";\""+tbObat.getValueAt(i,1).toString()+"\";\""+tbObat.getValueAt(i,2).toString()+"\";\""+tbObat.getValueAt(i,3).toString()+"\";\""+tbObat.getValueAt(i,4).toString()+"\";\""+tbObat.getValueAt(i,5).toString()+"\";\""+tbObat.getValueAt(i,6).toString()+"\";\""+tbObat.getValueAt(i,7).toString()+"\";\""+tbObat.getValueAt(i,8).toString()+"\";\""+tbObat.getValueAt(i,9).toString()+"\";\""+tbObat.getValueAt(i,10).toString()+"\";\""+tbObat.getValueAt(i,11).toString()+"\";\""+tbObat.getValueAt(i,12).toString()+"\";\""+tbObat.getValueAt(i,13).toString()+"\";\""+tbObat.getValueAt(i,14).toString()+"\"\n"
                            );
                        }
                        f = new File("DataPCRAICRAMonitoringKonstruksi.csv");
                        bw = new BufferedWriter(new FileWriter(f));
                        bw.write(htmlContent.toString());
                        bw.close();
                        htmlContent=null;
                        Valid.panggilUrl2(f.toString());
                        break;
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            }
        }
        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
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
            BtnAllActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnCari, TCari);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                ChkAccor.setSelected(true);
                isMenu();
                tampilData();
            } catch (java.lang.NullPointerException e) {
            }
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                getData();
                TabRawat.setSelectedIndex(0);
            }
        }
    }//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    ChkAccor.setSelected(true);
                    isMenu();
                    tampilData();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    TabRawat.setSelectedIndex(0);
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbObatKeyPressed

    private void MnFormulirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnFormulirActionPerformed
        if(tbObat.getSelectedRow()>-1){
            String nomonitoring=tbObat.getValueAt(tbObat.getSelectedRow(),0).toString();
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),14).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),13).toString():finger)+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(0,10));
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),12).toString()+"\nPengawas Kontraktor "+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+"\n"+tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(0,10));
            Valid.MyReportqry("rptFormulirPCRAICRAMonitoringKonstruksi.jasper","report","::[ Formulir Monitoring Risiko Proyek Konstruksi ]::",
                "select pcra_icra_monitoring_konstruksi.no_monitoring,pcra_icra_monitoring_konstruksi.no_pcra,pcra_icra_monitoring_konstruksi.tanggal_monitoring,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,"+
                "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                "pcra_icra_monitoring_konstruksi.tahap_pekerjaan,pcra_icra_monitoring_konstruksi.no_izin_kerja,pcra_icra_monitoring_konstruksi.kondisi_khusus,pcra_icra_monitoring_konstruksi.kesimpulan,"+
                "pcra_icra_monitoring_konstruksi.keputusan,pcra_icra_monitoring_konstruksi.alasan,pcra_icra_monitoring_konstruksi.pengawas_kontraktor,pegawai.nama as nama_petugas,"+
                "pcra_icra_item_monitoring_konstruksi.kode_item,pcra_icra_item_monitoring_konstruksi.nama_item,"+
                "pcra_icra_monitoring_konstruksi_item.hasil,pcra_icra_monitoring_konstruksi_item.keterangan,pcra_icra_monitoring_konstruksi_item.tindakan_koreksi,pcra_icra_monitoring_konstruksi_item.pic "+
                "from pcra_icra_monitoring_konstruksi inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra "+
                "inner join pegawai on pegawai.nik=pcra_icra_monitoring_konstruksi.nik_petugas "+
                "inner join pcra_icra_monitoring_konstruksi_item on pcra_icra_monitoring_konstruksi_item.no_monitoring=pcra_icra_monitoring_konstruksi.no_monitoring "+
                "inner join pcra_icra_item_monitoring_konstruksi on pcra_icra_item_monitoring_konstruksi.kode_item=pcra_icra_monitoring_konstruksi_item.kode_item where pcra_icra_monitoring_konstruksi.no_monitoring='"+nomonitoring+"' "+
                "order by pcra_icra_item_monitoring_konstruksi.kode_item",param
            );
        }
    }//GEN-LAST:event_MnFormulirActionPerformed

    private void TCariItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariItemKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            runBackground(() ->tampilItem2());
        }else if((evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN)||(evt.getKeyCode()==KeyEvent.VK_TAB)){
            Kesimpulan.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            KondisiKhusus.requestFocus();
        }
    }//GEN-LAST:event_TCariItemKeyPressed

    private void BtnCariItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariItemActionPerformed
        runBackground(() ->tampilItem2());
    }//GEN-LAST:event_BtnCariItemActionPerformed

    private void BtnCariItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariItemKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            runBackground(() ->tampilItem2());
        }
    }//GEN-LAST:event_BtnCariItemKeyPressed

    private void BtnAllItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllItemActionPerformed
        TCariItem.setText("");
        runBackground(() ->tampilItem());
    }//GEN-LAST:event_BtnAllItemActionPerformed

    private void BtnAllItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllItemKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnAllItemActionPerformed(null);
        }
    }//GEN-LAST:event_BtnAllItemKeyPressed

    private void BtnTambahItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahItemActionPerformed
        if (itemmonitoring == null || !itemmonitoring.isDisplayable()) {
            itemmonitoring=new PCRAICRAItemMonitoringKonstruksi(null,false);
            itemmonitoring.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            itemmonitoring.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    itemmonitoring=null;
                }
            });

            itemmonitoring.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            itemmonitoring.setLocationRelativeTo(internalFrame1);
        }
        if (itemmonitoring == null) return;
        if (itemmonitoring.isVisible()) {
            itemmonitoring.toFront();
            return;
        }
        itemmonitoring.setVisible(true);
    }//GEN-LAST:event_BtnTambahItemActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(Valid.daysOld("./cache/pcraicraitemmonitoringkonstruksi.iyem")>30){
            tampilItem();
        }

        runBackground(() ->tampil());

        if(koneksiDB.CARICEPAT().equals("aktif")&&!listenerAktif){
            listenerAktif=true;
            TCariItem.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCariItem.getText().length()>2){
                        runBackground(() ->tampilItem2());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCariItem.getText().length()>2){
                        runBackground(() ->tampilItem2());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCariItem.getText().length()>2){
                        runBackground(() ->tampilItem2());
                    }
                }
            });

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

    private void NoMonitoringKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoMonitoringKeyPressed
        Valid.pindah(evt,TCari,TanggalMonitoring);
    }//GEN-LAST:event_NoMonitoringKeyPressed

    private void TanggalMonitoringKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalMonitoringKeyPressed
        Valid.pindah2(evt,NoMonitoring,NoPCRA);
    }//GEN-LAST:event_TanggalMonitoringKeyPressed

    private void NoPCRAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoPCRAKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnPCRAActionPerformed(null);
        }else{
            Valid.pindah(evt,TanggalMonitoring,TahapPekerjaan);
        }
    }//GEN-LAST:event_NoPCRAKeyPressed

    private void BtnPCRAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPCRAActionPerformed
        if (caripcra == null || !caripcra.isDisplayable()) {
            caripcra=new PCRAICRACariPCRA(null,false);
            caripcra.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            caripcra.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(caripcra.getTable().getSelectedRow()!= -1){
                        NoPCRA.setText(caripcra.getTable().getValueAt(caripcra.getTable().getSelectedRow(),0).toString());
                        NamaProyek.setText(caripcra.getTable().getValueAt(caripcra.getTable().getSelectedRow(),2).toString());
                        LokasiProyek.setText(caripcra.getTable().getValueAt(caripcra.getTable().getSelectedRow(),3).toString());
                        Pelaksana.setText(caripcra.getTable().getValueAt(caripcra.getTable().getSelectedRow(),7).toString());
                    }
                    TahapPekerjaan.requestFocus();
                    caripcra=null;
                }
            });

            caripcra.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            caripcra.setLocationRelativeTo(internalFrame1);
        }
        if (caripcra == null) return;
        if (caripcra.isVisible()) {
            caripcra.toFront();
            return;
        }
        caripcra.setVisible(true);
    }//GEN-LAST:event_BtnPCRAActionPerformed

    private void BtnPCRAKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPCRAKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPCRAActionPerformed(null);
        }
    }//GEN-LAST:event_BtnPCRAKeyPressed

    private void TahapPekerjaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TahapPekerjaanKeyPressed
        Valid.pindah(evt,NoPCRA,NoIzinKerja);
    }//GEN-LAST:event_TahapPekerjaanKeyPressed

    private void NoIzinKerjaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoIzinKerjaKeyPressed
        Valid.pindah(evt,TahapPekerjaan,KondisiKhusus);
    }//GEN-LAST:event_NoIzinKerjaKeyPressed

    private void KondisiKhususKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KondisiKhususKeyPressed
        Valid.pindah(evt,NoIzinKerja,TCariItem);
    }//GEN-LAST:event_KondisiKhususKeyPressed

    private void KesimpulanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KesimpulanKeyPressed
        Valid.pindah(evt,TCariItem,Keputusan);
    }//GEN-LAST:event_KesimpulanKeyPressed

    private void KeputusanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeputusanKeyPressed
        Valid.pindah(evt,Kesimpulan,Alasan);
    }//GEN-LAST:event_KeputusanKeyPressed

    private void AlasanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AlasanKeyPressed
        Valid.pindah(evt,Keputusan,KodePetugas);
    }//GEN-LAST:event_AlasanKeyPressed

    private void KodePetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodePetugasKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_UP){
            BtnPetugasActionPerformed(null);
        }else{
            Valid.pindah(evt,Alasan,PengawasKontraktor);
        }
    }//GEN-LAST:event_KodePetugasKeyPressed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
        if (pegawai == null || !pegawai.isDisplayable()) {
            pegawai=new DlgCariPegawai(null,false);
            pegawai.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(pegawai.getTable().getSelectedRow()!= -1){
                        KodePetugas.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),0).toString());
                        NamaPetugas.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(),1).toString());
                    }
                    KodePetugas.requestFocus();
                    pegawai=null;
                }
            });

            pegawai.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            pegawai.setLocationRelativeTo(internalFrame1);
        }
        if (pegawai == null) return;
        if (!pegawai.isVisible()) {
            pegawai.emptTeks();
        }
        if (pegawai.isVisible()) {
            pegawai.toFront();
            return;
        }
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPetugasActionPerformed(null);
        }else{
            Valid.pindah(evt,Alasan,PengawasKontraktor);
        }
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void PengawasKontraktorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PengawasKontraktorKeyPressed
        Valid.pindah(evt,KodePetugas,BtnSimpan);
    }//GEN-LAST:event_PengawasKontraktorKeyPressed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            PCRAICRAMonitoringKonstruksi dialog = new PCRAICRAMonitoringKonstruksi(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isMenu();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data yang mau ditampilkan...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.TextBox Alasan;
    private widget.Button BtnAll;
    private widget.Button BtnAllItem;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnCariItem;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPCRA;
    private widget.Button BtnPetugas;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.Button BtnTambahItem;
    private widget.CekBox ChkAccor;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormMenu;
    private widget.PanelBiasa FormRelasiData;
    private widget.Label icLabel1;
    private widget.Label icLabel10;
    private widget.Label icLabel11;
    private widget.Label icLabel12;
    private widget.Label icLabel13;
    private widget.Label icLabel14;
    private widget.Label icLabel15;
    private widget.Label icLabel16;
    private widget.Label icLabel17;
    private widget.Label icLabel18;
    private widget.Label icLabel2;
    private widget.Label icLabel3;
    private widget.Label icLabel4;
    private widget.Label icLabel5;
    private widget.Label icLabel6;
    private widget.Label icLabel7;
    private widget.Label icLabel8;
    private widget.Label icLabel9;
    private widget.Label icLabelCariItem;
    private javax.swing.JSeparator icSep1;
    private javax.swing.JSeparator icSep2;
    private javax.swing.JSeparator icSep3;
    private javax.swing.JSeparator icSep4;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabelMonitoringData;
    private widget.PopupMenu jPopupMenu1;
    private widget.ComboBox Keputusan;
    private widget.ComboBox Kesimpulan;
    private widget.TextBox KodePetugas;
    private widget.TextBox KondisiKhusus;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox LokasiProyek;
    private widget.MenuItem MnFormulir;
    private widget.TextBox NamaPetugas;
    private widget.TextBox NamaProyek;
    private widget.TextBox NoIzinKerja;
    private widget.TextBox NoMonitoring;
    private widget.TextBox NoPCRA;
    private widget.PanelBiasa PanelAccor;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.TextBox Pelaksana;
    private widget.TextBox PengawasKontraktor;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane ScrollItem;
    private widget.ScrollPane scrollItemData;
    private widget.ScrollPane scrollRelasiData;
    private widget.TabPane TabRawat;
    private widget.ComboBox TahapPekerjaan;
    private widget.Tanggal TanggalMonitoring;
    private widget.Table tbItem;
    private widget.Table tbItemData;
    private widget.Table tbObat;
    private widget.TextBox TCari;
    private widget.TextBox TCariItem;
    private widget.TextBox TNamaProyekData;
    private widget.TextBox TNoMonitoringData;
    // End of variables declaration//GEN-END:variables
    private void tampil() {
        final List<Object[]> hasilData=new ArrayList<>();
        final String cari=TCari.getText().trim();
        final String tgl1=Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00";
        final String tgl2=Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59";
        final String sqlDasar=
            "select pcra_icra_monitoring_konstruksi.no_monitoring,pcra_icra_monitoring_konstruksi.no_pcra,"+
            "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
            "pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,pcra_icra_monitoring_konstruksi.tanggal_monitoring,"+
            "pcra_icra_monitoring_konstruksi.tahap_pekerjaan,ifnull(pcra_icra_monitoring_konstruksi.no_izin_kerja,"+
            "'') as no_izin_kerja,ifnull(pcra_icra_monitoring_konstruksi.kondisi_khusus,'') as kondisi_khusus,"+
            "pcra_icra_monitoring_konstruksi.kesimpulan,pcra_icra_monitoring_konstruksi.keputusan,"+
            "ifnull(pcra_icra_monitoring_konstruksi.alasan,'') as alasan,"+
            "pcra_icra_monitoring_konstruksi.pengawas_kontraktor,pcra_icra_monitoring_konstruksi.nik_petugas,"+
            "pegawai.nama as nama_petugas from pcra_icra_monitoring_konstruksi inner join pcra_icra_pengkajian_risiko_prakonstruksi on pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra=pcra_icra_monitoring_konstruksi.no_pcra inner join pegawai on pegawai.nik=pcra_icra_monitoring_konstruksi.nik_petugas";
        final String sqlTanggal=" where pcra_icra_monitoring_konstruksi.tanggal_monitoring between ? and ?";
        final String sqlCari=" and (pcra_icra_monitoring_konstruksi.no_monitoring like ? or pcra_icra_monitoring_konstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_monitoring_konstruksi.tahap_pekerjaan like ? or pcra_icra_monitoring_konstruksi.kesimpulan like ? or pcra_icra_monitoring_konstruksi.keputusan like ?)";
        final String sqlUrut=" order by pcra_icra_monitoring_konstruksi.tanggal_monitoring";
        try(PreparedStatement ps=koneksi.prepareStatement(sqlDasar+sqlTanggal+(cari.equals("")?"":sqlCari)+sqlUrut)){
            ps.setString(1,tgl1);
            ps.setString(2,tgl2);
            if(!cari.equals("")){
                for(int k=3;k<=8;k++){
                    ps.setString(k,"%"+cari+"%");
                }
            }
            try(ResultSet rs=ps.executeQuery()){
                while(rs.next()){
                    hasilData.add(new Object[]{
                        rs.getString("no_monitoring"),rs.getString("no_pcra"),rs.getString("nama_proyek"),rs.getString("lokasi_proyek"),rs.getString("pelaksana_proyek"),rs.getString("tanggal_monitoring"),
                        rs.getString("tahap_pekerjaan"),rs.getString("no_izin_kerja"),rs.getString("kondisi_khusus"),rs.getString("kesimpulan"),rs.getString("keputusan"),rs.getString("alasan"),
                        rs.getString("pengawas_kontraktor"),rs.getString("nik_petugas"),rs.getString("nama_petugas")
                    });
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        SwingUtilities.invokeLater(() -> {
            Valid.tabelKosong(tabMode);
            for(Object[] baris:hasilData){
                tabMode.addRow(baris);
            }
            LCount.setText(""+tabMode.getRowCount());
        });
    }

    public void emptTeks() {
        NoPCRA.setText("");
        NamaProyek.setText("");
        LokasiProyek.setText("");
        Pelaksana.setText("");
        NoIzinKerja.setText("");
        KondisiKhusus.setText("");
        Alasan.setText("");
        PengawasKontraktor.setText("");
        TanggalMonitoring.setDate(new Date());
        TahapPekerjaan.setSelectedIndex(0);
        Kesimpulan.setSelectedIndex(0);
        Keputusan.setSelectedIndex(0);
        TCariItem.setText("");
        Valid.tabelKosong(tabModeItem);
        tampilItem2();
        NoMonitoring.requestFocus();
        TabRawat.setSelectedIndex(0);
        Valid.autoNomer3(
            "select ifnull(MAX(CONVERT(RIGHT(pcra_icra_monitoring_konstruksi.no_monitoring,3),signed)),0) from pcra_icra_monitoring_konstruksi where date_format(pcra_icra_monitoring_konstruksi.tanggal_monitoring,'%Y-%m-%d')='"+Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+"' ",
            "MPC"+TanggalMonitoring.getSelectedItem().toString().substring(6,10)+TanggalMonitoring.getSelectedItem().toString().substring(3,5)+TanggalMonitoring.getSelectedItem().toString().substring(0,2),3,NoMonitoring
        );
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            NoMonitoring.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            NoPCRA.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            NamaProyek.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            LokasiProyek.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Pelaksana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Valid.SetTgl2(TanggalMonitoring,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            TahapPekerjaan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            NoIzinKerja.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            KondisiKhusus.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            Kesimpulan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Keputusan.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            Alasan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            PengawasKontraktor.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            KodePetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            NamaPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            Valid.tabelKosong(tabModeItem);
            for (i = 0; i < tbItemData.getRowCount(); i++) {
                tabModeItem.addRow(new Object[]{
                    true,tbItemData.getValueAt(i,0).toString(),tbItemData.getValueAt(i,1).toString(),tbItemData.getValueAt(i,2).toString(),tbItemData.getValueAt(i,3).toString(),
                    tbItemData.getValueAt(i,4).toString(),tbItemData.getValueAt(i,5).toString()
                });
            }
        }
    }

    private void isMenu(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(470,HEIGHT));
            FormMenu.setVisible(true);
            scrollRelasiData.setVisible(true);
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            FormMenu.setVisible(false);
            scrollRelasiData.setVisible(false);
            ChkAccor.setVisible(true);
        }
    }

    private void tampilData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoMonitoringData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            TNamaProyekData.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            Valid.tabelKosong(tabModeItemData);
            try(PreparedStatement ps=koneksi.prepareStatement(
                "select pcra_icra_item_monitoring_konstruksi.kode_item,pcra_icra_item_monitoring_konstruksi.nama_item,pcra_icra_monitoring_konstruksi_item.hasil,ifnull(pcra_icra_monitoring_konstruksi_item.keterangan,'') as keterangan,ifnull(pcra_icra_monitoring_konstruksi_item.tindakan_koreksi,'') as tindakan_koreksi,ifnull(pcra_icra_monitoring_konstruksi_item.pic,'') as pic from pcra_icra_monitoring_konstruksi_item inner join pcra_icra_item_monitoring_konstruksi on pcra_icra_item_monitoring_konstruksi.kode_item=pcra_icra_monitoring_konstruksi_item.kode_item where pcra_icra_monitoring_konstruksi_item.no_monitoring=? order by pcra_icra_item_monitoring_konstruksi.kode_item"
            )){
                ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                try(ResultSet rs=ps.executeQuery()){
                    while(rs.next()){
                        tabModeItemData.addRow(new Object[]{
                            rs.getString("kode_item"),rs.getString("nama_item"),rs.getString("hasil"),rs.getString("keterangan"),rs.getString("tindakan_koreksi"),rs.getString("pic")
                        });
                    }
                }
            }catch(Exception e){
                System.out.println("Notifikasi : "+e);
            }
        }
    }

    private void ganti() {
        if(Sequel.mengedittf2("pcra_icra_monitoring_konstruksi","no_monitoring=?","no_pcra=?,tanggal_monitoring=?,tahap_pekerjaan=?,no_izin_kerja=?,kondisi_khusus=?,kesimpulan=?,keputusan=?,alasan=?,nik_petugas=?,pengawas_kontraktor=?,no_monitoring=?",12,new String[]{
            NoPCRA.getText(),Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),TahapPekerjaan.getSelectedItem().toString(),NoIzinKerja.getText(),
            KondisiKhusus.getText(),Kesimpulan.getSelectedItem().toString(),Keputusan.getSelectedItem().toString(),Alasan.getText(),KodePetugas.getText(),PengawasKontraktor.getText(),NoMonitoring.getText(),
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            Valid.tabelKosong(tabModeItemData);
            Sequel.meghapus("pcra_icra_monitoring_konstruksi_item","no_monitoring",NoMonitoring.getText());
            for (i = 0; i < tbItem.getRowCount(); i++) {
                if(tbItem.getValueAt(i,0).toString().equals("true")){
                    if(Sequel.menyimpantf2("pcra_icra_monitoring_konstruksi_item","?,?,?,?,?,?",6,new String[]{
                            NoMonitoring.getText(),tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString(),tbItem.getValueAt(i,5).toString(),tbItem.getValueAt(i,6).toString()
                        })==true){
                            tabModeItemData.addRow(new Object[]{
                                tbItem.getValueAt(i,1).toString(),tbItem.getValueAt(i,2).toString(),tbItem.getValueAt(i,3).toString(),tbItem.getValueAt(i,4).toString(),tbItem.getValueAt(i,5).toString(),
                                tbItem.getValueAt(i,6).toString()
                            });
                    }
                }
            }
            int baris=tbObat.getSelectedRow();
            tabMode.setValueAt(NoMonitoring.getText(),baris,0);
            tabMode.setValueAt(NoPCRA.getText(),baris,1);
            tabMode.setValueAt(NamaProyek.getText(),baris,2);
            tabMode.setValueAt(LokasiProyek.getText(),baris,3);
            tabMode.setValueAt(Pelaksana.getText(),baris,4);
            tabMode.setValueAt(Valid.SetTgl(TanggalMonitoring.getSelectedItem()+"")+" "+TanggalMonitoring.getSelectedItem().toString().substring(11,19),baris,5);
            tabMode.setValueAt(TahapPekerjaan.getSelectedItem().toString(),baris,6);
            tabMode.setValueAt(NoIzinKerja.getText(),baris,7);
            tabMode.setValueAt(KondisiKhusus.getText(),baris,8);
            tabMode.setValueAt(Kesimpulan.getSelectedItem().toString(),baris,9);
            tabMode.setValueAt(Keputusan.getSelectedItem().toString(),baris,10);
            tabMode.setValueAt(Alasan.getText(),baris,11);
            tabMode.setValueAt(PengawasKontraktor.getText(),baris,12);
            tabMode.setValueAt(KodePetugas.getText(),baris,13);
            tabMode.setValueAt(NamaPetugas.getText(),baris,14);
            TNoMonitoringData.setText(NoMonitoring.getText());
            TNamaProyekData.setText(NamaProyek.getText());
            emptTeks();
            TabRawat.setSelectedIndex(1);
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from pcra_icra_monitoring_konstruksi where no_monitoring=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TNoMonitoringData.setText("");
            TNamaProyekData.setText("");
            Valid.tabelKosong(tabModeItemData);
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    public void isCek(){
        BtnSimpan.setEnabled(akses.getpcra_icra_monitoring_konstruksi());
        BtnHapus.setEnabled(akses.getpcra_icra_monitoring_konstruksi());
        BtnEdit.setEnabled(akses.getpcra_icra_monitoring_konstruksi());
        BtnTambahItem.setEnabled(akses.getpcra_icra_item_monitoring_konstruksi());
        if(akses.getjml2()>=1){
            KodePetugas.setEditable(false);
            BtnPetugas.setEnabled(false);
            KodePetugas.setText(akses.getkode());
            NamaPetugas.setText(Sequel.CariPegawai(KodePetugas.getText()));
        }
    }

    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void tampilItem() {
        final List<Object[]> daftar=new ArrayList<>();
        try(PreparedStatement ps=koneksi.prepareStatement(
            "select pcra_icra_item_monitoring_konstruksi.kode_item,pcra_icra_item_monitoring_konstruksi.nama_item from pcra_icra_item_monitoring_konstruksi order by pcra_icra_item_monitoring_konstruksi.kode_item"
        )){
            try(ResultSet rs=ps.executeQuery()){
                ObjectNode rootNode=mapper.createObjectNode();
                ArrayNode arrayNode=rootNode.putArray("pcraicraitemmonitoringkonstruksi");
                while(rs.next()){
                    daftar.add(new Object[]{false,rs.getString(1),rs.getString(2),"Sesuai","","",""});
                    ObjectNode itemNode=arrayNode.addObject();
                    itemNode.put("Kode",rs.getString(1));
                    itemNode.put("Nama",rs.getString(2));
                }
                File fileCache=new File("./cache/pcraicraitemmonitoringkonstruksi.iyem");
                if(fileCache.getParentFile()!=null){
                    fileCache.getParentFile().mkdirs();
                }
                mapper.writeValue(fileCache,rootNode);
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        SwingUtilities.invokeLater(() -> {
            Valid.tabelKosong(tabModeItem);
            for(Object[] baris:daftar){
                tabModeItem.addRow(baris);
            }
        });
    }

    private void tampilItem2() {
        if(!SwingUtilities.isEventDispatchThread()){
            SwingUtilities.invokeLater(() -> tampilItem2());
            return;
        }
        final List<Object[]> terpilih=new ArrayList<>();
        final java.util.Set<String> kodeTerpilih=new java.util.HashSet<>();
        for(int k=0;k<tbItem.getRowCount();k++){
            if(tbItem.getValueAt(k,0).toString().equals("true")){
                terpilih.add(new Object[]{
                    true,tbItem.getValueAt(k,1).toString(),tbItem.getValueAt(k,2).toString(),tbItem.getValueAt(k,3).toString(),
                    tbItem.getValueAt(k,4).toString(),tbItem.getValueAt(k,5).toString(),tbItem.getValueAt(k,6).toString()
                });
                kodeTerpilih.add(tbItem.getValueAt(k,1).toString());
            }
        }

        Valid.tabelKosong(tabModeItem);
        for(Object[] baris:terpilih){
            tabModeItem.addRow(baris);
        }

        File fileCache=new File("./cache/pcraicraitemmonitoringkonstruksi.iyem");
        if(!fileCache.exists()){
            tampilItem();
            return;
        }
        try(FileReader pembaca=new FileReader(fileCache)){
            JsonNode daftar=mapper.readTree(pembaca).path("pcraicraitemmonitoringkonstruksi");
            if(daftar.isArray()){
                String cari=TCariItem.getText().trim().toLowerCase();
                for(JsonNode item:daftar){
                    String kodeItem=item.path("Kode").asText();
                    String namaItem=item.path("Nama").asText();
                    if(kodeTerpilih.contains(kodeItem)){
                        continue;
                    }
                    if(cari.equals("")||kodeItem.toLowerCase().contains(cari)||namaItem.toLowerCase().contains(cari)){
                        tabModeItem.addRow(new Object[]{false,kodeItem,namaItem,"Sesuai","","",""});
                    }
                }
            }
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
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
        if(caripcra!=null){
            caripcra.dispose();
        }
        if(pegawai!=null){
            pegawai.dispose();
        }
        if(itemmonitoring!=null){
            itemmonitoring.dispose();
        }
        super.dispose();
    }
}
