/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pcraicra;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.validasi;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author dosen
 */
public final class PCRAICRACariPCRA extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private DefaultTableModel tabModeKelompokRisikoAreaData;
    private DefaultTableModel tabModeIdentifikasiRisikoKebakaranData;
    private DefaultTableModel tabModeIdentifikasiRisikoInfeksiData;
    private DefaultTableModel tabModeIdentifikasiRisikoKeselamatanData;
    private DefaultTableModel tabModeIdentifikasiRisikoUtilitasData;
    private DefaultTableModel tabModeTindakanPengendalianData;
    private DefaultTableModel tabModePersyaratanDipenuhiData;
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps;
    private ResultSet rs;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    /** Creates new form DlgPenyakit
     * @param parent
     * @param modal */
    public PCRAICRACariPCRA(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(10,2);
        setSize(900,250);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.PCRA","No.Proyek","Nama Proyek","Lokasi Proyek","Mulai","Selesai","Deskripsi Pekerjaan","Pelaksana","Kode Aktivitas","Jenis Aktivitas",
            "Penanggung Jawab Proyek","Deskripsi Lokasi Proyek","Penyebab Risiko Lainnya","Kelas Risiko/Pencegahan","ICRA","Rekomendasi Selama Pengerjaan",
            "Rekomendasi Setelah Pengerjaan","Hal-hal Yang Perlu Dimonitor Secara Khusus","Catatan Tim PPI/K3/Lainnya","Tim K3","P.J. Proyek","Manajer",
            "Direktur","Tanggal Pengkajian"
            }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };

        tbKamar.setModel(tabMode);
        tbKamar.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKamar.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < 24; i++) {
            TableColumn column = tbKamar.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(220);
            }else if(i==3){
                column.setPreferredWidth(150);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else if(i==6){
                column.setPreferredWidth(220);
            }else if(i==7){
                column.setPreferredWidth(150);
            }else if(i==8){
                column.setPreferredWidth(78);
            }else if(i==9){
                column.setPreferredWidth(200);
            }else if(i==10){
                column.setPreferredWidth(150);
            }else if(i==11){
                column.setPreferredWidth(220);
            }else if(i==12){
                column.setPreferredWidth(200);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(50);
            }else if(i==15){
                column.setPreferredWidth(220);
            }else if(i==16){
                column.setPreferredWidth(220);
            }else if(i==17){
                column.setPreferredWidth(250);
            }else if(i==18){
                column.setPreferredWidth(250);
            }else if(i==19){
                column.setPreferredWidth(150);
            }else if(i==20){
                column.setPreferredWidth(150);
            }else if(i==21){
                column.setPreferredWidth(150);
            }else if(i==22){
                column.setPreferredWidth(150);
            }else if(i==23){
                column.setPreferredWidth(120);
            }
        }
        tbKamar.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeKelompokRisikoAreaData=new DefaultTableModel(null,new Object[]{"Kode","Nama"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbKelompokRisikoAreaData.setModel(tabModeKelompokRisikoAreaData);
        tbKelompokRisikoAreaData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbKelompokRisikoAreaData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 2; i++) {
            TableColumn column = tbKelompokRisikoAreaData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(430);
            }
        }
        tbKelompokRisikoAreaData.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeIdentifikasiRisikoKebakaranData=new DefaultTableModel(null,new Object[]{"Kode","Nama"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIdentifikasiRisikoKebakaranData.setModel(tabModeIdentifikasiRisikoKebakaranData);
        tbIdentifikasiRisikoKebakaranData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIdentifikasiRisikoKebakaranData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 2; i++) {
            TableColumn column = tbIdentifikasiRisikoKebakaranData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(430);
            }
        }
        tbIdentifikasiRisikoKebakaranData.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeIdentifikasiRisikoInfeksiData=new DefaultTableModel(null,new Object[]{"Kode","Nama"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIdentifikasiRisikoInfeksiData.setModel(tabModeIdentifikasiRisikoInfeksiData);
        tbIdentifikasiRisikoInfeksiData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIdentifikasiRisikoInfeksiData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 2; i++) {
            TableColumn column = tbIdentifikasiRisikoInfeksiData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(430);
            }
        }
        tbIdentifikasiRisikoInfeksiData.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeIdentifikasiRisikoKeselamatanData=new DefaultTableModel(null,new Object[]{"Kode","Nama"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIdentifikasiRisikoKeselamatanData.setModel(tabModeIdentifikasiRisikoKeselamatanData);
        tbIdentifikasiRisikoKeselamatanData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIdentifikasiRisikoKeselamatanData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 2; i++) {
            TableColumn column = tbIdentifikasiRisikoKeselamatanData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(430);
            }
        }
        tbIdentifikasiRisikoKeselamatanData.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeIdentifikasiRisikoUtilitasData=new DefaultTableModel(null,new Object[]{"Kode","Nama"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbIdentifikasiRisikoUtilitasData.setModel(tabModeIdentifikasiRisikoUtilitasData);
        tbIdentifikasiRisikoUtilitasData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbIdentifikasiRisikoUtilitasData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 2; i++) {
            TableColumn column = tbIdentifikasiRisikoUtilitasData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(430);
            }
        }
        tbIdentifikasiRisikoUtilitasData.setDefaultRenderer(Object.class, new WarnaTable());

        tabModeTindakanPengendalianData=new DefaultTableModel(null,new Object[]{"Kode","Nama"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbTindakanPengendalianData.setModel(tabModeTindakanPengendalianData);
        tbTindakanPengendalianData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbTindakanPengendalianData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 2; i++) {
            TableColumn column = tbTindakanPengendalianData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(430);
            }
        }
        tbTindakanPengendalianData.setDefaultRenderer(Object.class, new WarnaTable());

        tabModePersyaratanDipenuhiData=new DefaultTableModel(null,new Object[]{"Kode","Nama"}){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbPersyaratanDipenuhiData.setModel(tabModePersyaratanDipenuhiData);
        tbPersyaratanDipenuhiData.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbPersyaratanDipenuhiData.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        for (int i = 0; i < 2; i++) {
            TableColumn column = tbPersyaratanDipenuhiData.getColumnModel().getColumn(i);
            if(i==0){
                column.setMinWidth(0);
                column.setMaxWidth(0);
            }else if(i==1){
                column.setPreferredWidth(700);
            }
        }
        tbPersyaratanDipenuhiData.setDefaultRenderer(Object.class, new WarnaTable());

        ChkAccor.setSelected(false);
        isMenu();

        TCari.setDocument(new batasInput((byte)100).getKata(TCari));
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbKamar = new widget.Table();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        FormMenu = new widget.PanelBiasa();
        jLabelPCRAData = new widget.Label();
        TNoPCRAData = new widget.TextBox();
        TNamaProyekData = new widget.TextBox();
        scrollRelasiData = new widget.ScrollPane();
        FormRelasiData = new widget.PanelBiasa();
        scrollKelompokRisikoAreaData = new widget.ScrollPane();
        tbKelompokRisikoAreaData = new widget.Table();
        scrollIdentifikasiRisikoKebakaranData = new widget.ScrollPane();
        tbIdentifikasiRisikoKebakaranData = new widget.Table();
        scrollIdentifikasiRisikoInfeksiData = new widget.ScrollPane();
        tbIdentifikasiRisikoInfeksiData = new widget.Table();
        scrollIdentifikasiRisikoKeselamatanData = new widget.ScrollPane();
        tbIdentifikasiRisikoKeselamatanData = new widget.Table();
        scrollIdentifikasiRisikoUtilitasData = new widget.ScrollPane();
        tbIdentifikasiRisikoUtilitasData = new widget.Table();
        scrollTindakanPengendalianData = new widget.ScrollPane();
        tbTindakanPengendalianData = new widget.Table();
        scrollPersyaratanDipenuhiData = new widget.ScrollPane();
        tbPersyaratanDipenuhiData = new widget.Table();
        panelisi3 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        label9 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        label10 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Pengkajian Risiko Pra Konstruksi/PCRA ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        tbKamar.setAutoCreateRowSorter(true);
        tbKamar.setName("tbKamar"); // NOI18N
        tbKamar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbKamarMouseClicked(evt);
            }
        });
        tbKamar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbKamarKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbKamar);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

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

        jLabelPCRAData.setText("No.PCRA :");
        jLabelPCRAData.setName("jLabelPCRAData"); // NOI18N
        jLabelPCRAData.setPreferredSize(new java.awt.Dimension(60, 23));
        FormMenu.add(jLabelPCRAData);

        TNoPCRAData.setEditable(false);
        TNoPCRAData.setHighlighter(null);
        TNoPCRAData.setName("TNoPCRAData"); // NOI18N
        TNoPCRAData.setPreferredSize(new java.awt.Dimension(120, 23));
        FormMenu.add(TNoPCRAData);

        TNamaProyekData.setEditable(false);
        TNamaProyekData.setBackground(new java.awt.Color(245, 250, 240));
        TNamaProyekData.setHighlighter(null);
        TNamaProyekData.setName("TNamaProyekData"); // NOI18N
        TNamaProyekData.setPreferredSize(new java.awt.Dimension(265, 23));
        FormMenu.add(TNamaProyekData);

        PanelAccor.add(FormMenu, java.awt.BorderLayout.NORTH);

        scrollRelasiData.setBorder(null);
        scrollRelasiData.setName("scrollRelasiData"); // NOI18N
        scrollRelasiData.setOpaque(true);

        FormRelasiData.setBackground(new java.awt.Color(255, 255, 255));
        FormRelasiData.setBorder(null);
        FormRelasiData.setName("FormRelasiData"); // NOI18N
        FormRelasiData.setPreferredSize(new java.awt.Dimension(440, 1190));
        FormRelasiData.setLayout(new java.awt.GridLayout(7, 1, 1, 1));

        scrollKelompokRisikoAreaData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Kelompok Area Yang Terdampak : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollKelompokRisikoAreaData.setName("scrollKelompokRisikoAreaData"); // NOI18N
        scrollKelompokRisikoAreaData.setOpaque(true);

        tbKelompokRisikoAreaData.setName("tbKelompokRisikoAreaData"); // NOI18N
        scrollKelompokRisikoAreaData.setViewportView(tbKelompokRisikoAreaData);

        FormRelasiData.add(scrollKelompokRisikoAreaData);

        scrollIdentifikasiRisikoKebakaranData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Identifikasi Risiko Kebakaran : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollIdentifikasiRisikoKebakaranData.setName("scrollIdentifikasiRisikoKebakaranData"); // NOI18N
        scrollIdentifikasiRisikoKebakaranData.setOpaque(true);

        tbIdentifikasiRisikoKebakaranData.setName("tbIdentifikasiRisikoKebakaranData"); // NOI18N
        scrollIdentifikasiRisikoKebakaranData.setViewportView(tbIdentifikasiRisikoKebakaranData);

        FormRelasiData.add(scrollIdentifikasiRisikoKebakaranData);

        scrollIdentifikasiRisikoInfeksiData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Identifikasi Risiko Infeksi : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollIdentifikasiRisikoInfeksiData.setName("scrollIdentifikasiRisikoInfeksiData"); // NOI18N
        scrollIdentifikasiRisikoInfeksiData.setOpaque(true);

        tbIdentifikasiRisikoInfeksiData.setName("tbIdentifikasiRisikoInfeksiData"); // NOI18N
        scrollIdentifikasiRisikoInfeksiData.setViewportView(tbIdentifikasiRisikoInfeksiData);

        FormRelasiData.add(scrollIdentifikasiRisikoInfeksiData);

        scrollIdentifikasiRisikoKeselamatanData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Identifikasi Risiko Keselamatan : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollIdentifikasiRisikoKeselamatanData.setName("scrollIdentifikasiRisikoKeselamatanData"); // NOI18N
        scrollIdentifikasiRisikoKeselamatanData.setOpaque(true);

        tbIdentifikasiRisikoKeselamatanData.setName("tbIdentifikasiRisikoKeselamatanData"); // NOI18N
        scrollIdentifikasiRisikoKeselamatanData.setViewportView(tbIdentifikasiRisikoKeselamatanData);

        FormRelasiData.add(scrollIdentifikasiRisikoKeselamatanData);

        scrollIdentifikasiRisikoUtilitasData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Identifikasi Risiko Utilitas : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollIdentifikasiRisikoUtilitasData.setName("scrollIdentifikasiRisikoUtilitasData"); // NOI18N
        scrollIdentifikasiRisikoUtilitasData.setOpaque(true);

        tbIdentifikasiRisikoUtilitasData.setName("tbIdentifikasiRisikoUtilitasData"); // NOI18N
        scrollIdentifikasiRisikoUtilitasData.setViewportView(tbIdentifikasiRisikoUtilitasData);

        FormRelasiData.add(scrollIdentifikasiRisikoUtilitasData);

        scrollTindakanPengendalianData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Tindakan Pengendalian Yang Bisa Dilakukan : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollTindakanPengendalianData.setName("scrollTindakanPengendalianData"); // NOI18N
        scrollTindakanPengendalianData.setOpaque(true);

        tbTindakanPengendalianData.setName("tbTindakanPengendalianData"); // NOI18N
        scrollTindakanPengendalianData.setViewportView(tbTindakanPengendalianData);

        FormRelasiData.add(scrollTindakanPengendalianData);

        scrollPersyaratanDipenuhiData.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), " Persyaratan Yang Harus Dipenuhi Sebelum Pengerjaan : ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        scrollPersyaratanDipenuhiData.setName("scrollPersyaratanDipenuhiData"); // NOI18N
        scrollPersyaratanDipenuhiData.setOpaque(true);

        tbPersyaratanDipenuhiData.setName("tbPersyaratanDipenuhiData"); // NOI18N
        scrollPersyaratanDipenuhiData.setViewportView(tbPersyaratanDipenuhiData);

        FormRelasiData.add(scrollPersyaratanDipenuhiData);

        scrollRelasiData.setViewportView(FormRelasiData);

        PanelAccor.add(scrollRelasiData, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        panelisi3.setName("panelisi3"); // NOI18N
        panelisi3.setPreferredSize(new java.awt.Dimension(100, 43));
        panelisi3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 9));

        jLabel19.setText("Tgl.Pengkajian :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(85, 23));
        panelisi3.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "29-11-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi3.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelisi3.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "29-11-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelisi3.add(DTPCari2);

        label9.setText("Key Word :");
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(68, 23));
        panelisi3.add(label9);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(180, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi3.add(TCari);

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
        panelisi3.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('2');
        BtnAll.setToolTipText("2Alt+2");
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
        panelisi3.add(BtnAll);

        label10.setText("Record :");
        label10.setName("label10"); // NOI18N
        label10.setPreferredSize(new java.awt.Dimension(60, 23));
        panelisi3.add(label10);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(45, 23));
        panelisi3.add(LCount);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('4');
        BtnKeluar.setToolTipText("Alt+4");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        panelisi3.add(BtnKeluar);

        internalFrame1.add(panelisi3, java.awt.BorderLayout.PAGE_END);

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
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            tbKamar.requestFocus();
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

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        emptTeks();
    }//GEN-LAST:event_formWindowActivated

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        runBackground(() ->tampil());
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

    private void tbKamarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbKamarKeyPressed
        if(tabMode.getRowCount()!=0){
            if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                dispose();
            }else if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    ChkAccor.setSelected(true);
                    isMenu();
                    tampilData();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SHIFT){
                TCari.setText("");
                TCari.requestFocus();
            }
        }
    }//GEN-LAST:event_tbKamarKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            PCRAICRACariPCRA dialog = new PCRAICRACariPCRA(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari;
    private widget.Button BtnKeluar;
    private widget.CekBox ChkAccor;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.PanelBiasa FormMenu;
    private widget.PanelBiasa FormRelasiData;
    private widget.Label LCount;
    private widget.PanelBiasa PanelAccor;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNamaProyekData;
    private widget.TextBox TNoPCRAData;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabelPCRAData;
    private widget.Label label10;
    private widget.Label label9;
    private widget.panelisi panelisi3;
    private widget.ScrollPane scrollIdentifikasiRisikoInfeksiData;
    private widget.ScrollPane scrollIdentifikasiRisikoKebakaranData;
    private widget.ScrollPane scrollIdentifikasiRisikoKeselamatanData;
    private widget.ScrollPane scrollIdentifikasiRisikoUtilitasData;
    private widget.ScrollPane scrollKelompokRisikoAreaData;
    private widget.ScrollPane scrollPersyaratanDipenuhiData;
    private widget.ScrollPane scrollRelasiData;
    private widget.ScrollPane scrollTindakanPengendalianData;
    private widget.Table tbIdentifikasiRisikoInfeksiData;
    private widget.Table tbIdentifikasiRisikoKebakaranData;
    private widget.Table tbIdentifikasiRisikoKeselamatanData;
    private widget.Table tbIdentifikasiRisikoUtilitasData;
    private widget.Table tbKamar;
    private widget.Table tbKelompokRisikoAreaData;
    private widget.Table tbPersyaratanDipenuhiData;
    private widget.Table tbTindakanPengendalianData;
    // End of variables declaration//GEN-END:variables

    private void tampil() {
        Valid.tabelKosong(tabMode);
        Valid.tabelKosong(tabModeKelompokRisikoAreaData);
        Valid.tabelKosong(tabModeIdentifikasiRisikoKebakaranData);
        Valid.tabelKosong(tabModeIdentifikasiRisikoInfeksiData);
        Valid.tabelKosong(tabModeIdentifikasiRisikoKeselamatanData);
        Valid.tabelKosong(tabModeIdentifikasiRisikoUtilitasData);
        Valid.tabelKosong(tabModeTindakanPengendalianData);
        Valid.tabelKosong(tabModePersyaratanDipenuhiData);
        TNoPCRAData.setText("");
        TNamaProyekData.setText("");
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_pekerjaan,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.kode_aktivitas,pcra_icra_jenis_aktivitas_proyek.nama_aktivitas,pcra_icra_pengkajian_risiko_prakonstruksi.penangung_jawab_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.penyebab_risiko_lainnya,pcra_icra_kelas_risiko_pencegahan.nama_kelas,pcra_icra_pengkajian_risiko_prakonstruksi.dibutuhkan_icra,pcra_icra_pengkajian_risiko_prakonstruksi.rekomendasi_selama_pengerjaan,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.rekomendasi_setelah_pengerjaan,pcra_icra_pengkajian_risiko_prakonstruksi.hal_yang_perlu_dimonitor,pcra_icra_pengkajian_risiko_prakonstruksi.catatan_tim_ppi_k3_lainnya,timk3.nama as nama_timk3,"+
                    "pjproyek.nama as nama_pjproyek,manajer.nama as nama_manajer,direktur.nama as nama_direktur,pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian from pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "inner join pcra_icra_jenis_aktivitas_proyek on pcra_icra_jenis_aktivitas_proyek.kode_aktivitas=pcra_icra_pengkajian_risiko_prakonstruksi.kode_aktivitas "+
                    "inner join pcra_icra_kelas_risiko_pencegahan on pcra_icra_kelas_risiko_pencegahan.kode_kelas=pcra_icra_pengkajian_risiko_prakonstruksi.kode_kelas_risiko "+
                    "inner join pegawai as timk3 on timk3.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_timk3 inner join pegawai as pjproyek on pjproyek.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_pjproyek "+
                    "inner join pegawai as manajer on manajer.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_manajer inner join pegawai as direktur on direktur.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_direktur "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? order by pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian desc"
                );
            }else{
                ps=koneksi.prepareStatement(
                    "select pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra,pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.mulai_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.perkiraan_selesai,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_pekerjaan,pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.kode_aktivitas,pcra_icra_jenis_aktivitas_proyek.nama_aktivitas,pcra_icra_pengkajian_risiko_prakonstruksi.penangung_jawab_proyek,pcra_icra_pengkajian_risiko_prakonstruksi.deskripsi_lokasi_proyek,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.penyebab_risiko_lainnya,pcra_icra_kelas_risiko_pencegahan.nama_kelas,pcra_icra_pengkajian_risiko_prakonstruksi.dibutuhkan_icra,pcra_icra_pengkajian_risiko_prakonstruksi.rekomendasi_selama_pengerjaan,"+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.rekomendasi_setelah_pengerjaan,pcra_icra_pengkajian_risiko_prakonstruksi.hal_yang_perlu_dimonitor,pcra_icra_pengkajian_risiko_prakonstruksi.catatan_tim_ppi_k3_lainnya,timk3.nama as nama_timk3,"+
                    "pjproyek.nama as nama_pjproyek,manajer.nama as nama_manajer,direktur.nama as nama_direktur,pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian from pcra_icra_pengkajian_risiko_prakonstruksi "+
                    "inner join pcra_icra_jenis_aktivitas_proyek on pcra_icra_jenis_aktivitas_proyek.kode_aktivitas=pcra_icra_pengkajian_risiko_prakonstruksi.kode_aktivitas "+
                    "inner join pcra_icra_kelas_risiko_pencegahan on pcra_icra_kelas_risiko_pencegahan.kode_kelas=pcra_icra_pengkajian_risiko_prakonstruksi.kode_kelas_risiko "+
                    "inner join pegawai as timk3 on timk3.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_timk3 inner join pegawai as pjproyek on pjproyek.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_pjproyek "+
                    "inner join pegawai as manajer on manajer.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_manajer inner join pegawai as direktur on direktur.nik=pcra_icra_pengkajian_risiko_prakonstruksi.nik_direktur "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian between ? and ? and (pcra_icra_pengkajian_risiko_prakonstruksi.no_pcra like ? or pcra_icra_pengkajian_risiko_prakonstruksi.no_proyek like ? or "+
                    "pcra_icra_pengkajian_risiko_prakonstruksi.nama_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.lokasi_proyek like ? or pcra_icra_pengkajian_risiko_prakonstruksi.pelaksana_proyek like ?) "+
                    "order by pcra_icra_pengkajian_risiko_prakonstruksi.tanggal_pengkajian desc"
                );
            }
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_pcra"),rs.getString("no_proyek"),rs.getString("nama_proyek"),rs.getString("lokasi_proyek"),rs.getString("mulai_proyek"),rs.getString("perkiraan_selesai"),
                        rs.getString("deskripsi_pekerjaan"),rs.getString("pelaksana_proyek"),rs.getString("kode_aktivitas"),rs.getString("nama_aktivitas"),rs.getString("penangung_jawab_proyek"),
                        rs.getString("deskripsi_lokasi_proyek"),rs.getString("penyebab_risiko_lainnya"),rs.getString("nama_kelas"),rs.getString("dibutuhkan_icra"),rs.getString("rekomendasi_selama_pengerjaan"),
                        rs.getString("rekomendasi_setelah_pengerjaan"),rs.getString("hal_yang_perlu_dimonitor"),rs.getString("catatan_tim_ppi_k3_lainnya"),rs.getString("nama_timk3"),
                        rs.getString("nama_pjproyek"),rs.getString("nama_manajer"),rs.getString("nama_direktur"),rs.getString("tanggal_pengkajian")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : "+e);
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

    public void emptTeks() {
        TCari.requestFocus();
    }

    private void tbKamarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbKamarMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                ChkAccor.setSelected(true);
                isMenu();
                tampilData();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbKamarMouseClicked

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbKamar.getSelectedRow()!= -1){
            isMenu();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data yang mau ditampilkan...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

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
        if((ceksukses==false)&&(tbKamar.getSelectedRow()!= -1)){
            TNoPCRAData.setText(tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
            TNamaProyekData.setText(tbKamar.getValueAt(tbKamar.getSelectedRow(),2).toString());
            try {
                Valid.tabelKosong(tabModeKelompokRisikoAreaData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_lokasi_kelompok_risiko_area.kode_area,pcra_icra_lokasi_kelompok_risiko_area.nama_area from pcra_icra_lokasi_kelompok_risiko_area "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area on pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area.kode_area=pcra_icra_lokasi_kelompok_risiko_area.kode_area "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi_kelompok_area.no_pcra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeKelompokRisikoAreaData.addRow(new Object[]{rs.getString("kode_area"),rs.getString("nama_area")});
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

            try {
                Valid.tabelKosong(tabModeIdentifikasiRisikoKebakaranData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_identifkasi_risiko_kebakaran.kode_risiko,pcra_icra_identifkasi_risiko_kebakaran.nama_risiko from pcra_icra_identifkasi_risiko_kebakaran "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran on pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran.kode_risiko=pcra_icra_identifkasi_risiko_kebakaran.kode_risiko "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi_kebakaran.no_pcra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeIdentifikasiRisikoKebakaranData.addRow(new Object[]{rs.getString("kode_risiko"),rs.getString("nama_risiko")});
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

            try {
                Valid.tabelKosong(tabModeIdentifikasiRisikoInfeksiData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_identifkasi_risiko_infeksi.kode_risiko,pcra_icra_identifkasi_risiko_infeksi.nama_risiko from pcra_icra_identifkasi_risiko_infeksi "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi_infeksi on pcra_icra_pengkajian_risiko_prakonstruksi_infeksi.kode_risiko=pcra_icra_identifkasi_risiko_infeksi.kode_risiko "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi_infeksi.no_pcra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeIdentifikasiRisikoInfeksiData.addRow(new Object[]{rs.getString("kode_risiko"),rs.getString("nama_risiko")});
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

            try {
                Valid.tabelKosong(tabModeIdentifikasiRisikoKeselamatanData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_identifkasi_risiko_keselamatan.kode_risiko,pcra_icra_identifkasi_risiko_keselamatan.nama_risiko from pcra_icra_identifkasi_risiko_keselamatan "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan on pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan.kode_risiko=pcra_icra_identifkasi_risiko_keselamatan.kode_risiko "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi_keselamatan.no_pcra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeIdentifikasiRisikoKeselamatanData.addRow(new Object[]{rs.getString("kode_risiko"),rs.getString("nama_risiko")});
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

            try {
                Valid.tabelKosong(tabModeIdentifikasiRisikoUtilitasData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_identifkasi_risiko_utilitas.kode_risiko,pcra_icra_identifkasi_risiko_utilitas.nama_risiko from pcra_icra_identifkasi_risiko_utilitas "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi_utilitas on pcra_icra_pengkajian_risiko_prakonstruksi_utilitas.kode_risiko=pcra_icra_identifkasi_risiko_utilitas.kode_risiko "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi_utilitas.no_pcra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeIdentifikasiRisikoUtilitasData.addRow(new Object[]{rs.getString("kode_risiko"),rs.getString("nama_risiko")});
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

            try {
                Valid.tabelKosong(tabModeTindakanPengendalianData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_tindakan_pengendalian.kode_pengendalian,pcra_icra_tindakan_pengendalian.nama_pengendalian from pcra_icra_tindakan_pengendalian "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian on pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian.kode_pengendalian=pcra_icra_tindakan_pengendalian.kode_pengendalian "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi_pengendalian.no_pcra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModeTindakanPengendalianData.addRow(new Object[]{rs.getString("kode_pengendalian"),rs.getString("nama_pengendalian")});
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

            try {
                Valid.tabelKosong(tabModePersyaratanDipenuhiData);
                ps=koneksi.prepareStatement(
                    "select pcra_icra_persyaratan_harus_dipenuhi.kode_persyaratan,pcra_icra_persyaratan_harus_dipenuhi.nama_persyaratan from pcra_icra_persyaratan_harus_dipenuhi "+
                    "inner join pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan on pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan.kode_persyaratan=pcra_icra_persyaratan_harus_dipenuhi.kode_persyaratan "+
                    "where pcra_icra_pengkajian_risiko_prakonstruksi_persyaratan.no_pcra=?"
                );
                try {
                    ps.setString(1,tbKamar.getValueAt(tbKamar.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    while(rs.next()){
                        tabModePersyaratanDipenuhiData.addRow(new Object[]{rs.getString("kode_persyaratan"),rs.getString("nama_persyaratan")});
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
    }

    public JTable getTable(){
        return tbKamar;
    }

    public JTable getTableArea(){
        return tbKelompokRisikoAreaData;
    }

    public JTable getTablePengendalian(){
        return tbTindakanPengendalianData;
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
